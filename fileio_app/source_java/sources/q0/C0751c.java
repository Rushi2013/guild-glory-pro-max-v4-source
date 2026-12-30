package q0;
/* renamed from: q0.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0751c extends S.p implements q0.InterfaceC0770w, q0.InterfaceC0763o, q0.m0, q0.k0, p0.InterfaceC0687e, p0.InterfaceC0689g, q0.i0, q0.InterfaceC0769v, q0.InterfaceC0764p, X.c, X.n, X.q, q0.g0, W.a {

    /* renamed from: q  reason: collision with root package name */
    public S.o f6279q;

    /* renamed from: r  reason: collision with root package name */
    public p0.C0683a f6280r;

    /* renamed from: s  reason: collision with root package name */
    public java.util.HashSet f6281s;

    @Override // q0.m0
    public final void C(x0.i r8) {
            r7 = this;
            S.o r0 = r7.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier"
            D1.i.c(r0, r1)
            androidx.compose.ui.semantics.AppendedSemanticsElement r0 = (androidx.compose.ui.semantics.AppendedSemanticsElement) r0
            x0.i r1 = new x0.i
            r1.<init>()
            boolean r2 = r0.f3585a
            r1.f7826e = r2
            kotlin.jvm.functions.Function1 r0 = r0.f3586b
            r0.invoke(r1)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration"
            D1.i.c(r8, r0)
            boolean r0 = r1.f7826e
            r2 = 1
            if (r0 == 0) goto L23
            r8.f7826e = r2
        L23:
            boolean r0 = r1.f7827f
            if (r0 == 0) goto L29
            r8.f7827f = r2
        L29:
            java.util.LinkedHashMap r0 = r1.f7825d
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L33:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7e
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            x0.s r2 = (x0.s) r2
            java.lang.Object r1 = r1.getValue()
            java.util.LinkedHashMap r3 = r8.f7825d
            boolean r4 = r3.containsKey(r2)
            if (r4 != 0) goto L55
            r3.put(r2, r1)
            goto L33
        L55:
            boolean r4 = r1 instanceof x0.C0972a
            if (r4 == 0) goto L33
            java.lang.Object r4 = r3.get(r2)
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            D1.i.c(r4, r5)
            x0.a r4 = (x0.C0972a) r4
            x0.a r5 = new x0.a
            java.lang.String r6 = r4.f7785a
            if (r6 != 0) goto L6f
            r6 = r1
            x0.a r6 = (x0.C0972a) r6
            java.lang.String r6 = r6.f7785a
        L6f:
            r1.c r4 = r4.f7786b
            if (r4 != 0) goto L77
            x0.a r1 = (x0.C0972a) r1
            r1.c r4 = r1.f7786b
        L77:
            r5.<init>(r6, r4)
            r3.put(r2, r5)
            goto L33
        L7e:
            return
    }

    @Override // q0.g0
    public final boolean J() {
            r1 = this;
            boolean r0 = r1.f2873p
            return r0
    }

    @Override // X.c
    public final void L(X.s r1) {
            r0 = this;
            java.lang.String r1 = "onFocusEvent called on wrong node"
            Y.h.I(r1)
            r1 = 0
            throw r1
    }

    @Override // q0.k0
    public final void N() {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            D1.i.c(r0, r1)
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
    }

    @Override // q0.InterfaceC0764p
    public final void P(q0.Z r3) {
            r2 = this;
            S.o r3 = r2.f6279q
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier"
            D1.i.c(r3, r0)
            t.d r3 = (t.C0902d) r3
            boolean r0 = r3.f7237a
            if (r0 != 0) goto L1c
            r0 = 1
            r3.f7237a = r0
            v1.k r0 = r3.f7238b
            if (r0 == 0) goto L19
            r1.m r1 = r1.C0871m.f7018a
            r0.r(r1)
        L19:
            r0 = 0
            r3.f7238b = r0
        L1c:
            return
    }

    @Override // q0.k0
    public final void W(k0.C0401i r1, k0.EnumC0402j r2, long r3) {
            r0 = this;
            S.o r1 = r0.f6279q
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            D1.i.c(r1, r2)
            java.lang.ClassCastException r1 = new java.lang.ClassCastException
            r1.<init>()
            throw r1
    }

    @Override // q0.i0
    public final java.lang.Object Z(java.lang.Object r2) {
            r1 = this;
            S.o r2 = r1.f6279q
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier"
            D1.i.c(r2, r0)
            l.j r2 = (l.C0436j) r2
            return r2
    }

    @Override // q0.InterfaceC0770w
    public final int a(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            D1.i.c(r0, r1)
            o0.q r0 = (o0.InterfaceC0565q) r0
            int r3 = r0.a(r3, r4, r5)
            return r3
    }

    @Override // q0.InterfaceC0763o
    public final void a0() {
            r0 = this;
            q0.AbstractC0754f.m(r0)
            return
    }

    @Override // W.a
    public final L0.b b() {
            r1 = this;
            q0.D r0 = q0.AbstractC0754f.t(r1)
            L0.b r0 = r0.f6115t
            return r0
    }

    @Override // q0.InterfaceC0770w
    public final int c(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            D1.i.c(r0, r1)
            o0.q r0 = (o0.InterfaceC0565q) r0
            int r3 = r0.c(r3, r4, r5)
            return r3
    }

    @Override // q0.k0
    public final boolean c0() {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            D1.i.c(r0, r1)
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
    }

    @Override // q0.InterfaceC0770w
    public final int d(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            D1.i.c(r0, r1)
            o0.q r0 = (o0.InterfaceC0565q) r0
            int r3 = r0.d(r3, r4, r5)
            return r3
    }

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r3) {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier"
            D1.i.c(r0, r1)
            W.e r0 = (W.e) r0
            r0.e(r3)
            return
    }

    @Override // q0.InterfaceC0770w
    public final int f(q0.N r3, o0.InterfaceC0528D r4, int r5) {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            D1.i.c(r0, r1)
            o0.q r0 = (o0.InterfaceC0565q) r0
            int r3 = r0.f(r3, r4, r5)
            return r3
    }

    @Override // W.a
    public final long g() {
            r2 = this;
            r0 = 128(0x80, float:1.8E-43)
            q0.Z r0 = q0.AbstractC0754f.r(r2, r0)
            long r0 = r0.f5241f
            long r0 = i0.c.I(r0)
            return r0
    }

    @Override // W.a
    public final L0.k getLayoutDirection() {
            r1 = this;
            q0.D r0 = q0.AbstractC0754f.t(r1)
            L0.k r0 = r0.f6116u
            return r0
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r3, o0.InterfaceC0528D r4, long r5) {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            D1.i.c(r0, r1)
            o0.q r0 = (o0.InterfaceC0565q) r0
            o0.F r3 = r0.h(r3, r4, r5)
            return r3
    }

    @Override // X.n
    public final void h0(X.k r1) {
            r0 = this;
            java.lang.String r1 = "applyFocusProperties called on wrong node"
            Y.h.I(r1)
            r1 = 0
            throw r1
    }

    @Override // p0.InterfaceC0687e, p0.InterfaceC0689g
    public final java.lang.Object i(p0.C0690h r10) {
            r9 = this;
            java.util.HashSet r0 = r9.f6281s
            r0.add(r10)
            S.p r0 = r9.f2861d
            boolean r1 = r0.f2873p
            if (r1 == 0) goto La0
            S.p r0 = r0.f2865h
            q0.D r1 = q0.AbstractC0754f.t(r9)
        L11:
            if (r1 == 0) goto L99
            G.t r2 = r1.f6120y
            java.lang.Object r2 = r2.f1561f
            S.p r2 = (S.p) r2
            int r2 = r2.f2864g
            r2 = r2 & 32
            r3 = 0
            if (r2 == 0) goto L86
        L20:
            if (r0 == 0) goto L86
            int r2 = r0.f2863f
            r2 = r2 & 32
            if (r2 == 0) goto L83
            r2 = r0
            r4 = r3
        L2a:
            if (r2 == 0) goto L83
            boolean r5 = r2 instanceof p0.InterfaceC0687e
            if (r5 == 0) goto L45
            p0.e r2 = (p0.InterfaceC0687e) r2
            Y.d r5 = r2.l()
            boolean r5 = r5.N(r10)
            if (r5 == 0) goto L7e
            Y.d r0 = r2.l()
            java.lang.Object r10 = r0.S(r10)
            return r10
        L45:
            int r5 = r2.f2863f
            r5 = r5 & 32
            if (r5 == 0) goto L7e
            boolean r5 = r2 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L7e
            r5 = r2
            q0.m r5 = (q0.AbstractC0761m) r5
            S.p r5 = r5.f6326r
            r6 = 0
        L55:
            r7 = 1
            if (r5 == 0) goto L7b
            int r8 = r5.f2863f
            r8 = r8 & 32
            if (r8 == 0) goto L78
            int r6 = r6 + 1
            if (r6 != r7) goto L64
            r2 = r5
            goto L78
        L64:
            if (r4 != 0) goto L6f
            I.d r4 = new I.d
            r7 = 16
            S.p[] r7 = new S.p[r7]
            r4.<init>(r7)
        L6f:
            if (r2 == 0) goto L75
            r4.b(r2)
            r2 = r3
        L75:
            r4.b(r5)
        L78:
            S.p r5 = r5.f2866i
            goto L55
        L7b:
            if (r6 != r7) goto L7e
            goto L2a
        L7e:
            S.p r2 = q0.AbstractC0754f.f(r4)
            goto L2a
        L83:
            S.p r0 = r0.f2865h
            goto L20
        L86:
            q0.D r1 = r1.s()
            if (r1 == 0) goto L96
            G.t r0 = r1.f6120y
            if (r0 == 0) goto L96
            java.lang.Object r0 = r0.f1560e
            q0.n0 r0 = (q0.n0) r0
            goto L11
        L96:
            r0 = r3
            goto L11
        L99:
            D1.j r10 = r10.f5915a
            java.lang.Object r10 = r10.invoke()
            return r10
        La0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r10.<init>(r0)
            throw r10
    }

    @Override // p0.InterfaceC0687e
    public final Y.d l() {
            r1 = this;
            p0.a r0 = r1.f6280r
            if (r0 == 0) goto L5
            goto L7
        L5:
            p0.b r0 = p0.C0684b.f5908c
        L7:
            return r0
    }

    @Override // S.p
    public final void o0() {
            r1 = this;
            r0 = 1
            r1.w0(r0)
            return
    }

    @Override // S.p
    public final void p0() {
            r0 = this;
            r0.x0()
            return
    }

    public final java.lang.String toString() {
            r1 = this;
            S.o r0 = r1.f6279q
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // q0.k0
    public final boolean w() {
            r2 = this;
            S.o r0 = r2.f6279q
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            D1.i.c(r0, r1)
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
    }

    public final void w0(boolean r5) {
            r4 = this;
            boolean r0 = r4.f2873p
            if (r0 == 0) goto Lf7
            S.o r0 = r4.f6279q
            int r1 = r4.f2863f
            r1 = r1 & 32
            if (r1 == 0) goto L84
            boolean r1 = r0 instanceof p0.InterfaceC0685c
            if (r1 == 0) goto L27
            q0.b r1 = new q0.b
            r2 = 0
            r1.<init>(r4, r2)
            q0.f0 r2 = q0.AbstractC0754f.u(r4)
            r0.w r2 = (r0.C0851w) r2
            I.d r2 = r2.s0
            boolean r3 = r2.h(r1)
            if (r3 != 0) goto L27
            r2.b(r1)
        L27:
            boolean r1 = r0 instanceof p0.InterfaceC0688f
            if (r1 == 0) goto L84
            r1 = r0
            p0.f r1 = (p0.InterfaceC0688f) r1
            p0.a r2 = r4.f6280r
            if (r2 == 0) goto L5a
            p0.h r3 = r1.getKey()
            boolean r3 = r2.N(r3)
            if (r3 == 0) goto L5a
            r2.f5907c = r1
            q0.f0 r2 = q0.AbstractC0754f.u(r4)
            r0.w r2 = (r0.C0851w) r2
            p0.d r2 = r2.getModifierLocalManager()
            p0.h r1 = r1.getKey()
            I.d r3 = r2.f5910b
            r3.b(r4)
            I.d r3 = r2.f5911c
            r3.b(r1)
            r2.a()
            goto L84
        L5a:
            p0.a r2 = new p0.a
            r2.<init>()
            r2.f5907c = r1
            r4.f6280r = r2
            boolean r2 = q0.AbstractC0754f.d(r4)
            if (r2 == 0) goto L84
            q0.f0 r2 = q0.AbstractC0754f.u(r4)
            r0.w r2 = (r0.C0851w) r2
            p0.d r2 = r2.getModifierLocalManager()
            p0.h r1 = r1.getKey()
            I.d r3 = r2.f5910b
            r3.b(r4)
            I.d r3 = r2.f5911c
            r3.b(r1)
            r2.a()
        L84:
            int r1 = r4.f2863f
            r1 = r1 & 4
            r2 = 2
            if (r1 == 0) goto L94
            if (r5 != 0) goto L94
            q0.Z r1 = q0.AbstractC0754f.r(r4, r2)
            r1.O0()
        L94:
            int r1 = r4.f2863f
            r1 = r1 & r2
            if (r1 == 0) goto Lc1
            boolean r1 = q0.AbstractC0754f.d(r4)
            if (r1 == 0) goto Lb1
            q0.Z r1 = r4.f2868k
            D1.i.b(r1)
            r3 = r1
            q0.y r3 = (q0.C0772y) r3
            r3.f1(r4)
            q0.e0 r1 = r1.f6263G
            if (r1 == 0) goto Lb1
            r1.invalidate()
        Lb1:
            if (r5 != 0) goto Lc1
            q0.Z r5 = q0.AbstractC0754f.r(r4, r2)
            r5.O0()
            q0.D r5 = q0.AbstractC0754f.t(r4)
            r5.A()
        Lc1:
            boolean r5 = r0 instanceof s.C0888p
            if (r5 == 0) goto Ld0
            r5 = r0
            s.p r5 = (s.C0888p) r5
            q0.D r1 = q0.AbstractC0754f.t(r4)
            s.u r5 = r5.f7115a
            r5.f7139j = r1
        Ld0:
            int r5 = r4.f2863f
            r5 = r5 & 256(0x100, float:3.59E-43)
            if (r5 == 0) goto Le7
            boolean r5 = r0 instanceof t.C0902d
            if (r5 == 0) goto Le7
            boolean r5 = q0.AbstractC0754f.d(r4)
            if (r5 == 0) goto Le7
            q0.D r5 = q0.AbstractC0754f.t(r4)
            r5.A()
        Le7:
            int r5 = r4.f2863f
            r5 = r5 & 8
            if (r5 == 0) goto Lf6
            q0.f0 r5 = q0.AbstractC0754f.u(r4)
            r0.w r5 = (r0.C0851w) r5
            r5.B()
        Lf6:
            return
        Lf7:
            java.lang.String r5 = "initializeModifier called on unattached node"
            Y.h.I(r5)
            r5 = 0
            throw r5
    }

    @Override // q0.InterfaceC0769v
    public final void x(o0.InterfaceC0564p r1) {
            r0 = this;
            return
    }

    public final void x0() {
            r5 = this;
            boolean r0 = r5.f2873p
            if (r0 == 0) goto L4d
            S.o r0 = r5.f6279q
            int r1 = r5.f2863f
            r1 = r1 & 32
            if (r1 == 0) goto L3d
            boolean r1 = r0 instanceof p0.InterfaceC0688f
            if (r1 == 0) goto L32
            q0.f0 r1 = q0.AbstractC0754f.u(r5)
            r0.w r1 = (r0.C0851w) r1
            p0.d r1 = r1.getModifierLocalManager()
            r2 = r0
            p0.f r2 = (p0.InterfaceC0688f) r2
            p0.h r2 = r2.getKey()
            I.d r3 = r1.f5912d
            q0.D r4 = q0.AbstractC0754f.t(r5)
            r3.b(r4)
            I.d r3 = r1.f5913e
            r3.b(r2)
            r1.a()
        L32:
            boolean r1 = r0 instanceof p0.InterfaceC0685c
            if (r1 == 0) goto L3d
            p0.c r0 = (p0.InterfaceC0685c) r0
            q0.d r1 = q0.AbstractC0754f.f6300a
            r0.j(r1)
        L3d:
            int r0 = r5.f2863f
            r0 = r0 & 8
            if (r0 == 0) goto L4c
            q0.f0 r0 = q0.AbstractC0754f.u(r5)
            r0.w r0 = (r0.C0851w) r0
            r0.B()
        L4c:
            return
        L4d:
            java.lang.String r0 = "unInitializeModifier called on unattached node"
            Y.h.I(r0)
            r0 = 0
            throw r0
    }

    public final void y0() {
            r4 = this;
            boolean r0 = r4.f2873p
            if (r0 == 0) goto L1e
            java.util.HashSet r0 = r4.f6281s
            r0.clear()
            q0.f0 r0 = q0.AbstractC0754f.u(r4)
            r0.w r0 = (r0.C0851w) r0
            q0.h0 r0 = r0.getSnapshotObserver()
            q0.e r1 = q0.C0753e.f6286f
            q0.b r2 = new q0.b
            r3 = 1
            r2.<init>(r4, r3)
            r0.a(r4, r1, r2)
        L1e:
            return
    }

    @Override // q0.InterfaceC0769v
    public final void z(long r1) {
            r0 = this;
            return
    }
}
