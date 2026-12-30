package androidx.compose.animation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class EnterExitTransitionElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final m.h0 f3403a;

    /* renamed from: b  reason: collision with root package name */
    public final l.C0418D f3404b;

    /* renamed from: c  reason: collision with root package name */
    public final l.C0419E f3405c;

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function0 f3406d;

    /* renamed from: e  reason: collision with root package name */
    public final l.v f3407e;

    public EnterExitTransitionElement(m.h0 r1, l.C0418D r2, l.C0419E r3, kotlin.jvm.functions.Function0 r4, l.v r5) {
            r0 = this;
            r0.<init>()
            r0.f3403a = r1
            r0.f3404b = r2
            r0.f3405c = r3
            r0.f3406d = r4
            r0.f3407e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.animation.EnterExitTransitionElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.EnterExitTransitionElement r5 = (androidx.compose.animation.EnterExitTransitionElement) r5
            m.h0 r1 = r5.f3403a
            m.h0 r3 = r4.f3403a
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            r1 = 0
            boolean r3 = D1.i.a(r1, r1)
            if (r3 != 0) goto L1f
            return r2
        L1f:
            boolean r3 = D1.i.a(r1, r1)
            if (r3 != 0) goto L26
            return r2
        L26:
            boolean r1 = D1.i.a(r1, r1)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            l.D r1 = r4.f3404b
            l.D r3 = r5.f3404b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            l.E r1 = r4.f3405c
            l.E r3 = r5.f3405c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            kotlin.jvm.functions.Function0 r1 = r4.f3406d
            kotlin.jvm.functions.Function0 r3 = r5.f3406d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            l.v r1 = r4.f3407e
            l.v r5 = r5.f3407e
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L59
            return r2
        L59:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            m.h0 r0 = r2.f3403a
            int r0 = r0.hashCode()
            r1 = 923521(0xe1781, float:1.294129E-39)
            int r0 = r0 * r1
            l.D r1 = r2.f3404b
            l.L r1 = r1.f4534a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            l.E r0 = r2.f3405c
            l.L r0 = r0.f4537a
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0 r1 = r2.f3406d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            l.v r0 = r2.f3407e
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r6 = this;
            l.C r0 = new l.C
            l.D r1 = r6.f3404b
            l.E r2 = r6.f3405c
            m.h0 r3 = r6.f3403a
            kotlin.jvm.functions.Function0 r4 = r6.f3406d
            l.v r5 = r6.f3407e
            r0.<init>()
            r0.f4526q = r3
            r0.f4527r = r1
            r0.f4528s = r2
            r0.f4529t = r4
            r0.f4530u = r5
            long r1 = l.s.f4597a
            r0.f4531v = r1
            r1 = 15
            r2 = 0
            F1.a.b(r2, r2, r1)
            l.B r1 = new l.B
            r1.<init>(r0, r2)
            l.B r1 = new l.B
            r2 = 1
            r1.<init>(r0, r2)
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            l.C r2 = (l.C0417C) r2
            m.h0 r0 = r1.f3403a
            r2.f4526q = r0
            l.D r0 = r1.f3404b
            r2.f4527r = r0
            l.E r0 = r1.f3405c
            r2.f4528s = r0
            kotlin.jvm.functions.Function0 r0 = r1.f3406d
            r2.f4529t = r0
            l.v r0 = r1.f3407e
            r2.f4530u = r0
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EnterExitTransitionElement(transition="
            r0.<init>(r1)
            m.h0 r1 = r2.f3403a
            r0.append(r1)
            java.lang.String r1 = ", sizeAnimation=null, offsetAnimation=null, slideAnimation=null, enter="
            r0.append(r1)
            l.D r1 = r2.f3404b
            r0.append(r1)
            java.lang.String r1 = ", exit="
            r0.append(r1)
            l.E r1 = r2.f3405c
            r0.append(r1)
            java.lang.String r1 = ", isEnabled="
            r0.append(r1)
            kotlin.jvm.functions.Function0 r1 = r2.f3406d
            r0.append(r1)
            java.lang.String r1 = ", graphicsLayerBlock="
            r0.append(r1)
            l.v r1 = r2.f3407e
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
