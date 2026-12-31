package androidx.compose.foundation.selection;
/* compiled from: Toggleable.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000eJP\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0002\b\u0014J\f\u0010\u0015\u001a\u00020\r*\u00020\u0016H\u0016R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/selection/ToggleableNode;", "Landroidx/compose/foundation/ClickableNode;", "value", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indicationNodeFactory", "Landroidx/compose/foundation/IndicationNodeFactory;", "enabled", "role", "Landroidx/compose/ui/semantics/Role;", "onValueChange", "Lkotlin/Function1;", "", "(ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/IndicationNodeFactory;ZLandroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "_onClick", "Lkotlin/Function0;", "get_onClick", "()Lkotlin/jvm/functions/Function0;", "update", "update-QzZPfjk", "applyAdditionalSemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ToggleableNode extends androidx.compose.foundation.ClickableNode {
    private final kotlin.jvm.functions.Function0<kotlin.Unit> _onClick;
    private kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onValueChange;
    private boolean value;


    private ToggleableNode(boolean r10, androidx.compose.foundation.interaction.MutableInteractionSource r11, androidx.compose.foundation.IndicationNodeFactory r12, boolean r13, androidx.compose.ui.semantics.Role r14, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r15) {
            r9 = this;
            androidx.compose.foundation.selection.ToggleableNode$1 r0 = new androidx.compose.foundation.selection.ToggleableNode$1
            r0.<init>(r15, r10)
            r7 = r0
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r8 = 0
            r5 = 0
            r1 = r9
            r2 = r11
            r3 = r12
            r4 = r13
            r6 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r9.value = r10
            r9.onValueChange = r15
            androidx.compose.foundation.selection.ToggleableNode$_onClick$1 r10 = new androidx.compose.foundation.selection.ToggleableNode$_onClick$1
            r10.<init>(r9)
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r9._onClick = r10
            return
    }

    public /* synthetic */ ToggleableNode(boolean r1, androidx.compose.foundation.interaction.MutableInteractionSource r2, androidx.compose.foundation.IndicationNodeFactory r3, boolean r4, androidx.compose.ui.semantics.Role r5, kotlin.jvm.functions.Function1 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnValueChange$p(androidx.compose.foundation.selection.ToggleableNode r0) {
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r0.onValueChange
            return r0
    }

    public static final /* synthetic */ boolean access$getValue$p(androidx.compose.foundation.selection.ToggleableNode r0) {
            boolean r0 = r0.value
            return r0
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            r1 = this;
            boolean r0 = r1.value
            androidx.compose.ui.state.ToggleableState r0 = androidx.compose.ui.state.ToggleableStateKt.ToggleableState(r0)
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setToggleableState(r2, r0)
            return
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> get_onClick() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1._onClick
            return r0
    }

    /* renamed from: update-QzZPfjk  reason: not valid java name */
    public final void m945updateQzZPfjk(boolean r8, androidx.compose.foundation.interaction.MutableInteractionSource r9, androidx.compose.foundation.IndicationNodeFactory r10, boolean r11, androidx.compose.ui.semantics.Role r12, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r13) {
            r7 = this;
            boolean r0 = r7.value
            if (r0 == r8) goto Lc
            r7.value = r8
            r8 = r7
            androidx.compose.ui.node.SemanticsModifierNode r8 = (androidx.compose.ui.node.SemanticsModifierNode) r8
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r8)
        Lc:
            r7.onValueChange = r13
            r4 = 0
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r7._onClick
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r12
            super.m277updateQzZPfjk(r1, r2, r3, r4, r5, r6)
            return
    }
}
