package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Landroidx/compose/runtime/RelativeGroupPath;", "Landroidx/compose/runtime/SourceInformationGroupPath;", "parent", "index", "", "(Landroidx/compose/runtime/SourceInformationGroupPath;I)V", "getIndex", "()I", "getParent", "()Landroidx/compose/runtime/SourceInformationGroupPath;", "getIdentity", "", "table", "Landroidx/compose/runtime/SlotTable;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RelativeGroupPath extends androidx.compose.runtime.SourceInformationGroupPath {
    private final int index;
    private final androidx.compose.runtime.SourceInformationGroupPath parent;

    public RelativeGroupPath(androidx.compose.runtime.SourceInformationGroupPath r2, int r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.parent = r2
            r1.index = r3
            return
    }

    @Override // androidx.compose.runtime.SourceInformationGroupPath
    public java.lang.Object getIdentity(androidx.compose.runtime.SlotTable r3) {
            r2 = this;
            androidx.compose.runtime.SourceInformationSlotTableGroupIdentity r0 = new androidx.compose.runtime.SourceInformationSlotTableGroupIdentity
            androidx.compose.runtime.SourceInformationGroupPath r1 = r2.parent
            java.lang.Object r3 = r1.getIdentity(r3)
            int r1 = r2.index
            r0.<init>(r3, r1)
            return r0
    }

    public final int getIndex() {
            r1 = this;
            int r0 = r1.index
            return r0
    }

    public final androidx.compose.runtime.SourceInformationGroupPath getParent() {
            r1 = this;
            androidx.compose.runtime.SourceInformationGroupPath r0 = r1.parent
            return r0
    }
}
