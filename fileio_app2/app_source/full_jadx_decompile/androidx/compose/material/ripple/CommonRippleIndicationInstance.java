package androidx.compose.material.ripple;
/* compiled from: CommonRipple.kt */
@kotlin.Deprecated(message = "Replaced by the new RippleNode implementation")
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\u0010\fJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u0015H\u0016J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0016J\f\u0010\u001d\u001a\u00020\u0015*\u00020\u001eH\u0016J\u001e\u0010\u001f\u001a\u00020\u0015*\u00020 2\u0006\u0010\u0007\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u00020\u0006X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/material/ripple/CommonRippleIndicationInstance;", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/runtime/RememberObserver;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "(ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "ripples", "Landroidx/compose/runtime/snapshots/SnapshotStateMap;", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "Landroidx/compose/material/ripple/RippleAnimation;", "targetRadius", "", "addRipple", "", "interaction", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onAbandoned", "onForgotten", "onRemembered", "removeRipple", "drawIndication", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "drawRipples", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawRipples-4WTKRHQ", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;J)V", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CommonRippleIndicationInstance extends androidx.compose.material.ripple.RippleIndicationInstance implements androidx.compose.runtime.RememberObserver {
    private final boolean bounded;
    private final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> color;
    private final float radius;
    private final androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> rippleAlpha;
    private final androidx.compose.runtime.snapshots.SnapshotStateMap<androidx.compose.foundation.interaction.PressInteraction.Press, androidx.compose.material.ripple.RippleAnimation> ripples;
    private float targetRadius;

    private CommonRippleIndicationInstance(boolean r1, float r2, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r3, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r4) {
            r0 = this;
            r0.<init>(r1, r4)
            r0.bounded = r1
            r0.radius = r2
            r0.color = r3
            r0.rippleAlpha = r4
            androidx.compose.runtime.snapshots.SnapshotStateMap r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateMapOf()
            r0.ripples = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.targetRadius = r1
            return
    }

    public /* synthetic */ CommonRippleIndicationInstance(boolean r1, float r2, androidx.compose.runtime.State r3, androidx.compose.runtime.State r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotStateMap access$getRipples$p(androidx.compose.material.ripple.CommonRippleIndicationInstance r0) {
            androidx.compose.runtime.snapshots.SnapshotStateMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r0.ripples
            return r0
    }

    /* renamed from: drawRipples-4WTKRHQ  reason: not valid java name */
    private final void m1415drawRipples4WTKRHQ(androidx.compose.ui.graphics.drawscope.DrawScope r12, long r13) {
            r11 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r11.ripples
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            androidx.compose.material.ripple.RippleAnimation r1 = (androidx.compose.material.ripple.RippleAnimation) r1
            androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r2 = r11.rippleAlpha
            java.lang.Object r2 = r2.getValue()
            androidx.compose.material.ripple.RippleAlpha r2 = (androidx.compose.material.ripple.RippleAlpha) r2
            float r5 = r2.getPressedAlpha()
            r2 = 0
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 != 0) goto L30
            goto Lc
        L30:
            r9 = 14
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r3 = r13
            long r2 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r3, r5, r6, r7, r8, r9, r10)
            r1.m1417draw4WTKRHQ(r12, r2)
            goto Lc
        L3f:
            return
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public void addRipple(androidx.compose.foundation.interaction.PressInteraction.Press r10, kotlinx.coroutines.CoroutineScope r11) {
            r9 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r9.ripples
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            androidx.compose.material.ripple.RippleAnimation r1 = (androidx.compose.material.ripple.RippleAnimation) r1
            r1.finish()
            goto Lc
        L22:
            boolean r0 = r9.bounded
            r1 = 0
            if (r0 == 0) goto L30
            long r2 = r10.m528getPressPositionF1C5BW0()
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            goto L31
        L30:
            r0 = r1
        L31:
            androidx.compose.material.ripple.RippleAnimation r2 = new androidx.compose.material.ripple.RippleAnimation
            float r3 = r9.targetRadius
            boolean r4 = r9.bounded
            r2.<init>(r0, r3, r4, r1)
            androidx.compose.runtime.snapshots.SnapshotStateMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r9.ripples
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r10, r2)
            androidx.compose.material.ripple.CommonRippleIndicationInstance$addRipple$2 r0 = new androidx.compose.material.ripple.CommonRippleIndicationInstance$addRipple$2
            r0.<init>(r2, r9, r10, r1)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            r3 = r11
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // androidx.compose.foundation.IndicationInstance
    public void drawIndication(androidx.compose.ui.graphics.drawscope.ContentDrawScope r5) {
            r4 = this;
            float r0 = r4.radius
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L16
            r0 = r5
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            boolean r1 = r4.bounded
            long r2 = r5.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.material.ripple.RippleAnimationKt.m1418getRippleEndRadiuscSwnlzA(r0, r1, r2)
            goto L1c
        L16:
            float r0 = r4.radius
            float r0 = r5.mo373toPx0680j_4(r0)
        L1c:
            r4.targetRadius = r0
            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r0 = r4.color
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.graphics.Color r0 = (androidx.compose.ui.graphics.Color) r0
            long r0 = r0.m3850unboximpl()
            r5.drawContent()
            androidx.compose.ui.graphics.drawscope.DrawScope r5 = (androidx.compose.ui.graphics.drawscope.DrawScope) r5
            float r2 = r4.radius
            r4.m1423drawStateLayerH2RKhps(r5, r2, r0)
            r4.m1415drawRipples4WTKRHQ(r5, r0)
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r1.ripples
            r0.clear()
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r1.ripples
            r0.clear()
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r0 = this;
            return
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public void removeRipple(androidx.compose.foundation.interaction.PressInteraction.Press r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r1.ripples
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.material.ripple.RippleAnimation r2 = (androidx.compose.material.ripple.RippleAnimation) r2
            if (r2 == 0) goto Ld
            r2.finish()
        Ld:
            return
    }
}
