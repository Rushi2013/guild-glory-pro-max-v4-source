package androidx.compose.foundation.text;
/* compiled from: TextLinkScope.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/text/TextAnnotatorScope;", "", "builder", "Landroidx/compose/ui/text/AnnotatedString$Builder;", "(Landroidx/compose/ui/text/AnnotatedString$Builder;)V", "replaceStyle", "", "style", "Landroidx/compose/ui/text/SpanStyle;", "start", "", "end", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextAnnotatorScope {
    private final androidx.compose.ui.text.AnnotatedString.Builder builder;

    public TextAnnotatorScope(androidx.compose.ui.text.AnnotatedString.Builder r1) {
            r0 = this;
            r0.<init>()
            r0.builder = r1
            return
    }

    public final void replaceStyle(androidx.compose.ui.text.SpanStyle r2, int r3, int r4) {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString$Builder r0 = r1.builder
            r0.addStyle(r2, r3, r4)
            return
    }
}
