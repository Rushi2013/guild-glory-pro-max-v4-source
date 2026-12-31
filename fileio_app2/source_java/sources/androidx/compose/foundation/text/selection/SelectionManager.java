package androidx.compose.foundation.text.selection;
/* compiled from: SelectionManager.kt */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010r\u001a\u00020O2\u0006\u0010s\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\bt\u0010$J\"\u0010u\u001a\u00020\u00182\u0006\u0010v\u001a\u00020\u00112\u0006\u0010w\u001a\u00020\u0018H\u0002ø\u0001\u0000¢\u0006\u0004\bx\u0010yJ\r\u0010z\u001a\u00020OH\u0000¢\u0006\u0002\b{J\u0018\u0010|\u001a\u0004\u0018\u00010}2\u0006\u0010~\u001a\u00020\u007fH\u0000¢\u0006\u0003\b\u0080\u0001J\f\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0002J\u0012\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0084\u0001H\u0000¢\u0006\u0003\b\u0085\u0001J/\u0010\u0086\u0001\u001a\u00020W2\u0006\u0010s\u001a\u00020\u00182\u0007\u0010\u0087\u0001\u001a\u00020\u00182\u0007\u0010\u0088\u0001\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008b\u0001\u001a\u00030\u008c\u00012\u0007\u0010\u0088\u0001\u001a\u00020\u0007J\u000f\u0010\u008d\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b\u008e\u0001J\u000f\u0010\u008f\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b\u0090\u0001J\u000f\u0010\u0091\u0001\u001a\u00020\u0007H\u0000¢\u0006\u0003\b\u0092\u0001J\u0007\u0010\u0093\u0001\u001a\u00020OJ\u000f\u0010\u0094\u0001\u001a\u00020\u0011H\u0000¢\u0006\u0003\b\u0095\u0001J\u000f\u0010\u0096\u0001\u001a\u00020OH\u0000¢\u0006\u0003\b\u0097\u0001J:\u0010\u0098\u0001\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\t0\u009a\u00010\u0099\u00012\b\u0010\u009b\u0001\u001a\u00030\u009c\u00012\t\u0010\u009d\u0001\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0003\b\u009e\u0001J\u001b\u0010\u009f\u0001\u001a\u00020O2\u0007\u0010 \u0001\u001a\u00020W2\u0007\u0010¡\u0001\u001a\u00020\tH\u0002J\u000f\u0010¢\u0001\u001a\u00020\u0007H\u0001¢\u0006\u0003\b£\u0001J0\u0010¤\u0001\u001a\u00020O2\u0006\u0010s\u001a\u00020\u00182\u0007\u0010\u0088\u0001\u001a\u00020\u00072\b\u0010¥\u0001\u001a\u00030¦\u0001H\u0002ø\u0001\u0000¢\u0006\u0006\b§\u0001\u0010¨\u0001J\t\u0010©\u0001\u001a\u00020OH\u0002J\t\u0010ª\u0001\u001a\u00020OH\u0002J9\u0010«\u0001\u001a\u00020\u00072\u0006\u0010s\u001a\u00020\u00182\u0007\u0010\u0087\u0001\u001a\u00020\u00182\u0007\u0010\u0088\u0001\u001a\u00020\u00072\b\u0010¥\u0001\u001a\u00030¦\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J;\u0010«\u0001\u001a\u00020\u00072\t\u0010®\u0001\u001a\u0004\u0018\u00010\u00182\u0006\u0010U\u001a\u00020\u00182\u0007\u0010\u0088\u0001\u001a\u00020\u00072\b\u0010¥\u0001\u001a\u00030¦\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b¯\u0001\u0010°\u0001J\t\u0010±\u0001\u001a\u00020OH\u0002J*\u0010²\u0001\u001a\u00020O*\u00030³\u00012\u0013\u0010´\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020O0NH\u0082@¢\u0006\u0003\u0010µ\u0001J\u001d\u0010¶\u0001\u001a\u00020J*\u00020J2\u000e\u0010·\u0001\u001a\t\u0012\u0004\u0012\u00020O0¸\u0001H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R5\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR1\u0010 \u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188@@BX\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R1\u0010&\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00188@@BX\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R/\u0010+\u001a\u0004\u0018\u00010*2\b\u0010\u0017\u001a\u0004\u0018\u00010*8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u001f\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R5\u00101\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b4\u0010\u001f\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001dR\u001a\u00105\u001a\u000206X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R+\u0010A\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010\u001f\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010G\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010C\"\u0004\bH\u0010ER\u0011\u0010I\u001a\u00020J8F¢\u0006\u0006\u001a\u0004\bK\u0010LR@\u0010P\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020O0N2\u0014\u0010M\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020O0N@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u0016\u0010U\u001a\u0004\u0018\u00010\u0018X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R&\u0010V\u001a\u0004\u0018\u00010W8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010^\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010c\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bd\u0010CR$\u0010e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007@@X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010C\"\u0004\bg\u0010ER5\u0010h\u001a\u0004\u0018\u00010\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u00188F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bk\u0010\u001f\u001a\u0004\bi\u0010\u001b\"\u0004\bj\u0010\u001dR\u001c\u0010l\u001a\u0004\u0018\u00010mX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010o\"\u0004\bp\u0010q\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¹\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionManager;", "", "selectionRegistrar", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "(Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;)V", "_isInTouchMode", "Landroidx/compose/runtime/MutableState;", "", "_selection", "Landroidx/compose/foundation/text/selection/Selection;", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "getClipboardManager", "()Landroidx/compose/ui/platform/ClipboardManager;", "setClipboardManager", "(Landroidx/compose/ui/platform/ClipboardManager;)V", "value", "Landroidx/compose/ui/layout/LayoutCoordinates;", "containerLayoutCoordinates", "getContainerLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setContainerLayoutCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "<set-?>", "Landroidx/compose/ui/geometry/Offset;", "currentDragPosition", "getCurrentDragPosition-_m7T9-E", "()Landroidx/compose/ui/geometry/Offset;", "setCurrentDragPosition-_kEHs6E", "(Landroidx/compose/ui/geometry/Offset;)V", "currentDragPosition$delegate", "Landroidx/compose/runtime/MutableState;", "dragBeginPosition", "getDragBeginPosition-F1C5BW0$foundation_release", "()J", "setDragBeginPosition-k-4lQ0M", "(J)V", "dragBeginPosition$delegate", "dragTotalDistance", "getDragTotalDistance-F1C5BW0$foundation_release", "setDragTotalDistance-k-4lQ0M", "dragTotalDistance$delegate", "Landroidx/compose/foundation/text/Handle;", "draggingHandle", "getDraggingHandle", "()Landroidx/compose/foundation/text/Handle;", "setDraggingHandle", "(Landroidx/compose/foundation/text/Handle;)V", "draggingHandle$delegate", "endHandlePosition", "getEndHandlePosition-_m7T9-E", "setEndHandlePosition-_kEHs6E", "endHandlePosition$delegate", "focusRequester", "Landroidx/compose/ui/focus/FocusRequester;", "getFocusRequester", "()Landroidx/compose/ui/focus/FocusRequester;", "setFocusRequester", "(Landroidx/compose/ui/focus/FocusRequester;)V", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "setHapticFeedBack", "(Landroidx/compose/ui/hapticfeedback/HapticFeedback;)V", "hasFocus", "getHasFocus", "()Z", "setHasFocus", "(Z)V", "hasFocus$delegate", "isInTouchMode", "setInTouchMode", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "newOnSelectionChange", "Lkotlin/Function1;", "", "onSelectionChange", "getOnSelectionChange", "()Lkotlin/jvm/functions/Function1;", "setOnSelectionChange", "(Lkotlin/jvm/functions/Function1;)V", "previousPosition", "previousSelectionLayout", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "getPreviousSelectionLayout$foundation_release$annotations", "()V", "getPreviousSelectionLayout$foundation_release", "()Landroidx/compose/foundation/text/selection/SelectionLayout;", "setPreviousSelectionLayout$foundation_release", "(Landroidx/compose/foundation/text/selection/SelectionLayout;)V", "selection", "getSelection", "()Landroidx/compose/foundation/text/selection/Selection;", "setSelection", "(Landroidx/compose/foundation/text/selection/Selection;)V", "shouldShowMagnifier", "getShouldShowMagnifier", "showToolbar", "getShowToolbar$foundation_release", "setShowToolbar$foundation_release", "startHandlePosition", "getStartHandlePosition-_m7T9-E", "setStartHandlePosition-_kEHs6E", "startHandlePosition$delegate", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "setTextToolbar", "(Landroidx/compose/ui/platform/TextToolbar;)V", "contextMenuOpenAdjustment", "position", "contextMenuOpenAdjustment-k-4lQ0M", "convertToContainerCoordinates", "layoutCoordinates", "offset", "convertToContainerCoordinates-R5De75A", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "copy", "copy$foundation_release", "getAnchorSelectable", "Landroidx/compose/foundation/text/selection/Selectable;", "anchor", "Landroidx/compose/foundation/text/selection/Selection$AnchorInfo;", "getAnchorSelectable$foundation_release", "getContentRect", "Landroidx/compose/ui/geometry/Rect;", "getSelectedText", "Landroidx/compose/ui/text/AnnotatedString;", "getSelectedText$foundation_release", "getSelectionLayout", "previousHandlePosition", "isStartHandle", "getSelectionLayout-Wko1d7g", "(JJZ)Landroidx/compose/foundation/text/selection/SelectionLayout;", "handleDragObserver", "Landroidx/compose/foundation/text/TextDragObserver;", "isEntireContainerSelected", "isEntireContainerSelected$foundation_release", "isNonEmptySelection", "isNonEmptySelection$foundation_release", "isTriviallyCollapsedSelection", "isTriviallyCollapsedSelection$foundation_release", "onRelease", "requireContainerCoordinates", "requireContainerCoordinates$foundation_release", "selectAll", "selectAll$foundation_release", "selectAllInSelectable", "Lkotlin/Pair;", "Landroidx/collection/LongObjectMap;", "selectableId", "", "previousSelection", "selectAllInSelectable$foundation_release", "selectionChanged", "selectionLayout", "newSelection", "shouldPerformHaptics", "shouldPerformHaptics$foundation_release", "startSelection", "adjustment", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "startSelection-9KIMszo", "(JZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)V", "toolbarCopy", "updateHandleOffsets", "updateSelection", "updateSelection-jyLRC_s$foundation_release", "(JJZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "newPosition", "updateSelection-qNKwrvQ$foundation_release", "(Landroidx/compose/ui/geometry/Offset;JZLandroidx/compose/foundation/text/selection/SelectionAdjustment;)Z", "updateSelectionToolbar", "detectNonConsumingTap", "Landroidx/compose/ui/input/pointer/PointerInputScope;", "onTap", "(Landroidx/compose/ui/input/pointer/PointerInputScope;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onClearSelectionRequested", "block", "Lkotlin/Function0;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionManager {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableState<java.lang.Boolean> _isInTouchMode;
    private final androidx.compose.runtime.MutableState<androidx.compose.foundation.text.selection.Selection> _selection;
    private androidx.compose.ui.platform.ClipboardManager clipboardManager;
    private androidx.compose.ui.layout.LayoutCoordinates containerLayoutCoordinates;
    private final androidx.compose.runtime.MutableState currentDragPosition$delegate;
    private final androidx.compose.runtime.MutableState dragBeginPosition$delegate;
    private final androidx.compose.runtime.MutableState dragTotalDistance$delegate;
    private final androidx.compose.runtime.MutableState draggingHandle$delegate;
    private final androidx.compose.runtime.MutableState endHandlePosition$delegate;
    private androidx.compose.ui.focus.FocusRequester focusRequester;
    private androidx.compose.ui.hapticfeedback.HapticFeedback hapticFeedBack;
    private final androidx.compose.runtime.MutableState hasFocus$delegate;
    private kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.Selection, kotlin.Unit> onSelectionChange;
    private androidx.compose.ui.geometry.Offset previousPosition;
    private androidx.compose.foundation.text.selection.SelectionLayout previousSelectionLayout;
    private final androidx.compose.foundation.text.selection.SelectionRegistrarImpl selectionRegistrar;
    private boolean showToolbar;
    private final androidx.compose.runtime.MutableState startHandlePosition$delegate;
    private androidx.compose.ui.platform.TextToolbar textToolbar;








    static {
            return
    }

    public SelectionManager(androidx.compose.foundation.text.selection.SelectionRegistrarImpl r5) {
            r4 = this;
            r4.<init>()
            r4.selectionRegistrar = r5
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r4._selection = r2
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r0, r1, r0)
            r4._isInTouchMode = r2
            androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$1 r2 = new androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$1
            r2.<init>(r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r4.onSelectionChange = r2
            androidx.compose.ui.focus.FocusRequester r2 = new androidx.compose.ui.focus.FocusRequester
            r2.<init>()
            r4.focusRequester = r2
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r0, r1, r0)
            r4.hasFocus$delegate = r2
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r0, r1, r0)
            r4.dragBeginPosition$delegate = r2
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r0, r1, r0)
            r4.dragTotalDistance$delegate = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r4.startHandlePosition$delegate = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r4.endHandlePosition$delegate = r2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r4.draggingHandle$delegate = r2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r4.currentDragPosition$delegate = r0
            androidx.compose.foundation.text.selection.SelectionManager$1 r0 = new androidx.compose.foundation.text.selection.SelectionManager$1
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r5.setOnPositionChangeCallback$foundation_release(r0)
            androidx.compose.foundation.text.selection.SelectionManager$2 r0 = new androidx.compose.foundation.text.selection.SelectionManager$2
            r0.<init>(r4)
            kotlin.jvm.functions.Function4 r0 = (kotlin.jvm.functions.Function4) r0
            r5.setOnSelectionUpdateStartCallback$foundation_release(r0)
            androidx.compose.foundation.text.selection.SelectionManager$3 r0 = new androidx.compose.foundation.text.selection.SelectionManager$3
            r0.<init>(r4)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.setOnSelectionUpdateSelectAll$foundation_release(r0)
            androidx.compose.foundation.text.selection.SelectionManager$4 r0 = new androidx.compose.foundation.text.selection.SelectionManager$4
            r0.<init>(r4)
            kotlin.jvm.functions.Function6 r0 = (kotlin.jvm.functions.Function6) r0
            r5.setOnSelectionUpdateCallback$foundation_release(r0)
            androidx.compose.foundation.text.selection.SelectionManager$5 r0 = new androidx.compose.foundation.text.selection.SelectionManager$5
            r0.<init>(r4)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r5.setOnSelectionUpdateEndCallback$foundation_release(r0)
            androidx.compose.foundation.text.selection.SelectionManager$6 r0 = new androidx.compose.foundation.text.selection.SelectionManager$6
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r5.setOnSelectableChangeCallback$foundation_release(r0)
            androidx.compose.foundation.text.selection.SelectionManager$7 r0 = new androidx.compose.foundation.text.selection.SelectionManager$7
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r5.setAfterSelectableUnsubscribe$foundation_release(r0)
            return
    }

    /* renamed from: access$convertToContainerCoordinates-R5De75A  reason: not valid java name */
    public static final /* synthetic */ long m1352access$convertToContainerCoordinatesR5De75A(androidx.compose.foundation.text.selection.SelectionManager r0, androidx.compose.ui.layout.LayoutCoordinates r1, long r2) {
            long r0 = r0.m1359convertToContainerCoordinatesR5De75A(r1, r2)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$detectNonConsumingTap(androidx.compose.foundation.text.selection.SelectionManager r0, androidx.compose.ui.input.pointer.PointerInputScope r1, kotlin.jvm.functions.Function1 r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.detectNonConsumingTap(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.selection.SelectionRegistrarImpl access$getSelectionRegistrar$p(androidx.compose.foundation.text.selection.SelectionManager r0) {
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r0.selectionRegistrar
            return r0
    }

    /* renamed from: access$setCurrentDragPosition-_kEHs6E  reason: not valid java name */
    public static final /* synthetic */ void m1353access$setCurrentDragPosition_kEHs6E(androidx.compose.foundation.text.selection.SelectionManager r0, androidx.compose.ui.geometry.Offset r1) {
            r0.m1361setCurrentDragPosition_kEHs6E(r1)
            return
    }

    /* renamed from: access$setDragBeginPosition-k-4lQ0M  reason: not valid java name */
    public static final /* synthetic */ void m1354access$setDragBeginPositionk4lQ0M(androidx.compose.foundation.text.selection.SelectionManager r0, long r1) {
            r0.m1362setDragBeginPositionk4lQ0M(r1)
            return
    }

    /* renamed from: access$setDragTotalDistance-k-4lQ0M  reason: not valid java name */
    public static final /* synthetic */ void m1355access$setDragTotalDistancek4lQ0M(androidx.compose.foundation.text.selection.SelectionManager r0, long r1) {
            r0.m1363setDragTotalDistancek4lQ0M(r1)
            return
    }

    public static final /* synthetic */ void access$setDraggingHandle(androidx.compose.foundation.text.selection.SelectionManager r0, androidx.compose.foundation.text.Handle r1) {
            r0.setDraggingHandle(r1)
            return
    }

    /* renamed from: access$setEndHandlePosition-_kEHs6E  reason: not valid java name */
    public static final /* synthetic */ void m1356access$setEndHandlePosition_kEHs6E(androidx.compose.foundation.text.selection.SelectionManager r0, androidx.compose.ui.geometry.Offset r1) {
            r0.m1364setEndHandlePosition_kEHs6E(r1)
            return
    }

    /* renamed from: access$setStartHandlePosition-_kEHs6E  reason: not valid java name */
    public static final /* synthetic */ void m1357access$setStartHandlePosition_kEHs6E(androidx.compose.foundation.text.selection.SelectionManager r0, androidx.compose.ui.geometry.Offset r1) {
            r0.m1365setStartHandlePosition_kEHs6E(r1)
            return
    }

    /* renamed from: access$startSelection-9KIMszo  reason: not valid java name */
    public static final /* synthetic */ void m1358access$startSelection9KIMszo(androidx.compose.foundation.text.selection.SelectionManager r0, long r1, boolean r3, androidx.compose.foundation.text.selection.SelectionAdjustment r4) {
            r0.m1366startSelection9KIMszo(r1, r3, r4)
            return
    }

    public static final /* synthetic */ void access$toolbarCopy(androidx.compose.foundation.text.selection.SelectionManager r0) {
            r0.toolbarCopy()
            return
    }

    public static final /* synthetic */ void access$updateHandleOffsets(androidx.compose.foundation.text.selection.SelectionManager r0) {
            r0.updateHandleOffsets()
            return
    }

    public static final /* synthetic */ void access$updateSelectionToolbar(androidx.compose.foundation.text.selection.SelectionManager r0) {
            r0.updateSelectionToolbar()
            return
    }

    /* renamed from: convertToContainerCoordinates-R5De75A  reason: not valid java name */
    private final long m1359convertToContainerCoordinatesR5De75A(androidx.compose.ui.layout.LayoutCoordinates r2, long r3) {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.containerLayoutCoordinates
            if (r0 == 0) goto L14
            boolean r0 = r0.isAttached()
            if (r0 != 0) goto Lb
            goto L14
        Lb:
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.requireContainerCoordinates$foundation_release()
            long r2 = r0.mo5184localPositionOfR5De75A(r2, r3)
            return r2
        L14:
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3614getUnspecifiedF1C5BW0()
            return r2
    }

    private final java.lang.Object detectNonConsumingTap(androidx.compose.ui.input.pointer.PointerInputScope r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.foundation.text.selection.SelectionManager$detectNonConsumingTap$2 r0 = new androidx.compose.foundation.text.selection.SelectionManager$detectNonConsumingTap$2
            r1 = 0
            r0.<init>(r4, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.Object r3 = androidx.compose.foundation.gestures.ForEachGestureKt.awaitEachGesture(r3, r0, r5)
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r3 != r4) goto L13
            return r3
        L13:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
    }

    private final androidx.compose.ui.geometry.Rect getContentRect() {
            r10 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r10.getSelection()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.ui.layout.LayoutCoordinates r0 = r10.containerLayoutCoordinates
            if (r0 != 0) goto Ld
            return r1
        Ld:
            boolean r2 = r0.isAttached()
            if (r2 != 0) goto L14
            return r1
        L14:
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r2 = r10.selectionRegistrar
            androidx.compose.ui.layout.LayoutCoordinates r3 = r10.requireContainerCoordinates$foundation_release()
            java.util.List r2 = r2.sort(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            int r4 = r2.size()
            r3.<init>(r4)
            int r4 = r2.size()
            r5 = 0
        L2c:
            if (r5 >= r4) goto L57
            java.lang.Object r6 = r2.get(r5)
            androidx.compose.foundation.text.selection.Selectable r6 = (androidx.compose.foundation.text.selection.Selectable) r6
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r7 = r10.selectionRegistrar
            androidx.collection.LongObjectMap r7 = r7.getSubselections()
            long r8 = r6.getSelectableId()
            java.lang.Object r7 = r7.get(r8)
            androidx.compose.foundation.text.selection.Selection r7 = (androidx.compose.foundation.text.selection.Selection) r7
            if (r7 == 0) goto L4b
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r7)
            goto L4c
        L4b:
            r6 = r1
        L4c:
            if (r6 == 0) goto L54
            r7 = r3
            java.util.Collection r7 = (java.util.Collection) r7
            r7.add(r6)
        L54:
            int r5 = r5 + 1
            goto L2c
        L57:
            java.util.List r3 = (java.util.List) r3
            java.util.List r2 = androidx.compose.foundation.text.selection.SelectionManagerKt.access$firstAndLast(r3)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L64
            return r1
        L64:
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.foundation.text.selection.SelectionManagerKt.getSelectedRegionRect(r2, r0)
            androidx.compose.ui.geometry.Rect r3 = androidx.compose.foundation.text.selection.SelectionManagerKt.access$getInvertedInfiniteRect$p()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L73
            return r1
        L73:
            androidx.compose.ui.geometry.Rect r3 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r0)
            androidx.compose.ui.geometry.Rect r2 = r3.intersect(r2)
            float r3 = r2.getWidth()
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 < 0) goto Lac
            float r3 = r2.getHeight()
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L8d
            goto Lac
        L8d:
            long r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInRoot(r0)
            androidx.compose.ui.geometry.Rect r3 = r2.m3636translatek4lQ0M(r0)
            float r0 = r3.getBottom()
            float r1 = androidx.compose.foundation.text.selection.SelectionHandlesKt.getHandleHeight()
            r2 = 4
            float r2 = (float) r2
            float r1 = r1 * r2
            float r7 = r0 + r1
            r8 = 7
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.copy$default(r3, r4, r5, r6, r7, r8, r9)
            return r0
        Lac:
            return r1
    }

    public static /* synthetic */ void getPreviousSelectionLayout$foundation_release$annotations() {
            return
    }

    /* renamed from: getSelectionLayout-Wko1d7g  reason: not valid java name */
    private final androidx.compose.foundation.text.selection.SelectionLayout m1360getSelectionLayoutWko1d7g(long r15, long r17, boolean r19) {
            r14 = this;
            androidx.compose.ui.layout.LayoutCoordinates r5 = r14.requireContainerCoordinates$foundation_release()
            r10 = r14
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r10.selectionRegistrar
            java.util.List r11 = r0.sort(r5)
            androidx.collection.MutableLongIntMap r0 = androidx.collection.LongIntMapKt.mutableLongIntMapOf()
            int r1 = r11.size()
            r12 = 0
            r2 = r12
        L15:
            if (r2 >= r1) goto L27
            java.lang.Object r3 = r11.get(r2)
            androidx.compose.foundation.text.selection.Selectable r3 = (androidx.compose.foundation.text.selection.Selectable) r3
            long r3 = r3.getSelectableId()
            r0.set(r3, r2)
            int r2 = r2 + 1
            goto L15
        L27:
            androidx.compose.foundation.text.selection.SelectionManager$getSelectionLayout-Wko1d7g$$inlined$compareBy$1 r1 = new androidx.compose.foundation.text.selection.SelectionManager$getSelectionLayout-Wko1d7g$$inlined$compareBy$1
            r1.<init>(r0)
            r8 = r1
            java.util.Comparator r8 = (java.util.Comparator) r8
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r17)
            if (r0 == 0) goto L37
            r0 = 0
            goto L3b
        L37:
            androidx.compose.foundation.text.selection.Selection r0 = r14.getSelection()
        L3b:
            r7 = r0
            androidx.compose.foundation.text.selection.SelectionLayoutBuilder r13 = new androidx.compose.foundation.text.selection.SelectionLayoutBuilder
            r9 = 0
            r0 = r13
            r1 = r15
            r3 = r17
            r6 = r19
            r0.<init>(r1, r3, r5, r6, r7, r8, r9)
            int r0 = r11.size()
        L4c:
            if (r12 >= r0) goto L5a
            java.lang.Object r1 = r11.get(r12)
            androidx.compose.foundation.text.selection.Selectable r1 = (androidx.compose.foundation.text.selection.Selectable) r1
            r1.appendSelectableInfoToBuilder(r13)
            int r12 = r12 + 1
            goto L4c
        L5a:
            androidx.compose.foundation.text.selection.SelectionLayout r0 = r13.build()
            return r0
    }

    private final boolean getShouldShowMagnifier() {
            r1 = this;
            androidx.compose.foundation.text.Handle r0 = r1.getDraggingHandle()
            if (r0 == 0) goto L14
            boolean r0 = r1.isInTouchMode()
            if (r0 == 0) goto L14
            boolean r0 = r1.isTriviallyCollapsedSelection$foundation_release()
            if (r0 != 0) goto L14
            r0 = 1
            goto L15
        L14:
            r0 = 0
        L15:
            return r0
    }

    private final androidx.compose.ui.Modifier onClearSelectionRequested(androidx.compose.ui.Modifier r4, kotlin.jvm.functions.Function0<kotlin.Unit> r5) {
            r3 = this;
            boolean r0 = r3.getHasFocus()
            if (r0 == 0) goto L14
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1 r1 = new androidx.compose.foundation.text.selection.SelectionManager$onClearSelectionRequested$1
            r2 = 0
            r1.<init>(r3, r5, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r4, r0, r1)
        L14:
            return r4
    }

    private final void selectionChanged(androidx.compose.foundation.text.selection.SelectionLayout r3, androidx.compose.foundation.text.selection.Selection r4) {
            r2 = this;
            boolean r0 = r2.shouldPerformHaptics$foundation_release()
            if (r0 == 0) goto L13
            androidx.compose.ui.hapticfeedback.HapticFeedback r0 = r2.hapticFeedBack
            if (r0 == 0) goto L13
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r1 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r1 = r1.m4576getTextHandleMove5zf0vsI()
            r0.mo4567performHapticFeedbackCdsT49E(r1)
        L13:
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r2.selectionRegistrar
            androidx.collection.LongObjectMap r3 = r3.createSubSelections(r4)
            r0.setSubselections(r3)
            kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.Selection, kotlin.Unit> r3 = r2.onSelectionChange
            r3.invoke(r4)
            return
    }

    /* renamed from: setCurrentDragPosition-_kEHs6E  reason: not valid java name */
    private final void m1361setCurrentDragPosition_kEHs6E(androidx.compose.ui.geometry.Offset r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentDragPosition$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: setDragBeginPosition-k-4lQ0M  reason: not valid java name */
    private final void m1362setDragBeginPositionk4lQ0M(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.dragBeginPosition$delegate
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r0.setValue(r2)
            return
    }

    /* renamed from: setDragTotalDistance-k-4lQ0M  reason: not valid java name */
    private final void m1363setDragTotalDistancek4lQ0M(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.dragTotalDistance$delegate
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r0.setValue(r2)
            return
    }

    private final void setDraggingHandle(androidx.compose.foundation.text.Handle r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.draggingHandle$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: setEndHandlePosition-_kEHs6E  reason: not valid java name */
    private final void m1364setEndHandlePosition_kEHs6E(androidx.compose.ui.geometry.Offset r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.endHandlePosition$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: setStartHandlePosition-_kEHs6E  reason: not valid java name */
    private final void m1365setStartHandlePosition_kEHs6E(androidx.compose.ui.geometry.Offset r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.startHandlePosition$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: startSelection-9KIMszo  reason: not valid java name */
    private final void m1366startSelection9KIMszo(long r9, boolean r11, androidx.compose.foundation.text.selection.SelectionAdjustment r12) {
            r8 = this;
            r0 = 0
            r8.previousSelectionLayout = r0
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r0.m3614getUnspecifiedF1C5BW0()
            r1 = r8
            r2 = r9
            r6 = r11
            r7 = r12
            r1.m1373updateSelectionjyLRC_s$foundation_release(r2, r4, r6, r7)
            return
    }

    private final void toolbarCopy() {
            r0 = this;
            r0.copy$foundation_release()
            r0.onRelease()
            return
    }

    private final void updateHandleOffsets() {
            r11 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r11.getSelection()
            androidx.compose.ui.layout.LayoutCoordinates r1 = r11.containerLayoutCoordinates
            r2 = 0
            if (r0 == 0) goto L14
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r0.getStart()
            if (r3 == 0) goto L14
            androidx.compose.foundation.text.selection.Selectable r3 = r11.getAnchorSelectable$foundation_release(r3)
            goto L15
        L14:
            r3 = r2
        L15:
            if (r0 == 0) goto L22
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r4 = r0.getEnd()
            if (r4 == 0) goto L22
            androidx.compose.foundation.text.selection.Selectable r4 = r11.getAnchorSelectable$foundation_release(r4)
            goto L23
        L22:
            r4 = r2
        L23:
            if (r3 == 0) goto L2a
            androidx.compose.ui.layout.LayoutCoordinates r5 = r3.getLayoutCoordinates()
            goto L2b
        L2a:
            r5 = r2
        L2b:
            if (r4 == 0) goto L32
            androidx.compose.ui.layout.LayoutCoordinates r6 = r4.getLayoutCoordinates()
            goto L33
        L32:
            r6 = r2
        L33:
            if (r0 == 0) goto La0
            if (r1 == 0) goto La0
            boolean r7 = r1.isAttached()
            if (r7 == 0) goto La0
            if (r5 != 0) goto L42
            if (r6 != 0) goto L42
            goto La0
        L42:
            androidx.compose.ui.geometry.Rect r7 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r1)
            if (r5 == 0) goto L6f
            r8 = 1
            long r8 = r3.mo1328getHandlePositiondBAh8RU(r0, r8)
            boolean r3 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r8)
            if (r3 == 0) goto L54
            goto L6f
        L54:
            long r8 = r1.mo5184localPositionOfR5De75A(r5, r8)
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r8)
            long r8 = r3.m3609unboximpl()
            androidx.compose.foundation.text.Handle r5 = r11.getDraggingHandle()
            androidx.compose.foundation.text.Handle r10 = androidx.compose.foundation.text.Handle.SelectionStart
            if (r5 == r10) goto L70
            boolean r5 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1380containsInclusiveUv8p0NA(r7, r8)
            if (r5 == 0) goto L6f
            goto L70
        L6f:
            r3 = r2
        L70:
            r11.m1365setStartHandlePosition_kEHs6E(r3)
            if (r6 == 0) goto L9c
            r3 = 0
            long r3 = r4.mo1328getHandlePositiondBAh8RU(r0, r3)
            boolean r0 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r3)
            if (r0 == 0) goto L81
            goto L9c
        L81:
            long r0 = r1.mo5184localPositionOfR5De75A(r6, r3)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            long r3 = r0.m3609unboximpl()
            androidx.compose.foundation.text.Handle r1 = r11.getDraggingHandle()
            androidx.compose.foundation.text.Handle r5 = androidx.compose.foundation.text.Handle.SelectionEnd
            if (r1 == r5) goto L9b
            boolean r1 = androidx.compose.foundation.text.selection.SelectionManagerKt.m1380containsInclusiveUv8p0NA(r7, r3)
            if (r1 == 0) goto L9c
        L9b:
            r2 = r0
        L9c:
            r11.m1364setEndHandlePosition_kEHs6E(r2)
            return
        La0:
            r11.m1365setStartHandlePosition_kEHs6E(r2)
            r11.m1364setEndHandlePosition_kEHs6E(r2)
            return
    }

    private final void updateSelectionToolbar() {
            r9 = this;
            boolean r0 = r9.getHasFocus()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.compose.ui.platform.TextToolbar r1 = r9.textToolbar
            if (r1 != 0) goto Lc
            return
        Lc:
            boolean r0 = r9.showToolbar
            if (r0 == 0) goto L4a
            boolean r0 = r9.isInTouchMode()
            if (r0 == 0) goto L4a
            androidx.compose.ui.geometry.Rect r2 = r9.getContentRect()
            if (r2 != 0) goto L1d
            return
        L1d:
            boolean r0 = r9.isNonEmptySelection$foundation_release()
            r3 = 0
            if (r0 == 0) goto L2c
            androidx.compose.foundation.text.selection.SelectionManager$updateSelectionToolbar$1 r0 = new androidx.compose.foundation.text.selection.SelectionManager$updateSelectionToolbar$1
            r0.<init>(r9)
            kotlin.reflect.KFunction r0 = (kotlin.reflect.KFunction) r0
            goto L2d
        L2c:
            r0 = r3
        L2d:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            boolean r4 = r9.isEntireContainerSelected$foundation_release()
            if (r4 == 0) goto L36
            goto L3d
        L36:
            androidx.compose.foundation.text.selection.SelectionManager$updateSelectionToolbar$2 r3 = new androidx.compose.foundation.text.selection.SelectionManager$updateSelectionToolbar$2
            r3.<init>(r9)
            kotlin.reflect.KFunction r3 = (kotlin.reflect.KFunction) r3
        L3d:
            r6 = r3
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r7 = 12
            r8 = 0
            r4 = 0
            r5 = 0
            r3 = r0
            androidx.compose.ui.platform.TextToolbar.showMenu$default(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L55
        L4a:
            androidx.compose.ui.platform.TextToolbarStatus r0 = r1.getStatus()
            androidx.compose.ui.platform.TextToolbarStatus r2 = androidx.compose.ui.platform.TextToolbarStatus.Shown
            if (r0 != r2) goto L55
            r1.hide()
        L55:
            return
    }

    /* renamed from: contextMenuOpenAdjustment-k-4lQ0M  reason: not valid java name */
    public final void m1367contextMenuOpenAdjustmentk4lQ0M(long r5) {
            r4 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r4.getSelection()
            r1 = 1
            if (r0 == 0) goto L10
            long r2 = r0.m1334toTextRanged9O1mEE()
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 == 0) goto L1c
            androidx.compose.foundation.text.selection.SelectionAdjustment$Companion r0 = androidx.compose.foundation.text.selection.SelectionAdjustment.Companion
            androidx.compose.foundation.text.selection.SelectionAdjustment r0 = r0.getWord()
            r4.m1366startSelection9KIMszo(r5, r1, r0)
        L1c:
            return
    }

    public final void copy$foundation_release() {
            r2 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r2.getSelectedText$foundation_release()
            if (r0 == 0) goto L1a
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L10
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == 0) goto L1a
            androidx.compose.ui.platform.ClipboardManager r1 = r2.clipboardManager
            if (r1 == 0) goto L1a
            r1.setText(r0)
        L1a:
            return
    }

    public final androidx.compose.foundation.text.selection.Selectable getAnchorSelectable$foundation_release(androidx.compose.foundation.text.selection.Selection.AnchorInfo r4) {
            r3 = this;
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r3.selectionRegistrar
            androidx.collection.LongObjectMap r0 = r0.getSelectableMap$foundation_release()
            long r1 = r4.getSelectableId()
            java.lang.Object r4 = r0.get(r1)
            androidx.compose.foundation.text.selection.Selectable r4 = (androidx.compose.foundation.text.selection.Selectable) r4
            return r4
    }

    public final androidx.compose.ui.platform.ClipboardManager getClipboardManager() {
            r1 = this;
            androidx.compose.ui.platform.ClipboardManager r0 = r1.clipboardManager
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getContainerLayoutCoordinates() {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.containerLayoutCoordinates
            return r0
    }

    /* renamed from: getCurrentDragPosition-_m7T9-E  reason: not valid java name */
    public final androidx.compose.ui.geometry.Offset m1368getCurrentDragPosition_m7T9E() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.currentDragPosition$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            return r0
    }

    /* renamed from: getDragBeginPosition-F1C5BW0$foundation_release  reason: not valid java name */
    public final long m1369getDragBeginPositionF1C5BW0$foundation_release() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.dragBeginPosition$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            long r0 = r0.m3609unboximpl()
            return r0
    }

    /* renamed from: getDragTotalDistance-F1C5BW0$foundation_release  reason: not valid java name */
    public final long m1370getDragTotalDistanceF1C5BW0$foundation_release() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.dragTotalDistance$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            long r0 = r0.m3609unboximpl()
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

    /* renamed from: getEndHandlePosition-_m7T9-E  reason: not valid java name */
    public final androidx.compose.ui.geometry.Offset m1371getEndHandlePosition_m7T9E() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.endHandlePosition$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getFocusRequester() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.focusRequester
            return r0
    }

    public final androidx.compose.ui.hapticfeedback.HapticFeedback getHapticFeedBack() {
            r1 = this;
            androidx.compose.ui.hapticfeedback.HapticFeedback r0 = r1.hapticFeedBack
            return r0
    }

    public final boolean getHasFocus() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.hasFocus$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final androidx.compose.ui.Modifier getModifier() {
            r4 = this;
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.foundation.text.selection.SelectionManager$modifier$1 r1 = new androidx.compose.foundation.text.selection.SelectionManager$modifier$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.Modifier r0 = r4.onClearSelectionRequested(r0, r1)
            androidx.compose.foundation.text.selection.SelectionManager$modifier$2 r1 = new androidx.compose.foundation.text.selection.SelectionManager$modifier$2
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r0, r1)
            androidx.compose.ui.focus.FocusRequester r1 = r4.focusRequester
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(r0, r1)
            androidx.compose.foundation.text.selection.SelectionManager$modifier$3 r1 = new androidx.compose.foundation.text.selection.SelectionManager$modifier$3
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.focus.FocusChangedModifierKt.onFocusChanged(r0, r1)
            r1 = 0
            r2 = 3
            r3 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.FocusableKt.focusable$default(r0, r3, r1, r2, r1)
            androidx.compose.foundation.text.selection.SelectionManager$modifier$4 r1 = new androidx.compose.foundation.text.selection.SelectionManager$modifier$4
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.text.selection.SelectionGesturesKt.updateSelectionTouchMode(r0, r1)
            androidx.compose.foundation.text.selection.SelectionManager$modifier$5 r1 = new androidx.compose.foundation.text.selection.SelectionManager$modifier$5
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.input.key.KeyInputModifierKt.onKeyEvent(r0, r1)
            boolean r1 = r4.getShouldShowMagnifier()
            if (r1 == 0) goto L57
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.text.selection.SelectionManager_androidKt.selectionMagnifier(r1, r4)
            goto L5b
        L57:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
        L5b:
            androidx.compose.ui.Modifier r0 = r0.then(r1)
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.foundation.text.selection.Selection, kotlin.Unit> getOnSelectionChange() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.Selection, kotlin.Unit> r0 = r1.onSelectionChange
            return r0
    }

    public final androidx.compose.foundation.text.selection.SelectionLayout getPreviousSelectionLayout$foundation_release() {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectionLayout r0 = r1.previousSelectionLayout
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getSelectedText$foundation_release() {
            r8 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r8.getSelection()
            r1 = 0
            if (r0 == 0) goto L81
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r8.selectionRegistrar
            androidx.collection.LongObjectMap r0 = r0.getSubselections()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L14
            goto L81
        L14:
            androidx.compose.ui.text.AnnotatedString$Builder r0 = new androidx.compose.ui.text.AnnotatedString$Builder
            r2 = 0
            r3 = 1
            r0.<init>(r2, r3, r1)
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r1 = r8.selectionRegistrar
            androidx.compose.ui.layout.LayoutCoordinates r3 = r8.requireContainerCoordinates$foundation_release()
            java.util.List r1 = r1.sort(r3)
            int r3 = r1.size()
        L29:
            if (r2 >= r3) goto L7c
            java.lang.Object r4 = r1.get(r2)
            androidx.compose.foundation.text.selection.Selectable r4 = (androidx.compose.foundation.text.selection.Selectable) r4
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r5 = r8.selectionRegistrar
            androidx.collection.LongObjectMap r5 = r5.getSubselections()
            long r6 = r4.getSelectableId()
            java.lang.Object r5 = r5.get(r6)
            androidx.compose.foundation.text.selection.Selection r5 = (androidx.compose.foundation.text.selection.Selection) r5
            if (r5 == 0) goto L79
            androidx.compose.ui.text.AnnotatedString r4 = r4.getText()
            boolean r6 = r5.getHandlesCrossed()
            if (r6 == 0) goto L62
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r6 = r5.getEnd()
            int r6 = r6.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.getStart()
            int r5 = r5.getOffset()
            androidx.compose.ui.text.AnnotatedString r4 = r4.subSequence(r6, r5)
            goto L76
        L62:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r6 = r5.getStart()
            int r6 = r6.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.getEnd()
            int r5 = r5.getOffset()
            androidx.compose.ui.text.AnnotatedString r4 = r4.subSequence(r6, r5)
        L76:
            r0.append(r4)
        L79:
            int r2 = r2 + 1
            goto L29
        L7c:
            androidx.compose.ui.text.AnnotatedString r0 = r0.toAnnotatedString()
            return r0
        L81:
            return r1
    }

    public final androidx.compose.foundation.text.selection.Selection getSelection() {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.text.selection.Selection> r0 = r1._selection
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.selection.Selection r0 = (androidx.compose.foundation.text.selection.Selection) r0
            return r0
    }

    public final boolean getShowToolbar$foundation_release() {
            r1 = this;
            boolean r0 = r1.showToolbar
            return r0
    }

    /* renamed from: getStartHandlePosition-_m7T9-E  reason: not valid java name */
    public final androidx.compose.ui.geometry.Offset m1372getStartHandlePosition_m7T9E() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.startHandlePosition$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            return r0
    }

    public final androidx.compose.ui.platform.TextToolbar getTextToolbar() {
            r1 = this;
            androidx.compose.ui.platform.TextToolbar r0 = r1.textToolbar
            return r0
    }

    public final androidx.compose.foundation.text.TextDragObserver handleDragObserver(boolean r2) {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectionManager$handleDragObserver$1 r0 = new androidx.compose.foundation.text.selection.SelectionManager$handleDragObserver$1
            r0.<init>(r2, r1)
            androidx.compose.foundation.text.TextDragObserver r0 = (androidx.compose.foundation.text.TextDragObserver) r0
            return r0
    }

    public final boolean isEntireContainerSelected$foundation_release() {
            r10 = this;
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r10.selectionRegistrar
            androidx.compose.ui.layout.LayoutCoordinates r1 = r10.requireContainerCoordinates$foundation_release()
            java.util.List r0 = r0.sort(r1)
            boolean r1 = r0.isEmpty()
            r2 = 1
            if (r1 == 0) goto L12
            return r2
        L12:
            int r1 = r0.size()
            r3 = 0
            r4 = r3
        L18:
            if (r4 >= r1) goto L60
            java.lang.Object r5 = r0.get(r4)
            androidx.compose.foundation.text.selection.Selectable r5 = (androidx.compose.foundation.text.selection.Selectable) r5
            androidx.compose.ui.text.AnnotatedString r6 = r5.getText()
            r7 = r6
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r7 = r7.length()
            if (r7 != 0) goto L2e
            goto L5c
        L2e:
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r7 = r10.selectionRegistrar
            androidx.collection.LongObjectMap r7 = r7.getSubselections()
            long r8 = r5.getSelectableId()
            java.lang.Object r5 = r7.get(r8)
            androidx.compose.foundation.text.selection.Selection r5 = (androidx.compose.foundation.text.selection.Selection) r5
            if (r5 != 0) goto L41
            goto L5f
        L41:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r7 = r5.getStart()
            int r7 = r7.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.getEnd()
            int r5 = r5.getOffset()
            int r7 = r7 - r5
            int r5 = java.lang.Math.abs(r7)
            int r6 = r6.length()
            if (r5 != r6) goto L5f
        L5c:
            int r4 = r4 + 1
            goto L18
        L5f:
            r2 = r3
        L60:
            return r2
    }

    public final boolean isInTouchMode() {
            r1 = this;
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1._isInTouchMode
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isNonEmptySelection$foundation_release() {
            r9 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r9.getSelection()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r0.getStart()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r3 = r0.getEnd()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L17
            return r1
        L17:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r0.getStart()
            long r2 = r2.getSelectableId()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r0.getEnd()
            long r4 = r0.getSelectableId()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r2 = 1
            if (r0 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r9.selectionRegistrar
            androidx.compose.ui.layout.LayoutCoordinates r3 = r9.requireContainerCoordinates$foundation_release()
            java.util.List r0 = r0.sort(r3)
            int r3 = r0.size()
            r4 = r1
        L3c:
            if (r4 >= r3) goto L6d
            java.lang.Object r5 = r0.get(r4)
            androidx.compose.foundation.text.selection.Selectable r5 = (androidx.compose.foundation.text.selection.Selectable) r5
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r6 = r9.selectionRegistrar
            androidx.collection.LongObjectMap r6 = r6.getSubselections()
            long r7 = r5.getSelectableId()
            java.lang.Object r5 = r6.get(r7)
            androidx.compose.foundation.text.selection.Selection r5 = (androidx.compose.foundation.text.selection.Selection) r5
            if (r5 == 0) goto L6a
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r6 = r5.getStart()
            int r6 = r6.getOffset()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r5.getEnd()
            int r5 = r5.getOffset()
            if (r6 == r5) goto L6a
            r1 = r2
            goto L6d
        L6a:
            int r4 = r4 + 1
            goto L3c
        L6d:
            return r1
    }

    public final boolean isTriviallyCollapsedSelection$foundation_release() {
            r2 = this;
            androidx.compose.foundation.text.selection.Selection r0 = r2.getSelection()
            if (r0 != 0) goto L8
            r0 = 1
            return r0
        L8:
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r1 = r0.getStart()
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r0 = r0.getEnd()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            return r0
    }

    public final void onRelease() {
            r2 = this;
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r2.selectionRegistrar
            androidx.collection.LongObjectMap r1 = androidx.collection.LongObjectMapKt.emptyLongObjectMap()
            r0.setSubselections(r1)
            r0 = 0
            r2.setShowToolbar$foundation_release(r0)
            androidx.compose.foundation.text.selection.Selection r0 = r2.getSelection()
            if (r0 == 0) goto L2c
            kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.Selection, kotlin.Unit> r0 = r2.onSelectionChange
            r1 = 0
            r0.invoke(r1)
            boolean r0 = r2.isInTouchMode()
            if (r0 == 0) goto L2c
            androidx.compose.ui.hapticfeedback.HapticFeedback r0 = r2.hapticFeedBack
            if (r0 == 0) goto L2c
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r1 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r1 = r1.m4576getTextHandleMove5zf0vsI()
            r0.mo4567performHapticFeedbackCdsT49E(r1)
        L2c:
            return
    }

    public final androidx.compose.ui.layout.LayoutCoordinates requireContainerCoordinates$foundation_release() {
            r2 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.containerLayoutCoordinates
            if (r0 == 0) goto L18
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Lb
            return r0
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "unattached coordinates"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L18:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "null coordinates"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final void selectAll$foundation_release() {
            r10 = this;
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r10.selectionRegistrar
            androidx.compose.ui.layout.LayoutCoordinates r1 = r10.requireContainerCoordinates$foundation_release()
            java.util.List r0 = r0.sort(r1)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L11
            return
        L11:
            androidx.collection.MutableLongObjectMap r1 = androidx.collection.LongObjectMapKt.mutableLongObjectMapOf()
            int r2 = r0.size()
            r3 = 0
            r4 = 0
            r5 = r3
            r6 = r4
            r7 = r6
        L1e:
            if (r5 >= r2) goto L3b
            java.lang.Object r8 = r0.get(r5)
            androidx.compose.foundation.text.selection.Selectable r8 = (androidx.compose.foundation.text.selection.Selectable) r8
            androidx.compose.foundation.text.selection.Selection r9 = r8.getSelectAllSelection()
            if (r9 != 0) goto L2d
            goto L38
        L2d:
            if (r6 != 0) goto L30
            r6 = r9
        L30:
            long r7 = r8.getSelectableId()
            r1.put(r7, r9)
            r7 = r9
        L38:
            int r5 = r5 + 1
            goto L1e
        L3b:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L42
            return
        L42:
            if (r6 != r7) goto L45
            goto L59
        L45:
            androidx.compose.foundation.text.selection.Selection r0 = new androidx.compose.foundation.text.selection.Selection
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r2 = r6.getStart()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            androidx.compose.foundation.text.selection.Selection$AnchorInfo r5 = r7.getEnd()
            r0.<init>(r2, r5, r3)
            r6 = r0
        L59:
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r10.selectionRegistrar
            androidx.collection.LongObjectMap r1 = (androidx.collection.LongObjectMap) r1
            r0.setSubselections(r1)
            kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.Selection, kotlin.Unit> r0 = r10.onSelectionChange
            r0.invoke(r6)
            r10.previousSelectionLayout = r4
            return
    }

    public final kotlin.Pair<androidx.compose.foundation.text.selection.Selection, androidx.collection.LongObjectMap<androidx.compose.foundation.text.selection.Selection>> selectAllInSelectable$foundation_release(long r11, androidx.compose.foundation.text.selection.Selection r13) {
            r10 = this;
            androidx.collection.MutableLongObjectMap r0 = androidx.collection.LongObjectMapKt.mutableLongObjectMapOf()
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r1 = r10.selectionRegistrar
            androidx.compose.ui.layout.LayoutCoordinates r2 = r10.requireContainerCoordinates$foundation_release()
            java.util.List r1 = r1.sort(r2)
            int r2 = r1.size()
            r3 = 0
            r4 = 0
            r5 = r3
        L15:
            if (r4 >= r2) goto L3b
            java.lang.Object r6 = r1.get(r4)
            androidx.compose.foundation.text.selection.Selectable r6 = (androidx.compose.foundation.text.selection.Selectable) r6
            long r7 = r6.getSelectableId()
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 != 0) goto L2a
            androidx.compose.foundation.text.selection.Selection r7 = r6.getSelectAllSelection()
            goto L2b
        L2a:
            r7 = r3
        L2b:
            if (r7 == 0) goto L34
            long r8 = r6.getSelectableId()
            r0.set(r8, r7)
        L34:
            androidx.compose.foundation.text.selection.Selection r5 = androidx.compose.foundation.text.selection.SelectionManagerKt.merge(r5, r7)
            int r4 = r4 + 1
            goto L15
        L3b:
            boolean r11 = r10.isInTouchMode()
            if (r11 == 0) goto L54
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r13)
            if (r11 != 0) goto L54
            androidx.compose.ui.hapticfeedback.HapticFeedback r11 = r10.hapticFeedBack
            if (r11 == 0) goto L54
            androidx.compose.ui.hapticfeedback.HapticFeedbackType$Companion r12 = androidx.compose.ui.hapticfeedback.HapticFeedbackType.Companion
            int r12 = r12.m4576getTextHandleMove5zf0vsI()
            r11.mo4567performHapticFeedbackCdsT49E(r12)
        L54:
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r5, r0)
            return r11
    }

    public final void setClipboardManager(androidx.compose.ui.platform.ClipboardManager r1) {
            r0 = this;
            r0.clipboardManager = r1
            return
    }

    public final void setContainerLayoutCoordinates(androidx.compose.ui.layout.LayoutCoordinates r3) {
            r2 = this;
            r2.containerLayoutCoordinates = r3
            boolean r0 = r2.getHasFocus()
            if (r0 == 0) goto L2a
            androidx.compose.foundation.text.selection.Selection r0 = r2.getSelection()
            if (r0 == 0) goto L2a
            if (r3 == 0) goto L19
            long r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInWindow(r3)
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r0)
            goto L1a
        L19:
            r3 = 0
        L1a:
            androidx.compose.ui.geometry.Offset r0 = r2.previousPosition
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L2a
            r2.previousPosition = r3
            r2.updateHandleOffsets()
            r2.updateSelectionToolbar()
        L2a:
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

    public final void setHasFocus(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.hasFocus$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setInTouchMode(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1._isInTouchMode
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == r2) goto L1a
            androidx.compose.runtime.MutableState<java.lang.Boolean> r0 = r1._isInTouchMode
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            r1.updateSelectionToolbar()
        L1a:
            return
    }

    public final void setOnSelectionChange(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.Selection, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$2 r0 = new androidx.compose.foundation.text.selection.SelectionManager$onSelectionChange$2
            r0.<init>(r1, r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1.onSelectionChange = r0
            return
    }

    public final void setPreviousSelectionLayout$foundation_release(androidx.compose.foundation.text.selection.SelectionLayout r1) {
            r0 = this;
            r0.previousSelectionLayout = r1
            return
    }

    public final void setSelection(androidx.compose.foundation.text.selection.Selection r2) {
            r1 = this;
            androidx.compose.runtime.MutableState<androidx.compose.foundation.text.selection.Selection> r0 = r1._selection
            r0.setValue(r2)
            if (r2 == 0) goto La
            r1.updateHandleOffsets()
        La:
            return
    }

    public final void setShowToolbar$foundation_release(boolean r1) {
            r0 = this;
            r0.showToolbar = r1
            r0.updateSelectionToolbar()
            return
    }

    public final void setTextToolbar(androidx.compose.ui.platform.TextToolbar r1) {
            r0 = this;
            r0.textToolbar = r1
            return
    }

    public final boolean shouldPerformHaptics$foundation_release() {
            r5 = this;
            boolean r0 = r5.isInTouchMode()
            r1 = 0
            if (r0 == 0) goto L2b
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r0 = r5.selectionRegistrar
            java.util.List r0 = r0.getSelectables$foundation_release()
            int r2 = r0.size()
            r3 = r1
        L12:
            if (r3 >= r2) goto L2b
            java.lang.Object r4 = r0.get(r3)
            androidx.compose.foundation.text.selection.Selectable r4 = (androidx.compose.foundation.text.selection.Selectable) r4
            androidx.compose.ui.text.AnnotatedString r4 = r4.getText()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r4 = r4.length()
            if (r4 <= 0) goto L28
            r1 = 1
            goto L2b
        L28:
            int r3 = r3 + 1
            goto L12
        L2b:
            return r1
    }

    /* renamed from: updateSelection-jyLRC_s$foundation_release  reason: not valid java name */
    public final boolean m1373updateSelectionjyLRC_s$foundation_release(long r2, long r4, boolean r6, androidx.compose.foundation.text.selection.SelectionAdjustment r7) {
            r1 = this;
            if (r6 == 0) goto L5
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.SelectionStart
            goto L7
        L5:
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.SelectionEnd
        L7:
            r1.setDraggingHandle(r0)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            r1.m1361setCurrentDragPosition_kEHs6E(r0)
            androidx.compose.foundation.text.selection.SelectionLayout r2 = r1.m1360getSelectionLayoutWko1d7g(r2, r4, r6)
            androidx.compose.foundation.text.selection.SelectionLayout r3 = r1.previousSelectionLayout
            boolean r3 = r2.shouldRecomputeSelection(r3)
            if (r3 != 0) goto L1f
            r2 = 0
            return r2
        L1f:
            androidx.compose.foundation.text.selection.Selection r3 = r7.adjust(r2)
            androidx.compose.foundation.text.selection.Selection r4 = r1.getSelection()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r4 != 0) goto L30
            r1.selectionChanged(r2, r3)
        L30:
            r1.previousSelectionLayout = r2
            r2 = 1
            return r2
    }

    /* renamed from: updateSelection-qNKwrvQ$foundation_release  reason: not valid java name */
    public final boolean m1374updateSelectionqNKwrvQ$foundation_release(androidx.compose.ui.geometry.Offset r8, long r9, boolean r11, androidx.compose.foundation.text.selection.SelectionAdjustment r12) {
            r7 = this;
            if (r8 != 0) goto L4
            r8 = 0
            return r8
        L4:
            long r1 = r8.m3609unboximpl()
            r0 = r7
            r3 = r9
            r5 = r11
            r6 = r12
            boolean r8 = r0.m1373updateSelectionjyLRC_s$foundation_release(r1, r3, r5, r6)
            return r8
    }
}
