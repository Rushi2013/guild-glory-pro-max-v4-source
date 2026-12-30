package O0;
/* renamed from: O0.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0165f implements o0.InterfaceC0529E {

    /* renamed from: b  reason: collision with root package name */
    public static final O0.C0165f f2322b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final O0.C0165f f2323c = null;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2324a;

    static {
            O0.f r0 = new O0.f
            r1 = 0
            r0.<init>(r1)
            O0.C0165f.f2322b = r0
            O0.f r0 = new O0.f
            r1 = 1
            r0.<init>(r1)
            O0.C0165f.f2323c = r0
            return
    }

    public /* synthetic */ C0165f(int r1) {
            r0 = this;
            r0.f2324a = r1
            r0.<init>()
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r10, java.util.List r11, long r12) {
            r9 = this;
            int r0 = r9.f2324a
            switch(r0) {
                case 0: goto L7e;
                default: goto L5;
            }
        L5:
            int r0 = r11.size()
            s1.u r1 = s1.u.f7170d
            r2 = 0
            if (r0 == 0) goto L77
            r3 = 1
            if (r0 == r3) goto L5e
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = r11.size()
            r0.<init>(r3)
            int r3 = r11.size()
            r4 = r2
        L1f:
            if (r4 >= r3) goto L31
            java.lang.Object r5 = r11.get(r4)
            o0.D r5 = (o0.InterfaceC0528D) r5
            o0.M r5 = r5.a(r12)
            r0.add(r5)
            int r4 = r4 + 1
            goto L1f
        L31:
            int r11 = s1.m.G(r0)
            if (r11 < 0) goto L52
            r12 = r2
            r13 = r12
        L39:
            java.lang.Object r3 = r0.get(r2)
            o0.M r3 = (o0.AbstractC0537M) r3
            int r4 = r3.f5239d
            int r12 = java.lang.Math.max(r12, r4)
            int r3 = r3.f5240e
            int r13 = java.lang.Math.max(r13, r3)
            if (r2 == r11) goto L50
            int r2 = r2 + 1
            goto L39
        L50:
            r2 = r12
            goto L53
        L52:
            r13 = r2
        L53:
            A.S r11 = new A.S
            r12 = 2
            r11.<init>(r12, r0)
            o0.F r10 = r10.s(r2, r13, r1, r11)
            goto L7d
        L5e:
            java.lang.Object r11 = r11.get(r2)
            o0.D r11 = (o0.InterfaceC0528D) r11
            o0.M r11 = r11.a(r12)
            int r12 = r11.f5239d
            int r13 = r11.f5240e
            O0.n r0 = new O0.n
            r2 = 0
            r0.<init>(r11, r2)
            o0.F r10 = r10.s(r12, r13, r1, r0)
            goto L7d
        L77:
            O0.d r11 = O0.C0163d.f2315j
            o0.F r10 = r10.s(r2, r2, r1, r11)
        L7d:
            return r10
        L7e:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r11.size()
            r0.<init>(r1)
            int r1 = r11.size()
            r2 = 0
            r3 = r2
        L8d:
            if (r3 >= r1) goto L9f
            java.lang.Object r4 = r11.get(r3)
            o0.D r4 = (o0.InterfaceC0528D) r4
            o0.M r4 = r4.a(r12)
            r0.add(r4)
            int r3 = r3 + 1
            goto L8d
        L9f:
            boolean r11 = r0.isEmpty()
            r1 = 1
            r3 = 0
            if (r11 == 0) goto La9
            r11 = r3
            goto Lcb
        La9:
            java.lang.Object r11 = r0.get(r2)
            r4 = r11
            o0.M r4 = (o0.AbstractC0537M) r4
            int r4 = r4.f5239d
            int r5 = s1.m.G(r0)
            if (r1 > r5) goto Lcb
            r6 = r1
        Lb9:
            java.lang.Object r7 = r0.get(r6)
            r8 = r7
            o0.M r8 = (o0.AbstractC0537M) r8
            int r8 = r8.f5239d
            if (r4 >= r8) goto Lc6
            r11 = r7
            r4 = r8
        Lc6:
            if (r6 == r5) goto Lcb
            int r6 = r6 + 1
            goto Lb9
        Lcb:
            o0.M r11 = (o0.AbstractC0537M) r11
            if (r11 == 0) goto Ld2
            int r11 = r11.f5239d
            goto Ld6
        Ld2:
            int r11 = L0.a.j(r12)
        Ld6:
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto Ldd
            goto Lff
        Ldd:
            java.lang.Object r2 = r0.get(r2)
            r3 = r2
            o0.M r3 = (o0.AbstractC0537M) r3
            int r3 = r3.f5240e
            int r4 = s1.m.G(r0)
            if (r1 > r4) goto Lfe
        Lec:
            java.lang.Object r5 = r0.get(r1)
            r6 = r5
            o0.M r6 = (o0.AbstractC0537M) r6
            int r6 = r6.f5240e
            if (r3 >= r6) goto Lf9
            r2 = r5
            r3 = r6
        Lf9:
            if (r1 == r4) goto Lfe
            int r1 = r1 + 1
            goto Lec
        Lfe:
            r3 = r2
        Lff:
            o0.M r3 = (o0.AbstractC0537M) r3
            if (r3 == 0) goto L106
            int r12 = r3.f5240e
            goto L10a
        L106:
            int r12 = L0.a.i(r12)
        L10a:
            A.S r13 = new A.S
            r1 = 1
            r13.<init>(r1, r0)
            s1.u r0 = s1.u.f7170d
            o0.F r10 = r10.s(r11, r12, r0, r13)
            return r10
    }
}
