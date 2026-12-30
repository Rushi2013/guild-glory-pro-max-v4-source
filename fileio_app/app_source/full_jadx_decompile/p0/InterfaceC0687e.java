package p0;
/* renamed from: p0.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface InterfaceC0687e extends p0.InterfaceC0689g, q0.InterfaceC0760l {
    @Override // p0.InterfaceC0689g
    default java.lang.Object i(p0.C0690h r10) {
            r9 = this;
            r0 = r9
            S.p r0 = (S.p) r0
            S.p r0 = r0.f2861d
            boolean r1 = r0.f2873p
            r2 = 0
            if (r1 == 0) goto La8
            if (r1 == 0) goto La0
            S.p r0 = r0.f2865h
            q0.D r1 = q0.AbstractC0754f.t(r9)
        L12:
            if (r1 == 0) goto L99
            G.t r3 = r1.f6120y
            java.lang.Object r3 = r3.f1561f
            S.p r3 = (S.p) r3
            int r3 = r3.f2864g
            r3 = r3 & 32
            if (r3 == 0) goto L86
        L20:
            if (r0 == 0) goto L86
            int r3 = r0.f2863f
            r3 = r3 & 32
            if (r3 == 0) goto L83
            r3 = r0
            r4 = r2
        L2a:
            if (r3 == 0) goto L83
            boolean r5 = r3 instanceof p0.InterfaceC0687e
            if (r5 == 0) goto L45
            p0.e r3 = (p0.InterfaceC0687e) r3
            Y.d r5 = r3.l()
            boolean r5 = r5.N(r10)
            if (r5 == 0) goto L7e
            Y.d r0 = r3.l()
            java.lang.Object r10 = r0.S(r10)
            return r10
        L45:
            int r5 = r3.f2863f
            r5 = r5 & 32
            if (r5 == 0) goto L7e
            boolean r5 = r3 instanceof q0.AbstractC0761m
            if (r5 == 0) goto L7e
            r5 = r3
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
            r3 = r5
            goto L78
        L64:
            if (r4 != 0) goto L6f
            I.d r4 = new I.d
            r7 = 16
            S.p[] r7 = new S.p[r7]
            r4.<init>(r7)
        L6f:
            if (r3 == 0) goto L75
            r4.b(r3)
            r3 = r2
        L75:
            r4.b(r5)
        L78:
            S.p r5 = r5.f2866i
            goto L55
        L7b:
            if (r6 != r7) goto L7e
            goto L2a
        L7e:
            S.p r3 = q0.AbstractC0754f.f(r4)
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
            goto L12
        L96:
            r0 = r2
            goto L12
        L99:
            D1.j r10 = r10.f5915a
            java.lang.Object r10 = r10.invoke()
            return r10
        La0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r10.<init>(r0)
            throw r10
        La8:
            java.lang.String r10 = "ModifierLocal accessed from an unattached node"
            Y.h.H(r10)
            throw r2
    }

    default Y.d l() {
            r1 = this;
            p0.b r0 = p0.C0684b.f5908c
            return r0
    }
}
