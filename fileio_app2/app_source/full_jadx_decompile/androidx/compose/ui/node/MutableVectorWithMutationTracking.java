package androidx.compose.ui.node;
/* compiled from: MutableVectorWithMutationTracking.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B!\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\u001b\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0014J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016J\u0006\u0010\u0017\u001a\u00020\u0007J\u001d\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u001aH\u0086\bJ\u0016\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\fH\u0086\u0002¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0002\u0010\u001cR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/node/MutableVectorWithMutationTracking;", "T", "", "vector", "Landroidx/compose/runtime/collection/MutableVector;", "onVectorMutated", "Lkotlin/Function0;", "", "(Landroidx/compose/runtime/collection/MutableVector;Lkotlin/jvm/functions/Function0;)V", "getOnVectorMutated", "()Lkotlin/jvm/functions/Function0;", "size", "", "getSize", "()I", "getVector", "()Landroidx/compose/runtime/collection/MutableVector;", "add", "index", "element", "(ILjava/lang/Object;)V", "asList", "", "clear", "forEach", "block", "Lkotlin/Function1;", "get", "(I)Ljava/lang/Object;", "removeAt", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableVectorWithMutationTracking<T> {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onVectorMutated;
    private final androidx.compose.runtime.collection.MutableVector<T> vector;

    static {
            int r0 = androidx.compose.runtime.collection.MutableVector.$stable
            androidx.compose.ui.node.MutableVectorWithMutationTracking.$stable = r0
            return
    }

    public MutableVectorWithMutationTracking(androidx.compose.runtime.collection.MutableVector<T> r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.vector = r1
            r0.onVectorMutated = r2
            return
    }

    public final void add(int r2, T r3) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
            r0.add(r2, r3)
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r1.onVectorMutated
            r2.invoke()
            return
    }

    public final java.util.List<T> asList() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
            java.util.List r0 = r0.asMutableList()
            return r0
    }

    public final void clear() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
            r0.clear()
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onVectorMutated
            r0.invoke()
            return
    }

    public final void forEach(kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r5) {
            r4 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r4.getVector()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L18
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Lf:
            r3 = r0[r2]
            r5.invoke(r3)
            int r2 = r2 + 1
            if (r2 < r1) goto Lf
        L18:
            return
    }

    public final T get(int r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
            java.lang.Object[] r0 = r0.getContent()
            r2 = r0[r2]
            return r2
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnVectorMutated() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onVectorMutated
            return r0
    }

    public final int getSize() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
            int r0 = r0.getSize()
            return r0
    }

    public final androidx.compose.runtime.collection.MutableVector<T> getVector() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
            return r0
    }

    public final T removeAt(int r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<T> r0 = r1.vector
            java.lang.Object r2 = r0.removeAt(r2)
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onVectorMutated
            r0.invoke()
            return r2
    }
}
