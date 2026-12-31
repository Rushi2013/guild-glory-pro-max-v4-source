package androidx.compose.ui.util;
/* compiled from: InlineClassHelper.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0086\b\u001a\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0006H\u0086\b\u001a\r\u0010\u0007\u001a\u00020\u0006*\u00020\u0001H\u0086\b\u001a\r\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0086\b¨\u0006\b"}, d2 = {"doubleFromBits", "", "bits", "", "floatFromBits", "", "", "fastRoundToInt", "ui-util_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InlineClassHelper_jvmKt {
    public static final double doubleFromBits(long r0) {
            double r0 = java.lang.Double.longBitsToDouble(r0)
            return r0
    }

    public static final int fastRoundToInt(double r0) {
            long r0 = java.lang.Math.round(r0)
            int r0 = (int) r0
            return r0
    }

    public static final int fastRoundToInt(float r0) {
            int r0 = java.lang.Math.round(r0)
            return r0
    }

    public static final float floatFromBits(int r0) {
            float r0 = java.lang.Float.intBitsToFloat(r0)
            return r0
    }
}
