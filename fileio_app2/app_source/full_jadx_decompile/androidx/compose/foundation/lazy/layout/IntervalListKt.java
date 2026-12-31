package androidx.compose.foundation.lazy.layout;
/* compiled from: IntervalList.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\u0003¨\u0006\u0006"}, d2 = {"binarySearch", "", "T", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/IntervalList$Interval;", "itemIndex", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntervalListKt {
    public static final /* synthetic */ int access$binarySearch(androidx.compose.runtime.collection.MutableVector r0, int r1) {
            int r0 = binarySearch(r0, r1)
            return r0
    }

    private static final <T> int binarySearch(androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.IntervalList.Interval<T>> r4, int r5) {
            int r0 = r4.getSize()
            int r0 = r0 + (-1)
            r1 = 0
        L7:
            if (r1 >= r0) goto L33
            int r2 = r0 - r1
            int r2 = r2 / 2
            int r2 = r2 + r1
            java.lang.Object[] r3 = r4.getContent()
            r3 = r3[r2]
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r3 = (androidx.compose.foundation.lazy.layout.IntervalList.Interval) r3
            int r3 = r3.getStartIndex()
            if (r3 != r5) goto L1d
            return r2
        L1d:
            if (r3 >= r5) goto L30
            int r1 = r2 + 1
            java.lang.Object[] r3 = r4.getContent()
            r3 = r3[r1]
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r3 = (androidx.compose.foundation.lazy.layout.IntervalList.Interval) r3
            int r3 = r3.getStartIndex()
            if (r5 >= r3) goto L7
            return r2
        L30:
            int r0 = r2 + (-1)
            goto L7
        L33:
            return r1
    }
}
