package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextFieldSelectionState.kt */
@kotlin.Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001:\u0006«\u0001¬\u0001\u00ad\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0002\u0010\rJ\u0006\u0010W\u001a\u00020\tJ\u0006\u0010X\u001a\u00020\tJ\u0006\u0010Y\u001a\u00020\tJ\u0006\u0010Z\u001a\u00020\tJ\u0006\u0010[\u001a\u00020\\J\u0010\u0010]\u001a\u00020\\2\b\b\u0002\u0010^\u001a\u00020\tJ\u0006\u0010_\u001a\u00020\\J\u0006\u0010`\u001a\u00020\\J\u0006\u0010a\u001a\u00020\\J\b\u0010b\u001a\u00020cH\u0002J\u0015\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020\tH\u0000¢\u0006\u0002\bgJ\u0006\u0010h\u001a\u00020cJ\u001d\u0010i\u001a\u00020\u00112\u0006\u0010j\u001a\u00020\tH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bk\u0010lJ\u001d\u0010m\u001a\u00020e2\u0006\u0010j\u001a\u00020\t2\u0006\u0010f\u001a\u00020\tH\u0000¢\u0006\u0002\bnJ<\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u0002032\u0006\u0010r\u001a\u0002032\b\u0010s\u001a\u0004\u0018\u00010p2\u0006\u0010j\u001a\u00020\t2\u0006\u0010t\u001a\u00020uH\u0002ø\u0001\u0000¢\u0006\u0004\bv\u0010wJ\b\u0010x\u001a\u00020\\H\u0002J\b\u0010y\u001a\u00020\tH\u0002J\b\u0010z\u001a\u00020\\H\u0002J1\u0010{\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010<2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010|\u001a\u00020P2\u000e\b\u0004\u0010}\u001a\b\u0012\u0004\u0012\u00020\\0<H\u0082\bJ\u000e\u0010~\u001a\u00020\\H\u0086@¢\u0006\u0002\u0010\u007fJ\u000f\u0010\u0080\u0001\u001a\u00020\\H\u0082@¢\u0006\u0002\u0010\u007fJ\u000f\u0010\u0081\u0001\u001a\u00020\\H\u0082@¢\u0006\u0002\u0010\u007fJ\u0007\u0010\u0082\u0001\u001a\u00020\\J\t\u0010\u0083\u0001\u001a\u00020\\H\u0002J\u001e\u0010\u0084\u0001\u001a\u00020\t2\u0007\u0010\u0085\u0001\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J\u0007\u0010\u0088\u0001\u001a\u00020\\J\u0012\u0010\u0089\u0001\u001a\u00020\\2\u0007\u0010\u008a\u0001\u001a\u00020cH\u0002J?\u0010\u008b\u0001\u001a\u00020\\2\u0006\u0010)\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010N\u001a\u00020O2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tJ%\u0010\u008c\u0001\u001a\u00020\\2\u0007\u0010\u008d\u0001\u001a\u00020\u001d2\u0007\u0010\u008e\u0001\u001a\u00020\u0011ø\u0001\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JZ\u0010\u0091\u0001\u001a\u00020p2\b\u0010\u0092\u0001\u001a\u00030\u0093\u00012\u0007\u0010\u0094\u0001\u001a\u0002032\u0007\u0010\u0095\u0001\u001a\u0002032\u0006\u0010j\u001a\u00020\t2\u0006\u0010t\u001a\u00020u2\t\b\u0002\u0010\u0096\u0001\u001a\u00020\t2\t\b\u0002\u0010\u0097\u0001\u001a\u00020\tH\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u000f\u0010\u009a\u0001\u001a\u00020\\2\u0006\u0010Q\u001a\u00020PJ\u0015\u0010\u009b\u0001\u001a\u00020\\*\u00030\u009c\u0001H\u0086@¢\u0006\u0003\u0010\u009d\u0001J\u0015\u0010\u009e\u0001\u001a\u00020\\*\u00030\u009c\u0001H\u0082@¢\u0006\u0003\u0010\u009d\u0001J\u001d\u0010\u009f\u0001\u001a\u00020\\*\u00030\u009c\u00012\u0006\u0010j\u001a\u00020\tH\u0082@¢\u0006\u0003\u0010 \u0001J?\u0010¡\u0001\u001a\u00020\\*\u00030\u009c\u00012\n\u0010¢\u0001\u001a\u0005\u0018\u00010£\u00012\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\\0<2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\\0<H\u0086@¢\u0006\u0003\u0010¦\u0001J\u0015\u0010§\u0001\u001a\u00020\\*\u00030\u009c\u0001H\u0086@¢\u0006\u0003\u0010\u009d\u0001J\u001d\u0010¨\u0001\u001a\u00020\\*\u00030\u009c\u00012\u0006\u0010j\u001a\u00020\tH\u0086@¢\u0006\u0003\u0010 \u0001J$\u0010©\u0001\u001a\u00020\\*\u00030\u009c\u00012\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\\0<H\u0086@¢\u0006\u0003\u0010ª\u0001R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR/\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001d8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b#\u0010\u001c\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\u00020\u00118Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b(\u0010\u0013R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010&\"\u0004\b+\u0010,R+\u0010-\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u0010\u001c\u001a\u0004\b-\u0010&\"\u0004\b.\u0010,R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R1\u00106\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00118B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b:\u0010\u001c\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u00109R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010;\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010=\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR+\u0010B\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010\u001c\u001a\u0004\bC\u0010&\"\u0004\bD\u0010,R1\u0010F\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00118B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bI\u0010\u001c\u001a\u0004\bG\u0010\u0013\"\u0004\bH\u00109R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010J\u001a\u0004\u0018\u00010K8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010OX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010Q\u001a\u00020P2\u0006\u0010\u0014\u001a\u00020P8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010\u001c\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006®\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "density", "Landroidx/compose/ui/unit/Density;", "enabled", "", "readOnly", "isFocused", "isPassword", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/ui/unit/Density;ZZZZ)V", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "currentTextLayoutPositionInWindow", "Landroidx/compose/ui/geometry/Offset;", "getCurrentTextLayoutPositionInWindow-F1C5BW0", "()J", "<set-?>", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;", "directDragGestureInitiator", "getDirectDragGestureInitiator", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;", "setDirectDragGestureInitiator", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;)V", "directDragGestureInitiator$delegate", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/text/Handle;", "draggingHandle", "getDraggingHandle", "()Landroidx/compose/foundation/text/Handle;", "setDraggingHandle", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle$delegate", "editable", "getEditable", "()Z", "handleDragPosition", "getHandleDragPosition-F1C5BW0", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "setFocused", "(Z)V", "isInTouchMode", "setInTouchMode", "isInTouchMode$delegate", "pressInteraction", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "previousRawDragOffset", "", "previousSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "rawHandleDragPosition", "getRawHandleDragPosition-F1C5BW0", "setRawHandleDragPosition-k-4lQ0M", "(J)V", "rawHandleDragPosition$delegate", "receiveContentConfiguration", "Lkotlin/Function0;", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "getReceiveContentConfiguration", "()Lkotlin/jvm/functions/Function0;", "setReceiveContentConfiguration", "(Lkotlin/jvm/functions/Function0;)V", "showCursorHandle", "getShowCursorHandle", "setShowCursorHandle", "showCursorHandle$delegate", "startTextLayoutPositionInWindow", "getStartTextLayoutPositionInWindow-F1C5BW0", "setStartTextLayoutPositionInWindow-k-4lQ0M", "startTextLayoutPositionInWindow$delegate", "textLayoutCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getTextLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;", "textToolbarState", "getTextToolbarState", "()Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;", "setTextToolbarState", "(Landroidx/compose/foundation/text/input/internal/selection/TextToolbarState;)V", "textToolbarState$delegate", "canCopy", "canCut", "canPaste", "canSelectAll", "clearHandleDragging", "", "copy", "cancelSelection", "cut", "deselect", "dispose", "getContentRect", "Landroidx/compose/ui/geometry/Rect;", "getCursorHandleState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldHandleState;", "includePosition", "getCursorHandleState$foundation_release", "getCursorRect", "getHandlePosition", "isStartHandle", "getHandlePosition-tuRUvjQ", "(Z)J", "getSelectionHandleState", "getSelectionHandleState$foundation_release", "getTextFieldSelection", "Landroidx/compose/ui/text/TextRange;", "rawStartOffset", "rawEndOffset", "previousSelection", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "getTextFieldSelection-qeG_v_k", "(IILandroidx/compose/ui/text/TextRange;ZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)J", "hideTextToolbar", "isCursorHandleInVisibleBounds", "markStartContentVisibleOffset", "menuItem", "desiredState", "operation", "observeChanges", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeTextChanges", "observeTextToolbarVisibility", "paste", "pasteAsPlainText", "placeCursorAtNearestOffset", "offset", "placeCursorAtNearestOffset-k-4lQ0M", "(J)Z", "selectAll", "showTextToolbar", "contentRect", "update", "updateHandleDragging", "handle", "position", "updateHandleDragging-Uv8p0NA", "(Landroidx/compose/foundation/text/Handle;J)V", "updateSelection", "textFieldCharSequence", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "startOffset", "endOffset", "allowPreviousSelectionCollapsed", "isStartOfSelection", "updateSelection-SsL-Rf8", "(Landroidx/compose/foundation/text/input/TextFieldCharSequence;IIZLandroidx/compose/foundation/text/selection/SelectionAdjustment;ZZ)J", "updateTextToolbarState", "cursorHandleGestures", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectCursorHandleDragGestures", "detectSelectionHandleDragGestures", "(Landroidx/compose/ui/input/pointer/PointerInputScope;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTextFieldTapGestures", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "requestFocus", "showKeyboard", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectTouchMode", "selectionHandleGestures", "textFieldSelectionGestures", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "InputType", "TextFieldMouseSelectionObserver", "TextFieldTextDragObserver", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldSelectionState {
    public static final int $stable = 8;
    private androidx.compose.ui.platform.ClipboardManager clipboardManager;
    private androidx.compose.ui.unit.Density density;
    private final androidx.compose.runtime.MutableState directDragGestureInitiator$delegate;
    private final androidx.compose.runtime.MutableState draggingHandle$delegate;
    private boolean enabled;
    private androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack;
    private boolean isFocused;
    private final androidx.compose.runtime.MutableState isInTouchMode$delegate;
    private boolean isPassword;
    private androidx.compose.foundation.interaction.PressInteraction.Press pressInteraction;
    private int previousRawDragOffset;
    private androidx.compose.foundation.text.selection.SelectionLayout previousSelectionLayout;
    private final androidx.compose.runtime.MutableState rawHandleDragPosition$delegate;
    private boolean readOnly;
    private kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.content.internal.ReceiveContentConfiguration> receiveContentConfiguration;
    private final androidx.compose.runtime.MutableState showCursorHandle$delegate;
    private final androidx.compose.runtime.MutableState startTextLayoutPositionInWindow$delegate;
    private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
    private final androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;
    private androidx.compose.ui.platform.TextToolbar textToolbar;
    private final androidx.compose.runtime.MutableState textToolbarState$delegate;

    /* compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$InputType;", "", "(Ljava/lang/String;I)V", "None", "Touch", "Mouse", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum InputType extends java.lang.Enum<androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType> {
        private static final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType[] $VALUES = null;
        public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType Mouse = null;
        public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType None = null;
        public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType Touch = null;

        private static final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType[] $values() {
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.Touch
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.Mouse
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType[] r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType[]{r0, r1, r2}
                return r0
        }

        static {
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None = r0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType
                java.lang.String r1 = "Touch"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.Touch = r0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType
                java.lang.String r1 = "Mouse"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.Mouse = r0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType[] r0 = $values()
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.$VALUES = r0
                return
        }

        InputType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType> r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r1 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType) r1
                return r1
        }

        public static androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType[] values() {
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType[] r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType[] r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType[]) r0
                return r0
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\"\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\u001a\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0016J\"\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0011J*\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\tX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldMouseSelectionObserver;", "Landroidx/compose/foundation/text/selection/MouseSelectionObserver;", "requestFocus", "Lkotlin/Function0;", "", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/jvm/functions/Function0;)V", "dragBeginOffsetInText", "", "dragBeginPosition", "Landroidx/compose/ui/geometry/Offset;", "J", "onDrag", "", "dragPosition", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "onDrag-3MmeM6k", "(JLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "onDragDone", "onExtend", "downPosition", "onExtend-k-4lQ0M", "(J)Z", "onExtendDrag", "onExtendDrag-k-4lQ0M", "onStart", "onStart-3MmeM6k", "updateSelection", "Landroidx/compose/ui/text/TextRange;", "isStartOfSelection", "updateSelection-r1Wruf4", "(JLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class TextFieldMouseSelectionObserver implements androidx.compose.foundation.text.selection.MouseSelectionObserver {
        private int dragBeginOffsetInText;
        private long dragBeginPosition;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> requestFocus;
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState this$0;

        public TextFieldMouseSelectionObserver(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.requestFocus = r2
                r1 = -1
                r0.dragBeginOffsetInText = r1
                androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
                long r1 = r1.m3614getUnspecifiedF1C5BW0()
                r0.dragBeginPosition = r1
                return
        }

        /* renamed from: updateSelection-r1Wruf4  reason: not valid java name */
        private final long m1271updateSelectionr1Wruf4(long r11, androidx.compose.foundation.text.selection.SelectionAdjustment r13, boolean r14) {
                r10 = this;
                int r0 = r10.dragBeginOffsetInText
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1 = r0
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                if (r1 < 0) goto L10
                goto L11
            L10:
                r0 = 0
            L11:
                r1 = 0
                if (r0 == 0) goto L19
                int r0 = r0.intValue()
                goto L25
            L19:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r10.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r0)
                long r2 = r10.dragBeginPosition
                int r0 = r0.m1216getOffsetForPosition3MmeM6k(r2, r1)
            L25:
                r4 = r0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r10.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r0)
                int r5 = r0.m1216getOffsetForPosition3MmeM6k(r11, r1)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2 = r10.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r11 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r2)
                androidx.compose.foundation.text.input.TextFieldCharSequence r3 = r11.getVisualText()
                r6 = 0
                r8 = 0
                r7 = r13
                r9 = r14
                long r11 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m1258access$updateSelectionSsLRf8(r2, r3, r4, r5, r6, r7, r8, r9)
                int r13 = r10.dragBeginOffsetInText
                r14 = -1
                if (r13 != r14) goto L53
                boolean r13 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r11)
                if (r13 != 0) goto L53
                int r13 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r11)
                r10.dragBeginOffsetInText = r13
            L53:
                boolean r13 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r11)
                if (r13 == 0) goto L5d
                long r11 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.m1283access$reverse5zctL8(r11)
            L5d:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r13 = r10.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r13 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r13)
                r13.m1233selectCharsIn5zctL8(r11)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r13 = r10.this$0
                androidx.compose.foundation.text.input.internal.selection.TextToolbarState r14 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.Selection
                r13.updateTextToolbarState(r14)
                return r11
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onDrag-3MmeM6k  reason: not valid java name */
        public boolean mo1272onDrag3MmeM6k(long r3, androidx.compose.foundation.text.selection.SelectionAdjustment r5) {
                r2 = this;
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.this$0
                boolean r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getEnabled$p(r0)
                r1 = 0
                if (r0 == 0) goto L2b
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r0)
                androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                int r0 = r0.length()
                if (r0 != 0) goto L1c
                goto L2b
            L1c:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onDrag$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onDrag$1
                r0.<init>(r3)
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r0)
                r2.m1271updateSelectionr1Wruf4(r3, r5, r1)
                r3 = 1
                return r3
            L2b:
                return r1
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        public void onDragDone() {
                r2 = this;
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onDragDone$1 r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onDragDone$1.INSTANCE
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r0)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.this$0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
                r0.setDirectDragGestureInitiator(r1)
                return
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onExtend-k-4lQ0M  reason: not valid java name */
        public boolean mo1273onExtendk4lQ0M(long r1) {
                r0 = this;
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onExtend$1 r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onExtend$1.INSTANCE
                kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r1)
                r1 = 1
                return r1
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onExtendDrag-k-4lQ0M  reason: not valid java name */
        public boolean mo1274onExtendDragk4lQ0M(long r1) {
                r0 = this;
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onExtendDrag$1 r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onExtendDrag$1.INSTANCE
                kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r1)
                r1 = 1
                return r1
        }

        @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
        /* renamed from: onStart-3MmeM6k  reason: not valid java name */
        public boolean mo1275onStart3MmeM6k(long r3, androidx.compose.foundation.text.selection.SelectionAdjustment r5) {
                r2 = this;
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.this$0
                boolean r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getEnabled$p(r0)
                if (r0 == 0) goto L44
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r0)
                androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                int r0 = r0.length()
                if (r0 != 0) goto L1b
                goto L44
            L1b:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onStart$1 r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver$onStart$1.INSTANCE
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r0)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.this$0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.Mouse
                r0.setDirectDragGestureInitiator(r1)
                kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2.requestFocus
                r0.invoke()
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.this$0
                r1 = -1
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$setPreviousRawDragOffset$p(r0, r1)
                r2.dragBeginOffsetInText = r1
                r2.dragBeginPosition = r3
                r0 = 1
                long r3 = r2.m1271updateSelectionr1Wruf4(r3, r5, r0)
                int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
                r2.dragBeginOffsetInText = r3
                return r0
            L44:
                r3 = 0
                return r3
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\u000e\u001a\u00020\u0004H\u0016J\u001a\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0012J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\u001a\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0012J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\b\u0010\u001b\u001a\u00020\u0004H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u00020\u000bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\fR\u0016\u0010\r\u001a\u00020\u000bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState$TextFieldTextDragObserver;", "Landroidx/compose/foundation/text/TextDragObserver;", "requestFocus", "Lkotlin/Function0;", "", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Lkotlin/jvm/functions/Function0;)V", "actingHandle", "Landroidx/compose/foundation/text/Handle;", "dragBeginOffsetInText", "", "dragBeginPosition", "Landroidx/compose/ui/geometry/Offset;", "J", "dragTotalDistance", "onCancel", "onDown", "point", "onDown-k-4lQ0M", "(J)V", "onDrag", "delta", "onDrag-k-4lQ0M", "onDragStop", "onStart", "startPoint", "onStart-k-4lQ0M", "onStop", "onUp", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class TextFieldTextDragObserver implements androidx.compose.foundation.text.TextDragObserver {
        private androidx.compose.foundation.text.Handle actingHandle;
        private int dragBeginOffsetInText;
        private long dragBeginPosition;
        private long dragTotalDistance;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> requestFocus;
        final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState this$0;

        public TextFieldTextDragObserver(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.requestFocus = r2
                r1 = -1
                r0.dragBeginOffsetInText = r1
                androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
                long r1 = r1.m3614getUnspecifiedF1C5BW0()
                r0.dragBeginPosition = r1
                androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
                long r1 = r1.m3615getZeroF1C5BW0()
                r0.dragTotalDistance = r1
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionEnd
                r0.actingHandle = r1
                return
        }

        private final void onDragStop() {
                r3 = this;
                long r0 = r3.dragBeginPosition
                boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r0)
                if (r0 == 0) goto L38
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onDragStop$1 r0 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onDragStop$1.INSTANCE
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r0)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r3.this$0
                r0.clearHandleDragging()
                r0 = -1
                r3.dragBeginOffsetInText = r0
                androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
                long r1 = r1.m3614getUnspecifiedF1C5BW0()
                r3.dragBeginPosition = r1
                androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
                long r1 = r1.m3615getZeroF1C5BW0()
                r3.dragTotalDistance = r1
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r3.this$0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$setPreviousRawDragOffset$p(r1, r0)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r3.this$0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
                r0.setDirectDragGestureInitiator(r1)
                kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3.requestFocus
                r0.invoke()
            L38:
                return
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public void onCancel() {
                r0 = this;
                r0.onDragStop()
                return
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onDown-k-4lQ0M */
        public void mo1058onDownk4lQ0M(long r1) {
                r0 = this;
                return
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onDrag-k-4lQ0M */
        public void mo1059onDragk4lQ0M(long r19) {
                r18 = this;
                r0 = r18
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                boolean r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getEnabled$p(r1)
                if (r1 == 0) goto L16d
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r1)
                androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                int r1 = r1.length()
                if (r1 != 0) goto L1e
                goto L16d
            L1e:
                long r1 = r0.dragTotalDistance
                r3 = r19
                long r1 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r1, r3)
                r0.dragTotalDistance = r1
                long r3 = r0.dragBeginPosition
                long r1 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r3, r1)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onDrag$1 r3 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onDrag$1
                r3.<init>(r1)
                kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r3)
                int r3 = r0.dragBeginOffsetInText
                if (r3 >= 0) goto L78
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r3)
                boolean r3 = r3.m1217isPositionOnTextk4lQ0M(r1)
                if (r3 != 0) goto L78
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r4 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r3)
                long r5 = r0.dragBeginPosition
                r8 = 2
                r9 = 0
                r7 = 0
                int r3 = androidx.compose.foundation.text.input.internal.TextLayoutState.m1213getOffsetForPosition3MmeM6k$default(r4, r5, r7, r8, r9)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r4 = r0.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r5 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r4)
                r9 = 2
                r10 = 0
                r8 = 0
                r6 = r1
                int r4 = androidx.compose.foundation.text.input.internal.TextLayoutState.m1213getOffsetForPosition3MmeM6k$default(r5, r6, r8, r9, r10)
                if (r3 != r4) goto L6e
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r5 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
                androidx.compose.foundation.text.selection.SelectionAdjustment r5 = r5.getNone()
                goto L74
            L6e:
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r5 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
                androidx.compose.foundation.text.selection.SelectionAdjustment r5 = r5.getWord()
            L74:
                r10 = r3
                r11 = r4
                r13 = r5
                goto Lbc
            L78:
                int r3 = r0.dragBeginOffsetInText
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r4 = r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                if (r4 < 0) goto L88
                goto L89
            L88:
                r3 = 0
            L89:
                r4 = 0
                if (r3 == 0) goto L91
                int r3 = r3.intValue()
                goto L9d
            L91:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r3)
                long r5 = r0.dragBeginPosition
                int r3 = r3.m1216getOffsetForPosition3MmeM6k(r5, r4)
            L9d:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5 = r0.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r5 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r5)
                int r4 = r5.m1216getOffsetForPosition3MmeM6k(r1, r4)
                int r5 = r0.dragBeginOffsetInText
                if (r5 >= 0) goto Lae
                if (r3 != r4) goto Lae
                return
            Lae:
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r5 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
                androidx.compose.foundation.text.selection.SelectionAdjustment r5 = r5.getWord()
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r6 = r0.this$0
                androidx.compose.foundation.text.input.internal.selection.TextToolbarState r7 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.Selection
                r6.updateTextToolbarState(r7)
                goto L74
            Lbc:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r3)
                androidx.compose.foundation.text.input.TextFieldCharSequence r3 = r3.getVisualText()
                long r3 = r3.m1108getSelectiond9O1mEE()
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r8 = r0.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r8)
                androidx.compose.foundation.text.input.TextFieldCharSequence r9 = r5.getVisualText()
                r16 = 64
                r17 = 0
                r12 = 0
                r14 = 0
                r15 = 0
                long r5 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m1268updateSelectionSsLRf8$default(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                int r7 = r0.dragBeginOffsetInText
                r8 = -1
                if (r7 != r8) goto Lf0
                boolean r7 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r5)
                if (r7 != 0) goto Lf0
                int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
                r0.dragBeginOffsetInText = r7
            Lf0:
                boolean r7 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r5)
                if (r7 == 0) goto Lfa
                long r5 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.m1283access$reverse5zctL8(r5)
            Lfa:
                boolean r7 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r5, r3)
                if (r7 != 0) goto L151
                int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
                int r8 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
                if (r7 == r8) goto L117
                int r7 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
                int r8 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
                if (r7 != r8) goto L117
                androidx.compose.foundation.text.Handle r7 = androidx.compose.foundation.text.Handle.SelectionStart
                goto L14f
            L117:
                int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
                int r8 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
                if (r7 != r8) goto L12e
                int r7 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
                int r8 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
                if (r7 == r8) goto L12e
                androidx.compose.foundation.text.Handle r7 = androidx.compose.foundation.text.Handle.SelectionEnd
                goto L14f
            L12e:
                int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
                int r8 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
                int r7 = r7 + r8
                float r7 = (float) r7
                r8 = 1073741824(0x40000000, float:2.0)
                float r7 = r7 / r8
                int r9 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r3)
                int r10 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r3)
                int r9 = r9 + r10
                float r9 = (float) r9
                float r9 = r9 / r8
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 <= 0) goto L14d
                androidx.compose.foundation.text.Handle r7 = androidx.compose.foundation.text.Handle.SelectionEnd
                goto L14f
            L14d:
                androidx.compose.foundation.text.Handle r7 = androidx.compose.foundation.text.Handle.SelectionStart
            L14f:
                r0.actingHandle = r7
            L151:
                boolean r3 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r3)
                if (r3 != 0) goto L15d
                boolean r3 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r5)
                if (r3 != 0) goto L166
            L15d:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r3)
                r3.m1233selectCharsIn5zctL8(r5)
            L166:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.this$0
                androidx.compose.foundation.text.Handle r4 = r0.actingHandle
                r3.m1270updateHandleDraggingUv8p0NA(r4, r1)
            L16d:
                return
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        /* renamed from: onStart-k-4lQ0M */
        public void mo1060onStartk4lQ0M(long r20) {
                r19 = this;
                r0 = r19
                r2 = r20
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                boolean r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getEnabled$p(r1)
                if (r1 != 0) goto Ld
                return
            Ld:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onStart$1 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver$onStart$1
                r1.<init>(r2)
                kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r1)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.Handle r4 = r0.actingHandle
                r1.m1270updateHandleDraggingUv8p0NA(r4, r2)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                r4 = 0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$setShowCursorHandle(r1, r4)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r4 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.Touch
                r1.setDirectDragGestureInitiator(r4)
                r0.dragBeginPosition = r2
                androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
                long r4 = r1.m3615getZeroF1C5BW0()
                r0.dragTotalDistance = r4
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                r4 = -1
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$setPreviousRawDragOffset$p(r1, r4)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r1)
                boolean r1 = r1.m1217isPositionOnTextk4lQ0M(r2)
                if (r1 != 0) goto L7e
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r1)
                r5 = 2
                r6 = 0
                r4 = 0
                r2 = r20
                int r1 = androidx.compose.foundation.text.input.internal.TextLayoutState.m1213getOffsetForPosition3MmeM6k$default(r1, r2, r4, r5, r6)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2 = r0.this$0
                androidx.compose.ui.hapticfeedback.HapticFeedback r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getHapticFeedBack$p(r2)
                if (r2 == 0) goto L67
                androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r3 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
                int r3 = r3.m4576getTextHandleMove5zf0vsI()
                r2.mo4567performHapticFeedbackCdsT49E(r3)
            L67:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2 = r0.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r2)
                r2.placeCursorBeforeCharAt(r1)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                r2 = 1
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$setShowCursorHandle(r1, r2)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.input.internal.selection.TextToolbarState r2 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.Cursor
                r1.updateTextToolbarState(r2)
                goto Le8
            L7e:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r1)
                androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()
                java.lang.CharSequence r1 = (java.lang.CharSequence) r1
                int r1 = r1.length()
                if (r1 != 0) goto L91
                return
            L91:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.input.internal.TextLayoutState r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextLayoutState$p(r1)
                r5 = 2
                r6 = 0
                r4 = 0
                r2 = r20
                int r10 = androidx.compose.foundation.text.input.internal.TextLayoutState.m1213getOffsetForPosition3MmeM6k$default(r1, r2, r4, r5, r6)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r7 = r0.this$0
                androidx.compose.foundation.text.input.TextFieldCharSequence r8 = new androidx.compose.foundation.text.input.TextFieldCharSequence
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r1)
                androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()
                r12 = r1
                java.lang.CharSequence r12 = (java.lang.CharSequence) r12
                androidx.compose.ui.text.TextRange$Companion r1 = androidx.compose.ui.text.TextRange.Companion
                long r13 = r1.m5789getZerod9O1mEE()
                r17 = 12
                r18 = 0
                r15 = 0
                r16 = 0
                r11 = r8
                r11.<init>(r12, r13, r15, r16, r17, r18)
                androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r1 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
                androidx.compose.foundation.text.selection.SelectionAdjustment r12 = r1.getWord()
                r15 = 96
                r11 = 0
                r13 = 0
                r14 = 0
                r9 = r10
                long r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.m1268updateSelectionSsLRf8$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.this$0
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.access$getTextFieldState$p(r3)
                r3.m1233selectCharsIn5zctL8(r1)
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.this$0
                androidx.compose.foundation.text.input.internal.selection.TextToolbarState r4 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.Selection
                r3.updateTextToolbarState(r4)
                int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
                r0.dragBeginOffsetInText = r1
            Le8:
                return
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public void onStop() {
                r0 = this;
                r0.onDragStop()
                return
        }

        @Override // androidx.compose.foundation.text.TextDragObserver
        public void onUp() {
                r0 = this;
                return
        }
    }

    /* compiled from: TextFieldSelectionState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.input.internal.IndexTransformationType[] r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Untransformed     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Deletion     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Insertion     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Replacement     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public TextFieldSelectionState(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1, androidx.compose.foundation.text.input.internal.TextLayoutState r2, androidx.compose.ui.unit.Density r3, boolean r4, boolean r5, boolean r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.textFieldState = r1
            r0.textLayoutState = r2
            r0.density = r3
            r0.enabled = r4
            r0.readOnly = r5
            r0.isFocused = r6
            r0.isPassword = r7
            r1 = 1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.isInTouchMode$delegate = r1
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r1.m3614getUnspecifiedF1C5BW0()
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.m3588boximpl(r4)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.startTextLayoutPositionInWindow$delegate = r1
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r1.m3614getUnspecifiedF1C5BW0()
            androidx.compose.ui.geometry.Offset r1 = androidx.compose.ui.geometry.Offset.m3588boximpl(r4)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.rawHandleDragPosition$delegate = r1
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r3, r2)
            r0.draggingHandle$delegate = r1
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.directDragGestureInitiator$delegate = r1
            r1 = 0
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.showCursorHandle$delegate = r1
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.textToolbarState$delegate = r1
            r1 = -1
            r0.previousRawDragOffset = r1
            return
    }

    public static final /* synthetic */ java.lang.Object access$detectCursorHandleDragGestures(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.detectCursorHandleDragGestures(r1, r2)
            return r0
    }

    public static final /* synthetic */ void access$detectCursorHandleDragGestures$onDragStop(kotlin.jvm.internal.Ref.LongRef r0, kotlin.jvm.internal.Ref.LongRef r1, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2) {
            detectCursorHandleDragGestures$onDragStop(r0, r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$detectSelectionHandleDragGestures(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, androidx.compose.ui.input.pointer.PointerInputScope r1, boolean r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.detectSelectionHandleDragGestures(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void access$detectSelectionHandleDragGestures$onDragStop$5(kotlin.jvm.internal.Ref.LongRef r0, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1, kotlin.jvm.internal.Ref.LongRef r2) {
            detectSelectionHandleDragGestures$onDragStop$5(r0, r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$getContentRect(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            androidx.compose.ui.geometry.Rect r0 = r0.getContentRect()
            return r0
    }

    public static final /* synthetic */ boolean access$getEnabled$p(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            boolean r0 = r0.enabled
            return r0
    }

    /* renamed from: access$getHandlePosition-tuRUvjQ  reason: not valid java name */
    public static final /* synthetic */ long m1256access$getHandlePositiontuRUvjQ(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, boolean r1) {
            long r0 = r0.m1260getHandlePositiontuRUvjQ(r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.hapticfeedback.HapticFeedback access$getHapticFeedBack$p(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            androidx.compose.ui.hapticfeedback.HapticFeedback r0 = r0.hapticFeedBack
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.interaction.PressInteraction.Press access$getPressInteraction$p(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            androidx.compose.foundation.interaction.PressInteraction$Press r0 = r0.pressInteraction
            return r0
    }

    public static final /* synthetic */ boolean access$getReadOnly$p(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            boolean r0 = r0.readOnly
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState access$getTextFieldState$p(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r0.textFieldState
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates access$getTextLayoutCoordinates(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getTextLayoutCoordinates()
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TextLayoutState access$getTextLayoutState$p(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r0.textLayoutState
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextToolbarState access$getTextToolbarState(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r0 = r0.getTextToolbarState()
            return r0
    }

    public static final /* synthetic */ void access$hideTextToolbar(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            r0.hideTextToolbar()
            return
    }

    public static final /* synthetic */ void access$markStartContentVisibleOffset(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0) {
            r0.markStartContentVisibleOffset()
            return
    }

    public static final /* synthetic */ java.lang.Object access$observeTextChanges(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.observeTextChanges(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$observeTextToolbarVisibility(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.observeTextToolbarVisibility(r1)
            return r0
    }

    /* renamed from: access$placeCursorAtNearestOffset-k-4lQ0M  reason: not valid java name */
    public static final /* synthetic */ boolean m1257access$placeCursorAtNearestOffsetk4lQ0M(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, long r1) {
            boolean r0 = r0.m1264placeCursorAtNearestOffsetk4lQ0M(r1)
            return r0
    }

    public static final /* synthetic */ void access$setPressInteraction$p(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, androidx.compose.foundation.interaction.PressInteraction.Press r1) {
            r0.pressInteraction = r1
            return
    }

    public static final /* synthetic */ void access$setPreviousRawDragOffset$p(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, int r1) {
            r0.previousRawDragOffset = r1
            return
    }

    public static final /* synthetic */ void access$setShowCursorHandle(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, boolean r1) {
            r0.setShowCursorHandle(r1)
            return
    }

    public static final /* synthetic */ void access$setTextToolbarState(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1) {
            r0.setTextToolbarState(r1)
            return
    }

    public static final /* synthetic */ void access$showTextToolbar(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, androidx.compose.ui.geometry.Rect r1) {
            r0.showTextToolbar(r1)
            return
    }

    /* renamed from: access$updateSelection-SsL-Rf8  reason: not valid java name */
    public static final /* synthetic */ long m1258access$updateSelectionSsLRf8(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, androidx.compose.foundation.text.input.TextFieldCharSequence r1, int r2, int r3, boolean r4, androidx.compose.foundation.text.selection.SelectionAdjustment r5, boolean r6, boolean r7) {
            long r0 = r0.m1267updateSelectionSsLRf8(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static /* synthetic */ void copy$default(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0, boolean r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            r0.copy(r1)
            return
    }

    private final java.lang.Object detectCursorHandleDragGestures(androidx.compose.ui.input.pointer.PointerInputScope r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            r9 = this;
            boolean r0 = r11 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1 r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$1
            r0.<init>(r9, r11)
        L19:
            r6 = r0
            java.lang.Object r11 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L42
            if (r1 != r2) goto L3a
            java.lang.Object r10 = r6.L$2
            kotlin.jvm.internal.Ref$LongRef r10 = (kotlin.jvm.internal.Ref.LongRef) r10
            java.lang.Object r0 = r6.L$1
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            java.lang.Object r1 = r6.L$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r1
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L37
            goto L96
        L37:
            r11 = move-exception
            goto La1
        L3a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L42:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlin.jvm.internal.Ref$LongRef r11 = new kotlin.jvm.internal.Ref$LongRef
            r11.<init>()
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r1.m3614getUnspecifiedF1C5BW0()
            r11.element = r3
            kotlin.jvm.internal.Ref$LongRef r7 = new kotlin.jvm.internal.Ref$LongRef
            r7.<init>()
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r1.m3614getUnspecifiedF1C5BW0()
            r7.element = r3
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r11, r9, r7)     // Catch: java.lang.Throwable -> L9c
            r3 = r1
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3     // Catch: java.lang.Throwable -> L9c
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r11, r7, r9)     // Catch: java.lang.Throwable -> L9c
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4     // Catch: java.lang.Throwable -> L9c
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r11, r7, r9)     // Catch: java.lang.Throwable -> L9c
            r5 = r1
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5     // Catch: java.lang.Throwable -> L9c
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5     // Catch: java.lang.Throwable -> L9c
            r1.<init>(r7, r9, r11)     // Catch: java.lang.Throwable -> L9c
            r8 = r1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8     // Catch: java.lang.Throwable -> L9c
            r6.L$0 = r9     // Catch: java.lang.Throwable -> L9c
            r6.L$1 = r11     // Catch: java.lang.Throwable -> L9c
            r6.L$2 = r7     // Catch: java.lang.Throwable -> L9c
            r6.label = r2     // Catch: java.lang.Throwable -> L9c
            r1 = r10
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r8
            java.lang.Object r10 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L9c
            if (r10 != r0) goto L93
            return r0
        L93:
            r1 = r9
            r0 = r11
            r10 = r7
        L96:
            detectCursorHandleDragGestures$onDragStop(r0, r10, r1)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        L9c:
            r10 = move-exception
            r1 = r9
            r0 = r11
            r11 = r10
            r10 = r7
        La1:
            detectCursorHandleDragGestures$onDragStop(r0, r10, r1)
            throw r11
    }

    private static final void detectCursorHandleDragGestures$onDragStop(kotlin.jvm.internal.Ref.LongRef r2, kotlin.jvm.internal.Ref.LongRef r3, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r4) {
            long r0 = r2.element
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r0)
            if (r0 == 0) goto L1b
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            r2.element = r0
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r2.m3614getUnspecifiedF1C5BW0()
            r3.element = r0
            r4.clearHandleDragging()
        L1b:
            return
    }

    private final java.lang.Object detectSelectionHandleDragGestures(androidx.compose.ui.input.pointer.PointerInputScope r18, boolean r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
            r17 = this;
            r7 = r17
            r0 = r20
            boolean r1 = r0 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$1
            if (r1 == 0) goto L18
            r1 = r0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$1 r1 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L18
            int r0 = r1.label
            int r0 = r0 - r3
            r1.label = r0
            goto L1d
        L18:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$1 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$1
            r1.<init>(r7, r0)
        L1d:
            r13 = r1
            java.lang.Object r0 = r13.result
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r8 = 1
            if (r1 == 0) goto L4b
            if (r1 != r8) goto L43
            java.lang.Object r1 = r13.L$3
            androidx.compose.foundation.text.Handle r1 = (androidx.compose.foundation.text.Handle) r1
            java.lang.Object r2 = r13.L$2
            kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref.LongRef) r2
            java.lang.Object r3 = r13.L$1
            kotlin.jvm.internal.Ref$LongRef r3 = (kotlin.jvm.internal.Ref.LongRef) r3
            java.lang.Object r4 = r13.L$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r4 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r4
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L40
            goto Lbc
        L40:
            r0 = move-exception
            goto Ldb
        L43:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4b:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlin.jvm.internal.Ref$LongRef r15 = new kotlin.jvm.internal.Ref$LongRef
            r15.<init>()
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            r15.element = r0
            kotlin.jvm.internal.Ref$LongRef r12 = new kotlin.jvm.internal.Ref$LongRef
            r12.<init>()
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r12.element = r0
            if (r19 == 0) goto L6d
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.SelectionStart
            goto L6f
        L6d:
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.SelectionEnd
        L6f:
            r11 = r0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$2     // Catch: java.lang.Throwable -> Ld4
            r1 = r0
            r2 = r15
            r3 = r17
            r4 = r19
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Ld4
            r9 = r0
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9     // Catch: java.lang.Throwable -> Ld4
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$3 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$3     // Catch: java.lang.Throwable -> Ld4
            r0.<init>(r15, r7, r12)     // Catch: java.lang.Throwable -> Ld4
            r10 = r0
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10     // Catch: java.lang.Throwable -> Ld4
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$4 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$4     // Catch: java.lang.Throwable -> Ld4
            r0.<init>(r15, r7, r12)     // Catch: java.lang.Throwable -> Ld4
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0     // Catch: java.lang.Throwable -> Ld4
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$5 r16 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$5     // Catch: java.lang.Throwable -> Ld4
            r1 = r16
            r2 = r12
            r3 = r17
            r4 = r11
            r5 = r15
            r6 = r19
            r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Ld4
            r1 = r16
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1     // Catch: java.lang.Throwable -> Ld4
            r13.L$0 = r7     // Catch: java.lang.Throwable -> Ld4
            r13.L$1 = r15     // Catch: java.lang.Throwable -> Ld4
            r13.L$2 = r12     // Catch: java.lang.Throwable -> Ld4
            r13.L$3 = r11     // Catch: java.lang.Throwable -> Ld4
            r13.label = r8     // Catch: java.lang.Throwable -> Ld4
            r8 = r18
            r2 = r11
            r11 = r0
            r3 = r12
            r12 = r1
            java.lang.Object r0 = androidx.compose.foundation.gestures.DragGestureDetectorKt.detectDragGestures(r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> Ld2
            if (r0 != r14) goto Lb8
            return r14
        Lb8:
            r1 = r2
            r2 = r3
            r4 = r7
            r3 = r15
        Lbc:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
            r0.<init>(r4, r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r0)
            androidx.compose.foundation.text.Handle r0 = r4.getDraggingHandle()
            if (r0 != r1) goto Lcf
            detectSelectionHandleDragGestures$onDragStop$5(r3, r4, r2)
        Lcf:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Ld2:
            r0 = move-exception
            goto Ld7
        Ld4:
            r0 = move-exception
            r2 = r11
            r3 = r12
        Ld7:
            r1 = r2
            r2 = r3
            r4 = r7
            r3 = r15
        Ldb:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6 r5 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$6
            r5.<init>(r4, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionStateKt.access$logDebug(r5)
            androidx.compose.foundation.text.Handle r5 = r4.getDraggingHandle()
            if (r5 != r1) goto Lee
            detectSelectionHandleDragGestures$onDragStop$5(r3, r4, r2)
        Lee:
            throw r0
    }

    private static final void detectSelectionHandleDragGestures$onDragStop$5(kotlin.jvm.internal.Ref.LongRef r2, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3, kotlin.jvm.internal.Ref.LongRef r4) {
            long r0 = r2.element
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3618isSpecifiedk4lQ0M(r0)
            if (r0 == 0) goto L1e
            r3.clearHandleDragging()
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            r2.element = r0
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r2.m3615getZeroF1C5BW0()
            r4.element = r0
            r2 = -1
            r3.previousRawDragOffset = r2
        L1e:
            return
    }

    private final androidx.compose.ui.geometry.Rect getContentRect() {
            r11 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r11.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            long r1 = r0.m1108getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r1 == 0) goto L32
            androidx.compose.ui.geometry.Rect r0 = r11.getCursorRect()
            androidx.compose.ui.layout.LayoutCoordinates r1 = r11.getTextLayoutCoordinates()
            if (r1 == 0) goto L23
            long r2 = r0.m3634getTopLeftF1C5BW0()
            long r1 = r1.mo5186localToRootMKHz9U(r2)
            goto L29
        L23:
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
        L29:
            long r3 = r0.m3632getSizeNHjbRc()
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.RectKt.m3639Recttz77jQw(r1, r3)
            return r0
        L32:
            androidx.compose.ui.layout.LayoutCoordinates r1 = r11.getTextLayoutCoordinates()
            if (r1 == 0) goto L42
            r2 = 1
            long r2 = r11.m1260getHandlePositiontuRUvjQ(r2)
            long r1 = r1.mo5186localToRootMKHz9U(r2)
            goto L48
        L42:
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
        L48:
            androidx.compose.ui.layout.LayoutCoordinates r3 = r11.getTextLayoutCoordinates()
            if (r3 == 0) goto L58
            r4 = 0
            long r4 = r11.m1260getHandlePositiontuRUvjQ(r4)
            long r3 = r3.mo5186localToRootMKHz9U(r4)
            goto L5e
        L58:
            androidx.compose.ui.geometry.Offset$Companion r3 = androidx.compose.ui.geometry.Offset.Companion
            long r3 = r3.m3615getZeroF1C5BW0()
        L5e:
            androidx.compose.ui.layout.LayoutCoordinates r5 = r11.getTextLayoutCoordinates()
            r6 = 0
            if (r5 == 0) goto L8e
            androidx.compose.foundation.text.input.internal.TextLayoutState r7 = r11.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r7 = r7.getLayoutResult()
            if (r7 == 0) goto L80
            long r8 = r0.m1108getSelectiond9O1mEE()
            int r8 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r8)
            androidx.compose.ui.geometry.Rect r7 = r7.getCursorRect(r8)
            if (r7 == 0) goto L80
            float r7 = r7.getTop()
            goto L81
        L80:
            r7 = r6
        L81:
            long r7 = androidx.compose.ui.geometry.OffsetKt.Offset(r6, r7)
            long r7 = r5.mo5186localToRootMKHz9U(r7)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            goto L8f
        L8e:
            r5 = r6
        L8f:
            androidx.compose.ui.layout.LayoutCoordinates r7 = r11.getTextLayoutCoordinates()
            if (r7 == 0) goto Lbd
            androidx.compose.foundation.text.input.internal.TextLayoutState r8 = r11.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r8 = r8.getLayoutResult()
            if (r8 == 0) goto Lb0
            long r9 = r0.m1108getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r9)
            androidx.compose.ui.geometry.Rect r0 = r8.getCursorRect(r0)
            if (r0 == 0) goto Lb0
            float r0 = r0.getTop()
            goto Lb1
        Lb0:
            r0 = r6
        Lb1:
            long r8 = androidx.compose.ui.geometry.OffsetKt.Offset(r6, r0)
            long r6 = r7.mo5186localToRootMKHz9U(r8)
            float r6 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
        Lbd:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r0 = java.lang.Math.min(r0, r7)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r7 = java.lang.Math.max(r7, r8)
            float r5 = java.lang.Math.min(r5, r6)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r1 = java.lang.Math.max(r1, r2)
            androidx.compose.ui.geometry.Rect r2 = new androidx.compose.ui.geometry.Rect
            r2.<init>(r0, r5, r7, r1)
            return r2
    }

    /* renamed from: getCurrentTextLayoutPositionInWindow-F1C5BW0  reason: not valid java name */
    private final long m1259getCurrentTextLayoutPositionInWindowF1C5BW0() {
            r2 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.getTextLayoutCoordinates()
            if (r0 == 0) goto Lb
            long r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInWindow(r0)
            goto L11
        Lb:
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
        L11:
            return r0
    }

    private final boolean getEditable() {
            r1 = this;
            boolean r0 = r1.enabled
            if (r0 == 0) goto La
            boolean r0 = r1.readOnly
            if (r0 != 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    /* renamed from: getHandlePosition-tuRUvjQ  reason: not valid java name */
    private final long m1260getHandlePositiontuRUvjQ(boolean r5) {
            r4 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r4.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r0 = r0.getLayoutResult()
            if (r0 != 0) goto Lf
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r5.m3615getZeroF1C5BW0()
            return r0
        Lf:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r4.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()
            long r1 = r1.m1108getSelectiond9O1mEE()
            if (r5 == 0) goto L20
            int r3 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            goto L24
        L20:
            int r3 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r1)
        L24:
            boolean r1 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r1)
            long r0 = androidx.compose.foundation.text.selection.TextSelectionDelegateKt.getSelectionHandleCoordinates(r0, r3, r5, r1)
            return r0
    }

    /* renamed from: getRawHandleDragPosition-F1C5BW0  reason: not valid java name */
    private final long m1261getRawHandleDragPositionF1C5BW0() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.rawHandleDragPosition$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            long r0 = r0.m3609unboximpl()
            return r0
    }

    private final boolean getShowCursorHandle() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showCursorHandle$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    /* renamed from: getStartTextLayoutPositionInWindow-F1C5BW0  reason: not valid java name */
    private final long m1262getStartTextLayoutPositionInWindowF1C5BW0() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.startTextLayoutPositionInWindow$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            long r0 = r0.m3609unboximpl()
            return r0
    }

    /* renamed from: getTextFieldSelection-qeG_v_k  reason: not valid java name */
    private final long m1263getTextFieldSelectionqeG_v_k(int r10, int r11, androidx.compose.ui.text.TextRange r12, boolean r13, androidx.compose.foundation.text.selection.SelectionAdjustment r14) {
            r9 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r9.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r1 = r0.getLayoutResult()
            if (r1 != 0) goto Lf
            androidx.compose.ui.text.TextRange$Companion r10 = androidx.compose.ui.text.TextRange.Companion
            long r10 = r10.m5789getZerod9O1mEE()
            return r10
        Lf:
            if (r12 != 0) goto L22
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r0 = r0.getCharacter()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
            if (r0 == 0) goto L22
            long r10 = androidx.compose.ui.text.TextRangeKt.TextRange(r10, r11)
            return r10
        L22:
            int r4 = r9.previousRawDragOffset
            if (r12 == 0) goto L2b
            long r2 = r12.m5788unboximpl()
            goto L31
        L2b:
            androidx.compose.ui.text.TextRange$Companion r0 = androidx.compose.ui.text.TextRange.Companion
            long r2 = r0.m5789getZerod9O1mEE()
        L31:
            r5 = r2
            if (r12 != 0) goto L36
            r0 = 1
            goto L37
        L36:
            r0 = 0
        L37:
            r7 = r0
            r2 = r10
            r3 = r11
            r8 = r13
            androidx.compose.foundation.text.selection.SelectionLayout r0 = androidx.compose.foundation.text.selection.SelectionLayoutKt.m1346getTextFieldSelectionLayoutRcvTLA(r1, r2, r3, r4, r5, r7, r8)
            if (r12 == 0) goto L4e
            androidx.compose.foundation.text.selection.SelectionLayout r1 = r9.previousSelectionLayout
            boolean r1 = r0.shouldRecomputeSelection(r1)
            if (r1 != 0) goto L4e
            long r10 = r12.m5788unboximpl()
            return r10
        L4e:
            androidx.compose.foundation.text.selection.Selection r12 = r14.adjust(r0)
            long r1 = r12.m1334toTextRanged9O1mEE()
            r9.previousSelectionLayout = r0
            if (r13 == 0) goto L5b
            goto L5c
        L5b:
            r10 = r11
        L5c:
            r9.previousRawDragOffset = r10
            return r1
    }

    private final androidx.compose.ui.layout.LayoutCoordinates getTextLayoutCoordinates() {
            r3 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r3.textLayoutState
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getTextLayoutNodeCoordinates()
            r1 = 0
            if (r0 == 0) goto L10
            boolean r2 = r0.isAttached()
            if (r2 == 0) goto L10
            goto L11
        L10:
            r0 = r1
        L11:
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.selection.TextToolbarState getTextToolbarState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.textToolbarState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r0 = (androidx.compose.foundation.text.input.internal.selection.TextToolbarState) r0
            return r0
    }

    private final void hideTextToolbar() {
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

    private final boolean isCursorHandleInVisibleBounds() {
            r6 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r1 = r0.getCurrentThreadSnapshot()
            if (r1 == 0) goto Ld
            kotlin.jvm.functions.Function1 r2 = r1.getReadObserver()
            goto Le
        Ld:
            r2 = 0
        Le:
            androidx.compose.runtime.snapshots.Snapshot r3 = r0.makeCurrentNonObservable(r1)
            androidx.compose.ui.geometry.Rect r4 = r6.getCursorRect()     // Catch: java.lang.Throwable -> L30
            long r4 = r4.m3626getBottomCenterF1C5BW0()     // Catch: java.lang.Throwable -> L30
            r0.restoreNonObservable(r1, r3, r2)
            androidx.compose.ui.layout.LayoutCoordinates r0 = r6.getTextLayoutCoordinates()
            if (r0 == 0) goto L2e
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r0)
            if (r0 == 0) goto L2e
            boolean r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1380containsInclusiveUv8p0NA(r0, r4)
            goto L2f
        L2e:
            r0 = 0
        L2f:
            return r0
        L30:
            r4 = move-exception
            r0.restoreNonObservable(r1, r3, r2)
            throw r4
    }

    private final void markStartContentVisibleOffset() {
            r2 = this;
            long r0 = r2.m1259getCurrentTextLayoutPositionInWindowF1C5BW0()
            r2.m1266setStartTextLayoutPositionInWindowk4lQ0M(r0)
            return
    }

    private final kotlin.jvm.functions.Function0<kotlin.Unit> menuItem(boolean r1, androidx.compose.foundation.text.input.internal.selection.TextToolbarState r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r0 = this;
            if (r1 != 0) goto L4
            r1 = 0
            goto Lb
        L4:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$menuItem$1 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$menuItem$1
            r1.<init>(r3, r0, r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
        Lb:
            return r1
    }

    private final java.lang.Object observeTextChanges(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlinx.coroutines.flow.Flow r0 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r0)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$3 r1 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$3.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(r0, r1)
            r1 = 1
            kotlinx.coroutines.flow.Flow r0 = kotlinx.coroutines.flow.FlowKt.drop(r0, r1)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$4 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$4
            r1.<init>(r2)
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            java.lang.Object r3 = r0.collect(r1, r3)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L2a
            return r3
        L2a:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    private final java.lang.Object observeTextToolbarVisibility(kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlinx.coroutines.flow.Flow r0 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r0)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$3 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$3
            r1.<init>(r2)
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            java.lang.Object r3 = r0.collect(r1, r3)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r0) goto L1d
            return r3
        L1d:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    private final void pasteAsPlainText() {
            r7 = this;
            androidx.compose.ui.platform.ClipboardManager r0 = r7.clipboardManager
            if (r0 == 0) goto L1e
            androidx.compose.ui.text.AnnotatedString r0 = r0.getText()
            if (r0 == 0) goto L1e
            java.lang.String r0 = r0.getText()
            if (r0 != 0) goto L11
            goto L1e
        L11:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r7.textFieldState
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r4 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.NeverMerge
            r5 = 2
            r6 = 0
            r3 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.replaceSelectedText$default(r1, r2, r3, r4, r5, r6)
        L1e:
            return
    }

    /* renamed from: placeCursorAtNearestOffset-k-4lQ0M  reason: not valid java name */
    private final boolean m1264placeCursorAtNearestOffsetk4lQ0M(long r11) {
            r10 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r10.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r0 = r0.getLayoutResult()
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            int r2 = r0.m5756getOffsetForPositionk4lQ0M(r11)
            r3 = -1
            if (r2 != r3) goto L12
            return r1
        L12:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3 = r10.textFieldState
            long r4 = r3.m1228mapFromTransformedjx7JFs(r2)
            long r2 = r3.m1231mapToTransformedGEjPoXI(r4)
            boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r4)
            if (r6 == 0) goto L2b
            boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r6 == 0) goto L2b
            androidx.compose.foundation.text.input.internal.IndexTransformationType r6 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Untransformed
            goto L4b
        L2b:
            boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r4)
            if (r6 != 0) goto L3a
            boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r6 != 0) goto L3a
            androidx.compose.foundation.text.input.internal.IndexTransformationType r6 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Replacement
            goto L4b
        L3a:
            boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r4)
            if (r6 == 0) goto L49
            boolean r6 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r6 != 0) goto L49
            androidx.compose.foundation.text.input.internal.IndexTransformationType r6 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Insertion
            goto L4b
        L49:
            androidx.compose.foundation.text.input.internal.IndexTransformationType r6 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Deletion
        L4b:
            int[] r7 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r7[r6]
            r7 = 1
            r8 = 0
            if (r6 == r7) goto Lb6
            r9 = 2
            if (r6 == r9) goto Lb1
            r9 = 3
            if (r6 == r9) goto L86
            r9 = 4
            if (r6 != r9) goto L80
            int r6 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            androidx.compose.ui.geometry.Rect r6 = r0.getCursorRect(r6)
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            androidx.compose.ui.geometry.Rect r0 = r0.getCursorRect(r2)
            int r11 = androidx.compose.foundation.text.input.internal.MathUtilsKt.m1176findClosestRect9KIMszo(r11, r6, r0)
            if (r11 >= 0) goto L7b
            int r11 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
            goto Lba
        L7b:
            int r11 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r4)
            goto Lba
        L80:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L86:
            int r6 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            androidx.compose.ui.geometry.Rect r6 = r0.getCursorRect(r6)
            int r2 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            androidx.compose.ui.geometry.Rect r0 = r0.getCursorRect(r2)
            int r11 = androidx.compose.foundation.text.input.internal.MathUtilsKt.m1176findClosestRect9KIMszo(r11, r6, r0)
            if (r11 >= 0) goto La4
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r11 = new androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r12 = androidx.compose.foundation.text.input.internal.WedgeAffinity.Start
            r11.<init>(r12)
            goto Lab
        La4:
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r11 = new androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity
            androidx.compose.foundation.text.input.internal.WedgeAffinity r12 = androidx.compose.foundation.text.input.internal.WedgeAffinity.End
            r11.<init>(r12)
        Lab:
            r8 = r11
            int r11 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
            goto Lba
        Lb1:
            int r11 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
            goto Lba
        Lb6:
            int r11 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r4)
        Lba:
            long r11 = androidx.compose.ui.text.TextRangeKt.TextRange(r11)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r10.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getUntransformedText()
            long r2 = r0.m1108getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r11, r2)
            if (r0 == 0) goto Ldd
            if (r8 == 0) goto Ldc
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r10.textFieldState
            androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity r0 = r0.getSelectionWedgeAffinity()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r0 == 0) goto Ldd
        Ldc:
            return r1
        Ldd:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r10.textFieldState
            r0.m1234selectUntransformedCharsIn5zctL8(r11)
            if (r8 == 0) goto Le9
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r11 = r10.textFieldState
            r11.setSelectionWedgeAffinity(r8)
        Le9:
            return r7
    }

    /* renamed from: setRawHandleDragPosition-k-4lQ0M  reason: not valid java name */
    private final void m1265setRawHandleDragPositionk4lQ0M(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.rawHandleDragPosition$delegate
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r0.setValue(r2)
            return
    }

    private final void setShowCursorHandle(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.showCursorHandle$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    /* renamed from: setStartTextLayoutPositionInWindow-k-4lQ0M  reason: not valid java name */
    private final void m1266setStartTextLayoutPositionInWindowk4lQ0M(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.startTextLayoutPositionInWindow$delegate
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r0.setValue(r2)
            return
    }

    private final void setTextToolbarState(androidx.compose.foundation.text.input.internal.selection.TextToolbarState r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.textToolbarState$delegate
            r0.setValue(r2)
            return
    }

    private final void showTextToolbar(androidx.compose.ui.geometry.Rect r8) {
            r7 = this;
            androidx.compose.ui.platform.TextToolbar r0 = r7.textToolbar
            if (r0 == 0) goto L54
            boolean r1 = r7.canCopy()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r2 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            r3 = 0
            if (r1 != 0) goto Lf
            r2 = r3
            goto L17
        Lf:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$1 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$1
            r1.<init>(r7, r2, r7)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r2 = r1
        L17:
            boolean r1 = r7.canPaste()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r4 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r1 != 0) goto L21
            r4 = r3
            goto L29
        L21:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$2 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$2
            r1.<init>(r7, r4, r7)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r4 = r1
        L29:
            boolean r1 = r7.canCut()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r5 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r1 != 0) goto L33
            r5 = r3
            goto L3b
        L33:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$3 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$3
            r1.<init>(r7, r5, r7)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r5 = r1
        L3b:
            boolean r1 = r7.canSelectAll()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r6 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.Selection
            if (r1 != 0) goto L45
            r6 = r3
            goto L4d
        L45:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$4 r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$showTextToolbar$$inlined$menuItem$4
            r1.<init>(r7, r6, r7)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r6 = r1
        L4d:
            r1 = r8
            r3 = r4
            r4 = r5
            r5 = r6
            r0.showMenu(r1, r2, r3, r4, r5)
        L54:
            return
    }

    /* renamed from: updateSelection-SsL-Rf8  reason: not valid java name */
    private final long m1267updateSelectionSsLRf8(androidx.compose.foundation.text.input.TextFieldCharSequence r8, int r9, int r10, boolean r11, androidx.compose.foundation.text.selection.SelectionAdjustment r12, boolean r13, boolean r14) {
            r7 = this;
            long r0 = r8.m1108getSelectiond9O1mEE()
            androidx.compose.ui.text.TextRange r0 = androidx.compose.ui.text.TextRange.m5772boximpl(r0)
            long r1 = r0.m5788unboximpl()
            if (r14 != 0) goto L17
            if (r13 != 0) goto L18
            boolean r13 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r13 != 0) goto L17
            goto L18
        L17:
            r0 = 0
        L18:
            r4 = r0
            r1 = r7
            r2 = r9
            r3 = r10
            r5 = r11
            r6 = r12
            long r9 = r1.m1263getTextFieldSelectionqeG_v_k(r2, r3, r4, r5, r6)
            long r11 = r8.m1108getSelectiond9O1mEE()
            boolean r11 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r9, r11)
            if (r11 == 0) goto L2d
            return r9
        L2d:
            boolean r11 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r9)
            long r12 = r8.m1108getSelectiond9O1mEE()
            boolean r12 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r12)
            if (r11 == r12) goto L53
            int r11 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r9)
            int r12 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r9)
            long r11 = androidx.compose.ui.text.TextRangeKt.TextRange(r11, r12)
            long r13 = r8.m1108getSelectiond9O1mEE()
            boolean r8 = androidx.compose.ui.text.TextRange.m5777equalsimpl0(r11, r13)
            if (r8 == 0) goto L53
            r8 = 1
            goto L54
        L53:
            r8 = 0
        L54:
            boolean r11 = r7.isInTouchMode()
            if (r11 == 0) goto L69
            if (r8 != 0) goto L69
            androidx.compose.ui.hapticfeedback.HapticFeedback r8 = r7.hapticFeedBack
            if (r8 == 0) goto L69
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r11 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r11 = r11.m4576getTextHandleMove5zf0vsI()
            r8.mo4567performHapticFeedbackCdsT49E(r11)
        L69:
            return r9
    }

    /* renamed from: updateSelection-SsL-Rf8$default  reason: not valid java name */
    static /* synthetic */ long m1268updateSelectionSsLRf8$default(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r10, androidx.compose.foundation.text.input.TextFieldCharSequence r11, int r12, int r13, boolean r14, androidx.compose.foundation.text.selection.SelectionAdjustment r15, boolean r16, boolean r17, int r18, java.lang.Object r19) {
            r0 = r18 & 32
            r1 = 0
            if (r0 == 0) goto L7
            r8 = r1
            goto L9
        L7:
            r8 = r16
        L9:
            r0 = r18 & 64
            if (r0 == 0) goto Lf
            r9 = r1
            goto L11
        Lf:
            r9 = r17
        L11:
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            long r0 = r2.m1267updateSelectionSsLRf8(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    public final boolean canCopy() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r2.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            long r0 = r0.m1108getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 != 0) goto L16
            boolean r0 = r2.isPassword
            if (r0 != 0) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            return r0
    }

    public final boolean canCut() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r2.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            long r0 = r0.m1108getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 != 0) goto L1c
            boolean r0 = r2.getEditable()
            if (r0 == 0) goto L1c
            boolean r0 = r2.isPassword
            if (r0 != 0) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            return r0
    }

    public final boolean canPaste() {
            r4 = this;
            boolean r0 = r4.getEditable()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.ui.platform.ClipboardManager r0 = r4.clipboardManager
            r2 = 1
            if (r0 == 0) goto L14
            boolean r0 = r0.hasText()
            if (r0 != r2) goto L14
            return r2
        L14:
            kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.content.internal.ReceiveContentConfiguration> r0 = r4.receiveContentConfiguration
            r3 = 0
            if (r0 == 0) goto L20
            java.lang.Object r0 = r0.invoke()
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r0 = (androidx.compose.foundation.content.internal.ReceiveContentConfiguration) r0
            goto L21
        L20:
            r0 = r3
        L21:
            if (r0 == 0) goto L2e
            androidx.compose.ui.platform.ClipboardManager r0 = r4.clipboardManager
            if (r0 == 0) goto L2b
            androidx.compose.ui.platform.ClipEntry r3 = r0.getClip()
        L2b:
            if (r3 == 0) goto L2e
            r1 = r2
        L2e:
            return r1
    }

    public final boolean canSelectAll() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r2.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            long r0 = r0.m1108getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5780getLengthimpl(r0)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r2.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()
            int r1 = r1.length()
            if (r0 == r1) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            return r0
    }

    public final void clearHandleDragging() {
            r2 = this;
            r0 = 0
            r2.setDraggingHandle(r0)
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            r2.m1265setRawHandleDragPositionk4lQ0M(r0)
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            r2.m1266setStartTextLayoutPositionInWindowk4lQ0M(r0)
            return
    }

    public final void copy(boolean r10) {
            r9 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r9.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            long r1 = r0.m1108getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r1 == 0) goto L11
            return
        L11:
            androidx.compose.ui.platform.ClipboardManager r1 = r9.clipboardManager
            if (r1 == 0) goto L2a
            androidx.compose.ui.text.AnnotatedString r8 = new androidx.compose.ui.text.AnnotatedString
            java.lang.CharSequence r0 = androidx.compose.foundation.text.input.TextFieldCharSequenceKt.getSelectedText(r0)
            java.lang.String r3 = r0.toString()
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r1.setText(r8)
        L2a:
            if (r10 != 0) goto L2d
            return
        L2d:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r10 = r9.textFieldState
            r10.collapseSelectionToMax()
            return
    }

    public final java.lang.Object cursorHandleGestures(androidx.compose.ui.input.pointer.PointerInputScope r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$cursorHandleGestures$2
            r1 = 0
            r0.<init>(r2, r3, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r4)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    public final void cut() {
            r9 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r9.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            long r1 = r0.m1108getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r1 == 0) goto L11
            return
        L11:
            androidx.compose.ui.platform.ClipboardManager r1 = r9.clipboardManager
            if (r1 == 0) goto L2a
            androidx.compose.ui.text.AnnotatedString r8 = new androidx.compose.ui.text.AnnotatedString
            java.lang.CharSequence r0 = androidx.compose.foundation.text.input.TextFieldCharSequenceKt.getSelectedText(r0)
            java.lang.String r3 = r0.toString()
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r1.setText(r8)
        L2a:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r9.textFieldState
            r0.deleteSelectedText()
            return
    }

    public final void deselect() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r2.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            long r0 = r0.m1108getSelectiond9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r0)
            if (r0 != 0) goto L15
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r2.textFieldState
            r0.collapseSelectionToEnd()
        L15:
            r0 = 0
            r2.setShowCursorHandle(r0)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r0 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            r2.updateTextToolbarState(r0)
            return
    }

    public final java.lang.Object detectTextFieldTapGestures(androidx.compose.ui.input.pointer.PointerInputScope r3, androidx.compose.foundation.interaction.MutableInteractionSource r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$2
            r1 = 0
            r0.<init>(r4, r2, r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3 r4 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTextFieldTapGestures$3
            r4.<init>(r5, r2, r6)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r3 = androidx.compose.foundation.gestures.TapGestureDetectorKt.detectTapAndPress(r3, r0, r4, r7)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L1a
            return r3
        L1a:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    public final java.lang.Object detectTouchMode(androidx.compose.ui.input.pointer.PointerInputScope r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$detectTouchMode$2
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = r3.awaitPointerEventScope(r0, r4)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    public final void dispose() {
            r1 = this;
            r1.hideTextToolbar()
            r0 = 0
            r1.textToolbar = r0
            r1.clipboardManager = r0
            r1.hapticFeedBack = r0
            return
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState getCursorHandleState$foundation_release(boolean r9) {
            r8 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r8.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            boolean r1 = r8.getShowCursorHandle()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r2 = r8.getDirectDragGestureInitiator()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
            if (r2 != r3) goto L14
            r2 = 1
            goto L15
        L14:
            r2 = 0
        L15:
            androidx.compose.foundation.text.Handle r3 = r8.getDraggingHandle()
            if (r1 == 0) goto L5d
            if (r2 == 0) goto L5d
            long r1 = r0.m1108getSelectiond9O1mEE()
            boolean r1 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r1 == 0) goto L5d
            boolean r1 = r0.shouldShowSelection()
            if (r1 == 0) goto L5d
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L5d
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.Cursor
            if (r3 == r0) goto L3f
            boolean r0 = r8.isCursorHandleInVisibleBounds()
            if (r0 == 0) goto L5d
        L3f:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            if (r9 == 0) goto L4c
            androidx.compose.ui.geometry.Rect r9 = r8.getCursorRect()
            long r1 = r9.m3626getBottomCenterF1C5BW0()
            goto L52
        L4c:
            androidx.compose.ui.geometry.Offset$Companion r9 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r9.m3614getUnspecifiedF1C5BW0()
        L52:
            r3 = r1
            androidx.compose.ui.text.style.ResolvedTextDirection r5 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
            r6 = 0
            r7 = 0
            r2 = 1
            r1 = r0
            r1.<init>(r2, r3, r5, r6, r7)
            return r0
        L5d:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r9 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r9 = r9.getHidden()
            return r9
    }

    public final androidx.compose.ui.geometry.Rect getCursorRect() {
            r8 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r8.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r0 = r0.getLayoutResult()
            if (r0 != 0) goto Lf
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            return r0
        Lf:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r8.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = r1.getVisualText()
            long r2 = r1.m1108getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 != 0) goto L26
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = r0.getZero()
            return r0
        L26:
            long r1 = r1.m1108getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r1)
            androidx.compose.ui.geometry.Rect r1 = r0.getCursorRect(r1)
            androidx.compose.ui.unit.Density r2 = r8.density
            float r3 = androidx.compose.foundation.text.TextFieldCursorKt.getDefaultCursorThickness()
            float r2 = r2.mo373toPx0680j_4(r3)
            androidx.compose.ui.text.TextLayoutInput r3 = r0.getLayoutInput()
            androidx.compose.ui.unit.LayoutDirection r3 = r3.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r4 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r5 = 2
            if (r3 != r4) goto L52
            float r3 = r1.getLeft()
            float r4 = (float) r5
            float r4 = r2 / r4
            float r3 = r3 + r4
            goto L5a
        L52:
            float r3 = r1.getRight()
            float r4 = (float) r5
            float r4 = r2 / r4
            float r3 = r3 - r4
        L5a:
            long r6 = r0.m5757getSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
            float r0 = (float) r0
            float r4 = (float) r5
            float r2 = r2 / r4
            float r0 = r0 - r2
            float r0 = kotlin.ranges.RangesKt.coerceAtMost(r3, r0)
            float r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r2)
            float r3 = r0 - r2
            float r0 = r0 + r2
            float r2 = r1.getTop()
            float r1 = r1.getBottom()
            androidx.compose.ui.geometry.Rect r4 = new androidx.compose.ui.geometry.Rect
            r4.<init>(r3, r2, r0, r1)
            return r4
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType getDirectDragGestureInitiator() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.directDragGestureInitiator$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType) r0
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

    /* renamed from: getHandleDragPosition-F1C5BW0  reason: not valid java name */
    public final long m1269getHandleDragPositionF1C5BW0() {
            r6 = this;
            long r0 = r6.m1261getRawHandleDragPositionF1C5BW0()
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r0)
            if (r0 == 0) goto L11
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3614getUnspecifiedF1C5BW0()
            goto L3a
        L11:
            long r0 = r6.m1262getStartTextLayoutPositionInWindowF1C5BW0()
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r0)
            if (r0 == 0) goto L26
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r6.textLayoutState
            long r1 = r6.m1261getRawHandleDragPositionF1C5BW0()
            long r0 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m1221fromDecorationToTextLayoutUv8p0NA(r0, r1)
            goto L3a
        L26:
            long r0 = r6.m1261getRawHandleDragPositionF1C5BW0()
            long r2 = r6.m1262getStartTextLayoutPositionInWindowF1C5BW0()
            long r4 = r6.m1259getCurrentTextLayoutPositionInWindowF1C5BW0()
            long r2 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r2, r4)
            long r0 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r0, r2)
        L3a:
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.foundation.content.internal.ReceiveContentConfiguration> getReceiveContentConfiguration() {
            r1 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.content.internal.ReceiveContentConfiguration> r0 = r1.receiveContentConfiguration
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState getSelectionHandleState$foundation_release(boolean r14, boolean r15) {
            r13 = this;
            if (r14 == 0) goto L5
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.SelectionStart
            goto L7
        L5:
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.SelectionEnd
        L7:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r13.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getLayoutResult()
            if (r1 != 0) goto L16
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r14 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = r14.getHidden()
            return r14
        L16:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r13.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r2.getVisualText()
            long r2 = r2.m1108getSelectiond9O1mEE()
            boolean r4 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r4 == 0) goto L2d
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r14 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = r14.getHidden()
            return r14
        L2d:
            long r4 = r13.m1260getHandlePositiontuRUvjQ(r14)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r6 = r13.getDirectDragGestureInitiator()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$InputType r7 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType.None
            if (r6 != r7) goto La3
            androidx.compose.foundation.text.Handle r6 = r13.getDraggingHandle()
            r7 = 0
            if (r6 == r0) goto L54
            androidx.compose.ui.layout.LayoutCoordinates r0 = r13.getTextLayoutCoordinates()
            if (r0 == 0) goto L51
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r0)
            if (r0 == 0) goto L51
            boolean r0 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1380containsInclusiveUv8p0NA(r0, r4)
            goto L52
        L51:
            r0 = r7
        L52:
            if (r0 == 0) goto La3
        L54:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r13.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            boolean r0 = r0.shouldShowSelection()
            if (r0 != 0) goto L67
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r14 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = r14.getHidden()
            return r14
        L67:
            if (r14 == 0) goto L6e
            int r14 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            goto L78
        L6e:
            int r14 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            int r14 = r14 + (-1)
            int r14 = java.lang.Math.max(r14, r7)
        L78:
            androidx.compose.ui.text.style.ResolvedTextDirection r10 = r1.getBidiRunDirection(r14)
            boolean r11 = androidx.compose.ui.text.TextRange.m5783getReversedimpl(r2)
            if (r15 == 0) goto L93
            androidx.compose.ui.layout.LayoutCoordinates r14 = r13.getTextLayoutCoordinates()
            if (r14 == 0) goto L99
            androidx.compose.ui.geometry.Rect r14 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r14)
            if (r14 == 0) goto L99
            long r4 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m1220coerceIn3MmeM6k(r4, r14)
            goto L99
        L93:
            androidx.compose.ui.geometry.Offset$Companion r14 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r14.m3614getUnspecifiedF1C5BW0()
        L99:
            r8 = r4
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = new androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState
            r7 = 1
            r12 = 0
            r6 = r14
            r6.<init>(r7, r8, r10, r11, r12)
            return r14
        La3:
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState$Companion r14 = androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState.Companion
            androidx.compose.foundation.text.input.internal.selection.TextFieldHandleState r14 = r14.getHidden()
            return r14
    }

    public final boolean isFocused() {
            r1 = this;
            boolean r0 = r1.isFocused
            return r0
    }

    public final boolean isInTouchMode() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isInTouchMode$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final java.lang.Object observeChanges(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1 r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2f
            goto L50
        L2f:
            r6 = move-exception
            goto L63
        L31:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2 r6 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeChanges$2     // Catch: java.lang.Throwable -> L61
            r2 = 0
            r6.<init>(r5, r2)     // Catch: java.lang.Throwable -> L61
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6     // Catch: java.lang.Throwable -> L61
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L61
            r0.label = r4     // Catch: java.lang.Throwable -> L61
            java.lang.Object r6 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r0)     // Catch: java.lang.Throwable -> L61
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r0 = r5
        L50:
            r0.setShowCursorHandle(r3)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r6 = r0.getTextToolbarState()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r6 == r1) goto L5e
            r0.hideTextToolbar()
        L5e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L61:
            r6 = move-exception
            r0 = r5
        L63:
            r0.setShowCursorHandle(r3)
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1 = r0.getTextToolbarState()
            androidx.compose.foundation.text.input.internal.selection.TextToolbarState r2 = androidx.compose.foundation.text.input.internal.selection.TextToolbarState.None
            if (r1 == r2) goto L71
            r0.hideTextToolbar()
        L71:
            throw r6
    }

    public final void paste() {
            r9 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.content.internal.ReceiveContentConfiguration> r0 = r9.receiveContentConfiguration
            if (r0 == 0) goto L54
            java.lang.Object r0 = r0.invoke()
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r0 = (androidx.compose.foundation.content.internal.ReceiveContentConfiguration) r0
            if (r0 != 0) goto Ld
            goto L54
        Ld:
            androidx.compose.ui.platform.ClipboardManager r1 = r9.clipboardManager
            if (r1 == 0) goto L50
            androidx.compose.ui.platform.ClipEntry r3 = r1.getClip()
            if (r3 != 0) goto L18
            goto L50
        L18:
            androidx.compose.ui.platform.ClipMetadata r4 = r3.getClipMetadata()
            androidx.compose.foundation.content.ReceiveContentListener r0 = r0.getReceiveContentListener()
            androidx.compose.foundation.content.TransferableContent$Source$Companion r1 = androidx.compose.foundation.content.TransferableContent.Source.Companion
            int r5 = r1.m336getClipboardkB6V9T0()
            androidx.compose.foundation.content.TransferableContent r1 = new androidx.compose.foundation.content.TransferableContent
            r7 = 8
            r8 = 0
            r6 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            androidx.compose.foundation.content.TransferableContent r0 = r0.onReceive(r1)
            if (r0 == 0) goto L4f
            androidx.compose.ui.platform.ClipEntry r0 = r0.getClipEntry()
            if (r0 == 0) goto L4f
            java.lang.String r0 = androidx.compose.foundation.content.TransferableContent_androidKt.readPlainText(r0)
            if (r0 == 0) goto L4f
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r9.textFieldState
            r2 = r0
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r4 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.NeverMerge
            r5 = 2
            r6 = 0
            r3 = 0
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState.replaceSelectedText$default(r1, r2, r3, r4, r5, r6)
        L4f:
            return
        L50:
            r9.pasteAsPlainText()
            return
        L54:
            r9.pasteAsPlainText()
            return
    }

    public final void selectAll() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r1.textFieldState
            r0.selectAll()
            return
    }

    public final java.lang.Object selectionHandleGestures(androidx.compose.ui.input.pointer.PointerInputScope r3, boolean r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    public final void setDirectDragGestureInitiator(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState.InputType r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.directDragGestureInitiator$delegate
            r0.setValue(r2)
            return
    }

    public final void setDraggingHandle(androidx.compose.foundation.text.Handle r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.draggingHandle$delegate
            r0.setValue(r2)
            return
    }

    public final void setFocused(boolean r1) {
            r0 = this;
            r0.isFocused = r1
            return
    }

    public final void setInTouchMode(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isInTouchMode$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setReceiveContentConfiguration(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.content.internal.ReceiveContentConfiguration> r1) {
            r0 = this;
            r0.receiveContentConfiguration = r1
            return
    }

    public final java.lang.Object textFieldSelectionGestures(androidx.compose.ui.input.pointer.PointerInputScope r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldMouseSelectionObserver
            r0.<init>(r2, r4)
            androidx.compose.foundation.text.selection.MouseSelectionObserver r0 = (androidx.compose.foundation.text.selection.MouseSelectionObserver) r0
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver r1 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$TextFieldTextDragObserver
            r1.<init>(r2, r4)
            androidx.compose.foundation.text.TextDragObserver r1 = (androidx.compose.foundation.text.TextDragObserver) r1
            java.lang.Object r3 = androidx.compose.foundation.text.selection.SelectionGesturesKt.selectionGesturePointerInputBtf2(r3, r0, r1, r5)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L19
            return r3
        L19:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    public final void update(androidx.compose.ui.hapticfeedback.HapticFeedback r1, androidx.compose.ui.platform.ClipboardManager r2, androidx.compose.ui.platform.TextToolbar r3, androidx.compose.ui.unit.Density r4, boolean r5, boolean r6, boolean r7) {
            r0 = this;
            if (r5 != 0) goto L5
            r0.hideTextToolbar()
        L5:
            r0.hapticFeedBack = r1
            r0.clipboardManager = r2
            r0.textToolbar = r3
            r0.density = r4
            r0.enabled = r5
            r0.readOnly = r6
            r0.isPassword = r7
            return
    }

    /* renamed from: updateHandleDragging-Uv8p0NA  reason: not valid java name */
    public final void m1270updateHandleDraggingUv8p0NA(androidx.compose.foundation.text.Handle r1, long r2) {
            r0 = this;
            r0.setDraggingHandle(r1)
            r0.m1265setRawHandleDragPositionk4lQ0M(r2)
            return
    }

    public final void updateTextToolbarState(androidx.compose.foundation.text.input.internal.selection.TextToolbarState r1) {
            r0 = this;
            r0.setTextToolbarState(r1)
            return
    }
}
