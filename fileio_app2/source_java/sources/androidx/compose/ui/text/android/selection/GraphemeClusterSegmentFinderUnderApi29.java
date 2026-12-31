package androidx.compose.ui.text.android.selection;
/* compiled from: SegmentFinder.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Landroidx/compose/ui/text/android/selection/GraphemeClusterSegmentFinderUnderApi29;", "Landroidx/compose/ui/text/android/selection/GraphemeClusterSegmentFinder;", "text", "", "(Ljava/lang/CharSequence;)V", "breakIterator", "Ljava/text/BreakIterator;", "kotlin.jvm.PlatformType", "next", "", "offset", "previous", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphemeClusterSegmentFinderUnderApi29 extends androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinder {
    public static final int $stable = 8;
    private final java.text.BreakIterator breakIterator;
    private final java.lang.CharSequence text;

    static {
            return
    }

    public GraphemeClusterSegmentFinderUnderApi29(java.lang.CharSequence r2) {
            r1 = this;
            r1.<init>()
            r1.text = r2
            java.text.BreakIterator r0 = java.text.BreakIterator.getCharacterInstance()
            java.lang.String r2 = r2.toString()
            r0.setText(r2)
            r1.breakIterator = r0
            return
    }

    @Override // androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinder
    public int next(int r2) {
            r1 = this;
            java.text.BreakIterator r0 = r1.breakIterator
            int r2 = r0.following(r2)
            return r2
    }

    @Override // androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinder
    public int previous(int r2) {
            r1 = this;
            java.text.BreakIterator r0 = r1.breakIterator
            int r2 = r0.preceding(r2)
            return r2
    }
}
