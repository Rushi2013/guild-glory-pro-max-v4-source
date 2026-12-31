package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldDecoratorModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u0081\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001>\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\fBY\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001e¢\u0006\u0002\u0010\u001fJ\b\u0010d\u001a\u00020\"H\u0002J\b\u0010e\u001a\u00020\"H\u0002J\b\u0010f\u001a\u00020\"H\u0016J\b\u0010g\u001a\u00020\"H\u0016J\b\u0010h\u001a\u00020\"H\u0016J\b\u0010i\u001a\u00020\"H\u0002J\u0010\u0010j\u001a\u00020\"2\u0006\u0010k\u001a\u00020lH\u0016J\u0010\u0010m\u001a\u00020\"2\u0006\u0010n\u001a\u00020oH\u0016J\u001a\u0010p\u001a\u00020\"2\u0006\u0010q\u001a\u00020rH\u0002ø\u0001\u0000¢\u0006\u0004\bs\u0010tJ\u001a\u0010u\u001a\u00020\u00162\u0006\u0010v\u001a\u00020wH\u0016ø\u0001\u0000¢\u0006\u0004\bx\u0010yJ\b\u0010z\u001a\u00020\"H\u0016J.\u0010{\u001a\u00020\"2\u0006\u0010|\u001a\u00020}2\u0006\u0010~\u001a\u00020\u007f2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00162\u0006\u0010v\u001a\u00020wH\u0016ø\u0001\u0000¢\u0006\u0005\b\u0085\u0001\u0010yJ\n\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0002J\u0012\u0010\u0088\u0001\u001a\u00020\"2\u0007\u0010\u0089\u0001\u001a\u00020\u0016H\u0002J[\u0010\u008a\u0001\u001a\u00020\"2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eJ\u000e\u0010\u008b\u0001\u001a\u00020\"*\u00030\u008c\u0001H\u0016R\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010)\"\u0004\b+\u0010,R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u000e\u00107\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00108\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010)R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0010\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0004\n\u0002\u0010?R\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010@\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0010\u0010C\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010)\"\u0004\bG\u0010,R\u0016\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010J0IX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010K\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010)R\u001a\u0010\u001c\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010)\"\u0004\bN\u0010,R\u000e\u0010O\u001a\u00020PX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010Q\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u000e\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u0010\u0010b\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u008d\u0001"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/platform/PlatformTextInputModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "filter", "Landroidx/compose/foundation/text/input/InputTransformation;", "enabled", "", "readOnly", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActionHandler", "Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "singleLine", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/InputTransformation;ZZLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/input/KeyboardActionHandler;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;)V", "backingStylusHandwritingTrigger", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "dragAndDropNode", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "dragEnterEvent", "Landroidx/compose/foundation/interaction/HoverInteraction$Enter;", "editable", "getEditable", "()Z", "getEnabled", "setEnabled", "(Z)V", "getFilter", "()Landroidx/compose/foundation/text/input/InputTransformation;", "setFilter", "(Landroidx/compose/foundation/text/input/InputTransformation;)V", "inputSessionJob", "Lkotlinx/coroutines/Job;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "setInteractionSource", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "isElementFocused", "isFocused", "getKeyboardActionHandler", "()Landroidx/compose/foundation/text/input/KeyboardActionHandler;", "setKeyboardActionHandler", "(Landroidx/compose/foundation/text/input/KeyboardActionHandler;)V", "keyboardActionScope", "androidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1", "Landroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode$keyboardActionScope$1;", "<set-?>", "getKeyboardOptions", "()Landroidx/compose/foundation/text/KeyboardOptions;", "observeChangesJob", "pointerInputNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "getReadOnly", "setReadOnly", "receiveContentConfigurationProvider", "Lkotlin/Function0;", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "shouldMergeDescendantSemantics", "getShouldMergeDescendantSemantics", "getSingleLine", "setSingleLine", "stylusHandwritingNode", "Landroidx/compose/foundation/text/handwriting/StylusHandwritingNode;", "stylusHandwritingTrigger", "getStylusHandwritingTrigger", "()Lkotlinx/coroutines/flow/MutableSharedFlow;", "textFieldKeyEventHandler", "Landroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler;", "getTextFieldSelectionState", "()Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "setTextFieldSelectionState", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;)V", "getTextFieldState", "()Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "setTextFieldState", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;)V", "getTextLayoutState", "()Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "setTextLayoutState", "(Landroidx/compose/foundation/text/input/internal/TextLayoutState;)V", "windowInfo", "Landroidx/compose/ui/platform/WindowInfo;", "disposeInputSession", "emitDragExitEvent", "onAttach", "onCancelPointerInput", "onDetach", "onFocusChange", "onFocusEvent", "focusState", "Landroidx/compose/ui/focus/FocusState;", "onGloballyPositioned", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "onImeActionPerformed", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "onImeActionPerformed-KlQnJC8", "(I)V", "onKeyEvent", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "onKeyEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "onObservedReadsChanged", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "onPreKeyEvent", "onPreKeyEvent-ZmokQxo", "requireKeyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "startInputSession", "fromTap", "updateNode", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldDecoratorModifierNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.platform.PlatformTextInputModifierNode, androidx.compose.ui.node.SemanticsModifierNode, androidx.compose.ui.focus.FocusRequesterModifierNode, androidx.compose.ui.focus.FocusEventModifierNode, androidx.compose.ui.node.GlobalPositionAwareModifierNode, androidx.compose.ui.node.PointerInputModifierNode, androidx.compose.ui.input.key.KeyInputModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.node.ObserverModifierNode, androidx.compose.ui.node.LayoutAwareModifierNode {
    public static final int $stable = 8;
    private kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> backingStylusHandwritingTrigger;
    private final androidx.compose.ui.draganddrop.DragAndDropModifierNode dragAndDropNode;
    private androidx.compose.foundation.interaction.HoverInteraction.Enter dragEnterEvent;
    private boolean enabled;
    private androidx.compose.foundation.text.input.InputTransformation filter;
    private kotlinx.coroutines.Job inputSessionJob;
    private androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private boolean isElementFocused;
    private androidx.compose.foundation.text.input.KeyboardActionHandler keyboardActionHandler;
    private final androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$keyboardActionScope$1 keyboardActionScope;
    private androidx.compose.foundation.text.KeyboardOptions keyboardOptions;
    private kotlinx.coroutines.Job observeChangesJob;
    private final androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode pointerInputNode;
    private boolean readOnly;
    private final kotlin.jvm.functions.Function0<androidx.compose.foundation.content.internal.ReceiveContentConfiguration> receiveContentConfigurationProvider;
    private boolean singleLine;
    private final androidx.compose.foundation.text.handwriting.StylusHandwritingNode stylusHandwritingNode;
    private final androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler textFieldKeyEventHandler;
    private androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState textFieldSelectionState;
    private androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
    private androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;
    private androidx.compose.ui.platform.WindowInfo windowInfo;

    static {
            return
    }

    public TextFieldDecoratorModifierNode(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r16, androidx.compose.foundation.text.input.internal.TextLayoutState r17, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r18, androidx.compose.foundation.text.input.InputTransformation r19, boolean r20, boolean r21, androidx.compose.foundation.text.KeyboardOptions r22, androidx.compose.foundation.text.input.KeyboardActionHandler r23, boolean r24, androidx.compose.foundation.interaction.MutableInteractionSource r25) {
            r15 = this;
            r0 = r15
            r1 = r22
            r15.<init>()
            r2 = r16
            r0.textFieldState = r2
            r2 = r17
            r0.textLayoutState = r2
            r2 = r18
            r0.textFieldSelectionState = r2
            r2 = r19
            r0.filter = r2
            r2 = r20
            r0.enabled = r2
            r2 = r21
            r0.readOnly = r2
            r2 = r23
            r0.keyboardActionHandler = r2
            r2 = r24
            r0.singleLine = r2
            r2 = r25
            r0.interactionSource = r2
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1 r2 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1
            r3 = 0
            r2.<init>(r15, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(r2)
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r15.delegate(r2)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r2 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r2
            r0.pointerInputNode = r2
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r2 = new androidx.compose.foundation.text.handwriting.StylusHandwritingNode
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$stylusHandwritingNode$1 r4 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$stylusHandwritingNode$1
            r4.<init>(r15, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r2.<init>(r4)
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r15.delegate(r2)
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r2 = (androidx.compose.foundation.text.handwriting.StylusHandwritingNode) r2
            r0.stylusHandwritingNode = r2
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$1 r2 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$1
            r2.<init>(r15)
            r4 = r2
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$2 r2 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$2
            r2.<init>(r15)
            r5 = r2
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$3 r2 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$3
            r2.<init>(r15)
            r6 = r2
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$4 r2 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$4
            r2.<init>(r15)
            r8 = r2
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$5 r2 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$5
            r2.<init>(r15)
            r9 = r2
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$6 r2 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$6
            r2.<init>(r15)
            r11 = r2
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$7 r2 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$dragAndDropNode$7
            r2.<init>(r15)
            r12 = r2
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r13 = 72
            r14 = 0
            r7 = 0
            r10 = 0
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r2 = androidx.compose.foundation.text.input.internal.TextFieldDragAndDropNode_androidKt.textFieldDragAndDropNode$default(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.DelegatableNode r2 = r15.delegate(r2)
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r2 = (androidx.compose.ui.draganddrop.DragAndDropModifierNode) r2
            r0.dragAndDropNode = r2
            androidx.compose.foundation.text.input.InputTransformation r2 = r0.filter
            if (r2 == 0) goto La9
            androidx.compose.foundation.text.KeyboardOptions r3 = r2.getKeyboardOptions()
        La9:
            androidx.compose.foundation.text.KeyboardOptions r1 = r1.fillUnspecifiedValuesWith$foundation_release(r3)
            r0.keyboardOptions = r1
            androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler r1 = androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler_androidKt.createTextFieldKeyEventHandler()
            r0.textFieldKeyEventHandler = r1
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$keyboardActionScope$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$keyboardActionScope$1
            r1.<init>(r15)
            r0.keyboardActionScope = r1
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$receiveContentConfigurationProvider$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$receiveContentConfigurationProvider$1
            r1.<init>(r15)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.receiveContentConfigurationProvider = r1
            return
    }

    public static final /* synthetic */ void access$emitDragExitEvent(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0) {
            r0.emitDragExitEvent()
            return
    }

    public static final /* synthetic */ boolean access$getEditable(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0) {
            boolean r0 = r0.getEditable()
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.Job access$getInputSessionJob$p(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0) {
            kotlinx.coroutines.Job r0 = r0.inputSessionJob
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$keyboardActionScope$1 access$getKeyboardActionScope$p(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0) {
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$keyboardActionScope$1 r0 = r0.keyboardActionScope
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.flow.MutableSharedFlow access$getStylusHandwritingTrigger(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0) {
            kotlinx.coroutines.flow.MutableSharedFlow r0 = r0.getStylusHandwritingTrigger()
            return r0
    }

    public static final /* synthetic */ boolean access$isFocused(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0) {
            boolean r0 = r0.isFocused()
            return r0
    }

    public static final /* synthetic */ void access$onFocusChange(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0) {
            r0.onFocusChange()
            return
    }

    /* renamed from: access$onImeActionPerformed-KlQnJC8  reason: not valid java name */
    public static final /* synthetic */ void m1200access$onImeActionPerformedKlQnJC8(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0, int r1) {
            r0.m1201onImeActionPerformedKlQnJC8(r1)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.platform.SoftwareKeyboardController access$requireKeyboardController(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0) {
            androidx.compose.ui.platform.SoftwareKeyboardController r0 = r0.requireKeyboardController()
            return r0
    }

    public static final /* synthetic */ void access$setDragEnterEvent$p(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0, androidx.compose.foundation.interaction.HoverInteraction.Enter r1) {
            r0.dragEnterEvent = r1
            return
    }

    public static final /* synthetic */ void access$setWindowInfo$p(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0, androidx.compose.ui.platform.WindowInfo r1) {
            r0.windowInfo = r1
            return
    }

    public static final /* synthetic */ void access$startInputSession(androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode r0, boolean r1) {
            r0.startInputSession(r1)
            return
    }

    private final void disposeInputSession() {
            r3 = this;
            kotlinx.coroutines.Job r0 = r3.inputSessionJob
            r1 = 0
            if (r0 == 0) goto L9
            r2 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
        L9:
            r3.inputSessionJob = r1
            kotlinx.coroutines.flow.MutableSharedFlow r0 = r3.getStylusHandwritingTrigger()
            if (r0 == 0) goto L14
            r0.resetReplayCache()
        L14:
            return
    }

    private final void emitDragExitEvent() {
            r3 = this;
            androidx.compose.foundation.interaction.HoverInteraction$Enter r0 = r3.dragEnterEvent
            if (r0 == 0) goto L13
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.interactionSource
            androidx.compose.foundation.interaction.HoverInteraction$Exit r2 = new androidx.compose.foundation.interaction.HoverInteraction$Exit
            r2.<init>(r0)
            androidx.compose.foundation.interaction.Interaction r2 = (androidx.compose.foundation.interaction.Interaction) r2
            r1.tryEmit(r2)
            r0 = 0
            r3.dragEnterEvent = r0
        L13:
            return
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

    private final kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> getStylusHandwritingTrigger() {
            r5 = this;
            kotlinx.coroutines.flow.MutableSharedFlow<kotlin.Unit> r0 = r5.backingStylusHandwritingTrigger
            if (r0 == 0) goto L5
            return r0
        L5:
            boolean r0 = androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported()
            r1 = 0
            if (r0 != 0) goto Ld
            return r1
        Ld:
            kotlinx.coroutines.channels.BufferOverflow r0 = kotlinx.coroutines.channels.BufferOverflow.DROP_LATEST
            r2 = 2
            r3 = 1
            r4 = 0
            kotlinx.coroutines.flow.MutableSharedFlow r0 = kotlinx.coroutines.flow.SharedFlowKt.MutableSharedFlow$default(r3, r4, r0, r2, r1)
            r5.backingStylusHandwritingTrigger = r0
            return r0
    }

    private final boolean isFocused() {
            r4 = this;
            androidx.compose.ui.platform.WindowInfo r0 = r4.windowInfo
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Le
            boolean r0 = r0.isWindowFocused()
            if (r0 != r1) goto Le
            r0 = r1
            goto Lf
        Le:
            r0 = r2
        Lf:
            boolean r3 = r4.isElementFocused
            if (r3 == 0) goto L16
            if (r0 == 0) goto L16
            goto L17
        L16:
            r1 = r2
        L17:
            return r1
    }

    private final void onFocusChange() {
            r8 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r8.textFieldSelectionState
            boolean r1 = r8.isFocused()
            r0.setFocused(r1)
            boolean r0 = r8.isFocused()
            r1 = 0
            if (r0 == 0) goto L2b
            kotlinx.coroutines.Job r0 = r8.observeChangesJob
            if (r0 != 0) goto L2b
            kotlinx.coroutines.CoroutineScope r2 = r8.getCoroutineScope()
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onFocusChange$1 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onFocusChange$1
            r0.<init>(r8, r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            r8.observeChangesJob = r0
            goto L3b
        L2b:
            boolean r0 = r8.isFocused()
            if (r0 != 0) goto L3b
            kotlinx.coroutines.Job r0 = r8.observeChangesJob
            if (r0 == 0) goto L39
            r2 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
        L39:
            r8.observeChangesJob = r1
        L3b:
            return
    }

    /* renamed from: onImeActionPerformed-KlQnJC8  reason: not valid java name */
    private final void m1201onImeActionPerformedKlQnJC8(int r3) {
            r2 = this;
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5966getNoneeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 != 0) goto L2a
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5962getDefaulteUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r3, r0)
            if (r0 != 0) goto L2a
            androidx.compose.foundation.text.input.KeyboardActionHandler r0 = r2.keyboardActionHandler
            if (r0 != 0) goto L1d
            goto L2a
        L1d:
            if (r0 == 0) goto L29
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onImeActionPerformed$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onImeActionPerformed$1
            r1.<init>(r2, r3)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.onKeyboardAction(r1)
        L29:
            return
        L2a:
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$keyboardActionScope$1 r0 = r2.keyboardActionScope
            r0.mo998defaultKeyboardActionKlQnJC8(r3)
            return
    }

    private final androidx.compose.ui.platform.SoftwareKeyboardController requireKeyboardController() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalSoftwareKeyboardController()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.ui.platform.SoftwareKeyboardController r0 = (androidx.compose.ui.platform.SoftwareKeyboardController) r0
            if (r0 == 0) goto L12
            return r0
        L12:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No software keyboard controller"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private final void startInputSession(boolean r7) {
            r6 = this;
            if (r7 != 0) goto Lb
            androidx.compose.foundation.text.KeyboardOptions r7 = r6.keyboardOptions
            boolean r7 = r7.getShowKeyboardOnFocusOrDefault$foundation_release()
            if (r7 != 0) goto Lb
            return
        Lb:
            r7 = r6
            androidx.compose.ui.modifier.ModifierLocalModifierNode r7 = (androidx.compose.ui.modifier.ModifierLocalModifierNode) r7
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r7 = androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt.getReceiveContentConfiguration(r7)
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1
            r2 = 0
            r1.<init>(r6, r7, r2)
            r3 = r1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            kotlinx.coroutines.Job r7 = kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            r6.inputSessionJob = r7
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r12) {
            r11 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r11.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getOutputText()
            long r1 = r0.m1108getSelectiond9O1mEE()
            androidx.compose.ui.text.AnnotatedString r9 = new androidx.compose.ui.text.AnnotatedString
            java.lang.String r4 = r0.toString()
            r7 = 6
            r8 = 0
            r5 = 0
            r6 = 0
            r3 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setEditableText(r12, r9)
            androidx.compose.ui.semantics.SemanticsPropertiesKt.m5614setTextSelectionRangeFDrldGo(r12, r1)
            boolean r0 = r11.enabled
            if (r0 != 0) goto L25
            androidx.compose.ui.semantics.SemanticsPropertiesKt.disabled(r12)
        L25:
            boolean r0 = r11.getEditable()
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setEditable(r12, r0)
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$1 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$1
            r0.<init>(r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r3 = 0
            r4 = 1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.getTextLayoutResult$default(r12, r3, r0, r4, r3)
            boolean r0 = r11.getEditable()
            if (r0 == 0) goto L52
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$2 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$2
            r0.<init>(r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setText$default(r12, r3, r0, r4, r3)
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$3 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$3
            r0.<init>(r11)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.insertTextAtCursor$default(r12, r3, r0, r4, r3)
        L52:
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$4 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$4
            r0.<init>(r11)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setSelection$default(r12, r3, r0, r4, r3)
            androidx.compose.foundation.text.KeyboardOptions r0 = r11.keyboardOptions
            int r6 = r0.m1012getImeActionOrDefaulteUduSuo$foundation_release()
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$5 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$5
            r0.<init>(r11, r6)
            r8 = r0
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            r9 = 2
            r10 = 0
            r7 = 0
            r5 = r12
            androidx.compose.ui.semantics.SemanticsPropertiesKt.m5609onImeAction9UiTYpY$default(r5, r6, r7, r8, r9, r10)
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$6 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$6
            r0.<init>(r11)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.onClick$default(r12, r3, r0, r4, r3)
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$7 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$7
            r0.<init>(r11)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.onLongClick$default(r12, r3, r0, r4, r3)
            boolean r0 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r0 != 0) goto La7
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$8 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$8
            r0.<init>(r11)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.copyText$default(r12, r3, r0, r4, r3)
            boolean r0 = r11.enabled
            if (r0 == 0) goto La7
            boolean r0 = r11.readOnly
            if (r0 != 0) goto La7
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$9 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$9
            r0.<init>(r11)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.cutText$default(r12, r3, r0, r4, r3)
        La7:
            boolean r0 = r11.getEditable()
            if (r0 == 0) goto Lb7
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$10 r0 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$applySemantics$10
            r0.<init>(r11)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.semantics.SemanticsPropertiesKt.pasteText$default(r12, r3, r0, r4, r3)
        Lb7:
            androidx.compose.foundation.text.input.InputTransformation r0 = r11.filter
            if (r0 == 0) goto Lbe
            r0.applySemantics(r12)
        Lbe:
            return
    }

    public final boolean getEnabled() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    public final androidx.compose.foundation.text.input.InputTransformation getFilter() {
            r1 = this;
            androidx.compose.foundation.text.input.InputTransformation r0 = r1.filter
            return r0
    }

    public final androidx.compose.foundation.interaction.MutableInteractionSource getInteractionSource() {
            r1 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r1.interactionSource
            return r0
    }

    public final androidx.compose.foundation.text.input.KeyboardActionHandler getKeyboardActionHandler() {
            r1 = this;
            androidx.compose.foundation.text.input.KeyboardActionHandler r0 = r1.keyboardActionHandler
            return r0
    }

    public final androidx.compose.foundation.text.KeyboardOptions getKeyboardOptions() {
            r1 = this;
            androidx.compose.foundation.text.KeyboardOptions r0 = r1.keyboardOptions
            return r0
    }

    public final boolean getReadOnly() {
            r1 = this;
            boolean r0 = r1.readOnly
            return r0
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public boolean getShouldMergeDescendantSemantics() {
            r1 = this;
            r0 = 1
            return r0
    }

    public final boolean getSingleLine() {
            r1 = this;
            boolean r0 = r1.singleLine
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState getTextFieldSelectionState() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r1.textFieldSelectionState
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.TransformedTextFieldState getTextFieldState() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r1.textFieldState
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.TextLayoutState getTextLayoutState() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r1.textLayoutState
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r2 = this;
            r2.onObservedReadsChanged()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.textFieldSelectionState
            kotlin.jvm.functions.Function0<androidx.compose.foundation.content.internal.ReceiveContentConfiguration> r1 = r2.receiveContentConfigurationProvider
            r0.setReceiveContentConfiguration(r1)
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r1 = this;
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r0 = r1.stylusHandwritingNode
            r0.onCancelPointerInput()
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputNode
            r0.onCancelPointerInput()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r2 = this;
            r2.disposeInputSession()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r2.textFieldSelectionState
            r1 = 0
            r0.setReceiveContentConfiguration(r1)
            return
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(androidx.compose.ui.focus.FocusState r5) {
            r4 = this;
            boolean r0 = r4.isElementFocused
            boolean r1 = r5.isFocused()
            if (r0 != r1) goto L9
            return
        L9:
            boolean r0 = r5.isFocused()
            r4.isElementFocused = r0
            r4.onFocusChange()
            boolean r0 = r5.isFocused()
            if (r0 == 0) goto L23
            boolean r0 = r4.getEditable()
            if (r0 == 0) goto L4d
            r0 = 0
            r4.startInputSession(r0)
            goto L4d
        L23:
            r4.disposeInputSession()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r4.textFieldState
            androidx.compose.foundation.text.input.TextFieldState r1 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getTextFieldState$p(r0)
            androidx.compose.foundation.text.input.InputTransformation r0 = androidx.compose.foundation.text.input.internal.TransformedTextFieldState.access$getInputTransformation$p(r0)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r1.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.ChangeTracker r3 = r3.getChangeTracker()
            r3.clearChanges()
            androidx.compose.foundation.text.input.internal.EditingBuffer r3 = r1.getMainBuffer$foundation_release()
            androidx.compose.foundation.text.input.internal.EditCommandKt.finishComposingText(r3)
            r3 = 1
            androidx.compose.foundation.text.input.TextFieldState.access$commitEditAsUser(r1, r0, r3, r2)
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r4.textFieldState
            r0.collapseSelectionToMax()
        L4d:
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r0 = r4.stylusHandwritingNode
            r0.onFocusEvent(r5)
            return
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r1.textLayoutState
            r0.setDecoratorNodeCoordinates(r2)
            return
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onKeyEvent-ZmokQxo */
    public boolean mo208onKeyEventZmokQxo(android.view.KeyEvent r9) {
            r8 = this;
            androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler r0 = r8.textFieldKeyEventHandler
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r8.textFieldState
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r8.textLayoutState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r4 = r8.textFieldSelectionState
            boolean r1 = r8.enabled
            if (r1 == 0) goto L12
            boolean r1 = r8.readOnly
            if (r1 != 0) goto L12
            r1 = 1
            goto L13
        L12:
            r1 = 0
        L13:
            r5 = r1
            boolean r6 = r8.singleLine
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onKeyEvent$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onKeyEvent$1
            r1.<init>(r8)
            r7 = r1
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r1 = r9
            boolean r9 = r0.mo1133onKeyEvent6ptp14s(r1, r2, r3, r4, r5, r6, r7)
            return r9
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onObservedReadsChanged$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onObservedReadsChanged$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r0, r1)
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r2, androidx.compose.ui.input.pointer.PointerEventPass r3, long r4) {
            r1 = this;
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r0 = r1.stylusHandwritingNode
            r0.mo209onPointerEventH0pRuoY(r2, r3, r4)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r0 = r1.pointerInputNode
            r0.mo209onPointerEventH0pRuoY(r2, r3, r4)
            return
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    /* renamed from: onPreKeyEvent-ZmokQxo */
    public boolean mo210onPreKeyEventZmokQxo(android.view.KeyEvent r7) {
            r6 = this;
            androidx.compose.foundation.text.input.internal.TextFieldKeyEventHandler r0 = r6.textFieldKeyEventHandler
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r6.textFieldState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r6.textFieldSelectionState
            r1 = r6
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r1 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r1
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            java.lang.Object r1 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r1, r4)
            r4 = r1
            androidx.compose.ui.focus.FocusManager r4 = (androidx.compose.ui.focus.FocusManager) r4
            androidx.compose.ui.platform.SoftwareKeyboardController r5 = r6.requireKeyboardController()
            r1 = r7
            boolean r7 = r0.mo1134onPreKeyEventMyFupTE(r1, r2, r3, r4, r5)
            return r7
    }

    public final void setEnabled(boolean r1) {
            r0 = this;
            r0.enabled = r1
            return
    }

    public final void setFilter(androidx.compose.foundation.text.input.InputTransformation r1) {
            r0 = this;
            r0.filter = r1
            return
    }

    public final void setInteractionSource(androidx.compose.foundation.interaction.MutableInteractionSource r1) {
            r0 = this;
            r0.interactionSource = r1
            return
    }

    public final void setKeyboardActionHandler(androidx.compose.foundation.text.input.KeyboardActionHandler r1) {
            r0 = this;
            r0.keyboardActionHandler = r1
            return
    }

    public final void setReadOnly(boolean r1) {
            r0 = this;
            r0.readOnly = r1
            return
    }

    public final void setSingleLine(boolean r1) {
            r0 = this;
            r0.singleLine = r1
            return
    }

    public final void setTextFieldSelectionState(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1) {
            r0 = this;
            r0.textFieldSelectionState = r1
            return
    }

    public final void setTextFieldState(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1) {
            r0 = this;
            r0.textFieldState = r1
            return
    }

    public final void setTextLayoutState(androidx.compose.foundation.text.input.internal.TextLayoutState r1) {
            r0 = this;
            r0.textLayoutState = r1
            return
    }

    public final void updateNode(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r17, androidx.compose.foundation.text.input.internal.TextLayoutState r18, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r19, androidx.compose.foundation.text.input.InputTransformation r20, boolean r21, boolean r22, androidx.compose.foundation.text.KeyboardOptions r23, androidx.compose.foundation.text.input.KeyboardActionHandler r24, boolean r25, androidx.compose.foundation.interaction.MutableInteractionSource r26) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r26
            boolean r7 = r0.enabled
            r8 = 1
            r9 = 0
            if (r7 == 0) goto L1a
            boolean r10 = r0.readOnly
            if (r10 != 0) goto L1a
            r10 = r8
            goto L1b
        L1a:
            r10 = r9
        L1b:
            if (r4 == 0) goto L20
            if (r5 != 0) goto L20
            goto L21
        L20:
            r8 = r9
        L21:
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r11 = r0.textFieldState
            androidx.compose.foundation.text.KeyboardOptions r12 = r0.keyboardOptions
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r13 = r0.textFieldSelectionState
            androidx.compose.foundation.interaction.MutableInteractionSource r14 = r0.interactionSource
            r0.textFieldState = r1
            r15 = r18
            r0.textLayoutState = r15
            r0.textFieldSelectionState = r2
            r0.filter = r3
            r0.enabled = r4
            r0.readOnly = r5
            if (r3 == 0) goto L3e
            androidx.compose.foundation.text.KeyboardOptions r3 = r20.getKeyboardOptions()
            goto L3f
        L3e:
            r3 = 0
        L3f:
            r5 = r23
            androidx.compose.foundation.text.KeyboardOptions r3 = r5.fillUnspecifiedValuesWith$foundation_release(r3)
            r0.keyboardOptions = r3
            r3 = r24
            r0.keyboardActionHandler = r3
            r3 = r25
            r0.singleLine = r3
            r0.interactionSource = r6
            if (r8 != r10) goto L61
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r11)
            if (r1 == 0) goto L61
            androidx.compose.foundation.text.KeyboardOptions r1 = r0.keyboardOptions
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r12)
            if (r1 != 0) goto L72
        L61:
            if (r8 == 0) goto L6d
            boolean r1 = r16.isFocused()
            if (r1 == 0) goto L6d
            r0.startInputSession(r9)
            goto L72
        L6d:
            if (r8 != 0) goto L72
            r16.disposeInputSession()
        L72:
            if (r7 == r4) goto L7a
            r1 = r0
            androidx.compose.ui.node.SemanticsModifierNode r1 = (androidx.compose.ui.node.SemanticsModifierNode) r1
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r1)
        L7a:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r13)
            if (r1 != 0) goto L95
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = r0.pointerInputNode
            r1.resetPointerInputHandler()
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r1 = r0.stylusHandwritingNode
            r1.resetPointerInputHandler()
            boolean r1 = r16.isAttached()
            if (r1 == 0) goto L95
            kotlin.jvm.functions.Function0<androidx.compose.foundation.content.internal.ReceiveContentConfiguration> r1 = r0.receiveContentConfigurationProvider
            r2.setReceiveContentConfiguration(r1)
        L95:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r14)
            if (r1 != 0) goto La5
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = r0.pointerInputNode
            r1.resetPointerInputHandler()
            androidx.compose.foundation.text.handwriting.StylusHandwritingNode r1 = r0.stylusHandwritingNode
            r1.resetPointerInputHandler()
        La5:
            return
    }
}
