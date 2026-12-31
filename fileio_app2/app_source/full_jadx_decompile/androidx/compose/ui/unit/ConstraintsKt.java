package androidx.compose.ui.unit;
/* compiled from: Constraints.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\u001a5\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u001a\u001a\u0018\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0003H\u0002\u001a\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0002\u001a-\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0000¢\u0006\u0002\u0010\u001a\u001a\u0011\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0082\b\u001a\u0011\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0082\b\u001a\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003H\u0002\u001a\u0010\u0010)\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002\u001a\u0010\u0010+\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0002\u001a\u0011\u0010,\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0082\b\u001a\u0011\u0010-\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003H\u0082\b\u001a\u001c\u0010.\u001a\u00020\u0015*\u00020\u00152\u0006\u0010/\u001a\u00020\u0015ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\u001e\u0010.\u001a\u000202*\u00020\u00152\u0006\u0010\u001f\u001a\u000202H\u0007ø\u0001\u0000¢\u0006\u0004\b3\u00101\u001a\u001e\u00104\u001a\u00020\u0003*\u00020\u00152\u0006\u00105\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107\u001a\u001e\u00108\u001a\u00020\u0003*\u00020\u00152\u0006\u00109\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b:\u00107\u001a\u001e\u0010;\u001a\u00020<*\u00020\u00152\u0006\u0010\u001f\u001a\u000202H\u0007ø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001a*\u0010?\u001a\u00020\u0015*\u00020\u00152\b\b\u0002\u0010@\u001a\u00020\u00032\b\b\u0002\u0010A\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\bB\u0010C\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006D"}, d2 = {"FocusMask", "", "Infinity", "", "MaxAllowedForMaxFocusBits", "MaxAllowedForMaxNonFocusBits", "MaxAllowedForMinFocusBits", "MaxAllowedForMinNonFocusBits", "MaxFocusBits", "MaxFocusHeight", "MaxFocusMask", "MaxFocusWidth", "MaxNonFocusBits", "MaxNonFocusMask", "MinFocusBits", "MinFocusHeight", "MinFocusMask", "MinFocusWidth", "MinNonFocusBits", "MinNonFocusMask", "Constraints", "Landroidx/compose/ui/unit/Constraints;", "minWidth", "maxWidth", "minHeight", "maxHeight", "(IIII)J", "addMaxWithMinimum", "max", "value", "bitsNeedForSizeUnchecked", "size", "createConstraints", "heightMask", "bitOffset", "indexToBitOffset", "index", "invalidConstraint", "", "widthVal", "heightVal", "invalidSize", "", "maxAllowedForSize", "minHeightOffsets", "widthMask", "constrain", "otherConstraints", "constrain-N9IONVI", "(JJ)J", "Landroidx/compose/ui/unit/IntSize;", "constrain-4WqzIAM", "constrainHeight", "height", "constrainHeight-K40F9xA", "(JI)I", "constrainWidth", "width", "constrainWidth-K40F9xA", "isSatisfiedBy", "", "isSatisfiedBy-4WqzIAM", "(JJ)Z", "offset", "horizontal", "vertical", "offset-NN6Ew-U", "(JII)J", "ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ConstraintsKt {
    private static final long FocusMask = 3;
    private static final int Infinity = Integer.MAX_VALUE;
    private static final int MaxAllowedForMaxFocusBits = 8190;
    private static final int MaxAllowedForMaxNonFocusBits = 262142;
    private static final int MaxAllowedForMinFocusBits = 32766;
    private static final int MaxAllowedForMinNonFocusBits = 65534;
    private static final int MaxFocusBits = 18;
    private static final int MaxFocusHeight = 0;
    private static final int MaxFocusMask = 262143;
    private static final int MaxFocusWidth = 3;
    private static final int MaxNonFocusBits = 13;
    private static final int MaxNonFocusMask = 8191;
    private static final int MinFocusBits = 16;
    private static final int MinFocusHeight = 1;
    private static final int MinFocusMask = 65535;
    private static final int MinFocusWidth = 2;
    private static final int MinNonFocusBits = 15;
    private static final int MinNonFocusMask = 32767;

    public static final long Constraints(int r5, int r6, int r7, int r8) {
            r0 = 1
            r1 = 0
            if (r6 < r5) goto L6
            r2 = r0
            goto L7
        L6:
            r2 = r1
        L7:
            r3 = 41
            if (r2 != 0) goto L2b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "maxWidth("
            r2.<init>(r4)
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r4 = ") must be >= than minWidth("
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r2)
        L2b:
            if (r8 < r7) goto L2f
            r2 = r0
            goto L30
        L2f:
            r2 = r1
        L30:
            if (r2 != 0) goto L52
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "maxHeight("
            r2.<init>(r4)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r4 = ") must be >= than minHeight("
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.StringBuilder r2 = r2.append(r7)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r2)
        L52:
            if (r5 < 0) goto L57
            if (r7 < 0) goto L57
            goto L58
        L57:
            r0 = r1
        L58:
            if (r0 != 0) goto L7c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "minWidth("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r5)
            java.lang.String r1 = ") and minHeight("
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.StringBuilder r0 = r0.append(r7)
            java.lang.String r1 = ") must be >= 0"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalArgumentException(r0)
        L7c:
            long r5 = createConstraints(r5, r6, r7, r8)
            return r5
    }

    public static /* synthetic */ long Constraints$default(int r2, int r3, int r4, int r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r7 == 0) goto Le
            r3 = r1
        Le:
            r7 = r6 & 4
            if (r7 == 0) goto L13
            r4 = r0
        L13:
            r6 = r6 & 8
            if (r6 == 0) goto L18
            r5 = r1
        L18:
            long r2 = Constraints(r2, r3, r4, r5)
            return r2
    }

    public static final /* synthetic */ int access$maxAllowedForSize(int r0) {
            int r0 = maxAllowedForSize(r0)
            return r0
    }

    private static final int addMaxWithMinimum(int r1, int r2) {
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r1 != r0) goto L6
            goto Lc
        L6:
            int r1 = r1 + r2
            r2 = 0
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r2)
        Lc:
            return r1
    }

    private static final int bitsNeedForSizeUnchecked(int r1) {
            r0 = 8191(0x1fff, float:1.1478E-41)
            if (r1 >= r0) goto L7
            r1 = 13
            goto L20
        L7:
            r0 = 32767(0x7fff, float:4.5916E-41)
            if (r1 >= r0) goto Le
            r1 = 15
            goto L20
        Le:
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r1 >= r0) goto L16
            r1 = 16
            goto L20
        L16:
            r0 = 262143(0x3ffff, float:3.6734E-40)
            if (r1 >= r0) goto L1e
            r1 = 18
            goto L20
        L1e:
            r1 = 255(0xff, float:3.57E-43)
        L20:
            return r1
    }

    /* renamed from: constrain-4WqzIAM  reason: not valid java name */
    public static final long m6266constrain4WqzIAM(long r3, long r5) {
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r3)
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r3)
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            int r6 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r3)
            int r3 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r3)
            int r3 = kotlin.ranges.RangesKt.coerceIn(r5, r6, r3)
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r3)
            return r3
    }

    /* renamed from: constrain-N9IONVI  reason: not valid java name */
    public static final long m6267constrainN9IONVI(long r5, long r7) {
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r7)
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r5)
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r5)
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r7)
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r5)
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r5)
            int r1 = kotlin.ranges.RangesKt.coerceIn(r1, r2, r3)
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r7)
            int r3 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r5)
            int r4 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r5)
            int r2 = kotlin.ranges.RangesKt.coerceIn(r2, r3, r4)
            int r7 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r7)
            int r8 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r5)
            int r5 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r5)
            int r5 = kotlin.ranges.RangesKt.coerceIn(r7, r8, r5)
            long r5 = Constraints(r0, r1, r2, r5)
            return r5
    }

    /* renamed from: constrainHeight-K40F9xA  reason: not valid java name */
    public static final int m6268constrainHeightK40F9xA(long r1, int r3) {
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r1)
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r1)
            int r1 = kotlin.ranges.RangesKt.coerceIn(r3, r0, r1)
            return r1
    }

    /* renamed from: constrainWidth-K40F9xA  reason: not valid java name */
    public static final int m6269constrainWidthK40F9xA(long r1, int r3) {
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r1)
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r1)
            int r1 = kotlin.ranges.RangesKt.coerceIn(r3, r0, r1)
            return r1
    }

    public static final long createConstraints(int r8, int r9, int r10, int r11) {
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r11 != r0) goto L7
            r1 = r10
            goto L8
        L7:
            r1 = r11
        L8:
            int r2 = bitsNeedForSizeUnchecked(r1)
            if (r9 != r0) goto L10
            r0 = r8
            goto L11
        L10:
            r0 = r9
        L11:
            int r3 = bitsNeedForSizeUnchecked(r0)
            int r2 = r2 + r3
            r4 = 31
            if (r2 <= r4) goto L1d
            invalidConstraint(r0, r1)
        L1d:
            r0 = 1
            int r9 = r9 + r0
            int r1 = r9 >> 31
            int r1 = ~r1
            r9 = r9 & r1
            int r11 = r11 + r0
            int r1 = r11 >> 31
            int r1 = ~r1
            r11 = r11 & r1
            r1 = 13
            r2 = 3
            r4 = 0
            r5 = 2
            if (r3 == r1) goto L41
            r1 = 18
            if (r3 == r1) goto L40
            r1 = 15
            if (r3 == r1) goto L3e
            r1 = 16
            if (r3 == r1) goto L3c
            goto L41
        L3c:
            r4 = r5
            goto L41
        L3e:
            r4 = r0
            goto L41
        L40:
            r4 = r2
        L41:
            r1 = r4 & 1
            int r1 = r1 << r0
            r3 = r4 & 2
            int r0 = r3 >> 1
            int r0 = r0 * r2
            int r1 = r1 + r0
            int r0 = r1 + 15
            int r1 = r1 + 46
            long r2 = (long) r4
            long r6 = (long) r8
            long r4 = r6 << r5
            long r2 = r2 | r4
            long r8 = (long) r9
            r4 = 33
            long r8 = r8 << r4
            long r8 = r8 | r2
            long r2 = (long) r10
            long r2 = r2 << r0
            long r8 = r8 | r2
            long r10 = (long) r11
            long r10 = r10 << r1
            long r8 = r8 | r10
            long r8 = androidx.compose.ui.unit.Constraints.m6241constructorimpl(r8)
            return r8
    }

    private static final int heightMask(int r1) {
            int r1 = 18 - r1
            r0 = 1
            int r1 = r0 << r1
            int r1 = r1 - r0
            return r1
    }

    private static final int indexToBitOffset(int r1) {
            r0 = r1 & 1
            int r0 = r0 << 1
            r1 = r1 & 2
            int r1 = r1 >> 1
            int r1 = r1 * 3
            int r0 = r0 + r1
            return r0
    }

    private static final void invalidConstraint(int r3, int r4) {
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Can't represent a width of "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = " and height of "
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = " in Constraints"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private static final java.lang.Void invalidSize(int r3) {
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Can't represent a size of "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r1 = " in Constraints"
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    /* renamed from: isSatisfiedBy-4WqzIAM  reason: not valid java name */
    public static final boolean m6270isSatisfiedBy4WqzIAM(long r3, long r5) {
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r3)
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r3)
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            if (r0 > r2) goto L22
            if (r2 > r1) goto L22
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r3)
            int r3 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r3)
            int r4 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            if (r0 > r4) goto L22
            if (r4 > r3) goto L22
            r3 = 1
            goto L23
        L22:
            r3 = 0
        L23:
            return r3
    }

    private static final int maxAllowedForSize(int r1) {
            r0 = 8191(0x1fff, float:1.1478E-41)
            if (r1 >= r0) goto L8
            r1 = 262142(0x3fffe, float:3.67339E-40)
            goto L1f
        L8:
            r0 = 32767(0x7fff, float:4.5916E-41)
            if (r1 >= r0) goto L10
            r1 = 65534(0xfffe, float:9.1833E-41)
            goto L1f
        L10:
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r1 >= r0) goto L18
            r1 = 32766(0x7ffe, float:4.5915E-41)
            goto L1f
        L18:
            r0 = 262143(0x3ffff, float:3.6734E-40)
            if (r1 >= r0) goto L20
            r1 = 8190(0x1ffe, float:1.1477E-41)
        L1f:
            return r1
        L20:
            invalidSize(r1)
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    private static final int minHeightOffsets(int r0) {
            int r0 = r0 + 15
            return r0
    }

    /* renamed from: offset-NN6Ew-U  reason: not valid java name */
    public static final long m6271offsetNN6EwU(long r3, int r5, int r6) {
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r3)
            int r0 = r0 + r5
            r1 = 0
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r3)
            int r5 = addMaxWithMinimum(r2, r5)
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r3)
            int r2 = r2 + r6
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r1)
            int r3 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r3)
            int r3 = addMaxWithMinimum(r3, r6)
            long r3 = Constraints(r0, r5, r1, r3)
            return r3
    }

    /* renamed from: offset-NN6Ew-U$default  reason: not valid java name */
    public static /* synthetic */ long m6272offsetNN6EwU$default(long r1, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            long r1 = m6271offsetNN6EwU(r1, r3, r4)
            return r1
    }

    private static final int widthMask(int r1) {
            int r1 = r1 + 13
            r0 = 1
            int r1 = r0 << r1
            int r1 = r1 - r0
            return r1
    }
}
