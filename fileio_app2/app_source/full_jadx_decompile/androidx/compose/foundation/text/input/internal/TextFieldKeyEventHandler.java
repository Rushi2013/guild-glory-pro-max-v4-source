package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldKeyEventHandler.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JP\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J:\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J:\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\n2\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00170%¢\u0006\u0002\b'H\u0082\bJ\f\u0010(\u001a\u00020)*\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "", "()V", "deadKeyCombiner", "Landroidx/compose/foundation/text/DeadKeyCombiner;", "keyMapping", "Landroidx/compose/foundation/text/KeyMapping;", "preparedSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelectionState;", "onKeyEvent", "", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "editable", "singleLine", "onSubmit", "Lkotlin/Function0;", "", "onKeyEvent-6ptp14s", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;ZZLkotlin/jvm/functions/Function0;)Z", "onPreKeyEvent", "focusManager", "Landroidx/compose/ui/focus/FocusManager;", "keyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "onPreKeyEvent-MyFupTE", "(Landroid/view/KeyEvent;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/focus/FocusManager;Landroidx/compose/ui/platform/SoftwareKeyboardController;)Z", "preparedSelectionContext", "state", "isFromSoftKeyboard", "block", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection;", "Lkotlin/ExtensionFunctionType;", "getVisibleTextLayoutHeight", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class TextFieldKeyEventHandler {
    public static final int $stable = 8;
    private final androidx.compose.foundation.text.DeadKeyCombiner deadKeyCombiner;
    private final androidx.compose.foundation.text.KeyMapping keyMapping;
    private final androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState preparedSelectionState;

    /* compiled from: TextFieldKeyEventHandler.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.KeyCommand[] r0 = androidx.compose.foundation.text.KeyCommand.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.COPY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.PASTE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.CUT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.LEFT_CHAR     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.RIGHT_CHAR     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.LEFT_WORD     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.RIGHT_WORD     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.PREV_PARAGRAPH     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.NEXT_PARAGRAPH     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.UP     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.DOWN     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.PAGE_UP     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.PAGE_DOWN     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.LINE_START     // Catch: java.lang.NoSuchFieldError -> L8c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8c
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8c
            L8c:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.LINE_END     // Catch: java.lang.NoSuchFieldError -> L96
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L96
                r2 = 15
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L96
            L96:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.LINE_LEFT     // Catch: java.lang.NoSuchFieldError -> La0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La0
                r2 = 16
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La0
            La0:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.LINE_RIGHT     // Catch: java.lang.NoSuchFieldError -> Laa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Laa
                r2 = 17
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Laa
            Laa:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.HOME     // Catch: java.lang.NoSuchFieldError -> Lb4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb4
                r2 = 18
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lb4
            Lb4:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.END     // Catch: java.lang.NoSuchFieldError -> Lbe
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lbe
                r2 = 19
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lbe
            Lbe:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.DELETE_PREV_CHAR     // Catch: java.lang.NoSuchFieldError -> Lc8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc8
                r2 = 20
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc8
            Lc8:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.DELETE_NEXT_CHAR     // Catch: java.lang.NoSuchFieldError -> Ld2
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld2
                r2 = 21
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ld2
            Ld2:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.DELETE_PREV_WORD     // Catch: java.lang.NoSuchFieldError -> Ldc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ldc
                r2 = 22
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ldc
            Ldc:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.DELETE_NEXT_WORD     // Catch: java.lang.NoSuchFieldError -> Le6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Le6
                r2 = 23
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Le6
            Le6:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.DELETE_FROM_LINE_START     // Catch: java.lang.NoSuchFieldError -> Lf0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lf0
                r2 = 24
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lf0
            Lf0:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.DELETE_TO_LINE_END     // Catch: java.lang.NoSuchFieldError -> Lfa
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lfa
                r2 = 25
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lfa
            Lfa:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.NEW_LINE     // Catch: java.lang.NoSuchFieldError -> L104
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L104
                r2 = 26
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L104
            L104:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.TAB     // Catch: java.lang.NoSuchFieldError -> L10e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10e
                r2 = 27
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10e
            L10e:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_ALL     // Catch: java.lang.NoSuchFieldError -> L118
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L118
                r2 = 28
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L118
            L118:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_LEFT_CHAR     // Catch: java.lang.NoSuchFieldError -> L122
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L122
                r2 = 29
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L122
            L122:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_RIGHT_CHAR     // Catch: java.lang.NoSuchFieldError -> L12c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12c
                r2 = 30
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12c
            L12c:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_LEFT_WORD     // Catch: java.lang.NoSuchFieldError -> L136
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L136
                r2 = 31
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L136
            L136:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_RIGHT_WORD     // Catch: java.lang.NoSuchFieldError -> L140
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L140
                r2 = 32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L140
            L140:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_PREV_PARAGRAPH     // Catch: java.lang.NoSuchFieldError -> L14a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L14a
                r2 = 33
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L14a
            L14a:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_NEXT_PARAGRAPH     // Catch: java.lang.NoSuchFieldError -> L154
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L154
                r2 = 34
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L154
            L154:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_START     // Catch: java.lang.NoSuchFieldError -> L15e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15e
                r2 = 35
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15e
            L15e:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_END     // Catch: java.lang.NoSuchFieldError -> L168
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L168
                r2 = 36
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L168
            L168:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_LEFT     // Catch: java.lang.NoSuchFieldError -> L172
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L172
                r2 = 37
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L172
            L172:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_LINE_RIGHT     // Catch: java.lang.NoSuchFieldError -> L17c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L17c
                r2 = 38
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L17c
            L17c:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_UP     // Catch: java.lang.NoSuchFieldError -> L186
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L186
                r2 = 39
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L186
            L186:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_DOWN     // Catch: java.lang.NoSuchFieldError -> L190
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L190
                r2 = 40
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L190
            L190:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_PAGE_UP     // Catch: java.lang.NoSuchFieldError -> L19a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19a
                r2 = 41
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19a
            L19a:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_PAGE_DOWN     // Catch: java.lang.NoSuchFieldError -> L1a4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1a4
                r2 = 42
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1a4
            L1a4:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_HOME     // Catch: java.lang.NoSuchFieldError -> L1ae
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1ae
                r2 = 43
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1ae
            L1ae:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.SELECT_END     // Catch: java.lang.NoSuchFieldError -> L1b8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1b8
                r2 = 44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1b8
            L1b8:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.DESELECT     // Catch: java.lang.NoSuchFieldError -> L1c2
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1c2
                r2 = 45
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1c2
            L1c2:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.UNDO     // Catch: java.lang.NoSuchFieldError -> L1cc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1cc
                r2 = 46
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1cc
            L1cc:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.REDO     // Catch: java.lang.NoSuchFieldError -> L1d6
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d6
                r2 = 47
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d6
            L1d6:
                androidx.compose.foundation.text.KeyCommand r1 = androidx.compose.foundation.text.KeyCommand.CHARACTER_PALETTE     // Catch: java.lang.NoSuchFieldError -> L1e0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1e0
                r2 = 48
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1e0
            L1e0:
                androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public TextFieldKeyEventHandler() {
            r1 = this;
            r1.<init>()
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState
            r0.<init>()
            r1.preparedSelectionState = r0
            androidx.compose.foundation.text.DeadKeyCombiner r0 = new androidx.compose.foundation.text.DeadKeyCombiner
            r0.<init>()
            r1.deadKeyCombiner = r0
            androidx.compose.foundation.text.KeyMapping r0 = androidx.compose.foundation.text.KeyMapping_androidKt.getPlatformDefaultKeyMapping()
            r1.keyMapping = r0
            return
    }

    private final float getVisibleTextLayoutHeight(androidx.compose.foundation.text.input.internal.TextLayoutState r5) {
            r4 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r5.getTextLayoutNodeCoordinates()
            if (r0 == 0) goto L32
            boolean r1 = r0.isAttached()
            r2 = 0
            if (r1 == 0) goto Le
            goto Lf
        Le:
            r0 = r2
        Lf:
            if (r0 == 0) goto L32
            androidx.compose.ui.layout.LayoutCoordinates r5 = r5.getDecoratorNodeCoordinates()
            if (r5 == 0) goto L27
            boolean r1 = r5.isAttached()
            if (r1 == 0) goto L1e
            goto L1f
        L1e:
            r5 = r2
        L1f:
            if (r5 == 0) goto L27
            r1 = 0
            r3 = 2
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.layout.LayoutCoordinates.localBoundingBoxOf$default(r5, r0, r1, r3, r2)
        L27:
            if (r2 == 0) goto L32
            long r0 = r2.m3632getSizeNHjbRc()
            float r5 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            goto L34
        L32:
            r5 = 2143289344(0x7fc00000, float:NaN)
        L34:
            return r5
    }

    private final void preparedSelectionContext(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r7, androidx.compose.foundation.text.input.internal.TextLayoutState r8, boolean r9, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection, kotlin.Unit> r10) {
            r6 = this;
            androidx.compose.ui.text.TextLayoutResult r2 = r8.getLayoutResult()
            float r4 = r6.getVisibleTextLayoutHeight(r8)
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r8 = new androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r5 = r6.preparedSelectionState
            r0 = r8
            r1 = r7
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r10.invoke(r8)
            long r9 = r8.m1254getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r8.getInitialValue()
            long r0 = r0.m1108getSelectiond9O1mEE()
            boolean r9 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r9, r0)
            if (r9 != 0) goto L2e
            long r8 = r8.m1254getSelectiond9O1mEE()
            r7.m1233selectCharsIn5zctL8(r8)
        L2e:
            return
    }

    /* renamed from: onKeyEvent-6ptp14s */
    public boolean mo1133onKeyEvent6ptp14s(android.view.KeyEvent r17, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r18, androidx.compose.foundation.text.input.internal.TextLayoutState r19, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r20, boolean r21, boolean r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23) {
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r17)
            androidx.compose.ui.input.key.KeyEventType$Companion r3 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r3 = r3.m4901getKeyDownCS__XNY()
            boolean r2 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r2, r3)
            r3 = 0
            if (r2 != 0) goto L16
            return r3
        L16:
            boolean r2 = androidx.compose.foundation.text.TextFieldKeyInput_androidKt.m1079isTypedEventZmokQxo(r17)
            r4 = 1
            if (r2 == 0) goto L67
            androidx.compose.foundation.text.DeadKeyCombiner r2 = r0.deadKeyCombiner
            java.lang.Integer r2 = r2.m995consumeZmokQxo(r1)
            if (r2 == 0) goto L67
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r6 = 2
            r5.<init>(r6)
            int r2 = r2.intValue()
            java.lang.StringBuilder r2 = androidx.compose.foundation.text.StringHelpers_jvmKt.appendCodePointX(r5, r2)
            java.lang.String r2 = r2.toString()
            if (r21 == 0) goto L66
            boolean r1 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.m1205isFromSoftKeyboardZmokQxo(r17)
            r1 = r1 ^ r4
            androidx.compose.foundation.text.input.TextFieldState r3 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getTextFieldState$p(r18)
            androidx.compose.foundation.text.input.InputTransformation r5 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getInputTransformation$p(r18)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r6 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r7 = r3.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r7 = r7.getChangeTracker()
            r7.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r7 = r3.getMainBuffer$foundation_release()
            r7.commitComposition()
            androidx.compose.foundation.text.input.internal.EditCommandKt.commitText(r7, r2, r4)
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r3, r5, r1, r6)
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r1 = r0.preparedSelectionState
            r1.resetCachedX()
            r3 = r4
        L66:
            return r3
        L67:
            androidx.compose.foundation.text.KeyMapping r2 = r0.keyMapping
            androidx.compose.foundation.text.KeyCommand r2 = r2.mo997mapZmokQxo(r1)
            if (r2 == 0) goto L402
            boolean r5 = r2.getEditsText()
            if (r5 == 0) goto L79
            if (r21 != 0) goto L79
            goto L402
        L79:
            boolean r9 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.m1205isFromSoftKeyboardZmokQxo(r17)
            androidx.compose.ui.text.TextLayoutResult r8 = r19.getLayoutResult()
            r1 = r19
            float r10 = r0.getVisibleTextLayoutHeight(r1)
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelectionState r11 = r0.preparedSelectionState
            r6 = r1
            r7 = r18
            r6.<init>(r7, r8, r9, r10, r11)
            int[] r5 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r5[r2]
            r5 = -1
            r6 = 0
            java.lang.String r7 = ""
            switch(r2) {
                case 1: goto L3e1;
                case 2: goto L3dd;
                case 3: goto L3d9;
                case 4: goto L3d1;
                case 5: goto L3c9;
                case 6: goto L3c5;
                case 7: goto L3c1;
                case 8: goto L3bd;
                case 9: goto L3b9;
                case 10: goto L3b5;
                case 11: goto L3b1;
                case 12: goto L3ad;
                case 13: goto L3a9;
                case 14: goto L3a5;
                case 15: goto L3a1;
                case 16: goto L39d;
                case 17: goto L399;
                case 18: goto L395;
                case 19: goto L391;
                case 20: goto L329;
                case 21: goto L2c0;
                case 22: goto L278;
                case 23: goto L230;
                case 24: goto L1e8;
                case 25: goto L1a0;
                case 26: goto L173;
                case 27: goto L14b;
                case 28: goto L146;
                case 29: goto L13d;
                case 30: goto L134;
                case 31: goto L12b;
                case 32: goto L122;
                case 33: goto L119;
                case 34: goto L110;
                case 35: goto L107;
                case 36: goto Lfe;
                case 37: goto Lf5;
                case 38: goto Lec;
                case 39: goto Le3;
                case 40: goto Lda;
                case 41: goto Ld1;
                case 42: goto Lc8;
                case 43: goto Lbf;
                case 44: goto Lb6;
                case 45: goto Lb1;
                case 46: goto Lac;
                case 47: goto La7;
                case 48: goto La2;
                default: goto La0;
            }
        La0:
            goto L3e6
        La2:
            androidx.compose.foundation.text.KeyEventHelpers_androidKt.showCharacterPalette()
            goto L3e6
        La7:
            r18.redo()
            goto L3e6
        Lac:
            r18.undo()
            goto L3e6
        Lb1:
            r1.deselect()
            goto L3e6
        Lb6:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorToEnd()
            r2.selectMovement()
            goto L3e6
        Lbf:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorToHome()
            r2.selectMovement()
            goto L3e6
        Lc8:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorDownByPage()
            r2.selectMovement()
            goto L3e6
        Ld1:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorUpByPage()
            r2.selectMovement()
            goto L3e6
        Lda:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorDownByLine()
            r2.selectMovement()
            goto L3e6
        Le3:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorUpByLine()
            r2.selectMovement()
            goto L3e6
        Lec:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorToLineRightSide()
            r2.selectMovement()
            goto L3e6
        Lf5:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorToLineLeftSide()
            r2.selectMovement()
            goto L3e6
        Lfe:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorToLineEnd()
            r2.selectMovement()
            goto L3e6
        L107:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorToLineStart()
            r2.selectMovement()
            goto L3e6
        L110:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorNextByParagraph()
            r2.selectMovement()
            goto L3e6
        L119:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorPrevByParagraph()
            r2.selectMovement()
            goto L3e6
        L122:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorRightByWord()
            r2.selectMovement()
            goto L3e6
        L12b:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorLeftByWord()
            r2.selectMovement()
            goto L3e6
        L134:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorRight()
            r2.selectMovement()
            goto L3e6
        L13d:
            androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection r2 = r1.moveCursorLeft()
            r2.selectMovement()
            goto L3e6
        L146:
            r1.selectAll()
            goto L3e6
        L14b:
            if (r22 != 0) goto L3e7
            androidx.compose.foundation.text.input.TextFieldState r2 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getTextFieldState$p(r18)
            androidx.compose.foundation.text.input.InputTransformation r3 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getInputTransformation$p(r18)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r5 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r6 = r2.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r6 = r6.getChangeTracker()
            r6.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r6 = r2.getMainBuffer$foundation_release()
            r6.commitComposition()
            java.lang.String r7 = "\t"
            androidx.compose.foundation.text.input.internal.EditCommandKt.commitText(r6, r7, r4)
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r2, r3, r4, r5)
            goto L3e6
        L173:
            if (r22 != 0) goto L19b
            androidx.compose.foundation.text.input.TextFieldState r2 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getTextFieldState$p(r18)
            androidx.compose.foundation.text.input.InputTransformation r3 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getInputTransformation$p(r18)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r5 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r6 = r2.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r6 = r6.getChangeTracker()
            r6.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r6 = r2.getMainBuffer$foundation_release()
            r6.commitComposition()
            java.lang.String r7 = "\n"
            androidx.compose.foundation.text.input.internal.EditCommandKt.commitText(r6, r7, r4)
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r2, r3, r4, r5)
            goto L3e6
        L19b:
            r23.invoke()
            goto L3e6
        L1a0:
            long r2 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 != 0) goto L1c3
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            long r10 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L1c3:
            long r2 = r1.m1254getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            int r3 = r1.getLineEndByOffset()
            long r10 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r3)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L1e8:
            long r2 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 != 0) goto L20b
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            long r10 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L20b:
            int r2 = r1.getLineStartByOffset()
            long r5 = r1.m1254getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            long r10 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r3)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L230:
            long r2 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 != 0) goto L253
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            long r10 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L253:
            long r2 = r1.m1254getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            int r3 = r1.getNextWordOffset()
            long r10 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r3)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L278:
            long r2 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 != 0) goto L29b
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            long r10 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L29b:
            int r2 = r1.getPreviousWordOffset()
            long r5 = r1.m1254getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            long r10 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r3)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L2c0:
            long r2 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 != 0) goto L2e3
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            long r10 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L2e3:
            int r2 = r1.getNextCharacterIndex()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 == r5) goto L2f5
            goto L2f6
        L2f5:
            r2 = r6
        L2f6:
            if (r2 == 0) goto L30e
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            long r5 = r1.m1254getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r3, r2)
            androidx.compose.ui.text.TextRange r6 = androidx.compose.ui.text.TextRange.m5772boximpl(r2)
        L30e:
            if (r6 == 0) goto L3e6
            long r10 = r6.m5788unboximpl()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L329:
            long r2 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 != 0) goto L34c
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            long r10 = r1.m1254getSelectiond9O1mEE()
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L34c:
            int r2 = r1.getPrecedingCharacterIndex()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 == r5) goto L35e
            goto L35f
        L35e:
            r2 = r6
        L35f:
            if (r2 == 0) goto L377
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            long r5 = r1.m1254getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r3)
            androidx.compose.ui.text.TextRange r6 = androidx.compose.ui.text.TextRange.m5772boximpl(r2)
        L377:
            if (r6 == 0) goto L3e6
            long r10 = r6.m5788unboximpl()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r8 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$getState$p(r1)
            r9 = r7
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            boolean r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldPreparedSelection.access$isFromSoftKeyboard$p(r1)
            r13 = r2 ^ 1
            r14 = 4
            r15 = 0
            r12 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.m1226replaceTextM8tDOmk$default(r8, r9, r10, r12, r13, r14, r15)
            goto L3e6
        L391:
            r1.moveCursorToEnd()
            goto L3e6
        L395:
            r1.moveCursorToHome()
            goto L3e6
        L399:
            r1.moveCursorToLineRightSide()
            goto L3e6
        L39d:
            r1.moveCursorToLineLeftSide()
            goto L3e6
        L3a1:
            r1.moveCursorToLineEnd()
            goto L3e6
        L3a5:
            r1.moveCursorToLineStart()
            goto L3e6
        L3a9:
            r1.moveCursorDownByPage()
            goto L3e6
        L3ad:
            r1.moveCursorUpByPage()
            goto L3e6
        L3b1:
            r1.moveCursorDownByLine()
            goto L3e6
        L3b5:
            r1.moveCursorUpByLine()
            goto L3e6
        L3b9:
            r1.moveCursorNextByParagraph()
            goto L3e6
        L3bd:
            r1.moveCursorPrevByParagraph()
            goto L3e6
        L3c1:
            r1.moveCursorRightByWord()
            goto L3e6
        L3c5:
            r1.moveCursorLeftByWord()
            goto L3e6
        L3c9:
            androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$2 r2 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$2.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.collapseRightOr(r2)
            goto L3e6
        L3d1:
            androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$1 r2 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler$onKeyEvent$2$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.collapseLeftOr(r2)
            goto L3e6
        L3d9:
            r20.cut()
            goto L3e6
        L3dd:
            r20.paste()
            goto L3e6
        L3e1:
            r2 = r20
            r2.copy(r3)
        L3e6:
            r3 = r4
        L3e7:
            long r4 = r1.m1254getSelectiond9O1mEE()
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r1.getInitialValue()
            long r6 = r2.m1108getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r4, r6)
            if (r2 != 0) goto L402
            long r1 = r1.m1254getSelectiond9O1mEE()
            r4 = r18
            r4.m1233selectCharsIn5zctL8(r1)
        L402:
            return r3
    }

    /* renamed from: onPreKeyEvent-MyFupTE */
    public boolean mo1134onPreKeyEventMyFupTE(android.view.KeyEvent r1, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3, androidx.compose.ui.focus.FocusManager r4, androidx.compose.ui.platform.SoftwareKeyboardController r5) {
            r0 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r2.getVisualText()
            long r4 = r2.m1108getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r4)
            if (r2 != 0) goto L19
            boolean r1 = androidx.compose.foundation.text.KeyEventHelpers_androidKt.m996cancelsTextSelectionZmokQxo(r1)
            if (r1 == 0) goto L19
            r3.deselect()
            r1 = 1
            goto L1a
        L19:
            r1 = 0
        L1a:
            return r1
    }
}
