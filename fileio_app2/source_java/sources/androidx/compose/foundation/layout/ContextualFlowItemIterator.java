package androidx.compose.foundation.layout;
/* compiled from: ContextualFlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012<\u0010\u0005\u001a8\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u0006¢\u0006\u0002\u0010\rJ\u0017\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0002\b\u0016J\t\u0010\u0017\u001a\u00020\u0018H\u0096\u0002J\t\u0010\u0019\u001a\u00020\u0002H\u0096\u0002R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000RD\u0010\u0005\u001a8\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/layout/ContextualFlowItemIterator;", "", "Landroidx/compose/ui/layout/Measurable;", "itemCount", "", "getMeasurables", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "Landroidx/compose/foundation/layout/FlowLineInfo;", "info", "", "(ILkotlin/jvm/functions/Function2;)V", "_list", "", "itemIndex", "list", "getList", "()Ljava/util/List;", "listIndex", "getNext", "getNext$foundation_layout_release", "hasNext", "", "next", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextualFlowItemIterator implements java.util.Iterator<androidx.compose.ui.layout.Measurable>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 8;
    private final java.util.List<androidx.compose.ui.layout.Measurable> _list;
    private final kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, java.util.List<androidx.compose.ui.layout.Measurable>> getMeasurables;
    private final int itemCount;
    private int itemIndex;
    private int listIndex;

    static {
            return
    }

    public ContextualFlowItemIterator(int r1, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super androidx.compose.foundation.layout.FlowLineInfo, ? extends java.util.List<? extends androidx.compose.ui.layout.Measurable>> r2) {
            r0 = this;
            r0.<init>()
            r0.itemCount = r1
            r0.getMeasurables = r2
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r0._list = r1
            return
    }

    public static /* synthetic */ androidx.compose.ui.layout.Measurable getNext$foundation_layout_release$default(androidx.compose.foundation.layout.ContextualFlowItemIterator r7, androidx.compose.foundation.layout.FlowLineInfo r8, int r9, java.lang.Object r10) {
            r9 = r9 & 1
            if (r9 == 0) goto L11
            androidx.compose.foundation.layout.FlowLineInfo r8 = new androidx.compose.foundation.layout.FlowLineInfo
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
        L11:
            androidx.compose.ui.layout.Measurable r7 = r7.getNext$foundation_layout_release(r8)
            return r7
    }

    public final java.util.List<androidx.compose.ui.layout.Measurable> getList() {
            r1 = this;
            java.util.List<androidx.compose.ui.layout.Measurable> r0 = r1._list
            return r0
    }

    public final androidx.compose.ui.layout.Measurable getNext$foundation_layout_release(androidx.compose.foundation.layout.FlowLineInfo r3) {
            r2 = this;
            int r0 = r2.listIndex
            java.util.List r1 = r2.getList()
            int r1 = r1.size()
            if (r0 >= r1) goto L1f
            java.util.List r3 = r2.getList()
            int r0 = r2.listIndex
            java.lang.Object r3 = r3.get(r0)
            androidx.compose.ui.layout.Measurable r3 = (androidx.compose.ui.layout.Measurable) r3
            int r0 = r2.listIndex
            int r0 = r0 + 1
            r2.listIndex = r0
            goto L56
        L1f:
            int r0 = r2.itemIndex
            int r1 = r2.itemCount
            if (r0 >= r1) goto L57
            kotlin.jvm.functions.Function2<java.lang.Integer, androidx.compose.foundation.layout.FlowLineInfo, java.util.List<androidx.compose.ui.layout.Measurable>> r1 = r2.getMeasurables
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r3 = r1.invoke(r0, r3)
            java.util.List r3 = (java.util.List) r3
            int r0 = r2.itemIndex
            int r0 = r0 + 1
            r2.itemIndex = r0
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L42
            androidx.compose.ui.layout.Measurable r3 = r2.next()
            goto L56
        L42:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r3)
            androidx.compose.ui.layout.Measurable r0 = (androidx.compose.ui.layout.Measurable) r0
            java.util.List<androidx.compose.ui.layout.Measurable> r1 = r2._list
            java.util.Collection r3 = (java.util.Collection) r3
            r1.addAll(r3)
            int r3 = r2.listIndex
            int r3 = r3 + 1
            r2.listIndex = r3
            r3 = r0
        L56:
            return r3
        L57:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "No item returned at index call. Index: "
            r0.<init>(r1)
            int r1 = r2.itemIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.listIndex
            java.util.List r1 = r2.getList()
            int r1 = r1.size()
            if (r0 < r1) goto L15
            int r0 = r2.itemIndex
            int r1 = r2.itemCount
            if (r0 >= r1) goto L13
            goto L15
        L13:
            r0 = 0
            goto L16
        L15:
            r0 = 1
        L16:
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public androidx.compose.ui.layout.Measurable next() {
            r2 = this;
            r0 = 0
            r1 = 1
            androidx.compose.ui.layout.Measurable r0 = getNext$foundation_layout_release$default(r2, r0, r1, r0)
            return r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ androidx.compose.ui.layout.Measurable next() {
            r1 = this;
            androidx.compose.ui.layout.Measurable r0 = r1.next()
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
