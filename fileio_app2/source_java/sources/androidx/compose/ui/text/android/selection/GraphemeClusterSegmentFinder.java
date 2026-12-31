package androidx.compose.ui.text.android.selection;
/* compiled from: SegmentFinder.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/android/selection/GraphemeClusterSegmentFinder;", "Landroidx/compose/ui/text/android/selection/SegmentFinder;", "()V", "next", "", "offset", "nextEndBoundary", "nextStartBoundary", "previous", "previousEndBoundary", "previousStartBoundary", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class GraphemeClusterSegmentFinder implements androidx.compose.ui.text.android.selection.SegmentFinder {
    public static final int $stable = 0;

    static {
            return
    }

    public GraphemeClusterSegmentFinder() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int next(int r1);

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int nextEndBoundary(int r1) {
            r0 = this;
            int r1 = r0.next(r1)
            return r1
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int nextStartBoundary(int r3) {
            r2 = this;
            int r3 = r2.next(r3)
            r0 = -1
            if (r3 != r0) goto L8
            return r0
        L8:
            int r1 = r2.next(r3)
            if (r1 != r0) goto Lf
            r3 = r0
        Lf:
            return r3
    }

    public abstract int previous(int r1);

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int previousEndBoundary(int r3) {
            r2 = this;
            int r3 = r2.previous(r3)
            r0 = -1
            if (r3 != r0) goto L8
            return r0
        L8:
            int r1 = r2.previous(r3)
            if (r1 != r0) goto Lf
            r3 = r0
        Lf:
            return r3
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int previousStartBoundary(int r1) {
            r0 = this;
            int r1 = r0.previous(r1)
            return r1
    }
}
