package androidx.compose.ui.text.android.selection;
/* compiled from: WordBoundary.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0005"}, d2 = {"getWordEnd", "", "Landroidx/compose/ui/text/android/selection/WordIterator;", "offset", "getWordStart", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WordBoundary_androidKt {
    public static final int getWordEnd(androidx.compose.ui.text.android.selection.WordIterator r1, int r2) {
            int r0 = r1.nextBoundary(r2)
            boolean r0 = r1.isAfterPunctuation(r0)
            if (r0 == 0) goto Lf
            int r1 = r1.getPunctuationEnd(r2)
            goto L13
        Lf:
            int r1 = r1.getNextWordEndOnTwoWordBoundary(r2)
        L13:
            r0 = -1
            if (r1 != r0) goto L17
            goto L18
        L17:
            r2 = r1
        L18:
            return r2
    }

    public static final int getWordStart(androidx.compose.ui.text.android.selection.WordIterator r1, int r2) {
            int r0 = r1.prevBoundary(r2)
            boolean r0 = r1.isOnPunctuation(r0)
            if (r0 == 0) goto Lf
            int r1 = r1.getPunctuationBeginning(r2)
            goto L13
        Lf:
            int r1 = r1.getPrevWordBeginningOnTwoWordsBoundary(r2)
        L13:
            r0 = -1
            if (r1 != r0) goto L17
            goto L18
        L17:
            r2 = r1
        L18:
            return r2
    }
}
