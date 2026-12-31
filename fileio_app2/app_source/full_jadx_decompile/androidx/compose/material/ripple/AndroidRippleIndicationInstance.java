package androidx.compose.material.ripple;
/* compiled from: Ripple.android.kt */
@kotlin.Deprecated(message = "Replaced by the new RippleNode implementation")
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B9\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0018\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u001aH\u0002J\b\u00100\u001a\u00020\u001dH\u0002J\b\u00101\u001a\u00020\u001aH\u0016J\b\u00102\u001a\u00020\u001aH\u0016J\b\u00103\u001a\u00020\u001aH\u0016J\b\u00104\u001a\u00020\u001aH\u0016J\u0010\u00105\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020,H\u0016J\f\u00106\u001a\u00020\u001a*\u000207H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u00020\u0007X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001bR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0017\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\u00020(X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010)R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00068"}, d2 = {"Landroidx/compose/material/ripple/AndroidRippleIndicationInstance;", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "Landroidx/compose/runtime/RememberObserver;", "Landroidx/compose/material/ripple/RippleHostKey;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleAlpha;", "view", "Landroid/view/ViewGroup;", "(ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroid/view/ViewGroup;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "invalidateTick", "getInvalidateTick", "()Z", "setInvalidateTick", "(Z)V", "invalidateTick$delegate", "Landroidx/compose/runtime/MutableState;", "onInvalidateRipple", "Lkotlin/Function0;", "", "F", "rippleContainer", "Landroidx/compose/material/ripple/RippleContainer;", "Landroidx/compose/material/ripple/RippleHostView;", "rippleHostView", "getRippleHostView", "()Landroidx/compose/material/ripple/RippleHostView;", "setRippleHostView", "(Landroidx/compose/material/ripple/RippleHostView;)V", "rippleHostView$delegate", "rippleRadius", "", "rippleSize", "Landroidx/compose/ui/geometry/Size;", "J", "addRipple", "interaction", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "dispose", "getOrCreateRippleContainer", "onAbandoned", "onForgotten", "onRemembered", "onResetRippleHostView", "removeRipple", "drawIndication", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidRippleIndicationInstance extends androidx.compose.material.ripple.RippleIndicationInstance implements androidx.compose.runtime.RememberObserver, androidx.compose.material.ripple.RippleHostKey {
    public static final int $stable = 8;
    private final boolean bounded;
    private final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> color;
    private final androidx.compose.runtime.MutableState invalidateTick$delegate;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onInvalidateRipple;
    private final float radius;
    private final androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> rippleAlpha;
    private androidx.compose.material.ripple.RippleContainer rippleContainer;
    private final androidx.compose.runtime.MutableState rippleHostView$delegate;
    private int rippleRadius;
    private long rippleSize;
    private final android.view.ViewGroup view;

    static {
            return
    }

    private AndroidRippleIndicationInstance(boolean r1, float r2, androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r3, androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r4, android.view.ViewGroup r5) {
            r0 = this;
            r0.<init>(r1, r4)
            r0.bounded = r1
            r0.radius = r2
            r0.color = r3
            r0.rippleAlpha = r4
            r0.view = r5
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r1, r2, r1)
            r0.rippleHostView$delegate = r3
            r3 = 1
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r1, r2, r1)
            r0.invalidateTick$delegate = r1
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r1.m3677getZeroNHjbRc()
            r0.rippleSize = r1
            r1 = -1
            r0.rippleRadius = r1
            androidx.compose.material.ripple.AndroidRippleIndicationInstance$onInvalidateRipple$1 r1 = new androidx.compose.material.ripple.AndroidRippleIndicationInstance$onInvalidateRipple$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r0.onInvalidateRipple = r1
            return
    }

    public /* synthetic */ AndroidRippleIndicationInstance(boolean r1, float r2, androidx.compose.runtime.State r3, androidx.compose.runtime.State r4, android.view.ViewGroup r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ boolean access$getInvalidateTick(androidx.compose.material.ripple.AndroidRippleIndicationInstance r0) {
            boolean r0 = r0.getInvalidateTick()
            return r0
    }

    public static final /* synthetic */ void access$setInvalidateTick(androidx.compose.material.ripple.AndroidRippleIndicationInstance r0, boolean r1) {
            r0.setInvalidateTick(r1)
            return
    }

    private final void dispose() {
            r2 = this;
            androidx.compose.material.ripple.RippleContainer r0 = r2.rippleContainer
            if (r0 == 0) goto La
            r1 = r2
            androidx.compose.material.ripple.RippleHostKey r1 = (androidx.compose.material.ripple.RippleHostKey) r1
            r0.disposeRippleIfNeeded(r1)
        La:
            return
    }

    private final boolean getInvalidateTick() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.invalidateTick$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final androidx.compose.material.ripple.RippleContainer getOrCreateRippleContainer() {
            r1 = this;
            androidx.compose.material.ripple.RippleContainer r0 = r1.rippleContainer
            if (r0 == 0) goto L8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L8:
            android.view.ViewGroup r0 = r1.view
            androidx.compose.material.ripple.RippleContainer r0 = androidx.compose.material.ripple.Ripple_androidKt.access$createAndAttachRippleContainerIfNeeded(r0)
            r1.rippleContainer = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    private final androidx.compose.material.ripple.RippleHostView getRippleHostView() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.rippleHostView$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material.ripple.RippleHostView r0 = (androidx.compose.material.ripple.RippleHostView) r0
            return r0
    }

    private final void setInvalidateTick(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.invalidateTick$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setRippleHostView(androidx.compose.material.ripple.RippleHostView r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.rippleHostView$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public void addRipple(androidx.compose.foundation.interaction.PressInteraction.Press r12, kotlinx.coroutines.CoroutineScope r13) {
            r11 = this;
            androidx.compose.material.ripple.RippleContainer r13 = r11.getOrCreateRippleContainer()
            r0 = r11
            androidx.compose.material.ripple.RippleHostKey r0 = (androidx.compose.material.ripple.RippleHostKey) r0
            androidx.compose.material.ripple.RippleHostView r13 = r13.getRippleHostView(r0)
            boolean r3 = r11.bounded
            long r4 = r11.rippleSize
            int r6 = r11.rippleRadius
            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r0 = r11.color
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.graphics.Color r0 = (androidx.compose.ui.graphics.Color) r0
            long r7 = r0.m3850unboximpl()
            androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r0 = r11.rippleAlpha
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material.ripple.RippleAlpha r0 = (androidx.compose.material.ripple.RippleAlpha) r0
            float r9 = r0.getPressedAlpha()
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r11.onInvalidateRipple
            r1 = r13
            r2 = r12
            r1.m1421addRippleKOepWvA(r2, r3, r4, r6, r7, r9, r10)
            r11.setRippleHostView(r13)
            return
    }

    @Override // androidx.compose.foundation.IndicationInstance
    public void drawIndication(androidx.compose.ui.graphics.drawscope.ContentDrawScope r9) {
            r8 = this;
            long r0 = r9.mo4396getSizeNHjbRc()
            r8.rippleSize = r0
            float r0 = r8.radius
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L20
            r0 = r9
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            boolean r1 = r8.bounded
            long r2 = r9.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.material.ripple.RippleAnimationKt.m1418getRippleEndRadiuscSwnlzA(r0, r1, r2)
            int r0 = kotlin.math.MathKt.roundToInt(r0)
            goto L26
        L20:
            float r0 = r8.radius
            int r0 = r9.mo367roundToPx0680j_4(r0)
        L26:
            r8.rippleRadius = r0
            androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r0 = r8.color
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.graphics.Color r0 = (androidx.compose.ui.graphics.Color) r0
            long r4 = r0.m3850unboximpl()
            androidx.compose.runtime.State<androidx.compose.material.ripple.RippleAlpha> r0 = r8.rippleAlpha
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material.ripple.RippleAlpha r0 = (androidx.compose.material.ripple.RippleAlpha) r0
            float r6 = r0.getPressedAlpha()
            r9.drawContent()
            r0 = r9
            androidx.compose.ui.graphics.drawscope.DrawScope r0 = (androidx.compose.ui.graphics.drawscope.DrawScope) r0
            float r1 = r8.radius
            r8.m1423drawStateLayerH2RKhps(r0, r1, r4)
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r0.getDrawContext()
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()
            r8.getInvalidateTick()
            androidx.compose.material.ripple.RippleHostView r7 = r8.getRippleHostView()
            if (r7 == 0) goto L6b
            long r2 = r9.mo4396getSizeNHjbRc()
            r1 = r7
            r1.m1422setRippleProperties07v42R4(r2, r4, r6)
            android.graphics.Canvas r9 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r0)
            r7.draw(r9)
        L6b:
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r0 = this;
            r0.dispose()
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r0 = this;
            r0.dispose()
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r0 = this;
            return
    }

    @Override // androidx.compose.material.ripple.RippleHostKey
    public void onResetRippleHostView() {
            r1 = this;
            r0 = 0
            r1.setRippleHostView(r0)
            return
    }

    @Override // androidx.compose.material.ripple.RippleIndicationInstance
    public void removeRipple(androidx.compose.foundation.interaction.PressInteraction.Press r1) {
            r0 = this;
            androidx.compose.material.ripple.RippleHostView r1 = r0.getRippleHostView()
            if (r1 == 0) goto L9
            r1.removeRipple()
        L9:
            return
    }
}
