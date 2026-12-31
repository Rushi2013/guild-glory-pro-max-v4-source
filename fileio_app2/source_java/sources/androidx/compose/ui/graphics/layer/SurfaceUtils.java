package androidx.compose.ui.graphics.layer;
/* compiled from: LayerSnapshot.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0003J\n\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0003R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/layer/SurfaceUtils;", "", "()V", "hasRetrievedMethod", "", "lockHardwareCanvasMethod", "Ljava/lang/reflect/Method;", "isLockHardwareCanvasAvailable", "lockCanvas", "Landroid/graphics/Canvas;", "surface", "Landroid/view/Surface;", "lockCanvasFallback", "resolveLockHardwareCanvasMethod", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SurfaceUtils {
    public static final androidx.compose.ui.graphics.layer.SurfaceUtils INSTANCE = null;
    private static boolean hasRetrievedMethod;
    private static java.lang.reflect.Method lockHardwareCanvasMethod;

    static {
            androidx.compose.ui.graphics.layer.SurfaceUtils r0 = new androidx.compose.ui.graphics.layer.SurfaceUtils
            r0.<init>()
            androidx.compose.ui.graphics.layer.SurfaceUtils.INSTANCE = r0
            return
    }

    private SurfaceUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    private final android.graphics.Canvas lockCanvasFallback(android.view.Surface r3) {
            r2 = this;
            java.lang.reflect.Method r0 = r2.resolveLockHardwareCanvasMethod()
            if (r0 == 0) goto L15
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.Object r3 = r0.invoke(r3, r1)
            java.lang.String r0 = "null cannot be cast to non-null type android.graphics.Canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            android.graphics.Canvas r3 = (android.graphics.Canvas) r3
            goto L1a
        L15:
            r0 = 0
            android.graphics.Canvas r3 = r3.lockCanvas(r0)
        L1a:
            return r3
    }

    private final java.lang.reflect.Method resolveLockHardwareCanvasMethod() {
            r4 = this;
            monitor-enter(r4)
            java.lang.reflect.Method r0 = androidx.compose.ui.graphics.layer.SurfaceUtils.lockHardwareCanvasMethod     // Catch: java.lang.Throwable -> L1c
            boolean r1 = androidx.compose.ui.graphics.layer.SurfaceUtils.hasRetrievedMethod     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1f
            r0 = 1
            androidx.compose.ui.graphics.layer.SurfaceUtils.hasRetrievedMethod = r0     // Catch: java.lang.Throwable -> L1c
            java.lang.Class<android.view.Surface> r1 = android.view.Surface.class
            java.lang.String r2 = "lockHardwareCanvas"
            r3 = 0
            java.lang.Class[] r3 = new java.lang.Class[r3]     // Catch: java.lang.Throwable -> L1c
            java.lang.reflect.Method r1 = r1.getDeclaredMethod(r2, r3)     // Catch: java.lang.Throwable -> L1c
            r1.setAccessible(r0)     // Catch: java.lang.Throwable -> L1c
            androidx.compose.ui.graphics.layer.SurfaceUtils.lockHardwareCanvasMethod = r1     // Catch: java.lang.Throwable -> L1c
            r0 = r1
            goto L1f
        L1c:
            r0 = 0
            androidx.compose.ui.graphics.layer.SurfaceUtils.lockHardwareCanvasMethod = r0     // Catch: java.lang.Throwable -> L21
        L1f:
            monitor-exit(r4)
            return r0
        L21:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
    }

    public final boolean isLockHardwareCanvasAvailable() {
            r1 = this;
            r0 = 1
            return r0
    }

    public final android.graphics.Canvas lockCanvas(android.view.Surface r2) {
            r1 = this;
            androidx.compose.ui.graphics.layer.SurfaceVerificationHelper r0 = androidx.compose.ui.graphics.layer.SurfaceVerificationHelper.INSTANCE
            android.graphics.Canvas r2 = r0.lockHardwareCanvas(r2)
            return r2
    }
}
