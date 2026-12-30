package t;
/* renamed from: t.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class RunnableC0900b implements t.L, G.A0, java.lang.Runnable, android.view.Choreographer.FrameCallback {

    /* renamed from: j  reason: collision with root package name */
    public static long f7226j;

    /* renamed from: d  reason: collision with root package name */
    public final android.view.View f7227d;

    /* renamed from: e  reason: collision with root package name */
    public final I.d f7228e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f7229f;

    /* renamed from: g  reason: collision with root package name */
    public final android.view.Choreographer f7230g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7231h;

    /* renamed from: i  reason: collision with root package name */
    public long f7232i;

    public RunnableC0900b(android.view.View r5) {
            r4 = this;
            r4.<init>()
            r4.f7227d = r5
            I.d r0 = new I.d
            r1 = 16
            t.J[] r1 = new t.J[r1]
            r0.<init>(r1)
            r4.f7228e = r0
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r4.f7230g = r0
            long r0 = t.RunnableC0900b.f7226j
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L3f
            android.view.Display r0 = r5.getDisplay()
            boolean r5 = r5.isInEditMode()
            if (r5 != 0) goto L35
            if (r0 == 0) goto L35
            float r5 = r0.getRefreshRate()
            r0 = 1106247680(0x41f00000, float:30.0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L35
            goto L37
        L35:
            r5 = 1114636288(0x42700000, float:60.0)
        L37:
            r0 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r0 = (float) r0
            float r0 = r0 / r5
            long r0 = (long) r0
            t.RunnableC0900b.f7226j = r0
        L3f:
            return
    }

    @Override // G.A0
    public final void a() {
            r1 = this;
            r0 = 0
            r1.f7231h = r0
            android.view.View r0 = r1.f7227d
            r0.removeCallbacks(r1)
            android.view.Choreographer r0 = r1.f7230g
            r0.removeFrameCallback(r1)
            return
    }

    @Override // G.A0
    public final void b() {
            r1 = this;
            r0 = 1
            r1.f7231h = r0
            return
    }

    @Override // G.A0
    public final void c() {
            r0 = this;
            return
    }

    @Override // t.L
    public final void d(t.J r2) {
            r1 = this;
            I.d r0 = r1.f7228e
            r0.b(r2)
            boolean r2 = r1.f7229f
            if (r2 != 0) goto L11
            r2 = 1
            r1.f7229f = r2
            android.view.View r2 = r1.f7227d
            r2.post(r1)
        L11:
            return
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r2) {
            r1 = this;
            boolean r0 = r1.f7231h
            if (r0 == 0) goto Lb
            r1.f7232i = r2
            android.view.View r2 = r1.f7227d
            r2.post(r1)
        Lb:
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            I.d r0 = r8.f7228e
            boolean r1 = r0.k()
            r2 = 0
            if (r1 != 0) goto L55
            boolean r1 = r8.f7229f
            if (r1 == 0) goto L55
            boolean r1 = r8.f7231h
            if (r1 == 0) goto L55
            android.view.View r1 = r8.f7227d
            int r1 = r1.getWindowVisibility()
            if (r1 == 0) goto L1a
            goto L55
        L1a:
            long r3 = r8.f7232i
            long r5 = t.RunnableC0900b.f7226j
            long r3 = r3 + r5
            t.a r1 = new t.a
            r1.<init>(r3)
            r3 = r2
        L25:
            boolean r4 = r0.l()
            if (r4 == 0) goto L4a
            if (r3 != 0) goto L4a
            long r4 = r1.a()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r5 = 1
            if (r4 <= 0) goto L44
            java.lang.Object[] r4 = r0.f1753d
            r4 = r4[r2]
            t.J r4 = (t.J) r4
            boolean r4 = r4.b(r1)
            if (r4 == 0) goto L46
        L44:
            r3 = r5
            goto L25
        L46:
            r0.n(r2)
            goto L25
        L4a:
            if (r3 == 0) goto L52
            android.view.Choreographer r0 = r8.f7230g
            r0.postFrameCallback(r8)
            goto L54
        L52:
            r8.f7229f = r2
        L54:
            return
        L55:
            r8.f7229f = r2
            return
    }
}
