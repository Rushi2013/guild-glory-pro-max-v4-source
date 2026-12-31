package androidx.compose.foundation.text.input;
/* compiled from: TextFieldState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\u0002]^B\u001b\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0015\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u001fH\u0000¢\u0006\u0002\b9J\u0010\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<H\u0001J&\u0010=\u001a\u0002072\b\u0010>\u001a\u0004\u0018\u00010?2\b\b\u0002\u0010@\u001a\u00020\u000e2\b\b\u0002\u0010A\u001a\u00020BH\u0002J\"\u0010C\u001a\u0002072\u0017\u0010D\u001a\u0013\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u0002070E¢\u0006\u0002\bFH\u0086\bJE\u0010G\u001a\u0002072\b\u0010>\u001a\u0004\u0018\u00010?2\b\b\u0002\u0010@\u001a\u00020\u000e2\b\b\u0002\u0010A\u001a\u00020B2\u0017\u0010D\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u0002070E¢\u0006\u0002\bFH\u0080\b¢\u0006\u0002\bHJ'\u0010I\u001a\u0002072\u0017\u0010D\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u0002070E¢\u0006\u0002\bFH\u0080\b¢\u0006\u0002\bJJ\b\u0010K\u001a\u000207H\u0001J(\u0010L\u001a\u0002072\u0006\u0010M\u001a\u00020/2\u0006\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020P2\u0006\u0010A\u001a\u00020BH\u0002J\u0015\u0010Q\u001a\u0002072\u0006\u00108\u001a\u00020\u001fH\u0000¢\u0006\u0002\bRJ\b\u0010S\u001a\u00020<H\u0001J2\u0010T\u001a\u0002072\u0006\u0010U\u001a\u00020<2\b\u0010V\u001a\u0004\u0018\u00010\u00052\u0006\u0010W\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\u000eH\u0001ø\u0001\u0000¢\u0006\u0002\bYJ\b\u0010Z\u001a\u00020\u0003H\u0016J \u0010[\u001a\u0002072\u0006\u0010\\\u001a\u00020/2\u0006\u0010;\u001a\u00020/2\u0006\u0010@\u001a\u00020\u000eH\u0002R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0015\u001a\u00020\u00168\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\u00020\u00058Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u001c\u0010*\u001a\u00020+8GX\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010.R+\u00100\u001a\u00020/2\u0006\u0010\r\u001a\u00020/8@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010\u0014\u001a\u0004\b1\u00102\"\u0004\b3\u00104\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006_"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldState;", "", "initialText", "", "initialSelection", "Landroidx/compose/ui/text/TextRange;", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "initialTextUndoManager", "Landroidx/compose/foundation/text/input/TextUndoManager;", "(Ljava/lang/String;JLandroidx/compose/foundation/text/input/TextUndoManager;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "composition", "getComposition-MzsxiRA", "()Landroidx/compose/ui/text/TextRange;", "<set-?>", "", "isEditing", "()Z", "setEditing", "(Z)V", "isEditing$delegate", "Landroidx/compose/runtime/MutableState;", "mainBuffer", "Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "getMainBuffer$foundation_release$annotations", "()V", "getMainBuffer$foundation_release", "()Landroidx/compose/foundation/text/input/internal/EditingBuffer;", "setMainBuffer$foundation_release", "(Landroidx/compose/foundation/text/input/internal/EditingBuffer;)V", "notifyImeListeners", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;", "selection", "getSelection-d9O1mEE", "()J", "text", "", "getText", "()Ljava/lang/CharSequence;", "textUndoManager", "getTextUndoManager$foundation_release", "()Landroidx/compose/foundation/text/input/TextUndoManager;", "undoState", "Landroidx/compose/foundation/text/input/UndoState;", "getUndoState$annotations", "getUndoState", "()Landroidx/compose/foundation/text/input/UndoState;", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "value", "getValue$foundation_release", "()Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "setValue", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;)V", "value$delegate", "addNotifyImeListener", "", "notifyImeListener", "addNotifyImeListener$foundation_release", "commitEdit", "newValue", "Landroidx/compose/foundation/text/input/TextFieldBuffer;", "commitEditAsUser", "inputTransformation", "Landroidx/compose/foundation/text/input/InputTransformation;", "restartImeIfContentChanges", "undoBehavior", "Landroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;", "edit", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "editAsUser", "editAsUser$foundation_release", "editWithNoSideEffects", "editWithNoSideEffects$foundation_release", "finishEditing", "recordEditForUndo", "previousValue", "postValue", "changes", "Landroidx/compose/foundation/text/input/TextFieldBuffer$ChangeList;", "removeNotifyImeListener", "removeNotifyImeListener$foundation_release", "startEdit", "syncMainBufferToTemporaryBuffer", "textFieldBuffer", "newComposition", "textChanged", "selectionChanged", "syncMainBufferToTemporaryBuffer-TS3Rm5k$foundation_release", "toString", "updateValueAndNotifyListeners", "oldValue", "NotifyImeListener", "Saver", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldState {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState isEditing$delegate;
    private androidx.compose.foundation.text.input.internal.EditingBuffer mainBuffer;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener> notifyImeListeners;
    private final androidx.compose.foundation.text.input.TextUndoManager textUndoManager;
    private final androidx.compose.foundation.text.input.UndoState undoState;
    private final androidx.compose.runtime.MutableState value$delegate;

    /* compiled from: TextFieldState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldState$NotifyImeListener;", "", "onChange", "", "oldValue", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "newValue", "restartImeIfContentChanges", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface NotifyImeListener {
        void onChange(androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.TextFieldCharSequence r2, boolean r3);
    }

    /* compiled from: TextFieldState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0003H\u0016J\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003*\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/TextFieldState$Saver;", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/input/TextFieldState;", "", "()V", "restore", "value", "save", "Landroidx/compose/runtime/saveable/SaverScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Saver implements androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.text.input.TextFieldState, java.lang.Object> {
        public static final int $stable = 0;
        public static final androidx.compose.foundation.text.input.TextFieldState.Saver INSTANCE = null;

        static {
                androidx.compose.foundation.text.input.TextFieldState$Saver r0 = new androidx.compose.foundation.text.input.TextFieldState$Saver
                r0.<init>()
                androidx.compose.foundation.text.input.TextFieldState.Saver.INSTANCE = r0
                return
        }

        private Saver() {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.compose.runtime.saveable.Saver
        public androidx.compose.foundation.text.input.TextFieldState restore(java.lang.Object r11) {
                r10 = this;
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.List<*>"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r0)
                java.util.List r11 = (java.util.List) r11
                r0 = 0
                java.lang.Object r0 = r11.get(r0)
                r1 = 1
                java.lang.Object r1 = r11.get(r1)
                r2 = 2
                java.lang.Object r2 = r11.get(r2)
                r3 = 3
                java.lang.Object r11 = r11.get(r3)
                java.lang.String r3 = "null cannot be cast to non-null type kotlin.String"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                r5 = r0
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                java.lang.Integer r1 = (java.lang.Integer) r1
                int r1 = r1.intValue()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                java.lang.Integer r2 = (java.lang.Integer) r2
                int r0 = r2.intValue()
                long r6 = androidx.compose.ui.text.TextRangeKt.TextRange(r1, r0)
                androidx.compose.foundation.text.input.TextUndoManager$Companion$Saver r0 = androidx.compose.foundation.text.input.TextUndoManager.Companion.Saver.INSTANCE
                kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
                androidx.compose.foundation.text.input.TextUndoManager r8 = r0.restore(r11)
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                androidx.compose.foundation.text.input.TextFieldState r11 = new androidx.compose.foundation.text.input.TextFieldState
                r9 = 0
                r4 = r11
                r4.<init>(r5, r6, r8, r9)
                return r11
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public /* bridge */ /* synthetic */ androidx.compose.foundation.text.input.TextFieldState restore(java.lang.Object r1) {
                r0 = this;
                androidx.compose.foundation.text.input.TextFieldState r1 = r0.restore(r1)
                return r1
        }

        /* renamed from: save  reason: avoid collision after fix types in other method */
        public java.lang.Object save2(androidx.compose.runtime.saveable.SaverScope r5, androidx.compose.foundation.text.input.TextFieldState r6) {
                r4 = this;
                java.lang.CharSequence r0 = r6.getText()
                java.lang.String r0 = r0.toString()
                long r1 = r6.m1110getSelectiond9O1mEE()
                int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                long r2 = r6.m1110getSelectiond9O1mEE()
                int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                androidx.compose.foundation.text.input.TextUndoManager$Companion$Saver r3 = androidx.compose.foundation.text.input.TextUndoManager.Companion.Saver.INSTANCE
                androidx.compose.foundation.text.input.TextUndoManager r6 = r6.getTextUndoManager$foundation_release()
                java.lang.Object r5 = r3.save2(r5, r6)
                java.lang.Object[] r5 = new java.lang.Object[]{r0, r1, r2, r5}
                java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r5)
                return r5
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public /* bridge */ /* synthetic */ java.lang.Object save(androidx.compose.runtime.saveable.SaverScope r1, androidx.compose.foundation.text.input.TextFieldState r2) {
                r0 = this;
                androidx.compose.foundation.text.input.TextFieldState r2 = (androidx.compose.foundation.text.input.TextFieldState) r2
                java.lang.Object r1 = r0.save2(r1, r2)
                return r1
        }
    }

    /* compiled from: TextFieldState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[] r0 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r1 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.ClearHistory     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r1 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r1 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.NeverMerge     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.input.TextFieldState.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    private TextFieldState(java.lang.String r7, long r8) {
            r6 = this;
            androidx.compose.foundation.text.input.TextUndoManager r4 = new androidx.compose.foundation.text.input.TextUndoManager
            r0 = 0
            r1 = 3
            r4.<init>(r0, r0, r1, r0)
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r4, r5)
            return
    }

    public /* synthetic */ TextFieldState(java.lang.String r1, long r2, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = ""
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto L12
            int r2 = r1.length()
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r2)
        L12:
            r4 = 0
            r0.<init>(r1, r2, r4)
            return
    }

    private TextFieldState(java.lang.String r12, long r13, androidx.compose.foundation.text.input.TextUndoManager r15) {
            r11 = this;
            r11.<init>()
            r11.textUndoManager = r15
            androidx.compose.foundation.text.input.internal.EditingBuffer r15 = new androidx.compose.foundation.text.input.internal.EditingBuffer
            int r0 = r12.length()
            r1 = 0
            long r2 = androidx.compose.ui.text.TextRangeKt.m5790coerceIn8ffj60Q(r13, r1, r0)
            r0 = 0
            r15.<init>(r12, r2, r0)
            r11.mainBuffer = r15
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r1)
            r2 = 2
            androidx.compose.runtime.MutableState r15 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r15, r0, r2, r0)
            r11.isEditing$delegate = r15
            androidx.compose.foundation.text.input.TextFieldCharSequence r15 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            r4 = r12
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r9 = 12
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r15
            r5 = r13
            r3.<init>(r4, r5, r7, r8, r9, r10)
            androidx.compose.runtime.MutableState r12 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r15, r0, r2, r0)
            r11.value$delegate = r12
            androidx.compose.foundation.text.input.UndoState r12 = new androidx.compose.foundation.text.input.UndoState
            r12.<init>(r11)
            r11.undoState = r12
            androidx.compose.runtime.collection.MutableVector r12 = new androidx.compose.runtime.collection.MutableVector
            r13 = 16
            androidx.compose.foundation.text.input.TextFieldState$NotifyImeListener[] r13 = new androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener[r13]
            r12.<init>(r13, r1)
            r11.notifyImeListeners = r12
            return
    }

    public /* synthetic */ TextFieldState(java.lang.String r1, long r2, androidx.compose.foundation.text.input.TextUndoManager r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    public /* synthetic */ TextFieldState(java.lang.String r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ void access$commitEditAsUser(androidx.compose.foundation.text.input.TextFieldState r0, androidx.compose.foundation.text.input.InputTransformation r1, boolean r2, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r3) {
            r0.commitEditAsUser(r1, r2, r3)
            return
    }

    public static final /* synthetic */ void access$updateValueAndNotifyListeners(androidx.compose.foundation.text.input.TextFieldState r0, androidx.compose.foundation.text.input.TextFieldCharSequence r1, androidx.compose.foundation.text.input.TextFieldCharSequence r2, boolean r3) {
            r0.updateValueAndNotifyListeners(r1, r2, r3)
            return
    }

    private final void commitEditAsUser(androidx.compose.foundation.text.input.InputTransformation r20, boolean r21, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            androidx.compose.foundation.text.input.TextFieldCharSequence r11 = r19.getValue$foundation_release()
            androidx.compose.foundation.text.input.internal.EditingBuffer r4 = r0.mainBuffer
            androidx.compose.foundation.text.input.internal.ChangeTracker r4 = r4.getChangeTracker()
            int r4 = r4.getChangeCount()
            if (r4 != 0) goto L72
            long r4 = r11.m1108getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r6 = r0.mainBuffer
            long r6 = r6.m1142getSelectiond9O1mEE()
            boolean r4 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r4, r6)
            if (r4 == 0) goto L72
            androidx.compose.ui.text.TextRange r1 = r11.m1107getCompositionMzsxiRA()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.mainBuffer
            androidx.compose.ui.text.TextRange r3 = r3.m1141getCompositionMzsxiRA()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L48
            kotlin.Pair r1 = r11.getHighlight()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.mainBuffer
            kotlin.Pair r3 = r3.getHighlight()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L71
        L48:
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r19.getValue$foundation_release()
            androidx.compose.foundation.text.input.TextFieldCharSequence r10 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.mainBuffer
            java.lang.String r3 = r3.toString()
            r4 = r3
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.mainBuffer
            long r5 = r3.m1142getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.mainBuffer
            androidx.compose.ui.text.TextRange r7 = r3.m1141getCompositionMzsxiRA()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r0.mainBuffer
            kotlin.Pair r8 = r3.getHighlight()
            r9 = 0
            r3 = r10
            r3.<init>(r4, r5, r7, r8, r9)
            r0.updateValueAndNotifyListeners(r1, r10, r2)
        L71:
            return
        L72:
            androidx.compose.foundation.text.input.TextFieldCharSequence r10 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            androidx.compose.foundation.text.input.internal.EditingBuffer r4 = r0.mainBuffer
            java.lang.String r4 = r4.toString()
            r13 = r4
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            androidx.compose.foundation.text.input.internal.EditingBuffer r4 = r0.mainBuffer
            long r14 = r4.m1142getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r4 = r0.mainBuffer
            androidx.compose.ui.text.TextRange r16 = r4.m1141getCompositionMzsxiRA()
            androidx.compose.foundation.text.input.internal.EditingBuffer r4 = r0.mainBuffer
            kotlin.Pair r17 = r4.getHighlight()
            r18 = 0
            r12 = r10
            r12.<init>(r13, r14, r16, r17, r18)
            if (r1 != 0) goto La6
            r0.updateValueAndNotifyListeners(r11, r10, r2)
            androidx.compose.foundation.text.input.internal.EditingBuffer r1 = r0.mainBuffer
            androidx.compose.foundation.text.input.internal.ChangeTracker r1 = r1.getChangeTracker()
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r1 = (androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList) r1
            r0.recordEditForUndo(r11, r10, r1, r3)
            return
        La6:
            androidx.compose.foundation.text.input.internal.EditingBuffer r4 = r0.mainBuffer
            androidx.compose.foundation.text.input.internal.ChangeTracker r6 = r4.getChangeTracker()
            androidx.compose.foundation.text.input.TextFieldBuffer r15 = new androidx.compose.foundation.text.input.TextFieldBuffer
            r9 = 8
            r12 = 0
            r8 = 0
            r4 = r15
            r5 = r10
            r7 = r11
            r13 = r10
            r10 = r12
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r1.transformInput(r15)
            java.lang.CharSequence r1 = r15.asCharSequence()
            r10 = r13
            java.lang.CharSequence r10 = (java.lang.CharSequence) r10
            boolean r1 = kotlin.text.StringsKt.contentEquals(r1, r10)
            r4 = r1 ^ 1
            long r5 = r15.m1102getSelectiond9O1mEE()
            long r7 = r13.m1108getSelectiond9O1mEE()
            boolean r5 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r5, r7)
            r6 = r5 ^ 1
            if (r1 == 0) goto Lf2
            if (r5 != 0) goto Ldd
            goto Lf2
        Ldd:
            androidx.compose.ui.text.TextRange r1 = r13.m1107getCompositionMzsxiRA()
            r16 = 1
            r17 = 0
            r13 = 0
            r12 = r15
            r5 = r15
            r15 = r1
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = androidx.compose.foundation.text.input.TextFieldBuffer.m1100toTextFieldCharSequenceudt6zUU$foundation_release$default(r12, r13, r15, r16, r17)
            r0.updateValueAndNotifyListeners(r11, r1, r2)
            goto Lf7
        Lf2:
            r5 = r15
            r1 = 0
            r0.m1111syncMainBufferToTemporaryBufferTS3Rm5k$foundation_release(r5, r1, r4, r6)
        Lf7:
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r19.getValue$foundation_release()
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r2 = r5.getChanges()
            r0.recordEditForUndo(r11, r1, r2, r3)
            return
    }

    static /* synthetic */ void commitEditAsUser$default(androidx.compose.foundation.text.input.TextFieldState r0, androidx.compose.foundation.text.input.InputTransformation r1, boolean r2, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 1
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Lb
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r3 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
        Lb:
            r0.commitEditAsUser(r1, r2, r3)
            return
    }

    public static /* synthetic */ void editAsUser$foundation_release$default(androidx.compose.foundation.text.input.TextFieldState r0, androidx.compose.foundation.text.input.InputTransformation r1, boolean r2, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r2 = 1
        L5:
            r5 = r5 & 4
            if (r5 == 0) goto Lb
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r3 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
        Lb:
            androidx.compose.foundation.text.input.internal.EditingBuffer r5 = r0.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r5 = r5.getChangeTracker()
            r5.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r5 = r0.getMainBuffer$foundation_release()
            r4.invoke(r5)
            access$commitEditAsUser(r0, r1, r2, r3)
            return
    }

    public static /* synthetic */ void getMainBuffer$foundation_release$annotations() {
            return
    }

    public static /* synthetic */ void getUndoState$annotations() {
            return
    }

    private final boolean isEditing() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isEditing$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final void recordEditForUndo(androidx.compose.foundation.text.input.TextFieldCharSequence r3, androidx.compose.foundation.text.input.TextFieldCharSequence r4, androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList r5, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r6) {
            r2 = this;
            int[] r0 = androidx.compose.foundation.text.input.TextFieldState.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 1
            if (r6 == r0) goto L1f
            r1 = 2
            if (r6 == r1) goto L19
            r0 = 3
            if (r6 == r0) goto L12
            goto L24
        L12:
            androidx.compose.foundation.text.input.TextUndoManager r6 = r2.textUndoManager
            r0 = 0
            androidx.compose.foundation.text.input.TextUndoManagerKt.recordChanges(r6, r3, r4, r5, r0)
            goto L24
        L19:
            androidx.compose.foundation.text.input.TextUndoManager r6 = r2.textUndoManager
            androidx.compose.foundation.text.input.TextUndoManagerKt.recordChanges(r6, r3, r4, r5, r0)
            goto L24
        L1f:
            androidx.compose.foundation.text.input.TextUndoManager r3 = r2.textUndoManager
            r3.clearHistory()
        L24:
            return
    }

    private final void setEditing(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isEditing$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setValue(androidx.compose.foundation.text.input.TextFieldCharSequence r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            r0.setValue(r2)
            return
    }

    private final void updateValueAndNotifyListeners(androidx.compose.foundation.text.input.TextFieldCharSequence r5, androidx.compose.foundation.text.input.TextFieldCharSequence r6, boolean r7) {
            r4 = this;
            r4.setValue(r6)
            r4.finishEditing()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.TextFieldState$NotifyImeListener> r0 = r4.notifyImeListeners
            int r1 = r0.getSize()
            if (r1 <= 0) goto L1e
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        L13:
            r3 = r0[r2]
            androidx.compose.foundation.text.input.TextFieldState$NotifyImeListener r3 = (androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener) r3
            r3.onChange(r5, r6, r7)
            int r2 = r2 + 1
            if (r2 < r1) goto L13
        L1e:
            return
    }

    public final void addNotifyImeListener$foundation_release(androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.TextFieldState$NotifyImeListener> r0 = r1.notifyImeListeners
            r0.add(r2)
            return
    }

    public final void commitEdit(androidx.compose.foundation.text.input.TextFieldBuffer r7) {
            r6 = this;
            androidx.compose.foundation.text.input.TextFieldBuffer$ChangeList r0 = r7.getChanges()
            int r0 = r0.getChangeCount()
            r1 = 1
            if (r0 <= 0) goto Ld
            r0 = r1
            goto Le
        Ld:
            r0 = 0
        Le:
            long r2 = r7.m1102getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r4 = r6.mainBuffer
            long r4 = r4.m1142getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r2, r4)
            r1 = r1 ^ r2
            if (r0 == 0) goto L24
            androidx.compose.foundation.text.input.TextUndoManager r2 = r6.textUndoManager
            r2.clearHistory()
        L24:
            r2 = 0
            r6.m1111syncMainBufferToTemporaryBufferTS3Rm5k$foundation_release(r7, r2, r0, r1)
            return
    }

    public final void edit(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.TextFieldBuffer, kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.foundation.text.input.TextFieldBuffer r0 = r2.startEdit()
            r1 = 1
            r3.invoke(r0)     // Catch: java.lang.Throwable -> L15
            r2.commitEdit(r0)     // Catch: java.lang.Throwable -> L15
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.finishEditing()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return
        L15:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            r2.finishEditing()
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r3
    }

    public final void editAsUser$foundation_release(androidx.compose.foundation.text.input.InputTransformation r2, boolean r3, androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r4, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit> r5) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r1.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r0.getChangeTracker()
            r0.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r1.getMainBuffer$foundation_release()
            r5.invoke(r0)
            access$commitEditAsUser(r1, r2, r3, r4)
            return
    }

    public final void editWithNoSideEffects$foundation_release(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.EditingBuffer, kotlin.Unit> r10) {
            r9 = this;
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r9.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r0 = r0.getChangeTracker()
            r0.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r9.getMainBuffer$foundation_release()
            r10.invoke(r0)
            androidx.compose.foundation.text.input.TextFieldCharSequence r10 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r9.getMainBuffer$foundation_release()
            java.lang.String r0 = r0.toString()
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r9.getMainBuffer$foundation_release()
            long r3 = r0.m1142getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r9.getMainBuffer$foundation_release()
            androidx.compose.ui.text.TextRange r5 = r0.m1141getCompositionMzsxiRA()
            r7 = 8
            r8 = 0
            r6 = 0
            r1 = r10
            r1.<init>(r2, r3, r5, r6, r7, r8)
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r9.getValue$foundation_release()
            r1 = 1
            access$updateValueAndNotifyListeners(r9, r0, r10, r1)
            return
    }

    public final void finishEditing() {
            r1 = this;
            r0 = 0
            r1.setEditing(r0)
            return
    }

    /* renamed from: getComposition-MzsxiRA  reason: not valid java name */
    public final androidx.compose.ui.text.TextRange m1109getCompositionMzsxiRA() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.getValue$foundation_release()
            androidx.compose.ui.text.TextRange r0 = r0.m1107getCompositionMzsxiRA()
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.EditingBuffer getMainBuffer$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r1.mainBuffer
            return r0
    }

    /* renamed from: getSelection-d9O1mEE  reason: not valid java name */
    public final long m1110getSelectiond9O1mEE() {
            r2 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r2.getValue$foundation_release()
            long r0 = r0.m1108getSelectiond9O1mEE()
            return r0
    }

    public final java.lang.CharSequence getText() {
            r1 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r1.getValue$foundation_release()
            java.lang.CharSequence r0 = r0.getText()
            return r0
    }

    public final androidx.compose.foundation.text.input.TextUndoManager getTextUndoManager$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.input.TextUndoManager r0 = r1.textUndoManager
            return r0
    }

    public final androidx.compose.foundation.text.input.UndoState getUndoState() {
            r1 = this;
            androidx.compose.foundation.text.input.UndoState r0 = r1.undoState
            return r0
    }

    public final androidx.compose.foundation.text.input.TextFieldCharSequence getValue$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = (androidx.compose.foundation.text.input.TextFieldCharSequence) r0
            return r0
    }

    public final void removeNotifyImeListener$foundation_release(androidx.compose.foundation.text.input.TextFieldState.NotifyImeListener r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.text.input.TextFieldState$NotifyImeListener> r0 = r1.notifyImeListeners
            r0.remove(r2)
            return
    }

    public final void setMainBuffer$foundation_release(androidx.compose.foundation.text.input.internal.EditingBuffer r1) {
            r0 = this;
            r0.mainBuffer = r1
            return
    }

    public final androidx.compose.foundation.text.input.TextFieldBuffer startEdit() {
            r8 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto Ld
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto Le
        Ld:
            r2 = 0
        Le:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            boolean r4 = r8.isEditing()     // Catch: java.lang.Throwable -> L3c
            r0.restoreNonObservable(r1, r3, r2)
            if (r4 != 0) goto L30
            r0 = 1
            r8.setEditing(r0)
            androidx.compose.foundation.text.input.TextFieldBuffer r0 = new androidx.compose.foundation.text.input.TextFieldBuffer
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r8.getValue$foundation_release()
            r6 = 14
            r7 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r0
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "TextFieldState does not support concurrent or nested editing."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L3c:
            r4 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r4
    }

    /* renamed from: syncMainBufferToTemporaryBuffer-TS3Rm5k$foundation_release  reason: not valid java name */
    public final void m1111syncMainBufferToTemporaryBufferTS3Rm5k$foundation_release(androidx.compose.foundation.text.input.TextFieldBuffer r11, androidx.compose.ui.text.TextRange r12, boolean r13, boolean r14) {
            r10 = this;
            androidx.compose.foundation.text.input.internal.EditingBuffer r0 = r10.mainBuffer
            java.lang.String r0 = r0.toString()
            androidx.compose.foundation.text.input.TextFieldCharSequence r9 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            androidx.compose.foundation.text.input.internal.EditingBuffer r1 = r10.mainBuffer
            long r3 = r1.m1142getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r1 = r10.mainBuffer
            androidx.compose.ui.text.TextRange r5 = r1.m1141getCompositionMzsxiRA()
            r7 = 8
            r8 = 0
            r6 = 0
            r1 = r9
            r1.<init>(r2, r3, r5, r6, r7, r8)
            androidx.compose.foundation.text.input.internal.EditingBuffer r1 = r10.mainBuffer
            androidx.compose.ui.text.TextRange r1 = r1.m1141getCompositionMzsxiRA()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            if (r13 == 0) goto L3c
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = new androidx.compose.foundation.text.input.internal.EditingBuffer
            java.lang.String r3 = r11.toString()
            long r4 = r11.m1102getSelectiond9O1mEE()
            r6 = 0
            r2.<init>(r3, r4, r6)
            r10.mainBuffer = r2
            goto L53
        L3c:
            if (r14 == 0) goto L53
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = r10.mainBuffer
            long r3 = r11.m1102getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
            long r4 = r11.m1102getSelectiond9O1mEE()
            int r4 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            r2.setSelection(r3, r4)
        L53:
            if (r12 == 0) goto L76
            long r2 = r12.m5788unboximpl()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 == 0) goto L60
            goto L76
        L60:
            androidx.compose.foundation.text.input.internal.EditingBuffer r2 = r10.mainBuffer
            long r3 = r12.m5788unboximpl()
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            long r4 = r12.m5788unboximpl()
            int r12 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r4)
            r2.setComposition(r3, r12)
            goto L7b
        L76:
            androidx.compose.foundation.text.input.internal.EditingBuffer r12 = r10.mainBuffer
            r12.commitComposition()
        L7b:
            if (r13 != 0) goto L81
            if (r14 != 0) goto L86
            if (r1 != 0) goto L86
        L81:
            androidx.compose.foundation.text.input.internal.EditingBuffer r12 = r10.mainBuffer
            r12.commitComposition()
        L86:
            androidx.compose.foundation.text.input.TextFieldCharSequence r12 = new androidx.compose.foundation.text.input.TextFieldCharSequence
            if (r13 == 0) goto L8e
            java.lang.String r0 = r11.toString()
        L8e:
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            androidx.compose.foundation.text.input.internal.EditingBuffer r11 = r10.mainBuffer
            long r3 = r11.m1142getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.internal.EditingBuffer r11 = r10.mainBuffer
            androidx.compose.ui.text.TextRange r5 = r11.m1141getCompositionMzsxiRA()
            r7 = 8
            r8 = 0
            r6 = 0
            r1 = r12
            r1.<init>(r2, r3, r5, r6, r7, r8)
            r11 = 1
            r10.updateValueAndNotifyListeners(r9, r12, r11)
            return
    }

    public java.lang.String toString() {
            r8 = this;
            java.lang.String r0 = "TextFieldState(selection="
            androidx.compose.runtime.snapshots.Snapshot$Companion r1 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r2 = r1.getCurrentThreadSnapshot()
            if (r2 == 0) goto Lf
            kotlin.jvm.functions.Function1 r3 = r2.getReadObserver()
            goto L10
        Lf:
            r3 = 0
        L10:
            androidx.compose.runtime.snapshots.Snapshot r4 = r1.makeCurrentNonObservable(r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L41
            long r6 = r8.m1110getSelectiond9O1mEE()     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = androidx.compose.ui.text.TextRange.m5787toStringimpl(r6)     // Catch: java.lang.Throwable -> L41
            java.lang.StringBuilder r0 = r5.append(r0)     // Catch: java.lang.Throwable -> L41
            java.lang.String r5 = ", text=\""
            java.lang.StringBuilder r0 = r0.append(r5)     // Catch: java.lang.Throwable -> L41
            java.lang.CharSequence r5 = r8.getText()     // Catch: java.lang.Throwable -> L41
            java.lang.StringBuilder r0 = r0.append(r5)     // Catch: java.lang.Throwable -> L41
            java.lang.String r5 = "\")"
            java.lang.StringBuilder r0 = r0.append(r5)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L41
            r1.restoreNonObservable(r2, r4, r3)
            return r0
        L41:
            r0 = move-exception
            r1.restoreNonObservable(r2, r4, r3)
            throw r0
    }
}
