package androidx.compose.ui.graphics;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: IntervalTree.kt */
@kotlin.Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001J\t\u0010\n\u001a\u00020\u000bH\u0096\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002R$\u0010\u0003\u001a\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"androidx/compose/ui/graphics/IntervalTree$iterator$1", "", "Landroidx/compose/ui/graphics/Interval;", "next", "Landroidx/compose/ui/graphics/IntervalTree$Node;", "Landroidx/compose/ui/graphics/IntervalTree;", "getNext", "()Landroidx/compose/ui/graphics/IntervalTree$Node;", "setNext", "(Landroidx/compose/ui/graphics/IntervalTree$Node;)V", "hasNext", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntervalTree$iterator$1<T> implements java.util.Iterator<androidx.compose.ui.graphics.Interval<T>>, kotlin.jvm.internal.markers.KMappedMarker {
    private androidx.compose.ui.graphics.IntervalTree<T>.Node next;
    final /* synthetic */ androidx.compose.ui.graphics.IntervalTree<T> this$0;

    IntervalTree$iterator$1(androidx.compose.ui.graphics.IntervalTree<T> r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            androidx.compose.ui.graphics.IntervalTree$Node r1 = androidx.compose.ui.graphics.IntervalTree.access$getRoot$p(r1)
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r1.lowestNode()
            r0.next = r1
            return
    }

    public final androidx.compose.ui.graphics.IntervalTree<T>.Node getNext() {
            r1 = this;
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r1.next
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r2.next
            androidx.compose.ui.graphics.IntervalTree<T> r1 = r2.this$0
            androidx.compose.ui.graphics.IntervalTree$Node r1 = androidx.compose.ui.graphics.IntervalTree.access$getTerminator$p(r1)
            if (r0 == r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    @Override // java.util.Iterator
    public androidx.compose.ui.graphics.Interval<T> next() {
            r2 = this;
            androidx.compose.ui.graphics.IntervalTree<T>$Node r0 = r2.next
            androidx.compose.ui.graphics.IntervalTree$Node r1 = r0.next()
            r2.next = r1
            androidx.compose.ui.graphics.Interval r0 = (androidx.compose.ui.graphics.Interval) r0
            return r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ java.lang.Object next() {
            r1 = this;
            androidx.compose.ui.graphics.Interval r0 = r1.next()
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

    public final void setNext(androidx.compose.ui.graphics.IntervalTree<T>.Node r1) {
            r0 = this;
            r0.next = r1
            return
    }
}
