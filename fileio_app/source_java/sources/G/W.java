package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class W implements v1.h, G.M0 {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ G.W f1425e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final G.W f1426f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final G.W f1427g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final G.W f1428h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final G.W f1429i = null;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1430d;

    static {
            G.W r0 = new G.W
            r1 = 0
            r0.<init>(r1)
            G.W.f1425e = r0
            G.W r0 = new G.W
            r1 = 1
            r0.<init>(r1)
            G.W.f1426f = r0
            G.W r0 = new G.W
            r1 = 2
            r0.<init>(r1)
            G.W.f1427g = r0
            G.W r0 = new G.W
            r1 = 3
            r0.<init>(r1)
            G.W.f1428h = r0
            G.W r0 = new G.W
            r1 = 4
            r0.<init>(r1)
            G.W.f1429i = r0
            return
    }

    public /* synthetic */ W(int r1) {
            r0 = this;
            r0.f1430d = r1
            r0.<init>()
            return
    }

    public static final void b(G.W r9) {
            P1.G r0 = G.z0.f1628v
        L2:
            P1.G r0 = G.z0.f1628v
            java.lang.Object r1 = r0.getValue()
            J.b r1 = (J.b) r1
            r2 = r1
            M.b r2 = (M.b) r2
            L.c r3 = r2.f1947f
            java.lang.Object r4 = r3.get(r9)
            M.a r4 = (M.a) r4
            if (r4 != 0) goto L19
            goto L7e
        L19:
            r5 = 0
            if (r9 == 0) goto L21
            int r6 = r9.hashCode()
            goto L22
        L21:
            r6 = r5
        L22:
            L.n r7 = r3.f1871d
            L.n r6 = r7.v(r6, r9, r5)
            r8 = 1
            if (r7 != r6) goto L2c
            goto L3a
        L2c:
            if (r6 != 0) goto L31
            L.c r3 = L.c.f1870f
            goto L3a
        L31:
            L.c r7 = new L.c
            int r3 = r3.f1872e
            int r3 = r3 - r8
            r7.<init>(r6, r3)
            r3 = r7
        L3a:
            N.b r6 = N.b.f2050a
            java.lang.Object r7 = r4.f1942a
            if (r7 == r6) goto L41
            r5 = r8
        L41:
            java.lang.Object r4 = r4.f1943b
            if (r5 == 0) goto L59
            java.lang.Object r5 = r3.get(r7)
            D1.i.b(r5)
            M.a r5 = (M.a) r5
            M.a r8 = new M.a
            java.lang.Object r5 = r5.f1942a
            r8.<init>(r5, r4)
            L.c r3 = r3.a(r7, r8)
        L59:
            if (r4 == r6) goto L6f
            java.lang.Object r5 = r3.get(r4)
            D1.i.b(r5)
            M.a r5 = (M.a) r5
            M.a r8 = new M.a
            java.lang.Object r5 = r5.f1943b
            r8.<init>(r7, r5)
            L.c r3 = r3.a(r4, r8)
        L6f:
            if (r7 == r6) goto L74
            java.lang.Object r5 = r2.f1945d
            goto L75
        L74:
            r5 = r4
        L75:
            if (r4 == r6) goto L79
            java.lang.Object r7 = r2.f1946e
        L79:
            M.b r2 = new M.b
            r2.<init>(r5, r7, r3)
        L7e:
            if (r1 == r2) goto L8b
            R1.u r3 = Q1.c.f2721b
            if (r1 != 0) goto L85
            r1 = r3
        L85:
            boolean r0 = r0.g(r1, r2)
            if (r0 == 0) goto L2
        L8b:
            return
    }

    @Override // G.M0
    public boolean a(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f1430d
            switch(r0) {
                case 1: goto L10;
                case 2: goto La;
                default: goto L5;
            }
        L5:
            boolean r2 = D1.i.a(r2, r3)
            return r2
        La:
            if (r2 != r3) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
        L10:
            r2 = 0
            return r2
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f1430d
            switch(r0) {
                case 1: goto L13;
                case 2: goto L10;
                case 3: goto L5;
                case 4: goto Ld;
                case 5: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.String r0 = "Empty"
            return r0
        Ld:
            java.lang.String r0 = "StructuralEqualityPolicy"
            return r0
        L10:
            java.lang.String r0 = "ReferentialEqualityPolicy"
            return r0
        L13:
            java.lang.String r0 = "NeverEqualPolicy"
            return r0
    }
}
