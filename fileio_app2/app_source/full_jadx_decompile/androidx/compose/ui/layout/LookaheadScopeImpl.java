package androidx.compose.ui.layout;
/* compiled from: LookaheadScope.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\f\u0010\r\u001a\u00020\u0004*\u00020\u0004H\u0016R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0018\u0010\t\u001a\u00020\u0004*\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/layout/LookaheadScopeImpl;", "Landroidx/compose/ui/layout/LookaheadScope;", "scopeCoordinates", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Lkotlin/jvm/functions/Function0;)V", "getScopeCoordinates", "()Lkotlin/jvm/functions/Function0;", "setScopeCoordinates", "lookaheadScopeCoordinates", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "getLookaheadScopeCoordinates", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;)Landroidx/compose/ui/layout/LayoutCoordinates;", "toLookaheadCoordinates", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LookaheadScopeImpl implements androidx.compose.ui.layout.LookaheadScope {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> scopeCoordinates;

    static {
            return
    }

    public LookaheadScopeImpl() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public LookaheadScopeImpl(kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r1) {
            r0 = this;
            r0.<init>()
            r0.scopeCoordinates = r1
            return
    }

    public /* synthetic */ LookaheadScopeImpl(kotlin.jvm.functions.Function0 r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.ui.layout.LookaheadScope
    public androidx.compose.ui.layout.LayoutCoordinates getLookaheadScopeCoordinates(androidx.compose.ui.layout.Placeable.PlacementScope r1) {
            r0 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r1 = r0.scopeCoordinates
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Object r1 = r1.invoke()
            androidx.compose.ui.layout.LayoutCoordinates r1 = (androidx.compose.ui.layout.LayoutCoordinates) r1
            return r1
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.ui.layout.LayoutCoordinates> getScopeCoordinates() {
            r1 = this;
            kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r0 = r1.scopeCoordinates
            return r0
    }

    public final void setScopeCoordinates(kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r1) {
            r0 = this;
            r0.scopeCoordinates = r1
            return
    }

    @Override // androidx.compose.ui.layout.LookaheadScope
    public androidx.compose.ui.layout.LayoutCoordinates toLookaheadCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.layout.LookaheadLayoutCoordinates
            if (r0 == 0) goto L8
            r0 = r2
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r0 = (androidx.compose.ui.layout.LookaheadLayoutCoordinates) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto Le
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            goto L27
        Le:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.ui.node.NodeCoordinator r2 = (androidx.compose.ui.node.NodeCoordinator) r2
            androidx.compose.ui.node.LookaheadDelegate r0 = r2.getLookaheadDelegate()
            if (r0 == 0) goto L24
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r0 = r0.getLookaheadLayoutCoordinates()
            if (r0 == 0) goto L24
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            goto L27
        L24:
            androidx.compose.ui.layout.LayoutCoordinates r2 = (androidx.compose.ui.layout.LayoutCoordinates) r2
            r0 = r2
        L27:
            return r0
    }
}
