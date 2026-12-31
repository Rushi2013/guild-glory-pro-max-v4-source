package androidx.compose.material3.internal;
/* compiled from: TextFieldImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/material3/internal/InputPhase;", "invoke", "(Landroidx/compose/animation/core/Transition$Segment;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/FiniteAnimationSpec;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.internal.InputPhase>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float>> {
    public static final androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 INSTANCE = null;

    static {
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1 r0 = new androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1
            r0.<init>()
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1.INSTANCE = r0
            return
    }

    public TextFieldImplKt$TextFieldTransitionScope$placeholderOpacity$1() {
            r1 = this;
            r0 = 3
            r1.<init>(r0)
            return
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.internal.InputPhase> r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            r0 = -1154662212(0xffffffffbb2d40bc, float:-0.002643629)
            r5.startReplaceGroup(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L12
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:367)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r1, r2)
        L12:
            androidx.compose.material3.internal.InputPhase r6 = androidx.compose.material3.internal.InputPhase.Focused
            androidx.compose.material3.internal.InputPhase r0 = androidx.compose.material3.internal.InputPhase.UnfocusedEmpty
            boolean r6 = r4.isTransitioningTo(r6, r0)
            r0 = 67
            r1 = 0
            if (r6 == 0) goto L2c
            androidx.compose.animation.core.Easing r4 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            r6 = 2
            r2 = 0
            androidx.compose.animation.core.TweenSpec r4 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r0, r2, r4, r6, r1)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
            goto L56
        L2c:
            androidx.compose.material3.internal.InputPhase r6 = androidx.compose.material3.internal.InputPhase.UnfocusedEmpty
            androidx.compose.material3.internal.InputPhase r2 = androidx.compose.material3.internal.InputPhase.Focused
            boolean r6 = r4.isTransitioningTo(r6, r2)
            if (r6 != 0) goto L4a
            androidx.compose.material3.internal.InputPhase r6 = androidx.compose.material3.internal.InputPhase.UnfocusedNotEmpty
            androidx.compose.material3.internal.InputPhase r2 = androidx.compose.material3.internal.InputPhase.UnfocusedEmpty
            boolean r4 = r4.isTransitioningTo(r6, r2)
            if (r4 == 0) goto L41
            goto L4a
        L41:
            r4 = 7
            r6 = 0
            androidx.compose.animation.core.SpringSpec r4 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r6, r6, r1, r4, r1)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
            goto L56
        L4a:
            r4 = 83
            androidx.compose.animation.core.Easing r6 = androidx.compose.animation.core.EasingKt.getLinearEasing()
            androidx.compose.animation.core.TweenSpec r4 = androidx.compose.animation.core.AnimationSpecKt.tween(r4, r0, r6)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
        L56:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L5f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5f:
            r5.endReplaceGroup()
            return r4
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.internal.InputPhase> r1, androidx.compose.runtime.Composer r2, java.lang.Integer r3) {
            r0 = this;
            androidx.compose.animation.core.Transition$Segment r1 = (androidx.compose.animation.core.Transition.Segment) r1
            androidx.compose.runtime.Composer r2 = (androidx.compose.runtime.Composer) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            androidx.compose.animation.core.FiniteAnimationSpec r1 = r0.invoke(r1, r2, r3)
            return r1
    }
}
