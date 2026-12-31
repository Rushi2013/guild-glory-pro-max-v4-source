package androidx.compose.foundation.selection;
/* compiled from: Selectable.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJJ\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0002\b\u0010J\f\u0010\u0011\u001a\u00020\r*\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/selection/SelectableNode;", "Landroidx/compose/foundation/ClickableNode;", "selected", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "role", "Landroidx/compose/ui/semantics/Role;", "onClick", "Lkotlin/Function0;", "", "(ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLandroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "update", "update-QzZPfjk", "applyAdditionalSemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SelectableNode extends androidx.compose.foundation.ClickableNode {
    private boolean selected;

    private SelectableNode(boolean r9, androidx.compose.foundation.interaction.MutableInteractionSource r10, androidx.compose.foundation.IndicationNodeFactory r11, boolean r12, androidx.compose.ui.semantics.Role r13, kotlin.jvm.functions.Function0<kotlin.Unit> r14) {
            r8 = this;
            r4 = 0
            r7 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.selected = r9
            return
    }

    public /* synthetic */ SelectableNode(boolean r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.foundation.IndicationNodeFactory r3, boolean r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function0 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            r1 = this;
            boolean r0 = r1.selected
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setSelected(r2, r0)
            return
    }

    /* renamed from: update-QzZPfjk  reason: not valid java name */
    public final void m936updateQzZPfjk(boolean r8, androidx.compose.foundation.interaction.MutableInteractionSource r9, androidx.compose.foundation.IndicationNodeFactory r10, boolean r11, androidx.compose.ui.semantics.Role r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13) {
            r7 = this;
            boolean r0 = r7.selected
            if (r0 == r8) goto Lc
            r7.selected = r8
            r8 = r7
            androidx.compose.ui.node.SemanticsModifierNode r8 = (androidx.compose.ui.node.SemanticsModifierNode) r8
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r8)
        Lc:
            r4 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r12
            r6 = r13
            super.m277updateQzZPfjk(r1, r2, r3, r4, r5, r6)
            return
    }
}
