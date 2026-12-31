package androidx.compose.foundation;
/* compiled from: AndroidExternalSurface.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J(\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/AndroidExternalSurfaceState;", "Landroidx/compose/foundation/BaseAndroidExternalSurfaceState;", "Landroid/view/SurfaceHolder$Callback;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "lastHeight", "", "getLastHeight", "()I", "setLastHeight", "(I)V", "lastWidth", "getLastWidth", "setLastWidth", "surfaceChanged", "", "holder", "Landroid/view/SurfaceHolder;", "format", "width", "height", "surfaceCreated", "surfaceDestroyed", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidExternalSurfaceState extends androidx.compose.foundation.BaseAndroidExternalSurfaceState implements android.view.SurfaceHolder.Callback {
    private int lastHeight;
    private int lastWidth;

    public AndroidExternalSurfaceState(kotlinx.coroutines.CoroutineScope r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = -1
            r0.lastWidth = r1
            r0.lastHeight = r1
            return
    }

    public final int getLastHeight() {
            r1 = this;
            int r0 = r1.lastHeight
            return r0
    }

    public final int getLastWidth() {
            r1 = this;
            int r0 = r1.lastWidth
            return r0
    }

    public final void setLastHeight(int r1) {
            r0 = this;
            r0.lastHeight = r1
            return
    }

    public final void setLastWidth(int r1) {
            r0 = this;
            r0.lastWidth = r1
            return
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(android.view.SurfaceHolder r1, int r2, int r3, int r4) {
            r0 = this;
            int r2 = r0.lastWidth
            if (r2 != r3) goto L8
            int r2 = r0.lastHeight
            if (r2 == r4) goto L13
        L8:
            r0.lastWidth = r3
            r0.lastHeight = r4
            android.view.Surface r1 = r1.getSurface()
            r0.dispatchSurfaceChanged(r1, r3, r4)
        L13:
            return
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(android.view.SurfaceHolder r3) {
            r2 = this;
            android.graphics.Rect r0 = r3.getSurfaceFrame()
            int r1 = r0.width()
            r2.lastWidth = r1
            int r0 = r0.height()
            r2.lastHeight = r0
            android.view.Surface r3 = r3.getSurface()
            int r0 = r2.lastWidth
            int r1 = r2.lastHeight
            r2.dispatchSurfaceCreated(r3, r0, r1)
            return
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(android.view.SurfaceHolder r1) {
            r0 = this;
            android.view.Surface r1 = r1.getSurface()
            r0.dispatchSurfaceDestroyed(r1)
            return
    }
}
