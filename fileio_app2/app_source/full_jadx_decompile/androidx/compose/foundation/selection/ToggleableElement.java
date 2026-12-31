package androidx.compose.foundation.selection;
/* compiled from: Toggleable.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0002H\u0016J\u0013\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0002H\u0016J\f\u0010\u0018\u001a\u00020\u000e*\u00020\u0019H\u0016R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/selection/ToggleableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/selection/ToggleableNode;", "value", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "role", "Landroidx/compose/ui/semantics/Role;", "onValueChange", "Lkotlin/Function1;", "", "(ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLandroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ToggleableElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.selection.ToggleableNode> {
    private final boolean enabled;
    private final androidx.compose.foundation.IndicationNodeFactory indicationNodeFactory;
    private final androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> onValueChange;
    private final androidx.compose.ui.semantics.Role role;
    private final boolean value;

    private ToggleableElement(boolean r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.foundation.IndicationNodeFactory r3, boolean r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            r0.interactionSource = r2
            r0.indicationNodeFactory = r3
            r0.enabled = r4
            r0.role = r5
            r0.onValueChange = r6
            return
    }

    public /* synthetic */ ToggleableElement(boolean r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.foundation.IndicationNodeFactory r3, boolean r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function1 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.selection.ToggleableNode create() {
            r9 = this;
            androidx.compose.foundation.selection.ToggleableNode r8 = new androidx.compose.foundation.selection.ToggleableNode
            boolean r1 = r9.value
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r9.interactionSource
            androidx.compose.foundation.IndicationNodeFactory r3 = r9.indicationNodeFactory
            boolean r4 = r9.enabled
            androidx.compose.ui.semantics.Role r5 = r9.role
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r6 = r9.onValueChange
            r7 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.selection.ToggleableNode create() {
            r1 = this;
            androidx.compose.foundation.selection.ToggleableNode r0 = r1.create()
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
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            androidx.compose.foundation.selection.ToggleableElement r5 = (androidx.compose.foundation.selection.ToggleableElement) r5
            boolean r2 = r4.value
            boolean r3 = r5.value
            if (r2 == r3) goto L1c
            return r1
        L1c:
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r4.interactionSource
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r5.interactionSource
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L27
            return r1
        L27:
            androidx.compose.foundation.IndicationNodeFactory r2 = r4.indicationNodeFactory
            androidx.compose.foundation.IndicationNodeFactory r3 = r5.indicationNodeFactory
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L32
            return r1
        L32:
            boolean r2 = r4.enabled
            boolean r3 = r5.enabled
            if (r2 == r3) goto L39
            return r1
        L39:
            androidx.compose.ui.semantics.Role r2 = r4.role
            androidx.compose.ui.semantics.Role r3 = r5.role
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L44
            return r1
        L44:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r2 = r4.onValueChange
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r5 = r5.onValueChange
            if (r2 == r5) goto L4b
            return r1
        L4b:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            boolean r0 = r3.value
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r3.interactionSource
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.IndicationNodeFactory r1 = r3.indicationNodeFactory
            if (r1 == 0) goto L1f
            int r1 = r1.hashCode()
            goto L20
        L1f:
            r1 = r2
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.enabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.semantics.Role r1 = r3.role
            if (r1 == 0) goto L38
            int r1 = r1.m5593unboximpl()
            int r2 = androidx.compose.ui.semantics.Role.m5591hashCodeimpl(r1)
        L38:
            int r0 = r0 + r2
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r3.onValueChange
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "toggleable"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "value"
            java.lang.Object r2 = r4.getValue()
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "interactionSource"
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r3.interactionSource
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "indicationNodeFactory"
            androidx.compose.foundation.IndicationNodeFactory r2 = r3.indicationNodeFactory
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.enabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "enabled"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "role"
            androidx.compose.ui.semantics.Role r2 = r3.role
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "onValueChange"
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r3.onValueChange
            r4.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.selection.ToggleableNode r8) {
            r7 = this;
            boolean r1 = r7.value
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r7.interactionSource
            androidx.compose.foundation.IndicationNodeFactory r3 = r7.indicationNodeFactory
            boolean r4 = r7.enabled
            androidx.compose.ui.semantics.Role r5 = r7.role
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r6 = r7.onValueChange
            r0 = r8
            r0.m945updateQzZPfjk(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.selection.ToggleableNode r1) {
            r0 = this;
            androidx.compose.foundation.selection.ToggleableNode r1 = (androidx.compose.foundation.selection.ToggleableNode) r1
            r0.update2(r1)
            return
    }
}
