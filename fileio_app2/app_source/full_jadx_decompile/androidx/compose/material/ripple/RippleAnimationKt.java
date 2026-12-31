package androidx.compose.material.ripple;
/* compiled from: RippleAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a&\u0010\r\u001a\u00020\b*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"BoundedRippleExtraRadius", "Landroidx/compose/ui/unit/Dp;", "F", "FadeInDuration", "", "FadeOutDuration", "RadiusDuration", "getRippleStartRadius", "", "size", "Landroidx/compose/ui/geometry/Size;", "getRippleStartRadius-uvyYCjk", "(J)F", "getRippleEndRadius", "Landroidx/compose/ui/unit/Density;", "bounded", "", "getRippleEndRadius-cSwnlzA", "(Landroidx/compose/ui/unit/Density;ZJ)F", "material-ripple_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleAnimationKt {
    private static final float BoundedRippleExtraRadius = 0.0f;
    private static final int FadeInDuration = 75;
    private static final int FadeOutDuration = 150;
    private static final int RadiusDuration = 225;

    static {
            r0 = 10
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material.ripple.RippleAnimationKt.BoundedRippleExtraRadius = r0
            return
    }

    /* renamed from: getRippleEndRadius-cSwnlzA  reason: not valid java name */
    public static final float m1418getRippleEndRadiuscSwnlzA(androidx.compose.ui.unit.Density r1, boolean r2, long r3) {
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3597getDistanceimpl(r3)
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            if (r2 == 0) goto L1c
            float r2 = androidx.compose.material.ripple.RippleAnimationKt.BoundedRippleExtraRadius
            float r1 = r1.mo373toPx0680j_4(r2)
            float r3 = r3 + r1
        L1c:
            return r3
    }

    /* renamed from: getRippleStartRadius-uvyYCjk  reason: not valid java name */
    public static final float m1419getRippleStartRadiusuvyYCjk(long r1) {
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            float r1 = java.lang.Math.max(r0, r1)
            r2 = 1050253722(0x3e99999a, float:0.3)
            float r1 = r1 * r2
            return r1
    }
}
