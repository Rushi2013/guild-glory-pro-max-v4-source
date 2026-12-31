package androidx.compose.ui.geometry;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0002\u0010\u0013\u001a*\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0011H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001a\u001a\u00020\u0002*\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u00020\u0002*\u00020 2\u0006\u0010!\u001a\u00020\u0002H\u0087\nø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\u001f\u0010\u001f\u001a\u00020\u0002*\u00020\u00112\u0006\u0010!\u001a\u00020\u0002H\u0087\nø\u0001\u0000¢\u0006\u0004\b\"\u0010$\u001a\u001f\u0010\u001f\u001a\u00020\u0002*\u00020%2\u0006\u0010!\u001a\u00020\u0002H\u0087\nø\u0001\u0000¢\u0006\u0004\b\"\u0010&\u001a\u0016\u0010'\u001a\u00020(*\u00020\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001f\u0010\u0007\u001a\u00020\b*\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u000b\"\u001f\u0010\f\u001a\u00020\b*\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\r\u0010\u0004\u001a\u0004\b\u000e\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"center", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/geometry/Size;", "getCenter-uvyYCjk$annotations", "(J)V", "getCenter-uvyYCjk", "(J)J", "isSpecified", "", "isSpecified-uvyYCjk$annotations", "isSpecified-uvyYCjk", "(J)Z", "isUnspecified", "isUnspecified-uvyYCjk$annotations", "isUnspecified-uvyYCjk", "Size", "width", "", "height", "(FF)J", "lerp", "start", "stop", "fraction", "lerp-VgWVRYQ", "(JJF)J", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse-TmRCtEA", "(JLkotlin/jvm/functions/Function0;)J", "times", "", "size", "times-d16Qtg0", "(DJ)J", "(FJ)J", "", "(IJ)J", "toRect", "Landroidx/compose/ui/geometry/Rect;", "toRect-uvyYCjk", "(J)Landroidx/compose/ui/geometry/Rect;", "ui-geometry_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SizeKt {
    public static final long Size(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.geometry.Size.m3659constructorimpl(r4)
            return r4
    }

    /* renamed from: getCenter-uvyYCjk  reason: not valid java name */
    public static final long m3678getCenteruvyYCjk(long r4) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto Le
            java.lang.String r0 = "Size is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        Le:
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = r4 / r1
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r4)
            return r4
    }

    /* renamed from: getCenter-uvyYCjk$annotations  reason: not valid java name */
    public static /* synthetic */ void m3679getCenteruvyYCjk$annotations(long r0) {
            return
    }

    /* renamed from: isSpecified-uvyYCjk  reason: not valid java name */
    public static final boolean m3680isSpecifieduvyYCjk(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
    }

    /* renamed from: isSpecified-uvyYCjk$annotations  reason: not valid java name */
    public static /* synthetic */ void m3681isSpecifieduvyYCjk$annotations(long r0) {
            return
    }

    /* renamed from: isUnspecified-uvyYCjk  reason: not valid java name */
    public static final boolean m3682isUnspecifieduvyYCjk(long r2) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            return r2
    }

    /* renamed from: isUnspecified-uvyYCjk$annotations  reason: not valid java name */
    public static /* synthetic */ void m3683isUnspecifieduvyYCjk$annotations(long r0) {
            return
    }

    /* renamed from: lerp-VgWVRYQ  reason: not valid java name */
    public static final long m3684lerpVgWVRYQ(long r4, long r6, float r8) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 == 0) goto Ld
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L12
        Ld:
            java.lang.String r0 = "Offset is unspecified"
            androidx.compose.ui.geometry.InlineClassHelperKt.throwIllegalStateException(r0)
        L12:
            r0 = 32
            long r1 = r4 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r2 = r6 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r2, r8)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            long r5 = r6 & r2
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r4 = androidx.compose.ui.util.MathHelpersKt.lerp(r4, r5, r8)
            int r5 = java.lang.Float.floatToRawIntBits(r1)
            long r5 = (long) r5
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r7 = (long) r4
            long r4 = r5 << r0
            long r6 = r7 & r2
            long r4 = r4 | r6
            long r4 = androidx.compose.ui.geometry.Size.m3659constructorimpl(r4)
            return r4
    }

    /* renamed from: takeOrElse-TmRCtEA  reason: not valid java name */
    public static final long m3685takeOrElseTmRCtEA(long r2, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Size> r4) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto La
            goto L14
        La:
            java.lang.Object r2 = r4.invoke()
            androidx.compose.ui.geometry.Size r2 = (androidx.compose.ui.geometry.Size) r2
            long r2 = r2.m3673unboximpl()
        L14:
            return r2
    }

    /* renamed from: times-d16Qtg0  reason: not valid java name */
    public static final long m3686timesd16Qtg0(double r0, long r2) {
            float r0 = (float) r0
            long r0 = androidx.compose.ui.geometry.Size.m3671times7Ah8Wj8(r2, r0)
            return r0
    }

    /* renamed from: times-d16Qtg0  reason: not valid java name */
    public static final long m3687timesd16Qtg0(float r0, long r1) {
            long r0 = androidx.compose.ui.geometry.Size.m3671times7Ah8Wj8(r1, r0)
            return r0
    }

    /* renamed from: times-d16Qtg0  reason: not valid java name */
    public static final long m3688timesd16Qtg0(int r0, long r1) {
            float r0 = (float) r0
            long r0 = androidx.compose.ui.geometry.Size.m3671times7Ah8Wj8(r1, r0)
            return r0
    }

    /* renamed from: toRect-uvyYCjk  reason: not valid java name */
    public static final androidx.compose.ui.geometry.Rect m3689toRectuvyYCjk(long r2) {
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r0, r2)
            return r2
    }
}
