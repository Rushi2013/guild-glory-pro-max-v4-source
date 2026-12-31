package androidx.compose.animation;
/* compiled from: Transition.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a:\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aD\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0082\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\u0004\b\u0000\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u000e0\u000f2*\b\n\u0010\u0010\u001a$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00130\u0011¢\u0006\u0002\b\u0014¢\u0006\u0002\b\u00152\b\b\u0002\u0010\n\u001a\u00020\u000b2&\u0010\u0016\u001a\"\u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00020\u0011¢\u0006\u0002\b\u0014H\u0087\b¢\u0006\u0002\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"animateColor", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/animation/core/InfiniteTransition;", "initialValue", "targetValue", "animationSpec", "Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "animateColor-RIQooxk", "(Landroidx/compose/animation/core/InfiniteTransition;JJLandroidx/compose/animation/core/InfiniteRepeatableSpec;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "label", "", "animateColor-DTcfvLk", "(Landroidx/compose/animation/core/InfiniteTransition;JJLandroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "S", "Landroidx/compose/animation/core/Transition;", "transitionSpec", "Lkotlin/Function1;", "Landroidx/compose/animation/core/Transition$Segment;", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "targetValueByState", "Lkotlin/ParameterName;", "name", "state", "(Landroidx/compose/animation/core/Transition;Lkotlin/jvm/functions/Function3;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransitionKt {
    public static final <S> androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> animateColor(androidx.compose.animation.core.Transition<S> r8, kotlin.jvm.functions.Function3<? super androidx.compose.animation.core.Transition.Segment<S>, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.graphics.Color>> r9, java.lang.String r10, kotlin.jvm.functions.Function3<? super S, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, androidx.compose.ui.graphics.Color> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = -1939694975(0xffffffff8c629a81, float:-1.7456901E-31)
            java.lang.String r1 = "CC(animateColor)P(2)68@3220L31,69@3287L70,73@3370L70:Transition.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            r0 = r14 & 1
            if (r0 == 0) goto L10
            androidx.compose.animation.TransitionKt$animateColor$1 r9 = androidx.compose.animation.TransitionKt$animateColor$1.INSTANCE
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
        L10:
            r14 = r14 & 2
            if (r14 == 0) goto L16
            java.lang.String r10 = "ColorAnimation"
        L16:
            r5 = r10
            java.lang.Object r10 = r8.getTargetState()
            int r14 = r13 >> 6
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r10 = r11.invoke(r10, r12, r14)
            androidx.compose.ui.graphics.Color r10 = (androidx.compose.ui.graphics.Color) r10
            long r0 = r10.m3850unboximpl()
            androidx.compose.ui.graphics.colorspace.ColorSpace r10 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r0)
            r14 = 1918408083(0x72589593, float:4.2898935E30)
            java.lang.String r0 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r14, r0)
            boolean r14 = r12.changed(r10)
            java.lang.Object r0 = r12.rememberedValue()
            if (r14 != 0) goto L4b
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r0 != r14) goto L5b
        L4b:
            androidx.compose.ui.graphics.Color$Companion r14 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r14 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r14)
            java.lang.Object r10 = r14.invoke(r10)
            r0 = r10
            androidx.compose.animation.core.TwoWayConverter r0 = (androidx.compose.animation.core.TwoWayConverter) r0
            r12.updateRememberedValue(r0)
        L5b:
            r4 = r0
            androidx.compose.animation.core.TwoWayConverter r4 = (androidx.compose.animation.core.TwoWayConverter) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r10 = r13 & 14
            int r13 = r13 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r14
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r14
            r10 = r10 | r13
            r13 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r14 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r13, r14)
            java.lang.Object r13 = r8.getCurrentState()
            int r14 = r10 >> 9
            r14 = r14 & 112(0x70, float:1.57E-43)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r14)
            java.lang.Object r1 = r11.invoke(r13, r12, r0)
            java.lang.Object r13 = r8.getTargetState()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.Object r2 = r11.invoke(r13, r12, r14)
            androidx.compose.animation.core.Transition$Segment r11 = r8.getSegment()
            int r13 = r10 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            java.lang.Object r9 = r9.invoke(r11, r12, r13)
            r3 = r9
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            r9 = r10 & 14
            r11 = 458752(0x70000, float:6.42848E-40)
            int r10 = r10 << 6
            r10 = r10 & r11
            r7 = r9 | r10
            r0 = r8
            r6 = r12
            androidx.compose.runtime.State r8 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r8
    }

    /* renamed from: animateColor-DTcfvLk  reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> m126animateColorDTcfvLk(androidx.compose.animation.core.InfiniteTransition r10, long r11, long r13, androidx.compose.animation.core.InfiniteRepeatableSpec<androidx.compose.ui.graphics.Color> r15, java.lang.String r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            r9 = r17
            r0 = r18
            java.lang.String r1 = "C(animateColor)P(1:c#ui.graphics.Color,3:c#ui.graphics.Color)102@4596L72,105@4680L72:Transition.kt#xbi5r1"
            r2 = 1901963533(0x715da90d, float:1.0976089E30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r1)
            r1 = r19 & 8
            if (r1 == 0) goto L14
            java.lang.String r1 = "ColorAnimation"
            r5 = r1
            goto L16
        L14:
            r5 = r16
        L16:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L22
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.animateColor (Transition.kt:101)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L22:
            r1 = 1918449973(0x72593935, float:4.302554E30)
            java.lang.String r2 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r2)
            java.lang.Object r1 = r17.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L49
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r1 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r1)
            androidx.compose.ui.graphics.colorspace.ColorSpace r2 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r13)
            java.lang.Object r1 = r1.invoke(r2)
            androidx.compose.animation.core.TwoWayConverter r1 = (androidx.compose.animation.core.TwoWayConverter) r1
            r9.updateRememberedValue(r1)
        L49:
            r3 = r1
            androidx.compose.animation.core.TwoWayConverter r3 = (androidx.compose.animation.core.TwoWayConverter) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r11)
            androidx.compose.ui.graphics.Color r2 = androidx.compose.ui.graphics.Color.m3830boximpl(r13)
            int r4 = androidx.compose.animation.core.InfiniteTransition.$stable
            r6 = r0 & 14
            r4 = r4 | r6
            r6 = r0 & 112(0x70, float:1.57E-43)
            r4 = r4 | r6
            r6 = r0 & 896(0x380, float:1.256E-42)
            r4 = r4 | r6
            int r6 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r6 = r6 << 12
            r4 = r4 | r6
            int r0 = r0 << 3
            r6 = 57344(0xe000, float:8.0356E-41)
            r6 = r6 & r0
            r4 = r4 | r6
            r6 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r6
            r7 = r4 | r0
            r8 = 0
            r0 = r10
            r4 = r15
            r6 = r17
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.InfiniteTransitionKt.animateValue(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L85
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L85:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r17)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animateColor APIs now have a new label parameter added.")
    /* renamed from: animateColor-RIQooxk  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.State m127animateColorRIQooxk(androidx.compose.animation.core.InfiniteTransition r14, long r15, long r17, androidx.compose.animation.core.InfiniteRepeatableSpec r19, androidx.compose.runtime.Composer r20, int r21) {
            r0 = r21
            java.lang.String r1 = "C(animateColor)P(1:c#ui.graphics.Color,2:c#ui.graphics.Color)117@5040L143:Transition.kt#xbi5r1"
            r2 = 1400583834(0x537b369a, float:1.07895285E12)
            r13 = r20
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L18
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.animateColor (Transition.kt:117)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L18:
            int r1 = androidx.compose.animation.core.InfiniteTransition.$stable
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            r2 = r0 & 14
            r1 = r1 | r2
            r2 = r0 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            r2 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            int r2 = androidx.compose.animation.core.InfiniteRepeatableSpec.$stable
            int r2 = r2 << 9
            r1 = r1 | r2
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r11 = r1 | r0
            r12 = 0
            java.lang.String r9 = "ColorAnimation"
            r3 = r14
            r4 = r15
            r6 = r17
            r8 = r19
            r10 = r20
            androidx.compose.runtime.State r0 = m126animateColorDTcfvLk(r3, r4, r6, r8, r9, r10, r11, r12)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L46
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L46:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            return r0
    }
}
