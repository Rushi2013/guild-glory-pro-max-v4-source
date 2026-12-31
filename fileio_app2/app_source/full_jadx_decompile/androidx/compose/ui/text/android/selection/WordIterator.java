package androidx.compose.ui.text.android.selection;
/* compiled from: WordIterator.android.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u000e\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/text/android/selection/WordIterator;", "", "charSequence", "", "start", "", "end", "locale", "Ljava/util/Locale;", "(Ljava/lang/CharSequence;IILjava/util/Locale;)V", "iterator", "Ljava/text/BreakIterator;", "checkOffsetIsValid", "", "offset", "getBeginning", "getPrevWordBeginningOnTwoWordsBoundary", "", "getEnd", "getNextWordEndOnTwoWordBoundary", "getPunctuationBeginning", "getPunctuationEnd", "isAfterLetterOrDigit", "isAfterPunctuation", "isOnLetterOrDigit", "isOnPunctuation", "isPunctuationEndBoundary", "isPunctuationStartBoundary", "nextBoundary", "prevBoundary", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WordIterator {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.android.selection.WordIterator.Companion Companion = null;
    private static final int WINDOW_WIDTH = 50;
    private final java.lang.CharSequence charSequence;
    private final int end;
    private final java.text.BreakIterator iterator;
    private final int start;

    /* compiled from: WordIterator.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/android/selection/WordIterator$Companion;", "", "()V", "WINDOW_WIDTH", "", "isPunctuation", "", "cp", "isPunctuation$ui_text_release", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean isPunctuation$ui_text_release(int r2) {
                r1 = this;
                int r2 = java.lang.Character.getType(r2)
                r0 = 23
                if (r2 == r0) goto L23
                r0 = 20
                if (r2 == r0) goto L23
                r0 = 22
                if (r2 == r0) goto L23
                r0 = 30
                if (r2 == r0) goto L23
                r0 = 29
                if (r2 == r0) goto L23
                r0 = 24
                if (r2 == r0) goto L23
                r0 = 21
                if (r2 != r0) goto L21
                goto L23
            L21:
                r2 = 0
                goto L24
            L23:
                r2 = 1
            L24:
                return r2
        }
    }

    static {
            androidx.compose.ui.text.android.selection.WordIterator$Companion r0 = new androidx.compose.ui.text.android.selection.WordIterator$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.android.selection.WordIterator.Companion = r0
            r0 = 8
            androidx.compose.ui.text.android.selection.WordIterator.$stable = r0
            return
    }

    public WordIterator(java.lang.CharSequence r3, int r4, int r5, java.util.Locale r6) {
            r2 = this;
            r2.<init>()
            r2.charSequence = r3
            if (r4 < 0) goto L47
            int r0 = r3.length()
            if (r4 > r0) goto L47
            if (r5 < 0) goto L3b
            int r0 = r3.length()
            if (r5 > r0) goto L3b
            java.text.BreakIterator r6 = java.text.BreakIterator.getWordInstance(r6)
            r2.iterator = r6
            int r0 = r4 + (-50)
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)
            r2.start = r0
            int r0 = r3.length()
            int r1 = r5 + 50
            int r0 = java.lang.Math.min(r0, r1)
            r2.end = r0
            androidx.compose.ui.text.android.CharSequenceCharacterIterator r0 = new androidx.compose.ui.text.android.CharSequenceCharacterIterator
            r0.<init>(r3, r4, r5)
            java.text.CharacterIterator r0 = (java.text.CharacterIterator) r0
            r6.setText(r0)
            return
        L3b:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "input end index is outside the CharSequence"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L47:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "input start index is outside the CharSequence"
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    private final void checkOffsetIsValid(int r3) {
            r2 = this;
            int r0 = r2.start
            int r1 = r2.end
            if (r3 > r1) goto L9
            if (r0 > r3) goto L9
            return
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid offset: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = ". Valid range is ["
            java.lang.StringBuilder r3 = r3.append(r0)
            int r0 = r2.start
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r0 = " , "
            java.lang.StringBuilder r3 = r3.append(r0)
            int r0 = r2.end
            java.lang.StringBuilder r3 = r3.append(r0)
            r0 = 93
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private final int getBeginning(int r2, boolean r3) {
            r1 = this;
            r1.checkOffsetIsValid(r2)
            boolean r0 = r1.isOnLetterOrDigit(r2)
            if (r0 == 0) goto L21
            java.text.BreakIterator r0 = r1.iterator
            boolean r0 = r0.isBoundary(r2)
            if (r0 == 0) goto L1a
            boolean r0 = r1.isAfterLetterOrDigit(r2)
            if (r0 == 0) goto L20
            if (r3 != 0) goto L1a
            goto L20
        L1a:
            java.text.BreakIterator r3 = r1.iterator
            int r2 = r3.preceding(r2)
        L20:
            return r2
        L21:
            boolean r3 = r1.isAfterLetterOrDigit(r2)
            if (r3 == 0) goto L2e
            java.text.BreakIterator r3 = r1.iterator
            int r2 = r3.preceding(r2)
            return r2
        L2e:
            r2 = -1
            return r2
    }

    private final int getEnd(int r2, boolean r3) {
            r1 = this;
            r1.checkOffsetIsValid(r2)
            boolean r0 = r1.isAfterLetterOrDigit(r2)
            if (r0 == 0) goto L21
            java.text.BreakIterator r0 = r1.iterator
            boolean r0 = r0.isBoundary(r2)
            if (r0 == 0) goto L1a
            boolean r0 = r1.isOnLetterOrDigit(r2)
            if (r0 == 0) goto L20
            if (r3 != 0) goto L1a
            goto L20
        L1a:
            java.text.BreakIterator r3 = r1.iterator
            int r2 = r3.following(r2)
        L20:
            return r2
        L21:
            boolean r3 = r1.isOnLetterOrDigit(r2)
            if (r3 == 0) goto L2e
            java.text.BreakIterator r3 = r1.iterator
            int r2 = r3.following(r2)
            return r2
        L2e:
            r2 = -1
            return r2
    }

    private final boolean isAfterLetterOrDigit(int r4) {
            r3 = this;
            int r0 = r3.start
            r1 = 1
            int r0 = r0 + r1
            int r2 = r3.end
            if (r4 > r2) goto L17
            if (r0 > r4) goto L17
            java.lang.CharSequence r0 = r3.charSequence
            int r4 = java.lang.Character.codePointBefore(r0, r4)
            boolean r4 = java.lang.Character.isLetterOrDigit(r4)
            if (r4 == 0) goto L17
            return r1
        L17:
            r4 = 0
            return r4
    }

    private final boolean isOnLetterOrDigit(int r3) {
            r2 = this;
            int r0 = r2.start
            int r1 = r2.end
            if (r3 >= r1) goto L16
            if (r0 > r3) goto L16
            java.lang.CharSequence r0 = r2.charSequence
            int r3 = java.lang.Character.codePointAt(r0, r3)
            boolean r3 = java.lang.Character.isLetterOrDigit(r3)
            if (r3 == 0) goto L16
            r3 = 1
            return r3
        L16:
            r3 = 0
            return r3
    }

    private final boolean isPunctuationEndBoundary(int r2) {
            r1 = this;
            boolean r0 = r1.isOnPunctuation(r2)
            if (r0 != 0) goto Le
            boolean r2 = r1.isAfterPunctuation(r2)
            if (r2 == 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    private final boolean isPunctuationStartBoundary(int r2) {
            r1 = this;
            boolean r0 = r1.isOnPunctuation(r2)
            if (r0 == 0) goto Le
            boolean r2 = r1.isAfterPunctuation(r2)
            if (r2 != 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            return r2
    }

    public final int getNextWordEndOnTwoWordBoundary(int r2) {
            r1 = this;
            r0 = 1
            int r2 = r1.getEnd(r2, r0)
            return r2
    }

    public final int getPrevWordBeginningOnTwoWordsBoundary(int r2) {
            r1 = this;
            r0 = 1
            int r2 = r1.getBeginning(r2, r0)
            return r2
    }

    public final int getPunctuationBeginning(int r2) {
            r1 = this;
            r1.checkOffsetIsValid(r2)
        L3:
            r0 = -1
            if (r2 == r0) goto L11
            boolean r0 = r1.isPunctuationStartBoundary(r2)
            if (r0 != 0) goto L11
            int r2 = r1.prevBoundary(r2)
            goto L3
        L11:
            return r2
    }

    public final int getPunctuationEnd(int r2) {
            r1 = this;
            r1.checkOffsetIsValid(r2)
        L3:
            r0 = -1
            if (r2 == r0) goto L11
            boolean r0 = r1.isPunctuationEndBoundary(r2)
            if (r0 != 0) goto L11
            int r2 = r1.nextBoundary(r2)
            goto L3
        L11:
            return r2
    }

    public final boolean isAfterPunctuation(int r3) {
            r2 = this;
            int r0 = r2.start
            int r0 = r0 + 1
            int r1 = r2.end
            if (r3 > r1) goto L17
            if (r0 > r3) goto L17
            java.lang.CharSequence r0 = r2.charSequence
            int r3 = java.lang.Character.codePointBefore(r0, r3)
            androidx.compose.ui.text.android.selection.WordIterator$Companion r0 = androidx.compose.ui.text.android.selection.WordIterator.Companion
            boolean r3 = r0.isPunctuation$ui_text_release(r3)
            return r3
        L17:
            r3 = 0
            return r3
    }

    public final boolean isOnPunctuation(int r3) {
            r2 = this;
            int r0 = r2.start
            int r1 = r2.end
            if (r3 >= r1) goto L15
            if (r0 > r3) goto L15
            java.lang.CharSequence r0 = r2.charSequence
            int r3 = java.lang.Character.codePointAt(r0, r3)
            androidx.compose.ui.text.android.selection.WordIterator$Companion r0 = androidx.compose.ui.text.android.selection.WordIterator.Companion
            boolean r3 = r0.isPunctuation$ui_text_release(r3)
            return r3
        L15:
            r3 = 0
            return r3
    }

    public final int nextBoundary(int r2) {
            r1 = this;
            r1.checkOffsetIsValid(r2)
            java.text.BreakIterator r0 = r1.iterator
            int r2 = r0.following(r2)
            return r2
    }

    public final int prevBoundary(int r2) {
            r1 = this;
            r1.checkOffsetIsValid(r2)
            java.text.BreakIterator r0 = r1.iterator
            int r2 = r0.preceding(r2)
            return r2
    }
}
