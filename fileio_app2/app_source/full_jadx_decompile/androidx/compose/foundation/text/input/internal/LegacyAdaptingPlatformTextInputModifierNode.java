package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ8\u0010&\u001a\u0004\u0018\u00010'2'\u0010(\u001a#\b\u0001\u0012\u0004\u0012\u00020*\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0+\u0012\u0006\u0012\u0004\u0018\u00010-0)¢\u0006\u0002\b.H\u0016¢\u0006\u0002\u0010/J\b\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u000201H\u0016J\u0010\u00103\u001a\u0002012\u0006\u00104\u001a\u00020\u000eH\u0016J\u000e\u00105\u001a\u0002012\u0006\u0010\u0006\u001a\u00020\u0007R/\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u00066"}, d2 = {"Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/platform/PlatformTextInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;", "serviceAdapter", "Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter;", "legacyTextFieldState", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "textFieldSelectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)V", "<set-?>", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layoutCoordinates", "getLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setLayoutCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "layoutCoordinates$delegate", "Landroidx/compose/runtime/MutableState;", "getLegacyTextFieldState", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "setLegacyTextFieldState", "(Landroidx/compose/foundation/text/LegacyTextFieldState;)V", "softwareKeyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "getTextFieldSelectionManager", "()Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "setTextFieldSelectionManager", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)V", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "launchTextInputSession", "Lkotlinx/coroutines/Job;", "block", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/PlatformTextInputSession;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/Job;", "onAttach", "", "onDetach", "onGloballyPositioned", "coordinates", "setServiceAdapter", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LegacyAdaptingPlatformTextInputModifierNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.platform.PlatformTextInputModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.node.GlobalPositionAwareModifierNode, androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableState layoutCoordinates$delegate;
    private androidx.compose.foundation.text.LegacyTextFieldState legacyTextFieldState;
    private androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter serviceAdapter;
    private androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager;

    static {
            return
    }

    public LegacyAdaptingPlatformTextInputModifierNode(androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r1, androidx.compose.foundation.text.LegacyTextFieldState r2, androidx.compose.foundation.text.selection.TextFieldSelectionManager r3) {
            r0 = this;
            r0.<init>()
            r0.serviceAdapter = r1
            r0.legacyTextFieldState = r2
            r0.textFieldSelectionManager = r3
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r1, r2, r1)
            r0.layoutCoordinates$delegate = r1
            return
    }

    private void setLayoutCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.layoutCoordinates$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode
    public androidx.compose.ui.layout.LayoutCoordinates getLayoutCoordinates() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.layoutCoordinates$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode
    public androidx.compose.foundation.text.LegacyTextFieldState getLegacyTextFieldState() {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.legacyTextFieldState
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode
    public androidx.compose.ui.platform.SoftwareKeyboardController getSoftwareKeyboardController() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalSoftwareKeyboardController()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.ui.platform.SoftwareKeyboardController r0 = (androidx.compose.ui.platform.SoftwareKeyboardController) r0
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode
    public androidx.compose.foundation.text.selection.TextFieldSelectionManager getTextFieldSelectionManager() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r0 = r1.textFieldSelectionManager
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode
    public androidx.compose.ui.platform.ViewConfiguration getViewConfiguration() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalViewConfiguration()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.ui.platform.ViewConfiguration r0 = (androidx.compose.ui.platform.ViewConfiguration) r0
            return r0
    }

    @Override // androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode
    public kotlinx.coroutines.Job launchTextInputSession(kotlin.jvm.functions.Function2<? super androidx.compose.ui.platform.PlatformTextInputSession, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r9) {
            r8 = this;
            boolean r0 = r8.isAttached()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            kotlinx.coroutines.CoroutineScope r2 = r8.getCoroutineScope()
            kotlinx.coroutines.CoroutineStart r4 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1 r0 = new androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1
            r0.<init>(r8, r9, r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 1
            r7 = 0
            r3 = 0
            kotlinx.coroutines.Job r9 = kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            return r9
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = r2.serviceAdapter
            r1 = r2
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r1 = (androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode) r1
            r0.registerModifier(r1)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = r2.serviceAdapter
            r1 = r2
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r1 = (androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode) r1
            r0.unregisterModifier(r1)
            return
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0.setLayoutCoordinates(r1)
            return
    }

    public void setLegacyTextFieldState(androidx.compose.foundation.text.LegacyTextFieldState r1) {
            r0 = this;
            r0.legacyTextFieldState = r1
            return
    }

    public final void setServiceAdapter(androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r3) {
            r2 = this;
            boolean r0 = r2.isAttached()
            if (r0 == 0) goto L13
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = r2.serviceAdapter
            r0.stopInput()
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = r2.serviceAdapter
            r1 = r2
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r1 = (androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode) r1
            r0.unregisterModifier(r1)
        L13:
            r2.serviceAdapter = r3
            boolean r3 = r2.isAttached()
            if (r3 == 0) goto L23
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r3 = r2.serviceAdapter
            r0 = r2
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r0 = (androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode) r0
            r3.registerModifier(r0)
        L23:
            return
    }

    public void setTextFieldSelectionManager(androidx.compose.foundation.text.selection.TextFieldSelectionManager r1) {
            r0 = this;
            r0.textFieldSelectionManager = r1
            return
    }
}
