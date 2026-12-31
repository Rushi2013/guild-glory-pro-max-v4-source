package androidx.compose.animation;
/* compiled from: SingleValueAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a$\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001aH\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001aR\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"colorDefaultSpring", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/graphics/Color;", "Animatable", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector4D;", "initialValue", "Animatable-8_81llA", "(J)Landroidx/compose/animation/core/Animatable;", "animateColorAsState", "Landroidx/compose/runtime/State;", "targetValue", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "finishedListener", "Lkotlin/Function1;", "", "animateColorAsState-KTwxG1Y", "(JLandroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "label", "", "animateColorAsState-euL9pac", "(JLandroidx/compose/animation/core/AnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SingleValueAnimationKt {
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.graphics.Color> colorDefaultSpring = null;

    static {
            r0 = 0
            r1 = 7
            r2 = 0
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r2, r0, r1, r0)
            androidx.compose.animation.SingleValueAnimationKt.colorDefaultSpring = r0
            return
    }

    /* renamed from: Animatable-8_81llA  reason: not valid java name */
    public static final androidx.compose.animation.core.Animatable<androidx.compose.ui.graphics.Color, androidx.compose.animation.core.AnimationVector4D> m112Animatable8_81llA(long r8) {
            androidx.compose.animation.core.Animatable r7 = new androidx.compose.animation.core.Animatable
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r8)
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r0 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r0)
            androidx.compose.ui.graphics.colorspace.ColorSpace r8 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r8)
            java.lang.Object r8 = r0.invoke(r8)
            r2 = r8
            androidx.compose.animation.core.TwoWayConverter r2 = (androidx.compose.animation.core.TwoWayConverter) r2
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    /* renamed from: animateColorAsState-KTwxG1Y  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.runtime.State m113animateColorAsStateKTwxG1Y(long r12, androidx.compose.animation.core.AnimationSpec r14, kotlin.jvm.functions.Function1 r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            r0 = r17
            java.lang.String r1 = "C(animateColorAsState)P(2:c#ui.graphics.Color)80@3400L98:SingleValueAnimation.kt#xbi5r1"
            r2 = -1942442407(0xffffffff8c38ae59, float:-1.422731E-31)
            r11 = r16
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r2, r1)
            r1 = r18 & 2
            if (r1 == 0) goto L16
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.graphics.Color> r1 = androidx.compose.animation.SingleValueAnimationKt.colorDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r5 = r1
            goto L17
        L16:
            r5 = r14
        L17:
            r1 = r18 & 4
            if (r1 == 0) goto L1e
            r1 = 0
            r7 = r1
            goto L1f
        L1e:
            r7 = r15
        L1f:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2b
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:79)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L2b:
            r1 = r0 & 126(0x7e, float:1.77E-43)
            int r0 = r0 << 3
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r9 = r1 | r0
            r10 = 4
            r6 = 0
            r3 = r12
            r8 = r16
            androidx.compose.runtime.State r0 = m114animateColorAsStateeuL9pac(r3, r5, r6, r7, r8, r9, r10)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L45
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L45:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r16)
            return r0
    }

    /* renamed from: animateColorAsState-euL9pac  reason: not valid java name */
    public static final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> m114animateColorAsStateeuL9pac(long r10, androidx.compose.animation.core.AnimationSpec<androidx.compose.ui.graphics.Color> r12, java.lang.String r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Color, kotlin.Unit> r14, androidx.compose.runtime.Composer r15, int r16, int r17) {
            r9 = r15
            r0 = r16
            java.lang.String r1 = "C(animateColorAsState)P(3:c#ui.graphics.Color!1,2)62@2847L96,65@2955L124:SingleValueAnimation.kt#xbi5r1"
            r2 = -451899108(0xffffffffe510911c, float:-4.26686E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r1)
            r1 = r17 & 2
            if (r1 == 0) goto L15
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.graphics.Color> r1 = androidx.compose.animation.SingleValueAnimationKt.colorDefaultSpring
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r3 = r1
            goto L16
        L15:
            r3 = r12
        L16:
            r1 = r17 & 4
            if (r1 == 0) goto L1e
            java.lang.String r1 = "ColorAnimation"
            r4 = r1
            goto L1f
        L1e:
            r4 = r13
        L1f:
            r1 = r17 & 8
            if (r1 == 0) goto L26
            r1 = 0
            r5 = r1
            goto L27
        L26:
            r5 = r14
        L27:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L33
            r1 = -1
            java.lang.String r6 = "androidx.compose.animation.animateColorAsState (SingleValueAnimation.kt:61)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r6)
        L33:
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r10)
            r2 = -1018619694(0xffffffffc34918d2, float:-201.09695)
            java.lang.String r6 = "CC(remember):SingleValueAnimation.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r6)
            boolean r1 = r15.changed(r1)
            java.lang.Object r2 = r15.rememberedValue()
            if (r1 != 0) goto L51
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L65
        L51:
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r1 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r1)
            androidx.compose.ui.graphics.colorspace.ColorSpace r2 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r10)
            java.lang.Object r1 = r1.invoke(r2)
            r2 = r1
            androidx.compose.animation.core.TwoWayConverter r2 = (androidx.compose.animation.core.TwoWayConverter) r2
            r15.updateRememberedValue(r2)
        L65:
            r1 = r2
            androidx.compose.animation.core.TwoWayConverter r1 = (androidx.compose.animation.core.TwoWayConverter) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.ui.graphics.Color r2 = androidx.compose.ui.graphics.Color.m3830boximpl(r10)
            r6 = r0 & 14
            int r7 = r0 << 3
            r7 = r7 & 896(0x380, float:1.256E-42)
            r6 = r6 | r7
            int r0 = r0 << 6
            r7 = 57344(0xe000, float:8.0356E-41)
            r7 = r7 & r0
            r6 = r6 | r7
            r7 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r7
            r7 = r6 | r0
            r8 = 8
            r6 = 0
            r0 = r2
            r2 = r3
            r3 = r6
            r6 = r15
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.AnimateAsStateKt.animateValueAsState(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L96
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L96:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            return r0
    }
}
