const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_student_1";
const BOB_UID = "bob_student_2";
const ADMIN_UID = "admin_jacques_1";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("custom_courses").where("published", "==", true).get());
  await assertFails(unauthDb.collection("announcements").where("active", "==", true).get());
});

test("User profile: owner create, partial update, cross-user denial, and ghost-field rejection", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, { email: "alice@example.com", email_verified: true }).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID, { email: "bob@example.com", email_verified: true }).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice M.",
      track: "H4",
      levelName: "Apprenti Tech",
      xp: 120,
      completedCourseIds: ["maint_arch_1"],
      favoriteCourseIds: [],
      recentCourseIds: ["maint_arch_1"],
      earnedBadges: ["first_step"],
      dailyGoalMinutes: 30,
      studyMinutesToday: 15,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Partial update by owner succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      xp: 180,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject ghost field / role escalation
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Reject immutable createdAt modification
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: new Date(Date.now() - 100),
      updatedAt: new Date(Date.now() - 100),
    })
  );

  // Cross-user read/write/list blocked
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(bobDb.collection("users").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).update({ xp: 9999, updatedAt: new Date(Date.now() - 500) }));
});

test("User subcollections (quiz_results, tp_progress): owner isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quiz_results").doc("res_1").set({
      userId: ALICE_UID,
      quizId: "quiz_osi",
      quizTitle: "Modèle OSI",
      category: "Réseaux",
      score: 85,
      correctCount: 17,
      totalQuestions: 20,
      durationSeconds: 320,
      weakTopics: ["Couche Transport"],
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("tp_progress").doc("tp_rj45").set({
      userId: ALICE_UID,
      tpId: "tp_rj45",
      completedSteps: ["step_1", "step_2"],
      completed: false,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(aliceDb.collection("users").doc(ALICE_UID).collection("quiz_results").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("quiz_results").get());
  await assertFails(bobDb.collection("users").doc(ALICE_UID).collection("tp_progress").doc("tp_rj45").get());
});

test("Admin security: email spoofing rejected, verified bootstrapped admin & admins doc allowed, learners restricted to published queries", async () => {
  const spoofedAdminDb = testEnv.authenticatedContext("spoof_uid", {
    email: "manassenguienga@gmail.com",
    email_verified: false,
  }).firestore();

  const realAdminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: "manassenguienga@gmail.com",
    email_verified: true,
  }).firestore();

  const studentDb = testEnv.authenticatedContext(ALICE_UID, {
    email: "alice@example.com",
    email_verified: true,
  }).firestore();

  const now = new Date(Date.now() - 2000);

  // Spoofed unverified email cannot write custom_courses or announcements
  await assertFails(
    spoofedAdminDb.collection("custom_courses").doc("h4_algo_1").set({
      title: "Algorithmique H4",
      department: "H4",
      level: "H4",
      subjectType: "Matière technique",
      summary: "Introduction aux boucles et tableaux.",
      contentMarkdown: "# Boucles\nContenu vérifié.",
      durationMinutes: 45,
      authorUid: "spoof_uid",
      published: true,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Verified bootstrapped admin can publish custom_course and announcement
  await assertSucceeds(
    realAdminDb.collection("custom_courses").doc("h4_algo_1").set({
      title: "Algorithmique H4",
      department: "H4",
      level: "H4",
      subjectType: "Matière technique",
      summary: "Introduction aux boucles et tableaux.",
      contentMarkdown: "# Boucles\nContenu vérifié.",
      durationMinutes: 45,
      authorUid: ADMIN_UID,
      published: true,
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    realAdminDb.collection("announcements").doc("ann_1").set({
      title: "Rentrée H3/H4/H5",
      message: "Les nouveaux TP Packet Tracer sont disponibles.",
      priority: "IMPORTANT",
      authorUid: ADMIN_UID,
      active: true,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Student can list published courses & active announcements, but NOT unfiltered list or unpublished drafts
  await assertSucceeds(studentDb.collection("custom_courses").where("published", "==", true).get());
  await assertFails(studentDb.collection("custom_courses").get());
  await assertSucceeds(studentDb.collection("announcements").where("active", "==", true).get());
  await assertFails(studentDb.collection("announcements").get());

  // Student cannot write custom courses or grant themselves admin
  await assertFails(
    studentDb.collection("admins").doc(ALICE_UID).set({
      userId: ALICE_UID,
      label: "Fake Admin",
      createdAt: now,
    })
  );
});
