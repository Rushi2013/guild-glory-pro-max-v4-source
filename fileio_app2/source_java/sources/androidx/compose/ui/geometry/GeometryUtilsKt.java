package androidx.compose.ui.geometry;
/* compiled from: GeometryUtils.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"toStringAsFixed", "", "", "digits", "", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GeometryUtilsKt {
    public static final java.lang.String toStringAsFixed(float r4, int r5) {
            boolean r0 = java.lang.Float.isNaN(r4)
            if (r0 == 0) goto L9
            java.lang.String r4 = "NaN"
            return r4
        L9:
            boolean r0 = java.lang.Float.isInfinite(r4)
            if (r0 == 0) goto L1a
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L17
            java.lang.String r4 = "-Infinity"
            goto L19
        L17:
            java.lang.String r4 = "Infinity"
        L19:
            return r4
        L1a:
            r0 = 0
            int r5 = java.lang.Math.max(r5, r0)
            r0 = 1092616192(0x41200000, float:10.0)
            double r0 = (double) r0
            double r2 = (double) r5
            double r0 = java.lang.Math.pow(r0, r2)
            float r0 = (float) r0
            float r4 = r4 * r0
            int r1 = (int) r4
            float r2 = (float) r1
            float r4 = r4 - r2
            r2 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 < 0) goto L34
            int r1 = r1 + 1
        L34:
            float r4 = (float) r1
            float r4 = r4 / r0
            if (r5 <= 0) goto L3d
            java.lang.String r4 = java.lang.String.valueOf(r4)
            goto L42
        L3d:
            int r4 = (int) r4
            java.lang.String r4 = java.lang.String.valueOf(r4)
        L42:
            return r4
    }
}
