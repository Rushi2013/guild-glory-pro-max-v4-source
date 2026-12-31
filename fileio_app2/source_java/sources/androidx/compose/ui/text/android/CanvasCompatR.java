package androidx.compose.ui.text.android;
/* compiled from: TextAndroidCanvas.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0007J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fH\u0007¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/android/CanvasCompatR;", "", "()V", "quickReject", "", "canvas", "Landroid/graphics/Canvas;", "path", "Landroid/graphics/Path;", "rect", "Landroid/graphics/RectF;", "left", "", "top", "right", "bottom", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CanvasCompatR {
    public static final androidx.compose.ui.text.android.CanvasCompatR INSTANCE = null;

    static {
            androidx.compose.ui.text.android.CanvasCompatR r0 = new androidx.compose.ui.text.android.CanvasCompatR
            r0.<init>()
            androidx.compose.ui.text.android.CanvasCompatR.INSTANCE = r0
            return
    }

    private CanvasCompatR() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean quickReject(android.graphics.Canvas r1, float r2, float r3, float r4, float r5) {
            r0 = this;
            boolean r1 = r1.quickReject(r2, r3, r4, r5)
            return r1
    }

    public final boolean quickReject(android.graphics.Canvas r1, android.graphics.Path r2) {
            r0 = this;
            boolean r1 = r1.quickReject(r2)
            return r1
    }

    public final boolean quickReject(android.graphics.Canvas r1, android.graphics.RectF r2) {
            r0 = this;
            boolean r1 = r1.quickReject(r2)
            return r1
    }
}
