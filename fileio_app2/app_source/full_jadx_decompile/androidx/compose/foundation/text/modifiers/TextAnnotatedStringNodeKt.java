package androidx.compose.foundation.text.modifiers;
/* compiled from: TextAnnotatedStringNode.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"hasLinks", "", "Landroidx/compose/ui/text/AnnotatedString;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextAnnotatedStringNodeKt {
    public static final boolean hasLinks(androidx.compose.ui.text.AnnotatedString r2) {
            r0 = 0
            int r1 = r2.length()
            boolean r2 = r2.hasLinkAnnotations(r0, r1)
            return r2
    }
}
