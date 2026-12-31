package androidx.compose.animation.core;
/* compiled from: InfiniteTransition.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0007¢\u0006\u0002\u0010\r\u001a?\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u000e\u001aY\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0007\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0011*\u00020\u0012*\u00020\u00012\u0006\u0010\t\u001a\u0002H\u00102\u0006\u0010\n\u001a\u0002H\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00100\fH\u0007¢\u0006\u0002\u0010\u0015\u001ac\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0007\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0011*\u00020\u0012*\u00020\u00012\u0006\u0010\t\u001a\u0002H\u00102\u0006\u0010\n\u001a\u0002H\u00102\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u00142\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00100\f2\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0016¨\u0006\u0017"}, d2 = {"rememberInfiniteTransition", "Landroidx/compose/animation/core/InfiniteTransition;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/core/InfiniteTransition;", "label", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/animation/core/InfiniteTransition;", "animateFloat", "Landroidx/compose/runtime/State;", "", "initialValue", "targetValue", "animationSpec", "Landroidx/compose/animation/core/InfiniteRepeatableSpec;", "(Landroidx/compose/animation/core/InfiniteTransition;FFLandroidx/compose/animation/core/InfiniteRepeatableSpec;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "(Landroidx/compose/animation/core/InfiniteTransition;FFLandroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animateValue", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "typeConverter", "Landroidx/compose/animation/core/TwoWayConverter;", "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/InfiniteRepeatableSpec;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "(Landroidx/compose/animation/core/InfiniteTransition;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/TwoWayConverter;Landroidx/compose/animation/core/InfiniteRepeatableSpec;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animation-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InfiniteTransitionKt {
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animateFloat APIs now have a new label parameter added.")
    public static final /* synthetic */ androidx.compose.runtime.State animateFloat(androidx.compose.animation.core.InfiniteTransition r9, float r10, float r11, androidx.compose.animation.core.InfiniteRepeatableSpec r12, androidx.compose.runtime.Composer r13, int r14) {
            java.lang.String r0 = "C(animateFloat)P(1,2)357@13770L155:InfiniteTransition.kt#pdpnli"
            r1 = 469472752(0x1bfb95f0, float:4.1621362E-22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:356)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r0, r2)
        L14:
            r0 = r14 & 14
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
            r1 = r14 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r1 = r14 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            r14 = r14 & 7168(0x1c00, float:1.0045E-41)
            r7 = r0 | r14
            r8 = 0
            java.lang.String r5 = "FloatAnimation"
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r6 = r13
            androidx.compose.runtime.State r9 = animateFloat(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L37
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L37:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r9
    }

    public static final androidx.compose.runtime.State<java.lang.Float> animateFloat(androidx.compose.animation.core.InfiniteTransition r13, float r14, float r15, androidx.compose.animation.core.InfiniteRepeatableSpec<java.lang.Float> r16, java.lang.String r17, androidx.compose.runtime.Composer r18, int r19, int r20) {
            r0 = r19
            java.lang.String r1 = "C(animateFloat)P(1,3)316@12588L84:InfiniteTransition.kt#pdpnli"
            r2 = -644770905(0xffffffffd99193a7, float:-5.122027E15)
            r12 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            r1 = r20 & 8
            if (r1 == 0) goto L14
            java.lang.String r1 = "FloatAnimation"
            r8 = r1
            goto L16
        L14:
            r8 = r17
        L16:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L22
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:316)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L22:
            java.lang.Float r4 = java.lang.Float.valueOf(r14)
            java.lang.Float r5 = java.lang.Float.valueOf(r15)
            kotlin.jvm.internal.FloatCompanionObject r1 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r6 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r1 = r0 & 1022(0x3fe, float:1.432E-42)
            int r0 = r0 << 3
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 0
            r3 = r13
            r7 = r16
            r9 = r18
            androidx.compose.runtime.State r0 = animateValue(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L51
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L51:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "animateValue APIs now have a new label parameter added.")
    public static final /* synthetic */ androidx.compose.runtime.State animateValue(androidx.compose.animation.core.InfiniteTransition r13, java.lang.Object r14, java.lang.Object r15, androidx.compose.animation.core.TwoWayConverter r16, androidx.compose.animation.core.InfiniteRepeatableSpec r17, androidx.compose.runtime.Composer r18, int r19) {
            r0 = r19
            java.lang.String r1 = "C(animateValue)P(1,2,3)338@13274L202:InfiniteTransition.kt#pdpnli"
            r2 = -1695411770(0xffffffff9af211c6, float:-1.0011757E-22)
            r12 = r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L18
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:337)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L18:
            r1 = r0 & 14
            r2 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 | r2
            int r2 = r0 >> 3
            r2 = r2 & 8
            int r3 = r2 << 3
            r1 = r1 | r3
            r3 = r0 & 112(0x70, float:1.57E-43)
            r1 = r1 | r3
            int r2 = r2 << 6
            r1 = r1 | r2
            r2 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            r2 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r2
            r10 = r1 | r0
            r11 = 0
            java.lang.String r8 = "ValueAnimation"
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r9 = r18
            androidx.compose.runtime.State r0 = animateValue(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r18)
            return r0
    }

    public static final <T, V extends androidx.compose.animation.core.AnimationVector> androidx.compose.runtime.State<T> animateValue(androidx.compose.animation.core.InfiniteTransition r15, T r16, T r17, androidx.compose.animation.core.TwoWayConverter<T, V> r18, androidx.compose.animation.core.InfiniteRepeatableSpec<T> r19, java.lang.String r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
            r7 = r15
            r8 = r16
            r9 = r17
            r10 = r19
            r11 = r21
            r12 = r22
            java.lang.String r0 = "C(animateValue)P(1,3,4)262@10743L151,268@10911L346,268@10900L357,280@11301L128,280@11263L166:InfiniteTransition.kt#pdpnli"
            r1 = -1062847727(0xffffffffc0a63b11, float:-5.1947103)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            r0 = r23 & 16
            if (r0 == 0) goto L1b
            java.lang.String r0 = "ValueAnimation"
            r6 = r0
            goto L1d
        L1b:
            r6 = r20
        L1d:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L29
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:260)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r0, r2)
        L29:
            r0 = 1444224427(0x56151dab, float:4.0988664E13)
            java.lang.String r13 = "CC(remember):InfiniteTransition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r13)
            java.lang.Object r0 = r21.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L50
            androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState r14 = new androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState
            r5 = r10
            androidx.compose.animation.core.AnimationSpec r5 = (androidx.compose.animation.core.AnimationSpec) r5
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11.updateRememberedValue(r14)
        L50:
            androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState r0 = (androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            r1 = 1444229998(0x5615336e, float:4.101203E13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r13)
            r1 = r12 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r2 = 32
            r3 = 1
            r4 = 0
            if (r1 <= r2) goto L6b
            boolean r1 = r11.changedInstance(r8)
            if (r1 != 0) goto L6f
        L6b:
            r1 = r12 & 48
            if (r1 != r2) goto L71
        L6f:
            r1 = r3
            goto L72
        L71:
            r1 = r4
        L72:
            r2 = r12 & 896(0x380, float:1.256E-42)
            r2 = r2 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r2 <= r5) goto L80
            boolean r2 = r11.changedInstance(r9)
            if (r2 != 0) goto L84
        L80:
            r2 = r12 & 384(0x180, float:5.38E-43)
            if (r2 != r5) goto L86
        L84:
            r2 = r3
            goto L87
        L86:
            r2 = r4
        L87:
            r1 = r1 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r12
            r2 = r2 ^ 24576(0x6000, float:3.4438E-41)
            r5 = 16384(0x4000, float:2.2959E-41)
            if (r2 <= r5) goto L98
            boolean r2 = r11.changedInstance(r10)
            if (r2 != 0) goto L9e
        L98:
            r2 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r2 != r5) goto L9d
            goto L9e
        L9d:
            r3 = r4
        L9e:
            r1 = r1 | r3
            java.lang.Object r2 = r21.rememberedValue()
            if (r1 != 0) goto Lad
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Lb8
        Lad:
            androidx.compose.animation.core.InfiniteTransitionKt$animateValue$1$1 r1 = new androidx.compose.animation.core.InfiniteTransitionKt$animateValue$1$1
            r1.<init>(r8, r0, r9, r10)
            r2 = r1
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r11.updateRememberedValue(r2)
        Lb8:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            androidx.compose.runtime.EffectsKt.SideEffect(r2, r11, r4)
            r1 = 1444242260(0x56156354, float:4.106346E13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r13)
            boolean r1 = r11.changedInstance(r15)
            java.lang.Object r2 = r21.rememberedValue()
            if (r1 != 0) goto Ld8
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Le3
        Ld8:
            androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2$1 r1 = new androidx.compose.animation.core.InfiniteTransitionKt$animateValue$2$1
            r1.<init>(r15, r0)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r11.updateRememberedValue(r2)
        Le3:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            r1 = 6
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r2, r11, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lf5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf5:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "rememberInfiniteTransition APIs now have a new label parameter added.")
    public static final /* synthetic */ androidx.compose.animation.core.InfiniteTransition rememberInfiniteTransition(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(rememberInfiniteTransition)324@12880L48:InfiniteTransition.kt#pdpnli"
            r1 = -840193660(0xffffffffcdeba984, float:-4.942194E8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:323)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            r4 = 6
            r0 = 0
            java.lang.String r1 = "InfiniteTransition"
            androidx.compose.animation.core.InfiniteTransition r4 = rememberInfiniteTransition(r1, r3, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L25
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L25:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r4
    }

    public static final androidx.compose.animation.core.InfiniteTransition rememberInfiniteTransition(java.lang.String r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
            java.lang.String r0 = "C(rememberInfiniteTransition)45@1981L38,46@2043L5:InfiniteTransition.kt#pdpnli"
            r1 = 1013651573(0x3c6b1875, float:0.014349093)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            r5 = r5 & 1
            if (r5 == 0) goto Le
            java.lang.String r2 = "InfiniteTransition"
        Le:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L1a
            r5 = -1
            java.lang.String r0 = "androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r5, r0)
        L1a:
            r4 = -1916602784(0xffffffff8dc2f660, float:-1.2015486E-30)
            java.lang.String r5 = "CC(remember):InfiniteTransition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r4, r5)
            java.lang.Object r4 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L36
            androidx.compose.animation.core.InfiniteTransition r4 = new androidx.compose.animation.core.InfiniteTransition
            r4.<init>(r2)
            r3.updateRememberedValue(r4)
        L36:
            androidx.compose.animation.core.InfiniteTransition r4 = (androidx.compose.animation.core.InfiniteTransition) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r2 = 0
            r4.run$animation_core_release(r3, r2)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L48
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L48:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r4
    }
}
