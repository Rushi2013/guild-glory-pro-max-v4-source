package androidx.compose.foundation.text.modifiers;
/* compiled from: ParagraphLayoutCache.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0002\u0010\u000fJ\u0016\u0010:\u001a\u00020\r2\u0006\u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u001fJ\"\u0010=\u001a\u0002012\u0006\u0010>\u001a\u0002092\u0006\u0010<\u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@J \u0010A\u001a\u00020\u000b2\u0006\u0010>\u001a\u0002092\u0006\u0010<\u001a\u00020\u001fø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\b\u0010D\u001a\u00020,H\u0002J\u000e\u0010E\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u001fJ\u000e\u0010F\u001a\u00020\r2\u0006\u0010<\u001a\u00020\u001fJ\"\u0010G\u001a\u00020\u000b2\u0006\u0010>\u001a\u0002092\u0006\u0010<\u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\bH\u0010CJ\u0010\u0010I\u001a\u0002072\u0006\u0010<\u001a\u00020\u001fH\u0002J\u0010\u0010J\u001a\u0004\u0018\u00010K2\u0006\u0010\u0004\u001a\u00020\u0005J\b\u0010L\u001a\u00020\u0003H\u0016JH\u0010M\u001a\u00020,2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\bN\u0010OR\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\u00020!X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\"R\"\u0010#\u001a\u00020$X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\u00020,8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0016\u0010\b\u001a\u00020\tX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010/R\u001c\u00100\u001a\u0004\u0018\u000101X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0010\u00106\u001a\u0004\u0018\u000107X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00108\u001a\u000209X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\"R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006P"}, d2 = {"Landroidx/compose/foundation/text/modifiers/ParagraphLayoutCache;", "", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "overflow", "Landroidx/compose/ui/text/style/TextOverflow;", "softWrap", "", "maxLines", "", "minLines", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "cachedIntrinsicHeight", "cachedIntrinsicHeightInputWidth", "value", "Landroidx/compose/ui/unit/Density;", "density", "getDensity$foundation_release", "()Landroidx/compose/ui/unit/Density;", "setDensity$foundation_release", "(Landroidx/compose/ui/unit/Density;)V", "didOverflow", "getDidOverflow$foundation_release", "()Z", "setDidOverflow$foundation_release", "(Z)V", "intrinsicsLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "lastDensity", "Landroidx/compose/foundation/text/modifiers/InlineDensity;", "J", "layoutSize", "Landroidx/compose/ui/unit/IntSize;", "getLayoutSize-YbymL2g$foundation_release", "()J", "setLayoutSize-ozmzZPI$foundation_release", "(J)V", "mMinLinesConstrainer", "Landroidx/compose/foundation/text/modifiers/MinLinesConstrainer;", "observeFontChanges", "", "getObserveFontChanges$foundation_release", "()Lkotlin/Unit;", "I", "paragraph", "Landroidx/compose/ui/text/Paragraph;", "getParagraph$foundation_release", "()Landroidx/compose/ui/text/Paragraph;", "setParagraph$foundation_release", "(Landroidx/compose/ui/text/Paragraph;)V", "paragraphIntrinsics", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "prevConstraints", "Landroidx/compose/ui/unit/Constraints;", "intrinsicHeight", "width", "layoutDirection", "layoutText", "constraints", "layoutText-K40F9xA", "(JLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/Paragraph;", "layoutWithConstraints", "layoutWithConstraints-K40F9xA", "(JLandroidx/compose/ui/unit/LayoutDirection;)Z", "markDirty", "maxIntrinsicWidth", "minIntrinsicWidth", "newLayoutWillBeDifferent", "newLayoutWillBeDifferent-K40F9xA", "setLayoutDirection", "slowCreateTextLayoutResultOrNull", "Landroidx/compose/ui/text/TextLayoutResult;", "toString", "update", "update-L6sJoHM", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/font/FontFamily$Resolver;IZII)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ParagraphLayoutCache {
    public static final int $stable = 8;
    private int cachedIntrinsicHeight;
    private int cachedIntrinsicHeightInputWidth;
    private androidx.compose.ui.unit.Density density;
    private boolean didOverflow;
    private androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
    private androidx.compose.ui.unit.LayoutDirection intrinsicsLayoutDirection;
    private long lastDensity;
    private long layoutSize;
    private androidx.compose.foundation.text.modifiers.MinLinesConstrainer mMinLinesConstrainer;
    private int maxLines;
    private int minLines;
    private int overflow;
    private androidx.compose.ui.text.Paragraph paragraph;
    private androidx.compose.ui.text.ParagraphIntrinsics paragraphIntrinsics;
    private long prevConstraints;
    private boolean softWrap;
    private androidx.compose.ui.text.TextStyle style;
    private java.lang.String text;

    static {
            return
    }

    private ParagraphLayoutCache(java.lang.String r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.style = r2
            r0.fontFamilyResolver = r3
            r0.overflow = r4
            r0.softWrap = r5
            r0.maxLines = r6
            r0.minLines = r7
            androidx.compose.foundation.text.modifiers.InlineDensity$Companion r1 = androidx.compose.foundation.text.modifiers.InlineDensity.Companion
            long r1 = r1.m1298getUnspecifiedL26CHvs()
            r0.lastDensity = r1
            r1 = 0
            long r2 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r1)
            r0.layoutSize = r2
            androidx.compose.ui.unit.Constraints$Companion r2 = androidx.compose.ui.unit.Constraints.Companion
            long r1 = r2.m6262fixedJhjzzOo(r1, r1)
            r0.prevConstraints = r1
            r1 = -1
            r0.cachedIntrinsicHeightInputWidth = r1
            r0.cachedIntrinsicHeight = r1
            return
    }

    public /* synthetic */ ParagraphLayoutCache(java.lang.String r11, androidx.compose.ui.text.TextStyle r12, androidx.compose.ui.text.font.FontFamily.Resolver r13, int r14, boolean r15, int r16, int r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            r10 = this;
            r0 = r18 & 8
            if (r0 == 0) goto Lc
            androidx.compose.ui.text.style.TextOverflow$Companion r0 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r0 = r0.m6237getClipgIe3tQ8()
            r5 = r0
            goto Ld
        Lc:
            r5 = r14
        Ld:
            r0 = r18 & 16
            r1 = 1
            if (r0 == 0) goto L14
            r6 = r1
            goto L15
        L14:
            r6 = r15
        L15:
            r0 = r18 & 32
            if (r0 == 0) goto L1e
            r0 = 2147483647(0x7fffffff, float:NaN)
            r7 = r0
            goto L20
        L1e:
            r7 = r16
        L20:
            r0 = r18 & 64
            if (r0 == 0) goto L26
            r8 = r1
            goto L28
        L26:
            r8 = r17
        L28:
            r9 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ ParagraphLayoutCache(java.lang.String r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    /* renamed from: layoutText-K40F9xA  reason: not valid java name */
    private final androidx.compose.ui.text.Paragraph m1310layoutTextK40F9xA(long r4, androidx.compose.ui.unit.LayoutDirection r6) {
            r3 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r6 = r3.setLayoutDirection(r6)
            boolean r0 = r3.softWrap
            int r1 = r3.overflow
            float r2 = r6.getMaxIntrinsicWidth()
            long r4 = androidx.compose.foundation.text.modifiers.LayoutUtilsKt.m1299finalConstraintstfFHcEY(r4, r0, r1, r2)
            boolean r0 = r3.softWrap
            int r1 = r3.overflow
            int r2 = r3.maxLines
            int r0 = androidx.compose.foundation.text.modifiers.LayoutUtilsKt.m1300finalMaxLinesxdlQI24(r0, r1, r2)
            int r1 = r3.overflow
            androidx.compose.ui.text.style.TextOverflow$Companion r2 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r2 = r2.m6238getEllipsisgIe3tQ8()
            boolean r1 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r1, r2)
            androidx.compose.ui.text.Paragraph r4 = androidx.compose.ui.text.ParagraphKt.m5668Paragraph_EkL_Y(r6, r4, r0, r1)
            return r4
    }

    private final void markDirty() {
            r4 = this;
            r0 = 0
            r4.paragraph = r0
            r4.paragraphIntrinsics = r0
            r4.intrinsicsLayoutDirection = r0
            r0 = -1
            r4.cachedIntrinsicHeightInputWidth = r0
            r4.cachedIntrinsicHeight = r0
            androidx.compose.ui.unit.Constraints$Companion r0 = androidx.compose.ui.unit.Constraints.Companion
            r1 = 0
            long r2 = r0.m6262fixedJhjzzOo(r1, r1)
            r4.prevConstraints = r2
            long r2 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r1)
            r4.layoutSize = r2
            r4.didOverflow = r1
            return
    }

    /* renamed from: newLayoutWillBeDifferent-K40F9xA  reason: not valid java name */
    private final boolean m1311newLayoutWillBeDifferentK40F9xA(long r6, androidx.compose.ui.unit.LayoutDirection r8) {
            r5 = this;
            androidx.compose.ui.text.Paragraph r0 = r5.paragraph
            r1 = 1
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.text.ParagraphIntrinsics r2 = r5.paragraphIntrinsics
            if (r2 != 0) goto Lb
            return r1
        Lb:
            boolean r2 = r2.getHasStaleResolvedFonts()
            if (r2 == 0) goto L12
            return r1
        L12:
            androidx.compose.ui.unit.LayoutDirection r2 = r5.intrinsicsLayoutDirection
            if (r8 == r2) goto L17
            return r1
        L17:
            long r2 = r5.prevConstraints
            boolean r8 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r6, r2)
            r2 = 0
            if (r8 == 0) goto L21
            return r2
        L21:
            int r8 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r6)
            long r3 = r5.prevConstraints
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r3)
            if (r8 == r3) goto L2e
            return r1
        L2e:
            int r6 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r6)
            float r6 = (float) r6
            float r7 = r0.getHeight()
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 < 0) goto L43
            boolean r6 = r0.getDidExceedMaxLines()
            if (r6 == 0) goto L42
            goto L43
        L42:
            return r2
        L43:
            return r1
    }

    private final androidx.compose.ui.text.ParagraphIntrinsics setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r11) {
            r10 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r0 = r10.paragraphIntrinsics
            if (r0 == 0) goto Le
            androidx.compose.ui.unit.LayoutDirection r1 = r10.intrinsicsLayoutDirection
            if (r11 != r1) goto Le
            boolean r1 = r0.getHasStaleResolvedFonts()
            if (r1 == 0) goto L28
        Le:
            r10.intrinsicsLayoutDirection = r11
            java.lang.String r2 = r10.text
            androidx.compose.ui.text.TextStyle r0 = r10.style
            androidx.compose.ui.text.TextStyle r3 = androidx.compose.ui.text.TextStyleKt.resolveDefaults(r0, r11)
            androidx.compose.ui.unit.Density r6 = r10.density
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            androidx.compose.ui.text.font.FontFamily$Resolver r7 = r10.fontFamilyResolver
            r8 = 12
            r9 = 0
            r4 = 0
            r5 = 0
            androidx.compose.ui.text.ParagraphIntrinsics r0 = androidx.compose.ui.text.ParagraphIntrinsicsKt.ParagraphIntrinsics$default(r2, r3, r4, r5, r6, r7, r8, r9)
        L28:
            r10.paragraphIntrinsics = r0
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity$foundation_release() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final boolean getDidOverflow$foundation_release() {
            r1 = this;
            boolean r0 = r1.didOverflow
            return r0
    }

    /* renamed from: getLayoutSize-YbymL2g$foundation_release  reason: not valid java name */
    public final long m1312getLayoutSizeYbymL2g$foundation_release() {
            r2 = this;
            long r0 = r2.layoutSize
            return r0
    }

    public final kotlin.Unit getObserveFontChanges$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r0 = r1.paragraphIntrinsics
            if (r0 == 0) goto L7
            r0.getHasStaleResolvedFonts()
        L7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    public final androidx.compose.ui.text.Paragraph getParagraph$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.Paragraph r0 = r1.paragraph
            return r0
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
            androidx.compose.ui.text.Paragraph r5 = r3.m1310layoutTextK40F9xA(r0, r5)
            float r5 = r5.getHeight()
            int r5 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r5)
            r3.cachedIntrinsicHeightInputWidth = r4
            r3.cachedIntrinsicHeight = r5
            return r5
    }

    /* renamed from: layoutWithConstraints-K40F9xA  reason: not valid java name */
    public final boolean m1313layoutWithConstraintsK40F9xA(long r9, androidx.compose.ui.unit.LayoutDirection r11) {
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
            boolean r0 = r8.m1311newLayoutWillBeDifferentK40F9xA(r9, r11)
            r2 = 0
            if (r0 != 0) goto L84
            long r3 = r8.prevConstraints
            boolean r11 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r9, r3)
            if (r11 != 0) goto L83
            androidx.compose.ui.text.Paragraph r11 = r8.paragraph
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            float r0 = r11.getMaxIntrinsicWidth()
            float r3 = r11.getWidth()
            float r0 = java.lang.Math.min(r0, r3)
            int r0 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r0)
            float r3 = r11.getHeight()
            int r3 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r3)
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r3)
            long r3 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r9, r3)
            r8.layoutSize = r3
            int r0 = r8.overflow
            androidx.compose.ui.text.style.TextOverflow$Companion r5 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r5 = r5.m6239getVisiblegIe3tQ8()
            boolean r0 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r0, r5)
            if (r0 != 0) goto L7e
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r3)
            float r0 = (float) r0
            float r5 = r11.getWidth()
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 < 0) goto L7f
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r3)
            float r0 = (float) r0
            float r11 = r11.getHeight()
            int r11 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r11 >= 0) goto L7e
            goto L7f
        L7e:
            r1 = r2
        L7f:
            r8.didOverflow = r1
            r8.prevConstraints = r9
        L83:
            return r2
        L84:
            androidx.compose.ui.text.Paragraph r11 = r8.m1310layoutTextK40F9xA(r9, r11)
            r8.prevConstraints = r9
            float r0 = r11.getWidth()
            int r0 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r0)
            float r3 = r11.getHeight()
            int r3 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r3)
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r3)
            long r9 = androidx.compose.ui.unit.ConstraintsKt.m6266constrain4WqzIAM(r9, r3)
            r8.layoutSize = r9
            int r0 = r8.overflow
            androidx.compose.ui.text.style.TextOverflow$Companion r3 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r3 = r3.m6239getVisiblegIe3tQ8()
            boolean r0 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r0, r3)
            if (r0 != 0) goto Lcd
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r9)
            float r0 = (float) r0
            float r3 = r11.getWidth()
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto Lcc
            int r9 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r9)
            float r9 = (float) r9
            float r10 = r11.getHeight()
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 >= 0) goto Lcd
        Lcc:
            r2 = r1
        Lcd:
            r8.didOverflow = r2
            r8.paragraph = r11
            return r1
    }

    public final int maxIntrinsicWidth(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r1 = r0.setLayoutDirection(r1)
            float r1 = r1.getMaxIntrinsicWidth()
            int r1 = androidx.compose.foundation.text.TextDelegateKt.ceilToIntPx(r1)
            return r1
    }

    public final int minIntrinsicWidth(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            androidx.compose.ui.text.ParagraphIntrinsics r1 = r0.setLayoutDirection(r1)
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

    public final void setDidOverflow$foundation_release(boolean r1) {
            r0 = this;
            r0.didOverflow = r1
            return
    }

    /* renamed from: setLayoutSize-ozmzZPI$foundation_release  reason: not valid java name */
    public final void m1314setLayoutSizeozmzZPI$foundation_release(long r1) {
            r0 = this;
            r0.layoutSize = r1
            return
    }

    public final void setParagraph$foundation_release(androidx.compose.ui.text.Paragraph r1) {
            r0 = this;
            r0.paragraph = r1
            return
    }

    public final androidx.compose.ui.text.TextLayoutResult slowCreateTextLayoutResultOrNull(androidx.compose.ui.text.TextStyle r32) {
            r31 = this;
            r0 = r31
            androidx.compose.ui.unit.LayoutDirection r9 = r0.intrinsicsLayoutDirection
            r1 = 0
            if (r9 != 0) goto L8
            return r1
        L8:
            androidx.compose.ui.unit.Density r14 = r0.density
            if (r14 != 0) goto Ld
            return r1
        Ld:
            androidx.compose.ui.text.AnnotatedString r15 = new androidx.compose.ui.text.AnnotatedString
            java.lang.String r3 = r0.text
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r15
            r2.<init>(r3, r4, r5, r6, r7)
            androidx.compose.ui.text.Paragraph r2 = r0.paragraph
            if (r2 != 0) goto L1e
            return r1
        L1e:
            androidx.compose.ui.text.ParagraphIntrinsics r2 = r0.paragraphIntrinsics
            if (r2 != 0) goto L23
            return r1
        L23:
            long r1 = r0.prevConstraints
            r22 = 10
            r23 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r16 = r1
            long r26 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.ui.text.TextLayoutResult r16 = new androidx.compose.ui.text.TextLayoutResult
            androidx.compose.ui.text.TextLayoutInput r17 = new androidx.compose.ui.text.TextLayoutInput
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
            int r5 = r0.maxLines
            boolean r6 = r0.softWrap
            int r7 = r0.overflow
            androidx.compose.ui.text.font.FontFamily$Resolver r10 = r0.fontFamilyResolver
            r13 = 0
            r1 = r17
            r2 = r15
            r3 = r32
            r8 = r14
            r11 = r26
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13)
            androidx.compose.ui.text.MultiParagraph r8 = new androidx.compose.ui.text.MultiParagraph
            androidx.compose.ui.text.MultiParagraphIntrinsics r25 = new androidx.compose.ui.text.MultiParagraphIntrinsics
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            androidx.compose.ui.text.font.FontFamily$Resolver r7 = r0.fontFamilyResolver
            r2 = r25
            r3 = r15
            r4 = r32
            r6 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            int r1 = r0.maxLines
            int r2 = r0.overflow
            androidx.compose.ui.text.style.TextOverflow$Companion r3 = androidx.compose.ui.text.style.TextOverflow.Companion
            int r3 = r3.m6238getEllipsisgIe3tQ8()
            boolean r29 = androidx.compose.ui.text.style.TextOverflow.m6230equalsimpl0(r2, r3)
            r30 = 0
            r24 = r8
            r28 = r1
            r24.<init>(r25, r26, r28, r29, r30)
            long r4 = r0.layoutSize
            r6 = 0
            r1 = r16
            r2 = r17
            r3 = r8
            r1.<init>(r2, r3, r4, r6)
            return r16
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphLayoutCache(paragraph="
            r0.<init>(r1)
            androidx.compose.ui.text.Paragraph r1 = r3.paragraph
            if (r1 == 0) goto Le
            java.lang.String r1 = "<paragraph>"
            goto L10
        Le:
            java.lang.String r1 = "null"
        L10:
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", lastDensity="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.lastDensity
            java.lang.String r1 = androidx.compose.foundation.text.modifiers.InlineDensity.m1296toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update-L6sJoHM  reason: not valid java name */
    public final void m1315updateL6sJoHM(java.lang.String r1, androidx.compose.ui.text.TextStyle r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, int r4, boolean r5, int r6, int r7) {
            r0 = this;
            r0.text = r1
            r0.style = r2
            r0.fontFamilyResolver = r3
            r0.overflow = r4
            r0.softWrap = r5
            r0.maxLines = r6
            r0.minLines = r7
            r0.markDirty()
            return
    }
}
