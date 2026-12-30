package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E0 {

    /* renamed from: a  reason: collision with root package name */
    public final G.F0 f1316a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f1317b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1318c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object[] f1319d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1320e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1321f;

    /* renamed from: g  reason: collision with root package name */
    public int f1322g;

    /* renamed from: h  reason: collision with root package name */
    public int f1323h;

    /* renamed from: i  reason: collision with root package name */
    public int f1324i;

    /* renamed from: j  reason: collision with root package name */
    public final G.N f1325j;

    /* renamed from: k  reason: collision with root package name */
    public int f1326k;

    /* renamed from: l  reason: collision with root package name */
    public int f1327l;

    /* renamed from: m  reason: collision with root package name */
    public int f1328m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f1329n;

    public E0(G.F0 r3) {
            r2 = this;
            r2.<init>()
            r2.f1316a = r3
            int[] r0 = r3.f1333d
            r2.f1317b = r0
            int r0 = r3.f1334e
            r2.f1318c = r0
            java.lang.Object[] r1 = r3.f1335f
            r2.f1319d = r1
            int r3 = r3.f1336g
            r2.f1320e = r3
            r2.f1323h = r0
            r3 = -1
            r2.f1324i = r3
            G.N r3 = new G.N
            r3.<init>()
            r2.f1325j = r3
            return
    }

    public final G.C0087c a(int r4) {
            r3 = this;
            G.F0 r0 = r3.f1316a
            java.util.ArrayList r0 = r0.f1340k
            int r1 = r3.f1318c
            int r1 = G.C0089d.P(r0, r4, r1)
            if (r1 >= 0) goto L18
            G.c r2 = new G.c
            r2.<init>(r4)
            int r1 = r1 + 1
            int r4 = -r1
            r0.add(r4, r2)
            goto L1f
        L18:
            java.lang.Object r4 = r0.get(r1)
            r2 = r4
            G.c r2 = (G.C0087c) r2
        L1f:
            return r2
    }

    public final java.lang.Object b(int[] r2, int r3) {
            r1 = this;
            boolean r0 = G.C0089d.k(r2, r3)
            if (r0 == 0) goto L21
            int r3 = r3 * 5
            int r0 = r2.length
            if (r3 < r0) goto Ld
            int r2 = r2.length
            goto L1c
        Ld:
            int r0 = r3 + 4
            r0 = r2[r0]
            int r3 = r3 + 1
            r2 = r2[r3]
            int r2 = r2 >> 29
            int r2 = G.C0089d.w(r2)
            int r2 = r2 + r0
        L1c:
            java.lang.Object[] r3 = r1.f1319d
            r2 = r3[r2]
            goto L23
        L21:
            G.W r2 = G.C0105l.f1474a
        L23:
            return r2
    }

    public final void c() {
            r2 = this;
            r0 = 1
            r2.f1321f = r0
            G.F0 r0 = r2.f1316a
            r0.getClass()
            G.F0 r1 = r2.f1316a
            if (r1 != r0) goto L15
            int r1 = r0.f1337h
            if (r1 <= 0) goto L15
            int r1 = r1 + (-1)
            r0.f1337h = r1
            return
        L15:
            java.lang.String r0 = "Unexpected reader close()"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
    }

    public final void d() {
            r6 = this;
            int r0 = r6.f1326k
            if (r0 != 0) goto L4c
            int r0 = r6.f1322g
            int r1 = r6.f1323h
            r2 = 0
            r3 = 1
            if (r0 != r1) goto Le
            r0 = r3
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 == 0) goto L45
            int r0 = r6.f1324i
            int[] r1 = r6.f1317b
            int r0 = G.C0089d.p(r1, r0)
            r6.f1324i = r0
            int r4 = r6.f1318c
            if (r0 >= 0) goto L21
            r5 = r4
            goto L26
        L21:
            int r5 = G.C0089d.j(r1, r0)
            int r5 = r5 + r0
        L26:
            r6.f1323h = r5
            G.N r5 = r6.f1325j
            int r5 = r5.a()
            if (r5 >= 0) goto L35
            r6.f1327l = r2
            r6.f1328m = r2
            goto L4c
        L35:
            r6.f1327l = r5
            int r4 = r4 - r3
            if (r0 < r4) goto L3d
            int r0 = r6.f1320e
            goto L42
        L3d:
            int r0 = r0 + r3
            int r0 = G.C0089d.i(r1, r0)
        L42:
            r6.f1328m = r0
            goto L4c
        L45:
            java.lang.String r0 = "endGroup() not called at the end of a group"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
        L4c:
            return
    }

    public final java.lang.Object e() {
            r2 = this;
            int r0 = r2.f1322g
            int r1 = r2.f1323h
            if (r0 >= r1) goto Ld
            int[] r1 = r2.f1317b
            java.lang.Object r0 = r2.b(r1, r0)
            goto L12
        Ld:
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L12:
            return r0
    }

    public final int f() {
            r2 = this;
            int r0 = r2.f1322g
            int r1 = r2.f1323h
            if (r0 >= r1) goto Ld
            int r0 = r0 * 5
            int[] r1 = r2.f1317b
            r0 = r1[r0]
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    public final java.lang.Object g(int r4, int r5) {
            r3 = this;
            int[] r0 = r3.f1317b
            int r1 = G.C0089d.r(r0, r4)
            int r4 = r4 + 1
            int r2 = r3.f1318c
            if (r4 >= r2) goto L13
            int r4 = r4 * 5
            int r4 = r4 + 4
            r4 = r0[r4]
            goto L15
        L13:
            int r4 = r3.f1320e
        L15:
            int r1 = r1 + r5
            if (r1 >= r4) goto L1d
            java.lang.Object[] r4 = r3.f1319d
            r4 = r4[r1]
            goto L1f
        L1d:
            G.W r4 = G.C0105l.f1474a
        L1f:
            return r4
    }

    public final java.lang.Object h() {
            r2 = this;
            int r0 = r2.f1326k
            if (r0 > 0) goto L17
            int r0 = r2.f1327l
            int r1 = r2.f1328m
            if (r0 < r1) goto Lb
            goto L17
        Lb:
            r1 = 1
            r2.f1329n = r1
            int r1 = r0 + 1
            r2.f1327l = r1
            java.lang.Object[] r1 = r2.f1319d
            r0 = r1[r0]
            return r0
        L17:
            r0 = 0
            r2.f1329n = r0
            G.W r0 = G.C0105l.f1474a
            return r0
    }

    public final java.lang.Object i(int r3) {
            r2 = this;
            int[] r0 = r2.f1317b
            boolean r1 = G.C0089d.m(r0, r3)
            if (r1 == 0) goto L1c
            boolean r1 = G.C0089d.m(r0, r3)
            if (r1 == 0) goto L19
            int r3 = r3 * 5
            int r3 = r3 + 4
            r3 = r0[r3]
            java.lang.Object[] r0 = r2.f1319d
            r3 = r0[r3]
            goto L1d
        L19:
            G.W r3 = G.C0105l.f1474a
            goto L1d
        L1c:
            r3 = 0
        L1d:
            return r3
    }

    public final java.lang.Object j(int[] r3, int r4) {
            r2 = this;
            boolean r0 = G.C0089d.l(r3, r4)
            if (r0 == 0) goto L1c
            java.lang.Object[] r0 = r2.f1319d
            int r4 = r4 * 5
            int r1 = r4 + 4
            r1 = r3[r1]
            int r4 = r4 + 1
            r3 = r3[r4]
            int r3 = r3 >> 30
            int r3 = G.C0089d.w(r3)
            int r3 = r3 + r1
            r3 = r0[r3]
            goto L1d
        L1c:
            r3 = 0
        L1d:
            return r3
    }

    public final void k(int r4) {
            r3 = this;
            int r0 = r3.f1326k
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 == 0) goto L2b
            r3.f1322g = r4
            int[] r0 = r3.f1317b
            int r2 = r3.f1318c
            if (r4 >= r2) goto L17
            int r4 = G.C0089d.p(r0, r4)
            goto L18
        L17:
            r4 = -1
        L18:
            r3.f1324i = r4
            if (r4 >= 0) goto L1f
            r3.f1323h = r2
            goto L26
        L1f:
            int r0 = G.C0089d.j(r0, r4)
            int r0 = r0 + r4
            r3.f1323h = r0
        L26:
            r3.f1327l = r1
            r3.f1328m = r1
            return
        L2b:
            java.lang.String r4 = "Cannot reposition while in an empty region"
            G.C0089d.u(r4)
            r4 = 0
            throw r4
    }

    public final int l() {
            r3 = this;
            int r0 = r3.f1326k
            r1 = 1
            if (r0 != 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = 0
        L8:
            if (r0 == 0) goto L25
            int r0 = r3.f1322g
            int[] r2 = r3.f1317b
            boolean r0 = G.C0089d.m(r2, r0)
            if (r0 == 0) goto L15
            goto L1b
        L15:
            int r0 = r3.f1322g
            int r1 = G.C0089d.o(r2, r0)
        L1b:
            int r0 = r3.f1322g
            int r2 = G.C0089d.j(r2, r0)
            int r2 = r2 + r0
            r3.f1322g = r2
            return r1
        L25:
            java.lang.String r0 = "Cannot skip while in an empty region"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
    }

    public final void m() {
            r2 = this;
            int r0 = r2.f1326k
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 == 0) goto L13
            int r0 = r2.f1323h
            r2.f1322g = r0
            r2.f1327l = r1
            r2.f1328m = r1
            return
        L13:
            java.lang.String r0 = "Cannot skip the enclosing group while in an empty region"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
    }

    public final void n() {
            r6 = this;
            int r0 = r6.f1326k
            if (r0 > 0) goto L51
            int r0 = r6.f1324i
            int r1 = r6.f1322g
            int[] r2 = r6.f1317b
            int r3 = G.C0089d.p(r2, r1)
            r4 = 1
            if (r3 != r0) goto L13
            r0 = r4
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 == 0) goto L4a
            int r0 = r6.f1327l
            int r3 = r6.f1328m
            G.N r5 = r6.f1325j
            if (r0 != 0) goto L25
            if (r3 != 0) goto L25
            r0 = -1
            r5.b(r0)
            goto L28
        L25:
            r5.b(r0)
        L28:
            r6.f1324i = r1
            int r0 = G.C0089d.j(r2, r1)
            int r0 = r0 + r1
            r6.f1323h = r0
            int r0 = r1 + 1
            r6.f1322g = r0
            int r3 = G.C0089d.r(r2, r1)
            r6.f1327l = r3
            int r3 = r6.f1318c
            int r3 = r3 - r4
            if (r1 < r3) goto L43
            int r0 = r6.f1320e
            goto L47
        L43:
            int r0 = G.C0089d.i(r2, r0)
        L47:
            r6.f1328m = r0
            goto L51
        L4a:
            java.lang.String r0 = "Invalid slot table detected"
            G.C0089d.R(r0)
            r0 = 0
            throw r0
        L51:
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SlotReader(current="
            r0.<init>(r1)
            int r1 = r3.f1322g
            r0.append(r1)
            java.lang.String r1 = ", key="
            r0.append(r1)
            int r1 = r3.f()
            r0.append(r1)
            java.lang.String r1 = ", parent="
            r0.append(r1)
            int r1 = r3.f1324i
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r1 = r3.f1323h
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
