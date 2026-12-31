package androidx.compose.ui.graphics.layer;
/* compiled from: LayerSnapshot.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/layer/LayerSnapshotV28;", "Landroidx/compose/ui/graphics/layer/LayerSnapshotImpl;", "()V", "toBitmap", "Landroid/graphics/Bitmap;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GraphicsLayerPicture", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayerSnapshotV28 implements androidx.compose.ui.graphics.layer.LayerSnapshotImpl {
    public static final androidx.compose.ui.graphics.layer.LayerSnapshotV28 INSTANCE = null;

    /* compiled from: LayerSnapshot.android.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/layer/LayerSnapshotV28$GraphicsLayerPicture;", "Landroid/graphics/Picture;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "getGraphicsLayer", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "beginRecording", "Landroid/graphics/Canvas;", "width", "", "height", "draw", "", "canvas", "endRecording", "getHeight", "getWidth", "requiresHardwareAcceleration", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class GraphicsLayerPicture extends android.graphics.Picture {
        private final androidx.compose.ui.graphics.layer.GraphicsLayer graphicsLayer;

        public GraphicsLayerPicture(androidx.compose.ui.graphics.layer.GraphicsLayer r1) {
                r0 = this;
                r0.<init>()
                r0.graphicsLayer = r1
                return
        }

        @Override // android.graphics.Picture
        public android.graphics.Canvas beginRecording(int r1, int r2) {
                r0 = this;
                android.graphics.Canvas r1 = new android.graphics.Canvas
                r1.<init>()
                return r1
        }

        @Override // android.graphics.Picture
        public void draw(android.graphics.Canvas r3) {
                r2 = this;
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r2.graphicsLayer
                androidx.compose.ui.graphics.Canvas r3 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.Canvas(r3)
                r1 = 0
                r0.draw$ui_graphics_release(r3, r1)
                return
        }

        @Override // android.graphics.Picture
        public void endRecording() {
                r0 = this;
                return
        }

        public final androidx.compose.ui.graphics.layer.GraphicsLayer getGraphicsLayer() {
                r1 = this;
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r1.graphicsLayer
                return r0
        }

        @Override // android.graphics.Picture
        public int getHeight() {
                r2 = this;
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r2.graphicsLayer
                long r0 = r0.m4487getSizeYbymL2g()
                int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
                return r0
        }

        @Override // android.graphics.Picture
        public int getWidth() {
                r2 = this;
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r2.graphicsLayer
                long r0 = r0.m4487getSizeYbymL2g()
                int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
                return r0
        }

        @Override // android.graphics.Picture
        public boolean requiresHardwareAcceleration() {
                r1 = this;
                r0 = 1
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.layer.LayerSnapshotV28 r0 = new androidx.compose.ui.graphics.layer.LayerSnapshotV28
            r0.<init>()
            androidx.compose.ui.graphics.layer.LayerSnapshotV28.INSTANCE = r0
            return
    }

    private LayerSnapshotV28() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.graphics.layer.LayerSnapshotImpl
    public java.lang.Object toBitmap(androidx.compose.ui.graphics.layer.GraphicsLayer r1, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r2) {
            r0 = this;
            androidx.compose.ui.graphics.layer.LayerSnapshotV28$GraphicsLayerPicture r2 = new androidx.compose.ui.graphics.layer.LayerSnapshotV28$GraphicsLayerPicture
            r2.<init>(r1)
            android.graphics.Picture r2 = (android.graphics.Picture) r2
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r2)
            return r1
    }
}
