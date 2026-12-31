const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "aliceUser123";
const BOB_UID = "bobUser456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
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

test("Unauthenticated user cannot read or write any user path", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice",
      username: "alice",
      avatarPresetId: "avatar_owl",
      createdAt: now,
      updatedAt: now,
    })
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("vocabulary").get()
  );
});

test("Owner can create and partially update UserProfile; blocks ghost fields and spoofing", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const past = new Date(Date.now() - 5000);
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Alice Learner",
      username: "alice_l",
      email: "alice@example.com",
      avatarPresetId: "avatar_owl",
      streakDays: 3,
      themeMode: "LIGHT",
      backgroundPreset: "default_clean",
      scrimOpacity: 0.72,
      reminderEnabled: true,
      reminderHour: 19,
      reminderMinute: 30,
      streakSaverEnabled: true,
      streakSaverHour: 20,
      streakSaverMinute: 30,
      hearts: 5,
      lastHeartRegenMillis: 0,
      unlimitedHeartsUntilMillis: 0,
      coins: 120,
      gems: 15,
      streakFreezeCount: 0,
      doubleCoinsCount: 1,
      fiftyFiftyCount: 1,
      secondChanceCount: 1,
      grammarHintCount: 1,
      activeStudyDates: ["2026-12-30"],
      frozenDates: [],
      lastDailyBonusDate: "",
      dailyClaimDates: {},
      uiClickSoundEnabled: true,
      quizRewardSoundEnabled: true,
      visualAnimationsEnabled: true,
      hapticFeedbackEnabled: true,
      createdAt: past,
      updatedAt: past,
    })
  );

  // Partial update allowed (including gamification wallet, boosters, dailyClaimDates, and sound/animation settings)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      displayName: "Alice Updated",
      themeMode: "DARK",
      coins: 180,
      gems: 20,
      hearts: 4,
      streakFreezeCount: 2,
      activeStudyDates: ["2026-12-29", "2026-12-30"],
      lastDailyBonusDate: "2026-12-30",
      dailyClaimDates: {
        daily_bonus: "2026-12-30",
        free_topup_coins: "2026-12-30",
      },
      uiClickSoundEnabled: false,
      quizRewardSoundEnabled: true,
      visualAnimationsEnabled: false,
      hapticFeedbackEnabled: true,
      updatedAt: now,
    })
  );

  // Invalid package key in dailyClaimDates denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyClaimDates: {
        unknown_package: "2026-12-30",
      },
      updatedAt: now,
    })
  );

  // Invalid date format in dailyClaimDates denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      dailyClaimDates: {
        free_topup_coins: "30/12/2026",
      },
      updatedAt: now,
    })
  );

  // Invalid type for sound setting denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      uiClickSoundEnabled: "yes",
      updatedAt: now,
    })
  );

  // Hearts > 5 denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      hearts: 6,
      updatedAt: now,
    })
  );

  // StreakFreeze > 2 denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      streakFreezeCount: 3,
      updatedAt: now,
    })
  );

  // Negative coins denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      coins: -10,
      updatedAt: now,
    })
  );

  // Shadow/ghost field denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      role: "admin",
      updatedAt: now,
    })
  );

  // Immutable createdAt denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      createdAt: now,
      updatedAt: now,
    })
  );

  // Future timestamp denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).update({
      updatedAt: new Date(Date.now() + 60000),
    })
  );

  // Cross-user read & write denied
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      displayName: "Hijacked",
      updatedAt: now,
    })
  );
});

test("UnitProgress supports create, partial update, list, and rejects ID field", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const past = new Date(Date.now() - 5000);
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").doc("egi5_u1").set({
      bookId: "egi5",
      unitNumber: 1,
      bestScore: 85,
      lastScore: 85,
      attemptsCount: 1,
      totalQuestions: 14,
      mastered: true,
      lastAttemptAt: past,
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").doc("egi5_u1").update({
      bestScore: 93,
      lastScore: 93,
      attemptsCount: 2,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").get()
  );

  // Extra @DocumentId 'id' rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("unitProgress").doc("egi5_u2").set({
      id: "egi5_u2",
      bookId: "egi5",
      unitNumber: 2,
      bestScore: 70,
      lastScore: 70,
      attemptsCount: 1,
      mastered: false,
      createdAt: past,
      updatedAt: past,
    })
  );

  // Cross-user list denied
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("unitProgress").get()
  );
});

test("QuizAttempt is append-only (create/list/delete ok, update denied)", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizAttempts").doc("att_1").set({
      bookId: "egi5",
      bookTitle: "English Grammar in Use (5th Ed.)",
      unitNumber: 1,
      unitTitle: "Present continuous (I am doing)",
      mode: "UNIT_QUIZ",
      scorePercent: 90,
      correctCount: 9,
      totalQuestions: 10,
      durationSeconds: 180,
      answers: [
        {
          questionId: "egi5_u1_q1",
          prompt: "Please be quiet. I ___ to concentrate.",
          userAnswer: "am trying",
          correctAnswer: "am trying",
          correct: true,
          explanation: "Present continuous untuk tindakan yang sedang berlangsung saat ini.",
          bookReference: "English Grammar in Use (5th Ed.)",
          pageNumber: "hlm. 2",
        },
      ],
      createdAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizAttempts").orderBy("createdAt", "desc").get()
  );

  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizAttempts").doc("att_1").update({
      scorePercent: 100,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizAttempts").doc("att_1").delete()
  );
});

test("VocabularyEntry CRUD works for owner and enforces cross-user isolation & bounds", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const past = new Date(Date.now() - 5000);
  const now = new Date(Date.now() - 1000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("vocabulary").doc("voc_1").set({
      wordOrPhrase: "concentrate",
      translationId: "berkonsentrasi / memusatkan pikiran",
      contextSentence: "Please be quiet. I am trying to concentrate.",
      grammarNote: "Kata kerja (verb), sering diikuti 'on' + noun/V-ing.",
      partOfSpeech: "verb",
      bookId: "egi5",
      bookTitle: "English Grammar in Use (5th Ed.)",
      unitNumber: 1,
      source: "OFFLINE_DICT",
      mastered: false,
      correctStreak: 0,
      createdAt: past,
      updatedAt: past,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("vocabulary").doc("voc_1").update({
      mastered: true,
      correctStreak: 3,
      updatedAt: now,
    })
  );

  // Invalid source enum denied
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("vocabulary").doc("voc_2").set({
      wordOrPhrase: "attempt",
      translationId: "usaha",
      contextSentence: "",
      bookId: "egi5",
      bookTitle: "English Grammar in Use (5th Ed.)",
      unitNumber: 1,
      source: "INVALID_SOURCE",
      mastered: false,
      correctStreak: 0,
      createdAt: past,
      updatedAt: past,
    })
  );

  // Cross-user access denied
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("vocabulary").doc("voc_1").get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("vocabulary").doc("voc_1").delete()
  );
});
