package androidx.compose.foundation.lazy.layout;
/* compiled from: IntervalList.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001b\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\tH\u0002J2\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u000e0\u0017H\u0016J\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0012\u001a\u00020\tH\u0096\u0002J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u001a\u001a\u00020\tH\u0002J\u001a\u0010\u001b\u001a\u00020\u001c*\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0012\u001a\u00020\tH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "T", "Landroidx/compose/foundation/lazy/layout/IntervalList;", "()V", "intervals", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "lastInterval", "<set-?>", "", "size", "getSize", "()I", "addInterval", "", "value", "(ILjava/lang/Object;)V", "checkIndexBounds", "index", "forEach", "fromIndex", "toIndex", "block", "Lkotlin/Function1;", "get", "getIntervalForIndex", "itemIndex", "contains", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableIntervalList<T> implements androidx.compose.foundation.lazy.layout.IntervalList<T> {
    public static final int $stable = 8;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.IntervalList.Interval<T>> intervals;
    private androidx.compose.foundation.lazy.layout.IntervalList.Interval<? extends T> lastInterval;
    private int size;

    static {
            return
    }

    public MutableIntervalList() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.foundation.lazy.layout.IntervalList$Interval[] r1 = new androidx.compose.foundation.lazy.layout.IntervalList.Interval[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.intervals = r0
            return
    }

    private final void checkIndexBounds(int r4) {
            r3 = this;
            if (r4 < 0) goto L9
            int r0 = r3.getSize()
            if (r4 >= r0) goto L9
            return
        L9:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = ", size "
            java.lang.StringBuilder r4 = r4.append(r1)
            int r1 = r3.getSize()
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }

    private final boolean contains(androidx.compose.foundation.lazy.layout.IntervalList.Interval<? extends T> r3, int r4) {
            r2 = this;
            int r0 = r3.getStartIndex()
            int r1 = r3.getStartIndex()
            int r3 = r3.getSize()
            int r1 = r1 + r3
            r3 = 0
            if (r4 >= r1) goto L13
            if (r0 > r4) goto L13
            r3 = 1
        L13:
            return r3
    }

    private final androidx.compose.foundation.lazy.layout.IntervalList.Interval<T> getIntervalForIndex(int r3) {
            r2 = this;
            androidx.compose.foundation.lazy.layout.IntervalList$Interval<? extends T> r0 = r2.lastInterval
            if (r0 == 0) goto Lb
            boolean r1 = r2.contains(r0, r3)
            if (r1 == 0) goto Lb
            goto L1c
        Lb:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.IntervalList$Interval<T>> r0 = r2.intervals
            int r3 = androidx.compose.foundation.lazy.layout.IntervalListKt.access$binarySearch(r0, r3)
            java.lang.Object[] r0 = r0.getContent()
            r3 = r0[r3]
            r0 = r3
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r0 = (androidx.compose.foundation.lazy.layout.IntervalList.Interval) r0
            r2.lastInterval = r0
        L1c:
            return r0
    }

    public final void addInterval(int r3, T r4) {
            r2 = this;
            if (r3 < 0) goto L1b
            if (r3 != 0) goto L5
            return
        L5:
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r0 = new androidx.compose.foundation.lazy.layout.IntervalList$Interval
            int r1 = r2.getSize()
            r0.<init>(r1, r3, r4)
            int r4 = r2.getSize()
            int r4 = r4 + r3
            r2.size = r4
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.IntervalList$Interval<T>> r3 = r2.intervals
            r3.add(r0)
            return
        L1b:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "size should be >=0, but was "
            r4.<init>(r0)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public void forEach(int r3, int r4, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.layout.IntervalList.Interval<? extends T>, kotlin.Unit> r5) {
            r2 = this;
            r2.checkIndexBounds(r3)
            r2.checkIndexBounds(r4)
            if (r4 < r3) goto L34
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.IntervalList$Interval<T>> r0 = r2.intervals
            int r3 = androidx.compose.foundation.lazy.layout.IntervalListKt.access$binarySearch(r0, r3)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.IntervalList$Interval<T>> r0 = r2.intervals
            java.lang.Object[] r0 = r0.getContent()
            r0 = r0[r3]
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r0 = (androidx.compose.foundation.lazy.layout.IntervalList.Interval) r0
            int r0 = r0.getStartIndex()
        L1c:
            if (r0 > r4) goto L33
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.IntervalList$Interval<T>> r1 = r2.intervals
            java.lang.Object[] r1 = r1.getContent()
            r1 = r1[r3]
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r1 = (androidx.compose.foundation.lazy.layout.IntervalList.Interval) r1
            r5.invoke(r1)
            int r1 = r1.getSize()
            int r0 = r0 + r1
            int r3 = r3 + 1
            goto L1c
        L33:
            return
        L34:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "toIndex ("
            r5.<init>(r0)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r5 = ") should be not smaller than fromIndex ("
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            r4 = 41
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public androidx.compose.foundation.lazy.layout.IntervalList.Interval<T> get(int r1) {
            r0 = this;
            r0.checkIndexBounds(r1)
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r1 = r0.getIntervalForIndex(r1)
            return r1
    }

    @Override // androidx.compose.foundation.lazy.layout.IntervalList
    public int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }
}
