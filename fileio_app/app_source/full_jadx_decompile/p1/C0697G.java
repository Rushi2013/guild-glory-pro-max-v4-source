package p1;
/* renamed from: p1.G  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0697G {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f5926a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.String f5927b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.String f5928c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f5929d;

    public C0697G(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "uid"
            D1.i.e(r2, r0)
            java.lang.String r0 = "name"
            D1.i.e(r4, r0)
            java.lang.String r0 = "region"
            D1.i.e(r5, r0)
            r1.<init>()
            r1.f5926a = r2
            r1.f5927b = r3
            r1.f5928c = r4
            r1.f5929d = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p1.C0697G
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.G r5 = (p1.C0697G) r5
            java.lang.String r1 = r5.f5926a
            java.lang.String r3 = r4.f5926a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f5927b
            java.lang.String r3 = r5.f5927b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f5928c
            java.lang.String r3 = r5.f5928c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f5929d
            java.lang.String r5 = r5.f5929d
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f5926a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.f5927b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r0 = r2.f5928c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r2.f5929d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "V9Account(uid="
            r0.<init>(r1)
            java.lang.String r1 = r2.f5926a
            r0.append(r1)
            java.lang.String r1 = ", pass="
            r0.append(r1)
            java.lang.String r1 = r2.f5927b
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = r2.f5928c
            r0.append(r1)
            java.lang.String r1 = ", region="
            r0.append(r1)
            java.lang.String r1 = r2.f5929d
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
