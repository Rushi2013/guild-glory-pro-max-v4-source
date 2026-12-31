package androidx.compose.ui.text.platform;
/* compiled from: ActualParagraph.android.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a2\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001ar\u0010\u0000\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00120\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001ah\u0010\u0000\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00112\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00120\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001fH\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"ActualParagraph", "Landroidx/compose/ui/text/Paragraph;", "paragraphIntrinsics", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "maxLines", "", "ellipsis", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "ActualParagraph--hBUhpc", "(Landroidx/compose/ui/text/ParagraphIntrinsics;IZJ)Landroidx/compose/ui/text/Paragraph;", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "spanStyles", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "placeholders", "Landroidx/compose/ui/text/Placeholder;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "ActualParagraph-O3s9Psw", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;IZJLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)Landroidx/compose/ui/text/Paragraph;", "width", "", "resourceLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidParagraph_androidKt {
    @kotlin.Deprecated(message = "Font.ResourceLoader is deprecated, instead pass FontFamily.Resolver", replaceWith = @kotlin.ReplaceWith(expression = "ActualParagraph(text, style, spanStyles, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    public static final androidx.compose.ui.text.Paragraph ActualParagraph(java.lang.String r15, androidx.compose.ui.text.TextStyle r16, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r17, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r18, int r19, boolean r20, float r21, androidx.compose.ui.unit.Density r22, androidx.compose.ui.text.font.Font.ResourceLoader r23) {
            androidx.compose.ui.text.AndroidParagraph r7 = new androidx.compose.ui.text.AndroidParagraph
            androidx.compose.ui.text.font.FontFamily$Resolver r5 = androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage_androidKt.createFontFamilyResolver(r23)
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r8 = new androidx.compose.ui.text.platform.AndroidParagraphIntrinsics
            r0 = r8
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            int r10 = androidx.compose.ui.text.ParagraphKt.ceilToInt(r21)
            r13 = 13
            r14 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            long r4 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r9, r10, r11, r12, r13, r14)
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r19
            r3 = r20
            r0.<init>(r1, r2, r3, r4, r6)
            androidx.compose.ui.text.Paragraph r7 = (androidx.compose.ui.text.Paragraph) r7
            return r7
    }

    /* renamed from: ActualParagraph--hBUhpc  reason: not valid java name */
    public static final androidx.compose.ui.text.Paragraph m6044ActualParagraphhBUhpc(androidx.compose.ui.text.ParagraphIntrinsics r8, int r9, boolean r10, long r11) {
            androidx.compose.ui.text.AndroidParagraph r7 = new androidx.compose.ui.text.AndroidParagraph
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8, r0)
            r1 = r8
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r1 = (androidx.compose.ui.text.platform.AndroidParagraphIntrinsics) r1
            r6 = 0
            r0 = r7
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r6)
            androidx.compose.ui.text.Paragraph r7 = (androidx.compose.ui.text.Paragraph) r7
            return r7
    }

    /* renamed from: ActualParagraph-O3s9Psw  reason: not valid java name */
    public static final androidx.compose.ui.text.Paragraph m6045ActualParagraphO3s9Psw(java.lang.String r9, androidx.compose.ui.text.TextStyle r10, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r11, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r12, int r13, boolean r14, long r15, androidx.compose.ui.unit.Density r17, androidx.compose.ui.text.font.FontFamily.Resolver r18) {
            androidx.compose.ui.text.AndroidParagraph r7 = new androidx.compose.ui.text.AndroidParagraph
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r8 = new androidx.compose.ui.text.platform.AndroidParagraphIntrinsics
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r18
            r6 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r13
            r3 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r6)
            androidx.compose.ui.text.Paragraph r7 = (androidx.compose.ui.text.Paragraph) r7
            return r7
    }
}
