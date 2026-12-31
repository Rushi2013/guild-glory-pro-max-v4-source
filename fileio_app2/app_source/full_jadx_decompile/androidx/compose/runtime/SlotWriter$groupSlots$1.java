package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\t\u0010\t\u001a\u00020\nH\u0096\u0002J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"androidx/compose/runtime/SlotWriter$groupSlots$1", "", "", "current", "", "getCurrent", "()I", "setCurrent", "(I)V", "hasNext", "", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SlotWriter$groupSlots$1 implements java.util.Iterator<java.lang.Object>, kotlin.jvm.internal.markers.KMappedMarker {
    final /* synthetic */ int $end;
    private int current;
    final /* synthetic */ androidx.compose.runtime.SlotWriter this$0;

    SlotWriter$groupSlots$1(int r1, int r2, androidx.compose.runtime.SlotWriter r3) {
            r0 = this;
            r0.$end = r2
            r0.this$0 = r3
            r0.<init>()
            r0.current = r1
            return
    }

    public final int getCurrent() {
            r1 = this;
            int r0 = r1.current
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r2 = this;
            int r0 = r2.current
            int r1 = r2.$end
            if (r0 >= r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.Iterator
    public java.lang.Object next() {
            r4 = this;
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L1b
            androidx.compose.runtime.SlotWriter r0 = r4.this$0
            java.lang.Object[] r0 = androidx.compose.runtime.SlotWriter.access$getSlots$p(r0)
            androidx.compose.runtime.SlotWriter r1 = r4.this$0
            int r2 = r4.current
            int r3 = r2 + 1
            r4.current = r3
            int r1 = androidx.compose.runtime.SlotWriter.access$dataIndexToDataAddress(r1, r2)
            r0 = r0[r1]
            goto L1c
        L1b:
            r0 = 0
        L1c:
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

    public final void setCurrent(int r1) {
            r0 = this;
            r0.current = r1
            return
    }
}
