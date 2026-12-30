package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x implements android.animation.ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Y0.E f3183a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Y0.S f3184b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Y0.S f3185c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3186d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ android.view.View f3187e;

    public x(Y0.E r1, Y0.S r2, Y0.S r3, int r4, android.view.View r5) {
            r0 = this;
            r0.<init>()
            r0.f3183a = r1
            r0.f3184b = r2
            r0.f3185c = r3
            r0.f3186d = r4
            r0.f3187e = r5
            return
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(android.animation.ValueAnimator r18) {
            r17 = this;
            r0 = r17
            float r2 = r18.getAnimatedFraction()
            Y0.E r3 = r0.f3183a
            Y0.D r4 = r3.f3122a
            r4.c(r2)
            Y0.D r2 = r3.f3122a
            float r2 = r2.b()
            android.view.animation.PathInterpolator r4 = Y0.A.f3112d
            int r4 = android.os.Build.VERSION.SDK_INT
            Y0.S r5 = r0.f3184b
            r6 = 30
            if (r4 < r6) goto L23
            Y0.H r4 = new Y0.H
            r4.<init>(r5)
            goto L32
        L23:
            r6 = 29
            if (r4 < r6) goto L2d
            Y0.G r4 = new Y0.G
            r4.<init>(r5)
            goto L32
        L2d:
            Y0.F r4 = new Y0.F
            r4.<init>(r5)
        L32:
            r6 = 1
        L33:
            r7 = 256(0x100, float:3.59E-43)
            if (r6 > r7) goto Lbc
            int r7 = r0.f3186d
            r7 = r7 & r6
            Y0.O r8 = r5.f3149a
            if (r7 != 0) goto L4c
            T0.a r7 = r8.f(r6)
            r4.c(r6, r7)
            r18 = r2
            r16 = r3
            r11 = r4
        L4a:
            r1 = 1
            goto Lb4
        L4c:
            T0.a r7 = r8.f(r6)
            Y0.S r8 = r0.f3185c
            Y0.O r8 = r8.f3149a
            T0.a r8 = r8.f(r6)
            int r9 = r7.f2889a
            int r10 = r8.f2889a
            int r10 = r9 - r10
            float r10 = (float) r10
            r11 = 1065353216(0x3f800000, float:1.0)
            float r11 = r11 - r2
            float r10 = r10 * r11
            double r12 = (double) r10
            r14 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r12 = r12 + r14
            int r10 = (int) r12
            int r12 = r8.f2890b
            int r13 = r7.f2890b
            int r12 = r13 - r12
            float r12 = (float) r12
            float r12 = r12 * r11
            r18 = r2
            double r1 = (double) r12
            double r1 = r1 + r14
            int r1 = (int) r1
            int r2 = r8.f2891c
            int r12 = r7.f2891c
            int r2 = r12 - r2
            float r2 = (float) r2
            float r2 = r2 * r11
            r16 = r3
            double r2 = (double) r2
            double r2 = r2 + r14
            int r2 = (int) r2
            int r3 = r8.f2892d
            int r8 = r7.f2892d
            int r3 = r8 - r3
            float r3 = (float) r3
            float r3 = r3 * r11
            r11 = r4
            double r3 = (double) r3
            double r3 = r3 + r14
            int r3 = (int) r3
            int r9 = r9 - r10
            r4 = 0
            int r9 = java.lang.Math.max(r4, r9)
            int r13 = r13 - r1
            int r13 = java.lang.Math.max(r4, r13)
            int r12 = r12 - r2
            int r12 = java.lang.Math.max(r4, r12)
            int r8 = r8 - r3
            int r4 = java.lang.Math.max(r4, r8)
            if (r9 != r10) goto Lac
            if (r13 != r1) goto Lac
            if (r12 != r2) goto Lac
            if (r4 != r3) goto Lac
            goto Lb0
        Lac:
            T0.a r7 = T0.a.b(r9, r13, r12, r4)
        Lb0:
            r11.c(r6, r7)
            goto L4a
        Lb4:
            int r6 = r6 << r1
            r2 = r18
            r4 = r11
            r3 = r16
            goto L33
        Lbc:
            r16 = r3
            r11 = r4
            Y0.S r1 = r11.b()
            java.util.Collections.singletonList(r16)
            android.view.View r2 = r0.f3187e
            Y0.A.f(r2, r1)
            return
    }
}
