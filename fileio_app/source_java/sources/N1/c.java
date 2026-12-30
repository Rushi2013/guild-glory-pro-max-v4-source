package N1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2051d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f2052e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2053f;

    public c(M1.C0140f r2, N1.d r3) {
            r1 = this;
            r0 = 0
            r1.f2051d = r0
            r1.<init>()
            r1.f2052e = r2
            r1.f2053f = r3
            return
    }

    public c(R1.h r2, java.lang.Runnable r3) {
            r1 = this;
            r0 = 1
            r1.f2051d = r0
            r1.<init>()
            r1.f2053f = r2
            r1.f2052e = r3
            return
    }

    public c(android.view.View r1, Y0.E r2, y.s r3, android.animation.ValueAnimator r4) {
            r0 = this;
            r2 = 2
            r0.f2051d = r2
            r0.<init>()
            r0.f2052e = r1
            r0.f2053f = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f2051d
            switch(r0) {
                case 0: goto L3f;
                case 1: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f2052e
            android.view.View r0 = (android.view.View) r0
            Y0.A.g(r0)
            java.lang.Object r0 = r3.f2053f
            android.animation.ValueAnimator r0 = (android.animation.ValueAnimator) r0
            r0.start()
            return
        L14:
            r0 = 0
        L15:
            java.lang.Object r1 = r3.f2052e     // Catch: java.lang.Throwable -> L1d
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L1d
            r1.run()     // Catch: java.lang.Throwable -> L1d
            goto L23
        L1d:
            r1 = move-exception
            v1.j r2 = v1.j.f7354d
            M1.AbstractC0157x.k(r1, r2)
        L23:
            java.lang.Object r1 = r3.f2053f
            R1.h r1 = (R1.h) r1
            java.lang.Runnable r2 = r1.l()
            if (r2 != 0) goto L2e
            goto L3e
        L2e:
            r3.f2052e = r2
            int r0 = r0 + 1
            r2 = 16
            if (r0 < r2) goto L15
            T1.l r0 = r1.f2793f
            r0.getClass()
            r0.i(r1, r3)
        L3e:
            return
        L3f:
            java.lang.Object r0 = r3.f2052e
            M1.f r0 = (M1.C0140f) r0
            java.lang.Object r1 = r3.f2053f
            N1.d r1 = (N1.d) r1
            r0.E(r1)
            return
    }
}
