package androidx.compose.ui.text.android.selection;
/* compiled from: SegmentFinder.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/android/selection/WordSegmentFinder;", "Landroidx/compose/ui/text/android/selection/SegmentFinder;", "text", "", "wordIterator", "Landroidx/compose/ui/text/android/selection/WordIterator;", "(Ljava/lang/CharSequence;Landroidx/compose/ui/text/android/selection/WordIterator;)V", "nextEndBoundary", "", "offset", "nextStartBoundary", "previousEndBoundary", "previousStartBoundary", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WordSegmentFinder implements androidx.compose.ui.text.android.selection.SegmentFinder {
    public static final int $stable = 8;
    private final java.lang.CharSequence text;
    private final androidx.compose.ui.text.android.selection.WordIterator wordIterator;

    static {
            return
    }

    public WordSegmentFinder(java.lang.CharSequence r1, androidx.compose.ui.text.android.selection.WordIterator r2) {
            r0 = this;
            r0.<init>()
            r0.text = r1
            r0.wordIterator = r2
            return
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int nextEndBoundary(int r3) {
            r2 = this;
        L0:
            androidx.compose.ui.text.android.selection.WordIterator r0 = r2.wordIterator
            int r3 = r0.nextBoundary(r3)
            r0 = -1
            if (r3 != r0) goto La
            return r0
        La:
            java.lang.CharSequence r0 = r2.text
            int r1 = r3 + (-1)
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 != 0) goto L0
            return r3
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int nextStartBoundary(int r3) {
            r2 = this;
        L0:
            androidx.compose.ui.text.android.selection.WordIterator r0 = r2.wordIterator
            int r3 = r0.nextBoundary(r3)
            r0 = -1
            if (r3 == r0) goto L1f
            java.lang.CharSequence r1 = r2.text
            int r1 = r1.length()
            if (r3 != r1) goto L12
            goto L1f
        L12:
            java.lang.CharSequence r0 = r2.text
            char r0 = r0.charAt(r3)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 != 0) goto L0
            return r3
        L1f:
            return r0
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int previousEndBoundary(int r3) {
            r2 = this;
        L0:
            androidx.compose.ui.text.android.selection.WordIterator r0 = r2.wordIterator
            int r3 = r0.prevBoundary(r3)
            r0 = -1
            if (r3 == r0) goto L1a
            if (r3 == 0) goto L1a
            java.lang.CharSequence r0 = r2.text
            int r1 = r3 + (-1)
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 != 0) goto L0
            return r3
        L1a:
            return r0
    }

    @Override // androidx.compose.ui.text.android.selection.SegmentFinder
    public int previousStartBoundary(int r2) {
            r1 = this;
        L0:
            androidx.compose.ui.text.android.selection.WordIterator r0 = r1.wordIterator
            int r2 = r0.prevBoundary(r2)
            r0 = -1
            if (r2 != r0) goto La
            return r0
        La:
            java.lang.CharSequence r0 = r1.text
            char r0 = r0.charAt(r2)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 != 0) goto L0
            return r2
    }
}
