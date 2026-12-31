package androidx.compose.foundation;
/* compiled from: Clickable.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0002H\u0016J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016J\f\u0010\u001c\u001a\u00020\u000f*\u00020\u001dH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/CombinedClickableElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/CombinedClickableNodeImpl;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "", "onClickLabel", "", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "onLongClickLabel", "onLongClick", "onDoubleClick", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CombinedClickableElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.CombinedClickableNodeImpl> {
    private final boolean enabled;
    private final androidx.compose.foundation.IndicationNodeFactory indicationNodeFactory;
    private final androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onClick;
    private final java.lang.String onClickLabel;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onDoubleClick;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onLongClick;
    private final java.lang.String onLongClickLabel;
    private final androidx.compose.ui.semantics.Role role;

    private CombinedClickableElement(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6, java.lang.String r7, kotlin.jvm.functions.Function0<kotlin.Unit> r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9) {
            r0 = this;
            r0.<init>()
            r0.interactionSource = r1
            r0.indicationNodeFactory = r2
            r0.enabled = r3
            r0.onClickLabel = r4
            r0.role = r5
            r0.onClick = r6
            r0.onLongClickLabel = r7
            r0.onLongClick = r8
            r0.onDoubleClick = r9
            return
    }

    public /* synthetic */ CombinedClickableElement(androidx.compose.foundation.interaction.MutableInteractionSource r1, androidx.compose.foundation.IndicationNodeFactory r2, boolean r3, java.lang.String r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0 r6, java.lang.String r7, kotlin.jvm.functions.Function0 r8, kotlin.jvm.functions.Function0 r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.CombinedClickableNodeImpl create() {
            r12 = this;
            androidx.compose.foundation.CombinedClickableNodeImpl r11 = new androidx.compose.foundation.CombinedClickableNodeImpl
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r12.onClick
            java.lang.String r2 = r12.onLongClickLabel
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r12.onLongClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r12.onDoubleClick
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r12.interactionSource
            androidx.compose.foundation.IndicationNodeFactory r6 = r12.indicationNodeFactory
            boolean r7 = r12.enabled
            java.lang.String r8 = r12.onClickLabel
            androidx.compose.ui.semantics.Role r9 = r12.role
            r10 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.CombinedClickableNodeImpl create() {
            r1 = this;
            androidx.compose.foundation.CombinedClickableNodeImpl r0 = r1.create()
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
            androidx.compose.foundation.CombinedClickableElement r5 = (androidx.compose.foundation.CombinedClickableElement) r5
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
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r5.onClick
            if (r2 == r3) goto L4f
            return r1
        L4f:
            java.lang.String r2 = r4.onLongClickLabel
            java.lang.String r3 = r5.onLongClickLabel
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L5a
            return r1
        L5a:
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r4.onLongClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r5.onLongClick
            if (r2 == r3) goto L61
            return r1
        L61:
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r4.onDoubleClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r5.onDoubleClick
            if (r2 == r5) goto L68
            return r1
        L68:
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
            if (r2 == 0) goto L3d
            int r2 = r2.m5593unboximpl()
            int r2 = androidx.compose.ui.semantics.Role.m5591hashCodeimpl(r2)
            goto L3e
        L3d:
            r2 = r1
        L3e:
            int r0 = r0 + r2
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.onClick
            int r2 = r2.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r2 = r3.onLongClickLabel
            if (r2 == 0) goto L53
            int r2 = r2.hashCode()
            goto L54
        L53:
            r2 = r1
        L54:
            int r0 = r0 + r2
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.onLongClick
            if (r2 == 0) goto L60
            int r2 = r2.hashCode()
            goto L61
        L60:
            r2 = r1
        L61:
            int r0 = r0 + r2
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.onDoubleClick
            if (r2 == 0) goto L6c
            int r1 = r2.hashCode()
        L6c:
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "combinedClickable"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "indicationNodeFactory"
            androidx.compose.foundation.IndicationNodeFactory r2 = r3.indicationNodeFactory
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "interactionSource"
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r3.interactionSource
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.enabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "enabled"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onClickLabel"
            java.lang.String r2 = r3.onClickLabel
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "role"
            androidx.compose.ui.semantics.Role r2 = r3.role
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onClick"
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.onClick
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onDoubleClick"
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.onDoubleClick
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onLongClick"
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.onLongClick
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "onLongClickLabel"
            java.lang.String r1 = r3.onLongClickLabel
            r4.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.CombinedClickableNodeImpl r11) {
            r10 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r10.onClick
            java.lang.String r2 = r10.onLongClickLabel
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r10.onLongClick
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r10.onDoubleClick
            androidx.compose.foundation.interaction.MutableInteractionSource r5 = r10.interactionSource
            androidx.compose.foundation.IndicationNodeFactory r6 = r10.indicationNodeFactory
            boolean r7 = r10.enabled
            java.lang.String r8 = r10.onClickLabel
            androidx.compose.ui.semantics.Role r9 = r10.role
            r0 = r11
            r0.mo285updatenSzSaCc(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.CombinedClickableNodeImpl r1) {
            r0 = this;
            androidx.compose.foundation.CombinedClickableNodeImpl r1 = (androidx.compose.foundation.CombinedClickableNodeImpl) r1
            r0.update2(r1)
            return
    }
}
