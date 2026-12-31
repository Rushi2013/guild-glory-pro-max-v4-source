package androidx.compose.ui.text.input;
/* compiled from: EditingBuffer.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\bJ\r\u0010$\u001a\u00020%H\u0000¢\u0006\u0002\b&J\r\u0010'\u001a\u00020%H\u0000¢\u0006\u0002\b(J\u001d\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0000¢\u0006\u0002\b,J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\rH\u0080\u0002¢\u0006\u0002\b0J\r\u00101\u001a\u000202H\u0000¢\u0006\u0002\b3J%\u00104\u001a\u00020%2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0007H\u0000¢\u0006\u0002\b5J%\u00104\u001a\u00020%2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¢\u0006\u0002\b5J\u001d\u00106\u001a\u00020%2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0000¢\u0006\u0002\b7J\u001d\u00108\u001a\u00020%2\u0006\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\rH\u0000¢\u0006\u0002\b9J\r\u0010:\u001a\u00020\u0007H\u0000¢\u0006\u0002\b;J\b\u0010<\u001a\u00020\u0003H\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R$\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00058@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r@BX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0016R$\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r@BX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006>"}, d2 = {"Landroidx/compose/ui/text/input/EditingBuffer;", "", "text", "", "selection", "Landroidx/compose/ui/text/TextRange;", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "composition", "getComposition-MzsxiRA$ui_text_release", "()Landroidx/compose/ui/text/TextRange;", "<set-?>", "", "compositionEnd", "getCompositionEnd$ui_text_release", "()I", "compositionStart", "getCompositionStart$ui_text_release", "cursor", "getCursor$ui_text_release", "setCursor$ui_text_release", "(I)V", "gapBuffer", "Landroidx/compose/ui/text/input/PartialGapBuffer;", "length", "getLength$ui_text_release", "getSelection-d9O1mEE$ui_text_release", "()J", "value", "selectionEnd", "getSelectionEnd$ui_text_release", "setSelectionEnd", "selectionStart", "getSelectionStart$ui_text_release", "setSelectionStart", "cancelComposition", "", "cancelComposition$ui_text_release", "commitComposition", "commitComposition$ui_text_release", "delete", "start", "end", "delete$ui_text_release", "get", "", "index", "get$ui_text_release", "hasComposition", "", "hasComposition$ui_text_release", "replace", "replace$ui_text_release", "setComposition", "setComposition$ui_text_release", "setSelection", "setSelection$ui_text_release", "toAnnotatedString", "toAnnotatedString$ui_text_release", "toString", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EditingBuffer {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.input.EditingBuffer.Companion Companion = null;
    public static final int NOWHERE = -1;
    private int compositionEnd;
    private int compositionStart;
    private final androidx.compose.ui.text.input.PartialGapBuffer gapBuffer;
    private int selectionEnd;
    private int selectionStart;

    /* compiled from: EditingBuffer.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/text/input/EditingBuffer$Companion;", "", "()V", "NOWHERE", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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
            androidx.compose.ui.text.input.EditingBuffer$Companion r0 = new androidx.compose.ui.text.input.EditingBuffer$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.input.EditingBuffer.Companion = r0
            r0 = 8
            androidx.compose.ui.text.input.EditingBuffer.$stable = r0
            return
    }

    private EditingBuffer(androidx.compose.ui.text.AnnotatedString r4, long r5) {
            r3 = this;
            r3.<init>()
            androidx.compose.ui.text.input.PartialGapBuffer r0 = new androidx.compose.ui.text.input.PartialGapBuffer
            java.lang.String r1 = r4.getText()
            r0.<init>(r1)
            r3.gapBuffer = r0
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            r3.selectionStart = r0
            int r0 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r5)
            r3.selectionEnd = r0
            r0 = -1
            r3.compositionStart = r0
            r3.compositionEnd = r0
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r5)
            java.lang.String r6 = ") offset is outside of text region "
            if (r0 < 0) goto L7c
            int r1 = r4.length()
            if (r0 > r1) goto L7c
            if (r5 < 0) goto L5b
            int r1 = r4.length()
            if (r5 > r1) goto L5b
            if (r0 > r5) goto L3c
            return
        L3c:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Do not set reversed range: "
            r6.<init>(r1)
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r0 = " > "
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L5b:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "end ("
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.StringBuilder r5 = r5.append(r6)
            int r4 = r4.length()
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L7c:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "start ("
            r1.<init>(r2)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r6 = r0.append(r6)
            int r4 = r4.length()
            java.lang.StringBuilder r4 = r6.append(r4)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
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

    private final void setSelectionEnd(int r3) {
            r2 = this;
            if (r3 < 0) goto L5
            r2.selectionEnd = r3
            return
        L5:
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
            if (r3 < 0) goto L5
            r2.selectionStart = r3
            return
        L5:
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

    public final void cancelComposition$ui_text_release() {
            r3 = this;
            int r0 = r3.compositionStart
            int r1 = r3.compositionEnd
            java.lang.String r2 = ""
            r3.replace$ui_text_release(r0, r1, r2)
            r0 = -1
            r3.compositionStart = r0
            r3.compositionEnd = r0
            return
    }

    public final void commitComposition$ui_text_release() {
            r1 = this;
            r0 = -1
            r1.compositionStart = r0
            r1.compositionEnd = r0
            return
    }

    public final void delete$ui_text_release(int r5, int r6) {
            r4 = this;
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r5, r6)
            androidx.compose.ui.text.input.PartialGapBuffer r2 = r4.gapBuffer
            java.lang.String r3 = ""
            r2.replace(r5, r6, r3)
            int r5 = r4.selectionStart
            int r6 = r4.selectionEnd
            long r5 = androidx.compose.ui.text.TextRangeKt.TextRange(r5, r6)
            long r5 = androidx.compose.ui.text.input.EditingBufferKt.m5945updateRangeAfterDeletepWDy79M(r5, r0)
            int r2 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            r4.setSelectionStart(r2)
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r5)
            r4.setSelectionEnd(r5)
            boolean r5 = r4.hasComposition$ui_text_release()
            if (r5 == 0) goto L4d
            int r5 = r4.compositionStart
            int r6 = r4.compositionEnd
            long r5 = androidx.compose.ui.text.TextRangeKt.TextRange(r5, r6)
            long r5 = androidx.compose.ui.text.input.EditingBufferKt.m5945updateRangeAfterDeletepWDy79M(r5, r0)
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r5)
            if (r0 == 0) goto L41
            r4.commitComposition$ui_text_release()
            goto L4d
        L41:
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r5)
            r4.compositionStart = r0
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r5)
            r4.compositionEnd = r5
        L4d:
            return
    }

    public final char get$ui_text_release(int r2) {
            r1 = this;
            androidx.compose.ui.text.input.PartialGapBuffer r0 = r1.gapBuffer
            char r2 = r0.get(r2)
            return r2
    }

    /* renamed from: getComposition-MzsxiRA$ui_text_release  reason: not valid java name */
    public final androidx.compose.ui.text.TextRange m5943getCompositionMzsxiRA$ui_text_release() {
            r2 = this;
            boolean r0 = r2.hasComposition$ui_text_release()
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

    public final int getCompositionEnd$ui_text_release() {
            r1 = this;
            int r0 = r1.compositionEnd
            return r0
    }

    public final int getCompositionStart$ui_text_release() {
            r1 = this;
            int r0 = r1.compositionStart
            return r0
    }

    public final int getCursor$ui_text_release() {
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

    public final int getLength$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.input.PartialGapBuffer r0 = r1.gapBuffer
            int r0 = r0.getLength()
            return r0
    }

    /* renamed from: getSelection-d9O1mEE$ui_text_release  reason: not valid java name */
    public final long m5944getSelectiond9O1mEE$ui_text_release() {
            r2 = this;
            int r0 = r2.selectionStart
            int r1 = r2.selectionEnd
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r0, r1)
            return r0
    }

    public final int getSelectionEnd$ui_text_release() {
            r1 = this;
            int r0 = r1.selectionEnd
            return r0
    }

    public final int getSelectionStart$ui_text_release() {
            r1 = this;
            int r0 = r1.selectionStart
            return r0
    }

    public final boolean hasComposition$ui_text_release() {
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

    public final void replace$ui_text_release(int r1, int r2, androidx.compose.ui.text.AnnotatedString r3) {
            r0 = this;
            java.lang.String r3 = r3.getText()
            r0.replace$ui_text_release(r1, r2, r3)
            return
    }

    public final void replace$ui_text_release(int r3, int r4, java.lang.String r5) {
            r2 = this;
            java.lang.String r0 = ") offset is outside of text region "
            if (r3 < 0) goto L75
            androidx.compose.ui.text.input.PartialGapBuffer r1 = r2.gapBuffer
            int r1 = r1.getLength()
            if (r3 > r1) goto L75
            if (r4 < 0) goto L52
            androidx.compose.ui.text.input.PartialGapBuffer r1 = r2.gapBuffer
            int r1 = r1.getLength()
            if (r4 > r1) goto L52
            if (r3 > r4) goto L33
            androidx.compose.ui.text.input.PartialGapBuffer r0 = r2.gapBuffer
            r0.replace(r3, r4, r5)
            int r4 = r5.length()
            int r4 = r4 + r3
            r2.setSelectionStart(r4)
            int r4 = r5.length()
            int r3 = r3 + r4
            r2.setSelectionEnd(r3)
            r3 = -1
            r2.compositionStart = r3
            r2.compositionEnd = r3
            return
        L33:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Do not set reversed range: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " > "
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r5.<init>(r3)
            throw r5
        L52:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "end ("
            r5.<init>(r1)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.StringBuilder r4 = r4.append(r0)
            androidx.compose.ui.text.input.PartialGapBuffer r5 = r2.gapBuffer
            int r5 = r5.getLength()
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            throw r3
        L75:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "start ("
            r5.<init>(r1)
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.StringBuilder r3 = r3.append(r0)
            androidx.compose.ui.text.input.PartialGapBuffer r5 = r2.gapBuffer
            int r5 = r5.getLength()
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final void setComposition$ui_text_release(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            if (r4 < 0) goto L5f
            androidx.compose.ui.text.input.PartialGapBuffer r1 = r3.gapBuffer
            int r1 = r1.getLength()
            if (r4 > r1) goto L5f
            if (r5 < 0) goto L3c
            androidx.compose.ui.text.input.PartialGapBuffer r1 = r3.gapBuffer
            int r1 = r1.getLength()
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
            androidx.compose.ui.text.input.PartialGapBuffer r0 = r3.gapBuffer
            int r0 = r0.getLength()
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
            androidx.compose.ui.text.input.PartialGapBuffer r0 = r3.gapBuffer
            int r0 = r0.getLength()
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final void setCursor$ui_text_release(int r1) {
            r0 = this;
            r0.setSelection$ui_text_release(r1, r1)
            return
    }

    public final void setSelection$ui_text_release(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            if (r4 < 0) goto L61
            androidx.compose.ui.text.input.PartialGapBuffer r1 = r3.gapBuffer
            int r1 = r1.getLength()
            if (r4 > r1) goto L61
            if (r5 < 0) goto L3e
            androidx.compose.ui.text.input.PartialGapBuffer r1 = r3.gapBuffer
            int r1 = r1.getLength()
            if (r5 > r1) goto L3e
            if (r4 > r5) goto L1f
            r3.setSelectionStart(r4)
            r3.setSelectionEnd(r5)
            return
        L1f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Do not set reversed range: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " > "
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L3e:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "end ("
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.StringBuilder r5 = r5.append(r0)
            androidx.compose.ui.text.input.PartialGapBuffer r0 = r3.gapBuffer
            int r0 = r0.getLength()
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L61:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "start ("
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.StringBuilder r4 = r4.append(r0)
            androidx.compose.ui.text.input.PartialGapBuffer r0 = r3.gapBuffer
            int r0 = r0.getLength()
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final androidx.compose.ui.text.AnnotatedString toAnnotatedString$ui_text_release() {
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
            androidx.compose.ui.text.input.PartialGapBuffer r0 = r1.gapBuffer
            java.lang.String r0 = r0.toString()
            return r0
    }
}
