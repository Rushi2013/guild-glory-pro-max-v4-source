package androidx.compose.ui.text;
/* compiled from: Html.android.kt */
@kotlin.Metadata(d1 = {"\u0000i\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0004\u001a\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002\u001a8\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002\u001a(\u0010\u0015\u001a\u00020\n*\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002\u001a*\u0010\u0018\u001a\u00020\u0019*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u001a$\u0010\u001c\u001a\u00020\u0019*\u00020\u00172\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0001\u001a\f\u0010\u001d\u001a\u00020\u001e*\u00020\u001fH\u0002\u001a\u000e\u0010 \u001a\u0004\u0018\u00010!*\u00020\"H\u0002\u001a\f\u0010 \u001a\u00020!*\u00020#H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006$"}, d2 = {"AnnotationTag", "", "ContentHandlerReplacementTag", "TagHandler", "androidx/compose/ui/text/Html_androidKt$TagHandler$1", "Landroidx/compose/ui/text/Html_androidKt$TagHandler$1;", "optionalFontFamilyFromName", "Landroidx/compose/ui/text/font/FontFamily;", "familyName", "addSpan", "", "Landroidx/compose/ui/text/AnnotatedString$Builder;", "span", "", "start", "", "end", "linkStyles", "Landroidx/compose/ui/text/TextLinkStyles;", "linkInteractionListener", "Landroidx/compose/ui/text/LinkInteractionListener;", "addSpans", "spanned", "Landroid/text/Spanned;", "fromHtml", "Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/AnnotatedString$Companion;", "htmlString", "toAnnotatedString", "toParagraphStyle", "Landroidx/compose/ui/text/ParagraphStyle;", "Landroid/text/style/AlignmentSpan;", "toSpanStyle", "Landroidx/compose/ui/text/SpanStyle;", "Landroid/text/style/StyleSpan;", "Landroid/text/style/TypefaceSpan;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Html_androidKt {
    private static final java.lang.String AnnotationTag = "annotation";
    private static final java.lang.String ContentHandlerReplacementTag = "ContentHandlerReplacementTag";
    private static final androidx.compose.ui.text.Html_androidKt$TagHandler$1 TagHandler = null;

    /* compiled from: Html.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                android.text.Layout$Alignment[] r0 = android.text.Layout.Alignment.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.text.Html_androidKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.compose.ui.text.Html_androidKt$TagHandler$1 r0 = new androidx.compose.ui.text.Html_androidKt$TagHandler$1
            r0.<init>()
            androidx.compose.ui.text.Html_androidKt.TagHandler = r0
            return
    }

    private static final void addSpan(androidx.compose.ui.text.AnnotatedString.Builder r28, java.lang.Object r29, int r30, int r31, androidx.compose.ui.text.TextLinkStyles r32, androidx.compose.ui.text.LinkInteractionListener r33) {
            r0 = r28
            r1 = r29
            r2 = r30
            r3 = r31
            boolean r4 = r1 instanceof android.text.style.AbsoluteSizeSpan
            if (r4 != 0) goto L1dc
            boolean r4 = r1 instanceof android.text.style.AlignmentSpan
            if (r4 == 0) goto L1b
            android.text.style.AlignmentSpan r1 = (android.text.style.AlignmentSpan) r1
            androidx.compose.ui.text.ParagraphStyle r1 = toParagraphStyle(r1)
            r0.addStyle(r1, r2, r3)
            goto L1dc
        L1b:
            boolean r4 = r1 instanceof androidx.compose.ui.text.AnnotationSpan
            if (r4 == 0) goto L2e
            androidx.compose.ui.text.AnnotationSpan r1 = (androidx.compose.ui.text.AnnotationSpan) r1
            java.lang.String r4 = r1.getKey()
            java.lang.String r1 = r1.getValue()
            r0.addStringAnnotation(r4, r1, r2, r3)
            goto L1dc
        L2e:
            boolean r4 = r1 instanceof android.text.style.BackgroundColorSpan
            if (r4 == 0) goto L65
            androidx.compose.ui.text.SpanStyle r4 = new androidx.compose.ui.text.SpanStyle
            r5 = r4
            android.text.style.BackgroundColorSpan r1 = (android.text.style.BackgroundColorSpan) r1
            int r1 = r1.getBackgroundColor()
            long r20 = androidx.compose.ui.graphics.ColorKt.Color(r1)
            r26 = 63487(0xf7ff, float:8.8964E-41)
            r27 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r5.<init>(r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27)
            r0.addStyle(r4, r2, r3)
            goto L1dc
        L65:
            boolean r4 = r1 instanceof android.text.style.ForegroundColorSpan
            if (r4 == 0) goto L9c
            androidx.compose.ui.text.SpanStyle r4 = new androidx.compose.ui.text.SpanStyle
            r5 = r4
            android.text.style.ForegroundColorSpan r1 = (android.text.style.ForegroundColorSpan) r1
            int r1 = r1.getForegroundColor()
            long r6 = androidx.compose.ui.graphics.ColorKt.Color(r1)
            r26 = 65534(0xfffe, float:9.1833E-41)
            r27 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r5.<init>(r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27)
            r0.addStyle(r4, r2, r3)
            goto L1dc
        L9c:
            boolean r4 = r1 instanceof android.text.style.RelativeSizeSpan
            if (r4 == 0) goto Ld3
            androidx.compose.ui.text.SpanStyle r4 = new androidx.compose.ui.text.SpanStyle
            r5 = r4
            android.text.style.RelativeSizeSpan r1 = (android.text.style.RelativeSizeSpan) r1
            float r1 = r1.getSizeChange()
            long r8 = androidx.compose.ui.unit.TextUnitKt.getEm(r1)
            r26 = 65533(0xfffd, float:9.1831E-41)
            r27 = 0
            r6 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r5.<init>(r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27)
            r0.addStyle(r4, r2, r3)
            goto L1dc
        Ld3:
            boolean r4 = r1 instanceof android.text.style.StrikethroughSpan
            if (r4 == 0) goto L106
            androidx.compose.ui.text.SpanStyle r1 = new androidx.compose.ui.text.SpanStyle
            r5 = r1
            androidx.compose.ui.text.style.TextDecoration$Companion r4 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r22 = r4.getLineThrough()
            r26 = 61439(0xefff, float:8.6094E-41)
            r27 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r5.<init>(r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27)
            r0.addStyle(r1, r2, r3)
            goto L1dc
        L106:
            boolean r4 = r1 instanceof android.text.style.StyleSpan
            if (r4 == 0) goto L117
            android.text.style.StyleSpan r1 = (android.text.style.StyleSpan) r1
            androidx.compose.ui.text.SpanStyle r1 = toSpanStyle(r1)
            if (r1 == 0) goto L1dc
            r0.addStyle(r1, r2, r3)
            goto L1dc
        L117:
            boolean r4 = r1 instanceof android.text.style.SubscriptSpan
            if (r4 == 0) goto L14e
            androidx.compose.ui.text.SpanStyle r1 = new androidx.compose.ui.text.SpanStyle
            r5 = r1
            androidx.compose.ui.text.style.BaselineShift$Companion r4 = androidx.compose.ui.text.style.BaselineShift.Companion
            float r4 = r4.m6083getSubscripty9eOQZs()
            androidx.compose.ui.text.style.BaselineShift r17 = androidx.compose.ui.text.style.BaselineShift.m6072boximpl(r4)
            r26 = 65279(0xfeff, float:9.1475E-41)
            r27 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r5.<init>(r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27)
            r0.addStyle(r1, r2, r3)
            goto L1dc
        L14e:
            boolean r4 = r1 instanceof android.text.style.SuperscriptSpan
            if (r4 == 0) goto L184
            androidx.compose.ui.text.SpanStyle r1 = new androidx.compose.ui.text.SpanStyle
            r5 = r1
            androidx.compose.ui.text.style.BaselineShift$Companion r4 = androidx.compose.ui.text.style.BaselineShift.Companion
            float r4 = r4.m6084getSuperscripty9eOQZs()
            androidx.compose.ui.text.style.BaselineShift r17 = androidx.compose.ui.text.style.BaselineShift.m6072boximpl(r4)
            r26 = 65279(0xfeff, float:9.1475E-41)
            r27 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r5.<init>(r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27)
            r0.addStyle(r1, r2, r3)
            goto L1dc
        L184:
            boolean r4 = r1 instanceof android.text.style.TypefaceSpan
            if (r4 == 0) goto L192
            android.text.style.TypefaceSpan r1 = (android.text.style.TypefaceSpan) r1
            androidx.compose.ui.text.SpanStyle r1 = toSpanStyle(r1)
            r0.addStyle(r1, r2, r3)
            goto L1dc
        L192:
            boolean r4 = r1 instanceof android.text.style.UnderlineSpan
            if (r4 == 0) goto L1c4
            androidx.compose.ui.text.SpanStyle r1 = new androidx.compose.ui.text.SpanStyle
            r5 = r1
            androidx.compose.ui.text.style.TextDecoration$Companion r4 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r22 = r4.getUnderline()
            r26 = 61439(0xefff, float:8.6094E-41)
            r27 = 0
            r6 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r5.<init>(r6, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27)
            r0.addStyle(r1, r2, r3)
            goto L1dc
        L1c4:
            boolean r4 = r1 instanceof android.text.style.URLSpan
            if (r4 == 0) goto L1dc
            android.text.style.URLSpan r1 = (android.text.style.URLSpan) r1
            java.lang.String r1 = r1.getURL()
            if (r1 == 0) goto L1dc
            androidx.compose.ui.text.LinkAnnotation$Url r4 = new androidx.compose.ui.text.LinkAnnotation$Url
            r5 = r32
            r6 = r33
            r4.<init>(r1, r5, r6)
            r0.addLink(r4, r2, r3)
        L1dc:
            return
    }

    private static final void addSpans(androidx.compose.ui.text.AnnotatedString.Builder r9, android.text.Spanned r10, androidx.compose.ui.text.TextLinkStyles r11, androidx.compose.ui.text.LinkInteractionListener r12) {
            int r0 = r9.getLength()
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r2 = 0
            java.lang.Object[] r0 = r10.getSpans(r2, r0, r1)
            int r1 = r0.length
        Lc:
            if (r2 >= r1) goto L2e
            r4 = r0[r2]
            int r3 = r10.getSpanStart(r4)
            int r5 = r10.getSpanEnd(r4)
            long r5 = androidx.compose.ui.text.TextRangeKt.TextRange(r3, r5)
            int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            int r6 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            r3 = r9
            r5 = r7
            r7 = r11
            r8 = r12
            addSpan(r3, r4, r5, r6, r7, r8)
            int r2 = r2 + 1
            goto Lc
        L2e:
            return
    }

    public static final androidx.compose.ui.text.AnnotatedString fromHtml(androidx.compose.ui.text.AnnotatedString.Companion r2, java.lang.String r3, androidx.compose.ui.text.TextLinkStyles r4, androidx.compose.ui.text.LinkInteractionListener r5) {
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "<ContentHandlerReplacementTag />"
            r2.<init>(r0)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            androidx.compose.ui.text.Html_androidKt$TagHandler$1 r3 = androidx.compose.ui.text.Html_androidKt.TagHandler
            android.text.Html$TagHandler r3 = (android.text.Html.TagHandler) r3
            r0 = 63
            r1 = 0
            android.text.Spanned r2 = androidx.core.text.HtmlCompat.fromHtml(r2, r0, r1, r3)
            androidx.compose.ui.text.AnnotatedString r2 = toAnnotatedString(r2, r4, r5)
            return r2
    }

    public static /* synthetic */ androidx.compose.ui.text.AnnotatedString fromHtml$default(androidx.compose.ui.text.AnnotatedString.Companion r1, java.lang.String r2, androidx.compose.ui.text.TextLinkStyles r3, androidx.compose.ui.text.LinkInteractionListener r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto L6
            r3 = r0
        L6:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            r4 = r0
        Lb:
            androidx.compose.ui.text.AnnotatedString r1 = fromHtml(r1, r2, r3, r4)
            return r1
    }

    private static final androidx.compose.ui.text.font.FontFamily optionalFontFamilyFromName(java.lang.String r3) {
            r0 = r3
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r1 = 0
            if (r0 == 0) goto L2e
            int r0 = r0.length()
            if (r0 != 0) goto Ld
            goto L2e
        Ld:
            r0 = 0
            android.graphics.Typeface r3 = android.graphics.Typeface.create(r3, r0)
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r2 != 0) goto L27
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r2, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L27
            goto L28
        L27:
            r3 = r1
        L28:
            if (r3 == 0) goto L2e
            androidx.compose.ui.text.font.FontFamily r1 = androidx.compose.ui.text.font.AndroidTypeface_androidKt.FontFamily(r3)
        L2e:
            return r1
    }

    public static final androidx.compose.ui.text.AnnotatedString toAnnotatedString(android.text.Spanned r2, androidx.compose.ui.text.TextLinkStyles r3, androidx.compose.ui.text.LinkInteractionListener r4) {
            androidx.compose.ui.text.AnnotatedString$Builder r0 = new androidx.compose.ui.text.AnnotatedString$Builder
            int r1 = r2.length()
            r0.<init>(r1)
            r1 = r2
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            androidx.compose.ui.text.AnnotatedString$Builder r0 = r0.append(r1)
            addSpans(r0, r2, r3, r4)
            androidx.compose.ui.text.AnnotatedString r2 = r0.toAnnotatedString()
            return r2
    }

    public static /* synthetic */ androidx.compose.ui.text.AnnotatedString toAnnotatedString$default(android.text.Spanned r1, androidx.compose.ui.text.TextLinkStyles r2, androidx.compose.ui.text.LinkInteractionListener r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            androidx.compose.ui.text.AnnotatedString r1 = toAnnotatedString(r1, r2, r3)
            return r1
    }

    private static final androidx.compose.ui.text.ParagraphStyle toParagraphStyle(android.text.style.AlignmentSpan r13) {
            android.text.Layout$Alignment r13 = r13.getAlignment()
            if (r13 != 0) goto L8
            r13 = -1
            goto L10
        L8:
            int[] r0 = androidx.compose.ui.text.Html_androidKt.WhenMappings.$EnumSwitchMapping$0
            int r13 = r13.ordinal()
            r13 = r0[r13]
        L10:
            r0 = 1
            if (r13 == r0) goto L2e
            r0 = 2
            if (r13 == r0) goto L27
            r0 = 3
            if (r13 == r0) goto L20
            androidx.compose.ui.text.style.TextAlign$Companion r13 = androidx.compose.ui.text.style.TextAlign.Companion
            int r13 = r13.m6194getUnspecifiede0LSkKk()
            goto L34
        L20:
            androidx.compose.ui.text.style.TextAlign$Companion r13 = androidx.compose.ui.text.style.TextAlign.Companion
            int r13 = r13.m6189getEnde0LSkKk()
            goto L34
        L27:
            androidx.compose.ui.text.style.TextAlign$Companion r13 = androidx.compose.ui.text.style.TextAlign.Companion
            int r13 = r13.m6188getCentere0LSkKk()
            goto L34
        L2e:
            androidx.compose.ui.text.style.TextAlign$Companion r13 = androidx.compose.ui.text.style.TextAlign.Companion
            int r13 = r13.m6193getStarte0LSkKk()
        L34:
            r1 = r13
            androidx.compose.ui.text.ParagraphStyle r13 = new androidx.compose.ui.text.ParagraphStyle
            r11 = 510(0x1fe, float:7.15E-43)
            r12 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    private static final androidx.compose.ui.text.SpanStyle toSpanStyle(android.text.style.StyleSpan r47) {
            int r0 = r47.getStyle()
            r1 = 1
            if (r0 == r1) goto L77
            r1 = 2
            if (r0 == r1) goto L42
            r1 = 3
            if (r0 == r1) goto L10
            r0 = 0
            goto L9f
        L10:
            androidx.compose.ui.text.SpanStyle r0 = new androidx.compose.ui.text.SpanStyle
            r1 = r0
            androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r6 = r2.getBold()
            androidx.compose.ui.text.font.FontStyle$Companion r2 = androidx.compose.ui.text.font.FontStyle.Companion
            int r2 = r2.m5900getItalic_LCdwA()
            androidx.compose.ui.text.font.FontStyle r7 = androidx.compose.ui.text.font.FontStyle.m5891boximpl(r2)
            r22 = 65523(0xfff3, float:9.1817E-41)
            r23 = 0
            r2 = 0
            r4 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23)
            goto L9f
        L42:
            androidx.compose.ui.text.SpanStyle r0 = new androidx.compose.ui.text.SpanStyle
            r24 = r0
            androidx.compose.ui.text.font.FontStyle$Companion r1 = androidx.compose.ui.text.font.FontStyle.Companion
            int r1 = r1.m5900getItalic_LCdwA()
            androidx.compose.ui.text.font.FontStyle r30 = androidx.compose.ui.text.font.FontStyle.m5891boximpl(r1)
            r45 = 65527(0xfff7, float:9.1823E-41)
            r46 = 0
            r25 = 0
            r27 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r39 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r44 = 0
            r24.<init>(r25, r27, r29, r30, r31, r32, r33, r34, r36, r37, r38, r39, r41, r42, r43, r44, r45, r46)
            goto L9f
        L77:
            androidx.compose.ui.text.SpanStyle r0 = new androidx.compose.ui.text.SpanStyle
            r1 = r0
            androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r6 = r2.getBold()
            r22 = 65531(0xfffb, float:9.1828E-41)
            r23 = 0
            r2 = 0
            r4 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23)
        L9f:
            return r0
    }

    private static final androidx.compose.ui.text.SpanStyle toSpanStyle(android.text.style.TypefaceSpan r24) {
            java.lang.String r0 = r24.getFamily()
            androidx.compose.ui.text.font.FontFamily$Companion r1 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r1 = r1.getCursive()
            java.lang.String r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L1e
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getCursive()
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
        L1c:
            r9 = r0
            goto L72
        L1e:
            androidx.compose.ui.text.font.FontFamily$Companion r1 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r1 = r1.getMonospace()
            java.lang.String r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L37
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getMonospace()
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
            goto L1c
        L37:
            androidx.compose.ui.text.font.FontFamily$Companion r1 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r1 = r1.getSansSerif()
            java.lang.String r1 = r1.getName()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 == 0) goto L50
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getSansSerif()
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
            goto L1c
        L50:
            androidx.compose.ui.text.font.FontFamily$Companion r1 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r1 = r1.getSerif()
            java.lang.String r1 = r1.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L69
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r0 = r0.getSerif()
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
            goto L1c
        L69:
            java.lang.String r0 = r24.getFamily()
            androidx.compose.ui.text.font.FontFamily r0 = optionalFontFamilyFromName(r0)
            goto L1c
        L72:
            androidx.compose.ui.text.SpanStyle r0 = new androidx.compose.ui.text.SpanStyle
            r1 = r0
            r22 = 65503(0xffdf, float:9.1789E-41)
            r23 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23)
            return r0
    }
}
