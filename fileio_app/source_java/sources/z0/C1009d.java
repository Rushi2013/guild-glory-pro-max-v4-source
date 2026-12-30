package z0;
/* renamed from: z0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1009d {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f8128a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8129b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8130c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f8131d;

    public C1009d(int r2, int r3, java.lang.Object r4) {
            r1 = this;
            java.lang.String r0 = ""
            r1.<init>(r4, r2, r3, r0)
            return
    }

    public C1009d(java.lang.Object r1, int r2, int r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f8128a = r1
            r0.f8129b = r2
            r0.f8130c = r3
            r0.f8131d = r4
            if (r2 > r3) goto Le
            return
        Le:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Reversed range is not supported"
            r1.<init>(r2)
            throw r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z0.C1009d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.d r5 = (z0.C1009d) r5
            java.lang.Object r1 = r5.f8128a
            java.lang.Object r3 = r4.f8128a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f8129b
            int r3 = r5.f8129b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.f8130c
            int r3 = r5.f8130c
            if (r1 == r3) goto L25
            return r2
        L25:
            java.lang.String r1 = r4.f8131d
            java.lang.String r5 = r5.f8131d
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L30
            return r2
        L30:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.Object r0 = r3.f8128a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f8129b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f8130c
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            java.lang.String r1 = r3.f8131d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Range(item="
            r0.<init>(r1)
            java.lang.Object r1 = r2.f8128a
            r0.append(r1)
            java.lang.String r1 = ", start="
            r0.append(r1)
            int r1 = r2.f8129b
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r1 = r2.f8130c
            r0.append(r1)
            java.lang.String r1 = ", tag="
            r0.append(r1)
            java.lang.String r1 = r2.f8131d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
