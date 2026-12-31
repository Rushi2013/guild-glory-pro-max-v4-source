package androidx.compose.foundation.text;
/* compiled from: TextFieldKeyInput.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ!\u0010+\u001a\u00020\u00172\u0017\u0010,\u001a\u0013\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\u0002\b.H\u0002J\u0018\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u000201ø\u0001\u0000¢\u0006\u0004\b2\u00103J\u001c\u00104\u001a\u0004\u0018\u0001052\u0006\u00100\u001a\u000201H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107J\f\u00108\u001a\u00020\u0017*\u000209H\u0002J\u0012\u00108\u001a\u00020\u0017*\b\u0012\u0004\u0012\u0002090:H\u0002R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0018\u001a\u00020\u0019X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001dR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, d2 = {"Landroidx/compose/foundation/text/TextFieldKeyInput;", "", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "selectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "editable", "", "singleLine", "preparedSelectionState", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "undoManager", "Landroidx/compose/foundation/text/UndoManager;", "keyCombiner", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "keyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "onValueChange", "Lkotlin/Function1;", "", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "(Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/ui/text/input/TextFieldValue;ZZLandroidx/compose/foundation/text/selection/TextPreparedSelectionState;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/UndoManager;Landroidx/compose/foundation/text/DeadKeyCombiner;Landroidx/compose/foundation/text/KeyMapping;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getEditable", "()Z", "I", "getOffsetMapping", "()Landroidx/compose/ui/text/input/OffsetMapping;", "getPreparedSelectionState", "()Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "getSelectionManager", "()Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "getSingleLine", "getState", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "getUndoManager", "()Landroidx/compose/foundation/text/UndoManager;", "getValue", "()Landroidx/compose/ui/text/input/TextFieldValue;", "commandExecutionContext", "block", "Landroidx/compose/foundation/text/selection/TextFieldPreparedSelection;", "Lkotlin/ExtensionFunctionType;", "process", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "process-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "typedCommand", "Landroidx/compose/ui/text/input/CommitTextCommand;", "typedCommand-ZmokQxo", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/text/input/CommitTextCommand;", "apply", "Landroidx/compose/ui/text/input/EditCommand;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldKeyInput {
    public static final int $stable = 8;
    private final boolean editable;
    private final int imeAction;
    private final androidx.compose.foundation.text.DeadKeyCombiner keyCombiner;
    private final androidx.compose.foundation.text.KeyMapping keyMapping;
    private final androidx.compose.ui.text.input.OffsetMapping offsetMapping;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> onValueChange;
    private final androidx.compose.foundation.text.selection.TextPreparedSelectionState preparedSelectionState;
    private final androidx.compose.foundation.text.selection.TextFieldSelectionManager selectionManager;
    private final boolean singleLine;
    private final androidx.compose.foundation.text.LegacyTextFieldState state;
    private final androidx.compose.foundation.text.UndoManager undoManager;
    private final androidx.compose.ui.text.input.TextFieldValue value;


    static {
            return
    }

    private TextFieldKeyInput(androidx.compose.foundation.text.LegacyTextFieldState r1, androidx.compose.foundation.text.selection.TextFieldSelectionManager r2, androidx.compose.ui.text.input.TextFieldValue r3, boolean r4, boolean r5, androidx.compose.foundation.text.selection.TextPreparedSelectionState r6, androidx.compose.ui.text.input.OffsetMapping r7, androidx.compose.foundation.text.UndoManager r8, androidx.compose.foundation.text.DeadKeyCombiner r9, androidx.compose.foundation.text.KeyMapping r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r11, int r12) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.selectionManager = r2
            r0.value = r3
            r0.editable = r4
            r0.singleLine = r5
            r0.preparedSelectionState = r6
            r0.offsetMapping = r7
            r0.undoManager = r8
            r0.keyCombiner = r9
            r0.keyMapping = r10
            r0.onValueChange = r11
            r0.imeAction = r12
            return
    }

    public /* synthetic */ TextFieldKeyInput(androidx.compose.foundation.text.LegacyTextFieldState r24, androidx.compose.foundation.text.selection.TextFieldSelectionManager r25, androidx.compose.ui.text.input.TextFieldValue r26, boolean r27, boolean r28, androidx.compose.foundation.text.selection.TextPreparedSelectionState r29, androidx.compose.ui.text.input.OffsetMapping r30, androidx.compose.foundation.text.UndoManager r31, androidx.compose.foundation.text.DeadKeyCombiner r32, androidx.compose.foundation.text.KeyMapping r33, kotlin.jvm.functions.Function1 r34, int r35, int r36, kotlin.jvm.internal.DefaultConstructorMarker r37) {
            r23 = this;
            r0 = r36
            r1 = r0 & 4
            if (r1 == 0) goto L14
            androidx.compose.ui.text.input.TextFieldValue r1 = new androidx.compose.ui.text.input.TextFieldValue
            r7 = 7
            r8 = 0
            r3 = 0
            r4 = 0
            r6 = 0
            r2 = r1
            r2.<init>(r3, r4, r6, r7, r8)
            r12 = r1
            goto L16
        L14:
            r12 = r26
        L16:
            r1 = r0 & 8
            if (r1 == 0) goto L1d
            r1 = 1
            r13 = r1
            goto L1f
        L1d:
            r13 = r27
        L1f:
            r1 = r0 & 16
            if (r1 == 0) goto L26
            r1 = 0
            r14 = r1
            goto L28
        L26:
            r14 = r28
        L28:
            r1 = r0 & 64
            if (r1 == 0) goto L35
            androidx.compose.ui.text.input.OffsetMapping$Companion r1 = androidx.compose.ui.text.input.OffsetMapping.Companion
            androidx.compose.ui.text.input.OffsetMapping r1 = r1.getIdentity()
            r16 = r1
            goto L37
        L35:
            r16 = r30
        L37:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L3f
            r1 = 0
            r17 = r1
            goto L41
        L3f:
            r17 = r31
        L41:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L4c
            androidx.compose.foundation.text.KeyMapping r1 = androidx.compose.foundation.text.KeyMapping_androidKt.getPlatformDefaultKeyMapping()
            r19 = r1
            goto L4e
        L4c:
            r19 = r33
        L4e:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L59
            androidx.compose.foundation.text.TextFieldKeyInput$1 r0 = androidx.compose.foundation.text.TextFieldKeyInput.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r20 = r0
            goto L5b
        L59:
            r20 = r34
        L5b:
            r22 = 0
            r9 = r23
            r10 = r24
            r11 = r25
            r15 = r29
            r18 = r32
            r21 = r35
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
    }

    public /* synthetic */ TextFieldKeyInput(androidx.compose.foundation.text.LegacyTextFieldState r1, androidx.compose.foundation.text.selection.TextFieldSelectionManager r2, androidx.compose.ui.text.input.TextFieldValue r3, boolean r4, boolean r5, androidx.compose.foundation.text.selection.TextPreparedSelectionState r6, androidx.compose.ui.text.input.OffsetMapping r7, androidx.compose.foundation.text.UndoManager r8, androidx.compose.foundation.text.DeadKeyCombiner r9, androidx.compose.foundation.text.KeyMapping r10, kotlin.jvm.functions.Function1 r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public static final /* synthetic */ void access$apply(androidx.compose.foundation.text.TextFieldKeyInput r0, androidx.compose.ui.text.input.EditCommand r1) {
            r0.apply(r1)
            return
    }

    public static final /* synthetic */ void access$apply(androidx.compose.foundation.text.TextFieldKeyInput r0, java.util.List r1) {
            r0.apply(r1)
            return
    }

    public static final /* synthetic */ int access$getImeAction$p(androidx.compose.foundation.text.TextFieldKeyInput r0) {
            int r0 = r0.imeAction
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnValueChange$p(androidx.compose.foundation.text.TextFieldKeyInput r0) {
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r0 = r0.onValueChange
            return r0
    }

    private final void apply(androidx.compose.ui.text.input.EditCommand r1) {
            r0 = this;
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
            r0.apply(r1)
            return
    }

    private final void apply(java.util.List<? extends androidx.compose.ui.text.input.EditCommand> r4) {
            r3 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r3.state
            androidx.compose.ui.text.input.EditProcessor r0 = r0.getProcessor()
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.List r4 = kotlin.collections.CollectionsKt.toMutableList(r4)
            androidx.compose.ui.text.input.FinishComposingTextCommand r1 = new androidx.compose.ui.text.input.FinishComposingTextCommand
            r1.<init>()
            r2 = 0
            r4.add(r2, r1)
            androidx.compose.ui.text.input.TextFieldValue r4 = r0.apply(r4)
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r0 = r3.onValueChange
            r0.invoke(r4)
            return
    }

    private final void commandExecutionContext(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.TextFieldPreparedSelection, kotlin.Unit> r6) {
            r5 = this;
            androidx.compose.foundation.text.selection.TextFieldPreparedSelection r0 = new androidx.compose.foundation.text.selection.TextFieldPreparedSelection
            androidx.compose.ui.text.input.TextFieldValue r1 = r5.value
            androidx.compose.ui.text.input.OffsetMapping r2 = r5.offsetMapping
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r5.state
            androidx.compose.foundation.text.TextLayoutResultProxy r3 = r3.getLayoutResult()
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r4 = r5.preparedSelectionState
            r0.<init>(r1, r2, r3, r4)
            r6.invoke(r0)
            long r1 = r0.m1325getSelectiond9O1mEE()
            androidx.compose.ui.text.input.TextFieldValue r6 = r5.value
            long r3 = r6.m6031getSelectiond9O1mEE()
            boolean r6 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r1, r3)
            if (r6 == 0) goto L34
            androidx.compose.ui.text.AnnotatedString r6 = r0.getAnnotatedString()
            androidx.compose.ui.text.input.TextFieldValue r1 = r5.value
            androidx.compose.ui.text.AnnotatedString r1 = r1.getAnnotatedString()
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r6 != 0) goto L3d
        L34:
            kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r6 = r5.onValueChange
            androidx.compose.ui.text.input.TextFieldValue r0 = r0.getValue()
            r6.invoke(r0)
        L3d:
            return
    }

    /* renamed from: typedCommand-ZmokQxo  reason: not valid java name */
    private final androidx.compose.ui.text.input.CommitTextCommand m1074typedCommandZmokQxo(android.view.KeyEvent r3) {
            r2 = this;
            boolean r0 = androidx.compose.foundation.text.TextFieldKeyInput_androidKt.m1079isTypedEventZmokQxo(r3)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.foundation.text.DeadKeyCombiner r0 = r2.keyCombiner
            java.lang.Integer r3 = r0.m995consumeZmokQxo(r3)
            if (r3 == 0) goto L28
            int r3 = r3.intValue()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r3 = androidx.compose.foundation.text.StringHelpers_jvmKt.appendCodePointX(r0, r3)
            java.lang.String r3 = r3.toString()
            androidx.compose.ui.text.input.CommitTextCommand r0 = new androidx.compose.ui.text.input.CommitTextCommand
            r1 = 1
            r0.<init>(r3, r1)
            return r0
        L28:
            return r1
    }

    public final boolean getEditable() {
            r1 = this;
            boolean r0 = r1.editable
            return r0
    }

    public final androidx.compose.ui.text.input.OffsetMapping getOffsetMapping() {
            r1 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r1.offsetMapping
            return r0
    }

    public final androidx.compose.foundation.text.selection.TextPreparedSelectionState getPreparedSelectionState() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r0 = r1.preparedSelectionState
            return r0
    }

    public final androidx.compose.foundation.text.selection.TextFieldSelectionManager getSelectionManager() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r0 = r1.selectionManager
            return r0
    }

    public final boolean getSingleLine() {
            r1 = this;
            boolean r0 = r1.singleLine
            return r0
    }

    public final androidx.compose.foundation.text.LegacyTextFieldState getState() {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.state
            return r0
    }

    public final androidx.compose.foundation.text.UndoManager getUndoManager() {
            r1 = this;
            androidx.compose.foundation.text.UndoManager r0 = r1.undoManager
            return r0
    }

    public final androidx.compose.ui.text.input.TextFieldValue getValue() {
            r1 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r1.value
            return r0
    }

    /* renamed from: process-ZmokQxo  reason: not valid java name */
    public final boolean m1075processZmokQxo(android.view.KeyEvent r5) {
            r4 = this;
            androidx.compose.ui.text.input.CommitTextCommand r0 = r4.m1074typedCommandZmokQxo(r5)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L19
            boolean r5 = r4.editable
            if (r5 == 0) goto L17
            androidx.compose.ui.text.input.EditCommand r0 = (androidx.compose.ui.text.input.EditCommand) r0
            r4.apply(r0)
            androidx.compose.foundation.text.selection.TextPreparedSelectionState r5 = r4.preparedSelectionState
            r5.resetCachedX()
            goto L18
        L17:
            r1 = r2
        L18:
            return r1
        L19:
            int r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r5)
            androidx.compose.ui.input.key.KeyEventType$Companion r3 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r3 = r3.m4901getKeyDownCS__XNY()
            boolean r0 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r0, r3)
            if (r0 != 0) goto L2a
            return r2
        L2a:
            androidx.compose.foundation.text.KeyMapping r0 = r4.keyMapping
            androidx.compose.foundation.text.KeyCommand r5 = r0.mo997mapZmokQxo(r5)
            if (r5 == 0) goto L58
            boolean r0 = r5.getEditsText()
            if (r0 == 0) goto L3d
            boolean r0 = r4.editable
            if (r0 != 0) goto L3d
            goto L58
        L3d:
            kotlin.jvm.internal.Ref$BooleanRef r0 = new kotlin.jvm.internal.Ref$BooleanRef
            r0.<init>()
            r0.element = r1
            androidx.compose.foundation.text.TextFieldKeyInput$process$2 r1 = new androidx.compose.foundation.text.TextFieldKeyInput$process$2
            r1.<init>(r5, r4, r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r4.commandExecutionContext(r1)
            androidx.compose.foundation.text.UndoManager r5 = r4.undoManager
            if (r5 == 0) goto L55
            r5.forceNextSnapshot()
        L55:
            boolean r5 = r0.element
            return r5
        L58:
            return r2
    }
}
