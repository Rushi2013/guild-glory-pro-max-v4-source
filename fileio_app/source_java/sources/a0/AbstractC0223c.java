package a0;
/* renamed from: a0.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0223c {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f3329a;

    /* renamed from: b  reason: collision with root package name */
    public final long f3330b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3331c;

    public AbstractC0223c(java.lang.String r1, long r2, int r4) {
            r0 = this;
            r0.<init>()
            r0.f3329a = r1
            r0.f3330b = r2
            r0.f3331c = r4
            int r1 = r1.length()
            if (r1 == 0) goto L1f
            r1 = -1
            if (r4 < r1) goto L17
            r1 = 63
            if (r4 > r1) goto L17
            return
        L17:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The id must be between -1 and 63"
            r1.<init>(r2)
            throw r1
        L1f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "The name of a color space cannot be null and must contain at least 1 character"
            r1.<init>(r2)
            throw r1
    }

    public abstract float a(int r1);

    public abstract float b(int r1);

    public boolean c() {
            r1 = this;
            r0 = 0
            return r0
    }

    public abstract long d(float r1, float r2, float r3);

    public abstract float e(float r1, float r2, float r3);

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            r5 = 1
            return r5
        L4:
            r0 = 0
            if (r5 == 0) goto L2e
            java.lang.Class r1 = r4.getClass()
            java.lang.Class r2 = r5.getClass()
            if (r1 == r2) goto L12
            goto L2e
        L12:
            a0.c r5 = (a0.AbstractC0223c) r5
            int r1 = r4.f3331c
            int r2 = r5.f3331c
            if (r1 == r2) goto L1b
            return r0
        L1b:
            java.lang.String r1 = r4.f3329a
            java.lang.String r2 = r5.f3329a
            boolean r1 = D1.i.a(r1, r2)
            if (r1 != 0) goto L26
            goto L2e
        L26:
            long r0 = r4.f3330b
            long r2 = r5.f3330b
            boolean r0 = a0.AbstractC0222b.a(r0, r2)
        L2e:
            return r0
    }

    public abstract long f(float r1, float r2, float r3, float r4, a0.AbstractC0223c r5);

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f3329a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = a0.AbstractC0222b.f3328e
            long r2 = r4.f3330b
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            int r1 = r4.f3331c
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.f3329a
            r0.append(r1)
            java.lang.String r1 = " (id="
            r0.append(r1)
            int r1 = r3.f3331c
            r0.append(r1)
            java.lang.String r1 = ", model="
            r0.append(r1)
            long r1 = r3.f3330b
            java.lang.String r1 = a0.AbstractC0222b.b(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
