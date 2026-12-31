package androidx.compose.ui.graphics.layer;
/* compiled from: LayerSnapshot.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/layer/LayerSnapshotV21;", "Landroidx/compose/ui/graphics/layer/LayerSnapshotImpl;", "()V", "toBitmap", "Landroid/graphics/Bitmap;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayerSnapshotV21 implements androidx.compose.ui.graphics.layer.LayerSnapshotImpl {
    public static final androidx.compose.ui.graphics.layer.LayerSnapshotV21 INSTANCE = null;

    static {
            androidx.compose.ui.graphics.layer.LayerSnapshotV21 r0 = new androidx.compose.ui.graphics.layer.LayerSnapshotV21
            r0.<init>()
            androidx.compose.ui.graphics.layer.LayerSnapshotV21.INSTANCE = r0
            return
    }

    private LayerSnapshotV21() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.LayerSnapshotImpl
    public java.lang.Object toBitmap(androidx.compose.ui.graphics.layer.GraphicsLayer r3, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r4) {
            r2 = this;
            long r0 = r3.m4487getSizeYbymL2g()
            int r4 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r0, r1)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r4)
            androidx.compose.ui.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.Canvas(r0)
            r1 = 0
            r3.draw$ui_graphics_release(r0, r1)
            return r4
    }
}
