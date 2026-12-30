package p1;
/* renamed from: p1.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class RunnableC0720t implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f6065d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ p1.C0721u f6066e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.String f6067f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object[] f6068g;

    public /* synthetic */ RunnableC0720t(boolean r1, p1.C0721u r2, java.lang.String r3, java.lang.Object[] r4) {
            r0 = this;
            r0.<init>()
            r0.f6065d = r1
            r0.f6066e = r2
            r0.f6067f = r3
            r0.f6068g = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            boolean r0 = r5.f6065d
            p1.u r1 = r5.f6066e
            java.lang.String r2 = r5.f6067f
            java.lang.Object[] r3 = r5.f6068g
            if (r0 == 0) goto L1e
            boolean r0 = p1.AbstractC0718r.g()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L19
            boolean r0 = p1.AbstractC0718r.j()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L1e
            goto L19
        L17:
            r0 = move-exception
            goto L41
        L19:
            java.lang.String r0 = "Service is temporarily unavailable"
            r1.f6074d = r0     // Catch: java.lang.Throwable -> L17
            goto L52
        L1e:
            boolean r0 = r1.f6073c     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L25
            r1.c()     // Catch: java.lang.Throwable -> L17
        L25:
            boolean r0 = r1.f6073c     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L52
            com.chaquo.python.Python r0 = com.chaquo.python.Python.getInstance()     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = "android_engine"
            com.chaquo.python.PyObject r0 = r0.getModule(r4)     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = "getModule(...)"
            D1.i.d(r0, r4)     // Catch: java.lang.Throwable -> L17
            int r4 = r3.length     // Catch: java.lang.Throwable -> L17
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)     // Catch: java.lang.Throwable -> L17
            r0.callAttr(r2, r3)     // Catch: java.lang.Throwable -> L17
            goto L52
        L41:
            java.lang.String r3 = r0.toString()
            r1.f6074d = r3
            java.lang.String r1 = " failed"
            java.lang.String r1 = r2.concat(r1)
            java.lang.String r2 = "DevelopBySureshEngine"
            android.util.Log.e(r2, r1, r0)
        L52:
            return
    }
}
