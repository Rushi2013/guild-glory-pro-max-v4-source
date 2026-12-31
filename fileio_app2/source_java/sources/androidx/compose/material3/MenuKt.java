package androidx.compose.material3;
/* compiled from: Menu.kt */
@kotlin.Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0086\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010&2\u001c\u0010'\u001a\u0018\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00140(¢\u0006\u0002\b*¢\u0006\u0002\b+H\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a\u0082\u0001\u0010.\u001a\u00020\u00142\u0011\u0010/\u001a\r\u0012\u0004\u0012\u00020\u001400¢\u0006\u0002\b*2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u0014002\u0006\u0010\u0015\u001a\u00020\u00162\u0013\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u000100¢\u0006\u0002\b*2\u0013\u00103\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u000100¢\u0006\u0002\b*2\u0006\u00104\u001a\u00020\u00192\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0001¢\u0006\u0002\u0010;\u001a\u001d\u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020>H\u0000¢\u0006\u0002\u0010@\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0010\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0016\u0010\b\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\t\u0010\n\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u0016\u0010\u0010\u001a\u00020\u0004X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0005\u001a\u0004\b\u0011\u0010\n\"\u000e\u0010\u0012\u001a\u00020\u000eX\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A²\u0006\n\u0010B\u001a\u00020\u0001X\u008a\u0084\u0002²\u0006\n\u0010C\u001a\u00020\u0001X\u008a\u0084\u0002"}, d2 = {"ClosedAlphaTarget", "", "ClosedScaleTarget", "DropdownMenuItemDefaultMaxWidth", "Landroidx/compose/ui/unit/Dp;", "F", "DropdownMenuItemDefaultMinWidth", "DropdownMenuItemHorizontalPadding", "DropdownMenuVerticalPadding", "getDropdownMenuVerticalPadding", "()F", "ExpandedAlphaTarget", "ExpandedScaleTarget", "InTransitionDuration", "", "MenuListItemContainerHeight", "MenuVerticalMargin", "getMenuVerticalMargin", "OutTransitionDuration", "DropdownMenuContent", "", "modifier", "Landroidx/compose/ui/Modifier;", "expandedState", "Landroidx/compose/animation/core/MutableTransitionState;", "", "transformOriginState", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/graphics/TransformOrigin;", "scrollState", "Landroidx/compose/foundation/ScrollState;", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "tonalElevation", "shadowElevation", "border", "Landroidx/compose/foundation/BorderStroke;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "DropdownMenuContent-Qj0Zi0g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/MutableTransitionState;Landroidx/compose/runtime/MutableState;Landroidx/compose/foundation/ScrollState;Landroidx/compose/ui/graphics/Shape;JFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "DropdownMenuItemContent", "text", "Lkotlin/Function0;", "onClick", "leadingIcon", "trailingIcon", "enabled", "colors", "Landroidx/compose/material3/MenuItemColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/MenuItemColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;I)V", "calculateTransformOrigin", "anchorBounds", "Landroidx/compose/ui/unit/IntRect;", "menuBounds", "(Landroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/unit/IntRect;)J", "material3_release", "scale", "alpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MenuKt {
    public static final float ClosedAlphaTarget = 0.0f;
    public static final float ClosedScaleTarget = 0.8f;
    private static final float DropdownMenuItemDefaultMaxWidth = 0.0f;
    private static final float DropdownMenuItemDefaultMinWidth = 0.0f;
    private static final float DropdownMenuItemHorizontalPadding = 0.0f;
    private static final float DropdownMenuVerticalPadding = 0.0f;
    public static final float ExpandedAlphaTarget = 1.0f;
    public static final float ExpandedScaleTarget = 1.0f;
    public static final int InTransitionDuration = 120;
    private static final float MenuListItemContainerHeight = 0.0f;
    private static final float MenuVerticalMargin = 0.0f;
    public static final int OutTransitionDuration = 75;

    static {
            r0 = 48
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.MenuKt.MenuVerticalMargin = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.MenuKt.MenuListItemContainerHeight = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.MenuKt.DropdownMenuItemHorizontalPadding = r0
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.MenuKt.DropdownMenuVerticalPadding = r0
            r0 = 112(0x70, float:1.57E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.MenuKt.DropdownMenuItemDefaultMinWidth = r0
            r0 = 280(0x118, float:3.92E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.MenuKt.DropdownMenuItemDefaultMaxWidth = r0
            return
    }

    /* renamed from: DropdownMenuContent-Qj0Zi0g  reason: not valid java name */
    public static final void m1921DropdownMenuContentQj0Zi0g(androidx.compose.ui.Modifier r27, androidx.compose.animation.core.MutableTransitionState<java.lang.Boolean> r28, androidx.compose.runtime.MutableState<androidx.compose.ui.graphics.TransformOrigin> r29, androidx.compose.foundation.ScrollState r30, androidx.compose.ui.graphics.Shape r31, long r32, float r34, float r35, androidx.compose.foundation.BorderStroke r36, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, int r39) {
            r1 = r27
            r8 = r28
            r9 = r30
            r11 = r37
            r12 = r39
            r0 = -151448888(0xfffffffff6f912c8, float:-2.525904E33)
            r2 = r38
            androidx.compose.runtime.Composer r10 = r2.startRestartGroup(r0)
            java.lang.String r2 = "C(DropdownMenuContent)P(4,3,9,5,7,1:c#ui.graphics.Color,8:c#ui.unit.Dp,6:c#ui.unit.Dp)376@17481L47,379@17566L531,394@18135L460,408@18640L7,411@18715L587,428@19474L276,409@18652L1098:Menu.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            r2 = r12 & 6
            if (r2 != 0) goto L27
            boolean r2 = r10.changed(r1)
            if (r2 == 0) goto L24
            r2 = 4
            goto L25
        L24:
            r2 = 2
        L25:
            r2 = r2 | r12
            goto L28
        L27:
            r2 = r12
        L28:
            r3 = r12 & 48
            if (r3 != 0) goto L41
            r3 = r12 & 64
            if (r3 != 0) goto L35
            boolean r3 = r10.changed(r8)
            goto L39
        L35:
            boolean r3 = r10.changedInstance(r8)
        L39:
            if (r3 == 0) goto L3e
            r3 = 32
            goto L40
        L3e:
            r3 = 16
        L40:
            r2 = r2 | r3
        L41:
            r3 = r12 & 384(0x180, float:5.38E-43)
            r7 = r29
            if (r3 != 0) goto L53
            boolean r3 = r10.changed(r7)
            if (r3 == 0) goto L50
            r3 = 256(0x100, float:3.59E-43)
            goto L52
        L50:
            r3 = 128(0x80, float:1.8E-43)
        L52:
            r2 = r2 | r3
        L53:
            r3 = r12 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L63
            boolean r3 = r10.changed(r9)
            if (r3 == 0) goto L60
            r3 = 2048(0x800, float:2.87E-42)
            goto L62
        L60:
            r3 = 1024(0x400, float:1.435E-42)
        L62:
            r2 = r2 | r3
        L63:
            r3 = r12 & 24576(0x6000, float:3.4438E-41)
            r6 = r31
            if (r3 != 0) goto L75
            boolean r3 = r10.changed(r6)
            if (r3 == 0) goto L72
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r3 = 8192(0x2000, float:1.148E-41)
        L74:
            r2 = r2 | r3
        L75:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r12
            r14 = r32
            if (r3 != 0) goto L88
            boolean r3 = r10.changed(r14)
            if (r3 == 0) goto L85
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L87
        L85:
            r3 = 65536(0x10000, float:9.1835E-41)
        L87:
            r2 = r2 | r3
        L88:
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 & r12
            if (r3 != 0) goto L9c
            r3 = r34
            boolean r13 = r10.changed(r3)
            if (r13 == 0) goto L98
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L9a
        L98:
            r13 = 524288(0x80000, float:7.34684E-40)
        L9a:
            r2 = r2 | r13
            goto L9e
        L9c:
            r3 = r34
        L9e:
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r12 & r21
            if (r13 != 0) goto Lb4
            r13 = r35
            boolean r16 = r10.changed(r13)
            if (r16 == 0) goto Laf
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb1
        Laf:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lb1:
            r2 = r2 | r16
            goto Lb6
        Lb4:
            r13 = r35
        Lb6:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r12 & r16
            r5 = r36
            if (r16 != 0) goto Lcb
            boolean r16 = r10.changed(r5)
            if (r16 == 0) goto Lc7
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc9
        Lc7:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lc9:
            r2 = r2 | r16
        Lcb:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r12 & r16
            if (r16 != 0) goto Lde
            boolean r16 = r10.changedInstance(r11)
            if (r16 == 0) goto Lda
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ldc
        Lda:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        Ldc:
            r2 = r2 | r16
        Lde:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r4 = r2 & r16
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r4 != r0) goto Lf5
            boolean r0 = r10.getSkipping()
            if (r0 != 0) goto Lef
            goto Lf5
        Lef:
            r10.skipToGroupEnd()
            r2 = r1
            goto L32f
        Lf5:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r4 = -1
            if (r0 == 0) goto L104
            java.lang.String r0 = "androidx.compose.material3.DropdownMenuContent (Menu.kt:374)"
            r3 = -151448888(0xfffffffff6f912c8, float:-2.525904E33)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r2, r4, r0)
        L104:
            int r0 = androidx.compose.animation.core.MutableTransitionState.$stable
            r0 = r0 | 48
            int r3 = r2 >> 3
            r3 = r3 & 14
            r0 = r0 | r3
            java.lang.String r3 = "DropDownMenu"
            r4 = 0
            androidx.compose.animation.core.Transition r0 = androidx.compose.animation.core.TransitionKt.updateTransition(r8, r3, r10, r0, r4)
            androidx.compose.material3.MenuKt$DropdownMenuContent$scale$2 r3 = androidx.compose.material3.MenuKt$DropdownMenuContent$scale$2.INSTANCE
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r4 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            java.lang.String r5 = "CC(animateFloat)P(2)1966@80444L78:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r4, r5)
            kotlin.jvm.internal.FloatCompanionObject r16 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r17 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r16)
            r4 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r6 = "CC(animateValue)P(3,2)1883@77007L32,1884@77062L31,1885@77118L23,1887@77154L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r4, r6)
            java.lang.Object r16 = r0.getCurrentState()
            java.lang.Boolean r16 = (java.lang.Boolean) r16
            boolean r16 = r16.booleanValue()
            r4 = 2139028452(0x7f7efbe4, float:3.389318E38)
            r10.startReplaceGroup(r4)
            java.lang.String r4 = "C:Menu.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r4)
            boolean r19 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r7 = "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:390)"
            if (r19 == 0) goto L153
            r12 = 2139028452(0x7f7efbe4, float:3.389318E38)
            r13 = -1
            r14 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r14, r13, r7)
        L153:
            r26 = 1065353216(0x3f800000, float:1.0)
            if (r16 == 0) goto L15a
            r13 = r26
            goto L15d
        L15a:
            r13 = 1061997773(0x3f4ccccd, float:0.8)
        L15d:
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L166
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L166:
            r10.endReplaceGroup()
            java.lang.Float r14 = java.lang.Float.valueOf(r13)
            java.lang.Object r13 = r0.getTargetState()
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            r15 = 2139028452(0x7f7efbe4, float:3.389318E38)
            r10.startReplaceGroup(r15)
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r4)
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L18b
            r1 = 0
            r12 = -1
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r1, r12, r7)
        L18b:
            if (r13 == 0) goto L190
            r12 = r26
            goto L193
        L190:
            r12 = 1061997773(0x3f4ccccd, float:0.8)
        L193:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L19c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L19c:
            r10.endReplaceGroup()
            java.lang.Float r15 = java.lang.Float.valueOf(r12)
            androidx.compose.animation.core.Transition$Segment r1 = r0.getSegment()
            r7 = 0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            java.lang.Object r1 = r3.invoke(r1, r10, r12)
            r16 = r1
            androidx.compose.animation.core.FiniteAnimationSpec r16 = (androidx.compose.animation.core.FiniteAnimationSpec) r16
            java.lang.String r18 = "FloatAnimation"
            r1 = 0
            r13 = r0
            r19 = r10
            r20 = r1
            androidx.compose.runtime.State r7 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r13, r14, r15, r16, r17, r18, r19, r20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.material3.MenuKt$DropdownMenuContent$alpha$2 r3 = androidx.compose.material3.MenuKt$DropdownMenuContent$alpha$2.INSTANCE
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r12 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r12, r5)
            kotlin.jvm.internal.FloatCompanionObject r5 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r17 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r5)
            r5 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r5, r6)
            java.lang.Object r5 = r0.getCurrentState()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r6 = -249413128(0xfffffffff12241f8, float:-8.034612E29)
            r10.startReplaceGroup(r6)
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r4)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r13 = "androidx.compose.material3.DropdownMenuContent.<anonymous> (Menu.kt:405)"
            if (r12 == 0) goto L1fc
            r12 = -1
            r14 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r14, r12, r13)
        L1fc:
            r12 = 0
            if (r5 == 0) goto L202
            r5 = r26
            goto L203
        L202:
            r5 = r12
        L203:
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L20c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L20c:
            r10.endReplaceGroup()
            java.lang.Float r14 = java.lang.Float.valueOf(r5)
            java.lang.Object r5 = r0.getTargetState()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r10.startReplaceGroup(r6)
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r4)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L22e
            r4 = -1
            r15 = 0
            androidx.compose.runtime.ComposerKt.traceEventStart(r6, r15, r4, r13)
        L22e:
            if (r5 == 0) goto L231
            goto L233
        L231:
            r26 = r12
        L233:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L23c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L23c:
            r10.endReplaceGroup()
            java.lang.Float r15 = java.lang.Float.valueOf(r26)
            androidx.compose.animation.core.Transition$Segment r4 = r0.getSegment()
            r5 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Object r3 = r3.invoke(r4, r10, r6)
            r16 = r3
            androidx.compose.animation.core.FiniteAnimationSpec r16 = (androidx.compose.animation.core.FiniteAnimationSpec) r16
            java.lang.String r18 = "FloatAnimation"
            r13 = r0
            r19 = r10
            r20 = r1
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r13, r14, r15, r16, r17, r18, r19, r20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.InspectionModeKt.getLocalInspectionMode()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r4)
            java.lang.Object r1 = r10.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r3 = r1.booleanValue()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r4 = 526637745(0x1f63dab1, float:4.8250017E-20)
            java.lang.String r6 = "CC(remember):Menu.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r4, r6)
            boolean r4 = r10.changed(r3)
            boolean r6 = r10.changed(r7)
            r4 = r4 | r6
            r6 = r2 & 112(0x70, float:1.57E-43)
            r14 = 1
            r12 = 32
            if (r6 == r12) goto L2a9
            r6 = r2 & 64
            if (r6 == 0) goto L2a7
            boolean r6 = r10.changedInstance(r8)
            if (r6 == 0) goto L2a7
            goto L2a9
        L2a7:
            r6 = r5
            goto L2aa
        L2a9:
            r6 = r14
        L2aa:
            r4 = r4 | r6
            boolean r6 = r10.changed(r0)
            r4 = r4 | r6
            r6 = r2 & 896(0x380, float:1.256E-42)
            r12 = 256(0x100, float:3.59E-43)
            if (r6 != r12) goto L2b7
            r5 = r14
        L2b7:
            r4 = r4 | r5
            java.lang.Object r5 = r10.rememberedValue()
            if (r4 != 0) goto L2c9
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L2c7
            goto L2c9
        L2c7:
            r13 = r2
            goto L2dc
        L2c9:
            androidx.compose.material3.MenuKt$DropdownMenuContent$1$1 r12 = new androidx.compose.material3.MenuKt$DropdownMenuContent$1$1
            r13 = r2
            r2 = r12
            r4 = r28
            r5 = r29
            r6 = r7
            r7 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            r5 = r12
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r10.updateRememberedValue(r5)
        L2dc:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r1, r5)
            androidx.compose.material3.MenuKt$DropdownMenuContent$2 r1 = new androidx.compose.material3.MenuKt$DropdownMenuContent$2
            r2 = r27
            r1.<init>(r2, r9, r11)
            r3 = 54
            r4 = 1573559053(0x5dca9b0d, float:1.8249096E18)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r14, r1, r10, r3)
            r22 = r1
            kotlin.jvm.functions.Function2 r22 = (kotlin.jvm.functions.Function2) r22
            int r1 = r13 >> 9
            r3 = r1 & 112(0x70, float:1.57E-43)
            r3 = r3 | r21
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | r3
            int r3 = r13 >> 6
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r3
            r1 = r1 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r3
            r1 = r1 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r4
            r24 = r1 | r3
            r25 = 8
            r17 = 0
            r13 = r0
            r14 = r31
            r15 = r32
            r19 = r34
            r20 = r35
            r21 = r36
            r23 = r10
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r13, r14, r15, r17, r19, r20, r21, r22, r23, r24, r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L32f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L32f:
            androidx.compose.runtime.ScopeUpdateScope r13 = r10.endRestartGroup()
            if (r13 == 0) goto L356
            androidx.compose.material3.MenuKt$DropdownMenuContent$3 r14 = new androidx.compose.material3.MenuKt$DropdownMenuContent$3
            r0 = r14
            r1 = r27
            r2 = r28
            r3 = r29
            r4 = r30
            r5 = r31
            r6 = r32
            r8 = r34
            r9 = r35
            r10 = r36
            r11 = r37
            r12 = r39
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L356:
            return
    }

    private static final float DropdownMenuContent_Qj0Zi0g$lambda$1(androidx.compose.runtime.State<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    private static final float DropdownMenuContent_Qj0Zi0g$lambda$3(androidx.compose.runtime.State<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    public static final void DropdownMenuItemContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.ui.Modifier r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, boolean r30, androidx.compose.material3.MenuItemColors r31, androidx.compose.foundation.layout.PaddingValues r32, androidx.compose.foundation.interaction.MutableInteractionSource r33, androidx.compose.runtime.Composer r34, int r35) {
            r8 = r32
            r10 = r35
            r0 = -1564716777(0xffffffffa2bc5117, float:-5.104336E-18)
            r1 = r34
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DropdownMenuItemContent)P(7,6,5,4,8,2)459@20361L36,452@20118L2520:Menu.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r10 & 6
            r15 = r25
            if (r1 != 0) goto L23
            boolean r1 = r9.changedInstance(r15)
            if (r1 == 0) goto L20
            r1 = 4
            goto L21
        L20:
            r1 = 2
        L21:
            r1 = r1 | r10
            goto L24
        L23:
            r1 = r10
        L24:
            r2 = r10 & 48
            r14 = r26
            if (r2 != 0) goto L36
            boolean r2 = r9.changedInstance(r14)
            if (r2 == 0) goto L33
            r2 = 32
            goto L35
        L33:
            r2 = 16
        L35:
            r1 = r1 | r2
        L36:
            r2 = r10 & 384(0x180, float:5.38E-43)
            r13 = r27
            if (r2 != 0) goto L48
            boolean r2 = r9.changed(r13)
            if (r2 == 0) goto L45
            r2 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r2 = 128(0x80, float:1.8E-43)
        L47:
            r1 = r1 | r2
        L48:
            r2 = r10 & 3072(0xc00, float:4.305E-42)
            r12 = r28
            if (r2 != 0) goto L5a
            boolean r2 = r9.changedInstance(r12)
            if (r2 == 0) goto L57
            r2 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r2 = 1024(0x400, float:1.435E-42)
        L59:
            r1 = r1 | r2
        L5a:
            r2 = r10 & 24576(0x6000, float:3.4438E-41)
            r11 = r29
            if (r2 != 0) goto L6c
            boolean r2 = r9.changedInstance(r11)
            if (r2 == 0) goto L69
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r2 = 8192(0x2000, float:1.148E-41)
        L6b:
            r1 = r1 | r2
        L6c:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r10
            r7 = r30
            if (r2 != 0) goto L7f
            boolean r2 = r9.changed(r7)
            if (r2 == 0) goto L7c
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L7e
        L7c:
            r2 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r1 = r1 | r2
        L7f:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r10
            r6 = r31
            if (r2 != 0) goto L92
            boolean r2 = r9.changed(r6)
            if (r2 == 0) goto L8f
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L91
        L8f:
            r2 = 524288(0x80000, float:7.34684E-40)
        L91:
            r1 = r1 | r2
        L92:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 & r10
            if (r2 != 0) goto La3
            boolean r2 = r9.changed(r8)
            if (r2 == 0) goto La0
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto La2
        La0:
            r2 = 4194304(0x400000, float:5.877472E-39)
        La2:
            r1 = r1 | r2
        La3:
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 & r10
            r5 = r33
            if (r2 != 0) goto Lb6
            boolean r2 = r9.changed(r5)
            if (r2 == 0) goto Lb3
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb5
        Lb3:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        Lb5:
            r1 = r1 | r2
        Lb6:
            r2 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r2 & r1
            r3 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r3) goto Lcb
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto Lc6
            goto Lcb
        Lc6:
            r9.skipToGroupEnd()
            goto L210
        Lcb:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto Ld7
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.DropdownMenuItemContent (Menu.kt:451)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        Ld7:
            r0 = 6
            r16 = 6
            r1 = 1
            r2 = 0
            r3 = 0
            r5 = r9
            r6 = r0
            r7 = r16
            androidx.compose.foundation.Indication r18 = androidx.compose.material3.RippleKt.m2087rippleOrFallbackImplementation9IZ8Weo(r1, r2, r3, r5, r6, r7)
            r23 = 24
            r24 = 0
            r20 = 0
            r21 = 0
            r16 = r27
            r17 = r33
            r19 = r30
            r22 = r26
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.ClickableKt.m267clickableO2vRcR0$default(r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r1 = 0
            r2 = 0
            r3 = 1
            androidx.compose.ui.Modifier r16 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r1, r3, r2)
            float r17 = androidx.compose.material3.MenuKt.DropdownMenuItemDefaultMinWidth
            float r19 = androidx.compose.material3.MenuKt.DropdownMenuItemDefaultMaxWidth
            float r18 = androidx.compose.material3.MenuKt.MenuListItemContainerHeight
            r21 = 8
            r22 = 0
            r20 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m730sizeInqDBjuR0$default(r16, r17, r18, r19, r20, r21, r22)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.padding(r0, r8)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            r2 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r4 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r4)
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = r2.getStart()
            r4 = 48
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r2, r1, r9, r4)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r5 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r5)
            r2 = 0
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r9, r2)
            androidx.compose.runtime.CompositionLocalMap r5 = r9.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r9, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r7, r4)
            androidx.compose.runtime.Applier r4 = r9.getApplier()
            boolean r4 = r4 instanceof androidx.compose.runtime.Applier
            if (r4 != 0) goto L15d
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L15d:
            r9.startReusableNode()
            boolean r4 = r9.getInserting()
            if (r4 == 0) goto L16a
            r9.createNode(r6)
            goto L16d
        L16a:
            r9.useNode()
        L16d:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r5, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r5 = r4.getInserting()
            if (r5 != 0) goto L19d
            java.lang.Object r5 = r4.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto L1ab
        L19d:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r4.updateRememberedValue(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.apply(r2, r1)
        L1ab:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r1)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r1 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r16 = r0
            androidx.compose.foundation.layout.RowScope r16 = (androidx.compose.foundation.layout.RowScope) r16
            r0 = 1949444430(0x7432294e, float:5.6461584E31)
            java.lang.String r1 = "C472@20996L10,472@21019L1613,472@20965L1667:Menu.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            androidx.compose.material3.MaterialTheme r0 = androidx.compose.material3.MaterialTheme.INSTANCE
            r1 = 6
            androidx.compose.material3.Typography r0 = r0.getTypography(r9, r1)
            androidx.compose.ui.text.TextStyle r0 = r0.getLabelLarge()
            androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1 r1 = new androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1
            r11 = r1
            r12 = r28
            r13 = r31
            r14 = r30
            r15 = r29
            r17 = r25
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r2 = 54
            r4 = 1065051884(0x3f7b66ec, float:0.9820392)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r3, r1, r9, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r2 = 48
            androidx.compose.material3.TextKt.ProvideTextStyle(r0, r1, r9, r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r9.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L210
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L210:
            androidx.compose.runtime.ScopeUpdateScope r11 = r9.endRestartGroup()
            if (r11 == 0) goto L235
            androidx.compose.material3.MenuKt$DropdownMenuItemContent$2 r12 = new androidx.compose.material3.MenuKt$DropdownMenuItemContent$2
            r0 = r12
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L235:
            return
    }

    public static final /* synthetic */ float access$DropdownMenuContent_Qj0Zi0g$lambda$1(androidx.compose.runtime.State r0) {
            float r0 = DropdownMenuContent_Qj0Zi0g$lambda$1(r0)
            return r0
    }

    public static final /* synthetic */ float access$DropdownMenuContent_Qj0Zi0g$lambda$3(androidx.compose.runtime.State r0) {
            float r0 = DropdownMenuContent_Qj0Zi0g$lambda$3(r0)
            return r0
    }

    public static final /* synthetic */ float access$getDropdownMenuItemHorizontalPadding$p() {
            float r0 = androidx.compose.material3.MenuKt.DropdownMenuItemHorizontalPadding
            return r0
    }

    public static final long calculateTransformOrigin(androidx.compose.ui.unit.IntRect r5, androidx.compose.ui.unit.IntRect r6) {
            int r0 = r6.getLeft()
            int r1 = r5.getRight()
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            if (r0 < r1) goto Lf
        Ld:
            r0 = r3
            goto L49
        Lf:
            int r0 = r6.getRight()
            int r1 = r5.getLeft()
            if (r0 > r1) goto L1b
            r0 = r2
            goto L49
        L1b:
            int r0 = r6.getWidth()
            if (r0 != 0) goto L22
            goto Ld
        L22:
            int r0 = r5.getLeft()
            int r1 = r6.getLeft()
            int r0 = java.lang.Math.max(r0, r1)
            int r1 = r5.getRight()
            int r4 = r6.getRight()
            int r1 = java.lang.Math.min(r1, r4)
            int r0 = r0 + r1
            int r0 = r0 / 2
            int r1 = r6.getLeft()
            int r0 = r0 - r1
            float r0 = (float) r0
            int r1 = r6.getWidth()
            float r1 = (float) r1
            float r0 = r0 / r1
        L49:
            int r1 = r6.getTop()
            int r4 = r5.getBottom()
            if (r1 < r4) goto L55
        L53:
            r2 = r3
            goto L8f
        L55:
            int r1 = r6.getBottom()
            int r4 = r5.getTop()
            if (r1 > r4) goto L60
            goto L8f
        L60:
            int r1 = r6.getHeight()
            if (r1 != 0) goto L67
            goto L53
        L67:
            int r1 = r5.getTop()
            int r2 = r6.getTop()
            int r1 = java.lang.Math.max(r1, r2)
            int r5 = r5.getBottom()
            int r2 = r6.getBottom()
            int r5 = java.lang.Math.min(r5, r2)
            int r1 = r1 + r5
            int r1 = r1 / 2
            int r5 = r6.getTop()
            int r1 = r1 - r5
            float r5 = (float) r1
            int r6 = r6.getHeight()
            float r6 = (float) r6
            float r2 = r5 / r6
        L8f:
            long r5 = androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(r0, r2)
            return r5
    }

    public static final float getDropdownMenuVerticalPadding() {
            float r0 = androidx.compose.material3.MenuKt.DropdownMenuVerticalPadding
            return r0
    }

    public static final float getMenuVerticalMargin() {
            float r0 = androidx.compose.material3.MenuKt.MenuVerticalMargin
            return r0
    }
}
