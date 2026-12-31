package androidx.compose.foundation.text.input.internal;
/* compiled from: EditingBuffer.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\t\b\u0000\u0018\u0000 D2\u00020\u0001:\u0001DB\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0011H\u0002J\u0006\u00103\u001a\u000200J\u0006\u00104\u001a\u000200J\u0016\u00105\u001a\u0002002\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0011J\u0011\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0011H\u0086\u0002J\u0006\u00109\u001a\u00020:J\u001e\u0010;\u001a\u0002002\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020<J\u0016\u0010=\u001a\u0002002\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0011J(\u0010\"\u001a\u0002002\u0006\u0010>\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u0016\u0010A\u001a\u0002002\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0011J\u0006\u0010B\u001a\u00020\u0007J\b\u0010C\u001a\u00020\u0003H\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b%\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00058Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u0010'R$\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u001aR$\u0010,\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006E"}, d2 = {"Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "", "text", "", "selection", "Landroidx/compose/ui/text/TextRange;", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "changeTracker", "Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "getChangeTracker", "()Landroidx/compose/foundation/text/input/internal/ChangeTracker;", "composition", "getComposition-MzsxiRA", "()Landroidx/compose/ui/text/TextRange;", "<set-?>", "", "compositionEnd", "getCompositionEnd", "()I", "compositionStart", "getCompositionStart", "cursor", "getCursor", "setCursor", "(I)V", "gapBuffer", "Landroidx/compose/foundation/text/input/internal/PartialGapBuffer;", "highlight", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/input/TextHighlightType;", "getHighlight", "()Lkotlin/Pair;", "setHighlight", "(Lkotlin/Pair;)V", "length", "getLength", "getSelection-d9O1mEE", "()J", "value", "selectionEnd", "getSelectionEnd", "setSelectionEnd", "selectionStart", "getSelectionStart", "setSelectionStart", "checkRange", "", "start", "end", "clearHighlight", "commitComposition", "delete", "get", "", "index", "hasComposition", "", "replace", "", "setComposition", "type", "setHighlight-K7f2yys", "(III)V", "setSelection", "toAnnotatedString", "toString", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EditingBuffer {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.EditingBuffer.Companion Companion = null;
    public static final int NOWHERE = -1;
    private final androidx.compose.foundation.text.input.internal.ChangeTracker changeTracker;
    private int compositionEnd;
    private int compositionStart;
    private final androidx.compose.foundation.text.input.internal.PartialGapBuffer gapBuffer;
    private kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> highlight;
    private int selectionEnd;
    private int selectionStart;

    /* compiled from: EditingBuffer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/text/input/internal/EditingBuffer$Companion;", "", "()V", "NOWHERE", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
    }

    static {
            androidx.compose.foundation.text.input.internal.EditingBuffer$Companion r0 = new androidx.compose.foundation.text.input.internal.EditingBuffer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.EditingBuffer.Companion = r0
            r0 = 8
            androidx.compose.foundation.text.input.internal.EditingBuffer.$stable = r0
            return
    }

    private EditingBuffer(androidx.compose.ui.text.AnnotatedString r3, long r4) {
            r2 = this;
            r2.<init>()
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = new androidx.compose.foundation.text.input.internal.PartialGapBuffer
            java.lang.String r3 = r3.getText()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r0.<init>(r3)
            r2.gapBuffer = r0
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = new androidx.compose.foundation.text.input.internal.ChangeTracker
            r0 = 0
            r1 = 1
            r3.<init>(r0, r1, r0)
            r2.changeTracker = r3
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
            r2.selectionStart = r3
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            r2.selectionEnd = r3
            r3 = -1
            r2.compositionStart = r3
            r2.compositionEnd = r3
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
            int r4 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            r2.checkRange(r3, r4)
            return
    }

    public /* synthetic */ EditingBuffer(androidx.compose.ui.text.AnnotatedString r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private EditingBuffer(java.lang.String r8, long r9) {
            r7 = this;
            androidx.compose.ui.text.AnnotatedString r6 = new androidx.compose.ui.text.AnnotatedString
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = 0
            r7.<init>(r6, r9, r8)
            return
    }

    public /* synthetic */ EditingBuffer(java.lang.String r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private final void checkRange(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            if (r4 < 0) goto L3a
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r1 = r3.gapBuffer
            int r1 = r1.length()
            if (r4 > r1) goto L3a
            if (r5 < 0) goto L17
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r4 = r3.gapBuffer
            int r4 = r4.length()
            if (r5 > r4) goto L17
            return
        L17:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "end ("
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.StringBuilder r5 = r5.append(r0)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r3.gapBuffer
            int r0 = r0.length()
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L3a:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "start ("
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.StringBuilder r4 = r4.append(r0)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r3.gapBuffer
            int r0 = r0.length()
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    private final void setSelectionEnd(int r3) {
            r2 = this;
            if (r3 < 0) goto L8
            r2.selectionEnd = r3
            r3 = 0
            r2.highlight = r3
            return
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot set selectionEnd to a negative value: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private final void setSelectionStart(int r3) {
            r2 = this;
            if (r3 < 0) goto L8
            r2.selectionStart = r3
            r3 = 0
            r2.highlight = r3
            return
        L8:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot set selectionStart to a negative value: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public final void clearHighlight() {
            r1 = this;
            r0 = 0
            r1.highlight = r0
            return
    }

    public final void commitComposition() {
            r1 = this;
            r0 = -1
            r1.compositionStart = r0
            r1.compositionEnd = r0
            return
    }

    public final void delete(int r13, int r14) {
            r12 = this;
            r12.checkRange(r13, r14)
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r13, r14)
            androidx.compose.foundation.text.input.internal.ChangeTracker r2 = r12.changeTracker
            r3 = 0
            r2.trackChange(r13, r14, r3)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r4 = r12.gapBuffer
            int r5 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            int r6 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            java.lang.String r13 = ""
            r7 = r13
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r10 = 24
            r11 = 0
            r8 = 0
            r9 = 0
            androidx.compose.foundation.text.input.internal.PartialGapBuffer.replace$default(r4, r5, r6, r7, r8, r9, r10, r11)
            int r13 = r12.selectionStart
            int r14 = r12.selectionEnd
            long r13 = androidx.compose.ui.text.TextRangeKt.TextRange(r13, r14)
            long r13 = androidx.compose.foundation.text.input.internal.EditingBufferKt.m1144updateRangeAfterDeletepWDy79M(r13, r0)
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r13)
            r12.setSelectionStart(r2)
            int r13 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r13)
            r12.setSelectionEnd(r13)
            boolean r13 = r12.hasComposition()
            if (r13 == 0) goto L66
            int r13 = r12.compositionStart
            int r14 = r12.compositionEnd
            long r13 = androidx.compose.ui.text.TextRangeKt.TextRange(r13, r14)
            long r13 = androidx.compose.foundation.text.input.internal.EditingBufferKt.m1144updateRangeAfterDeletepWDy79M(r13, r0)
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r13)
            if (r0 == 0) goto L5a
            r12.commitComposition()
            goto L66
        L5a:
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r13)
            r12.compositionStart = r0
            int r13 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r13)
            r12.compositionEnd = r13
        L66:
            r13 = 0
            r12.highlight = r13
            return
    }

    public final char get(int r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r1.gapBuffer
            char r2 = r0.charAt(r2)
            return r2
    }

    public final androidx.compose.foundation.text.input.internal.ChangeTracker getChangeTracker() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r1.changeTracker
            return r0
    }

    /* renamed from: getComposition-MzsxiRA  reason: not valid java name */
    public final androidx.compose.ui.text.TextRange m1141getCompositionMzsxiRA() {
            r2 = this;
            boolean r0 = r2.hasComposition()
            if (r0 == 0) goto L13
            int r0 = r2.compositionStart
            int r1 = r2.compositionEnd
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            androidx.compose.ui.text.TextRange r0 = androidx.compose.ui.text.TextRange.m5772boximpl(r0)
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
    }

    public final int getCompositionEnd() {
            r1 = this;
            int r0 = r1.compositionEnd
            return r0
    }

    public final int getCompositionStart() {
            r1 = this;
            int r0 = r1.compositionStart
            return r0
    }

    public final int getCursor() {
            r2 = this;
            int r0 = r2.selectionStart
            int r1 = r2.selectionEnd
            if (r0 != r1) goto L7
            goto L8
        L7:
            r1 = -1
        L8:
            return r1
    }

    public final kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> getHighlight() {
            r1 = this;
            kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r0 = r1.highlight
            return r0
    }

    public final int getLength() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r1.gapBuffer
            int r0 = r0.length()
            return r0
    }

    /* renamed from: getSelection-d9O1mEE  reason: not valid java name */
    public final long m1142getSelectiond9O1mEE() {
            r2 = this;
            int r0 = r2.selectionStart
            int r1 = r2.selectionEnd
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            return r0
    }

    public final int getSelectionEnd() {
            r1 = this;
            int r0 = r1.selectionEnd
            return r0
    }

    public final int getSelectionStart() {
            r1 = this;
            int r0 = r1.selectionStart
            return r0
    }

    public final boolean hasComposition() {
            r2 = this;
            int r0 = r2.compositionStart
            r1 = -1
            if (r0 == r1) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public final void replace(int r10, int r11, java.lang.CharSequence r12) {
            r9 = this;
            r9.checkRange(r10, r11)
            int r8 = java.lang.Math.min(r10, r11)
            int r2 = java.lang.Math.max(r10, r11)
            r10 = 0
            r11 = r8
        Ld:
            if (r11 >= r2) goto L26
            int r0 = r12.length()
            if (r10 >= r0) goto L26
            char r0 = r12.charAt(r10)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r1 = r9.gapBuffer
            char r1 = r1.charAt(r11)
            if (r0 != r1) goto L26
            int r10 = r10 + 1
            int r11 = r11 + 1
            goto Ld
        L26:
            int r0 = r12.length()
            r1 = r2
        L2b:
            if (r1 <= r8) goto L44
            if (r0 <= r10) goto L44
            int r3 = r0 + (-1)
            char r3 = r12.charAt(r3)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r4 = r9.gapBuffer
            int r5 = r1 + (-1)
            char r4 = r4.charAt(r5)
            if (r3 != r4) goto L44
            int r0 = r0 + (-1)
            int r1 = r1 + (-1)
            goto L2b
        L44:
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r9.changeTracker
            int r0 = r0 - r10
            r3.trackChange(r11, r1, r0)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r9.gapBuffer
            r6 = 24
            r7 = 0
            r4 = 0
            r5 = 0
            r1 = r8
            r3 = r12
            androidx.compose.foundation.text.input.internal.PartialGapBuffer.replace$default(r0, r1, r2, r3, r4, r5, r6, r7)
            int r10 = r12.length()
            int r10 = r10 + r8
            r9.setSelectionStart(r10)
            int r10 = r12.length()
            int r8 = r8 + r10
            r9.setSelectionEnd(r8)
            r10 = -1
            r9.compositionStart = r10
            r9.compositionEnd = r10
            r10 = 0
            r9.highlight = r10
            return
    }

    public final void setComposition(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            if (r4 < 0) goto L5f
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r1 = r3.gapBuffer
            int r1 = r1.length()
            if (r4 > r1) goto L5f
            if (r5 < 0) goto L3c
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r1 = r3.gapBuffer
            int r1 = r1.length()
            if (r5 > r1) goto L3c
            if (r4 >= r5) goto L1d
            r3.compositionStart = r4
            r3.compositionEnd = r5
            return
        L1d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Do not set reversed or empty range: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " > "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L3c:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "end ("
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.StringBuilder r5 = r5.append(r0)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r3.gapBuffer
            int r0 = r0.length()
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L5f:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "start ("
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.StringBuilder r4 = r4.append(r0)
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r3.gapBuffer
            int r0 = r0.length()
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final void setCursor(int r1) {
            r0 = this;
            r0.setSelection(r1, r1)
            return
    }

    public final void setHighlight(kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r1) {
            r0 = this;
            r0.highlight = r1
            return
    }

    /* renamed from: setHighlight-K7f2yys  reason: not valid java name */
    public final void m1143setHighlightK7f2yys(int r3, int r4, int r5) {
            r2 = this;
            if (r4 >= r5) goto L27
            int r0 = r2.getLength()
            r1 = 0
            int r4 = kotlin.ranges.RangesKt.coerceIn(r4, r1, r0)
            int r0 = r2.getLength()
            int r5 = kotlin.ranges.RangesKt.coerceIn(r5, r1, r0)
            kotlin.Pair r0 = new kotlin.Pair
            androidx.compose.foundation.text.input.TextHighlightType r3 = androidx.compose.foundation.text.input.TextHighlightType.m1113boximpl(r3)
            long r4 = androidx.compose.ui.text.TextRangeKt.TextRange(r4, r5)
            androidx.compose.ui.text.TextRange r4 = androidx.compose.ui.text.TextRange.m5772boximpl(r4)
            r0.<init>(r3, r4)
            r2.highlight = r0
            return
        L27:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Do not set reversed or empty range: "
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " > "
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
    }

    public final void setSelection(int r3, int r4) {
            r2 = this;
            int r0 = r2.getLength()
            r1 = 0
            int r3 = kotlin.ranges.RangesKt.coerceIn(r3, r1, r0)
            int r0 = r2.getLength()
            int r4 = kotlin.ranges.RangesKt.coerceIn(r4, r1, r0)
            r2.setSelectionStart(r3)
            r2.setSelectionEnd(r4)
            return
    }

    public final androidx.compose.ui.text.AnnotatedString toAnnotatedString() {
            r7 = this;
            androidx.compose.ui.text.AnnotatedString r6 = new androidx.compose.ui.text.AnnotatedString
            java.lang.String r1 = r7.toString()
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.PartialGapBuffer r0 = r1.gapBuffer
            java.lang.String r0 = r0.toString()
            return r0
    }
}
