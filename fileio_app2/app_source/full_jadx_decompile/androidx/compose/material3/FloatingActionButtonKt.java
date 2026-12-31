package androidx.compose.material3;
/* compiled from: FloatingActionButton.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\u001a|\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u001c\u0010\u0019\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\u001a¢\u0006\u0002\b\u001c¢\u0006\u0002\b\u001dH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u008e\u0001\u0010\n\u001a\u00020\u000b2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u001c2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u001c2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001aq\u0010&\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001aq\u0010)\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010(\u001aq\u0010+\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u001cH\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010(\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\t\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, d2 = {"ExtendedFabCollapseAnimation", "Landroidx/compose/animation/ExitTransition;", "ExtendedFabEndIconPadding", "Landroidx/compose/ui/unit/Dp;", "F", "ExtendedFabExpandAnimation", "Landroidx/compose/animation/EnterTransition;", "ExtendedFabMinimumWidth", "ExtendedFabStartIconPadding", "ExtendedFabTextPadding", "ExtendedFloatingActionButton", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "elevation", "Landroidx/compose/material3/FloatingActionButtonElevation;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "ExtendedFloatingActionButton-X-z6DiA", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material3/FloatingActionButtonElevation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "text", "icon", "expanded", "", "ExtendedFloatingActionButton-ElI5-7k", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material3/FloatingActionButtonElevation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "FloatingActionButton", "FloatingActionButton-X-z6DiA", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/material3/FloatingActionButtonElevation;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "LargeFloatingActionButton", "LargeFloatingActionButton-X-z6DiA", "SmallFloatingActionButton", "SmallFloatingActionButton-X-z6DiA", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FloatingActionButtonKt {
    private static final androidx.compose.animation.ExitTransition ExtendedFabCollapseAnimation = null;
    private static final float ExtendedFabEndIconPadding = 0.0f;
    private static final androidx.compose.animation.EnterTransition ExtendedFabExpandAnimation = null;
    private static final float ExtendedFabMinimumWidth = 0.0f;
    private static final float ExtendedFabStartIconPadding = 0.0f;
    private static final float ExtendedFabTextPadding = 0.0f;

    static {
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.FloatingActionButtonKt.ExtendedFabStartIconPadding = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.FloatingActionButtonKt.ExtendedFabEndIconPadding = r0
            r0 = 20
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.FloatingActionButtonKt.ExtendedFabTextPadding = r0
            r0 = 80
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.FloatingActionButtonKt.ExtendedFabMinimumWidth = r0
            androidx.compose.material3.tokens.MotionTokens r0 = androidx.compose.material3.tokens.MotionTokens.INSTANCE
            androidx.compose.animation.core.CubicBezierEasing r0 = r0.getEasingLinearCubicBezier()
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            r1 = 100
            r2 = 0
            r3 = 2
            r4 = 0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r1, r2, r0, r3, r4)
            androidx.compose.animation.core.FiniteAnimationSpec r0 = (androidx.compose.animation.core.FiniteAnimationSpec) r0
            r5 = 0
            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r0, r5, r3, r4)
            androidx.compose.material3.tokens.MotionTokens r6 = androidx.compose.material3.tokens.MotionTokens.INSTANCE
            androidx.compose.animation.core.CubicBezierEasing r6 = r6.getEasingEmphasizedCubicBezier()
            androidx.compose.animation.core.Easing r6 = (androidx.compose.animation.core.Easing) r6
            r7 = 500(0x1f4, float:7.0E-43)
            androidx.compose.animation.core.TweenSpec r6 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r7, r2, r6, r3, r4)
            r8 = r6
            androidx.compose.animation.core.FiniteAnimationSpec r8 = (androidx.compose.animation.core.FiniteAnimationSpec) r8
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r9 = r6.getStart()
            r12 = 12
            r13 = 0
            r10 = 0
            r11 = 0
            androidx.compose.animation.ExitTransition r6 = androidx.compose.animation.EnterExitTransitionKt.shrinkHorizontally$default(r8, r9, r10, r11, r12, r13)
            androidx.compose.animation.ExitTransition r0 = r0.plus(r6)
            androidx.compose.material3.FloatingActionButtonKt.ExtendedFabCollapseAnimation = r0
            androidx.compose.material3.tokens.MotionTokens r0 = androidx.compose.material3.tokens.MotionTokens.INSTANCE
            androidx.compose.animation.core.CubicBezierEasing r0 = r0.getEasingLinearCubicBezier()
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            r6 = 200(0xc8, float:2.8E-43)
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween(r6, r1, r0)
            androidx.compose.animation.core.FiniteAnimationSpec r0 = (androidx.compose.animation.core.FiniteAnimationSpec) r0
            androidx.compose.animation.EnterTransition r0 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r0, r5, r3, r4)
            androidx.compose.material3.tokens.MotionTokens r1 = androidx.compose.material3.tokens.MotionTokens.INSTANCE
            androidx.compose.animation.core.CubicBezierEasing r1 = r1.getEasingEmphasizedCubicBezier()
            androidx.compose.animation.core.Easing r1 = (androidx.compose.animation.core.Easing) r1
            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r7, r2, r1, r3, r4)
            r2 = r1
            androidx.compose.animation.core.FiniteAnimationSpec r2 = (androidx.compose.animation.core.FiniteAnimationSpec) r2
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r3 = r1.getStart()
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            androidx.compose.animation.EnterTransition r1 = androidx.compose.animation.EnterExitTransitionKt.expandHorizontally$default(r2, r3, r4, r5, r6, r7)
            androidx.compose.animation.EnterTransition r0 = r0.plus(r1)
            androidx.compose.material3.FloatingActionButtonKt.ExtendedFabExpandAnimation = r0
            return
    }

    /* renamed from: ExtendedFloatingActionButton-ElI5-7k  reason: not valid java name */
    public static final void m1803ExtendedFloatingActionButtonElI57k(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.ui.Modifier r31, boolean r32, androidx.compose.ui.graphics.Shape r33, long r34, long r36, androidx.compose.material3.FloatingActionButtonElevation r38, androidx.compose.foundation.interaction.MutableInteractionSource r39, androidx.compose.runtime.Composer r40, int r41, int r42) {
            r1 = r28
            r2 = r29
            r13 = r41
            r14 = r42
            r0 = -1387401842(0xffffffffad4ded8e, float:-1.1705649E-11)
            r3 = r40
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r4 = "C(ExtendedFloatingActionButton)P(9,4,7,6,3,8,0:c#ui.graphics.Color,1:c#ui.graphics.Color)359@17300L16,360@17375L14,361@17417L31,362@17526L11,373@17867L1053,365@17604L1316:FloatingActionButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r14 & 1
            if (r4 == 0) goto L1d
            r4 = r13 | 6
            goto L2d
        L1d:
            r4 = r13 & 6
            if (r4 != 0) goto L2c
            boolean r4 = r3.changedInstance(r1)
            if (r4 == 0) goto L29
            r4 = 4
            goto L2a
        L29:
            r4 = 2
        L2a:
            r4 = r4 | r13
            goto L2d
        L2c:
            r4 = r13
        L2d:
            r5 = r14 & 2
            if (r5 == 0) goto L34
            r4 = r4 | 48
            goto L44
        L34:
            r5 = r13 & 48
            if (r5 != 0) goto L44
            boolean r5 = r3.changedInstance(r2)
            if (r5 == 0) goto L41
            r5 = 32
            goto L43
        L41:
            r5 = 16
        L43:
            r4 = r4 | r5
        L44:
            r5 = r14 & 4
            if (r5 == 0) goto L4b
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L5e
        L4b:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L5e
            r5 = r30
            boolean r6 = r3.changedInstance(r5)
            if (r6 == 0) goto L5a
            r6 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r6 = 128(0x80, float:1.8E-43)
        L5c:
            r4 = r4 | r6
            goto L60
        L5e:
            r5 = r30
        L60:
            r6 = r14 & 8
            if (r6 == 0) goto L67
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7a
        L67:
            r7 = r13 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7a
            r7 = r31
            boolean r8 = r3.changed(r7)
            if (r8 == 0) goto L76
            r8 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r8 = 1024(0x400, float:1.435E-42)
        L78:
            r4 = r4 | r8
            goto L7c
        L7a:
            r7 = r31
        L7c:
            r8 = r14 & 16
            if (r8 == 0) goto L83
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L96
        L83:
            r9 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L96
            r9 = r32
            boolean r10 = r3.changed(r9)
            if (r10 == 0) goto L92
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L92:
            r10 = 8192(0x2000, float:1.148E-41)
        L94:
            r4 = r4 | r10
            goto L98
        L96:
            r9 = r32
        L98:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r13
            if (r10 != 0) goto Lb2
            r10 = r14 & 32
            if (r10 != 0) goto Lac
            r10 = r33
            boolean r11 = r3.changed(r10)
            if (r11 == 0) goto Lae
            r11 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lac:
            r10 = r33
        Lae:
            r11 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r4 = r4 | r11
            goto Lb4
        Lb2:
            r10 = r33
        Lb4:
            r11 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 & r13
            if (r11 != 0) goto Lce
            r11 = r14 & 64
            if (r11 != 0) goto Lc8
            r11 = r34
            boolean r15 = r3.changed(r11)
            if (r15 == 0) goto Lca
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Lcc
        Lc8:
            r11 = r34
        Lca:
            r15 = 524288(0x80000, float:7.34684E-40)
        Lcc:
            r4 = r4 | r15
            goto Ld0
        Lce:
            r11 = r34
        Ld0:
            r15 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r13 & r15
            if (r16 != 0) goto Lea
            r15 = r14 & 128(0x80, float:1.8E-43)
            r0 = r36
            if (r15 != 0) goto Le5
            boolean r16 = r3.changed(r0)
            if (r16 == 0) goto Le5
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Le7
        Le5:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Le7:
            r4 = r4 | r16
            goto Lec
        Lea:
            r0 = r36
        Lec:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r13 & r16
            if (r16 != 0) goto L108
            r15 = r14 & 256(0x100, float:3.59E-43)
            if (r15 != 0) goto L101
            r15 = r38
            boolean r17 = r3.changed(r15)
            if (r17 == 0) goto L103
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L105
        L101:
            r15 = r38
        L103:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L105:
            r4 = r4 | r17
            goto L10a
        L108:
            r15 = r38
        L10a:
            r0 = r14 & 512(0x200, float:7.17E-43)
            r1 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L112
            r4 = r4 | r1
            goto L125
        L112:
            r1 = r1 & r13
            if (r1 != 0) goto L125
            r1 = r39
            boolean r17 = r3.changed(r1)
            if (r17 == 0) goto L120
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto L122
        L120:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        L122:
            r4 = r4 | r17
            goto L127
        L125:
            r1 = r39
        L127:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r4 & r17
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r5) goto L148
            boolean r1 = r3.getSkipping()
            if (r1 != 0) goto L138
            goto L148
        L138:
            r3.skipToGroupEnd()
            r13 = r28
            r4 = r7
            r5 = r9
            r6 = r10
            r7 = r11
            r11 = r15
            r9 = r36
            r12 = r39
            goto L25e
        L148:
            r3.startDefaults()
            r1 = r13 & 1
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = -3670017(0xffffffffffc7ffff, float:NaN)
            r19 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r1 == 0) goto L186
            boolean r1 = r3.getDefaultsInvalid()
            if (r1 == 0) goto L15f
            goto L186
        L15f:
            r3.skipToGroupEnd()
            r0 = r14 & 32
            if (r0 == 0) goto L168
            r4 = r4 & r19
        L168:
            r0 = r14 & 64
            if (r0 == 0) goto L16e
            r4 = r4 & r18
        L16e:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L174
            r4 = r4 & r17
        L174:
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L17c
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r4 = r4 & r0
        L17c:
            r0 = r39
            r1 = r7
            r6 = r10
            r7 = r11
            r12 = r15
            r10 = r36
            goto L1f1
        L186:
            if (r6 == 0) goto L18d
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            goto L18e
        L18d:
            r1 = r7
        L18e:
            if (r8 == 0) goto L191
            r9 = 1
        L191:
            r6 = r14 & 32
            r7 = 6
            if (r6 == 0) goto L19f
            androidx.compose.material3.FloatingActionButtonDefaults r6 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r6 = r6.getExtendedFabShape(r3, r7)
            r4 = r4 & r19
            goto L1a0
        L19f:
            r6 = r10
        L1a0:
            r8 = r14 & 64
            if (r8 == 0) goto L1ad
            androidx.compose.material3.FloatingActionButtonDefaults r8 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            long r7 = r8.getContainerColor(r3, r7)
            r4 = r4 & r18
            goto L1ae
        L1ad:
            r7 = r11
        L1ae:
            r10 = r14 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L1bd
            int r10 = r4 >> 18
            r10 = r10 & 14
            long r10 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r7, r3, r10)
            r4 = r4 & r17
            goto L1bf
        L1bd:
            r10 = r36
        L1bf:
            r12 = r14 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L1ea
            androidx.compose.material3.FloatingActionButtonDefaults r12 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            r15 = 24576(0x6000, float:3.4438E-41)
            r17 = 15
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r31 = r12
            r32 = r18
            r33 = r19
            r34 = r21
            r35 = r22
            r36 = r3
            r37 = r15
            r38 = r17
            androidx.compose.material3.FloatingActionButtonElevation r12 = r31.m1797elevationxZ9QkE(r32, r33, r34, r35, r36, r37, r38)
            r15 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r4 = r4 & r15
            goto L1eb
        L1ea:
            r12 = r15
        L1eb:
            if (r0 == 0) goto L1ef
            r0 = 0
            goto L1f1
        L1ef:
            r0 = r39
        L1f1:
            r3.endDefaults()
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L203
            r15 = -1
            java.lang.String r5 = "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:364)"
            r13 = -1387401842(0xffffffffad4ded8e, float:-1.1705649E-11)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r4, r15, r5)
        L203:
            androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3 r5 = new androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$3
            r13 = r28
            r5.<init>(r9, r2, r13)
            r15 = 54
            r2 = 1172118032(0x45dd1a10, float:7075.258)
            r31 = r9
            r9 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r9, r5, r3, r15)
            r24 = r2
            kotlin.jvm.functions.Function2 r24 = (kotlin.jvm.functions.Function2) r24
            int r2 = r4 >> 6
            r5 = r2 & 14
            r9 = 12582912(0xc00000, float:1.7632415E-38)
            r5 = r5 | r9
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r2 | r5
            int r4 = r4 >> 9
            r5 = r4 & 896(0x380, float:1.256E-42)
            r2 = r2 | r5
            r5 = r4 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r4
            r2 = r2 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r4
            r2 = r2 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r5
            r26 = r2 | r4
            r27 = 0
            r15 = r30
            r16 = r1
            r17 = r6
            r18 = r7
            r20 = r10
            r22 = r12
            r23 = r0
            r25 = r3
            m1805FloatingActionButtonXz6DiA(r15, r16, r17, r18, r20, r22, r23, r24, r25, r26, r27)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L258
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L258:
            r5 = r31
            r4 = r1
            r9 = r10
            r11 = r12
            r12 = r0
        L25e:
            androidx.compose.runtime.ScopeUpdateScope r15 = r3.endRestartGroup()
            if (r15 == 0) goto L27c
            androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4 r16 = new androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$4
            r0 = r16
            r1 = r28
            r2 = r29
            r3 = r30
            r13 = r41
            r14 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L27c:
            return
    }

    /* renamed from: ExtendedFloatingActionButton-X-z6DiA  reason: not valid java name */
    public static final void m1804ExtendedFloatingActionButtonXz6DiA(kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.graphics.Shape r28, long r29, long r31, androidx.compose.material3.FloatingActionButtonElevation r33, androidx.compose.foundation.interaction.MutableInteractionSource r34, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r10 = r35
            r11 = r37
            r12 = r38
            r0 = -326283107(0xffffffffec8d509d, float:-1.3667138E27)
            r1 = r36
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ExtendedFloatingActionButton)P(6,5,7,0:c#ui.graphics.Color,2:c#ui.graphics.Color,3,4)285@13734L16,286@13809L14,287@13851L31,288@13960L11,300@14347L335,292@14084L598:FloatingActionButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1d
            r1 = r11 | 6
            r15 = r26
            goto L2f
        L1d:
            r1 = r11 & 6
            r15 = r26
            if (r1 != 0) goto L2e
            boolean r1 = r9.changedInstance(r15)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r11
            goto L2f
        L2e:
            r1 = r11
        L2f:
            r2 = r12 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            goto L49
        L36:
            r3 = r11 & 48
            if (r3 != 0) goto L49
            r3 = r27
            boolean r4 = r9.changed(r3)
            if (r4 == 0) goto L45
            r4 = 32
            goto L47
        L45:
            r4 = 16
        L47:
            r1 = r1 | r4
            goto L4b
        L49:
            r3 = r27
        L4b:
            r4 = r11 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L64
            r4 = r12 & 4
            if (r4 != 0) goto L5e
            r4 = r28
            boolean r5 = r9.changed(r4)
            if (r5 == 0) goto L60
            r5 = 256(0x100, float:3.59E-43)
            goto L62
        L5e:
            r4 = r28
        L60:
            r5 = 128(0x80, float:1.8E-43)
        L62:
            r1 = r1 | r5
            goto L66
        L64:
            r4 = r28
        L66:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7f
            r5 = r12 & 8
            if (r5 != 0) goto L79
            r5 = r29
            boolean r7 = r9.changed(r5)
            if (r7 == 0) goto L7b
            r7 = 2048(0x800, float:2.87E-42)
            goto L7d
        L79:
            r5 = r29
        L7b:
            r7 = 1024(0x400, float:1.435E-42)
        L7d:
            r1 = r1 | r7
            goto L81
        L7f:
            r5 = r29
        L81:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L9a
            r7 = r12 & 16
            if (r7 != 0) goto L94
            r7 = r31
            boolean r13 = r9.changed(r7)
            if (r13 == 0) goto L96
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L94:
            r7 = r31
        L96:
            r13 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r13
            goto L9c
        L9a:
            r7 = r31
        L9c:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r11
            if (r13 != 0) goto Lb6
            r13 = r12 & 32
            if (r13 != 0) goto Lb0
            r13 = r33
            boolean r14 = r9.changed(r13)
            if (r14 == 0) goto Lb2
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb0:
            r13 = r33
        Lb2:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r1 = r1 | r14
            goto Lb8
        Lb6:
            r13 = r33
        Lb8:
            r14 = r12 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc3
            r1 = r1 | r16
            r0 = r34
            goto Ld6
        Lc3:
            r16 = r11 & r16
            r0 = r34
            if (r16 != 0) goto Ld6
            boolean r17 = r9.changed(r0)
            if (r17 == 0) goto Ld2
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld2:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r1 = r1 | r17
        Ld6:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ldf
            r1 = r1 | r17
            goto Lef
        Ldf:
            r0 = r11 & r17
            if (r0 != 0) goto Lef
            boolean r0 = r9.changedInstance(r10)
            if (r0 == 0) goto Lec
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lee
        Lec:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lee:
            r1 = r1 | r0
        Lef:
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r1
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L10c
            boolean r0 = r9.getSkipping()
            if (r0 != 0) goto Lff
            goto L10c
        Lff:
            r9.skipToGroupEnd()
            r2 = r27
            r10 = r34
            r3 = r4
            r4 = r5
            r6 = r7
            r8 = r13
            goto L212
        L10c:
            r9.startDefaults()
            r0 = r11 & 1
            r18 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L142
            boolean r0 = r9.getDefaultsInvalid()
            if (r0 == 0) goto L120
            goto L142
        L120:
            r9.skipToGroupEnd()
            r0 = r12 & 4
            if (r0 == 0) goto L129
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L129:
            r0 = r12 & 8
            if (r0 == 0) goto L12f
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L12f:
            r0 = r12 & 16
            if (r0 == 0) goto L134
            r1 = r1 & r3
        L134:
            r0 = r12 & 32
            if (r0 == 0) goto L13a
            r1 = r1 & r18
        L13a:
            r0 = r27
            r2 = r34
            r3 = r1
            r1 = r13
            goto L1b0
        L142:
            if (r2 == 0) goto L149
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L14b
        L149:
            r0 = r27
        L14b:
            r2 = r12 & 4
            r3 = 6
            if (r2 == 0) goto L15b
            androidx.compose.material3.FloatingActionButtonDefaults r2 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getExtendedFabShape(r9, r3)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            r19 = r2
            goto L15d
        L15b:
            r19 = r4
        L15d:
            r2 = r12 & 8
            if (r2 == 0) goto L16a
            androidx.compose.material3.FloatingActionButtonDefaults r2 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            long r2 = r2.getContainerColor(r9, r3)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
            r5 = r2
        L16a:
            r2 = r12 & 16
            if (r2 == 0) goto L17f
            int r2 = r1 >> 9
            r2 = r2 & 14
            long r2 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r9, r2)
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            r1 = r1 & r4
            r22 = r1
            r20 = r2
            goto L183
        L17f:
            r22 = r1
            r20 = r7
        L183:
            r1 = r12 & 32
            if (r1 == 0) goto L19e
            androidx.compose.material3.FloatingActionButtonDefaults r1 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            r7 = 24576(0x6000, float:3.4438E-41)
            r8 = 15
            r2 = 0
            r3 = 0
            r4 = 0
            r13 = 0
            r23 = r5
            r5 = r13
            r6 = r9
            androidx.compose.material3.FloatingActionButtonElevation r1 = r1.m1797elevationxZ9QkE(r2, r3, r4, r5, r6, r7, r8)
            r2 = r22 & r18
            r13 = r1
            r1 = r2
            goto L1a2
        L19e:
            r23 = r5
            r1 = r22
        L1a2:
            if (r14 == 0) goto L1a6
            r2 = 0
            goto L1a8
        L1a6:
            r2 = r34
        L1a8:
            r3 = r1
            r1 = r13
            r4 = r19
            r7 = r20
            r5 = r23
        L1b0:
            r9.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1c2
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.ExtendedFloatingActionButton (FloatingActionButton.kt:291)"
            r11 = -326283107(0xffffffffec8d509d, float:-1.3667138E27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r3, r13, r14)
        L1c2:
            androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$1 r11 = new androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$1
            r11.<init>(r10)
            r13 = 54
            r14 = 398457247(0x17bff99f, float:1.2406099E-24)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r10 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r10, r11, r9, r13)
            r22 = r10
            kotlin.jvm.functions.Function2 r22 = (kotlin.jvm.functions.Function2) r22
            r10 = r3 & 14
            r10 = r10 | r17
            r11 = r3 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = r3 & 896(0x380, float:1.256E-42)
            r10 = r10 | r11
            r11 = r3 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r3
            r10 = r10 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r3
            r10 = r10 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r11
            r24 = r10 | r3
            r25 = 0
            r13 = r26
            r14 = r0
            r15 = r4
            r16 = r5
            r18 = r7
            r20 = r1
            r21 = r2
            r23 = r9
            m1805FloatingActionButtonXz6DiA(r13, r14, r15, r16, r18, r20, r21, r22, r23, r24, r25)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L20c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L20c:
            r10 = r2
            r3 = r4
            r4 = r5
            r6 = r7
            r2 = r0
            r8 = r1
        L212:
            androidx.compose.runtime.ScopeUpdateScope r13 = r9.endRestartGroup()
            if (r13 == 0) goto L22c
            androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$2 r14 = new androidx.compose.material3.FloatingActionButtonKt$ExtendedFloatingActionButton$2
            r0 = r14
            r1 = r26
            r9 = r10
            r10 = r35
            r11 = r37
            r12 = r38
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L22c:
            return
    }

    /* renamed from: FloatingActionButton-X-z6DiA  reason: not valid java name */
    public static final void m1805FloatingActionButtonXz6DiA(kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.ui.Modifier r32, androidx.compose.ui.graphics.Shape r33, long r34, long r36, androidx.compose.material3.FloatingActionButtonElevation r38, androidx.compose.foundation.interaction.MutableInteractionSource r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
            r10 = r40
            r11 = r42
            r12 = r43
            r0 = -731723913(0xffffffffd462c777, float:-3.8960363E12)
            r1 = r41
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(FloatingActionButton)P(6,5,7,0:c#ui.graphics.Color,2:c#ui.graphics.Color,3,4)100@4948L5,101@5012L14,102@5054L31,103@5163L11,116@5678L54,118@5792L536,109@5399L929:FloatingActionButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1d
            r1 = r11 | 6
            r13 = r31
            goto L2f
        L1d:
            r1 = r11 & 6
            r13 = r31
            if (r1 != 0) goto L2e
            boolean r1 = r9.changedInstance(r13)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r11
            goto L2f
        L2e:
            r1 = r11
        L2f:
            r2 = r12 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            goto L49
        L36:
            r3 = r11 & 48
            if (r3 != 0) goto L49
            r3 = r32
            boolean r4 = r9.changed(r3)
            if (r4 == 0) goto L45
            r4 = 32
            goto L47
        L45:
            r4 = 16
        L47:
            r1 = r1 | r4
            goto L4b
        L49:
            r3 = r32
        L4b:
            r4 = r11 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L64
            r4 = r12 & 4
            if (r4 != 0) goto L5e
            r4 = r33
            boolean r5 = r9.changed(r4)
            if (r5 == 0) goto L60
            r5 = 256(0x100, float:3.59E-43)
            goto L62
        L5e:
            r4 = r33
        L60:
            r5 = 128(0x80, float:1.8E-43)
        L62:
            r1 = r1 | r5
            goto L66
        L64:
            r4 = r33
        L66:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7f
            r5 = r12 & 8
            if (r5 != 0) goto L79
            r5 = r34
            boolean r7 = r9.changed(r5)
            if (r7 == 0) goto L7b
            r7 = 2048(0x800, float:2.87E-42)
            goto L7d
        L79:
            r5 = r34
        L7b:
            r7 = 1024(0x400, float:1.435E-42)
        L7d:
            r1 = r1 | r7
            goto L81
        L7f:
            r5 = r34
        L81:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L9a
            r7 = r12 & 16
            if (r7 != 0) goto L94
            r7 = r36
            boolean r14 = r9.changed(r7)
            if (r14 == 0) goto L96
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L94:
            r7 = r36
        L96:
            r14 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r14
            goto L9c
        L9a:
            r7 = r36
        L9c:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r11
            if (r14 != 0) goto Lb6
            r14 = r12 & 32
            if (r14 != 0) goto Lb0
            r14 = r38
            boolean r15 = r9.changed(r14)
            if (r15 == 0) goto Lb2
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb0:
            r14 = r38
        Lb2:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r1 = r1 | r15
            goto Lb8
        Lb6:
            r14 = r38
        Lb8:
            r15 = r12 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc3
            r1 = r1 | r16
            r0 = r39
            goto Ld6
        Lc3:
            r16 = r11 & r16
            r0 = r39
            if (r16 != 0) goto Ld6
            boolean r17 = r9.changed(r0)
            if (r17 == 0) goto Ld2
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld2:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r1 = r1 | r17
        Ld6:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ldf
            r1 = r1 | r17
            goto Lef
        Ldf:
            r0 = r11 & r17
            if (r0 != 0) goto Lef
            boolean r0 = r9.changedInstance(r10)
            if (r0 == 0) goto Lec
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lee
        Lec:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lee:
            r1 = r1 | r0
        Lef:
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r1
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L10c
            boolean r0 = r9.getSkipping()
            if (r0 != 0) goto Lff
            goto L10c
        Lff:
            r9.skipToGroupEnd()
            r2 = r32
            r11 = r39
            r3 = r4
            r4 = r5
            r6 = r7
            r8 = r14
            goto L26f
        L10c:
            r9.startDefaults()
            r0 = r11 & 1
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L143
            boolean r0 = r9.getDefaultsInvalid()
            if (r0 == 0) goto L120
            goto L143
        L120:
            r9.skipToGroupEnd()
            r0 = r12 & 4
            if (r0 == 0) goto L129
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L129:
            r0 = r12 & 8
            if (r0 == 0) goto L12f
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L12f:
            r0 = r12 & 16
            if (r0 == 0) goto L135
            r1 = r1 & r18
        L135:
            r0 = r12 & 32
            if (r0 == 0) goto L13b
            r1 = r1 & r17
        L13b:
            r0 = r32
            r2 = r39
            r3 = r1
            r1 = r14
            goto L1b7
        L143:
            if (r2 == 0) goto L14a
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L14c
        L14a:
            r0 = r32
        L14c:
            r2 = r12 & 4
            r3 = 6
            if (r2 == 0) goto L15c
            androidx.compose.material3.FloatingActionButtonDefaults r2 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r9, r3)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            r19 = r2
            goto L15e
        L15c:
            r19 = r4
        L15e:
            r2 = r12 & 8
            if (r2 == 0) goto L16b
            androidx.compose.material3.FloatingActionButtonDefaults r2 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            long r2 = r2.getContainerColor(r9, r3)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
            r5 = r2
        L16b:
            r2 = r12 & 16
            if (r2 == 0) goto L17e
            int r2 = r1 >> 9
            r2 = r2 & 14
            long r2 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r9, r2)
            r1 = r1 & r18
            r18 = r1
            r20 = r2
            goto L182
        L17e:
            r18 = r1
            r20 = r7
        L182:
            r1 = r12 & 32
            if (r1 == 0) goto L19d
            androidx.compose.material3.FloatingActionButtonDefaults r1 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            r7 = 24576(0x6000, float:3.4438E-41)
            r8 = 15
            r2 = 0
            r3 = 0
            r4 = 0
            r14 = 0
            r22 = r5
            r5 = r14
            r6 = r9
            androidx.compose.material3.FloatingActionButtonElevation r1 = r1.m1797elevationxZ9QkE(r2, r3, r4, r5, r6, r7, r8)
            r2 = r18 & r17
            r14 = r1
            r1 = r2
            goto L1a1
        L19d:
            r22 = r5
            r1 = r18
        L1a1:
            if (r15 == 0) goto L1ad
            r3 = r1
            r1 = r14
            r4 = r19
            r7 = r20
            r5 = r22
            r2 = 0
            goto L1b7
        L1ad:
            r2 = r39
            r3 = r1
            r1 = r14
            r4 = r19
            r7 = r20
            r5 = r22
        L1b7:
            r9.endDefaults()
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L1c9
            r14 = -1
            java.lang.String r15 = "androidx.compose.material3.FloatingActionButton (FloatingActionButton.kt:106)"
            r11 = -731723913(0xffffffffd462c777, float:-3.8960363E12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r3, r14, r15)
        L1c9:
            r11 = 519755085(0x1efad54d, float:2.6557999E-20)
            r9.startReplaceGroup(r11)
            java.lang.String r11 = "108@5355L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r11)
            if (r2 != 0) goto L1f9
            r11 = 519755736(0x1efad7d8, float:2.655905E-20)
            java.lang.String r14 = "CC(remember):FloatingActionButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r11, r14)
            java.lang.Object r11 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r11 != r14) goto L1f1
            androidx.compose.foundation.interaction.MutableInteractionSource r11 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r9.updateRememberedValue(r11)
        L1f1:
            androidx.compose.foundation.interaction.MutableInteractionSource r11 = (androidx.compose.foundation.interaction.MutableInteractionSource) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r24 = r11
            goto L1fb
        L1f9:
            r24 = r2
        L1fb:
            r9.endReplaceGroup()
            androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$1 r11 = androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$1.INSTANCE
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r14 = 0
            r15 = 1
            r32 = r2
            r2 = 0
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r0, r14, r11, r15, r2)
            float r21 = r1.m1800tonalElevationD9Ej5fM$material3_release()
            r2 = r24
            androidx.compose.foundation.interaction.InteractionSource r2 = (androidx.compose.foundation.interaction.InteractionSource) r2
            int r11 = r3 >> 12
            r11 = r11 & 112(0x70, float:1.57E-43)
            androidx.compose.runtime.State r2 = r1.shadowElevation$material3_release(r2, r9, r11)
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.unit.Dp r2 = (androidx.compose.ui.unit.Dp) r2
            float r22 = r2.m6313unboximpl()
            androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2 r2 = new androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$2
            r2.<init>(r7, r10)
            r11 = 54
            r30 = r0
            r0 = 1249316354(0x4a770e02, float:4047744.5)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r15, r2, r9, r11)
            r25 = r0
            kotlin.jvm.functions.Function2 r25 = (kotlin.jvm.functions.Function2) r25
            r0 = r3 & 14
            int r2 = r3 << 3
            r3 = r2 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r2
            r0 = r0 | r3
            r3 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r3
            r27 = r0 | r2
            r28 = 6
            r29 = 260(0x104, float:3.64E-43)
            r15 = 0
            r23 = 0
            r13 = r31
            r16 = r4
            r17 = r5
            r19 = r7
            r26 = r9
            androidx.compose.material3.SurfaceKt.m2226Surfaceo_FOJdg(r13, r14, r15, r16, r17, r19, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L267
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L267:
            r11 = r32
            r3 = r4
            r4 = r5
            r6 = r7
            r2 = r30
            r8 = r1
        L26f:
            androidx.compose.runtime.ScopeUpdateScope r13 = r9.endRestartGroup()
            if (r13 == 0) goto L289
            androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3 r14 = new androidx.compose.material3.FloatingActionButtonKt$FloatingActionButton$3
            r0 = r14
            r1 = r31
            r9 = r11
            r10 = r40
            r11 = r42
            r12 = r43
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L289:
            return
    }

    /* renamed from: LargeFloatingActionButton-X-z6DiA  reason: not valid java name */
    public static final void m1806LargeFloatingActionButtonXz6DiA(kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.graphics.Shape r28, long r29, long r31, androidx.compose.material3.FloatingActionButtonElevation r33, androidx.compose.foundation.interaction.MutableInteractionSource r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r11 = r37
            r12 = r38
            r0 = -1650866856(0xffffffff9d99c558, float:-4.070281E-21)
            r1 = r36
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(LargeFloatingActionButton)P(6,5,7,0:c#ui.graphics.Color,2:c#ui.graphics.Color,3,4)226@10910L10,227@10979L14,228@11021L31,229@11130L11,233@11245L455:FloatingActionButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1b
            r1 = r11 | 6
            r10 = r26
            goto L2d
        L1b:
            r1 = r11 & 6
            r10 = r26
            if (r1 != 0) goto L2c
            boolean r1 = r9.changedInstance(r10)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r11
            goto L2d
        L2c:
            r1 = r11
        L2d:
            r2 = r12 & 2
            if (r2 == 0) goto L34
            r1 = r1 | 48
            goto L47
        L34:
            r3 = r11 & 48
            if (r3 != 0) goto L47
            r3 = r27
            boolean r4 = r9.changed(r3)
            if (r4 == 0) goto L43
            r4 = 32
            goto L45
        L43:
            r4 = 16
        L45:
            r1 = r1 | r4
            goto L49
        L47:
            r3 = r27
        L49:
            r4 = r11 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L62
            r4 = r12 & 4
            if (r4 != 0) goto L5c
            r4 = r28
            boolean r5 = r9.changed(r4)
            if (r5 == 0) goto L5e
            r5 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r4 = r28
        L5e:
            r5 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r5
            goto L64
        L62:
            r4 = r28
        L64:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7d
            r5 = r12 & 8
            if (r5 != 0) goto L77
            r5 = r29
            boolean r7 = r9.changed(r5)
            if (r7 == 0) goto L79
            r7 = 2048(0x800, float:2.87E-42)
            goto L7b
        L77:
            r5 = r29
        L79:
            r7 = 1024(0x400, float:1.435E-42)
        L7b:
            r1 = r1 | r7
            goto L7f
        L7d:
            r5 = r29
        L7f:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L98
            r7 = r12 & 16
            if (r7 != 0) goto L92
            r7 = r31
            boolean r13 = r9.changed(r7)
            if (r13 == 0) goto L94
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L92:
            r7 = r31
        L94:
            r13 = 8192(0x2000, float:1.148E-41)
        L96:
            r1 = r1 | r13
            goto L9a
        L98:
            r7 = r31
        L9a:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r11
            if (r13 != 0) goto Lb4
            r13 = r12 & 32
            if (r13 != 0) goto Lae
            r13 = r33
            boolean r14 = r9.changed(r13)
            if (r14 == 0) goto Lb0
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lae:
            r13 = r33
        Lb0:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r1 = r1 | r14
            goto Lb6
        Lb4:
            r13 = r33
        Lb6:
            r14 = r12 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lbe
            r1 = r1 | r15
            goto Ld1
        Lbe:
            r15 = r15 & r11
            if (r15 != 0) goto Ld1
            r15 = r34
            boolean r16 = r9.changed(r15)
            if (r16 == 0) goto Lcc
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lce
        Lcc:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lce:
            r1 = r1 | r16
            goto Ld3
        Ld1:
            r15 = r34
        Ld3:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ldc
            r1 = r1 | r17
            goto Lf0
        Ldc:
            r0 = r11 & r17
            if (r0 != 0) goto Lf0
            r0 = r35
            boolean r17 = r9.changedInstance(r0)
            if (r17 == 0) goto Leb
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Leb:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r1 = r1 | r17
            goto Lf2
        Lf0:
            r0 = r35
        Lf2:
            r17 = 4793491(0x492493, float:6.717112E-39)
            r0 = r1 & r17
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L10e
            boolean r0 = r9.getSkipping()
            if (r0 != 0) goto L103
            goto L10e
        L103:
            r9.skipToGroupEnd()
            r2 = r27
            r3 = r4
            r4 = r5
            r6 = r7
            r8 = r13
            goto L212
        L10e:
            r9.startDefaults()
            r0 = r11 & 1
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L143
            boolean r0 = r9.getDefaultsInvalid()
            if (r0 == 0) goto L122
            goto L143
        L122:
            r9.skipToGroupEnd()
            r0 = r12 & 4
            if (r0 == 0) goto L12b
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L12b:
            r0 = r12 & 8
            if (r0 == 0) goto L131
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L131:
            r0 = r12 & 16
            if (r0 == 0) goto L136
            r1 = r1 & r3
        L136:
            r0 = r12 & 32
            if (r0 == 0) goto L13c
            r1 = r1 & r17
        L13c:
            r0 = r27
            r3 = r1
            r1 = r13
            r2 = r15
            goto L1b2
        L143:
            if (r2 == 0) goto L14a
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L14c
        L14a:
            r0 = r27
        L14c:
            r2 = r12 & 4
            r3 = 6
            if (r2 == 0) goto L15c
            androidx.compose.material3.FloatingActionButtonDefaults r2 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getLargeShape(r9, r3)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            r18 = r2
            goto L15e
        L15c:
            r18 = r4
        L15e:
            r2 = r12 & 8
            if (r2 == 0) goto L16b
            androidx.compose.material3.FloatingActionButtonDefaults r2 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            long r2 = r2.getContainerColor(r9, r3)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
            r5 = r2
        L16b:
            r2 = r12 & 16
            if (r2 == 0) goto L180
            int r2 = r1 >> 9
            r2 = r2 & 14
            long r2 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r9, r2)
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            r1 = r1 & r4
            r21 = r1
            r19 = r2
            goto L184
        L180:
            r21 = r1
            r19 = r7
        L184:
            r1 = r12 & 32
            if (r1 == 0) goto L19f
            androidx.compose.material3.FloatingActionButtonDefaults r1 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            r7 = 24576(0x6000, float:3.4438E-41)
            r8 = 15
            r2 = 0
            r3 = 0
            r4 = 0
            r13 = 0
            r22 = r5
            r5 = r13
            r6 = r9
            androidx.compose.material3.FloatingActionButtonElevation r1 = r1.m1797elevationxZ9QkE(r2, r3, r4, r5, r6, r7, r8)
            r2 = r21 & r17
            r13 = r1
            r1 = r2
            goto L1a3
        L19f:
            r22 = r5
            r1 = r21
        L1a3:
            if (r14 == 0) goto L1a9
            r2 = 0
            r3 = r1
            r1 = r13
            goto L1ac
        L1a9:
            r3 = r1
            r1 = r13
            r2 = r15
        L1ac:
            r4 = r18
            r7 = r19
            r5 = r22
        L1b2:
            r9.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1c4
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.LargeFloatingActionButton (FloatingActionButton.kt:232)"
            r15 = -1650866856(0xffffffff9d99c558, float:-4.070281E-21)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r3, r13, r14)
        L1c4:
            androidx.compose.material3.tokens.FabPrimaryLargeTokens r13 = androidx.compose.material3.tokens.FabPrimaryLargeTokens.INSTANCE
            float r13 = r13.m2871getContainerWidthD9Ej5fM()
            androidx.compose.material3.tokens.FabPrimaryLargeTokens r14 = androidx.compose.material3.tokens.FabPrimaryLargeTokens.INSTANCE
            float r14 = r14.m2870getContainerHeightD9Ej5fM()
            r15 = 12
            r16 = 0
            r17 = 0
            r18 = 0
            r27 = r0
            r28 = r13
            r29 = r14
            r30 = r17
            r31 = r18
            r32 = r15
            r33 = r16
            androidx.compose.ui.Modifier r14 = androidx.compose.foundation.layout.SizeKt.m730sizeInqDBjuR0$default(r27, r28, r29, r30, r31, r32, r33)
            r13 = 33554318(0x1ffff8e, float:9.403891E-38)
            r24 = r3 & r13
            r25 = 0
            r13 = r26
            r15 = r4
            r16 = r5
            r18 = r7
            r20 = r1
            r21 = r2
            r22 = r35
            r23 = r9
            m1805FloatingActionButtonXz6DiA(r13, r14, r15, r16, r18, r20, r21, r22, r23, r24, r25)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L20c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L20c:
            r15 = r2
            r3 = r4
            r4 = r5
            r6 = r7
            r2 = r0
            r8 = r1
        L212:
            androidx.compose.runtime.ScopeUpdateScope r13 = r9.endRestartGroup()
            if (r13 == 0) goto L22c
            androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1 r14 = new androidx.compose.material3.FloatingActionButtonKt$LargeFloatingActionButton$1
            r0 = r14
            r1 = r26
            r9 = r15
            r10 = r35
            r11 = r37
            r12 = r38
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L22c:
            return
    }

    /* renamed from: SmallFloatingActionButton-X-z6DiA  reason: not valid java name */
    public static final void m1807SmallFloatingActionButtonXz6DiA(kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.ui.Modifier r27, androidx.compose.ui.graphics.Shape r28, long r29, long r31, androidx.compose.material3.FloatingActionButtonElevation r33, androidx.compose.foundation.interaction.MutableInteractionSource r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r11 = r37
            r12 = r38
            r0 = 1444748300(0x561d1c0c, float:4.3185946E13)
            r1 = r36
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SmallFloatingActionButton)P(6,5,7,0:c#ui.graphics.Color,2:c#ui.graphics.Color,3,4)170@8224L10,171@8293L14,172@8335L31,173@8444L11,177@8559L455:FloatingActionButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1b
            r1 = r11 | 6
            r10 = r26
            goto L2d
        L1b:
            r1 = r11 & 6
            r10 = r26
            if (r1 != 0) goto L2c
            boolean r1 = r9.changedInstance(r10)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r11
            goto L2d
        L2c:
            r1 = r11
        L2d:
            r2 = r12 & 2
            if (r2 == 0) goto L34
            r1 = r1 | 48
            goto L47
        L34:
            r3 = r11 & 48
            if (r3 != 0) goto L47
            r3 = r27
            boolean r4 = r9.changed(r3)
            if (r4 == 0) goto L43
            r4 = 32
            goto L45
        L43:
            r4 = 16
        L45:
            r1 = r1 | r4
            goto L49
        L47:
            r3 = r27
        L49:
            r4 = r11 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L62
            r4 = r12 & 4
            if (r4 != 0) goto L5c
            r4 = r28
            boolean r5 = r9.changed(r4)
            if (r5 == 0) goto L5e
            r5 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r4 = r28
        L5e:
            r5 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r5
            goto L64
        L62:
            r4 = r28
        L64:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7d
            r5 = r12 & 8
            if (r5 != 0) goto L77
            r5 = r29
            boolean r7 = r9.changed(r5)
            if (r7 == 0) goto L79
            r7 = 2048(0x800, float:2.87E-42)
            goto L7b
        L77:
            r5 = r29
        L79:
            r7 = 1024(0x400, float:1.435E-42)
        L7b:
            r1 = r1 | r7
            goto L7f
        L7d:
            r5 = r29
        L7f:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L98
            r7 = r12 & 16
            if (r7 != 0) goto L92
            r7 = r31
            boolean r13 = r9.changed(r7)
            if (r13 == 0) goto L94
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L92:
            r7 = r31
        L94:
            r13 = 8192(0x2000, float:1.148E-41)
        L96:
            r1 = r1 | r13
            goto L9a
        L98:
            r7 = r31
        L9a:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r11
            if (r13 != 0) goto Lb4
            r13 = r12 & 32
            if (r13 != 0) goto Lae
            r13 = r33
            boolean r14 = r9.changed(r13)
            if (r14 == 0) goto Lb0
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lae:
            r13 = r33
        Lb0:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r1 = r1 | r14
            goto Lb6
        Lb4:
            r13 = r33
        Lb6:
            r14 = r12 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lbe
            r1 = r1 | r15
            goto Ld1
        Lbe:
            r15 = r15 & r11
            if (r15 != 0) goto Ld1
            r15 = r34
            boolean r16 = r9.changed(r15)
            if (r16 == 0) goto Lcc
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lce
        Lcc:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lce:
            r1 = r1 | r16
            goto Ld3
        Ld1:
            r15 = r34
        Ld3:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Ldc
            r1 = r1 | r17
            goto Lf0
        Ldc:
            r0 = r11 & r17
            if (r0 != 0) goto Lf0
            r0 = r35
            boolean r17 = r9.changedInstance(r0)
            if (r17 == 0) goto Leb
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Leb:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r1 = r1 | r17
            goto Lf2
        Lf0:
            r0 = r35
        Lf2:
            r17 = 4793491(0x492493, float:6.717112E-39)
            r0 = r1 & r17
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L10e
            boolean r0 = r9.getSkipping()
            if (r0 != 0) goto L103
            goto L10e
        L103:
            r9.skipToGroupEnd()
            r2 = r27
            r3 = r4
            r4 = r5
            r6 = r7
            r8 = r13
            goto L212
        L10e:
            r9.startDefaults()
            r0 = r11 & 1
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L143
            boolean r0 = r9.getDefaultsInvalid()
            if (r0 == 0) goto L122
            goto L143
        L122:
            r9.skipToGroupEnd()
            r0 = r12 & 4
            if (r0 == 0) goto L12b
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
        L12b:
            r0 = r12 & 8
            if (r0 == 0) goto L131
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L131:
            r0 = r12 & 16
            if (r0 == 0) goto L136
            r1 = r1 & r3
        L136:
            r0 = r12 & 32
            if (r0 == 0) goto L13c
            r1 = r1 & r17
        L13c:
            r0 = r27
            r3 = r1
            r1 = r13
            r2 = r15
            goto L1b2
        L143:
            if (r2 == 0) goto L14a
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L14c
        L14a:
            r0 = r27
        L14c:
            r2 = r12 & 4
            r3 = 6
            if (r2 == 0) goto L15c
            androidx.compose.material3.FloatingActionButtonDefaults r2 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getSmallShape(r9, r3)
            r1 = r1 & (-897(0xfffffffffffffc7f, float:NaN))
            r18 = r2
            goto L15e
        L15c:
            r18 = r4
        L15e:
            r2 = r12 & 8
            if (r2 == 0) goto L16b
            androidx.compose.material3.FloatingActionButtonDefaults r2 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            long r2 = r2.getContainerColor(r9, r3)
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
            r5 = r2
        L16b:
            r2 = r12 & 16
            if (r2 == 0) goto L180
            int r2 = r1 >> 9
            r2 = r2 & 14
            long r2 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r9, r2)
            r4 = -57345(0xffffffffffff1fff, float:NaN)
            r1 = r1 & r4
            r21 = r1
            r19 = r2
            goto L184
        L180:
            r21 = r1
            r19 = r7
        L184:
            r1 = r12 & 32
            if (r1 == 0) goto L19f
            androidx.compose.material3.FloatingActionButtonDefaults r1 = androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE
            r7 = 24576(0x6000, float:3.4438E-41)
            r8 = 15
            r2 = 0
            r3 = 0
            r4 = 0
            r13 = 0
            r22 = r5
            r5 = r13
            r6 = r9
            androidx.compose.material3.FloatingActionButtonElevation r1 = r1.m1797elevationxZ9QkE(r2, r3, r4, r5, r6, r7, r8)
            r2 = r21 & r17
            r13 = r1
            r1 = r2
            goto L1a3
        L19f:
            r22 = r5
            r1 = r21
        L1a3:
            if (r14 == 0) goto L1a9
            r2 = 0
            r3 = r1
            r1 = r13
            goto L1ac
        L1a9:
            r3 = r1
            r1 = r13
            r2 = r15
        L1ac:
            r4 = r18
            r7 = r19
            r5 = r22
        L1b2:
            r9.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1c4
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.SmallFloatingActionButton (FloatingActionButton.kt:176)"
            r15 = 1444748300(0x561d1c0c, float:4.3185946E13)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r3, r13, r14)
        L1c4:
            androidx.compose.material3.tokens.FabPrimarySmallTokens r13 = androidx.compose.material3.tokens.FabPrimarySmallTokens.INSTANCE
            float r13 = r13.m2882getContainerWidthD9Ej5fM()
            androidx.compose.material3.tokens.FabPrimarySmallTokens r14 = androidx.compose.material3.tokens.FabPrimarySmallTokens.INSTANCE
            float r14 = r14.m2881getContainerHeightD9Ej5fM()
            r15 = 12
            r16 = 0
            r17 = 0
            r18 = 0
            r27 = r0
            r28 = r13
            r29 = r14
            r30 = r17
            r31 = r18
            r32 = r15
            r33 = r16
            androidx.compose.ui.Modifier r14 = androidx.compose.foundation.layout.SizeKt.m730sizeInqDBjuR0$default(r27, r28, r29, r30, r31, r32, r33)
            r13 = 33554318(0x1ffff8e, float:9.403891E-38)
            r24 = r3 & r13
            r25 = 0
            r13 = r26
            r15 = r4
            r16 = r5
            r18 = r7
            r20 = r1
            r21 = r2
            r22 = r35
            r23 = r9
            m1805FloatingActionButtonXz6DiA(r13, r14, r15, r16, r18, r20, r21, r22, r23, r24, r25)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L20c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L20c:
            r15 = r2
            r3 = r4
            r4 = r5
            r6 = r7
            r2 = r0
            r8 = r1
        L212:
            androidx.compose.runtime.ScopeUpdateScope r13 = r9.endRestartGroup()
            if (r13 == 0) goto L22c
            androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1 r14 = new androidx.compose.material3.FloatingActionButtonKt$SmallFloatingActionButton$1
            r0 = r14
            r1 = r26
            r9 = r15
            r10 = r35
            r11 = r37
            r12 = r38
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L22c:
            return
    }

    public static final /* synthetic */ androidx.compose.animation.ExitTransition access$getExtendedFabCollapseAnimation$p() {
            androidx.compose.animation.ExitTransition r0 = androidx.compose.material3.FloatingActionButtonKt.ExtendedFabCollapseAnimation
            return r0
    }

    public static final /* synthetic */ float access$getExtendedFabEndIconPadding$p() {
            float r0 = androidx.compose.material3.FloatingActionButtonKt.ExtendedFabEndIconPadding
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.EnterTransition access$getExtendedFabExpandAnimation$p() {
            androidx.compose.animation.EnterTransition r0 = androidx.compose.material3.FloatingActionButtonKt.ExtendedFabExpandAnimation
            return r0
    }

    public static final /* synthetic */ float access$getExtendedFabMinimumWidth$p() {
            float r0 = androidx.compose.material3.FloatingActionButtonKt.ExtendedFabMinimumWidth
            return r0
    }

    public static final /* synthetic */ float access$getExtendedFabStartIconPadding$p() {
            float r0 = androidx.compose.material3.FloatingActionButtonKt.ExtendedFabStartIconPadding
            return r0
    }

    public static final /* synthetic */ float access$getExtendedFabTextPadding$p() {
            float r0 = androidx.compose.material3.FloatingActionButtonKt.ExtendedFabTextPadding
            return r0
    }
}
