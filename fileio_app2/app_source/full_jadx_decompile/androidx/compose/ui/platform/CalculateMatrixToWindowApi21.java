package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\"\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u001e\u0010\u0011\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\u0016\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/platform/CalculateMatrixToWindowApi21;", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "tmpMatrix", "Landroidx/compose/ui/graphics/Matrix;", "([FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "tmpLocation", "", "[F", "calculateMatrixToWindow", "", "view", "Landroid/view/View;", "matrix", "calculateMatrixToWindow-EL8BTi8", "(Landroid/view/View;[F)V", "transformMatrixToWindow", "transformMatrixToWindow-EL8BTi8", "preConcat", "other", "Landroid/graphics/Matrix;", "preConcat-tU-YjHk", "([FLandroid/graphics/Matrix;)V", "preTranslate", "x", "", "y", "preTranslate-3XD1CNM", "([FFF)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CalculateMatrixToWindowApi21 implements androidx.compose.ui.platform.CalculateMatrixToWindow {
    private final int[] tmpLocation;
    private final float[] tmpMatrix;

    private CalculateMatrixToWindowApi21(float[] r1) {
            r0 = this;
            r0.<init>()
            r0.tmpMatrix = r1
            r1 = 2
            int[] r1 = new int[r1]
            r0.tmpLocation = r1
            return
    }

    public /* synthetic */ CalculateMatrixToWindowApi21(float[] r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    /* renamed from: preConcat-tU-YjHk  reason: not valid java name */
    private final void m5515preConcattUYjHk(float[] r2, android.graphics.Matrix r3) {
            r1 = this;
            float[] r0 = r1.tmpMatrix
            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3711setFromtUYjHk(r0, r3)
            float[] r3 = r1.tmpMatrix
            androidx.compose.ui.platform.AndroidComposeView_androidKt.m5509access$preTransformJiSxe2E(r2, r3)
            return
    }

    /* renamed from: preTranslate-3XD1CNM  reason: not valid java name */
    private final void m5516preTranslate3XD1CNM(float[] r2, float r3, float r4) {
            r1 = this;
            float[] r0 = r1.tmpMatrix
            androidx.compose.ui.platform.AndroidComposeView_androidKt.m5510access$preTranslatecG2Xzmc(r2, r3, r4, r0)
            return
    }

    /* renamed from: transformMatrixToWindow-EL8BTi8  reason: not valid java name */
    private final void m5517transformMatrixToWindowEL8BTi8(android.view.View r4, float[] r5) {
            r3 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L2a
            android.view.View r0 = (android.view.View) r0
            r3.m5517transformMatrixToWindowEL8BTi8(r0, r5)
            int r0 = r4.getScrollX()
            float r0 = (float) r0
            float r0 = -r0
            int r1 = r4.getScrollY()
            float r1 = (float) r1
            float r1 = -r1
            r3.m5516preTranslate3XD1CNM(r5, r0, r1)
            int r0 = r4.getLeft()
            float r0 = (float) r0
            int r1 = r4.getTop()
            float r1 = (float) r1
            r3.m5516preTranslate3XD1CNM(r5, r0, r1)
            goto L49
        L2a:
            int[] r0 = r3.tmpLocation
            r4.getLocationInWindow(r0)
            int r1 = r4.getScrollX()
            float r1 = (float) r1
            float r1 = -r1
            int r2 = r4.getScrollY()
            float r2 = (float) r2
            float r2 = -r2
            r3.m5516preTranslate3XD1CNM(r5, r1, r2)
            r1 = 0
            r1 = r0[r1]
            float r1 = (float) r1
            r2 = 1
            r0 = r0[r2]
            float r0 = (float) r0
            r3.m5516preTranslate3XD1CNM(r5, r1, r0)
        L49:
            android.graphics.Matrix r4 = r4.getMatrix()
            boolean r0 = r4.isIdentity()
            if (r0 != 0) goto L56
            r3.m5515preConcattUYjHk(r5, r4)
        L56:
            return
    }

    @Override // androidx.compose.ui.platform.CalculateMatrixToWindow
    /* renamed from: calculateMatrixToWindow-EL8BTi8 */
    public void mo5514calculateMatrixToWindowEL8BTi8(android.view.View r1, float[] r2) {
            r0 = this;
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r2)
            r0.m5517transformMatrixToWindowEL8BTi8(r1, r2)
            return
    }
}
