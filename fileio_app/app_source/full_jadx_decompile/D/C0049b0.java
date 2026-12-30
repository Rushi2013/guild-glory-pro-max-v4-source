package D;
/* renamed from: D.b0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0049b0 extends S.p implements q0.InterfaceC0759k, q0.InterfaceC0770w {
    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r5, o0.InterfaceC0528D r6, long r7) {
            r4 = this;
            G.T0 r0 = D.Q.f596a
            java.lang.Object r0 = q0.AbstractC0754f.i(r4, r0)
            L0.e r0 = (L0.e) r0
            float r0 = r0.f1907d
            r1 = 0
            float r2 = (float) r1
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 >= 0) goto L11
            r0 = r2
        L11:
            o0.M r6 = r6.a(r7)
            boolean r7 = r4.f2873p
            if (r7 == 0) goto L27
            boolean r7 = java.lang.Float.isNaN(r0)
            if (r7 != 0) goto L27
            int r7 = java.lang.Float.compare(r0, r2)
            if (r7 <= 0) goto L27
            r7 = 1
            goto L28
        L27:
            r7 = r1
        L28:
            boolean r8 = java.lang.Float.isNaN(r0)
            if (r8 != 0) goto L32
            int r1 = r5.k(r0)
        L32:
            if (r7 == 0) goto L3b
            int r8 = r6.f5239d
            int r8 = java.lang.Math.max(r8, r1)
            goto L3d
        L3b:
            int r8 = r6.f5239d
        L3d:
            if (r7 == 0) goto L46
            int r7 = r6.f5240e
            int r7 = java.lang.Math.max(r7, r1)
            goto L48
        L46:
            int r7 = r6.f5240e
        L48:
            D.a0 r0 = new D.a0
            r0.<init>(r8, r6, r7)
            s1.u r6 = s1.u.f7170d
            o0.F r5 = r5.s(r8, r7, r6, r0)
            return r5
    }
}
