package androidx.compose.ui.text;
/* compiled from: ParagraphIntrinsics.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aT\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u001aR\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0014\b\u0002\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0011¨\u0006\u0012"}, d2 = {"ParagraphIntrinsics", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "spanStyles", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "placeholders", "Landroidx/compose/ui/text/Placeholder;", "density", "Landroidx/compose/ui/unit/Density;", "resourceLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ParagraphIntrinsicsKt {
    @kotlin.Deprecated(message = "Font.ResourceLoader is deprecated, instead use FontFamily.Resolver", replaceWith = @kotlin.ReplaceWith(expression = "ParagraphIntrinsics(text, style, spanStyles, placeholders, density, fontFamilyResolver", imports = {}))
    public static final androidx.compose.ui.text.ParagraphIntrinsics ParagraphIntrinsics(java.lang.String r6, androidx.compose.ui.text.TextStyle r7, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r8, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r9, androidx.compose.ui.unit.Density r10, androidx.compose.ui.text.font.Font.ResourceLoader r11) {
            androidx.compose.ui.text.font.FontFamily$Resolver r5 = androidx.compose.ui.text.font.DelegatingFontLoaderForDeprecatedUsage_androidKt.createFontFamilyResolver(r11)
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            androidx.compose.ui.text.ParagraphIntrinsics r6 = androidx.compose.ui.text.platform.AndroidParagraphIntrinsics_androidKt.ActualParagraphIntrinsics(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final androidx.compose.ui.text.ParagraphIntrinsics ParagraphIntrinsics(java.lang.String r0, androidx.compose.ui.text.TextStyle r1, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r2, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r3, androidx.compose.ui.unit.Density r4, androidx.compose.ui.text.font.FontFamily.Resolver r5) {
            androidx.compose.ui.text.ParagraphIntrinsics r0 = androidx.compose.ui.text.platform.AndroidParagraphIntrinsics_androidKt.ActualParagraphIntrinsics(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.ParagraphIntrinsics ParagraphIntrinsics$default(java.lang.String r6, androidx.compose.ui.text.TextStyle r7, java.util.List r8, java.util.List r9, androidx.compose.ui.unit.Density r10, androidx.compose.ui.text.font.Font.ResourceLoader r11, int r12, java.lang.Object r13) {
            r13 = r12 & 4
            if (r13 == 0) goto L8
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            r2 = r8
            r8 = r12 & 8
            if (r8 == 0) goto L11
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L11:
            r3 = r9
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            androidx.compose.ui.text.ParagraphIntrinsics r6 = ParagraphIntrinsics(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static /* synthetic */ androidx.compose.ui.text.ParagraphIntrinsics ParagraphIntrinsics$default(java.lang.String r6, androidx.compose.ui.text.TextStyle r7, java.util.List r8, java.util.List r9, androidx.compose.ui.unit.Density r10, androidx.compose.ui.text.font.FontFamily.Resolver r11, int r12, java.lang.Object r13) {
            r13 = r12 & 4
            if (r13 == 0) goto L8
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            r2 = r8
            r8 = r12 & 8
            if (r8 == 0) goto L11
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L11:
            r3 = r9
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            androidx.compose.ui.text.ParagraphIntrinsics r6 = ParagraphIntrinsics(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
