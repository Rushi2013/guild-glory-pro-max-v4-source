package androidx.compose.foundation;
/* compiled from: BasicMarquee.kt */
@kotlin.Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B5\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\b\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020;H\u0016J\u0010\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020?H\u0016J\b\u0010@\u001a\u00020;H\u0002J\u000e\u0010A\u001a\u00020;H\u0082@¢\u0006\u0002\u0010BJ@\u0010C\u001a\u00020;2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\f\u0010F\u001a\u00020;*\u00020GH\u0016J\u001c\u0010H\u001a\u00020\u0006*\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u0006H\u0016J\u001c\u0010M\u001a\u00020\u0006*\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010N\u001a\u00020\u0006H\u0016J&\u0010O\u001a\u00020P*\u00020Q2\u0006\u0010J\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0016ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ\u001c\u0010W\u001a\u00020\u0006*\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u0006H\u0016J\u001c\u0010X\u001a\u00020\u0006*\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010N\u001a\u00020\u0006H\u0016R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R1\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016R+\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00068B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R+\u0010'\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020&8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0018\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u000e\u0010\n\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010-\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020/0.X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010\u0018\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001b\u00105\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b6\u0010\u0014R\u0016\u0010\r\u001a\u00020\u000eX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00109\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Y"}, d2 = {"Landroidx/compose/foundation/MarqueeModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "iterations", "", "animationMode", "Landroidx/compose/foundation/MarqueeAnimationMode;", "delayMillis", "initialDelayMillis", "spacing", "Landroidx/compose/foundation/MarqueeSpacing;", "velocity", "Landroidx/compose/ui/unit/Dp;", "(IIIILandroidx/compose/foundation/MarqueeSpacing;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "animationJob", "Lkotlinx/coroutines/Job;", "<set-?>", "getAnimationMode-ZbEOnfQ", "()I", "setAnimationMode-97h66l8", "(I)V", "animationMode$delegate", "Landroidx/compose/runtime/MutableState;", "containerWidth", "getContainerWidth", "setContainerWidth", "containerWidth$delegate", "Landroidx/compose/runtime/MutableIntState;", "contentWidth", "getContentWidth", "setContentWidth", "contentWidth$delegate", "direction", "", "getDirection", "()F", "", "hasFocus", "getHasFocus", "()Z", "setHasFocus", "(Z)V", "hasFocus$delegate", "offset", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "getSpacing", "()Landroidx/compose/foundation/MarqueeSpacing;", "setSpacing", "(Landroidx/compose/foundation/MarqueeSpacing;)V", "spacing$delegate", "spacingPx", "getSpacingPx", "spacingPx$delegate", "Landroidx/compose/runtime/State;", "F", "onAttach", "", "onDetach", "onFocusEvent", "focusState", "Landroidx/compose/ui/focus/FocusState;", "restartAnimation", "runAnimation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "update-lWfNwf4", "(IIIILandroidx/compose/foundation/MarqueeSpacing;F)V", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MarqueeModifierNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.focus.FocusEventModifierNode {
    private kotlinx.coroutines.Job animationJob;
    private final androidx.compose.runtime.MutableState animationMode$delegate;
    private final androidx.compose.runtime.MutableIntState containerWidth$delegate;
    private final androidx.compose.runtime.MutableIntState contentWidth$delegate;
    private int delayMillis;
    private final androidx.compose.runtime.MutableState hasFocus$delegate;
    private int initialDelayMillis;
    private int iterations;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> offset;
    private final androidx.compose.runtime.MutableState spacing$delegate;
    private final androidx.compose.runtime.State spacingPx$delegate;
    private float velocity;

    /* compiled from: BasicMarquee.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.unit.LayoutDirection[] r0 = androidx.compose.ui.unit.LayoutDirection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.MarqueeModifierNode.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    private MarqueeModifierNode(int r1, int r2, int r3, int r4, androidx.compose.foundation.MarqueeSpacing r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.iterations = r1
            r0.delayMillis = r3
            r0.initialDelayMillis = r4
            r0.velocity = r6
            r1 = 0
            androidx.compose.runtime.MutableIntState r3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r1)
            r0.contentWidth$delegate = r3
            androidx.compose.runtime.MutableIntState r3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r1)
            r0.containerWidth$delegate = r3
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3 = 0
            r4 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r3, r4, r3)
            r0.hasFocus$delegate = r1
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r3, r4, r3)
            r0.spacing$delegate = r1
            androidx.compose.foundation.MarqueeAnimationMode r1 = androidx.compose.foundation.MarqueeAnimationMode.m307boximpl(r2)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r3, r4, r3)
            r0.animationMode$delegate = r1
            r1 = 0
            androidx.compose.animation.core.Animatable r1 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r1, r1, r4, r3)
            r0.offset = r1
            androidx.compose.foundation.MarqueeModifierNode$spacingPx$2 r1 = new androidx.compose.foundation.MarqueeModifierNode$spacingPx$2
            r1.<init>(r5, r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r0.spacingPx$delegate = r1
            return
    }

    public /* synthetic */ MarqueeModifierNode(int r1, int r2, int r3, int r4, androidx.compose.foundation.MarqueeSpacing r5, float r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ int access$getContainerWidth(androidx.compose.foundation.MarqueeModifierNode r0) {
            int r0 = r0.getContainerWidth()
            return r0
    }

    public static final /* synthetic */ int access$getContentWidth(androidx.compose.foundation.MarqueeModifierNode r0) {
            int r0 = r0.getContentWidth()
            return r0
    }

    public static final /* synthetic */ int access$getDelayMillis$p(androidx.compose.foundation.MarqueeModifierNode r0) {
            int r0 = r0.delayMillis
            return r0
    }

    public static final /* synthetic */ float access$getDirection(androidx.compose.foundation.MarqueeModifierNode r0) {
            float r0 = r0.getDirection()
            return r0
    }

    public static final /* synthetic */ boolean access$getHasFocus(androidx.compose.foundation.MarqueeModifierNode r0) {
            boolean r0 = r0.getHasFocus()
            return r0
    }

    public static final /* synthetic */ int access$getInitialDelayMillis$p(androidx.compose.foundation.MarqueeModifierNode r0) {
            int r0 = r0.initialDelayMillis
            return r0
    }

    public static final /* synthetic */ int access$getIterations$p(androidx.compose.foundation.MarqueeModifierNode r0) {
            int r0 = r0.iterations
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getOffset$p(androidx.compose.foundation.MarqueeModifierNode r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.offset
            return r0
    }

    public static final /* synthetic */ int access$getSpacingPx(androidx.compose.foundation.MarqueeModifierNode r0) {
            int r0 = r0.getSpacingPx()
            return r0
    }

    public static final /* synthetic */ float access$getVelocity$p(androidx.compose.foundation.MarqueeModifierNode r0) {
            float r0 = r0.velocity
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$runAnimation(androidx.compose.foundation.MarqueeModifierNode r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.runAnimation(r1)
            return r0
    }

    private final int getContainerWidth() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.containerWidth$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private final int getContentWidth() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.contentWidth$delegate
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private final float getDirection() {
            r3 = this;
            float r0 = r3.velocity
            float r0 = java.lang.Math.signum(r0)
            r1 = r3
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutDirection(r1)
            int[] r2 = androidx.compose.foundation.MarqueeModifierNode.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r2[r1]
            r2 = 1
            if (r1 == r2) goto L23
            r2 = 2
            if (r1 != r2) goto L1d
            r2 = -1
            goto L23
        L1d:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L23:
            float r1 = (float) r2
            float r0 = r0 * r1
            return r0
    }

    private final boolean getHasFocus() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.hasFocus$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final int getSpacingPx() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.spacingPx$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    private final void restartAnimation() {
            r9 = this;
            kotlinx.coroutines.Job r0 = r9.animationJob
            r1 = 0
            if (r0 == 0) goto L9
            r2 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
        L9:
            boolean r2 = r9.isAttached()
            if (r2 == 0) goto L25
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            androidx.compose.foundation.MarqueeModifierNode$restartAnimation$1 r2 = new androidx.compose.foundation.MarqueeModifierNode$restartAnimation$1
            r2.<init>(r0, r9, r1)
            r6 = r2
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            r9.animationJob = r0
        L25:
            return
    }

    private final java.lang.Object runAnimation(kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r3 = this;
            int r0 = r3.iterations
            if (r0 > 0) goto L7
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L7:
            androidx.compose.foundation.FixedMotionDurationScale r0 = androidx.compose.foundation.FixedMotionDurationScale.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            androidx.compose.foundation.MarqueeModifierNode$runAnimation$2 r1 = new androidx.compose.foundation.MarqueeModifierNode$runAnimation$2
            r2 = 0
            r1.<init>(r3, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r4 = kotlinx.coroutines.BuildersKt.withContext(r0, r1, r4)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r0) goto L1e
            return r4
        L1e:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    private final void setContainerWidth(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.containerWidth$delegate
            r0.setIntValue(r2)
            return
    }

    private final void setContentWidth(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.contentWidth$delegate
            r0.setIntValue(r2)
            return
    }

    private final void setHasFocus(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.hasFocus$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r14) {
            r13 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r13.offset
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r1 = r13.getDirection()
            float r3 = r0 * r1
            float r0 = r13.getDirection()
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 1
            r4 = 0
            if (r0 != 0) goto L34
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r13.offset
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r5 = r13.getContentWidth()
            float r5 = (float) r5
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L4b
            goto L49
        L34:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r13.offset
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r5 = r13.getContainerWidth()
            float r5 = (float) r5
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L4b
        L49:
            r0 = r2
            goto L4c
        L4b:
            r0 = r4
        L4c:
            float r5 = r13.getDirection()
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L74
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r5 = r13.offset
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            int r6 = r13.getContentWidth()
            int r7 = r13.getSpacingPx()
            int r6 = r6 + r7
            int r7 = r13.getContainerWidth()
            int r6 = r6 - r7
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L8b
            goto L89
        L74:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r5 = r13.offset
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            int r6 = r13.getSpacingPx()
            float r6 = (float) r6
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L8b
        L89:
            r8 = r2
            goto L8c
        L8b:
            r8 = r4
        L8c:
            float r2 = r13.getDirection()
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 != 0) goto L9e
            int r1 = r13.getContentWidth()
            int r2 = r13.getSpacingPx()
            int r1 = r1 + r2
            goto La8
        L9e:
            int r1 = r13.getContentWidth()
            int r1 = -r1
            int r2 = r13.getSpacingPx()
            int r1 = r1 - r2
        La8:
            float r1 = (float) r1
            r9 = r14
            androidx.compose.ui.graphics.drawscope.DrawScope r9 = (androidx.compose.ui.graphics.drawscope.DrawScope) r9
            int r2 = r13.getContainerWidth()
            float r2 = (float) r2
            float r5 = r3 + r2
            long r6 = r9.mo4396getSizeNHjbRc()
            float r6 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r6)
            androidx.compose.ui.graphics.ClipOp$Companion r2 = androidx.compose.ui.graphics.ClipOp.Companion
            int r7 = r2.m3829getIntersectrtfAjoo()
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r9.getDrawContext()
            long r11 = r10.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r2 = r10.getCanvas()
            r2.save()
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r10.getTransform()     // Catch: java.lang.Throwable -> L116
            r4 = 0
            r2.mo4320clipRectN_I0leg(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L116
            if (r0 == 0) goto Ldd
            r14.drawContent()     // Catch: java.lang.Throwable -> L116
        Ldd:
            if (r8 == 0) goto L10b
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r9.getDrawContext()     // Catch: java.lang.Throwable -> L116
            androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()     // Catch: java.lang.Throwable -> L116
            r2 = 0
            r0.translate(r1, r2)     // Catch: java.lang.Throwable -> L116
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r14.drawContent()     // Catch: java.lang.Throwable -> Lfd
            androidx.compose.ui.graphics.drawscope.DrawContext r14 = r9.getDrawContext()     // Catch: java.lang.Throwable -> L116
            androidx.compose.ui.graphics.drawscope.DrawTransform r14 = r14.getTransform()     // Catch: java.lang.Throwable -> L116
            float r1 = -r1
            r14.translate(r1, r0)     // Catch: java.lang.Throwable -> L116
            goto L10b
        Lfd:
            r14 = move-exception
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r9.getDrawContext()     // Catch: java.lang.Throwable -> L116
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r2.getTransform()     // Catch: java.lang.Throwable -> L116
            float r1 = -r1
            r2.translate(r1, r0)     // Catch: java.lang.Throwable -> L116
            throw r14     // Catch: java.lang.Throwable -> L116
        L10b:
            androidx.compose.ui.graphics.Canvas r14 = r10.getCanvas()
            r14.restore()
            r10.mo4318setSizeuvyYCjk(r11)
            return
        L116:
            r14 = move-exception
            androidx.compose.ui.graphics.Canvas r0 = r10.getCanvas()
            r0.restore()
            r10.mo4318setSizeuvyYCjk(r11)
            throw r14
    }

    /* renamed from: getAnimationMode-ZbEOnfQ  reason: not valid java name */
    public final int m321getAnimationModeZbEOnfQ() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.animationMode$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.MarqueeAnimationMode r0 = (androidx.compose.foundation.MarqueeAnimationMode) r0
            int r0 = r0.m313unboximpl()
            return r0
    }

    public final androidx.compose.foundation.MarqueeSpacing getSpacing() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.spacing$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.MarqueeSpacing r0 = (androidx.compose.foundation.MarqueeSpacing) r0
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.maxIntrinsicHeight(r1)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            int r1 = r2.maxIntrinsicWidth(r3)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r9, androidx.compose.ui.layout.Measurable r10, long r11) {
            r8 = this;
            r6 = 13
            r7 = 0
            r2 = 0
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
            r5 = 0
            r0 = r11
            long r0 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r0, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.layout.Placeable r10 = r10.mo5175measureBRTryo0(r0)
            int r0 = r10.getWidth()
            int r11 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r11, r0)
            r8.setContainerWidth(r11)
            int r11 = r10.getWidth()
            r8.setContentWidth(r11)
            int r1 = r8.getContainerWidth()
            int r2 = r10.getHeight()
            androidx.compose.foundation.MarqueeModifierNode$measure$1 r11 = new androidx.compose.foundation.MarqueeModifierNode$measure$1
            r11.<init>(r10, r8)
            r4 = r11
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r9
            androidx.compose.ui.layout.MeasureResult r9 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r9
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            int r1 = r2.minIntrinsicHeight(r1)
            return r1
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r0 = this;
            r0.restartAnimation()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r3 = this;
            kotlinx.coroutines.Job r0 = r3.animationJob
            r1 = 0
            if (r0 == 0) goto L9
            r2 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
        L9:
            r3.animationJob = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(androidx.compose.ui.focus.FocusState r1) {
            r0 = this;
            boolean r1 = r1.getHasFocus()
            r0.setHasFocus(r1)
            return
    }

    /* renamed from: setAnimationMode-97h66l8  reason: not valid java name */
    public final void m322setAnimationMode97h66l8(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.animationMode$delegate
            androidx.compose.foundation.MarqueeAnimationMode r2 = androidx.compose.foundation.MarqueeAnimationMode.m307boximpl(r2)
            r0.setValue(r2)
            return
    }

    public final void setSpacing(androidx.compose.foundation.MarqueeSpacing r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.spacing$delegate
            r0.setValue(r2)
            return
    }

    /* renamed from: update-lWfNwf4  reason: not valid java name */
    public final void m323updatelWfNwf4(int r1, int r2, int r3, int r4, androidx.compose.foundation.MarqueeSpacing r5, float r6) {
            r0 = this;
            r0.setSpacing(r5)
            r0.m322setAnimationMode97h66l8(r2)
            int r2 = r0.iterations
            if (r2 != r1) goto L1a
            int r2 = r0.delayMillis
            if (r2 != r3) goto L1a
            int r2 = r0.initialDelayMillis
            if (r2 != r4) goto L1a
            float r2 = r0.velocity
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r6)
            if (r2 != 0) goto L25
        L1a:
            r0.iterations = r1
            r0.delayMillis = r3
            r0.initialDelayMillis = r4
            r0.velocity = r6
            r0.restartAnimation()
        L25:
            return
    }
}
