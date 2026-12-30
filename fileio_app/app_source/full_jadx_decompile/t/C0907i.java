package t;
/* renamed from: t.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0907i {

    /* renamed from: a  reason: collision with root package name */
    public final int f7245a;

    /* renamed from: b  reason: collision with root package name */
    public final int f7246b;

    public C0907i(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f7245a = r1
            r0.f7246b = r2
            if (r1 < 0) goto L14
            if (r2 < r1) goto Lc
            return
        Lc:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "end index greater than start"
            r1.<init>(r2)
            throw r1
        L14:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "negative start index"
            r1.<init>(r2)
            throw r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof t.C0907i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            t.i r5 = (t.C0907i) r5
            int r1 = r5.f7245a
            int r3 = r4.f7245a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f7246b
            int r5 = r5.f7246b
            if (r1 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f7245a
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.f7246b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Interval(start="
            r0.<init>(r1)
            int r1 = r3.f7245a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r1 = r3.f7246b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
