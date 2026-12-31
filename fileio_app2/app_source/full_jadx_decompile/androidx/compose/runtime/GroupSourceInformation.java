package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0001H\u0002J\u001e\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u0003J\u000e\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0003J\u000e\u0010)\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0003J\u0010\u0010*\u001a\u00020\t2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020\u0000H\u0002J\u000e\u0010.\u001a\u00020\t2\u0006\u0010+\u001a\u00020,J\u0016\u0010/\u001a\u00020!2\u0006\u00100\u001a\u0002012\u0006\u0010\"\u001a\u00020\u0003J\u0016\u0010/\u001a\u00020!2\u0006\u0010$\u001a\u00020%2\u0006\u0010\"\u001a\u00020\u0003J\u001e\u00102\u001a\u00020!2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0003R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R.\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00063"}, d2 = {"Landroidx/compose/runtime/GroupSourceInformation;", "", "key", "", "sourceInformation", "", "dataStartOffset", "(ILjava/lang/String;I)V", "closed", "", "getClosed", "()Z", "setClosed", "(Z)V", "dataEndOffset", "getDataEndOffset", "()I", "setDataEndOffset", "(I)V", "getDataStartOffset", "groups", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getGroups", "()Ljava/util/ArrayList;", "setGroups", "(Ljava/util/ArrayList;)V", "getKey", "getSourceInformation", "()Ljava/lang/String;", "setSourceInformation", "(Ljava/lang/String;)V", "add", "", "group", "addGroupAfter", "writer", "Landroidx/compose/runtime/SlotWriter;", "predecessor", "close", "dataOffset", "endGrouplessCall", "hasAnchor", "anchor", "Landroidx/compose/runtime/Anchor;", "openInformation", "removeAnchor", "reportGroup", "table", "Landroidx/compose/runtime/SlotTable;", "startGrouplessCall", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GroupSourceInformation {
    public static final int $stable = 8;
    private boolean closed;
    private int dataEndOffset;
    private final int dataStartOffset;
    private java.util.ArrayList<java.lang.Object> groups;
    private final int key;
    private java.lang.String sourceInformation;

    static {
            return
    }

    public GroupSourceInformation(int r1, java.lang.String r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.key = r1
            r0.sourceInformation = r2
            r0.dataStartOffset = r3
            return
    }

    private final void add(java.lang.Object r2) {
            r1 = this;
            java.util.ArrayList<java.lang.Object> r0 = r1.groups
            if (r0 != 0) goto L9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L9:
            r1.groups = r0
            r0.add(r2)
            return
    }

    private final boolean hasAnchor(androidx.compose.runtime.Anchor r7) {
            r6 = this;
            java.util.ArrayList<java.lang.Object> r0 = r6.groups
            r1 = 0
            if (r0 == 0) goto L29
            java.util.List r0 = (java.util.List) r0
            int r2 = r0.size()
            r3 = r1
        Lc:
            if (r3 >= r2) goto L29
            java.lang.Object r4 = r0.get(r3)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            if (r5 != 0) goto L28
            boolean r5 = r4 instanceof androidx.compose.runtime.GroupSourceInformation
            if (r5 == 0) goto L25
            androidx.compose.runtime.GroupSourceInformation r4 = (androidx.compose.runtime.GroupSourceInformation) r4
            boolean r4 = r4.hasAnchor(r7)
            if (r4 == 0) goto L25
            goto L28
        L25:
            int r3 = r3 + 1
            goto Lc
        L28:
            r1 = 1
        L29:
            return r1
    }

    private final androidx.compose.runtime.GroupSourceInformation openInformation() {
            r5 = this;
            java.util.ArrayList<java.lang.Object> r0 = r5.groups
            r1 = 0
            if (r0 == 0) goto L20
            int r2 = r0.size()
            int r2 = r2 + (-1)
        Lb:
            if (r2 < 0) goto L20
            java.lang.Object r3 = r0.get(r2)
            boolean r4 = r3 instanceof androidx.compose.runtime.GroupSourceInformation
            if (r4 == 0) goto L1d
            r4 = r3
            androidx.compose.runtime.GroupSourceInformation r4 = (androidx.compose.runtime.GroupSourceInformation) r4
            boolean r4 = r4.closed
            if (r4 != 0) goto L1d
            goto L21
        L1d:
            int r2 = r2 + (-1)
            goto Lb
        L20:
            r3 = r1
        L21:
            boolean r0 = r3 instanceof androidx.compose.runtime.GroupSourceInformation
            if (r0 == 0) goto L28
            r1 = r3
            androidx.compose.runtime.GroupSourceInformation r1 = (androidx.compose.runtime.GroupSourceInformation) r1
        L28:
            if (r1 == 0) goto L31
            androidx.compose.runtime.GroupSourceInformation r0 = r1.openInformation()
            if (r0 == 0) goto L31
            goto L32
        L31:
            r0 = r5
        L32:
            return r0
    }

    public final void addGroupAfter(androidx.compose.runtime.SlotWriter r6, int r7, int r8) {
            r5 = this;
            java.util.ArrayList<java.lang.Object> r0 = r5.groups
            if (r0 != 0) goto Lb
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.groups = r0
        Lb:
            r1 = 0
            if (r7 < 0) goto L35
            androidx.compose.runtime.Anchor r7 = r6.tryAnchor$runtime_release(r7)
            if (r7 == 0) goto L35
            int r2 = r0.size()
        L18:
            if (r1 >= r2) goto L34
            java.lang.Object r3 = r0.get(r1)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r4 != 0) goto L35
            boolean r4 = r3 instanceof androidx.compose.runtime.GroupSourceInformation
            if (r4 == 0) goto L31
            androidx.compose.runtime.GroupSourceInformation r3 = (androidx.compose.runtime.GroupSourceInformation) r3
            boolean r3 = r3.hasAnchor(r7)
            if (r3 == 0) goto L31
            goto L35
        L31:
            int r1 = r1 + 1
            goto L18
        L34:
            r1 = -1
        L35:
            androidx.compose.runtime.Anchor r6 = r6.anchor(r8)
            r0.add(r1, r6)
            return
    }

    public final void close(int r2) {
            r1 = this;
            r0 = 1
            r1.closed = r0
            r1.dataEndOffset = r2
            return
    }

    public final void endGrouplessCall(int r2) {
            r1 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r1.openInformation()
            r0.close(r2)
            return
    }

    public final boolean getClosed() {
            r1 = this;
            boolean r0 = r1.closed
            return r0
    }

    public final int getDataEndOffset() {
            r1 = this;
            int r0 = r1.dataEndOffset
            return r0
    }

    public final int getDataStartOffset() {
            r1 = this;
            int r0 = r1.dataStartOffset
            return r0
    }

    public final java.util.ArrayList<java.lang.Object> getGroups() {
            r1 = this;
            java.util.ArrayList<java.lang.Object> r0 = r1.groups
            return r0
    }

    public final int getKey() {
            r1 = this;
            int r0 = r1.key
            return r0
    }

    public final java.lang.String getSourceInformation() {
            r1 = this;
            java.lang.String r0 = r1.sourceInformation
            return r0
    }

    public final boolean removeAnchor(androidx.compose.runtime.Anchor r6) {
            r5 = this;
            java.util.ArrayList<java.lang.Object> r0 = r5.groups
            r1 = 1
            if (r0 == 0) goto L3b
            int r2 = r0.size()
            int r2 = r2 - r1
        La:
            if (r2 < 0) goto L30
            java.lang.Object r3 = r0.get(r2)
            boolean r4 = r3 instanceof androidx.compose.runtime.Anchor
            if (r4 == 0) goto L1e
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 == 0) goto L2d
            r0.remove(r2)
            goto L2d
        L1e:
            boolean r4 = r3 instanceof androidx.compose.runtime.GroupSourceInformation
            if (r4 == 0) goto L2d
            androidx.compose.runtime.GroupSourceInformation r3 = (androidx.compose.runtime.GroupSourceInformation) r3
            boolean r3 = r3.removeAnchor(r6)
            if (r3 != 0) goto L2d
            r0.remove(r2)
        L2d:
            int r2 = r2 + (-1)
            goto La
        L30:
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L3b
            r6 = 0
            r5.groups = r6
            r6 = 0
            return r6
        L3b:
            return r1
    }

    public final void reportGroup(androidx.compose.runtime.SlotTable r2, int r3) {
            r1 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r1.openInformation()
            androidx.compose.runtime.Anchor r2 = r2.anchor(r3)
            r0.add(r2)
            return
    }

    public final void reportGroup(androidx.compose.runtime.SlotWriter r2, int r3) {
            r1 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r1.openInformation()
            androidx.compose.runtime.Anchor r2 = r2.anchor(r3)
            r0.add(r2)
            return
    }

    public final void setClosed(boolean r1) {
            r0 = this;
            r0.closed = r1
            return
    }

    public final void setDataEndOffset(int r1) {
            r0 = this;
            r0.dataEndOffset = r1
            return
    }

    public final void setGroups(java.util.ArrayList<java.lang.Object> r1) {
            r0 = this;
            r0.groups = r1
            return
    }

    public final void setSourceInformation(java.lang.String r1) {
            r0 = this;
            r0.sourceInformation = r1
            return
    }

    public final void startGrouplessCall(int r3, java.lang.String r4, int r5) {
            r2 = this;
            androidx.compose.runtime.GroupSourceInformation r0 = r2.openInformation()
            androidx.compose.runtime.GroupSourceInformation r1 = new androidx.compose.runtime.GroupSourceInformation
            r1.<init>(r3, r4, r5)
            r0.add(r1)
            return
    }
}
