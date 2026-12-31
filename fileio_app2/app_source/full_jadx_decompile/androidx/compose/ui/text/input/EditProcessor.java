package androidx.compose.ui.text.input;
/* compiled from: EditProcessor.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ \u0010\u0010\u001a\u00020\u00112\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u0018\u001a\u00020\bJ\f\u0010\u0019\u001a\u00020\u0011*\u00020\u000fH\u0002R\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/input/EditProcessor;", "", "()V", "<set-?>", "Landroidx/compose/ui/text/input/EditingBuffer;", "mBuffer", "getMBuffer$ui_text_release", "()Landroidx/compose/ui/text/input/EditingBuffer;", "Landroidx/compose/ui/text/input/TextFieldValue;", "mBufferState", "getMBufferState$ui_text_release", "()Landroidx/compose/ui/text/input/TextFieldValue;", "apply", "editCommands", "", "Landroidx/compose/ui/text/input/EditCommand;", "generateBatchErrorMessage", "", "failedCommand", "reset", "", "value", "textInputSession", "Landroidx/compose/ui/text/input/TextInputSession;", "toTextFieldValue", "toStringForLog", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EditProcessor {
    public static final int $stable = 8;
    private androidx.compose.ui.text.input.EditingBuffer mBuffer;
    private androidx.compose.ui.text.input.TextFieldValue mBufferState;

    static {
            return
    }

    public EditProcessor() {
            r7 = this;
            r7.<init>()
            androidx.compose.ui.text.input.TextFieldValue r6 = new androidx.compose.ui.text.input.TextFieldValue
            androidx.compose.ui.text.AnnotatedString r1 = androidx.compose.ui.text.AnnotatedStringKt.emptyAnnotatedString()
            androidx.compose.ui.text.TextRange$Companion r0 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r0.m5789getZerod9O1mEE()
            r4 = 0
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r4, r5)
            r7.mBufferState = r6
            androidx.compose.ui.text.input.EditingBuffer r0 = new androidx.compose.ui.text.input.EditingBuffer
            androidx.compose.ui.text.input.TextFieldValue r1 = r7.mBufferState
            androidx.compose.ui.text.AnnotatedString r1 = r1.getAnnotatedString()
            androidx.compose.ui.text.input.TextFieldValue r2 = r7.mBufferState
            long r2 = r2.m6031getSelectiond9O1mEE()
            r0.<init>(r1, r2, r4)
            r7.mBuffer = r0
            return
    }

    public static final /* synthetic */ java.lang.String access$toStringForLog(androidx.compose.ui.text.input.EditProcessor r0, androidx.compose.ui.text.input.EditCommand r1) {
            java.lang.String r0 = r0.toStringForLog(r1)
            return r0
    }

    private final java.lang.String generateBatchErrorMessage(java.util.List<? extends androidx.compose.ui.text.input.EditCommand> r14, androidx.compose.ui.text.input.EditCommand r15) {
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Error while applying EditCommand batch to buffer (length="
            r1.<init>(r2)
            androidx.compose.ui.text.input.EditingBuffer r2 = r13.mBuffer
            int r2 = r2.getLength$ui_text_release()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", composition="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.input.EditingBuffer r2 = r13.mBuffer
            androidx.compose.ui.text.TextRange r2 = r2.m5943getCompositionMzsxiRA$ui_text_release()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", selection="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.input.EditingBuffer r2 = r13.mBuffer
            long r2 = r2.m5944getSelectiond9O1mEE$ui_text_release()
            java.lang.String r2 = androidx.compose.ui.text.TextRange.m5787toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "):"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = "append(value)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r2 = 10
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "append('\\n')"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r3 = r14
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r4 = r0
            java.lang.Appendable r4 = (java.lang.Appendable) r4
            java.lang.String r14 = "\n"
            r5 = r14
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            androidx.compose.ui.text.input.EditProcessor$generateBatchErrorMessage$1$1 r14 = new androidx.compose.ui.text.input.EditProcessor$generateBatchErrorMessage$1$1
            r14.<init>(r15, r13)
            r10 = r14
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r11 = 60
            r12 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            kotlin.collections.CollectionsKt.joinTo$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.String r14 = r0.toString()
            java.lang.String r15 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r15)
            return r14
    }

    private final java.lang.String toStringForLog(androidx.compose.ui.text.input.EditCommand r5) {
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.CommitTextCommand
            r1 = 41
            java.lang.String r2 = ", newCursorPosition="
            if (r0 == 0) goto L33
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "CommitTextCommand(text.length="
            r0.<init>(r3)
            androidx.compose.ui.text.input.CommitTextCommand r5 = (androidx.compose.ui.text.input.CommitTextCommand) r5
            java.lang.String r3 = r5.getText()
            int r3 = r3.length()
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            int r5 = r5.getNewCursorPosition()
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            goto Lca
        L33:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.SetComposingTextCommand
            if (r0 == 0) goto L62
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "SetComposingTextCommand(text.length="
            r0.<init>(r3)
            androidx.compose.ui.text.input.SetComposingTextCommand r5 = (androidx.compose.ui.text.input.SetComposingTextCommand) r5
            java.lang.String r3 = r5.getText()
            int r3 = r3.length()
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r2)
            int r5 = r5.getNewCursorPosition()
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            goto Lca
        L62:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.SetComposingRegionCommand
            if (r0 == 0) goto L6b
            java.lang.String r5 = r5.toString()
            goto Lca
        L6b:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.DeleteSurroundingTextCommand
            if (r0 == 0) goto L74
            java.lang.String r5 = r5.toString()
            goto Lca
        L74:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.DeleteSurroundingTextInCodePointsCommand
            if (r0 == 0) goto L7d
            java.lang.String r5 = r5.toString()
            goto Lca
        L7d:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.SetSelectionCommand
            if (r0 == 0) goto L86
            java.lang.String r5 = r5.toString()
            goto Lca
        L86:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.FinishComposingTextCommand
            if (r0 == 0) goto L8f
            java.lang.String r5 = r5.toString()
            goto Lca
        L8f:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.BackspaceCommand
            if (r0 == 0) goto L98
            java.lang.String r5 = r5.toString()
            goto Lca
        L98:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.MoveCursorCommand
            if (r0 == 0) goto La1
            java.lang.String r5 = r5.toString()
            goto Lca
        La1:
            boolean r0 = r5 instanceof androidx.compose.ui.text.input.DeleteAllCommand
            if (r0 == 0) goto Laa
            java.lang.String r5 = r5.toString()
            goto Lca
        Laa:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown EditCommand: "
            r0.<init>(r1)
            java.lang.Class r5 = r5.getClass()
            kotlin.reflect.KClass r5 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r5)
            java.lang.String r5 = r5.getSimpleName()
            if (r5 != 0) goto Lc2
            java.lang.String r5 = "{anonymous EditCommand}"
        Lc2:
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r5 = r5.toString()
        Lca:
            return r5
    }

    public final androidx.compose.ui.text.input.TextFieldValue apply(java.util.List<? extends androidx.compose.ui.text.input.EditCommand> r8) {
            r7 = this;
            r0 = 0
            int r1 = r8.size()     // Catch: java.lang.Exception -> L61
            r2 = 0
            r3 = r0
        L7:
            if (r2 >= r1) goto L1d
            java.lang.Object r4 = r8.get(r2)     // Catch: java.lang.Exception -> L1b
            androidx.compose.ui.text.input.EditCommand r4 = (androidx.compose.ui.text.input.EditCommand) r4     // Catch: java.lang.Exception -> L1b
            androidx.compose.ui.text.input.EditingBuffer r3 = r7.mBuffer     // Catch: java.lang.Exception -> L18
            r4.applyTo(r3)     // Catch: java.lang.Exception -> L18
            int r2 = r2 + 1
            r3 = r4
            goto L7
        L18:
            r0 = move-exception
            r3 = r4
            goto L64
        L1b:
            r0 = move-exception
            goto L64
        L1d:
            androidx.compose.ui.text.input.EditingBuffer r8 = r7.mBuffer
            androidx.compose.ui.text.AnnotatedString r2 = r8.toAnnotatedString$ui_text_release()
            androidx.compose.ui.text.input.EditingBuffer r8 = r7.mBuffer
            long r3 = r8.m5944getSelectiond9O1mEE$ui_text_release()
            androidx.compose.ui.text.TextRange r8 = androidx.compose.ui.text.TextRange.m5772boximpl(r3)
            r8.m5788unboximpl()
            androidx.compose.ui.text.input.TextFieldValue r1 = r7.mBufferState
            long r5 = r1.m6031getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r5)
            if (r1 != 0) goto L3d
            r0 = r8
        L3d:
            if (r0 == 0) goto L44
            long r0 = r0.m5788unboximpl()
            goto L50
        L44:
            int r8 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r3)
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            long r0 = androidx.compose.ui.text.TextRangeKt.TextRange(r8, r0)
        L50:
            r3 = r0
            androidx.compose.ui.text.input.EditingBuffer r8 = r7.mBuffer
            androidx.compose.ui.text.TextRange r5 = r8.m5943getCompositionMzsxiRA$ui_text_release()
            androidx.compose.ui.text.input.TextFieldValue r8 = new androidx.compose.ui.text.input.TextFieldValue
            r6 = 0
            r1 = r8
            r1.<init>(r2, r3, r5, r6)
            r7.mBufferState = r8
            return r8
        L61:
            r1 = move-exception
            r3 = r0
            r0 = r1
        L64:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r2 = r3
            androidx.compose.ui.text.input.EditCommand r2 = (androidx.compose.ui.text.input.EditCommand) r2
            java.lang.String r8 = r7.generateBatchErrorMessage(r8, r3)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            r1.<init>(r8, r0)
            throw r1
    }

    public final androidx.compose.ui.text.input.EditingBuffer getMBuffer$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.input.EditingBuffer r0 = r1.mBuffer
            return r0
    }

    public final androidx.compose.ui.text.input.TextFieldValue getMBufferState$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r1.mBufferState
            return r0
    }

    public final void reset(androidx.compose.ui.text.input.TextFieldValue r10, androidx.compose.ui.text.input.TextInputSession r11) {
            r9 = this;
            androidx.compose.ui.text.TextRange r0 = r10.m6030getCompositionMzsxiRA()
            androidx.compose.ui.text.input.EditingBuffer r1 = r9.mBuffer
            androidx.compose.ui.text.TextRange r1 = r1.m5943getCompositionMzsxiRA$ui_text_release()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            androidx.compose.ui.text.input.TextFieldValue r1 = r9.mBufferState
            androidx.compose.ui.text.AnnotatedString r1 = r1.getAnnotatedString()
            androidx.compose.ui.text.AnnotatedString r2 = r10.getAnnotatedString()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L31
            androidx.compose.ui.text.input.EditingBuffer r1 = new androidx.compose.ui.text.input.EditingBuffer
            androidx.compose.ui.text.AnnotatedString r4 = r10.getAnnotatedString()
            long r5 = r10.m6031getSelectiond9O1mEE()
            r7 = 0
            r1.<init>(r4, r5, r7)
            r9.mBuffer = r1
            goto L5b
        L31:
            androidx.compose.ui.text.input.TextFieldValue r1 = r9.mBufferState
            long r4 = r1.m6031getSelectiond9O1mEE()
            long r6 = r10.m6031getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r4, r6)
            if (r1 != 0) goto L5a
            androidx.compose.ui.text.input.EditingBuffer r1 = r9.mBuffer
            long r4 = r10.m6031getSelectiond9O1mEE()
            int r4 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r4)
            long r5 = r10.m6031getSelectiond9O1mEE()
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r5)
            r1.setSelection$ui_text_release(r4, r5)
            r8 = r3
            r3 = r2
            r2 = r8
            goto L5b
        L5a:
            r2 = r3
        L5b:
            androidx.compose.ui.text.TextRange r1 = r10.m6030getCompositionMzsxiRA()
            if (r1 != 0) goto L67
            androidx.compose.ui.text.input.EditingBuffer r1 = r9.mBuffer
            r1.commitComposition$ui_text_release()
            goto L92
        L67:
            androidx.compose.ui.text.TextRange r1 = r10.m6030getCompositionMzsxiRA()
            long r4 = r1.m5788unboximpl()
            boolean r1 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r4)
            if (r1 != 0) goto L92
            androidx.compose.ui.text.input.EditingBuffer r1 = r9.mBuffer
            androidx.compose.ui.text.TextRange r4 = r10.m6030getCompositionMzsxiRA()
            long r4 = r4.m5788unboximpl()
            int r4 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r4)
            androidx.compose.ui.text.TextRange r5 = r10.m6030getCompositionMzsxiRA()
            long r5 = r5.m5788unboximpl()
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r5)
            r1.setComposition$ui_text_release(r4, r5)
        L92:
            if (r2 != 0) goto L98
            if (r3 != 0) goto La8
            if (r0 != 0) goto La8
        L98:
            androidx.compose.ui.text.input.EditingBuffer r0 = r9.mBuffer
            r0.commitComposition$ui_text_release()
            r6 = 3
            r7 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r1 = r10
            androidx.compose.ui.text.input.TextFieldValue r10 = androidx.compose.ui.text.input.TextFieldValue.m6026copy3r_uNRQ$default(r1, r2, r3, r5, r6, r7)
        La8:
            androidx.compose.ui.text.input.TextFieldValue r0 = r9.mBufferState
            r9.mBufferState = r10
            if (r11 == 0) goto Lb1
            r11.updateState(r0, r10)
        Lb1:
            return
    }

    public final androidx.compose.ui.text.input.TextFieldValue toTextFieldValue() {
            r1 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r1.mBufferState
            return r0
    }
}
