package p1;
/* renamed from: p1.u  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0721u {

    /* renamed from: e  reason: collision with root package name */
    public static final E0.a f6069e = null;

    /* renamed from: f  reason: collision with root package name */
    public static volatile p1.C0721u f6070f;

    /* renamed from: a  reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f6071a;

    /* renamed from: b  reason: collision with root package name */
    public final android.content.Context f6072b;

    /* renamed from: c  reason: collision with root package name */
    public volatile boolean f6073c;

    /* renamed from: d  reason: collision with root package name */
    public volatile java.lang.String f6074d;

    static {
            E0.a r0 = new E0.a
            r1 = 26
            r0.<init>(r1)
            p1.C0721u.f6069e = r0
            return
    }

    public C0721u(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.ExecutorService r0 = java.util.concurrent.Executors.newSingleThreadExecutor()
            r2.f6071a = r0
            android.content.Context r3 = r3.getApplicationContext()
            r2.f6072b = r3
            C.t r3 = new C.t
            r1 = 8
            r3.<init>(r1, r2)
            r0.execute(r3)
            return
    }

    public final java.lang.String a(java.lang.String r3, java.lang.Object[] r4, long r5) {
            r2 = this;
            java.util.concurrent.ExecutorService r0 = r2.f6071a     // Catch: java.lang.Throwable -> L14
            p1.s r1 = new p1.s     // Catch: java.lang.Throwable -> L14
            r1.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L14
            java.util.concurrent.Future r4 = r0.submit(r1)     // Catch: java.lang.Throwable -> L14
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L14
            java.lang.Object r4 = r4.get(r5, r0)     // Catch: java.lang.Throwable -> L14
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L14
            goto L21
        L14:
            r4 = move-exception
            java.lang.String r5 = " failed"
            java.lang.String r3 = r3.concat(r5)
            java.lang.String r5 = "DevelopBySureshEngine"
            android.util.Log.e(r5, r3, r4)
            r4 = 0
        L21:
            return r4
    }

    public final void b() {
            r26 = this;
            java.io.File r0 = new java.io.File
            r1 = r26
            android.content.Context r2 = r1.f6072b
            java.io.File r3 = r2.getFilesDir()
            java.lang.String r4 = "guild_glory_engine"
            r0.<init>(r3, r4)
            B1.k.Q(r0)
            java.io.File r0 = new java.io.File
            java.io.File r3 = r2.getFilesDir()
            java.lang.String r4 = ".v9_dbs_engine"
            r0.<init>(r3, r4)
            boolean r3 = r0.isFile()
            if (r3 == 0) goto L24
            return
        L24:
            java.lang.String r22 = "ob56_session.json"
            java.lang.String r23 = "ob56_tcp_debug.log"
            java.lang.String r4 = "accounts.json"
            java.lang.String r5 = "accounts.txt"
            java.lang.String r6 = "accs.txt"
            java.lang.String r7 = "teams.json"
            java.lang.String r8 = "guilds.json"
            java.lang.String r9 = "team_stats.json"
            java.lang.String r10 = "token_cache.json"
            java.lang.String r11 = "devices.json"
            java.lang.String r12 = "glory.json"
            java.lang.String r13 = "clan_state.json"
            java.lang.String r14 = "clan_tracker.json"
            java.lang.String r15 = "match_resume.json"
            java.lang.String r16 = "equip_state.json"
            java.lang.String r17 = "orphans.json"
            java.lang.String r18 = "proxies.txt"
            java.lang.String r19 = "manual_br_debug.log"
            java.lang.String r20 = "ob56_diag.log"
            java.lang.String r21 = "ob56_trace.log"
            java.lang.String r24 = "udp_logs.txt"
            java.lang.String r25 = "udp_movement_profiles.json"
            java.lang.String[] r3 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25}
            r4 = 0
        L55:
            r5 = 22
            if (r4 >= r5) goto L6a
            r5 = r3[r4]
            java.io.File r6 = new java.io.File
            java.io.File r7 = r2.getFilesDir()
            r6.<init>(r7, r5)
            r6.delete()
            int r4 = r4 + 1
            goto L55
        L6a:
            java.io.File r3 = new java.io.File
            java.io.File r2 = r2.getFilesDir()
            java.lang.String r4 = "teams"
            r3.<init>(r2, r4)
            B1.k.Q(r3)
            java.lang.String r2 = "1"
            java.nio.charset.Charset r3 = L1.a.f1926a     // Catch: java.lang.Throwable -> L7f
            B1.k.S(r0, r2, r3)     // Catch: java.lang.Throwable -> L7f
        L7f:
            return
    }

    public final synchronized void c() {
            r7 = this;
            monitor-enter(r7)
            boolean r0 = r7.f6073c     // Catch: java.lang.Throwable -> Lf5
            if (r0 == 0) goto L7
            monitor-exit(r7)
            return
        L7:
            r7.b()     // Catch: java.lang.Throwable -> L2a
            android.content.Context r0 = r7.f6072b     // Catch: java.lang.Throwable -> L2a
            java.io.File r0 = r0.getFilesDir()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = "getAbsolutePath(...)"
            D1.i.d(r0, r1)     // Catch: java.lang.Throwable -> L2a
            boolean r1 = com.chaquo.python.Python.isStarted()     // Catch: java.lang.Throwable -> L2a
            if (r1 != 0) goto L2d
            com.chaquo.python.android.AndroidPlatform r1 = new com.chaquo.python.android.AndroidPlatform     // Catch: java.lang.Throwable -> L2a
            android.content.Context r2 = r7.f6072b     // Catch: java.lang.Throwable -> L2a
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L2a
            com.chaquo.python.Python.start(r1)     // Catch: java.lang.Throwable -> L2a
            goto L2d
        L2a:
            r0 = move-exception
            goto Le6
        L2d:
            com.chaquo.python.Python r1 = com.chaquo.python.Python.getInstance()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = "getInstance(...)"
            D1.i.d(r1, r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = "os"
            com.chaquo.python.PyObject r2 = r1.getModule(r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "getModule(...)"
            D1.i.d(r2, r3)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "environ"
            java.lang.Object r3 = r2.get(r3)     // Catch: java.lang.Throwable -> L2a
            com.chaquo.python.PyObject r3 = (com.chaquo.python.PyObject) r3     // Catch: java.lang.Throwable -> L2a
            if (r3 == 0) goto L56
            java.lang.String r4 = "__setitem__"
            java.lang.String r5 = "LUCKYHUB_ROOT"
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r0}     // Catch: java.lang.Throwable -> L2a
            r3.callAttr(r4, r5)     // Catch: java.lang.Throwable -> L2a
        L56:
            java.lang.String r3 = "putenv"
            java.lang.String r4 = "LUCKYHUB_ROOT"
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r0}     // Catch: java.lang.Throwable -> L2a
            r2.callAttr(r3, r4)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "environ"
            java.lang.Object r3 = r2.get(r3)     // Catch: java.lang.Throwable -> L2a
            com.chaquo.python.PyObject r3 = (com.chaquo.python.PyObject) r3     // Catch: java.lang.Throwable -> L2a
            if (r3 == 0) goto L78
            java.lang.String r4 = "__setitem__"
            java.lang.String r5 = "SURESH_ENGINE_DIR"
            java.lang.String r6 = ""
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}     // Catch: java.lang.Throwable -> L2a
            r3.callAttr(r4, r5)     // Catch: java.lang.Throwable -> L2a
        L78:
            java.lang.String r3 = "putenv"
            java.lang.String r4 = "SURESH_ENGINE_DIR"
            java.lang.String r5 = ""
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}     // Catch: java.lang.Throwable -> L2a
            r2.callAttr(r3, r4)     // Catch: java.lang.Throwable -> L2a
            android.content.Context r2 = r7.f6072b     // Catch: java.lang.Throwable -> L2a
            android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Throwable -> L2a
            int r3 = com.guild.glory.updated.dbs3.R$raw.dbsvault     // Catch: java.lang.Throwable -> L2a
            java.io.InputStream r2 = r2.openRawResource(r3)     // Catch: java.lang.Throwable -> L2a
            D1.i.b(r2)     // Catch: java.lang.Throwable -> Ldf
            byte[] r3 = i0.c.D(r2)     // Catch: java.lang.Throwable -> Ldf
            r4 = 0
            F1.a.t(r2, r4)     // Catch: java.lang.Throwable -> L2a
            android.content.Context r2 = r7.f6072b     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = r2.getPackageName()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r5 = "getPackageName(...)"
            D1.i.d(r2, r5)     // Catch: java.lang.Throwable -> L2a
            byte[] r2 = com.guild.glory.updated.dbs3.engine.NativeVault.decrypt(r3, r2)     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto Ld7
            r3 = 2
            java.lang.String r3 = android.util.Base64.encodeToString(r2, r3)     // Catch: java.lang.Throwable -> L2a
            r5 = 0
            java.util.Arrays.fill(r2, r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = "dbs_boot"
            com.chaquo.python.PyObject r2 = r1.getModule(r2)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r5 = "install"
            java.lang.Object[] r0 = new java.lang.Object[]{r3, r0}     // Catch: java.lang.Throwable -> L2a
            r2.callAttr(r5, r0)     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "android_engine"
            r1.getModule(r0)     // Catch: java.lang.Throwable -> L2a
            r0 = 1
            r7.f6073c = r0     // Catch: java.lang.Throwable -> L2a
            r7.f6074d = r4     // Catch: java.lang.Throwable -> L2a
            java.lang.String r0 = "DevelopBySureshEngine"
            java.lang.String r1 = "Android engine imported from memory vault"
            android.util.Log.i(r0, r1)     // Catch: java.lang.Throwable -> L2a
            goto Lf3
        Ld7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2a
            java.lang.String r1 = "Engine vault verification failed"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L2a
            throw r0     // Catch: java.lang.Throwable -> L2a
        Ldf:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> Le1
        Le1:
            r1 = move-exception
            F1.a.t(r2, r0)     // Catch: java.lang.Throwable -> L2a
            throw r1     // Catch: java.lang.Throwable -> L2a
        Le6:
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> Lf5
            r7.f6074d = r1     // Catch: java.lang.Throwable -> Lf5
            java.lang.String r1 = "DevelopBySureshEngine"
            java.lang.String r2 = "Python init failed"
            android.util.Log.e(r1, r2, r0)     // Catch: java.lang.Throwable -> Lf5
        Lf3:
            monitor-exit(r7)
            return
        Lf5:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> Lf5
            throw r0
    }

    public final void d() {
            r4 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            p1.t r2 = new p1.t
            java.lang.String r3 = "stop"
            r2.<init>(r0, r4, r3, r1)
            java.util.concurrent.ExecutorService r0 = r4.f6071a
            r0.execute(r2)
            return
    }
}
