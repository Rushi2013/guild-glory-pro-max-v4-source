package androidx.compose.ui.graphics.layer;
/* compiled from: LayerSnapshot.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/layer/LayerSnapshotV22;", "Landroidx/compose/ui/graphics/layer/LayerSnapshotImpl;", "()V", "toBitmap", "Landroid/graphics/Bitmap;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayerSnapshotV22 implements androidx.compose.ui.graphics.layer.LayerSnapshotImpl {
    public static final androidx.compose.ui.graphics.layer.LayerSnapshotV22 INSTANCE = null;

    static {
            androidx.compose.ui.graphics.layer.LayerSnapshotV22 r0 = new androidx.compose.ui.graphics.layer.LayerSnapshotV22
            r0.<init>()
            androidx.compose.ui.graphics.layer.LayerSnapshotV22.INSTANCE = r0
            return
    }

    private LayerSnapshotV22() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.LayerSnapshotImpl
    public java.lang.Object toBitmap(androidx.compose.ui.graphics.layer.GraphicsLayer r9, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r10) {
            r8 = this;
            boolean r0 = r10 instanceof androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$1 r0 = (androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$1 r0 = new androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$1
            r0.<init>(r8, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4b
            if (r2 != r4) goto L43
            java.lang.Object r9 = r0.L$4
            androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$1 r9 = (androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$1) r9
            java.lang.Object r9 = r0.L$3
            android.media.ImageReader r9 = (android.media.ImageReader) r9
            java.lang.Object r9 = r0.L$2
            java.lang.AutoCloseable r9 = (java.lang.AutoCloseable) r9
            java.lang.Object r1 = r0.L$1
            android.os.Looper r1 = (android.os.Looper) r1
            java.lang.Object r0 = r0.L$0
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r0
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L40
            goto Lcf
        L40:
            r10 = move-exception
            goto Le0
        L43:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L4b:
            kotlin.ResultKt.throwOnFailure(r10)
            long r5 = r9.m4487getSizeYbymL2g()
            android.os.Looper r10 = android.os.Looper.myLooper()
            if (r10 != 0) goto L5c
            android.os.Looper r10 = android.os.Looper.getMainLooper()
        L5c:
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r5)
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            android.media.ImageReader r2 = android.media.ImageReader.newInstance(r2, r5, r4, r4)
            java.lang.AutoCloseable r2 = (java.lang.AutoCloseable) r2
            r5 = r2
            android.media.ImageReader r5 = (android.media.ImageReader) r5     // Catch: java.lang.Throwable -> Lde
            r0.L$0 = r9     // Catch: java.lang.Throwable -> Lde
            r0.L$1 = r10     // Catch: java.lang.Throwable -> Lde
            r0.L$2 = r2     // Catch: java.lang.Throwable -> Lde
            r0.L$3 = r5     // Catch: java.lang.Throwable -> Lde
            r0.L$4 = r0     // Catch: java.lang.Throwable -> Lde
            r0.label = r4     // Catch: java.lang.Throwable -> Lde
            r6 = r0
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6     // Catch: java.lang.Throwable -> Lde
            kotlinx.coroutines.CancellableContinuationImpl r7 = new kotlinx.coroutines.CancellableContinuationImpl     // Catch: java.lang.Throwable -> Lde
            kotlin.coroutines.Continuation r6 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r6)     // Catch: java.lang.Throwable -> Lde
            r7.<init>(r6, r4)     // Catch: java.lang.Throwable -> Lde
            r7.initCancellability()     // Catch: java.lang.Throwable -> Lde
            r4 = r7
            kotlinx.coroutines.CancellableContinuation r4 = (kotlinx.coroutines.CancellableContinuation) r4     // Catch: java.lang.Throwable -> Lde
            androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$2$image$1$1 r6 = new androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$2$image$1$1     // Catch: java.lang.Throwable -> Lde
            r6.<init>(r4)     // Catch: java.lang.Throwable -> Lde
            android.media.ImageReader$OnImageAvailableListener r6 = (android.media.ImageReader.OnImageAvailableListener) r6     // Catch: java.lang.Throwable -> Lde
            android.os.Handler r10 = androidx.core.os.HandlerCompat.createAsync(r10)     // Catch: java.lang.Throwable -> Lde
            r5.setOnImageAvailableListener(r6, r10)     // Catch: java.lang.Throwable -> Lde
            android.view.Surface r10 = r5.getSurface()     // Catch: java.lang.Throwable -> Lde
            androidx.compose.ui.graphics.layer.SurfaceUtils r4 = androidx.compose.ui.graphics.layer.SurfaceUtils.INSTANCE     // Catch: java.lang.Throwable -> Lde
            android.graphics.Canvas r4 = r4.lockCanvas(r10)     // Catch: java.lang.Throwable -> Lde
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion     // Catch: java.lang.Throwable -> Ld9
            long r5 = r5.m3866getBlack0d7_KjU()     // Catch: java.lang.Throwable -> Ld9
            int r5 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r5)     // Catch: java.lang.Throwable -> Ld9
            android.graphics.PorterDuff$Mode r6 = android.graphics.PorterDuff.Mode.CLEAR     // Catch: java.lang.Throwable -> Ld9
            r4.drawColor(r5, r6)     // Catch: java.lang.Throwable -> Ld9
            androidx.compose.ui.graphics.Canvas r5 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.Canvas(r4)     // Catch: java.lang.Throwable -> Ld9
            r9.draw$ui_graphics_release(r5, r3)     // Catch: java.lang.Throwable -> Ld9
            r10.unlockCanvasAndPost(r4)     // Catch: java.lang.Throwable -> Lde
            java.lang.Object r10 = r7.getResult()     // Catch: java.lang.Throwable -> Lde
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> Lde
            if (r10 != r9) goto Lcb
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0     // Catch: java.lang.Throwable -> Lde
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r0)     // Catch: java.lang.Throwable -> Lde
        Lcb:
            if (r10 != r1) goto Lce
            return r1
        Lce:
            r9 = r2
        Lcf:
            android.media.Image r10 = (android.media.Image) r10     // Catch: java.lang.Throwable -> L40
            android.graphics.Bitmap r10 = androidx.compose.ui.graphics.layer.LayerSnapshot_androidKt.access$toBitmap(r10)     // Catch: java.lang.Throwable -> L40
            kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r3)
            return r10
        Ld9:
            r9 = move-exception
            r10.unlockCanvasAndPost(r4)     // Catch: java.lang.Throwable -> Lde
            throw r9     // Catch: java.lang.Throwable -> Lde
        Lde:
            r10 = move-exception
            r9 = r2
        Le0:
            throw r10     // Catch: java.lang.Throwable -> Le1
        Le1:
            r0 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r10)
            throw r0
    }
}
