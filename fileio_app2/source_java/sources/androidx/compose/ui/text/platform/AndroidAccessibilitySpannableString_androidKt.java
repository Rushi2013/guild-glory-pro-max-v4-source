package androidx.compose.ui.text.platform;
/* compiled from: AndroidAccessibilitySpannableString.android.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a$\u0010\f\u001a\u00020\u0002*\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007\u001a\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011*\b\u0012\u0004\u0012\u00020\u00130\u0011H\u0002¨\u0006\u0014"}, d2 = {"setSpanStyle", "", "Landroid/text/SpannableString;", "spanStyle", "Landroidx/compose/ui/text/SpanStyle;", "start", "", "end", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "toAccessibilitySpannableString", "Landroidx/compose/ui/text/AnnotatedString;", "urlSpanCache", "Landroidx/compose/ui/text/platform/URLSpanCache;", "toUrlLink", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/LinkAnnotation$Url;", "Landroidx/compose/ui/text/LinkAnnotation;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidAccessibilitySpannableString_androidKt {
    private static final void setSpanStyle(android.text.SpannableString r17, androidx.compose.ui.text.SpanStyle r18, int r19, int r20, androidx.compose.ui.unit.Density r21, androidx.compose.ui.text.font.FontFamily.Resolver r22) {
            r0 = r17
            r7 = r19
            r8 = r20
            r9 = r0
            android.text.Spannable r9 = (android.text.Spannable) r9
            long r1 = r18.m5734getColor0d7_KjU()
            androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.m6063setColorRPmYEkk(r9, r1, r7, r8)
            long r2 = r18.m5735getFontSizeXSAIIZE()
            r1 = r9
            r4 = r21
            r5 = r19
            r6 = r20
            androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.m6064setFontSizeKmRG4DE(r1, r2, r4, r5, r6)
            androidx.compose.ui.text.font.FontWeight r1 = r18.getFontWeight()
            r2 = 33
            if (r1 != 0) goto L2c
            androidx.compose.ui.text.font.FontStyle r1 = r18.m5736getFontStyle4Lr2A7w()
            if (r1 == 0) goto L55
        L2c:
            androidx.compose.ui.text.font.FontWeight r1 = r18.getFontWeight()
            if (r1 != 0) goto L38
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r1 = r1.getNormal()
        L38:
            androidx.compose.ui.text.font.FontStyle r3 = r18.m5736getFontStyle4Lr2A7w()
            if (r3 == 0) goto L43
            int r3 = r3.m5897unboximpl()
            goto L49
        L43:
            androidx.compose.ui.text.font.FontStyle$Companion r3 = androidx.compose.ui.text.font.FontStyle.Companion
            int r3 = r3.m5901getNormal_LCdwA()
        L49:
            android.text.style.StyleSpan r4 = new android.text.style.StyleSpan
            int r1 = androidx.compose.ui.text.font.AndroidFontUtils_androidKt.m5848getAndroidTypefaceStyleFO1MlWM(r1, r3)
            r4.<init>(r1)
            r0.setSpan(r4, r7, r8, r2)
        L55:
            androidx.compose.ui.text.font.FontFamily r1 = r18.getFontFamily()
            if (r1 == 0) goto Lb1
            androidx.compose.ui.text.font.FontFamily r1 = r18.getFontFamily()
            boolean r1 = r1 instanceof androidx.compose.ui.text.font.GenericFontFamily
            if (r1 == 0) goto L76
            android.text.style.TypefaceSpan r1 = new android.text.style.TypefaceSpan
            androidx.compose.ui.text.font.FontFamily r3 = r18.getFontFamily()
            androidx.compose.ui.text.font.GenericFontFamily r3 = (androidx.compose.ui.text.font.GenericFontFamily) r3
            java.lang.String r3 = r3.getName()
            r1.<init>(r3)
            r0.setSpan(r1, r7, r8, r2)
            goto Lb1
        L76:
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 28
            if (r1 < r3) goto Lb1
            androidx.compose.ui.text.font.FontFamily r11 = r18.getFontFamily()
            androidx.compose.ui.text.font.FontSynthesis r1 = r18.m5737getFontSynthesisZQGJjVo()
            if (r1 == 0) goto L8b
            int r1 = r1.m5910unboximpl()
            goto L91
        L8b:
            androidx.compose.ui.text.font.FontSynthesis$Companion r1 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r1 = r1.m5911getAllGVVA2EU()
        L91:
            r14 = r1
            r15 = 6
            r16 = 0
            r12 = 0
            r13 = 0
            r10 = r22
            androidx.compose.runtime.State r1 = androidx.compose.ui.text.font.FontFamily.Resolver.m5868resolveDPcqOEQ$default(r10, r11, r12, r13, r14, r15, r16)
            java.lang.Object r1 = r1.getValue()
            java.lang.String r3 = "null cannot be cast to non-null type android.graphics.Typeface"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            androidx.compose.ui.text.platform.Api28Impl r3 = androidx.compose.ui.text.platform.Api28Impl.INSTANCE
            android.text.style.TypefaceSpan r1 = r3.createTypefaceSpan(r1)
            r0.setSpan(r1, r7, r8, r2)
        Lb1:
            androidx.compose.ui.text.style.TextDecoration r1 = r18.getTextDecoration()
            if (r1 == 0) goto Le7
            androidx.compose.ui.text.style.TextDecoration r1 = r18.getTextDecoration()
            androidx.compose.ui.text.style.TextDecoration$Companion r3 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r3 = r3.getUnderline()
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto Lcf
            android.text.style.UnderlineSpan r1 = new android.text.style.UnderlineSpan
            r1.<init>()
            r0.setSpan(r1, r7, r8, r2)
        Lcf:
            androidx.compose.ui.text.style.TextDecoration r1 = r18.getTextDecoration()
            androidx.compose.ui.text.style.TextDecoration$Companion r3 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r3 = r3.getLineThrough()
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto Le7
            android.text.style.StrikethroughSpan r1 = new android.text.style.StrikethroughSpan
            r1.<init>()
            r0.setSpan(r1, r7, r8, r2)
        Le7:
            androidx.compose.ui.text.style.TextGeometricTransform r1 = r18.getTextGeometricTransform()
            if (r1 == 0) goto Lfd
            android.text.style.ScaleXSpan r1 = new android.text.style.ScaleXSpan
            androidx.compose.ui.text.style.TextGeometricTransform r3 = r18.getTextGeometricTransform()
            float r3 = r3.getScaleX()
            r1.<init>(r3)
            r0.setSpan(r1, r7, r8, r2)
        Lfd:
            androidx.compose.ui.text.intl.LocaleList r0 = r18.getLocaleList()
            androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.setLocaleList(r9, r0, r7, r8)
            long r0 = r18.m5732getBackground0d7_KjU()
            androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt.m6061setBackgroundRPmYEkk(r9, r0, r7, r8)
            return
    }

    public static final android.text.SpannableString toAccessibilitySpannableString(androidx.compose.ui.text.AnnotatedString r36, androidx.compose.ui.unit.Density r37, androidx.compose.ui.text.font.FontFamily.Resolver r38, androidx.compose.ui.text.platform.URLSpanCache r39) {
            r0 = r36
            r1 = r39
            android.text.SpannableString r8 = new android.text.SpannableString
            java.lang.String r2 = r36.getText()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r8.<init>(r2)
            java.util.List r9 = r36.getSpanStylesOrNull$ui_text_release()
            r10 = 0
            if (r9 == 0) goto L66
            int r11 = r9.size()
            r12 = r10
        L1b:
            if (r12 >= r11) goto L66
            java.lang.Object r2 = r9.get(r12)
            androidx.compose.ui.text.AnnotatedString$Range r2 = (androidx.compose.ui.text.AnnotatedString.Range) r2
            java.lang.Object r3 = r2.component1()
            r13 = r3
            androidx.compose.ui.text.SpanStyle r13 = (androidx.compose.ui.text.SpanStyle) r13
            int r4 = r2.component2()
            int r5 = r2.component3()
            r34 = 65503(0xffdf, float:9.1789E-41)
            r35 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            androidx.compose.ui.text.SpanStyle r3 = androidx.compose.ui.text.SpanStyle.m5725copyGSF8kmg$default(r13, r14, r16, r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r30, r31, r32, r33, r34, r35)
            r2 = r8
            r6 = r37
            r7 = r38
            setSpanStyle(r2, r3, r4, r5, r6, r7)
            int r12 = r12 + 1
            goto L1b
        L66:
            int r2 = r36.length()
            java.util.List r2 = r0.getTtsAnnotations(r10, r2)
            int r3 = r2.size()
            r4 = r10
        L73:
            r5 = 33
            if (r4 >= r3) goto L95
            java.lang.Object r6 = r2.get(r4)
            androidx.compose.ui.text.AnnotatedString$Range r6 = (androidx.compose.ui.text.AnnotatedString.Range) r6
            java.lang.Object r7 = r6.component1()
            androidx.compose.ui.text.TtsAnnotation r7 = (androidx.compose.ui.text.TtsAnnotation) r7
            int r9 = r6.component2()
            int r6 = r6.component3()
            android.text.style.TtsSpan r7 = androidx.compose.ui.text.platform.extensions.TtsAnnotationExtensions_androidKt.toSpan(r7)
            r8.setSpan(r7, r9, r6, r5)
            int r4 = r4 + 1
            goto L73
        L95:
            int r2 = r36.length()
            java.util.List r2 = r0.getUrlAnnotations(r10, r2)
            int r3 = r2.size()
            r4 = r10
        La2:
            if (r4 >= r3) goto Lc2
            java.lang.Object r6 = r2.get(r4)
            androidx.compose.ui.text.AnnotatedString$Range r6 = (androidx.compose.ui.text.AnnotatedString.Range) r6
            java.lang.Object r7 = r6.component1()
            androidx.compose.ui.text.UrlAnnotation r7 = (androidx.compose.ui.text.UrlAnnotation) r7
            int r9 = r6.component2()
            int r6 = r6.component3()
            android.text.style.URLSpan r7 = r1.toURLSpan(r7)
            r8.setSpan(r7, r9, r6, r5)
            int r4 = r4 + 1
            goto La2
        Lc2:
            int r2 = r36.length()
            java.util.List r0 = r0.getLinkAnnotations(r10, r2)
            int r2 = r0.size()
        Lce:
            if (r10 >= r2) goto L10c
            java.lang.Object r3 = r0.get(r10)
            androidx.compose.ui.text.AnnotatedString$Range r3 = (androidx.compose.ui.text.AnnotatedString.Range) r3
            java.lang.Object r4 = r3.getItem()
            androidx.compose.ui.text.LinkAnnotation r4 = (androidx.compose.ui.text.LinkAnnotation) r4
            boolean r6 = r4 instanceof androidx.compose.ui.text.LinkAnnotation.Url
            if (r6 == 0) goto Lfa
            androidx.compose.ui.text.LinkInteractionListener r4 = r4.getLinkInteractionListener()
            if (r4 != 0) goto Lfa
            androidx.compose.ui.text.AnnotatedString$Range r4 = toUrlLink(r3)
            android.text.style.URLSpan r4 = r1.toURLSpan(r4)
            int r6 = r3.getStart()
            int r3 = r3.getEnd()
            r8.setSpan(r4, r6, r3, r5)
            goto L109
        Lfa:
            android.text.style.ClickableSpan r4 = r1.toClickableSpan(r3)
            int r6 = r3.getStart()
            int r3 = r3.getEnd()
            r8.setSpan(r4, r6, r3, r5)
        L109:
            int r10 = r10 + 1
            goto Lce
        L10c:
            return r8
    }

    private static final androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation.Url> toUrlLink(androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation> r3) {
            androidx.compose.ui.text.AnnotatedString$Range r0 = new androidx.compose.ui.text.AnnotatedString$Range
            java.lang.Object r1 = r3.getItem()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            androidx.compose.ui.text.LinkAnnotation$Url r1 = (androidx.compose.ui.text.LinkAnnotation.Url) r1
            int r2 = r3.getStart()
            int r3 = r3.getEnd()
            r0.<init>(r1, r2, r3)
            return r0
    }
}
