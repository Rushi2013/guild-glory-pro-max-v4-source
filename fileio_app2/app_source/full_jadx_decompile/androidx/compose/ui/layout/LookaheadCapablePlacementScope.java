package androidx.compose.ui.layout;
/* compiled from: Placeable.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0012H\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/layout/LookaheadCapablePlacementScope;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "within", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "(Landroidx/compose/ui/node/LookaheadCapablePlaceable;)V", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "parentLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "parentWidth", "", "getParentWidth", "()I", "current", "", "Landroidx/compose/ui/layout/Ruler;", "defaultValue", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LookaheadCapablePlacementScope extends androidx.compose.ui.layout.Placeable.PlacementScope {
    private final androidx.compose.ui.node.LookaheadCapablePlaceable within;

    public LookaheadCapablePlacementScope(androidx.compose.ui.node.LookaheadCapablePlaceable r1) {
            r0 = this;
            r0.<init>()
            r0.within = r1
            return
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    public float current(androidx.compose.ui.layout.Ruler r2, float r3) {
            r1 = this;
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r1.within
            float r2 = r0.findRulerValue(r2, r3)
            return r2
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    public androidx.compose.ui.layout.LayoutCoordinates getCoordinates() {
            r2 = this;
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r2.within
            boolean r0 = r0.isPlacingForAlignment$ui_release()
            if (r0 == 0) goto La
            r0 = 0
            goto L10
        La:
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r2.within
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getCoordinates()
        L10:
            if (r0 != 0) goto L1f
            androidx.compose.ui.node.LookaheadCapablePlaceable r1 = r2.within
            androidx.compose.ui.node.LayoutNode r1 = r1.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r1.getLayoutDelegate$ui_release()
            r1.onCoordinatesUsed()
        L1f:
            return r0
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    protected androidx.compose.ui.unit.LayoutDirection getParentLayoutDirection() {
            r1 = this;
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r1.within
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    protected int getParentWidth() {
            r1 = this;
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r1.within
            int r0 = r0.getMeasuredWidth()
            return r0
    }
}
