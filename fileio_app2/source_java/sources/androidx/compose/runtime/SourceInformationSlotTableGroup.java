package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010(\n\u0000\b\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00010\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010)H\u0096\u0002R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010 \u001a\u0004\u0018\u00010!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Landroidx/compose/runtime/SourceInformationSlotTableGroup;", "Landroidx/compose/runtime/tooling/CompositionGroup;", "", "table", "Landroidx/compose/runtime/SlotTable;", "parent", "", "sourceInformation", "Landroidx/compose/runtime/GroupSourceInformation;", "identityPath", "Landroidx/compose/runtime/SourceInformationGroupPath;", "(Landroidx/compose/runtime/SlotTable;ILandroidx/compose/runtime/GroupSourceInformation;Landroidx/compose/runtime/SourceInformationGroupPath;)V", "compositionGroups", "getCompositionGroups", "()Ljava/lang/Iterable;", "data", "", "getData", "identity", "getIdentity", "()Ljava/lang/Object;", "getIdentityPath", "()Landroidx/compose/runtime/SourceInformationGroupPath;", "isEmpty", "", "()Z", "key", "getKey", "node", "getNode", "getParent", "()I", "sourceInfo", "", "getSourceInfo", "()Ljava/lang/String;", "getSourceInformation", "()Landroidx/compose/runtime/GroupSourceInformation;", "getTable", "()Landroidx/compose/runtime/SlotTable;", "iterator", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SourceInformationSlotTableGroup implements androidx.compose.runtime.tooling.CompositionGroup, java.lang.Iterable<androidx.compose.runtime.tooling.CompositionGroup>, kotlin.jvm.internal.markers.KMappedMarker {
    private final java.lang.Iterable<androidx.compose.runtime.tooling.CompositionGroup> compositionGroups;
    private final androidx.compose.runtime.SourceInformationGroupPath identityPath;
    private final java.lang.Object key;
    private final int parent;
    private final androidx.compose.runtime.GroupSourceInformation sourceInformation;
    private final androidx.compose.runtime.SlotTable table;

    public SourceInformationSlotTableGroup(androidx.compose.runtime.SlotTable r1, int r2, androidx.compose.runtime.GroupSourceInformation r3, androidx.compose.runtime.SourceInformationGroupPath r4) {
            r0 = this;
            r0.<init>()
            r0.table = r1
            r0.parent = r2
            r0.sourceInformation = r3
            r0.identityPath = r4
            int r1 = r3.getKey()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.key = r1
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r0.compositionGroups = r1
            return
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public java.lang.Iterable<androidx.compose.runtime.tooling.CompositionGroup> getCompositionGroups() {
            r1 = this;
            java.lang.Iterable<androidx.compose.runtime.tooling.CompositionGroup> r0 = r1.compositionGroups
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.Iterable<java.lang.Object> getData() {
            r4 = this;
            androidx.compose.runtime.SourceInformationGroupDataIterator r0 = new androidx.compose.runtime.SourceInformationGroupDataIterator
            androidx.compose.runtime.SlotTable r1 = r4.table
            int r2 = r4.parent
            androidx.compose.runtime.GroupSourceInformation r3 = r4.sourceInformation
            r0.<init>(r1, r2, r3)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.Object getIdentity() {
            r2 = this;
            androidx.compose.runtime.SourceInformationGroupPath r0 = r2.identityPath
            androidx.compose.runtime.SlotTable r1 = r2.table
            java.lang.Object r0 = r0.getIdentity(r1)
            return r0
    }

    public final androidx.compose.runtime.SourceInformationGroupPath getIdentityPath() {
            r1 = this;
            androidx.compose.runtime.SourceInformationGroupPath r0 = r1.identityPath
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.Object getKey() {
            r1 = this;
            java.lang.Object r0 = r1.key
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.Object getNode() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final int getParent() {
            r1 = this;
            int r0 = r1.parent
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionGroup
    public java.lang.String getSourceInfo() {
            r1 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r1.sourceInformation
            java.lang.String r0 = r0.getSourceInformation()
            return r0
    }

    public final androidx.compose.runtime.GroupSourceInformation getSourceInformation() {
            r1 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r1.sourceInformation
            return r0
    }

    public final androidx.compose.runtime.SlotTable getTable() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.table
            return r0
    }

    @Override // androidx.compose.runtime.tooling.CompositionData
    public boolean isEmpty() {
            r3 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r3.sourceInformation
            java.util.ArrayList r0 = r0.getGroups()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L11
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L11
            r2 = r1
        L11:
            r0 = r2 ^ 1
            return r0
    }

    @Override // java.lang.Iterable
    public java.util.Iterator<androidx.compose.runtime.tooling.CompositionGroup> iterator() {
            r5 = this;
            androidx.compose.runtime.SourceInformationGroupIterator r0 = new androidx.compose.runtime.SourceInformationGroupIterator
            androidx.compose.runtime.SlotTable r1 = r5.table
            int r2 = r5.parent
            androidx.compose.runtime.GroupSourceInformation r3 = r5.sourceInformation
            androidx.compose.runtime.SourceInformationGroupPath r4 = r5.identityPath
            r0.<init>(r1, r2, r3, r4)
            java.util.Iterator r0 = (java.util.Iterator) r0
            return r0
    }
}
