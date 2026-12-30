package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class z implements android.view.View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final r.RunnableC0784B f3190a;

    /* renamed from: b  reason: collision with root package name */
    public Y0.S f3191b;

    public z(android.view.View r2, r.RunnableC0784B r3) {
            r1 = this;
            r1.<init>()
            r1.f3190a = r3
            int r3 = Y0.AbstractC0197u.f3180a
            Y0.S r2 = Y0.AbstractC0194q.a(r2)
            if (r2 == 0) goto L2d
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 30
            if (r3 < r0) goto L19
            Y0.H r3 = new Y0.H
            r3.<init>(r2)
            goto L28
        L19:
            r0 = 29
            if (r3 < r0) goto L23
            Y0.G r3 = new Y0.G
            r3.<init>(r2)
            goto L28
        L23:
            Y0.F r3 = new Y0.F
            r3.<init>(r2)
        L28:
            Y0.S r2 = r3.b()
            goto L2e
        L2d:
            r2 = 0
        L2e:
            r1.f3191b = r2
            return
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final android.view.WindowInsets onApplyWindowInsets(android.view.View r20, android.view.WindowInsets r21) {
            r19 = this;
            r0 = r19
            r7 = r20
            r8 = r21
            r1 = 1
            r2 = 8
            boolean r3 = r20.isLaidOut()
            if (r3 != 0) goto L1a
            Y0.S r1 = Y0.S.b(r20, r21)
            r0.f3191b = r1
            android.view.WindowInsets r1 = Y0.A.h(r20, r21)
            return r1
        L1a:
            Y0.S r9 = Y0.S.b(r20, r21)
            Y0.S r3 = r0.f3191b
            if (r3 != 0) goto L2a
            int r3 = Y0.AbstractC0197u.f3180a
            Y0.S r3 = Y0.AbstractC0194q.a(r20)
            r0.f3191b = r3
        L2a:
            Y0.S r3 = r0.f3191b
            if (r3 != 0) goto L35
            r0.f3191b = r9
            android.view.WindowInsets r1 = Y0.A.h(r20, r21)
            return r1
        L35:
            r.B r3 = Y0.A.i(r20)
            if (r3 == 0) goto L48
            android.view.WindowInsets r3 = r3.f6421d
            boolean r3 = java.util.Objects.equals(r3, r8)
            if (r3 == 0) goto L48
            android.view.WindowInsets r1 = Y0.A.h(r20, r21)
            return r1
        L48:
            Y0.S r3 = r0.f3191b
            r6 = r1
            r5 = 0
        L4c:
            Y0.O r10 = r9.f3149a
            r11 = 256(0x100, float:3.59E-43)
            if (r6 > r11) goto L65
            T0.a r10 = r10.f(r6)
            Y0.O r11 = r3.f3149a
            T0.a r11 = r11.f(r6)
            boolean r10 = r10.equals(r11)
            if (r10 != 0) goto L63
            r5 = r5 | r6
        L63:
            int r6 = r6 << r1
            goto L4c
        L65:
            if (r5 != 0) goto L6c
            android.view.WindowInsets r1 = Y0.A.h(r20, r21)
            return r1
        L6c:
            Y0.S r6 = r0.f3191b
            r1 = r5 & 8
            if (r1 == 0) goto L88
            T0.a r1 = r10.f(r2)
            int r1 = r1.f2892d
            Y0.O r3 = r6.f3149a
            T0.a r3 = r3.f(r2)
            int r3 = r3.f2892d
            if (r1 <= r3) goto L85
            android.view.animation.PathInterpolator r1 = Y0.A.f3112d
            goto L8a
        L85:
            e1.a r1 = Y0.A.f3113e
            goto L8a
        L88:
            android.view.animation.DecelerateInterpolator r1 = Y0.A.f3114f
        L8a:
            Y0.E r11 = new Y0.E
            r12 = 160(0xa0, double:7.9E-322)
            r11.<init>(r5, r1, r12)
            Y0.D r1 = r11.f3122a
            r3 = 0
            r1.c(r3)
            r1 = 2
            float[] r1 = new float[r1]
            r1 = {x013a: FILL_ARRAY_DATA  , data: [0, 1065353216} // fill-array
            android.animation.ValueAnimator r1 = android.animation.ValueAnimator.ofFloat(r1)
            Y0.D r3 = r11.f3122a
            long r12 = r3.a()
            android.animation.ValueAnimator r12 = r1.setDuration(r12)
            T0.a r1 = r10.f(r5)
            Y0.O r3 = r6.f3149a
            T0.a r3 = r3.f(r5)
            int r10 = r1.f2889a
            int r13 = r3.f2889a
            int r10 = java.lang.Math.min(r10, r13)
            int r13 = r1.f2890b
            int r14 = r3.f2890b
            int r15 = java.lang.Math.min(r13, r14)
            int r4 = r1.f2891c
            int r2 = r3.f2891c
            int r0 = java.lang.Math.min(r4, r2)
            r16 = r12
            int r12 = r1.f2892d
            r17 = r5
            int r5 = r3.f2892d
            r18 = r6
            int r6 = java.lang.Math.min(r12, r5)
            T0.a r0 = T0.a.b(r10, r15, r0, r6)
            int r1 = r1.f2889a
            int r3 = r3.f2889a
            int r1 = java.lang.Math.max(r1, r3)
            int r3 = java.lang.Math.max(r13, r14)
            int r2 = java.lang.Math.max(r4, r2)
            int r4 = java.lang.Math.max(r12, r5)
            T0.a r1 = T0.a.b(r1, r3, r2, r4)
            y.s r10 = new y.s
            r2 = 8
            r10.<init>(r0, r2, r1)
            r0 = 0
            Y0.A.e(r7, r8, r0)
            Y0.x r0 = new Y0.x
            r1 = r0
            r2 = r11
            r3 = r9
            r4 = r18
            r5 = r17
            r6 = r20
            r1.<init>(r2, r3, r4, r5, r6)
            r1 = r16
            r1.addUpdateListener(r0)
            Y0.y r0 = new Y0.y
            r0.<init>(r11, r7)
            r1.addListener(r0)
            N1.c r0 = new N1.c
            r0.<init>(r7, r11, r10, r1)
            Y0.k r1 = new Y0.k
            r1.<init>(r7, r0)
            android.view.ViewTreeObserver r0 = r20.getViewTreeObserver()
            r0.addOnPreDrawListener(r1)
            r7.addOnAttachStateChangeListener(r1)
            r0 = r19
            r0.f3191b = r9
            android.view.WindowInsets r1 = Y0.A.h(r20, r21)
            return r1
    }
}
