package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutKeyIndexMap.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0012\u001a\u00020\fH\u0016R\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/lazy/layout/NearestRangeKeyIndexMap;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "nearestRange", "Lkotlin/ranges/IntRange;", "intervalContent", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "(Lkotlin/ranges/IntRange;Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;)V", "keys", "", "", "[Ljava/lang/Object;", "keysStartIndex", "", "map", "Landroidx/collection/ObjectIntMap;", "getIndex", "key", "getKey", "index", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NearestRangeKeyIndexMap implements androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap {
    public static final int $stable = 8;
    private final java.lang.Object[] keys;
    private final int keysStartIndex;
    private final androidx.collection.ObjectIntMap<java.lang.Object> map;

    static {
            return
    }

    public NearestRangeKeyIndexMap(kotlin.ranges.IntRange r4, androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent<?> r5) {
            r3 = this;
            r3.<init>()
            androidx.compose.foundation.lazy.layout.IntervalList r5 = r5.getIntervals()
            int r0 = r4.getFirst()
            if (r0 < 0) goto L49
            int r4 = r4.getLast()
            int r1 = r5.getSize()
            int r1 = r1 + (-1)
            int r4 = java.lang.Math.min(r4, r1)
            if (r4 >= r0) goto L2b
            androidx.collection.ObjectIntMap r4 = androidx.collection.ObjectIntMapKt.emptyObjectIntMap()
            r3.map = r4
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r3.keys = r5
            r3.keysStartIndex = r4
            goto L48
        L2b:
            int r1 = r4 - r0
            int r1 = r1 + 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3.keys = r2
            r3.keysStartIndex = r0
            androidx.collection.MutableObjectIntMap r2 = new androidx.collection.MutableObjectIntMap
            r2.<init>(r1)
            androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap$2$1 r1 = new androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap$2$1
            r1.<init>(r0, r4, r2, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r5.forEach(r0, r4, r1)
            androidx.collection.ObjectIntMap r2 = (androidx.collection.ObjectIntMap) r2
            r3.map = r2
        L48:
            return
        L49:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "negative nearestRange.first"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public static final /* synthetic */ java.lang.Object[] access$getKeys$p(androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap r0) {
            java.lang.Object[] r0 = r0.keys
            return r0
    }

    public static final /* synthetic */ int access$getKeysStartIndex$p(androidx.compose.foundation.lazy.layout.NearestRangeKeyIndexMap r0) {
            int r0 = r0.keysStartIndex
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap
    public int getIndex(java.lang.Object r2) {
            r1 = this;
            androidx.collection.ObjectIntMap<java.lang.Object> r0 = r1.map
            int r2 = r0.findKeyIndex(r2)
            if (r2 < 0) goto Ld
            int[] r0 = r0.values
            r2 = r0[r2]
            goto Le
        Ld:
            r2 = -1
        Le:
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap
    public java.lang.Object getKey(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.keys
            int r1 = r2.keysStartIndex
            int r3 = r3 - r1
            if (r3 < 0) goto L10
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r0)
            if (r3 > r1) goto L10
            r3 = r0[r3]
            goto L11
        L10:
            r3 = 0
        L11:
            return r3
    }
}
