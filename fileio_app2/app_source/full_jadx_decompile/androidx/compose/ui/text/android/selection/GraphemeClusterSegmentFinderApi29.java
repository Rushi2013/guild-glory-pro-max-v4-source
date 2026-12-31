package androidx.compose.ui.text.android.selection;
/* compiled from: SegmentFinder.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/android/selection/GraphemeClusterSegmentFinderApi29;", "Landroidx/compose/ui/text/android/selection/GraphemeClusterSegmentFinder;", "text", "", "textPaint", "Landroid/text/TextPaint;", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;)V", "next", "", "offset", "previous", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphemeClusterSegmentFinderApi29 extends androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinder {
    public static final int $stable = 8;
    private final java.lang.CharSequence text;
    private final android.text.TextPaint textPaint;

    static {
            return
    }

    public GraphemeClusterSegmentFinderApi29(java.lang.CharSequence r1, android.text.TextPaint r2) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.textPaint = r2
            return
    }

    @Override // androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinder
    public int next(int r8) {
            r7 = this;
            android.text.TextPaint r0 = r7.textPaint
            java.lang.CharSequence r1 = r7.text
            int r3 = r1.length()
            r4 = 0
            r6 = 0
            r2 = 0
            r5 = r8
            int r8 = r0.getTextRunCursor(r1, r2, r3, r4, r5, r6)
            return r8
    }

    @Override // androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinder
    public int previous(int r8) {
            r7 = this;
            android.text.TextPaint r0 = r7.textPaint
            java.lang.CharSequence r1 = r7.text
            int r3 = r1.length()
            r4 = 0
            r6 = 2
            r2 = 0
            r5 = r8
            int r8 = r0.getTextRunCursor(r1, r2, r3, r4, r5, r6)
            return r8
    }
}
