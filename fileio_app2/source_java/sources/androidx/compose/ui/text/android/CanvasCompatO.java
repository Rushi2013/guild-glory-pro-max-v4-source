package androidx.compose.ui.text.android;
/* compiled from: TextAndroidCanvas.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\fH\u0007J0\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J0\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0012H\u0007¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/android/CanvasCompatO;", "", "()V", "clipOutPath", "", "canvas", "Landroid/graphics/Canvas;", "path", "Landroid/graphics/Path;", "clipOutRect", "rect", "Landroid/graphics/Rect;", "Landroid/graphics/RectF;", "left", "", "top", "right", "bottom", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CanvasCompatO {
    public static final androidx.compose.ui.text.android.CanvasCompatO INSTANCE = null;

    static {
            androidx.compose.ui.text.android.CanvasCompatO r0 = new androidx.compose.ui.text.android.CanvasCompatO
            r0.<init>()
            androidx.compose.ui.text.android.CanvasCompatO.INSTANCE = r0
            return
    }

    private CanvasCompatO() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean clipOutPath(android.graphics.Canvas r1, android.graphics.Path r2) {
            r0 = this;
            boolean r1 = r1.clipOutPath(r2)
            return r1
    }

    public final boolean clipOutRect(android.graphics.Canvas r1, float r2, float r3, float r4, float r5) {
            r0 = this;
            boolean r1 = r1.clipOutRect(r2, r3, r4, r5)
            return r1
    }

    public final boolean clipOutRect(android.graphics.Canvas r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            boolean r1 = r1.clipOutRect(r2, r3, r4, r5)
            return r1
    }

    public final boolean clipOutRect(android.graphics.Canvas r1, android.graphics.Rect r2) {
            r0 = this;
            boolean r1 = r1.clipOutRect(r2)
            return r1
    }

    public final boolean clipOutRect(android.graphics.Canvas r1, android.graphics.RectF r2) {
            r0 = this;
            boolean r1 = r1.clipOutRect(r2)
            return r1
    }
}
