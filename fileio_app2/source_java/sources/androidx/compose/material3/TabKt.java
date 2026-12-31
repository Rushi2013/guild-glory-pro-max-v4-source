package androidx.compose.material3;
/* compiled from: Tab.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0082\u0001\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u00182\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001a\u008a\u0001\u0010$\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00142\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007ø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001az\u0010$\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!2\u001c\u0010'\u001a\u0018\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00120(¢\u0006\u0002\b\u0018¢\u0006\u0002\b*H\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a7\u0010-\u001a\u00020\u00122\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u00182\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0016¢\u0006\u0002\b\u0018H\u0003¢\u0006\u0002\u0010.\u001a=\u0010/\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u001e2\u0006\u00101\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00142\u0011\u0010'\u001a\r\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0002\b\u0018H\u0003ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001aD\u00104\u001a\u00020\u0012*\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\r2\u0006\u0010<\u001a\u00020\r2\u0006\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020\rH\u0002\u001a\u001c\u0010?\u001a\u00020\u0012*\u0002052\u0006\u0010@\u001a\u0002092\u0006\u0010<\u001a\u00020\rH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u0003\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0004\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\"\u0010\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006A²\u0006\n\u0010B\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"DoubleLineTextBaselineWithIcon", "Landroidx/compose/ui/unit/Dp;", "F", "HorizontalTextPadding", "getHorizontalTextPadding", "()F", "IconDistanceFromBaseline", "Landroidx/compose/ui/unit/TextUnit;", "J", "LargeTabHeight", "SingleLineTextBaselineWithIcon", "SmallTabHeight", "TabFadeInAnimationDelay", "", "TabFadeInAnimationDuration", "TabFadeOutAnimationDuration", "TextDistanceFromLeadingIcon", "LeadingIconTab", "", "selected", "", "onClick", "Lkotlin/Function0;", "text", "Landroidx/compose/runtime/Composable;", "icon", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "selectedContentColor", "Landroidx/compose/ui/graphics/Color;", "unselectedContentColor", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "LeadingIconTab-wqdebIU", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZJJLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "Tab", "Tab-wqdebIU", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "Tab-bogVsAg", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZJJLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "TabBaselineLayout", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TabTransition", "activeColor", "inactiveColor", "TabTransition-Klgx-Pg", "(JJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "placeTextAndIcon", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "density", "Landroidx/compose/ui/unit/Density;", "textPlaceable", "Landroidx/compose/ui/layout/Placeable;", "iconPlaceable", "tabWidth", "tabHeight", "firstBaseline", "lastBaseline", "placeTextOrIcon", "textOrIconPlaceable", "material3_release", "color"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TabKt {
    private static final float DoubleLineTextBaselineWithIcon = 0.0f;
    private static final float HorizontalTextPadding = 0.0f;
    private static final long IconDistanceFromBaseline = 0;
    private static final float LargeTabHeight = 0.0f;
    private static final float SingleLineTextBaselineWithIcon = 0.0f;
    private static final float SmallTabHeight = 0.0f;
    private static final int TabFadeInAnimationDelay = 100;
    private static final int TabFadeInAnimationDuration = 150;
    private static final int TabFadeOutAnimationDuration = 100;
    private static final float TextDistanceFromLeadingIcon = 0.0f;

    static {
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r0 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            float r0 = r0.m3140getContainerHeightD9Ej5fM()
            androidx.compose.material3.TabKt.SmallTabHeight = r0
            r0 = 72
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TabKt.LargeTabHeight = r0
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TabKt.HorizontalTextPadding = r0
            r0 = 14
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TabKt.SingleLineTextBaselineWithIcon = r0
            r0 = 6
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TabKt.DoubleLineTextBaselineWithIcon = r0
            r0 = 20
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            androidx.compose.material3.TabKt.IconDistanceFromBaseline = r0
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.TabKt.TextDistanceFromLeadingIcon = r0
            return
    }

    /* renamed from: LeadingIconTab-wqdebIU  reason: not valid java name */
    public static final void m2257LeadingIconTabwqdebIU(boolean r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.ui.Modifier r27, boolean r28, long r29, long r31, androidx.compose.foundation.interaction.MutableInteractionSource r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
            r12 = r35
            r13 = r36
            r0 = -777316544(0xffffffffd1ab1740, float:-9.1853685E10)
            r1 = r34
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LeadingIconTab)P(5,4,7,1,3!1,6:c#ui.graphics.Color,8:c#ui.graphics.Color)164@7036L7,171@7399L76,173@7551L950,173@7481L1020:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1c
            r2 = r12 | 6
            r3 = r2
            r2 = r23
            goto L30
        L1c:
            r2 = r12 & 6
            if (r2 != 0) goto L2d
            r2 = r23
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r12
            goto L30
        L2d:
            r2 = r23
            r3 = r12
        L30:
            r4 = r13 & 2
            if (r4 == 0) goto L39
            r3 = r3 | 48
            r14 = r24
            goto L4b
        L39:
            r4 = r12 & 48
            r14 = r24
            if (r4 != 0) goto L4b
            boolean r4 = r1.changedInstance(r14)
            if (r4 == 0) goto L48
            r4 = 32
            goto L4a
        L48:
            r4 = 16
        L4a:
            r3 = r3 | r4
        L4b:
            r4 = r13 & 4
            if (r4 == 0) goto L54
            r3 = r3 | 384(0x180, float:5.38E-43)
            r15 = r25
            goto L66
        L54:
            r4 = r12 & 384(0x180, float:5.38E-43)
            r15 = r25
            if (r4 != 0) goto L66
            boolean r4 = r1.changedInstance(r15)
            if (r4 == 0) goto L63
            r4 = 256(0x100, float:3.59E-43)
            goto L65
        L63:
            r4 = 128(0x80, float:1.8E-43)
        L65:
            r3 = r3 | r4
        L66:
            r4 = r13 & 8
            if (r4 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r11 = r26
            goto L81
        L6f:
            r4 = r12 & 3072(0xc00, float:4.305E-42)
            r11 = r26
            if (r4 != 0) goto L81
            boolean r4 = r1.changedInstance(r11)
            if (r4 == 0) goto L7e
            r4 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r4 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r4
        L81:
            r4 = r13 & 16
            if (r4 == 0) goto L88
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9b
        L88:
            r5 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L9b
            r5 = r27
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L97
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L97:
            r6 = 8192(0x2000, float:1.148E-41)
        L99:
            r3 = r3 | r6
            goto L9d
        L9b:
            r5 = r27
        L9d:
            r6 = r13 & 32
            r7 = 196608(0x30000, float:2.75506E-40)
            if (r6 == 0) goto La5
            r3 = r3 | r7
            goto Lb7
        La5:
            r7 = r7 & r12
            if (r7 != 0) goto Lb7
            r7 = r28
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto Lb3
            r8 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb3:
            r8 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r3 = r3 | r8
            goto Lb9
        Lb7:
            r7 = r28
        Lb9:
            r8 = 1572864(0x180000, float:2.204052E-39)
            r8 = r8 & r12
            if (r8 != 0) goto Ld3
            r8 = r13 & 64
            if (r8 != 0) goto Lcd
            r8 = r29
            boolean r10 = r1.changed(r8)
            if (r10 == 0) goto Lcf
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcd:
            r8 = r29
        Lcf:
            r10 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r3 = r3 | r10
            goto Ld5
        Ld3:
            r8 = r29
        Ld5:
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r10 & r12
            if (r10 != 0) goto Led
            r10 = r13 & 128(0x80, float:1.8E-43)
            r7 = r31
            if (r10 != 0) goto Le9
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto Le9
            r9 = 8388608(0x800000, float:1.1754944E-38)
            goto Leb
        Le9:
            r9 = 4194304(0x400000, float:5.877472E-39)
        Leb:
            r3 = r3 | r9
            goto Lef
        Led:
            r7 = r31
        Lef:
            r9 = r13 & 256(0x100, float:3.59E-43)
            r10 = 100663296(0x6000000, float:2.4074124E-35)
            if (r9 == 0) goto Lf7
            r3 = r3 | r10
            goto L10a
        Lf7:
            r10 = r10 & r12
            if (r10 != 0) goto L10a
            r10 = r33
            boolean r16 = r1.changed(r10)
            if (r16 == 0) goto L105
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L107
        L105:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L107:
            r3 = r3 | r16
            goto L10c
        L10a:
            r10 = r33
        L10c:
            r16 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r3 & r16
            r2 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r2) goto L128
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L11d
            goto L128
        L11d:
            r1.skipToGroupEnd()
            r6 = r28
            r11 = r10
            r9 = r7
            r7 = r29
            goto L21b
        L128:
            r1.startDefaults()
            r0 = r12 & 1
            r16 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r0 == 0) goto L155
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L139
            goto L155
        L139:
            r1.skipToGroupEnd()
            r0 = r13 & 64
            if (r0 == 0) goto L142
            r3 = r3 & r16
        L142:
            r0 = r13 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L14a
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r0
        L14a:
            r2 = r28
            r18 = r29
        L14e:
            r0 = r5
            r20 = r7
            r16 = r10
            r10 = r3
            goto L19e
        L155:
            if (r4 == 0) goto L15c
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r5 = r0
        L15c:
            if (r6 == 0) goto L160
            r0 = 1
            goto L162
        L160:
            r0 = r28
        L162:
            r4 = r13 & 64
            if (r4 == 0) goto L184
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r6 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r6, r2)
            java.lang.Object r2 = r1.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r18 = r2.m3850unboximpl()
            r3 = r3 & r16
            goto L186
        L184:
            r18 = r29
        L186:
            r2 = r13 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L191
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r2 = r2 & r3
            r3 = r2
            r7 = r18
        L191:
            if (r9 == 0) goto L19c
            r2 = 0
            r16 = r2
            r10 = r3
            r20 = r7
            r2 = r0
            r0 = r5
            goto L19e
        L19c:
            r2 = r0
            goto L14e
        L19e:
            r1.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1b0
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.LeadingIconTab (Tab.kt:167)"
            r5 = -777316544(0xffffffffd1ab1740, float:-9.1853685E10)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r10, r3, r4)
        L1b0:
            int r3 = r10 >> 12
            r3 = r3 & 896(0x380, float:1.256E-42)
            r3 = r3 | 6
            r4 = 2
            r5 = 1
            r6 = 0
            r27 = r5
            r28 = r6
            r29 = r18
            r31 = r1
            r32 = r3
            r33 = r4
            androidx.compose.foundation.Indication r7 = androidx.compose.material3.RippleKt.m2087rippleOrFallbackImplementation9IZ8Weo(r27, r28, r29, r31, r32, r33)
            androidx.compose.material3.TabKt$LeadingIconTab$1 r9 = new androidx.compose.material3.TabKt$LeadingIconTab$1
            r3 = r9
            r4 = r0
            r5 = r23
            r6 = r16
            r8 = r2
            r17 = r0
            r0 = r9
            r9 = r24
            r22 = r10
            r10 = r26
            r11 = r25
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r3 = 54
            r4 = -429037564(0xffffffffe66d6804, float:-2.802799E23)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r5, r0, r1, r3)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r3 = r22 >> 18
            r4 = r3 & 14
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            r3 = r3 & 112(0x70, float:1.57E-43)
            r3 = r3 | r4
            int r4 = r22 << 6
            r4 = r4 & 896(0x380, float:1.256E-42)
            r3 = r3 | r4
            r27 = r18
            r29 = r20
            r31 = r23
            r32 = r0
            r33 = r1
            r34 = r3
            m2260TabTransitionKlgxPg(r27, r29, r31, r32, r33, r34)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L212
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L212:
            r6 = r2
            r11 = r16
            r5 = r17
            r7 = r18
            r9 = r20
        L21b:
            androidx.compose.runtime.ScopeUpdateScope r4 = r1.endRestartGroup()
            if (r4 == 0) goto L23c
            androidx.compose.material3.TabKt$LeadingIconTab$2 r16 = new androidx.compose.material3.TabKt$LeadingIconTab$2
            r0 = r16
            r1 = r23
            r2 = r24
            r3 = r25
            r14 = r4
            r4 = r26
            r12 = r35
            r13 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r14.updateScope(r0)
        L23c:
            return
    }

    /* renamed from: Tab-bogVsAg  reason: not valid java name */
    public static final void m2258TabbogVsAg(boolean r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.ui.Modifier r29, boolean r30, long r31, long r33, androidx.compose.foundation.interaction.MutableInteractionSource r35, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
            r11 = r38
            r12 = r39
            r0 = -202735880(0xfffffffff3ea7ef8, float:-3.715737E31)
            r1 = r37
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(Tab)P(5,4,3,1,6:c#ui.graphics.Color,7:c#ui.graphics.Color,2)238@10306L7,246@10715L76,248@10867L600,248@10797L670:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1b
            r1 = r11 | 6
            r10 = r27
            goto L2d
        L1b:
            r1 = r11 & 6
            r10 = r27
            if (r1 != 0) goto L2c
            boolean r1 = r9.changed(r10)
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
            if (r2 == 0) goto L36
            r1 = r1 | 48
            r8 = r28
            goto L48
        L36:
            r2 = r11 & 48
            r8 = r28
            if (r2 != 0) goto L48
            boolean r2 = r9.changedInstance(r8)
            if (r2 == 0) goto L45
            r2 = 32
            goto L47
        L45:
            r2 = 16
        L47:
            r1 = r1 | r2
        L48:
            r2 = r12 & 4
            if (r2 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L62
            r3 = r29
            boolean r4 = r9.changed(r3)
            if (r4 == 0) goto L5e
            r4 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r4 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r4
            goto L64
        L62:
            r3 = r29
        L64:
            r4 = r12 & 8
            if (r4 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7e
            r5 = r30
            boolean r6 = r9.changed(r5)
            if (r6 == 0) goto L7a
            r6 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r6 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r6
            goto L80
        L7e:
            r5 = r30
        L80:
            r6 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L99
            r6 = r12 & 16
            if (r6 != 0) goto L93
            r6 = r31
            boolean r13 = r9.changed(r6)
            if (r13 == 0) goto L95
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L93:
            r6 = r31
        L95:
            r13 = 8192(0x2000, float:1.148E-41)
        L97:
            r1 = r1 | r13
            goto L9b
        L99:
            r6 = r31
        L9b:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r11
            if (r13 != 0) goto Lb5
            r13 = r12 & 32
            if (r13 != 0) goto Laf
            r13 = r33
            boolean r15 = r9.changed(r13)
            if (r15 == 0) goto Lb1
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb3
        Laf:
            r13 = r33
        Lb1:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r1 = r1 | r15
            goto Lb7
        Lb5:
            r13 = r33
        Lb7:
            r15 = r12 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc2
            r1 = r1 | r16
            r0 = r35
            goto Ld5
        Lc2:
            r16 = r11 & r16
            r0 = r35
            if (r16 != 0) goto Ld5
            boolean r17 = r9.changed(r0)
            if (r17 == 0) goto Ld1
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld3
        Ld1:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld3:
            r1 = r1 | r17
        Ld5:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Lde
            r1 = r1 | r17
            goto Lf2
        Lde:
            r0 = r11 & r17
            if (r0 != 0) goto Lf2
            r0 = r36
            boolean r17 = r9.changedInstance(r0)
            if (r17 == 0) goto Led
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Led:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r1 = r1 | r17
            goto Lf4
        Lf2:
            r0 = r36
        Lf4:
            r17 = 4793491(0x492493, float:6.717112E-39)
            r0 = r1 & r17
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L111
            boolean r0 = r9.getSkipping()
            if (r0 != 0) goto L105
            goto L111
        L105:
            r9.skipToGroupEnd()
            r3 = r29
            r26 = r35
            r4 = r5
            r5 = r6
            r7 = r13
            goto L1ed
        L111:
            r9.startDefaults()
            r0 = r11 & 1
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = 1
            if (r0 == 0) goto L13f
            boolean r0 = r9.getDefaultsInvalid()
            if (r0 == 0) goto L123
            goto L13f
        L123:
            r9.skipToGroupEnd()
            r0 = r12 & 16
            if (r0 == 0) goto L12c
            r1 = r1 & r17
        L12c:
            r0 = r12 & 32
            if (r0 == 0) goto L134
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r1 = r1 & r0
        L134:
            r0 = r29
        L136:
            r26 = r35
        L138:
            r21 = r5
            r22 = r6
            r24 = r13
            goto L17b
        L13f:
            if (r2 == 0) goto L146
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L148
        L146:
            r0 = r29
        L148:
            if (r4 == 0) goto L14b
            r5 = r3
        L14b:
            r2 = r12 & 16
            if (r2 == 0) goto L16c
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r6 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r4, r6)
            java.lang.Object r2 = r9.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r6 = r2.m3850unboximpl()
            r1 = r1 & r17
        L16c:
            r2 = r12 & 32
            if (r2 == 0) goto L175
            r2 = -458753(0xfffffffffff8ffff, float:NaN)
            r1 = r1 & r2
            r13 = r6
        L175:
            if (r15 == 0) goto L136
            r2 = 0
            r26 = r2
            goto L138
        L17b:
            r9.endDefaults()
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L18d
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.Tab (Tab.kt:242)"
            r5 = -202735880(0xfffffffff3ea7ef8, float:-3.715737E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r1, r2, r4)
        L18d:
            int r2 = r1 >> 6
            r2 = r2 & 896(0x380, float:1.256E-42)
            r2 = r2 | 6
            r4 = 2
            r5 = 1
            r6 = 0
            r29 = r5
            r30 = r6
            r31 = r22
            r33 = r9
            r34 = r2
            r35 = r4
            androidx.compose.foundation.Indication r17 = androidx.compose.material3.RippleKt.m2087rippleOrFallbackImplementation9IZ8Weo(r29, r30, r31, r33, r34, r35)
            androidx.compose.material3.TabKt$Tab$3 r2 = new androidx.compose.material3.TabKt$Tab$3
            r13 = r2
            r14 = r0
            r15 = r27
            r16 = r26
            r18 = r21
            r19 = r28
            r20 = r36
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            r4 = 54
            r5 = -551896140(0xffffffffdf1abbb4, float:-1.1149703E19)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r3, r2, r9, r4)
            r6 = r2
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            int r2 = r1 >> 12
            r3 = r2 & 14
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            int r1 = r1 << 6
            r1 = r1 & 896(0x380, float:1.256E-42)
            r13 = r2 | r1
            r1 = r22
            r3 = r24
            r5 = r27
            r7 = r9
            r8 = r13
            m2260TabTransitionKlgxPg(r1, r3, r5, r6, r7, r8)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1e6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1e6:
            r3 = r0
            r4 = r21
            r5 = r22
            r7 = r24
        L1ed:
            androidx.compose.runtime.ScopeUpdateScope r13 = r9.endRestartGroup()
            if (r13 == 0) goto L20a
            androidx.compose.material3.TabKt$Tab$4 r14 = new androidx.compose.material3.TabKt$Tab$4
            r0 = r14
            r1 = r27
            r2 = r28
            r9 = r26
            r10 = r36
            r11 = r38
            r12 = r39
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L20a:
            return
    }

    /* renamed from: Tab-wqdebIU  reason: not valid java name */
    public static final void m2259TabwqdebIU(boolean r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.ui.Modifier r31, boolean r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, long r35, long r37, androidx.compose.foundation.interaction.MutableInteractionSource r39, androidx.compose.runtime.Composer r40, int r41, int r42) {
            r12 = r41
            r13 = r42
            r0 = -350627181(0xffffffffeb19da93, float:-1.8599784E26)
            r1 = r40
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Tab)P(5,4,3!1,7!1,6:c#ui.graphics.Color,8:c#ui.graphics.Color)99@4483L7,121@5133L65,113@4964L234:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r13 & 1
            if (r2 == 0) goto L1c
            r2 = r12 | 6
            r3 = r2
            r2 = r29
            goto L30
        L1c:
            r2 = r12 & 6
            if (r2 != 0) goto L2d
            r2 = r29
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r12
            goto L30
        L2d:
            r2 = r29
            r3 = r12
        L30:
            r4 = r13 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r4 = r12 & 48
            if (r4 != 0) goto L4a
            r4 = r30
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
            r4 = r30
        L4c:
            r5 = r13 & 4
            if (r5 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r6 = r12 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L66
            r6 = r31
            boolean r7 = r1.changed(r6)
            if (r7 == 0) goto L62
            r7 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r7 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r7
            goto L68
        L66:
            r6 = r31
        L68:
            r7 = r13 & 8
            if (r7 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r8 = r12 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L82
            r8 = r32
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L7e
            r9 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r9 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r9
            goto L84
        L82:
            r8 = r32
        L84:
            r9 = r13 & 16
            if (r9 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r10 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L9e
            r10 = r33
            boolean r11 = r1.changedInstance(r10)
            if (r11 == 0) goto L9a
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r11 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r11
            goto La0
        L9e:
            r10 = r33
        La0:
            r11 = r13 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r11 == 0) goto La8
            r3 = r3 | r14
            goto Lba
        La8:
            r14 = r14 & r12
            if (r14 != 0) goto Lba
            r14 = r34
            boolean r15 = r1.changedInstance(r14)
            if (r15 == 0) goto Lb6
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r15
            goto Lbc
        Lba:
            r14 = r34
        Lbc:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r12
            if (r15 != 0) goto Ld7
            r15 = r13 & 64
            if (r15 != 0) goto Ld0
            r14 = r35
            boolean r16 = r1.changed(r14)
            if (r16 == 0) goto Ld2
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld0:
            r14 = r35
        Ld2:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r3 = r3 | r16
            goto Ld9
        Ld7:
            r14 = r35
        Ld9:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r12 & r16
            if (r17 != 0) goto Lf2
            r0 = r13 & 128(0x80, float:1.8E-43)
            r14 = r37
            if (r0 != 0) goto Lee
            boolean r0 = r1.changed(r14)
            if (r0 == 0) goto Lee
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf0
        Lee:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lf0:
            r3 = r3 | r0
            goto Lf4
        Lf2:
            r14 = r37
        Lf4:
            r0 = r13 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lff
            r3 = r3 | r18
            r2 = r39
            goto L112
        Lff:
            r18 = r12 & r18
            r2 = r39
            if (r18 != 0) goto L112
            boolean r18 = r1.changed(r2)
            if (r18 == 0) goto L10e
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L110
        L10e:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L110:
            r3 = r3 | r18
        L112:
            r18 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r3 & r18
            r4 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r4) goto L132
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L123
            goto L132
        L123:
            r1.skipToGroupEnd()
            r11 = r39
            r3 = r6
            r4 = r8
            r5 = r10
            r9 = r14
            r6 = r34
            r7 = r35
            goto L239
        L132:
            r1.startDefaults()
            r2 = r12 & 1
            r18 = -3670017(0xffffffffffc7ffff, float:NaN)
            r19 = 0
            r4 = 1
            if (r2 == 0) goto L161
            boolean r2 = r1.getDefaultsInvalid()
            if (r2 == 0) goto L146
            goto L161
        L146:
            r1.skipToGroupEnd()
            r0 = r13 & 64
            if (r0 == 0) goto L14f
            r3 = r3 & r18
        L14f:
            r0 = r13 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L157
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r0
        L157:
            r5 = r34
            r0 = r39
            r2 = r6
            r27 = r14
            r6 = r35
            goto L1af
        L161:
            if (r5 == 0) goto L168
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L169
        L168:
            r2 = r6
        L169:
            if (r7 == 0) goto L16c
            r8 = r4
        L16c:
            if (r9 == 0) goto L170
            r10 = r19
        L170:
            if (r11 == 0) goto L175
            r5 = r19
            goto L177
        L175:
            r5 = r34
        L177:
            r6 = r13 & 64
            if (r6 == 0) goto L199
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            r7 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r9 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r7, r9)
            java.lang.Object r6 = r1.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.graphics.Color r6 = (androidx.compose.ui.graphics.Color) r6
            long r6 = r6.m3850unboximpl()
            r3 = r3 & r18
            goto L19b
        L199:
            r6 = r35
        L19b:
            r9 = r13 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L1a4
            r9 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r9
            r14 = r6
        L1a4:
            if (r0 == 0) goto L1ab
            r27 = r14
            r0 = r19
            goto L1af
        L1ab:
            r0 = r39
            r27 = r14
        L1af:
            r1.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1c1
            r9 = -1
            java.lang.String r11 = "androidx.compose.material3.Tab (Tab.kt:102)"
            r14 = -350627181(0xffffffffeb19da93, float:-1.8599784E26)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r3, r9, r11)
        L1c1:
            r9 = 79583089(0x4be5771, float:4.4749088E-36)
            r1.startReplaceGroup(r9)
            java.lang.String r9 = "*105@4702L247"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r9)
            r9 = 54
            if (r10 != 0) goto L1d1
            goto L1e1
        L1d1:
            androidx.compose.material3.TabKt$Tab$styledText$1$1 r11 = new androidx.compose.material3.TabKt$Tab$styledText$1$1
            r11.<init>(r10)
            r14 = 708874428(0x2a4090bc, float:1.710324E-13)
            androidx.compose.runtime.internal.ComposableLambda r11 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r4, r11, r1, r9)
            r19 = r11
            kotlin.jvm.functions.Function2 r19 = (kotlin.jvm.functions.Function2) r19
        L1e1:
            r11 = r19
            r1.endReplaceGroup()
            androidx.compose.material3.TabKt$Tab$1 r14 = new androidx.compose.material3.TabKt$Tab$1
            r14.<init>(r11, r5)
            r11 = 1540996038(0x5bd9bbc6, float:1.2257306E17)
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r4, r14, r1, r9)
            r23 = r4
            kotlin.jvm.functions.Function3 r23 = (kotlin.jvm.functions.Function3) r23
            r4 = r3 & 14
            r4 = r4 | r16
            r9 = r3 & 112(0x70, float:1.57E-43)
            r4 = r4 | r9
            r9 = r3 & 896(0x380, float:1.256E-42)
            r4 = r4 | r9
            r9 = r3 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r9
            int r3 = r3 >> 6
            r9 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r3
            r4 = r4 | r9
            r9 = 458752(0x70000, float:6.42848E-40)
            r9 = r9 & r3
            r4 = r4 | r9
            r9 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r9
            r25 = r4 | r3
            r26 = 0
            r14 = r29
            r15 = r30
            r16 = r2
            r17 = r8
            r18 = r6
            r20 = r27
            r22 = r0
            r24 = r1
            m2258TabbogVsAg(r14, r15, r16, r17, r18, r20, r22, r23, r24, r25, r26)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L231
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L231:
            r11 = r0
            r3 = r2
            r4 = r8
            r7 = r6
            r6 = r5
            r5 = r10
            r9 = r27
        L239:
            androidx.compose.runtime.ScopeUpdateScope r14 = r1.endRestartGroup()
            if (r14 == 0) goto L252
            androidx.compose.material3.TabKt$Tab$2 r15 = new androidx.compose.material3.TabKt$Tab$2
            r0 = r15
            r1 = r29
            r2 = r30
            r12 = r41
            r13 = r42
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r14.updateScope(r15)
        L252:
            return
    }

    private static final void TabBaselineLayout(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r16, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r17, androidx.compose.runtime.Composer r18, int r19) {
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = 514131524(0x1ea50644, float:1.7472646E-20)
            r4 = r18
            androidx.compose.runtime.Composer r4 = r4.startRestartGroup(r3)
            java.lang.String r5 = "C(TabBaselineLayout)P(1)314@13233L2042,307@12989L2286:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r5)
            r5 = r2 & 6
            r6 = 4
            r7 = 2
            if (r5 != 0) goto L25
            boolean r5 = r4.changedInstance(r0)
            if (r5 == 0) goto L22
            r5 = r6
            goto L23
        L22:
            r5 = r7
        L23:
            r5 = r5 | r2
            goto L26
        L25:
            r5 = r2
        L26:
            r8 = r2 & 48
            r9 = 32
            if (r8 != 0) goto L37
            boolean r8 = r4.changedInstance(r1)
            if (r8 == 0) goto L34
            r8 = r9
            goto L36
        L34:
            r8 = 16
        L36:
            r5 = r5 | r8
        L37:
            r8 = r5 & 19
            r10 = 18
            if (r8 != r10) goto L49
            boolean r8 = r4.getSkipping()
            if (r8 != 0) goto L44
            goto L49
        L44:
            r4.skipToGroupEnd()
            goto L2ed
        L49:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L55
            r8 = -1
            java.lang.String r10 = "androidx.compose.material3.TabBaselineLayout (Tab.kt:306)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r8, r10)
        L55:
            r3 = 370960155(0x161c671b, float:1.2634114E-25)
            java.lang.String r8 = "CC(remember):Tab.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r8)
            r3 = r5 & 14
            r8 = 1
            r10 = 0
            if (r3 != r6) goto L65
            r6 = r8
            goto L66
        L65:
            r6 = r10
        L66:
            r11 = r5 & 112(0x70, float:1.57E-43)
            if (r11 != r9) goto L6b
            goto L6c
        L6b:
            r8 = r10
        L6c:
            r6 = r6 | r8
            java.lang.Object r8 = r4.rememberedValue()
            if (r6 != 0) goto L7b
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r8 != r6) goto L86
        L7b:
            androidx.compose.material3.TabKt$TabBaselineLayout$2$1 r6 = new androidx.compose.material3.TabKt$TabBaselineLayout$2$1
            r6.<init>(r0, r1)
            r8 = r6
            androidx.compose.ui.layout.MeasurePolicy r8 = (androidx.compose.ui.layout.MeasurePolicy) r8
            r4.updateRememberedValue(r8)
        L86:
            androidx.compose.ui.layout.MeasurePolicy r8 = (androidx.compose.ui.layout.MeasurePolicy) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r9)
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            int r12 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r10)
            androidx.compose.runtime.CompositionLocalMap r13 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r14 = r14.getConstructor()
            r15 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r15, r6)
            androidx.compose.runtime.Applier r15 = r4.getApplier()
            boolean r15 = r15 instanceof androidx.compose.runtime.Applier
            if (r15 != 0) goto Lbc
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Lbc:
            r4.startReusableNode()
            boolean r15 = r4.getInserting()
            if (r15 == 0) goto Lc9
            r4.createNode(r14)
            goto Lcc
        Lc9:
            r4.useNode()
        Lcc:
            androidx.compose.runtime.Composer r14 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r15 = r15.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r14, r8, r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r14, r13, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r13 = r14.getInserting()
            if (r13 != 0) goto Lfc
            java.lang.Object r13 = r14.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r12)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r15)
            if (r13 != 0) goto L10a
        Lfc:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r14.updateRememberedValue(r13)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r14.apply(r12, r8)
        L10a:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r14, r11, r8)
            r8 = 1248753480(0x4a6e7748, float:3907026.0)
            java.lang.String r11 = "C:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r8, r11)
            r8 = 871566271(0x33f30bbf, float:1.1317706E-7)
            r4.startReplaceGroup(r8)
            java.lang.String r8 = "309@13038L85"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r8)
            java.lang.String r8 = "C73@3429L9:Box.kt#2w3rfo"
            java.lang.String r12 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            r13 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            if (r0 == 0) goto L1fb
            androidx.compose.ui.Modifier$Companion r14 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r14 = (androidx.compose.ui.Modifier) r14
            java.lang.String r15 = "text"
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r14, r15)
            float r15 = androidx.compose.material3.TabKt.HorizontalTextPadding
            r11 = 0
            r10 = 0
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r14, r15, r11, r7, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r13, r12)
            androidx.compose.ui.Alignment$Companion r10 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r10 = r10.getTopStart()
            r11 = 0
            androidx.compose.ui.layout.MeasurePolicy r10 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r10, r11)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r14, r9)
            int r14 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r11)
            androidx.compose.runtime.CompositionLocalMap r11 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r15 = r15.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r13, r6)
            androidx.compose.runtime.Applier r13 = r4.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L179
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L179:
            r4.startReusableNode()
            boolean r13 = r4.getInserting()
            if (r13 == 0) goto L186
            r4.createNode(r15)
            goto L189
        L186:
            r4.useNode()
        L189:
            androidx.compose.runtime.Composer r13 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r15 = r15.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r10, r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r11, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetCompositeKeyHash()
            boolean r11 = r13.getInserting()
            if (r11 != 0) goto L1b9
            java.lang.Object r11 = r13.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r15)
            if (r11 != 0) goto L1c7
        L1b9:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r14)
            r13.updateRememberedValue(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r14)
            r13.apply(r11, r10)
        L1c7:
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r7, r10)
            r7 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r7, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r7 = (androidx.compose.foundation.layout.BoxScope) r7
            r7 = 719667646(0x2ae541be, float:4.072419E-13)
            java.lang.String r10 = "C309@13115L6:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r7, r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.invoke(r4, r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
        L1fb:
            r4.endReplaceGroup()
            r3 = 871570579(0x33f31c93, float:1.1320767E-7)
            r4.startReplaceGroup(r3)
            java.lang.String r3 = "312@13174L41"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r3)
            if (r1 == 0) goto L2d5
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            java.lang.String r7 = "icon"
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r3, r7)
            r7 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r7, r12)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getTopStart()
            r10 = 0
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r10)
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r11, r9)
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r10)
            androidx.compose.runtime.CompositionLocalMap r10 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r12, r6)
            androidx.compose.runtime.Applier r6 = r4.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L24f
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L24f:
            r4.startReusableNode()
            boolean r6 = r4.getInserting()
            if (r6 == 0) goto L25c
            r4.createNode(r11)
            goto L25f
        L25c:
            r4.useNode()
        L25f:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r7, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r10, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r10 = r6.getInserting()
            if (r10 != 0) goto L28f
            java.lang.Object r10 = r6.rememberedValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r9)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            if (r10 != 0) goto L29d
        L28f:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r6.updateRememberedValue(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r6.apply(r9, r7)
        L29d:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r3, r7)
            r3 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r3 = (androidx.compose.foundation.layout.BoxScope) r3
            r3 = 719758910(0x2ae6a63e, float:4.097156E-13)
            java.lang.String r6 = "C312@13207L6:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r3, r6)
            int r3 = r5 >> 3
            r3 = r3 & 14
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.invoke(r4, r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
        L2d5:
            r4.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L2ed
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2ed:
            androidx.compose.runtime.ScopeUpdateScope r3 = r4.endRestartGroup()
            if (r3 == 0) goto L2fd
            androidx.compose.material3.TabKt$TabBaselineLayout$3 r4 = new androidx.compose.material3.TabKt$TabBaselineLayout$3
            r4.<init>(r0, r1, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r3.updateScope(r4)
        L2fd:
            return
    }

    /* renamed from: TabTransition-Klgx-Pg  reason: not valid java name */
    private static final void m2260TabTransitionKlgxPg(long r18, long r20, boolean r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, int r25) {
            r6 = r23
            r7 = r25
            r0 = 735731848(0x2bda6088, float:1.5516624E-12)
            r1 = r24
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(TabTransition)P(0:c#ui.graphics.Color,2:c#ui.graphics.Color,3)280@11898L26,282@11961L548,297@12514L77:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r7 & 6
            r3 = 2
            r4 = r18
            if (r2 != 0) goto L24
            boolean r2 = r1.changed(r4)
            if (r2 == 0) goto L21
            r2 = 4
            goto L22
        L21:
            r2 = r3
        L22:
            r2 = r2 | r7
            goto L25
        L24:
            r2 = r7
        L25:
            r8 = r7 & 48
            r14 = r20
            if (r8 != 0) goto L37
            boolean r8 = r1.changed(r14)
            if (r8 == 0) goto L34
            r8 = 32
            goto L36
        L34:
            r8 = 16
        L36:
            r2 = r2 | r8
        L37:
            r8 = r7 & 384(0x180, float:5.38E-43)
            r13 = r22
            if (r8 != 0) goto L49
            boolean r8 = r1.changed(r13)
            if (r8 == 0) goto L46
            r8 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r8 = 128(0x80, float:1.8E-43)
        L48:
            r2 = r2 | r8
        L49:
            r8 = r7 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L59
            boolean r8 = r1.changedInstance(r6)
            if (r8 == 0) goto L56
            r8 = 2048(0x800, float:2.87E-42)
            goto L58
        L56:
            r8 = 1024(0x400, float:1.435E-42)
        L58:
            r2 = r2 | r8
        L59:
            r8 = r2 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r8 != r9) goto L6b
            boolean r8 = r1.getSkipping()
            if (r8 != 0) goto L66
            goto L6b
        L66:
            r1.skipToGroupEnd()
            goto L1a2
        L6b:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r9 = -1
            if (r8 == 0) goto L77
            java.lang.String r8 = "androidx.compose.material3.TabTransition (Tab.kt:279)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r9, r8)
        L77:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r22)
            int r2 = r2 >> 6
            r8 = r2 & 14
            r10 = 0
            androidx.compose.animation.core.Transition r8 = androidx.compose.animation.core.TransitionKt.updateTransition(r0, r10, r1, r8, r3)
            androidx.compose.material3.TabKt$TabTransition$color$2 r0 = androidx.compose.material3.TabKt$TabTransition$color$2.INSTANCE
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r3 = -1939694975(0xffffffff8c629a81, float:-1.7456901E-31)
            java.lang.String r10 = "CC(animateColor)P(2)68@3220L31,69@3287L70,73@3370L70:Transition.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r10)
            java.lang.Object r3 = r8.getTargetState()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r10 = -1997025499(0xffffffff88f7cf25, float:-1.4914471E-33)
            r1.startReplaceGroup(r10)
            java.lang.String r11 = "C:Tab.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r11)
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r9 = "androidx.compose.material3.TabTransition.<anonymous> (Tab.kt:295)"
            r4 = 0
            if (r12 == 0) goto Lb2
            r5 = -1
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r4, r5, r9)
        Lb2:
            if (r3 == 0) goto Lb7
            r16 = r18
            goto Lb9
        Lb7:
            r16 = r14
        Lb9:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lc2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc2:
            r1.endReplaceGroup()
            androidx.compose.ui.graphics.colorspace.ColorSpace r3 = androidx.compose.ui.graphics.Color.m3844getColorSpaceimpl(r16)
            r5 = 1918408083(0x72589593, float:4.2898935E30)
            java.lang.String r12 = "CC(remember):Transition.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r5, r12)
            boolean r5 = r1.changed(r3)
            java.lang.Object r12 = r1.rememberedValue()
            if (r5 != 0) goto Le3
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r12 != r5) goto Lf3
        Le3:
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            kotlin.jvm.functions.Function1 r5 = androidx.compose.animation.ColorVectorConverterKt.getVectorConverter(r5)
            java.lang.Object r3 = r5.invoke(r3)
            r12 = r3
            androidx.compose.animation.core.TwoWayConverter r12 = (androidx.compose.animation.core.TwoWayConverter) r12
            r1.updateRememberedValue(r12)
        Lf3:
            androidx.compose.animation.core.TwoWayConverter r12 = (androidx.compose.animation.core.TwoWayConverter) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r3 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r5 = "CC(animateValue)P(3,2)1883@77007L32,1884@77062L31,1885@77118L23,1887@77154L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r5)
            java.lang.Object r3 = r8.getCurrentState()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r1.startReplaceGroup(r10)
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r11)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L11a
            r5 = -1
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r4, r5, r9)
        L11a:
            if (r3 == 0) goto L11f
            r16 = r18
            goto L121
        L11f:
            r16 = r14
        L121:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L12a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L12a:
            r1.endReplaceGroup()
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r16)
            java.lang.Object r5 = r8.getTargetState()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r1.startReplaceGroup(r10)
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r11)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L14b
            r11 = -1
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r4, r11, r9)
        L14b:
            if (r5 == 0) goto L150
            r9 = r18
            goto L151
        L150:
            r9 = r14
        L151:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L15a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L15a:
            r1.endReplaceGroup()
            androidx.compose.ui.graphics.Color r10 = androidx.compose.ui.graphics.Color.m3830boximpl(r9)
            androidx.compose.animation.core.Transition$Segment r5 = r8.getSegment()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object r0 = r0.invoke(r5, r1, r4)
            r11 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r11 = (androidx.compose.animation.core.FiniteAnimationSpec) r11
            r0 = 0
            java.lang.String r4 = "ColorAnimation"
            r9 = r3
            r13 = r4
            r14 = r1
            r15 = r0
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r8, r9, r10, r11, r12, r13, r14, r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            long r4 = TabTransition_Klgx_Pg$lambda$2(r0)
            androidx.compose.ui.graphics.Color r0 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            androidx.compose.runtime.ProvidedValue r0 = r3.provides(r0)
            int r3 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 & 112(0x70, float:1.57E-43)
            r2 = r2 | r3
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r6, r1, r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1a2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1a2:
            androidx.compose.runtime.ScopeUpdateScope r8 = r1.endRestartGroup()
            if (r8 == 0) goto L1bd
            androidx.compose.material3.TabKt$TabTransition$1 r9 = new androidx.compose.material3.TabKt$TabTransition$1
            r0 = r9
            r1 = r18
            r3 = r20
            r5 = r22
            r6 = r23
            r7 = r25
            r0.<init>(r1, r3, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L1bd:
            return
    }

    private static final long TabTransition_Klgx_Pg$lambda$2(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r2) {
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r0 = r2.m3850unboximpl()
            return r0
    }

    public static final /* synthetic */ void access$TabBaselineLayout(kotlin.jvm.functions.Function2 r0, kotlin.jvm.functions.Function2 r1, androidx.compose.runtime.Composer r2, int r3) {
            TabBaselineLayout(r0, r1, r2, r3)
            return
    }

    /* renamed from: access$TabTransition-Klgx-Pg  reason: not valid java name */
    public static final /* synthetic */ void m2261access$TabTransitionKlgxPg(long r0, long r2, boolean r4, kotlin.jvm.functions.Function2 r5, androidx.compose.runtime.Composer r6, int r7) {
            m2260TabTransitionKlgxPg(r0, r2, r4, r5, r6, r7)
            return
    }

    public static final /* synthetic */ long access$getIconDistanceFromBaseline$p() {
            long r0 = androidx.compose.material3.TabKt.IconDistanceFromBaseline
            return r0
    }

    public static final /* synthetic */ float access$getLargeTabHeight$p() {
            float r0 = androidx.compose.material3.TabKt.LargeTabHeight
            return r0
    }

    public static final /* synthetic */ float access$getSmallTabHeight$p() {
            float r0 = androidx.compose.material3.TabKt.SmallTabHeight
            return r0
    }

    public static final /* synthetic */ float access$getTextDistanceFromLeadingIcon$p() {
            float r0 = androidx.compose.material3.TabKt.TextDistanceFromLeadingIcon
            return r0
    }

    public static final /* synthetic */ void access$placeTextAndIcon(androidx.compose.ui.layout.Placeable.PlacementScope r0, androidx.compose.ui.unit.Density r1, androidx.compose.ui.layout.Placeable r2, androidx.compose.ui.layout.Placeable r3, int r4, int r5, int r6, int r7) {
            placeTextAndIcon(r0, r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static final /* synthetic */ void access$placeTextOrIcon(androidx.compose.ui.layout.Placeable.PlacementScope r0, androidx.compose.ui.layout.Placeable r1, int r2) {
            placeTextOrIcon(r0, r1, r2)
            return
    }

    public static final float getHorizontalTextPadding() {
            float r0 = androidx.compose.material3.TabKt.HorizontalTextPadding
            return r0
    }

    private static final void placeTextAndIcon(androidx.compose.ui.layout.Placeable.PlacementScope r12, androidx.compose.ui.unit.Density r13, androidx.compose.ui.layout.Placeable r14, androidx.compose.ui.layout.Placeable r15, int r16, int r17, int r18, int r19) {
            r0 = r13
            r1 = r18
            r2 = r19
            if (r1 != r2) goto La
            float r3 = androidx.compose.material3.TabKt.SingleLineTextBaselineWithIcon
            goto Lc
        La:
            float r3 = androidx.compose.material3.TabKt.DoubleLineTextBaselineWithIcon
        Lc:
            int r3 = r13.mo367roundToPx0680j_4(r3)
            androidx.compose.material3.tokens.PrimaryNavigationTabTokens r4 = androidx.compose.material3.tokens.PrimaryNavigationTabTokens.INSTANCE
            float r4 = r4.m3138getActiveIndicatorHeightD9Ej5fM()
            int r4 = r13.mo367roundToPx0680j_4(r4)
            int r3 = r3 + r4
            int r4 = r15.getHeight()
            long r5 = androidx.compose.material3.TabKt.IconDistanceFromBaseline
            int r0 = r13.mo366roundToPxR2X_6o(r5)
            int r4 = r4 + r0
            int r4 = r4 - r1
            int r0 = r14.getWidth()
            int r0 = r16 - r0
            int r7 = r0 / 2
            int r0 = r17 - r2
            int r0 = r0 - r3
            r10 = 4
            r11 = 0
            r9 = 0
            r5 = r12
            r6 = r14
            r8 = r0
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r5, r6, r7, r8, r9, r10, r11)
            int r1 = r15.getWidth()
            int r1 = r16 - r1
            int r7 = r1 / 2
            int r8 = r0 - r4
            r6 = r15
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r5, r6, r7, r8, r9, r10, r11)
            return
    }

    private static final void placeTextOrIcon(androidx.compose.ui.layout.Placeable.PlacementScope r7, androidx.compose.ui.layout.Placeable r8, int r9) {
            int r0 = r8.getHeight()
            int r9 = r9 - r0
            int r3 = r9 / 2
            r5 = 4
            r6 = 0
            r2 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            androidx.compose.ui.layout.Placeable.PlacementScope.placeRelative$default(r0, r1, r2, r3, r4, r5, r6)
            return
    }
}
