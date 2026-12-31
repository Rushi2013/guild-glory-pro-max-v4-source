package androidx.compose.ui.unit;
/* compiled from: Dp.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\"\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u00020\b2\u0006\u00107\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a\"\u0010:\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b;\u00109\u001a*\u0010<\u001a\u00020\b2\u0006\u0010=\u001a\u00020\b2\u0006\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001a*\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u00012\u0006\u0010>\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\bB\u0010C\u001a*\u0010<\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u00022\u0006\u0010?\u001a\u00020\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\bD\u0010C\u001a#\u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\bH\u0087\bø\u0001\u0000¢\u0006\u0004\bH\u0010I\u001a#\u0010J\u001a\u00020\b2\u0006\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\bH\u0087\bø\u0001\u0000¢\u0006\u0004\bK\u0010I\u001a\u001f\u0010L\u001a\u00020\b*\u00020\b2\u0006\u0010M\u001a\u00020\bH\u0087\bø\u0001\u0000¢\u0006\u0004\bN\u0010I\u001a\u001f\u0010O\u001a\u00020\b*\u00020\b2\u0006\u0010P\u001a\u00020\bH\u0087\bø\u0001\u0000¢\u0006\u0004\bQ\u0010I\u001a'\u0010R\u001a\u00020\b*\u00020\b2\u0006\u0010M\u001a\u00020\b2\u0006\u0010P\u001a\u00020\bH\u0087\bø\u0001\u0000¢\u0006\u0004\bS\u0010A\u001a%\u0010T\u001a\u00020\b*\u00020\b2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\b0VH\u0086\bø\u0001\u0000¢\u0006\u0004\bW\u0010X\u001a%\u0010T\u001a\u00020\u0001*\u00020\u00012\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00010VH\u0086\bø\u0001\u0000¢\u0006\u0004\bY\u0010Z\u001a%\u0010T\u001a\u00020\u0002*\u00020\u00022\f\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00020VH\u0086\bø\u0001\u0000¢\u0006\u0004\b[\u0010Z\u001a\u001f\u0010\\\u001a\u00020\b*\u00020\t2\u0006\u0010]\u001a\u00020\bH\u0087\nø\u0001\u0000¢\u0006\u0004\b^\u0010_\u001a\u001f\u0010\\\u001a\u00020\b*\u00020\u000e2\u0006\u0010]\u001a\u00020\bH\u0087\nø\u0001\u0000¢\u0006\u0004\b^\u0010I\u001a\u001f\u0010\\\u001a\u00020\u0002*\u00020\u000e2\u0006\u0010.\u001a\u00020\u0002H\u0087\nø\u0001\u0000¢\u0006\u0004\b`\u0010a\u001a\u001f\u0010\\\u001a\u00020\b*\u00020\u00112\u0006\u0010]\u001a\u00020\bH\u0087\nø\u0001\u0000¢\u0006\u0004\b^\u0010b\u001a\u001f\u0010\\\u001a\u00020\u0002*\u00020\u00112\u0006\u0010.\u001a\u00020\u0002H\u0087\nø\u0001\u0000¢\u0006\u0004\b`\u0010c\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u001f\u0010\u0007\u001a\u00020\b*\u00020\t8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u001f\u0010\u0007\u001a\u00020\b*\u00020\u000e8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000f\u001a\u0004\b\f\u0010\u0010\"\u001f\u0010\u0007\u001a\u00020\b*\u00020\u00118Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0012\u001a\u0004\b\f\u0010\u0013\"\u001f\u0010\u0014\u001a\u00020\b*\u00020\u00158Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u001f\u0010\u001a\u001a\u00020\u001b*\u00020\b8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001d\u0010\u001e\"\u001f\u0010\u001f\u001a\u00020\u001b*\u00020\b8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010\u000f\u001a\u0004\b!\u0010\u001e\"\u001f\u0010\u001f\u001a\u00020\u001b*\u00020\u00018Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010$\"\u001f\u0010\u001f\u001a\u00020\u001b*\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010$\"\u001f\u0010'\u001a\u00020\u001b*\u00020\b8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010\u000f\u001a\u0004\b)\u0010\u001e\"\u001f\u0010'\u001a\u00020\u001b*\u00020\u00018Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010$\"\u001f\u0010'\u001a\u00020\u001b*\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010$\"\u001f\u0010.\u001a\u00020\u0002*\u00020\u00158Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b/\u0010\u0017\u001a\u0004\b0\u00101\"\u001f\u00102\u001a\u00020\b*\u00020\u00158Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b3\u0010\u0017\u001a\u0004\b4\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006d"}, d2 = {"center", "Landroidx/compose/ui/unit/DpOffset;", "Landroidx/compose/ui/unit/DpSize;", "getCenter-EaSLcWc$annotations", "(J)V", "getCenter-EaSLcWc", "(J)J", "dp", "Landroidx/compose/ui/unit/Dp;", "", "getDp$annotations", "(D)V", "getDp", "(D)F", "", "(F)V", "(F)F", "", "(I)V", "(I)F", "height", "Landroidx/compose/ui/unit/DpRect;", "getHeight$annotations", "(Landroidx/compose/ui/unit/DpRect;)V", "getHeight", "(Landroidx/compose/ui/unit/DpRect;)F", "isFinite", "", "isFinite-0680j_4$annotations", "isFinite-0680j_4", "(F)Z", "isSpecified", "isSpecified-0680j_4$annotations", "isSpecified-0680j_4", "isSpecified-jo-Fl9I$annotations", "isSpecified-jo-Fl9I", "(J)Z", "isSpecified-EaSLcWc$annotations", "isSpecified-EaSLcWc", "isUnspecified", "isUnspecified-0680j_4$annotations", "isUnspecified-0680j_4", "isUnspecified-jo-Fl9I$annotations", "isUnspecified-jo-Fl9I", "isUnspecified-EaSLcWc$annotations", "isUnspecified-EaSLcWc", "size", "getSize$annotations", "getSize", "(Landroidx/compose/ui/unit/DpRect;)J", "width", "getWidth$annotations", "getWidth", "DpOffset", "x", "y", "DpOffset-YgX7TsA", "(FF)J", "DpSize", "DpSize-YgX7TsA", "lerp", "start", "stop", "fraction", "lerp-Md-fbLM", "(FFF)F", "lerp-xhh869w", "(JJF)J", "lerp-IDex15A", "max", "a", "b", "max-YgX7TsA", "(FF)F", "min", "min-YgX7TsA", "coerceAtLeast", "minimumValue", "coerceAtLeast-YgX7TsA", "coerceAtMost", "maximumValue", "coerceAtMost-YgX7TsA", "coerceIn", "coerceIn-2z7ARbQ", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse-D5KLDUw", "(FLkotlin/jvm/functions/Function0;)F", "takeOrElse-gVKV90s", "(JLkotlin/jvm/functions/Function0;)J", "takeOrElse-itqla9I", "times", "other", "times-3ABfNKs", "(DF)F", "times-6HolHcs", "(FJ)J", "(IF)F", "(IJ)J", "ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DpKt {
    /* renamed from: DpOffset-YgX7TsA  reason: not valid java name */
    public static final long m6320DpOffsetYgX7TsA(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.DpOffset.m6355constructorimpl(r4)
            return r4
    }

    /* renamed from: DpSize-YgX7TsA  reason: not valid java name */
    public static final long m6321DpSizeYgX7TsA(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.DpSize.m6388constructorimpl(r4)
            return r4
    }

    /* renamed from: coerceAtLeast-YgX7TsA  reason: not valid java name */
    public static final float m6322coerceAtLeastYgX7TsA(float r0, float r1) {
            float r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: coerceAtMost-YgX7TsA  reason: not valid java name */
    public static final float m6323coerceAtMostYgX7TsA(float r0, float r1) {
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: coerceIn-2z7ARbQ  reason: not valid java name */
    public static final float m6324coerceIn2z7ARbQ(float r0, float r1, float r2) {
            float r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: getCenter-EaSLcWc  reason: not valid java name */
    public static final long m6325getCenterEaSLcWc(long r4) {
            float r0 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r4)
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r4 = androidx.compose.ui.unit.DpSize.m6395getHeightD9Ej5fM(r4)
            float r4 = r4 / r1
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            int r5 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r5
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.unit.DpOffset.m6355constructorimpl(r4)
            return r4
    }

    /* renamed from: getCenter-EaSLcWc$annotations  reason: not valid java name */
    public static /* synthetic */ void m6326getCenterEaSLcWc$annotations(long r0) {
            return
    }

    public static final float getDp(double r0) {
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    public static final float getDp(float r0) {
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    public static final float getDp(int r0) {
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    public static /* synthetic */ void getDp$annotations(double r0) {
            return
    }

    public static /* synthetic */ void getDp$annotations(float r0) {
            return
    }

    public static /* synthetic */ void getDp$annotations(int r0) {
            return
    }

    public static final float getHeight(androidx.compose.ui.unit.DpRect r1) {
            float r0 = r1.m6381getBottomD9Ej5fM()
            float r1 = r1.m6384getTopD9Ej5fM()
            float r0 = r0 - r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r1
    }

    public static /* synthetic */ void getHeight$annotations(androidx.compose.ui.unit.DpRect r0) {
            return
    }

    public static final long getSize(androidx.compose.ui.unit.DpRect r2) {
            float r0 = r2.m6383getRightD9Ej5fM()
            float r1 = r2.m6382getLeftD9Ej5fM()
            float r0 = r0 - r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r1 = r2.m6381getBottomD9Ej5fM()
            float r2 = r2.m6384getTopD9Ej5fM()
            float r1 = r1 - r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            long r0 = m6321DpSizeYgX7TsA(r0, r2)
            return r0
    }

    public static /* synthetic */ void getSize$annotations(androidx.compose.ui.unit.DpRect r0) {
            return
    }

    public static final float getWidth(androidx.compose.ui.unit.DpRect r1) {
            float r0 = r1.m6383getRightD9Ej5fM()
            float r1 = r1.m6382getLeftD9Ej5fM()
            float r0 = r0 - r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r1
    }

    public static /* synthetic */ void getWidth$annotations(androidx.compose.ui.unit.DpRect r0) {
            return
    }

    /* renamed from: isFinite-0680j_4  reason: not valid java name */
    public static final boolean m6327isFinite0680j_4(float r1) {
            r0 = 2139095040(0x7f800000, float:Infinity)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r0 = 1
            if (r1 != 0) goto L9
            r1 = r0
            goto La
        L9:
            r1 = 0
        La:
            r1 = r1 ^ r0
            return r1
    }

    /* renamed from: isFinite-0680j_4$annotations  reason: not valid java name */
    public static /* synthetic */ void m6328isFinite0680j_4$annotations(float r0) {
            return
    }

    /* renamed from: isSpecified-0680j_4  reason: not valid java name */
    public static final boolean m6329isSpecified0680j_4(float r0) {
            boolean r0 = java.lang.Float.isNaN(r0)
            r0 = r0 ^ 1
            return r0
    }

    /* renamed from: isSpecified-0680j_4$annotations  reason: not valid java name */
    public static /* synthetic */ void m6330isSpecified0680j_4$annotations(float r0) {
            return
    }

    /* renamed from: isSpecified-EaSLcWc  reason: not valid java name */
    public static final boolean m6331isSpecifiedEaSLcWc(long r2) {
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

    /* renamed from: isSpecified-EaSLcWc$annotations  reason: not valid java name */
    public static /* synthetic */ void m6332isSpecifiedEaSLcWc$annotations(long r0) {
            return
    }

    /* renamed from: isSpecified-jo-Fl9I  reason: not valid java name */
    public static final boolean m6333isSpecifiedjoFl9I(long r2) {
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

    /* renamed from: isSpecified-jo-Fl9I$annotations  reason: not valid java name */
    public static /* synthetic */ void m6334isSpecifiedjoFl9I$annotations(long r0) {
            return
    }

    /* renamed from: isUnspecified-0680j_4  reason: not valid java name */
    public static final boolean m6335isUnspecified0680j_4(float r0) {
            boolean r0 = java.lang.Float.isNaN(r0)
            return r0
    }

    /* renamed from: isUnspecified-0680j_4$annotations  reason: not valid java name */
    public static /* synthetic */ void m6336isUnspecified0680j_4$annotations(float r0) {
            return
    }

    /* renamed from: isUnspecified-EaSLcWc  reason: not valid java name */
    public static final boolean m6337isUnspecifiedEaSLcWc(long r2) {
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

    /* renamed from: isUnspecified-EaSLcWc$annotations  reason: not valid java name */
    public static /* synthetic */ void m6338isUnspecifiedEaSLcWc$annotations(long r0) {
            return
    }

    /* renamed from: isUnspecified-jo-Fl9I  reason: not valid java name */
    public static final boolean m6339isUnspecifiedjoFl9I(long r2) {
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

    /* renamed from: isUnspecified-jo-Fl9I$annotations  reason: not valid java name */
    public static /* synthetic */ void m6340isUnspecifiedjoFl9I$annotations(long r0) {
            return
    }

    /* renamed from: lerp-IDex15A  reason: not valid java name */
    public static final long m6341lerpIDex15A(long r2, long r4, float r6) {
            float r0 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r2)
            float r1 = androidx.compose.ui.unit.DpSize.m6397getWidthD9Ej5fM(r4)
            float r0 = m6342lerpMdfbLM(r0, r1, r6)
            float r2 = androidx.compose.ui.unit.DpSize.m6395getHeightD9Ej5fM(r2)
            float r3 = androidx.compose.ui.unit.DpSize.m6395getHeightD9Ej5fM(r4)
            float r2 = m6342lerpMdfbLM(r2, r3, r6)
            int r3 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r5 = (long) r2
            r2 = 32
            long r2 = r3 << r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r5 & r0
            long r2 = r2 | r4
            long r2 = androidx.compose.ui.unit.DpSize.m6388constructorimpl(r2)
            return r2
    }

    /* renamed from: lerp-Md-fbLM  reason: not valid java name */
    public static final float m6342lerpMdfbLM(float r0, float r1, float r2) {
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r1, r2)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: lerp-xhh869w  reason: not valid java name */
    public static final long m6343lerpxhh869w(long r2, long r4, float r6) {
            float r0 = androidx.compose.ui.unit.DpOffset.m6360getXD9Ej5fM(r2)
            float r1 = androidx.compose.ui.unit.DpOffset.m6360getXD9Ej5fM(r4)
            float r0 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r1, r6)
            float r2 = androidx.compose.ui.unit.DpOffset.m6362getYD9Ej5fM(r2)
            float r3 = androidx.compose.ui.unit.DpOffset.m6362getYD9Ej5fM(r4)
            float r2 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r3, r6)
            int r3 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r5 = (long) r2
            r2 = 32
            long r2 = r3 << r2
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r5 & r0
            long r2 = r2 | r4
            long r2 = androidx.compose.ui.unit.DpOffset.m6355constructorimpl(r2)
            return r2
    }

    /* renamed from: max-YgX7TsA  reason: not valid java name */
    public static final float m6344maxYgX7TsA(float r0, float r1) {
            float r0 = java.lang.Math.max(r0, r1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: min-YgX7TsA  reason: not valid java name */
    public static final float m6345minYgX7TsA(float r0, float r1) {
            float r0 = java.lang.Math.min(r0, r1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: takeOrElse-D5KLDUw  reason: not valid java name */
    public static final float m6346takeOrElseD5KLDUw(float r1, kotlin.jvm.functions.Function0<androidx.compose.ui.unit.Dp> r2) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 != 0) goto L7
            goto L11
        L7:
            java.lang.Object r1 = r2.invoke()
            androidx.compose.ui.unit.Dp r1 = (androidx.compose.ui.unit.Dp) r1
            float r1 = r1.m6313unboximpl()
        L11:
            return r1
    }

    /* renamed from: takeOrElse-gVKV90s  reason: not valid java name */
    public static final long m6347takeOrElsegVKV90s(long r2, kotlin.jvm.functions.Function0<androidx.compose.ui.unit.DpOffset> r4) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto La
            goto L14
        La:
            java.lang.Object r2 = r4.invoke()
            androidx.compose.ui.unit.DpOffset r2 = (androidx.compose.ui.unit.DpOffset) r2
            long r2 = r2.m6368unboximpl()
        L14:
            return r2
    }

    /* renamed from: takeOrElse-itqla9I  reason: not valid java name */
    public static final long m6348takeOrElseitqla9I(long r2, kotlin.jvm.functions.Function0<androidx.compose.ui.unit.DpSize> r4) {
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 == 0) goto La
            goto L14
        La:
            java.lang.Object r2 = r4.invoke()
            androidx.compose.ui.unit.DpSize r2 = (androidx.compose.ui.unit.DpSize) r2
            long r2 = r2.m6405unboximpl()
        L14:
            return r2
    }

    /* renamed from: times-3ABfNKs  reason: not valid java name */
    public static final float m6349times3ABfNKs(double r0, float r2) {
            float r0 = (float) r0
            float r0 = r0 * r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: times-3ABfNKs  reason: not valid java name */
    public static final float m6350times3ABfNKs(float r0, float r1) {
            float r0 = r0 * r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: times-3ABfNKs  reason: not valid java name */
    public static final float m6351times3ABfNKs(int r0, float r1) {
            float r0 = (float) r0
            float r0 = r0 * r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            return r0
    }

    /* renamed from: times-6HolHcs  reason: not valid java name */
    public static final long m6352times6HolHcs(float r0, long r1) {
            long r0 = androidx.compose.ui.unit.DpSize.m6402timesGh9hcWk(r1, r0)
            return r0
    }

    /* renamed from: times-6HolHcs  reason: not valid java name */
    public static final long m6353times6HolHcs(int r0, long r1) {
            long r0 = androidx.compose.ui.unit.DpSize.m6403timesGh9hcWk(r1, r0)
            return r0
    }
}
