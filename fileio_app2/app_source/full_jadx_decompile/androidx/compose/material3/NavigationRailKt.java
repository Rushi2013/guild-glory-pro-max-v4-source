package androidx.compose.material3;
/* compiled from: NavigationRail.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001az\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2 \b\u0002\u0010\u001d\u001a\u001a\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u001e¢\u0006\u0002\b ¢\u0006\u0002\b!2\b\b\u0002\u0010\"\u001a\u00020#2\u001c\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00170\u001e¢\u0006\u0002\b ¢\u0006\u0002\b!H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a\u0081\u0001\u0010'\u001a\u00020\u00172\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170+2\u0011\u0010,\u001a\r\u0012\u0004\u0012\u00020\u00170+¢\u0006\u0002\b 2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010-\u001a\u00020)2\u0015\b\u0002\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010+¢\u0006\u0002\b 2\b\b\u0002\u0010/\u001a\u00020)2\b\b\u0002\u00100\u001a\u0002012\n\b\u0002\u00102\u001a\u0004\u0018\u000103H\u0007¢\u0006\u0002\u00104\u001aq\u00105\u001a\u00020\u00172\u0011\u00106\u001a\r\u0012\u0004\u0012\u00020\u00170+¢\u0006\u0002\b 2\u0011\u00107\u001a\r\u0012\u0004\u0012\u00020\u00170+¢\u0006\u0002\b 2\u0011\u0010,\u001a\r\u0012\u0004\u0012\u00020\u00170+¢\u0006\u0002\b 2\u0013\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\u0017\u0018\u00010+¢\u0006\u0002\b 2\u0006\u0010/\u001a\u00020)2\f\u00108\u001a\b\u0012\u0004\u0012\u0002090+H\u0003¢\u0006\u0002\u0010:\u001a8\u0010;\u001a\u00020<*\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010?2\u0006\u0010B\u001a\u00020CH\u0002ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u001aP\u0010F\u001a\u00020<*\u00020=2\u0006\u0010G\u001a\u00020?2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?2\b\u0010A\u001a\u0004\u0018\u00010?2\u0006\u0010B\u001a\u00020C2\u0006\u0010/\u001a\u00020)2\u0006\u00108\u001a\u000209H\u0002ø\u0001\u0000¢\u0006\u0004\bH\u0010I\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0010\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\f\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\"\u0016\u0010\r\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u000f\"\u0016\u0010\u0010\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0011\u0010\u000f\"\u0016\u0010\u0012\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0013\u0010\u000f\"\u0016\u0010\u0014\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0015\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006J²\u0006\n\u0010K\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010L\u001a\u00020\u001bX\u008a\u0084\u0002"}, d2 = {"IconLayoutIdTag", "", "IndicatorHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "IndicatorLayoutIdTag", "IndicatorRippleLayoutIdTag", "IndicatorVerticalPaddingNoLabel", "IndicatorVerticalPaddingWithLabel", "ItemAnimationDurationMillis", "", "LabelLayoutIdTag", "NavigationRailHeaderPadding", "NavigationRailItemHeight", "getNavigationRailItemHeight", "()F", "NavigationRailItemVerticalPadding", "getNavigationRailItemVerticalPadding", "NavigationRailItemWidth", "getNavigationRailItemWidth", "NavigationRailVerticalPadding", "getNavigationRailVerticalPadding", "NavigationRail", "", "modifier", "Landroidx/compose/ui/Modifier;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "header", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "content", "NavigationRail-qi6gXK8", "(Landroidx/compose/ui/Modifier;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "NavigationRailItem", "selected", "", "onClick", "Lkotlin/Function0;", "icon", "enabled", "label", "alwaysShowLabel", "colors", "Landroidx/compose/material3/NavigationRailItemColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/NavigationRailItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "NavigationRailItemLayout", "indicatorRipple", "indicator", "animationProgress", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "placeIcon", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "iconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "indicatorRipplePlaceable", "indicatorPlaceable", "constraints", "Landroidx/compose/ui/unit/Constraints;", "placeIcon-X9ElhV4", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndIcon", "labelPlaceable", "placeLabelAndIcon-zUg2_y0", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JZF)Landroidx/compose/ui/layout/MeasureResult;", "material3_release", "iconColor", "textColor"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationRailKt {
    private static final java.lang.String IconLayoutIdTag = "icon";
    private static final float IndicatorHorizontalPadding = 0.0f;
    private static final java.lang.String IndicatorLayoutIdTag = "indicator";
    private static final java.lang.String IndicatorRippleLayoutIdTag = "indicatorRipple";
    private static final float IndicatorVerticalPaddingNoLabel = 0.0f;
    private static final float IndicatorVerticalPaddingWithLabel = 0.0f;
    private static final int ItemAnimationDurationMillis = 150;
    private static final java.lang.String LabelLayoutIdTag = "label";
    private static final float NavigationRailHeaderPadding = 0.0f;
    private static final float NavigationRailItemHeight = 0.0f;
    private static final float NavigationRailItemVerticalPadding = 0.0f;
    private static final float NavigationRailItemWidth = 0.0f;
    private static final float NavigationRailVerticalPadding = 0.0f;

    static {
            r0 = 4
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationRailKt.NavigationRailVerticalPadding = r1
            r1 = 8
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.NavigationRailKt.NavigationRailHeaderPadding = r1
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r1 = r1.m3012getContainerWidthD9Ej5fM()
            androidx.compose.material3.NavigationRailKt.NavigationRailItemWidth = r1
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r1 = r1.m3015getNoLabelActiveIndicatorHeightD9Ej5fM()
            androidx.compose.material3.NavigationRailKt.NavigationRailItemHeight = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationRailKt.NavigationRailItemVerticalPadding = r0
            androidx.compose.material3.tokens.NavigationRailTokens r0 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r0 = r0.m3010getActiveIndicatorWidthD9Ej5fM()
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r1 = r1.m3013getIconSizeD9Ej5fM()
            float r0 = r0 - r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r1 = 2
            float r1 = (float) r1
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationRailKt.IndicatorHorizontalPadding = r0
            androidx.compose.material3.tokens.NavigationRailTokens r0 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r0 = r0.m3009getActiveIndicatorHeightD9Ej5fM()
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r2 = r2.m3013getIconSizeD9Ej5fM()
            float r0 = r0 - r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingWithLabel = r0
            androidx.compose.material3.tokens.NavigationRailTokens r0 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r0 = r0.m3015getNoLabelActiveIndicatorHeightD9Ej5fM()
            androidx.compose.material3.tokens.NavigationRailTokens r2 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r2 = r2.m3013getIconSizeD9Ej5fM()
            float r0 = r0 - r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r0 = r0 / r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingNoLabel = r0
            return
    }

    /* renamed from: NavigationRail-qi6gXK8  reason: not valid java name */
    public static final void m2015NavigationRailqi6gXK8(androidx.compose.ui.Modifier r25, long r26, long r28, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.foundation.layout.WindowInsets r31, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r8 = r32
            r9 = r34
            r0 = 118552648(0x710f848, float:1.0906319E-34)
            r1 = r33
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(NavigationRail)P(4,0:c#ui.graphics.Color,2:c#ui.graphics.Color,3,5)113@5242L14,114@5284L31,116@5431L12,123@5614L618,119@5501L731:NavigationRail.kt#uh7d8r"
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
            boolean r13 = r1.changedInstance(r12)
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
            goto L17b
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
            goto L12e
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
            androidx.compose.material3.NavigationRailDefaults r3 = androidx.compose.material3.NavigationRailDefaults.INSTANCE
            long r5 = r3.getContainerColor(r1, r14)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L10d:
            r3 = r35 & 4
            if (r3 == 0) goto L11c
            int r3 = r4 >> 3
            r3 = r3 & 14
            long r10 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r1, r3)
            r3 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r4 = r3
        L11c:
            if (r7 == 0) goto L120
            r3 = 0
            r12 = r3
        L120:
            r3 = r35 & 16
            if (r3 == 0) goto Lf0
            androidx.compose.material3.NavigationRailDefaults r3 = androidx.compose.material3.NavigationRailDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r3 = r3.getWindowInsets(r1, r14)
            r4 = r4 & r15
            r14 = r3
            r7 = r12
            goto Lf2
        L12e:
            r1.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L13d
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.NavigationRail (NavigationRail.kt:118)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r10, r11, r12)
        L13d:
            androidx.compose.material3.NavigationRailKt$NavigationRail$1 r0 = new androidx.compose.material3.NavigationRailKt$NavigationRail$1
            r0.<init>(r14, r7, r8)
            r11 = 54
            r12 = -2092683357(0xffffffff83442fa3, float:-5.7653907E-37)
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
            r10 = r10 & 7168(0x1c00, float:1.0045E-41)
            r21 = r0 | r10
            r22 = 114(0x72, float:1.6E-43)
            r11 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r10 = r2
            r12 = r5
            r0 = r14
            r14 = r3
            r20 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r10, r11, r12, r14, r16, r17, r18, r19, r20, r21, r22)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L179
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L179:
            r13 = r0
            r10 = r3
        L17b:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L197
            androidx.compose.material3.NavigationRailKt$NavigationRail$2 r14 = new androidx.compose.material3.NavigationRailKt$NavigationRail$2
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
        L197:
            return
    }

    public static final void NavigationRailItem(boolean r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.ui.Modifier r32, boolean r33, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, boolean r35, androidx.compose.material3.NavigationRailItemColors r36, androidx.compose.foundation.interaction.MutableInteractionSource r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r1 = r29
            r10 = r39
            r11 = r40
            r0 = -1533971045(0xffffffffa491759b, float:-6.308296E-17)
            r2 = r38
            androidx.compose.runtime.Composer r12 = r2.startRestartGroup(r0)
            java.lang.String r2 = "C(NavigationRailItem)P(8,7,3,6,2,5)179@8055L8,185@8288L633,215@9569L2776:NavigationRail.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1b
            r2 = r10 | 6
            goto L2b
        L1b:
            r2 = r10 & 6
            if (r2 != 0) goto L2a
            boolean r2 = r12.changed(r1)
            if (r2 == 0) goto L27
            r2 = 4
            goto L28
        L27:
            r2 = 2
        L28:
            r2 = r2 | r10
            goto L2b
        L2a:
            r2 = r10
        L2b:
            r3 = r11 & 2
            if (r3 == 0) goto L34
            r2 = r2 | 48
            r14 = r30
            goto L46
        L34:
            r3 = r10 & 48
            r14 = r30
            if (r3 != 0) goto L46
            boolean r3 = r12.changedInstance(r14)
            if (r3 == 0) goto L43
            r3 = 32
            goto L45
        L43:
            r3 = 16
        L45:
            r2 = r2 | r3
        L46:
            r3 = r11 & 4
            if (r3 == 0) goto L4f
            r2 = r2 | 384(0x180, float:5.38E-43)
            r15 = r31
            goto L61
        L4f:
            r3 = r10 & 384(0x180, float:5.38E-43)
            r15 = r31
            if (r3 != 0) goto L61
            boolean r3 = r12.changedInstance(r15)
            if (r3 == 0) goto L5e
            r3 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r3 = 128(0x80, float:1.8E-43)
        L60:
            r2 = r2 | r3
        L61:
            r3 = r11 & 8
            if (r3 == 0) goto L68
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L68:
            r4 = r10 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L7b
            r4 = r32
            boolean r5 = r12.changed(r4)
            if (r5 == 0) goto L77
            r5 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r5 = 1024(0x400, float:1.435E-42)
        L79:
            r2 = r2 | r5
            goto L7d
        L7b:
            r4 = r32
        L7d:
            r5 = r11 & 16
            if (r5 == 0) goto L84
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r6 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L97
            r6 = r33
            boolean r7 = r12.changed(r6)
            if (r7 == 0) goto L93
            r7 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r7 = 8192(0x2000, float:1.148E-41)
        L95:
            r2 = r2 | r7
            goto L99
        L97:
            r6 = r33
        L99:
            r7 = r11 & 32
            r8 = 196608(0x30000, float:2.75506E-40)
            if (r7 == 0) goto La1
            r2 = r2 | r8
            goto Lb3
        La1:
            r8 = r8 & r10
            if (r8 != 0) goto Lb3
            r8 = r34
            boolean r9 = r12.changedInstance(r8)
            if (r9 == 0) goto Laf
            r9 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r9 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r2 = r2 | r9
            goto Lb5
        Lb3:
            r8 = r34
        Lb5:
            r9 = r11 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r9 == 0) goto Lc0
            r2 = r2 | r16
            r13 = r35
            goto Ld3
        Lc0:
            r16 = r10 & r16
            r13 = r35
            if (r16 != 0) goto Ld3
            boolean r17 = r12.changed(r13)
            if (r17 == 0) goto Lcf
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r2 = r2 | r17
        Ld3:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r10 & r17
            if (r17 != 0) goto Lef
            r0 = r11 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Le8
            r0 = r36
            boolean r18 = r12.changed(r0)
            if (r18 == 0) goto Lea
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lec
        Le8:
            r0 = r36
        Lea:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lec:
            r2 = r2 | r18
            goto Lf1
        Lef:
            r0 = r36
        Lf1:
            r0 = r11 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfc
            r2 = r2 | r18
            r4 = r37
            goto L10f
        Lfc:
            r18 = r10 & r18
            r4 = r37
            if (r18 != 0) goto L10f
            boolean r18 = r12.changed(r4)
            if (r18 == 0) goto L10b
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10d
        L10b:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10d:
            r2 = r2 | r18
        L10f:
            r18 = 38347923(0x2492493, float:1.4777644E-37)
            r4 = r2 & r18
            r6 = 38347922(0x2492492, float:1.4777643E-37)
            if (r4 != r6) goto L12f
            boolean r4 = r12.getSkipping()
            if (r4 != 0) goto L120
            goto L12f
        L120:
            r12.skipToGroupEnd()
            r4 = r32
            r5 = r33
            r9 = r37
            r6 = r8
            r7 = r13
            r8 = r36
            goto L44c
        L12f:
            r12.startDefaults()
            r4 = r10 & 1
            r6 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r8 = 1
            if (r4 == 0) goto L157
            boolean r4 = r12.getDefaultsInvalid()
            if (r4 == 0) goto L141
            goto L157
        L141:
            r12.skipToGroupEnd()
            r0 = r11 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L149
            r2 = r2 & r6
        L149:
            r0 = r32
            r9 = r34
            r7 = r36
            r21 = r37
            r6 = r2
            r20 = r13
            r13 = r33
            goto L190
        L157:
            if (r3 == 0) goto L15e
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            goto L160
        L15e:
            r3 = r32
        L160:
            if (r5 == 0) goto L164
            r4 = r8
            goto L166
        L164:
            r4 = r33
        L166:
            if (r7 == 0) goto L16a
            r5 = 0
            goto L16c
        L16a:
            r5 = r34
        L16c:
            if (r9 == 0) goto L16f
            r13 = r8
        L16f:
            r7 = r11 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L17c
            androidx.compose.material3.NavigationRailItemDefaults r7 = androidx.compose.material3.NavigationRailItemDefaults.INSTANCE
            r9 = 6
            androidx.compose.material3.NavigationRailItemColors r7 = r7.colors(r12, r9)
            r2 = r2 & r6
            goto L17e
        L17c:
            r7 = r36
        L17e:
            if (r0 == 0) goto L188
            r6 = r2
            r0 = r3
            r9 = r5
            r20 = r13
            r21 = 0
            goto L18f
        L188:
            r21 = r37
            r6 = r2
            r0 = r3
            r9 = r5
            r20 = r13
        L18f:
            r13 = r4
        L190:
            r12.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1a2
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:181)"
            r4 = -1533971045(0xffffffffa491759b, float:-6.308296E-17)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r6, r2, r3)
        L1a2:
            r2 = -782588008(0xffffffffd15aa798, float:-5.8694664E10)
            r12.startReplaceGroup(r2)
            java.lang.String r2 = "183@8207L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r2)
            java.lang.String r5 = "CC(remember):NavigationRail.kt#9igjgp"
            if (r21 != 0) goto L1d1
            r2 = -782587357(0xffffffffd15aaa23, float:-5.869733E10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r5)
            java.lang.Object r2 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L1ca
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r12.updateRememberedValue(r2)
        L1ca:
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = (androidx.compose.foundation.interaction.MutableInteractionSource) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r4 = r2
            goto L1d3
        L1d1:
            r4 = r21
        L1d3:
            r12.endReplaceGroup()
            androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1 r2 = new androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledIcon$1
            r32 = r2
            r33 = r7
            r34 = r29
            r35 = r13
            r36 = r9
            r37 = r20
            r38 = r31
            r32.<init>(r33, r34, r35, r36, r37, r38)
            r3 = -1023357515(0xffffffffc300cdb5, float:-128.80354)
            r17 = r6
            r6 = 54
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r8, r2, r12, r6)
            r22 = r2
            kotlin.jvm.functions.Function2 r22 = (kotlin.jvm.functions.Function2) r22
            r2 = -782561860(0xffffffffd15b0dbc, float:-5.8801766E10)
            r12.startReplaceGroup(r2)
            java.lang.String r2 = "*200@9017L536"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r2)
            if (r9 != 0) goto L208
            r23 = 0
            goto L218
        L208:
            androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1 r2 = new androidx.compose.material3.NavigationRailKt$NavigationRailItem$styledLabel$1$1
            r2.<init>(r7, r1, r13, r9)
            r3 = -105269599(0xfffffffff9b9b6a1, float:-1.2053488E35)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r8, r2, r12, r6)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r23 = r2
        L218:
            r12.endReplaceGroup()
            androidx.compose.ui.semantics.Role$Companion r2 = androidx.compose.ui.semantics.Role.Companion
            int r2 = r2.m5600getTabo7Vup1c()
            r3 = 0
            androidx.compose.ui.semantics.Role r2 = androidx.compose.ui.semantics.Role.m5587boximpl(r2)
            r32 = r0
            r33 = r29
            r34 = r4
            r35 = r3
            r36 = r13
            r37 = r2
            r38 = r30
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.selection.SelectableKt.m932selectableO2vRcR0(r32, r33, r34, r35, r36, r37, r38)
            float r3 = androidx.compose.material3.NavigationRailKt.NavigationRailItemHeight
            r32 = r9
            r9 = 0
            r6 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m711defaultMinSizeVpY3zN4$default(r2, r9, r3, r8, r6)
            float r3 = androidx.compose.material3.NavigationRailKt.NavigationRailItemWidth
            r8 = 2
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m733widthInVpY3zN4$default(r2, r3, r9, r8, r6)
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r6 = r6.getCenter()
            r8 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r9 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r8, r9)
            r8 = 1
            androidx.compose.ui.layout.MeasurePolicy r6 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r6, r8)
            r9 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r8 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r9, r8)
            r8 = 0
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r12, r8)
            androidx.compose.runtime.CompositionLocalMap r8 = r12.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r12, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r24 = androidx.compose.ui.node.ComposeUiNode.Companion
            r36 = r0
            kotlin.jvm.functions.Function0 r0 = r24.getConstructor()
            r37 = r3
            r3 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r24 = r4
            java.lang.String r4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r3, r4)
            androidx.compose.runtime.Applier r3 = r12.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L290
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L290:
            r12.startReusableNode()
            boolean r3 = r12.getInserting()
            if (r3 == 0) goto L29d
            r12.createNode(r0)
            goto L2a0
        L29d:
            r12.useNode()
        L2a0:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r6, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r8, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r4 = r0.getInserting()
            if (r4 != 0) goto L2d0
            java.lang.Object r4 = r0.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L2de
        L2d0:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            r0.updateRememberedValue(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            r0.apply(r4, r3)
        L2de:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r2, r3)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 584386773(0x22d508d5, float:5.7743117E-18)
            java.lang.String r2 = "C231@10130L157,*240@10571L7,246@10874L128,260@11450L261,268@11760L280,282@12301L27,276@12050L289:NavigationRail.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            if (r1 == 0) goto L301
            r0 = 1065353216(0x3f800000, float:1.0)
            r2 = r0
            goto L302
        L301:
            r2 = 0
        L302:
            r0 = 150(0x96, float:2.1E-43)
            r3 = 0
            r8 = 6
            r9 = 0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r0, r3, r9, r8, r9)
            r3 = r0
            androidx.compose.animation.core.AnimationSpec r3 = (androidx.compose.animation.core.AnimationSpec) r3
            r0 = 48
            r18 = 28
            r4 = 0
            r6 = 0
            r19 = 0
            r25 = r37
            r26 = r24
            r27 = r5
            r5 = r6
            r6 = r19
            r28 = r7
            r7 = r12
            r9 = r8
            r8 = r0
            r0 = r32
            r1 = 0
            r9 = r18
            androidx.compose.runtime.State r2 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r5 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r4, r5)
            java.lang.Object r3 = r12.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            r4 = r25
            int r4 = r3.mo367roundToPx0680j_4(r4)
            androidx.compose.material3.tokens.NavigationRailTokens r5 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            float r5 = r5.m3010getActiveIndicatorWidthD9Ej5fM()
            int r3 = r3.mo367roundToPx0680j_4(r5)
            int r4 = r4 - r3
            float r3 = (float) r4
            r4 = 2
            float r4 = (float) r4
            float r3 = r3 / r4
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r1 = -119672869(0xfffffffff8ddefdb, float:-3.6011327E34)
            r5 = r27
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r5)
            r1 = r26
            boolean r6 = r12.changed(r1)
            boolean r7 = r12.changed(r3)
            r6 = r6 | r7
            java.lang.Object r7 = r12.rememberedValue()
            if (r6 != 0) goto L380
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L38b
        L380:
            androidx.compose.material3.internal.MappedInteractionSource r7 = new androidx.compose.material3.internal.MappedInteractionSource
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
            r6 = 0
            r7.<init>(r1, r3, r6)
            r12.updateRememberedValue(r7)
        L38b:
            androidx.compose.material3.internal.MappedInteractionSource r7 = (androidx.compose.material3.internal.MappedInteractionSource) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            if (r0 == 0) goto L3ac
            r1 = 585295320(0x22e2e5d8, float:6.150078E-18)
            r12.startReplaceGroup(r1)
            java.lang.String r1 = "252@11124L5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r1 = r1.getActiveIndicatorShape()
            r3 = 6
            androidx.compose.ui.graphics.Shape r1 = androidx.compose.material3.ShapesKt.getValue(r1, r12, r3)
            r12.endReplaceGroup()
            goto L3c5
        L3ac:
            r3 = 6
            r1 = 585379857(0x22e43011, float:6.1850416E-18)
            r12.startReplaceGroup(r1)
            java.lang.String r1 = "254@11216L5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            androidx.compose.material3.tokens.NavigationRailTokens r1 = androidx.compose.material3.tokens.NavigationRailTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r1 = r1.getNoLabelActiveIndicatorShape()
            androidx.compose.ui.graphics.Shape r1 = androidx.compose.material3.ShapesKt.getValue(r1, r12, r3)
            r12.endReplaceGroup()
        L3c5:
            androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1 r4 = new androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicatorRipple$1
            r4.<init>(r1, r7)
            r6 = 211026382(0xc9401ce, float:2.2804097E-31)
            r7 = 54
            r8 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r8, r4, r12, r7)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1 r6 = new androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$indicator$1
            r9 = r28
            r6.<init>(r2, r9, r1)
            r1 = -1862011490(0xffffffff9103f59e, float:-1.0409764E-28)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r8, r6, r12, r7)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r6 = -119627306(0xfffffffff8dea1d6, float:-3.6124135E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r6, r5)
            boolean r5 = r12.changed(r2)
            java.lang.Object r6 = r12.rememberedValue()
            if (r5 != 0) goto L3fe
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L409
        L3fe:
            androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1 r5 = new androidx.compose.material3.NavigationRailKt$NavigationRailItem$1$2$1
            r5.<init>(r2)
            r6 = r5
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r12.updateRememberedValue(r6)
        L409:
            r7 = r6
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r2 = 57344(0xe000, float:8.0356E-41)
            int r3 = r17 >> 6
            r2 = r2 & r3
            r8 = r2 | 438(0x1b6, float:6.14E-43)
            r2 = r4
            r3 = r1
            r4 = r22
            r5 = r23
            r6 = r20
            r1 = r8
            r8 = r12
            r16 = r9
            r9 = r1
            NavigationRailItemLayout(r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r12.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L442
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L442:
            r4 = r36
            r6 = r0
            r5 = r13
            r8 = r16
            r7 = r20
            r9 = r21
        L44c:
            androidx.compose.runtime.ScopeUpdateScope r12 = r12.endRestartGroup()
            if (r12 == 0) goto L467
            androidx.compose.material3.NavigationRailKt$NavigationRailItem$2 r13 = new androidx.compose.material3.NavigationRailKt$NavigationRailItem$2
            r0 = r13
            r1 = r29
            r2 = r30
            r3 = r31
            r10 = r39
            r11 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L467:
            return
    }

    private static final void NavigationRailItemLayout(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, boolean r24, kotlin.jvm.functions.Function0<java.lang.Float> r25, androidx.compose.runtime.Composer r26, int r27) {
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r27
            r0 = 1498399348(0x594fc274, float:3.6549452E15)
            r8 = r26
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r9 = "C(NavigationRailItemLayout)P(4,3,2,5)530@23300L1924,515@22904L2320:NavigationRail.kt#uh7d8r"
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
            r10 = r7 & 48
            if (r10 != 0) goto L3c
            boolean r10 = r8.changedInstance(r2)
            if (r10 == 0) goto L39
            r10 = 32
            goto L3b
        L39:
            r10 = 16
        L3b:
            r9 = r9 | r10
        L3c:
            r10 = r7 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L4c
            boolean r10 = r8.changedInstance(r3)
            if (r10 == 0) goto L49
            r10 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r10 = 128(0x80, float:1.8E-43)
        L4b:
            r9 = r9 | r10
        L4c:
            r10 = r7 & 3072(0xc00, float:4.305E-42)
            r11 = 2048(0x800, float:2.87E-42)
            if (r10 != 0) goto L5d
            boolean r10 = r8.changedInstance(r4)
            if (r10 == 0) goto L5a
            r10 = r11
            goto L5c
        L5a:
            r10 = 1024(0x400, float:1.435E-42)
        L5c:
            r9 = r9 | r10
        L5d:
            r10 = r7 & 24576(0x6000, float:3.4438E-41)
            r12 = 16384(0x4000, float:2.2959E-41)
            if (r10 != 0) goto L6e
            boolean r10 = r8.changed(r5)
            if (r10 == 0) goto L6b
            r10 = r12
            goto L6d
        L6b:
            r10 = 8192(0x2000, float:1.148E-41)
        L6d:
            r9 = r9 | r10
        L6e:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r7
            r13 = 131072(0x20000, float:1.83671E-40)
            if (r10 != 0) goto L80
            boolean r10 = r8.changedInstance(r6)
            if (r10 == 0) goto L7d
            r10 = r13
            goto L7f
        L7d:
            r10 = 65536(0x10000, float:9.1835E-41)
        L7f:
            r9 = r9 | r10
        L80:
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r9
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r14) goto L97
            boolean r10 = r8.getSkipping()
            if (r10 != 0) goto L90
            goto L97
        L90:
            r8.skipToGroupEnd()
            r7 = r6
            r6 = r5
            goto L398
        L97:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La3
            r10 = -1
            java.lang.String r14 = "androidx.compose.material3.NavigationRailItemLayout (NavigationRail.kt:514)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r9, r10, r14)
        La3:
            r0 = -1881815062(0xffffffff8fd5c7ea, float:-2.1080426E-29)
            java.lang.String r10 = "CC(remember):NavigationRail.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r10)
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r9
            r15 = 0
            if (r0 != r13) goto Lb4
            r16 = 1
            goto Lb6
        Lb4:
            r16 = r15
        Lb6:
            r14 = r9 & 7168(0x1c00, float:1.0045E-41)
            if (r14 != r11) goto Lbc
            r11 = 1
            goto Lbd
        Lbc:
            r11 = r15
        Lbd:
            r11 = r16 | r11
            r14 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r9
            if (r14 != r12) goto Lc8
            r16 = 1
            goto Lca
        Lc8:
            r16 = r15
        Lca:
            r11 = r11 | r16
            java.lang.Object r13 = r8.rememberedValue()
            if (r11 != 0) goto Lda
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r13 != r11) goto Le5
        Lda:
            androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$2$1 r11 = new androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$2$1
            r11.<init>(r6, r4, r5)
            r13 = r11
            androidx.compose.ui.layout.MeasurePolicy r13 = (androidx.compose.ui.layout.MeasurePolicy) r13
            r8.updateRememberedValue(r13)
        Le5:
            androidx.compose.ui.layout.MeasurePolicy r13 = (androidx.compose.ui.layout.MeasurePolicy) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r12 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r11, r12)
            androidx.compose.ui.Modifier$Companion r17 = androidx.compose.ui.Modifier.Companion
            r11 = r17
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            int r17 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r15)
            androidx.compose.runtime.CompositionLocalMap r15 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r11)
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
            androidx.compose.runtime.Updater.m3340setimpl(r5, r13, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r15, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r13 = r5.getInserting()
            if (r13 != 0) goto L15d
            java.lang.Object r13 = r5.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r17)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r15)
            if (r13 != 0) goto L16b
        L15d:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r17)
            r5.updateRememberedValue(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r17)
            r5.apply(r13, r7)
        L16b:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r11, r7)
            r5 = 2082816907(0x7c25438b, float:3.4323957E36)
            java.lang.String r7 = "C516@22921L17,517@22947L11,519@22968L50:NavigationRail.kt#uh7d8r"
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
            java.lang.String r11 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r7, r11)
            androidx.compose.ui.Alignment$Companion r13 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r13 = r13.getTopStart()
            r15 = 0
            androidx.compose.ui.layout.MeasurePolicy r13 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r13, r15)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r7, r12)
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
            androidx.compose.runtime.Updater.m3340setimpl(r1, r13, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r15, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r13 = r1.getInserting()
            if (r13 != 0) goto L216
            java.lang.Object r13 = r1.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r7)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r15)
            if (r13 != 0) goto L224
        L216:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            r1.updateRememberedValue(r13)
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
            r5 = 402566553(0x17fead99, float:1.6458187E-24)
            java.lang.String r7 = "C519@23010L6:NavigationRail.kt#uh7d8r"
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
            r5 = 2145400941(0x7fe0386d, float:NaN)
            r8.startReplaceGroup(r5)
            java.lang.String r5 = "523@23132L96,522@23061L221"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r5)
            if (r4 == 0) goto L37c
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            java.lang.String r7 = "label"
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r5, r7)
            r7 = 2145404101(0x7fe044c5, float:NaN)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r7, r10)
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r14 != r7) goto L283
            r7 = 131072(0x20000, float:1.83671E-40)
            r15 = 1
            goto L286
        L283:
            r7 = 131072(0x20000, float:1.83671E-40)
            r15 = 0
        L286:
            if (r0 != r7) goto L28a
            r14 = 1
            goto L28b
        L28a:
            r14 = 0
        L28b:
            r0 = r15 | r14
            java.lang.Object r7 = r8.rememberedValue()
            if (r0 != 0) goto L2a6
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L29c
            goto L2a6
        L29c:
            r10 = r6
            r0 = r7
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r6 = r24
            r7 = r25
            goto L2b8
        L2a6:
            androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1 r0 = new androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$1$2$1
            r7 = r25
            r10 = r6
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r6 = r24
            r0.<init>(r6, r7)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r8.updateRememberedValue(r0)
        L2b8:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r5, r0)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r11)
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r5 = r5.getTopStart()
            r11 = 0
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r5, r11)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r14, r12)
            int r11 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r11)
            androidx.compose.runtime.CompositionLocalMap r12 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r14 = r14.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r13, r10)
            androidx.compose.runtime.Applier r10 = r8.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L2f8
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2f8:
            r8.startReusableNode()
            boolean r10 = r8.getInserting()
            if (r10 == 0) goto L305
            r8.createNode(r14)
            goto L308
        L305:
            r8.useNode()
        L308:
            androidx.compose.runtime.Composer r10 = androidx.compose.runtime.Updater.m3333constructorimpl(r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r5, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r12, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r12 = r10.getInserting()
            if (r12 != 0) goto L338
            java.lang.Object r12 = r10.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto L346
        L338:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            r10.updateRememberedValue(r12)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r10.apply(r11, r5)
        L346:
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r0, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 402815576(0x18027a58, float:1.6863874E-24)
            java.lang.String r1 = "C527@23261L7:NavigationRail.kt#uh7d8r"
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
            goto L380
        L37c:
            r6 = r24
            r7 = r25
        L380:
            r8.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r8.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L398
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L398:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto L3b7
            androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$3 r9 = new androidx.compose.material3.NavigationRailKt$NavigationRailItemLayout$3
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
        L3b7:
            return
    }

    public static final /* synthetic */ void access$NavigationRailItemLayout(kotlin.jvm.functions.Function2 r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function2 r2, kotlin.jvm.functions.Function2 r3, boolean r4, kotlin.jvm.functions.Function0 r5, androidx.compose.runtime.Composer r6, int r7) {
            NavigationRailItemLayout(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static final /* synthetic */ float access$getIndicatorHorizontalPadding$p() {
            float r0 = androidx.compose.material3.NavigationRailKt.IndicatorHorizontalPadding
            return r0
    }

    public static final /* synthetic */ float access$getIndicatorVerticalPaddingNoLabel$p() {
            float r0 = androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingNoLabel
            return r0
    }

    public static final /* synthetic */ float access$getIndicatorVerticalPaddingWithLabel$p() {
            float r0 = androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingWithLabel
            return r0
    }

    public static final /* synthetic */ float access$getNavigationRailHeaderPadding$p() {
            float r0 = androidx.compose.material3.NavigationRailKt.NavigationRailHeaderPadding
            return r0
    }

    /* renamed from: access$placeIcon-X9ElhV4  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m2016access$placeIconX9ElhV4(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.ui.layout.Placeable r2, androidx.compose.ui.layout.Placeable r3, long r4) {
            androidx.compose.ui.layout.MeasureResult r0 = m2018placeIconX9ElhV4(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: access$placeLabelAndIcon-zUg2_y0  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m2017access$placeLabelAndIconzUg2_y0(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.ui.layout.Placeable r2, androidx.compose.ui.layout.Placeable r3, androidx.compose.ui.layout.Placeable r4, long r5, boolean r7, float r8) {
            androidx.compose.ui.layout.MeasureResult r0 = m2019placeLabelAndIconzUg2_y0(r0, r1, r2, r3, r4, r5, r7, r8)
            return r0
    }

    public static final float getNavigationRailItemHeight() {
            float r0 = androidx.compose.material3.NavigationRailKt.NavigationRailItemHeight
            return r0
    }

    public static final float getNavigationRailItemVerticalPadding() {
            float r0 = androidx.compose.material3.NavigationRailKt.NavigationRailItemVerticalPadding
            return r0
    }

    public static final float getNavigationRailItemWidth() {
            float r0 = androidx.compose.material3.NavigationRailKt.NavigationRailItemWidth
            return r0
    }

    public static final float getNavigationRailVerticalPadding() {
            float r0 = androidx.compose.material3.NavigationRailKt.NavigationRailVerticalPadding
            return r0
    }

    /* renamed from: placeIcon-X9ElhV4  reason: not valid java name */
    private static final androidx.compose.ui.layout.MeasureResult m2018placeIconX9ElhV4(androidx.compose.ui.layout.MeasureScope r15, androidx.compose.ui.layout.Placeable r16, androidx.compose.ui.layout.Placeable r17, androidx.compose.ui.layout.Placeable r18, long r19) {
            r0 = r19
            int r2 = r16.getWidth()
            int r3 = r17.getWidth()
            if (r18 == 0) goto L11
            int r4 = r18.getWidth()
            goto L12
        L11:
            r4 = 0
        L12:
            int r3 = java.lang.Math.max(r3, r4)
            int r2 = java.lang.Math.max(r2, r3)
            int r2 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r0, r2)
            float r3 = androidx.compose.material3.NavigationRailKt.NavigationRailItemHeight
            r14 = r15
            int r3 = r15.mo367roundToPx0680j_4(r3)
            int r0 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r0, r3)
            int r1 = r16.getWidth()
            int r1 = r2 - r1
            int r7 = r1 / 2
            int r1 = r16.getHeight()
            int r1 = r0 - r1
            int r8 = r1 / 2
            int r1 = r17.getWidth()
            int r1 = r2 - r1
            int r10 = r1 / 2
            int r1 = r17.getHeight()
            int r1 = r0 - r1
            int r11 = r1 / 2
            androidx.compose.material3.NavigationRailKt$placeIcon$1 r1 = new androidx.compose.material3.NavigationRailKt$placeIcon$1
            r4 = r1
            r5 = r18
            r6 = r16
            r9 = r17
            r12 = r2
            r13 = r0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r7 = r1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 4
            r9 = 0
            r6 = 0
            r3 = r15
            r4 = r2
            r5 = r0
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    /* renamed from: placeLabelAndIcon-zUg2_y0  reason: not valid java name */
    private static final androidx.compose.ui.layout.MeasureResult m2019placeLabelAndIconzUg2_y0(androidx.compose.ui.layout.MeasureScope r19, androidx.compose.ui.layout.Placeable r20, androidx.compose.ui.layout.Placeable r21, androidx.compose.ui.layout.Placeable r22, androidx.compose.ui.layout.Placeable r23, long r24, boolean r26, float r27) {
            r15 = r19
            int r0 = r21.getHeight()
            float r0 = (float) r0
            float r1 = androidx.compose.material3.NavigationRailKt.IndicatorVerticalPaddingWithLabel
            float r2 = r15.mo373toPx0680j_4(r1)
            float r0 = r0 + r2
            float r2 = androidx.compose.material3.NavigationRailKt.NavigationRailItemVerticalPadding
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
            int r2 = r21.getWidth()
            int r3 = r20.getWidth()
            if (r23 == 0) goto L62
            int r5 = r23.getWidth()
            goto L63
        L62:
            r5 = 0
        L63:
            int r3 = java.lang.Math.max(r3, r5)
            int r2 = java.lang.Math.max(r2, r3)
            r8 = r24
            int r16 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r8, r2)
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
            androidx.compose.material3.NavigationRailKt$placeLabelAndIcon$1 r18 = new androidx.compose.material3.NavigationRailKt$placeLabelAndIcon$1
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
