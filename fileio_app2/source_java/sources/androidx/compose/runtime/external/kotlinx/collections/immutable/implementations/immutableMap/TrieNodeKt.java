package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;
/* compiled from: TrieNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0018\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001H\u0000\u001aE\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u0002H\f2\u0006\u0010\u0010\u001a\u0002H\rH\u0002¢\u0006\u0002\u0010\u0011\u001a)\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0013\u001a)\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0015\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0013\u001aA\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00012\u000e\u0010\u0017\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0018H\u0002¢\u0006\u0002\u0010\u0019\u001aM\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r*\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u0002H\f2\u0006\u0010\u0010\u001a\u0002H\rH\u0002¢\u0006\u0002\u0010\u001b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"ENTRY_SIZE", "", "LOG_MAX_BRANCHING_FACTOR", "MAX_BRANCHING_FACTOR", "MAX_BRANCHING_FACTOR_MINUS_ONE", "MAX_SHIFT", "indexSegment", "index", "shift", "insertEntryAtIndex", "", "", "K", "V", "keyIndex", "key", "value", "([Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;", "removeEntryAtIndex", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "removeNodeAtIndex", "nodeIndex", "replaceEntryWithNode", "newNode", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "([Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;)[Ljava/lang/Object;", "replaceNodeWithEntry", "([Ljava/lang/Object;IILjava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieNodeKt {
    public static final int ENTRY_SIZE = 2;
    public static final int LOG_MAX_BRANCHING_FACTOR = 5;
    public static final int MAX_BRANCHING_FACTOR = 32;
    public static final int MAX_BRANCHING_FACTOR_MINUS_ONE = 31;
    public static final int MAX_SHIFT = 30;

    public static final /* synthetic */ java.lang.Object[] access$insertEntryAtIndex(java.lang.Object[] r0, int r1, java.lang.Object r2, java.lang.Object r3) {
            java.lang.Object[] r0 = insertEntryAtIndex(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object[] access$removeEntryAtIndex(java.lang.Object[] r0, int r1) {
            java.lang.Object[] r0 = removeEntryAtIndex(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object[] access$removeNodeAtIndex(java.lang.Object[] r0, int r1) {
            java.lang.Object[] r0 = removeNodeAtIndex(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object[] access$replaceEntryWithNode(java.lang.Object[] r0, int r1, int r2, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r3) {
            java.lang.Object[] r0 = replaceEntryWithNode(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ java.lang.Object[] access$replaceNodeWithEntry(java.lang.Object[] r0, int r1, int r2, java.lang.Object r3, java.lang.Object r4) {
            java.lang.Object[] r0 = replaceNodeWithEntry(r0, r1, r2, r3, r4)
            return r0
    }

    public static final int indexSegment(int r0, int r1) {
            int r0 = r0 >> r1
            r0 = r0 & 31
            return r0
    }

    private static final <K, V> java.lang.Object[] insertEntryAtIndex(java.lang.Object[] r8, int r9, K r10, V r11) {
            int r0 = r8.length
            int r0 = r0 + 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            r2 = r0
            r5 = r9
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            int r1 = r9 + 2
            int r2 = r8.length
            kotlin.collections.ArraysKt.copyInto(r8, r0, r1, r9, r2)
            r0[r9] = r10
            int r9 = r9 + 1
            r0[r9] = r11
            return r0
    }

    private static final java.lang.Object[] removeEntryAtIndex(java.lang.Object[] r8, int r9) {
            int r0 = r8.length
            int r0 = r0 + (-2)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            r2 = r0
            r5 = r9
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            int r1 = r9 + 2
            int r2 = r8.length
            kotlin.collections.ArraysKt.copyInto(r8, r0, r9, r1, r2)
            return r0
    }

    private static final java.lang.Object[] removeNodeAtIndex(java.lang.Object[] r8, int r9) {
            int r0 = r8.length
            int r0 = r0 + (-1)
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            r1 = r8
            r2 = r0
            r5 = r9
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            int r1 = r9 + 1
            int r2 = r8.length
            kotlin.collections.ArraysKt.copyInto(r8, r0, r9, r1, r2)
            return r0
    }

    private static final java.lang.Object[] replaceEntryWithNode(java.lang.Object[] r9, int r10, int r11, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<?, ?> r12) {
            int r0 = r11 + (-2)
            int r1 = r9.length
            int r1 = r1 + (-1)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r7 = 6
            r8 = 0
            r4 = 0
            r5 = 0
            r2 = r9
            r3 = r1
            r6 = r10
            kotlin.collections.ArraysKt.copyInto$default(r2, r3, r4, r5, r6, r7, r8)
            int r2 = r10 + 2
            kotlin.collections.ArraysKt.copyInto(r9, r1, r10, r2, r11)
            r1[r0] = r12
            int r10 = r11 + (-1)
            int r12 = r9.length
            kotlin.collections.ArraysKt.copyInto(r9, r1, r10, r11, r12)
            return r1
    }

    private static final <K, V> java.lang.Object[] replaceNodeWithEntry(java.lang.Object[] r3, int r4, int r5, K r6, V r7) {
            int r0 = r3.length
            int r0 = r0 + 1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r3, r0)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = r4 + 2
            int r2 = r4 + 1
            int r3 = r3.length
            kotlin.collections.ArraysKt.copyInto(r0, r0, r1, r2, r3)
            int r3 = r5 + 2
            kotlin.collections.ArraysKt.copyInto(r0, r0, r3, r5, r4)
            r0[r5] = r6
            int r5 = r5 + 1
            r0[r5] = r7
            return r0
    }
}
