package androidx.compose.ui.text.android.selection;
/* compiled from: SegmentFinder.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"createGraphemeClusterSegmentFinder", "Landroidx/compose/ui/text/android/selection/SegmentFinder;", "text", "", "textPaint", "Landroid/text/TextPaint;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SegmentFinder_androidKt {
    public static final androidx.compose.ui.text.android.selection.SegmentFinder createGraphemeClusterSegmentFinder(java.lang.CharSequence r2, android.text.TextPaint r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto Le
            androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinderApi29 r0 = new androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinderApi29
            r0.<init>(r2, r3)
            androidx.compose.ui.text.android.selection.SegmentFinder r0 = (androidx.compose.ui.text.android.selection.SegmentFinder) r0
            goto L16
        Le:
            androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinderUnderApi29 r3 = new androidx.compose.ui.text.android.selection.GraphemeClusterSegmentFinderUnderApi29
            r3.<init>(r2)
            r0 = r3
            androidx.compose.ui.text.android.selection.SegmentFinder r0 = (androidx.compose.ui.text.android.selection.SegmentFinder) r0
        L16:
            return r0
    }
}
