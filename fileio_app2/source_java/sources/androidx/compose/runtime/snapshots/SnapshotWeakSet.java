package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotWeakSet.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0013\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00028\u0000¢\u0006\u0002\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\u001eJ%\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0002\u0010\"J\r\u0010#\u001a\u00020\u0019H\u0001¢\u0006\u0002\b$J\u001d\u0010%\u001a\u00020&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190(H\u0086\bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00120\u0011X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006)"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotWeakSet;", "T", "", "()V", "hashes", "", "getHashes$runtime_release", "()[I", "setHashes$runtime_release", "([I)V", "size", "", "getSize$runtime_release", "()I", "setSize$runtime_release", "(I)V", "values", "", "Landroidx/compose/runtime/WeakReference;", "getValues$runtime_release", "()[Landroidx/compose/runtime/WeakReference;", "setValues$runtime_release", "([Landroidx/compose/runtime/WeakReference;)V", "[Landroidx/compose/runtime/WeakReference;", "add", "", "value", "(Ljava/lang/Object;)Z", "find", "hash", "(Ljava/lang/Object;I)I", "findExactIndex", "midIndex", "valueHash", "(ILjava/lang/Object;I)I", "isValid", "isValid$runtime_release", "removeIf", "", "block", "Lkotlin/Function1;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnapshotWeakSet<T> {
    public static final int $stable = 8;
    private int[] hashes;
    private int size;
    private androidx.compose.runtime.WeakReference<T>[] values;

    static {
            return
    }

    public SnapshotWeakSet() {
            r2 = this;
            r2.<init>()
            r0 = 16
            int[] r1 = new int[r0]
            r2.hashes = r1
            androidx.compose.runtime.WeakReference[] r0 = new androidx.compose.runtime.WeakReference[r0]
            r2.values = r0
            return
    }

    private final int find(T r5, int r6) {
            r4 = this;
            int r0 = r4.size
            int r0 = r0 + (-1)
            r1 = 0
        L5:
            if (r1 > r0) goto L2d
            int r2 = r1 + r0
            int r2 = r2 >>> 1
            int[] r3 = r4.hashes
            r3 = r3[r2]
            if (r3 >= r6) goto L14
            int r1 = r2 + 1
            goto L5
        L14:
            if (r3 <= r6) goto L19
            int r0 = r2 + (-1)
            goto L5
        L19:
            androidx.compose.runtime.WeakReference<T>[] r0 = r4.values
            r0 = r0[r2]
            if (r0 == 0) goto L24
            java.lang.Object r0 = r0.get()
            goto L25
        L24:
            r0 = 0
        L25:
            if (r5 != r0) goto L28
            return r2
        L28:
            int r5 = r4.findExactIndex(r2, r5, r6)
            return r5
        L2d:
            int r1 = r1 + 1
            int r5 = -r1
            return r5
    }

    private final int findExactIndex(int r4, T r5, int r6) {
            r3 = this;
            int r0 = r4 + (-1)
        L2:
            r1 = 0
            r2 = -1
            if (r2 >= r0) goto L1d
            int[] r2 = r3.hashes
            r2 = r2[r0]
            if (r2 == r6) goto Ld
            goto L1d
        Ld:
            androidx.compose.runtime.WeakReference<T>[] r2 = r3.values
            r2 = r2[r0]
            if (r2 == 0) goto L17
            java.lang.Object r1 = r2.get()
        L17:
            if (r1 != r5) goto L1a
            return r0
        L1a:
            int r0 = r0 + (-1)
            goto L2
        L1d:
            int r4 = r4 + 1
            int r0 = r3.size
        L21:
            if (r4 >= r0) goto L3f
            int[] r2 = r3.hashes
            r2 = r2[r4]
            if (r2 == r6) goto L2d
        L29:
            int r4 = r4 + 1
            int r4 = -r4
            return r4
        L2d:
            androidx.compose.runtime.WeakReference<T>[] r2 = r3.values
            r2 = r2[r4]
            if (r2 == 0) goto L38
            java.lang.Object r2 = r2.get()
            goto L39
        L38:
            r2 = r1
        L39:
            if (r2 != r5) goto L3c
            return r4
        L3c:
            int r4 = r4 + 1
            goto L21
        L3f:
            int r4 = r3.size
            goto L29
    }

    public final boolean add(T r15) {
            r14 = this;
            int r0 = r14.size
            int r1 = androidx.compose.runtime.ActualJvm_jvmKt.identityHashCode(r15)
            if (r0 <= 0) goto L10
            int r2 = r14.find(r15, r1)
            if (r2 < 0) goto L11
            r15 = 0
            return r15
        L10:
            r2 = -1
        L11:
            r3 = 1
            int r2 = r2 + r3
            int r2 = -r2
            androidx.compose.runtime.WeakReference<T>[] r4 = r14.values
            int r5 = r4.length
            if (r0 != r5) goto L3f
            int r5 = r5 * 2
            androidx.compose.runtime.WeakReference[] r11 = new androidx.compose.runtime.WeakReference[r5]
            int[] r12 = new int[r5]
            int r13 = r2 + 1
            kotlin.collections.ArraysKt.copyInto(r4, r11, r13, r2, r0)
            androidx.compose.runtime.WeakReference<T>[] r4 = r14.values
            r9 = 6
            r10 = 0
            r6 = 0
            r7 = 0
            r5 = r11
            r8 = r2
            kotlin.collections.ArraysKt.copyInto$default(r4, r5, r6, r7, r8, r9, r10)
            int[] r4 = r14.hashes
            kotlin.collections.ArraysKt.copyInto(r4, r12, r13, r2, r0)
            int[] r4 = r14.hashes
            r5 = r12
            kotlin.collections.ArraysKt.copyInto$default(r4, r5, r6, r7, r8, r9, r10)
            r14.values = r11
            r14.hashes = r12
            goto L49
        L3f:
            int r5 = r2 + 1
            kotlin.collections.ArraysKt.copyInto(r4, r4, r5, r2, r0)
            int[] r4 = r14.hashes
            kotlin.collections.ArraysKt.copyInto(r4, r4, r5, r2, r0)
        L49:
            androidx.compose.runtime.WeakReference<T>[] r0 = r14.values
            androidx.compose.runtime.WeakReference r4 = new androidx.compose.runtime.WeakReference
            r4.<init>(r15)
            r0[r2] = r4
            int[] r15 = r14.hashes
            r15[r2] = r1
            int r15 = r14.size
            int r15 = r15 + r3
            r14.size = r15
            return r3
    }

    public final int[] getHashes$runtime_release() {
            r1 = this;
            int[] r0 = r1.hashes
            return r0
    }

    public final int getSize$runtime_release() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final androidx.compose.runtime.WeakReference<T>[] getValues$runtime_release() {
            r1 = this;
            androidx.compose.runtime.WeakReference<T>[] r0 = r1.values
            return r0
    }

    public final boolean isValid$runtime_release() {
            r8 = this;
            int r0 = r8.size
            androidx.compose.runtime.WeakReference<T>[] r1 = r8.values
            int[] r2 = r8.hashes
            int r3 = r1.length
            r4 = 0
            if (r0 <= r3) goto Lb
            return r4
        Lb:
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4
        Le:
            if (r6 >= r0) goto L2b
            r7 = r2[r6]
            if (r7 >= r5) goto L15
            return r4
        L15:
            r5 = r1[r6]
            if (r5 != 0) goto L1a
            return r4
        L1a:
            java.lang.Object r5 = r5.get()
            if (r5 == 0) goto L27
            int r5 = androidx.compose.runtime.ActualJvm_jvmKt.identityHashCode(r5)
            if (r7 == r5) goto L27
            return r4
        L27:
            int r6 = r6 + 1
            r5 = r7
            goto Le
        L2b:
            if (r0 >= r3) goto L3a
            r5 = r2[r0]
            if (r5 == 0) goto L32
            return r4
        L32:
            r5 = r1[r0]
            if (r5 == 0) goto L37
            return r4
        L37:
            int r0 = r0 + 1
            goto L2b
        L3a:
            r0 = 1
            return r0
    }

    public final void removeIf(kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r7) {
            r6 = this;
            int r0 = r6.getSize$runtime_release()
            r1 = 0
            r2 = r1
            r3 = r2
        L7:
            r4 = 0
            if (r2 >= r0) goto L3d
            androidx.compose.runtime.WeakReference[] r5 = r6.getValues$runtime_release()
            r5 = r5[r2]
            if (r5 == 0) goto L16
            java.lang.Object r4 = r5.get()
        L16:
            if (r4 == 0) goto L3a
            java.lang.Object r4 = r7.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L3a
            if (r3 == r2) goto L38
            androidx.compose.runtime.WeakReference[] r4 = r6.getValues$runtime_release()
            r4[r3] = r5
            int[] r4 = r6.getHashes$runtime_release()
            int[] r5 = r6.getHashes$runtime_release()
            r5 = r5[r2]
            r4[r3] = r5
        L38:
            int r3 = r3 + 1
        L3a:
            int r2 = r2 + 1
            goto L7
        L3d:
            r7 = r3
        L3e:
            if (r7 >= r0) goto L4f
            androidx.compose.runtime.WeakReference[] r2 = r6.getValues$runtime_release()
            r2[r7] = r4
            int[] r2 = r6.getHashes$runtime_release()
            r2[r7] = r1
            int r7 = r7 + 1
            goto L3e
        L4f:
            if (r3 == r0) goto L54
            r6.setSize$runtime_release(r3)
        L54:
            return
    }

    public final void setHashes$runtime_release(int[] r1) {
            r0 = this;
            r0.hashes = r1
            return
    }

    public final void setSize$runtime_release(int r1) {
            r0 = this;
            r0.size = r1
            return
    }

    public final void setValues$runtime_release(androidx.compose.runtime.WeakReference<T>[] r1) {
            r0 = this;
            r0.values = r1
            return
    }
}
