package androidx.compose.ui.text.android;
/* compiled from: TextAndroidCanvas.android.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JH\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J*\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/android/CanvasCompatS;", "", "()V", "drawGlyphs", "", "canvas", "Landroid/graphics/Canvas;", "glyphIds", "", "glyphIdOffset", "", "positions", "", "positionOffset", "glyphCount", "font", "Landroid/graphics/fonts/Font;", "paint", "Landroid/graphics/Paint;", "drawPatch", "patch", "Landroid/graphics/NinePatch;", "dst", "Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CanvasCompatS {
    public static final androidx.compose.ui.text.android.CanvasCompatS INSTANCE = null;

    static {
            androidx.compose.ui.text.android.CanvasCompatS r0 = new androidx.compose.ui.text.android.CanvasCompatS
            r0.<init>()
            androidx.compose.ui.text.android.CanvasCompatS.INSTANCE = r0
            return
    }

    private CanvasCompatS() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void drawGlyphs(android.graphics.Canvas r1, int[] r2, int r3, float[] r4, int r5, int r6, android.graphics.fonts.Font r7, android.graphics.Paint r8) {
            r0 = this;
            r1.drawGlyphs(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public final void drawPatch(android.graphics.Canvas r1, android.graphics.NinePatch r2, android.graphics.Rect r3, android.graphics.Paint r4) {
            r0 = this;
            r1.drawPatch(r2, r3, r4)
            return
    }

    public final void drawPatch(android.graphics.Canvas r1, android.graphics.NinePatch r2, android.graphics.RectF r3, android.graphics.Paint r4) {
            r0 = this;
            r1.drawPatch(r2, r3, r4)
            return
    }
}
