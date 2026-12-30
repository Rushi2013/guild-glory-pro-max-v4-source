package androidx.compose.foundation.text.modifiers;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class TextAnnotatedStringElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1011f f3505a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1003G f3506b;

    /* renamed from: c  reason: collision with root package name */
    public final E0.e f3507c;

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3508d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3509e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3510f;

    /* renamed from: g  reason: collision with root package name */
    public final int f3511g;

    /* renamed from: h  reason: collision with root package name */
    public final int f3512h;

    /* renamed from: i  reason: collision with root package name */
    public final A.Z f3513i;

    public TextAnnotatedStringElement(z0.C1011f r1, z0.C1003G r2, E0.e r3, kotlin.jvm.functions.Function1 r4, int r5, boolean r6, int r7, int r8, A.Z r9) {
            r0 = this;
            r0.<init>()
            r0.f3505a = r1
            r0.f3506b = r2
            r0.f3507c = r3
            r0.f3508d = r4
            r0.f3509e = r5
            r0.f3510f = r6
            r0.f3511g = r7
            r0.f3512h = r8
            r0.f3513i = r9
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement r6 = (androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement) r6
            A.Z r1 = r6.f3513i
            A.Z r3 = r5.f3513i
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z0.f r1 = r5.f3505a
            z0.f r3 = r6.f3505a
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            z0.G r1 = r5.f3506b
            z0.G r3 = r6.f3506b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            r1 = 0
            boolean r3 = D1.i.a(r1, r1)
            if (r3 != 0) goto L35
            return r2
        L35:
            E0.e r3 = r5.f3507c
            E0.e r4 = r6.f3507c
            boolean r3 = D1.i.a(r3, r4)
            if (r3 != 0) goto L40
            return r2
        L40:
            kotlin.jvm.functions.Function1 r3 = r5.f3508d
            kotlin.jvm.functions.Function1 r4 = r6.f3508d
            if (r3 == r4) goto L47
            return r2
        L47:
            int r3 = r5.f3509e
            int r4 = r6.f3509e
            boolean r3 = i0.c.p(r3, r4)
            if (r3 != 0) goto L52
            return r2
        L52:
            boolean r3 = r5.f3510f
            boolean r4 = r6.f3510f
            if (r3 == r4) goto L59
            return r2
        L59:
            int r3 = r5.f3511g
            int r4 = r6.f3511g
            if (r3 == r4) goto L60
            return r2
        L60:
            int r3 = r5.f3512h
            int r6 = r6.f3512h
            if (r3 == r6) goto L67
            return r2
        L67:
            boolean r6 = D1.i.a(r1, r1)
            if (r6 != 0) goto L6e
            return r2
        L6e:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            z0.f r0 = r4.f3505a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z0.G r2 = r4.f3506b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            E0.e r0 = r4.f3507c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            r2 = 0
            kotlin.jvm.functions.Function1 r3 = r4.f3508d
            if (r3 == 0) goto L23
            int r3 = r3.hashCode()
            goto L24
        L23:
            r3 = r2
        L24:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = r4.f3509e
            int r0 = m.AbstractC0457g.a(r3, r0, r1)
            boolean r3 = r4.f3510f
            int r0 = A.AbstractC0016m.c(r0, r1, r3)
            int r3 = r4.f3511g
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = r4.f3512h
            int r0 = r0 + r3
            r3 = 923521(0xe1781, float:1.294129E-39)
            int r0 = r0 * r3
            A.Z r3 = r4.f3513i
            if (r3 == 0) goto L45
            int r2 = r3.hashCode()
        L45:
            int r0 = r0 + r2
            int r0 = r0 * r1
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r3 = this;
            z.h r0 = new z.h
            z0.f r1 = r3.f3505a
            r0.<init>()
            r0.f8052q = r1
            z0.G r1 = r3.f3506b
            r0.f8053r = r1
            E0.e r1 = r3.f3507c
            r0.f8054s = r1
            kotlin.jvm.functions.Function1 r1 = r3.f3508d
            r0.f8055t = r1
            int r1 = r3.f3509e
            r0.f8056u = r1
            boolean r1 = r3.f3510f
            r0.f8057v = r1
            int r1 = r3.f3511g
            r0.f8058w = r1
            int r1 = r3.f3512h
            r0.f8059x = r1
            r1 = 0
            r0.f8060y = r1
            r0.f8061z = r1
            A.Z r2 = r3.f3513i
            r0.f8047A = r2
            r0.B = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r15) {
            r14 = this;
            z.h r15 = (z.C0993h) r15
            A.Z r0 = r15.f8047A
            A.Z r1 = r14.f3513i
            boolean r0 = D1.i.a(r1, r0)
            r15.f8047A = r1
            z0.G r1 = r14.f3506b
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L26
            z0.G r0 = r15.f8053r
            if (r1 == r0) goto L21
            z0.z r4 = r1.f8109a
            z0.z r0 = r0.f8109a
            boolean r0 = r4.b(r0)
            if (r0 == 0) goto L26
            goto L24
        L21:
            r1.getClass()
        L24:
            r0 = r2
            goto L27
        L26:
            r0 = r3
        L27:
            z0.f r4 = r14.f3505a
            z0.f r5 = r15.f8052q
            java.lang.String r5 = r5.f8132a
            java.lang.String r6 = r4.f8132a
            boolean r5 = D1.i.a(r5, r6)
            z0.f r6 = r15.f8052q
            java.util.List r6 = r6.a()
            java.util.List r7 = r4.a()
            boolean r6 = r6.equals(r7)
            z0.f r7 = r15.f8052q
            s1.t r8 = s1.t.f7169d
            java.util.List r7 = r7.f8134c
            if (r7 != 0) goto L4a
            r7 = r8
        L4a:
            java.util.List r9 = r4.f8134c
            if (r9 != 0) goto L4f
            goto L50
        L4f:
            r8 = r9
        L50:
            boolean r7 = r7.equals(r8)
            z0.f r8 = r15.f8052q
            java.util.List r8 = r8.f8135d
            java.util.List r9 = r4.f8135d
            boolean r8 = D1.i.a(r8, r9)
            if (r5 == 0) goto L69
            if (r6 == 0) goto L69
            if (r7 == 0) goto L69
            if (r8 != 0) goto L67
            goto L69
        L67:
            r6 = r2
            goto L6a
        L69:
            r6 = r3
        L6a:
            if (r6 == 0) goto L6e
            r15.f8052q = r4
        L6e:
            r4 = 0
            if (r5 != 0) goto L73
            r15.f8051F = r4
        L73:
            z0.G r5 = r15.f8053r
            boolean r5 = r5.c(r1)
            r5 = r5 ^ r3
            r15.f8053r = r1
            java.util.List r1 = r15.f8060y
            boolean r1 = D1.i.a(r1, r4)
            if (r1 != 0) goto L87
            r15.f8060y = r4
            r5 = r3
        L87:
            int r1 = r15.f8059x
            int r7 = r14.f3512h
            if (r1 == r7) goto L90
            r15.f8059x = r7
            r5 = r3
        L90:
            int r1 = r15.f8058w
            int r7 = r14.f3511g
            if (r1 == r7) goto L99
            r15.f8058w = r7
            r5 = r3
        L99:
            boolean r1 = r15.f8057v
            boolean r7 = r14.f3510f
            if (r1 == r7) goto La2
            r15.f8057v = r7
            r5 = r3
        La2:
            E0.e r1 = r15.f8054s
            E0.e r7 = r14.f3507c
            boolean r1 = D1.i.a(r1, r7)
            if (r1 != 0) goto Laf
            r15.f8054s = r7
            r5 = r3
        Laf:
            int r1 = r15.f8056u
            int r7 = r14.f3509e
            boolean r1 = i0.c.p(r1, r7)
            if (r1 != 0) goto Lbc
            r15.f8056u = r7
            r5 = r3
        Lbc:
            kotlin.jvm.functions.Function1 r1 = r15.f8055t
            kotlin.jvm.functions.Function1 r7 = r14.f3508d
            if (r1 == r7) goto Lc5
            r15.f8055t = r7
            r2 = r3
        Lc5:
            kotlin.jvm.functions.Function1 r1 = r15.f8061z
            if (r1 == 0) goto Lcc
            r15.f8061z = r4
            r2 = r3
        Lcc:
            boolean r1 = D1.i.a(r4, r4)
            if (r1 != 0) goto Ld3
            r2 = r3
        Ld3:
            kotlin.jvm.functions.Function1 r1 = r15.B
            if (r1 == 0) goto Lda
            r15.B = r4
            goto Ldb
        Lda:
            r3 = r2
        Ldb:
            if (r6 != 0) goto Le1
            if (r5 != 0) goto Le1
            if (r3 == 0) goto L10e
        Le1:
            z.d r1 = r15.w0()
            z0.f r2 = r15.f8052q
            z0.G r7 = r15.f8053r
            E0.e r8 = r15.f8054s
            int r9 = r15.f8056u
            boolean r10 = r15.f8057v
            int r11 = r15.f8058w
            int r12 = r15.f8059x
            java.util.List r13 = r15.f8060y
            r1.f8007a = r2
            r1.f8008b = r7
            r1.f8009c = r8
            r1.f8010d = r9
            r1.f8011e = r10
            r1.f8012f = r11
            r1.f8013g = r12
            r1.f8014h = r13
            r1.f8018l = r4
            r1.f8020n = r4
            r2 = -1
            r1.f8022p = r2
            r1.f8021o = r2
        L10e:
            boolean r1 = r15.f2873p
            if (r1 != 0) goto L113
            goto L12f
        L113:
            if (r6 != 0) goto L11b
            if (r0 == 0) goto L11e
            z.g r1 = r15.f8050E
            if (r1 == 0) goto L11e
        L11b:
            q0.AbstractC0754f.o(r15)
        L11e:
            if (r6 != 0) goto L124
            if (r5 != 0) goto L124
            if (r3 == 0) goto L12a
        L124:
            q0.AbstractC0754f.n(r15)
            q0.AbstractC0754f.m(r15)
        L12a:
            if (r0 == 0) goto L12f
            q0.AbstractC0754f.m(r15)
        L12f:
            return
    }
}
