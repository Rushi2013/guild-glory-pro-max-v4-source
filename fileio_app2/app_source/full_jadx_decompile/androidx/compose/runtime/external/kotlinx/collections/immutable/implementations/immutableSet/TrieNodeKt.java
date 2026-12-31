package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;
/* compiled from: TrieNode.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a7\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\"\u0004\b\u0000\u0010\u000b*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\f\u001a\u0002H\u000bH\u0002¢\u0006\u0002\u0010\r\u001aL\u0010\u000e\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u00130\u0012H\u0082\b¢\u0006\u0002\u0010\u0014\u001a)\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\u0016\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u0017\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"LOG_MAX_BRANCHING_FACTOR", "", "MAX_BRANCHING_FACTOR", "MAX_BRANCHING_FACTOR_MINUS_ONE", "MAX_SHIFT", "indexSegment", "index", "shift", "addElementAtIndex", "", "", "E", "element", "([Ljava/lang/Object;ILjava/lang/Object;)[Ljava/lang/Object;", "filterTo", "newArray", "newArrayOffset", "predicate", "Lkotlin/Function1;", "", "([Ljava/lang/Object;[Ljava/lang/Object;ILkotlin/jvm/functions/Function1;)I", "removeCellAtIndex", "cellIndex", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TrieNodeKt {
    public static final int LOG_MAX_BRANCHING_FACTOR = 5;
    public static final int MAX_BRANCHING_FACTOR = 32;
    public static final int MAX_BRANCHING_FACTOR_MINUS_ONE = 31;
    public static final int MAX_SHIFT = 30;

    public static final /* synthetic */ java.lang.Object[] access$addElementAtIndex(java.lang.Object[] r0, int r1, java.lang.Object r2) {
            java.lang.Object[] r0 = addElementAtIndex(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object[] access$removeCellAtIndex(java.lang.Object[] r0, int r1) {
            java.lang.Object[] r0 = removeCellAtIndex(r0, r1)
            return r0
    }

    private static final <E> java.lang.Object[] addElementAtIndex(java.lang.Object[] r8, int r9, E r10) {
            int r0 = r8.length
            int r0 = r0 + 1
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
            kotlin.collections.ArraysKt.copyInto(r8, r0, r1, r9, r2)
            r0[r9] = r10
            return r0
    }

    private static final int filterTo(java.lang.Object[] r6, java.lang.Object[] r7, int r8, kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r9) {
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            int r3 = r6.length
            if (r1 >= r3) goto L32
            r3 = 1
            if (r2 > r1) goto Lb
            r4 = r3
            goto Lc
        Lb:
            r4 = r0
        Lc:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r4)
            r4 = r6[r1]
            java.lang.Object r4 = r9.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L2f
            int r4 = r8 + r2
            r5 = r6[r1]
            r7[r4] = r5
            int r2 = r2 + 1
            int r4 = r8 + r2
            int r5 = r7.length
            if (r4 > r5) goto L2b
            goto L2c
        L2b:
            r3 = r0
        L2c:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r3)
        L2f:
            int r1 = r1 + 1
            goto L3
        L32:
            return r2
    }

    static /* synthetic */ int filterTo$default(java.lang.Object[] r4, java.lang.Object[] r5, int r6, kotlin.jvm.functions.Function1 r7, int r8, java.lang.Object r9) {
            r9 = r8 & 2
            r0 = 0
            if (r9 == 0) goto L6
            r6 = r0
        L6:
            r8 = r8 & 4
            if (r8 == 0) goto Le
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt$filterTo$1 r7 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNodeKt$filterTo$1.INSTANCE
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
        Le:
            r8 = r0
            r9 = r8
        L10:
            int r1 = r4.length
            if (r8 >= r1) goto L3f
            r1 = 1
            if (r9 > r8) goto L18
            r2 = r1
            goto L19
        L18:
            r2 = r0
        L19:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r2)
            r2 = r4[r8]
            java.lang.Object r2 = r7.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L3c
            int r2 = r6 + r9
            r3 = r4[r8]
            r5[r2] = r3
            int r9 = r9 + 1
            int r2 = r6 + r9
            int r3 = r5.length
            if (r2 > r3) goto L38
            goto L39
        L38:
            r1 = r0
        L39:
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt.m3425assert(r1)
        L3c:
            int r8 = r8 + 1
            goto L10
        L3f:
            return r9
    }

    public static final int indexSegment(int r0, int r1) {
            int r0 = r0 >> r1
            r0 = r0 & 31
            return r0
    }

    private static final java.lang.Object[] removeCellAtIndex(java.lang.Object[] r8, int r9) {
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
}
