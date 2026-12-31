package androidx.compose.material3;
/* compiled from: NavigationItem.kt */
@kotlin.Metadata(d1 = {"\u0000\u008a\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aÍ\u0001\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u00142\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00100\u0014¢\u0006\u0002\b\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00122\u0013\u0010&\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014¢\u0006\u0002\b\u00162\u0013\u0010'\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014¢\u0006\u0002\b\u00162\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0001ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a\u0090\u0001\u0010.\u001a\u00020\u00102\u0006\u0010*\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u0010\u0019\u001a\u00020\u001a2\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00100\u0014¢\u0006\u0002\b\u00162\u0006\u0010(\u001a\u00020)2\u0013\u0010&\u001a\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0014¢\u0006\u0002\b\u00162\f\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00142\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0003ø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a6\u00106\u001a\u000207*\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020>H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001aF\u0010A\u001a\u000207*\u0002082\u0006\u0010B\u001a\u00020:2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020>2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001aV\u0010E\u001a\u000207*\u0002082\u0006\u0010B\u001a\u00020:2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020>2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\bF\u0010G\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\n\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u000b\u0010\f\"\u0016\u0010\r\u001a\u00020\u0005X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u000e\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H²\u0006\n\u0010I\u001a\u00020\bX\u008a\u008e\u0002"}, d2 = {"IconLayoutIdTag", "", "IndicatorLayoutIdTag", "IndicatorRippleLayoutIdTag", "IndicatorVerticalOffset", "Landroidx/compose/ui/unit/Dp;", "F", "ItemAnimationDurationMillis", "", "LabelLayoutIdTag", "NavigationItemMinHeight", "getNavigationItemMinHeight", "()F", "NavigationItemMinWidth", "getNavigationItemMinWidth", "NavigationItem", "", "selected", "", "onClick", "Lkotlin/Function0;", "icon", "Landroidx/compose/runtime/Composable;", "labelTextStyle", "Landroidx/compose/ui/text/TextStyle;", "indicatorShape", "Landroidx/compose/ui/graphics/Shape;", "indicatorWidth", "indicatorHorizontalPadding", "indicatorVerticalPadding", "indicatorToLabelVerticalPadding", "startIconToLabelHorizontalPadding", "topIconItemVerticalPadding", "colors", "Landroidx/compose/material3/NavigationItemColors;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "label", "badge", "iconPosition", "Landroidx/compose/material3/NavigationItemIconPosition;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "NavigationItem-SHbi2eg", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/graphics/Shape;FFFFFFLandroidx/compose/material3/NavigationItemColors;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "NavigationItemLayout", "Landroidx/compose/foundation/interaction/InteractionSource;", "indicatorColor", "Landroidx/compose/ui/graphics/Color;", "animationProgress", "", "NavigationItemLayout-KmRX-Dg", "(Landroidx/compose/foundation/interaction/InteractionSource;JLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;FFFFFLandroidx/compose/runtime/Composer;II)V", "placeIcon", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "iconPlaceable", "Landroidx/compose/ui/layout/Placeable;", "indicatorRipplePlaceable", "indicatorPlaceable", "constraints", "Landroidx/compose/ui/unit/Constraints;", "placeIcon-X9ElhV4", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;J)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndStartIcon", "labelPlaceable", "placeLabelAndStartIcon-nru01g4", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JF)Landroidx/compose/ui/layout/MeasureResult;", "placeLabelAndTopIcon", "placeLabelAndTopIcon-qoqLrGI", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/Placeable;JFFF)Landroidx/compose/ui/layout/MeasureResult;", "material3_release", "itemWidth"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NavigationItemKt {
    private static final java.lang.String IconLayoutIdTag = "icon";
    private static final java.lang.String IndicatorLayoutIdTag = "indicator";
    private static final java.lang.String IndicatorRippleLayoutIdTag = "indicatorRipple";
    private static final float IndicatorVerticalOffset = 0.0f;
    private static final int ItemAnimationDurationMillis = 100;
    private static final java.lang.String LabelLayoutIdTag = "label";
    private static final float NavigationItemMinHeight = 0.0f;
    private static final float NavigationItemMinWidth = 0.0f;

    static {
            float r0 = androidx.compose.material3.NavigationRailKt.getNavigationRailItemWidth()
            androidx.compose.material3.NavigationItemKt.NavigationItemMinWidth = r0
            float r0 = androidx.compose.material3.NavigationRailKt.getNavigationRailItemHeight()
            androidx.compose.material3.NavigationItemKt.NavigationItemMinHeight = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.NavigationItemKt.IndicatorVerticalOffset = r0
            return
    }

    /* renamed from: NavigationItem-SHbi2eg  reason: not valid java name */
    public static final void m1991NavigationItemSHbi2eg(boolean r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.ui.text.TextStyle r36, androidx.compose.ui.graphics.Shape r37, float r38, float r39, float r40, float r41, float r42, float r43, androidx.compose.material3.NavigationItemColors r44, androidx.compose.ui.Modifier r45, boolean r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r48, int r49, androidx.compose.foundation.interaction.MutableInteractionSource r50, androidx.compose.runtime.Composer r51, int r52, int r53) {
            r7 = r33
            r8 = r38
            r15 = r47
            r14 = r48
            r13 = r49
            r12 = r50
            r11 = r52
            r10 = r53
            r0 = 547979956(0x20a982b4, float:2.8716206E-19)
            r1 = r51
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(NavigationItem)P(15,14,3,12,6,9:c#ui.unit.Dp,5:c#ui.unit.Dp,8:c#ui.unit.Dp,7:c#ui.unit.Dp,16:c#ui.unit.Dp,17:c#ui.unit.Dp,1,13,2,11!1,4:c#material3.NavigationItemIconPosition)254@10949L438,281@11981L33,294@12438L24,283@12020L2390:NavigationItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r11 & 6
            if (r1 != 0) goto L2d
            boolean r1 = r9.changed(r7)
            if (r1 == 0) goto L2a
            r1 = 4
            goto L2b
        L2a:
            r1 = 2
        L2b:
            r1 = r1 | r11
            goto L2e
        L2d:
            r1 = r11
        L2e:
            r3 = r11 & 48
            if (r3 != 0) goto L42
            r3 = r34
            boolean r16 = r9.changedInstance(r3)
            if (r16 == 0) goto L3d
            r16 = 32
            goto L3f
        L3d:
            r16 = 16
        L3f:
            r1 = r1 | r16
            goto L44
        L42:
            r3 = r34
        L44:
            r2 = r11 & 384(0x180, float:5.38E-43)
            r16 = 256(0x100, float:3.59E-43)
            r17 = 128(0x80, float:1.8E-43)
            if (r2 != 0) goto L5c
            r2 = r35
            boolean r18 = r9.changedInstance(r2)
            if (r18 == 0) goto L57
            r18 = r16
            goto L59
        L57:
            r18 = r17
        L59:
            r1 = r1 | r18
            goto L5e
        L5c:
            r2 = r35
        L5e:
            r4 = r11 & 3072(0xc00, float:4.305E-42)
            r19 = 2048(0x800, float:2.87E-42)
            r20 = 1024(0x400, float:1.435E-42)
            if (r4 != 0) goto L76
            r4 = r36
            boolean r21 = r9.changed(r4)
            if (r21 == 0) goto L71
            r21 = r19
            goto L73
        L71:
            r21 = r20
        L73:
            r1 = r1 | r21
            goto L78
        L76:
            r4 = r36
        L78:
            r5 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L8c
            r5 = r37
            boolean r22 = r9.changed(r5)
            if (r22 == 0) goto L87
            r22 = 16384(0x4000, float:2.2959E-41)
            goto L89
        L87:
            r22 = 8192(0x2000, float:1.148E-41)
        L89:
            r1 = r1 | r22
            goto L8e
        L8c:
            r5 = r37
        L8e:
            r22 = 196608(0x30000, float:2.75506E-40)
            r23 = r11 & r22
            if (r23 != 0) goto La1
            boolean r23 = r9.changed(r8)
            if (r23 == 0) goto L9d
            r23 = 131072(0x20000, float:1.83671E-40)
            goto L9f
        L9d:
            r23 = 65536(0x10000, float:9.1835E-41)
        L9f:
            r1 = r1 | r23
        La1:
            r23 = 1572864(0x180000, float:2.204052E-39)
            r24 = r11 & r23
            r0 = r39
            if (r24 != 0) goto Lb6
            boolean r25 = r9.changed(r0)
            if (r25 == 0) goto Lb2
            r25 = 1048576(0x100000, float:1.469368E-39)
            goto Lb4
        Lb2:
            r25 = 524288(0x80000, float:7.34684E-40)
        Lb4:
            r1 = r1 | r25
        Lb6:
            r25 = 12582912(0xc00000, float:1.7632415E-38)
            r25 = r11 & r25
            r8 = r40
            if (r25 != 0) goto Lcb
            boolean r26 = r9.changed(r8)
            if (r26 == 0) goto Lc7
            r26 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc9
        Lc7:
            r26 = 4194304(0x400000, float:5.877472E-39)
        Lc9:
            r1 = r1 | r26
        Lcb:
            r26 = 100663296(0x6000000, float:2.4074124E-35)
            r26 = r11 & r26
            r8 = r41
            if (r26 != 0) goto Le0
            boolean r26 = r9.changed(r8)
            if (r26 == 0) goto Ldc
            r26 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lde
        Ldc:
            r26 = 33554432(0x2000000, float:9.403955E-38)
        Lde:
            r1 = r1 | r26
        Le0:
            r26 = 805306368(0x30000000, float:4.656613E-10)
            r26 = r11 & r26
            r11 = r42
            if (r26 != 0) goto Lf5
            boolean r26 = r9.changed(r11)
            if (r26 == 0) goto Lf1
            r26 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lf3
        Lf1:
            r26 = 268435456(0x10000000, float:2.524355E-29)
        Lf3:
            r1 = r1 | r26
        Lf5:
            r26 = r10 & 6
            r11 = r43
            if (r26 != 0) goto L109
            boolean r26 = r9.changed(r11)
            if (r26 == 0) goto L104
            r26 = 4
            goto L106
        L104:
            r26 = 2
        L106:
            r26 = r10 | r26
            goto L10b
        L109:
            r26 = r10
        L10b:
            r27 = r10 & 48
            r11 = r44
            if (r27 != 0) goto L11e
            boolean r27 = r9.changed(r11)
            if (r27 == 0) goto L11a
            r18 = 32
            goto L11c
        L11a:
            r18 = 16
        L11c:
            r26 = r26 | r18
        L11e:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L130
            r6 = r45
            boolean r18 = r9.changed(r6)
            if (r18 == 0) goto L12b
            goto L12d
        L12b:
            r16 = r17
        L12d:
            r26 = r26 | r16
            goto L132
        L130:
            r6 = r45
        L132:
            r0 = r10 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L144
            r0 = r46
            boolean r16 = r9.changed(r0)
            if (r16 == 0) goto L13f
            goto L141
        L13f:
            r19 = r20
        L141:
            r26 = r26 | r19
            goto L146
        L144:
            r0 = r46
        L146:
            r0 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L157
            boolean r0 = r9.changedInstance(r15)
            if (r0 == 0) goto L153
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L155
        L153:
            r0 = 8192(0x2000, float:1.148E-41)
        L155:
            r26 = r26 | r0
        L157:
            r0 = r10 & r22
            if (r0 != 0) goto L168
            boolean r0 = r9.changedInstance(r14)
            if (r0 == 0) goto L164
            r0 = 131072(0x20000, float:1.83671E-40)
            goto L166
        L164:
            r0 = 65536(0x10000, float:9.1835E-41)
        L166:
            r26 = r26 | r0
        L168:
            r0 = r10 & r23
            if (r0 != 0) goto L179
            boolean r0 = r9.changed(r13)
            if (r0 == 0) goto L175
            r0 = 1048576(0x100000, float:1.469368E-39)
            goto L177
        L175:
            r0 = 524288(0x80000, float:7.34684E-40)
        L177:
            r26 = r26 | r0
        L179:
            r0 = 12582912(0xc00000, float:1.7632415E-38)
            r0 = r0 & r10
            if (r0 != 0) goto L18b
            boolean r0 = r9.changed(r12)
            if (r0 == 0) goto L187
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto L189
        L187:
            r0 = 4194304(0x400000, float:5.877472E-39)
        L189:
            r26 = r26 | r0
        L18b:
            r0 = r26
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r1 & r16
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r3) goto L1ae
            r2 = 4793491(0x492493, float:6.717112E-39)
            r2 = r2 & r0
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r2 != r3) goto L1ae
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto L1a7
            goto L1ae
        L1a7:
            r9.skipToGroupEnd()
            r6 = r38
            goto L47f
        L1ae:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L1bc
            java.lang.String r2 = "androidx.compose.material3.NavigationItem (NavigationItem.kt:252)"
            r3 = 547979956(0x20a982b4, float:2.8716206E-19)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r0, r2)
        L1bc:
            androidx.compose.material3.NavigationItemKt$NavigationItem$styledIcon$1 r3 = new androidx.compose.material3.NavigationItemKt$NavigationItem$styledIcon$1
            r26 = r0
            r0 = r3
            r24 = r1
            r1 = r44
            r2 = r33
            r6 = r3
            r3 = r46
            r4 = r47
            r5 = r35
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = -44329638(0xfffffffffd5b955a, float:-1.8242276E37)
            r5 = 1
            r4 = 54
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r5, r6, r9, r4)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = -1735402128(0xffffffff988fdd70, float:-3.718823E-24)
            r9.startReplaceGroup(r1)
            java.lang.String r1 = "264@11453L51"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            if (r14 == 0) goto L1f8
            androidx.compose.material3.NavigationItemKt$NavigationItem$iconWithBadge$1 r1 = new androidx.compose.material3.NavigationItemKt$NavigationItem$iconWithBadge$1
            r1.<init>(r14, r0)
            r0 = 1836184859(0x6d71f51b, float:4.6801376E27)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r5, r1, r9, r4)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
        L1f8:
            r27 = r0
            r9.endReplaceGroup()
            r0 = -1735395524(0xffffffff988ff73c, float:-3.7214277E-24)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = "*271@11650L298"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            if (r15 != 0) goto L20d
            r10 = r5
            r8 = 0
            goto L22a
        L20d:
            androidx.compose.material3.NavigationItemKt$NavigationItem$styledLabel$1$1 r3 = new androidx.compose.material3.NavigationItemKt$NavigationItem$styledLabel$1$1
            r0 = r3
            r1 = r44
            r2 = r33
            r6 = r3
            r3 = r46
            r8 = r4
            r4 = r36
            r10 = r5
            r5 = r47
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = -254668050(0xfffffffff0d212ee, float:-5.201179E29)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r10, r6, r9, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r8 = r0
        L22a:
            r9.endReplaceGroup()
            r0 = -1735384277(0xffffffff9890232b, float:-3.725864E-24)
            java.lang.String r6 = "CC(remember):NavigationItem.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r6)
            java.lang.Object r0 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            r5 = 0
            if (r0 != r1) goto L249
            androidx.compose.runtime.MutableIntState r0 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r5)
            r9.updateRememberedValue(r0)
        L249:
            r4 = r0
            androidx.compose.runtime.MutableIntState r4 = (androidx.compose.runtime.MutableIntState) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.ui.semantics.Role$Companion r0 = androidx.compose.ui.semantics.Role.Companion
            int r0 = r0.m5600getTabo7Vup1c()
            r3 = 0
            androidx.compose.ui.semantics.Role r17 = androidx.compose.ui.semantics.Role.m5587boximpl(r0)
            r0 = r45
            r1 = r33
            r2 = r50
            r10 = r4
            r4 = r46
            r5 = r17
            r11 = r6
            r6 = r34
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.selection.SelectableKt.m932selectableO2vRcR0(r0, r1, r2, r3, r4, r5, r6)
            float r1 = androidx.compose.material3.NavigationItemKt.NavigationItemMinWidth
            float r2 = androidx.compose.material3.NavigationItemKt.NavigationItemMinHeight
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m710defaultMinSizeVpY3zN4(r0, r1, r2)
            r1 = -1735369662(0xffffffff98905c42, float:-3.7316284E-24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r11)
            java.lang.Object r1 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L290
            androidx.compose.material3.NavigationItemKt$NavigationItem$1$1 r1 = new androidx.compose.material3.NavigationItemKt$NavigationItem$1$1
            r1.<init>(r10)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r9.updateRememberedValue(r1)
        L290:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.OnRemeasuredModifierKt.onSizeChanged(r0, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r3)
            r2 = 1
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r2)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r3, r4)
            r3 = 0
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r9, r3)
            androidx.compose.runtime.CompositionLocalMap r5 = r9.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r9, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r2 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r3)
            androidx.compose.runtime.Applier r2 = r9.getApplier()
            boolean r2 = r2 instanceof androidx.compose.runtime.Applier
            if (r2 != 0) goto L2da
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2da:
            r9.startReusableNode()
            boolean r2 = r9.getInserting()
            if (r2 == 0) goto L2e7
            r9.createNode(r6)
            goto L2ea
        L2e7:
            r9.useNode()
        L2ea:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r1, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r5, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r2.getInserting()
            if (r3 != 0) goto L31a
            java.lang.Object r3 = r2.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto L328
        L31a:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r2.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r2.apply(r3, r1)
        L328:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 872931531(0x3407e0cb, float:1.2654634E-7)
            java.lang.String r1 = "C299@12615L157,330@14002L27,323@13657L747:NavigationItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            if (r7 == 0) goto L34a
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L34b
        L34a:
            r0 = 0
        L34b:
            r16 = r0
            r0 = 100
            r1 = 6
            r2 = 0
            r3 = 0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r0, r2, r3, r1, r3)
            r17 = r0
            androidx.compose.animation.core.AnimationSpec r17 = (androidx.compose.animation.core.AnimationSpec) r17
            r22 = 48
            r23 = 28
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = r9
            androidx.compose.runtime.State r0 = androidx.compose.animation.core.AnimateAsStateKt.animateFloatAsState(r16, r17, r18, r19, r20, r21, r22, r23)
            r1 = -1634400795(0xffffffff9e9505e5, float:-1.5778427E-20)
            r9.startReplaceGroup(r1)
            java.lang.String r1 = "*310@13207L7,318@13501L136"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            androidx.compose.material3.NavigationItemIconPosition$Companion r1 = androidx.compose.material3.NavigationItemIconPosition.Companion
            int r1 = r1.m1990getTopxw1Ddg()
            boolean r1 = androidx.compose.material3.NavigationItemIconPosition.m1985equalsimpl0(r13, r1)
            if (r1 == 0) goto L3ea
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r3, r4)
            java.lang.Object r1 = r9.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            int r3 = NavigationItem_SHbi2eg$lambda$2(r10)
            r6 = r38
            r4 = 8388608(0x800000, float:1.1754944E-38)
            int r5 = r1.mo367roundToPx0680j_4(r6)
            int r3 = r3 - r5
            float r3 = (float) r3
            r5 = 2
            float r5 = (float) r5
            float r3 = r3 / r5
            float r5 = androidx.compose.material3.NavigationItemKt.IndicatorVerticalOffset
            float r1 = r1.mo373toPx0680j_4(r5)
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r3, r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r1 = -1634380655(0xffffffff9e955491, float:-1.5810964E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r11)
            r1 = 29360128(0x1c00000, float:7.052966E-38)
            r1 = r26 & r1
            if (r1 != r4) goto L3c3
            r5 = 1
            goto L3c4
        L3c3:
            r5 = 0
        L3c4:
            boolean r1 = r9.changed(r2)
            r1 = r1 | r5
            java.lang.Object r4 = r9.rememberedValue()
            if (r1 != 0) goto L3d7
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L3e3
        L3d7:
            androidx.compose.material3.internal.MappedInteractionSource r4 = new androidx.compose.material3.internal.MappedInteractionSource
            r1 = r12
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
            r5 = 0
            r4.<init>(r1, r2, r5)
            r9.updateRememberedValue(r4)
        L3e3:
            r1 = r4
            androidx.compose.material3.internal.MappedInteractionSource r1 = (androidx.compose.material3.internal.MappedInteractionSource) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            goto L3ee
        L3ea:
            r6 = r38
            r5 = 0
            r1 = r5
        L3ee:
            r9.endReplaceGroup()
            if (r1 == 0) goto L3f6
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
            goto L3f9
        L3f6:
            r1 = r12
            androidx.compose.foundation.interaction.InteractionSource r1 = (androidx.compose.foundation.interaction.InteractionSource) r1
        L3f9:
            r16 = r1
            long r17 = r44.m1976getSelectedIndicatorColor0d7_KjU()
            r1 = -1634364732(0xffffffff9e9592c4, float:-1.583669E-20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r11)
            boolean r1 = r9.changed(r0)
            java.lang.Object r2 = r9.rememberedValue()
            if (r1 != 0) goto L417
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L422
        L417:
            androidx.compose.material3.NavigationItemKt$NavigationItem$2$3$1 r1 = new androidx.compose.material3.NavigationItemKt$NavigationItem$2$3$1
            r1.<init>(r0)
            r2 = r1
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r9.updateRememberedValue(r2)
        L422:
            r23 = r2
            kotlin.jvm.functions.Function0 r23 = (kotlin.jvm.functions.Function0) r23
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            int r0 = r24 >> 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            int r1 = r26 >> 6
            r2 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r2
            r0 = r0 | r1
            int r1 = r24 << 3
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r1
            r0 = r0 | r2
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r1
            r0 = r0 | r2
            r2 = 1879048192(0x70000000, float:1.5845633E29)
            r1 = r1 & r2
            r30 = r0 | r1
            int r0 = r24 >> 27
            r0 = r0 & 14
            int r1 = r26 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r31 = r0 | r1
            r19 = r37
            r20 = r27
            r21 = r49
            r22 = r8
            r24 = r39
            r25 = r40
            r26 = r41
            r27 = r42
            r28 = r43
            r29 = r9
            m1992NavigationItemLayoutKmRXDg(r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r9.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L47f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L47f:
            androidx.compose.runtime.ScopeUpdateScope r11 = r9.endRestartGroup()
            if (r11 == 0) goto L4bf
            androidx.compose.material3.NavigationItemKt$NavigationItem$3 r21 = new androidx.compose.material3.NavigationItemKt$NavigationItem$3
            r0 = r21
            r1 = r33
            r2 = r34
            r3 = r35
            r4 = r36
            r5 = r37
            r6 = r38
            r7 = r39
            r8 = r40
            r9 = r41
            r10 = r42
            r32 = r11
            r11 = r43
            r12 = r44
            r13 = r45
            r14 = r46
            r15 = r47
            r16 = r48
            r17 = r49
            r18 = r50
            r19 = r52
            r20 = r53
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r0 = r21
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r32
            r1.updateScope(r0)
        L4bf:
            return
    }

    /* renamed from: NavigationItemLayout-KmRX-Dg  reason: not valid java name */
    private static final void m1992NavigationItemLayoutKmRXDg(androidx.compose.foundation.interaction.InteractionSource r24, long r25, androidx.compose.ui.graphics.Shape r27, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, int r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, kotlin.jvm.functions.Function0<java.lang.Float> r31, float r32, float r33, float r34, float r35, float r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
            r1 = r24
            r2 = r25
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r0 = r31
            r15 = r38
            r8 = 1757687417(0x68c42e79, float:7.411529E24)
            r9 = r37
            androidx.compose.runtime.Composer r14 = r9.startRestartGroup(r8)
            java.lang.String r9 = "C(NavigationItemLayout)P(8,3:c#ui.graphics.Color,5,1,2:c#material3.NavigationItemIconPosition,9!1,4:c#ui.unit.Dp,7:c#ui.unit.Dp,6:c#ui.unit.Dp,10:c#ui.unit.Dp,11:c#ui.unit.Dp)356@14947L1719:NavigationItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r9)
            r9 = r15 & 6
            r10 = 4
            r11 = 2
            if (r9 != 0) goto L2f
            boolean r9 = r14.changed(r1)
            if (r9 == 0) goto L2c
            r9 = r10
            goto L2d
        L2c:
            r9 = r11
        L2d:
            r9 = r9 | r15
            goto L30
        L2f:
            r9 = r15
        L30:
            r12 = r15 & 48
            r16 = 16
            if (r12 != 0) goto L42
            boolean r12 = r14.changed(r2)
            if (r12 == 0) goto L3f
            r12 = 32
            goto L41
        L3f:
            r12 = r16
        L41:
            r9 = r9 | r12
        L42:
            r12 = r15 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L52
            boolean r12 = r14.changed(r4)
            if (r12 == 0) goto L4f
            r12 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r12 = 128(0x80, float:1.8E-43)
        L51:
            r9 = r9 | r12
        L52:
            r12 = r15 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L62
            boolean r12 = r14.changedInstance(r5)
            if (r12 == 0) goto L5f
            r12 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r12 = 1024(0x400, float:1.435E-42)
        L61:
            r9 = r9 | r12
        L62:
            r12 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L72
            boolean r12 = r14.changed(r6)
            if (r12 == 0) goto L6f
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r12 = 8192(0x2000, float:1.148E-41)
        L71:
            r9 = r9 | r12
        L72:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r15
            if (r12 != 0) goto L83
            boolean r12 = r14.changedInstance(r7)
            if (r12 == 0) goto L80
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L82
        L80:
            r12 = 65536(0x10000, float:9.1835E-41)
        L82:
            r9 = r9 | r12
        L83:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 & r15
            if (r12 != 0) goto L94
            boolean r12 = r14.changedInstance(r0)
            if (r12 == 0) goto L91
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto L93
        L91:
            r12 = 524288(0x80000, float:7.34684E-40)
        L93:
            r9 = r9 | r12
        L94:
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r12 & r15
            if (r12 != 0) goto La9
            r12 = r32
            boolean r17 = r14.changed(r12)
            if (r17 == 0) goto La4
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto La6
        La4:
            r17 = 4194304(0x400000, float:5.877472E-39)
        La6:
            r9 = r9 | r17
            goto Lab
        La9:
            r12 = r32
        Lab:
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            r17 = r15 & r17
            r13 = r33
            if (r17 != 0) goto Lc0
            boolean r18 = r14.changed(r13)
            if (r18 == 0) goto Lbc
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbe
        Lbc:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        Lbe:
            r9 = r9 | r18
        Lc0:
            r18 = 805306368(0x30000000, float:4.656613E-10)
            r18 = r15 & r18
            r15 = r34
            if (r18 != 0) goto Ld5
            boolean r18 = r14.changed(r15)
            if (r18 == 0) goto Ld1
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld3
        Ld1:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        Ld3:
            r9 = r9 | r18
        Ld5:
            r18 = r39 & 6
            r15 = r35
            if (r18 != 0) goto Le6
            boolean r18 = r14.changed(r15)
            if (r18 == 0) goto Le2
            goto Le3
        Le2:
            r10 = r11
        Le3:
            r10 = r39 | r10
            goto Le8
        Le6:
            r10 = r39
        Le8:
            r11 = r39 & 48
            if (r11 != 0) goto Lf9
            r11 = r36
            boolean r18 = r14.changed(r11)
            if (r18 == 0) goto Lf6
            r16 = 32
        Lf6:
            r10 = r10 | r16
            goto Lfb
        Lf9:
            r11 = r36
        Lfb:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r8 = r9 & r16
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r8 != r11) goto L119
            r8 = r10 & 19
            r11 = 18
            if (r8 != r11) goto L119
            boolean r8 = r14.getSkipping()
            if (r8 != 0) goto L112
            goto L119
        L112:
            r14.skipToGroupEnd()
            r10 = r7
            r6 = r14
            goto L43c
        L119:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L127
            java.lang.String r8 = "androidx.compose.material3.NavigationItemLayout (NavigationItem.kt:355)"
            r11 = 1757687417(0x68c42e79, float:7.411529E24)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r9, r10, r8)
        L127:
            r16 = 1
            r11 = 0
            if (r7 == 0) goto L154
            androidx.compose.material3.NavigationItemIconPosition$Companion r8 = androidx.compose.material3.NavigationItemIconPosition.Companion
            int r8 = r8.m1990getTopxw1Ddg()
            boolean r8 = androidx.compose.material3.NavigationItemIconPosition.m1985equalsimpl0(r6, r8)
            if (r8 == 0) goto L139
            goto L154
        L139:
            androidx.compose.material3.StartIconMeasurePolicy r18 = new androidx.compose.material3.StartIconMeasurePolicy
            r19 = 0
            r8 = r18
            r20 = r9
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r35
            r13 = r19
            r8.<init>(r9, r10, r11, r12, r13)
            androidx.compose.ui.layout.MeasurePolicy r18 = (androidx.compose.ui.layout.MeasurePolicy) r18
            r6 = r14
        L151:
            r8 = r18
            goto L177
        L154:
            r20 = r9
            androidx.compose.material3.TopIconOrIconOnlyMeasurePolicy r17 = new androidx.compose.material3.TopIconOrIconOnlyMeasurePolicy
            if (r7 == 0) goto L15d
            r9 = r16
            goto L15e
        L15d:
            r9 = 0
        L15e:
            r18 = 0
            r8 = r17
            r10 = r31
            r11 = r32
            r12 = r33
            r13 = r34
            r6 = r14
            r14 = r36
            r15 = r18
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            r18 = r17
            androidx.compose.ui.layout.MeasurePolicy r18 = (androidx.compose.ui.layout.MeasurePolicy) r18
            goto L151
        L177:
            r15 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r14 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r15, r14)
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            r13 = 0
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r6, r13)
            androidx.compose.runtime.CompositionLocalMap r11 = r6.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r6, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r15 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r17 = r14
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r15, r14)
            androidx.compose.runtime.Applier r13 = r6.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L1ab
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1ab:
            r6.startReusableNode()
            boolean r13 = r6.getInserting()
            if (r13 == 0) goto L1b8
            r6.createNode(r12)
            goto L1bb
        L1b8:
            r6.useNode()
        L1bb:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r8, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r11 = r12.getInserting()
            if (r11 != 0) goto L1eb
            java.lang.Object r11 = r12.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r10)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 != 0) goto L1f9
        L1eb:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r12.updateRememberedValue(r11)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r12.apply(r10, r8)
        L1f9:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r9, r8)
            r8 = 1690051920(0x64bc2550, float:2.7765412E22)
            java.lang.String r9 = "C362@15191L32,359@15031L207,369@15552L31,367@15456L292,375@15761L50:NavigationItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r8, r9)
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            java.lang.String r9 = "indicatorRipple"
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r8, r9)
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.draw.ClipKt.clip(r8, r4)
            r18 = 0
            r19 = 7
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = r6
            r21 = r14
            r22 = r17
            r14 = r18
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r15 = r19
            androidx.compose.foundation.Indication r9 = androidx.compose.material3.RippleKt.m2087rippleOrFallbackImplementation9IZ8Weo(r9, r10, r11, r13, r14, r15)
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.IndicationKt.indication(r8, r1, r9)
            r9 = 0
            androidx.compose.foundation.layout.BoxKt.Box(r8, r6, r9)
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            java.lang.String r10 = "indicator"
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r8, r10)
            r10 = -776750382(0xffffffffd1b3bad2, float:-9.649168E10)
            java.lang.String r11 = "CC(remember):NavigationItem.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r10, r11)
            r10 = 3670016(0x380000, float:5.142788E-39)
            r10 = r20 & r10
            r11 = 1048576(0x100000, float:1.469368E-39)
            if (r10 != r11) goto L253
            goto L255
        L253:
            r16 = r9
        L255:
            java.lang.Object r10 = r6.rememberedValue()
            if (r16 != 0) goto L263
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r10 != r11) goto L26d
        L263:
            androidx.compose.material3.NavigationItemKt$NavigationItemLayout$1$1$1 r10 = new androidx.compose.material3.NavigationItemKt$NavigationItemLayout$1$1$1
            r10.<init>(r0)
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r6.updateRememberedValue(r10)
        L26d:
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r8, r10)
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.BackgroundKt.m235backgroundbw27NRU(r8, r2, r4)
            androidx.compose.foundation.layout.BoxKt.Box(r8, r6, r9)
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            java.lang.String r10 = "icon"
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r8, r10)
            r10 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r11 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r10, r11)
            androidx.compose.ui.Alignment$Companion r12 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r12 = r12.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r12 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r12, r9)
            r13 = r22
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r13)
            int r14 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r6, r9)
            androidx.compose.runtime.CompositionLocalMap r15 = r6.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r6, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r16.getConstructor()
            r9 = r21
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r10, r9)
            androidx.compose.runtime.Applier r10 = r6.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L2c3
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2c3:
            r6.startReusableNode()
            boolean r10 = r6.getInserting()
            if (r10 == 0) goto L2d0
            r6.createNode(r7)
            goto L2d3
        L2d0:
            r6.useNode()
        L2d3:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r12, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r15, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetCompositeKeyHash()
            boolean r12 = r7.getInserting()
            if (r12 != 0) goto L303
            java.lang.Object r12 = r7.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r15)
            if (r12 != 0) goto L311
        L303:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r7.updateRememberedValue(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r7.apply(r12, r10)
        L311:
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r8, r10)
            r7 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r8 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r10 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r10 = (androidx.compose.foundation.layout.BoxScope) r10
            r10 = 14502763(0xdd4b6b, float:2.03227E-38)
            java.lang.String r12 = "C375@15803L6:NavigationItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r10, r12)
            int r10 = r20 >> 9
            r10 = r10 & 14
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r5.invoke(r6, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r6.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r10 = -776741606(0xffffffffd1b3dd1a, float:-9.656358E10)
            r6.startReplaceGroup(r10)
            java.lang.String r10 = "377@15861L52"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r10)
            r10 = r30
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            if (r10 == 0) goto L424
            androidx.compose.ui.Modifier$Companion r14 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r14 = (androidx.compose.ui.Modifier) r14
            java.lang.String r15 = "label"
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r14, r15)
            r15 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r15, r11)
            androidx.compose.ui.Alignment$Companion r11 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r11 = r11.getTopStart()
            r15 = 0
            androidx.compose.ui.layout.MeasurePolicy r11 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r11, r15)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r13)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r6, r15)
            androidx.compose.runtime.CompositionLocalMap r13 = r6.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r6, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r15 = r15.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r12, r9)
            androidx.compose.runtime.Applier r9 = r6.getApplier()
            boolean r9 = r9 instanceof androidx.compose.runtime.Applier
            if (r9 != 0) goto L39e
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L39e:
            r6.startReusableNode()
            boolean r9 = r6.getInserting()
            if (r9 == 0) goto L3ab
            r6.createNode(r15)
            goto L3ae
        L3ab:
            r6.useNode()
        L3ae:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r11, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r13, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetCompositeKeyHash()
            boolean r12 = r9.getInserting()
            if (r12 != 0) goto L3de
            java.lang.Object r12 = r9.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto L3ec
        L3de:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            r9.updateRememberedValue(r12)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.apply(r7, r11)
        L3ec:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r14, r7)
            r7 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r7 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r7 = (androidx.compose.foundation.layout.BoxScope) r7
            r7 = 14602986(0xded2ea, float:2.0463142E-38)
            java.lang.String r8 = "C377@15904L7:NavigationItem.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r8)
            int r7 = r20 >> 15
            r7 = r7 & 14
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r10.invoke(r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r6.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
        L424:
            r6.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r6.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L43c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L43c:
            androidx.compose.runtime.ScopeUpdateScope r15 = r6.endRestartGroup()
            if (r15 == 0) goto L470
            androidx.compose.material3.NavigationItemKt$NavigationItemLayout$2 r16 = new androidx.compose.material3.NavigationItemKt$NavigationItemLayout$2
            r0 = r16
            r1 = r24
            r2 = r25
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r11 = r34
            r12 = r35
            r13 = r36
            r14 = r38
            r23 = r15
            r15 = r39
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r23
            r1.updateScope(r0)
        L470:
            return
    }

    private static final int NavigationItem_SHbi2eg$lambda$2(androidx.compose.runtime.MutableIntState r0) {
            androidx.compose.runtime.IntState r0 = (androidx.compose.runtime.IntState) r0
            int r0 = r0.getIntValue()
            return r0
    }

    private static final void NavigationItem_SHbi2eg$lambda$3(androidx.compose.runtime.MutableIntState r0, int r1) {
            r0.setIntValue(r1)
            return
    }

    /* renamed from: access$NavigationItemLayout-KmRX-Dg  reason: not valid java name */
    public static final /* synthetic */ void m1993access$NavigationItemLayoutKmRXDg(androidx.compose.foundation.interaction.InteractionSource r0, long r1, androidx.compose.ui.graphics.Shape r3, kotlin.jvm.functions.Function2 r4, int r5, kotlin.jvm.functions.Function2 r6, kotlin.jvm.functions.Function0 r7, float r8, float r9, float r10, float r11, float r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            m1992NavigationItemLayoutKmRXDg(r0, r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    public static final /* synthetic */ void access$NavigationItem_SHbi2eg$lambda$3(androidx.compose.runtime.MutableIntState r0, int r1) {
            NavigationItem_SHbi2eg$lambda$3(r0, r1)
            return
    }

    /* renamed from: access$placeIcon-X9ElhV4  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m1994access$placeIconX9ElhV4(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.ui.layout.Placeable r2, androidx.compose.ui.layout.Placeable r3, long r4) {
            androidx.compose.ui.layout.MeasureResult r0 = m1997placeIconX9ElhV4(r0, r1, r2, r3, r4)
            return r0
    }

    /* renamed from: access$placeLabelAndStartIcon-nru01g4  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m1995access$placeLabelAndStartIconnru01g4(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.ui.layout.Placeable r2, androidx.compose.ui.layout.Placeable r3, androidx.compose.ui.layout.Placeable r4, long r5, float r7) {
            androidx.compose.ui.layout.MeasureResult r0 = m1998placeLabelAndStartIconnru01g4(r0, r1, r2, r3, r4, r5, r7)
            return r0
    }

    /* renamed from: access$placeLabelAndTopIcon-qoqLrGI  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m1996access$placeLabelAndTopIconqoqLrGI(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.ui.layout.Placeable r2, androidx.compose.ui.layout.Placeable r3, androidx.compose.ui.layout.Placeable r4, long r5, float r7, float r8, float r9) {
            androidx.compose.ui.layout.MeasureResult r0 = m1999placeLabelAndTopIconqoqLrGI(r0, r1, r2, r3, r4, r5, r7, r8, r9)
            return r0
    }

    public static final float getNavigationItemMinHeight() {
            float r0 = androidx.compose.material3.NavigationItemKt.NavigationItemMinHeight
            return r0
    }

    public static final float getNavigationItemMinWidth() {
            float r0 = androidx.compose.material3.NavigationItemKt.NavigationItemMinWidth
            return r0
    }

    /* renamed from: placeIcon-X9ElhV4  reason: not valid java name */
    private static final androidx.compose.ui.layout.MeasureResult m1997placeIconX9ElhV4(androidx.compose.ui.layout.MeasureScope r16, androidx.compose.ui.layout.Placeable r17, androidx.compose.ui.layout.Placeable r18, androidx.compose.ui.layout.Placeable r19, long r20) {
            r0 = r20
            int r2 = r18.getWidth()
            int r4 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r0, r2)
            int r2 = r18.getHeight()
            int r5 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r0, r2)
            int r0 = r19.getWidth()
            int r0 = r4 - r0
            int r8 = r0 / 2
            int r0 = r19.getHeight()
            int r0 = r5 - r0
            int r9 = r0 / 2
            int r0 = r17.getWidth()
            int r0 = r4 - r0
            int r11 = r0 / 2
            int r0 = r17.getHeight()
            int r0 = r5 - r0
            int r12 = r0 / 2
            int r0 = r18.getWidth()
            int r0 = r4 - r0
            int r14 = r0 / 2
            int r0 = r18.getHeight()
            int r0 = r5 - r0
            int r15 = r0 / 2
            androidx.compose.material3.NavigationItemKt$placeIcon$1 r0 = new androidx.compose.material3.NavigationItemKt$placeIcon$1
            r6 = r0
            r7 = r19
            r10 = r17
            r13 = r18
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r7 = r0
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 4
            r9 = 0
            r6 = 0
            r3 = r16
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    /* renamed from: placeLabelAndStartIcon-nru01g4  reason: not valid java name */
    private static final androidx.compose.ui.layout.MeasureResult m1998placeLabelAndStartIconnru01g4(androidx.compose.ui.layout.MeasureScope r18, androidx.compose.ui.layout.Placeable r19, androidx.compose.ui.layout.Placeable r20, androidx.compose.ui.layout.Placeable r21, androidx.compose.ui.layout.Placeable r22, long r23, float r25) {
            r0 = r18
            r1 = r23
            r3 = r25
            int r4 = r21.getWidth()
            int r4 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r1, r4)
            int r5 = r21.getHeight()
            int r1 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r1, r5)
            int r2 = r22.getWidth()
            int r2 = r4 - r2
            int r7 = r2 / 2
            int r2 = r22.getHeight()
            int r2 = r1 - r2
            int r8 = r2 / 2
            int r2 = r20.getHeight()
            int r2 = r1 - r2
            int r14 = r2 / 2
            int r2 = r19.getHeight()
            int r2 = r1 - r2
            int r11 = r2 / 2
            int r2 = r20.getWidth()
            int r5 = r0.mo367roundToPx0680j_4(r3)
            int r2 = r2 + r5
            int r5 = r19.getWidth()
            int r2 = r2 + r5
            int r2 = r4 - r2
            int r13 = r2 / 2
            int r2 = r20.getWidth()
            int r2 = r2 + r13
            int r3 = r0.mo367roundToPx0680j_4(r3)
            int r10 = r2 + r3
            int r2 = r21.getWidth()
            int r2 = r4 - r2
            int r16 = r2 / 2
            int r2 = r21.getHeight()
            int r2 = r1 - r2
            int r17 = r2 / 2
            androidx.compose.material3.NavigationItemKt$placeLabelAndStartIcon$1 r2 = new androidx.compose.material3.NavigationItemKt$placeLabelAndStartIcon$1
            r5 = r2
            r6 = r22
            r9 = r19
            r12 = r20
            r15 = r21
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r3 = 4
            r5 = 0
            r6 = 0
            r19 = r4
            r20 = r1
            r21 = r6
            r22 = r2
            r23 = r3
            r24 = r5
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r18, r19, r20, r21, r22, r23, r24)
            return r0
    }

    /* renamed from: placeLabelAndTopIcon-qoqLrGI  reason: not valid java name */
    private static final androidx.compose.ui.layout.MeasureResult m1999placeLabelAndTopIconqoqLrGI(androidx.compose.ui.layout.MeasureScope r23, androidx.compose.ui.layout.Placeable r24, androidx.compose.ui.layout.Placeable r25, androidx.compose.ui.layout.Placeable r26, androidx.compose.ui.layout.Placeable r27, long r28, float r30, float r31, float r32) {
            r0 = r23
            r1 = r28
            r3 = r30
            r4 = r31
            r5 = r32
            int r6 = r24.getWidth()
            int r7 = r26.getWidth()
            int r6 = java.lang.Math.max(r6, r7)
            int r6 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r1, r6)
            int r7 = r26.getHeight()
            float r7 = (float) r7
            float r8 = r0.mo373toPx0680j_4(r3)
            float r7 = r7 + r8
            int r8 = r24.getHeight()
            float r8 = (float) r8
            float r7 = r7 + r8
            float r8 = r0.mo373toPx0680j_4(r5)
            r9 = 2
            float r10 = (float) r9
            float r8 = r8 * r10
            float r7 = r7 + r8
            int r7 = kotlin.math.MathKt.roundToInt(r7)
            int r1 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r1, r7)
            float r2 = r5 + r4
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            int r19 = r0.mo367roundToPx0680j_4(r2)
            int r2 = r25.getWidth()
            int r2 = r6 - r2
            int r18 = r2 / 2
            int r2 = r27.getWidth()
            int r2 = r6 - r2
            int r12 = r2 / 2
            int r2 = r0.mo367roundToPx0680j_4(r4)
            int r22 = r19 - r2
            int r2 = r24.getWidth()
            int r2 = r6 - r2
            int r15 = r2 / 2
            int r2 = r25.getHeight()
            int r2 = r19 + r2
            float r3 = r3 + r4
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            int r3 = r0.mo367roundToPx0680j_4(r3)
            int r16 = r2 + r3
            int r2 = r26.getWidth()
            int r2 = r6 - r2
            int r21 = r2 / 2
            androidx.compose.material3.NavigationItemKt$placeLabelAndTopIcon$1 r2 = new androidx.compose.material3.NavigationItemKt$placeLabelAndTopIcon$1
            r10 = r2
            r11 = r27
            r13 = r22
            r14 = r24
            r17 = r25
            r20 = r26
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r3 = 4
            r4 = 0
            r5 = 0
            r24 = r6
            r25 = r1
            r26 = r5
            r27 = r2
            r28 = r3
            r29 = r4
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r23, r24, r25, r26, r27, r28, r29)
            return r0
    }
}
