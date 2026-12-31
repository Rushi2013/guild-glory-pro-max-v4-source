package androidx.compose.foundation.text.modifiers;
/* compiled from: MultiParagraphLayoutCache.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u0010¢\u0006\u0002\u0010\u0013J\u0016\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\u001eJ\"\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00100\u001a\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00106J \u00107\u001a\u00020\u000b2\u0006\u00103\u001a\u0002042\u0006\u00100\u001a\u00020\u001eø\u0001\u0000¢\u0006\u0004\b8\u00109J\b\u0010:\u001a\u00020;H\u0002J\u000e\u0010<\u001a\u00020\r2\u0006\u00100\u001a\u00020\u001eJ\u001a\u0010=\u001a\u00020\r2\u0006\u00103\u001a\u000204H\u0002ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\u000e\u0010@\u001a\u00020\r2\u0006\u00100\u001a\u00020\u001eJ\u0010\u0010A\u001a\u00020+2\u0006\u00100\u001a\u00020\u001eH\u0002J*\u0010,\u001a\u00020#2\u0006\u00100\u001a\u00020\u001e2\u0006\u0010B\u001a\u0002042\u0006\u0010C\u001a\u000202H\u0002ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ^\u0010F\u001a\u00020;2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u0010ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ(\u0010I\u001a\u00020\u000b*\u0004\u0018\u00010#2\u0006\u00103\u001a\u0002042\u0006\u00100\u001a\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\bJ\u0010KR\u000e\u0010\u0014\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u00020 X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010$\u001a\u0004\u0018\u00010#8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\tX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010,\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b-\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006L"}, d2 = {"Landroidx/compose/foundation/text/modifiers/MultiParagraphLayoutCache;", "", "text", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILjava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "cachedIntrinsicHeight", "cachedIntrinsicHeightInputWidth", "value", "Landroidx/compose/ui/unit/Density;", "density", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "setDensity$foundation_release", "(Landroidx/compose/ui/unit/Density;)V", "intrinsicsLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "lastDensity", "Landroidx/compose/foundation/text/modifiers/InlineDensity;", "J", "layoutCache", "Landroidx/compose/ui/text/TextLayoutResult;", "layoutOrNull", "getLayoutOrNull", "()Landroidx/compose/ui/text/TextLayoutResult;", "mMinLinesConstrainer", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "I", "paragraphIntrinsics", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "textLayoutResult", "getTextLayoutResult", "intrinsicHeight", "width", "layoutDirection", "layoutText", "Landroidx/compose/ui/text/MultiParagraph;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "layoutText-K40F9xA", "(JLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/MultiParagraph;", "layoutWithConstraints", "layoutWithConstraints-K40F9xA", "(JLandroidx/compose/ui/unit/LayoutDirection;)Z", "markDirty", "", "maxIntrinsicWidth", "maxWidth", "maxWidth-BRTryo0", "(J)I", "minIntrinsicWidth", "setLayoutDirection", "finalConstraints", "multiParagraph", "textLayoutResult-VKLhPVY", "(Landroidx/compose/ui/unit/LayoutDirection;JLandroidx/compose/ui/text/MultiParagraph;)Landroidx/compose/ui/text/TextLayoutResult;", "update", "update-ZNqEYIc", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILjava/util/List;)V", "newLayoutWillBeDifferent", "newLayoutWillBeDifferent-VKLhPVY", "(Landroidx/compose/ui/text/TextLayoutResult;JLandroidx/compose/ui/unit/LayoutDirection;)Z", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MultiParagraphLayoutCache {
    public static final int $stable = 8;
    private int cachedIntrinsicHeight;
    private int cachedIntrinsicHeightInputWidth;
    private androidx.compose.ui.unit.Density density;
    private androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private androidx.compose.ui.unit.LayoutDirection intrinsicsLayoutDirection;
    private long lastDensity;
    private androidx.compose.ui.text.TextLayoutResult layoutCache;
    private androidx.compose.foundation.text.modifiers.MinLinesConstrainer mMinLinesConstrainer;
    private int maxLines;
    private int minLines;
    private int overflow;
    private androidx.compose.ui.text.MultiParagraphIntrinsics paragraphIntrinsics;
    private java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> placeholders;
    private boolean softWrap;
    private androidx.compose.ui.text.TextStyle style;
    private androidx.compose.ui.text.AnnotatedString text;

    static {
            return
    }

    private MultiParagraphLayoutCache(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r8) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.style = r2
            r0.fontFamilyResolver = r3
            r0.overflow = r4
            r0.softWrap = r5
            r0.maxLines = r6
            r0.minLines = r7
            r0.placeholders = r8
            androidx.compose.foundation.text.modifiers.InlineDensity$Companion r1 = androidx.compose.foundation.text.modifiers.InlineDensity.Companion
            long r1 = r1.m1298getUnspecifiedL26CHvs()
            r0.lastDensity = r1
            r1 = -1
            r0.cachedIntrinsicHeightInputWidth = r1
            r0.cachedIntrinsicHeight = r1
            return
    }

    public /* synthetic */ MultiParagraphLayoutCache(androidx.compose.ui.text.AnnotatedString r13, androidx.compose.ui.text.TextStyle r14, androidx.compose.ui.text.font.FontFamily.Resolver r15, int r16, boolean r17, int r18, int r19, java.util.List r20, int r21, kotlin.jvm.internal.DefaultConstructorMarker r22) {
            r12 = this;
            r0 = r21
            r1 = r0 & 8
            if (r1 == 0) goto Le
            androidx.compose.ui.text.style.TextOverflow$Companion r1 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r1 = r1.m6237getClipgIe3tQ8()
            r6 = r1
            goto L10
        Le:
            r6 = r16
        L10:
            r1 = r0 & 16
            r2 = 1
            if (r1 == 0) goto L17
            r7 = r2
            goto L19
        L17:
            r7 = r17
        L19:
            r1 = r0 & 32
            if (r1 == 0) goto L22
            r1 = 2147483647(0x7fffffff, float:NaN)
            r8 = r1
            goto L24
        L22:
            r8 = r18
        L24:
            r1 = r0 & 64
            if (r1 == 0) goto L2a
            r9 = r2
            goto L2c
        L2a:
            r9 = r19
        L2c:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L33
            r0 = 0
            r10 = r0
            goto L35
        L33:
            r10 = r20
        L35:
            r11 = 0
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public /* synthetic */ MultiParagraphLayoutCache(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, java.util.List r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    /* renamed from: layoutText-K40F9xA  reason: not valid java name */
    private final androidx.compose.ui.text.MultiParagraph m1304layoutTextK40F9xA(long r8, androidx.compose.ui.unit.LayoutDirection r10) {
            r7 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r1 = r7.setLayoutDirection(r10)
            androidx.compose.ui.text.MultiParagraph r10 = new androidx.compose.ui.text.MultiParagraph
            boolean r0 = r7.softWrap
            int r2 = r7.overflow
            float r3 = r1.getMaxIntrinsicWidth()
            long r2 = androidx.compose.foundation.text.modifiers.LayoutUtilsKt.m1299finalConstraintstfFHcEY(r8, r0, r2, r3)
            boolean r8 = r7.softWrap
            int r9 = r7.overflow
            int r0 = r7.maxLines
            int r4 = androidx.compose.foundation.text.modifiers.LayoutUtilsKt.m1300finalMaxLinesxdlQI24(r8, r9, r0)
            int r8 = r7.overflow
            androidx.compose.ui.text.style.TextOverflow$Companion r9 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r9 = r9.m6238getEllipsisgIe3tQ8()
            boolean r5 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r8, r9)
            r6 = 0
            r0 = r10
            r0.<init>(r1, r2, r4, r5, r6)
            return r10
    }

    private final void markDirty() {
            r1 = this;
            r0 = 0
            r1.paragraphIntrinsics = r0
            r1.layoutCache = r0
            r0 = -1
            r1.cachedIntrinsicHeight = r0
            r1.cachedIntrinsicHeightInputWidth = r0
            return
    }

    /* renamed from: maxWidth-BRTryo0  reason: not valid java name */
    private final int m1305maxWidthBRTryo0(long r4) {
            r3 = this;
            boolean r0 = r3.softWrap
            int r1 = r3.overflow
            androidx.compose.ui.text.MultiParagraphIntrinsics r2 = r3.paragraphIntrinsics
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            float r2 = r2.getMaxIntrinsicWidth()
            int r4 = androidx.compose.foundation.text.modifiers.LayoutUtilsKt.m1301finalMaxWidthtfFHcEY(r4, r0, r1, r2)
            return r4
    }

    /* renamed from: newLayoutWillBeDifferent-VKLhPVY  reason: not valid java name */
    private final boolean m1306newLayoutWillBeDifferentVKLhPVY(androidx.compose.ui.text.TextLayoutResult r5, long r6, androidx.compose.ui.unit.LayoutDirection r8) {
            r4 = this;
            r0 = 1
            if (r5 != 0) goto L4
            return r0
        L4:
            androidx.compose.ui.text.MultiParagraph r1 = r5.getMultiParagraph()
            androidx.compose.ui.text.MultiParagraphIntrinsics r1 = r1.getIntrinsics()
            boolean r1 = r1.getHasStaleResolvedFonts()
            if (r1 == 0) goto L13
            return r0
        L13:
            androidx.compose.ui.text.TextLayoutInput r1 = r5.getLayoutInput()
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            if (r8 == r1) goto L1e
            return r0
        L1e:
            androidx.compose.ui.text.TextLayoutInput r8 = r5.getLayoutInput()
            long r1 = r8.m5752getConstraintsmsEJaDk()
            boolean r8 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r6, r1)
            r1 = 0
            if (r8 == 0) goto L2e
            return r1
        L2e:
            int r8 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r6)
            androidx.compose.ui.text.TextLayoutInput r2 = r5.getLayoutInput()
            long r2 = r2.m5752getConstraintsmsEJaDk()
            int r2 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r2)
            if (r8 == r2) goto L41
            return r0
        L41:
            int r6 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r6)
            float r6 = (float) r6
            androidx.compose.ui.text.MultiParagraph r7 = r5.getMultiParagraph()
            float r7 = r7.getHeight()
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 < 0) goto L5e
            androidx.compose.ui.text.MultiParagraph r5 = r5.getMultiParagraph()
            boolean r5 = r5.getDidExceedMaxLines()
            if (r5 == 0) goto L5d
            goto L5e
        L5d:
            return r1
        L5e:
            return r0
    }

    private final androidx.compose.ui.text.MultiParagraphIntrinsics setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r9) {
            r8 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = r8.paragraphIntrinsics
            if (r0 == 0) goto Le
            androidx.compose.ui.unit.LayoutDirection r1 = r8.intrinsicsLayoutDirection
            if (r9 != r1) goto Le
            boolean r1 = r0.getHasStaleResolvedFonts()
            if (r1 == 0) goto L2e
        Le:
            r8.intrinsicsLayoutDirection = r9
            androidx.compose.ui.text.AnnotatedString r3 = r8.text
            androidx.compose.ui.text.TextStyle r0 = r8.style
            androidx.compose.ui.text.TextStyle r4 = androidx.compose.ui.text.TextStyleKt.resolveDefaults(r0, r9)
            androidx.compose.ui.unit.Density r6 = r8.density
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            androidx.compose.ui.text.font.FontFamily$Resolver r7 = r8.fontFamilyResolver
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r9 = r8.placeholders
            if (r9 != 0) goto L27
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L27:
            r5 = r9
            androidx.compose.ui.text.MultiParagraphIntrinsics r0 = new androidx.compose.ui.text.MultiParagraphIntrinsics
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
        L2e:
            r8.paragraphIntrinsics = r0
            return r0
    }

    /* renamed from: textLayoutResult-VKLhPVY  reason: not valid java name */
    private final androidx.compose.ui.text.TextLayoutResult m1307textLayoutResultVKLhPVY(androidx.compose.ui.unit.LayoutDirection r23, long r24, androidx.compose.ui.text.MultiParagraph r26) {
            r22 = this;
            r0 = r22
            androidx.compose.ui.text.MultiParagraphIntrinsics r1 = r26.getIntrinsics()
            float r1 = r1.getMaxIntrinsicWidth()
            float r2 = r26.getWidth()
            float r1 = java.lang.Math.min(r1, r2)
            androidx.compose.ui.text.TextLayoutResult r8 = new androidx.compose.ui.text.TextLayoutResult
            androidx.compose.ui.text.TextLayoutInput r3 = new androidx.compose.ui.text.TextLayoutInput
            androidx.compose.ui.text.AnnotatedString r10 = r0.text
            androidx.compose.ui.text.TextStyle r11 = r0.style
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r2 = r0.placeholders
            if (r2 != 0) goto L22
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
        L22:
            r12 = r2
            int r13 = r0.maxLines
            boolean r14 = r0.softWrap
            int r15 = r0.overflow
            androidx.compose.ui.unit.Density r2 = r0.density
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            androidx.compose.ui.text.font.FontFamily$Resolver r4 = r0.fontFamilyResolver
            r21 = 0
            r9 = r3
            r16 = r2
            r17 = r23
            r18 = r4
            r19 = r24
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r21)
            int r1 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r1)
            float r2 = r26.getHeight()
            int r2 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r2)
            long r1 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r2)
            r4 = r24
            long r5 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r4, r1)
            r7 = 0
            r2 = r8
            r4 = r26
            r2.<init>(r3, r4, r5, r7)
            return r8
    }

    public final androidx.compose.ui.unit.Density getDensity$foundation_release() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final androidx.compose.ui.text.TextLayoutResult getLayoutOrNull() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.layoutCache
            return r0
    }

    public final androidx.compose.ui.text.TextLayoutResult getTextLayoutResult() {
            r2 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r2.layoutCache
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "You must call layoutWithConstraints first"
            r0.<init>(r1)
            throw r0
    }

    public final int intrinsicHeight(int r4, androidx.compose.ui.unit.LayoutDirection r5) {
            r3 = this;
            int r0 = r3.cachedIntrinsicHeightInputWidth
            int r1 = r3.cachedIntrinsicHeight
            if (r4 != r0) goto La
            r2 = -1
            if (r0 == r2) goto La
            return r1
        La:
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r1, r4, r1, r0)
            androidx.compose.ui.text.MultiParagraph r5 = r3.m1304layoutTextK40F9xA(r0, r5)
            float r5 = r5.getHeight()
            int r5 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r5)
            r3.cachedIntrinsicHeightInputWidth = r4
            r3.cachedIntrinsicHeight = r5
            return r5
    }

    /* renamed from: layoutWithConstraints-K40F9xA  reason: not valid java name */
    public final boolean m1308layoutWithConstraintsK40F9xA(long r9, androidx.compose.ui.unit.LayoutDirection r11) {
            r8 = this;
            int r0 = r8.minLines
            r1 = 1
            if (r0 <= r1) goto L1f
            androidx.compose.foundation.text.modifiers.MinLinesConstrainer$Companion r2 = androidx.compose.foundation.text.modifiers.MinLinesConstrainer.Companion
            androidx.compose.foundation.text.modifiers.MinLinesConstrainer r3 = r8.mMinLinesConstrainer
            androidx.compose.ui.text.TextStyle r5 = r8.style
            androidx.compose.ui.unit.Density r6 = r8.density
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            androidx.compose.ui.text.font.FontFamily$Resolver r7 = r8.fontFamilyResolver
            r4 = r11
            androidx.compose.foundation.text.modifiers.MinLinesConstrainer r0 = r2.from(r3, r4, r5, r6, r7)
            r8.mMinLinesConstrainer = r0
            int r2 = r8.minLines
            long r9 = r0.m1302coerceMinLinesOh53vG4$foundation_release(r9, r2)
        L1f:
            androidx.compose.ui.text.TextLayoutResult r0 = r8.layoutCache
            boolean r0 = r8.m1306newLayoutWillBeDifferentVKLhPVY(r0, r9, r11)
            if (r0 != 0) goto L4c
            androidx.compose.ui.text.TextLayoutResult r0 = r8.layoutCache
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.text.TextLayoutInput r0 = r0.getLayoutInput()
            long r2 = r0.m5752getConstraintsmsEJaDk()
            boolean r0 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r9, r2)
            if (r0 == 0) goto L3c
            r9 = 0
            return r9
        L3c:
            androidx.compose.ui.text.TextLayoutResult r0 = r8.layoutCache
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.text.MultiParagraph r0 = r0.getMultiParagraph()
            androidx.compose.ui.text.TextLayoutResult r9 = r8.m1307textLayoutResultVKLhPVY(r11, r9, r0)
            r8.layoutCache = r9
            return r1
        L4c:
            androidx.compose.ui.text.MultiParagraph r0 = r8.m1304layoutTextK40F9xA(r9, r11)
            androidx.compose.ui.text.TextLayoutResult r9 = r8.m1307textLayoutResultVKLhPVY(r11, r9, r0)
            r8.layoutCache = r9
            return r1
    }

    public final int maxIntrinsicWidth(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r1 = r0.setLayoutDirection(r1)
            float r1 = r1.getMaxIntrinsicWidth()
            int r1 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r1)
            return r1
    }

    public final int minIntrinsicWidth(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            androidx.compose.ui.text.MultiParagraphIntrinsics r1 = r0.setLayoutDirection(r1)
            float r1 = r1.getMinIntrinsicWidth()
            int r1 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r1)
            return r1
    }

    public final void setDensity$foundation_release(androidx.compose.ui.unit.Density r6) {
            r5 = this;
            androidx.compose.ui.unit.Density r0 = r5.density
            if (r6 == 0) goto L9
            long r1 = androidx.compose.foundation.text.modifiers.InlineDensity.m1290constructorimpl(r6)
            goto Lf
        L9:
            androidx.compose.foundation.text.modifiers.InlineDensity$Companion r1 = androidx.compose.foundation.text.modifiers.InlineDensity.Companion
            long r1 = r1.m1298getUnspecifiedL26CHvs()
        Lf:
            if (r0 != 0) goto L16
            r5.density = r6
            r5.lastDensity = r1
            return
        L16:
            if (r6 == 0) goto L20
            long r3 = r5.lastDensity
            boolean r0 = androidx.compose.foundation.text.modifiers.InlineDensity.m1292equalsimpl0(r3, r1)
            if (r0 != 0) goto L27
        L20:
            r5.density = r6
            r5.lastDensity = r1
            r5.markDirty()
        L27:
            return
    }

    /* renamed from: update-ZNqEYIc  reason: not valid java name */
    public final void m1309updateZNqEYIc(androidx.compose.ui.text.AnnotatedString r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r8) {
            r0 = this;
            r0.text = r1
            r0.style = r2
            r0.fontFamilyResolver = r3
            r0.overflow = r4
            r0.softWrap = r5
            r0.maxLines = r6
            r0.minLines = r7
            r0.placeholders = r8
            r0.markDirty()
            return
    }
}
