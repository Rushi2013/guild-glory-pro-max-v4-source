package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotDoubleIndexHeap.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0004H\u0002J\u0010\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u0004J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0004J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0007J\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap;", "", "()V", "firstFreeHandle", "", "handles", "", "index", "<set-?>", "size", "getSize", "()I", "values", "add", "value", "allocateHandle", "ensure", "", "atLeast", "freeHandle", "handle", "lowestOrDefault", "default", "remove", "shiftDown", "shiftUp", "swap", "a", "b", "validate", "validateHandle", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotDoubleIndexHeap {
    public static final int $stable = 8;
    private int firstFreeHandle;
    private int[] handles;
    private int[] index;
    private int size;
    private int[] values;

    static {
            return
    }

    public SnapshotDoubleIndexHeap() {
            r4 = this;
            r4.<init>()
            r0 = 16
            int[] r1 = new int[r0]
            r4.values = r1
            int[] r1 = new int[r0]
            r4.index = r1
            int[] r1 = new int[r0]
            r2 = 0
        L10:
            if (r2 >= r0) goto L18
            int r3 = r2 + 1
            r1[r2] = r3
            r2 = r3
            goto L10
        L18:
            r4.handles = r1
            return
    }

    private final int allocateHandle() {
            r9 = this;
            int[] r0 = r9.handles
            int r0 = r0.length
            int r1 = r9.firstFreeHandle
            if (r1 < r0) goto L22
            int r0 = r0 * 2
            int[] r8 = new int[r0]
            r1 = 0
        Lc:
            if (r1 >= r0) goto L14
            int r2 = r1 + 1
            r8[r1] = r2
            r1 = r2
            goto Lc
        L14:
            int[] r1 = r9.handles
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r8
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            r9.handles = r8
        L22:
            int r0 = r9.firstFreeHandle
            int[] r1 = r9.handles
            r1 = r1[r0]
            r9.firstFreeHandle = r1
            return r0
    }

    private final void ensure(int r11) {
            r10 = this;
            int[] r0 = r10.values
            int r1 = r0.length
            if (r11 > r1) goto L6
            return
        L6:
            int r1 = r1 * 2
            int[] r11 = new int[r1]
            int[] r9 = new int[r1]
            r5 = 14
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r1 = r11
            kotlin.collections.ArraysKt.copyInto$default(r0, r1, r2, r3, r4, r5, r6)
            int[] r2 = r10.index
            r7 = 14
            r8 = 0
            r5 = 0
            r6 = 0
            r3 = r9
            kotlin.collections.ArraysKt.copyInto$default(r2, r3, r4, r5, r6, r7, r8)
            r10.values = r11
            r10.index = r9
            return
    }

    private final void freeHandle(int r3) {
            r2 = this;
            int[] r0 = r2.handles
            int r1 = r2.firstFreeHandle
            r0[r3] = r1
            r2.firstFreeHandle = r3
            return
    }

    public static /* synthetic */ int lowestOrDefault$default(androidx.compose.runtime.snapshots.SnapshotDoubleIndexHeap r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            int r0 = r0.lowestOrDefault(r1)
            return r0
    }

    private final void shiftDown(int r7) {
            r6 = this;
            int[] r0 = r6.values
            int r1 = r6.size
            int r1 = r1 >> 1
        L6:
            if (r7 >= r1) goto L2d
            int r2 = r7 + 1
            int r2 = r2 << 1
            int r3 = r2 + (-1)
            int r4 = r6.size
            if (r2 >= r4) goto L22
            r4 = r0[r2]
            r5 = r0[r3]
            if (r4 >= r5) goto L22
            r3 = r0[r7]
            if (r4 >= r3) goto L21
            r6.swap(r2, r7)
            r7 = r2
            goto L6
        L21:
            return
        L22:
            r2 = r0[r3]
            r4 = r0[r7]
            if (r2 >= r4) goto L2d
            r6.swap(r3, r7)
            r7 = r3
            goto L6
        L2d:
            return
    }

    private final void shiftUp(int r5) {
            r4 = this;
            int[] r0 = r4.values
            r1 = r0[r5]
        L4:
            if (r5 <= 0) goto L15
            int r2 = r5 + 1
            int r2 = r2 >> 1
            int r2 = r2 + (-1)
            r3 = r0[r2]
            if (r3 <= r1) goto L15
            r4.swap(r2, r5)
            r5 = r2
            goto L4
        L15:
            return
    }

    private final void swap(int r6, int r7) {
            r5 = this;
            int[] r0 = r5.values
            int[] r1 = r5.index
            int[] r2 = r5.handles
            r3 = r0[r6]
            r4 = r0[r7]
            r0[r6] = r4
            r0[r7] = r3
            r0 = r1[r6]
            r3 = r1[r7]
            r1[r6] = r3
            r1[r7] = r0
            r0 = r1[r6]
            r2[r0] = r6
            r6 = r1[r7]
            r2[r6] = r7
            return
    }

    public final int add(int r4) {
            r3 = this;
            int r0 = r3.size
            int r0 = r0 + 1
            r3.ensure(r0)
            int r0 = r3.size
            int r1 = r0 + 1
            r3.size = r1
            int r1 = r3.allocateHandle()
            int[] r2 = r3.values
            r2[r0] = r4
            int[] r4 = r3.index
            r4[r0] = r1
            int[] r4 = r3.handles
            r4[r1] = r0
            r3.shiftUp(r0)
            return r1
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final int lowestOrDefault(int r2) {
            r1 = this;
            int r0 = r1.size
            if (r0 <= 0) goto L9
            int[] r2 = r1.values
            r0 = 0
            r2 = r2[r0]
        L9:
            return r2
    }

    public final void remove(int r3) {
            r2 = this;
            int[] r0 = r2.handles
            r0 = r0[r3]
            int r1 = r2.size
            int r1 = r1 + (-1)
            r2.swap(r0, r1)
            int r1 = r2.size
            int r1 = r1 + (-1)
            r2.size = r1
            r2.shiftUp(r0)
            r2.shiftDown(r0)
            r2.freeHandle(r3)
            return
    }

    public final void validate() {
            r6 = this;
            int r0 = r6.size
            r1 = 1
            r2 = r1
        L4:
            if (r2 >= r0) goto L34
            int r3 = r2 + 1
            int r4 = r3 >> 1
            int r4 = r4 - r1
            int[] r5 = r6.values
            r4 = r5[r4]
            r5 = r5[r2]
            if (r4 > r5) goto L15
            r2 = r3
            goto L4
        L15:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Index "
            r1.<init>(r3)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = " is out of place"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L34:
            return
    }

    public final void validateHandle(int r5, int r6) {
            r4 = this;
            int[] r0 = r4.handles
            r0 = r0[r5]
            int[] r1 = r4.index
            r1 = r1[r0]
            if (r1 != r5) goto L42
            int[] r1 = r4.values
            r1 = r1[r0]
            if (r1 != r6) goto L11
            return
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Value for handle "
            r2.<init>(r3)
            java.lang.StringBuilder r5 = r2.append(r5)
            java.lang.String r2 = " was "
            java.lang.StringBuilder r5 = r5.append(r2)
            int[] r2 = r4.values
            r0 = r2[r0]
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r0 = " but was supposed to be "
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            throw r1
        L42:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Index for handle "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r0 = " is corrupted"
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }
}
