package androidx.compose.ui.graphics;
/* compiled from: CanvasUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/CanvasZHelper;", "", "()V", "enableZ", "", "canvas", "Landroid/graphics/Canvas;", "enable", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CanvasZHelper {
    public static final androidx.compose.ui.graphics.CanvasZHelper INSTANCE = null;

    static {
            androidx.compose.ui.graphics.CanvasZHelper r0 = new androidx.compose.ui.graphics.CanvasZHelper
            r0.<init>()
            androidx.compose.ui.graphics.CanvasZHelper.INSTANCE = r0
            return
    }

    private CanvasZHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void enableZ(android.graphics.Canvas r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L6
            r1.enableZ()
            goto L9
        L6:
            r1.disableZ()
        L9:
            return
    }
}
