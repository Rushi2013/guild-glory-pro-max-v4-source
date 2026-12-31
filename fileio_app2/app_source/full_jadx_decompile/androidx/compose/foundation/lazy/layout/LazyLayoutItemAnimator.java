package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem;
/* compiled from: LazyLayoutItemAnimator.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0003IJKB\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010(\u001a\u0004\u0018\u00010\u00072\u0006\u0010)\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u000bJ1\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00028\u00002\u0006\u0010&\u001a\u00020\u000b2\u0012\b\u0002\u0010.\u001a\f0\u0010R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0002\u0010/J\u0082\u0001\u00100\u001a\u00020,2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000b2\f\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\f\u001a\u00020\r2\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u0000062\u0006\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020#2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@J\u0010\u0010A\u001a\u00020,2\u0006\u0010)\u001a\u00020\u0003H\u0002J\u0006\u0010B\u001a\u00020,J\u001f\u0010C\u001a\u00020,2\u0006\u0010-\u001a\u00028\u00002\b\b\u0002\u0010D\u001a\u00020#H\u0002¢\u0006\u0002\u0010EJ\u0019\u0010F\u001a\u00020\u000b*\u00020G2\u0006\u0010-\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010HR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f0\u0010R\b\u0012\u0004\u0012\u00028\u00000\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\u00020\u00128Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u001f\u001a\u00020\u000b*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0018\u0010\"\u001a\u00020#*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0018\u0010&\u001a\u00020\u000b*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006L"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "T", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;", "", "()V", "disappearingItems", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "displayingNode", "Landroidx/compose/ui/node/DrawModifierNode;", "firstVisibleIndex", "", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "keyToItemInfoMap", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;", "minSizeToFitDisappearingItems", "Landroidx/compose/ui/unit/IntSize;", "getMinSizeToFitDisappearingItems-YbymL2g", "()J", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "movingAwayKeys", "Landroidx/collection/MutableScatterSet;", "movingAwayToEndBound", "movingAwayToStartBound", "movingInFromEndBound", "movingInFromStartBound", "crossAxisOffset", "getCrossAxisOffset", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "hasAnimations", "", "getHasAnimations", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)Z", "mainAxisOffset", "getMainAxisOffset", "getAnimation", "key", "placeableIndex", "initializeAnimation", "", "item", "itemInfo", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;ILandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;)V", "onMeasured", "consumedScroll", "layoutWidth", "layoutHeight", "positionedItems", "itemProvider", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider;", "isVertical", "isLookingAhead", "laneCount", "hasLookaheadOccurred", "layoutMinOffset", "layoutMaxOffset", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "removeInfoForKey", "reset", "startPlacementAnimationsIfNeeded", "isMovingAway", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;Z)V", "updateAndReturnOffsetFor", "", "([ILandroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;)I", "DisplayingDisappearingItemsElement", "DisplayingDisappearingItemsNode", "ItemInfo", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutItemAnimator<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> {
    public static final int $stable = 8;
    private final java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation> disappearingItems;
    private androidx.compose.ui.node.DrawModifierNode displayingNode;
    private int firstVisibleIndex;
    private androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap keyIndexMap;
    private final androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>.ItemInfo> keyToItemInfoMap;
    private final androidx.compose.ui.Modifier modifier;
    private final androidx.collection.MutableScatterSet<java.lang.Object> movingAwayKeys;
    private final java.util.List<T> movingAwayToEndBound;
    private final java.util.List<T> movingAwayToStartBound;
    private final java.util.List<T> movingInFromEndBound;
    private final java.util.List<T> movingInFromStartBound;

    /* compiled from: LazyLayoutItemAnimator.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0004HÂ\u0003J\u0017\u0010\u0007\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0001J\b\u0010\b\u001a\u00020\u0002H\u0016J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\f\u0010\u0014\u001a\u00020\u0012*\u00020\u0015H\u0016R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "component1", "copy", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class DisplayingDisappearingItemsElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode> {
        private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> animator;

        public DisplayingDisappearingItemsElement(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1) {
                r0 = this;
                r0.<init>()
                r0.animator = r1
                return
        }

        private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> component1() {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r1.animator
                return r0
        }

        public static /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsElement copy$default(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsElement r0, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1 = r0.animator
            L6:
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement r0 = r0.copy(r1)
                return r0
        }

        public final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsElement copy(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r2) {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement
                r0.<init>(r2)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.compose.ui.node.ModifierNodeElement
        public androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode create() {
                r2 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsNode r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsNode
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1 = r2.animator
                r0.<init>(r1)
                return r0
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode create() {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsNode r0 = r1.create()
                androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
                return r0
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsElement
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement r4 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsElement) r4
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1 = r3.animator
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r4 = r4.animator
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public int hashCode() {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r1.animator
                int r0 = r0.hashCode()
                return r0
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
                r1 = this;
                java.lang.String r0 = "DisplayingDisappearingItemsElement"
                r2.setName(r0)
                return
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DisplayingDisappearingItemsElement(animator="
                r0.<init>(r1)
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1 = r2.animator
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }

        /* renamed from: update  reason: avoid collision after fix types in other method */
        public void update2(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode r2) {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r1.animator
                r2.setAnimator(r0)
                return
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode r1) {
                r0 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsNode r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode) r1
                r0.update2(r1)
                return
        }
    }

    /* compiled from: LazyLayoutItemAnimator.kt */
    @kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0002\u0010\u0005J\r\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0004HÂ\u0003J\u0017\u0010\u0007\u001a\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0011\u001a\u00020\u000f2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\f\u0010\u0014\u001a\u00020\u000f*\u00020\u0015H\u0016R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "animator", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "component1", "copy", "equals", "", "other", "", "hashCode", "", "onAttach", "", "onDetach", "setAnimator", "toString", "", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class DisplayingDisappearingItemsNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.DrawModifierNode {
        private androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> animator;

        public DisplayingDisappearingItemsNode(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1) {
                r0 = this;
                r0.<init>()
                r0.animator = r1
                return
        }

        private final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> component1() {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r1.animator
                return r0
        }

        public static /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode copy$default(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode r0, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1 = r0.animator
            L6:
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsNode r0 = r0.copy(r1)
                return r0
        }

        public final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode copy(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r2) {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsNode r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsNode
                r0.<init>(r2)
                return r0
        }

        @Override // androidx.compose.ui.node.DrawModifierNode
        public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r10) {
                r9 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r9.animator
                java.util.List r0 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.access$getDisappearingItems$p(r0)
                int r1 = r0.size()
                r2 = 0
            Lb:
                if (r2 >= r1) goto L70
                java.lang.Object r3 = r0.get(r2)
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation) r3
                androidx.compose.ui.graphics.layer.GraphicsLayer r4 = r3.getLayer()
                if (r4 != 0) goto L1a
                goto L5e
            L1a:
                long r5 = r3.m838getFinalOffsetnOccac()
                int r5 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
                float r5 = (float) r5
                long r6 = r3.m838getFinalOffsetnOccac()
                int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
                float r3 = (float) r3
                r6 = r10
                androidx.compose.ui.graphics.drawscope.DrawScope r6 = (androidx.compose.ui.graphics.drawscope.DrawScope) r6
                long r7 = r4.m4489getTopLeftnOccac()
                int r7 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r7)
                float r7 = (float) r7
                float r5 = r5 - r7
                long r7 = r4.m4489getTopLeftnOccac()
                int r7 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r7)
                float r7 = (float) r7
                float r3 = r3 - r7
                androidx.compose.ui.graphics.drawscope.DrawContext r7 = r6.getDrawContext()
                androidx.compose.ui.graphics.drawscope.DrawTransform r7 = r7.getTransform()
                r7.translate(r5, r3)
                androidx.compose.ui.graphics.layer.GraphicsLayerKt.drawLayer(r6, r4)     // Catch: java.lang.Throwable -> L61
                androidx.compose.ui.graphics.drawscope.DrawContext r4 = r6.getDrawContext()
                androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r4.getTransform()
                float r5 = -r5
                float r3 = -r3
                r4.translate(r5, r3)
            L5e:
                int r2 = r2 + 1
                goto Lb
            L61:
                r10 = move-exception
                androidx.compose.ui.graphics.drawscope.DrawContext r0 = r6.getDrawContext()
                androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()
                float r1 = -r5
                float r2 = -r3
                r0.translate(r1, r2)
                throw r10
            L70:
                r10.drawContent()
                return
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsNode r4 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.DisplayingDisappearingItemsNode) r4
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1 = r3.animator
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r4 = r4.animator
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public int hashCode() {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r1.animator
                int r0 = r0.hashCode()
                return r0
        }

        @Override // androidx.compose.ui.Modifier.Node
        public void onAttach() {
                r2 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r2.animator
                r1 = r2
                androidx.compose.ui.node.DrawModifierNode r1 = (androidx.compose.ui.node.DrawModifierNode) r1
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.access$setDisplayingNode$p(r0, r1)
                return
        }

        @Override // androidx.compose.ui.Modifier.Node
        public void onDetach() {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r1.animator
                r0.reset()
                return
        }

        public final void setAnimator(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r2) {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r1.animator
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                if (r0 != 0) goto L1f
                androidx.compose.ui.Modifier$Node r0 = r1.getNode()
                boolean r0 = r0.isAttached()
                if (r0 == 0) goto L1f
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r0 = r1.animator
                r0.reset()
                r0 = r1
                androidx.compose.ui.node.DrawModifierNode r0 = (androidx.compose.ui.node.DrawModifierNode) r0
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.access$setDisplayingNode$p(r2, r0)
                r1.animator = r2
            L1f:
                return
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DisplayingDisappearingItemsNode(animator="
                r0.<init>(r1)
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<?> r1 = r2.animator
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: LazyLayoutItemAnimator.kt */
    @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J=\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00028\u00002\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010*R0\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u001e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u001a\u0010 \u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0013\"\u0004\b\"\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo;", "", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "<set-?>", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "animations", "getAnimations", "()[Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "[Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "getConstraints-DWUhwKw", "()Landroidx/compose/ui/unit/Constraints;", "setConstraints-_Sx5XlM", "(Landroidx/compose/ui/unit/Constraints;)V", "crossAxisOffset", "", "getCrossAxisOffset", "()I", "setCrossAxisOffset", "(I)V", "isRunningPlacement", "", "()Z", "lane", "getLane", "setLane", "layoutMaxOffset", "getLayoutMaxOffset", "layoutMinOffset", "getLayoutMinOffset", "span", "getSpan", "setSpan", "updateAnimation", "", "positionedItem", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItem;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;III)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class ItemInfo {
        private androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] animations;
        private androidx.compose.ui.unit.Constraints constraints;
        private int crossAxisOffset;
        private int lane;
        private int layoutMaxOffset;
        private int layoutMinOffset;
        private int span;
        final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T> this$0;

        public ItemInfo(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r1 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimatorKt.access$getEmptyArray$p()
                r0.animations = r1
                r1 = 1
                r0.span = r1
                return
        }

        private final boolean isRunningPlacement() {
                r6 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r0 = r6.animations
                int r1 = r0.length
                r2 = 0
                r3 = r2
            L5:
                if (r3 >= r1) goto L17
                r4 = r0[r3]
                if (r4 == 0) goto L14
                boolean r4 = r4.isRunningMovingAwayAnimation()
                r5 = 1
                if (r4 != r5) goto L14
                r2 = r5
                goto L17
            L14:
                int r3 = r3 + 1
                goto L5
            L17:
                return r2
        }

        public static /* synthetic */ void updateAnimation$default(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo r7, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r8, kotlinx.coroutines.CoroutineScope r9, androidx.compose.ui.graphics.GraphicsContext r10, int r11, int r12, int r13, int r14, java.lang.Object r15) {
                r14 = r14 & 32
                if (r14 == 0) goto La
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r13 = r7.this$0
                int r13 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.access$getCrossAxisOffset(r13, r8)
            La:
                r6 = r13
                r0 = r7
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r5 = r12
                r0.updateAnimation(r1, r2, r3, r4, r5, r6)
                return
        }

        public final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] getAnimations() {
                r1 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r0 = r1.animations
                return r0
        }

        /* renamed from: getConstraints-DWUhwKw  reason: not valid java name */
        public final androidx.compose.ui.unit.Constraints m847getConstraintsDWUhwKw() {
                r1 = this;
                androidx.compose.ui.unit.Constraints r0 = r1.constraints
                return r0
        }

        public final int getCrossAxisOffset() {
                r1 = this;
                int r0 = r1.crossAxisOffset
                return r0
        }

        public final int getLane() {
                r1 = this;
                int r0 = r1.lane
                return r0
        }

        public final int getLayoutMaxOffset() {
                r1 = this;
                int r0 = r1.layoutMaxOffset
                return r0
        }

        public final int getLayoutMinOffset() {
                r1 = this;
                int r0 = r1.layoutMinOffset
                return r0
        }

        public final int getSpan() {
                r1 = this;
                int r0 = r1.span
                return r0
        }

        /* renamed from: setConstraints-_Sx5XlM  reason: not valid java name */
        public final void m848setConstraints_Sx5XlM(androidx.compose.ui.unit.Constraints r1) {
                r0 = this;
                r0.constraints = r1
                return
        }

        public final void setCrossAxisOffset(int r1) {
                r0 = this;
                r0.crossAxisOffset = r1
                return
        }

        public final void setLane(int r1) {
                r0 = this;
                r0.lane = r1
                return
        }

        public final void setSpan(int r1) {
                r0 = this;
                r0.span = r1
                return
        }

        public final void updateAnimation(T r4, kotlinx.coroutines.CoroutineScope r5, androidx.compose.ui.graphics.GraphicsContext r6, int r7, int r8, int r9) {
                r3 = this;
                boolean r0 = r3.isRunningPlacement()
                if (r0 != 0) goto La
                r3.layoutMinOffset = r7
                r3.layoutMaxOffset = r8
            La:
                int r7 = r4.getPlaceablesCount()
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r8 = r3.animations
                int r8 = r8.length
            L11:
                if (r7 >= r8) goto L1f
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r0 = r3.animations
                r0 = r0[r7]
                if (r0 == 0) goto L1c
                r0.release()
            L1c:
                int r7 = r7 + 1
                goto L11
            L1f:
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r7 = r3.animations
                int r7 = r7.length
                int r8 = r4.getPlaceablesCount()
                if (r7 == r8) goto L3b
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r7 = r3.animations
                int r8 = r4.getPlaceablesCount()
                java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r8)
                java.lang.String r8 = "copyOf(this, newSize)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r8)
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r7 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[]) r7
                r3.animations = r7
            L3b:
                long r7 = r4.mo792getConstraintsmsEJaDk()
                androidx.compose.ui.unit.Constraints r7 = androidx.compose.ui.unit.Constraints.m6240boximpl(r7)
                r3.constraints = r7
                r3.crossAxisOffset = r9
                int r7 = r4.getLane()
                r3.lane = r7
                int r7 = r4.getSpan()
                r3.span = r7
                int r7 = r4.getPlaceablesCount()
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r8 = r3.this$0
                r9 = 0
            L5a:
                if (r9 >= r7) goto La3
                java.lang.Object r0 = r4.getParentData(r9)
                androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode r0 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimatorKt.access$getSpecs(r0)
                if (r0 != 0) goto L75
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r0 = r3.animations
                r0 = r0[r9]
                if (r0 == 0) goto L6f
                r0.release()
            L6f:
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r0 = r3.animations
                r1 = 0
                r0[r9] = r1
                goto La0
            L75:
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r1 = r3.animations
                r1 = r1[r9]
                if (r1 != 0) goto L8b
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo$updateAnimation$1$animation$1 r2 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo$updateAnimation$1$animation$1
                r2.<init>(r8)
                kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
                r1.<init>(r5, r6, r2)
                androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r2 = r3.animations
                r2[r9] = r1
            L8b:
                androidx.compose.animation.core.FiniteAnimationSpec r2 = r0.getFadeInSpec()
                r1.setFadeInSpec(r2)
                androidx.compose.animation.core.FiniteAnimationSpec r2 = r0.getPlacementSpec()
                r1.setPlacementSpec(r2)
                androidx.compose.animation.core.FiniteAnimationSpec r0 = r0.getFadeOutSpec()
                r1.setFadeOutSpec(r0)
            La0:
                int r9 = r9 + 1
                goto L5a
            La3:
                return
        }
    }

    static {
            return
    }

    public LazyLayoutItemAnimator() {
            r1 = this;
            r1.<init>()
            androidx.collection.MutableScatterMap r0 = androidx.collection.ScatterMapKt.mutableScatterMapOf()
            r1.keyToItemInfoMap = r0
            androidx.collection.MutableScatterSet r0 = androidx.collection.ScatterSetKt.mutableScatterSetOf()
            r1.movingAwayKeys = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.movingInFromStartBound = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.movingInFromEndBound = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.movingAwayToStartBound = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.movingAwayToEndBound = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.disappearingItems = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement
            r0.<init>(r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1.modifier = r0
            return
    }

    public static final /* synthetic */ int access$getCrossAxisOffset(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r0, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r1) {
            int r0 = r0.getCrossAxisOffset(r1)
            return r0
    }

    public static final /* synthetic */ java.util.List access$getDisappearingItems$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r0) {
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation> r0 = r0.disappearingItems
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.DrawModifierNode access$getDisplayingNode$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r0) {
            androidx.compose.ui.node.DrawModifierNode r0 = r0.displayingNode
            return r0
    }

    public static final /* synthetic */ void access$setDisplayingNode$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r0, androidx.compose.ui.node.DrawModifierNode r1) {
            r0.displayingNode = r1
            return
    }

    private final int getCrossAxisOffset(androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r3) {
            r2 = this;
            r0 = 0
            long r0 = r3.mo793getOffsetBjo55l4(r0)
            boolean r3 = r3.isVertical()
            if (r3 != 0) goto L10
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            goto L14
        L10:
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
        L14:
            return r3
    }

    private final boolean getHasAnimations(T r5) {
            r4 = this;
            int r0 = r5.getPlaceablesCount()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L17
            java.lang.Object r3 = r5.getParentData(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutAnimationSpecsNode r3 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimatorKt.access$getSpecs(r3)
            if (r3 == 0) goto L14
            r5 = 1
            return r5
        L14:
            int r2 = r2 + 1
            goto L6
        L17:
            return r1
    }

    private final int getMainAxisOffset(androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r3) {
            r2 = this;
            r0 = 0
            long r0 = r3.mo793getOffsetBjo55l4(r0)
            boolean r3 = r3.isVertical()
            if (r3 == 0) goto L10
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            goto L14
        L10:
            int r3 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
        L14:
            return r3
    }

    private final void initializeAnimation(T r12, int r13, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>.ItemInfo r14) {
            r11 = this;
            r0 = 0
            long r7 = r12.mo793getOffsetBjo55l4(r0)
            boolean r1 = r12.isVertical()
            if (r1 == 0) goto L15
            r5 = 1
            r6 = 0
            r3 = 0
            r1 = r7
            r4 = r13
            long r1 = androidx.compose.ui.unit.IntOffset.m6423copyiSbpLlY$default(r1, r3, r4, r5, r6)
            goto L1e
        L15:
            r5 = 2
            r6 = 0
            r4 = 0
            r1 = r7
            r3 = r13
            long r1 = androidx.compose.ui.unit.IntOffset.m6423copyiSbpLlY$default(r1, r3, r4, r5, r6)
        L1e:
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r13 = r14.getAnimations()
            int r14 = r13.length
            r3 = r0
        L24:
            if (r0 >= r14) goto L3f
            r4 = r13[r0]
            int r5 = r3 + 1
            if (r4 == 0) goto L3b
            long r9 = r12.mo793getOffsetBjo55l4(r3)
            long r9 = androidx.compose.ui.unit.IntOffset.m6430minusqkQi6aY(r9, r7)
            long r9 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r1, r9)
            r4.m844setRawOffsetgyyYBs(r9)
        L3b:
            int r0 = r0 + 1
            r3 = r5
            goto L24
        L3f:
            return
    }

    static /* synthetic */ void initializeAnimation$default(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r0, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r1, int r2, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L13
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r3 = r0.keyToItemInfoMap
            java.lang.Object r4 = r1.getKey()
            java.lang.Object r3 = r3.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r3
        L13:
            r0.initializeAnimation(r1, r2, r3)
            return
    }

    private final void removeInfoForKey(java.lang.Object r4) {
            r3 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r3.keyToItemInfoMap
            java.lang.Object r4 = r0.remove(r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r4 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r4
            if (r4 == 0) goto L1e
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r4 = r4.getAnimations()
            if (r4 == 0) goto L1e
            int r0 = r4.length
            r1 = 0
        L12:
            if (r1 >= r0) goto L1e
            r2 = r4[r1]
            if (r2 == 0) goto L1b
            r2.release()
        L1b:
            int r1 = r1 + 1
            goto L12
        L1e:
            return
    }

    private final void startPlacementAnimationsIfNeeded(T r13, boolean r14) {
            r12 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r12.keyToItemInfoMap
            java.lang.Object r1 = r13.getKey()
            java.lang.Object r0 = r0.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r0 = r0.getAnimations()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L16:
            if (r2 >= r1) goto L46
            r4 = r0[r2]
            int r5 = r3 + 1
            if (r4 == 0) goto L42
            long r6 = r13.mo793getOffsetBjo55l4(r3)
            long r8 = r4.m841getRawOffsetnOccac()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$Companion r3 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.Companion
            long r10 = r3.m845getNotInitializednOccac()
            boolean r3 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r8, r10)
            if (r3 != 0) goto L3f
            boolean r3 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r8, r6)
            if (r3 != 0) goto L3f
            long r8 = androidx.compose.ui.unit.IntOffset.m6430minusqkQi6aY(r6, r8)
            r4.m837animatePlacementDeltaar5cAso(r8, r14)
        L3f:
            r4.m844setRawOffsetgyyYBs(r6)
        L42:
            int r2 = r2 + 1
            r3 = r5
            goto L16
        L46:
            return
    }

    static /* synthetic */ void startPlacementAnimationsIfNeeded$default(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator r0, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.startPlacementAnimationsIfNeeded(r1, r2)
            return
    }

    private final int updateAndReturnOffsetFor(int[] r6, T r7) {
            r5 = this;
            int r0 = r7.getLane()
            int r1 = r7.getSpan()
            int r1 = r1 + r0
            r2 = 0
        La:
            if (r0 >= r1) goto L1c
            r3 = r6[r0]
            int r4 = r7.getMainAxisSizeWithSpacings()
            int r3 = r3 + r4
            r6[r0] = r3
            int r2 = java.lang.Math.max(r2, r3)
            int r0 = r0 + 1
            goto La
        L1c:
            return r2
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation getAnimation(java.lang.Object r2, int r3) {
            r1 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r1.keyToItemInfoMap
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r2
            if (r2 == 0) goto L13
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r2 = r2.getAnimations()
            if (r2 == 0) goto L13
            r2 = r2[r3]
            goto L14
        L13:
            r2 = 0
        L14:
            return r2
    }

    /* renamed from: getMinSizeToFitDisappearingItems-YbymL2g  reason: not valid java name */
    public final long m846getMinSizeToFitDisappearingItemsYbymL2g() {
            r11 = this;
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r0.m6474getZeroYbymL2g()
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation> r2 = r11.disappearingItems
            int r3 = r2.size()
            r4 = 0
        Ld:
            if (r4 >= r3) goto L54
            java.lang.Object r5 = r2.get(r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r5 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation) r5
            androidx.compose.ui.graphics.layer.GraphicsLayer r6 = r5.getLayer()
            if (r6 == 0) goto L51
            int r7 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            long r8 = r5.m841getRawOffsetnOccac()
            int r8 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r8)
            long r9 = r6.m4487getSizeYbymL2g()
            int r9 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r9)
            int r8 = r8 + r9
            int r7 = java.lang.Math.max(r7, r8)
            int r0 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            long r8 = r5.m841getRawOffsetnOccac()
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r8)
            long r5 = r6.m4487getSizeYbymL2g()
            int r5 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r5)
            int r1 = r1 + r5
            int r0 = java.lang.Math.max(r0, r1)
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r7, r0)
        L51:
            int r4 = r4 + 1
            goto Ld
        L54:
            return r0
    }

    public final androidx.compose.ui.Modifier getModifier() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.modifier
            return r0
    }

    public final void onMeasured(int r34, int r35, int r36, java.util.List<T> r37, androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r38, androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider<T> r39, boolean r40, boolean r41, int r42, boolean r43, int r44, int r45, kotlinx.coroutines.CoroutineScope r46, androidx.compose.ui.graphics.GraphicsContext r47) {
            r33 = this;
            r6 = r33
            r0 = r34
            r7 = r35
            r8 = r36
            r9 = r37
            r10 = r38
            r11 = r42
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r12 = r6.keyIndexMap
            r6.keyIndexMap = r10
            int r1 = r37.size()
            r13 = 0
            r2 = r13
        L18:
            if (r2 >= r1) goto L2a
            java.lang.Object r3 = r9.get(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r3
            boolean r3 = r6.getHasAnimations(r3)
            if (r3 == 0) goto L27
            goto L36
        L27:
            int r2 = r2 + 1
            goto L18
        L2a:
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r1 = r6.keyToItemInfoMap
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L36
            r33.reset()
            return
        L36:
            int r1 = r6.firstVisibleIndex
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r37)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r2
            if (r2 == 0) goto L45
            int r2 = r2.getIndex()
            goto L46
        L45:
            r2 = r13
        L46:
            r6.firstVisibleIndex = r2
            if (r40 == 0) goto L4f
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r13, r0)
            goto L53
        L4f:
            long r2 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r13)
        L53:
            if (r41 != 0) goto L5a
            if (r43 != 0) goto L58
            goto L5a
        L58:
            r15 = r13
            goto L5b
        L5a:
            r15 = 1
        L5b:
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r6.keyToItemInfoMap
            androidx.collection.ScatterMap r0 = (androidx.collection.ScatterMap) r0
            java.lang.Object[] r4 = r0.keys
            long[] r0 = r0.metadata
            int r5 = r0.length
            r14 = 2
            int r5 = r5 - r14
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            r20 = 7
            r21 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r43 = r15
            if (r5 < 0) goto Lcb
        L75:
            r14 = r0[r13]
            long r7 = ~r14
            long r7 = r7 << r20
            long r7 = r7 & r14
            long r7 = r7 & r21
            int r7 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            if (r7 == 0) goto Lba
            int r7 = r13 - r5
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r8 = 0
        L8b:
            if (r8 >= r7) goto Lb1
            long r23 = r14 & r18
            int r23 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
            if (r23 >= 0) goto La3
            int r23 = r13 << 3
            int r23 = r23 + r8
            r24 = r0
            r0 = r4[r23]
            r23 = r4
            androidx.collection.MutableScatterSet<java.lang.Object> r4 = r6.movingAwayKeys
            r4.add(r0)
            goto La7
        La3:
            r24 = r0
            r23 = r4
        La7:
            r0 = 8
            long r14 = r14 >> r0
            int r8 = r8 + 1
            r4 = r23
            r0 = r24
            goto L8b
        Lb1:
            r24 = r0
            r23 = r4
            r0 = 8
            if (r7 != r0) goto Lcb
            goto Lbe
        Lba:
            r24 = r0
            r23 = r4
        Lbe:
            if (r13 == r5) goto Lcb
            int r13 = r13 + 1
            r7 = r35
            r8 = r36
            r4 = r23
            r0 = r24
            goto L75
        Lcb:
            int r0 = r37.size()
            r4 = 0
        Ld0:
            r7 = -1
            if (r4 >= r0) goto L215
            java.lang.Object r5 = r9.get(r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r5 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r5
            androidx.collection.MutableScatterSet<java.lang.Object> r13 = r6.movingAwayKeys
            java.lang.Object r14 = r5.getKey()
            r13.remove(r14)
            boolean r13 = r6.getHasAnimations(r5)
            if (r13 == 0) goto L1fc
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r13 = r6.keyToItemInfoMap
            java.lang.Object r14 = r5.getKey()
            java.lang.Object r13 = r13.get(r14)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r13 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r13
            if (r12 == 0) goto Lff
            java.lang.Object r14 = r5.getKey()
            int r14 = r12.getIndex(r14)
            goto L100
        Lff:
            r14 = r7
        L100:
            if (r14 != r7) goto L106
            if (r12 == 0) goto L106
            r15 = 1
            goto L107
        L106:
            r15 = 0
        L107:
            if (r13 != 0) goto L172
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r8 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo
            r8.<init>(r6)
            r30 = 32
            r31 = 0
            r29 = 0
            r23 = r8
            r24 = r5
            r25 = r46
            r26 = r47
            r27 = r44
            r28 = r45
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo.updateAnimation$default(r23, r24, r25, r26, r27, r28, r29, r30, r31)
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r13 = r6.keyToItemInfoMap
            java.lang.Object r7 = r5.getKey()
            r13.set(r7, r8)
            int r7 = r5.getIndex()
            if (r7 == r14) goto L145
            r7 = -1
            if (r14 == r7) goto L145
            if (r14 >= r1) goto L13e
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r7 = r6.movingInFromStartBound
            r7.add(r5)
            goto L1f7
        L13e:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r7 = r6.movingInFromEndBound
            r7.add(r5)
            goto L1f7
        L145:
            r7 = 0
            long r13 = r5.mo793getOffsetBjo55l4(r7)
            boolean r7 = r5.isVertical()
            if (r7 == 0) goto L155
            int r7 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r13)
            goto L159
        L155:
            int r7 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r13)
        L159:
            r6.initializeAnimation(r5, r7, r8)
            if (r15 == 0) goto L1f7
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r5 = r8.getAnimations()
            int r7 = r5.length
            r8 = 0
        L164:
            if (r8 >= r7) goto L1f7
            r13 = r5[r8]
            if (r13 == 0) goto L16f
            r13.animateAppearance()
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
        L16f:
            int r8 = r8 + 1
            goto L164
        L172:
            if (r43 == 0) goto L1f7
            r30 = 32
            r31 = 0
            r29 = 0
            r23 = r13
            r24 = r5
            r25 = r46
            r26 = r47
            r27 = r44
            r28 = r45
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo.updateAnimation$default(r23, r24, r25, r26, r27, r28, r29, r30, r31)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r7 = r13.getAnimations()
            int r14 = r7.length
            r8 = 0
        L18f:
            if (r8 >= r14) goto L1c4
            r25 = r0
            r0 = r7[r8]
            if (r0 == 0) goto L1b5
            long r9 = r0.m841getRawOffsetnOccac()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$Companion r23 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.Companion
            r26 = r12
            long r11 = r23.m845getNotInitializednOccac()
            boolean r9 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r9, r11)
            if (r9 != 0) goto L1b7
            long r9 = r0.m841getRawOffsetnOccac()
            long r9 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r9, r2)
            r0.m844setRawOffsetgyyYBs(r9)
            goto L1b7
        L1b5:
            r26 = r12
        L1b7:
            int r8 = r8 + 1
            r9 = r37
            r10 = r38
            r11 = r42
            r0 = r25
            r12 = r26
            goto L18f
        L1c4:
            r25 = r0
            r26 = r12
            if (r15 == 0) goto L1f0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r0 = r13.getAnimations()
            int r7 = r0.length
            r8 = 0
        L1d0:
            if (r8 >= r7) goto L1f0
            r9 = r0[r8]
            if (r9 == 0) goto L1ed
            boolean r10 = r9.isDisappearanceAnimationInProgress()
            if (r10 == 0) goto L1ea
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation> r10 = r6.disappearingItems
            r10.remove(r9)
            androidx.compose.ui.node.DrawModifierNode r10 = r6.displayingNode
            if (r10 == 0) goto L1ea
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r10)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
        L1ea:
            r9.animateAppearance()
        L1ed:
            int r8 = r8 + 1
            goto L1d0
        L1f0:
            r0 = 0
            r7 = 2
            r8 = 0
            startPlacementAnimationsIfNeeded$default(r6, r5, r8, r7, r0)
            goto L207
        L1f7:
            r25 = r0
            r26 = r12
            goto L207
        L1fc:
            r25 = r0
            r26 = r12
            java.lang.Object r0 = r5.getKey()
            r6.removeInfoForKey(r0)
        L207:
            int r4 = r4 + 1
            r9 = r37
            r10 = r38
            r11 = r42
            r0 = r25
            r12 = r26
            goto Ld0
        L215:
            r7 = r11
            r26 = r12
            int[] r14 = new int[r7]
            r0 = 0
        L21b:
            if (r0 >= r7) goto L223
            r1 = 0
            r14[r0] = r1
            int r0 = r0 + 1
            goto L21b
        L223:
            if (r43 == 0) goto L2d2
            if (r26 == 0) goto L2d2
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingInFromStartBound
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L27b
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingInFromStartBound
            int r1 = r0.size()
            r2 = 1
            if (r1 <= r2) goto L247
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$1 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$1
            r15 = r26
            r1.<init>(r15)
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.collections.CollectionsKt.sortWith(r0, r1)
            goto L249
        L247:
            r15 = r26
        L249:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r8 = r6.movingInFromStartBound
            int r9 = r8.size()
            r10 = 0
        L250:
            if (r10 >= r9) goto L271
            java.lang.Object r0 = r8.get(r10)
            r11 = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r11 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r11
            int r0 = r6.updateAndReturnOffsetFor(r14, r11)
            int r2 = r44 - r0
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r33
            r1 = r11
            initializeAnimation$default(r0, r1, r2, r3, r4, r5)
            r0 = 0
            r1 = 2
            r2 = 0
            startPlacementAnimationsIfNeeded$default(r6, r11, r2, r1, r0)
            int r10 = r10 + 1
            goto L250
        L271:
            r12 = 6
            r13 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r8 = r14
            kotlin.collections.ArraysKt.fill$default(r8, r9, r10, r11, r12, r13)
            goto L27d
        L27b:
            r15 = r26
        L27d:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingInFromEndBound
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L2d4
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingInFromEndBound
            int r1 = r0.size()
            r2 = 1
            if (r1 <= r2) goto L29a
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1
            r1.<init>(r15)
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.collections.CollectionsKt.sortWith(r0, r1)
        L29a:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r8 = r6.movingInFromEndBound
            int r9 = r8.size()
            r10 = 0
        L2a1:
            if (r10 >= r9) goto L2c8
            java.lang.Object r0 = r8.get(r10)
            r11 = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r11 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r11
            int r0 = r6.updateAndReturnOffsetFor(r14, r11)
            int r0 = r45 + r0
            int r1 = r11.getMainAxisSizeWithSpacings()
            int r2 = r0 - r1
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r33
            r1 = r11
            initializeAnimation$default(r0, r1, r2, r3, r4, r5)
            r0 = 0
            r1 = 2
            r2 = 0
            startPlacementAnimationsIfNeeded$default(r6, r11, r2, r1, r0)
            int r10 = r10 + 1
            goto L2a1
        L2c8:
            r12 = 6
            r13 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r8 = r14
            kotlin.collections.ArraysKt.fill$default(r8, r9, r10, r11, r12, r13)
            goto L2d4
        L2d2:
            r15 = r26
        L2d4:
            androidx.collection.MutableScatterSet<java.lang.Object> r0 = r6.movingAwayKeys
            androidx.collection.ScatterSet r0 = (androidx.collection.ScatterSet) r0
            java.lang.Object[] r1 = r0.elements
            long[] r0 = r0.metadata
            int r2 = r0.length
            r3 = 2
            int r2 = r2 - r3
            if (r2 < 0) goto L466
            r3 = 0
        L2e2:
            r4 = r0[r3]
            long r8 = ~r4
            long r8 = r8 << r20
            long r8 = r8 & r4
            long r8 = r8 & r21
            int r8 = (r8 > r21 ? 1 : (r8 == r21 ? 0 : -1))
            if (r8 == 0) goto L44e
            int r8 = r3 - r2
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r9 = 0
        L2f8:
            if (r9 >= r8) goto L441
            long r10 = r4 & r18
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 >= 0) goto L42a
            int r10 = r3 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r11 = r6.keyToItemInfoMap
            java.lang.Object r11 = r11.get(r10)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r11 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r11
            r13 = r38
            int r12 = r13.getIndex(r10)
            r40 = r0
            int r0 = r11.getSpan()
            int r0 = java.lang.Math.min(r7, r0)
            r11.setSpan(r0)
            int r0 = r11.getSpan()
            int r0 = r7 - r0
            r32 = r1
            int r1 = r11.getLane()
            int r0 = java.lang.Math.min(r0, r1)
            r11.setLane(r0)
            r0 = -1
            if (r12 != r0) goto L3b8
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r1 = r11.getAnimations()
            int r12 = r1.length
            r0 = 0
            r23 = 0
            r25 = 0
        L343:
            if (r0 >= r12) goto L3b0
            r7 = r1[r0]
            int r26 = r25 + 1
            if (r7 == 0) goto L3a4
            boolean r27 = r7.isDisappearanceAnimationInProgress()
            if (r27 == 0) goto L357
            r27 = r1
        L353:
            r7 = 0
            r23 = 1
            goto L3a7
        L357:
            boolean r27 = r7.isDisappearanceAnimationFinished()
            if (r27 == 0) goto L379
            r7.release()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r27 = r11.getAnimations()
            r24 = 0
            r27[r25] = r24
            r27 = r1
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation> r1 = r6.disappearingItems
            r1.remove(r7)
            androidx.compose.ui.node.DrawModifierNode r1 = r6.displayingNode
            if (r1 == 0) goto L3a6
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L3a6
        L379:
            r27 = r1
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r7.getLayer()
            if (r1 == 0) goto L384
            r7.animateDisappearance()
        L384:
            boolean r1 = r7.isDisappearanceAnimationInProgress()
            if (r1 == 0) goto L399
            java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation> r1 = r6.disappearingItems
            r1.add(r7)
            androidx.compose.ui.node.DrawModifierNode r1 = r6.displayingNode
            if (r1 == 0) goto L353
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L353
        L399:
            r7.release()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r1 = r11.getAnimations()
            r7 = 0
            r1[r25] = r7
            goto L3a7
        L3a4:
            r27 = r1
        L3a6:
            r7 = 0
        L3a7:
            int r0 = r0 + 1
            r7 = r42
            r25 = r26
            r1 = r27
            goto L343
        L3b0:
            r7 = 0
            if (r23 != 0) goto L430
            r6.removeInfoForKey(r10)
            goto L430
        L3b8:
            r7 = 0
            androidx.compose.ui.unit.Constraints r0 = r11.m847getConstraintsDWUhwKw()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r29 = r0.m6258unboximpl()
            int r27 = r11.getLane()
            int r28 = r11.getSpan()
            r25 = r39
            r26 = r12
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r0 = r25.mo795getAndMeasurehBUhpc(r26, r27, r28, r29)
            r1 = 1
            r0.setNonScrollableItem(r1)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r7 = r11.getAnimations()
            int r1 = r7.length
            r23 = r14
            r14 = 0
        L3e0:
            if (r14 >= r1) goto L3fb
            r25 = r7[r14]
            r26 = r1
            if (r25 == 0) goto L3f2
            boolean r1 = r25.isPlacementAnimationInProgress()
            r25 = r7
            r7 = 1
            if (r1 != r7) goto L3f4
            goto L407
        L3f2:
            r25 = r7
        L3f4:
            int r14 = r14 + 1
            r7 = r25
            r1 = r26
            goto L3e0
        L3fb:
            if (r15 == 0) goto L407
            int r1 = r15.getIndex(r10)
            if (r12 != r1) goto L407
            r6.removeInfoForKey(r10)
            goto L432
        L407:
            int r31 = r11.getCrossAxisOffset()
            r25 = r11
            r26 = r0
            r27 = r46
            r28 = r47
            r29 = r44
            r30 = r45
            r25.updateAnimation(r26, r27, r28, r29, r30, r31)
            int r1 = r6.firstVisibleIndex
            if (r12 >= r1) goto L424
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r1 = r6.movingAwayToStartBound
            r1.add(r0)
            goto L432
        L424:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r1 = r6.movingAwayToEndBound
            r1.add(r0)
            goto L432
        L42a:
            r13 = r38
            r40 = r0
            r32 = r1
        L430:
            r23 = r14
        L432:
            r0 = 8
            long r4 = r4 >> r0
            int r9 = r9 + 1
            r0 = r40
            r7 = r42
            r14 = r23
            r1 = r32
            goto L2f8
        L441:
            r13 = r38
            r40 = r0
            r32 = r1
            r23 = r14
            r0 = 8
            if (r8 != r0) goto L46a
            goto L458
        L44e:
            r13 = r38
            r40 = r0
            r32 = r1
            r23 = r14
            r0 = 8
        L458:
            if (r3 == r2) goto L46a
            int r3 = r3 + 1
            r0 = r40
            r7 = r42
            r14 = r23
            r1 = r32
            goto L2e2
        L466:
            r13 = r38
            r23 = r14
        L46a:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToStartBound
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L4e3
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToStartBound
            int r1 = r0.size()
            r2 = 1
            if (r1 <= r2) goto L487
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$2 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortByDescending$2
            r1.<init>(r13)
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.collections.CollectionsKt.sortWith(r0, r1)
        L487:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToStartBound
            int r1 = r0.size()
            r7 = 0
        L48e:
            if (r7 >= r1) goto L4d3
            java.lang.Object r2 = r0.get(r7)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r2
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r3 = r6.keyToItemInfoMap
            java.lang.Object r4 = r2.getKey()
            java.lang.Object r3 = r3.get(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r3
            r4 = r23
            int r5 = r6.updateAndReturnOffsetFor(r4, r2)
            if (r41 == 0) goto L4b8
            java.lang.Object r8 = kotlin.collections.CollectionsKt.first(r37)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r8 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r8
            int r8 = r6.getMainAxisOffset(r8)
            goto L4bc
        L4b8:
            int r8 = r3.getLayoutMinOffset()
        L4bc:
            int r8 = r8 - r5
            int r3 = r3.getCrossAxisOffset()
            r5 = r35
            r14 = r36
            r2.position(r8, r3, r5, r14)
            if (r43 == 0) goto L4ce
            r3 = 1
            r6.startPlacementAnimationsIfNeeded(r2, r3)
        L4ce:
            int r7 = r7 + 1
            r23 = r4
            goto L48e
        L4d3:
            r5 = r35
            r14 = r36
            r4 = r23
            r11 = 6
            r12 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r7 = r4
            kotlin.collections.ArraysKt.fill$default(r7, r8, r9, r10, r11, r12)
            goto L4e9
        L4e3:
            r5 = r35
            r14 = r36
            r4 = r23
        L4e9:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToEndBound
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L54f
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToEndBound
            int r1 = r0.size()
            r2 = 1
            if (r1 <= r2) goto L506
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$2 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$2
            r1.<init>(r13)
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.collections.CollectionsKt.sortWith(r0, r1)
        L506:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToEndBound
            int r1 = r0.size()
            r7 = 0
        L50d:
            if (r7 >= r1) goto L54f
            java.lang.Object r2 = r0.get(r7)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r2 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r2
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r3 = r6.keyToItemInfoMap
            java.lang.Object r8 = r2.getKey()
            java.lang.Object r3 = r3.get(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r3
            int r8 = r6.updateAndReturnOffsetFor(r4, r2)
            if (r41 == 0) goto L535
            java.lang.Object r9 = kotlin.collections.CollectionsKt.last(r37)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r9 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r9
            int r9 = r6.getMainAxisOffset(r9)
            goto L53e
        L535:
            int r9 = r3.getLayoutMaxOffset()
            int r10 = r2.getMainAxisSizeWithSpacings()
            int r9 = r9 - r10
        L53e:
            int r9 = r9 + r8
            int r3 = r3.getCrossAxisOffset()
            r2.position(r9, r3, r5, r14)
            r3 = 1
            if (r43 == 0) goto L54c
            r6.startPlacementAnimationsIfNeeded(r2, r3)
        L54c:
            int r7 = r7 + 1
            goto L50d
        L54f:
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToStartBound
            kotlin.collections.CollectionsKt.reverse(r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            java.util.Collection r0 = (java.util.Collection) r0
            r1 = r37
            r2 = 0
            r1.addAll(r2, r0)
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToEndBound
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r0)
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingInFromStartBound
            r0.clear()
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingInFromEndBound
            r0.clear()
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToStartBound
            r0.clear()
            java.util.List<T extends androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem> r0 = r6.movingAwayToEndBound
            r0.clear()
            androidx.collection.MutableScatterSet<java.lang.Object> r0 = r6.movingAwayKeys
            r0.clear()
            return
    }

    public final void reset() {
            r14 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r14.keyToItemInfoMap
            boolean r0 = r0.isNotEmpty()
            if (r0 == 0) goto L65
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r14.keyToItemInfoMap
            androidx.collection.ScatterMap r0 = (androidx.collection.ScatterMap) r0
            java.lang.Object[] r1 = r0.values
            long[] r0 = r0.metadata
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L60
            r3 = 0
            r4 = r3
        L17:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L5b
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L31:
            if (r9 >= r7) goto L59
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L55
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$ItemInfo r10 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator.ItemInfo) r10
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation[] r10 = r10.getAnimations()
            int r11 = r10.length
            r12 = r3
        L49:
            if (r12 >= r11) goto L55
            r13 = r10[r12]
            if (r13 == 0) goto L52
            r13.release()
        L52:
            int r12 = r12 + 1
            goto L49
        L55:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L31
        L59:
            if (r7 != r8) goto L60
        L5b:
            if (r4 == r2) goto L60
            int r4 = r4 + 1
            goto L17
        L60:
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator<T>$ItemInfo> r0 = r14.keyToItemInfoMap
            r0.clear()
        L65:
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap$Empty r0 = androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap.Empty
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap) r0
            r14.keyIndexMap = r0
            r0 = -1
            r14.firstVisibleIndex = r0
            return
    }
}
