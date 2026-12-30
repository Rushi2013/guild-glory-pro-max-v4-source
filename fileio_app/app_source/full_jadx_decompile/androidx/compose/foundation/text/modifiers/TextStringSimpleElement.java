package androidx.compose.foundation.text.modifiers;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class TextStringSimpleElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f3514a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1003G f3515b;

    /* renamed from: c  reason: collision with root package name */
    public final E0.e f3516c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3517d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3518e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3519f;

    /* renamed from: g  reason: collision with root package name */
    public final int f3520g;

    /* renamed from: h  reason: collision with root package name */
    public final A.Z f3521h;

    public TextStringSimpleElement(java.lang.String r1, z0.C1003G r2, E0.e r3, int r4, boolean r5, int r6, int r7, A.Z r8) {
            r0 = this;
            r0.<init>()
            r0.f3514a = r1
            r0.f3515b = r2
            r0.f3516c = r3
            r0.f3517d = r4
            r0.f3518e = r5
            r0.f3519f = r6
            r0.f3520g = r7
            r0.f3521h = r8
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.modifiers.TextStringSimpleElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.modifiers.TextStringSimpleElement r5 = (androidx.compose.foundation.text.modifiers.TextStringSimpleElement) r5
            A.Z r1 = r5.f3521h
            A.Z r3 = r4.f3521h
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f3514a
            java.lang.String r3 = r5.f3514a
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            z0.G r1 = r4.f3515b
            z0.G r3 = r5.f3515b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            E0.e r1 = r4.f3516c
            E0.e r3 = r5.f3516c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            int r1 = r4.f3517d
            int r3 = r5.f3517d
            boolean r1 = i0.c.p(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            boolean r1 = r4.f3518e
            boolean r3 = r5.f3518e
            if (r1 == r3) goto L4a
            return r2
        L4a:
            int r1 = r4.f3519f
            int r3 = r5.f3519f
            if (r1 == r3) goto L51
            return r2
        L51:
            int r1 = r4.f3520g
            int r5 = r5.f3520g
            if (r1 == r5) goto L58
            return r2
        L58:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f3514a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z0.G r2 = r3.f3515b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            E0.e r0 = r3.f3516c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f3517d
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            boolean r2 = r3.f3518e
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            int r2 = r3.f3519f
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f3520g
            int r0 = r0 + r2
            int r0 = r0 * r1
            A.Z r1 = r3.f3521h
            if (r1 == 0) goto L36
            int r1 = r1.hashCode()
            goto L37
        L36:
            r1 = 0
        L37:
            int r0 = r0 + r1
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            z.k r0 = new z.k
            r0.<init>()
            java.lang.String r1 = r2.f3514a
            r0.f8069q = r1
            z0.G r1 = r2.f3515b
            r0.f8070r = r1
            E0.e r1 = r2.f3516c
            r0.f8071s = r1
            int r1 = r2.f3517d
            r0.f8072t = r1
            boolean r1 = r2.f3518e
            r0.f8073u = r1
            int r1 = r2.f3519f
            r0.f8074v = r1
            int r1 = r2.f3520g
            r0.f8075w = r1
            A.Z r1 = r2.f3521h
            r0.f8076x = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r14) {
            r13 = this;
            z.k r14 = (z.C0996k) r14
            A.Z r0 = r14.f8076x
            A.Z r1 = r13.f3521h
            boolean r0 = D1.i.a(r1, r0)
            r14.f8076x = r1
            r1 = 0
            r2 = 1
            z0.G r3 = r13.f3515b
            if (r0 == 0) goto L26
            z0.G r0 = r14.f8070r
            if (r3 == r0) goto L21
            z0.z r4 = r3.f8109a
            z0.z r0 = r0.f8109a
            boolean r0 = r4.b(r0)
            if (r0 == 0) goto L26
            goto L24
        L21:
            r3.getClass()
        L24:
            r0 = r1
            goto L27
        L26:
            r0 = r2
        L27:
            java.lang.String r4 = r14.f8069q
            java.lang.String r5 = r13.f3514a
            boolean r4 = D1.i.a(r4, r5)
            r6 = 0
            if (r4 == 0) goto L34
            r4 = r1
            goto L39
        L34:
            r14.f8069q = r5
            r14.B = r6
            r4 = r2
        L39:
            z0.G r5 = r14.f8070r
            boolean r5 = r5.c(r3)
            r5 = r5 ^ r2
            r14.f8070r = r3
            int r3 = r14.f8075w
            int r7 = r13.f3520g
            if (r3 == r7) goto L4b
            r14.f8075w = r7
            r5 = r2
        L4b:
            int r3 = r14.f8074v
            int r7 = r13.f3519f
            if (r3 == r7) goto L54
            r14.f8074v = r7
            r5 = r2
        L54:
            boolean r3 = r14.f8073u
            boolean r7 = r13.f3518e
            if (r3 == r7) goto L5d
            r14.f8073u = r7
            r5 = r2
        L5d:
            E0.e r3 = r14.f8071s
            E0.e r7 = r13.f3516c
            boolean r3 = D1.i.a(r3, r7)
            if (r3 != 0) goto L6a
            r14.f8071s = r7
            r5 = r2
        L6a:
            int r3 = r14.f8072t
            int r7 = r13.f3517d
            boolean r3 = i0.c.p(r3, r7)
            if (r3 != 0) goto L77
            r14.f8072t = r7
            goto L78
        L77:
            r2 = r5
        L78:
            if (r4 != 0) goto L7c
            if (r2 == 0) goto Lb5
        L7c:
            z.e r3 = r14.w0()
            java.lang.String r5 = r14.f8069q
            z0.G r7 = r14.f8070r
            E0.e r8 = r14.f8071s
            int r9 = r14.f8072t
            boolean r10 = r14.f8073u
            int r11 = r14.f8074v
            int r12 = r14.f8075w
            r3.f8023a = r5
            r3.f8024b = r7
            r3.f8025c = r8
            r3.f8026d = r9
            r3.f8027e = r10
            r3.f8028f = r11
            r3.f8029g = r12
            r3.f8032j = r6
            r3.f8036n = r6
            r3.f8037o = r6
            r5 = -1
            r3.f8039q = r5
            r3.f8040r = r5
            long r5 = F1.a.B(r1, r1, r1, r1)
            r3.f8038p = r5
            long r5 = i0.c.c(r1, r1)
            r3.f8034l = r5
            r3.f8033k = r1
        Lb5:
            boolean r1 = r14.f2873p
            if (r1 != 0) goto Lba
            goto Ld4
        Lba:
            if (r4 != 0) goto Lc2
            if (r0 == 0) goto Lc5
            z.j r1 = r14.f8068A
            if (r1 == 0) goto Lc5
        Lc2:
            q0.AbstractC0754f.o(r14)
        Lc5:
            if (r4 != 0) goto Lc9
            if (r2 == 0) goto Lcf
        Lc9:
            q0.AbstractC0754f.n(r14)
            q0.AbstractC0754f.m(r14)
        Lcf:
            if (r0 == 0) goto Ld4
            q0.AbstractC0754f.m(r14)
        Ld4:
            return
    }
}
