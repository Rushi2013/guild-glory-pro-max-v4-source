package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class ClickableElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final q.C0735i f3412a;

    /* renamed from: b  reason: collision with root package name */
    public final n.O f3413b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3414c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f3415d;

    /* renamed from: e  reason: collision with root package name */
    public final x0.f f3416e;

    /* renamed from: f  reason: collision with root package name */
    public final kotlin.jvm.functions.Function0 f3417f;

    public ClickableElement(q.C0735i r1, n.O r2, boolean r3, java.lang.String r4, x0.f r5, kotlin.jvm.functions.Function0 r6) {
            r0 = this;
            r0.<init>()
            r0.f3412a = r1
            r0.f3413b = r2
            r0.f3414c = r3
            r0.f3415d = r4
            r0.f3416e = r5
            r0.f3417f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<androidx.compose.foundation.ClickableElement> r3 = androidx.compose.foundation.ClickableElement.class
            if (r3 == r2) goto L11
            return r1
        L11:
            androidx.compose.foundation.ClickableElement r5 = (androidx.compose.foundation.ClickableElement) r5
            q.i r2 = r4.f3412a
            q.i r3 = r5.f3412a
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L1e
            return r1
        L1e:
            n.O r2 = r4.f3413b
            n.O r3 = r5.f3413b
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L29
            return r1
        L29:
            boolean r2 = r4.f3414c
            boolean r3 = r5.f3414c
            if (r2 == r3) goto L30
            return r1
        L30:
            java.lang.String r2 = r4.f3415d
            java.lang.String r3 = r5.f3415d
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L3b
            return r1
        L3b:
            x0.f r2 = r4.f3416e
            x0.f r3 = r5.f3416e
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L46
            return r1
        L46:
            kotlin.jvm.functions.Function0 r2 = r4.f3417f
            kotlin.jvm.functions.Function0 r5 = r5.f3417f
            if (r2 == r5) goto L4d
            return r1
        L4d:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            q.i r1 = r4.f3412a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            r2 = 31
            int r1 = r1 * r2
            n.O r3 = r4.f3413b
            if (r3 == 0) goto L17
            int r3 = r3.hashCode()
            goto L18
        L17:
            r3 = r0
        L18:
            int r1 = r1 + r3
            int r1 = r1 * r2
            boolean r3 = r4.f3414c
            int r1 = A.AbstractC0016m.c(r1, r2, r3)
            java.lang.String r3 = r4.f3415d
            if (r3 == 0) goto L29
            int r3 = r3.hashCode()
            goto L2a
        L29:
            r3 = r0
        L2a:
            int r1 = r1 + r3
            int r1 = r1 * r2
            x0.f r3 = r4.f3416e
            if (r3 == 0) goto L36
            int r0 = r3.f7794a
            int r0 = java.lang.Integer.hashCode(r0)
        L36:
            int r1 = r1 + r0
            int r1 = r1 * r2
            kotlin.jvm.functions.Function0 r0 = r4.f3417f
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r8 = this;
            n.s r7 = new n.s
            boolean r3 = r8.f3414c
            java.lang.String r4 = r8.f3415d
            q.i r1 = r8.f3412a
            n.O r2 = r8.f3413b
            x0.f r5 = r8.f3416e
            kotlin.jvm.functions.Function0 r6 = r8.f3417f
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // q0.S
    public final void l(S.p r8) {
            r7 = this;
            n.s r8 = (n.C0498s) r8
            q.i r0 = r8.f5108G
            q.i r1 = r7.f3412a
            boolean r0 = D1.i.a(r0, r1)
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L17
            r8.z0()
            r8.f5108G = r1
            r8.f5111s = r1
            r0 = r3
            goto L18
        L17:
            r0 = r2
        L18:
            n.O r1 = r8.f5112t
            n.O r4 = r7.f3413b
            boolean r1 = D1.i.a(r1, r4)
            if (r1 != 0) goto L25
            r8.f5112t = r4
            r0 = r3
        L25:
            boolean r1 = r8.f5115w
            boolean r4 = r7.f3414c
            n.E r5 = r8.f5118z
            if (r1 == r4) goto L46
            n.A r1 = r8.f5117y
            if (r4 == 0) goto L38
            r8.w0(r1)
            r8.w0(r5)
            goto L41
        L38:
            r8.x0(r1)
            r8.x0(r5)
            r8.z0()
        L41:
            q0.AbstractC0754f.o(r8)
            r8.f5115w = r4
        L46:
            java.lang.String r1 = r8.f5113u
            java.lang.String r4 = r7.f3415d
            boolean r1 = D1.i.a(r1, r4)
            if (r1 != 0) goto L55
            r8.f5113u = r4
            q0.AbstractC0754f.o(r8)
        L55:
            x0.f r1 = r8.f5114v
            x0.f r4 = r7.f3416e
            boolean r1 = D1.i.a(r1, r4)
            if (r1 != 0) goto L64
            r8.f5114v = r4
            q0.AbstractC0754f.o(r8)
        L64:
            kotlin.jvm.functions.Function0 r1 = r7.f3417f
            r8.f5116x = r1
            boolean r1 = r8.f5109H
            q.i r4 = r8.f5108G
            if (r4 != 0) goto L74
            n.O r6 = r8.f5112t
            if (r6 == 0) goto L74
            r6 = r3
            goto L75
        L74:
            r6 = r2
        L75:
            if (r1 == r6) goto L87
            if (r4 != 0) goto L7e
            n.O r1 = r8.f5112t
            if (r1 == 0) goto L7e
            r2 = r3
        L7e:
            r8.f5109H = r2
            if (r2 != 0) goto L87
            q0.l r1 = r8.B
            if (r1 != 0) goto L87
            goto L88
        L87:
            r3 = r0
        L88:
            if (r3 == 0) goto L9d
            q0.l r0 = r8.B
            if (r0 != 0) goto L92
            boolean r1 = r8.f5109H
            if (r1 != 0) goto L9d
        L92:
            if (r0 == 0) goto L97
            r8.x0(r0)
        L97:
            r0 = 0
            r8.B = r0
            r8.A0()
        L9d:
            q.i r8 = r8.f5111s
            r5.z0(r8)
            return
    }
}
