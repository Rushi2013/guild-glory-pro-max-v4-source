package r0;
/* renamed from: r0.b0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0811b0 extends M1.AbstractC0152s {

    /* renamed from: p  reason: collision with root package name */
    public static final r1.C0869k f6760p = null;

    /* renamed from: q  reason: collision with root package name */
    public static final G1.b f6761q = null;

    /* renamed from: f  reason: collision with root package name */
    public final android.view.Choreographer f6762f;

    /* renamed from: g  reason: collision with root package name */
    public final android.os.Handler f6763g;

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.Object f6764h;

    /* renamed from: i  reason: collision with root package name */
    public final s1.j f6765i;

    /* renamed from: j  reason: collision with root package name */
    public java.util.ArrayList f6766j;

    /* renamed from: k  reason: collision with root package name */
    public java.util.ArrayList f6767k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f6768l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f6769m;

    /* renamed from: n  reason: collision with root package name */
    public final r0.Choreographer$FrameCallbackC0809a0 f6770n;

    /* renamed from: o  reason: collision with root package name */
    public final G.C0106l0 f6771o;

    static {
            r0.S r0 = r0.S.f6694l
            r1.k r0 = Y.h.z(r0)
            r0.C0811b0.f6760p = r0
            G1.b r0 = new G1.b
            r1 = 1
            r0.<init>(r1)
            r0.C0811b0.f6761q = r0
            return
    }

    public C0811b0(android.view.Choreographer r1, android.os.Handler r2) {
            r0 = this;
            r0.<init>()
            r0.f6762f = r1
            r0.f6763g = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r0.f6764h = r2
            s1.j r2 = new s1.j
            r2.<init>()
            r0.f6765i = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f6766j = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f6767k = r2
            r0.a0 r2 = new r0.a0
            r2.<init>(r0)
            r0.f6770n = r2
            G.l0 r2 = new G.l0
            r2.<init>(r1, r0)
            r0.f6771o = r2
            return
    }

    public static final void l(r0.C0811b0 r4) {
        L0:
            java.lang.Object r0 = r4.f6764h
            monitor-enter(r0)
            s1.j r1 = r4.f6765i     // Catch: java.lang.Throwable -> L4a
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L4a
            r3 = 0
            if (r2 == 0) goto Le
            r1 = r3
            goto L12
        Le:
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L4a
        L12:
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r0)
        L15:
            if (r1 == 0) goto L32
            r1.run()
            java.lang.Object r0 = r4.f6764h
            monitor-enter(r0)
            s1.j r1 = r4.f6765i     // Catch: java.lang.Throwable -> L2f
            boolean r2 = r1.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L27
            r1 = r3
            goto L2b
        L27:
            java.lang.Object r1 = r1.removeFirst()     // Catch: java.lang.Throwable -> L2f
        L2b:
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r0)
            goto L15
        L2f:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L32:
            java.lang.Object r0 = r4.f6764h
            monitor-enter(r0)
            s1.j r1 = r4.f6765i     // Catch: java.lang.Throwable -> L41
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L41
            if (r1 == 0) goto L43
            r1 = 0
            r4.f6768l = r1     // Catch: java.lang.Throwable -> L41
            goto L44
        L41:
            r4 = move-exception
            goto L48
        L43:
            r1 = 1
        L44:
            monitor-exit(r0)
            if (r1 != 0) goto L0
            return
        L48:
            monitor-exit(r0)
            throw r4
        L4a:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    @Override // M1.AbstractC0152s
    public final void i(v1.i r3, java.lang.Runnable r4) {
            r2 = this;
            java.lang.Object r3 = r2.f6764h
            monitor-enter(r3)
            s1.j r0 = r2.f6765i     // Catch: java.lang.Throwable -> L24
            r0.addLast(r4)     // Catch: java.lang.Throwable -> L24
            boolean r4 = r2.f6768l     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L26
            r4 = 1
            r2.f6768l = r4     // Catch: java.lang.Throwable -> L24
            android.os.Handler r0 = r2.f6763g     // Catch: java.lang.Throwable -> L24
            r0.a0 r1 = r2.f6770n     // Catch: java.lang.Throwable -> L24
            r0.post(r1)     // Catch: java.lang.Throwable -> L24
            boolean r0 = r2.f6769m     // Catch: java.lang.Throwable -> L24
            if (r0 != 0) goto L26
            r2.f6769m = r4     // Catch: java.lang.Throwable -> L24
            android.view.Choreographer r4 = r2.f6762f     // Catch: java.lang.Throwable -> L24
            r0.a0 r0 = r2.f6770n     // Catch: java.lang.Throwable -> L24
            r4.postFrameCallback(r0)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r4 = move-exception
            goto L28
        L26:
            monitor-exit(r3)
            return
        L28:
            monitor-exit(r3)
            throw r4
    }
}
