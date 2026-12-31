package androidx.compose.ui.unit;
/* compiled from: IntSize.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u000b\u001a\u0016\u0010\f\u001a\u00020\u0002*\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0006\u001a\u001f\u0010\u000f\u001a\u00020\u0002*\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0002H\u0087\nø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0016\u0010\u0013\u001a\u00020\u0014*\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0016\u0010\u0017\u001a\u00020\u0002*\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0006\u001a\u0016\u0010\u0019\u001a\u00020\r*\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0006\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"center", "Landroidx/compose/ui/unit/IntOffset;", "Landroidx/compose/ui/unit/IntSize;", "getCenter-ozmzZPI$annotations", "(J)V", "getCenter-ozmzZPI", "(J)J", "IntSize", "width", "", "height", "(II)J", "roundToIntSize", "Landroidx/compose/ui/geometry/Size;", "roundToIntSize-uvyYCjk", "times", "size", "times-O0kMr_c", "(IJ)J", "toIntRect", "Landroidx/compose/ui/unit/IntRect;", "toIntRect-ozmzZPI", "(J)Landroidx/compose/ui/unit/IntRect;", "toIntSize", "toIntSize-uvyYCjk", "toSize", "toSize-ozmzZPI", "ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntSizeKt {
    public static final long IntSize(int r4, int r5) {
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.IntSize.m6464constructorimpl(r4)
            return r4
    }

    /* renamed from: getCenter-ozmzZPI  reason: not valid java name */
    public static final long m6475getCenterozmzZPI(long r5) {
            r0 = 33
            long r1 = r5 >> r0
            r3 = 32
            long r1 = r1 << r3
            long r5 = r5 << r3
            long r5 = r5 >> r0
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r3
            long r5 = r5 | r1
            long r5 = androidx.compose.ui.unit.IntOffset.m6421constructorimpl(r5)
            return r5
    }

    /* renamed from: getCenter-ozmzZPI$annotations  reason: not valid java name */
    public static /* synthetic */ void m6476getCenterozmzZPI$annotations(long r0) {
            return
    }

    /* renamed from: roundToIntSize-uvyYCjk  reason: not valid java name */
    public static final long m6477roundToIntSizeuvyYCjk(long r4) {
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            int r0 = java.lang.Math.round(r0)
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            int r4 = java.lang.Math.round(r4)
            long r0 = (long) r0
            r5 = 32
            long r0 = r0 << r5
            long r4 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.IntSize.m6464constructorimpl(r4)
            return r4
    }

    /* renamed from: times-O0kMr_c  reason: not valid java name */
    public static final long m6478timesO0kMr_c(int r0, long r1) {
            long r0 = androidx.compose.ui.unit.IntSize.m6471timesYEO4UFw(r1, r0)
            return r0
    }

    /* renamed from: toIntRect-ozmzZPI  reason: not valid java name */
    public static final androidx.compose.ui.unit.IntRect m6479toIntRectozmzZPI(long r2) {
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
            androidx.compose.ui.unit.IntRect r2 = androidx.compose.ui.unit.IntRectKt.m6459IntRectVbeCjmY(r0, r2)
            return r2
    }

    /* renamed from: toIntSize-uvyYCjk  reason: not valid java name */
    public static final long m6480toIntSizeuvyYCjk(long r4) {
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            int r0 = (int) r0
            float r4 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            int r4 = (int) r4
            long r0 = (long) r0
            r5 = 32
            long r0 = r0 << r5
            long r4 = (long) r4
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.IntSize.m6464constructorimpl(r4)
            return r4
    }

    /* renamed from: toSize-ozmzZPI  reason: not valid java name */
    public static final long m6481toSizeozmzZPI(long r1) {
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
            float r0 = (float) r0
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r1)
            float r1 = (float) r1
            long r1 = androidx.compose.ui.geometry.SizeKt.Size(r0, r1)
            return r1
    }
}
