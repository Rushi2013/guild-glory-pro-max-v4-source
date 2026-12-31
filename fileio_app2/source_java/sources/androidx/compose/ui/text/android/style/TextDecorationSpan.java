package androidx.compose.ui.text.android.style;
/* compiled from: TextDecorationSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/android/style/TextDecorationSpan;", "Landroid/text/style/CharacterStyle;", "isUnderlineText", "", "isStrikethroughText", "(ZZ)V", "()Z", "updateDrawState", "", "textPaint", "Landroid/text/TextPaint;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextDecorationSpan extends android.text.style.CharacterStyle {
    public static final int $stable = 0;
    private final boolean isStrikethroughText;
    private final boolean isUnderlineText;

    static {
            return
    }

    public TextDecorationSpan(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.isUnderlineText = r1
            r0.isStrikethroughText = r2
            return
    }

    public final boolean isStrikethroughText() {
            r1 = this;
            boolean r0 = r1.isStrikethroughText
            return r0
    }

    public final boolean isUnderlineText() {
            r1 = this;
            boolean r0 = r1.isUnderlineText
            return r0
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            boolean r0 = r1.isUnderlineText
            r2.setUnderlineText(r0)
            boolean r0 = r1.isStrikethroughText
            r2.setStrikeThruText(r0)
            return
    }
}
