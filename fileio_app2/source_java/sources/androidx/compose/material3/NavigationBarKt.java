package androidx.compose.material3;
/* compiled from: NavigationBar.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001ab\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00140\u001e¢\u0006\u0002\b ¢\u0006\u0002\b!H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001aq\u0010$\u001a\u00020\u00142\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00140&¢\u0006\u0002\b 2\u0011\u0010'\u001a\r\u0012\u0004\u0012\u00020\u00140&¢\u0006\u0002\b 2\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\u00140&¢\u0006\u0002\b 2\u0013\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010&¢\u0006\u0002\b 2\u0006\u0010*\u001a\u00020+2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0&H\u0003¢\u0006\u0002\u0010.\u001a\u0085\u0001\u0010/\u001a\u00020\u0014*\u00020\u001f2\u0006\u00100\u001a\u00020+2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140&2\u0011\u0010(\u001a\r\u0012\u0004\u0012\u00020\u00140&¢\u0006\u0002\b 2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u00102\u001a\u00020+2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010&¢\u0006\u0002\b 2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0002\u00107\u001a8\u00108\u001a\u000209*\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u00010<2\u0006\u0010?\u001a\u00020@H\u0002ø\u0001\u0000¢\u0006\u0004\bA\u0010B\u001aP\u0010C\u001a\u000209*\u00020:2\u0006\u0010D\u001a\u00020<2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020<2\b\u0010>\u001a\u0004\u0018\u00010<2\u0006\u0010?\u001a\u00020@2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002ø\u0001\u0000¢\u0006\u0004\bE\u0010F\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\b\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\t\u0010\n\"\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u000e\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\u000f\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\n\"\u0016\u0010\u0011\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0012\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006G²\u0006\n\u0010H\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010I\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010J\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"IconLayoutIdTag", "", "IndicatorHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "IndicatorLayoutIdTag", "IndicatorRippleLayoutIdTag", "IndicatorVerticalOffset", "IndicatorVerticalPadding", "getIndicatorVerticalPadding", "()F", "ItemAnimationDurationMillis", "", "LabelLayoutIdTag", "NavigationBarHeight", "NavigationBarIndicatorToLabelPadding", "getNavigationBarIndicatorToLabelPadding", "NavigationBarItemHorizontalPadding", "getNavigationBarItemHorizontalPadding", "NavigationBar", "", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "tonalElevation", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "NavigationBar-HsRjFd4", "(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NavigationBarItemLayout", "indicatorRipple", "Lkotlin/Function0;", "indicator", "icon", "label", "alwaysShowLabel", "", "animationProgress", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "NavigationBarItem", "selected", "onClick", "enabled", "colors", "Landroidx/compose/material3/NavigationBarItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Landroidx/compose/foundation/layout/RowScope;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/NavigationBarItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "placeIcon", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "iconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "indicatorRipplePlaceable", "indicatorPlaceable", "constraints", "Landroidx/compose/ui/unit/Constraints;", "placeIcon-X9ElhV4", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndIcon", "labelPlaceable", "placeLabelAndIcon-zUg2_y0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JZF)Landroidx/compose/ui/layout/MeasureResult;", "material3_release", "iconColor", "textColor", "itemWidth"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationBarKt {
    private static final java.lang.String IconLayoutIdTag = "icon";
    private static final float IndicatorHorizontalPadding = 0.0f;
    private static final java.lang.String IndicatorLayoutIdTag = "indicator";
    private static final java.lang.String IndicatorRippleLayoutIdTag = "indicatorRipple";
    private static final float IndicatorVerticalOffset = 0.0f;
    private static final float IndicatorVerticalPadding = 0.0f;
    private static final int ItemAnimationDurationMillis = 100;
    private static final java.lang.String LabelLayoutIdTag = "label";
    private static final float NavigationBarHeight = 0.0f;
    private static final float NavigationBarIndicatorToLabelPadding = 0.0f;
    private static final float NavigationBarItemHorizontalPadding = 0.0f;

    static {
            androidx.compose.material3.tokens.NavigationBarTokens r0 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            float r0 = r0.m3001getContainerHeightD9Ej5fM()
            androidx.compose.material3.NavigationBarKt.NavigationBarHeight = r0
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationBarKt.NavigationBarItemHorizontalPadding = r0
            r0 = 4
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationBarKt.NavigationBarIndicatorToLabelPadding = r0
            androidx.compose.material3.tokens.NavigationBarTokens r0 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            float r0 = r0.m2999getActiveIndicatorWidthD9Ej5fM()
            androidx.compose.material3.tokens.NavigationBarTokens r1 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            float r1 = r1.m3002getIconSizeD9Ej5fM()
            float r0 = r0 - r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationBarKt.IndicatorHorizontalPadding = r0
            androidx.compose.material3.tokens.NavigationBarTokens r0 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            float r0 = r0.m2998getActiveIndicatorHeightD9Ej5fM()
            androidx.compose.material3.tokens.NavigationBarTokens r2 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            float r2 = r2.m3002getIconSizeD9Ej5fM()
            float r0 = r0 - r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationBarKt.IndicatorVerticalPadding = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationBarKt.IndicatorVerticalOffset = r0
            return
    }

    /* renamed from: NavigationBar-HsRjFd4  reason: not valid java name */
    public static final void m1953NavigationBarHsRjFd4(androidx.compose.ui.Modifier r25, long r26, long r28, float r30, androidx.compose.foundation.layout.WindowInsets r31, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r8 = r32
            r9 = r34
            r0 = 1596802123(0x5f2d444b, float:1.2485187E19)
            r1 = r33
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(NavigationBar)P(3,0:c#ui.graphics.Color,2:c#ui.graphics.Color,4:c#ui.unit.Dp,5)111@5198L14,112@5254L11,114@5412L12,122@5632L441,117@5479L594:NavigationBar.kt#uh7d8r"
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
            r7 = r35 & 8
            if (r7 == 0) goto L6b
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r12 = r9 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L7e
            r12 = r30
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L7a
            r13 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r13 = 1024(0x400, float:1.435E-42)
        L7c:
            r4 = r4 | r13
            goto L80
        L7e:
            r12 = r30
        L80:
            r13 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L99
            r13 = r35 & 16
            if (r13 != 0) goto L93
            r13 = r31
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L95
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L93:
            r13 = r31
        L95:
            r14 = 8192(0x2000, float:1.148E-41)
        L97:
            r4 = r4 | r14
            goto L9b
        L99:
            r13 = r31
        L9b:
            r14 = r35 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La3
            r4 = r4 | r15
            goto Lb3
        La3:
            r14 = r9 & r15
            if (r14 != 0) goto Lb3
            boolean r14 = r1.changedInstance(r8)
            if (r14 == 0) goto Lb0
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lb0:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r4 = r4 | r14
        Lb3:
            r14 = 74899(0x12493, float:1.04956E-40)
            r14 = r14 & r4
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r14 != r15) goto Lca
            boolean r14 = r1.getSkipping()
            if (r14 != 0) goto Lc3
            goto Lca
        Lc3:
            r1.skipToGroupEnd()
            r2 = r3
            r7 = r12
            goto L187
        Lca:
            r1.startDefaults()
            r14 = r9 & 1
            r15 = -57345(0xffffffffffff1fff, float:NaN)
            if (r14 == 0) goto Lf8
            boolean r14 = r1.getDefaultsInvalid()
            if (r14 == 0) goto Ldb
            goto Lf8
        Ldb:
            r1.skipToGroupEnd()
            r2 = r35 & 2
            if (r2 == 0) goto Le4
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        Le4:
            r2 = r35 & 4
            if (r2 == 0) goto Lea
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        Lea:
            r2 = r35 & 16
            if (r2 == 0) goto Lef
            r4 = r4 & r15
        Lef:
            r2 = r3
        Lf0:
            r7 = r12
            r14 = r13
        Lf2:
            r23 = r10
            r10 = r4
            r3 = r23
            goto L135
        Lf8:
            if (r2 == 0) goto Lff
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L100
        Lff:
            r2 = r3
        L100:
            r3 = r35 & 2
            r14 = 6
            if (r3 == 0) goto L10d
            androidx.compose.material3.NavigationBarDefaults r3 = androidx.compose.material3.NavigationBarDefaults.INSTANCE
            long r5 = r3.getContainerColor(r1, r14)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L10d:
            r3 = r35 & 4
            if (r3 == 0) goto L11e
            androidx.compose.material3.MaterialTheme r3 = androidx.compose.material3.MaterialTheme.INSTANCE
            androidx.compose.material3.ColorScheme r3 = r3.getColorScheme(r1, r14)
            long r10 = androidx.compose.material3.ColorSchemeKt.m1608contentColorFor4WTKRHQ(r3, r5)
            r3 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r4 = r3
        L11e:
            if (r7 == 0) goto L127
            androidx.compose.material3.NavigationBarDefaults r3 = androidx.compose.material3.NavigationBarDefaults.INSTANCE
            float r3 = r3.m1938getElevationD9Ej5fM()
            r12 = r3
        L127:
            r3 = r35 & 16
            if (r3 == 0) goto Lf0
            androidx.compose.material3.NavigationBarDefaults r3 = androidx.compose.material3.NavigationBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r3 = r3.getWindowInsets(r1, r14)
            r4 = r4 & r15
            r14 = r3
            r7 = r12
            goto Lf2
        L135:
            r1.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L144
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.NavigationBar (NavigationBar.kt:116)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r11, r12)
        L144:
            androidx.compose.material3.NavigationBarKt$NavigationBar$1 r0 = new androidx.compose.material3.NavigationBarKt$NavigationBar$1
            r0.<init>(r14, r8)
            r11 = 54
            r12 = 105663120(0x64c4a90, float:3.8422915E-35)
            r13 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r12, r13, r0, r1, r11)
            r19 = r0
            kotlin.jvm.functions.Function2 r19 = (kotlin.jvm.functions.Function2) r19
            r0 = r10 & 14
            r11 = 12582912(0xc00000, float:1.7632415E-38)
            r0 = r0 | r11
            int r10 = r10 << 3
            r11 = r10 & 896(0x380, float:1.256E-42)
            r0 = r0 | r11
            r11 = r10 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r11
            r21 = r0 | r10
            r22 = 98
            r11 = 0
            r17 = 0
            r18 = 0
            r10 = r2
            r12 = r5
            r0 = r14
            r14 = r3
            r16 = r7
            r20 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r10, r11, r12, r14, r16, r17, r18, r19, r20, r21, r22)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L185
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L185:
            r13 = r0
            r10 = r3
        L187:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L1a3
            androidx.compose.material3.NavigationBarKt$NavigationBar$2 r14 = new androidx.compose.material3.NavigationBarKt$NavigationBar$2
            r0 = r14
            r1 = r2
            r2 = r5
            r4 = r10
            r6 = r7
            r7 = r13
            r8 = r32
            r9 = r34
            r10 = r35
            r0.<init>(r1, r2, r4, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r12.updateScope(r14)
        L1a3:
            return
    }

    public static final void NavigationBarItem(androidx.compose.foundation.layout.RowScope r32, boolean r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.ui.Modifier r36, boolean r37, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, boolean r39, androidx.compose.material3.NavigationBarItemColors r40, androidx.compose.foundation.interaction.MutableInteractionSource r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r2 = r33
            r11 = r43
            r12 = r44
            r0 = -663510974(0xffffffffd873a042, float:-1.0714785E15)
            r1 = r42
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(NavigationBarItem)P(8,7,3,6,2,5)179@8344L8,185@8576L633,215@9873L33,229@10315L24,217@9912L2687:NavigationBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r12
            if (r3 == 0) goto L1e
            r3 = r11 | 6
            r14 = r32
            goto L30
        L1e:
            r3 = r11 & 6
            r14 = r32
            if (r3 != 0) goto L2f
            boolean r3 = r1.changed(r14)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r11
            goto L30
        L2f:
            r3 = r11
        L30:
            r4 = r12 & 1
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L47
        L37:
            r4 = r11 & 48
            if (r4 != 0) goto L47
            boolean r4 = r1.changed(r2)
            if (r4 == 0) goto L44
            r4 = 32
            goto L46
        L44:
            r4 = 16
        L46:
            r3 = r3 | r4
        L47:
            r4 = r12 & 2
            if (r4 == 0) goto L50
            r3 = r3 | 384(0x180, float:5.38E-43)
            r15 = r34
            goto L62
        L50:
            r4 = r11 & 384(0x180, float:5.38E-43)
            r15 = r34
            if (r4 != 0) goto L62
            boolean r4 = r1.changedInstance(r15)
            if (r4 == 0) goto L5f
            r4 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r4 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r4
        L62:
            r4 = r12 & 4
            if (r4 == 0) goto L6b
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r10 = r35
            goto L7d
        L6b:
            r4 = r11 & 3072(0xc00, float:4.305E-42)
            r10 = r35
            if (r4 != 0) goto L7d
            boolean r4 = r1.changedInstance(r10)
            if (r4 == 0) goto L7a
            r4 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r4 = 1024(0x400, float:1.435E-42)
        L7c:
            r3 = r3 | r4
        L7d:
            r4 = r12 & 8
            if (r4 == 0) goto L84
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r5 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L97
            r5 = r36
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L93
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r6 = 8192(0x2000, float:1.148E-41)
        L95:
            r3 = r3 | r6
            goto L99
        L97:
            r5 = r36
        L99:
            r6 = r12 & 16
            r7 = 196608(0x30000, float:2.75506E-40)
            if (r6 == 0) goto La1
            r3 = r3 | r7
            goto Lb3
        La1:
            r7 = r7 & r11
            if (r7 != 0) goto Lb3
            r7 = r37
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto Laf
            r8 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r8 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r3 = r3 | r8
            goto Lb5
        Lb3:
            r7 = r37
        Lb5:
            r8 = r12 & 32
            r9 = 1572864(0x180000, float:2.204052E-39)
            if (r8 == 0) goto Lbd
            r3 = r3 | r9
            goto Ld0
        Lbd:
            r9 = r9 & r11
            if (r9 != 0) goto Ld0
            r9 = r38
            boolean r16 = r1.changedInstance(r9)
            if (r16 == 0) goto Lcb
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lcb:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r3 = r3 | r16
            goto Ld2
        Ld0:
            r9 = r38
        Ld2:
            r16 = r12 & 64
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r16 == 0) goto Ldd
            r3 = r3 | r17
            r13 = r39
            goto Lf0
        Ldd:
            r17 = r11 & r17
            r13 = r39
            if (r17 != 0) goto Lf0
            boolean r18 = r1.changed(r13)
            if (r18 == 0) goto Lec
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lee
        Lec:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lee:
            r3 = r3 | r18
        Lf0:
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r11 & r18
            if (r18 != 0) goto L10c
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto L105
            r0 = r40
            boolean r19 = r1.changed(r0)
            if (r19 == 0) goto L107
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto L109
        L105:
            r0 = r40
        L107:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        L109:
            r3 = r3 | r19
            goto L10e
        L10c:
            r0 = r40
        L10e:
            r0 = r12 & 256(0x100, float:3.59E-43)
            r19 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L119
            r3 = r3 | r19
            r5 = r41
            goto L12c
        L119:
            r19 = r11 & r19
            r5 = r41
            if (r19 != 0) goto L12c
            boolean r19 = r1.changed(r5)
            if (r19 == 0) goto L128
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12a
        L128:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L12a:
            r3 = r3 | r19
        L12c:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r5 = r3 & r19
            r7 = 306783378(0x12492492, float:6.3469493E-28)
            if (r5 != r7) goto L14c
            boolean r5 = r1.getSkipping()
            if (r5 != 0) goto L13d
            goto L14c
        L13d:
            r1.skipToGroupEnd()
            r5 = r36
            r6 = r37
            r10 = r41
            r7 = r9
            r8 = r13
            r9 = r40
            goto L48e
        L14c:
            r1.startDefaults()
            r5 = r11 & 1
            r7 = 6
            r9 = 1
            if (r5 == 0) goto L175
            boolean r5 = r1.getDefaultsInvalid()
            if (r5 == 0) goto L15c
            goto L175
        L15c:
            r1.skipToGroupEnd()
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L167
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r3 = r3 & r0
        L167:
            r0 = r36
            r8 = r38
            r6 = r40
            r19 = r41
            r5 = r3
            r16 = r13
            r13 = r37
            goto L1b3
        L175:
            if (r4 == 0) goto L17c
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L17e
        L17c:
            r4 = r36
        L17e:
            if (r6 == 0) goto L182
            r5 = r9
            goto L184
        L182:
            r5 = r37
        L184:
            if (r8 == 0) goto L188
            r6 = 0
            goto L18a
        L188:
            r6 = r38
        L18a:
            if (r16 == 0) goto L18d
            r13 = r9
        L18d:
            r8 = r12 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L19d
            androidx.compose.material3.NavigationBarItemDefaults r8 = androidx.compose.material3.NavigationBarItemDefaults.INSTANCE
            androidx.compose.material3.NavigationBarItemColors r8 = r8.colors(r1, r7)
            r16 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r3 = r3 & r16
            goto L19f
        L19d:
            r8 = r40
        L19f:
            if (r0 == 0) goto L1a7
            r0 = r4
            r16 = r13
            r19 = 0
            goto L1ac
        L1a7:
            r19 = r41
            r0 = r4
            r16 = r13
        L1ac:
            r13 = r5
            r5 = r3
            r31 = r8
            r8 = r6
            r6 = r31
        L1b3:
            r1.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1c5
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:181)"
            r7 = -663510974(0xffffffffd873a042, float:-1.0714785E15)
            androidx.compose.runtime.ComposerKt.traceEventStart(r7, r5, r3, r4)
        L1c5:
            r3 = -103235253(0xfffffffff9d8c14b, float:-1.4068207E35)
            r1.startReplaceGroup(r3)
            java.lang.String r3 = "183@8495L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            java.lang.String r7 = "CC(remember):NavigationBar.kt#9igjgp"
            if (r19 != 0) goto L1f4
            r3 = -103234602(0xfffffffff9d8c3d6, float:-1.4068852E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r7)
            java.lang.Object r3 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r3 != r4) goto L1ed
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r1.updateRememberedValue(r3)
        L1ed:
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = (androidx.compose.foundation.interaction.MutableInteractionSource) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r4 = r3
            goto L1f6
        L1f4:
            r4 = r19
        L1f6:
            r1.endReplaceGroup()
            androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1 r3 = new androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledIcon$1
            r36 = r3
            r37 = r6
            r38 = r33
            r39 = r13
            r40 = r8
            r41 = r16
            r42 = r35
            r36.<init>(r37, r38, r39, r40, r41, r42)
            r10 = -1419576100(0xffffffffab62fcdc, float:-8.064224E-13)
            r21 = r5
            r5 = 54
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r9, r3, r1, r5)
            r22 = r3
            kotlin.jvm.functions.Function2 r22 = (kotlin.jvm.functions.Function2) r22
            r3 = -103209106(0xfffffffff9d9276e, float:-1.4094102E35)
            r1.startReplaceGroup(r3)
            java.lang.String r3 = "*200@9305L535"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            if (r8 != 0) goto L22b
            r23 = 0
            goto L23b
        L22b:
            androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1 r3 = new androidx.compose.material3.NavigationBarKt$NavigationBarItem$styledLabel$1$1
            r3.<init>(r6, r2, r13, r8)
            r10 = 1644987592(0x620c84c8, float:6.48028E20)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r9, r3, r1, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r23 = r3
        L23b:
            r1.endReplaceGroup()
            r3 = -103190512(0xfffffffff9d97010, float:-1.4112516E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r7)
            java.lang.Object r3 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            r5 = 0
            if (r3 != r10) goto L258
            androidx.compose.runtime.MutableIntState r3 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r5)
            r1.updateRememberedValue(r3)
        L258:
            r10 = r3
            androidx.compose.runtime.MutableIntState r10 = (androidx.compose.runtime.MutableIntState) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.semantics.Role$Companion r3 = androidx.compose.ui.semantics.Role.Companion
            int r3 = r3.m5600getTabo7Vup1c()
            r25 = 0
            androidx.compose.ui.semantics.Role r3 = androidx.compose.ui.semantics.Role.m5587boximpl(r3)
            r36 = r0
            r37 = r33
            r38 = r4
            r39 = r25
            r40 = r13
            r41 = r3
            r42 = r34
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.selection.SelectableKt.m932selectableO2vRcR0(r36, r37, r38, r39, r40, r41, r42)
            r5 = 0
            r25 = r0
            float r0 = androidx.compose.material3.NavigationBarKt.NavigationBarHeight
            r26 = r4
            r4 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m711defaultMinSizeVpY3zN4$default(r3, r5, r0, r9, r4)
            r3 = 2
            r4 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r27 = 0
            r36 = r32
            r37 = r0
            r38 = r5
            r39 = r27
            r40 = r3
            r41 = r4
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.RowScope.weight$default(r36, r37, r38, r39, r40, r41)
            r3 = -103176377(0xfffffffff9d9a747, float:-1.4126515E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r7)
            java.lang.Object r3 = r1.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r3 != r4) goto L2ba
            androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1 r3 = new androidx.compose.material3.NavigationBarKt$NavigationBarItem$1$1
            r3.<init>(r10)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r1.updateRememberedValue(r3)
        L2ba:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnRemeasuredModifierKt.onSizeChanged(r0, r3)
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r3 = r3.getCenter()
            r4 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r5 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r5)
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r3, r9)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r5 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r4, r5)
            r4 = 0
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r4)
            androidx.compose.runtime.CompositionLocalMap r4 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r27 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r27.getConstructor()
            r36 = r6
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r37 = r7
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r7)
            androidx.compose.runtime.Applier r6 = r1.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L307
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L307:
            r1.startReusableNode()
            boolean r6 = r1.getInserting()
            if (r6 == 0) goto L314
            r1.createNode(r9)
            goto L317
        L314:
            r1.useNode()
        L317:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r3, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r4 = r6.getInserting()
            if (r4 != 0) goto L347
            java.lang.Object r4 = r6.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            if (r4 != 0) goto L355
        L347:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            r6.updateRememberedValue(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            r6.apply(r4, r3)
        L355:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r0, r3)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r3 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r3)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -1652122706(0xffffffff9d869bae, float:-3.5630474E-21)
            java.lang.String r3 = "C234@10492L157,*243@10933L7,249@11215L128,256@11558L293,264@11900L395,281@12555L27,275@12305L288:NavigationBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r3)
            if (r2 == 0) goto L377
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L378
        L377:
            r0 = 0
        L378:
            r3 = r0
            r0 = 100
            r4 = 0
            r5 = 6
            r9 = 0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r0, r4, r9, r5, r9)
            r4 = r0
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r0 = 48
            r18 = 28
            r5 = 0
            r6 = 0
            r7 = 0
            r28 = r26
            r20 = r21
            r29 = r36
            r30 = r37
            r21 = r8
            r8 = r1
            r24 = r9
            r9 = r0
            r0 = r10
            r2 = r24
            r10 = r18
            androidx.compose.runtime.State r3 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r5 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r6 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r6)
            java.lang.Object r4 = r1.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.unit.Density r4 = (androidx.compose.ui.unit.Density) r4
            androidx.compose.material3.tokens.NavigationBarTokens r5 = androidx.compose.material3.tokens.NavigationBarTokens.INSTANCE
            float r5 = r5.m2999getActiveIndicatorWidthD9Ej5fM()
            int r5 = r4.mo367roundToPx0680j_4(r5)
            int r0 = NavigationBarItem$lambda$3(r0)
            int r0 = r0 - r5
            float r0 = (float) r0
            r5 = 2
            float r5 = (float) r5
            float r0 = r0 / r5
            float r5 = androidx.compose.material3.NavigationBarKt.IndicatorVerticalOffset
            float r4 = r4.mo373toPx0680j_4(r5)
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r0 = 2024938414(0x78b21bae, float:2.8899695E34)
            r6 = r30
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r6)
            r0 = r28
            boolean r7 = r1.changed(r0)
            boolean r8 = r1.changed(r4)
            r7 = r7 | r8
            java.lang.Object r8 = r1.rememberedValue()
            if (r7 != 0) goto L3fa
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r8 != r7) goto L404
        L3fa:
            androidx.compose.material3.internal.MappedInteractionSource r8 = new androidx.compose.material3.internal.MappedInteractionSource
            androidx.compose.foundation.interaction.InteractionSource r0 = (androidx.compose.foundation.interaction.InteractionSource) r0
            r8.<init>(r0, r4, r2)
            r1.updateRememberedValue(r8)
        L404:
            androidx.compose.material3.internal.MappedInteractionSource r8 = (androidx.compose.material3.internal.MappedInteractionSource) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1 r0 = new androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicatorRipple$1
            r0.<init>(r8)
            r2 = 691730997(0x293afa35, float:4.1517317E-14)
            r4 = 54
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r5, r0, r1, r4)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1 r2 = new androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$indicator$1
            r10 = r29
            r2.<init>(r3, r10)
            r7 = -474426875(0xffffffffe3b8d205, float:-6.818669E21)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r5, r2, r1, r4)
            r4 = r2
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r2 = 2024981193(0x78b2c2c9, float:2.900561E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r2, r6)
            boolean r2 = r1.changed(r3)
            java.lang.Object r5 = r1.rememberedValue()
            if (r2 != 0) goto L443
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r5 != r2) goto L44e
        L443:
            androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1 r2 = new androidx.compose.material3.NavigationBarKt$NavigationBarItem$2$2$1
            r2.<init>(r3)
            r5 = r2
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r1.updateRememberedValue(r5)
        L44e:
            r8 = r5
            kotlin.jvm.functions.Function0 r8 = (kotlin.jvm.functions.Function0) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            int r2 = r20 >> 9
            r3 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r3
            r2 = r2 | 438(0x1b6, float:6.14E-43)
            r3 = r0
            r5 = r22
            r6 = r23
            r7 = r16
            r9 = r1
            r0 = r10
            r10 = r2
            NavigationBarItemLayout(r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L484
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L484:
            r9 = r0
            r6 = r13
            r8 = r16
            r10 = r19
            r7 = r21
            r5 = r25
        L48e:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L4ae
            androidx.compose.material3.NavigationBarKt$NavigationBarItem$3 r16 = new androidx.compose.material3.NavigationBarKt$NavigationBarItem$3
            r0 = r16
            r1 = r32
            r2 = r33
            r3 = r34
            r4 = r35
            r11 = r43
            r12 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13.updateScope(r0)
        L4ae:
            return
    }

    private static final int NavigationBarItem$lambda$3(androidx.compose.runtime.MutableIntState r0) {
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private static final void NavigationBarItem$lambda$4(androidx.compose.runtime.MutableIntState r0, int r1) {
            r0.setIntValue(r1)
            return
    }

    private static final void NavigationBarItemLayout(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, boolean r24, kotlin.jvm.functions.Function0<java.lang.Float> r25, androidx.compose.runtime.Composer r26, int r27) {
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r27
            r0 = -1427075886(0xffffffffaaf08cd2, float:-4.2730278E-13)
            r8 = r26
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r9 = "C(NavigationBarItemLayout)P(4,3,2,5)532@23467L1717,517@23004L2180:NavigationBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r9)
            r9 = r7 & 6
            if (r9 != 0) goto L2b
            boolean r9 = r8.changedInstance(r1)
            if (r9 == 0) goto L28
            r9 = 4
            goto L29
        L28:
            r9 = 2
        L29:
            r9 = r9 | r7
            goto L2c
        L2b:
            r9 = r7
        L2c:
            r11 = r7 & 48
            if (r11 != 0) goto L3c
            boolean r11 = r8.changedInstance(r2)
            if (r11 == 0) goto L39
            r11 = 32
            goto L3b
        L39:
            r11 = 16
        L3b:
            r9 = r9 | r11
        L3c:
            r11 = r7 & 384(0x180, float:5.38E-43)
            if (r11 != 0) goto L4c
            boolean r11 = r8.changedInstance(r3)
            if (r11 == 0) goto L49
            r11 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r11 = 128(0x80, float:1.8E-43)
        L4b:
            r9 = r9 | r11
        L4c:
            r11 = r7 & 3072(0xc00, float:4.305E-42)
            r12 = 2048(0x800, float:2.87E-42)
            if (r11 != 0) goto L5d
            boolean r11 = r8.changedInstance(r4)
            if (r11 == 0) goto L5a
            r11 = r12
            goto L5c
        L5a:
            r11 = 1024(0x400, float:1.435E-42)
        L5c:
            r9 = r9 | r11
        L5d:
            r11 = r7 & 24576(0x6000, float:3.4438E-41)
            r13 = 16384(0x4000, float:2.2959E-41)
            if (r11 != 0) goto L6e
            boolean r11 = r8.changed(r5)
            if (r11 == 0) goto L6b
            r11 = r13
            goto L6d
        L6b:
            r11 = 8192(0x2000, float:1.148E-41)
        L6d:
            r9 = r9 | r11
        L6e:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r7
            r14 = 131072(0x20000, float:1.83671E-40)
            if (r11 != 0) goto L80
            boolean r11 = r8.changedInstance(r6)
            if (r11 == 0) goto L7d
            r11 = r14
            goto L7f
        L7d:
            r11 = 65536(0x10000, float:9.1835E-41)
        L7f:
            r9 = r9 | r11
        L80:
            r11 = 74899(0x12493, float:1.04956E-40)
            r11 = r11 & r9
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r11 != r15) goto L97
            boolean r11 = r8.getSkipping()
            if (r11 != 0) goto L90
            goto L97
        L90:
            r8.skipToGroupEnd()
            r7 = r6
            r6 = r5
            goto L3a9
        L97:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto La3
            r11 = -1
            java.lang.String r15 = "androidx.compose.material3.NavigationBarItemLayout (NavigationBar.kt:516)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r9, r11, r15)
        La3:
            r0 = -96239762(0xfffffffffa437f6e, float:-2.5377062E35)
            java.lang.String r11 = "CC(remember):NavigationBar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r11)
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r9
            r15 = 0
            if (r0 != r14) goto Lb4
            r16 = 1
            goto Lb6
        Lb4:
            r16 = r15
        Lb6:
            r10 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r10 != r12) goto Lbc
            r10 = 1
            goto Lbd
        Lbc:
            r10 = r15
        Lbd:
            r10 = r16 | r10
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r9
            if (r12 != r13) goto Lc8
            r16 = 1
            goto Lca
        Lc8:
            r16 = r15
        Lca:
            r10 = r10 | r16
            java.lang.Object r14 = r8.rememberedValue()
            if (r10 != 0) goto Lda
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r14 != r10) goto Le5
        Lda:
            androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$2$1 r10 = new androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$2$1
            r10.<init>(r6, r4, r5)
            r14 = r10
            androidx.compose.ui.layout.MeasurePolicy r14 = (androidx.compose.ui.layout.MeasurePolicy) r14
            r8.updateRememberedValue(r14)
        Le5:
            androidx.compose.ui.layout.MeasurePolicy r14 = (androidx.compose.ui.layout.MeasurePolicy) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r13 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r10, r13)
            androidx.compose.ui.Modifier$Companion r17 = androidx.compose.ui.Modifier.Companion
            r10 = r17
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
            int r17 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r15)
            androidx.compose.runtime.CompositionLocalMap r15 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r10 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r18 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r18.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r6)
            androidx.compose.runtime.Applier r5 = r8.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L11d
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L11d:
            r8.startReusableNode()
            boolean r5 = r8.getInserting()
            if (r5 == 0) goto L12a
            r8.createNode(r7)
            goto L12d
        L12a:
            r8.useNode()
        L12d:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r14, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r15, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r14 = r5.getInserting()
            if (r14 != 0) goto L15d
            java.lang.Object r14 = r5.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r17)
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 != 0) goto L16b
        L15d:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r17)
            r5.updateRememberedValue(r14)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r17)
            r5.apply(r14, r7)
        L16b:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r10, r7)
            r5 = -656695659(0xffffffffd8db9e95, float:-1.9317932E15)
            java.lang.String r7 = "C518@23021L17,519@23047L11,521@23068L50:NavigationBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r7)
            r5 = r9 & 14
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r1.invoke(r8, r5)
            int r5 = r9 >> 3
            r5 = r5 & 14
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r2.invoke(r8, r5)
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            java.lang.String r7 = "icon"
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r5, r7)
            r7 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r10 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r7, r10)
            androidx.compose.ui.Alignment$Companion r14 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r14 = r14.getTopStart()
            r15 = 0
            androidx.compose.ui.layout.MeasurePolicy r14 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r14, r15)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r7, r13)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r15)
            androidx.compose.runtime.CompositionLocalMap r15 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r19 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r1 = r19.getConstructor()
            r2 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r6)
            androidx.compose.runtime.Applier r2 = r8.getApplier()
            boolean r2 = r2 instanceof androidx.compose.runtime.Applier
            if (r2 != 0) goto L1d6
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1d6:
            r8.startReusableNode()
            boolean r2 = r8.getInserting()
            if (r2 == 0) goto L1e3
            r8.createNode(r1)
            goto L1e6
        L1e3:
            r8.useNode()
        L1e6:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r14, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r15, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r14 = r1.getInserting()
            if (r14 != 0) goto L216
            java.lang.Object r14 = r1.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r7)
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 != 0) goto L224
        L216:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r7)
            r1.updateRememberedValue(r14)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.apply(r7, r2)
        L224:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r5, r2)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r5 = (androidx.compose.foundation.layout.BoxScope) r5
            r5 = -2034219770(0xffffffff86c04506, float:-7.2323794E-35)
            java.lang.String r7 = "C521@23110L6:NavigationBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r7)
            int r5 = r9 >> 6
            r5 = r5 & 14
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3.invoke(r8, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r8.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r5 = 1087198243(0x40cd5423, float:6.4165206)
            r8.startReplaceGroup(r5)
            java.lang.String r5 = "526@23253L60,524@23161L288"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r5)
            if (r4 == 0) goto L38d
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            java.lang.String r7 = "label"
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r5, r7)
            r7 = 1087201972(0x40cd62b4, float:6.4182987)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r7, r11)
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r12 != r7) goto L283
            r7 = 131072(0x20000, float:1.83671E-40)
            r15 = 1
            goto L286
        L283:
            r7 = 131072(0x20000, float:1.83671E-40)
            r15 = 0
        L286:
            if (r0 != r7) goto L28a
            r0 = 1
            goto L28b
        L28a:
            r0 = 0
        L28b:
            r0 = r0 | r15
            java.lang.Object r7 = r8.rememberedValue()
            if (r0 != 0) goto L2a5
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L29b
            goto L2a5
        L29b:
            r11 = r6
            r0 = r7
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r6 = r24
            r7 = r25
            goto L2b7
        L2a5:
            androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$1$2$1 r0 = new androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$1$2$1
            r7 = r25
            r11 = r6
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r6 = r24
            r0.<init>(r6, r7)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r8.updateRememberedValue(r0)
        L2b7:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r5, r0)
            float r5 = androidx.compose.material3.NavigationBarKt.NavigationBarItemHorizontalPadding
            r14 = 2
            float r15 = (float) r14
            float r5 = r5 / r15
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            r15 = 0
            r1 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r0, r5, r15, r14, r1)
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r10)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            r5 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r5)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r10, r13)
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r5)
            androidx.compose.runtime.CompositionLocalMap r10 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r13.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r12, r11)
            androidx.compose.runtime.Applier r11 = r8.getApplier()
            boolean r11 = r11 instanceof androidx.compose.runtime.Applier
            if (r11 != 0) goto L306
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L306:
            r8.startReusableNode()
            boolean r11 = r8.getInserting()
            if (r11 == 0) goto L313
            r8.createNode(r13)
            goto L316
        L313:
            r8.useNode()
        L316:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r1, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r10, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r10 = r11.getInserting()
            if (r10 != 0) goto L346
            java.lang.Object r10 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r5)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L354
        L346:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            r11.updateRememberedValue(r10)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r11.apply(r5, r1)
        L354:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -2033904283(0xffffffff86c51565, float:-7.41346E-35)
            java.lang.String r1 = "C529@23428L7:NavigationBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r1)
            int r0 = r9 >> 9
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.invoke(r8, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r8.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            goto L391
        L38d:
            r6 = r24
            r7 = r25
        L391:
            r8.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r8.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3a9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3a9:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto L3c8
            androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$3 r9 = new androidx.compose.material3.NavigationBarKt$NavigationBarItemLayout$3
            r0 = r9
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L3c8:
            return
    }

    public static final /* synthetic */ void access$NavigationBarItem$lambda$4(androidx.compose.runtime.MutableIntState r0, int r1) {
            NavigationBarItem$lambda$4(r0, r1)
            return
    }

    public static final /* synthetic */ void access$NavigationBarItemLayout(kotlin.jvm.functions.Function2 r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function2 r2, kotlin.jvm.functions.Function2 r3, boolean r4, kotlin.jvm.functions.Function0 r5, androidx.compose.runtime.Composer r6, int r7) {
            NavigationBarItemLayout(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static final /* synthetic */ float access$getIndicatorHorizontalPadding$p() {
            float r0 = androidx.compose.material3.NavigationBarKt.IndicatorHorizontalPadding
            return r0
    }

    public static final /* synthetic */ float access$getNavigationBarHeight$p() {
            float r0 = androidx.compose.material3.NavigationBarKt.NavigationBarHeight
            return r0
    }

    /* renamed from: access$placeIcon-X9ElhV4  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m1954access$placeIconX9ElhV4(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.ui.layout.Placeable r2, androidx.compose.ui.layout.Placeable r3, long r4) {
            androidx.compose.ui.layout.MeasureResult r0 = m1956placeIconX9ElhV4(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: access$placeLabelAndIcon-zUg2_y0  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m1955access$placeLabelAndIconzUg2_y0(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.ui.layout.Placeable r2, androidx.compose.ui.layout.Placeable r3, androidx.compose.ui.layout.Placeable r4, long r5, boolean r7, float r8) {
            androidx.compose.ui.layout.MeasureResult r0 = m1957placeLabelAndIconzUg2_y0(r0, r1, r2, r3, r4, r5, r7, r8)
            return r0
    }

    public static final float getIndicatorVerticalPadding() {
            float r0 = androidx.compose.material3.NavigationBarKt.IndicatorVerticalPadding
            return r0
    }

    public static final float getNavigationBarIndicatorToLabelPadding() {
            float r0 = androidx.compose.material3.NavigationBarKt.NavigationBarIndicatorToLabelPadding
            return r0
    }

    public static final float getNavigationBarItemHorizontalPadding() {
            float r0 = androidx.compose.material3.NavigationBarKt.NavigationBarItemHorizontalPadding
            return r0
    }

    /* renamed from: placeIcon-X9ElhV4  reason: not valid java name */
    private static final androidx.compose.ui.layout.MeasureResult m1956placeIconX9ElhV4(androidx.compose.ui.layout.MeasureScope r14, androidx.compose.ui.layout.Placeable r15, androidx.compose.ui.layout.Placeable r16, androidx.compose.ui.layout.Placeable r17, long r18) {
            int r10 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r18)
            float r0 = androidx.compose.material3.NavigationBarKt.NavigationBarHeight
            r11 = r14
            int r0 = r14.mo367roundToPx0680j_4(r0)
            r1 = r18
            int r12 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r1, r0)
            int r0 = r15.getWidth()
            int r0 = r10 - r0
            int r3 = r0 / 2
            int r0 = r15.getHeight()
            int r0 = r12 - r0
            int r4 = r0 / 2
            int r0 = r16.getWidth()
            int r0 = r10 - r0
            int r6 = r0 / 2
            int r0 = r16.getHeight()
            int r0 = r12 - r0
            int r7 = r0 / 2
            androidx.compose.material3.NavigationBarKt$placeIcon$1 r13 = new androidx.compose.material3.NavigationBarKt$placeIcon$1
            r0 = r13
            r1 = r17
            r2 = r15
            r5 = r16
            r8 = r10
            r9 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r4 = r13
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r14
            r1 = r10
            r2 = r12
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    /* renamed from: placeLabelAndIcon-zUg2_y0  reason: not valid java name */
    private static final androidx.compose.ui.layout.MeasureResult m1957placeLabelAndIconzUg2_y0(androidx.compose.ui.layout.MeasureScope r19, androidx.compose.ui.layout.Placeable r20, androidx.compose.ui.layout.Placeable r21, androidx.compose.ui.layout.Placeable r22, androidx.compose.ui.layout.Placeable r23, long r24, boolean r26, float r27) {
            r15 = r19
            int r0 = r21.getHeight()
            float r0 = (float) r0
            float r1 = androidx.compose.material3.NavigationBarKt.IndicatorVerticalPadding
            float r2 = r15.mo373toPx0680j_4(r1)
            float r0 = r0 + r2
            float r2 = androidx.compose.material3.NavigationBarKt.NavigationBarIndicatorToLabelPadding
            float r3 = r15.mo373toPx0680j_4(r2)
            float r0 = r0 + r3
            int r3 = r20.getHeight()
            float r3 = (float) r3
            float r0 = r0 + r3
            int r3 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r24)
            float r3 = (float) r3
            float r3 = r3 - r0
            r4 = 2
            float r5 = (float) r4
            float r3 = r3 / r5
            float r6 = r15.mo373toPx0680j_4(r1)
            float r10 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r6)
            float r3 = r10 * r5
            float r0 = r0 + r3
            if (r26 == 0) goto L33
            r3 = r10
            goto L3b
        L33:
            int r3 = r21.getHeight()
            float r3 = (float) r3
            float r3 = r0 - r3
            float r3 = r3 / r5
        L3b:
            float r3 = r3 - r10
            r5 = 1
            float r5 = (float) r5
            float r5 = r5 - r27
            float r7 = r3 * r5
            int r3 = r21.getHeight()
            float r3 = (float) r3
            float r3 = r3 + r10
            float r5 = r15.mo373toPx0680j_4(r1)
            float r3 = r3 + r5
            float r2 = r15.mo373toPx0680j_4(r2)
            float r6 = r3 + r2
            int r16 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r24)
            int r2 = r20.getWidth()
            int r2 = r16 - r2
            int r5 = r2 / 2
            int r2 = r21.getWidth()
            int r2 = r16 - r2
            int r9 = r2 / 2
            int r2 = r22.getWidth()
            int r2 = r16 - r2
            int r12 = r2 / 2
            float r1 = r15.mo373toPx0680j_4(r1)
            float r13 = r10 - r1
            int r17 = kotlin.math.MathKt.roundToInt(r0)
            androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1 r18 = new androidx.compose.material3.NavigationBarKt$placeLabelAndIcon$1
            r0 = r18
            r1 = r23
            r2 = r26
            r3 = r27
            r4 = r20
            r8 = r21
            r11 = r22
            r14 = r16
            r15 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = r18
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1 = 4
            r2 = 0
            r3 = 0
            r20 = r16
            r21 = r17
            r22 = r3
            r23 = r0
            r24 = r1
            r25 = r2
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r19, r20, r21, r22, r23, r24, r25)
            return r0
    }
}
