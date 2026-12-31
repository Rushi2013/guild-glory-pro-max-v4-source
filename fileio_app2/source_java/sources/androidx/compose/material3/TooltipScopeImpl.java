package androidx.compose.material3;
/* compiled from: Tooltip.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0002\u0010\u0005J-\u0010\b\u001a\u00020\t*\u00020\t2\u001f\u0010\n\u001a\u001b\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0016R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Landroidx/compose/material3/TooltipScopeImpl;", "Landroidx/compose/material3/TooltipScope;", "getAnchorBounds", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Lkotlin/jvm/functions/Function0;)V", "getGetAnchorBounds", "()Lkotlin/jvm/functions/Function0;", "drawCaret", "Landroidx/compose/ui/Modifier;", "draw", "Lkotlin/Function2;", "Landroidx/compose/ui/draw/CacheDrawScope;", "Landroidx/compose/ui/draw/DrawResult;", "Lkotlin/ExtensionFunctionType;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TooltipScopeImpl implements androidx.compose.material3.TooltipScope {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function0<androidx.compose.ui.layout.LayoutCoordinates> getAnchorBounds;

    static {
            return
    }

    public TooltipScopeImpl(kotlin.jvm.functions.Function0<? extends androidx.compose.ui.layout.LayoutCoordinates> r1) {
            r0 = this;
            r0.<init>()
            r0.getAnchorBounds = r1
            return
    }

    @Override // androidx.compose.material3.TooltipScope
    public androidx.compose.ui.Modifier drawCaret(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function2<? super androidx.compose.ui.draw.CacheDrawScope, ? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.draw.DrawResult> r3) {
            r1 = this;
            androidx.compose.material3.TooltipScopeImpl$drawCaret$1 r0 = new androidx.compose.material3.TooltipScopeImpl$drawCaret$1
            r0.<init>(r3, r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.draw.DrawModifierKt.drawWithCache(r2, r0)
            return r2
    }

    public final kotlin.jvm.functions.Function0<androidx.compose.ui.layout.LayoutCoordinates> getGetAnchorBounds() {
            r1 = this;
            kotlin.jvm.functions.Function0<androidx.compose.ui.layout.LayoutCoordinates> r0 = r1.getAnchorBounds
            return r0
    }
}
