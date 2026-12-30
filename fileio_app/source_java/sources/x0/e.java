package x0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final x0.e f7791c = null;

    /* renamed from: a  reason: collision with root package name */
    public final I1.a f7792a;

    /* renamed from: b  reason: collision with root package name */
    public final int f7793b;

    static {
            x0.e r0 = new x0.e
            I1.a r1 = new I1.a
            r2 = 0
            r1.<init>(r2, r2)
            r0.<init>(r1)
            x0.e.f7791c = r0
            return
    }

    public e(I1.a r2) {
            r1 = this;
            r1.<init>()
            r1.f7792a = r2
            r2 = 0
            r1.f7793b = r2
            r2 = 0
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L10
            return
        L10:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "current must not be NaN"
            r2.<init>(r0)
            throw r2
    }

    public final I1.a a() {
            r1 = this;
            I1.a r0 = r1.f7792a
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof x0.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            x0.e r5 = (x0.e) r5
            r5.getClass()
            I1.a r1 = r4.f7792a
            I1.a r3 = r5.f7792a
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1a
            return r2
        L1a:
            int r1 = r4.f7793b
            int r5 = r5.f7793b
            if (r1 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 0
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            I1.a r1 = r2.f7792a
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f7793b
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProgressBarRangeInfo(current=0.0, range="
            r0.<init>(r1)
            I1.a r1 = r3.f7792a
            r0.append(r1)
            java.lang.String r1 = ", steps="
            r0.append(r1)
            int r1 = r3.f7793b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
