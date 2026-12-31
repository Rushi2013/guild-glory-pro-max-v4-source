package androidx.compose.ui.text.android;
/* compiled from: TextAndroidCanvas.android.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\fH\u0007J \u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u000bH\u0007JH\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J8\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0018\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dH\u0007JX\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\t2\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010)\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006*"}, d2 = {"Landroidx/compose/ui/text/android/CanvasCompatQ;", "", "()V", "disableZ", "", "canvas", "Landroid/graphics/Canvas;", "drawColor", "color", "", "mode", "Landroid/graphics/BlendMode;", "", "drawDoubleRoundRect", "outer", "Landroid/graphics/RectF;", "outerRx", "", "outerRy", "inner", "innerRx", "innerRy", "paint", "Landroid/graphics/Paint;", "outerRadii", "", "innerRadii", "drawRenderNode", "renderNode", "Landroid/graphics/RenderNode;", "drawTextRun", "text", "Landroid/graphics/text/MeasuredText;", "start", "end", "contextStart", "contextEnd", "x", "y", "isRtl", "", "enableZ", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CanvasCompatQ {
    public static final androidx.compose.ui.text.android.CanvasCompatQ INSTANCE = null;

    static {
            androidx.compose.ui.text.android.CanvasCompatQ r0 = new androidx.compose.ui.text.android.CanvasCompatQ
            r0.<init>()
            androidx.compose.ui.text.android.CanvasCompatQ.INSTANCE = r0
            return
    }

    private CanvasCompatQ() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void disableZ(android.graphics.Canvas r1) {
            r0 = this;
            r1.disableZ()
            return
    }

    public final void drawColor(android.graphics.Canvas r1, int r2, android.graphics.BlendMode r3) {
            r0 = this;
            r1.drawColor(r2, r3)
            return
    }

    public final void drawColor(android.graphics.Canvas r1, long r2) {
            r0 = this;
            r1.drawColor(r2)
            return
    }

    public final void drawColor(android.graphics.Canvas r1, long r2, android.graphics.BlendMode r4) {
            r0 = this;
            r1.drawColor(r2, r4)
            return
    }

    public final void drawDoubleRoundRect(android.graphics.Canvas r1, android.graphics.RectF r2, float r3, float r4, android.graphics.RectF r5, float r6, float r7, android.graphics.Paint r8) {
            r0 = this;
            r1.drawDoubleRoundRect(r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public final void drawDoubleRoundRect(android.graphics.Canvas r1, android.graphics.RectF r2, float[] r3, android.graphics.RectF r4, float[] r5, android.graphics.Paint r6) {
            r0 = this;
            r1.drawDoubleRoundRect(r2, r3, r4, r5, r6)
            return
    }

    public final void drawRenderNode(android.graphics.Canvas r1, android.graphics.RenderNode r2) {
            r0 = this;
            r1.drawRenderNode(r2)
            return
    }

    public final void drawTextRun(android.graphics.Canvas r1, android.graphics.text.MeasuredText r2, int r3, int r4, int r5, int r6, float r7, float r8, boolean r9, android.graphics.Paint r10) {
            r0 = this;
            r1.drawTextRun(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public final void enableZ(android.graphics.Canvas r1) {
            r0 = this;
            r1.enableZ()
            return
    }
}
