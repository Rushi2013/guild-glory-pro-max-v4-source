package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\bHÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\b\u0010\u0014\u001a\u00020\u0002H\u0016J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\f\u0010 \u001a\u00020\u001e*\u00020!H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifierNode;", "serviceAdapter", "Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter;", "legacyTextFieldState", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "textFieldSelectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;)V", "getLegacyTextFieldState", "()Landroidx/compose/foundation/text/LegacyTextFieldState;", "getServiceAdapter", "()Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter;", "getTextFieldSelectionManager", "()Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "component1", "component2", "component3", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LegacyAdaptingPlatformTextInputModifier extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode> {
    private final androidx.compose.foundation.text.LegacyTextFieldState legacyTextFieldState;
    private final androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter serviceAdapter;
    private final androidx.compose.foundation.text.selection.TextFieldSelectionManager textFieldSelectionManager;

    public LegacyAdaptingPlatformTextInputModifier(androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r1, androidx.compose.foundation.text.LegacyTextFieldState r2, androidx.compose.foundation.text.selection.TextFieldSelectionManager r3) {
            r0 = this;
            r0.<init>()
            r0.serviceAdapter = r1
            r0.legacyTextFieldState = r2
            r0.textFieldSelectionManager = r3
            return
    }

    public static /* synthetic */ androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier copy$default(androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier r0, androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r1, androidx.compose.foundation.text.LegacyTextFieldState r2, androidx.compose.foundation.text.selection.TextFieldSelectionManager r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r1 = r0.serviceAdapter
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            androidx.compose.foundation.text.LegacyTextFieldState r2 = r0.legacyTextFieldState
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r3 = r0.textFieldSelectionManager
        L12:
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter component1() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = r1.serviceAdapter
            return r0
    }

    public final androidx.compose.foundation.text.LegacyTextFieldState component2() {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.legacyTextFieldState
            return r0
    }

    public final androidx.compose.foundation.text.selection.TextFieldSelectionManager component3() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r0 = r1.textFieldSelectionManager
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier copy(androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r2, androidx.compose.foundation.text.LegacyTextFieldState r3, androidx.compose.foundation.text.selection.TextFieldSelectionManager r4) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier r0 = new androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier
            r0.<init>(r2, r3, r4)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode create() {
            r4 = this;
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode r0 = new androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r1 = r4.serviceAdapter
            androidx.compose.foundation.text.LegacyTextFieldState r2 = r4.legacyTextFieldState
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r3 = r4.textFieldSelectionManager
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode create() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier r5 = (androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier) r5
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r1 = r4.serviceAdapter
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r3 = r5.serviceAdapter
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.foundation.text.LegacyTextFieldState r1 = r4.legacyTextFieldState
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r5.legacyTextFieldState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r1 = r4.textFieldSelectionManager
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r5 = r5.textFieldSelectionManager
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final androidx.compose.foundation.text.LegacyTextFieldState getLegacyTextFieldState() {
            r1 = this;
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.legacyTextFieldState
            return r0
    }

    public final androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter getServiceAdapter() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = r1.serviceAdapter
            return r0
    }

    public final androidx.compose.foundation.text.selection.TextFieldSelectionManager getTextFieldSelectionManager() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r0 = r1.textFieldSelectionManager
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = r2.serviceAdapter
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.text.LegacyTextFieldState r1 = r2.legacyTextFieldState
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r1 = r2.textFieldSelectionManager
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LegacyAdaptingPlatformTextInputModifier(serviceAdapter="
            r0.<init>(r1)
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r1 = r2.serviceAdapter
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", legacyTextFieldState="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.LegacyTextFieldState r1 = r2.legacyTextFieldState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", textFieldSelectionManager="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r1 = r2.textFieldSelectionManager
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = r1.serviceAdapter
            r2.setServiceAdapter(r0)
            androidx.compose.foundation.text.LegacyTextFieldState r0 = r1.legacyTextFieldState
            r2.setLegacyTextFieldState(r0)
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r0 = r1.textFieldSelectionManager
            r2.setTextFieldSelectionManager(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode r1 = (androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode) r1
            r0.update2(r1)
            return
    }
}
