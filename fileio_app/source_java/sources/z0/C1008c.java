package z0;
/* renamed from: z0.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1008c implements java.lang.Appendable {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.StringBuilder f8124a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.ArrayList f8125b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.ArrayList f8126c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.ArrayList f8127d;

    public C1008c(z0.C1011f r3) {
            r2 = this;
            r2.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r1 = 16
            r0.<init>(r1)
            r2.f8124a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f8125b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f8126c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f8127d = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.b(r3)
            return
    }

    public final void a(z0.z r3, int r4, int r5) {
            r2 = this;
            java.util.ArrayList r0 = r2.f8125b
            z0.b r1 = new z0.b
            r1.<init>(r4, r5, r3)
            r0.add(r1)
            return
    }

    @Override // java.lang.Appendable
    public final java.lang.Appendable append(char r2) {
            r1 = this;
            java.lang.StringBuilder r0 = r1.f8124a
            r0.append(r2)
            return r1
    }

    @Override // java.lang.Appendable
    public final java.lang.Appendable append(java.lang.CharSequence r2) {
            r1 = this;
            boolean r0 = r2 instanceof z0.C1011f
            if (r0 == 0) goto La
            z0.f r2 = (z0.C1011f) r2
            r1.b(r2)
            goto Lf
        La:
            java.lang.StringBuilder r0 = r1.f8124a
            r0.append(r2)
        Lf:
            return r1
    }

    @Override // java.lang.Appendable
    public final java.lang.Appendable append(java.lang.CharSequence r13, int r14, int r15) {
            r12 = this;
            boolean r0 = r13 instanceof z0.C1011f
            java.lang.StringBuilder r1 = r12.f8124a
            if (r0 == 0) goto L15a
            z0.f r13 = (z0.C1011f) r13
            int r0 = r1.length()
            java.lang.String r2 = r13.f8132a
            r1.append(r2, r14, r15)
            java.util.List r1 = z0.AbstractC1012g.b(r13, r14, r15)
            r2 = 0
            if (r1 == 0) goto L35
            int r3 = r1.size()
            r4 = r2
        L1d:
            if (r4 >= r3) goto L35
            java.lang.Object r5 = r1.get(r4)
            z0.d r5 = (z0.C1009d) r5
            java.lang.Object r6 = r5.f8128a
            z0.z r6 = (z0.z) r6
            int r7 = r5.f8129b
            int r7 = r7 + r0
            int r5 = r5.f8130c
            int r5 = r5 + r0
            r12.a(r6, r7, r5)
            int r4 = r4 + 1
            goto L1d
        L35:
            r1 = 0
            java.lang.String r3 = r13.f8132a
            if (r14 != r15) goto L3c
        L3a:
            r4 = r1
            goto La2
        L3c:
            java.util.List r4 = r13.f8134c
            if (r4 != 0) goto L41
            goto L3a
        L41:
            if (r14 != 0) goto L4a
            int r5 = r3.length()
            if (r15 < r5) goto L4a
            goto La2
        L4a:
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r4.size()
            r5.<init>(r6)
            int r6 = r4.size()
            r7 = r2
        L58:
            if (r7 >= r6) goto L71
            java.lang.Object r8 = r4.get(r7)
            r9 = r8
            z0.d r9 = (z0.C1009d) r9
            int r10 = r9.f8129b
            int r9 = r9.f8130c
            boolean r9 = z0.AbstractC1012g.c(r14, r15, r10, r9)
            if (r9 == 0) goto L6e
            r5.add(r8)
        L6e:
            int r7 = r7 + 1
            goto L58
        L71:
            java.util.ArrayList r4 = new java.util.ArrayList
            int r6 = r5.size()
            r4.<init>(r6)
            int r6 = r5.size()
            r7 = r2
        L7f:
            if (r7 >= r6) goto La2
            java.lang.Object r8 = r5.get(r7)
            z0.d r8 = (z0.C1009d) r8
            z0.d r9 = new z0.d
            java.lang.Object r10 = r8.f8128a
            int r11 = r8.f8129b
            int r11 = a.AbstractC0220a.u(r11, r14, r15)
            int r11 = r11 - r14
            int r8 = r8.f8130c
            int r8 = a.AbstractC0220a.u(r8, r14, r15)
            int r8 = r8 - r14
            r9.<init>(r11, r8, r10)
            r4.add(r9)
            int r7 = r7 + 1
            goto L7f
        La2:
            if (r4 == 0) goto Lc8
            int r5 = r4.size()
            r6 = r2
        La9:
            if (r6 >= r5) goto Lc8
            java.lang.Object r7 = r4.get(r6)
            z0.d r7 = (z0.C1009d) r7
            java.lang.Object r8 = r7.f8128a
            z0.r r8 = (z0.r) r8
            int r9 = r7.f8129b
            int r9 = r9 + r0
            int r7 = r7.f8130c
            int r7 = r7 + r0
            java.util.ArrayList r10 = r12.f8126c
            z0.b r11 = new z0.b
            r11.<init>(r9, r7, r8)
            r10.add(r11)
            int r6 = r6 + 1
            goto La9
        Lc8:
            if (r14 != r15) goto Lcc
            goto L135
        Lcc:
            java.util.List r13 = r13.f8135d
            if (r13 != 0) goto Ld1
            goto L135
        Ld1:
            if (r14 != 0) goto Ldb
            int r1 = r3.length()
            if (r15 < r1) goto Ldb
        Ld9:
            r1 = r13
            goto L135
        Ldb:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r13.size()
            r1.<init>(r3)
            int r3 = r13.size()
            r4 = r2
        Le9:
            if (r4 >= r3) goto L102
            java.lang.Object r5 = r13.get(r4)
            r6 = r5
            z0.d r6 = (z0.C1009d) r6
            int r7 = r6.f8129b
            int r6 = r6.f8130c
            boolean r6 = z0.AbstractC1012g.c(r14, r15, r7, r6)
            if (r6 == 0) goto Lff
            r1.add(r5)
        Lff:
            int r4 = r4 + 1
            goto Le9
        L102:
            java.util.ArrayList r13 = new java.util.ArrayList
            int r3 = r1.size()
            r13.<init>(r3)
            int r3 = r1.size()
            r4 = r2
        L110:
            if (r4 >= r3) goto Ld9
            java.lang.Object r5 = r1.get(r4)
            z0.d r5 = (z0.C1009d) r5
            java.lang.String r6 = r5.f8131d
            int r7 = r5.f8129b
            int r7 = a.AbstractC0220a.u(r7, r14, r15)
            int r7 = r7 - r14
            int r8 = r5.f8130c
            int r8 = a.AbstractC0220a.u(r8, r14, r15)
            int r8 = r8 - r14
            z0.d r9 = new z0.d
            java.lang.Object r5 = r5.f8128a
            r9.<init>(r5, r7, r8, r6)
            r13.add(r9)
            int r4 = r4 + 1
            goto L110
        L135:
            if (r1 == 0) goto L15d
            int r13 = r1.size()
        L13b:
            if (r2 >= r13) goto L15d
            java.lang.Object r14 = r1.get(r2)
            z0.d r14 = (z0.C1009d) r14
            java.util.ArrayList r15 = r12.f8127d
            z0.b r3 = new z0.b
            java.lang.Object r4 = r14.f8128a
            int r5 = r14.f8129b
            int r5 = r5 + r0
            int r6 = r14.f8130c
            int r6 = r6 + r0
            java.lang.String r14 = r14.f8131d
            r3.<init>(r4, r5, r6, r14)
            r15.add(r3)
            int r2 = r2 + 1
            goto L13b
        L15a:
            r1.append(r13, r14, r15)
        L15d:
            return r12
    }

    public final void b(z0.C1011f r11) {
            r10 = this;
            java.lang.StringBuilder r0 = r10.f8124a
            int r1 = r0.length()
            java.lang.String r2 = r11.f8132a
            r0.append(r2)
            r0 = 0
            java.util.List r2 = r11.f8133b
            if (r2 == 0) goto L2d
            int r3 = r2.size()
            r4 = r0
        L15:
            if (r4 >= r3) goto L2d
            java.lang.Object r5 = r2.get(r4)
            z0.d r5 = (z0.C1009d) r5
            java.lang.Object r6 = r5.f8128a
            z0.z r6 = (z0.z) r6
            int r7 = r5.f8129b
            int r7 = r7 + r1
            int r5 = r5.f8130c
            int r5 = r5 + r1
            r10.a(r6, r7, r5)
            int r4 = r4 + 1
            goto L15
        L2d:
            java.util.List r2 = r11.f8134c
            if (r2 == 0) goto L55
            int r3 = r2.size()
            r4 = r0
        L36:
            if (r4 >= r3) goto L55
            java.lang.Object r5 = r2.get(r4)
            z0.d r5 = (z0.C1009d) r5
            java.lang.Object r6 = r5.f8128a
            z0.r r6 = (z0.r) r6
            int r7 = r5.f8129b
            int r7 = r7 + r1
            int r5 = r5.f8130c
            int r5 = r5 + r1
            java.util.ArrayList r8 = r10.f8126c
            z0.b r9 = new z0.b
            r9.<init>(r7, r5, r6)
            r8.add(r9)
            int r4 = r4 + 1
            goto L36
        L55:
            java.util.List r11 = r11.f8135d
            if (r11 == 0) goto L7c
            int r2 = r11.size()
        L5d:
            if (r0 >= r2) goto L7c
            java.lang.Object r3 = r11.get(r0)
            z0.d r3 = (z0.C1009d) r3
            java.util.ArrayList r4 = r10.f8127d
            z0.b r5 = new z0.b
            java.lang.Object r6 = r3.f8128a
            int r7 = r3.f8129b
            int r7 = r7 + r1
            int r8 = r3.f8130c
            int r8 = r8 + r1
            java.lang.String r3 = r3.f8131d
            r5.<init>(r6, r7, r8, r3)
            r4.add(r5)
            int r0 = r0 + 1
            goto L5d
        L7c:
            return
    }

    public final z0.C1011f c() {
            r11 = this;
            java.lang.StringBuilder r0 = r11.f8124a
            java.lang.String r1 = r0.toString()
            java.util.ArrayList r2 = r11.f8125b
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L17:
            if (r6 >= r4) goto L2d
            java.lang.Object r7 = r2.get(r6)
            z0.b r7 = (z0.C1007b) r7
            int r8 = r0.length()
            z0.d r7 = r7.a(r8)
            r3.add(r7)
            int r6 = r6 + 1
            goto L17
        L2d:
            boolean r2 = r3.isEmpty()
            r4 = 0
            if (r2 == 0) goto L35
            r3 = r4
        L35:
            java.util.ArrayList r2 = r11.f8126c
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r2.size()
            r6.<init>(r7)
            int r7 = r2.size()
            r8 = r5
        L45:
            if (r8 >= r7) goto L5b
            java.lang.Object r9 = r2.get(r8)
            z0.b r9 = (z0.C1007b) r9
            int r10 = r0.length()
            z0.d r9 = r9.a(r10)
            r6.add(r9)
            int r8 = r8 + 1
            goto L45
        L5b:
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L62
            r6 = r4
        L62:
            java.util.ArrayList r2 = r11.f8127d
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r2.size()
            r7.<init>(r8)
            int r8 = r2.size()
        L71:
            if (r5 >= r8) goto L87
            java.lang.Object r9 = r2.get(r5)
            z0.b r9 = (z0.C1007b) r9
            int r10 = r0.length()
            z0.d r9 = r9.a(r10)
            r7.add(r9)
            int r5 = r5 + 1
            goto L71
        L87:
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L8e
            goto L8f
        L8e:
            r4 = r7
        L8f:
            z0.f r0 = new z0.f
            r0.<init>(r1, r3, r6, r4)
            return r0
    }
}
