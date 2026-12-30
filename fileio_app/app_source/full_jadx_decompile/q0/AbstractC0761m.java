package q0;
/* renamed from: q0.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0761m extends S.p {

    /* renamed from: q  reason: collision with root package name */
    public final int f6325q;

    /* renamed from: r  reason: collision with root package name */
    public S.p f6326r;

    public AbstractC0761m() {
            r1 = this;
            r1.<init>()
            int r0 = q0.a0.f(r1)
            r1.f6325q = r0
            return
    }

    @Override // S.p
    public final void m0() {
            r2 = this;
            super.m0()
            S.p r0 = r2.f6326r
        L5:
            if (r0 == 0) goto L16
            q0.Z r1 = r2.f2868k
            r0.v0(r1)
            boolean r1 = r0.f2873p
            if (r1 != 0) goto L13
            r0.m0()
        L13:
            S.p r0 = r0.f2866i
            goto L5
        L16:
            return
    }

    @Override // S.p
    public final void n0() {
            r1 = this;
            S.p r0 = r1.f6326r
        L2:
            if (r0 == 0) goto La
            r0.n0()
            S.p r0 = r0.f2866i
            goto L2
        La:
            super.n0()
            return
    }

    @Override // S.p
    public final void r0() {
            r1 = this;
            super.r0()
            S.p r0 = r1.f6326r
        L5:
            if (r0 == 0) goto Ld
            r0.r0()
            S.p r0 = r0.f2866i
            goto L5
        Ld:
            return
    }

    @Override // S.p
    public final void s0() {
            r1 = this;
            S.p r0 = r1.f6326r
        L2:
            if (r0 == 0) goto La
            r0.s0()
            S.p r0 = r0.f2866i
            goto L2
        La:
            super.s0()
            return
    }

    @Override // S.p
    public final void t0() {
            r1 = this;
            super.t0()
            S.p r0 = r1.f6326r
        L5:
            if (r0 == 0) goto Ld
            r0.t0()
            S.p r0 = r0.f2866i
            goto L5
        Ld:
            return
    }

    @Override // S.p
    public final void u0(S.p r2) {
            r1 = this;
            r1.f2861d = r2
            S.p r0 = r1.f6326r
        L4:
            if (r0 == 0) goto Lc
            r0.u0(r2)
            S.p r0 = r0.f2866i
            goto L4
        Lc:
            return
    }

    @Override // S.p
    public final void v0(q0.Z r2) {
            r1 = this;
            r1.f2868k = r2
            S.p r0 = r1.f6326r
        L4:
            if (r0 == 0) goto Lc
            r0.v0(r2)
            S.p r0 = r0.f2866i
            goto L4
        Lc:
            return
    }

    public final void w0(q0.InterfaceC0760l r7) {
            r6 = this;
            r0 = r7
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            r1 = 0
            if (r0 == r7) goto L27
            boolean r2 = r7 instanceof S.p
            if (r2 == 0) goto Lf
            S.p r7 = (S.p) r7
            goto L10
        Lf:
            r7 = r1
        L10:
            if (r7 == 0) goto L14
            S.p r1 = r7.f2865h
        L14:
            S.p r7 = r6.f2861d
            if (r0 != r7) goto L1f
            boolean r7 = D1.i.a(r1, r6)
            if (r7 == 0) goto L1f
            return
        L1f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot delegate to an already delegated node"
            r7.<init>(r0)
            throw r7
        L27:
            boolean r7 = r0.f2873p
            if (r7 != 0) goto L97
            S.p r7 = r6.f2861d
            r0.u0(r7)
            int r7 = r6.f2863f
            int r2 = q0.a0.g(r0)
            r0.f2863f = r2
            int r3 = r6.f2863f
            r4 = r2 & 2
            if (r4 == 0) goto L61
            r5 = r3 & 2
            if (r5 == 0) goto L61
            boolean r5 = r6 instanceof q0.InterfaceC0770w
            if (r5 == 0) goto L47
            goto L61
        L47:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: "
            r7.<init>(r2)
            r7.append(r6)
            java.lang.String r2 = "\nDelegate Node: "
            r7.append(r2)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            Y.h.I(r7)
            throw r1
        L61:
            S.p r5 = r6.f6326r
            r0.f2866i = r5
            r6.f6326r = r0
            r0.f2865h = r6
            r2 = r2 | r3
            r3 = 0
            r6.y0(r2, r3)
            boolean r2 = r6.f2873p
            if (r2 == 0) goto L96
            if (r4 == 0) goto L88
            r7 = r7 & 2
            if (r7 == 0) goto L79
            goto L88
        L79:
            q0.D r7 = q0.AbstractC0754f.t(r6)
            G.t r7 = r7.f6120y
            S.p r2 = r6.f2861d
            r2.v0(r1)
            r7.k()
            goto L8d
        L88:
            q0.Z r7 = r6.f2868k
            r6.v0(r7)
        L8d:
            r0.m0()
            r0.s0()
            q0.a0.a(r0)
        L96:
            return
        L97:
            java.lang.String r7 = "Cannot delegate to an already attached node"
            Y.h.I(r7)
            throw r1
    }

    public final void x0(q0.InterfaceC0760l r7) {
            r6 = this;
            S.p r0 = r6.f6326r
            r1 = 0
            r2 = r1
        L4:
            if (r0 == 0) goto L62
            if (r0 != r7) goto L5c
            boolean r7 = r0.f2873p
            r3 = 2
            if (r7 == 0) goto L22
            j.w r4 = q0.a0.f6276a
            if (r7 == 0) goto L1c
            r7 = -1
            q0.a0.b(r0, r7, r3)
            r0.t0()
            r0.n0()
            goto L22
        L1c:
            java.lang.String r7 = "autoInvalidateRemovedNode called on unattached node"
            Y.h.I(r7)
            throw r1
        L22:
            r0.u0(r0)
            r7 = 0
            r0.f2864g = r7
            if (r2 != 0) goto L2f
            S.p r7 = r0.f2866i
            r6.f6326r = r7
            goto L33
        L2f:
            S.p r7 = r0.f2866i
            r2.f2866i = r7
        L33:
            r0.f2866i = r1
            r0.f2865h = r1
            int r7 = r6.f2863f
            int r0 = q0.a0.g(r6)
            r2 = 1
            r6.y0(r0, r2)
            boolean r2 = r6.f2873p
            if (r2 == 0) goto L5b
            r7 = r7 & r3
            if (r7 == 0) goto L5b
            r7 = r0 & 2
            if (r7 == 0) goto L4d
            goto L5b
        L4d:
            q0.D r7 = q0.AbstractC0754f.t(r6)
            G.t r7 = r7.f6120y
            S.p r0 = r6.f2861d
            r0.v0(r1)
            r7.k()
        L5b:
            return
        L5c:
            S.p r2 = r0.f2866i
            r5 = r2
            r2 = r0
            r0 = r5
            goto L4
        L62:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not find delegate: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
    }

    public final void y0(int r4, boolean r5) {
            r3 = this;
            int r0 = r3.f2863f
            r3.f2863f = r4
            if (r0 == r4) goto L3c
            S.p r0 = r3.f2861d
            if (r0 != r3) goto Lc
            r3.f2864g = r4
        Lc:
            boolean r1 = r3.f2873p
            if (r1 == 0) goto L3c
            r1 = r3
        L11:
            if (r1 == 0) goto L1d
            int r2 = r1.f2863f
            r4 = r4 | r2
            r1.f2863f = r4
            if (r1 == r0) goto L1d
            S.p r1 = r1.f2865h
            goto L11
        L1d:
            if (r5 == 0) goto L27
            if (r1 != r0) goto L27
            int r4 = q0.a0.g(r0)
            r0.f2863f = r4
        L27:
            if (r1 == 0) goto L30
            S.p r5 = r1.f2866i
            if (r5 == 0) goto L30
            int r5 = r5.f2864g
            goto L31
        L30:
            r5 = 0
        L31:
            r4 = r4 | r5
        L32:
            if (r1 == 0) goto L3c
            int r5 = r1.f2863f
            r4 = r4 | r5
            r1.f2864g = r4
            S.p r1 = r1.f2865h
            goto L32
        L3c:
            return
    }
}
