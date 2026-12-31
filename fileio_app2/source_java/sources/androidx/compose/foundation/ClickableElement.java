package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\u0013\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\f\u0010\u0019\u001a\u00020\u000f*\u00020\u001aH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/ClickableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/ClickableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "", "onClickLabel", "", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ClickableElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.ClickableNode> {
    private final boolean enabled;
    private final androidx.compose.foundation.IndicationNodeFactory indicationNodeFactory;
    private final androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onClick;
    private final java.lang.String onClickLabel;
    private final androidx.compose.ui.semantics.Role role;

    private ClickableElement(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            r0.indicationNodeFactory = r2
            r0.enabled = r3
            r0.onClickLabel = r4
            r0.role = r5
            r0.onClick = r6
            return
    }

    public /* synthetic */ ClickableElement(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.ClickableNode create() {
            r9 = this;
            androidx.compose.foundation.ClickableNode r8 = new androidx.compose.foundation.ClickableNode
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r9.interactionSource
            androidx.compose.foundation.IndicationNodeFactory r2 = r9.indicationNodeFactory
            boolean r3 = r9.enabled
            java.lang.String r4 = r9.onClickLabel
            androidx.compose.ui.semantics.Role r5 = r9.role
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r9.onClick
            r7 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.ClickableNode create() {
            r1 = this;
            androidx.compose.foundation.ClickableNode r0 = r1.create()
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
            androidx.compose.foundation.ClickableElement r5 = (androidx.compose.foundation.ClickableElement) r5
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r4.interactionSource
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r5.interactionSource
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L20
            return r1
        L20:
            androidx.compose.foundation.IndicationNodeFactory r2 = r4.indicationNodeFactory
            androidx.compose.foundation.IndicationNodeFactory r3 = r5.indicationNodeFactory
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L2b
            return r1
        L2b:
            boolean r2 = r4.enabled
            boolean r3 = r5.enabled
            if (r2 == r3) goto L32
            return r1
        L32:
            java.lang.String r2 = r4.onClickLabel
            java.lang.String r3 = r5.onClickLabel
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L3d
            return r1
        L3d:
            androidx.compose.ui.semantics.Role r2 = r4.role
            androidx.compose.ui.semantics.Role r3 = r5.role
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L48
            return r1
        L48:
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r4.onClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r5.onClick
            if (r2 == r5) goto L4f
            return r1
        L4f:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = r3.interactionSource
            r1 = 0
            if (r0 == 0) goto La
            int r0 = r0.hashCode()
            goto Lb
        La:
            r0 = r1
        Lb:
            int r0 = r0 * 31
            androidx.compose.foundation.IndicationNodeFactory r2 = r3.indicationNodeFactory
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r1
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            boolean r2 = r3.enabled
            int r2 = java.lang.Boolean.hashCode(r2)
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.onClickLabel
            if (r2 == 0) goto L2c
            int r2 = r2.hashCode()
            goto L2d
        L2c:
            r2 = r1
        L2d:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.ui.semantics.Role r2 = r3.role
            if (r2 == 0) goto L3c
            int r1 = r2.m5593unboximpl()
            int r1 = androidx.compose.ui.semantics.Role.m5591hashCodeimpl(r1)
        L3c:
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r3.onClick
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "clickable"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.enabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "enabled"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onClick"
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.onClick
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onClickLabel"
            java.lang.String r2 = r3.onClickLabel
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "role"
            androidx.compose.ui.semantics.Role r2 = r3.role
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "interactionSource"
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r3.interactionSource
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "indicationNodeFactory"
            androidx.compose.foundation.IndicationNodeFactory r1 = r3.indicationNodeFactory
            r4.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.ClickableNode r8) {
            r7 = this;
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r7.interactionSource
            androidx.compose.foundation.IndicationNodeFactory r2 = r7.indicationNodeFactory
            boolean r3 = r7.enabled
            java.lang.String r4 = r7.onClickLabel
            androidx.compose.ui.semantics.Role r5 = r7.role
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r7.onClick
            r0 = r8
            r0.m277updateQzZPfjk(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.ClickableNode r1) {
            r0 = this;
            androidx.compose.foundation.ClickableNode r1 = (androidx.compose.foundation.ClickableNode) r1
            r0.update2(r1)
            return
    }
}
