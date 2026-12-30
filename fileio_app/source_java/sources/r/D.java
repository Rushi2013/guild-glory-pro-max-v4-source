package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D {

    /* renamed from: a  reason: collision with root package name */
    public final int f6430a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6431b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6432c;

    /* renamed from: d  reason: collision with root package name */
    public final int f6433d;

    public D(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f6430a = r1
            r0.f6431b = r2
            r0.f6432c = r3
            r0.f6433d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof r.D
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.D r5 = (r.D) r5
            int r1 = r5.f6430a
            int r3 = r4.f6430a
            if (r3 != r1) goto L25
            int r1 = r4.f6431b
            int r3 = r5.f6431b
            if (r1 != r3) goto L25
            int r1 = r4.f6432c
            int r3 = r5.f6432c
            if (r1 != r3) goto L25
            int r1 = r4.f6433d
            int r5 = r5.f6433d
            if (r1 != r5) goto L25
            goto L26
        L25:
            r0 = r2
        L26:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f6430a
            int r0 = r0 * 31
            int r1 = r2.f6431b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f6432c
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f6433d
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InsetsValues(left="
            r0.<init>(r1)
            int r1 = r3.f6430a
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            int r1 = r3.f6431b
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            int r1 = r3.f6432c
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            int r1 = r3.f6433d
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
