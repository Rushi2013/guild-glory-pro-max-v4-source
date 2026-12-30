package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a0 {

    /* renamed from: a  reason: collision with root package name */
    public static final j.w f6276a = null;

    static {
            j.w r0 = j.D.f4241a
            j.w r0 = new j.w
            r0.<init>()
            q0.a0.f6276a = r0
            return
    }

    public static final void a(S.p r2) {
            boolean r0 = r2.f2873p
            if (r0 == 0) goto La
            r0 = -1
            r1 = 1
            b(r2, r0, r1)
            return
        La:
            java.lang.String r2 = "autoInvalidateInsertedNode called on unattached node"
            Y.h.I(r2)
            r2 = 0
            throw r2
    }

    public static final void b(S.p r2, int r3, int r4) {
            boolean r0 = r2 instanceof q0.AbstractC0761m
            if (r0 == 0) goto L1b
            r0 = r2
            q0.m r0 = (q0.AbstractC0761m) r0
            int r1 = r0.f6325q
            r1 = r1 & r3
            c(r2, r1, r4)
            int r2 = r0.f6325q
            int r2 = ~r2
            r2 = r2 & r3
            S.p r3 = r0.f6326r
        L13:
            if (r3 == 0) goto L21
            b(r3, r2, r4)
            S.p r3 = r3.f2866i
            goto L13
        L1b:
            int r0 = r2.f2863f
            r3 = r3 & r0
            c(r2, r3, r4)
        L21:
            return
    }

    public static final void c(S.p r9, int r10, int r11) {
            if (r11 != 0) goto L9
            boolean r0 = r9.l0()
            if (r0 != 0) goto L9
            return
        L9:
            r0 = r10 & 2
            r1 = 0
            r2 = 2
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L34
            boolean r0 = r9 instanceof q0.InterfaceC0770w
            if (r0 == 0) goto L34
            r0 = r9
            q0.w r0 = (q0.InterfaceC0770w) r0
            q0.AbstractC0754f.n(r0)
            if (r11 != r2) goto L34
            q0.Z r0 = q0.AbstractC0754f.r(r9, r2)
            r0.f6267r = r4
            A.K r5 = r0.f6261E
            r5.invoke()
            q0.e0 r5 = r0.f6263G
            if (r5 == 0) goto L34
            r0.d1(r3, r1)
            q0.D r0 = r0.f6264o
            r0.Q(r1)
        L34:
            r0 = r10 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L45
            boolean r0 = r9 instanceof q0.InterfaceC0769v
            if (r0 == 0) goto L45
            if (r11 == r2) goto L45
            q0.D r0 = q0.AbstractC0754f.t(r9)
            r0.A()
        L45:
            r0 = r10 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L78
            boolean r0 = r9 instanceof q0.InterfaceC0764p
            if (r0 == 0) goto L78
            if (r11 == r2) goto L78
            q0.D r0 = q0.AbstractC0754f.t(r9)
            q0.K r5 = r0.f6121z
            boolean r6 = r5.f6183e
            if (r6 != 0) goto L78
            boolean r5 = r5.f6182d
            if (r5 != 0) goto L78
            boolean r5 = r0.f6095F
            if (r5 == 0) goto L62
            goto L78
        L62:
            q0.f0 r5 = q0.AbstractC0746G.a(r0)
            r0.w r5 = (r0.C0851w) r5
            q0.Q r6 = r5.f6934J
            y.s r6 = r6.f6225e
            java.lang.Object r6 = r6.f7949e
            I.d r6 = (I.d) r6
            r6.b(r0)
            r0.f6095F = r4
            r5.E(r3)
        L78:
            r0 = r10 & 4
            if (r0 == 0) goto L86
            boolean r0 = r9 instanceof q0.InterfaceC0763o
            if (r0 == 0) goto L86
            r0 = r9
            q0.o r0 = (q0.InterfaceC0763o) r0
            q0.AbstractC0754f.m(r0)
        L86:
            r0 = r10 & 8
            if (r0 == 0) goto L94
            boolean r0 = r9 instanceof q0.m0
            if (r0 == 0) goto L94
            r0 = r9
            q0.m0 r0 = (q0.m0) r0
            q0.AbstractC0754f.o(r0)
        L94:
            r0 = r10 & 64
            if (r0 == 0) goto Laf
            boolean r0 = r9 instanceof q0.i0
            if (r0 == 0) goto Laf
            r0 = r9
            q0.i0 r0 = (q0.i0) r0
            q0.D r0 = q0.AbstractC0754f.t(r0)
            q0.K r0 = r0.f6121z
            q0.J r5 = r0.f6196r
            r5.f6170r = r4
            q0.I r0 = r0.f6197s
            if (r0 == 0) goto Laf
            r0.f6150w = r4
        Laf:
            r0 = r10 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto Lbf
            boolean r0 = r9 instanceof X.t
            if (r0 == 0) goto Lbf
            if (r11 == r2) goto Lbf
            r0 = r9
            X.t r0 = (X.t) r0
            X.d.q(r0)
        Lbf:
            r0 = r10 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L17a
            boolean r0 = r9 instanceof X.n
            if (r0 == 0) goto L17a
            r0 = r9
            X.n r0 = (X.n) r0
            q0.C0755g.f6302b = r3
            q0.g r5 = q0.C0755g.f6301a
            r0.h0(r5)
            java.lang.Boolean r5 = q0.C0755g.f6302b
            if (r5 == 0) goto L17a
            if (r11 != r2) goto L167
            S.p r0 = (S.p) r0
            S.p r11 = r0.f2861d
            boolean r0 = r11.f2873p
            if (r0 == 0) goto L15f
            I.d r0 = new I.d
            r2 = 16
            S.p[] r5 = new S.p[r2]
            r0.<init>(r5)
            S.p r5 = r11.f2866i
            if (r5 != 0) goto Lf0
            q0.AbstractC0754f.b(r0, r11)
            goto Lf3
        Lf0:
            r0.b(r5)
        Lf3:
            boolean r11 = r0.l()
            if (r11 == 0) goto L17a
            int r11 = r0.f1755f
            int r11 = r11 - r4
            java.lang.Object r11 = r0.n(r11)
            S.p r11 = (S.p) r11
            int r5 = r11.f2864g
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L10c
            q0.AbstractC0754f.b(r0, r11)
            goto Lf3
        L10c:
            if (r11 == 0) goto Lf3
            int r5 = r11.f2863f
            r5 = r5 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L15c
            r5 = r3
        L115:
            if (r11 == 0) goto Lf3
            boolean r6 = r11 instanceof X.t
            if (r6 == 0) goto L121
            X.t r11 = (X.t) r11
            X.d.q(r11)
            goto L157
        L121:
            int r6 = r11.f2863f
            r6 = r6 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L157
            boolean r6 = r11 instanceof q0.AbstractC0761m
            if (r6 == 0) goto L157
            r6 = r11
            q0.m r6 = (q0.AbstractC0761m) r6
            S.p r6 = r6.f6326r
            r7 = r1
        L131:
            if (r6 == 0) goto L154
            int r8 = r6.f2863f
            r8 = r8 & 1024(0x400, float:1.435E-42)
            if (r8 == 0) goto L151
            int r7 = r7 + 1
            if (r7 != r4) goto L13f
            r11 = r6
            goto L151
        L13f:
            if (r5 != 0) goto L148
            I.d r5 = new I.d
            S.p[] r8 = new S.p[r2]
            r5.<init>(r8)
        L148:
            if (r11 == 0) goto L14e
            r5.b(r11)
            r11 = r3
        L14e:
            r5.b(r6)
        L151:
            S.p r6 = r6.f2866i
            goto L131
        L154:
            if (r7 != r4) goto L157
            goto L115
        L157:
            S.p r11 = q0.AbstractC0754f.f(r5)
            goto L115
        L15c:
            S.p r11 = r11.f2866i
            goto L10c
        L15f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "visitChildren called on an unattached node"
            r9.<init>(r10)
            throw r9
        L167:
            q0.f0 r11 = q0.AbstractC0754f.u(r0)
            r0.w r11 = (r0.C0851w) r11
            X.h r11 = r11.getFocusOwner()
            androidx.compose.ui.focus.b r11 = (androidx.compose.ui.focus.b) r11
            X.f r11 = r11.f3547g
            j.C r1 = r11.f3048e
            r11.b(r1, r0)
        L17a:
            r10 = r10 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto L197
            boolean r10 = r9 instanceof X.c
            if (r10 == 0) goto L197
            X.c r9 = (X.c) r9
            q0.f0 r10 = q0.AbstractC0754f.u(r9)
            r0.w r10 = (r0.C0851w) r10
            X.h r10 = r10.getFocusOwner()
            androidx.compose.ui.focus.b r10 = (androidx.compose.ui.focus.b) r10
            X.f r10 = r10.f3547g
            j.C r11 = r10.f3047d
            r10.b(r11, r9)
        L197:
            return
    }

    public static final void d(S.p r2) {
            boolean r0 = r2.f2873p
            if (r0 == 0) goto La
            r0 = -1
            r1 = 0
            b(r2, r0, r1)
            return
        La:
            java.lang.String r2 = "autoInvalidateUpdatedNode called on unattached node"
            Y.h.I(r2)
            r2 = 0
            throw r2
    }

    public static final int e(S.o r2) {
            boolean r0 = r2 instanceof o0.InterfaceC0565q
            if (r0 == 0) goto L6
            r0 = 3
            goto L7
        L6:
            r0 = 1
        L7:
            boolean r1 = r2 instanceof W.e
            if (r1 == 0) goto Ld
            r0 = r0 | 4
        Ld:
            boolean r1 = r2 instanceof androidx.compose.ui.semantics.AppendedSemanticsElement
            if (r1 == 0) goto L13
            r0 = r0 | 8
        L13:
            boolean r1 = r2 instanceof p0.InterfaceC0685c
            if (r1 != 0) goto L1b
            boolean r1 = r2 instanceof p0.InterfaceC0688f
            if (r1 == 0) goto L1d
        L1b:
            r0 = r0 | 32
        L1d:
            boolean r1 = r2 instanceof t.C0902d
            if (r1 == 0) goto L23
            r0 = r0 | 256(0x100, float:3.59E-43)
        L23:
            boolean r2 = r2 instanceof l.C0436j
            if (r2 == 0) goto L29
            r0 = r0 | 64
        L29:
            return r0
    }

    public static final int f(S.p r4) {
            int r0 = r4.f2863f
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.Class r0 = r4.getClass()
            j.w r1 = q0.a0.f6276a
            int r2 = r1.c(r0)
            if (r2 < 0) goto L16
            int[] r4 = r1.f4325c
            r4 = r4[r2]
            goto L79
        L16:
            boolean r2 = r4 instanceof q0.InterfaceC0770w
            if (r2 == 0) goto L1c
            r2 = 3
            goto L1d
        L1c:
            r2 = 1
        L1d:
            boolean r3 = r4 instanceof q0.InterfaceC0763o
            if (r3 == 0) goto L23
            r2 = r2 | 4
        L23:
            boolean r3 = r4 instanceof q0.m0
            if (r3 == 0) goto L29
            r2 = r2 | 8
        L29:
            boolean r3 = r4 instanceof q0.k0
            if (r3 == 0) goto L2f
            r2 = r2 | 16
        L2f:
            boolean r3 = r4 instanceof p0.InterfaceC0687e
            if (r3 == 0) goto L35
            r2 = r2 | 32
        L35:
            boolean r3 = r4 instanceof q0.i0
            if (r3 == 0) goto L3b
            r2 = r2 | 64
        L3b:
            boolean r3 = r4 instanceof q0.InterfaceC0769v
            if (r3 == 0) goto L41
            r2 = r2 | 128(0x80, float:1.8E-43)
        L41:
            boolean r3 = r4 instanceof q0.InterfaceC0764p
            if (r3 == 0) goto L47
            r2 = r2 | 256(0x100, float:3.59E-43)
        L47:
            boolean r3 = r4 instanceof X.t
            if (r3 == 0) goto L4d
            r2 = r2 | 1024(0x400, float:1.435E-42)
        L4d:
            boolean r3 = r4 instanceof X.n
            if (r3 == 0) goto L53
            r2 = r2 | 2048(0x800, float:2.87E-42)
        L53:
            boolean r3 = r4 instanceof X.c
            if (r3 == 0) goto L59
            r2 = r2 | 4096(0x1000, float:5.74E-42)
        L59:
            boolean r3 = r4 instanceof i0.d
            if (r3 == 0) goto L5f
            r2 = r2 | 8192(0x2000, float:1.148E-41)
        L5f:
            boolean r3 = r4 instanceof m0.C0476a
            if (r3 == 0) goto L65
            r2 = r2 | 16384(0x4000, float:2.2959E-41)
        L65:
            boolean r3 = r4 instanceof q0.InterfaceC0759k
            if (r3 == 0) goto L6d
            r3 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 | r3
        L6d:
            boolean r4 = r4 instanceof q0.p0
            if (r4 == 0) goto L75
            r4 = 262144(0x40000, float:3.67342E-40)
            r4 = r4 | r2
            goto L76
        L75:
            r4 = r2
        L76:
            r1.f(r4, r0)
        L79:
            return r4
    }

    public static final int g(S.p r2) {
            boolean r0 = r2 instanceof q0.AbstractC0761m
            if (r0 == 0) goto L14
            q0.m r2 = (q0.AbstractC0761m) r2
            int r0 = r2.f6325q
            S.p r2 = r2.f6326r
        La:
            if (r2 == 0) goto L18
            int r1 = g(r2)
            r0 = r0 | r1
            S.p r2 = r2.f2866i
            goto La
        L14:
            int r0 = f(r2)
        L18:
            return r0
    }

    public static final boolean h(int r0) {
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }
}
