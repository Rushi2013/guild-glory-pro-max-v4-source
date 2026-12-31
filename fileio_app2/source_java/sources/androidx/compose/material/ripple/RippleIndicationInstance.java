package androidx.compose.material.ripple;
/* compiled from: Ripple.kt */
@kotlin.Deprecated(message = "Replaced by the new RippleNode implementation")
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&J\u001d\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0013J$\u0010\u0014\u001a\u00020\u000b*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/foundation/IndicationInstance;", "bounded", "", "rippleAlpha", "Landroidx/compose/runtime/State;", "Landroidx/compose/material/ripple/RippleAlpha;", "(ZLandroidx/compose/runtime/State;)V", "stateLayer", "Landroidx/compose/material/ripple/StateLayer;", "addRipple", "", "interaction", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "removeRipple", "updateStateLayer", "Landroidx/compose/foundation/interaction/Interaction;", "updateStateLayer$material_ripple_release", "drawStateLayer", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/Color;", "drawStateLayer-H2RKhps", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJ)V", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class RippleIndicationInstance implements androidx.compose.foundation.IndicationInstance {
    public static final int $stable = 8;
    private final boolean bounded;
    private final androidx.compose.material.ripple.StateLayer stateLayer;

    static {
            return
    }

    public RippleIndicationInstance(boolean r3, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r4) {
            r2 = this;
            r2.<init>()
            r2.bounded = r3
            androidx.compose.material.ripple.StateLayer r0 = new androidx.compose.material.ripple.StateLayer
            androidx.compose.material.ripple.RippleIndicationInstance$stateLayer$1 r1 = new androidx.compose.material.ripple.RippleIndicationInstance$stateLayer$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.<init>(r3, r1)
            r2.stateLayer = r0
            return
    }

    public abstract void addRipple(androidx.compose.foundation.interaction.PressInteraction.Press r1, kotlinx.coroutines.CoroutineScope r2);

    /* renamed from: drawStateLayer-H2RKhps  reason: not valid java name */
    public final void m1423drawStateLayerH2RKhps(androidx.compose.ui.graphics.drawscope.DrawScope r5, float r6, long r7) {
            r4 = this;
            androidx.compose.material.ripple.StateLayer r0 = r4.stateLayer
            boolean r1 = java.lang.Float.isNaN(r6)
            if (r1 == 0) goto L16
            r6 = r5
            androidx.compose.ui.unit.Density r6 = (androidx.compose.ui.unit.Density) r6
            boolean r1 = r4.bounded
            long r2 = r5.mo4396getSizeNHjbRc()
            float r6 = androidx.compose.material.ripple.RippleAnimationKt.m1418getRippleEndRadiuscSwnlzA(r6, r1, r2)
            goto L1a
        L16:
            float r6 = r5.mo373toPx0680j_4(r6)
        L1a:
            r0.m1431drawStateLayermxwnekA(r5, r6, r7)
            return
    }

    public abstract void removeRipple(androidx.compose.foundation.interaction.PressInteraction.Press r1);

    public final void updateStateLayer$material_ripple_release(androidx.compose.foundation.interaction.Interaction r2, kotlinx.coroutines.CoroutineScope r3) {
            r1 = this;
            androidx.compose.material.ripple.StateLayer r0 = r1.stateLayer
            r0.handleInteraction$material_ripple_release(r2, r3)
            return
    }
}
