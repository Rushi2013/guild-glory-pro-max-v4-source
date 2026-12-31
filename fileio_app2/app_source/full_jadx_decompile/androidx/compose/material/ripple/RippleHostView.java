package androidx.compose.material.ripple;
/* compiled from: RippleHostView.android.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JN\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0006\u0010 \u001a\u00020\rJ\u0010\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#H\u0016J0\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020\u0018H\u0014J\u0018\u0010*\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0018H\u0014J\b\u0010-\u001a\u00020\rH\u0016J\u0006\u0010.\u001a\u00020\rJ(\u0010/\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\u0006H\u0002R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00065"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "bounded", "", "Ljava/lang/Boolean;", "lastRippleStateChangeTimeMillis", "", "Ljava/lang/Long;", "onInvalidateRipple", "Lkotlin/Function0;", "", "resetRippleRunnable", "Ljava/lang/Runnable;", "ripple", "Landroidx/compose/material/ripple/UnprojectedRipple;", "addRipple", "interaction", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "size", "Landroidx/compose/ui/geometry/Size;", "radius", "", "color", "Landroidx/compose/ui/graphics/Color;", "alpha", "", "addRipple-KOepWvA", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;ZJIJFLkotlin/jvm/functions/Function0;)V", "createRipple", "disposeRipple", "invalidateDrawable", "who", "Landroid/graphics/drawable/Drawable;", "onLayout", "changed", "l", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "refreshDrawableState", "removeRipple", "setRippleProperties", "setRippleProperties-07v42R4", "(JJF)V", "setRippleState", "pressed", "Companion", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleHostView extends android.view.View {
    public static final int $stable = 0;
    public static final androidx.compose.material.ripple.RippleHostView.Companion Companion = null;
    private static final long MinimumRippleStateChangeTime = 5;
    private static final int[] PressedState = null;
    private static final long ResetRippleDelayDuration = 50;
    private static final int[] RestingState = null;
    private java.lang.Boolean bounded;
    private java.lang.Long lastRippleStateChangeTimeMillis;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onInvalidateRipple;
    private java.lang.Runnable resetRippleRunnable;
    private androidx.compose.material.ripple.UnprojectedRipple ripple;

    /* compiled from: RippleHostView.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView$Companion;", "", "()V", "MinimumRippleStateChangeTime", "", "PressedState", "", "ResetRippleDelayDuration", "RestingState", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* renamed from: $r8$lambda$kwnYusj11673lL3l--Z3fgj8B_w  reason: not valid java name */
    public static /* synthetic */ void m1420$r8$lambda$kwnYusj11673lL3lZ3fgj8B_w(androidx.compose.material.ripple.RippleHostView r0) {
            setRippleState$lambda$2(r0)
            return
    }

    static {
            androidx.compose.material.ripple.RippleHostView$Companion r0 = new androidx.compose.material.ripple.RippleHostView$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material.ripple.RippleHostView.Companion = r0
            r0 = 8
            androidx.compose.material.ripple.RippleHostView.$stable = r0
            r0 = 16842919(0x10100a7, float:2.3694026E-38)
            r1 = 16842910(0x101009e, float:2.3694E-38)
            int[] r0 = new int[]{r0, r1}
            androidx.compose.material.ripple.RippleHostView.PressedState = r0
            r0 = 0
            int[] r0 = new int[r0]
            androidx.compose.material.ripple.RippleHostView.RestingState = r0
            return
    }

    public RippleHostView(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private final void createRipple(boolean r2) {
            r1 = this;
            androidx.compose.material.ripple.UnprojectedRipple r0 = new androidx.compose.material.ripple.UnprojectedRipple
            r0.<init>(r2)
            r2 = r0
            android.graphics.drawable.Drawable r2 = (android.graphics.drawable.Drawable) r2
            r1.setBackground(r2)
            r1.ripple = r0
            return
    }

    private final void setRippleState(boolean r7) {
            r6 = this;
            long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
            java.lang.Runnable r2 = r6.resetRippleRunnable
            if (r2 == 0) goto Le
            r6.removeCallbacks(r2)
            r2.run()
        Le:
            java.lang.Long r2 = r6.lastRippleStateChangeTimeMillis
            if (r2 == 0) goto L17
            long r2 = r2.longValue()
            goto L19
        L17:
            r2 = 0
        L19:
            long r2 = r0 - r2
            if (r7 != 0) goto L30
            r4 = 5
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L30
            androidx.compose.material.ripple.RippleHostView$$ExternalSyntheticLambda0 r7 = new androidx.compose.material.ripple.RippleHostView$$ExternalSyntheticLambda0
            r7.<init>(r6)
            r6.resetRippleRunnable = r7
            r2 = 50
            r6.postDelayed(r7, r2)
            goto L3f
        L30:
            if (r7 == 0) goto L35
            int[] r7 = androidx.compose.material.ripple.RippleHostView.PressedState
            goto L37
        L35:
            int[] r7 = androidx.compose.material.ripple.RippleHostView.RestingState
        L37:
            androidx.compose.material.ripple.UnprojectedRipple r2 = r6.ripple
            if (r2 != 0) goto L3c
            goto L3f
        L3c:
            r2.setState(r7)
        L3f:
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            r6.lastRippleStateChangeTimeMillis = r7
            return
    }

    private static final void setRippleState$lambda$2(androidx.compose.material.ripple.RippleHostView r2) {
            androidx.compose.material.ripple.UnprojectedRipple r0 = r2.ripple
            if (r0 != 0) goto L5
            goto La
        L5:
            int[] r1 = androidx.compose.material.ripple.RippleHostView.RestingState
            r0.setState(r1)
        La:
            r0 = 0
            r2.resetRippleRunnable = r0
            return
    }

    /* renamed from: addRipple-KOepWvA  reason: not valid java name */
    public final void m1421addRippleKOepWvA(androidx.compose.foundation.interaction.PressInteraction.Press r10, boolean r11, long r12, int r14, long r15, float r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18) {
            r9 = this;
            r6 = r9
            r7 = r11
            androidx.compose.material.ripple.UnprojectedRipple r0 = r6.ripple
            if (r0 == 0) goto L12
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            java.lang.Boolean r1 = r6.bounded
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L1b
        L12:
            r9.createRipple(r11)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
            r6.bounded = r0
        L1b:
            androidx.compose.material.ripple.UnprojectedRipple r8 = r6.ripple
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            r0 = r18
            r6.onInvalidateRipple = r0
            r0 = r14
            r8.trySetRadius(r14)
            r0 = r9
            r1 = r12
            r3 = r15
            r5 = r17
            r0.m1422setRippleProperties07v42R4(r1, r3, r5)
            if (r7 == 0) goto L46
            long r0 = r10.m528getPressPositionF1C5BW0()
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            long r1 = r10.m528getPressPositionF1C5BW0()
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            r8.setHotspot(r0, r1)
            goto L5b
        L46:
            android.graphics.Rect r0 = r8.getBounds()
            int r0 = r0.centerX()
            float r0 = (float) r0
            android.graphics.Rect r1 = r8.getBounds()
            int r1 = r1.centerY()
            float r1 = (float) r1
            r8.setHotspot(r0, r1)
        L5b:
            r0 = 1
            r9.setRippleState(r0)
            return
    }

    public final void disposeRipple() {
            r2 = this;
            r0 = 0
            r2.onInvalidateRipple = r0
            java.lang.Runnable r0 = r2.resetRippleRunnable
            if (r0 == 0) goto L13
            r2.removeCallbacks(r0)
            java.lang.Runnable r0 = r2.resetRippleRunnable
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.run()
            goto L1d
        L13:
            androidx.compose.material.ripple.UnprojectedRipple r0 = r2.ripple
            if (r0 != 0) goto L18
            goto L1d
        L18:
            int[] r1 = androidx.compose.material.ripple.RippleHostView.RestingState
            r0.setState(r1)
        L1d:
            androidx.compose.material.ripple.UnprojectedRipple r0 = r2.ripple
            if (r0 != 0) goto L22
            return
        L22:
            r1 = 0
            r0.setVisible(r1, r1)
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            r2.unscheduleDrawable(r0)
            return
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(android.graphics.drawable.Drawable r1) {
            r0 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.onInvalidateRipple
            if (r1 == 0) goto L7
            r1.invoke()
        L7:
            return
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    @Override // android.view.View
    public void refreshDrawableState() {
            r0 = this;
            return
    }

    public final void removeRipple() {
            r1 = this;
            r0 = 0
            r1.setRippleState(r0)
            return
    }

    /* renamed from: setRippleProperties-07v42R4  reason: not valid java name */
    public final void m1422setRippleProperties07v42R4(long r2, long r4, float r6) {
            r1 = this;
            androidx.compose.material.ripple.UnprojectedRipple r0 = r1.ripple
            if (r0 != 0) goto L5
            return
        L5:
            r0.m1433setColorDxMtmZc(r4, r6)
            android.graphics.Rect r4 = new android.graphics.Rect
            float r5 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            int r5 = kotlin.math.MathKt.roundToInt(r5)
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            int r2 = kotlin.math.MathKt.roundToInt(r2)
            r3 = 0
            r4.<init>(r3, r3, r5, r2)
            int r2 = r4.left
            r1.setLeft(r2)
            int r2 = r4.top
            r1.setTop(r2)
            int r2 = r4.right
            r1.setRight(r2)
            int r2 = r4.bottom
            r1.setBottom(r2)
            r0.setBounds(r4)
            return
    }
}
