package androidx.compose.ui.graphics;
/* compiled from: CanvasUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0006H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/CanvasUtils;", "", "()V", "inorderBarrierMethod", "Ljava/lang/reflect/Method;", "orderMethodsFetched", "", "reorderBarrierMethod", "enableZ", "", "canvas", "Landroid/graphics/Canvas;", "enable", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CanvasUtils {
    public static final androidx.compose.ui.graphics.CanvasUtils INSTANCE = null;
    private static java.lang.reflect.Method inorderBarrierMethod;
    private static boolean orderMethodsFetched;
    private static java.lang.reflect.Method reorderBarrierMethod;

    static {
            androidx.compose.ui.graphics.CanvasUtils r0 = new androidx.compose.ui.graphics.CanvasUtils
            r0.<init>()
            androidx.compose.ui.graphics.CanvasUtils.INSTANCE = r0
            return
    }

    private CanvasUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void enableZ(android.graphics.Canvas r9, boolean r10) {
            r8 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Ld
            androidx.compose.ui.graphics.CanvasZHelper r0 = androidx.compose.ui.graphics.CanvasZHelper.INSTANCE
            r0.enableZ(r9, r10)
            goto L97
        Ld:
            boolean r0 = androidx.compose.ui.graphics.CanvasUtils.orderMethodsFetched
            r1 = 0
            if (r0 != 0) goto L7b
            r0 = 1
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L79
            r3 = 28
            java.lang.String r4 = "insertInorderBarrier"
            java.lang.String r5 = "insertReorderBarrier"
            if (r2 != r3) goto L55
            java.lang.Class<java.lang.Class> r2 = java.lang.Class.class
            java.lang.String r3 = "getDeclaredMethod"
            r6 = 2
            java.lang.Class[] r6 = new java.lang.Class[r6]     // Catch: java.lang.Throwable -> L79
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r6[r1] = r7     // Catch: java.lang.Throwable -> L79
            java.lang.Class[] r7 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L79
            java.lang.Class r7 = r7.getClass()     // Catch: java.lang.Throwable -> L79
            r6[r0] = r7     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r3, r6)     // Catch: java.lang.Throwable -> L79
            java.lang.Class<android.graphics.Canvas> r3 = android.graphics.Canvas.class
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L79
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}     // Catch: java.lang.Throwable -> L79
            java.lang.Object r3 = r2.invoke(r3, r5)     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch: java.lang.Throwable -> L79
            androidx.compose.ui.graphics.CanvasUtils.reorderBarrierMethod = r3     // Catch: java.lang.Throwable -> L79
            java.lang.Class<android.graphics.Canvas> r3 = android.graphics.Canvas.class
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L79
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}     // Catch: java.lang.Throwable -> L79
            java.lang.Object r2 = r2.invoke(r3, r4)     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch: java.lang.Throwable -> L79
            androidx.compose.ui.graphics.CanvasUtils.inorderBarrierMethod = r2     // Catch: java.lang.Throwable -> L79
            goto L69
        L55:
            java.lang.Class<android.graphics.Canvas> r2 = android.graphics.Canvas.class
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r5, r3)     // Catch: java.lang.Throwable -> L79
            androidx.compose.ui.graphics.CanvasUtils.reorderBarrierMethod = r2     // Catch: java.lang.Throwable -> L79
            java.lang.Class<android.graphics.Canvas> r2 = android.graphics.Canvas.class
            java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L79
            java.lang.reflect.Method r2 = r2.getDeclaredMethod(r4, r3)     // Catch: java.lang.Throwable -> L79
            androidx.compose.ui.graphics.CanvasUtils.inorderBarrierMethod = r2     // Catch: java.lang.Throwable -> L79
        L69:
            java.lang.reflect.Method r2 = androidx.compose.ui.graphics.CanvasUtils.reorderBarrierMethod     // Catch: java.lang.Throwable -> L79
            if (r2 != 0) goto L6e
            goto L71
        L6e:
            r2.setAccessible(r0)     // Catch: java.lang.Throwable -> L79
        L71:
            java.lang.reflect.Method r2 = androidx.compose.ui.graphics.CanvasUtils.inorderBarrierMethod     // Catch: java.lang.Throwable -> L79
            if (r2 != 0) goto L76
            goto L79
        L76:
            r2.setAccessible(r0)     // Catch: java.lang.Throwable -> L79
        L79:
            androidx.compose.ui.graphics.CanvasUtils.orderMethodsFetched = r0
        L7b:
            if (r10 == 0) goto L89
            java.lang.reflect.Method r0 = androidx.compose.ui.graphics.CanvasUtils.reorderBarrierMethod     // Catch: java.lang.Throwable -> L97
            if (r0 == 0) goto L89
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L97
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L97
            r0.invoke(r9, r2)     // Catch: java.lang.Throwable -> L97
        L89:
            if (r10 != 0) goto L97
            java.lang.reflect.Method r10 = androidx.compose.ui.graphics.CanvasUtils.inorderBarrierMethod     // Catch: java.lang.Throwable -> L97
            if (r10 == 0) goto L97
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)     // Catch: java.lang.Throwable -> L97
            java.lang.Object[] r0 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L97
            r10.invoke(r9, r0)     // Catch: java.lang.Throwable -> L97
        L97:
            return
    }
}
