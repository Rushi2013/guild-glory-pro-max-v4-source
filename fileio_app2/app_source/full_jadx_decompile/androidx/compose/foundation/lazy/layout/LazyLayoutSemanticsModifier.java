package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutSemantics.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\rJ\b\u0010\u0017\u001a\u00020\u0002H\u0016J\u0013\u0010\u0018\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\f\u0010 \u001a\u00020\u001e*\u00020!H\u0016R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013¨\u0006\""}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "state", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "userScrollEnabled", "", "reverseScrolling", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;Landroidx/compose/foundation/gestures/Orientation;ZZ)V", "getItemProviderLambda", "()Lkotlin/jvm/functions/Function0;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "getReverseScrolling", "()Z", "getState", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "getUserScrollEnabled", "create", "equals", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyLayoutSemanticsModifier extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode> {
    private final kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> itemProviderLambda;
    private final androidx.compose.foundation.gestures.Orientation orientation;
    private final boolean reverseScrolling;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState state;
    private final boolean userScrollEnabled;

    public LazyLayoutSemanticsModifier(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r1, androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r2, androidx.compose.foundation.gestures.Orientation r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.itemProviderLambda = r1
            r0.state = r2
            r0.orientation = r3
            r0.userScrollEnabled = r4
            r0.reverseScrolling = r5
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode create() {
            r7 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode r6 = new androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r1 = r7.itemProviderLambda
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r2 = r7.state
            androidx.compose.foundation.gestures.Orientation r3 = r7.orientation
            boolean r4 = r7.userScrollEnabled
            boolean r5 = r7.reverseScrolling
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode create() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r1 = r4.itemProviderLambda
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier r5 = (androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifier) r5
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r3 = r5.itemProviderLambda
            if (r1 == r3) goto L13
            return r2
        L13:
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r1 = r4.state
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r3 = r5.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            androidx.compose.foundation.gestures.Orientation r1 = r4.orientation
            androidx.compose.foundation.gestures.Orientation r3 = r5.orientation
            if (r1 == r3) goto L25
            return r2
        L25:
            boolean r1 = r4.userScrollEnabled
            boolean r3 = r5.userScrollEnabled
            if (r1 == r3) goto L2c
            return r2
        L2c:
            boolean r1 = r4.reverseScrolling
            boolean r5 = r5.reverseScrolling
            if (r1 == r5) goto L33
            return r2
        L33:
            return r0
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> getItemProviderLambda() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r0 = r1.itemProviderLambda
            return r0
    }

    public final androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r1.orientation
            return r0
    }

    public final boolean getReverseScrolling() {
            r1 = this;
            boolean r0 = r1.reverseScrolling
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState getState() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r0 = r1.state
            return r0
    }

    public final boolean getUserScrollEnabled() {
            r1 = this;
            boolean r0 = r1.userScrollEnabled
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r0 = r2.itemProviderLambda
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r1 = r2.state
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.gestures.Orientation r1 = r2.orientation
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.userScrollEnabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.reverseScrolling
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode r7) {
            r6 = this;
            kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r1 = r6.itemProviderLambda
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r2 = r6.state
            androidx.compose.foundation.gestures.Orientation r3 = r6.orientation
            boolean r4 = r6.userScrollEnabled
            boolean r5 = r6.reverseScrolling
            r0 = r7
            r0.update(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode) r1
            r0.update2(r1)
            return
    }
}
