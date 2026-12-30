package com.guild.glory.updated.dbs3.engine;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class TargetEngineBridge {
    public static final int $stable = 8;
    public static final p1.C0696F Companion = null;
    private static final java.lang.String DATA_DIR = "oppy_core";
    private static final long DEAD_SQUAD_GRACE_MS = 20000;
    private static final java.lang.String DEFAULT_SETTINGS_JSON = "{\"requeue_delay_seconds\":3.0,\"match_timeout_seconds\":1380,\"auto_accept_friends\":true,\"early_requeue_on_death\":true,\"cs_zone_follow\":true,\"cs_homer_skill\":true,\"cs_passthrough\":true,\"cs_enemy_orbit\":false,\"cs_enable_jump\":false,\"br_plane_unfollow\":true,\"br_passthrough\":true,\"br_zone_follow\":false,\"br_homer_skill\":true,\"br_enemy_orbit\":true,\"br_enable_jump\":false}";
    private static final long ENGINE_DOWN_GRACE_MS = 15000;
    private static final long HEALTHY_RESET_MS = 120000;
    private static final long HONOR_REFRESH_INTERVAL_MS = 60000;
    private static final long HONOR_REFRESH_TIMEOUT_MS = 30000;
    private static final long HONOR_RETRY_MS = 15000;
    public static final java.lang.String MODE_BR_CLASSIC = "BR_CLASSIC";
    public static final java.lang.String MODE_BR_RANK = "BR_RANK";
    private static final long[] RECOVERY_BACKOFF_MS = null;
    private static final long RECOVERY_FORCE_STOP_MS = 1500000;
    private static final java.lang.String TAG = "TargetEngineBridge";
    private static volatile com.guild.glory.updated.dbs3.engine.TargetEngineBridge instance;
    private final java.io.File accountsFile;
    private java.lang.String activeMode;
    private final android.content.Context appContext;
    private final java.util.HashMap<java.lang.Integer, java.lang.Long> deadSquadSince;
    private final java.util.concurrent.ExecutorService executor;
    private long healthySince;
    private final java.util.HashMap<java.lang.String, java.lang.Integer> honorCache;
    private final java.io.File honorCacheFile;
    private long honorNextRefreshAt;
    private boolean honorRefreshActive;
    private long honorRefreshDeadline;
    private boolean initAttempted;
    private volatile java.lang.String lastError;
    private java.util.List<p1.C0697G> lastV9Accounts;
    private java.lang.String lastV9Signature;
    private boolean nativeAccountsSynced;
    private volatile boolean ready;
    private int recoveryAttempts;
    private final s1.j recoveryLogs;
    private long recoveryNextAllowedAt;
    private long recoveryStopStartedAt;
    private boolean recoveryStopping;
    private long sessionStartedAt;
    private java.util.Map<java.lang.String, p1.C0701a> targetFields;

    static {
            p1.F r0 = new p1.F
            r0.<init>()
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge.Companion = r0
            r0 = 4
            long[] r0 = new long[r0]
            r0 = {x0010: FILL_ARRAY_DATA  , data: [15000, 30000, 60000, 120000} // fill-array
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge.RECOVERY_BACKOFF_MS = r0
            return
    }

    private TargetEngineBridge(android.content.Context r5) {
            r4 = this;
            r4.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r4.executor = r0
            android.content.Context r5 = r5.getApplicationContext()
            r4.appContext = r5
            java.io.File r1 = new java.io.File
            java.io.File r2 = r5.getFilesDir()
            java.lang.String r3 = "accounts.json"
            r1.<init>(r2, r3)
            r4.accountsFile = r1
            java.io.File r1 = new java.io.File
            java.io.File r5 = r5.getFilesDir()
            java.lang.String r2 = "honor_cache.json"
            r1.<init>(r5, r2)
            r4.honorCacheFile = r1
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.honorCache = r5
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            r4.targetFields = r5
            s1.t r5 = s1.t.f7169d
            r4.lastV9Accounts = r5
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r4.deadSquadSince = r5
            s1.j r5 = new s1.j
            r5.<init>()
            r4.recoveryLogs = r5
            r4.loadHonorCacheLocked()
            p1.C r5 = new p1.C
            r1 = 1
            r5.<init>(r4, r1)
            r0.execute(r5)
            return
    }

    public /* synthetic */ TargetEngineBridge(android.content.Context r1, D1.f r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private static final void _init_$lambda$0(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0) {
            r0.ensureInitializedLocked()
            return
    }

    public static /* synthetic */ void a(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0) {
            requestHonorRefresh$lambda$18(r0)
            return
    }

    public static final /* synthetic */ com.guild.glory.updated.dbs3.engine.TargetEngineBridge access$getInstance$cp() {
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.instance
            return r0
    }

    public static final /* synthetic */ void access$setInstance$cp(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0) {
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge.instance = r0
            return
    }

    private final java.lang.String accountSignature(java.util.List<p1.C0697G> r7) {
            r6 = this;
            o1.S r4 = new o1.S
            r0 = 2
            r4.<init>(r0)
            r2 = 0
            r3 = 0
            java.lang.String r1 = "\u0001"
            r5 = 30
            r0 = r7
            java.lang.String r7 = s1.l.U(r0, r1, r2, r3, r4, r5)
            return r7
    }

    private static final java.lang.CharSequence accountSignature$lambda$16(p1.C0697G r3) {
            java.lang.String r0 = "it"
            D1.i.e(r3, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f5926a
            r0.append(r1)
            java.lang.String r1 = "\u0002"
            r0.append(r1)
            java.lang.String r2 = r3.f5927b
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = r3.f5928c
            r0.append(r2)
            r0.append(r1)
            java.lang.String r3 = r3.f5929d
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    private final java.lang.String accountsJson(java.util.List<p1.C0697G> r7) {
            r6 = this;
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.util.Iterator r7 = r7.iterator()
        L9:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L83
            java.lang.Object r1 = r7.next()
            p1.G r1 = (p1.C0697G) r1
            java.util.Map<java.lang.String, p1.a> r2 = r6.targetFields
            java.lang.String r3 = r1.f5926a
            java.lang.Object r2 = r2.get(r3)
            p1.a r2 = (p1.C0701a) r2
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r4 = "uid"
            java.lang.String r5 = r1.f5926a
            r3.put(r4, r5)
            java.lang.String r4 = "pass"
            java.lang.String r5 = r1.f5927b
            r3.put(r4, r5)
            java.lang.String r4 = "name"
            java.lang.String r5 = r1.f5928c
            r3.put(r4, r5)
            java.lang.String r4 = "region"
            java.lang.String r1 = r1.f5929d
            r3.put(r4, r1)
            if (r2 == 0) goto L46
            java.lang.Long r1 = r2.f5967g
            if (r1 != 0) goto L48
        L46:
            java.lang.Object r1 = org.json.JSONObject.NULL
        L48:
            java.lang.String r4 = "ingame_id"
            r3.put(r4, r1)
            if (r2 == 0) goto L52
            boolean r1 = r2.f5968h
            goto L53
        L52:
            r1 = 1
        L53:
            java.lang.String r4 = "enabled"
            r3.put(r4, r1)
            if (r2 == 0) goto L5e
            java.lang.Integer r1 = r2.f5964d
            if (r1 != 0) goto L60
        L5e:
            java.lang.Object r1 = org.json.JSONObject.NULL
        L60:
            java.lang.String r4 = "honor_score"
            r3.put(r4, r1)
            if (r2 == 0) goto L6b
            java.lang.Integer r1 = r2.f5965e
            if (r1 != 0) goto L6d
        L6b:
            java.lang.Object r1 = org.json.JSONObject.NULL
        L6d:
            java.lang.String r4 = "br_rank"
            r3.put(r4, r1)
            if (r2 == 0) goto L78
            java.lang.Integer r1 = r2.f5966f
            if (r1 != 0) goto L7a
        L78:
            java.lang.Object r1 = org.json.JSONObject.NULL
        L7a:
            java.lang.String r2 = "level"
            r3.put(r2, r1)
            r0.put(r3)
            goto L9
        L83:
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "toString(...)"
            D1.i.d(r7, r0)
            return r7
    }

    private final void addRecoveryLogLocked(java.lang.String r5) {
            r4 = this;
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "HH:mm:ss"
            java.util.Locale r2 = java.util.Locale.US
            r0.<init>(r1, r2)
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            java.lang.String r0 = r0.format(r1)
            s1.j r1 = r4.recoveryLogs
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "["
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = "] "
            r2.append(r0)
            r2.append(r5)
            java.lang.String r5 = r2.toString()
            r1.addLast(r5)
        L2d:
            s1.j r5 = r4.recoveryLogs
            int r5 = r5.a()
            r0 = 8
            if (r5 <= r0) goto L3d
            s1.j r5 = r4.recoveryLogs
            r5.removeFirst()
            goto L2d
        L3d:
            return
    }

    public static /* synthetic */ java.lang.CharSequence b(p1.C0697G r0) {
            java.lang.CharSequence r0 = accountSignature$lambda$16(r0)
            return r0
    }

    private final boolean beginRecoveryLocked(java.lang.String r5, long r6, boolean r8) {
            r4 = this;
            int r0 = r4.recoveryAttempts
            int r1 = r0 + 1
            r4.recoveryAttempts = r1
            long[] r1 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.RECOVERY_BACKOFF_MS
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            if (r0 <= r2) goto Le
            r0 = r2
        Le:
            r0 = r1[r0]
            long r0 = r0 + r6
            r4.recoveryNextAllowedAt = r0
            java.util.HashMap<java.lang.Integer, java.lang.Long> r0 = r4.deadSquadSince
            r0.clear()
            r0 = 0
            r4.healthySince = r0
            r0 = 0
            if (r8 == 0) goto L26
            r4.recoveryStopping = r0
            boolean r5 = r4.restartRecoveredLocked(r5, r6)
            return r5
        L26:
            r4.recoveryStopping = r3
            r4.recoveryStopStartedAt = r6
            com.mroppy.guildglory.core.NativeCore.stopMatches(r0, r0)     // Catch: java.lang.Throwable -> L2e
            goto L39
        L2e:
            r5 = move-exception
            java.lang.String r6 = "TargetEngineBridge"
            java.lang.String r7 = "auto-reconnect stop failed"
            android.util.Log.w(r6, r7, r5)
            com.mroppy.guildglory.core.NativeCore.stopMatches(r0, r3)     // Catch: java.lang.Throwable -> L39
        L39:
            return r0
    }

    public static /* synthetic */ p1.C0698H c(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0, boolean r1, boolean r2) {
            p1.H r0 = poll$lambda$29(r0, r1, r2)
            return r0
    }

    private final void cancelHonorRefreshLocked() {
            r2 = this;
            r0 = 0
            r2.honorRefreshActive = r0
            r0 = 0
            r2.honorRefreshDeadline = r0
            r2.honorNextRefreshAt = r0
            return
    }

    private final void cancelRecoveryLocked() {
            r3 = this;
            r0 = 0
            r3.activeMode = r0
            r0 = 0
            r3.recoveryStopping = r0
            r1 = 0
            r3.recoveryStopStartedAt = r1
            r3.recoveryAttempts = r0
            r3.recoveryNextAllowedAt = r1
            r3.healthySince = r1
            java.util.HashMap<java.lang.Integer, java.lang.Long> r0 = r3.deadSquadSince
            r0.clear()
            return
    }

    private static final void clearLogs$lambda$40(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r3) {
            boolean r0 = r3.ready
            if (r0 != 0) goto L5
            return
        L5:
            com.mroppy.guildglory.core.NativeCore.clearConsole()     // Catch: java.lang.Throwable -> L9
            goto L11
        L9:
            r0 = move-exception
            java.lang.String r1 = "TargetEngineBridge"
            java.lang.String r2 = "clearConsole failed"
            android.util.Log.w(r1, r2, r0)
        L11:
            s1.j r3 = r3.recoveryLogs
            r3.clear()
            return
    }

    private final void copyBundledLicenseLocked(java.io.File r4) {
            r3 = this;
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = ".oppy_lic.dat"
            r0.<init>(r4, r1)     // Catch: java.lang.Throwable -> L2c
            android.content.Context r4 = r3.appContext     // Catch: java.lang.Throwable -> L2c
            android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r1 = "oppy_lic.dat"
            java.io.InputStream r4 = r4.open(r1)     // Catch: java.lang.Throwable -> L2c
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L2e
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L2e
            D1.i.b(r4)     // Catch: java.lang.Throwable -> L30
            r2 = 8192(0x2000, float:1.148E-41)
            i0.c.l(r4, r1, r2)     // Catch: java.lang.Throwable -> L30
            r2 = 0
            F1.a.t(r1, r2)     // Catch: java.lang.Throwable -> L2e
            F1.a.t(r4, r2)     // Catch: java.lang.Throwable -> L2c
            r4 = 1
            r0.setReadable(r4, r4)     // Catch: java.lang.Throwable -> L2c
            goto L44
        L2c:
            r4 = move-exception
            goto L3d
        L2e:
            r0 = move-exception
            goto L37
        L30:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L32
        L32:
            r2 = move-exception
            F1.a.t(r1, r0)     // Catch: java.lang.Throwable -> L2e
            throw r2     // Catch: java.lang.Throwable -> L2e
        L37:
            throw r0     // Catch: java.lang.Throwable -> L38
        L38:
            r1 = move-exception
            F1.a.t(r4, r0)     // Catch: java.lang.Throwable -> L2c
            throw r1     // Catch: java.lang.Throwable -> L2c
        L3d:
            java.lang.String r0 = "TargetEngineBridge"
            java.lang.String r1 = "license asset copy failed"
            android.util.Log.w(r0, r1, r4)
        L44:
            return
    }

    public static /* synthetic */ void d(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0) {
            clearLogs$lambda$40(r0)
            return
    }

    public static /* synthetic */ java.lang.String e(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0, java.util.List r1) {
            java.lang.String r0 = importAccounts$lambda$57(r0, r1)
            return r0
    }

    private final boolean ensureInitializedLocked() {
            r11 = this;
            java.lang.String r0 = "OK"
            java.lang.String r1 = "TargetEngineBridge"
            java.lang.String r2 = "Target engine init failed: "
            boolean r3 = r11.initAttempted
            if (r3 == 0) goto Ld
            boolean r0 = r11.ready
            return r0
        Ld:
            r3 = 1
            r11.initAttempted = r3
            r4 = 0
            java.io.File r5 = new java.io.File     // Catch: java.lang.Throwable -> L7a
            android.content.Context r6 = r11.appContext     // Catch: java.lang.Throwable -> L7a
            java.io.File r6 = r6.getFilesDir()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r7 = "oppy_core"
            r5.<init>(r6, r7)     // Catch: java.lang.Throwable -> L7a
            r5.mkdirs()     // Catch: java.lang.Throwable -> L7a
            r11.copyBundledLicenseLocked(r5)     // Catch: java.lang.Throwable -> L7a
            r6 = 0
            android.content.Context r7 = r11.appContext     // Catch: java.lang.Throwable -> L3c
            android.content.res.AssetManager r7 = r7.getAssets()     // Catch: java.lang.Throwable -> L3c
            java.lang.String r8 = "target_cert.der"
            java.io.InputStream r7 = r7.open(r8)     // Catch: java.lang.Throwable -> L3c
            D1.i.b(r7)     // Catch: java.lang.Throwable -> L3e
            byte[] r8 = i0.c.D(r7)     // Catch: java.lang.Throwable -> L3e
            F1.a.t(r7, r6)     // Catch: java.lang.Throwable -> L3c
            goto L4c
        L3c:
            r7 = move-exception
            goto L45
        L3e:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L40
        L40:
            r9 = move-exception
            F1.a.t(r7, r8)     // Catch: java.lang.Throwable -> L3c
            throw r9     // Catch: java.lang.Throwable -> L3c
        L45:
            java.lang.String r8 = "target cert asset missing"
            android.util.Log.e(r1, r8, r7)     // Catch: java.lang.Throwable -> L7a
            byte[] r8 = new byte[r4]     // Catch: java.lang.Throwable -> L7a
        L4c:
            com.guild.glory.updated.dbs3.engine.EngineSpoofContext r7 = new com.guild.glory.updated.dbs3.engine.EngineSpoofContext     // Catch: java.lang.Throwable -> L7a
            android.content.Context r9 = r11.appContext     // Catch: java.lang.Throwable -> L7a
            java.lang.String r10 = "appContext"
            D1.i.d(r9, r10)     // Catch: java.lang.Throwable -> L7a
            r7.<init>(r9, r8)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r5 = r5.getAbsolutePath()     // Catch: java.lang.Throwable -> L7a
            java.lang.String r5 = com.mroppy.guildglory.core.NativeCore.init(r7, r5)     // Catch: java.lang.Throwable -> L7a
            boolean r7 = D1.i.a(r5, r0)     // Catch: java.lang.Throwable -> L7a
            if (r7 != 0) goto L7c
            D1.i.b(r5)     // Catch: java.lang.Throwable -> L7a
            boolean r0 = L1.n.o0(r5, r0, r4)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L70
            goto L7c
        L70:
            r11.ready = r4     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = r2.concat(r5)     // Catch: java.lang.Throwable -> L7a
            r11.lastError = r0     // Catch: java.lang.Throwable -> L7a
            r3 = r4
            goto Lb9
        L7a:
            r0 = move-exception
            goto Lbb
        L7c:
            r11.ready = r3     // Catch: java.lang.Throwable -> L7a
            r11.lastError = r6     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = "MR. OPPY"
            com.mroppy.guildglory.core.NativeCore.verifyCredit(r0)     // Catch: java.lang.Throwable -> L86
            goto L8c
        L86:
            r0 = move-exception
            java.lang.String r2 = "verifyCredit failed"
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L7a
        L8c:
            com.mroppy.guildglory.core.NativeCore.checkSavedLicense()     // Catch: java.lang.Throwable -> L90
            goto L96
        L90:
            r0 = move-exception
            java.lang.String r2 = "checkSavedLicense failed"
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L7a
        L96:
            java.lang.String r0 = "{\"requeue_delay_seconds\":3.0,\"match_timeout_seconds\":1380,\"auto_accept_friends\":true,\"early_requeue_on_death\":true,\"cs_zone_follow\":true,\"cs_homer_skill\":true,\"cs_passthrough\":true,\"cs_enemy_orbit\":false,\"cs_enable_jump\":false,\"br_plane_unfollow\":true,\"br_passthrough\":true,\"br_zone_follow\":false,\"br_homer_skill\":true,\"br_enemy_orbit\":true,\"br_enable_jump\":false}"
            com.mroppy.guildglory.core.NativeCore.updateSettingsJson(r0)     // Catch: java.lang.Throwable -> L9c
            goto La2
        L9c:
            r0 = move-exception
            java.lang.String r2 = "updateSettingsJson failed"
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L7a
        La2:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r2 = com.mroppy.guildglory.core.NativeCore.getSnapshot()     // Catch: java.lang.Throwable -> Lb3
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lb3
            java.util.List r0 = r11.parseNativeAccounts(r0)     // Catch: java.lang.Throwable -> Lb3
            r11.recordTargetFields(r0)     // Catch: java.lang.Throwable -> Lb3
            goto Lb9
        Lb3:
            r0 = move-exception
            java.lang.String r2 = "initial snapshot parse failed"
            android.util.Log.w(r1, r2, r0)     // Catch: java.lang.Throwable -> L7a
        Lb9:
            r4 = r3
            goto Ld8
        Lbb:
            r11.ready = r4
            java.lang.String r2 = r0.getMessage()
            if (r2 != 0) goto Lcb
            java.lang.Class r2 = r0.getClass()
            java.lang.String r2 = r2.getSimpleName()
        Lcb:
            java.lang.String r3 = "Target engine unavailable: "
            java.lang.String r2 = r3.concat(r2)
            r11.lastError = r2
            java.lang.String r2 = "Native init failed"
            android.util.Log.e(r1, r2, r0)
        Ld8:
            return r4
    }

    private static final java.lang.String exportAccounts$lambda$46(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r9, java.io.File r10) {
            boolean r0 = r9.ensureInitializedLocked()
            if (r0 != 0) goto Ld
            java.lang.String r9 = r9.lastError
            if (r9 != 0) goto Lc
            java.lang.String r9 = "Engine not ready"
        Lc:
            return r9
        Ld:
            java.util.List r0 = r9.readV9AccountsLocked()
            r1 = 0
            if (r0 == 0) goto L1e
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L1b
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 != 0) goto L20
        L1e:
            java.util.List<p1.G> r0 = r9.lastV9Accounts
        L20:
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L29
            java.lang.String r9 = "No accounts to export"
            return r9
        L29:
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L32:
            boolean r3 = r0.hasNext()
            r4 = 1
            if (r3 == 0) goto Ld5
            java.lang.Object r3 = r0.next()
            p1.G r3 = (p1.C0697G) r3
            java.util.Map<java.lang.String, p1.a> r5 = r9.targetFields
            java.lang.String r6 = r3.f5926a
            java.lang.Object r5 = r5.get(r6)
            p1.a r5 = (p1.C0701a) r5
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.lang.String r7 = r3.f5926a
            java.lang.String r8 = "uid"
            r6.put(r8, r7)
            java.lang.String r7 = r3.f5927b
            java.lang.String r8 = "password"
            r6.put(r8, r7)
            java.lang.String r7 = r3.f5928c
            boolean r8 = L1.g.v0(r7)
            if (r8 == 0) goto L6c
            if (r5 == 0) goto L6a
            java.lang.String r7 = r5.f5962b
            if (r7 != 0) goto L6c
        L6a:
            java.lang.String r7 = "Guest"
        L6c:
            java.lang.String r8 = "name"
            r6.put(r8, r7)
            java.lang.String r7 = r3.f5929d
            boolean r8 = L1.g.v0(r7)
            if (r8 == 0) goto L81
            if (r5 == 0) goto L7f
            java.lang.String r7 = r5.f5963c
            if (r7 != 0) goto L81
        L7f:
            java.lang.String r7 = "IND"
        L81:
            java.lang.String r8 = "region"
            r6.put(r8, r7)
            if (r5 == 0) goto L8c
            java.lang.Integer r7 = r5.f5964d
            if (r7 != 0) goto L97
        L8c:
            java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r9.honorCache
            java.lang.String r3 = r3.f5926a
            java.lang.Object r3 = r7.get(r3)
            r7 = r3
            java.lang.Integer r7 = (java.lang.Integer) r7
        L97:
            if (r7 != 0) goto L9b
            java.lang.Object r7 = org.json.JSONObject.NULL
        L9b:
            java.lang.String r3 = "honor_score"
            r6.put(r3, r7)
            if (r5 == 0) goto La6
            java.lang.Integer r3 = r5.f5965e
            if (r3 != 0) goto La8
        La6:
            java.lang.Object r3 = org.json.JSONObject.NULL
        La8:
            java.lang.String r7 = "br_rank"
            r6.put(r7, r3)
            if (r5 == 0) goto Lb3
            java.lang.Integer r3 = r5.f5966f
            if (r3 != 0) goto Lb5
        Lb3:
            java.lang.Object r3 = org.json.JSONObject.NULL
        Lb5:
            java.lang.String r7 = "level"
            r6.put(r7, r3)
            if (r5 == 0) goto Lc0
            java.lang.Long r3 = r5.f5967g
            if (r3 != 0) goto Lc2
        Lc0:
            java.lang.Object r3 = org.json.JSONObject.NULL
        Lc2:
            java.lang.String r7 = "ingame_id"
            r6.put(r7, r3)
            if (r5 == 0) goto Lcb
            boolean r4 = r5.f5968h
        Lcb:
            java.lang.String r3 = "enabled"
            r6.put(r3, r4)
            r2.put(r6)
            goto L32
        Ld5:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r3 = "format"
            java.lang.String r5 = "dbs_accounts"
            r0.put(r3, r5)
            java.lang.String r3 = "version"
            r0.put(r3, r4)
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.lang.String r4 = "yyyy-MM-dd'T'HH:mm:ssZ"
            java.util.Locale r5 = java.util.Locale.US
            r3.<init>(r4, r5)
            java.util.Date r4 = new java.util.Date
            r4.<init>()
            java.lang.String r3 = r3.format(r4)
            java.lang.String r4 = "exported_at"
            r0.put(r4, r3)
            java.lang.String r3 = "accounts"
            r0.put(r3, r2)
            java.io.File r2 = r10.getParentFile()     // Catch: java.lang.Throwable -> L112
            if (r2 == 0) goto L114
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L112
            if (r3 != 0) goto L114
            r2.mkdirs()     // Catch: java.lang.Throwable -> L112
            goto L114
        L112:
            r10 = move-exception
            goto L187
        L114:
            java.lang.String r3 = ".tmp"
            if (r2 == 0) goto L131
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L112
            java.lang.String r5 = r10.getName()     // Catch: java.lang.Throwable -> L112
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L112
            r6.<init>()     // Catch: java.lang.Throwable -> L112
            r6.append(r5)     // Catch: java.lang.Throwable -> L112
            r6.append(r3)     // Catch: java.lang.Throwable -> L112
            java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L112
            r4.<init>(r2, r3)     // Catch: java.lang.Throwable -> L112
            goto L149
        L131:
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L112
            java.lang.String r2 = r10.getAbsolutePath()     // Catch: java.lang.Throwable -> L112
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L112
            r5.<init>()     // Catch: java.lang.Throwable -> L112
            r5.append(r2)     // Catch: java.lang.Throwable -> L112
            r5.append(r3)     // Catch: java.lang.Throwable -> L112
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L112
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L112
        L149:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L112
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L112
            r3 = 2
            java.lang.String r0 = r0.toString(r3)     // Catch: java.lang.Throwable -> L180
            java.lang.String r3 = "toString(...)"
            D1.i.d(r0, r3)     // Catch: java.lang.Throwable -> L180
            java.nio.charset.Charset r3 = L1.a.f1926a     // Catch: java.lang.Throwable -> L180
            byte[] r0 = r0.getBytes(r3)     // Catch: java.lang.Throwable -> L180
            java.lang.String r3 = "getBytes(...)"
            D1.i.d(r0, r3)     // Catch: java.lang.Throwable -> L180
            r2.write(r0)     // Catch: java.lang.Throwable -> L180
            r2.flush()     // Catch: java.lang.Throwable -> L180
            java.io.FileDescriptor r0 = r2.getFD()     // Catch: java.lang.Throwable -> L170
            r0.sync()     // Catch: java.lang.Throwable -> L170
        L170:
            F1.a.t(r2, r1)     // Catch: java.lang.Throwable -> L112
            boolean r0 = r4.renameTo(r10)     // Catch: java.lang.Throwable -> L112
            if (r0 != 0) goto L19f
            B1.k.P(r4, r10)     // Catch: java.lang.Throwable -> L112
            r4.delete()     // Catch: java.lang.Throwable -> L112
            goto L19f
        L180:
            r10 = move-exception
            throw r10     // Catch: java.lang.Throwable -> L182
        L182:
            r0 = move-exception
            F1.a.t(r2, r10)     // Catch: java.lang.Throwable -> L112
            throw r0     // Catch: java.lang.Throwable -> L112
        L187:
            java.lang.String r0 = r10.getMessage()
            if (r0 != 0) goto L195
            java.lang.Class r10 = r10.getClass()
            java.lang.String r0 = r10.getSimpleName()
        L195:
            java.lang.String r10 = "Export failed: "
            java.lang.String r10 = r10.concat(r0)
            r9.lastError = r10
            java.lang.String r1 = r9.lastError
        L19f:
            return r1
    }

    public static /* synthetic */ java.lang.Boolean f(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0, java.lang.String r1) {
            java.lang.Boolean r0 = start$lambda$38(r0, r1)
            return r0
    }

    public static /* synthetic */ void g(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0) {
            _init_$lambda$0(r0)
            return
    }

    public static /* synthetic */ void h(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0, boolean r1) {
            submitStop$lambda$39(r0, r1)
            return
    }

    private final boolean handleAutoRecoveryLocked(p1.C0698H r11, long r12) {
            r10 = this;
            java.lang.String r0 = r10.activeMode
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r2 = r10.recoveryStopping
            r3 = 1
            r4 = 15000(0x3a98, double:7.411E-320)
            if (r2 == 0) goto L39
            boolean r2 = r11.f5931b
            if (r2 != 0) goto L16
            boolean r11 = r10.restartRecoveredLocked(r0, r12)
            return r11
        L16:
            boolean r11 = r11.f5932c
            if (r11 != 0) goto L22
            long r6 = r10.recoveryStopStartedAt
            long r6 = r12 - r6
            int r11 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r11 >= 0) goto L2c
        L22:
            long r4 = r10.recoveryStopStartedAt
            long r12 = r12 - r4
            r4 = 1500000(0x16e360, double:7.410985E-318)
            int r11 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r11 < 0) goto L38
        L2c:
            com.mroppy.guildglory.core.NativeCore.stopMatches(r1, r3)     // Catch: java.lang.Throwable -> L30
            goto L38
        L30:
            r11 = move-exception
            java.lang.String r12 = "TargetEngineBridge"
            java.lang.String r13 = "auto-reconnect force stop failed"
            android.util.Log.w(r12, r13, r11)
        L38:
            return r1
        L39:
            boolean r2 = r11.f5931b
            java.util.List r6 = r11.f5940k
            boolean r11 = r11.f5932c
            if (r2 != 0) goto Le3
            if (r11 == 0) goto L44
            return r1
        L44:
            long r7 = r10.sessionStartedAt
            long r7 = r12 - r7
            int r11 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r11 >= 0) goto L4d
            return r1
        L4d:
            long r4 = r10.recoveryNextAllowedAt
            int r11 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r11 >= 0) goto L54
            return r1
        L54:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r1 = r6.iterator()
        L5d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7a
            java.lang.Object r2 = r1.next()
            r4 = r2
            p1.I r4 = (p1.C0699I) r4
            boolean r5 = r4.f5945c
            if (r5 == 0) goto L5d
            boolean r5 = r4.f5946d
            if (r5 != 0) goto L5d
            boolean r4 = r4.f5947e
            if (r4 != 0) goto L5d
            r11.add(r2)
            goto L5d
        L7a:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = s1.n.K(r11)
            r1.<init>(r2)
            java.util.Iterator r11 = r11.iterator()
        L87:
            boolean r2 = r11.hasNext()
            if (r2 == 0) goto L9d
            java.lang.Object r2 = r11.next()
            p1.I r2 = (p1.C0699I) r2
            int r2 = r2.f5943a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.add(r2)
            goto L87
        L9d:
            java.util.List r4 = s1.l.a0(r1)
            boolean r11 = r4.isEmpty()
            if (r11 != 0) goto Lc6
            r7 = 0
            r8 = 0
            java.lang.String r5 = ", "
            r6 = 0
            r9 = 62
            java.lang.String r11 = s1.l.U(r4, r5, r6, r7, r8, r9)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Group "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r11 = " offline"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            goto Lc8
        Lc6:
            java.lang.String r11 = "Engine stopped"
        Lc8:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Auto-reconnect: "
            r1.<init>(r2)
            r1.append(r11)
            java.lang.String r11 = " · relaunching"
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r10.addRecoveryLogLocked(r11)
            boolean r11 = r10.beginRecoveryLocked(r0, r12, r3)
            return r11
        Le3:
            if (r11 == 0) goto Le6
            return r1
        Le6:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r2 = r6.iterator()
        Lef:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L10c
            java.lang.Object r3 = r2.next()
            r4 = r3
            p1.I r4 = (p1.C0699I) r4
            boolean r5 = r4.f5945c
            if (r5 == 0) goto Lef
            java.util.ArrayList r4 = r4.f5951i
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto Lef
            r11.add(r3)
            goto Lef
        L10c:
            boolean r2 = r11.isEmpty()
            if (r2 == 0) goto L113
            return r1
        L113:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r11 = r11.iterator()
        L11c:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L135
            java.lang.Object r3 = r11.next()
            r4 = r3
            p1.I r4 = (p1.C0699I) r4
            boolean r5 = r4.f5946d
            if (r5 != 0) goto L11c
            boolean r4 = r4.f5947e
            if (r4 != 0) goto L11c
            r2.add(r3)
            goto L11c
        L135:
            java.util.ArrayList r11 = new java.util.ArrayList
            int r3 = s1.n.K(r2)
            r11.<init>(r3)
            java.util.Iterator r3 = r2.iterator()
        L142:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L158
            java.lang.Object r4 = r3.next()
            p1.I r4 = (p1.C0699I) r4
            int r4 = r4.f5943a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r11.add(r4)
            goto L142
        L158:
            java.util.Set r11 = s1.l.f0(r11)
            java.util.HashMap<java.lang.Integer, java.lang.Long> r3 = r10.deadSquadSince
            java.util.Set r3 = r3.keySet()
            java.util.Iterator r3 = r3.iterator()
        L166:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L17a
            java.lang.Object r4 = r3.next()
            boolean r4 = r11.contains(r4)
            if (r4 != 0) goto L166
            r3.remove()
            goto L166
        L17a:
            boolean r11 = r2.isEmpty()
            r3 = 0
            if (r11 == 0) goto L199
            long r5 = r10.healthySince
            int r11 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r11 != 0) goto L18a
            r10.healthySince = r12
        L18a:
            long r5 = r10.healthySince
            long r12 = r12 - r5
            r5 = 120000(0x1d4c0, double:5.9288E-319)
            int r11 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r11 < 0) goto L198
            r10.recoveryAttempts = r1
            r10.recoveryNextAllowedAt = r3
        L198:
            return r1
        L199:
            r10.healthySince = r3
            java.util.Iterator r11 = r2.iterator()
        L19f:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L1c9
            java.lang.Object r3 = r11.next()
            p1.I r3 = (p1.C0699I) r3
            java.util.HashMap<java.lang.Integer, java.lang.Long> r4 = r10.deadSquadSince
            int r5 = r3.f5943a
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r4 = r4.containsKey(r5)
            if (r4 != 0) goto L19f
            java.lang.Long r4 = java.lang.Long.valueOf(r12)
            java.util.HashMap<java.lang.Integer, java.lang.Long> r5 = r10.deadSquadSince
            int r3 = r3.f5943a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.put(r3, r4)
            goto L19f
        L1c9:
            java.util.HashMap<java.lang.Integer, java.lang.Long> r11 = r10.deadSquadSince
            java.util.Collection r11 = r11.values()
            java.lang.String r3 = "<get-values>(...)"
            D1.i.d(r11, r3)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.lang.Comparable r11 = s1.l.X(r11)
            java.lang.Long r11 = (java.lang.Long) r11
            if (r11 == 0) goto L1e3
            long r3 = r11.longValue()
            goto L1e4
        L1e3:
            r3 = r12
        L1e4:
            long r3 = r12 - r3
            r5 = 20000(0x4e20, double:9.8813E-320)
            int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r11 >= 0) goto L1ed
            return r1
        L1ed:
            long r3 = r10.recoveryNextAllowedAt
            int r11 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r11 >= 0) goto L1f4
            return r1
        L1f4:
            java.util.ArrayList r11 = new java.util.ArrayList
            int r3 = s1.n.K(r2)
            r11.<init>(r3)
            java.util.Iterator r2 = r2.iterator()
        L201:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L217
            java.lang.Object r3 = r2.next()
            p1.I r3 = (p1.C0699I) r3
            int r3 = r3.f5943a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r11.add(r3)
            goto L201
        L217:
            java.util.List r4 = s1.l.a0(r11)
            r7 = 0
            r8 = 0
            java.lang.String r5 = ", "
            r6 = 0
            r9 = 62
            java.lang.String r11 = s1.l.U(r4, r5, r6, r7, r8, r9)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Auto-reconnect: Group "
            r2.<init>(r3)
            r2.append(r11)
            java.lang.String r11 = " offline · reconnecting"
            r2.append(r11)
            java.lang.String r11 = r2.toString()
            r10.addRecoveryLogLocked(r11)
            boolean r11 = r10.beginRecoveryLocked(r0, r12, r1)
            return r11
    }

    public static /* synthetic */ java.lang.String i(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0, java.io.File r1) {
            java.lang.String r0 = exportAccounts$lambda$46(r0, r1)
            return r0
    }

    private static final java.lang.String importAccounts$lambda$57(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r20, java.util.List r21) {
            r0 = r20
            boolean r1 = r20.ensureInitializedLocked()
            if (r1 != 0) goto Lf
            java.lang.String r0 = r0.lastError
            if (r0 != 0) goto Le
            java.lang.String r0 = "Engine not ready"
        Le:
            return r0
        Lf:
            java.lang.String r1 = r0.activeMode
            if (r1 == 0) goto L16
            java.lang.String r0 = "Stop the engine before importing accounts"
            return r0
        L16:
            r1 = 0
            r0.honorRefreshActive = r1
            r2 = 0
            r0.honorRefreshDeadline = r2
            r0.honorNextRefreshAt = r2
            r20.cancelRecoveryLocked()
            java.util.List<p1.G> r4 = r0.lastV9Accounts
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = s1.n.K(r4)
            r5.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L31:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L43
            java.lang.Object r6 = r4.next()
            p1.G r6 = (p1.C0697G) r6
            java.lang.String r6 = r6.f5926a
            r5.add(r6)
            goto L31
        L43:
            java.util.Set r4 = s1.l.f0(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = s1.n.K(r21)
            r5.<init>(r6)
            java.util.Iterator r6 = r21.iterator()
        L54:
            boolean r7 = r6.hasNext()
            java.lang.String r8 = "Guest"
            if (r7 == 0) goto Lba
            java.lang.Object r7 = r6.next()
            p1.J r7 = (p1.C0700J) r7
            java.lang.String r9 = r7.f5952a
            java.lang.CharSequence r9 = L1.g.D0(r9)
            java.lang.String r11 = r9.toString()
            java.lang.String r9 = r7.f5953b
            java.lang.CharSequence r9 = L1.g.D0(r9)
            java.lang.String r12 = r9.toString()
            java.lang.String r9 = r7.f5954c
            java.lang.CharSequence r9 = L1.g.D0(r9)
            java.lang.String r9 = r9.toString()
            boolean r10 = L1.g.v0(r9)
            if (r10 == 0) goto L88
            r13 = r8
            goto L89
        L88:
            r13 = r9
        L89:
            java.util.Set r8 = p1.AbstractC0702b.f5969a
            java.lang.String r8 = r7.f5955d
            java.lang.String r14 = p1.AbstractC0702b.b(r8)
            java.lang.Integer r15 = r7.f5956e
            java.lang.Integer r8 = r7.f5957f
            java.lang.Integer r9 = r7.f5958g
            java.lang.Long r10 = r7.f5959h
            boolean r7 = r7.f5960i
            java.lang.String r2 = "uid"
            D1.i.e(r11, r2)
            java.lang.String r2 = "password"
            D1.i.e(r12, r2)
            p1.J r2 = new p1.J
            r3 = r10
            r10 = r2
            r16 = r8
            r17 = r9
            r18 = r3
            r19 = r7
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r5.add(r2)
            r2 = 0
            goto L54
        Lba:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r5.iterator()
        Lc3:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto Le4
            java.lang.Object r5 = r3.next()
            r6 = r5
            p1.J r6 = (p1.C0700J) r6
            java.lang.String r7 = r6.f5952a
            boolean r7 = L1.g.v0(r7)
            if (r7 != 0) goto Lc3
            java.lang.String r6 = r6.f5953b
            boolean r6 = L1.g.v0(r6)
            if (r6 != 0) goto Lc3
            r2.add(r5)
            goto Lc3
        Le4:
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto Led
            java.lang.String r0 = "No valid accounts to import"
            return r0
        Led:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.Iterator r5 = r2.iterator()
        Lf6:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L118
            java.lang.Object r6 = r5.next()
            p1.J r6 = (p1.C0700J) r6
            java.lang.Integer r7 = r6.f5956e
            if (r7 != 0) goto L110
            java.util.HashMap<java.lang.String, java.lang.Integer> r7 = r0.honorCache
            java.lang.String r9 = r6.f5952a
            java.lang.Object r7 = r7.get(r9)
            java.lang.Integer r7 = (java.lang.Integer) r7
        L110:
            if (r7 == 0) goto Lf6
            java.lang.String r6 = r6.f5952a
            r3.put(r6, r7)
            goto Lf6
        L118:
            java.util.HashMap<java.lang.String, java.lang.Integer> r5 = r0.honorCache
            r5.clear()
            java.util.HashMap<java.lang.String, java.lang.Integer> r5 = r0.honorCache
            r5.putAll(r3)
            r20.persistHonorCacheLocked()
            java.util.Map<java.lang.String, p1.a> r3 = r0.targetFields
            r3.clear()
            java.util.Iterator r3 = r2.iterator()
        L12e:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L174
            java.lang.Object r5 = r3.next()
            p1.J r5 = (p1.C0700J) r5
            java.util.Map<java.lang.String, p1.a> r6 = r0.targetFields
            java.lang.String r7 = r5.f5952a
            java.lang.String r9 = r5.f5954c
            boolean r10 = L1.g.v0(r9)
            if (r10 == 0) goto L148
            r11 = r8
            goto L149
        L148:
            r11 = r9
        L149:
            java.lang.String r12 = r5.f5955d
            java.lang.Integer r9 = r5.f5956e
            if (r9 != 0) goto L159
            java.util.HashMap<java.lang.String, java.lang.Integer> r9 = r0.honorCache
            java.lang.String r10 = r5.f5952a
            java.lang.Object r9 = r9.get(r10)
            java.lang.Integer r9 = (java.lang.Integer) r9
        L159:
            r13 = r9
            java.lang.Integer r14 = r5.f5957f
            java.lang.Integer r15 = r5.f5958g
            java.lang.Long r10 = r5.f5959h
            boolean r5 = r5.f5960i
            p1.a r9 = new p1.a
            r21 = r9
            r16 = r10
            r10 = r7
            r17 = r5
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            r5 = r21
            r6.put(r7, r5)
            goto L12e
        L174:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r5 = s1.n.K(r2)
            r3.<init>(r5)
            java.util.Iterator r5 = r2.iterator()
        L181:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L193
            java.lang.Object r6 = r5.next()
            p1.J r6 = (p1.C0700J) r6
            java.lang.String r6 = r6.f5952a
            r3.add(r6)
            goto L181
        L193:
            java.util.Set r3 = s1.l.f0(r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r5 = r3 instanceof java.util.Collection
            r6 = 0
            if (r5 == 0) goto L1aa
            r5 = r3
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L1ab
        L1aa:
            r5 = r6
        L1ab:
            if (r5 == 0) goto L1b7
            int r5 = r5.intValue()
            int r7 = r4.size()
            int r7 = r7 + r5
            goto L1bd
        L1b7:
            int r5 = r4.size()
            int r7 = r5 * 2
        L1bd:
            int r5 = s1.w.L(r7)
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>(r5)
            java.util.Collection r4 = (java.util.Collection) r4
            r7.addAll(r4)
            s1.r.M(r3, r7)
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>(r7)
            java.util.List r3 = s1.l.d0(r3)
            java.util.Iterator r3 = r3.iterator()
        L1db:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L1eb
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            com.mroppy.guildglory.core.NativeCore.clearTokenCache(r4)     // Catch: java.lang.Throwable -> L1db
            goto L1db
        L1eb:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = s1.n.K(r2)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L1f8:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L215
            java.lang.Object r4 = r2.next()
            p1.J r4 = (p1.C0700J) r4
            p1.G r5 = new p1.G
            java.lang.String r7 = r4.f5952a
            java.lang.String r8 = r4.f5953b
            java.lang.String r9 = r4.f5954c
            java.lang.String r4 = r4.f5955d
            r5.<init>(r7, r8, r9, r4)
            r3.add(r5)
            goto L1f8
        L215:
            r0.lastV9Accounts = r3
            r0.lastV9Signature = r6
            r0.nativeAccountsSynced = r1
            r2 = 1
            boolean r2 = r0.syncAccountsLocked(r3, r2)
            if (r2 != 0) goto L229
            java.lang.String r0 = r0.lastError
            if (r0 != 0) goto L228
            java.lang.String r0 = "Could not sync imported accounts"
        L228:
            return r0
        L229:
            r2 = 0
            r0.honorNextRefreshAt = r2
            r0.recoveryAttempts = r1
            r0.recoveryNextAllowedAt = r2
            return r6
    }

    private final void loadHonorCacheLocked() {
            r5 = this;
            java.io.File r0 = r5.honorCacheFile     // Catch: java.lang.Throwable -> L3d
            boolean r0 = r0.isFile()     // Catch: java.lang.Throwable -> L3d
            if (r0 != 0) goto L9
            return
        L9:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L3d
            java.io.File r1 = r5.honorCacheFile     // Catch: java.lang.Throwable -> L3d
            java.nio.charset.Charset r2 = L1.a.f1926a     // Catch: java.lang.Throwable -> L3d
            java.lang.String r1 = B1.k.R(r1, r2)     // Catch: java.lang.Throwable -> L3d
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r1 = r0.keys()     // Catch: java.lang.Throwable -> L3d
        L1a:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r2 == 0) goto L55
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L3d
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L3d
            boolean r3 = r0.isNull(r2)     // Catch: java.lang.Throwable -> L3d
            if (r3 != 0) goto L1a
            r3 = -1
            int r3 = r0.optInt(r2, r3)     // Catch: java.lang.Throwable -> L3d
            if (r3 < 0) goto L1a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L3d
            java.util.HashMap<java.lang.String, java.lang.Integer> r4 = r5.honorCache     // Catch: java.lang.Throwable -> L3d
            r4.put(r2, r3)     // Catch: java.lang.Throwable -> L3d
            goto L1a
        L3d:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "honor cache read skipped: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "TargetEngineBridge"
            android.util.Log.w(r1, r0)
        L55:
            return
    }

    private final java.util.List<p1.C0701a> parseNativeAccounts(org.json.JSONObject r15) {
            r14 = this;
            java.lang.String r0 = "accounts"
            org.json.JSONArray r15 = r15.optJSONArray(r0)
            if (r15 != 0) goto Lb
            s1.t r15 = s1.t.f7169d
            return r15
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r15.length()
            r0.<init>(r1)
            int r1 = r15.length()
            r2 = 0
        L19:
            if (r2 >= r1) goto Le9
            org.json.JSONObject r3 = r15.optJSONObject(r2)
            if (r3 != 0) goto L23
            goto Le5
        L23:
            java.lang.String r4 = "uid"
            java.lang.String r4 = r3.optString(r4)
            java.lang.String r5 = "optString(...)"
            D1.i.d(r4, r5)
            java.lang.CharSequence r4 = L1.g.D0(r4)
            java.lang.String r6 = r4.toString()
            boolean r4 = L1.g.v0(r6)
            if (r4 != 0) goto Le5
            java.lang.String r4 = "honor_score"
            boolean r5 = r3.has(r4)
            r7 = 0
            if (r5 == 0) goto L56
            boolean r5 = r3.isNull(r4)
            if (r5 == 0) goto L4c
            goto L56
        L4c:
            int r4 = r3.optInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r9 = r4
            goto L57
        L56:
            r9 = r7
        L57:
            java.lang.String r4 = "br_rank"
            boolean r5 = r3.has(r4)
            if (r5 == 0) goto L70
            boolean r5 = r3.isNull(r4)
            if (r5 == 0) goto L66
            goto L70
        L66:
            int r4 = r3.optInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r10 = r4
            goto L71
        L70:
            r10 = r7
        L71:
            java.lang.String r4 = "level"
            boolean r5 = r3.has(r4)
            if (r5 == 0) goto L8a
            boolean r5 = r3.isNull(r4)
            if (r5 == 0) goto L80
            goto L8a
        L80:
            int r4 = r3.optInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r11 = r4
            goto L8b
        L8a:
            r11 = r7
        L8b:
            java.lang.String r4 = "ingame_id"
            boolean r5 = r3.has(r4)
            if (r5 == 0) goto Laa
            boolean r5 = r3.isNull(r4)
            if (r5 == 0) goto L9a
            goto Laa
        L9a:
            long r4 = r3.optLong(r4)
            java.lang.Long r8 = java.lang.Long.valueOf(r4)
            r12 = 0
            int r4 = (r4 > r12 ? 1 : (r4 == r12 ? 0 : -1))
            if (r4 <= 0) goto Laa
            r12 = r8
            goto Lab
        Laa:
            r12 = r7
        Lab:
            java.lang.String r4 = "name"
            java.lang.String r4 = r3.optString(r4)
            boolean r5 = L1.g.v0(r4)
            if (r5 == 0) goto Lb9
            java.lang.String r4 = "Guest"
        Lb9:
            r7 = r4
            java.lang.String r4 = "region"
            java.lang.String r5 = "IND"
            java.lang.String r4 = r3.optString(r4, r5)
            boolean r8 = L1.g.v0(r4)
            if (r8 == 0) goto Lc9
            goto Lca
        Lc9:
            r5 = r4
        Lca:
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r8 = r5.toUpperCase(r4)
            java.lang.String r4 = "toUpperCase(...)"
            D1.i.d(r8, r4)
            java.lang.String r4 = "enabled"
            r5 = 1
            boolean r13 = r3.optBoolean(r4, r5)
            p1.a r3 = new p1.a
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            r0.add(r3)
        Le5:
            int r2 = r2 + 1
            goto L19
        Le9:
            return r0
    }

    private final p1.C0698H parseSnapshot(java.lang.String r32, java.util.List<p1.C0697G> r33) {
            r31 = this;
            r0 = r31
            s1.t r1 = s1.t.f7169d
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L205
            r4 = r32
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L205
            java.util.List r4 = r0.parseNativeAccounts(r3)
            r0.recordTargetFields(r4)
            if (r33 == 0) goto L95
            boolean r6 = r33.isEmpty()
            if (r6 == 0) goto L1c
            goto L95
        L1c:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r4 = s1.n.K(r33)
            r1.<init>(r4)
            java.util.Iterator r4 = r33.iterator()
        L29:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L92
            java.lang.Object r6 = r4.next()
            p1.G r6 = (p1.C0697G) r6
            java.util.Map<java.lang.String, p1.a> r7 = r0.targetFields
            java.lang.String r8 = r6.f5926a
            java.lang.Object r7 = r7.get(r8)
            p1.a r7 = (p1.C0701a) r7
            java.lang.String r9 = r6.f5926a
            java.lang.String r8 = r6.f5928c
            boolean r10 = L1.g.v0(r8)
            if (r10 == 0) goto L51
            if (r7 == 0) goto L4f
            java.lang.String r8 = r7.f5962b
            if (r8 != 0) goto L51
        L4f:
            java.lang.String r8 = "Guest"
        L51:
            r10 = r8
            java.lang.String r6 = r6.f5929d
            boolean r8 = L1.g.v0(r6)
            if (r8 == 0) goto L62
            if (r7 == 0) goto L60
            java.lang.String r6 = r7.f5963c
            if (r6 != 0) goto L62
        L60:
            java.lang.String r6 = "IND"
        L62:
            r11 = r6
            if (r7 == 0) goto L69
            java.lang.Integer r6 = r7.f5964d
            r12 = r6
            goto L6a
        L69:
            r12 = 0
        L6a:
            if (r7 == 0) goto L70
            java.lang.Integer r6 = r7.f5965e
            r13 = r6
            goto L71
        L70:
            r13 = 0
        L71:
            if (r7 == 0) goto L77
            java.lang.Integer r6 = r7.f5966f
            r14 = r6
            goto L78
        L77:
            r14 = 0
        L78:
            if (r7 == 0) goto L7e
            java.lang.Long r6 = r7.f5967g
            r15 = r6
            goto L7f
        L7e:
            r15 = 0
        L7f:
            if (r7 == 0) goto L86
            boolean r6 = r7.f5968h
            r16 = r6
            goto L88
        L86:
            r16 = 1
        L88:
            p1.a r6 = new p1.a
            r8 = r6
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            r1.add(r6)
            goto L29
        L92:
            r29 = r1
            goto L9a
        L95:
            if (r33 == 0) goto L98
            goto L92
        L98:
            r29 = r4
        L9a:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r4 = "squads"
            org.json.JSONArray r4 = r3.optJSONArray(r4)
            java.lang.String r6 = "live_matches"
            java.lang.String r7 = "stopping"
            java.lang.String r8 = "running"
            java.lang.String r9 = ""
            java.lang.String r10 = "optString(...)"
            if (r4 == 0) goto L143
            int r12 = r4.length()
            r13 = 0
        Lb6:
            if (r13 >= r12) goto L143
            org.json.JSONObject r14 = r4.optJSONObject(r13)
            if (r14 != 0) goto Lc4
            r33 = r4
            r27 = r12
            goto L13b
        Lc4:
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.lang.String r2 = "member_uids"
            org.json.JSONArray r2 = r14.optJSONArray(r2)
            if (r2 == 0) goto Lef
            int r11 = r2.length()
            r5 = 0
        Ld6:
            if (r5 >= r11) goto Lef
            r33 = r4
            java.lang.String r4 = r2.optString(r5)
            D1.i.b(r4)
            boolean r16 = L1.g.v0(r4)
            if (r16 != 0) goto Lea
            r15.add(r4)
        Lea:
            int r5 = r5 + 1
            r4 = r33
            goto Ld6
        Lef:
            r33 = r4
            p1.I r2 = new p1.I
            java.lang.String r4 = "squad_no"
            int r16 = r14.optInt(r4)
            java.lang.String r4 = "region"
            java.lang.String r4 = r14.optString(r4, r9)
            D1.i.d(r4, r10)
            java.lang.String r5 = "eligible"
            r11 = 1
            boolean r18 = r14.optBoolean(r5, r11)
            r5 = 0
            boolean r19 = r14.optBoolean(r8, r5)
            boolean r20 = r14.optBoolean(r7, r5)
            java.lang.String r11 = "phase"
            java.lang.String r11 = r14.optString(r11, r9)
            D1.i.d(r11, r10)
            java.lang.String r5 = "status_text"
            java.lang.String r5 = r14.optString(r5, r9)
            D1.i.d(r5, r10)
            r27 = r12
            r12 = 0
            int r23 = r14.optInt(r6, r12)
            r12 = r15
            r15 = r2
            r17 = r4
            r21 = r11
            r22 = r5
            r24 = r12
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r1.add(r2)
        L13b:
            int r13 = r13 + 1
            r4 = r33
            r12 = r27
            goto Lb6
        L143:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r4 = "console_logs"
            org.json.JSONArray r4 = r3.optJSONArray(r4)
            if (r4 == 0) goto L16a
            int r5 = r4.length()
            r11 = 0
        L155:
            if (r11 >= r5) goto L16a
            java.lang.String r12 = r4.optString(r11)
            D1.i.b(r12)
            boolean r13 = L1.g.v0(r12)
            if (r13 != 0) goto L167
            r2.add(r12)
        L167:
            int r11 = r11 + 1
            goto L155
        L16a:
            java.lang.String r4 = "avg_honor"
            boolean r5 = r3.has(r4)
            if (r5 == 0) goto L18a
            boolean r5 = r3.isNull(r4)
            if (r5 == 0) goto L179
            goto L18a
        L179:
            double r4 = r3.optDouble(r4)
            java.lang.Double r11 = java.lang.Double.valueOf(r4)
            boolean r4 = java.lang.Double.isNaN(r4)
            if (r4 != 0) goto L18a
            r25 = r11
            goto L18c
        L18a:
            r25 = 0
        L18c:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r5 = r29.iterator()
        L195:
            boolean r11 = r5.hasNext()
            if (r11 == 0) goto L1a9
            java.lang.Object r11 = r5.next()
            p1.a r11 = (p1.C0701a) r11
            java.lang.Integer r11 = r11.f5964d
            if (r11 == 0) goto L195
            r4.add(r11)
            goto L195
        L1a9:
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L1ba
            double r4 = s1.l.N(r4)
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            r26 = r4
            goto L1bc
        L1ba:
            r26 = r25
        L1bc:
            p1.H r4 = new p1.H
            r5 = 0
            boolean r19 = r3.optBoolean(r8, r5)
            boolean r20 = r3.optBoolean(r7, r5)
            java.lang.String r7 = "mode"
            java.lang.String r8 = "BR_RANK"
            java.lang.String r7 = r3.optString(r7, r8)
            D1.i.d(r7, r10)
            java.lang.String r8 = "rounds"
            int r22 = r3.optInt(r8, r5)
            int r23 = r3.optInt(r6, r5)
            java.lang.String r6 = "done_matches"
            int r24 = r3.optInt(r6, r5)
            java.lang.String r6 = "failed_matches"
            int r25 = r3.optInt(r6, r5)
            java.lang.String r5 = "status_label"
            java.lang.String r3 = r3.optString(r5, r9)
            D1.i.d(r3, r10)
            r5 = 250(0xfa, float:3.5E-43)
            java.util.List r30 = s1.l.b0(r5, r2)
            r18 = 1
            r17 = r4
            r21 = r7
            r27 = r3
            r28 = r1
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return r4
        L205:
            p1.H r2 = new p1.H
            boolean r3 = r0.ready
            java.lang.String r4 = r0.lastError
            if (r4 == 0) goto L211
            java.util.List r1 = Y.f.v(r4)
        L211:
            r4 = 4094(0xffe, float:5.737E-42)
            r5 = 0
            r2.<init>(r3, r5, r1, r4)
            return r2
    }

    private final void persistHonorCacheLocked() {
            r4 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L2f
            r0.<init>()     // Catch: java.lang.Throwable -> L2f
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r4.honorCache     // Catch: java.lang.Throwable -> L2f
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L2f
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2f
        Lf:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L31
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2f
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L2f
            java.lang.Number r2 = (java.lang.Number) r2     // Catch: java.lang.Throwable -> L2f
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L2f
            r0.put(r3, r2)     // Catch: java.lang.Throwable -> L2f
            goto Lf
        L2f:
            r0 = move-exception
            goto L42
        L31:
            java.io.File r1 = r4.honorCacheFile     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = "toString(...)"
            D1.i.d(r0, r2)     // Catch: java.lang.Throwable -> L2f
            java.nio.charset.Charset r2 = L1.a.f1926a     // Catch: java.lang.Throwable -> L2f
            B1.k.S(r1, r0, r2)     // Catch: java.lang.Throwable -> L2f
            goto L59
        L42:
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "honor cache write skipped: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "TargetEngineBridge"
            android.util.Log.w(r1, r0)
        L59:
            return
    }

    public static /* synthetic */ p1.C0698H poll$default(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1, boolean r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 1
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            p1.H r1 = r1.poll(r2, r3)
            return r1
    }

    private static final p1.C0698H poll$lambda$29(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r22, boolean r23, boolean r24) {
            r1 = r22
            r22.ensureInitializedLocked()
            boolean r0 = r1.initAttempted
            r2 = 0
            if (r0 != 0) goto Lb
            return r2
        Lb:
            boolean r0 = r1.ready
            r3 = 2046(0x7fe, float:2.867E-42)
            r4 = 0
            s1.t r5 = s1.t.f7169d
            if (r0 != 0) goto L70
            if (r23 == 0) goto L1b
            java.util.List r0 = r22.readV9AccountsLocked()
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 != 0) goto L20
            java.util.List<p1.G> r0 = r1.lastV9Accounts
        L20:
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = s1.n.K(r0)
            r6.<init>(r7)
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto L62
            java.lang.Object r7 = r0.next()
            p1.G r7 = (p1.C0697G) r7
            p1.a r8 = new p1.a
            java.lang.String r9 = r7.f5926a
            java.lang.String r10 = r7.f5928c
            java.lang.String r11 = r7.f5929d
            java.util.HashMap<java.lang.String, java.lang.Integer> r12 = r1.honorCache
            java.lang.Object r12 = r12.get(r9)
            java.lang.Integer r12 = (java.lang.Integer) r12
            if (r12 != 0) goto L5b
            java.util.Map<java.lang.String, p1.a> r12 = r1.targetFields
            java.lang.String r7 = r7.f5926a
            java.lang.Object r7 = r12.get(r7)
            p1.a r7 = (p1.C0701a) r7
            if (r7 == 0) goto L5a
            java.lang.Integer r12 = r7.f5964d
            goto L5b
        L5a:
            r12 = r2
        L5b:
            r8.<init>(r9, r10, r11, r12)
            r6.add(r8)
            goto L2d
        L62:
            java.lang.String r0 = r1.lastError
            if (r0 == 0) goto L6a
            java.util.List r5 = Y.f.v(r0)
        L6a:
            p1.H r0 = new p1.H
            r0.<init>(r4, r6, r5, r3)
            return r0
        L70:
            long r6 = android.os.SystemClock.elapsedRealtime()
            java.util.List<p1.G> r0 = r1.lastV9Accounts
            r8 = 1
            if (r23 == 0) goto L9c
            java.util.List r9 = r22.readV9AccountsLocked()
            if (r9 == 0) goto L9c
            java.lang.String r0 = r1.accountSignature(r9)
            java.lang.String r10 = r1.lastV9Signature
            boolean r0 = D1.i.a(r0, r10)
            if (r0 != 0) goto L97
            r1.honorRefreshActive = r4
            r10 = 0
            r1.honorRefreshDeadline = r10
            r1.honorNextRefreshAt = r10
            r1.syncAccountsLocked(r9, r8)
            goto L9d
        L97:
            r0 = 2
            syncAccountsLocked$default(r1, r9, r4, r0, r2)
            goto L9d
        L9c:
            r9 = r0
        L9d:
            java.lang.String r0 = com.mroppy.guildglory.core.NativeCore.getSnapshot()     // Catch: java.lang.Throwable -> L145
            D1.i.b(r0)
            if (r9 != 0) goto La9
            java.util.List<p1.G> r2 = r1.lastV9Accounts
            goto Laa
        La9:
            r2 = r9
        Laa:
            p1.H r0 = r1.parseSnapshot(r0, r2)
            boolean r2 = r1.handleAutoRecoveryLocked(r0, r6)
            if (r2 == 0) goto Lc5
            java.lang.String r2 = com.mroppy.guildglory.core.NativeCore.getSnapshot()     // Catch: java.lang.Throwable -> Lc5
            java.lang.String r3 = "getSnapshot(...)"
            D1.i.d(r2, r3)     // Catch: java.lang.Throwable -> Lc5
            if (r9 != 0) goto Lc1
            java.util.List<p1.G> r9 = r1.lastV9Accounts     // Catch: java.lang.Throwable -> Lc5
        Lc1:
            p1.H r0 = r1.parseSnapshot(r2, r9)     // Catch: java.lang.Throwable -> Lc5
        Lc5:
            java.util.List r2 = r0.f5942m
            s1.j r3 = r1.recoveryLogs
            java.util.ArrayList r2 = s1.l.Y(r2, r3)
            r3 = 250(0xfa, float:3.5E-43)
            java.util.List r21 = s1.l.b0(r3, r2)
            boolean r9 = r0.f5930a
            boolean r2 = r0.f5931b
            boolean r3 = r0.f5932c
            java.lang.String r12 = r0.f5933d
            int r13 = r0.f5934e
            int r14 = r0.f5935f
            int r15 = r0.f5936g
            int r5 = r0.f5937h
            java.lang.Double r11 = r0.f5938i
            java.lang.String r10 = r0.f5939j
            java.util.List r8 = r0.f5940k
            java.util.List r0 = r0.f5941l
            java.lang.String r4 = "mode"
            D1.i.e(r12, r4)
            java.lang.String r4 = "statusLabel"
            D1.i.e(r10, r4)
            java.lang.String r4 = "squads"
            D1.i.e(r8, r4)
            java.lang.String r4 = "accounts"
            D1.i.e(r0, r4)
            p1.H r4 = new p1.H
            r19 = r8
            r8 = r4
            r18 = r10
            r10 = r2
            r17 = r11
            r11 = r3
            r16 = r5
            r20 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            boolean r0 = r1.honorRefreshActive
            if (r0 == 0) goto L12d
            if (r2 != 0) goto L12a
            if (r3 != 0) goto L12a
            java.lang.String r0 = r1.activeMode
            if (r0 != 0) goto L12a
            if (r24 != 0) goto L120
            goto L12a
        L120:
            long r8 = r1.honorRefreshDeadline
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 < 0) goto L12d
            r0 = 0
            r1.honorRefreshActive = r0
            goto L12d
        L12a:
            r22.cancelHonorRefreshLocked()
        L12d:
            if (r24 == 0) goto L144
            if (r2 != 0) goto L144
            if (r3 != 0) goto L144
            java.lang.String r0 = r1.activeMode
            if (r0 != 0) goto L144
            boolean r0 = r1.honorRefreshActive
            if (r0 != 0) goto L144
            long r2 = r1.honorNextRefreshAt
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 < 0) goto L144
            r1.startHonorRefreshLocked(r6)
        L144:
            return r4
        L145:
            r0 = move-exception
            r4 = r0
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L155
            java.lang.Class r0 = r4.getClass()
            java.lang.String r0 = r0.getSimpleName()
        L155:
            java.lang.String r4 = "Snapshot failed: "
            java.lang.String r0 = r4.concat(r0)
            r1.lastError = r0
            if (r9 != 0) goto L160
            r9 = r5
        L160:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r4 = s1.n.K(r9)
            r0.<init>(r4)
            java.util.Iterator r4 = r9.iterator()
        L16d:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L1a2
            java.lang.Object r6 = r4.next()
            p1.G r6 = (p1.C0697G) r6
            p1.a r7 = new p1.a
            java.lang.String r9 = r6.f5926a
            java.lang.String r10 = r6.f5928c
            java.lang.String r11 = r6.f5929d
            java.util.HashMap<java.lang.String, java.lang.Integer> r12 = r1.honorCache
            java.lang.Object r12 = r12.get(r9)
            java.lang.Integer r12 = (java.lang.Integer) r12
            if (r12 != 0) goto L19b
            java.util.Map<java.lang.String, p1.a> r12 = r1.targetFields
            java.lang.String r6 = r6.f5926a
            java.lang.Object r6 = r12.get(r6)
            p1.a r6 = (p1.C0701a) r6
            if (r6 == 0) goto L19a
            java.lang.Integer r12 = r6.f5964d
            goto L19b
        L19a:
            r12 = r2
        L19b:
            r7.<init>(r9, r10, r11, r12)
            r0.add(r7)
            goto L16d
        L1a2:
            java.lang.String r1 = r1.lastError
            if (r1 == 0) goto L1aa
            java.util.List r5 = Y.f.v(r1)
        L1aa:
            p1.H r1 = new p1.H
            r1.<init>(r8, r0, r5, r3)
            return r1
    }

    private final java.util.List<p1.C0697G> readV9AccountsLocked() {
            r5 = this;
            java.io.File r0 = r5.accountsFile     // Catch: java.lang.Throwable -> Ld
            boolean r0 = r0.isFile()     // Catch: java.lang.Throwable -> Ld
            s1.t r1 = s1.t.f7169d
            if (r0 != 0) goto Lf
            r5.lastV9Accounts = r1     // Catch: java.lang.Throwable -> Ld
            return r1
        Ld:
            r0 = move-exception
            goto L72
        Lf:
            java.io.File r0 = r5.accountsFile     // Catch: java.lang.Throwable -> Ld
            java.nio.charset.Charset r2 = L1.a.f1926a     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = B1.k.R(r0, r2)     // Catch: java.lang.Throwable -> Ld
            java.lang.CharSequence r0 = L1.g.D0(r0)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Ld
            int r2 = r0.length()     // Catch: java.lang.Throwable -> Ld
            if (r2 != 0) goto L28
            r5.lastV9Accounts = r1     // Catch: java.lang.Throwable -> Ld
            return r1
        L28:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld
            r1.<init>()     // Catch: java.lang.Throwable -> Ld
            java.lang.String r2 = "["
            r3 = 0
            boolean r2 = L1.n.o0(r0, r2, r3)     // Catch: java.lang.Throwable -> Ld
            if (r2 == 0) goto L4d
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: java.lang.Throwable -> Ld
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Ld
            int r0 = r2.length()     // Catch: java.lang.Throwable -> Ld
        L3f:
            if (r3 >= r0) goto L6f
            org.json.JSONObject r4 = r2.optJSONObject(r3)     // Catch: java.lang.Throwable -> Ld
            if (r4 == 0) goto L4a
            readV9AccountsLocked$lambda$9(r1, r4)     // Catch: java.lang.Throwable -> Ld
        L4a:
            int r3 = r3 + 1
            goto L3f
        L4d:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Ld
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Ld
            java.lang.String r0 = "accounts"
            org.json.JSONArray r0 = r2.optJSONArray(r0)     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto L6c
            int r2 = r0.length()     // Catch: java.lang.Throwable -> Ld
        L5e:
            if (r3 >= r2) goto L6f
            org.json.JSONObject r4 = r0.optJSONObject(r3)     // Catch: java.lang.Throwable -> Ld
            if (r4 == 0) goto L69
            readV9AccountsLocked$lambda$9(r1, r4)     // Catch: java.lang.Throwable -> Ld
        L69:
            int r3 = r3 + 1
            goto L5e
        L6c:
            readV9AccountsLocked$lambda$9(r1, r2)     // Catch: java.lang.Throwable -> Ld
        L6f:
            r5.lastV9Accounts = r1     // Catch: java.lang.Throwable -> Ld
            goto L8a
        L72:
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "accounts.json read skipped: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "TargetEngineBridge"
            android.util.Log.w(r1, r0)
            r1 = 0
        L8a:
            return r1
    }

    private static final r1.C0871m readV9AccountsLocked$lambda$9(java.util.List r5, org.json.JSONObject r6) {
            java.lang.String r0 = "row"
            D1.i.e(r6, r0)
            java.lang.String r0 = "uid"
            java.lang.String r0 = r6.optString(r0)
            boolean r1 = L1.g.v0(r0)
            if (r1 == 0) goto L17
            java.lang.String r0 = "account_id"
            java.lang.String r0 = r6.optString(r0)
        L17:
            java.lang.String r1 = "ifBlank(...)"
            D1.i.d(r0, r1)
            java.lang.CharSequence r0 = L1.g.D0(r0)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "password"
            java.lang.String r1 = r6.optString(r1)
            boolean r2 = L1.g.v0(r1)
            if (r2 == 0) goto L36
            java.lang.String r1 = "pass"
            java.lang.String r1 = r6.optString(r1)
        L36:
            java.lang.String r2 = "name"
            java.lang.String r2 = r6.optString(r2)
            boolean r3 = L1.g.v0(r2)
            if (r3 == 0) goto L48
            java.lang.String r2 = "nickname"
            java.lang.String r2 = r6.optString(r2)
        L48:
            java.lang.String r3 = "region"
            java.lang.String r4 = "IND"
            java.lang.String r6 = r6.optString(r3, r4)
            boolean r3 = L1.g.v0(r6)
            if (r3 == 0) goto L57
            goto L58
        L57:
            r4 = r6
        L58:
            java.util.Locale r6 = java.util.Locale.ROOT
            java.lang.String r6 = r4.toUpperCase(r6)
            java.lang.String r3 = "toUpperCase(...)"
            D1.i.d(r6, r3)
            boolean r3 = L1.g.v0(r0)
            if (r3 != 0) goto L77
            p1.G r3 = new p1.G
            D1.i.b(r1)
            D1.i.b(r2)
            r3.<init>(r0, r1, r2, r6)
            r5.add(r3)
        L77:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    private final void recordTargetFields(java.util.List<p1.C0701a> r15) {
            r14 = this;
            java.util.Iterator r15 = r15.iterator()
            r0 = 0
        L5:
            boolean r1 = r15.hasNext()
            if (r1 == 0) goto La1
            java.lang.Object r1 = r15.next()
            p1.a r1 = (p1.C0701a) r1
            java.util.Map<java.lang.String, p1.a> r2 = r14.targetFields
            java.lang.String r3 = r1.f5961a
            java.lang.Object r2 = r2.get(r3)
            p1.a r2 = (p1.C0701a) r2
            java.lang.String r12 = r1.f5961a
            java.lang.Integer r3 = r1.f5964d
            if (r3 == 0) goto L33
            java.util.HashMap<java.lang.String, java.lang.Integer> r4 = r14.honorCache
            java.lang.Object r4 = r4.get(r12)
            boolean r4 = D1.i.a(r4, r3)
            if (r4 != 0) goto L33
            java.util.HashMap<java.lang.String, java.lang.Integer> r0 = r14.honorCache
            r0.put(r12, r3)
            r0 = 1
        L33:
            java.util.Map<java.lang.String, p1.a> r13 = r14.targetFields
            java.lang.String r4 = r1.f5962b
            boolean r5 = L1.g.v0(r4)
            if (r5 == 0) goto L45
            if (r2 == 0) goto L43
            java.lang.String r4 = r2.f5962b
            if (r4 != 0) goto L45
        L43:
            java.lang.String r4 = "Guest"
        L45:
            r5 = r4
            java.lang.String r4 = r1.f5963c
            boolean r6 = L1.g.v0(r4)
            if (r6 == 0) goto L56
            if (r2 == 0) goto L54
            java.lang.String r4 = r2.f5963c
            if (r4 != 0) goto L56
        L54:
            java.lang.String r4 = "IND"
        L56:
            r6 = r4
            r4 = 0
            if (r3 != 0) goto L68
            java.util.HashMap<java.lang.String, java.lang.Integer> r3 = r14.honorCache
            java.lang.Object r3 = r3.get(r12)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 != 0) goto L68
            if (r2 == 0) goto L6a
            java.lang.Integer r3 = r2.f5964d
        L68:
            r7 = r3
            goto L6b
        L6a:
            r7 = r4
        L6b:
            java.lang.Integer r3 = r1.f5965e
            if (r3 != 0) goto L73
            if (r2 == 0) goto L75
            java.lang.Integer r3 = r2.f5965e
        L73:
            r8 = r3
            goto L76
        L75:
            r8 = r4
        L76:
            java.lang.Integer r3 = r1.f5966f
            if (r3 != 0) goto L7e
            if (r2 == 0) goto L80
            java.lang.Integer r3 = r2.f5966f
        L7e:
            r9 = r3
            goto L81
        L80:
            r9 = r4
        L81:
            java.lang.Long r3 = r1.f5967g
            if (r3 != 0) goto L8d
            if (r2 == 0) goto L8b
            java.lang.Long r2 = r2.f5967g
            r10 = r2
            goto L8e
        L8b:
            r10 = r4
            goto L8e
        L8d:
            r10 = r3
        L8e:
            java.lang.String r2 = "uid"
            D1.i.e(r12, r2)
            p1.a r2 = new p1.a
            boolean r11 = r1.f5968h
            r3 = r2
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r13.put(r12, r2)
            goto L5
        La1:
            if (r0 == 0) goto La6
            r14.persistHonorCacheLocked()
        La6:
            return
    }

    private static final void requestHonorRefresh$lambda$18(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r2) {
            boolean r0 = r2.ready
            if (r0 != 0) goto L5
            return
        L5:
            boolean r0 = r2.honorRefreshActive
            if (r0 != 0) goto Ld
            r0 = 0
            r2.honorNextRefreshAt = r0
        Ld:
            return
    }

    private final boolean restartRecoveredLocked(java.lang.String r12, long r13) {
            r11 = this;
            java.lang.String r0 = "TargetEngineBridge"
            java.util.List r1 = r11.readV9AccountsLocked()
            r2 = 0
            if (r1 == 0) goto L13
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L10
            goto L11
        L10:
            r1 = r2
        L11:
            if (r1 != 0) goto L15
        L13:
            java.util.List<p1.G> r1 = r11.lastV9Accounts
        L15:
            boolean r3 = r1.isEmpty()
            r4 = 0
            if (r3 == 0) goto L24
            r11.cancelRecoveryLocked()
            java.lang.String r12 = "Auto-reconnect failed: no accounts available"
            r11.lastError = r12
            return r4
        L24:
            r11.recoveryStopping = r4
            r5 = 0
            r11.recoveryStopStartedAt = r5
            java.util.HashMap<java.lang.Integer, java.lang.Long> r3 = r11.deadSquadSince
            r3.clear()
            r11.healthySince = r5
            r11.honorRefreshActive = r4
            r11.honorRefreshDeadline = r5
            r11.honorNextRefreshAt = r5
            java.lang.String r3 = "{\"requeue_delay_seconds\":3.0,\"match_timeout_seconds\":1380,\"auto_accept_friends\":true,\"early_requeue_on_death\":true,\"cs_zone_follow\":true,\"cs_homer_skill\":true,\"cs_passthrough\":true,\"cs_enemy_orbit\":false,\"cs_enable_jump\":false,\"br_plane_unfollow\":true,\"br_passthrough\":true,\"br_zone_follow\":false,\"br_homer_skill\":true,\"br_enemy_orbit\":true,\"br_enable_jump\":false}"
            com.mroppy.guildglory.core.NativeCore.updateSettingsJson(r3)     // Catch: java.lang.Throwable -> L3d
            goto L43
        L3d:
            r3 = move-exception
            java.lang.String r5 = "updateSettingsJson failed"
            android.util.Log.w(r0, r5, r3)
        L43:
            r3 = 1
            boolean r5 = r11.syncAccountsLocked(r1, r3)
            if (r5 == 0) goto L6e
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L63
            I1.d r5 = a.AbstractC0220a.O(r4, r1)     // Catch: java.lang.Throwable -> L63
            java.lang.String r7 = "["
            java.lang.String r8 = "]"
            r10 = 57
            r6 = 0
            r9 = 0
            java.lang.String r1 = s1.l.U(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L63
            boolean r12 = com.mroppy.guildglory.core.NativeCore.startMatches(r12, r4, r1)     // Catch: java.lang.Throwable -> L63
            goto L6a
        L63:
            r12 = move-exception
            java.lang.String r1 = "auto-reconnect start failed"
            android.util.Log.e(r0, r1, r12)
            r12 = r4
        L6a:
            if (r12 == 0) goto L6e
            r12 = r3
            goto L6f
        L6e:
            r12 = r4
        L6f:
            r11.sessionStartedAt = r13
            if (r12 == 0) goto L7b
            r11.lastError = r2
            java.lang.String r12 = "Auto-reconnect OK: all groups relaunched"
            r11.addRecoveryLogLocked(r12)
            return r3
        L7b:
            java.lang.String r12 = "Auto-reconnect: relaunch failed · retry scheduled"
            r11.addRecoveryLogLocked(r12)
            return r4
    }

    public static /* synthetic */ boolean start$default(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0, java.lang.String r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.lang.String r1 = "BR_RANK"
        L6:
            boolean r0 = r0.start(r1)
            return r0
    }

    private static final java.lang.Boolean start$lambda$38(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r12, java.lang.String r13) {
            java.lang.String r0 = ""
            java.lang.String r1 = "TargetEngineBridge"
            boolean r2 = r12.ensureInitializedLocked()
            if (r2 != 0) goto Ld
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        Ld:
            java.util.List r2 = r12.readV9AccountsLocked()
            if (r2 != 0) goto L15
            java.util.List<p1.G> r2 = r12.lastV9Accounts
        L15:
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L22
            java.lang.String r13 = "No accounts available. Generate accounts first."
            r12.lastError = r13
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L22:
            r3 = 0
            r12.honorRefreshActive = r3
            r4 = 0
            r12.honorRefreshDeadline = r4
            r12.honorNextRefreshAt = r4
            java.lang.String r6 = "{\"requeue_delay_seconds\":3.0,\"match_timeout_seconds\":1380,\"auto_accept_friends\":true,\"early_requeue_on_death\":true,\"cs_zone_follow\":true,\"cs_homer_skill\":true,\"cs_passthrough\":true,\"cs_enemy_orbit\":false,\"cs_enable_jump\":false,\"br_plane_unfollow\":true,\"br_passthrough\":true,\"br_zone_follow\":false,\"br_homer_skill\":true,\"br_enemy_orbit\":true,\"br_enable_jump\":false}"
            com.mroppy.guildglory.core.NativeCore.updateSettingsJson(r6)     // Catch: java.lang.Throwable -> L31
            goto L37
        L31:
            r6 = move-exception
            java.lang.String r7 = "updateSettingsJson failed"
            android.util.Log.w(r1, r7, r6)
        L37:
            r6 = 1
            boolean r6 = r12.syncAccountsLocked(r2, r6)
            if (r6 != 0) goto L41
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L41:
            int r2 = r2.size()
            I1.d r6 = a.AbstractC0220a.O(r3, r2)
            java.lang.String r9 = "]"
            r10 = 0
            r7 = 0
            java.lang.String r8 = "["
            r11 = 57
            java.lang.String r2 = s1.l.U(r6, r7, r8, r9, r10, r11)
            boolean r1 = com.mroppy.guildglory.core.NativeCore.startMatches(r13, r3, r2)     // Catch: java.lang.Throwable -> L5a
            goto L77
        L5a:
            r2 = move-exception
            java.lang.String r6 = r2.getMessage()
            if (r6 != 0) goto L69
            java.lang.Class r6 = r2.getClass()
            java.lang.String r6 = r6.getSimpleName()
        L69:
            java.lang.String r7 = "Target start failed: "
            java.lang.String r6 = r7.concat(r6)
            r12.lastError = r6
            java.lang.String r6 = "startMatches failed"
            android.util.Log.e(r1, r6, r2)
            r1 = r3
        L77:
            r2 = 0
            if (r1 == 0) goto L99
            r12.lastError = r2
            r12.activeMode = r13
            long r6 = android.os.SystemClock.elapsedRealtime()
            r12.sessionStartedAt = r6
            r12.recoveryStopping = r3
            r12.recoveryStopStartedAt = r4
            r12.recoveryAttempts = r3
            r12.recoveryNextAllowedAt = r4
            r12.healthySince = r4
            java.util.HashMap<java.lang.Integer, java.lang.Long> r13 = r12.deadSquadSince
            r13.clear()
            s1.j r12 = r12.recoveryLogs
            r12.clear()
            goto Lcd
        L99:
            java.lang.String r13 = r12.lastError
            if (r13 == 0) goto La3
            boolean r13 = L1.g.v0(r13)
            if (r13 == 0) goto Lcd
        La3:
            java.lang.String r13 = com.mroppy.guildglory.core.NativeCore.getSnapshot()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = "getSnapshot(...)"
            D1.i.d(r13, r3)     // Catch: java.lang.Throwable -> Lbc
            p1.H r13 = r12.parseSnapshot(r13, r2)     // Catch: java.lang.Throwable -> Lbc
            java.util.List r13 = r13.f5942m     // Catch: java.lang.Throwable -> Lbc
            java.lang.Object r13 = s1.l.W(r13)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r13 = (java.lang.String) r13     // Catch: java.lang.Throwable -> Lbc
            if (r13 != 0) goto Lbb
            goto Lbc
        Lbb:
            r0 = r13
        Lbc:
            boolean r13 = L1.g.v0(r0)
            if (r13 == 0) goto Lc5
            java.lang.String r13 = "Target engine could not start matches"
            goto Lcb
        Lc5:
            java.lang.String r13 = "Target engine: "
            java.lang.String r13 = r13.concat(r0)
        Lcb:
            r12.lastError = r13
        Lcd:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r1)
            return r12
    }

    private final void startHonorRefreshLocked(long r5) {
            r4 = this;
            boolean r0 = r4.honorRefreshActive
            if (r0 != 0) goto L38
            java.util.List<p1.G> r0 = r4.lastV9Accounts
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L38
            boolean r0 = r4.nativeAccountsSynced
            if (r0 != 0) goto L11
            goto L38
        L11:
            r0 = 0
            boolean r1 = com.mroppy.guildglory.core.NativeCore.checkHonorScores()     // Catch: java.lang.Throwable -> L17
            goto L20
        L17:
            r1 = move-exception
            java.lang.String r2 = "TargetEngineBridge"
            java.lang.String r3 = "checkHonorScores failed"
            android.util.Log.w(r2, r3, r1)
            r1 = r0
        L20:
            if (r1 == 0) goto L31
            r0 = 1
            r4.honorRefreshActive = r0
            r0 = 30000(0x7530, double:1.4822E-319)
            long r0 = r0 + r5
            r4.honorRefreshDeadline = r0
            r0 = 60000(0xea60, double:2.9644E-319)
            long r5 = r5 + r0
            r4.honorNextRefreshAt = r5
            goto L38
        L31:
            r4.honorRefreshActive = r0
            r0 = 15000(0x3a98, double:7.411E-320)
            long r5 = r5 + r0
            r4.honorNextRefreshAt = r5
        L38:
            return
    }

    private final void submitStop(boolean r3) {
            r2 = this;
            java.util.concurrent.ExecutorService r0 = r2.executor     // Catch: java.lang.Throwable -> Lb
            p1.E r1 = new p1.E     // Catch: java.lang.Throwable -> Lb
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lb
            r0.execute(r1)     // Catch: java.lang.Throwable -> Lb
            goto L13
        Lb:
            r3 = move-exception
            java.lang.String r0 = "TargetEngineBridge"
            java.lang.String r1 = "stop submit failed"
            android.util.Log.w(r0, r1, r3)
        L13:
            return
    }

    private static final void submitStop$lambda$39(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1, boolean r2) {
            boolean r0 = r1.ready
            if (r0 != 0) goto L5
            return
        L5:
            r1.cancelHonorRefreshLocked()
            r1.cancelRecoveryLocked()
            r1 = 0
            com.mroppy.guildglory.core.NativeCore.stopMatches(r1, r2)     // Catch: java.lang.Throwable -> L10
            goto L18
        L10:
            r1 = move-exception
            java.lang.String r2 = "TargetEngineBridge"
            java.lang.String r0 = "stopMatches failed"
            android.util.Log.w(r2, r0, r1)
        L18:
            return
    }

    private final boolean syncAccountsLocked(java.util.List<p1.C0697G> r6, boolean r7) {
            r5 = this;
            java.lang.String r0 = r5.accountSignature(r6)
            r1 = 1
            if (r7 != 0) goto L14
            boolean r7 = r5.nativeAccountsSynced
            if (r7 == 0) goto L14
            java.lang.String r7 = r5.lastV9Signature
            boolean r7 = D1.i.a(r0, r7)
            if (r7 == 0) goto L14
            return r1
        L14:
            java.lang.String r7 = r5.lastV9Signature
            boolean r7 = D1.i.a(r0, r7)
            r2 = 0
            if (r7 != 0) goto L25
            r5.honorRefreshActive = r2
            r3 = 0
            r5.honorRefreshDeadline = r3
            r5.honorNextRefreshAt = r3
        L25:
            java.lang.String r6 = r5.accountsJson(r6)     // Catch: java.lang.Throwable -> L37
            boolean r6 = com.mroppy.guildglory.core.NativeCore.setAccountsJson(r6)     // Catch: java.lang.Throwable -> L37
            if (r6 == 0) goto L39
            r5.lastV9Signature = r0     // Catch: java.lang.Throwable -> L37
            r5.nativeAccountsSynced = r1     // Catch: java.lang.Throwable -> L37
            r7 = 0
            r5.lastError = r7     // Catch: java.lang.Throwable -> L37
            goto L3d
        L37:
            r6 = move-exception
            goto L3f
        L39:
            java.lang.String r7 = "Could not sync accounts to target engine"
            r5.lastError = r7     // Catch: java.lang.Throwable -> L37
        L3d:
            r2 = r6
            goto L5c
        L3f:
            java.lang.String r7 = r6.getMessage()
            if (r7 != 0) goto L4d
            java.lang.Class r7 = r6.getClass()
            java.lang.String r7 = r7.getSimpleName()
        L4d:
            java.lang.String r0 = "Account sync failed: "
            java.lang.String r7 = r0.concat(r7)
            r5.lastError = r7
            java.lang.String r7 = "TargetEngineBridge"
            java.lang.String r0 = "setAccountsJson failed"
            android.util.Log.e(r7, r0, r6)
        L5c:
            return r2
    }

    public static /* synthetic */ boolean syncAccountsLocked$default(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0, java.util.List r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            boolean r0 = r0.syncAccountsLocked(r1, r2)
            return r0
    }

    public final void clearLogs() {
            r3 = this;
            java.util.concurrent.ExecutorService r0 = r3.executor     // Catch: java.lang.Throwable -> Lc
            p1.C r1 = new p1.C     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> Lc
            r0.execute(r1)     // Catch: java.lang.Throwable -> Lc
            goto L14
        Lc:
            r0 = move-exception
            java.lang.String r1 = "TargetEngineBridge"
            java.lang.String r2 = "clearLogs submit failed"
            android.util.Log.w(r1, r2, r0)
        L14:
            return
    }

    public final java.lang.String exportAccounts(java.io.File r4) {
            r3 = this;
            java.lang.String r0 = "dest"
            D1.i.e(r4, r0)
            java.util.concurrent.ExecutorService r0 = r3.executor     // Catch: java.lang.Throwable -> L1c
            p1.B r1 = new p1.B     // Catch: java.lang.Throwable -> L1c
            r2 = 1
            r1.<init>(r3, r4, r2)     // Catch: java.lang.Throwable -> L1c
            java.util.concurrent.Future r4 = r0.submit(r1)     // Catch: java.lang.Throwable -> L1c
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L1c
            r1 = 12000(0x2ee0, double:5.929E-320)
            java.lang.Object r4 = r4.get(r1, r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L1c
            goto L38
        L1c:
            r4 = move-exception
            java.lang.String r0 = "TargetEngineBridge"
            java.lang.String r1 = "export failed"
            android.util.Log.w(r0, r1, r4)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L32
            java.lang.Class r4 = r4.getClass()
            java.lang.String r0 = r4.getSimpleName()
        L32:
            java.lang.String r4 = "Export failed: "
            java.lang.String r4 = r4.concat(r0)
        L38:
            return r4
    }

    public final void forceStop() {
            r1 = this;
            r0 = 1
            r1.submitStop(r0)
            return
    }

    public final java.lang.String getLastError() {
            r1 = this;
            java.lang.String r0 = r1.lastError
            return r0
    }

    public final boolean getReady() {
            r1 = this;
            boolean r0 = r1.ready
            return r0
    }

    public final void gracefulStop() {
            r1 = this;
            r0 = 0
            r1.submitStop(r0)
            return
    }

    public final java.lang.String importAccounts(java.util.List<p1.C0700J> r4) {
            r3 = this;
            java.lang.String r0 = "rows"
            D1.i.e(r4, r0)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Le
            java.lang.String r4 = "No accounts to import"
            return r4
        Le:
            java.util.concurrent.ExecutorService r0 = r3.executor     // Catch: java.lang.Throwable -> L25
            p1.B r1 = new p1.B     // Catch: java.lang.Throwable -> L25
            r2 = 2
            r1.<init>(r3, r4, r2)     // Catch: java.lang.Throwable -> L25
            java.util.concurrent.Future r4 = r0.submit(r1)     // Catch: java.lang.Throwable -> L25
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L25
            r1 = 12000(0x2ee0, double:5.929E-320)
            java.lang.Object r4 = r4.get(r1, r0)     // Catch: java.lang.Throwable -> L25
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L25
            goto L41
        L25:
            r4 = move-exception
            java.lang.String r0 = "TargetEngineBridge"
            java.lang.String r1 = "import failed"
            android.util.Log.w(r0, r1, r4)
            java.lang.String r0 = r4.getMessage()
            if (r0 != 0) goto L3b
            java.lang.Class r4 = r4.getClass()
            java.lang.String r0 = r4.getSimpleName()
        L3b:
            java.lang.String r4 = "Import failed: "
            java.lang.String r4 = r4.concat(r0)
        L41:
            return r4
    }

    public final p1.C0698H poll(boolean r3, boolean r4) {
            r2 = this;
            java.util.concurrent.ExecutorService r0 = r2.executor     // Catch: java.lang.Throwable -> L16
            p1.D r1 = new p1.D     // Catch: java.lang.Throwable -> L16
            r1.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L16
            java.util.concurrent.Future r3 = r0.submit(r1)     // Catch: java.lang.Throwable -> L16
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L16
            r0 = 2500(0x9c4, double:1.235E-320)
            java.lang.Object r3 = r3.get(r0, r4)     // Catch: java.lang.Throwable -> L16
            p1.H r3 = (p1.C0698H) r3     // Catch: java.lang.Throwable -> L16
            goto L1f
        L16:
            r3 = move-exception
            java.lang.String r4 = "TargetEngineBridge"
            java.lang.String r0 = "poll failed"
            android.util.Log.w(r4, r0, r3)
            r3 = 0
        L1f:
            return r3
    }

    public final void requestHonorRefresh() {
            r3 = this;
            java.util.concurrent.ExecutorService r0 = r3.executor     // Catch: java.lang.Throwable -> Lc
            p1.C r1 = new p1.C     // Catch: java.lang.Throwable -> Lc
            r2 = 2
            r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> Lc
            r0.execute(r1)     // Catch: java.lang.Throwable -> Lc
            goto L14
        Lc:
            r0 = move-exception
            java.lang.String r1 = "TargetEngineBridge"
            java.lang.String r2 = "honor refresh request failed"
            android.util.Log.w(r1, r2, r0)
        L14:
            return
    }

    public final boolean start(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "mode"
            D1.i.e(r5, r0)
            java.util.Locale r0 = java.util.Locale.ROOT
            java.lang.String r0 = r5.toUpperCase(r0)
            java.lang.String r1 = "toUpperCase(...)"
            D1.i.d(r0, r1)
            java.lang.String r1 = "BR_RANK"
            boolean r2 = r0.equals(r1)
            r3 = 0
            if (r2 == 0) goto L1a
            goto L22
        L1a:
            java.lang.String r1 = "BR_CLASSIC"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5c
        L22:
            java.util.concurrent.ExecutorService r5 = r4.executor     // Catch: java.lang.Throwable -> L3d
            p1.B r0 = new p1.B     // Catch: java.lang.Throwable -> L3d
            r2 = 0
            r0.<init>(r4, r1, r2)     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.Future r5 = r5.submit(r0)     // Catch: java.lang.Throwable -> L3d
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> L3d
            r1 = 9000(0x2328, double:4.4466E-320)
            java.lang.Object r5 = r5.get(r1, r0)     // Catch: java.lang.Throwable -> L3d
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L3d
            boolean r3 = r5.booleanValue()     // Catch: java.lang.Throwable -> L3d
            goto L5b
        L3d:
            r5 = move-exception
            java.lang.String r0 = r5.getMessage()
            if (r0 != 0) goto L4c
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getSimpleName()
        L4c:
            java.lang.String r1 = "Target start failed: "
            java.lang.String r0 = r1.concat(r0)
            r4.lastError = r0
            java.lang.String r0 = "TargetEngineBridge"
            java.lang.String r1 = "start failed"
            android.util.Log.e(r0, r1, r5)
        L5b:
            return r3
        L5c:
            java.lang.String r0 = "Unsupported mode: "
            java.lang.String r5 = r0.concat(r5)
            r4.lastError = r5
            return r3
    }
}
