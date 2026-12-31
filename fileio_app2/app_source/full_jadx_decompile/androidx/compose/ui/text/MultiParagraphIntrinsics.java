package androidx.compose.ui.text;
/* compiled from: MultiParagraphIntrinsics.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B;\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u0018\u0010&\u001a\u00020'2\u0006\u0010\u0004\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\"\u001a\u00020\u001d8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b#\u0010\u001fR\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001b¨\u0006)"}, d2 = {"Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "annotatedString", "Landroidx/compose/ui/text/AnnotatedString;", "style", "Landroidx/compose/ui/text/TextStyle;", "placeholders", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "density", "Landroidx/compose/ui/unit/Density;", "resourceLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/Font$ResourceLoader;)V", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "getAnnotatedString", "()Landroidx/compose/ui/text/AnnotatedString;", "hasStaleResolvedFonts", "", "getHasStaleResolvedFonts", "()Z", "infoList", "Landroidx/compose/ui/text/ParagraphIntrinsicInfo;", "getInfoList$ui_text_release", "()Ljava/util/List;", "maxIntrinsicWidth", "", "getMaxIntrinsicWidth", "()F", "maxIntrinsicWidth$delegate", "Lkotlin/Lazy;", "minIntrinsicWidth", "getMinIntrinsicWidth", "minIntrinsicWidth$delegate", "getPlaceholders", "resolveTextDirection", "Landroidx/compose/ui/text/ParagraphStyle;", "defaultStyle", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MultiParagraphIntrinsics implements androidx.compose.ui.text.ParagraphIntrinsics {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.AnnotatedString annotatedString;
    private final java.util.List<androidx.compose.ui.text.ParagraphIntrinsicInfo> infoList;
    private final kotlin.Lazy maxIntrinsicWidth$delegate;
    private final kotlin.Lazy minIntrinsicWidth$delegate;
    private final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> placeholders;

    static {
            return
    }

    @kotlin.Deprecated(message = "Font.ResourceLoader is deprecated, call with fontFamilyResolver", replaceWith = @kotlin.ReplaceWith(expression = "MultiParagraphIntrinsics(annotatedString, style, placeholders, density, fontFamilyResolver)", imports = {}))
    public MultiParagraphIntrinsics(androidx.compose.ui.text.AnnotatedString r7, androidx.compose.ui.text.TextStyle r8, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r9, androidx.compose.ui.unit.Density r10, androidx.compose.ui.text.font.Font.ResourceLoader r11) {
            r6 = this;
            androidx.compose.ui.text.font.FontFamily$Resolver r5 = androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage_androidKt.createFontFamilyResolver(r11)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public MultiParagraphIntrinsics(androidx.compose.ui.text.AnnotatedString r19, androidx.compose.ui.text.TextStyle r20, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r21, androidx.compose.ui.unit.Density r22, androidx.compose.ui.text.font.FontFamily.Resolver r23) {
            r18 = this;
            r0 = r18
            r1 = r19
            r18.<init>()
            r0.annotatedString = r1
            r2 = r21
            r0.placeholders = r2
            kotlin.LazyThreadSafetyMode r2 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2 r3 = new androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2
            r3.<init>(r0)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2, r3)
            r0.minIntrinsicWidth$delegate = r2
            kotlin.LazyThreadSafetyMode r2 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2 r3 = new androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
            r3.<init>(r0)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.Lazy r2 = kotlin.LazyKt.lazy(r2, r3)
            r0.maxIntrinsicWidth$delegate = r2
            androidx.compose.ui.text.ParagraphStyle r2 = r20.toParagraphStyle()
            java.util.List r3 = androidx.compose.ui.text.AnnotatedStringKt.normalizedParagraphStyles(r1, r2)
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r3.size()
            r4.<init>(r5)
            int r5 = r3.size()
            r6 = 0
        L41:
            if (r6 >= r5) goto L9e
            java.lang.Object r7 = r3.get(r6)
            r8 = r4
            java.util.Collection r8 = (java.util.Collection) r8
            androidx.compose.ui.text.AnnotatedString$Range r7 = (androidx.compose.ui.text.AnnotatedString.Range) r7
            int r9 = r7.getStart()
            int r10 = r7.getEnd()
            androidx.compose.ui.text.AnnotatedString r9 = androidx.compose.ui.text.AnnotatedStringKt.access$substringWithoutParagraphStyles(r1, r9, r10)
            java.lang.Object r10 = r7.getItem()
            androidx.compose.ui.text.ParagraphStyle r10 = (androidx.compose.ui.text.ParagraphStyle) r10
            androidx.compose.ui.text.ParagraphStyle r10 = access$resolveTextDirection(r0, r10, r2)
            androidx.compose.ui.text.ParagraphIntrinsicInfo r11 = new androidx.compose.ui.text.ParagraphIntrinsicInfo
            java.lang.String r12 = r9.getText()
            r15 = r20
            androidx.compose.ui.text.TextStyle r13 = r15.merge(r10)
            java.util.List r14 = r9.getSpanStyles()
            java.util.List r9 = r18.getPlaceholders()
            int r10 = r7.getStart()
            int r1 = r7.getEnd()
            java.util.List r1 = androidx.compose.ui.text.MultiParagraphIntrinsicsKt.access$getLocalPlaceholders(r9, r10, r1)
            r15 = r1
            r16 = r22
            r17 = r23
            androidx.compose.ui.text.ParagraphIntrinsics r1 = androidx.compose.ui.text.ParagraphIntrinsicsKt.ParagraphIntrinsics(r12, r13, r14, r15, r16, r17)
            int r9 = r7.getStart()
            int r7 = r7.getEnd()
            r11.<init>(r1, r9, r7)
            r8.add(r11)
            int r6 = r6 + 1
            r1 = r19
            goto L41
        L9e:
            java.util.List r4 = (java.util.List) r4
            r0.infoList = r4
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.ParagraphStyle access$resolveTextDirection(androidx.compose.ui.text.MultiParagraphIntrinsics r0, androidx.compose.ui.text.ParagraphStyle r1, androidx.compose.ui.text.ParagraphStyle r2) {
            androidx.compose.ui.text.ParagraphStyle r0 = r0.resolveTextDirection(r1, r2)
            return r0
    }

    private final androidx.compose.ui.text.ParagraphStyle resolveTextDirection(androidx.compose.ui.text.ParagraphStyle r15, androidx.compose.ui.text.ParagraphStyle r16) {
            r14 = this;
            int r0 = r15.m5692getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection$Companion r1 = androidx.compose.ui.text.style.TextDirection.Companion
            int r1 = r1.m6207getUnspecifieds_7Xco()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r0, r1)
            if (r0 != 0) goto L12
            r0 = r15
            goto L27
        L12:
            int r3 = r16.m5692getTextDirections_7Xco()
            r12 = 509(0x1fd, float:7.13E-43)
            r13 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r1 = r15
            androidx.compose.ui.text.ParagraphStyle r0 = androidx.compose.ui.text.ParagraphStyle.m5674copyykzQM6k$default(r1, r2, r3, r4, r6, r7, r8, r9, r10, r11, r12, r13)
        L27:
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getAnnotatedString() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.annotatedString
            return r0
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public boolean getHasStaleResolvedFonts() {
            r5 = this;
            java.util.List<androidx.compose.ui.text.ParagraphIntrinsicInfo> r0 = r5.infoList
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L1f
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.ui.text.ParagraphIntrinsicInfo r4 = (androidx.compose.ui.text.ParagraphIntrinsicInfo) r4
            androidx.compose.ui.text.ParagraphIntrinsics r4 = r4.getIntrinsics()
            boolean r4 = r4.getHasStaleResolvedFonts()
            if (r4 == 0) goto L1c
            r2 = 1
            goto L1f
        L1c:
            int r3 = r3 + 1
            goto L8
        L1f:
            return r2
    }

    public final java.util.List<androidx.compose.ui.text.ParagraphIntrinsicInfo> getInfoList$ui_text_release() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.ParagraphIntrinsicInfo> r0 = r1.infoList
            return r0
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public float getMaxIntrinsicWidth() {
            r1 = this;
            kotlin.Lazy r0 = r1.maxIntrinsicWidth$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public float getMinIntrinsicWidth() {
            r1 = this;
            kotlin.Lazy r0 = r1.minIntrinsicWidth$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    public final java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> getPlaceholders() {
            r1 = this;
            java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>> r0 = r1.placeholders
            return r0
    }
}
