package androidx.compose.ui.text.input;
/* compiled from: TextInputServiceAndroid.android.kt */
@kotlin.Deprecated(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
@kotlin.Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001RB\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0010\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u000205J\b\u00106\u001a\u00020%H\u0016J\u0006\u00107\u001a\u00020\u0016J\u0010\u00108\u001a\u00020%2\u0006\u00109\u001a\u00020:H\u0017J\b\u0010;\u001a\u00020%H\u0002J\b\u0010<\u001a\u00020%H\u0002J\u0010\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020/H\u0002J\u0010\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020\u0016H\u0002J\b\u0010A\u001a\u00020%H\u0016J\b\u0010B\u001a\u00020%H\u0016JF\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020)2\u0006\u0010\u001f\u001a\u00020 2\u0018\u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\u0004\u0012\u00020%0\"2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020%0\"H\u0016J\b\u0010D\u001a\u00020%H\u0016J\u001a\u0010E\u001a\u00020%2\b\u0010F\u001a\u0004\u0018\u00010)2\u0006\u0010G\u001a\u00020)H\u0016JD\u0010H\u001a\u00020%2\u0006\u0010I\u001a\u00020)2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020%0\"2\u0006\u0010P\u001a\u00020:2\u0006\u0010Q\u001a\u00020:H\u0016R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010!\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0#\u0012\u0004\u0012\u00020%0\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020%0\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020)@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006S"}, d2 = {"Landroidx/compose/ui/text/input/TextInputServiceAndroid;", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "view", "Landroid/view/View;", "positionCalculator", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/PositionCalculator;)V", "rootPositionCalculator", "inputMethodManager", "Landroidx/compose/ui/text/input/InputMethodManager;", "inputCommandProcessorExecutor", "Ljava/util/concurrent/Executor;", "(Landroid/view/View;Landroidx/compose/ui/input/pointer/PositionCalculator;Landroidx/compose/ui/text/input/InputMethodManager;Ljava/util/concurrent/Executor;)V", "baseInputConnection", "Landroid/view/inputmethod/BaseInputConnection;", "getBaseInputConnection", "()Landroid/view/inputmethod/BaseInputConnection;", "baseInputConnection$delegate", "Lkotlin/Lazy;", "cursorAnchorInfoController", "Landroidx/compose/ui/text/input/CursorAnchorInfoController;", "editorHasFocus", "", "focusedRect", "Landroid/graphics/Rect;", "frameCallback", "Ljava/lang/Runnable;", "ics", "", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/text/input/RecordingInputConnection;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "onEditCommand", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/input/EditCommand;", "", "onImeActionPerformed", "Landroidx/compose/ui/text/input/ImeAction;", "<set-?>", "Landroidx/compose/ui/text/input/TextFieldValue;", "state", "getState$ui_release", "()Landroidx/compose/ui/text/input/TextFieldValue;", "textInputCommandQueue", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/text/input/TextInputServiceAndroid$TextInputCommand;", "getView", "()Landroid/view/View;", "createInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "hideSoftwareKeyboard", "isEditorFocused", "notifyFocusedRect", "rect", "Landroidx/compose/ui/geometry/Rect;", "processInputCommands", "restartInputImmediately", "sendInputCommand", "command", "setKeyboardVisibleImmediately", "visible", "showSoftwareKeyboard", "startInput", "value", "stopInput", "updateState", "oldValue", "newValue", "updateTextLayoutResult", "textFieldValue", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "textFieldToRootTransform", "Landroidx/compose/ui/graphics/Matrix;", "innerTextFieldBounds", "decorationBoxBounds", "TextInputCommand", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextInputServiceAndroid implements androidx.compose.ui.text.input.PlatformTextInputService {
    public static final int $stable = 8;
    private final kotlin.Lazy baseInputConnection$delegate;
    private final androidx.compose.ui.text.input.CursorAnchorInfoController cursorAnchorInfoController;
    private boolean editorHasFocus;
    private android.graphics.Rect focusedRect;
    private java.lang.Runnable frameCallback;
    private java.util.List<java.lang.ref.WeakReference<androidx.compose.ui.text.input.RecordingInputConnection>> ics;
    private androidx.compose.ui.text.input.ImeOptions imeOptions;
    private final java.util.concurrent.Executor inputCommandProcessorExecutor;
    private final androidx.compose.ui.text.input.InputMethodManager inputMethodManager;
    private kotlin.jvm.functions.Function1<? super java.util.List<? extends androidx.compose.ui.text.input.EditCommand>, kotlin.Unit> onEditCommand;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> onImeActionPerformed;
    private androidx.compose.ui.text.input.TextFieldValue state;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand> textInputCommandQueue;
    private final android.view.View view;

    /* compiled from: TextInputServiceAndroid.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/input/TextInputServiceAndroid$TextInputCommand;", "", "(Ljava/lang/String;I)V", "StartInput", "StopInput", "ShowKeyboard", "HideKeyboard", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private enum TextInputCommand extends java.lang.Enum<androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand> {
        private static final /* synthetic */ androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand[] $VALUES = null;
        public static final androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand HideKeyboard = null;
        public static final androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand ShowKeyboard = null;
        public static final androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand StartInput = null;
        public static final androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand StopInput = null;

        private static final /* synthetic */ androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand[] $values() {
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StartInput
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r1 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StopInput
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r2 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.ShowKeyboard
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r3 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.HideKeyboard
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand[] r0 = new androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand[]{r0, r1, r2, r3}
                return r0
        }

        static {
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = new androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand
                java.lang.String r1 = "StartInput"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StartInput = r0
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = new androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand
                java.lang.String r1 = "StopInput"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StopInput = r0
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = new androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand
                java.lang.String r1 = "ShowKeyboard"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.ShowKeyboard = r0
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = new androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand
                java.lang.String r1 = "HideKeyboard"
                r2 = 3
                r0.<init>(r1, r2)
                androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.HideKeyboard = r0
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand[] r0 = $values()
                androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.$VALUES = r0
                return
        }

        TextInputCommand(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand> r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r1 = (androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand) r1
                return r1
        }

        public static androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand[] values() {
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand[] r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand[] r0 = (androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand[]) r0
                return r0
        }
    }

    /* compiled from: TextInputServiceAndroid.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand[] r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r1 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StartInput     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r1 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StopInput     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r1 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.ShowKeyboard     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r1 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.HideKeyboard     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.text.input.TextInputServiceAndroid.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* renamed from: $r8$lambda$EPVR_TMFA5GOjs4tvuSSub8L5-M  reason: not valid java name */
    public static /* synthetic */ void m6032$r8$lambda$EPVR_TMFA5GOjs4tvuSSub8L5M(androidx.compose.ui.text.input.TextInputServiceAndroid r0) {
            sendInputCommand$lambda$1(r0)
            return
    }

    static {
            return
    }

    public TextInputServiceAndroid(android.view.View r9, androidx.compose.ui.input.pointer.PositionCalculator r10) {
            r8 = this;
            androidx.compose.ui.text.input.InputMethodManagerImpl r0 = new androidx.compose.ui.text.input.InputMethodManagerImpl
            r0.<init>(r9)
            r4 = r0
            androidx.compose.ui.text.input.InputMethodManager r4 = (androidx.compose.ui.text.input.InputMethodManager) r4
            r6 = 8
            r7 = 0
            r5 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public TextInputServiceAndroid(android.view.View r8, androidx.compose.ui.input.pointer.PositionCalculator r9, androidx.compose.ui.text.input.InputMethodManager r10, java.util.concurrent.Executor r11) {
            r7 = this;
            r7.<init>()
            r7.view = r8
            r7.inputMethodManager = r10
            r7.inputCommandProcessorExecutor = r11
            androidx.compose.ui.text.input.TextInputServiceAndroid$onEditCommand$1 r8 = androidx.compose.ui.text.input.TextInputServiceAndroid$onEditCommand$1.INSTANCE
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r7.onEditCommand = r8
            androidx.compose.ui.text.input.TextInputServiceAndroid$onImeActionPerformed$1 r8 = androidx.compose.ui.text.input.TextInputServiceAndroid$onImeActionPerformed$1.INSTANCE
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r7.onImeActionPerformed = r8
            androidx.compose.ui.text.input.TextFieldValue r8 = new androidx.compose.ui.text.input.TextFieldValue
            androidx.compose.ui.text.TextRange$Companion r11 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r11.m5789getZerod9O1mEE()
            r5 = 4
            r6 = 0
            java.lang.String r1 = ""
            r4 = 0
            r0 = r8
            r0.<init>(r1, r2, r4, r5, r6)
            r7.state = r8
            androidx.compose.ui.text.input.ImeOptions$Companion r8 = androidx.compose.ui.text.input.ImeOptions.Companion
            androidx.compose.ui.text.input.ImeOptions r8 = r8.getDefault()
            r7.imeOptions = r8
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.List r8 = (java.util.List) r8
            r7.ics = r8
            kotlin.LazyThreadSafetyMode r8 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.ui.text.input.TextInputServiceAndroid$baseInputConnection$2 r11 = new androidx.compose.ui.text.input.TextInputServiceAndroid$baseInputConnection$2
            r11.<init>(r7)
            kotlin.jvm.functions.Function0 r11 = (kotlin.jvm.functions.Function0) r11
            kotlin.Lazy r8 = kotlin.LazyKt.lazy(r8, r11)
            r7.baseInputConnection$delegate = r8
            androidx.compose.ui.text.input.CursorAnchorInfoController r8 = new androidx.compose.ui.text.input.CursorAnchorInfoController
            r8.<init>(r9, r10)
            r7.cursorAnchorInfoController = r8
            androidx.compose.runtime.collection.MutableVector r8 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand[] r9 = new androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand[r9]
            r10 = 0
            r8.<init>(r9, r10)
            r7.textInputCommandQueue = r8
            return
    }

    public /* synthetic */ TextInputServiceAndroid(android.view.View r1, androidx.compose.ui.input.pointer.PositionCalculator r2, androidx.compose.ui.text.input.InputMethodManager r3, java.util.concurrent.Executor r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r5 = r5 & 8
            if (r5 == 0) goto Lc
            android.view.Choreographer r4 = android.view.Choreographer.getInstance()
            java.util.concurrent.Executor r4 = androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt.asExecutor(r4)
        Lc:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ android.view.inputmethod.BaseInputConnection access$getBaseInputConnection(androidx.compose.ui.text.input.TextInputServiceAndroid r0) {
            android.view.inputmethod.BaseInputConnection r0 = r0.getBaseInputConnection()
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.input.CursorAnchorInfoController access$getCursorAnchorInfoController$p(androidx.compose.ui.text.input.TextInputServiceAndroid r0) {
            androidx.compose.ui.text.input.CursorAnchorInfoController r0 = r0.cursorAnchorInfoController
            return r0
    }

    public static final /* synthetic */ java.util.List access$getIcs$p(androidx.compose.ui.text.input.TextInputServiceAndroid r0) {
            java.util.List<java.lang.ref.WeakReference<androidx.compose.ui.text.input.RecordingInputConnection>> r0 = r0.ics
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnEditCommand$p(androidx.compose.ui.text.input.TextInputServiceAndroid r0) {
            kotlin.jvm.functions.Function1<? super java.util.List<? extends androidx.compose.ui.text.input.EditCommand>, kotlin.Unit> r0 = r0.onEditCommand
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnImeActionPerformed$p(androidx.compose.ui.text.input.TextInputServiceAndroid r0) {
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r0 = r0.onImeActionPerformed
            return r0
    }

    private final android.view.inputmethod.BaseInputConnection getBaseInputConnection() {
            r1 = this;
            kotlin.Lazy r0 = r1.baseInputConnection$delegate
            java.lang.Object r0 = r0.getValue()
            android.view.inputmethod.BaseInputConnection r0 = (android.view.inputmethod.BaseInputConnection) r0
            return r0
    }

    private final void processInputCommands() {
            r8 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand> r2 = r8.textInputCommandQueue
            int r3 = r2.getSize()
            r4 = 0
            r5 = 1
            if (r3 <= 0) goto L23
            java.lang.Object[] r2 = r2.getContent()
            r6 = r4
        L19:
            r7 = r2[r6]
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r7 = (androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand) r7
            processInputCommands$applyToState(r7, r0, r1)
            int r6 = r6 + r5
            if (r6 < r3) goto L19
        L23:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand> r2 = r8.textInputCommandQueue
            r2.clear()
            T r2 = r0.element
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r5)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L37
            r8.restartInputImmediately()
        L37:
            T r1 = r1.element
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L44
            boolean r1 = r1.booleanValue()
            r8.setKeyboardVisibleImmediately(r1)
        L44:
            T r0 = r0.element
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L53
            r8.restartInputImmediately()
        L53:
            return
    }

    private static final void processInputCommands$applyToState(androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand r4, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Boolean> r5, kotlin.jvm.internal.Ref.ObjectRef<java.lang.Boolean> r6) {
            int[] r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.WhenMappings.$EnumSwitchMapping$0
            int r1 = r4.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L3c
            r2 = 2
            r3 = 0
            if (r0 == r2) goto L2f
            r2 = 3
            if (r0 == r2) goto L16
            r2 = 4
            if (r0 == r2) goto L16
            goto L48
        L16:
            T r5 = r5.element
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r5 != 0) goto L48
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r5 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.ShowKeyboard
            if (r4 != r5) goto L27
            goto L28
        L27:
            r1 = r3
        L28:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            r6.element = r4
            goto L48
        L2f:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            r5.element = r4
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            r6.element = r4
            goto L48
        L3c:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            r5.element = r4
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            r6.element = r4
        L48:
            return
    }

    private final void restartInputImmediately() {
            r1 = this;
            androidx.compose.ui.text.input.InputMethodManager r0 = r1.inputMethodManager
            r0.restartInput()
            return
    }

    private final void sendInputCommand(androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand> r0 = r1.textInputCommandQueue
            r0.add(r2)
            java.lang.Runnable r2 = r1.frameCallback
            if (r2 != 0) goto L15
            androidx.compose.ui.text.input.TextInputServiceAndroid$$ExternalSyntheticLambda0 r2 = new androidx.compose.ui.text.input.TextInputServiceAndroid$$ExternalSyntheticLambda0
            r2.<init>(r1)
            java.util.concurrent.Executor r0 = r1.inputCommandProcessorExecutor
            r0.execute(r2)
            r1.frameCallback = r2
        L15:
            return
    }

    private static final void sendInputCommand$lambda$1(androidx.compose.ui.text.input.TextInputServiceAndroid r1) {
            r0 = 0
            r1.frameCallback = r0
            r1.processInputCommands()
            return
    }

    private final void setKeyboardVisibleImmediately(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L8
            androidx.compose.ui.text.input.InputMethodManager r1 = r0.inputMethodManager
            r1.showSoftInput()
            goto Ld
        L8:
            androidx.compose.ui.text.input.InputMethodManager r1 = r0.inputMethodManager
            r1.hideSoftInput()
        Ld:
            return
    }

    public final android.view.inputmethod.InputConnection createInputConnection(android.view.inputmethod.EditorInfo r4) {
            r3 = this;
            boolean r0 = r3.editorHasFocus
            if (r0 != 0) goto L6
            r4 = 0
            return r4
        L6:
            androidx.compose.ui.text.input.ImeOptions r0 = r3.imeOptions
            androidx.compose.ui.text.input.TextFieldValue r1 = r3.state
            androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt.update(r4, r0, r1)
            androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt.access$updateWithEmojiCompat(r4)
            androidx.compose.ui.text.input.TextFieldValue r4 = r3.state
            androidx.compose.ui.text.input.ImeOptions r0 = r3.imeOptions
            boolean r0 = r0.getAutoCorrect()
            androidx.compose.ui.text.input.TextInputServiceAndroid$createInputConnection$1 r1 = new androidx.compose.ui.text.input.TextInputServiceAndroid$createInputConnection$1
            r1.<init>(r3)
            androidx.compose.ui.text.input.RecordingInputConnection r2 = new androidx.compose.ui.text.input.RecordingInputConnection
            androidx.compose.ui.text.input.InputEventCallback2 r1 = (androidx.compose.ui.text.input.InputEventCallback2) r1
            r2.<init>(r4, r1, r0)
            java.util.List<java.lang.ref.WeakReference<androidx.compose.ui.text.input.RecordingInputConnection>> r4 = r3.ics
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r4.add(r0)
            android.view.inputmethod.InputConnection r2 = (android.view.inputmethod.InputConnection) r2
            return r2
    }

    public final androidx.compose.ui.text.input.TextFieldValue getState$ui_release() {
            r1 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r1.state
            return r0
    }

    public final android.view.View getView() {
            r1 = this;
            android.view.View r0 = r1.view
            return r0
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void hideSoftwareKeyboard() {
            r1 = this;
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.HideKeyboard
            r1.sendInputCommand(r0)
            return
    }

    public final boolean isEditorFocused() {
            r1 = this;
            boolean r0 = r1.editorHasFocus
            return r0
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    @kotlin.Deprecated(message = "This method should not be called, used BringIntoViewRequester instead.")
    public void notifyFocusedRect(androidx.compose.ui.geometry.Rect r5) {
            r4 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r5.getLeft()
            int r1 = kotlin.math.MathKt.roundToInt(r1)
            float r2 = r5.getTop()
            int r2 = kotlin.math.MathKt.roundToInt(r2)
            float r3 = r5.getRight()
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            float r5 = r5.getBottom()
            int r5 = kotlin.math.MathKt.roundToInt(r5)
            r0.<init>(r1, r2, r3, r5)
            r4.focusedRect = r0
            java.util.List<java.lang.ref.WeakReference<androidx.compose.ui.text.input.RecordingInputConnection>> r5 = r4.ics
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L3d
            android.graphics.Rect r5 = r4.focusedRect
            if (r5 == 0) goto L3d
            android.view.View r0 = r4.view
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>(r5)
            r0.requestRectangleOnScreen(r1)
        L3d:
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void showSoftwareKeyboard() {
            r1 = this;
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.ShowKeyboard
            r1.sendInputCommand(r0)
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void startInput() {
            r1 = this;
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StartInput
            r1.sendInputCommand(r0)
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void startInput(androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.ImeOptions r3, kotlin.jvm.functions.Function1<? super java.util.List<? extends androidx.compose.ui.text.input.EditCommand>, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r5) {
            r1 = this;
            r0 = 1
            r1.editorHasFocus = r0
            r1.state = r2
            r1.imeOptions = r3
            r1.onEditCommand = r4
            r1.onImeActionPerformed = r5
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r2 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StartInput
            r1.sendInputCommand(r2)
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void stopInput() {
            r1 = this;
            r0 = 0
            r1.editorHasFocus = r0
            androidx.compose.ui.text.input.TextInputServiceAndroid$stopInput$1 r0 = androidx.compose.ui.text.input.TextInputServiceAndroid$stopInput$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1.onEditCommand = r0
            androidx.compose.ui.text.input.TextInputServiceAndroid$stopInput$2 r0 = androidx.compose.ui.text.input.TextInputServiceAndroid$stopInput$2.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1.onImeActionPerformed = r0
            r0 = 0
            r1.focusedRect = r0
            androidx.compose.ui.text.input.TextInputServiceAndroid$TextInputCommand r0 = androidx.compose.ui.text.input.TextInputServiceAndroid.TextInputCommand.StopInput
            r1.sendInputCommand(r0)
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void updateState(androidx.compose.ui.text.input.TextFieldValue r7, androidx.compose.ui.text.input.TextFieldValue r8) {
            r6 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r6.state
            long r0 = r0.m6031getSelectiond9O1mEE()
            long r2 = r8.m6031getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r0, r2)
            r1 = 0
            if (r0 == 0) goto L24
            androidx.compose.ui.text.input.TextFieldValue r0 = r6.state
            androidx.compose.ui.text.TextRange r0 = r0.m6030getCompositionMzsxiRA()
            androidx.compose.ui.text.TextRange r2 = r8.m6030getCompositionMzsxiRA()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L22
            goto L24
        L22:
            r0 = r1
            goto L25
        L24:
            r0 = 1
        L25:
            r6.state = r8
            java.util.List<java.lang.ref.WeakReference<androidx.compose.ui.text.input.RecordingInputConnection>> r2 = r6.ics
            int r2 = r2.size()
            r3 = r1
        L2e:
            if (r3 >= r2) goto L47
            java.util.List<java.lang.ref.WeakReference<androidx.compose.ui.text.input.RecordingInputConnection>> r4 = r6.ics
            java.lang.Object r4 = r4.get(r3)
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r4 = r4.get()
            androidx.compose.ui.text.input.RecordingInputConnection r4 = (androidx.compose.ui.text.input.RecordingInputConnection) r4
            if (r4 != 0) goto L41
            goto L44
        L41:
            r4.setMTextFieldValue$ui_release(r8)
        L44:
            int r3 = r3 + 1
            goto L2e
        L47:
            androidx.compose.ui.text.input.CursorAnchorInfoController r2 = r6.cursorAnchorInfoController
            r2.invalidate()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r2 == 0) goto L8d
            if (r0 == 0) goto L8c
            androidx.compose.ui.text.input.InputMethodManager r7 = r6.inputMethodManager
            long r0 = r8.m6031getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            long r1 = r8.m6031getSelectiond9O1mEE()
            int r8 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            androidx.compose.ui.text.input.TextFieldValue r1 = r6.state
            androidx.compose.ui.text.TextRange r1 = r1.m6030getCompositionMzsxiRA()
            r2 = -1
            if (r1 == 0) goto L78
            long r3 = r1.m5788unboximpl()
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            goto L79
        L78:
            r1 = r2
        L79:
            androidx.compose.ui.text.input.TextFieldValue r3 = r6.state
            androidx.compose.ui.text.TextRange r3 = r3.m6030getCompositionMzsxiRA()
            if (r3 == 0) goto L89
            long r2 = r3.m5788unboximpl()
            int r2 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
        L89:
            r7.updateSelection(r0, r8, r1, r2)
        L8c:
            return
        L8d:
            if (r7 == 0) goto Lbd
            java.lang.String r0 = r7.getText()
            java.lang.String r2 = r8.getText()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto Lb9
            long r2 = r7.m6031getSelectiond9O1mEE()
            long r4 = r8.m6031getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r2, r4)
            if (r0 == 0) goto Lbd
            androidx.compose.ui.text.TextRange r7 = r7.m6030getCompositionMzsxiRA()
            androidx.compose.ui.text.TextRange r8 = r8.m6030getCompositionMzsxiRA()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 != 0) goto Lbd
        Lb9:
            r6.restartInputImmediately()
            goto Ldf
        Lbd:
            java.util.List<java.lang.ref.WeakReference<androidx.compose.ui.text.input.RecordingInputConnection>> r7 = r6.ics
            int r7 = r7.size()
        Lc3:
            if (r1 >= r7) goto Ldf
            java.util.List<java.lang.ref.WeakReference<androidx.compose.ui.text.input.RecordingInputConnection>> r8 = r6.ics
            java.lang.Object r8 = r8.get(r1)
            java.lang.ref.WeakReference r8 = (java.lang.ref.WeakReference) r8
            java.lang.Object r8 = r8.get()
            androidx.compose.ui.text.input.RecordingInputConnection r8 = (androidx.compose.ui.text.input.RecordingInputConnection) r8
            if (r8 == 0) goto Ldc
            androidx.compose.ui.text.input.TextFieldValue r0 = r6.state
            androidx.compose.ui.text.input.InputMethodManager r2 = r6.inputMethodManager
            r8.updateInputState(r0, r2)
        Ldc:
            int r1 = r1 + 1
            goto Lc3
        Ldf:
            return
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public void updateTextLayoutResult(androidx.compose.ui.text.input.TextFieldValue r8, androidx.compose.ui.text.input.OffsetMapping r9, androidx.compose.ui.text.TextLayoutResult r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Matrix, kotlin.Unit> r11, androidx.compose.ui.geometry.Rect r12, androidx.compose.ui.geometry.Rect r13) {
            r7 = this;
            androidx.compose.ui.text.input.CursorAnchorInfoController r0 = r7.cursorAnchorInfoController
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.updateTextLayoutResult(r1, r2, r3, r4, r5, r6)
            return
    }
}
