package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/GroupInfo;", "", "slotIndex", "", "nodeIndex", "nodeCount", "(III)V", "getNodeCount", "()I", "setNodeCount", "(I)V", "getNodeIndex", "setNodeIndex", "getSlotIndex", "setSlotIndex", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class GroupInfo {
    private int nodeCount;
    private int nodeIndex;
    private int slotIndex;

    public GroupInfo(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.slotIndex = r1
            r0.nodeIndex = r2
            r0.nodeCount = r3
            return
    }

    public final int getNodeCount() {
            r1 = this;
            int r0 = r1.nodeCount
            return r0
    }

    public final int getNodeIndex() {
            r1 = this;
            int r0 = r1.nodeIndex
            return r0
    }

    public final int getSlotIndex() {
            r1 = this;
            int r0 = r1.slotIndex
            return r0
    }

    public final void setNodeCount(int r1) {
            r0 = this;
            r0.nodeCount = r1
            return
    }

    public final void setNodeIndex(int r1) {
            r0 = this;
            r0.nodeIndex = r1
            return
    }

    public final void setSlotIndex(int r1) {
            r0 = this;
            r0.slotIndex = r1
            return
    }
}
