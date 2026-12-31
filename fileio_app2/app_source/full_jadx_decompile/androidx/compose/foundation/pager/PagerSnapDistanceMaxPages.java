package androidx.compose.foundation.pager;
/* compiled from: PagerSnapDistance.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J0\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/pager/PagerSnapDistanceMaxPages;", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "pagesLimit", "", "(I)V", "calculateTargetPage", "startPage", "suggestedTargetPage", "velocity", "", "pageSize", "pageSpacing", "equals", "", "other", "", "hashCode", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PagerSnapDistanceMaxPages implements androidx.compose.foundation.pager.PagerSnapDistance {
    public static final int $stable = 0;
    private final int pagesLimit;

    static {
            return
    }

    public PagerSnapDistanceMaxPages(int r1) {
            r0 = this;
            r0.<init>()
            r0.pagesLimit = r1
            return
    }

    @Override // androidx.compose.foundation.pager.PagerSnapDistance
    public int calculateTargetPage(int r5, int r6, float r7, int r8, int r9) {
            r4 = this;
            long r7 = (long) r5
            int r5 = r4.pagesLimit
            long r0 = (long) r5
            long r0 = r7 - r0
            r2 = 0
            long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            int r5 = (int) r0
            int r9 = r4.pagesLimit
            long r0 = (long) r9
            long r7 = r7 + r0
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r7 = kotlin.ranges.RangesKt.coerceAtMost(r7, r0)
            int r7 = (int) r7
            int r5 = kotlin.ranges.RangesKt.coerceIn(r6, r5, r7)
            return r5
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.foundation.pager.PagerSnapDistanceMaxPages
            r1 = 0
            if (r0 == 0) goto Le
            int r0 = r2.pagesLimit
            androidx.compose.foundation.pager.PagerSnapDistanceMaxPages r3 = (androidx.compose.foundation.pager.PagerSnapDistanceMaxPages) r3
            int r3 = r3.pagesLimit
            if (r0 != r3) goto Le
            r1 = 1
        Le:
            return r1
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.pagesLimit
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }
}
