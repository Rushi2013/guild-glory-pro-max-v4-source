package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T {

    /* renamed from: b  reason: collision with root package name */
    public static final long f3252b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f3253c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final long f3254a;

    static {
            r0 = 1056964608(0x3f000000, float:0.5)
            long r0 = Z.J.i(r0, r0)
            Z.T.f3252b = r0
            return
    }

    public /* synthetic */ T(long r1) {
            r0 = this;
            r0.<init>()
            r0.f3254a = r1
            return
    }

    public static final boolean a(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static final float b(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            return r1
    }

    public static final float c(long r2) {
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            return r2
    }

    public static java.lang.String d(long r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransformOrigin(packedValue="
            r0.<init>(r1)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof Z.T
            r1 = 0
            if (r0 != 0) goto L6
            goto L12
        L6:
            Z.T r7 = (Z.T) r7
            long r2 = r7.f3254a
            long r4 = r6.f3254a
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 == 0) goto L11
            goto L12
        L11:
            r1 = 1
        L12:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f3254a
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f3254a
            java.lang.String r0 = d(r0)
            return r0
    }
}
