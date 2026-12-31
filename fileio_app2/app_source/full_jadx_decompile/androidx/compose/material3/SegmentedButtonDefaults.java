package androidx.compose.material3;
/* compiled from: SegmentedButton.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010\u0015JA\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00140\u001a¢\u0006\u0002\b\u001b2\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u001a¢\u0006\u0002\b\u001bH\u0007¢\u0006\u0002\u0010\u001dJ\"\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u000fH\u0007¢\u0006\u0002\u0010&J\u008a\u0001\u0010%\u001a\u00020\u000f2\b\b\u0002\u0010'\u001a\u00020!2\b\b\u0002\u0010(\u001a\u00020!2\b\b\u0002\u0010)\u001a\u00020!2\b\b\u0002\u0010*\u001a\u00020!2\b\b\u0002\u0010+\u001a\u00020!2\b\b\u0002\u0010,\u001a\u00020!2\b\b\u0002\u0010-\u001a\u00020!2\b\b\u0002\u0010.\u001a\u00020!2\b\b\u0002\u0010/\u001a\u00020!2\b\b\u0002\u00100\u001a\u00020!2\b\b\u0002\u00101\u001a\u00020!2\b\b\u0002\u00102\u001a\u00020!H\u0007ø\u0001\u0000¢\u0006\u0004\b3\u00104J'\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u0002082\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010:R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000f*\u00020\u00108@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006;"}, d2 = {"Landroidx/compose/material3/SegmentedButtonDefaults;", "", "()V", "BorderWidth", "Landroidx/compose/ui/unit/Dp;", "getBorderWidth-D9Ej5fM", "()F", "F", "IconSize", "getIconSize-D9Ej5fM", "baseShape", "Landroidx/compose/foundation/shape/CornerBasedShape;", "getBaseShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/shape/CornerBasedShape;", "defaultSegmentedButtonColors", "Landroidx/compose/material3/SegmentedButtonColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultSegmentedButtonColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/SegmentedButtonColors;", "ActiveIcon", "", "(Landroidx/compose/runtime/Composer;I)V", "Icon", "active", "", "activeContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "inactiveContent", "(ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "borderStroke", "Landroidx/compose/foundation/BorderStroke;", "color", "Landroidx/compose/ui/graphics/Color;", "width", "borderStroke-l07J4OM", "(JF)Landroidx/compose/foundation/BorderStroke;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/SegmentedButtonColors;", "activeContainerColor", "activeContentColor", "activeBorderColor", "inactiveContainerColor", "inactiveContentColor", "inactiveBorderColor", "disabledActiveContainerColor", "disabledActiveContentColor", "disabledActiveBorderColor", "disabledInactiveContainerColor", "disabledInactiveContentColor", "disabledInactiveBorderColor", "colors-XqyqHi0", "(JJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/SegmentedButtonColors;", "itemShape", "Landroidx/compose/ui/graphics/Shape;", "index", "", "count", "(IILandroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/graphics/Shape;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SegmentedButtonDefaults {
    public static final int $stable = 0;
    private static final float BorderWidth = 0.0f;
    public static final androidx.compose.material3.SegmentedButtonDefaults INSTANCE = null;
    private static final float IconSize = 0.0f;

    static {
            androidx.compose.material3.SegmentedButtonDefaults r0 = new androidx.compose.material3.SegmentedButtonDefaults
            r0.<init>()
            androidx.compose.material3.SegmentedButtonDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r0 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            float r0 = r0.m3039getOutlineWidthD9Ej5fM()
            androidx.compose.material3.SegmentedButtonDefaults.BorderWidth = r0
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r0 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            float r0 = r0.m3038getIconSizeD9Ej5fM()
            androidx.compose.material3.SegmentedButtonDefaults.IconSize = r0
            return
    }

    private SegmentedButtonDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: borderStroke-l07J4OM$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.BorderStroke m2130borderStrokel07J4OM$default(androidx.compose.material3.SegmentedButtonDefaults r0, long r1, float r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L6
            float r3 = androidx.compose.material3.SegmentedButtonDefaults.BorderWidth
        L6:
            androidx.compose.foundation.BorderStroke r0 = r0.m2131borderStrokel07J4OM(r1, r3)
            return r0
    }

    public final void ActiveIcon(androidx.compose.runtime.Composer r10, int r11) {
            r9 = this;
            r0 = -1273041460(0xffffffffb41eedcc, float:-1.4801407E-7)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(ActiveIcon)546@24428L147:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r10.changed(r9)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r11
            goto L1d
        L1c:
            r1 = r11
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2c
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L28
            goto L2c
        L28:
            r10.skipToGroupEnd()
            goto L5c
        L2c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L38
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.SegmentedButtonDefaults.ActiveIcon (SegmentedButton.kt:545)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L38:
            androidx.compose.material.icons.Icons$Filled r0 = androidx.compose.material.icons.Icons.Filled.INSTANCE
            androidx.compose.ui.graphics.vector.ImageVector r1 = androidx.compose.material.icons.filled.CheckKt.getCheck(r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            float r2 = androidx.compose.material3.SegmentedButtonDefaults.IconSize
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r0, r2)
            r7 = 48
            r8 = 8
            r2 = 0
            r4 = 0
            r6 = r10
            androidx.compose.material3.IconKt.m1830Iconww6aTOc(r1, r2, r3, r4, r6, r7, r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5c:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto L6c
            androidx.compose.material3.SegmentedButtonDefaults$ActiveIcon$1 r0 = new androidx.compose.material3.SegmentedButtonDefaults$ActiveIcon$1
            r0.<init>(r9, r11)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r10.updateScope(r0)
        L6c:
            return
    }

    public final void Icon(boolean r17, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r18, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
            r16 = this;
            r5 = r21
            r0 = 683517296(0x28bda570, float:2.1054962E-14)
            r1 = r20
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Icon):SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r22 & 1
            r3 = 2
            if (r2 == 0) goto L1b
            r2 = r5 | 6
            r4 = r2
            r2 = r17
            goto L2f
        L1b:
            r2 = r5 & 6
            if (r2 != 0) goto L2c
            r2 = r17
            boolean r4 = r1.changed(r2)
            if (r4 == 0) goto L29
            r4 = 4
            goto L2a
        L29:
            r4 = r3
        L2a:
            r4 = r4 | r5
            goto L2f
        L2c:
            r2 = r17
            r4 = r5
        L2f:
            r6 = r22 & 2
            if (r6 == 0) goto L36
            r4 = r4 | 48
            goto L49
        L36:
            r7 = r5 & 48
            if (r7 != 0) goto L49
            r7 = r18
            boolean r8 = r1.changedInstance(r7)
            if (r8 == 0) goto L45
            r8 = 32
            goto L47
        L45:
            r8 = 16
        L47:
            r4 = r4 | r8
            goto L4b
        L49:
            r7 = r18
        L4b:
            r8 = r22 & 4
            if (r8 == 0) goto L52
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L65
        L52:
            r9 = r5 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L65
            r9 = r19
            boolean r10 = r1.changedInstance(r9)
            if (r10 == 0) goto L61
            r10 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r10 = 128(0x80, float:1.8E-43)
        L63:
            r4 = r4 | r10
            goto L67
        L65:
            r9 = r19
        L67:
            r10 = r4 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r10 != r11) goto L7c
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto L74
            goto L7c
        L74:
            r1.skipToGroupEnd()
            r3 = r1
            r15 = r7
            r4 = r9
            goto L137
        L7c:
            if (r6 == 0) goto L86
            androidx.compose.material3.ComposableSingletons$SegmentedButtonKt r6 = androidx.compose.material3.ComposableSingletons$SegmentedButtonKt.INSTANCE
            kotlin.jvm.functions.Function2 r6 = r6.m1659getLambda1$material3_release()
            r15 = r6
            goto L87
        L86:
            r15 = r7
        L87:
            r6 = 0
            if (r8 == 0) goto L8c
            r14 = r6
            goto L8d
        L8c:
            r14 = r9
        L8d:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L99
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.SegmentedButtonDefaults.Icon (SegmentedButton.kt:566)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r7, r8)
        L99:
            r7 = 1
            if (r14 != 0) goto Lfb
            r8 = 1631306250(0x613bc20a, float:2.164702E20)
            r1.startReplaceGroup(r8)
            java.lang.String r8 = "578@25645L47,568@25168L524"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r8)
            androidx.compose.animation.ExitTransition$Companion r8 = androidx.compose.animation.ExitTransition.Companion
            androidx.compose.animation.ExitTransition r9 = r8.getNone()
            r8 = 350(0x15e, float:4.9E-43)
            r10 = 0
            r11 = 6
            androidx.compose.animation.core.TweenSpec r12 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r8, r10, r6, r11, r6)
            androidx.compose.animation.core.FiniteAnimationSpec r12 = (androidx.compose.animation.core.FiniteAnimationSpec) r12
            r13 = 0
            androidx.compose.animation.EnterTransition r3 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r12, r13, r3, r6)
            r12 = 1065353216(0x3f800000, float:1.0)
            r20 = r1
            long r0 = androidx.compose.ui.graphics.TransformOriginKt.TransformOrigin(r13, r12)
            androidx.compose.animation.core.TweenSpec r6 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r8, r10, r6, r11, r6)
            androidx.compose.animation.core.FiniteAnimationSpec r6 = (androidx.compose.animation.core.FiniteAnimationSpec) r6
            androidx.compose.animation.EnterTransition r0 = androidx.compose.animation.EnterExitTransitionKt.m73scaleInL8ZKhE(r6, r13, r0)
            androidx.compose.animation.EnterTransition r8 = r3.plus(r0)
            androidx.compose.material3.SegmentedButtonDefaults$Icon$1 r0 = new androidx.compose.material3.SegmentedButtonDefaults$Icon$1
            r0.<init>(r15)
            r1 = -750750819(0xffffffffd340739d, float:-8.265734E11)
            r3 = r20
            r6 = 54
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r7, r0, r3, r6)
            r11 = r0
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            r0 = 196608(0x30000, float:2.75506E-40)
            r1 = r4 & 14
            r13 = r1 | r0
            r0 = 18
            r7 = 0
            r10 = 0
            r6 = r17
            r12 = r3
            r1 = r14
            r14 = r0
            androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r3.endReplaceGroup()
            goto L12d
        Lfb:
            r3 = r1
            r1 = r14
            r0 = 1631842116(0x6143ef44, float:2.2589725E20)
            r3.startReplaceGroup(r0)
            java.lang.String r0 = "582@25754L50,582@25722L82"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r0)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r17)
            androidx.compose.material3.SegmentedButtonDefaults$Icon$2 r0 = new androidx.compose.material3.SegmentedButtonDefaults$Icon$2
            r0.<init>(r15, r1)
            r8 = -1364873619(0xffffffffaea5ae6d, float:-7.5343155E-11)
            r9 = 54
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r8, r7, r0, r3, r9)
            r10 = r0
            kotlin.jvm.functions.Function3 r10 = (kotlin.jvm.functions.Function3) r10
            r0 = r4 & 14
            r12 = r0 | 24576(0x6000, float:3.4438E-41)
            r13 = 14
            r7 = 0
            r8 = 0
            r9 = 0
            r11 = r3
            androidx.compose.animation.CrossfadeKt.Crossfade(r6, r7, r8, r9, r10, r11, r12, r13)
            r3.endReplaceGroup()
        L12d:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L136
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L136:
            r4 = r1
        L137:
            androidx.compose.runtime.ScopeUpdateScope r7 = r3.endRestartGroup()
            if (r7 == 0) goto L151
            androidx.compose.material3.SegmentedButtonDefaults$Icon$3 r8 = new androidx.compose.material3.SegmentedButtonDefaults$Icon$3
            r0 = r8
            r1 = r16
            r2 = r17
            r3 = r15
            r5 = r21
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L151:
            return
    }

    /* renamed from: borderStroke-l07J4OM  reason: not valid java name */
    public final androidx.compose.foundation.BorderStroke m2131borderStrokel07J4OM(long r1, float r3) {
            r0 = this;
            androidx.compose.foundation.BorderStroke r1 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r3, r1)
            return r1
    }

    public final androidx.compose.material3.SegmentedButtonColors colors(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C(colors)431@18542L11:SegmentedButton.kt#uh7d8r"
            r1 = 679457321(0x287fb229, float:1.4193976E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:431)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.ColorScheme r5 = r5.getColorScheme(r4, r0)
            androidx.compose.material3.SegmentedButtonColors r5 = r3.getDefaultSegmentedButtonColors$material3_release(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: colors-XqyqHi0  reason: not valid java name */
    public final androidx.compose.material3.SegmentedButtonColors m2132colorsXqyqHi0(long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, androidx.compose.runtime.Composer r56, int r57, int r58, int r59) {
            r31 = this;
            r0 = r56
            r1 = r59
            java.lang.String r2 = "C(colors)P(1:c#ui.graphics.Color,2:c#ui.graphics.Color,0:c#ui.graphics.Color,10:c#ui.graphics.Color,11:c#ui.graphics.Color,9:c#ui.graphics.Color,4:c#ui.graphics.Color,5:c#ui.graphics.Color,3:c#ui.graphics.Color,7:c#ui.graphics.Color,8:c#ui.graphics.Color,6:c#ui.graphics.Color)467@20709L11:SegmentedButton.kt#uh7d8r"
            r3 = 132526205(0x7e6307d, float:3.4635053E-34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r1 & 1
            if (r2 == 0) goto L18
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r7 = r4
            goto L1a
        L18:
            r7 = r32
        L1a:
            r2 = r1 & 2
            if (r2 == 0) goto L26
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r9 = r4
            goto L28
        L26:
            r9 = r34
        L28:
            r2 = r1 & 4
            if (r2 == 0) goto L34
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r11 = r4
            goto L36
        L34:
            r11 = r36
        L36:
            r2 = r1 & 8
            if (r2 == 0) goto L42
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r13 = r4
            goto L44
        L42:
            r13 = r38
        L44:
            r2 = r1 & 16
            if (r2 == 0) goto L50
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r15 = r4
            goto L52
        L50:
            r15 = r40
        L52:
            r2 = r1 & 32
            if (r2 == 0) goto L5f
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r17 = r4
            goto L61
        L5f:
            r17 = r42
        L61:
            r2 = r1 & 64
            if (r2 == 0) goto L6e
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r19 = r4
            goto L70
        L6e:
            r19 = r44
        L70:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L7d
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r21 = r4
            goto L7f
        L7d:
            r21 = r46
        L7f:
            r2 = r1 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L8c
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r23 = r4
            goto L8e
        L8c:
            r23 = r48
        L8e:
            r2 = r1 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L9b
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r25 = r4
            goto L9d
        L9b:
            r25 = r50
        L9d:
            r2 = r1 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Laa
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r4 = r2.m3876getUnspecified0d7_KjU()
            r27 = r4
            goto Lac
        Laa:
            r27 = r52
        Lac:
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Lb9
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            r29 = r1
            goto Lbb
        Lb9:
            r29 = r54
        Lbb:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lca
            java.lang.String r1 = "androidx.compose.material3.SegmentedButtonDefaults.colors (SegmentedButton.kt:467)"
            r2 = r57
            r4 = r58
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r2, r4, r1)
        Lca:
            androidx.compose.material3.MaterialTheme r1 = androidx.compose.material3.MaterialTheme.INSTANCE
            r2 = 6
            androidx.compose.material3.ColorScheme r1 = r1.getColorScheme(r0, r2)
            r2 = r31
            androidx.compose.material3.SegmentedButtonColors r6 = r2.getDefaultSegmentedButtonColors$material3_release(r1)
            androidx.compose.material3.SegmentedButtonColors r1 = r6.m2117copy2qZNXz8(r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Le4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Le4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r56)
            return r1
    }

    public final androidx.compose.foundation.shape.CornerBasedShape getBaseShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C512@23272L5:SegmentedButton.kt#uh7d8r"
            r1 = 1264240381(0x4b5ac6fd, float:1.4337789E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SegmentedButtonDefaults.<get-baseShape> (SegmentedButton.kt:512)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r5 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
            androidx.compose.foundation.shape.CornerBasedShape r5 = (androidx.compose.foundation.shape.CornerBasedShape) r5
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: getBorderWidth-D9Ej5fM  reason: not valid java name */
    public final float m2133getBorderWidthD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SegmentedButtonDefaults.BorderWidth
            return r0
    }

    public final androidx.compose.material3.SegmentedButtonColors getDefaultSegmentedButtonColors$material3_release(androidx.compose.material3.ColorScheme r30) {
            r29 = this;
            r0 = r30
            androidx.compose.material3.SegmentedButtonColors r1 = r30.getDefaultSegmentedButtonColorsCached$material3_release()
            if (r1 != 0) goto La9
            androidx.compose.material3.SegmentedButtonColors r1 = new androidx.compose.material3.SegmentedButtonColors
            r2 = r1
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r3 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSelectedContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r3)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r5 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getSelectedLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r7 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getOutlineColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            long r9 = r30.m1595getSurface0d7_KjU()
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r11 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r11 = r11.getUnselectedLabelTextColor()
            long r11 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r11)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r13 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getOutlineColor()
            long r13 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r15 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getSelectedContainerColor()
            long r15 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r17 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            r28 = r1
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r17.getDisabledLabelTextColor()
            long r17 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r1 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            float r19 = r1.getDisabledLabelTextOpacity()
            r23 = 14
            r24 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r17, r19, r20, r21, r22, r23, r24)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r1 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getOutlineColor()
            long r19 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r1 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            float r21 = r1.getDisabledOutlineOpacity()
            r25 = 14
            r26 = 0
            r23 = 0
            r24 = 0
            long r19 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r19, r21, r22, r23, r24, r25, r26)
            long r21 = r30.m1595getSurface0d7_KjU()
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r1 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDisabledLabelTextColor()
            long r23 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r1 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getOutlineColor()
            long r25 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r1)
            r27 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27)
            r1 = r28
            r0.setDefaultSegmentedButtonColorsCached$material3_release(r1)
        La9:
            return r1
    }

    /* renamed from: getIconSize-D9Ej5fM  reason: not valid java name */
    public final float m2134getIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SegmentedButtonDefaults.IconSize
            return r0
    }

    public final androidx.compose.ui.graphics.Shape itemShape(int r3, int r4, androidx.compose.foundation.shape.CornerBasedShape r5, androidx.compose.runtime.Composer r6, int r7, int r8) {
            r2 = this;
            java.lang.String r0 = "C(itemShape)P(2,1)528@23938L9:SegmentedButton.kt#uh7d8r"
            r1 = -942072063(0xffffffffc7d91f01, float:-111166.01)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            r8 = r8 & 4
            if (r8 == 0) goto L14
            int r5 = r7 >> 9
            r5 = r5 & 14
            androidx.compose.foundation.shape.CornerBasedShape r5 = r2.getBaseShape(r6, r5)
        L14:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L20
            r8 = -1
            java.lang.String r0 = "androidx.compose.material3.SegmentedButtonDefaults.itemShape (SegmentedButton.kt:528)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r8, r0)
        L20:
            r7 = 1
            if (r4 != r7) goto L32
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L2c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2c:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.ui.graphics.Shape r5 = (androidx.compose.ui.graphics.Shape) r5
            return r5
        L32:
            if (r3 != 0) goto L3b
            androidx.compose.foundation.shape.CornerBasedShape r3 = androidx.compose.material3.ShapesKt.start(r5)
            androidx.compose.ui.graphics.Shape r3 = (androidx.compose.ui.graphics.Shape) r3
            goto L49
        L3b:
            int r4 = r4 - r7
            if (r3 != r4) goto L45
            androidx.compose.foundation.shape.CornerBasedShape r3 = androidx.compose.material3.ShapesKt.end(r5)
            androidx.compose.ui.graphics.Shape r3 = (androidx.compose.ui.graphics.Shape) r3
            goto L49
        L45:
            androidx.compose.ui.graphics.Shape r3 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
        L49:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L52
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L52:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return r3
    }
}
