package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H0 {

    /* renamed from: a  reason: collision with root package name */
    public final G.F0 f1348a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f1349b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object[] f1350c;

    /* renamed from: d  reason: collision with root package name */
    public java.util.ArrayList f1351d;

    /* renamed from: e  reason: collision with root package name */
    public java.util.HashMap f1352e;

    /* renamed from: f  reason: collision with root package name */
    public j.r f1353f;

    /* renamed from: g  reason: collision with root package name */
    public int f1354g;

    /* renamed from: h  reason: collision with root package name */
    public int f1355h;

    /* renamed from: i  reason: collision with root package name */
    public int f1356i;

    /* renamed from: j  reason: collision with root package name */
    public int f1357j;

    /* renamed from: k  reason: collision with root package name */
    public int f1358k;

    /* renamed from: l  reason: collision with root package name */
    public int f1359l;

    /* renamed from: m  reason: collision with root package name */
    public int f1360m;

    /* renamed from: n  reason: collision with root package name */
    public int f1361n;

    /* renamed from: o  reason: collision with root package name */
    public int f1362o;

    /* renamed from: p  reason: collision with root package name */
    public final G.N f1363p;

    /* renamed from: q  reason: collision with root package name */
    public final G.N f1364q;

    /* renamed from: r  reason: collision with root package name */
    public final G.N f1365r;

    /* renamed from: s  reason: collision with root package name */
    public j.r f1366s;

    /* renamed from: t  reason: collision with root package name */
    public int f1367t;

    /* renamed from: u  reason: collision with root package name */
    public int f1368u;

    /* renamed from: v  reason: collision with root package name */
    public int f1369v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f1370w;

    /* renamed from: x  reason: collision with root package name */
    public A.Z f1371x;

    public H0(G.F0 r4) {
            r3 = this;
            r3.<init>()
            r3.f1348a = r4
            int[] r0 = r4.f1333d
            r3.f1349b = r0
            java.lang.Object[] r1 = r4.f1335f
            r3.f1350c = r1
            java.util.ArrayList r2 = r4.f1340k
            r3.f1351d = r2
            java.util.HashMap r2 = r4.f1341l
            r3.f1352e = r2
            j.r r2 = r4.f1342m
            r3.f1353f = r2
            int r2 = r4.f1334e
            r3.f1354g = r2
            int r0 = r0.length
            int r0 = r0 / 5
            int r0 = r0 - r2
            r3.f1355h = r0
            int r4 = r4.f1336g
            r3.f1358k = r4
            int r0 = r1.length
            int r0 = r0 - r4
            r3.f1359l = r0
            r3.f1360m = r2
            G.N r4 = new G.N
            r4.<init>()
            r3.f1363p = r4
            G.N r4 = new G.N
            r4.<init>()
            r3.f1364q = r4
            G.N r4 = new G.N
            r4.<init>()
            r3.f1365r = r4
            r3.f1368u = r2
            r4 = -1
            r3.f1369v = r4
            return
    }

    public static int h(int r0, int r1, int r2, int r3) {
            if (r0 <= r1) goto L7
            int r3 = r3 - r2
            int r3 = r3 - r0
            int r3 = r3 + 1
            int r0 = -r3
        L7:
            return r0
    }

    public final boolean A() {
            r7 = this;
            int r0 = r7.f1361n
            if (r0 != 0) goto L7b
            int r0 = r7.f1367t
            int r1 = r7.f1356i
            int[] r2 = r7.f1349b
            int r3 = r7.p(r0)
            int r2 = r7.f(r2, r3)
            int r3 = r7.f1367t
            int r3 = r7.p(r3)
            int r4 = r7.f1367t
            int[] r5 = r7.f1349b
            int r5 = G.C0089d.j(r5, r3)
            int r5 = r5 + r4
            r7.f1367t = r5
            int[] r4 = r7.f1349b
            int r5 = r7.p(r5)
            int r4 = r7.f(r4, r5)
            r7.f1356i = r4
            int[] r4 = r7.f1349b
            boolean r4 = G.C0089d.m(r4, r3)
            if (r4 == 0) goto L39
            r3 = 1
            goto L3f
        L39:
            int[] r4 = r7.f1349b
            int r3 = G.C0089d.o(r4, r3)
        L3f:
            int r4 = r7.f1369v
            r7.G(r4)
            A.Z r4 = r7.f1371x
            if (r4 == 0) goto L62
        L48:
            java.lang.Object r5 = r4.f81e
            java.util.List r5 = (java.util.List) r5
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L62
            java.lang.Object r5 = s1.l.P(r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r5 < r0) goto L62
            r4.B()
            goto L48
        L62:
            int r4 = r7.f1367t
            int r4 = r4 - r0
            boolean r4 = r7.B(r0, r4)
            int r5 = r7.f1356i
            int r5 = r5 - r2
            int r6 = r0 + (-1)
            r7.C(r2, r5, r6)
            r7.f1367t = r0
            r7.f1356i = r1
            int r0 = r7.f1362o
            int r0 = r0 - r3
            r7.f1362o = r0
            return r4
        L7b:
            java.lang.String r0 = "Cannot remove group while inserting"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
    }

    public final boolean B(int r9, int r10) {
            r8 = this;
            r0 = 0
            if (r10 <= 0) goto L8e
            java.util.ArrayList r1 = r8.f1351d
            r8.u(r9)
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L60
            java.util.HashMap r1 = r8.f1352e
            int r2 = r8.f1355h
            int r3 = r9 + r10
            int r4 = r8.m()
            int r4 = r4 - r2
            java.util.ArrayList r2 = r8.f1351d
            int r2 = G.C0089d.n(r2, r3, r4)
            java.util.ArrayList r4 = r8.f1351d
            int r4 = r4.size()
            if (r2 < r4) goto L29
            int r2 = r2 + (-1)
        L29:
            int r4 = r2 + 1
            r5 = r0
        L2c:
            if (r2 < 0) goto L52
            java.util.ArrayList r6 = r8.f1351d
            java.lang.Object r6 = r6.get(r2)
            G.c r6 = (G.C0087c) r6
            int r7 = r8.c(r6)
            if (r7 < r9) goto L52
            if (r7 >= r3) goto L4f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r6.f1439a = r4
            if (r1 == 0) goto L4a
            java.lang.Object r4 = r1.remove(r6)
            G.M r4 = (G.M) r4
        L4a:
            if (r5 != 0) goto L4e
            int r5 = r2 + 1
        L4e:
            r4 = r2
        L4f:
            int r2 = r2 + (-1)
            goto L2c
        L52:
            if (r4 >= r5) goto L55
            r0 = 1
        L55:
            if (r0 == 0) goto L60
            java.util.ArrayList r1 = r8.f1351d
            java.util.List r1 = r1.subList(r4, r5)
            r1.clear()
        L60:
            r8.f1354g = r9
            int r1 = r8.f1355h
            int r1 = r1 + r10
            r8.f1355h = r1
            int r1 = r8.f1360m
            if (r1 <= r9) goto L72
            int r1 = r1 - r10
            int r9 = java.lang.Math.max(r9, r1)
            r8.f1360m = r9
        L72:
            int r9 = r8.f1368u
            int r1 = r8.f1354g
            if (r9 < r1) goto L7b
            int r9 = r9 - r10
            r8.f1368u = r9
        L7b:
            int r9 = r8.f1369v
            if (r9 < 0) goto L8e
            int[] r10 = r8.f1349b
            int r1 = r8.p(r9)
            boolean r10 = G.C0089d.h(r10, r1)
            if (r10 == 0) goto L8e
            r8.L(r9)
        L8e:
            return r0
    }

    public final void C(int r3, int r4, int r5) {
            r2 = this;
            if (r4 <= 0) goto L1a
            int r0 = r2.f1359l
            int r1 = r3 + r4
            r2.v(r1, r5)
            r2.f1358k = r3
            int r0 = r0 + r4
            r2.f1359l = r0
            java.lang.Object[] r5 = r2.f1350c
            s1.k.x0(r5, r3, r1)
            int r5 = r2.f1357j
            if (r5 < r3) goto L1a
            int r5 = r5 - r4
            r2.f1357j = r5
        L1a:
            return
    }

    public final void D() {
            r2 = this;
            int r0 = r2.f1368u
            r2.f1367t = r0
            int[] r1 = r2.f1349b
            int r0 = r2.p(r0)
            int r0 = r2.f(r1, r0)
            r2.f1356i = r0
            return
    }

    public final int E(int[] r2, int r3) {
            r1 = this;
            int r0 = r1.m()
            if (r3 < r0) goto Ld
            java.lang.Object[] r2 = r1.f1350c
            int r2 = r2.length
            int r3 = r1.f1359l
            int r2 = r2 - r3
            goto L1d
        Ld:
            int r2 = G.C0089d.r(r2, r3)
            int r3 = r1.f1359l
            java.lang.Object[] r0 = r1.f1350c
            int r0 = r0.length
            if (r2 >= 0) goto L1d
            int r0 = r0 - r3
            int r0 = r0 + r2
            int r0 = r0 + 1
            r2 = r0
        L1d:
            return r2
    }

    public final int F(int r4, int r5) {
            r3 = this;
            int r0 = r3.p(r4)
            int[] r1 = r3.f1349b
            int r0 = r3.E(r1, r0)
            int[] r1 = r3.f1349b
            int r2 = r4 + 1
            int r2 = r3.p(r2)
            int r1 = r3.f(r1, r2)
            int r2 = r0 + r5
            if (r2 < r0) goto L1e
            if (r2 >= r1) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            if (r0 == 0) goto L22
            return r2
        L22:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Write to an invalid slot index "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " for group "
            r0.append(r5)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            G.C0089d.u(r4)
            r4 = 0
            throw r4
    }

    public final G.M G(int r3) {
            r2 = this;
            java.util.HashMap r0 = r2.f1352e
            r1 = 0
            if (r0 == 0) goto L12
            G.c r3 = r2.J(r3)
            if (r3 == 0) goto L12
            java.lang.Object r3 = r0.get(r3)
            r1 = r3
            G.M r1 = (G.M) r1
        L12:
            return r1
    }

    public final void H() {
            r2 = this;
            int r0 = r2.f1361n
            if (r0 != 0) goto Lb
            G.W r0 = G.C0105l.f1474a
            r1 = 0
            r2.I(r1, r0, r1, r0)
            return
        Lb:
            java.lang.String r0 = "Key must be supplied when inserting"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
    }

    public final void I(int r17, java.lang.Object r18, boolean r19, java.lang.Object r20) {
            r16 = this;
            r0 = r16
            r1 = r18
            r2 = r20
            int r3 = r0.f1369v
            int r4 = r0.f1361n
            r5 = 0
            r6 = 1
            if (r4 <= 0) goto L10
            r4 = r6
            goto L11
        L10:
            r4 = r5
        L11:
            G.N r7 = r0.f1365r
            int r8 = r0.f1362o
            r7.b(r8)
            G.W r7 = G.C0105l.f1474a
            if (r4 == 0) goto Lb6
            int r4 = r0.f1367t
            int[] r8 = r0.f1349b
            int r9 = r0.p(r4)
            int r8 = r0.f(r8, r9)
            r0.r(r6)
            r0.f1356i = r8
            r0.f1357j = r8
            int r9 = r0.p(r4)
            if (r1 == r7) goto L37
            r10 = r6
            goto L38
        L37:
            r10 = r5
        L38:
            if (r19 != 0) goto L3e
            if (r2 == r7) goto L3e
            r7 = r6
            goto L3f
        L3e:
            r7 = r5
        L3f:
            int r11 = r0.f1359l
            int r12 = r0.f1358k
            java.lang.Object[] r13 = r0.f1350c
            int r13 = r13.length
            int r8 = h(r8, r12, r11, r13)
            if (r8 < 0) goto L59
            int r11 = r0.f1360m
            if (r11 >= r4) goto L59
            java.lang.Object[] r11 = r0.f1350c
            int r11 = r11.length
            int r12 = r0.f1359l
            int r11 = r11 - r12
            int r11 = r11 - r8
            int r11 = r11 + r6
            int r8 = -r11
        L59:
            int[] r6 = r0.f1349b
            int r11 = r0.f1369v
            if (r19 == 0) goto L62
            r12 = 1073741824(0x40000000, float:2.0)
            goto L63
        L62:
            r12 = r5
        L63:
            if (r10 == 0) goto L68
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto L69
        L68:
            r13 = r5
        L69:
            if (r7 == 0) goto L6e
            r14 = 268435456(0x10000000, float:2.524355E-29)
            goto L6f
        L6e:
            r14 = r5
        L6f:
            int r9 = r9 * 5
            r6[r9] = r17
            int r15 = r9 + 1
            r12 = r12 | r13
            r12 = r12 | r14
            r6[r15] = r12
            int r12 = r9 + 2
            r6[r12] = r11
            int r11 = r9 + 3
            r6[r11] = r5
            int r9 = r9 + 4
            r6[r9] = r8
            int r6 = r19 + r10
            int r6 = r6 + r7
            if (r6 <= 0) goto La8
            r0.s(r6, r4)
            java.lang.Object[] r6 = r0.f1350c
            int r8 = r0.f1356i
            if (r19 == 0) goto L98
            int r9 = r8 + 1
            r6[r8] = r2
            r8 = r9
        L98:
            if (r10 == 0) goto L9f
            int r9 = r8 + 1
            r6[r8] = r1
            r8 = r9
        L9f:
            if (r7 == 0) goto La6
            int r1 = r8 + 1
            r6[r8] = r2
            r8 = r1
        La6:
            r0.f1356i = r8
        La8:
            r0.f1362o = r5
            int r1 = r4 + 1
            r0.f1369v = r4
            r0.f1367t = r1
            if (r3 < 0) goto L10f
            r0.G(r3)
            goto L10f
        Lb6:
            G.N r1 = r0.f1363p
            r1.b(r3)
            int r1 = r16.m()
            int r3 = r0.f1355h
            int r1 = r1 - r3
            int r3 = r0.f1368u
            int r1 = r1 - r3
            G.N r3 = r0.f1364q
            r3.b(r1)
            int r1 = r0.f1367t
            int r3 = r0.p(r1)
            boolean r4 = D1.i.a(r2, r7)
            if (r4 != 0) goto Le1
            if (r19 == 0) goto Lde
            int r4 = r0.f1367t
            r0.M(r4, r2)
            goto Le1
        Lde:
            r0.K(r2)
        Le1:
            int[] r2 = r0.f1349b
            int r2 = r0.E(r2, r3)
            r0.f1356i = r2
            int[] r2 = r0.f1349b
            int r4 = r0.f1367t
            int r4 = r4 + r6
            int r4 = r0.p(r4)
            int r2 = r0.f(r2, r4)
            r0.f1357j = r2
            int[] r2 = r0.f1349b
            int r2 = G.C0089d.o(r2, r3)
            r0.f1362o = r2
            r0.f1369v = r1
            int r2 = r1 + 1
            r0.f1367t = r2
            int[] r2 = r0.f1349b
            int r3 = r3 * 5
            int r3 = r3 + 3
            r2 = r2[r3]
            int r1 = r1 + r2
        L10f:
            r0.f1368u = r1
            return
    }

    public final G.C0087c J(int r4) {
            r3 = this;
            r0 = 0
            if (r4 < 0) goto L1c
            int r1 = r3.n()
            if (r4 >= r1) goto L1c
            java.util.ArrayList r1 = r3.f1351d
            int r2 = r3.n()
            int r4 = G.C0089d.P(r1, r4, r2)
            if (r4 < 0) goto L1c
            java.lang.Object r4 = r1.get(r4)
            r0 = r4
            G.c r0 = (G.C0087c) r0
        L1c:
            return r0
    }

    public final void K(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f1367t
            int r0 = r4.p(r0)
            int[] r1 = r4.f1349b
            boolean r1 = G.C0089d.k(r1, r0)
            if (r1 == 0) goto L2a
            java.lang.Object[] r1 = r4.f1350c
            int[] r2 = r4.f1349b
            int r3 = r4.f(r2, r0)
            int r0 = r0 * 5
            int r0 = r0 + 1
            r0 = r2[r0]
            int r0 = r0 >> 29
            int r0 = G.C0089d.w(r0)
            int r0 = r0 + r3
            int r0 = r4.g(r0)
            r1[r0] = r5
            return
        L2a:
            java.lang.String r5 = "Updating the data of a group that was not created with a data slot"
            G.C0089d.u(r5)
            r5 = 0
            throw r5
    }

    public final void L(int r3) {
            r2 = this;
            if (r3 < 0) goto L11
            A.Z r0 = r2.f1371x
            if (r0 != 0) goto Le
            A.Z r0 = new A.Z
            r1 = 5
            r0.<init>(r1)
            r2.f1371x = r0
        Le:
            r0.m(r3)
        L11:
            return
    }

    public final void M(int r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.p(r4)
            int[] r1 = r3.f1349b
            int r2 = r1.length
            if (r0 >= r2) goto L11
            boolean r1 = G.C0089d.m(r1, r0)
            if (r1 == 0) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 == 0) goto L23
            java.lang.Object[] r4 = r3.f1350c
            int[] r1 = r3.f1349b
            int r0 = r3.f(r1, r0)
            int r0 = r3.g(r0)
            r4[r0] = r5
            return
        L23:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Updating the node of a group at "
            r5.<init>(r0)
            r5.append(r4)
            java.lang.String r4 = " that was not created with as a node group"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            G.C0089d.u(r4)
            r4 = 0
            throw r4
    }

    public final void a(int r5) {
            r4 = this;
            r0 = 0
            r1 = 1
            if (r5 < 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            r3 = 0
            if (r2 == 0) goto L5e
            int r2 = r4.f1361n
            if (r2 > 0) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r0
        L11:
            if (r2 == 0) goto L58
            if (r5 != 0) goto L16
            return
        L16:
            int r2 = r4.f1367t
            int r2 = r2 + r5
            int r5 = r4.f1369v
            if (r2 < r5) goto L22
            int r5 = r4.f1368u
            if (r2 > r5) goto L22
            r0 = r1
        L22:
            if (r0 == 0) goto L35
            r4.f1367t = r2
            int[] r5 = r4.f1349b
            int r0 = r4.p(r2)
            int r5 = r4.f(r5, r0)
            r4.f1356i = r5
            r4.f1357j = r5
            return
        L35:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot seek outside the current group ("
            r5.<init>(r0)
            int r0 = r4.f1369v
            r5.append(r0)
            r0 = 45
            r5.append(r0)
            int r0 = r4.f1368u
            r5.append(r0)
            r0 = 41
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            G.C0089d.u(r5)
            throw r3
        L58:
            java.lang.String r5 = "Cannot call seek() while inserting"
            G.C0089d.S(r5)
            throw r3
        L5e:
            java.lang.String r5 = "Cannot seek backwards"
            G.C0089d.u(r5)
            throw r3
    }

    public final G.C0087c b(int r5) {
            r4 = this;
            java.util.ArrayList r0 = r4.f1351d
            int r1 = r4.n()
            int r1 = G.C0089d.P(r0, r5, r1)
            if (r1 >= 0) goto L23
            G.c r2 = new G.c
            int r3 = r4.f1354g
            if (r5 > r3) goto L13
            goto L19
        L13:
            int r3 = r4.n()
            int r3 = r3 - r5
            int r5 = -r3
        L19:
            r2.<init>(r5)
            int r1 = r1 + 1
            int r5 = -r1
            r0.add(r5, r2)
            goto L2a
        L23:
            java.lang.Object r5 = r0.get(r1)
            r2 = r5
            G.c r2 = (G.C0087c) r2
        L2a:
            return r2
    }

    public final int c(G.C0087c r2) {
            r1 = this;
            int r2 = r2.f1439a
            if (r2 >= 0) goto L9
            int r0 = r1.n()
            int r2 = r2 + r0
        L9:
            return r2
    }

    public final void d() {
            r2 = this;
            int r0 = r2.f1361n
            int r1 = r0 + 1
            r2.f1361n = r1
            if (r0 != 0) goto L17
            int r0 = r2.m()
            int r1 = r2.f1355h
            int r0 = r0 - r1
            int r1 = r2.f1368u
            int r0 = r0 - r1
            G.N r1 = r2.f1364q
            r1.b(r0)
        L17:
            return
    }

    public final void e(boolean r9) {
            r8 = this;
            r0 = 1
            r8.f1370w = r0
            if (r9 == 0) goto L2a
            G.N r9 = r8.f1363p
            int r9 = r9.f1387b
            if (r9 != 0) goto L2a
            int r9 = r8.n()
            r8.u(r9)
            java.lang.Object[] r9 = r8.f1350c
            int r9 = r9.length
            int r0 = r8.f1359l
            int r9 = r9 - r0
            int r0 = r8.f1354g
            r8.v(r9, r0)
            int r9 = r8.f1358k
            int r0 = r8.f1359l
            int r0 = r0 + r9
            java.lang.Object[] r1 = r8.f1350c
            s1.k.x0(r1, r9, r0)
            r8.z()
        L2a:
            int[] r9 = r8.f1349b
            int r0 = r8.f1354g
            java.lang.Object[] r1 = r8.f1350c
            int r2 = r8.f1358k
            java.util.ArrayList r3 = r8.f1351d
            java.util.HashMap r4 = r8.f1352e
            j.r r5 = r8.f1353f
            G.F0 r6 = r8.f1348a
            r6.getClass()
            boolean r7 = r6.f1338i
            if (r7 == 0) goto L53
            r7 = 0
            r6.f1338i = r7
            r6.f1333d = r9
            r6.f1334e = r0
            r6.f1335f = r1
            r6.f1336g = r2
            r6.f1340k = r3
            r6.f1341l = r4
            r6.f1342m = r5
            return
        L53:
            java.lang.String r9 = "Unexpected writer close()"
            G.C0089d.R(r9)
            r9 = 0
            throw r9
    }

    public final int f(int[] r2, int r3) {
            r1 = this;
            int r0 = r1.m()
            if (r3 < r0) goto Ld
            java.lang.Object[] r2 = r1.f1350c
            int r2 = r2.length
            int r3 = r1.f1359l
            int r2 = r2 - r3
            goto L1d
        Ld:
            int r2 = G.C0089d.i(r2, r3)
            int r3 = r1.f1359l
            java.lang.Object[] r0 = r1.f1350c
            int r0 = r0.length
            if (r2 >= 0) goto L1d
            int r0 = r0 - r3
            int r0 = r0 + r2
            int r0 = r0 + 1
            r2 = r0
        L1d:
            return r2
    }

    public final int g(int r2) {
            r1 = this;
            int r0 = r1.f1358k
            if (r2 >= r0) goto L5
            goto L8
        L5:
            int r0 = r1.f1359l
            int r2 = r2 + r0
        L8:
            return r2
    }

    public final void i() {
            r13 = this;
            int r0 = r13.f1361n
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            int r3 = r13.f1367t
            int r4 = r13.f1368u
            int r5 = r13.f1369v
            int r6 = r13.p(r5)
            int r7 = r13.f1362o
            int r8 = r3 - r5
            int[] r9 = r13.f1349b
            boolean r9 = G.C0089d.m(r9, r6)
            G.N r10 = r13.f1365r
            if (r0 == 0) goto L79
            j.r r0 = r13.f1366s
            if (r0 == 0) goto L42
            java.lang.Object r3 = r0.e(r5)
            j.x r3 = (j.x) r3
            if (r3 == 0) goto L42
            java.lang.Object[] r4 = r3.f4329a
            int r3 = r3.f4330b
            r11 = r2
        L32:
            if (r11 >= r3) goto L3c
            r12 = r4[r11]
            r13.y(r12)
            int r11 = r11 + 1
            goto L32
        L3c:
            java.lang.Object r0 = r0.g(r5)
            j.x r0 = (j.x) r0
        L42:
            int[] r0 = r13.f1349b
            G.C0089d.s(r0, r6, r8)
            int[] r0 = r13.f1349b
            G.C0089d.t(r0, r6, r7)
            int r0 = r10.a()
            if (r9 == 0) goto L53
            r7 = r1
        L53:
            int r0 = r0 + r7
            r13.f1362o = r0
            int[] r0 = r13.f1349b
            int r0 = r13.x(r0, r5)
            r13.f1369v = r0
            if (r0 >= 0) goto L65
            int r0 = r13.n()
            goto L6a
        L65:
            int r0 = r0 + r1
            int r0 = r13.p(r0)
        L6a:
            if (r0 >= 0) goto L6d
            goto L73
        L6d:
            int[] r1 = r13.f1349b
            int r2 = r13.f(r1, r0)
        L73:
            r13.f1356i = r2
            r13.f1357j = r2
            goto L105
        L79:
            if (r3 != r4) goto L106
            int[] r0 = r13.f1349b
            int r1 = r6 * 5
            int r1 = r1 + 3
            r1 = r0[r1]
            int r0 = G.C0089d.o(r0, r6)
            int[] r3 = r13.f1349b
            G.C0089d.s(r3, r6, r8)
            int[] r3 = r13.f1349b
            G.C0089d.t(r3, r6, r7)
            G.N r3 = r13.f1363p
            int r3 = r3.a()
            int r4 = r13.m()
            int r6 = r13.f1355h
            int r4 = r4 - r6
            G.N r6 = r13.f1364q
            int r6 = r6.a()
            int r4 = r4 - r6
            r13.f1368u = r4
            r13.f1369v = r3
            int[] r4 = r13.f1349b
            int r4 = r13.x(r4, r5)
            int r5 = r10.a()
            r13.f1362o = r5
            if (r4 != r3) goto Lc0
            if (r9 == 0) goto Lba
            goto Lbc
        Lba:
            int r2 = r7 - r0
        Lbc:
            int r5 = r5 + r2
            r13.f1362o = r5
            goto L105
        Lc0:
            int r8 = r8 - r1
            if (r9 == 0) goto Lc5
            r7 = r2
            goto Lc6
        Lc5:
            int r7 = r7 - r0
        Lc6:
            if (r8 != 0) goto Lca
            if (r7 == 0) goto L100
        Lca:
            if (r4 == 0) goto L100
            if (r4 == r3) goto L100
            if (r7 != 0) goto Ld2
            if (r8 == 0) goto L100
        Ld2:
            int r0 = r13.p(r4)
            if (r8 == 0) goto Le4
            int[] r1 = r13.f1349b
            int r5 = r0 * 5
            int r5 = r5 + 3
            r5 = r1[r5]
            int r5 = r5 + r8
            G.C0089d.s(r1, r0, r5)
        Le4:
            if (r7 == 0) goto Lf0
            int[] r1 = r13.f1349b
            int r5 = G.C0089d.o(r1, r0)
            int r5 = r5 + r7
            G.C0089d.t(r1, r0, r5)
        Lf0:
            int[] r1 = r13.f1349b
            boolean r0 = G.C0089d.m(r1, r0)
            if (r0 == 0) goto Lf9
            r7 = r2
        Lf9:
            int[] r0 = r13.f1349b
            int r4 = r13.x(r0, r4)
            goto Lca
        L100:
            int r0 = r13.f1362o
            int r0 = r0 + r7
            r13.f1362o = r0
        L105:
            return
        L106:
            java.lang.String r0 = "Expected to be at the end of a group"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
    }

    public final void j() {
            r3 = this;
            int r0 = r3.f1361n
            if (r0 <= 0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            r2 = 0
            if (r1 == 0) goto L32
            int r0 = r0 + (-1)
            r3.f1361n = r0
            if (r0 != 0) goto L31
            G.N r0 = r3.f1365r
            int r0 = r0.f1387b
            G.N r1 = r3.f1363p
            int r1 = r1.f1387b
            if (r0 != r1) goto L2b
            int r0 = r3.m()
            int r1 = r3.f1355h
            int r0 = r0 - r1
            G.N r1 = r3.f1364q
            int r1 = r1.a()
            int r0 = r0 - r1
            r3.f1368u = r0
            goto L31
        L2b:
            java.lang.String r0 = "startGroup/endGroup mismatch while inserting"
            G.C0089d.u(r0)
            throw r2
        L31:
            return
        L32:
            java.lang.String r0 = "Unbalanced begin/end insert"
            G.C0089d.S(r0)
            throw r2
    }

    public final void k(int r6) {
            r5 = this;
            int r0 = r5.f1361n
            r1 = 0
            r2 = 1
            if (r0 > 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            r3 = 0
            if (r0 == 0) goto L46
            int r0 = r5.f1369v
            if (r0 == r6) goto L45
            if (r6 < r0) goto L17
            int r4 = r5.f1368u
            if (r6 >= r4) goto L17
            r1 = r2
        L17:
            if (r1 == 0) goto L2b
            int r0 = r5.f1367t
            int r1 = r5.f1356i
            int r2 = r5.f1357j
            r5.f1367t = r6
            r5.H()
            r5.f1367t = r0
            r5.f1356i = r1
            r5.f1357j = r2
            goto L45
        L2b:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Started group at "
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = " must be a subgroup of the group at "
            r1.append(r6)
            r1.append(r0)
            java.lang.String r6 = r1.toString()
            G.C0089d.u(r6)
            throw r3
        L45:
            return
        L46:
            java.lang.String r6 = "Cannot call ensureStarted() while inserting"
            G.C0089d.u(r6)
            throw r3
    }

    public final void l(int r3, int r4, int r5) {
            r2 = this;
            int r0 = r2.f1354g
            if (r3 >= r0) goto L5
            goto Ld
        L5:
            int r0 = r2.n()
            int r0 = r0 - r3
            int r0 = r0 + 2
            int r3 = -r0
        Ld:
            if (r5 >= r4) goto L2f
            int[] r0 = r2.f1349b
            int r1 = r2.p(r5)
            int r1 = r1 * 5
            int r1 = r1 + 2
            r0[r1] = r3
            int[] r0 = r2.f1349b
            int r1 = r2.p(r5)
            int r1 = r1 * 5
            int r1 = r1 + 3
            r0 = r0[r1]
            int r0 = r0 + r5
            int r1 = r5 + 1
            r2.l(r5, r0, r1)
            r5 = r0
            goto Ld
        L2f:
            return
    }

    public final int m() {
            r1 = this;
            int[] r0 = r1.f1349b
            int r0 = r0.length
            int r0 = r0 / 5
            return r0
    }

    public final int n() {
            r2 = this;
            int r0 = r2.m()
            int r1 = r2.f1355h
            int r0 = r0 - r1
            return r0
    }

    public final int o() {
            r2 = this;
            java.lang.Object[] r0 = r2.f1350c
            int r0 = r0.length
            int r1 = r2.f1359l
            int r0 = r0 - r1
            return r0
    }

    public final int p(int r2) {
            r1 = this;
            int r0 = r1.f1354g
            if (r2 >= r0) goto L5
            goto L8
        L5:
            int r0 = r1.f1355h
            int r2 = r2 + r0
        L8:
            return r2
    }

    public final int q(int r2) {
            r1 = this;
            int[] r0 = r1.f1349b
            int r2 = r1.p(r2)
            int r2 = G.C0089d.j(r0, r2)
            return r2
    }

    public final void r(int r12) {
            r11 = this;
            if (r12 <= 0) goto L7e
            int r0 = r11.f1367t
            r11.u(r0)
            int r1 = r11.f1354g
            int r2 = r11.f1355h
            int[] r3 = r11.f1349b
            int r4 = r3.length
            int r4 = r4 / 5
            int r5 = r4 - r2
            r6 = 0
            if (r2 >= r12) goto L3c
            int r7 = r4 * 2
            int r8 = r5 + r12
            int r7 = java.lang.Math.max(r7, r8)
            r8 = 32
            int r7 = java.lang.Math.max(r7, r8)
            int r8 = r7 * 5
            int[] r8 = new int[r8]
            int r7 = r7 - r5
            int r2 = r2 + r1
            int r9 = r1 + r7
            int r10 = r1 * 5
            s1.k.s0(r3, r8, r6, r6, r10)
            int r9 = r9 * 5
            int r2 = r2 * 5
            int r4 = r4 * 5
            s1.k.s0(r3, r8, r9, r2, r4)
            r11.f1349b = r8
            r2 = r7
        L3c:
            int r3 = r11.f1368u
            if (r3 < r1) goto L43
            int r3 = r3 + r12
            r11.f1368u = r3
        L43:
            int r3 = r1 + r12
            r11.f1354g = r3
            int r2 = r2 - r12
            r11.f1355h = r2
            if (r5 <= 0) goto L58
            int r0 = r0 + r12
            int[] r2 = r11.f1349b
            int r0 = r11.p(r0)
            int r0 = r11.f(r2, r0)
            goto L59
        L58:
            r0 = r6
        L59:
            int r2 = r11.f1360m
            if (r2 >= r1) goto L5e
            goto L60
        L5e:
            int r6 = r11.f1358k
        L60:
            int r2 = r11.f1359l
            java.lang.Object[] r4 = r11.f1350c
            int r4 = r4.length
            int r0 = h(r0, r6, r2, r4)
            r2 = r1
        L6a:
            if (r2 >= r3) goto L77
            int[] r4 = r11.f1349b
            int r5 = r2 * 5
            int r5 = r5 + 4
            r4[r5] = r0
            int r2 = r2 + 1
            goto L6a
        L77:
            int r0 = r11.f1360m
            if (r0 < r1) goto L7e
            int r0 = r0 + r12
            r11.f1360m = r0
        L7e:
            return
    }

    public final void s(int r10, int r11) {
            r9 = this;
            if (r10 <= 0) goto L46
            int r0 = r9.f1356i
            r9.v(r0, r11)
            int r11 = r9.f1358k
            int r0 = r9.f1359l
            if (r0 >= r10) goto L39
            java.lang.Object[] r1 = r9.f1350c
            int r2 = r1.length
            int r3 = r2 - r0
            int r4 = r2 * 2
            int r5 = r3 + r10
            int r4 = java.lang.Math.max(r4, r5)
            r5 = 32
            int r4 = java.lang.Math.max(r4, r5)
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r6 = 0
            r7 = r6
        L24:
            if (r7 >= r4) goto L2c
            r8 = 0
            r5[r7] = r8
            int r7 = r7 + 1
            goto L24
        L2c:
            int r4 = r4 - r3
            int r0 = r0 + r11
            int r3 = r11 + r4
            s1.k.t0(r1, r5, r6, r6, r11)
            s1.k.t0(r1, r5, r3, r0, r2)
            r9.f1350c = r5
            r0 = r4
        L39:
            int r1 = r9.f1357j
            if (r1 < r11) goto L40
            int r1 = r1 + r10
            r9.f1357j = r1
        L40:
            int r11 = r11 + r10
            r9.f1358k = r11
            int r0 = r0 - r10
            r9.f1359l = r0
        L46:
            return
    }

    public final void t(G.F0 r16, int r17) {
            r15 = this;
            r7 = r15
            r0 = r16
            int r1 = r7.f1361n
            r8 = 0
            r9 = 1
            if (r1 <= 0) goto Lb
            r1 = r9
            goto Lc
        Lb:
            r1 = r8
        Lc:
            G.C0089d.O(r1)
            if (r17 != 0) goto L64
            int r1 = r7.f1367t
            if (r1 != 0) goto L64
            G.F0 r1 = r7.f1348a
            int r1 = r1.f1334e
            if (r1 != 0) goto L64
            int[] r1 = r0.f1333d
            int r2 = r17 * 5
            int r2 = r2 + 3
            r2 = r1[r2]
            int r3 = r0.f1334e
            if (r2 != r3) goto L64
            int[] r2 = r7.f1349b
            java.lang.Object[] r4 = r7.f1350c
            java.util.ArrayList r5 = r7.f1351d
            java.util.HashMap r6 = r7.f1352e
            j.r r9 = r7.f1353f
            java.lang.Object[] r10 = r0.f1335f
            int r11 = r0.f1336g
            java.util.HashMap r12 = r0.f1341l
            j.r r13 = r0.f1342m
            r7.f1349b = r1
            r7.f1350c = r10
            java.util.ArrayList r14 = r0.f1340k
            r7.f1351d = r14
            r7.f1354g = r3
            int r1 = r1.length
            int r1 = r1 / 5
            int r1 = r1 - r3
            r7.f1355h = r1
            r7.f1358k = r11
            int r1 = r10.length
            int r1 = r1 - r11
            r7.f1359l = r1
            r7.f1360m = r3
            r7.f1352e = r12
            r7.f1353f = r13
            r0.f1333d = r2
            r0.f1334e = r8
            r0.f1335f = r4
            r0.f1336g = r8
            r0.f1340k = r5
            r0.f1341l = r6
            r0.f1342m = r9
            return
        L64:
            G.H0 r10 = r16.d()
            r4 = 1
            r5 = 1
            r6 = 0
            r1 = r10
            r2 = r17
            r3 = r15
            G.C0089d.G(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L76
            r10.e(r9)
            return
        L76:
            r0 = move-exception
            r1 = r0
            r10.e(r8)
            throw r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SlotWriter(current = "
            r0.<init>(r1)
            int r1 = r3.f1367t
            r0.append(r1)
            java.lang.String r1 = " end="
            r0.append(r1)
            int r1 = r3.f1368u
            r0.append(r1)
            java.lang.String r1 = " size = "
            r0.append(r1)
            int r1 = r3.n()
            r0.append(r1)
            java.lang.String r1 = " gap="
            r0.append(r1)
            int r1 = r3.f1354g
            r0.append(r1)
            r1 = 45
            r0.append(r1)
            int r1 = r3.f1354g
            int r2 = r3.f1355h
            int r1 = r1 + r2
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final void u(int r9) {
            r8 = this;
            int r0 = r8.f1355h
            int r1 = r8.f1354g
            if (r1 == r9) goto Lad
            java.util.ArrayList r2 = r8.f1351d
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L5b
            int r2 = r8.f1355h
            int r3 = r8.m()
            int r3 = r3 - r2
            if (r1 >= r9) goto L39
            java.util.ArrayList r2 = r8.f1351d
            int r2 = G.C0089d.n(r2, r1, r3)
        L1d:
            java.util.ArrayList r4 = r8.f1351d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList r4 = r8.f1351d
            java.lang.Object r4 = r4.get(r2)
            G.c r4 = (G.C0087c) r4
            int r5 = r4.f1439a
            if (r5 >= 0) goto L5b
            int r5 = r5 + r3
            if (r5 >= r9) goto L5b
            r4.f1439a = r5
            int r2 = r2 + 1
            goto L1d
        L39:
            java.util.ArrayList r2 = r8.f1351d
            int r2 = G.C0089d.n(r2, r9, r3)
        L3f:
            java.util.ArrayList r4 = r8.f1351d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList r4 = r8.f1351d
            java.lang.Object r4 = r4.get(r2)
            G.c r4 = (G.C0087c) r4
            int r5 = r4.f1439a
            if (r5 < 0) goto L5b
            int r5 = r3 - r5
            int r5 = -r5
            r4.f1439a = r5
            int r2 = r2 + 1
            goto L3f
        L5b:
            if (r0 <= 0) goto L72
            int[] r2 = r8.f1349b
            int r3 = r9 * 5
            int r4 = r0 * 5
            int r5 = r1 * 5
            if (r9 >= r1) goto L6c
            int r4 = r4 + r3
            s1.k.s0(r2, r2, r4, r3, r5)
            goto L72
        L6c:
            int r6 = r5 + r4
            int r3 = r3 + r4
            s1.k.s0(r2, r2, r5, r6, r3)
        L72:
            if (r9 >= r1) goto L76
            int r1 = r9 + r0
        L76:
            int r2 = r8.m()
            if (r1 >= r2) goto L7e
            r3 = 1
            goto L7f
        L7e:
            r3 = 0
        L7f:
            G.C0089d.O(r3)
        L82:
            if (r1 >= r2) goto Lad
            int[] r3 = r8.f1349b
            int r4 = r1 * 5
            int r4 = r4 + 2
            r3 = r3[r4]
            r5 = -2
            if (r3 <= r5) goto L91
            r6 = r3
            goto L97
        L91:
            int r6 = r8.n()
            int r6 = r6 + r3
            int r6 = r6 - r5
        L97:
            if (r6 >= r9) goto L9a
            goto La1
        L9a:
            int r7 = r8.n()
            int r7 = r7 - r6
            int r7 = r7 - r5
            int r6 = -r7
        La1:
            if (r6 == r3) goto La7
            int[] r3 = r8.f1349b
            r3[r4] = r6
        La7:
            int r1 = r1 + 1
            if (r1 != r9) goto L82
            int r1 = r1 + r0
            goto L82
        Lad:
            r8.f1354g = r9
            return
    }

    public final void v(int r9, int r10) {
            r8 = this;
            int r0 = r8.f1359l
            int r1 = r8.f1358k
            int r2 = r8.f1360m
            if (r1 == r9) goto L19
            java.lang.Object[] r3 = r8.f1350c
            if (r9 >= r1) goto L12
            int r4 = r9 + r0
            s1.k.t0(r3, r3, r4, r9, r1)
            goto L19
        L12:
            int r4 = r1 + r0
            int r5 = r9 + r0
            s1.k.t0(r3, r3, r1, r4, r5)
        L19:
            int r10 = r10 + 1
            int r1 = r8.n()
            int r10 = java.lang.Math.min(r10, r1)
            if (r2 == r10) goto L82
            java.lang.Object[] r1 = r8.f1350c
            int r1 = r1.length
            int r1 = r1 - r0
            r0 = 0
            if (r10 >= r2) goto L57
            int r3 = r8.p(r10)
            int r2 = r8.p(r2)
            int r4 = r8.f1354g
        L36:
            if (r3 >= r2) goto L80
            int[] r5 = r8.f1349b
            int r6 = r3 * 5
            int r6 = r6 + 4
            r7 = r5[r6]
            if (r7 < 0) goto L51
            int r7 = r1 - r7
            int r7 = r7 + 1
            int r7 = -r7
            r5[r6] = r7
            int r3 = r3 + 1
            if (r3 != r4) goto L36
            int r5 = r8.f1355h
            int r3 = r3 + r5
            goto L36
        L51:
            java.lang.String r9 = "Unexpected anchor value, expected a positive anchor"
            G.C0089d.u(r9)
            throw r0
        L57:
            int r2 = r8.p(r2)
            int r3 = r8.p(r10)
        L5f:
            if (r2 >= r3) goto L80
            int[] r4 = r8.f1349b
            int r5 = r2 * 5
            int r5 = r5 + 4
            r6 = r4[r5]
            if (r6 >= 0) goto L7a
            int r6 = r6 + r1
            int r6 = r6 + 1
            r4[r5] = r6
            int r2 = r2 + 1
            int r4 = r8.f1354g
            if (r2 != r4) goto L5f
            int r4 = r8.f1355h
            int r2 = r2 + r4
            goto L5f
        L7a:
            java.lang.String r9 = "Unexpected anchor value, expected a negative anchor"
            G.C0089d.u(r9)
            throw r0
        L80:
            r8.f1360m = r10
        L82:
            r8.f1358k = r9
            return
    }

    public final java.lang.Object w(int r3) {
            r2 = this;
            int r3 = r2.p(r3)
            int[] r0 = r2.f1349b
            boolean r0 = G.C0089d.m(r0, r3)
            if (r0 == 0) goto L1b
            java.lang.Object[] r0 = r2.f1350c
            int[] r1 = r2.f1349b
            int r3 = r2.f(r1, r3)
            int r3 = r2.g(r3)
            r3 = r0[r3]
            goto L1c
        L1b:
            r3 = 0
        L1c:
            return r3
    }

    public final int x(int[] r2, int r3) {
            r1 = this;
            int r3 = r1.p(r3)
            int r2 = G.C0089d.p(r2, r3)
            r3 = -2
            if (r2 <= r3) goto Lc
            goto L13
        Lc:
            int r0 = r1.n()
            int r0 = r0 + r2
            int r2 = r0 + 2
        L13:
            return r2
    }

    public final java.lang.Object y(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f1361n
            r1 = 1
            if (r0 <= 0) goto La
            int r0 = r4.f1369v
            r4.s(r1, r0)
        La:
            java.lang.Object[] r0 = r4.f1350c
            int r2 = r4.f1356i
            int r3 = r2 + 1
            r4.f1356i = r3
            int r2 = r4.g(r2)
            r0 = r0[r2]
            int r2 = r4.f1356i
            int r3 = r4.f1357j
            if (r2 > r3) goto L28
            java.lang.Object[] r3 = r4.f1350c
            int r2 = r2 - r1
            int r1 = r4.g(r2)
            r3[r1] = r5
            return r0
        L28:
            java.lang.String r5 = "Writing to an invalid slot"
            G.C0089d.u(r5)
            r5 = 0
            throw r5
    }

    public final void z() {
            r8 = this;
            A.Z r0 = r8.f1371x
            if (r0 == 0) goto L62
        L4:
            java.lang.Object r1 = r0.f81e
            java.util.List r1 = (java.util.List) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L62
            int r1 = r0.B()
            int r2 = r8.p(r1)
            int r3 = r1 + 1
            int r4 = r8.q(r1)
            int r4 = r4 + r1
        L1d:
            r5 = 1
            if (r3 >= r4) goto L38
            int[] r6 = r8.f1349b
            int r7 = r8.p(r3)
            int r7 = r7 * 5
            int r7 = r7 + r5
            r6 = r6[r7]
            r7 = 201326592(0xc000000, float:9.8607613E-32)
            r6 = r6 & r7
            if (r6 == 0) goto L32
            r3 = r5
            goto L39
        L32:
            int r5 = r8.q(r3)
            int r3 = r3 + r5
            goto L1d
        L38:
            r3 = 0
        L39:
            int[] r4 = r8.f1349b
            boolean r4 = G.C0089d.h(r4, r2)
            if (r4 == r3) goto L4
            int[] r4 = r8.f1349b
            int r2 = r2 * 5
            int r2 = r2 + r5
            if (r3 == 0) goto L50
            r3 = r4[r2]
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            r3 = r3 | r5
            r4[r2] = r3
            goto L58
        L50:
            r3 = r4[r2]
            r5 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
            r3 = r3 & r5
            r4[r2] = r3
        L58:
            int r1 = r8.x(r4, r1)
            if (r1 < 0) goto L4
            r0.m(r1)
            goto L4
        L62:
            return
    }
}
