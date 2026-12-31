package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0017H\u0096\u0002J\t\u0010\u0018\u001a\u00020\u0002H\u0096\u0002R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/SourceInformationGroupIterator;", "", "Landroidx/compose/runtime/tooling/CompositionGroup;", "table", "Landroidx/compose/runtime/SlotTable;", "parent", "", "group", "Landroidx/compose/runtime/GroupSourceInformation;", "path", "Landroidx/compose/runtime/SourceInformationGroupPath;", "(Landroidx/compose/runtime/SlotTable;ILandroidx/compose/runtime/GroupSourceInformation;Landroidx/compose/runtime/SourceInformationGroupPath;)V", "getGroup", "()Landroidx/compose/runtime/GroupSourceInformation;", "index", "getParent", "()I", "getPath", "()Landroidx/compose/runtime/SourceInformationGroupPath;", "getTable", "()Landroidx/compose/runtime/SlotTable;", "version", "hasNext", "", "next", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SourceInformationGroupIterator implements java.util.Iterator<androidx.compose.runtime.tooling.CompositionGroup>, kotlin.jvm.internal.markers.KMappedMarker {
    private final androidx.compose.runtime.GroupSourceInformation group;
    private int index;
    private final int parent;
    private final androidx.compose.runtime.SourceInformationGroupPath path;
    private final androidx.compose.runtime.SlotTable table;
    private final int version;

    public SourceInformationGroupIterator(androidx.compose.runtime.SlotTable r1, int r2, androidx.compose.runtime.GroupSourceInformation r3, androidx.compose.runtime.SourceInformationGroupPath r4) {
            r0 = this;
            r0.<init>()
            r0.table = r1
            r0.parent = r2
            r0.group = r3
            r0.path = r4
            int r1 = r1.getVersion$runtime_release()
            r0.version = r1
            return
    }

    public final androidx.compose.runtime.GroupSourceInformation getGroup() {
            r1 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r1.group
            return r0
    }

    public final int getParent() {
            r1 = this;
            int r0 = r1.parent
            return r0
    }

    public final androidx.compose.runtime.SourceInformationGroupPath getPath() {
            r1 = this;
            androidx.compose.runtime.SourceInformationGroupPath r0 = r1.path
            return r0
    }

    public final androidx.compose.runtime.SlotTable getTable() {
            r1 = this;
            androidx.compose.runtime.SlotTable r0 = r1.table
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r3 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r3.group
            java.util.ArrayList r0 = r0.getGroups()
            r1 = 0
            if (r0 == 0) goto L13
            int r2 = r3.index
            int r0 = r0.size()
            if (r2 >= r0) goto L13
            r0 = 1
            r1 = r0
        L13:
            return r1
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public androidx.compose.runtime.tooling.CompositionGroup next() {
            r7 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r7.group
            java.util.ArrayList r0 = r0.getGroups()
            if (r0 == 0) goto L13
            int r1 = r7.index
            int r2 = r1 + 1
            r7.index = r2
            java.lang.Object r0 = r0.get(r1)
            goto L14
        L13:
            r0 = 0
        L14:
            boolean r1 = r0 instanceof androidx.compose.runtime.Anchor
            if (r1 == 0) goto L2a
            androidx.compose.runtime.SlotTableGroup r1 = new androidx.compose.runtime.SlotTableGroup
            androidx.compose.runtime.SlotTable r2 = r7.table
            androidx.compose.runtime.Anchor r0 = (androidx.compose.runtime.Anchor) r0
            int r0 = r0.getLocation$runtime_release()
            int r3 = r7.version
            r1.<init>(r2, r0, r3)
            androidx.compose.runtime.tooling.CompositionGroup r1 = (androidx.compose.runtime.tooling.CompositionGroup) r1
            goto L48
        L2a:
            boolean r1 = r0 instanceof androidx.compose.runtime.GroupSourceInformation
            if (r1 == 0) goto L49
            androidx.compose.runtime.SourceInformationSlotTableGroup r1 = new androidx.compose.runtime.SourceInformationSlotTableGroup
            androidx.compose.runtime.SlotTable r2 = r7.table
            int r3 = r7.parent
            androidx.compose.runtime.GroupSourceInformation r0 = (androidx.compose.runtime.GroupSourceInformation) r0
            androidx.compose.runtime.RelativeGroupPath r4 = new androidx.compose.runtime.RelativeGroupPath
            androidx.compose.runtime.SourceInformationGroupPath r5 = r7.path
            int r6 = r7.index
            int r6 = r6 + (-1)
            r4.<init>(r5, r6)
            androidx.compose.runtime.SourceInformationGroupPath r4 = (androidx.compose.runtime.SourceInformationGroupPath) r4
            r1.<init>(r2, r3, r0, r4)
            androidx.compose.runtime.tooling.CompositionGroup r1 = (androidx.compose.runtime.tooling.CompositionGroup) r1
        L48:
            return r1
        L49:
            java.lang.String r0 = "Unexpected group information structure"
            androidx.compose.runtime.ComposerKt.composeRuntimeError(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ androidx.compose.runtime.tooling.CompositionGroup next() {
            r1 = this;
            androidx.compose.runtime.tooling.CompositionGroup r0 = r1.next()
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
