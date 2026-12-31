package androidx.compose.ui.text.android.style;
/* compiled from: ShadowSpan.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/android/style/ShadowSpan;", "Landroid/text/style/CharacterStyle;", "color", "", "offsetX", "", "offsetY", "radius", "(IFFF)V", "getColor", "()I", "getOffsetX", "()F", "getOffsetY", "getRadius", "updateDrawState", "", "tp", "Landroid/text/TextPaint;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShadowSpan extends android.text.style.CharacterStyle {
    public static final int $stable = 0;
    private final int color;
    private final float offsetX;
    private final float offsetY;
    private final float radius;

    static {
            return
    }

    public ShadowSpan(int r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.color = r1
            r0.offsetX = r2
            r0.offsetY = r3
            r0.radius = r4
            return
    }

    public final int getColor() {
            r1 = this;
            int r0 = r1.color
            return r0
    }

    public final float getOffsetX() {
            r1 = this;
            float r0 = r1.offsetX
            return r0
    }

    public final float getOffsetY() {
            r1 = this;
            float r0 = r1.offsetY
            return r0
    }

    public final float getRadius() {
            r1 = this;
            float r0 = r1.radius
            return r0
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(android.text.TextPaint r5) {
            r4 = this;
            float r0 = r4.radius
            float r1 = r4.offsetX
            float r2 = r4.offsetY
            int r3 = r4.color
            r5.setShadowLayer(r0, r1, r2, r3)
            return
    }
}
