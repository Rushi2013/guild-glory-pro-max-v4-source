package androidx.compose.foundation.selection;
/* compiled from: Toggleable.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\u0013\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\f\u0010\u0019\u001a\u00020\u000f*\u00020\u001aH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/selection/TriStateToggleableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/selection/TriStateToggleableNode;", "state", "Landroidx/compose/ui/state/ToggleableState;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "(Landroidx/compose/ui/state/ToggleableState;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLandroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TriStateToggleableElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.selection.TriStateToggleableNode> {
    private final boolean enabled;
    private final androidx.compose.foundation.IndicationNodeFactory indicationNodeFactory;
    private final androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onClick;
    private final androidx.compose.ui.semantics.Role role;
    private final androidx.compose.ui.state.ToggleableState state;

    private TriStateToggleableElement(androidx.compose.ui.state.ToggleableState r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.foundation.IndicationNodeFactory r3, boolean r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.interactionSource = r2
            r0.indicationNodeFactory = r3
            r0.enabled = r4
            r0.role = r5
            r0.onClick = r6
            return
    }

    public /* synthetic */ TriStateToggleableElement(androidx.compose.ui.state.ToggleableState r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.foundation.IndicationNodeFactory r3, boolean r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.selection.TriStateToggleableNode create() {
            r9 = this;
            androidx.compose.foundation.selection.TriStateToggleableNode r8 = new androidx.compose.foundation.selection.TriStateToggleableNode
            androidx.compose.ui.state.ToggleableState r1 = r9.state
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r9.interactionSource
            androidx.compose.foundation.IndicationNodeFactory r3 = r9.indicationNodeFactory
            boolean r4 = r9.enabled
            androidx.compose.ui.semantics.Role r5 = r9.role
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r9.onClick
            r7 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.selection.TriStateToggleableNode create() {
            r1 = this;
            androidx.compose.foundation.selection.TriStateToggleableNode r0 = r1.create()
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
            androidx.compose.foundation.selection.TriStateToggleableElement r5 = (androidx.compose.foundation.selection.TriStateToggleableElement) r5
            androidx.compose.ui.state.ToggleableState r2 = r4.state
            androidx.compose.ui.state.ToggleableState r3 = r5.state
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
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r4.onClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r5.onClick
            if (r2 == r5) goto L4b
            return r1
        L4b:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.ui.state.ToggleableState r0 = r3.state
            int r0 = r0.hashCode()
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
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r3.onClick
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "triStateToggleable"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "state"
            androidx.compose.ui.state.ToggleableState r2 = r3.state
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
            java.lang.String r0 = "onClick"
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r3.onClick
            r4.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.selection.TriStateToggleableNode r8) {
            r7 = this;
            androidx.compose.ui.state.ToggleableState r1 = r7.state
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r7.interactionSource
            androidx.compose.foundation.IndicationNodeFactory r3 = r7.indicationNodeFactory
            boolean r4 = r7.enabled
            androidx.compose.ui.semantics.Role r5 = r7.role
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r7.onClick
            r0 = r8
            r0.m946updateQzZPfjk(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.selection.TriStateToggleableNode r1) {
            r0 = this;
            androidx.compose.foundation.selection.TriStateToggleableNode r1 = (androidx.compose.foundation.selection.TriStateToggleableNode) r1
            r0.update2(r1)
            return
    }
}
