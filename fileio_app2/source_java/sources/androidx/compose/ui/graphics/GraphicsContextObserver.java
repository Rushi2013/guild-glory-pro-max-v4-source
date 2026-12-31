package androidx.compose.ui.graphics;
/* compiled from: GraphicsLayerScope.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/GraphicsContextObserver;", "Landroidx/compose/runtime/RememberObserver;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "(Landroidx/compose/ui/graphics/GraphicsContext;)V", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "getGraphicsLayer", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "onAbandoned", "", "onForgotten", "onRemembered", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class GraphicsContextObserver implements androidx.compose.runtime.RememberObserver {
    private final androidx.compose.ui.graphics.GraphicsContext graphicsContext;
    private final androidx.compose.ui.graphics.layer.GraphicsLayer graphicsLayer;

    public GraphicsContextObserver(androidx.compose.ui.graphics.GraphicsContext r1) {
            r0 = this;
            r0.<init>()
            r0.graphicsContext = r1
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r1.createGraphicsLayer()
            r0.graphicsLayer = r1
            return
    }

    public final androidx.compose.ui.graphics.layer.GraphicsLayer getGraphicsLayer() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r1.graphicsLayer
            return r0
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r2 = this;
            androidx.compose.ui.graphics.GraphicsContext r0 = r2.graphicsContext
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r2.graphicsLayer
            r0.releaseGraphicsLayer(r1)
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r2 = this;
            androidx.compose.ui.graphics.GraphicsContext r0 = r2.graphicsContext
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r2.graphicsLayer
            r0.releaseGraphicsLayer(r1)
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r0 = this;
            return
    }
}
