package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m {

    /* renamed from: c  reason: collision with root package name */
    public static final K0.m f1839c = null;

    /* renamed from: a  reason: collision with root package name */
    public final long f1840a;

    /* renamed from: b  reason: collision with root package name */
    public final long f1841b;

    static {
            K0.m r0 = new K0.m
            r1 = 0
            long r2 = F1.a.O(r1)
            long r4 = F1.a.O(r1)
            r0.<init>(r2, r4)
            K0.m.f1839c = r0
            return
    }

    public m(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.f1840a = r1
            r0.f1841b = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof K0.m
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K0.m r8 = (K0.m) r8
            long r3 = r8.f1840a
            long r5 = r7.f1840a
            boolean r1 = L0.m.a(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f1841b
            long r5 = r8.f1841b
            boolean r8 = L0.m.a(r3, r5)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            L0.n[] r0 = L0.m.f1921b
            long r0 = r3.f1840a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.f1841b
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextIndent(firstLine="
            r0.<init>(r1)
            long r1 = r3.f1840a
            java.lang.String r1 = L0.m.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", restLine="
            r0.append(r1)
            long r1 = r3.f1841b
            java.lang.String r1 = L0.m.d(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
