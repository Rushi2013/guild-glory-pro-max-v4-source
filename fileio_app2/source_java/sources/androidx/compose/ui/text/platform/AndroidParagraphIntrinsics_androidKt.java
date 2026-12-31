package androidx.compose.ui.text.platform;
/* compiled from: AndroidParagraphIntrinsics.android.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aP\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\f0\u000b2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"hasEmojiCompat", "", "Landroidx/compose/ui/text/TextStyle;", "getHasEmojiCompat", "(Landroidx/compose/ui/text/TextStyle;)Z", "ActualParagraphIntrinsics", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "text", "", "style", "spanStyles", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "placeholders", "Landroidx/compose/ui/text/Placeholder;", "density", "Landroidx/compose/ui/unit/Density;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "resolveTextDirectionHeuristics", "", "textDirection", "Landroidx/compose/ui/text/style/TextDirection;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "resolveTextDirectionHeuristics-HklW4sA", "(ILandroidx/compose/ui/text/intl/LocaleList;)I", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidParagraphIntrinsics_androidKt {
    public static final androidx.compose.ui.text.ParagraphIntrinsics ActualParagraphIntrinsics(java.lang.String r8, androidx.compose.ui.text.TextStyle r9, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>> r10, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>> r11, androidx.compose.ui.unit.Density r12, androidx.compose.ui.text.font.FontFamily.Resolver r13) {
            androidx.compose.ui.text.platform.AndroidParagraphIntrinsics r7 = new androidx.compose.ui.text.platform.AndroidParagraphIntrinsics
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.text.ParagraphIntrinsics r7 = (androidx.compose.ui.text.ParagraphIntrinsics) r7
            return r7
    }

    public static final /* synthetic */ boolean access$getHasEmojiCompat(androidx.compose.ui.text.TextStyle r0) {
            boolean r0 = getHasEmojiCompat(r0)
            return r0
    }

    private static final boolean getHasEmojiCompat(androidx.compose.ui.text.TextStyle r1) {
            androidx.compose.ui.text.PlatformTextStyle r1 = r1.getPlatformStyle()
            if (r1 == 0) goto L15
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r1.getParagraphStyle()
            if (r1 == 0) goto L15
            int r1 = r1.m5713getEmojiSupportMatch_3YsG6Y()
            androidx.compose.ui.text.EmojiSupportMatch r1 = androidx.compose.ui.text.EmojiSupportMatch.m5636boximpl(r1)
            goto L16
        L15:
            r1 = 0
        L16:
            androidx.compose.ui.text.EmojiSupportMatch$Companion r0 = androidx.compose.ui.text.EmojiSupportMatch.Companion
            int r0 = r0.m5645getNone_3YsG6Y()
            if (r1 != 0) goto L20
            r1 = 0
            goto L28
        L20:
            int r1 = r1.m5642unboximpl()
            boolean r1 = androidx.compose.ui.text.EmojiSupportMatch.m5639equalsimpl0(r1, r0)
        L28:
            r1 = r1 ^ 1
            return r1
    }

    /* renamed from: resolveTextDirectionHeuristics-HklW4sA  reason: not valid java name */
    public static final int m6042resolveTextDirectionHeuristicsHklW4sA(int r5, androidx.compose.ui.text.intl.LocaleList r6) {
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6203getContentOrLtrs_7Xco()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r5, r0)
            r1 = 2
            if (r0 == 0) goto Le
            goto L6d
        Le:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6204getContentOrRtls_7Xco()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r5, r0)
            r2 = 3
            if (r0 == 0) goto L1d
        L1b:
            r1 = r2
            goto L6d
        L1d:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6205getLtrs_7Xco()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r5, r0)
            r3 = 0
            if (r0 == 0) goto L2c
            r1 = r3
            goto L6d
        L2c:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6206getRtls_7Xco()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r5, r0)
            r4 = 1
            if (r0 == 0) goto L3b
            r1 = r4
            goto L6d
        L3b:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6202getContents_7Xco()
            boolean r0 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r5, r0)
            if (r0 == 0) goto L49
            r5 = r4
            goto L53
        L49:
            androidx.compose.ui.text.style.TextDirection$Companion r0 = androidx.compose.ui.text.style.TextDirection.Companion
            int r0 = r0.m6207getUnspecifieds_7Xco()
            boolean r5 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r5, r0)
        L53:
            if (r5 == 0) goto L6e
            if (r6 == 0) goto L61
            androidx.compose.ui.text.intl.Locale r5 = r6.get(r3)
            java.util.Locale r5 = r5.getPlatformLocale()
            if (r5 != 0) goto L65
        L61:
            java.util.Locale r5 = java.util.Locale.getDefault()
        L65:
            int r5 = androidx.core.text.TextUtilsCompat.getLayoutDirectionFromLocale(r5)
            if (r5 == 0) goto L6d
            if (r5 == r4) goto L1b
        L6d:
            return r1
        L6e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Invalid TextDirection."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    /* renamed from: resolveTextDirectionHeuristics-HklW4sA$default  reason: not valid java name */
    public static /* synthetic */ int m6043resolveTextDirectionHeuristicsHklW4sA$default(int r0, androidx.compose.ui.text.intl.LocaleList r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            int r0 = m6042resolveTextDirectionHeuristicsHklW4sA(r0, r1)
            return r0
    }
}
