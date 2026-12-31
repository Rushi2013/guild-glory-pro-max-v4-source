package androidx.compose.foundation;
/* compiled from: AndroidExternalSurface.android.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J \u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u0016H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\"\u0010\n\u001a\u00020\u000bX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/AndroidEmbeddedExternalSurfaceState;", "Landroidx/compose/foundation/BaseAndroidExternalSurfaceState;", "Landroid/view/TextureView$SurfaceTextureListener;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "matrix", "Landroid/graphics/Matrix;", "getMatrix", "()Landroid/graphics/Matrix;", "surfaceSize", "Landroidx/compose/ui/unit/IntSize;", "getSurfaceSize-YbymL2g", "()J", "setSurfaceSize-ozmzZPI", "(J)V", "J", "surfaceTextureSurface", "Landroid/view/Surface;", "onSurfaceTextureAvailable", "", "surfaceTexture", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureDestroyed", "", "onSurfaceTextureSizeChanged", "onSurfaceTextureUpdated", "surface", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidEmbeddedExternalSurfaceState extends androidx.compose.foundation.BaseAndroidExternalSurfaceState implements android.view.TextureView.SurfaceTextureListener {
    private final android.graphics.Matrix matrix;
    private long surfaceSize;
    private android.view.Surface surfaceTextureSurface;

    public AndroidEmbeddedExternalSurfaceState(kotlinx.coroutines.CoroutineScope r3) {
            r2 = this;
            r2.<init>(r3)
            androidx.compose.ui.unit.IntSize$Companion r3 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r3.m6474getZeroYbymL2g()
            r2.surfaceSize = r0
            android.graphics.Matrix r3 = new android.graphics.Matrix
            r3.<init>()
            r2.matrix = r3
            return
    }

    public final android.graphics.Matrix getMatrix() {
            r1 = this;
            android.graphics.Matrix r0 = r1.matrix
            return r0
    }

    /* renamed from: getSurfaceSize-YbymL2g  reason: not valid java name */
    public final long m221getSurfaceSizeYbymL2g() {
            r2 = this;
            long r0 = r2.surfaceSize
            return r0
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r5, int r6, int r7) {
            r4 = this;
            long r0 = r4.surfaceSize
            androidx.compose.ui.unit.IntSize$Companion r2 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r2.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r2)
            if (r0 != 0) goto L1d
            long r6 = r4.surfaceSize
            int r6 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
            long r0 = r4.surfaceSize
            int r7 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            r5.setDefaultBufferSize(r6, r7)
        L1d:
            android.view.Surface r0 = new android.view.Surface
            r0.<init>(r5)
            r4.surfaceTextureSurface = r0
            r4.dispatchSurfaceCreated(r0, r6, r7)
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture r1) {
            r0 = this;
            android.view.Surface r1 = r0.surfaceTextureSurface
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0.dispatchSurfaceDestroyed(r1)
            r1 = 0
            r0.surfaceTextureSurface = r1
            r1 = 1
            return r1
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r5, int r6, int r7) {
            r4 = this;
            long r0 = r4.surfaceSize
            androidx.compose.ui.unit.IntSize$Companion r2 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r2.m6474getZeroYbymL2g()
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r2)
            if (r0 != 0) goto L1d
            long r6 = r4.surfaceSize
            int r6 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
            long r0 = r4.surfaceSize
            int r7 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            r5.setDefaultBufferSize(r6, r7)
        L1d:
            android.view.Surface r5 = r4.surfaceTextureSurface
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r4.dispatchSurfaceChanged(r5, r6, r7)
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(android.graphics.SurfaceTexture r1) {
            r0 = this;
            return
    }

    /* renamed from: setSurfaceSize-ozmzZPI  reason: not valid java name */
    public final void m222setSurfaceSizeozmzZPI(long r1) {
            r0 = this;
            r0.surfaceSize = r1
            return
    }
}
