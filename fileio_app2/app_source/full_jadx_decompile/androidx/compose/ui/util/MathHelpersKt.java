package androidx.compose.ui.util;
/* compiled from: MathHelpers.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a)\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\b\u001a)\u0010\b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0086\b\u001a\u001e\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0001\u001a\u001e\u0010\t\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0001\u001a\u001e\u0010\t\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0001\u001a\u0015\u0010\u000f\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0086\b\u001a\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0086\b\u001a\u0015\u0010\u0012\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0086\b\u001a\u0015\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0001H\u0086\b\u001a\u001d\u0010\u0014\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0010H\u0086\b\u001a\u001d\u0010\u0014\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0001H\u0086\b¨\u0006\u0015"}, d2 = {"fastCbrt", "", "x", "fastMaxOf", "a", "b", "c", "d", "fastMinOf", "lerp", "start", "stop", "fraction", "", "", "fastCoerceAtLeast", "", "minimumValue", "fastCoerceAtMost", "maximumValue", "fastCoerceIn", "ui-util_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MathHelpersKt {
    public static final float fastCbrt(float r4) {
            int r0 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r0
            r2 = 8589934591(0x1ffffffff, double:4.2439915814E-314)
            long r0 = r0 & r2
            r2 = 3
            long r2 = (long) r2
            long r0 = r0 / r2
            int r0 = (int) r0
            r1 = 709952852(0x2a510554, float:1.8564778E-13)
            int r0 = r0 + r1
            float r0 = java.lang.Float.intBitsToFloat(r0)
            float r1 = r0 * r0
            float r1 = r4 / r1
            float r1 = r0 - r1
            r2 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r1 = r1 * r2
            float r0 = r0 - r1
            float r1 = r0 * r0
            float r4 = r4 / r1
            float r4 = r0 - r4
            float r4 = r4 * r2
            float r0 = r0 - r4
            return r0
    }

    public static final double fastCoerceAtLeast(double r1, double r3) {
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L5
            r1 = r3
        L5:
            return r1
    }

    public static final float fastCoerceAtLeast(float r1, float r2) {
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 >= 0) goto L5
            r1 = r2
        L5:
            return r1
    }

    public static final double fastCoerceAtMost(double r1, double r3) {
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L5
            r1 = r3
        L5:
            return r1
    }

    public static final float fastCoerceAtMost(float r1, float r2) {
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L5
            r1 = r2
        L5:
            return r1
    }

    public static final double fastCoerceIn(double r1, double r3, double r5) {
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L5
            r1 = r3
        L5:
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 <= 0) goto La
            goto Lb
        La:
            r5 = r1
        Lb:
            return r5
    }

    public static final float fastCoerceIn(float r1, float r2, float r3) {
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 >= 0) goto L5
            r1 = r2
        L5:
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 <= 0) goto La
            goto Lb
        La:
            r3 = r1
        Lb:
            return r3
    }

    public static final float fastMaxOf(float r0, float r1, float r2, float r3) {
            float r2 = java.lang.Math.max(r2, r3)
            float r1 = java.lang.Math.max(r1, r2)
            float r0 = java.lang.Math.max(r0, r1)
            return r0
    }

    public static final float fastMinOf(float r0, float r1, float r2, float r3) {
            float r2 = java.lang.Math.min(r2, r3)
            float r1 = java.lang.Math.min(r1, r2)
            float r0 = java.lang.Math.min(r0, r1)
            return r0
    }

    public static final float lerp(float r1, float r2, float r3) {
            r0 = 1
            float r0 = (float) r0
            float r0 = r0 - r3
            float r0 = r0 * r1
            float r3 = r3 * r2
            float r0 = r0 + r3
            return r0
    }

    public static final int lerp(int r2, int r3, float r4) {
            int r3 = r3 - r2
            double r0 = (double) r3
            double r3 = (double) r4
            double r0 = r0 * r3
            long r3 = java.lang.Math.round(r0)
            int r3 = (int) r3
            int r2 = r2 + r3
            return r2
    }

    public static final long lerp(long r2, long r4, float r6) {
            long r4 = r4 - r2
            double r4 = (double) r4
            double r0 = (double) r6
            double r4 = r4 * r0
            long r4 = kotlin.math.MathKt.roundToLong(r4)
            long r2 = r2 + r4
            return r2
    }
}
