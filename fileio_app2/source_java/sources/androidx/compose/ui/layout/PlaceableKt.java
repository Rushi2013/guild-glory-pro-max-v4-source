package androidx.compose.ui.layout;
/* compiled from: Placeable.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u001f\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"DefaultConstraints", "Landroidx/compose/ui/unit/Constraints;", "J", "DefaultLayerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "PlacementScope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "lookaheadCapablePlaceable", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "owner", "Landroidx/compose/ui/node/Owner;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PlaceableKt {
    private static final long DefaultConstraints = 0;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> DefaultLayerBlock = null;

    static {
            androidx.compose.ui.layout.PlaceableKt$DefaultLayerBlock$1 r0 = androidx.compose.ui.layout.PlaceableKt$DefaultLayerBlock$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.layout.PlaceableKt.DefaultLayerBlock = r0
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.PlaceableKt.DefaultConstraints = r0
            return
    }

    public static final androidx.compose.ui.layout.Placeable.PlacementScope PlacementScope(androidx.compose.ui.node.LookaheadCapablePlaceable r1) {
            androidx.compose.ui.layout.LookaheadCapablePlacementScope r0 = new androidx.compose.ui.layout.LookaheadCapablePlacementScope
            r0.<init>(r1)
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = (androidx.compose.ui.layout.Placeable.PlacementScope) r0
            return r0
    }

    public static final androidx.compose.ui.layout.Placeable.PlacementScope PlacementScope(androidx.compose.ui.node.Owner r1) {
            androidx.compose.ui.layout.OuterPlacementScope r0 = new androidx.compose.ui.layout.OuterPlacementScope
            r0.<init>(r1)
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = (androidx.compose.ui.layout.Placeable.PlacementScope) r0
            return r0
    }

    public static final /* synthetic */ long access$getDefaultConstraints$p() {
            long r0 = androidx.compose.ui.layout.PlaceableKt.DefaultConstraints
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getDefaultLayerBlock$p() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r0 = androidx.compose.ui.layout.PlaceableKt.DefaultLayerBlock
            return r0
    }
}
