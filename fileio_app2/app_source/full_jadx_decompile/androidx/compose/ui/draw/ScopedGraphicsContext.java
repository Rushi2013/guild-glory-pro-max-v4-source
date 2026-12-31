package androidx.compose.ui.draw;
/* compiled from: DrawModifier.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\f\u001a\u00020\u0005H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0016J\u0006\u0010\u0010\u001a\u00020\u000eR\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/draw/ScopedGraphicsContext;", "Landroidx/compose/ui/graphics/GraphicsContext;", "()V", "allocatedGraphicsLayers", "Landroidx/collection/MutableObjectList;", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "value", "graphicsContext", "getGraphicsContext", "()Landroidx/compose/ui/graphics/GraphicsContext;", "setGraphicsContext", "(Landroidx/compose/ui/graphics/GraphicsContext;)V", "createGraphicsLayer", "releaseGraphicsLayer", "", "layer", "releaseGraphicsLayers", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScopedGraphicsContext implements androidx.compose.ui.graphics.GraphicsContext {
    private androidx.collection.MutableObjectList<androidx.compose.ui.graphics.layer.GraphicsLayer> allocatedGraphicsLayers;
    private androidx.compose.ui.graphics.GraphicsContext graphicsContext;

    public ScopedGraphicsContext() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.graphics.GraphicsContext
    public androidx.compose.ui.graphics.layer.GraphicsLayer createGraphicsLayer() {
            r2 = this;
            androidx.compose.ui.graphics.GraphicsContext r0 = r2.graphicsContext
            if (r0 == 0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 != 0) goto Le
            java.lang.String r1 = "GraphicsContext not provided"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        Le:
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.createGraphicsLayer()
            androidx.collection.MutableObjectList<androidx.compose.ui.graphics.layer.GraphicsLayer> r1 = r2.allocatedGraphicsLayers
            if (r1 != 0) goto L1d
            androidx.collection.MutableObjectList r1 = androidx.collection.ObjectListKt.mutableObjectListOf(r0)
            r2.allocatedGraphicsLayers = r1
            goto L20
        L1d:
            r1.add(r0)
        L20:
            return r0
    }

    public final androidx.compose.ui.graphics.GraphicsContext getGraphicsContext() {
            r1 = this;
            androidx.compose.ui.graphics.GraphicsContext r0 = r1.graphicsContext
            return r0
    }

    @Override // androidx.compose.ui.graphics.GraphicsContext
    public void releaseGraphicsLayer(androidx.compose.ui.graphics.layer.GraphicsLayer r2) {
            r1 = this;
            androidx.compose.ui.graphics.GraphicsContext r0 = r1.graphicsContext
            if (r0 == 0) goto L7
            r0.releaseGraphicsLayer(r2)
        L7:
            return
    }

    public final void releaseGraphicsLayers() {
            r5 = this;
            androidx.collection.MutableObjectList<androidx.compose.ui.graphics.layer.GraphicsLayer> r0 = r5.allocatedGraphicsLayers
            if (r0 == 0) goto L1b
            r1 = r0
            androidx.collection.ObjectList r1 = (androidx.collection.ObjectList) r1
            java.lang.Object[] r2 = r1.content
            int r1 = r1._size
            r3 = 0
        Lc:
            if (r3 >= r1) goto L18
            r4 = r2[r3]
            androidx.compose.ui.graphics.layer.GraphicsLayer r4 = (androidx.compose.ui.graphics.layer.GraphicsLayer) r4
            r5.releaseGraphicsLayer(r4)
            int r3 = r3 + 1
            goto Lc
        L18:
            r0.clear()
        L1b:
            return
    }

    public final void setGraphicsContext(androidx.compose.ui.graphics.GraphicsContext r1) {
            r0 = this;
            r0.releaseGraphicsLayers()
            r0.graphicsContext = r1
            return
    }
}
