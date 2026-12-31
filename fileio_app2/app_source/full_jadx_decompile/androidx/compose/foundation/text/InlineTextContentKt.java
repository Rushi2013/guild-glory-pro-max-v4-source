package androidx.compose.foundation.text;
/* compiled from: InlineTextContent.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"INLINE_CONTENT_TAG", "", "REPLACEMENT_CHAR", "appendInlineContent", "", "Landroidx/compose/ui/text/AnnotatedString$Builder;", "id", "alternateText", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InlineTextContentKt {
    public static final java.lang.String INLINE_CONTENT_TAG = "androidx.compose.foundation.text.inlineContent";
    private static final java.lang.String REPLACEMENT_CHAR = "�";

    public static final void appendInlineContent(androidx.compose.ui.text.AnnotatedString.Builder r1, java.lang.String r2, java.lang.String r3) {
            r0 = r3
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L15
            java.lang.String r0 = "androidx.compose.foundation.text.inlineContent"
            r1.pushStringAnnotation(r0, r2)
            r1.append(r3)
            r1.pop()
            return
        L15:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "alternateText can't be an empty string."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public static /* synthetic */ void appendInlineContent$default(androidx.compose.ui.text.AnnotatedString.Builder r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L7
            java.lang.String r2 = "�"
        L7:
            appendInlineContent(r0, r1, r2)
            return
    }
}
