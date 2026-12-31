package androidx.compose.ui.text.android;
/* compiled from: TextAndroidCanvas.android.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0005\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JX\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007JX\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/android/CanvasCompatM;", "", "()V", "drawTextRun", "", "canvas", "Landroid/graphics/Canvas;", "text", "", "index", "", "count", "contextIndex", "contextCount", "x", "", "y", "isRtl", "", "paint", "Landroid/graphics/Paint;", "", "start", "end", "contextStart", "contextEnd", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CanvasCompatM {
    public static final androidx.compose.ui.text.android.CanvasCompatM INSTANCE = null;

    static {
            androidx.compose.ui.text.android.CanvasCompatM r0 = new androidx.compose.ui.text.android.CanvasCompatM
            r0.<init>()
            androidx.compose.ui.text.android.CanvasCompatM.INSTANCE = r0
            return
    }

    private CanvasCompatM() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void drawTextRun(android.graphics.Canvas r1, java.lang.CharSequence r2, int r3, int r4, int r5, int r6, float r7, float r8, boolean r9, android.graphics.Paint r10) {
            r0 = this;
            r1.drawTextRun(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public final void drawTextRun(android.graphics.Canvas r1, char[] r2, int r3, int r4, int r5, int r6, float r7, float r8, boolean r9, android.graphics.Paint r10) {
            r0 = this;
            r1.drawTextRun(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }
}
