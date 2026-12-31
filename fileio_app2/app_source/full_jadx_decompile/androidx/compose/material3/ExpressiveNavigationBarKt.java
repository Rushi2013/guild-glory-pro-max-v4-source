package androidx.compose.material3;
/* compiled from: ExpressiveNavigationBar.kt */
@kotlin.Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001aW\u0010 \u001a\u00020!2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\u0011\u0010+\u001a\r\u0012\u0004\u0012\u00020!0,¢\u0006\u0002\b-H\u0001ø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a\u009d\u0001\u00100\u001a\u00020!2\u0006\u00101\u001a\u0002022\f\u00103\u001a\b\u0012\u0004\u0012\u00020!0,2\u0011\u00104\u001a\r\u0012\u0004\u0012\u00020!0,¢\u0006\u0002\b-2\b\b\u0002\u0010\"\u001a\u00020#2\b\b\u0002\u00105\u001a\u0002022\u0015\b\u0002\u00106\u001a\u000f\u0012\u0004\u0012\u00020!\u0018\u00010,¢\u0006\u0002\b-2\u0015\b\u0002\u00107\u001a\u000f\u0012\u0004\u0012\u00020!\u0018\u00010,¢\u0006\u0002\b-2\b\b\u0002\u00108\u001a\u0002092\b\b\u0002\u0010:\u001a\u00020;2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=H\u0001ø\u0001\u0000¢\u0006\u0004\b>\u0010?\u001a\u0018\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020AH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\r\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0016\u0010\u000e\u001a\u00020\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000f\u0010\u0010\"\u0016\u0010\u0011\u001a\u00020\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0012\u0010\u0010\"\u0010\u0010\u0013\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0016\u0010\u0014\u001a\u00020\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0015\u0010\u0010\"\u0016\u0010\u0016\u001a\u00020\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0017\u0010\u0010\"\u0016\u0010\u0018\u001a\u00020\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0019\u0010\u0010\"\u0016\u0010\u001a\u001a\u00020\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001b\u0010\u0010\"\u0010\u0010\u001c\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0010\u0010\u001d\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0016\u0010\u001e\u001a\u00020\u0007X\u0080\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u001f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006D"}, d2 = {"ActiveIconColor", "Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;", "ActiveIndicatorColor", "ActiveIndicatorShape", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "ActiveLabelTextColor", "IconSize", "Landroidx/compose/ui/unit/Dp;", "F", "InactiveIconColor", "InactiveLabelTextColor", "LabelTextFont", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "NavigationBarHeight", "StartIconIndicatorHorizontalPadding", "getStartIconIndicatorHorizontalPadding", "()F", "StartIconIndicatorVerticalPadding", "getStartIconIndicatorVerticalPadding", "StartIconItemActiveIndicatorHeight", "StartIconToLabelPadding", "getStartIconToLabelPadding", "TopIconIndicatorHorizontalPadding", "getTopIconIndicatorHorizontalPadding", "TopIconIndicatorToLabelPadding", "getTopIconIndicatorToLabelPadding", "TopIconIndicatorVerticalPadding", "getTopIconIndicatorVerticalPadding", "TopIconItemActiveIndicatorHeight", "TopIconItemActiveIndicatorWidth", "TopIconItemVerticalPadding", "getTopIconItemVerticalPadding", "ExpressiveNavigationBar", "", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "arrangement", "Landroidx/compose/material3/NavigationBarArrangement;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "ExpressiveNavigationBar-NiJtXQ4", "(Landroidx/compose/ui/Modifier;JJLandroidx/compose/foundation/layout/WindowInsets;ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ExpressiveNavigationBarItem", "selected", "", "onClick", "icon", "enabled", "label", "badge", "iconPosition", "Landroidx/compose/material3/NavigationItemIconPosition;", "colors", "Landroidx/compose/material3/NavigationItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "ExpressiveNavigationBarItem-pli-t6k", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/material3/NavigationItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "calculateCenteredContentHorizontalPadding", "", "itemsCount", "barWidth", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExpressiveNavigationBarKt {
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens ActiveIconColor = null;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens ActiveIndicatorColor = null;
    private static final androidx.compose.material3.tokens.ShapeKeyTokens ActiveIndicatorShape = null;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens ActiveLabelTextColor = null;
    private static final float IconSize = 0.0f;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens InactiveIconColor = null;
    private static final androidx.compose.material3.tokens.ColorSchemeKeyTokens InactiveLabelTextColor = null;
    private static final androidx.compose.material3.tokens.TypographyKeyTokens LabelTextFont = null;
    private static final float NavigationBarHeight = 0.0f;
    private static final float StartIconIndicatorHorizontalPadding = 0.0f;
    private static final float StartIconIndicatorVerticalPadding = 0.0f;
    private static final float StartIconItemActiveIndicatorHeight = 0.0f;
    private static final float StartIconToLabelPadding = 0.0f;
    private static final float TopIconIndicatorHorizontalPadding = 0.0f;
    private static final float TopIconIndicatorToLabelPadding = 0.0f;
    private static final float TopIconIndicatorVerticalPadding = 0.0f;
    private static final float TopIconItemActiveIndicatorHeight = 0.0f;
    private static final float TopIconItemActiveIndicatorWidth = 0.0f;
    private static final float TopIconItemVerticalPadding = 0.0f;

    static {
            r0 = 4627448617123184640(0x4038000000000000, double:24.0)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ExpressiveNavigationBarKt.IconSize = r0
            r1 = 56
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.ExpressiveNavigationBarKt.TopIconItemActiveIndicatorWidth = r1
            r2 = 32
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.material3.ExpressiveNavigationBarKt.TopIconItemActiveIndicatorHeight = r2
            r3 = 40
            float r3 = (float) r3
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.material3.ExpressiveNavigationBarKt.StartIconItemActiveIndicatorHeight = r3
            androidx.compose.material3.tokens.TypographyKeyTokens r4 = androidx.compose.material3.tokens.TypographyKeyTokens.LabelMedium
            androidx.compose.material3.ExpressiveNavigationBarKt.LabelTextFont = r4
            androidx.compose.material3.tokens.ShapeKeyTokens r4 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerFull
            androidx.compose.material3.ExpressiveNavigationBarKt.ActiveIndicatorShape = r4
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r4 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Secondary
            androidx.compose.material3.ExpressiveNavigationBarKt.ActiveIconColor = r4
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r4 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.Secondary
            androidx.compose.material3.ExpressiveNavigationBarKt.ActiveLabelTextColor = r4
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r4 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.SecondaryContainer
            androidx.compose.material3.ExpressiveNavigationBarKt.ActiveIndicatorColor = r4
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r4 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSurfaceVariant
            androidx.compose.material3.ExpressiveNavigationBarKt.InactiveIconColor = r4
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r4 = androidx.compose.material3.tokens.ColorSchemeKeyTokens.OnSurfaceVariant
            androidx.compose.material3.ExpressiveNavigationBarKt.InactiveLabelTextColor = r4
            r4 = 64
            float r4 = (float) r4
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.material3.ExpressiveNavigationBarKt.NavigationBarHeight = r4
            r4 = 6
            float r4 = (float) r4
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.material3.ExpressiveNavigationBarKt.TopIconItemVerticalPadding = r4
            float r2 = r2 - r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            r4 = 2
            float r4 = (float) r4
            float r2 = r2 / r4
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorVerticalPadding = r2
            float r1 = r1 - r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            float r1 = r1 / r4
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorHorizontalPadding = r1
            float r3 = r3 - r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            float r0 = r0 / r4
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ExpressiveNavigationBarKt.StartIconIndicatorVerticalPadding = r0
            r0 = 4
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorToLabelPadding = r1
            r1 = 16
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.ExpressiveNavigationBarKt.StartIconIndicatorHorizontalPadding = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ExpressiveNavigationBarKt.StartIconToLabelPadding = r0
            return
    }

    /* renamed from: ExpressiveNavigationBar-NiJtXQ4  reason: not valid java name */
    public static final void m1775ExpressiveNavigationBarNiJtXQ4(androidx.compose.ui.Modifier r25, long r26, long r28, androidx.compose.foundation.layout.WindowInsets r30, int r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r8 = r32
            r9 = r34
            r0 = -1171105467(0xffffffffba325945, float:-6.8034633E-4)
            r1 = r33
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ExpressiveNavigationBar)P(4,1:c#ui.graphics.Color,3:c#ui.graphics.Color,5,0:c#material3.NavigationBarArrangement)83@3944L14,84@4018L12,85@4097L12,92@4328L779,89@4244L863:ExpressiveNavigationBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r35 & 1
            if (r2 == 0) goto L1c
            r3 = r9 | 6
            r4 = r3
            r3 = r25
            goto L30
        L1c:
            r3 = r9 & 6
            if (r3 != 0) goto L2d
            r3 = r25
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r9
            goto L30
        L2d:
            r3 = r25
            r4 = r9
        L30:
            r5 = r9 & 48
            if (r5 != 0) goto L49
            r5 = r35 & 2
            if (r5 != 0) goto L43
            r5 = r26
            boolean r7 = r1.changed(r5)
            if (r7 == 0) goto L45
            r7 = 32
            goto L47
        L43:
            r5 = r26
        L45:
            r7 = 16
        L47:
            r4 = r4 | r7
            goto L4b
        L49:
            r5 = r26
        L4b:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L62
            r7 = r35 & 4
            r10 = r28
            if (r7 != 0) goto L5e
            boolean r7 = r1.changed(r10)
            if (r7 == 0) goto L5e
            r7 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r7 = 128(0x80, float:1.8E-43)
        L60:
            r4 = r4 | r7
            goto L64
        L62:
            r10 = r28
        L64:
            r7 = r9 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7d
            r7 = r35 & 8
            if (r7 != 0) goto L77
            r7 = r30
            boolean r12 = r1.changed(r7)
            if (r12 == 0) goto L79
            r12 = 2048(0x800, float:2.87E-42)
            goto L7b
        L77:
            r7 = r30
        L79:
            r12 = 1024(0x400, float:1.435E-42)
        L7b:
            r4 = r4 | r12
            goto L7f
        L7d:
            r7 = r30
        L7f:
            r12 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L98
            r12 = r35 & 16
            if (r12 != 0) goto L92
            r12 = r31
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L94
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L92:
            r12 = r31
        L94:
            r13 = 8192(0x2000, float:1.148E-41)
        L96:
            r4 = r4 | r13
            goto L9a
        L98:
            r12 = r31
        L9a:
            r13 = r35 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La2
            r4 = r4 | r14
            goto Lb2
        La2:
            r13 = r9 & r14
            if (r13 != 0) goto Lb2
            boolean r13 = r1.changedInstance(r8)
            if (r13 == 0) goto Laf
            r13 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r13 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r4 = r4 | r13
        Lb2:
            r13 = 74899(0x12493, float:1.04956E-40)
            r13 = r13 & r4
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r13 != r14) goto Lc8
            boolean r13 = r1.getSkipping()
            if (r13 != 0) goto Lc2
            goto Lc8
        Lc2:
            r1.skipToGroupEnd()
            r2 = r3
            goto L180
        Lc8:
            r1.startDefaults()
            r13 = r9 & 1
            r14 = -57345(0xffffffffffff1fff, float:NaN)
            if (r13 == 0) goto Lf5
            boolean r13 = r1.getDefaultsInvalid()
            if (r13 == 0) goto Ld9
            goto Lf5
        Ld9:
            r1.skipToGroupEnd()
            r2 = r35 & 2
            if (r2 == 0) goto Le2
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        Le2:
            r2 = r35 & 4
            if (r2 == 0) goto Le8
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Le8:
            r2 = r35 & 8
            if (r2 == 0) goto Lee
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
        Lee:
            r2 = r35 & 16
            if (r2 == 0) goto Lf3
            r4 = r4 & r14
        Lf3:
            r2 = r3
            goto L130
        Lf5:
            if (r2 == 0) goto Lfc
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto Lfd
        Lfc:
            r2 = r3
        Lfd:
            r3 = r35 & 2
            r13 = 6
            if (r3 == 0) goto L10a
            androidx.compose.material3.ExpressiveNavigationBarDefaults r3 = androidx.compose.material3.ExpressiveNavigationBarDefaults.INSTANCE
            long r5 = r3.getContainerColor(r1, r13)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L10a:
            r3 = r35 & 4
            if (r3 == 0) goto L116
            androidx.compose.material3.ExpressiveNavigationBarDefaults r3 = androidx.compose.material3.ExpressiveNavigationBarDefaults.INSTANCE
            long r10 = r3.getContentColor(r1, r13)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L116:
            r3 = r35 & 8
            if (r3 == 0) goto L123
            androidx.compose.material3.ExpressiveNavigationBarDefaults r3 = androidx.compose.material3.ExpressiveNavigationBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r3 = r3.getWindowInsets(r1, r13)
            r4 = r4 & (-7169(0xffffffffffffe3ff, float:NaN))
            r7 = r3
        L123:
            r3 = r35 & 16
            if (r3 == 0) goto L130
            androidx.compose.material3.ExpressiveNavigationBarDefaults r3 = androidx.compose.material3.ExpressiveNavigationBarDefaults.INSTANCE
            int r3 = r3.m1774getArrangementEbr7WPU()
            r4 = r4 & r14
            r14 = r3
            goto L131
        L130:
            r14 = r12
        L131:
            r23 = r10
            r10 = r4
            r3 = r23
            r1.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L145
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.ExpressiveNavigationBar (ExpressiveNavigationBar.kt:88)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r11, r12)
        L145:
            androidx.compose.material3.ExpressiveNavigationBarKt$ExpressiveNavigationBar$1 r0 = new androidx.compose.material3.ExpressiveNavigationBarKt$ExpressiveNavigationBar$1
            r0.<init>(r2, r7, r14, r8)
            r11 = 54
            r12 = 1573697866(0x5dccb94a, float:1.8439879E18)
            r13 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r12, r13, r0, r1, r11)
            r19 = r0
            kotlin.jvm.functions.Function2 r19 = (kotlin.jvm.functions.Function2) r19
            int r0 = r10 << 3
            r10 = r0 & 896(0x380, float:1.256E-42)
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r10 | r11
            r0 = r0 & 7168(0x1c00, float:1.0045E-41)
            r21 = r10 | r0
            r22 = 115(0x73, float:1.61E-43)
            r10 = 0
            r11 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r12 = r5
            r0 = r14
            r14 = r3
            r20 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r10, r11, r12, r14, r16, r17, r18, r19, r20, r21, r22)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L17e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L17e:
            r12 = r0
            r10 = r3
        L180:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L19c
            androidx.compose.material3.ExpressiveNavigationBarKt$ExpressiveNavigationBar$2 r14 = new androidx.compose.material3.ExpressiveNavigationBarKt$ExpressiveNavigationBar$2
            r0 = r14
            r1 = r2
            r2 = r5
            r4 = r10
            r6 = r7
            r7 = r12
            r8 = r32
            r9 = r34
            r10 = r35
            r0.<init>(r1, r2, r4, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L19c:
            return
    }

    /* renamed from: ExpressiveNavigationBarItem-pli-t6k  reason: not valid java name */
    public static final void m1776ExpressiveNavigationBarItemplit6k(boolean r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.ui.Modifier r37, boolean r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, int r41, androidx.compose.material3.NavigationItemColors r42, androidx.compose.foundation.interaction.MutableInteractionSource r43, androidx.compose.runtime.Composer r44, int r45, int r46) {
            r11 = r45
            r12 = r46
            r0 = 1250474866(0x4a88bb72, float:4480441.0)
            r1 = r44
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ExpressiveNavigationBarItem)P(9,8,3,7,2,6!1,4:c#material3.NavigationItemIconPosition)195@8610L8,219@9391L5,220@9444L5,215@9259L800:ExpressiveNavigationBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r12 & 1
            if (r2 == 0) goto L1c
            r2 = r11 | 6
            r3 = r2
            r2 = r34
            goto L30
        L1c:
            r2 = r11 & 6
            if (r2 != 0) goto L2d
            r2 = r34
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r11
            goto L30
        L2d:
            r2 = r34
            r3 = r11
        L30:
            r4 = r12 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r4 = r11 & 48
            if (r4 != 0) goto L4a
            r4 = r35
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L46
            r5 = 32
            goto L48
        L46:
            r5 = 16
        L48:
            r3 = r3 | r5
            goto L4c
        L4a:
            r4 = r35
        L4c:
            r5 = r12 & 4
            if (r5 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r5 = r11 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L66
            r5 = r36
            boolean r6 = r1.changedInstance(r5)
            if (r6 == 0) goto L62
            r6 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r6 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r6
            goto L68
        L66:
            r5 = r36
        L68:
            r6 = r12 & 8
            if (r6 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r7 = r11 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L82
            r7 = r37
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L7e
            r8 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r8 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r8
            goto L84
        L82:
            r7 = r37
        L84:
            r8 = r12 & 16
            if (r8 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r9 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9e
            r9 = r38
            boolean r10 = r1.changed(r9)
            if (r10 == 0) goto L9a
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r10 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r10
            goto La0
        L9e:
            r9 = r38
        La0:
            r10 = r12 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La8
            r3 = r3 | r13
            goto Lba
        La8:
            r13 = r13 & r11
            if (r13 != 0) goto Lba
            r13 = r39
            boolean r14 = r1.changedInstance(r13)
            if (r14 == 0) goto Lb6
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r14
            goto Lbc
        Lba:
            r13 = r39
        Lbc:
            r14 = r12 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc4
            r3 = r3 | r15
            goto Ld7
        Lc4:
            r15 = r15 & r11
            if (r15 != 0) goto Ld7
            r15 = r40
            boolean r16 = r1.changedInstance(r15)
            if (r16 == 0) goto Ld2
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld2:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r3 = r3 | r16
            goto Ld9
        Ld7:
            r15 = r40
        Ld9:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le4
            r3 = r3 | r17
            r2 = r41
            goto Lf7
        Le4:
            r17 = r11 & r17
            r2 = r41
            if (r17 != 0) goto Lf7
            boolean r17 = r1.changed(r2)
            if (r17 == 0) goto Lf3
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf5
        Lf3:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf5:
            r3 = r3 | r17
        Lf7:
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            r17 = r11 & r17
            if (r17 != 0) goto L113
            r2 = r12 & 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L10c
            r2 = r42
            boolean r17 = r1.changed(r2)
            if (r17 == 0) goto L10e
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L110
        L10c:
            r2 = r42
        L10e:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L110:
            r3 = r3 | r17
            goto L115
        L113:
            r2 = r42
        L115:
            r2 = r12 & 512(0x200, float:7.17E-43)
            r17 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L120
            r3 = r3 | r17
            r4 = r43
            goto L133
        L120:
            r17 = r11 & r17
            r4 = r43
            if (r17 != 0) goto L133
            boolean r17 = r1.changed(r4)
            if (r17 == 0) goto L12f
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto L131
        L12f:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        L131:
            r3 = r3 | r17
        L133:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r4 = r3 & r17
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r4 != r5) goto L153
            boolean r4 = r1.getSkipping()
            if (r4 != 0) goto L144
            goto L153
        L144:
            r1.skipToGroupEnd()
            r8 = r41
            r10 = r43
            r4 = r7
            r5 = r9
            r6 = r13
            r7 = r15
            r9 = r42
            goto L276
        L153:
            r1.startDefaults()
            r4 = r11 & 1
            r5 = 6
            if (r4 == 0) goto L179
            boolean r4 = r1.getDefaultsInvalid()
            if (r4 == 0) goto L162
            goto L179
        L162:
            r1.skipToGroupEnd()
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L16d
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r3 = r3 & r0
        L16d:
            r8 = r42
            r4 = r7
            r6 = r9
            r0 = r13
            r2 = r15
            r7 = r43
            r9 = r3
            r3 = r41
            goto L1b2
        L179:
            if (r6 == 0) goto L180
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L181
        L180:
            r4 = r7
        L181:
            if (r8 == 0) goto L185
            r6 = 1
            goto L186
        L185:
            r6 = r9
        L186:
            r7 = 0
            if (r10 == 0) goto L18a
            r13 = r7
        L18a:
            if (r14 == 0) goto L18d
            r15 = r7
        L18d:
            if (r0 == 0) goto L196
            androidx.compose.material3.NavigationItemIconPosition$Companion r0 = androidx.compose.material3.NavigationItemIconPosition.Companion
            int r0 = r0.m1990getTopxw1Ddg()
            goto L198
        L196:
            r0 = r41
        L198:
            r8 = r12 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L1a7
            androidx.compose.material3.ExpressiveNavigationBarItemDefaults r8 = androidx.compose.material3.ExpressiveNavigationBarItemDefaults.INSTANCE
            androidx.compose.material3.NavigationItemColors r8 = r8.colors(r1, r5)
            r9 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r3 = r3 & r9
            goto L1a9
        L1a7:
            r8 = r42
        L1a9:
            if (r2 == 0) goto L1ac
            goto L1ae
        L1ac:
            r7 = r43
        L1ae:
            r9 = r3
            r2 = r15
            r3 = r0
            r0 = r13
        L1b2:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L1c4
            r10 = -1
            java.lang.String r13 = "androidx.compose.material3.ExpressiveNavigationBarItem (ExpressiveNavigationBar.kt:197)"
            r14 = 1250474866(0x4a88bb72, float:4480441.0)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r9, r10, r13)
        L1c4:
            r10 = -986536477(0xffffffffc532a5e3, float:-2858.368)
            r1.startReplaceGroup(r10)
            java.lang.String r10 = "199@8762L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r10)
            if (r7 != 0) goto L1f4
            r10 = -986535826(0xffffffffc532a86e, float:-2858.5269)
            java.lang.String r13 = "CC(remember):ExpressiveNavigationBar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r13)
            java.lang.Object r10 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r10 != r13) goto L1ec
            androidx.compose.foundation.interaction.MutableInteractionSource r10 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r10)
        L1ec:
            androidx.compose.foundation.interaction.MutableInteractionSource r10 = (androidx.compose.foundation.interaction.MutableInteractionSource) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r30 = r10
            goto L1f6
        L1f4:
            r30 = r7
        L1f6:
            r1.endReplaceGroup()
            androidx.compose.material3.NavigationItemIconPosition$Companion r10 = androidx.compose.material3.NavigationItemIconPosition.Companion
            int r10 = r10.m1990getTopxw1Ddg()
            boolean r10 = androidx.compose.material3.NavigationItemIconPosition.m1985equalsimpl0(r3, r10)
            if (r10 == 0) goto L208
            float r13 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorHorizontalPadding
            goto L20a
        L208:
            float r13 = androidx.compose.material3.ExpressiveNavigationBarKt.StartIconIndicatorHorizontalPadding
        L20a:
            r19 = r13
            if (r10 == 0) goto L211
            float r10 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorVerticalPadding
            goto L213
        L211:
            float r10 = androidx.compose.material3.ExpressiveNavigationBarKt.StartIconIndicatorVerticalPadding
        L213:
            r20 = r10
            androidx.compose.material3.tokens.TypographyKeyTokens r10 = androidx.compose.material3.ExpressiveNavigationBarKt.LabelTextFont
            androidx.compose.ui.text.TextStyle r16 = androidx.compose.material3.TypographyKt.getValue(r10, r1, r5)
            androidx.compose.material3.tokens.ShapeKeyTokens r10 = androidx.compose.material3.ExpressiveNavigationBarKt.ActiveIndicatorShape
            androidx.compose.ui.graphics.Shape r17 = androidx.compose.material3.ShapesKt.getValue(r10, r1, r5)
            float r18 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconItemActiveIndicatorWidth
            float r21 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorToLabelPadding
            float r22 = androidx.compose.material3.ExpressiveNavigationBarKt.StartIconToLabelPadding
            float r23 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconItemVerticalPadding
            r10 = r9 & 14
            r13 = 906166272(0x36030000, float:1.9520521E-6)
            r10 = r10 | r13
            r13 = r9 & 112(0x70, float:1.57E-43)
            r10 = r10 | r13
            r13 = r9 & 896(0x380, float:1.256E-42)
            r32 = r10 | r13
            int r10 = r9 >> 21
            r10 = r10 & 112(0x70, float:1.57E-43)
            r5 = r5 | r10
            int r9 = r9 >> 3
            r10 = r9 & 896(0x380, float:1.256E-42)
            r5 = r5 | r10
            r10 = r9 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r9
            r5 = r5 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r9
            r5 = r5 | r10
            r10 = 3670016(0x380000, float:5.142788E-39)
            r9 = r9 & r10
            r33 = r5 | r9
            r13 = r34
            r14 = r35
            r15 = r36
            r24 = r8
            r25 = r4
            r26 = r6
            r27 = r0
            r28 = r2
            r29 = r3
            r31 = r1
            androidx.compose.material3.NavigationItemKt.m1991NavigationItemSHbi2eg(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L270
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L270:
            r5 = r6
            r10 = r7
            r9 = r8
            r6 = r0
            r7 = r2
            r8 = r3
        L276:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L291
            androidx.compose.material3.ExpressiveNavigationBarKt$ExpressiveNavigationBarItem$1 r14 = new androidx.compose.material3.ExpressiveNavigationBarKt$ExpressiveNavigationBarItem$1
            r0 = r14
            r1 = r34
            r2 = r35
            r3 = r36
            r11 = r45
            r12 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L291:
            return
    }

    public static final /* synthetic */ int access$calculateCenteredContentHorizontalPadding(int r0, int r1) {
            int r0 = calculateCenteredContentHorizontalPadding(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.tokens.ColorSchemeKeyTokens access$getActiveIconColor$p() {
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.ExpressiveNavigationBarKt.ActiveIconColor
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.tokens.ColorSchemeKeyTokens access$getActiveIndicatorColor$p() {
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.ExpressiveNavigationBarKt.ActiveIndicatorColor
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.tokens.ColorSchemeKeyTokens access$getActiveLabelTextColor$p() {
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.ExpressiveNavigationBarKt.ActiveLabelTextColor
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.tokens.ColorSchemeKeyTokens access$getInactiveIconColor$p() {
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.ExpressiveNavigationBarKt.InactiveIconColor
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.tokens.ColorSchemeKeyTokens access$getInactiveLabelTextColor$p() {
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = androidx.compose.material3.ExpressiveNavigationBarKt.InactiveLabelTextColor
            return r0
    }

    public static final /* synthetic */ float access$getNavigationBarHeight$p() {
            float r0 = androidx.compose.material3.ExpressiveNavigationBarKt.NavigationBarHeight
            return r0
    }

    private static final int calculateCenteredContentHorizontalPadding(int r2, int r3) {
            r0 = 6
            if (r2 <= r0) goto L5
            r2 = 0
            return r2
        L5:
            int r2 = r2 + 3
            int r2 = r2 * 10
            r0 = 100
            int r2 = 100 - r2
            float r2 = (float) r2
            r1 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r1
            float r0 = (float) r0
            float r2 = r2 / r0
            float r3 = (float) r3
            float r2 = r2 * r3
            int r2 = kotlin.math.MathKt.roundToInt(r2)
            return r2
    }

    public static final float getStartIconIndicatorHorizontalPadding() {
            float r0 = androidx.compose.material3.ExpressiveNavigationBarKt.StartIconIndicatorHorizontalPadding
            return r0
    }

    public static final float getStartIconIndicatorVerticalPadding() {
            float r0 = androidx.compose.material3.ExpressiveNavigationBarKt.StartIconIndicatorVerticalPadding
            return r0
    }

    public static final float getStartIconToLabelPadding() {
            float r0 = androidx.compose.material3.ExpressiveNavigationBarKt.StartIconToLabelPadding
            return r0
    }

    public static final float getTopIconIndicatorHorizontalPadding() {
            float r0 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorHorizontalPadding
            return r0
    }

    public static final float getTopIconIndicatorToLabelPadding() {
            float r0 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorToLabelPadding
            return r0
    }

    public static final float getTopIconIndicatorVerticalPadding() {
            float r0 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconIndicatorVerticalPadding
            return r0
    }

    public static final float getTopIconItemVerticalPadding() {
            float r0 = androidx.compose.material3.ExpressiveNavigationBarKt.TopIconItemVerticalPadding
            return r0
    }
}
