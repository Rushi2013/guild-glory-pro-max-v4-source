package androidx.compose.ui.layout;
/* compiled from: Placeable.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/layout/OuterPlacementScope;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "owner", "Landroidx/compose/ui/node/Owner;", "(Landroidx/compose/ui/node/Owner;)V", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "getOwner", "()Landroidx/compose/ui/node/Owner;", "parentLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "parentWidth", "", "getParentWidth", "()I", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class OuterPlacementScope extends androidx.compose.ui.layout.Placeable.PlacementScope {
    private final androidx.compose.ui.node.Owner owner;

    public OuterPlacementScope(androidx.compose.ui.node.Owner r1) {
            r0 = this;
            r0.<init>()
            r0.owner = r1
            return
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    public androidx.compose.ui.layout.LayoutCoordinates getCoordinates() {
            r1 = this;
            androidx.compose.ui.node.Owner r0 = r1.owner
            androidx.compose.ui.node.LayoutNode r0 = r0.getRoot()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator$ui_release()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    public final androidx.compose.ui.node.Owner getOwner() {
            r1 = this;
            androidx.compose.ui.node.Owner r0 = r1.owner
            return r0
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    protected androidx.compose.ui.unit.LayoutDirection getParentLayoutDirection() {
            r1 = this;
            androidx.compose.ui.node.Owner r0 = r1.owner
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // androidx.compose.ui.layout.Placeable.PlacementScope
    protected int getParentWidth() {
            r1 = this;
            androidx.compose.ui.node.Owner r0 = r1.owner
            androidx.compose.ui.node.LayoutNode r0 = r0.getRoot()
            int r0 = r0.getWidth()
            return r0
    }
}
