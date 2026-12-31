package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0017ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/platform/CalculateMatrixToWindowApi29;", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "()V", "tmpMatrix", "Landroid/graphics/Matrix;", "tmpPosition", "", "calculateMatrixToWindow", "", "view", "Landroid/view/View;", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "calculateMatrixToWindow-EL8BTi8", "(Landroid/view/View;[F)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CalculateMatrixToWindowApi29 implements androidx.compose.ui.platform.CalculateMatrixToWindow {
    private final android.graphics.Matrix tmpMatrix;
    private final int[] tmpPosition;

    public CalculateMatrixToWindowApi29() {
            r1 = this;
            r1.<init>()
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r1.tmpMatrix = r0
            r0 = 2
            int[] r0 = new int[r0]
            r1.tmpPosition = r0
            return
    }

    @Override // androidx.compose.ui.platform.CalculateMatrixToWindow
    /* renamed from: calculateMatrixToWindow-EL8BTi8 */
    public void mo5514calculateMatrixToWindowEL8BTi8(android.view.View r6, float[] r7) {
            r5 = this;
            android.graphics.Matrix r0 = r5.tmpMatrix
            r0.reset()
            android.graphics.Matrix r0 = r5.tmpMatrix
            r6.transformMatrixToGlobal(r0)
            android.view.ViewParent r0 = r6.getParent()
        Le:
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L1a
            r6 = r0
            android.view.View r6 = (android.view.View) r6
            android.view.ViewParent r0 = r6.getParent()
            goto Le
        L1a:
            int[] r0 = r5.tmpPosition
            r6.getLocationOnScreen(r0)
            int[] r0 = r5.tmpPosition
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r4 = r0[r3]
            r6.getLocationInWindow(r0)
            int[] r6 = r5.tmpPosition
            r0 = r6[r1]
            r6 = r6[r3]
            android.graphics.Matrix r1 = r5.tmpMatrix
            int r0 = r0 - r2
            float r0 = (float) r0
            int r6 = r6 - r4
            float r6 = (float) r6
            r1.postTranslate(r0, r6)
            android.graphics.Matrix r6 = r5.tmpMatrix
            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3711setFromtUYjHk(r7, r6)
            return
    }
}
