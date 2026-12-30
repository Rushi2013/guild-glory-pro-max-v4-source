package E0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l implements java.lang.Comparable {

    /* renamed from: e  reason: collision with root package name */
    public static final E0.l f989e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final E0.l f990f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final E0.l f991g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final E0.l f992h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final E0.l f993i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final E0.l f994j = null;

    /* renamed from: k  reason: collision with root package name */
    public static final E0.l f995k = null;

    /* renamed from: d  reason: collision with root package name */
    public final int f996d;

    static {
            E0.l r0 = new E0.l
            r1 = 100
            r0.<init>(r1)
            E0.l r1 = new E0.l
            r2 = 200(0xc8, float:2.8E-43)
            r1.<init>(r2)
            E0.l r2 = new E0.l
            r3 = 300(0x12c, float:4.2E-43)
            r2.<init>(r3)
            E0.l r3 = new E0.l
            r4 = 400(0x190, float:5.6E-43)
            r3.<init>(r4)
            E0.l r4 = new E0.l
            r5 = 500(0x1f4, float:7.0E-43)
            r4.<init>(r5)
            E0.l r5 = new E0.l
            r6 = 600(0x258, float:8.41E-43)
            r5.<init>(r6)
            E0.l.f989e = r5
            E0.l r6 = new E0.l
            r7 = 700(0x2bc, float:9.81E-43)
            r6.<init>(r7)
            E0.l r7 = new E0.l
            r8 = 800(0x320, float:1.121E-42)
            r7.<init>(r8)
            E0.l r8 = new E0.l
            r9 = 900(0x384, float:1.261E-42)
            r8.<init>(r9)
            E0.l.f990f = r3
            E0.l.f991g = r4
            E0.l.f992h = r5
            E0.l.f993i = r6
            E0.l.f994j = r7
            E0.l.f995k = r8
            E0.l[] r0 = new E0.l[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
            s1.m.H(r0)
            return
    }

    public l(int r2) {
            r1 = this;
            r1.<init>()
            r1.f996d = r2
            r0 = 1
            if (r0 > r2) goto Ld
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r2 >= r0) goto Ld
            return
        Ld:
            java.lang.String r0 = "Font weight can be in range [1, 1000]. Current value: "
            java.lang.String r2 = A.AbstractC0016m.d(r0, r2)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }

    @Override // java.lang.Comparable
    public final int compareTo(java.lang.Object r2) {
            r1 = this;
            E0.l r2 = (E0.l) r2
            int r0 = r1.f996d
            int r2 = r2.f996d
            int r2 = D1.i.f(r0, r2)
            return r2
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof E0.l
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E0.l r4 = (E0.l) r4
            int r4 = r4.f996d
            int r1 = r3.f996d
            if (r1 == r4) goto L13
            return r2
        L13:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            int r0 = r1.f996d
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FontWeight(weight="
            r0.<init>(r1)
            int r1 = r3.f996d
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
