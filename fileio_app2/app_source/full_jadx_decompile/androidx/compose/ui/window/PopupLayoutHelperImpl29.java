package androidx.compose.ui.window;
/* compiled from: AndroidPopup.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Landroidx/compose/ui/window/PopupLayoutHelperImpl29;", "Landroidx/compose/ui/window/PopupLayoutHelperImpl;", "()V", "setGestureExclusionRects", "", "composeView", "Landroid/view/View;", "width", "", "height", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PopupLayoutHelperImpl29 extends androidx.compose.ui.window.PopupLayoutHelperImpl {
    public PopupLayoutHelperImpl29() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.window.PopupLayoutHelperImpl, androidx.compose.ui.window.PopupLayoutHelper
    public void setGestureExclusionRects(android.view.View r4, int r5, int r6) {
            r3 = this;
            r0 = 1
            android.graphics.Rect[] r0 = new android.graphics.Rect[r0]
            android.graphics.Rect r1 = new android.graphics.Rect
            r2 = 0
            r1.<init>(r2, r2, r5, r6)
            r0[r2] = r1
            java.util.List r5 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            r4.setSystemGestureExclusionRects(r5)
            return
    }
}
