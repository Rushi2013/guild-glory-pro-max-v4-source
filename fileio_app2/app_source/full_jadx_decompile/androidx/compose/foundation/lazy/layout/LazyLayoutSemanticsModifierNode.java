package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutSemantics.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0002\u0010\rJ4\u0010\u001d\u001a\u00020\u001e2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\u001f\u001a\u00020\u001eH\u0002J\f\u0010 \u001a\u00020\u001e*\u00020!H\u0016R\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticsModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "itemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "state", "Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "userScrollEnabled", "", "reverseScrolling", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/lazy/layout/LazyLayoutSemanticState;Landroidx/compose/foundation/gestures/Orientation;ZZ)V", "collectionInfo", "Landroidx/compose/ui/semantics/CollectionInfo;", "getCollectionInfo", "()Landroidx/compose/ui/semantics/CollectionInfo;", "indexForKeyMapping", "Lkotlin/Function1;", "", "", "isVertical", "()Z", "scrollAxisRange", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "scrollToIndexAction", "shouldAutoInvalidate", "getShouldAutoInvalidate", "update", "", "updateCachedSemanticsValues", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyLayoutSemanticsModifierNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.SemanticsModifierNode {
    private final kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Integer> indexForKeyMapping;
    private kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> itemProviderLambda;
    private androidx.compose.foundation.gestures.Orientation orientation;
    private boolean reverseScrolling;
    private androidx.compose.ui.semantics.ScrollAxisRange scrollAxisRange;
    private kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> scrollToIndexAction;
    private androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState state;
    private boolean userScrollEnabled;

    public LazyLayoutSemanticsModifierNode(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r1, androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r2, androidx.compose.foundation.gestures.Orientation r3, boolean r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.itemProviderLambda = r1
            r0.state = r2
            r0.orientation = r3
            r0.userScrollEnabled = r4
            r0.reverseScrolling = r5
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$indexForKeyMapping$1 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$indexForKeyMapping$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.indexForKeyMapping = r1
            r0.updateCachedSemanticsValues()
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getItemProviderLambda$p(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode r0) {
            kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r0 = r0.itemProviderLambda
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState access$getState$p(androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode r0) {
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r0 = r0.state
            return r0
    }

    private final androidx.compose.ui.semantics.CollectionInfo getCollectionInfo() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r0 = r1.state
            androidx.compose.ui.semantics.CollectionInfo r0 = r0.collectionInfo()
            return r0
    }

    private final boolean isVertical() {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    private final void updateCachedSemanticsValues() {
            r4 = this;
            androidx.compose.ui.semantics.ScrollAxisRange r0 = new androidx.compose.ui.semantics.ScrollAxisRange
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$1 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$2 r2 = new androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$2
            r2.<init>(r4)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            boolean r3 = r4.reverseScrolling
            r0.<init>(r1, r2, r3)
            r4.scrollAxisRange = r0
            boolean r0 = r4.userScrollEnabled
            if (r0 == 0) goto L23
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3
            r0.<init>(r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L24
        L23:
            r0 = 0
        L24:
            r4.scrollToIndexAction = r0
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r5) {
            r4 = this;
            r0 = 1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setTraversalGroup(r5, r0)
            kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Integer> r1 = r4.indexForKeyMapping
            androidx.compose.ui.semantics.SemanticsPropertiesKt.indexForKey(r5, r1)
            boolean r1 = r4.isVertical()
            java.lang.String r2 = "scrollAxisRange"
            r3 = 0
            if (r1 == 0) goto L1e
            androidx.compose.ui.semantics.ScrollAxisRange r1 = r4.scrollAxisRange
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = r3
        L1a:
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setVerticalScrollAxisRange(r5, r1)
            goto L29
        L1e:
            androidx.compose.ui.semantics.ScrollAxisRange r1 = r4.scrollAxisRange
            if (r1 != 0) goto L26
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = r3
        L26:
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setHorizontalScrollAxisRange(r5, r1)
        L29:
            kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> r1 = r4.scrollToIndexAction
            if (r1 == 0) goto L30
            androidx.compose.ui.semantics.SemanticsPropertiesKt.scrollToIndex$default(r5, r3, r1, r0, r3)
        L30:
            androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$applySemantics$2 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$applySemantics$2
            r1.<init>(r4)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.semantics.SemanticsPropertiesKt.getScrollViewportLength$default(r5, r3, r1, r0, r3)
            androidx.compose.ui.semantics.CollectionInfo r0 = r4.getCollectionInfo()
            androidx.compose.ui.semantics.SemanticsPropertiesKt.setCollectionInfo(r5, r0)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final void update(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r1, androidx.compose.foundation.lazy.layout.LazyLayoutSemanticState r2, androidx.compose.foundation.gestures.Orientation r3, boolean r4, boolean r5) {
            r0 = this;
            r0.itemProviderLambda = r1
            r0.state = r2
            androidx.compose.foundation.gestures.Orientation r1 = r0.orientation
            if (r1 == r3) goto L10
            r0.orientation = r3
            r1 = r0
            androidx.compose.ui.node.SemanticsModifierNode r1 = (androidx.compose.ui.node.SemanticsModifierNode) r1
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r1)
        L10:
            boolean r1 = r0.userScrollEnabled
            if (r1 != r4) goto L18
            boolean r1 = r0.reverseScrolling
            if (r1 == r5) goto L25
        L18:
            r0.userScrollEnabled = r4
            r0.reverseScrolling = r5
            r0.updateCachedSemanticsValues()
            r1 = r0
            androidx.compose.ui.node.SemanticsModifierNode r1 = (androidx.compose.ui.node.SemanticsModifierNode) r1
            androidx.compose.ui.node.SemanticsModifierNodeKt.invalidateSemantics(r1)
        L25:
            return
    }
}
