package j1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class f implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4388d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f4389e;

    public /* synthetic */ f(android.content.Context r1, int r2) {
            r0 = this;
            r0.f4388d = r2
            r0.f4389e = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r11 = this;
            r0 = 0
            int r1 = r11.f4388d
            switch(r1) {
                case 0: goto L8e;
                case 1: goto L81;
                default: goto L6;
            }
        L6:
            android.content.Context r1 = r11.f4389e
            java.lang.String r2 = "install_id"
            java.lang.String r3 = "profile_sync_state"
            android.content.SharedPreferences r0 = r1.getSharedPreferences(r3, r0)     // Catch: java.lang.Throwable -> L38
            r3 = 0
            java.lang.String r3 = r0.getString(r2, r3)     // Catch: java.lang.Throwable -> L38
            java.lang.String r4 = "toString(...)"
            if (r3 != 0) goto L3a
            java.util.UUID r3 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L38
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L38
            D1.i.d(r3, r4)     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = "-"
            java.lang.String r6 = ""
            java.lang.String r3 = L1.n.n0(r3, r5, r6)     // Catch: java.lang.Throwable -> L38
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Throwable -> L38
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r3)     // Catch: java.lang.Throwable -> L38
            r0.apply()     // Catch: java.lang.Throwable -> L38
            goto L3a
        L38:
            r0 = move-exception
            goto L79
        L3a:
            java.io.File r0 = p1.AbstractC0718r.f6036a     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = r1.getPackageName()     // Catch: java.lang.Throwable -> L38
            java.lang.String r2 = "getPackageName(...)"
            D1.i.d(r0, r2)     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = p1.AbstractC0718r.e(r0)     // Catch: java.lang.Throwable -> L38
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L38
            r2.<init>()     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = "firstSeen"
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L38
            org.json.JSONObject r2 = r2.put(r5, r6)     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = "dev"
            org.json.JSONObject r2 = r2.put(r5, r3)     // Catch: java.lang.Throwable -> L38
            java.lang.String r5 = "app"
            java.lang.String r1 = r1.getPackageName()     // Catch: java.lang.Throwable -> L38
            org.json.JSONObject r1 = r2.put(r5, r1)     // Catch: java.lang.Throwable -> L38
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L38
            D1.i.d(r1, r4)     // Catch: java.lang.Throwable -> L38
            java.util.concurrent.ExecutorService r2 = p1.AbstractC0713m.f6003a     // Catch: java.lang.Throwable -> L38
            java.lang.String r0 = p1.AbstractC0718r.f(r0, r3)     // Catch: java.lang.Throwable -> L38
            p1.AbstractC0713m.a(r0, r1)     // Catch: java.lang.Throwable -> L38
            goto L80
        L79:
            java.lang.String r1 = "InstallPing"
            java.lang.String r2 = "presence failed"
            android.util.Log.w(r1, r2, r0)
        L80:
            return
        L81:
            j1.c r1 = new j1.c
            r1.<init>()
            E0.a r2 = j1.e.f4378a
            android.content.Context r3 = r11.f4389e
            j1.e.s(r3, r1, r2, r0)
            return
        L8e:
            java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r9 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.LinkedBlockingQueue r10 = new java.util.concurrent.LinkedBlockingQueue
            r10.<init>()
            r6 = 1
            r7 = 0
            r5 = 0
            r4 = r0
            r4.<init>(r5, r6, r7, r9, r10)
            j1.f r1 = new j1.f
            android.content.Context r2 = r11.f4389e
            r3 = 1
            r1.<init>(r2, r3)
            r0.execute(r1)
            return
    }
}
