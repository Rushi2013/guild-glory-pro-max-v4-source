package androidx.compose.ui.layout;
/* compiled from: ContentScale.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a\"\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a\"\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0006\u001a\"\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"computeFillHeight", "", "srcSize", "Landroidx/compose/ui/geometry/Size;", "dstSize", "computeFillHeight-iLBOSCw", "(JJ)F", "computeFillMaxDimension", "computeFillMaxDimension-iLBOSCw", "computeFillMinDimension", "computeFillMinDimension-iLBOSCw", "computeFillWidth", "computeFillWidth-iLBOSCw", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContentScaleKt {
    /* renamed from: access$computeFillHeight-iLBOSCw  reason: not valid java name */
    public static final /* synthetic */ float m5167access$computeFillHeightiLBOSCw(long r0, long r2) {
            float r0 = m5171computeFillHeightiLBOSCw(r0, r2)
            return r0
    }

    /* renamed from: access$computeFillMaxDimension-iLBOSCw  reason: not valid java name */
    public static final /* synthetic */ float m5168access$computeFillMaxDimensioniLBOSCw(long r0, long r2) {
            float r0 = m5172computeFillMaxDimensioniLBOSCw(r0, r2)
            return r0
    }

    /* renamed from: access$computeFillMinDimension-iLBOSCw  reason: not valid java name */
    public static final /* synthetic */ float m5169access$computeFillMinDimensioniLBOSCw(long r0, long r2) {
            float r0 = m5173computeFillMinDimensioniLBOSCw(r0, r2)
            return r0
    }

    /* renamed from: access$computeFillWidth-iLBOSCw  reason: not valid java name */
    public static final /* synthetic */ float m5170access$computeFillWidthiLBOSCw(long r0, long r2) {
            float r0 = m5174computeFillWidthiLBOSCw(r0, r2)
            return r0
    }

    /* renamed from: computeFillHeight-iLBOSCw  reason: not valid java name */
    private static final float m5171computeFillHeightiLBOSCw(long r0, long r2) {
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            float r2 = r2 / r0
            return r2
    }

    /* renamed from: computeFillMaxDimension-iLBOSCw  reason: not valid java name */
    private static final float m5172computeFillMaxDimensioniLBOSCw(long r1, long r3) {
            float r0 = m5174computeFillWidthiLBOSCw(r1, r3)
            float r1 = m5171computeFillHeightiLBOSCw(r1, r3)
            float r1 = java.lang.Math.max(r0, r1)
            return r1
    }

    /* renamed from: computeFillMinDimension-iLBOSCw  reason: not valid java name */
    private static final float m5173computeFillMinDimensioniLBOSCw(long r1, long r3) {
            float r0 = m5174computeFillWidthiLBOSCw(r1, r3)
            float r1 = m5171computeFillHeightiLBOSCw(r1, r3)
            float r1 = java.lang.Math.min(r0, r1)
            return r1
    }

    /* renamed from: computeFillWidth-iLBOSCw  reason: not valid java name */
    private static final float m5174computeFillWidthiLBOSCw(long r0, long r2) {
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            float r2 = r2 / r0
            return r2
    }
}
