package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutBeyondBoundsInfo.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "", "()V", "beyondBoundsItems", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;", "end", "", "getEnd", "()I", "start", "getStart", "addInterval", "hasIntervals", "", "removeInterval", "", "interval", "Interval", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutBeyondBoundsInfo {
    public static final int $stable = 0;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval> beyondBoundsItems;

    /* compiled from: LazyLayoutBeyondBoundsInfo.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;", "", "start", "", "end", "(II)V", "getEnd", "()I", "getStart", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Interval {
        public static final int $stable = 0;
        private final int end;
        private final int start;

        static {
                return
        }

        public Interval(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.start = r1
                r0.end = r2
                if (r1 < 0) goto L18
                if (r2 < r1) goto Lc
                return
            Lc:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "end index greater than start"
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            L18:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "negative start index"
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
        }

        public static /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval copy$default(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval r0, int r1, int r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                int r1 = r0.start
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                int r2 = r0.end
            Lc:
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r0 = r0.copy(r1, r2)
                return r0
        }

        public final int component1() {
                r1 = this;
                int r0 = r1.start
                return r0
        }

        public final int component2() {
                r1 = this;
                int r0 = r1.end
                return r0
        }

        public final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval copy(int r2, int r3) {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r5 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r5
                int r1 = r4.start
                int r3 = r5.start
                if (r1 == r3) goto L13
                return r2
            L13:
                int r1 = r4.end
                int r5 = r5.end
                if (r1 == r5) goto L1a
                return r2
            L1a:
                return r0
        }

        public final int getEnd() {
                r1 = this;
                int r0 = r1.end
                return r0
        }

        public final int getStart() {
                r1 = this;
                int r0 = r1.start
                return r0
        }

        public int hashCode() {
                r2 = this;
                int r0 = r2.start
                int r0 = java.lang.Integer.hashCode(r0)
                int r0 = r0 * 31
                int r1 = r2.end
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Interval(start="
                r0.<init>(r1)
                int r1 = r2.start
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", end="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.end
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            int r0 = androidx.compose.runtime.collection.MutableVector.$stable
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.$stable = r0
            return
    }

    public LazyLayoutBeyondBoundsInfo() {
            r3 = this;
            r3.<init>()
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval[] r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.beyondBoundsItems = r0
            return
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval addInterval(int r2, int r3) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval
            r0.<init>(r2, r3)
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval> r2 = r1.beyondBoundsItems
            r2.add(r0)
            return r0
    }

    public final int getEnd() {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval> r0 = r6.beyondBoundsItems
            java.lang.Object r0 = r0.first()
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r0
            int r0 = r0.getEnd()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval> r1 = r6.beyondBoundsItems
            int r2 = r1.getSize()
            if (r2 <= 0) goto L2b
            java.lang.Object[] r1 = r1.getContent()
            r3 = 0
        L19:
            r4 = r1[r3]
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r4 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r4
            int r5 = r4.getEnd()
            if (r5 <= r0) goto L27
            int r0 = r4.getEnd()
        L27:
            int r3 = r3 + 1
            if (r3 < r2) goto L19
        L2b:
            return r0
    }

    public final int getStart() {
            r6 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval> r0 = r6.beyondBoundsItems
            java.lang.Object r0 = r0.first()
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r0
            int r0 = r0.getStart()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval> r1 = r6.beyondBoundsItems
            int r2 = r1.getSize()
            if (r2 <= 0) goto L2b
            java.lang.Object[] r1 = r1.getContent()
            r3 = 0
        L19:
            r4 = r1[r3]
            androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval r4 = (androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval) r4
            int r5 = r4.getStart()
            if (r5 >= r0) goto L27
            int r0 = r4.getStart()
        L27:
            int r3 = r3 + 1
            if (r3 < r2) goto L19
        L2b:
            if (r0 < 0) goto L2e
            return r0
        L2e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative minIndex"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final boolean hasIntervals() {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval> r0 = r1.beyondBoundsItems
            boolean r0 = r0.isNotEmpty()
            return r0
    }

    public final void removeInterval(androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo.Interval r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo$Interval> r0 = r1.beyondBoundsItems
            r0.remove(r2)
            return
    }
}
