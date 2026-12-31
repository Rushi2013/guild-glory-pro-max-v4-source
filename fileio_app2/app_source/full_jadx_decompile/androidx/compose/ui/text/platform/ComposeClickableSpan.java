package androidx.compose.ui.text.platform;
/* compiled from: URLSpanCache.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/platform/ComposeClickableSpan;", "Landroid/text/style/ClickableSpan;", "link", "Landroidx/compose/ui/text/LinkAnnotation;", "(Landroidx/compose/ui/text/LinkAnnotation;)V", "onClick", "", "widget", "Landroid/view/View;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ComposeClickableSpan extends android.text.style.ClickableSpan {
    private final androidx.compose.ui.text.LinkAnnotation link;

    public ComposeClickableSpan(androidx.compose.ui.text.LinkAnnotation r1) {
            r0 = this;
            r0.<init>()
            r0.link = r1
            return
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(android.view.View r2) {
            r1 = this;
            androidx.compose.ui.text.LinkAnnotation r2 = r1.link
            androidx.compose.ui.text.LinkInteractionListener r2 = r2.getLinkInteractionListener()
            if (r2 == 0) goto Ld
            androidx.compose.ui.text.LinkAnnotation r0 = r1.link
            r2.onClick(r0)
        Ld:
            return
    }
}
