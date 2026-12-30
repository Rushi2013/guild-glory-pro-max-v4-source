package o0;
/* renamed from: o0.P  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0540P extends q0.AbstractC0741B {

    /* renamed from: b  reason: collision with root package name */
    public static final o0.C0540P f5249b = null;

    static {
            o0.P r0 = new o0.P
            java.lang.String r1 = "Undefined intrinsics block and it is required"
            r0.<init>(r1)
            o0.C0540P.f5249b = r0
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r8, java.util.List r9, long r10) {
            r7 = this;
            boolean r0 = r9.isEmpty()
            s1.u r1 = s1.u.f7170d
            if (r0 == 0) goto L18
            int r9 = L0.a.j(r10)
            int r10 = L0.a.i(r10)
            o0.N r11 = o0.C0538N.f5245g
            o0.F r8 = r8.s(r9, r10, r1, r11)
            goto L90
        L18:
            int r0 = r9.size()
            r2 = 1
            r3 = 0
            if (r0 != r2) goto L41
            java.lang.Object r9 = r9.get(r3)
            o0.D r9 = (o0.InterfaceC0528D) r9
            o0.M r9 = r9.a(r10)
            int r0 = r9.f5239d
            int r0 = F1.a.y(r10, r0)
            int r2 = r9.f5240e
            int r10 = F1.a.x(r10, r2)
            O0.n r11 = new O0.n
            r2 = 4
            r11.<init>(r9, r2)
            o0.F r8 = r8.s(r0, r10, r1, r11)
            goto L90
        L41:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r9.size()
            r0.<init>(r2)
            int r2 = r9.size()
            r4 = r3
        L4f:
            if (r4 >= r2) goto L61
            java.lang.Object r5 = r9.get(r4)
            o0.D r5 = (o0.InterfaceC0528D) r5
            o0.M r5 = r5.a(r10)
            r0.add(r5)
            int r4 = r4 + 1
            goto L4f
        L61:
            int r9 = r0.size()
            r2 = r3
            r4 = r2
        L67:
            if (r3 >= r9) goto L7e
            java.lang.Object r5 = r0.get(r3)
            o0.M r5 = (o0.AbstractC0537M) r5
            int r6 = r5.f5239d
            int r2 = java.lang.Math.max(r6, r2)
            int r5 = r5.f5240e
            int r4 = java.lang.Math.max(r5, r4)
            int r3 = r3 + 1
            goto L67
        L7e:
            int r9 = F1.a.y(r10, r2)
            int r10 = F1.a.x(r10, r4)
            A.S r11 = new A.S
            r2 = 4
            r11.<init>(r2, r0)
            o0.F r8 = r8.s(r9, r10, r1, r11)
        L90:
            return r8
    }
}
