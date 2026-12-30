package l;
/* renamed from: l.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0434h implements o0.InterfaceC0529E {

    /* renamed from: a  reason: collision with root package name */
    public final l.C0439m f4576a;

    public C0434h(l.C0439m r1) {
            r0 = this;
            r0.<init>()
            r0.f4576a = r1
            return
    }

    @Override // o0.InterfaceC0529E
    public final int a(o0.InterfaceC0561m r6, java.util.List r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L38
        L9:
            java.lang.Object r6 = r7.get(r0)
            o0.D r6 = (o0.InterfaceC0528D) r6
            int r6 = r6.N(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = s1.m.G(r7)
            r2 = 1
            if (r2 > r1) goto L38
        L1e:
            java.lang.Object r3 = r7.get(r2)
            o0.D r3 = (o0.InterfaceC0528D) r3
            int r3 = r3.N(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L33
            r6 = r3
        L33:
            if (r2 == r1) goto L38
            int r2 = r2 + 1
            goto L1e
        L38:
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
        L3e:
            return r0
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r17, java.util.List r18, long r19) {
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r19
            int r4 = r18.size()
            o0.M[] r5 = new o0.AbstractC0537M[r4]
            int r6 = r18.size()
            r7 = 0
            r9 = 0
            r10 = r9
        L14:
            r11 = 1
            r12 = 0
            if (r10 >= r6) goto L4b
            java.lang.Object r13 = r1.get(r10)
            o0.D r13 = (o0.InterfaceC0528D) r13
            java.lang.Object r14 = r13.t()
            boolean r15 = r14 instanceof l.C0436j
            if (r15 == 0) goto L29
            r12 = r14
            l.j r12 = (l.C0436j) r12
        L29:
            if (r12 == 0) goto L48
            G.j0 r12 = r12.f4577a
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != r11) goto L48
            o0.M r7 = r13.a(r2)
            int r8 = r7.f5239d
            int r11 = r7.f5240e
            long r11 = i0.c.c(r8, r11)
            r5[r10] = r7
            r7 = r11
        L48:
            int r10 = r10 + 1
            goto L14
        L4b:
            int r6 = r18.size()
            r10 = r9
        L50:
            if (r10 >= r6) goto L65
            java.lang.Object r13 = r1.get(r10)
            o0.D r13 = (o0.InterfaceC0528D) r13
            r14 = r5[r10]
            if (r14 != 0) goto L62
            o0.M r13 = r13.a(r2)
            r5[r10] = r13
        L62:
            int r10 = r10 + 1
            goto L50
        L65:
            boolean r1 = r17.A()
            if (r1 == 0) goto L72
            r1 = 32
            long r1 = r7 >> r1
            int r1 = (int) r1
            goto Lbb
        L72:
            if (r4 != 0) goto L76
            r1 = r12
            goto Lb5
        L76:
            r1 = r5[r9]
            int r2 = r4 + (-1)
            if (r2 != 0) goto L7d
            goto Lb5
        L7d:
            if (r1 == 0) goto L82
            int r3 = r1.f5239d
            goto L83
        L82:
            r3 = r9
        L83:
            I1.d r6 = new I1.d
            r6.<init>(r11, r2, r11)
            int r2 = r6.f1771e
            if (r11 > r2) goto L8e
            r6 = r11
            goto L8f
        L8e:
            r6 = r9
        L8f:
            if (r6 == 0) goto L93
            r10 = r11
            goto L94
        L93:
            r10 = r2
        L94:
            if (r6 == 0) goto Lb5
            if (r10 != r2) goto La3
            if (r6 == 0) goto L9d
            r6 = r9
            r13 = r10
            goto La5
        L9d:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
        La3:
            int r13 = r10 + 1
        La5:
            r10 = r5[r10]
            if (r10 == 0) goto Lac
            int r14 = r10.f5239d
            goto Lad
        Lac:
            r14 = r9
        Lad:
            if (r3 >= r14) goto Lb3
            r1 = r10
            r10 = r13
            r3 = r14
            goto L94
        Lb3:
            r10 = r13
            goto L94
        Lb5:
            if (r1 == 0) goto Lba
            int r1 = r1.f5239d
            goto Lbb
        Lba:
            r1 = r9
        Lbb:
            boolean r2 = r17.A()
            if (r2 == 0) goto Lc9
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r7
            int r9 = (int) r2
            goto L10b
        Lc9:
            if (r4 != 0) goto Lcc
            goto L107
        Lcc:
            r12 = r5[r9]
            int r4 = r4 - r11
            if (r4 != 0) goto Ld2
            goto L107
        Ld2:
            if (r12 == 0) goto Ld7
            int r2 = r12.f5240e
            goto Ld8
        Ld7:
            r2 = r9
        Ld8:
            I1.d r3 = new I1.d
            r3.<init>(r11, r4, r11)
            int r3 = r3.f1771e
            if (r11 > r3) goto Le3
            r4 = r11
            goto Le4
        Le3:
            r4 = r9
        Le4:
            if (r4 == 0) goto Le7
            goto Le8
        Le7:
            r11 = r3
        Le8:
            if (r4 == 0) goto L107
            if (r11 != r3) goto Lf7
            if (r4 == 0) goto Lf1
            r4 = r9
            r6 = r11
            goto Lf9
        Lf1:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
        Lf7:
            int r6 = r11 + 1
        Lf9:
            r7 = r5[r11]
            if (r7 == 0) goto L100
            int r8 = r7.f5240e
            goto L101
        L100:
            r8 = r9
        L101:
            r11 = r6
            if (r2 >= r8) goto Le8
            r12 = r7
            r2 = r8
            goto Le8
        L107:
            if (r12 == 0) goto L10b
            int r9 = r12.f5240e
        L10b:
            boolean r2 = r17.A()
            if (r2 != 0) goto L121
            long r2 = i0.c.c(r1, r9)
            l.m r4 = r0.f4576a
            L0.j r6 = new L0.j
            r6.<init>(r2)
            G.j0 r2 = r4.f4586c
            r2.setValue(r6)
        L121:
            l.g r2 = new l.g
            r2.<init>(r5, r0, r1, r9)
            s1.u r3 = s1.u.f7170d
            r4 = r17
            o0.F r1 = r4.s(r1, r9, r3, r2)
            return r1
    }

    @Override // o0.InterfaceC0529E
    public final int f(o0.InterfaceC0561m r6, java.util.List r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L38
        L9:
            java.lang.Object r6 = r7.get(r0)
            o0.D r6 = (o0.InterfaceC0528D) r6
            int r6 = r6.c(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = s1.m.G(r7)
            r2 = 1
            if (r2 > r1) goto L38
        L1e:
            java.lang.Object r3 = r7.get(r2)
            o0.D r3 = (o0.InterfaceC0528D) r3
            int r3 = r3.c(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L33
            r6 = r3
        L33:
            if (r2 == r1) goto L38
            int r2 = r2 + 1
            goto L1e
        L38:
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
        L3e:
            return r0
    }

    @Override // o0.InterfaceC0529E
    public final int g(o0.InterfaceC0561m r6, java.util.List r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L38
        L9:
            java.lang.Object r6 = r7.get(r0)
            o0.D r6 = (o0.InterfaceC0528D) r6
            int r6 = r6.R(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = s1.m.G(r7)
            r2 = 1
            if (r2 > r1) goto L38
        L1e:
            java.lang.Object r3 = r7.get(r2)
            o0.D r3 = (o0.InterfaceC0528D) r3
            int r3 = r3.R(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L33
            r6 = r3
        L33:
            if (r2 == r1) goto L38
            int r2 = r2 + 1
            goto L1e
        L38:
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
        L3e:
            return r0
    }

    @Override // o0.InterfaceC0529E
    public final int h(o0.InterfaceC0561m r6, java.util.List r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L38
        L9:
            java.lang.Object r6 = r7.get(r0)
            o0.D r6 = (o0.InterfaceC0528D) r6
            int r6 = r6.Q(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = s1.m.G(r7)
            r2 = 1
            if (r2 > r1) goto L38
        L1e:
            java.lang.Object r3 = r7.get(r2)
            o0.D r3 = (o0.InterfaceC0528D) r3
            int r3 = r3.Q(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L33
            r6 = r3
        L33:
            if (r2 == r1) goto L38
            int r2 = r2 + 1
            goto L1e
        L38:
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
        L3e:
            return r0
    }
}
