package androidx.compose.foundation.text.selection;
/* compiled from: TextFieldSelectionManager.kt */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\r\u0010p\u001a\u00020FH\u0000¢\u0006\u0002\bqJ\u0018\u0010r\u001a\u00020F2\u0006\u0010s\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020F2\b\b\u0002\u0010w\u001a\u00020!H\u0000¢\u0006\u0002\bxJ\"\u0010y\u001a\u00020C2\u0006\u0010z\u001a\u00020_2\u0006\u0010{\u001a\u00020|H\u0002ø\u0001\u0000¢\u0006\u0004\b}\u0010~J\u000e\u0010\u007f\u001a\u00020[H\u0000¢\u0006\u0003\b\u0080\u0001J\u000f\u0010\u0081\u0001\u001a\u00020FH\u0000¢\u0006\u0003\b\u0082\u0001J\u001e\u0010\u0083\u0001\u001a\u00020F2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\fH\u0000ø\u0001\u0000¢\u0006\u0003\b\u0084\u0001J\u001a\u0010\u0085\u0001\u001a\u00020F2\t\b\u0002\u0010\u0086\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u0087\u0001J\u000f\u0010\u0088\u0001\u001a\u00020FH\u0000¢\u0006\u0003\b\u0089\u0001J\n\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0002J\"\u0010\u008c\u0001\u001a\u00020\f2\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J!\u0010\u0091\u0001\u001a\u00020\f2\u0007\u0010\u0092\u0001\u001a\u00020!H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0018\u0010\u0095\u0001\u001a\u00020[2\u0007\u0010\u0092\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u0096\u0001J\u000f\u0010\u0097\u0001\u001a\u00020FH\u0000¢\u0006\u0003\b\u0098\u0001J\u000f\u0010\u0099\u0001\u001a\u00020!H\u0000¢\u0006\u0003\b\u009a\u0001J\u000f\u0010\u009b\u0001\u001a\u00020FH\u0000¢\u0006\u0003\b\u009c\u0001J\u000f\u0010\u009d\u0001\u001a\u00020FH\u0000¢\u0006\u0003\b\u009e\u0001J\u001d\u0010\u009f\u0001\u001a\u00020F2\u0007\u0010 \u0001\u001a\u00020|H\u0000ø\u0001\u0000¢\u0006\u0005\b¡\u0001\u0010uJ\u0013\u0010¢\u0001\u001a\u00020F2\b\u0010£\u0001\u001a\u00030¤\u0001H\u0002J\u001d\u0010¥\u0001\u001a\u00020F2\u0007\u0010 \u0001\u001a\u00020|H\u0000ø\u0001\u0000¢\u0006\u0005\b¦\u0001\u0010uJ\u000f\u0010§\u0001\u001a\u00020FH\u0000¢\u0006\u0003\b¨\u0001J\u0012\u0010©\u0001\u001a\u00020F2\u0007\u0010ª\u0001\u001a\u00020!H\u0002JK\u0010«\u0001\u001a\u00020|2\u0006\u0010d\u001a\u00020C2\u0007\u0010¬\u0001\u001a\u00020\f2\u0007\u0010\u00ad\u0001\u001a\u00020!2\u0007\u0010\u0092\u0001\u001a\u00020!2\b\u0010®\u0001\u001a\u00030¯\u00012\u0007\u0010°\u0001\u001a\u00020!H\u0002ø\u0001\u0000¢\u0006\u0006\b±\u0001\u0010²\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR5\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\f8F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R/\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001a8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010\"\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u0013\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010(\u001a\u00020!2\u0006\u0010\u000b\u001a\u00020!8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u0013\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u00108\u001a\u000209X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u001a\u0010<\u001a\u00020=X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u000e\u0010B\u001a\u00020CX\u0082\u000e¢\u0006\u0002\n\u0000R&\u0010D\u001a\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020F0EX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u000e\u0010K\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010L\u001a\u0004\u0018\u00010MX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010N\u001a\u0004\u0018\u00010OX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u001c\u0010T\u001a\u0004\u0018\u00010UX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u0014\u0010Z\u001a\u00020[X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R\u0016\u0010^\u001a\u0004\u0018\u00010_8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b`\u0010aR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR+\u0010d\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020C8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bi\u0010\u0013\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\u001a\u0010j\u001a\u00020kX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006³\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "", "undoManager", "Landroidx/compose/foundation/text/UndoManager;", "(Landroidx/compose/foundation/text/UndoManager;)V", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "getClipboardManager$foundation_release", "()Landroidx/compose/ui/platform/ClipboardManager;", "setClipboardManager$foundation_release", "(Landroidx/compose/ui/platform/ClipboardManager;)V", "<set-?>", "Landroidx/compose/ui/geometry/Offset;", "currentDragPosition", "getCurrentDragPosition-_m7T9-E", "()Landroidx/compose/ui/geometry/Offset;", "setCurrentDragPosition-_kEHs6E", "(Landroidx/compose/ui/geometry/Offset;)V", "currentDragPosition$delegate", "Landroidx/compose/runtime/MutableState;", "dragBeginOffsetInText", "", "Ljava/lang/Integer;", "dragBeginPosition", "J", "dragTotalDistance", "Landroidx/compose/foundation/text/Handle;", "draggingHandle", "getDraggingHandle", "()Landroidx/compose/foundation/text/Handle;", "setDraggingHandle", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle$delegate", "", "editable", "getEditable", "()Z", "setEditable", "(Z)V", "editable$delegate", "enabled", "getEnabled", "setEnabled", "enabled$delegate", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "getFocusRequester", "()Landroidx/compose/ui/focus/FocusRequester;", "setFocusRequester", "(Landroidx/compose/ui/focus/FocusRequester;)V", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "setHapticFeedBack", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;)V", "mouseSelectionObserver", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "getMouseSelectionObserver$foundation_release", "()Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "getOffsetMapping$foundation_release", "()Landroidx/compose/ui/text/input/OffsetMapping;", "setOffsetMapping$foundation_release", "(Landroidx/compose/ui/text/input/OffsetMapping;)V", "oldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "", "getOnValueChange$foundation_release", "()Lkotlin/jvm/functions/Function1;", "setOnValueChange$foundation_release", "(Lkotlin/jvm/functions/Function1;)V", "previousRawDragOffset", "previousSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "getState$foundation_release", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "setState$foundation_release", "(Landroidx/compose/foundation/text/LegacyTextFieldState;)V", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "setTextToolbar", "(Landroidx/compose/ui/platform/TextToolbar;)V", "touchSelectionObserver", "Landroidx/compose/foundation/text/TextDragObserver;", "getTouchSelectionObserver$foundation_release", "()Landroidx/compose/foundation/text/TextDragObserver;", "transformedText", "Landroidx/compose/ui/text/AnnotatedString;", "getTransformedText$foundation_release", "()Landroidx/compose/ui/text/AnnotatedString;", "getUndoManager", "()Landroidx/compose/foundation/text/UndoManager;", "value", "getValue$foundation_release", "()Landroidx/compose/ui/text/input/TextFieldValue;", "setValue$foundation_release", "(Landroidx/compose/ui/text/input/TextFieldValue;)V", "value$delegate", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "getVisualTransformation$foundation_release", "()Landroidx/compose/ui/text/input/VisualTransformation;", "setVisualTransformation$foundation_release", "(Landroidx/compose/ui/text/input/VisualTransformation;)V", "clearPreviewHighlight", "clearPreviewHighlight$foundation_release", "contextMenuOpenAdjustment", "position", "contextMenuOpenAdjustment-k-4lQ0M", "(J)V", "copy", "cancelSelection", "copy$foundation_release", "createTextFieldValue", "annotatedString", "selection", "Landroidx/compose/ui/text/TextRange;", "createTextFieldValue-FDrldGo", "(Landroidx/compose/ui/text/AnnotatedString;J)Landroidx/compose/ui/text/input/TextFieldValue;", "cursorDragObserver", "cursorDragObserver$foundation_release", "cut", "cut$foundation_release", "deselect", "deselect-_kEHs6E$foundation_release", "enterSelectionMode", "showFloatingToolbar", "enterSelectionMode$foundation_release", "exitSelectionMode", "exitSelectionMode$foundation_release", "getContentRect", "Landroidx/compose/ui/geometry/Rect;", "getCursorPosition", "density", "Landroidx/compose/ui/unit/Density;", "getCursorPosition-tuRUvjQ$foundation_release", "(Landroidx/compose/ui/unit/Density;)J", "getHandlePosition", "isStartHandle", "getHandlePosition-tuRUvjQ$foundation_release", "(Z)J", "handleDragObserver", "handleDragObserver$foundation_release", "hideSelectionToolbar", "hideSelectionToolbar$foundation_release", "isTextChanged", "isTextChanged$foundation_release", "paste", "paste$foundation_release", "selectAll", "selectAll$foundation_release", "setDeletionPreviewHighlight", "range", "setDeletionPreviewHighlight-5zc-tL8$foundation_release", "setHandleState", "handleState", "Landroidx/compose/foundation/text/HandleState;", "setSelectionPreviewHighlight", "setSelectionPreviewHighlight-5zc-tL8$foundation_release", "showSelectionToolbar", "showSelectionToolbar$foundation_release", "updateFloatingToolbar", "show", "updateSelection", "currentPosition", "isStartOfSelection", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "isTouchBasedSelection", "updateSelection-8UEBfa8", "(Landroidx/compose/ui/text/input/TextFieldValue;JZZLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldSelectionManager {
    public static final int $stable = 8;
    private androidx.compose.ui.platform.ClipboardManager clipboardManager;
    private final androidx.compose.runtime.MutableState currentDragPosition$delegate;
    private java.lang.Integer dragBeginOffsetInText;
    private long dragBeginPosition;
    private long dragTotalDistance;
    private final androidx.compose.runtime.MutableState draggingHandle$delegate;
    private final androidx.compose.runtime.MutableState editable$delegate;
    private final androidx.compose.runtime.MutableState enabled$delegate;
    private androidx.compose.ui.focus.FocusRequester focusRequester;
    private androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack;
    private final androidx.compose.foundation.text.selection.MouseSelectionObserver mouseSelectionObserver;
    private androidx.compose.ui.text.input.OffsetMapping offsetMapping;
    private androidx.compose.ui.text.input.TextFieldValue oldValue;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> onValueChange;
    private int previousRawDragOffset;
    private androidx.compose.foundation.text.selection.SelectionLayout previousSelectionLayout;
    private androidx.compose.foundation.text.LegacyTextFieldState state;
    private androidx.compose.ui.platform.TextToolbar textToolbar;
    private final androidx.compose.foundation.text.TextDragObserver touchSelectionObserver;
    private final androidx.compose.foundation.text.UndoManager undoManager;
    private final androidx.compose.runtime.MutableState value$delegate;
    private androidx.compose.ui.text.input.VisualTransformation visualTransformation;

    static {
            return
    }

    public TextFieldSelectionManager() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public TextFieldSelectionManager(androidx.compose.foundation.text.UndoManager r8) {
            r7 = this;
            r7.<init>()
            r7.undoManager = r8
            androidx.compose.ui.text.input.OffsetMapping r8 = androidx.compose.foundation.text.ValidatingOffsetMappingKt.getValidatingEmptyOffsetMappingIdentity()
            r7.offsetMapping = r8
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$onValueChange$1 r8 = androidx.compose.foundation.text.selection.TextFieldSelectionManager$onValueChange$1.INSTANCE
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r7.onValueChange = r8
            androidx.compose.ui.text.input.TextFieldValue r8 = new androidx.compose.ui.text.input.TextFieldValue
            r5 = 7
            r6 = 0
            r1 = 0
            r2 = 0
            r4 = 0
            r0 = r8
            r0.<init>(r1, r2, r4, r5, r6)
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r8 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r8, r0, r1, r0)
            r7.value$delegate = r8
            androidx.compose.ui.text.input.VisualTransformation$Companion r8 = androidx.compose.ui.text.input.VisualTransformation.Companion
            androidx.compose.ui.text.input.VisualTransformation r8 = r8.getNone()
            r7.visualTransformation = r8
            r8 = 1
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r8, r0, r1, r0)
            r7.editable$delegate = r2
            androidx.compose.runtime.MutableState r8 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r8, r0, r1, r0)
            r7.enabled$delegate = r8
            androidx.compose.ui.geometry.Offset$Companion r8 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r8.m3615getZeroF1C5BW0()
            r7.dragBeginPosition = r2
            androidx.compose.ui.geometry.Offset$Companion r8 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r8.m3615getZeroF1C5BW0()
            r7.dragTotalDistance = r2
            androidx.compose.runtime.MutableState r8 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r7.draggingHandle$delegate = r8
            androidx.compose.runtime.MutableState r8 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r7.currentDragPosition$delegate = r8
            r8 = -1
            r7.previousRawDragOffset = r8
            androidx.compose.ui.text.input.TextFieldValue r8 = new androidx.compose.ui.text.input.TextFieldValue
            r1 = 0
            r2 = 0
            r0 = r8
            r0.<init>(r1, r2, r4, r5, r6)
            r7.oldValue = r8
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1 r8 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1
            r8.<init>(r7)
            androidx.compose.foundation.text.TextDragObserver r8 = (androidx.compose.foundation.text.TextDragObserver) r8
            r7.touchSelectionObserver = r8
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$mouseSelectionObserver$1 r8 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$mouseSelectionObserver$1
            r8.<init>(r7)
            androidx.compose.foundation.text.selection.MouseSelectionObserver r8 = (androidx.compose.foundation.text.selection.MouseSelectionObserver) r8
            r7.mouseSelectionObserver = r8
            return
    }

    public /* synthetic */ TextFieldSelectionManager(androidx.compose.foundation.text.UndoManager r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    /* renamed from: access$createTextFieldValue-FDrldGo  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.text.input.TextFieldValue m1391access$createTextFieldValueFDrldGo(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, androidx.compose.ui.text.AnnotatedString r1, long r2) {
            androidx.compose.ui.text.input.TextFieldValue r0 = r0.m1394createTextFieldValueFDrldGo(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Integer access$getDragBeginOffsetInText$p(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0) {
            java.lang.Integer r0 = r0.dragBeginOffsetInText
            return r0
    }

    public static final /* synthetic */ long access$getDragBeginPosition$p(androidx.compose.foundation.text.selection.TextFieldSelectionManager r2) {
            long r0 = r2.dragBeginPosition
            return r0
    }

    public static final /* synthetic */ long access$getDragTotalDistance$p(androidx.compose.foundation.text.selection.TextFieldSelectionManager r2) {
            long r0 = r2.dragTotalDistance
            return r0
    }

    /* renamed from: access$setCurrentDragPosition-_kEHs6E  reason: not valid java name */
    public static final /* synthetic */ void m1392access$setCurrentDragPosition_kEHs6E(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, androidx.compose.ui.geometry.Offset r1) {
            r0.m1396setCurrentDragPosition_kEHs6E(r1)
            return
    }

    public static final /* synthetic */ void access$setDragBeginOffsetInText$p(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, java.lang.Integer r1) {
            r0.dragBeginOffsetInText = r1
            return
    }

    public static final /* synthetic */ void access$setDragBeginPosition$p(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, long r1) {
            r0.dragBeginPosition = r1
            return
    }

    public static final /* synthetic */ void access$setDragTotalDistance$p(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, long r1) {
            r0.dragTotalDistance = r1
            return
    }

    public static final /* synthetic */ void access$setDraggingHandle(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, androidx.compose.foundation.text.Handle r1) {
            r0.setDraggingHandle(r1)
            return
    }

    public static final /* synthetic */ void access$setHandleState(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, androidx.compose.foundation.text.HandleState r1) {
            r0.setHandleState(r1)
            return
    }

    public static final /* synthetic */ void access$setPreviousRawDragOffset$p(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, int r1) {
            r0.previousRawDragOffset = r1
            return
    }

    public static final /* synthetic */ void access$updateFloatingToolbar(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, boolean r1) {
            r0.updateFloatingToolbar(r1)
            return
    }

    /* renamed from: access$updateSelection-8UEBfa8  reason: not valid java name */
    public static final /* synthetic */ long m1393access$updateSelection8UEBfa8(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, androidx.compose.ui.text.input.TextFieldValue r1, long r2, boolean r4, boolean r5, androidx.compose.foundation.text.selection.SelectionAdjustment r6, boolean r7) {
            long r0 = r0.m1397updateSelection8UEBfa8(r1, r2, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ void copy$foundation_release$default(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, boolean r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            r0.copy$foundation_release(r1)
            return
    }

    /* renamed from: createTextFieldValue-FDrldGo  reason: not valid java name */
    private final androidx.compose.ui.text.input.TextFieldValue m1394createTextFieldValueFDrldGo(androidx.compose.ui.text.AnnotatedString r9, long r10) {
            r8 = this;
            androidx.compose.ui.text.input.TextFieldValue r7 = new androidx.compose.ui.text.input.TextFieldValue
            r5 = 4
            r6 = 0
            r4 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r0.<init>(r1, r2, r4, r5, r6)
            return r7
    }

    /* renamed from: deselect-_kEHs6E$foundation_release$default  reason: not valid java name */
    public static /* synthetic */ void m1395deselect_kEHs6E$foundation_release$default(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, androidx.compose.ui.geometry.Offset r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.m1399deselect_kEHs6E$foundation_release(r1)
            return
    }

    public static /* synthetic */ void enterSelectionMode$foundation_release$default(androidx.compose.foundation.text.selection.TextFieldSelectionManager r0, boolean r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            r0.enterSelectionMode$foundation_release(r1)
            return
    }

    private final androidx.compose.ui.geometry.Rect getContentRect() {
            r11 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r11.state
            if (r0 == 0) goto L108
            boolean r1 = r0.isLayoutResultStale()
            if (r1 != 0) goto Lb
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L108
            androidx.compose.ui.text.input.OffsetMapping r1 = r11.offsetMapping
            androidx.compose.ui.text.input.TextFieldValue r2 = r11.getValue$foundation_release()
            long r2 = r2.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            int r1 = r1.originalToTransformed(r2)
            androidx.compose.ui.text.input.OffsetMapping r2 = r11.offsetMapping
            androidx.compose.ui.text.input.TextFieldValue r3 = r11.getValue$foundation_release()
            long r3 = r3.m6031getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
            int r2 = r2.originalToTransformed(r3)
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r11.state
            if (r3 == 0) goto L46
            androidx.compose.ui.layout.LayoutCoordinates r3 = r3.getLayoutCoordinates()
            if (r3 == 0) goto L46
            r4 = 1
            long r4 = r11.m1402getHandlePositiontuRUvjQ$foundation_release(r4)
            long r3 = r3.mo5186localToRootMKHz9U(r4)
            goto L4c
        L46:
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r3.m3615getZeroF1C5BW0()
        L4c:
            androidx.compose.foundation.text.LegacyTextFieldState r5 = r11.state
            if (r5 == 0) goto L60
            androidx.compose.ui.layout.LayoutCoordinates r5 = r5.getLayoutCoordinates()
            if (r5 == 0) goto L60
            r6 = 0
            long r6 = r11.m1402getHandlePositiontuRUvjQ$foundation_release(r6)
            long r5 = r5.mo5186localToRootMKHz9U(r6)
            goto L66
        L60:
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3615getZeroF1C5BW0()
        L66:
            androidx.compose.foundation.text.LegacyTextFieldState r7 = r11.state
            r8 = 0
            if (r7 == 0) goto L96
            androidx.compose.ui.layout.LayoutCoordinates r7 = r7.getLayoutCoordinates()
            if (r7 == 0) goto L96
            androidx.compose.foundation.text.TextLayoutResultProxy r9 = r0.getLayoutResult()
            if (r9 == 0) goto L88
            androidx.compose.ui.text.TextLayoutResult r9 = r9.getValue()
            if (r9 == 0) goto L88
            androidx.compose.ui.geometry.Rect r1 = r9.getCursorRect(r1)
            if (r1 == 0) goto L88
            float r1 = r1.getTop()
            goto L89
        L88:
            r1 = r8
        L89:
            long r9 = androidx.compose.ui.geometry.OffsetKt.Offset(r8, r1)
            long r9 = r7.mo5186localToRootMKHz9U(r9)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r9)
            goto L97
        L96:
            r1 = r8
        L97:
            androidx.compose.foundation.text.LegacyTextFieldState r7 = r11.state
            if (r7 == 0) goto Lc5
            androidx.compose.ui.layout.LayoutCoordinates r7 = r7.getLayoutCoordinates()
            if (r7 == 0) goto Lc5
            androidx.compose.foundation.text.TextLayoutResultProxy r9 = r0.getLayoutResult()
            if (r9 == 0) goto Lb8
            androidx.compose.ui.text.TextLayoutResult r9 = r9.getValue()
            if (r9 == 0) goto Lb8
            androidx.compose.ui.geometry.Rect r2 = r9.getCursorRect(r2)
            if (r2 == 0) goto Lb8
            float r2 = r2.getTop()
            goto Lb9
        Lb8:
            r2 = r8
        Lb9:
            long r8 = androidx.compose.ui.geometry.OffsetKt.Offset(r8, r2)
            long r7 = r7.mo5186localToRootMKHz9U(r8)
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
        Lc5:
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r2 = java.lang.Math.min(r2, r7)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r7 = java.lang.Math.max(r7, r9)
            float r1 = java.lang.Math.min(r1, r8)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r3 = java.lang.Math.max(r3, r4)
            r4 = 25
            float r4 = (float) r4
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.foundation.text.TextDelegate r0 = r0.getTextDelegate()
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getDensity()
            float r4 = r4 * r0
            float r3 = r3 + r4
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            r0.<init>(r2, r1, r7, r3)
            return r0
        L108:
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            return r0
    }

    /* renamed from: setCurrentDragPosition-_kEHs6E  reason: not valid java name */
    private final void m1396setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentDragPosition$delegate
            r0.setValue(r2)
            return
    }

    private final void setDraggingHandle(androidx.compose.foundation.text.Handle r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.draggingHandle$delegate
            r0.setValue(r2)
            return
    }

    private final void setHandleState(androidx.compose.foundation.text.HandleState r3) {
            r2 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r2.state
            if (r0 == 0) goto L10
            androidx.compose.foundation.text.HandleState r1 = r0.getHandleState()
            if (r1 != r3) goto Lb
            r0 = 0
        Lb:
            if (r0 == 0) goto L10
            r0.setHandleState(r3)
        L10:
            return
    }

    private final void updateFloatingToolbar(boolean r2) {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.state
            if (r0 != 0) goto L5
            goto L8
        L5:
            r0.setShowFloatingToolbar(r2)
        L8:
            if (r2 == 0) goto Le
            r1.showSelectionToolbar$foundation_release()
            goto L11
        Le:
            r1.hideSelectionToolbar$foundation_release()
        L11:
            return
    }

    /* renamed from: updateSelection-8UEBfa8  reason: not valid java name */
    private final long m1397updateSelection8UEBfa8(androidx.compose.ui.text.input.TextFieldValue r14, long r15, boolean r17, boolean r18, androidx.compose.foundation.text.selection.SelectionAdjustment r19, boolean r20) {
            r13 = this;
            r0 = r13
            r9 = r20
            androidx.compose.foundation.text.LegacyTextFieldState r1 = r0.state
            if (r1 == 0) goto L165
            androidx.compose.foundation.text.TextLayoutResultProxy r1 = r1.getLayoutResult()
            if (r1 != 0) goto Lf
            goto L165
        Lf:
            androidx.compose.ui.text.input.OffsetMapping r2 = r0.offsetMapping
            long r3 = r14.m6031getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
            int r2 = r2.originalToTransformed(r3)
            androidx.compose.ui.text.input.OffsetMapping r3 = r0.offsetMapping
            long r4 = r14.m6031getSelectiond9O1mEE()
            int r4 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            int r3 = r3.originalToTransformed(r4)
            long r5 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r3)
            r10 = 0
            r2 = r15
            int r11 = r1.m1091getOffsetForPosition3MmeM6k(r2, r10)
            if (r18 != 0) goto L3f
            if (r17 == 0) goto L3a
            goto L3f
        L3a:
            int r2 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            goto L40
        L3f:
            r2 = r11
        L40:
            if (r18 == 0) goto L4a
            if (r17 == 0) goto L45
            goto L4a
        L45:
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            goto L4b
        L4a:
            r3 = r11
        L4b:
            androidx.compose.foundation.text.selection.SelectionLayout r12 = r0.previousSelectionLayout
            r4 = -1
            if (r17 != 0) goto L58
            if (r12 == 0) goto L58
            int r7 = r0.previousRawDragOffset
            if (r7 != r4) goto L57
            goto L58
        L57:
            r4 = r7
        L58:
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getValue()
            r7 = r17
            r8 = r18
            androidx.compose.foundation.text.selection.SelectionLayout r1 = androidx.compose.foundation.text.selection.SelectionLayoutKt.m1346getTextFieldSelectionLayoutRcvTLA(r1, r2, r3, r4, r5, r7, r8)
            boolean r2 = r1.shouldRecomputeSelection(r12)
            if (r2 != 0) goto L6f
            long r1 = r14.m6031getSelectiond9O1mEE()
            return r1
        L6f:
            r0.previousSelectionLayout = r1
            r0.previousRawDragOffset = r11
            r2 = r19
            androidx.compose.foundation.text.selection.Selection r1 = r2.adjust(r1)
            androidx.compose.ui.text.input.OffsetMapping r2 = r0.offsetMapping
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r1.getStart()
            int r3 = r3.getOffset()
            int r2 = r2.transformedToOriginal(r3)
            androidx.compose.ui.text.input.OffsetMapping r3 = r0.offsetMapping
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r1.getEnd()
            int r1 = r1.getOffset()
            int r1 = r3.transformedToOriginal(r1)
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r1)
            long r3 = r14.m6031getSelectiond9O1mEE()
            boolean r3 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r1, r3)
            if (r3 == 0) goto La8
            long r1 = r14.m6031getSelectiond9O1mEE()
            return r1
        La8:
            boolean r3 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r1)
            long r4 = r14.m6031getSelectiond9O1mEE()
            boolean r4 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r4)
            r5 = 1
            if (r3 == r4) goto Lcf
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
            int r4 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            long r3 = androidx.compose.ui.text.TextRangeKt.TextRange(r3, r4)
            long r6 = r14.m6031getSelectiond9O1mEE()
            boolean r3 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r3, r6)
            if (r3 == 0) goto Lcf
            r3 = r5
            goto Ld0
        Lcf:
            r3 = r10
        Ld0:
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r4 == 0) goto Le2
            long r6 = r14.m6031getSelectiond9O1mEE()
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r6)
            if (r4 == 0) goto Le2
            r4 = r5
            goto Le3
        Le2:
            r4 = r10
        Le3:
            if (r9 == 0) goto L102
            java.lang.String r6 = r14.getText()
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            int r6 = r6.length()
            if (r6 <= 0) goto L102
            if (r3 != 0) goto L102
            if (r4 != 0) goto L102
            androidx.compose.ui.hapticfeedback.HapticFeedback r3 = r0.hapticFeedBack
            if (r3 == 0) goto L102
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r4 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r4 = r4.m4576getTextHandleMove5zf0vsI()
            r3.mo4567performHapticFeedbackCdsT49E(r4)
        L102:
            androidx.compose.ui.text.AnnotatedString r3 = r14.getAnnotatedString()
            androidx.compose.ui.text.input.TextFieldValue r3 = r13.m1394createTextFieldValueFDrldGo(r3, r1)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r4 = r0.onValueChange
            r4.invoke(r3)
            if (r9 != 0) goto L119
            boolean r3 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            r3 = r3 ^ r5
            r13.updateFloatingToolbar(r3)
        L119:
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r0.state
            if (r3 != 0) goto L11e
            goto L121
        L11e:
            r3.setInTouchMode(r9)
        L121:
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r0.state
            if (r3 != 0) goto L126
            goto L138
        L126:
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r4 != 0) goto L134
            boolean r4 = androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(r13, r5)
            if (r4 == 0) goto L134
            r4 = r5
            goto L135
        L134:
            r4 = r10
        L135:
            r3.setShowSelectionHandleStart(r4)
        L138:
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r0.state
            if (r3 != 0) goto L13d
            goto L14f
        L13d:
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r4 != 0) goto L14b
            boolean r4 = androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(r13, r10)
            if (r4 == 0) goto L14b
            r4 = r5
            goto L14c
        L14b:
            r4 = r10
        L14c:
            r3.setShowSelectionHandleEnd(r4)
        L14f:
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r0.state
            if (r3 != 0) goto L154
            goto L164
        L154:
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r4 == 0) goto L161
            boolean r4 = androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt.isSelectionHandleInVisibleBound(r13, r5)
            if (r4 == 0) goto L161
            r10 = r5
        L161:
            r3.setShowCursorHandle(r10)
        L164:
            return r1
        L165:
            androidx.compose.ui.text.TextRange$Companion r1 = androidx.compose.ui.text.TextRange.Companion
            long r1 = r1.m5789getZerod9O1mEE()
            return r1
    }

    public final void clearPreviewHighlight$foundation_release() {
            r3 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r3.state
            if (r0 != 0) goto L5
            goto Le
        L5:
            androidx.compose.ui.text.TextRange$Companion r1 = androidx.compose.ui.text.TextRange.Companion
            long r1 = r1.m5789getZerod9O1mEE()
            r0.m1018setDeletionPreviewHighlightRange5zctL8(r1)
        Le:
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r3.state
            if (r0 != 0) goto L13
            goto L1c
        L13:
            androidx.compose.ui.text.TextRange$Companion r1 = androidx.compose.ui.text.TextRange.Companion
            long r1 = r1.m5789getZerod9O1mEE()
            r0.m1021setSelectionPreviewHighlightRange5zctL8(r1)
        L1c:
            return
    }

    /* renamed from: contextMenuOpenAdjustment-k-4lQ0M  reason: not valid java name */
    public final void m1398contextMenuOpenAdjustmentk4lQ0M(long r10) {
            r9 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r9.state
            if (r0 == 0) goto L35
            androidx.compose.foundation.text.TextLayoutResultProxy r1 = r0.getLayoutResult()
            if (r1 == 0) goto L35
            r5 = 2
            r6 = 0
            r4 = 0
            r2 = r10
            int r0 = androidx.compose.foundation.text.TextLayoutResultProxy.m1090getOffsetForPosition3MmeM6k$default(r1, r2, r4, r5, r6)
            androidx.compose.ui.text.input.TextFieldValue r1 = r9.getValue$foundation_release()
            long r1 = r1.m6031getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5775containsimpl(r1, r0)
            if (r0 != 0) goto L35
            r0 = -1
            r9.previousRawDragOffset = r0
            androidx.compose.ui.text.input.TextFieldValue r2 = r9.getValue$foundation_release()
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r7 = r0.getWord()
            r8 = 0
            r5 = 1
            r6 = 0
            r1 = r9
            r3 = r10
            r1.m1397updateSelection8UEBfa8(r2, r3, r5, r6, r7, r8)
        L35:
            return
    }

    public final void copy$foundation_release(boolean r4) {
            r3 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r3.getValue$foundation_release()
            long r0 = r0.m6031getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto Lf
            return
        Lf:
            androidx.compose.ui.platform.ClipboardManager r0 = r3.clipboardManager
            if (r0 == 0) goto L1e
            androidx.compose.ui.text.input.TextFieldValue r1 = r3.getValue$foundation_release()
            androidx.compose.ui.text.AnnotatedString r1 = androidx.compose.ui.text.input.TextFieldValueKt.getSelectedText(r1)
            r0.setText(r1)
        L1e:
            if (r4 != 0) goto L21
            return
        L21:
            androidx.compose.ui.text.input.TextFieldValue r4 = r3.getValue$foundation_release()
            long r0 = r4.m6031getSelectiond9O1mEE()
            int r4 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            androidx.compose.ui.text.input.TextFieldValue r0 = r3.getValue$foundation_release()
            androidx.compose.ui.text.AnnotatedString r0 = r0.getAnnotatedString()
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r4, r4)
            androidx.compose.ui.text.input.TextFieldValue r4 = r3.m1394createTextFieldValueFDrldGo(r0, r1)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r0 = r3.onValueChange
            r0.invoke(r4)
            androidx.compose.foundation.text.HandleState r4 = androidx.compose.foundation.text.HandleState.None
            r3.setHandleState(r4)
            return
    }

    public final androidx.compose.foundation.text.TextDragObserver cursorDragObserver$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$cursorDragObserver$1
            r0.<init>(r1)
            androidx.compose.foundation.text.TextDragObserver r0 = (androidx.compose.foundation.text.TextDragObserver) r0
            return r0
    }

    public final void cut$foundation_release() {
            r3 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r3.getValue$foundation_release()
            long r0 = r0.m6031getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 == 0) goto Lf
            return
        Lf:
            androidx.compose.ui.platform.ClipboardManager r0 = r3.clipboardManager
            if (r0 == 0) goto L1e
            androidx.compose.ui.text.input.TextFieldValue r1 = r3.getValue$foundation_release()
            androidx.compose.ui.text.AnnotatedString r1 = androidx.compose.ui.text.input.TextFieldValueKt.getSelectedText(r1)
            r0.setText(r1)
        L1e:
            androidx.compose.ui.text.input.TextFieldValue r0 = r3.getValue$foundation_release()
            androidx.compose.ui.text.input.TextFieldValue r1 = r3.getValue$foundation_release()
            java.lang.String r1 = r1.getText()
            int r1 = r1.length()
            androidx.compose.ui.text.AnnotatedString r0 = androidx.compose.ui.text.input.TextFieldValueKt.getTextBeforeSelection(r0, r1)
            androidx.compose.ui.text.input.TextFieldValue r1 = r3.getValue$foundation_release()
            androidx.compose.ui.text.input.TextFieldValue r2 = r3.getValue$foundation_release()
            java.lang.String r2 = r2.getText()
            int r2 = r2.length()
            androidx.compose.ui.text.AnnotatedString r1 = androidx.compose.ui.text.input.TextFieldValueKt.getTextAfterSelection(r1, r2)
            androidx.compose.ui.text.AnnotatedString r0 = r0.plus(r1)
            androidx.compose.ui.text.input.TextFieldValue r1 = r3.getValue$foundation_release()
            long r1 = r1.m6031getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r1, r1)
            androidx.compose.ui.text.input.TextFieldValue r0 = r3.m1394createTextFieldValueFDrldGo(r0, r1)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r1 = r3.onValueChange
            r1.invoke(r0)
            androidx.compose.foundation.text.HandleState r0 = androidx.compose.foundation.text.HandleState.None
            r3.setHandleState(r0)
            androidx.compose.foundation.text.UndoManager r0 = r3.undoManager
            if (r0 == 0) goto L6f
            r0.forceNextSnapshot()
        L6f:
            return
    }

    /* renamed from: deselect-_kEHs6E$foundation_release  reason: not valid java name */
    public final void m1399deselect_kEHs6E$foundation_release(androidx.compose.ui.geometry.Offset r9) {
            r8 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r8.getValue$foundation_release()
            long r0 = r0.m6031getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 != 0) goto L50
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r8.state
            if (r0 == 0) goto L17
            androidx.compose.foundation.text.TextLayoutResultProxy r0 = r0.getLayoutResult()
            goto L18
        L17:
            r0 = 0
        L18:
            r1 = r0
            if (r9 == 0) goto L2f
            if (r1 == 0) goto L2f
            androidx.compose.ui.text.input.OffsetMapping r0 = r8.offsetMapping
            long r2 = r9.m3609unboximpl()
            r5 = 2
            r6 = 0
            r4 = 0
            int r1 = androidx.compose.foundation.text.TextLayoutResultProxy.m1090getOffsetForPosition3MmeM6k$default(r1, r2, r4, r5, r6)
            int r0 = r0.transformedToOriginal(r1)
            goto L3b
        L2f:
            androidx.compose.ui.text.input.TextFieldValue r0 = r8.getValue$foundation_release()
            long r0 = r0.m6031getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
        L3b:
            androidx.compose.ui.text.input.TextFieldValue r1 = r8.getValue$foundation_release()
            long r3 = androidx.compose.ui.text.TextRangeKt.TextRange(r0)
            r6 = 5
            r7 = 0
            r2 = 0
            r5 = 0
            androidx.compose.ui.text.input.TextFieldValue r0 = androidx.compose.ui.text.input.TextFieldValue.m6026copy3r_uNRQ$default(r1, r2, r3, r5, r6, r7)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r1 = r8.onValueChange
            r1.invoke(r0)
        L50:
            if (r9 == 0) goto L65
            androidx.compose.ui.text.input.TextFieldValue r9 = r8.getValue$foundation_release()
            java.lang.String r9 = r9.getText()
            java.lang.CharSequence r9 = (java.lang.CharSequence) r9
            int r9 = r9.length()
            if (r9 <= 0) goto L65
            androidx.compose.foundation.text.HandleState r9 = androidx.compose.foundation.text.HandleState.Cursor
            goto L67
        L65:
            androidx.compose.foundation.text.HandleState r9 = androidx.compose.foundation.text.HandleState.None
        L67:
            r8.setHandleState(r9)
            r9 = 0
            r8.updateFloatingToolbar(r9)
            return
    }

    public final void enterSelectionMode$foundation_release(boolean r2) {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.state
            if (r0 == 0) goto L11
            boolean r0 = r0.getHasFocus()
            if (r0 != 0) goto L11
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            if (r0 == 0) goto L11
            r0.requestFocus()
        L11:
            androidx.compose.ui.text.input.TextFieldValue r0 = r1.getValue$foundation_release()
            r1.oldValue = r0
            r1.updateFloatingToolbar(r2)
            androidx.compose.foundation.text.HandleState r2 = androidx.compose.foundation.text.HandleState.Selection
            r1.setHandleState(r2)
            return
    }

    public final void exitSelectionMode$foundation_release() {
            r1 = this;
            r0 = 0
            r1.updateFloatingToolbar(r0)
            androidx.compose.foundation.text.HandleState r0 = androidx.compose.foundation.text.HandleState.None
            r1.setHandleState(r0)
            return
    }

    public final androidx.compose.ui.platform.ClipboardManager getClipboardManager$foundation_release() {
            r1 = this;
            androidx.compose.ui.platform.ClipboardManager r0 = r1.clipboardManager
            return r0
    }

    /* renamed from: getCurrentDragPosition-_m7T9-E  reason: not valid java name */
    public final androidx.compose.ui.geometry.Offset m1400getCurrentDragPosition_m7T9E() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentDragPosition$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            return r0
    }

    /* renamed from: getCursorPosition-tuRUvjQ$foundation_release  reason: not valid java name */
    public final long m1401getCursorPositiontuRUvjQ$foundation_release(androidx.compose.ui.unit.Density r5) {
            r4 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r4.offsetMapping
            androidx.compose.ui.text.input.TextFieldValue r1 = r4.getValue$foundation_release()
            long r1 = r1.m6031getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            int r0 = r0.originalToTransformed(r1)
            androidx.compose.foundation.text.LegacyTextFieldState r1 = r4.state
            if (r1 == 0) goto L1b
            androidx.compose.foundation.text.TextLayoutResultProxy r1 = r1.getLayoutResult()
            goto L1c
        L1b:
            r1 = 0
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getValue()
            androidx.compose.ui.text.TextLayoutInput r2 = r1.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r2 = r2.getText()
            int r2 = r2.length()
            r3 = 0
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r3, r2)
            androidx.compose.ui.geometry.Rect r0 = r1.getCursorRect(r0)
            float r1 = r0.getLeft()
            float r2 = androidx.compose.foundation.text.TextFieldCursorKt.getDefaultCursorThickness()
            float r5 = r5.mo373toPx0680j_4(r2)
            r2 = 2
            float r2 = (float) r2
            float r5 = r5 / r2
            float r1 = r1 + r5
            float r5 = r0.getBottom()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r5)
            return r0
    }

    public final androidx.compose.foundation.text.Handle getDraggingHandle() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.draggingHandle$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.Handle r0 = (androidx.compose.foundation.text.Handle) r0
            return r0
    }

    public final boolean getEditable() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.editable$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean getEnabled() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.enabled$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getFocusRequester() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            return r0
    }

    /* renamed from: getHandlePosition-tuRUvjQ$foundation_release  reason: not valid java name */
    public final long m1402getHandlePositiontuRUvjQ$foundation_release(boolean r5) {
            r4 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r4.state
            if (r0 == 0) goto L65
            androidx.compose.foundation.text.TextLayoutResultProxy r0 = r0.getLayoutResult()
            if (r0 == 0) goto L65
            androidx.compose.ui.text.TextLayoutResult r0 = r0.getValue()
            if (r0 != 0) goto L11
            goto L65
        L11:
            androidx.compose.ui.text.AnnotatedString r1 = r4.getTransformedText$foundation_release()
            if (r1 != 0) goto L1e
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r5.m3614getUnspecifiedF1C5BW0()
            return r0
        L1e:
            androidx.compose.ui.text.TextLayoutInput r2 = r0.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r2 = r2.getText()
            java.lang.String r2 = r2.getText()
            java.lang.String r1 = r1.getText()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3b
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r5.m3614getUnspecifiedF1C5BW0()
            return r0
        L3b:
            androidx.compose.ui.text.input.TextFieldValue r1 = r4.getValue$foundation_release()
            long r1 = r1.m6031getSelectiond9O1mEE()
            if (r5 == 0) goto L4a
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            goto L4e
        L4a:
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
        L4e:
            androidx.compose.ui.text.input.OffsetMapping r2 = r4.offsetMapping
            int r1 = r2.originalToTransformed(r1)
            androidx.compose.ui.text.input.TextFieldValue r2 = r4.getValue$foundation_release()
            long r2 = r2.m6031getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r2)
            long r0 = androidx.compose.foundation.text.selection.TextSelectionDelegateKt.getSelectionHandleCoordinates(r0, r1, r5, r2)
            return r0
        L65:
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r5.m3614getUnspecifiedF1C5BW0()
            return r0
    }

    public final androidx.compose.ui.hapticfeedback.HapticFeedback getHapticFeedBack() {
            r1 = this;
            androidx.compose.ui.hapticfeedback.HapticFeedback r0 = r1.hapticFeedBack
            return r0
    }

    public final androidx.compose.foundation.text.selection.MouseSelectionObserver getMouseSelectionObserver$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.selection.MouseSelectionObserver r0 = r1.mouseSelectionObserver
            return r0
    }

    public final androidx.compose.ui.text.input.OffsetMapping getOffsetMapping$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.input.OffsetMapping r0 = r1.offsetMapping
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> getOnValueChange$foundation_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r0 = r1.onValueChange
            return r0
    }

    public final androidx.compose.foundation.text.LegacyTextFieldState getState$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.state
            return r0
    }

    public final androidx.compose.ui.platform.TextToolbar getTextToolbar() {
            r1 = this;
            androidx.compose.ui.platform.TextToolbar r0 = r1.textToolbar
            return r0
    }

    public final androidx.compose.foundation.text.TextDragObserver getTouchSelectionObserver$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.TextDragObserver r0 = r1.touchSelectionObserver
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getTransformedText$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.state
            if (r0 == 0) goto Lf
            androidx.compose.foundation.text.TextDelegate r0 = r0.getTextDelegate()
            if (r0 == 0) goto Lf
            androidx.compose.ui.text.AnnotatedString r0 = r0.getText()
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }

    public final androidx.compose.foundation.text.UndoManager getUndoManager() {
            r1 = this;
            androidx.compose.foundation.text.UndoManager r0 = r1.undoManager
            return r0
    }

    public final androidx.compose.ui.text.input.TextFieldValue getValue$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.input.TextFieldValue r0 = (androidx.compose.ui.text.input.TextFieldValue) r0
            return r0
    }

    public final androidx.compose.ui.text.input.VisualTransformation getVisualTransformation$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.input.VisualTransformation r0 = r1.visualTransformation
            return r0
    }

    public final androidx.compose.foundation.text.TextDragObserver handleDragObserver$foundation_release(boolean r2) {
            r1 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.TextDragObserver r0 = (androidx.compose.foundation.text.TextDragObserver) r0
            return r0
    }

    public final void hideSelectionToolbar$foundation_release() {
            r2 = this;
            androidx.compose.ui.platform.TextToolbar r0 = r2.textToolbar
            if (r0 == 0) goto L9
            androidx.compose.ui.platform.TextToolbarStatus r0 = r0.getStatus()
            goto La
        L9:
            r0 = 0
        La:
            androidx.compose.ui.platform.TextToolbarStatus r1 = androidx.compose.ui.platform.TextToolbarStatus.Shown
            if (r0 != r1) goto L15
            androidx.compose.ui.platform.TextToolbar r0 = r2.textToolbar
            if (r0 == 0) goto L15
            r0.hide()
        L15:
            return
    }

    public final boolean isTextChanged$foundation_release() {
            r2 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r2.oldValue
            java.lang.String r0 = r0.getText()
            androidx.compose.ui.text.input.TextFieldValue r1 = r2.getValue$foundation_release()
            java.lang.String r1 = r1.getText()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r0 = r0 ^ 1
            return r0
    }

    public final void paste$foundation_release() {
            r4 = this;
            androidx.compose.ui.platform.ClipboardManager r0 = r4.clipboardManager
            if (r0 == 0) goto L65
            androidx.compose.ui.text.AnnotatedString r0 = r0.getText()
            if (r0 != 0) goto Lb
            goto L65
        Lb:
            androidx.compose.ui.text.input.TextFieldValue r1 = r4.getValue$foundation_release()
            androidx.compose.ui.text.input.TextFieldValue r2 = r4.getValue$foundation_release()
            java.lang.String r2 = r2.getText()
            int r2 = r2.length()
            androidx.compose.ui.text.AnnotatedString r1 = androidx.compose.ui.text.input.TextFieldValueKt.getTextBeforeSelection(r1, r2)
            androidx.compose.ui.text.AnnotatedString r1 = r1.plus(r0)
            androidx.compose.ui.text.input.TextFieldValue r2 = r4.getValue$foundation_release()
            androidx.compose.ui.text.input.TextFieldValue r3 = r4.getValue$foundation_release()
            java.lang.String r3 = r3.getText()
            int r3 = r3.length()
            androidx.compose.ui.text.AnnotatedString r2 = androidx.compose.ui.text.input.TextFieldValueKt.getTextAfterSelection(r2, r3)
            androidx.compose.ui.text.AnnotatedString r1 = r1.plus(r2)
            androidx.compose.ui.text.input.TextFieldValue r2 = r4.getValue$foundation_release()
            long r2 = r2.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
            int r0 = r0.length()
            int r2 = r2 + r0
            long r2 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r2)
            androidx.compose.ui.text.input.TextFieldValue r0 = r4.m1394createTextFieldValueFDrldGo(r1, r2)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r1 = r4.onValueChange
            r1.invoke(r0)
            androidx.compose.foundation.text.HandleState r0 = androidx.compose.foundation.text.HandleState.None
            r4.setHandleState(r0)
            androidx.compose.foundation.text.UndoManager r0 = r4.undoManager
            if (r0 == 0) goto L65
            r0.forceNextSnapshot()
        L65:
            return
    }

    public final void selectAll$foundation_release() {
            r9 = this;
            androidx.compose.ui.text.input.TextFieldValue r0 = r9.getValue$foundation_release()
            androidx.compose.ui.text.AnnotatedString r0 = r0.getAnnotatedString()
            androidx.compose.ui.text.input.TextFieldValue r1 = r9.getValue$foundation_release()
            java.lang.String r1 = r1.getText()
            int r1 = r1.length()
            r2 = 0
            long r1 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r1)
            androidx.compose.ui.text.input.TextFieldValue r0 = r9.m1394createTextFieldValueFDrldGo(r0, r1)
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r1 = r9.onValueChange
            r1.invoke(r0)
            androidx.compose.ui.text.input.TextFieldValue r2 = r9.oldValue
            long r4 = r0.m6031getSelectiond9O1mEE()
            r7 = 5
            r8 = 0
            r3 = 0
            r6 = 0
            androidx.compose.ui.text.input.TextFieldValue r0 = androidx.compose.ui.text.input.TextFieldValue.m6026copy3r_uNRQ$default(r2, r3, r4, r6, r7, r8)
            r9.oldValue = r0
            r0 = 1
            r9.enterSelectionMode$foundation_release(r0)
            return
    }

    public final void setClipboardManager$foundation_release(androidx.compose.ui.platform.ClipboardManager r1) {
            r0 = this;
            r0.clipboardManager = r1
            return
    }

    /* renamed from: setDeletionPreviewHighlight-5zc-tL8$foundation_release  reason: not valid java name */
    public final void m1403setDeletionPreviewHighlight5zctL8$foundation_release(long r4) {
            r3 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r3.state
            if (r0 != 0) goto L5
            goto L8
        L5:
            r0.m1018setDeletionPreviewHighlightRange5zctL8(r4)
        L8:
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r3.state
            if (r0 != 0) goto Ld
            goto L16
        Ld:
            androidx.compose.ui.text.TextRange$Companion r1 = androidx.compose.ui.text.TextRange.Companion
            long r1 = r1.m5789getZerod9O1mEE()
            r0.m1021setSelectionPreviewHighlightRange5zctL8(r1)
        L16:
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r4)
            if (r4 != 0) goto L1f
            r3.exitSelectionMode$foundation_release()
        L1f:
            return
    }

    public final void setEditable(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.editable$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setEnabled(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.enabled$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setFocusRequester(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.focusRequester = r1
            return
    }

    public final void setHapticFeedBack(androidx.compose.ui.hapticfeedback.HapticFeedback r1) {
            r0 = this;
            r0.hapticFeedBack = r1
            return
    }

    public final void setOffsetMapping$foundation_release(androidx.compose.ui.text.input.OffsetMapping r1) {
            r0 = this;
            r0.offsetMapping = r1
            return
    }

    public final void setOnValueChange$foundation_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r1) {
            r0 = this;
            r0.onValueChange = r1
            return
    }

    /* renamed from: setSelectionPreviewHighlight-5zc-tL8$foundation_release  reason: not valid java name */
    public final void m1404setSelectionPreviewHighlight5zctL8$foundation_release(long r4) {
            r3 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r3.state
            if (r0 != 0) goto L5
            goto L8
        L5:
            r0.m1021setSelectionPreviewHighlightRange5zctL8(r4)
        L8:
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r3.state
            if (r0 != 0) goto Ld
            goto L16
        Ld:
            androidx.compose.ui.text.TextRange$Companion r1 = androidx.compose.ui.text.TextRange.Companion
            long r1 = r1.m5789getZerod9O1mEE()
            r0.m1018setDeletionPreviewHighlightRange5zctL8(r1)
        L16:
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r4)
            if (r4 != 0) goto L1f
            r3.exitSelectionMode$foundation_release()
        L1f:
            return
    }

    public final void setState$foundation_release(androidx.compose.foundation.text.LegacyTextFieldState r1) {
            r0 = this;
            r0.state = r1
            return
    }

    public final void setTextToolbar(androidx.compose.ui.platform.TextToolbar r1) {
            r0 = this;
            r0.textToolbar = r1
            return
    }

    public final void setValue$foundation_release(androidx.compose.ui.text.input.TextFieldValue r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            r0.setValue(r2)
            return
    }

    public final void setVisualTransformation$foundation_release(androidx.compose.ui.text.input.VisualTransformation r1) {
            r0 = this;
            r0.visualTransformation = r1
            return
    }

    public final void showSelectionToolbar$foundation_release() {
            r9 = this;
            boolean r0 = r9.getEnabled()
            if (r0 == 0) goto L9a
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r9.state
            if (r0 == 0) goto L12
            boolean r0 = r0.isInTouchMode()
            if (r0 != 0) goto L12
            goto L9a
        L12:
            androidx.compose.ui.text.input.VisualTransformation r0 = r9.visualTransformation
            boolean r0 = r0 instanceof androidx.compose.ui.text.input.PasswordVisualTransformation
            androidx.compose.ui.text.input.TextFieldValue r1 = r9.getValue$foundation_release()
            long r1 = r1.m6031getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            r2 = 0
            if (r1 != 0) goto L30
            if (r0 != 0) goto L30
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1 r1 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1
            r1.<init>(r9)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r5 = r1
            goto L31
        L30:
            r5 = r2
        L31:
            androidx.compose.ui.text.input.TextFieldValue r1 = r9.getValue$foundation_release()
            long r3 = r1.m6031getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
            if (r1 != 0) goto L50
            boolean r1 = r9.getEditable()
            if (r1 == 0) goto L50
            if (r0 != 0) goto L50
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1
            r0.<init>(r9)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r7 = r0
            goto L51
        L50:
            r7 = r2
        L51:
            boolean r0 = r9.getEditable()
            if (r0 == 0) goto L6b
            androidx.compose.ui.platform.ClipboardManager r0 = r9.clipboardManager
            if (r0 == 0) goto L6b
            boolean r0 = r0.hasText()
            r1 = 1
            if (r0 != r1) goto L6b
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1
            r0.<init>(r9)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r6 = r0
            goto L6c
        L6b:
            r6 = r2
        L6c:
            androidx.compose.ui.text.input.TextFieldValue r0 = r9.getValue$foundation_release()
            long r0 = r0.m6031getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r0)
            androidx.compose.ui.text.input.TextFieldValue r1 = r9.getValue$foundation_release()
            java.lang.String r1 = r1.getText()
            int r1 = r1.length()
            if (r0 == r1) goto L8e
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1
            r0.<init>(r9)
            r2 = r0
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
        L8e:
            r8 = r2
            androidx.compose.ui.platform.TextToolbar r3 = r9.textToolbar
            if (r3 == 0) goto L9a
            androidx.compose.ui.geometry.Rect r4 = r9.getContentRect()
            r3.showMenu(r4, r5, r6, r7, r8)
        L9a:
            return
    }
}
