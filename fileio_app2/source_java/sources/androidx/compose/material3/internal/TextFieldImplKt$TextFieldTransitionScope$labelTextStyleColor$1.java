package androidx.compose.material3.internal;
/* compiled from: TextFieldImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/material3/internal/InputPhase;", "invoke", "(Landroidx/compose/animation/core/Transition$Segment;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/FiniteAnimationSpec;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3<androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.internal.InputPhase>, androidx.compose.runtime.Composer, java.lang.Integer, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color>> {
    public static final androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 INSTANCE = null;

    static {
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1 r0 = new androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1
            r0.<init>()
            androidx.compose.material3.internal.TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1.INSTANCE = r0
            return
    }

    public TextFieldImplKt$TextFieldTransitionScope$labelTextStyleColor$1() {
            r1 = this;
            r0 = 3
            r1.<init>(r0)
            return
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.internal.InputPhase> r3, androidx.compose.runtime.Composer r4, int r5) {
            r2 = this;
            r3 = 1528582156(0x5b1c500c, float:4.399811E16)
            r4.startReplaceGroup(r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L12
            r0 = -1
            java.lang.String r1 = "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:407)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r0, r1)
        L12:
            r3 = 0
            r5 = 6
            r0 = 150(0x96, float:2.1E-43)
            r1 = 0
            androidx.compose.animation.core.TweenSpec r3 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r0, r3, r1, r5, r1)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L24
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24:
            r4.endReplaceGroup()
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            return r3
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color> invoke(androidx.compose.animation.core.Transition.Segment<androidx.compose.material3.internal.InputPhase> r1, androidx.compose.runtime.Composer r2, java.lang.Integer r3) {
            r0 = this;
            androidx.compose.animation.core.Transition$Segment r1 = (androidx.compose.animation.core.Transition.Segment) r1
            androidx.compose.runtime.Composer r2 = (androidx.compose.runtime.Composer) r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            androidx.compose.animation.core.FiniteAnimationSpec r1 = r0.invoke(r1, r2, r3)
            return r1
    }
}
