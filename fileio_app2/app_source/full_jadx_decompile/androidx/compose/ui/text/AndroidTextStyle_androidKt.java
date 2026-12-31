package androidx.compose.ui.text;
/* compiled from: AndroidTextStyle.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\u001a\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0000\u001a\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f\u001a\u001e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"DefaultIncludeFontPadding", "", "createPlatformTextStyle", "Landroidx/compose/ui/text/PlatformTextStyle;", "spanStyle", "Landroidx/compose/ui/text/PlatformSpanStyle;", "paragraphStyle", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "lerp", "start", "stop", "fraction", "", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidTextStyle_androidKt {
    public static final boolean DefaultIncludeFontPadding = false;

    public static final androidx.compose.ui.text.PlatformTextStyle createPlatformTextStyle(androidx.compose.ui.text.PlatformSpanStyle r1, androidx.compose.ui.text.PlatformParagraphStyle r2) {
            androidx.compose.ui.text.PlatformTextStyle r0 = new androidx.compose.ui.text.PlatformTextStyle
            r0.<init>(r1, r2)
            return r0
    }

    public static final androidx.compose.ui.text.PlatformParagraphStyle lerp(androidx.compose.ui.text.PlatformParagraphStyle r3, androidx.compose.ui.text.PlatformParagraphStyle r4, float r5) {
            boolean r0 = r3.getIncludeFontPadding()
            boolean r1 = r4.getIncludeFontPadding()
            if (r0 != r1) goto Lb
            return r3
        Lb:
            androidx.compose.ui.text.PlatformParagraphStyle r0 = new androidx.compose.ui.text.PlatformParagraphStyle
            int r1 = r3.m5713getEmojiSupportMatch_3YsG6Y()
            androidx.compose.ui.text.EmojiSupportMatch r1 = androidx.compose.ui.text.EmojiSupportMatch.m5636boximpl(r1)
            int r2 = r4.m5713getEmojiSupportMatch_3YsG6Y()
            androidx.compose.ui.text.EmojiSupportMatch r2 = androidx.compose.ui.text.EmojiSupportMatch.m5636boximpl(r2)
            java.lang.Object r1 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r1, r2, r5)
            androidx.compose.ui.text.EmojiSupportMatch r1 = (androidx.compose.ui.text.EmojiSupportMatch) r1
            int r1 = r1.m5642unboximpl()
            boolean r3 = r3.getIncludeFontPadding()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r4 = r4.getIncludeFontPadding()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.Object r3 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r3, r4, r5)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4 = 0
            r0.<init>(r1, r3, r4)
            return r0
    }

    public static final androidx.compose.ui.text.PlatformSpanStyle lerp(androidx.compose.ui.text.PlatformSpanStyle r0, androidx.compose.ui.text.PlatformSpanStyle r1, float r2) {
            return r0
    }
}
