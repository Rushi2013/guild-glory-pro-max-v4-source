package H;
/* renamed from: H.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0132b {

    /* renamed from: a  reason: collision with root package name */
    public final G.C0113p f1673a;

    /* renamed from: b  reason: collision with root package name */
    public H.C0131a f1674b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1675c;

    /* renamed from: d  reason: collision with root package name */
    public final G.N f1676d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1677e;

    /* renamed from: f  reason: collision with root package name */
    public int f1678f;

    /* renamed from: g  reason: collision with root package name */
    public int f1679g;

    /* renamed from: h  reason: collision with root package name */
    public final G.R0 f1680h;

    /* renamed from: i  reason: collision with root package name */
    public int f1681i;

    /* renamed from: j  reason: collision with root package name */
    public int f1682j;

    /* renamed from: k  reason: collision with root package name */
    public int f1683k;

    /* renamed from: l  reason: collision with root package name */
    public int f1684l;

    public C0132b(G.C0113p r1, H.C0131a r2) {
            r0 = this;
            r0.<init>()
            r0.f1673a = r1
            r0.f1674b = r2
            G.N r1 = new G.N
            r1.<init>()
            r0.f1676d = r1
            r1 = 1
            r0.f1677e = r1
            G.R0 r1 = new G.R0
            r2 = 0
            r1.<init>(r2)
            r0.f1680h = r1
            r1 = -1
            r0.f1681i = r1
            r0.f1682j = r1
            r0.f1683k = r1
            return
    }

    public final void a() {
            r2 = this;
            r2.c()
            G.R0 r0 = r2.f1680h
            java.util.ArrayList r1 = r0.f1414d
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L19
            java.util.ArrayList r0 = r0.f1414d
            int r1 = r0.size()
            int r1 = r1 + (-1)
            r0.remove(r1)
            goto L1f
        L19:
            int r0 = r2.f1679g
            int r0 = r0 + 1
            r2.f1679g = r0
        L1f:
            return
    }

    public final void b() {
            r20 = this;
            r0 = r20
            int r1 = r0.f1679g
            java.lang.String r3 = ")."
            java.lang.String r4 = " object arguments ("
            java.lang.String r5 = ") and "
            java.lang.String r6 = " int arguments ("
            java.lang.String r7 = ". Not all arguments were provided. Missing "
            java.lang.String r8 = "Error while pushing "
            java.lang.String r9 = "StringBuilder().apply(builderAction).toString()"
            java.lang.String r10 = ", "
            r11 = 0
            if (r1 <= 0) goto Laa
            H.a r13 = r0.f1674b
            r13.getClass()
            H.A r14 = H.A.f1660c
            H.D r13 = r13.f1672i
            r13.W(r14)
            F1.a.d0(r13, r11, r1)
            int r1 = r13.f1670o
            int r15 = r14.f1662a
            int r2 = H.D.P(r13, r15)
            int r12 = r14.f1663b
            if (r1 != r2) goto L3e
            int r1 = r13.f1671p
            int r2 = H.D.P(r13, r12)
            if (r1 != r2) goto L3e
            r0.f1679g = r11
            goto Lac
        L3e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = r11
        L44:
            if (r2 >= r15) goto L65
            r16 = 1
            int r18 = r16 << r2
            r19 = r15
            int r15 = r13.f1670o
            r15 = r18 & r15
            if (r15 == 0) goto L60
            if (r11 <= 0) goto L57
            r1.append(r10)
        L57:
            java.lang.String r15 = r14.b(r2)
            r1.append(r15)
            int r11 = r11 + 1
        L60:
            int r2 = r2 + 1
            r15 = r19
            goto L44
        L65:
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r2 = A.AbstractC0016m.i(r1, r9)
            r0 = 0
            r15 = 0
        L6f:
            if (r15 >= r12) goto L90
            r16 = 1
            int r17 = r16 << r15
            r18 = r12
            int r12 = r13.f1671p
            r12 = r17 & r12
            if (r12 == 0) goto L8b
            if (r11 <= 0) goto L82
            r2.append(r10)
        L82:
            java.lang.String r12 = r14.c(r15)
            r2.append(r12)
            int r0 = r0 + 1
        L8b:
            int r15 = r15 + 1
            r12 = r18
            goto L6f
        L90:
            java.lang.String r2 = r2.toString()
            D1.i.d(r2, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r8)
            r9.append(r14)
            r9.append(r7)
            A.AbstractC0016m.n(r9, r11, r6, r1, r5)
            A.AbstractC0016m.o(r9, r0, r4, r2, r3)
            r0 = 0
            throw r0
        Laa:
            r0 = r20
        Lac:
            G.R0 r1 = r0.f1680h
            java.util.ArrayList r2 = r1.f1414d
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L160
            H.a r2 = r0.f1674b
            java.util.ArrayList r1 = r1.f1414d
            int r11 = r1.size()
            java.lang.Object[] r12 = new java.lang.Object[r11]
            r13 = 0
        Lc1:
            if (r13 >= r11) goto Lcc
            java.lang.Object r14 = r1.get(r13)
            r12[r13] = r14
            int r13 = r13 + 1
            goto Lc1
        Lcc:
            r2.getClass()
            if (r11 != 0) goto Ld2
            goto Lf1
        Ld2:
            H.g r11 = H.g.f1690c
            H.D r2 = r2.f1672i
            r2.W(r11)
            r13 = 0
            F1.a.e0(r2, r13, r12)
            int r12 = r2.f1670o
            int r14 = r11.f1662a
            int r15 = H.D.P(r2, r14)
            int r13 = r11.f1663b
            if (r12 != r15) goto Lf5
            int r12 = r2.f1671p
            int r15 = H.D.P(r2, r13)
            if (r12 != r15) goto Lf5
        Lf1:
            r1.clear()
            goto L160
        Lf5:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r12 = 0
            r15 = 0
        Lfc:
            if (r12 >= r14) goto L11b
            r16 = 1
            int r18 = r16 << r12
            int r0 = r2.f1670o
            r0 = r18 & r0
            if (r0 == 0) goto L116
            if (r15 <= 0) goto L10d
            r1.append(r10)
        L10d:
            java.lang.String r0 = r11.b(r12)
            r1.append(r0)
            int r15 = r15 + 1
        L116:
            int r12 = r12 + 1
            r0 = r20
            goto Lfc
        L11b:
            java.lang.String r0 = r1.toString()
            java.lang.StringBuilder r1 = A.AbstractC0016m.i(r0, r9)
            r12 = 0
            r14 = 0
        L125:
            if (r12 >= r13) goto L146
            r16 = 1
            int r17 = r16 << r12
            r18 = r13
            int r13 = r2.f1671p
            r13 = r17 & r13
            if (r13 == 0) goto L141
            if (r15 <= 0) goto L138
            r1.append(r10)
        L138:
            java.lang.String r13 = r11.c(r12)
            r1.append(r13)
            int r14 = r14 + 1
        L141:
            int r12 = r12 + 1
            r13 = r18
            goto L125
        L146:
            java.lang.String r1 = r1.toString()
            D1.i.d(r1, r9)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r8)
            r2.append(r11)
            r2.append(r7)
            A.AbstractC0016m.n(r2, r15, r6, r0, r5)
            A.AbstractC0016m.o(r2, r14, r4, r1, r3)
            r0 = 0
            throw r0
        L160:
            return
    }

    public final void c() {
            r20 = this;
            r0 = r20
            int r1 = r0.f1684l
            if (r1 <= 0) goto L15f
            int r2 = r0.f1681i
            java.lang.String r4 = ")."
            java.lang.String r5 = " object arguments ("
            java.lang.String r6 = ") and "
            java.lang.String r7 = " int arguments ("
            java.lang.String r8 = ". Not all arguments were provided. Missing "
            java.lang.String r9 = "Error while pushing "
            java.lang.String r10 = "StringBuilder().apply(builderAction).toString()"
            java.lang.String r11 = ", "
            r12 = -1
            r13 = 0
            r14 = 1
            if (r2 < 0) goto Lb8
            r20.b()
            H.a r15 = r0.f1674b
            r15.getClass()
            H.t r3 = H.t.f1707c
            H.D r15 = r15.f1672i
            r15.W(r3)
            F1.a.d0(r15, r13, r2)
            F1.a.d0(r15, r14, r1)
            int r1 = r15.f1670o
            int r2 = r3.f1662a
            int r13 = H.D.P(r15, r2)
            int r14 = r3.f1663b
            if (r1 != r13) goto L4b
            int r1 = r15.f1671p
            int r13 = H.D.P(r15, r14)
            if (r1 != r13) goto L4b
            r0.f1681i = r12
        L48:
            r1 = 0
            goto Lf1
        L4b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r12 = 0
            r13 = 0
        L52:
            if (r12 >= r2) goto L73
            r17 = 1
            int r18 = r17 << r12
            r19 = r2
            int r2 = r15.f1670o
            r2 = r18 & r2
            if (r2 == 0) goto L6e
            if (r13 <= 0) goto L65
            r1.append(r11)
        L65:
            java.lang.String r2 = r3.b(r12)
            r1.append(r2)
            int r13 = r13 + 1
        L6e:
            int r12 = r12 + 1
            r2 = r19
            goto L52
        L73:
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r2 = A.AbstractC0016m.i(r1, r10)
            r0 = 0
            r12 = 0
        L7d:
            if (r12 >= r14) goto L9e
            r16 = 1
            int r18 = r16 << r12
            r19 = r14
            int r14 = r15.f1671p
            r14 = r18 & r14
            if (r14 == 0) goto L99
            if (r13 <= 0) goto L90
            r2.append(r11)
        L90:
            java.lang.String r14 = r3.c(r12)
            r2.append(r14)
            int r0 = r0 + 1
        L99:
            int r12 = r12 + 1
            r14 = r19
            goto L7d
        L9e:
            java.lang.String r2 = r2.toString()
            D1.i.d(r2, r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            r10.append(r3)
            r10.append(r8)
            A.AbstractC0016m.n(r10, r13, r7, r1, r6)
            A.AbstractC0016m.o(r10, r0, r5, r2, r4)
            r0 = 0
            throw r0
        Lb8:
            int r2 = r0.f1683k
            int r3 = r0.f1682j
            r20.b()
            H.a r13 = r0.f1674b
            r13.getClass()
            H.q r14 = H.q.f1704c
            H.D r13 = r13.f1672i
            r13.W(r14)
            r15 = 1
            F1.a.d0(r13, r15, r2)
            r2 = 0
            F1.a.d0(r13, r2, r3)
            r2 = 2
            F1.a.d0(r13, r2, r1)
            int r1 = r13.f1670o
            int r2 = r14.f1662a
            int r3 = H.D.P(r13, r2)
            int r15 = r14.f1663b
            if (r1 != r3) goto Lf4
            int r1 = r13.f1671p
            int r3 = H.D.P(r13, r15)
            if (r1 != r3) goto Lf4
            r0.f1682j = r12
            r0.f1683k = r12
            goto L48
        Lf1:
            r0.f1684l = r1
            goto L15f
        Lf4:
            r1 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r12 = r1
        Lfb:
            if (r12 >= r2) goto L11a
            r17 = 1
            int r18 = r17 << r12
            int r0 = r13.f1670o
            r0 = r18 & r0
            if (r0 == 0) goto L115
            if (r1 <= 0) goto L10c
            r3.append(r11)
        L10c:
            java.lang.String r0 = r14.b(r12)
            r3.append(r0)
            int r1 = r1 + 1
        L115:
            int r12 = r12 + 1
            r0 = r20
            goto Lfb
        L11a:
            java.lang.String r0 = r3.toString()
            java.lang.StringBuilder r2 = A.AbstractC0016m.i(r0, r10)
            r3 = 0
            r12 = 0
        L124:
            if (r3 >= r15) goto L145
            r16 = 1
            int r17 = r16 << r3
            r18 = r15
            int r15 = r13.f1671p
            r15 = r17 & r15
            if (r15 == 0) goto L140
            if (r1 <= 0) goto L137
            r2.append(r11)
        L137:
            java.lang.String r15 = r14.c(r3)
            r2.append(r15)
            int r12 = r12 + 1
        L140:
            int r3 = r3 + 1
            r15 = r18
            goto L124
        L145:
            java.lang.String r2 = r2.toString()
            D1.i.d(r2, r10)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r9)
            r3.append(r14)
            r3.append(r8)
            A.AbstractC0016m.n(r3, r1, r7, r0, r6)
            A.AbstractC0016m.o(r3, r12, r5, r2, r4)
            r0 = 0
            throw r0
        L15f:
            return
    }

    public final void d(boolean r14) {
            r13 = this;
            G.p r0 = r13.f1673a
            if (r14 == 0) goto L9
            G.E0 r14 = r0.f1500F
            int r14 = r14.f1324i
            goto Ld
        L9:
            G.E0 r14 = r0.f1500F
            int r14 = r14.f1322g
        Ld:
            int r0 = r13.f1678f
            int r0 = r14 - r0
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L17
            r3 = r2
            goto L18
        L17:
            r3 = r1
        L18:
            r4 = 0
            if (r3 == 0) goto Lb2
            if (r0 <= 0) goto Lb1
            H.a r3 = r13.f1674b
            r3.getClass()
            H.d r5 = H.C0134d.f1687c
            H.D r3 = r3.f1672i
            r3.W(r5)
            F1.a.d0(r3, r1, r0)
            int r0 = r3.f1670o
            int r6 = r5.f1662a
            int r7 = H.D.P(r3, r6)
            int r8 = r5.f1663b
            if (r0 != r7) goto L44
            int r0 = r3.f1671p
            int r7 = H.D.P(r3, r8)
            if (r0 != r7) goto L44
            r13.f1678f = r14
            goto Lb1
        L44:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r0 = r1
            r7 = r0
        L4b:
            java.lang.String r9 = ", "
            if (r0 >= r6) goto L67
            int r10 = r2 << r0
            int r11 = r3.f1670o
            r10 = r10 & r11
            if (r10 == 0) goto L64
            if (r7 <= 0) goto L5b
            r14.append(r9)
        L5b:
            java.lang.String r9 = r5.b(r0)
            r14.append(r9)
            int r7 = r7 + 1
        L64:
            int r0 = r0 + 1
            goto L4b
        L67:
            java.lang.String r14 = r14.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            java.lang.StringBuilder r6 = A.AbstractC0016m.i(r14, r0)
            r10 = r1
        L72:
            if (r1 >= r8) goto L8c
            int r11 = r2 << r1
            int r12 = r3.f1671p
            r11 = r11 & r12
            if (r11 == 0) goto L89
            if (r7 <= 0) goto L80
            r6.append(r9)
        L80:
            java.lang.String r11 = r5.c(r1)
            r6.append(r11)
            int r10 = r10 + 1
        L89:
            int r1 = r1 + 1
            goto L72
        L8c:
            java.lang.String r1 = r6.toString()
            D1.i.d(r1, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while pushing "
            r0.<init>(r2)
            r0.append(r5)
            java.lang.String r2 = ". Not all arguments were provided. Missing "
            r0.append(r2)
            java.lang.String r2 = " int arguments ("
            java.lang.String r3 = ") and "
            A.AbstractC0016m.n(r0, r7, r2, r14, r3)
            java.lang.String r14 = " object arguments ("
            java.lang.String r2 = ")."
            A.AbstractC0016m.o(r0, r10, r14, r1, r2)
            throw r4
        Lb1:
            return
        Lb2:
            java.lang.String r14 = "Tried to seek backward"
            G.C0089d.u(r14)
            throw r4
    }

    public final void e(int r2, int r3) {
            r1 = this;
            if (r3 <= 0) goto L2e
            if (r2 < 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto L1b
            int r0 = r1.f1681i
            if (r0 != r2) goto L13
            int r2 = r1.f1684l
            int r2 = r2 + r3
            r1.f1684l = r2
            goto L2e
        L13:
            r1.c()
            r1.f1681i = r2
            r1.f1684l = r3
            goto L2e
        L1b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid remove index "
            r3.<init>(r0)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            G.C0089d.u(r2)
            r2 = 0
            throw r2
        L2e:
            return
    }
}
