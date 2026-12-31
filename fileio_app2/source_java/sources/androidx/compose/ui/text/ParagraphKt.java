package androidx.compose.ui.text;
/* compiled from: Paragraph.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0007\u001ax\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00182\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00190\u00182\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001ap\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00182\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00190\u00182\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\nH\u0007\u001ap\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00182\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u00190\u00182\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 H\u0007\u001a\f\u0010!\u001a\u00020\u0001*\u00020\u000eH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"DefaultMaxLines", "", "Paragraph", "Landroidx/compose/ui/text/Paragraph;", "paragraphIntrinsics", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "maxLines", "ellipsis", "", "Paragraph-_EkL_-Y", "(Landroidx/compose/ui/text/ParagraphIntrinsics;JIZ)Landroidx/compose/ui/text/Paragraph;", "width", "", "text", "", "style", "Landroidx/compose/ui/text/TextStyle;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "spanStyles", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "placeholders", "Landroidx/compose/ui/text/Placeholder;", "Paragraph-UdtVg6A", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;JLandroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/Paragraph;", "resourceLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "ceilToInt", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ParagraphKt {
    public static final int DefaultMaxLines = Integer.MAX_VALUE;

    @kotlin.Deprecated(message = "Paragraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @kotlin.ReplaceWith(expression = "Paragraph(paragraphIntrinsics, Constraints(maxWidth = ceil(width).toInt()), maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    public static final androidx.compose.ui.text.Paragraph Paragraph(androidx.compose.ui.text.ParagraphIntrinsics r6, int r7, boolean r8, float r9) {
            int r1 = ceilToInt(r9)
            r4 = 13
            r5 = 0
            r0 = 0
            r2 = 0
            r3 = 0
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            androidx.compose.ui.text.Paragraph r6 = androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6044ActualParagraphhBUhpc(r6, r7, r8, r0)
            return r6
    }

    @kotlin.Deprecated(message = "Paragraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @kotlin.ReplaceWith(expression = "Paragraph(text, style, Constraints(maxWidth = ceil(width).toInt()), density, fontFamilyResolver, spanStyles, placeholders, maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    public static final androidx.compose.ui.text.Paragraph Paragraph(java.lang.String r16, androidx.compose.ui.text.TextStyle r17, float r18, androidx.compose.ui.unit.Density r19, androidx.compose.ui.text.font.FontFamily.Resolver r20, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r21, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r22, int r23, boolean r24) {
            int r1 = ceilToInt(r18)
            r4 = 13
            r5 = 0
            r0 = 0
            r2 = 0
            r3 = 0
            long r12 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            r6 = r16
            r7 = r17
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r14 = r19
            r15 = r20
            androidx.compose.ui.text.Paragraph r0 = androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6045ActualParagraphO3s9Psw(r6, r7, r8, r9, r10, r11, r12, r14, r15)
            return r0
    }

    @kotlin.Deprecated(message = "Font.ResourceLoader is deprecated, instead pass FontFamily.Resolver", replaceWith = @kotlin.ReplaceWith(expression = "Paragraph(text, style, spanStyles, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    public static final androidx.compose.ui.text.Paragraph Paragraph(java.lang.String r0, androidx.compose.ui.text.TextStyle r1, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r2, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r3, int r4, boolean r5, float r6, androidx.compose.ui.unit.Density r7, androidx.compose.ui.text.font.Font.ResourceLoader r8) {
            androidx.compose.ui.text.Paragraph r0 = androidx.compose.ui.text.platform.AndroidParagraph_androidKt.ActualParagraph(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.Paragraph Paragraph$default(androidx.compose.ui.text.ParagraphIntrinsics r0, int r1, boolean r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L7
            r1 = 2147483647(0x7fffffff, float:NaN)
        L7:
            r4 = r4 & 4
            if (r4 == 0) goto Lc
            r2 = 0
        Lc:
            androidx.compose.ui.text.Paragraph r0 = Paragraph(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.Paragraph Paragraph$default(java.lang.String r11, androidx.compose.ui.text.TextStyle r12, float r13, androidx.compose.ui.unit.Density r14, androidx.compose.ui.text.font.FontFamily.Resolver r15, java.util.List r16, java.util.List r17, int r18, boolean r19, int r20, java.lang.Object r21) {
            r0 = r20
            r1 = r0 & 32
            if (r1 == 0) goto Lc
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r7 = r1
            goto Le
        Lc:
            r7 = r16
        Le:
            r1 = r0 & 64
            if (r1 == 0) goto L18
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r8 = r1
            goto L1a
        L18:
            r8 = r17
        L1a:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L23
            r1 = 2147483647(0x7fffffff, float:NaN)
            r9 = r1
            goto L25
        L23:
            r9 = r18
        L25:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L2c
            r0 = 0
            r10 = r0
            goto L2e
        L2c:
            r10 = r19
        L2e:
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            androidx.compose.ui.text.Paragraph r0 = Paragraph(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.Paragraph Paragraph$default(java.lang.String r10, androidx.compose.ui.text.TextStyle r11, java.util.List r12, java.util.List r13, int r14, boolean r15, float r16, androidx.compose.ui.unit.Density r17, androidx.compose.ui.text.font.Font.ResourceLoader r18, int r19, java.lang.Object r20) {
            r0 = r19 & 4
            if (r0 == 0) goto La
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r3 = r0
            goto Lb
        La:
            r3 = r12
        Lb:
            r0 = r19 & 8
            if (r0 == 0) goto L15
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            r4 = r0
            goto L16
        L15:
            r4 = r13
        L16:
            r0 = r19 & 16
            if (r0 == 0) goto L1f
            r0 = 2147483647(0x7fffffff, float:NaN)
            r5 = r0
            goto L20
        L1f:
            r5 = r14
        L20:
            r0 = r19 & 32
            if (r0 == 0) goto L27
            r0 = 0
            r6 = r0
            goto L28
        L27:
            r6 = r15
        L28:
            r1 = r10
            r2 = r11
            r7 = r16
            r8 = r17
            r9 = r18
            androidx.compose.ui.text.Paragraph r0 = Paragraph(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    /* renamed from: Paragraph-UdtVg6A  reason: not valid java name */
    public static final androidx.compose.ui.text.Paragraph m5666ParagraphUdtVg6A(java.lang.String r10, androidx.compose.ui.text.TextStyle r11, long r12, androidx.compose.ui.unit.Density r14, androidx.compose.ui.text.font.FontFamily.Resolver r15, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r16, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r17, int r18, boolean r19) {
            r0 = r10
            r1 = r11
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r12
            r8 = r14
            r9 = r15
            androidx.compose.ui.text.Paragraph r0 = androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6045ActualParagraphO3s9Psw(r0, r1, r2, r3, r4, r5, r6, r8, r9)
            return r0
    }

    /* renamed from: Paragraph-UdtVg6A$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.Paragraph m5667ParagraphUdtVg6A$default(java.lang.String r12, androidx.compose.ui.text.TextStyle r13, long r14, androidx.compose.ui.unit.Density r16, androidx.compose.ui.text.font.FontFamily.Resolver r17, java.util.List r18, java.util.List r19, int r20, boolean r21, int r22, java.lang.Object r23) {
            r0 = r22
            r1 = r0 & 32
            if (r1 == 0) goto Lc
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r8 = r1
            goto Le
        Lc:
            r8 = r18
        Le:
            r1 = r0 & 64
            if (r1 == 0) goto L18
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r9 = r1
            goto L1a
        L18:
            r9 = r19
        L1a:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L23
            r1 = 2147483647(0x7fffffff, float:NaN)
            r10 = r1
            goto L25
        L23:
            r10 = r20
        L25:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L2c
            r0 = 0
            r11 = r0
            goto L2e
        L2c:
            r11 = r21
        L2e:
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r16
            r7 = r17
            androidx.compose.ui.text.Paragraph r0 = m5666ParagraphUdtVg6A(r2, r3, r4, r6, r7, r8, r9, r10, r11)
            return r0
    }

    /* renamed from: Paragraph-_EkL_-Y  reason: not valid java name */
    public static final androidx.compose.ui.text.Paragraph m5668Paragraph_EkL_Y(androidx.compose.ui.text.ParagraphIntrinsics r0, long r1, int r3, boolean r4) {
            androidx.compose.ui.text.Paragraph r0 = androidx.compose.ui.text.platform.AndroidParagraph_androidKt.m6044ActualParagraphhBUhpc(r0, r3, r4, r1)
            return r0
    }

    /* renamed from: Paragraph-_EkL_-Y$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.Paragraph m5669Paragraph_EkL_Y$default(androidx.compose.ui.text.ParagraphIntrinsics r0, long r1, int r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 4
            if (r6 == 0) goto L7
            r3 = 2147483647(0x7fffffff, float:NaN)
        L7:
            r5 = r5 & 8
            if (r5 == 0) goto Lc
            r4 = 0
        Lc:
            androidx.compose.ui.text.Paragraph r0 = m5668Paragraph_EkL_Y(r0, r1, r3, r4)
            return r0
    }

    public static final int ceilToInt(float r2) {
            double r0 = (double) r2
            double r0 = java.lang.Math.ceil(r0)
            float r2 = (float) r0
            int r2 = (int) r2
            return r2
    }
}
