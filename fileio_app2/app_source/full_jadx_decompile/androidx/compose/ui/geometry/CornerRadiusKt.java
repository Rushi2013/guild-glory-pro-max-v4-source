package androidx.compose.ui.geometry;
/* compiled from: CornerRadius.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0005\u001a*\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"CornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "x", "", "y", "(FF)J", "lerp", "start", "stop", "fraction", "lerp-3Ry4LBc", "(JJF)J", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CornerRadiusKt {
    public static final long CornerRadius(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.geometry.CornerRadius.m3568constructorimpl(r4)
            return r4
    }

    public static /* synthetic */ long CornerRadius$default(float r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L5
            r1 = r0
        L5:
            long r0 = CornerRadius(r0, r1)
            return r0
    }

    /* renamed from: lerp-3Ry4LBc  reason: not valid java name */
    public static final long m3585lerp3Ry4LBc(long r2, long r4, float r6) {
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r2)
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r4)
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r1, r6)
            float r2 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r2)
            float r3 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r4)
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r6)
            long r2 = CornerRadius(r0, r2)
            return r2
    }
}
