package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m {

    /* renamed from: g  reason: collision with root package name */
    public static final F0.m f1261g = null;

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1262a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1263b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1264c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1265d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1266e;

    /* renamed from: f  reason: collision with root package name */
    public final G0.b f1267f;

    static {
            F0.m r7 = new F0.m
            G0.b r6 = G0.b.f1652f
            r4 = 1
            r5 = 1
            r1 = 0
            r2 = 0
            r3 = 1
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            F0.m.f1261g = r7
            return
    }

    public m(boolean r1, int r2, boolean r3, int r4, int r5, G0.b r6) {
            r0 = this;
            r0.<init>()
            r0.f1262a = r1
            r0.f1263b = r2
            r0.f1264c = r3
            r0.f1265d = r4
            r0.f1266e = r5
            r0.f1267f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof F0.m
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            F0.m r5 = (F0.m) r5
            boolean r1 = r5.f1262a
            boolean r3 = r4.f1262a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f1263b
            int r3 = r5.f1263b
            boolean r1 = F0.o.a(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            boolean r1 = r4.f1264c
            boolean r3 = r5.f1264c
            if (r1 == r3) goto L25
            return r2
        L25:
            int r1 = r4.f1265d
            int r3 = r5.f1265d
            boolean r1 = F0.p.a(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            int r1 = r4.f1266e
            int r3 = r5.f1266e
            boolean r1 = F0.l.a(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            r1 = 0
            boolean r1 = D1.i.a(r1, r1)
            if (r1 != 0) goto L43
            return r2
        L43:
            G0.b r1 = r4.f1267f
            G0.b r5 = r5.f1267f
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f1262a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f1263b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            boolean r2 = r3.f1264c
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            int r2 = r3.f1265d
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r1 = r3.f1266e
            r2 = 961(0x3c1, float:1.347E-42)
            int r0 = m.AbstractC0457g.a(r1, r0, r2)
            G0.b r1 = r3.f1267f
            java.util.List r1 = r1.f1653d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ImeOptions(singleLine="
            r0.<init>(r1)
            boolean r1 = r2.f1262a
            r0.append(r1)
            java.lang.String r1 = ", capitalization="
            r0.append(r1)
            int r1 = r2.f1263b
            java.lang.String r1 = F0.o.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", autoCorrect="
            r0.append(r1)
            boolean r1 = r2.f1264c
            r0.append(r1)
            java.lang.String r1 = ", keyboardType="
            r0.append(r1)
            int r1 = r2.f1265d
            java.lang.String r1 = F0.p.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", imeAction="
            r0.append(r1)
            int r1 = r2.f1266e
            java.lang.String r1 = F0.l.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", platformImeOptions=null, hintLocales="
            r0.append(r1)
            G0.b r1 = r2.f1267f
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
