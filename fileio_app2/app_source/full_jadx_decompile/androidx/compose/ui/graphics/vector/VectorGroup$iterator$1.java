package androidx.compose.ui.graphics.vector;
/* compiled from: ImageVector.kt */
@kotlin.Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0006\u001a\u00020\u0007H\u0096\u0002J\t\u0010\b\u001a\u00020\u0002H\u0096\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"androidx/compose/ui/graphics/vector/VectorGroup$iterator$1", "", "Landroidx/compose/ui/graphics/vector/VectorNode;", "it", "getIt", "()Ljava/util/Iterator;", "hasNext", "", "next", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorGroup$iterator$1 implements java.util.Iterator<androidx.compose.ui.graphics.vector.VectorNode>, kotlin.jvm.internal.markers.KMappedMarker {
    private final java.util.Iterator<androidx.compose.ui.graphics.vector.VectorNode> it;

    VectorGroup$iterator$1(androidx.compose.ui.graphics.vector.VectorGroup r1) {
            r0 = this;
            r0.<init>()
            java.util.List r1 = androidx.compose.ui.graphics.vector.VectorGroup.access$getChildren$p(r1)
            java.util.Iterator r1 = r1.iterator()
            r0.it = r1
            return
    }

    public final java.util.Iterator<androidx.compose.ui.graphics.vector.VectorNode> getIt() {
            r1 = this;
            java.util.Iterator<androidx.compose.ui.graphics.vector.VectorNode> r0 = r1.it
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            java.util.Iterator<androidx.compose.ui.graphics.vector.VectorNode> r0 = r1.it
            boolean r0 = r0.hasNext()
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public androidx.compose.ui.graphics.vector.VectorNode next() {
            r1 = this;
            java.util.Iterator<androidx.compose.ui.graphics.vector.VectorNode> r0 = r1.it
            java.lang.Object r0 = r0.next()
            androidx.compose.ui.graphics.vector.VectorNode r0 = (androidx.compose.ui.graphics.vector.VectorNode) r0
            return r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.vector.VectorNode next() {
            r1 = this;
            androidx.compose.ui.graphics.vector.VectorNode r0 = r1.next()
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
