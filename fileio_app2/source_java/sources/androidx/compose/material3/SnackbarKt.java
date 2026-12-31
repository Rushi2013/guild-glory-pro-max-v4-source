package androidx.compose.material3;
/* compiled from: Snackbar.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001ae\u0010\n\u001a\u00020\u000b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001ag\u0010\u0018\u001a\u00020\u000b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000e2\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0003ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0017\u001aj\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010&\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a\u0099\u0001\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020 2\u0015\b\u0002\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\u0015\b\u0002\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\u0002\b\u000e2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u00142\b\b\u0002\u0010&\u001a\u00020\u00142\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0011\u0010*\u001a\r\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b+\u0010,\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, d2 = {"ContainerMaxWidth", "Landroidx/compose/ui/unit/Dp;", "F", "HeightToFirstLine", "HorizontalSpacing", "HorizontalSpacingButtonSide", "LongButtonVerticalOffset", "SeparateButtonExtraY", "SnackbarVerticalPadding", "TextEndExtraSpacing", "NewLineButtonSnackbar", "", "text", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "action", "dismissAction", "actionTextStyle", "Landroidx/compose/ui/text/TextStyle;", "actionContentColor", "Landroidx/compose/ui/graphics/Color;", "dismissActionContentColor", "NewLineButtonSnackbar-kKq0p4A", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;JJLandroidx/compose/runtime/Composer;I)V", "OneRowSnackbar", "actionTextColor", "dismissActionColor", "OneRowSnackbar-kKq0p4A", "Snackbar", "snackbarData", "Landroidx/compose/material3/SnackbarData;", "modifier", "Landroidx/compose/ui/Modifier;", "actionOnNewLine", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "containerColor", "contentColor", "actionColor", "Snackbar-sDKtq54", "(Landroidx/compose/material3/SnackbarData;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJJJJLandroidx/compose/runtime/Composer;II)V", "content", "Snackbar-eQBnUkQ", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/graphics/Shape;JJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnackbarKt {
    private static final float ContainerMaxWidth = 0.0f;
    private static final float HeightToFirstLine = 0.0f;
    private static final float HorizontalSpacing = 0.0f;
    private static final float HorizontalSpacingButtonSide = 0.0f;
    private static final float LongButtonVerticalOffset = 0.0f;
    private static final float SeparateButtonExtraY = 0.0f;
    private static final float SnackbarVerticalPadding = 0.0f;
    private static final float TextEndExtraSpacing = 0.0f;

    static {
            r0 = 600(0x258, float:8.41E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SnackbarKt.ContainerMaxWidth = r0
            r0 = 30
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SnackbarKt.HeightToFirstLine = r0
            r0 = 16
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SnackbarKt.HorizontalSpacing = r0
            r0 = 8
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SnackbarKt.HorizontalSpacingButtonSide = r1
            r1 = 2
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.SnackbarKt.SeparateButtonExtraY = r1
            r1 = 6
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.SnackbarKt.SnackbarVerticalPadding = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SnackbarKt.TextEndExtraSpacing = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SnackbarKt.LongButtonVerticalOffset = r0
            return
    }

    /* renamed from: NewLineButtonSnackbar-kKq0p4A  reason: not valid java name */
    private static final void m2206NewLineButtonSnackbarkKq0p4A(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.ui.text.TextStyle r32, long r33, long r35, androidx.compose.runtime.Composer r37, int r38) {
            r1 = r29
            r2 = r30
            r3 = r31
            r4 = r32
            r9 = r38
            r0 = -1332496681(0xffffffffb093b6d7, float:-1.0747624E-9)
            r5 = r37
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r6 = "C(NewLineButtonSnackbar)P(5!1,3,2,1:c#ui.graphics.Color,4:c#ui.graphics.Color)264@11690L1175:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r6)
            r6 = r9 & 6
            if (r6 != 0) goto L27
            boolean r6 = r5.changedInstance(r1)
            if (r6 == 0) goto L24
            r6 = 4
            goto L25
        L24:
            r6 = 2
        L25:
            r6 = r6 | r9
            goto L28
        L27:
            r6 = r9
        L28:
            r8 = r9 & 48
            if (r8 != 0) goto L38
            boolean r8 = r5.changedInstance(r2)
            if (r8 == 0) goto L35
            r8 = 32
            goto L37
        L35:
            r8 = 16
        L37:
            r6 = r6 | r8
        L38:
            r8 = r9 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L48
            boolean r8 = r5.changedInstance(r3)
            if (r8 == 0) goto L45
            r8 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r8 = 128(0x80, float:1.8E-43)
        L47:
            r6 = r6 | r8
        L48:
            r8 = r9 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L58
            boolean r8 = r5.changed(r4)
            if (r8 == 0) goto L55
            r8 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r8 = 1024(0x400, float:1.435E-42)
        L57:
            r6 = r6 | r8
        L58:
            r8 = r9 & 24576(0x6000, float:3.4438E-41)
            r10 = r33
            if (r8 != 0) goto L6a
            boolean r8 = r5.changed(r10)
            if (r8 == 0) goto L67
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r8 = 8192(0x2000, float:1.148E-41)
        L69:
            r6 = r6 | r8
        L6a:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r9
            r12 = r35
            if (r8 != 0) goto L7d
            boolean r8 = r5.changed(r12)
            if (r8 == 0) goto L7a
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L7c
        L7a:
            r8 = 65536(0x10000, float:9.1835E-41)
        L7c:
            r6 = r6 | r8
        L7d:
            r8 = 74899(0x12493, float:1.04956E-40)
            r8 = r8 & r6
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r8 != r14) goto L92
            boolean r8 = r5.getSkipping()
            if (r8 != 0) goto L8d
            goto L92
        L8d:
            r5.skipToGroupEnd()
            goto L456
        L92:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L9e
            r8 = -1
            java.lang.String r14 = "androidx.compose.material3.NewLineButtonSnackbar (Snackbar.kt:263)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r8, r14)
        L9e:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            float r8 = androidx.compose.material3.SnackbarKt.ContainerMaxWidth
            r14 = 0
            r15 = 1
            r7 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m733widthInVpY3zN4$default(r0, r14, r8, r15, r7)
            androidx.compose.ui.Modifier r16 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r14, r15, r7)
            float r17 = androidx.compose.material3.SnackbarKt.HorizontalSpacing
            float r20 = androidx.compose.material3.SnackbarKt.SeparateButtonExtraY
            r21 = 6
            r22 = 0
            r18 = 0
            r19 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r16, r17, r18, r19, r20, r21, r22)
            r7 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r8 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r8)
            androidx.compose.foundation.layout.Arrangement r7 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r7 = r7.getTop()
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r8 = r8.getStart()
            r14 = 0
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r7, r8, r5, r14)
            r8 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r15 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r8, r15)
            int r17 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r14)
            androidx.compose.runtime.CompositionLocalMap r8 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r19 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r14 = r19.getConstructor()
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r10 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r9, r10)
            androidx.compose.runtime.Applier r11 = r5.getApplier()
            boolean r11 = r11 instanceof androidx.compose.runtime.Applier
            if (r11 != 0) goto L105
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L105:
            r5.startReusableNode()
            boolean r11 = r5.getInserting()
            if (r11 == 0) goto L112
            r5.createNode(r14)
            goto L115
        L112:
            r5.useNode()
        L115:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r7, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r8, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r8 = r11.getInserting()
            if (r8 != 0) goto L145
            java.lang.Object r8 = r11.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r17)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r14)
            if (r8 != 0) goto L153
        L145:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r17)
            r11.updateRememberedValue(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r17)
            r11.apply(r8, r7)
        L153:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r0, r7)
            r0 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r7 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            r7 = -376152340(0xffffffffe9945eec, float:-2.242116E25)
            java.lang.String r8 = "C272@11979L191,279@12180L679:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r8)
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            float r8 = androidx.compose.material3.SnackbarKt.HeightToFirstLine
            float r11 = androidx.compose.material3.SnackbarKt.LongButtonVerticalOffset
            androidx.compose.ui.Modifier r21 = androidx.compose.foundation.layout.AlignmentLineKt.m535paddingFromBaselineVpY3zN4(r7, r8, r11)
            float r7 = androidx.compose.material3.SnackbarKt.HorizontalSpacingButtonSide
            r26 = 11
            r27 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r24 = r7
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r21, r22, r23, r24, r25, r26, r27)
            r11 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r14 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r11, r14)
            androidx.compose.ui.Alignment$Companion r17 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r11 = r17.getTopStart()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r11 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r11, r9)
            r21 = r7
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r15)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r22 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r22.getConstructor()
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r13, r10)
            androidx.compose.runtime.Applier r13 = r5.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L1cc
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1cc:
            r5.startReusableNode()
            boolean r13 = r5.getInserting()
            if (r13 == 0) goto L1d9
            r5.createNode(r12)
            goto L1dc
        L1d9:
            r5.useNode()
        L1dc:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r9, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r11 = r12.getInserting()
            if (r11 != 0) goto L20c
            java.lang.Object r11 = r12.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 != 0) goto L21a
        L20c:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r7)
            r12.updateRememberedValue(r11)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r12.apply(r7, r9)
        L21a:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r8, r7)
            r7 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r8 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r9 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r9 = (androidx.compose.foundation.layout.BoxScope) r9
            r9 = -1482962025(0xffffffffa79bcb97, float:-4.3241875E-15)
            java.lang.String r11 = "C276@12154L6:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r9, r11)
            r9 = r6 & 14
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r1.invoke(r5, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Alignment$Companion r11 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r11 = r11.getEnd()
            androidx.compose.ui.Modifier r22 = r0.align(r9, r11)
            if (r3 != 0) goto L265
            r25 = r21
            goto L26d
        L265:
            r0 = 0
            float r9 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            r25 = r0
        L26d:
            r27 = 11
            r28 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r22, r23, r24, r25, r26, r27, r28)
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r9, r14)
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getTopStart()
            r11 = 0
            androidx.compose.ui.layout.MeasurePolicy r9 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r9, r11)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r12, r15)
            int r12 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r11)
            androidx.compose.runtime.CompositionLocalMap r11 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r13.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r14, r10)
            androidx.compose.runtime.Applier r14 = r5.getApplier()
            boolean r14 = r14 instanceof androidx.compose.runtime.Applier
            if (r14 != 0) goto L2b5
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L2b5:
            r5.startReusableNode()
            boolean r14 = r5.getInserting()
            if (r14 == 0) goto L2c2
            r5.createNode(r13)
            goto L2c5
        L2c2:
            r5.useNode()
        L2c5:
            androidx.compose.runtime.Composer r13 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r9, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r11, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r11 = r13.getInserting()
            if (r11 != 0) goto L2f5
            java.lang.Object r11 = r13.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r12)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r14)
            if (r11 != 0) goto L303
        L2f5:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            r13.updateRememberedValue(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            r13.apply(r11, r9)
        L303:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r0, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -1482754232(0xffffffffa79ef748, float:-4.4121912E-15)
            java.lang.String r7 = "C283@12348L501:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            r0 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r7 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.foundation.layout.Arrangement r7 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r7 = r7.getStart()
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r8 = r8.getTop()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r7, r8, r5, r9)
            r8 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r8, r15)
            int r8 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r12, r10)
            androidx.compose.runtime.Applier r10 = r5.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L361
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L361:
            r5.startReusableNode()
            boolean r10 = r5.getInserting()
            if (r10 == 0) goto L36e
            r5.createNode(r11)
            goto L371
        L36e:
            r5.useNode()
        L371:
            androidx.compose.runtime.Composer r10 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r7, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r9, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r9 = r10.getInserting()
            if (r9 != 0) goto L3a1
            java.lang.Object r9 = r10.rememberedValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r11)
            if (r9 != 0) goto L3af
        L3a1:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r10.updateRememberedValue(r9)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r10.apply(r8, r7)
        L3af:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r0, r7)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r7 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r0 = 1996615437(0x7701ef0d, float:2.6353704E33)
            java.lang.String r7 = "C284@12370L208:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            r0 = 2
            androidx.compose.runtime.ProvidedValue[] r0 = new androidx.compose.runtime.ProvidedValue[r0]
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r8 = androidx.compose.ui.graphics.Color.m3830boximpl(r33)
            androidx.compose.runtime.ProvidedValue r7 = r7.provides(r8)
            r8 = 0
            r0[r8] = r7
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.ProvidedValue r7 = r7.provides(r4)
            r8 = 1
            r0[r8] = r7
            int r7 = androidx.compose.runtime.ProvidedValue.$stable
            r8 = r6 & 112(0x70, float:1.57E-43)
            r7 = r7 | r8
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r2, r5, r7)
            r0 = 618603253(0x24df22f5, float:9.677005E-17)
            r5.startReplaceGroup(r0)
            java.lang.String r0 = "290@12644L173"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r0)
            if (r3 == 0) goto L414
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r7 = androidx.compose.ui.graphics.Color.m3830boximpl(r35)
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r7)
            int r7 = androidx.compose.runtime.ProvidedValue.$stable
            int r6 = r6 >> 3
            r6 = r6 & 112(0x70, float:1.57E-43)
            r6 = r6 | r7
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r3, r5, r6)
        L414:
            r5.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L456
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L456:
            androidx.compose.runtime.ScopeUpdateScope r10 = r5.endRestartGroup()
            if (r10 == 0) goto L475
            androidx.compose.material3.SnackbarKt$NewLineButtonSnackbar$2 r11 = new androidx.compose.material3.SnackbarKt$NewLineButtonSnackbar$2
            r0 = r11
            r1 = r29
            r2 = r30
            r3 = r31
            r4 = r32
            r5 = r33
            r7 = r35
            r9 = r38
            r0.<init>(r1, r2, r3, r4, r5, r7, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L475:
            return
    }

    /* renamed from: OneRowSnackbar-kKq0p4A  reason: not valid java name */
    private static final void m2207OneRowSnackbarkKq0p4A(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.ui.text.TextStyle r24, long r25, long r27, androidx.compose.runtime.Composer r29, int r30) {
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r9 = r30
            r0 = -903235475(0xffffffffca29b86d, float:-2780699.2)
            r5 = r29
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r6 = "C(OneRowSnackbar)P(5!1,3,2,1:c#ui.graphics.Color,4:c#ui.graphics.Color)338@14229L3580,312@13223L4586:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r6)
            r6 = r9 & 6
            if (r6 != 0) goto L27
            boolean r6 = r5.changedInstance(r1)
            if (r6 == 0) goto L24
            r6 = 4
            goto L25
        L24:
            r6 = 2
        L25:
            r6 = r6 | r9
            goto L28
        L27:
            r6 = r9
        L28:
            r8 = r9 & 48
            if (r8 != 0) goto L38
            boolean r8 = r5.changedInstance(r2)
            if (r8 == 0) goto L35
            r8 = 32
            goto L37
        L35:
            r8 = 16
        L37:
            r6 = r6 | r8
        L38:
            r8 = r9 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L48
            boolean r8 = r5.changedInstance(r3)
            if (r8 == 0) goto L45
            r8 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r8 = 128(0x80, float:1.8E-43)
        L47:
            r6 = r6 | r8
        L48:
            r8 = r9 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L58
            boolean r8 = r5.changed(r4)
            if (r8 == 0) goto L55
            r8 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r8 = 1024(0x400, float:1.435E-42)
        L57:
            r6 = r6 | r8
        L58:
            r8 = r9 & 24576(0x6000, float:3.4438E-41)
            r10 = r25
            if (r8 != 0) goto L6a
            boolean r8 = r5.changed(r10)
            if (r8 == 0) goto L67
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r8 = 8192(0x2000, float:1.148E-41)
        L69:
            r6 = r6 | r8
        L6a:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r9
            r12 = r27
            if (r8 != 0) goto L7d
            boolean r8 = r5.changed(r12)
            if (r8 == 0) goto L7a
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L7c
        L7a:
            r8 = 65536(0x10000, float:9.1835E-41)
        L7c:
            r6 = r6 | r8
        L7d:
            r8 = 74899(0x12493, float:1.04956E-40)
            r8 = r8 & r6
            r14 = 74898(0x12492, float:1.04954E-40)
            if (r8 != r14) goto L92
            boolean r8 = r5.getSkipping()
            if (r8 != 0) goto L8d
            goto L92
        L8d:
            r5.skipToGroupEnd()
            goto L436
        L92:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L9e
            r8 = -1
            java.lang.String r14 = "androidx.compose.material3.OneRowSnackbar (Snackbar.kt:308)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r8, r14)
        L9e:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            r14 = r0
            androidx.compose.ui.Modifier r14 = (androidx.compose.ui.Modifier) r14
            float r15 = androidx.compose.material3.SnackbarKt.HorizontalSpacing
            r0 = 0
            if (r3 != 0) goto Lab
            float r8 = androidx.compose.material3.SnackbarKt.HorizontalSpacingButtonSide
            goto Lb0
        Lab:
            float r8 = (float) r0
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
        Lb0:
            r17 = r8
            r19 = 10
            r20 = 0
            r16 = 0
            r18 = 0
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r14, r15, r16, r17, r18, r19, r20)
            r14 = 1386942712(0x52ab10f8, float:3.6736205E11)
            java.lang.String r15 = "CC(remember):Snackbar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r14, r15)
            java.lang.Object r14 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            java.lang.String r7 = "text"
            java.lang.String r0 = "action"
            java.lang.String r9 = "dismissAction"
            if (r14 != r15) goto Le3
            androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1 r14 = new androidx.compose.material3.SnackbarKt$OneRowSnackbar$2$1
            r14.<init>(r0, r9, r7)
            androidx.compose.ui.layout.MeasurePolicy r14 = (androidx.compose.ui.layout.MeasurePolicy) r14
            r5.updateRememberedValue(r14)
        Le3:
            androidx.compose.ui.layout.MeasurePolicy r14 = (androidx.compose.ui.layout.MeasurePolicy) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r15 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r10 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r15, r10)
            r11 = 0
            int r17 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r11)
            androidx.compose.runtime.CompositionLocalMap r11 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r18 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r15 = r18.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r12, r13)
            androidx.compose.runtime.Applier r12 = r5.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L116
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L116:
            r5.startReusableNode()
            boolean r12 = r5.getInserting()
            if (r12 == 0) goto L123
            r5.createNode(r15)
            goto L126
        L123:
            r5.useNode()
        L126:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r15 = r15.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r14, r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r11, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetCompositeKeyHash()
            boolean r14 = r12.getInserting()
            if (r14 != 0) goto L156
            java.lang.Object r14 = r12.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r17)
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 != 0) goto L164
        L156:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r17)
            r12.updateRememberedValue(r14)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r17)
            r12.apply(r14, r11)
        L164:
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r8, r11)
            r8 = 2016566027(0x78325b0b, float:1.4469928E34)
            java.lang.String r11 = "C314@13253L86:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r8, r11)
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r8, r7)
            float r8 = androidx.compose.material3.SnackbarKt.SnackbarVerticalPadding
            r11 = 0
            r12 = 0
            r14 = 1
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r7, r12, r8, r14, r11)
            r8 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r11 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r8, r11)
            androidx.compose.ui.Alignment$Companion r12 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r12 = r12.getTopStart()
            r15 = 0
            androidx.compose.ui.layout.MeasurePolicy r12 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r12, r15)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r14, r10)
            int r14 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r15)
            androidx.compose.runtime.CompositionLocalMap r15 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r20 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r20.getConstructor()
            r20 = r9
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r9, r13)
            androidx.compose.runtime.Applier r9 = r5.getApplier()
            boolean r9 = r9 instanceof androidx.compose.runtime.Applier
            if (r9 != 0) goto L1c4
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1c4:
            r5.startReusableNode()
            boolean r9 = r5.getInserting()
            if (r9 == 0) goto L1d1
            r5.createNode(r8)
            goto L1d4
        L1d1:
            r5.useNode()
        L1d4:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r12, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r15, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r12 = r8.getInserting()
            if (r12 != 0) goto L204
            java.lang.Object r12 = r8.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r15)
            if (r12 != 0) goto L212
        L204:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r8.updateRememberedValue(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r8.apply(r12, r9)
        L212:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r7, r9)
            r7 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r8 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r9 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r9 = (androidx.compose.foundation.layout.BoxScope) r9
            r9 = 1308937155(0x4e04cbc3, float:5.5698656E8)
            java.lang.String r12 = "C314@13331L6:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r9, r12)
            r9 = r6 & 14
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r1.invoke(r5, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r9 = -904778058(0xffffffffca122eb6, float:-2395053.5)
            r5.startReplaceGroup(r9)
            java.lang.String r9 = "316@13390L295"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r9)
            if (r2 == 0) goto L339
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r9, r0)
            r9 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r9, r11)
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r9 = r9.getTopStart()
            r12 = 0
            androidx.compose.ui.layout.MeasurePolicy r9 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r9, r12)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r14, r10)
            int r14 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r12)
            androidx.compose.runtime.CompositionLocalMap r12 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r15 = r15.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r13)
            androidx.compose.runtime.Applier r7 = r5.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L299
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L299:
            r5.startReusableNode()
            boolean r7 = r5.getInserting()
            if (r7 == 0) goto L2a6
            r5.createNode(r15)
            goto L2a9
        L2a6:
            r5.useNode()
        L2a9:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r15 = r15.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r9, r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r12, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r12 = r7.getInserting()
            if (r12 != 0) goto L2d9
            java.lang.Object r12 = r7.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r15)
            if (r12 != 0) goto L2e7
        L2d9:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r7.updateRememberedValue(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r7.apply(r12, r9)
        L2e7:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r0, r9)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 1309057900(0x4e06a36c, float:5.6471424E8)
            java.lang.String r7 = "C317@13446L221:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            r0 = 2
            androidx.compose.runtime.ProvidedValue[] r0 = new androidx.compose.runtime.ProvidedValue[r0]
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r9 = androidx.compose.ui.graphics.Color.m3830boximpl(r25)
            androidx.compose.runtime.ProvidedValue r7 = r7.provides(r9)
            r9 = 0
            r0[r9] = r7
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.ProvidedValue r7 = r7.provides(r4)
            r9 = 1
            r0[r9] = r7
            int r7 = androidx.compose.runtime.ProvidedValue.$stable
            r9 = r6 & 112(0x70, float:1.57E-43)
            r7 = r7 | r9
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r2, r5, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
        L339:
            r5.endReplaceGroup()
            r0 = -904766579(0xffffffffca125b8d, float:-2397923.2)
            r5.startReplaceGroup(r0)
            java.lang.String r0 = "325@13757L247"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r0)
            if (r3 == 0) goto L41e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r7 = r20
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r0, r7)
            r7 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r11)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getTopStart()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r9)
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r11, r10)
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r9)
            androidx.compose.runtime.CompositionLocalMap r10 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r12, r13)
            androidx.compose.runtime.Applier r12 = r5.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L38d
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L38d:
            r5.startReusableNode()
            boolean r12 = r5.getInserting()
            if (r12 == 0) goto L39a
            r5.createNode(r11)
            goto L39d
        L39a:
            r5.useNode()
        L39d:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r7, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r10, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r10 = r11.getInserting()
            if (r10 != 0) goto L3cd
            java.lang.Object r10 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L3db
        L3cd:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r11.updateRememberedValue(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r11.apply(r9, r7)
        L3db:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r0, r7)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 1309427203(0x4e0c4603, float:5.8834963E8)
            java.lang.String r7 = "C326@13820L166:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r7)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r7 = androidx.compose.ui.graphics.Color.m3830boximpl(r27)
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r7)
            int r7 = androidx.compose.runtime.ProvidedValue.$stable
            int r6 = r6 >> 3
            r6 = r6 & 112(0x70, float:1.57E-43)
            r6 = r6 | r7
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r3, r5, r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
        L41e:
            r5.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L436
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L436:
            androidx.compose.runtime.ScopeUpdateScope r10 = r5.endRestartGroup()
            if (r10 == 0) goto L455
            androidx.compose.material3.SnackbarKt$OneRowSnackbar$3 r11 = new androidx.compose.material3.SnackbarKt$OneRowSnackbar$3
            r0 = r11
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r7 = r27
            r9 = r30
            r0.<init>(r1, r2, r3, r4, r5, r7, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L455:
            return
    }

    /* renamed from: Snackbar-eQBnUkQ  reason: not valid java name */
    public static final void m2208SnackbareQBnUkQ(androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, boolean r27, androidx.compose.ui.graphics.Shape r28, long r29, long r31, long r33, long r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r15 = r39
            r14 = r40
            r0 = -1235788955(0xffffffffb6575b65, float:-3.2090695E-6)
            r1 = r38
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(Snackbar)P(8!1,6,2,9,3:c#ui.graphics.Color,5:c#ui.graphics.Color,1:c#ui.graphics.Color,7:c#ui.graphics.Color)107@5066L5,108@5118L5,109@5168L12,110@5231L18,111@5307L25,120@5574L1123,114@5378L1319:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r14 & 1
            if (r2 == 0) goto L1c
            r3 = r15 | 6
            r4 = r3
            r3 = r24
            goto L30
        L1c:
            r3 = r15 & 6
            if (r3 != 0) goto L2d
            r3 = r24
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r15
            goto L30
        L2d:
            r3 = r24
            r4 = r15
        L30:
            r5 = r14 & 2
            if (r5 == 0) goto L37
            r4 = r4 | 48
            goto L4a
        L37:
            r6 = r15 & 48
            if (r6 != 0) goto L4a
            r6 = r25
            boolean r7 = r1.changedInstance(r6)
            if (r7 == 0) goto L46
            r7 = 32
            goto L48
        L46:
            r7 = 16
        L48:
            r4 = r4 | r7
            goto L4c
        L4a:
            r6 = r25
        L4c:
            r7 = r14 & 4
            if (r7 == 0) goto L53
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r8 = r15 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L66
            r8 = r26
            boolean r9 = r1.changedInstance(r8)
            if (r9 == 0) goto L62
            r9 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r9 = 128(0x80, float:1.8E-43)
        L64:
            r4 = r4 | r9
            goto L68
        L66:
            r8 = r26
        L68:
            r9 = r14 & 8
            if (r9 == 0) goto L6f
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r10 = r15 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L82
            r10 = r27
            boolean r11 = r1.changed(r10)
            if (r11 == 0) goto L7e
            r11 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r11 = 1024(0x400, float:1.435E-42)
        L80:
            r4 = r4 | r11
            goto L84
        L82:
            r10 = r27
        L84:
            r11 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9d
            r11 = r14 & 16
            if (r11 != 0) goto L97
            r11 = r28
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L99
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L9b
        L97:
            r11 = r28
        L99:
            r12 = 8192(0x2000, float:1.148E-41)
        L9b:
            r4 = r4 | r12
            goto L9f
        L9d:
            r11 = r28
        L9f:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r15
            if (r12 != 0) goto Lba
            r12 = r14 & 32
            if (r12 != 0) goto Lb3
            r12 = r29
            boolean r16 = r1.changed(r12)
            if (r16 == 0) goto Lb5
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb7
        Lb3:
            r12 = r29
        Lb5:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb7:
            r4 = r4 | r16
            goto Lbc
        Lba:
            r12 = r29
        Lbc:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r15 & r16
            if (r16 != 0) goto Ld6
            r16 = r14 & 64
            r10 = r31
            if (r16 != 0) goto Ld1
            boolean r16 = r1.changed(r10)
            if (r16 == 0) goto Ld1
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld3
        Ld1:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld3:
            r4 = r4 | r16
            goto Ld8
        Ld6:
            r10 = r31
        Ld8:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r15 & r16
            if (r16 != 0) goto Lf1
            r0 = r14 & 128(0x80, float:1.8E-43)
            r10 = r33
            if (r0 != 0) goto Led
            boolean r0 = r1.changed(r10)
            if (r0 == 0) goto Led
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Led:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r4 = r4 | r0
            goto Lf3
        Lf1:
            r10 = r33
        Lf3:
            r0 = 100663296(0x6000000, float:2.4074124E-35)
            r0 = r0 & r15
            if (r0 != 0) goto L10b
            r0 = r14 & 256(0x100, float:3.59E-43)
            r10 = r35
            if (r0 != 0) goto L107
            boolean r0 = r1.changed(r10)
            if (r0 == 0) goto L107
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            goto L109
        L107:
            r0 = 33554432(0x2000000, float:9.403955E-38)
        L109:
            r4 = r4 | r0
            goto L10d
        L10b:
            r10 = r35
        L10d:
            r0 = r14 & 512(0x200, float:7.17E-43)
            r17 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L116
            r4 = r4 | r17
            goto L12a
        L116:
            r0 = r15 & r17
            if (r0 != 0) goto L12a
            r0 = r37
            boolean r17 = r1.changedInstance(r0)
            if (r17 == 0) goto L125
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto L127
        L125:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        L127:
            r4 = r4 | r17
            goto L12c
        L12a:
            r0 = r37
        L12c:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r4 & r17
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r3) goto L14f
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L13d
            goto L14f
        L13d:
            r1.skipToGroupEnd()
            r2 = r24
            r4 = r27
            r5 = r28
            r3 = r8
            r16 = r10
            r8 = r31
            r10 = r33
            goto L273
        L14f:
            r1.startDefaults()
            r0 = r15 & 1
            r3 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = -3670017(0xffffffffffc7ffff, float:NaN)
            r19 = -458753(0xfffffffffff8ffff, float:NaN)
            r20 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L199
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L16c
            goto L199
        L16c:
            r1.skipToGroupEnd()
            r0 = r14 & 16
            if (r0 == 0) goto L175
            r4 = r4 & r20
        L175:
            r0 = r14 & 32
            if (r0 == 0) goto L17b
            r4 = r4 & r19
        L17b:
            r0 = r14 & 64
            if (r0 == 0) goto L181
            r4 = r4 & r18
        L181:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L187
            r4 = r4 & r17
        L187:
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L18c
            r4 = r4 & r3
        L18c:
            r0 = r24
            r5 = r27
            r7 = r28
            r19 = r31
            r21 = r33
            r2 = r8
            goto L1f6
        L199:
            if (r2 == 0) goto L1a0
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1a2
        L1a0:
            r0 = r24
        L1a2:
            r2 = 0
            if (r5 == 0) goto L1a6
            r6 = r2
        L1a6:
            if (r7 == 0) goto L1a9
            goto L1aa
        L1a9:
            r2 = r8
        L1aa:
            if (r9 == 0) goto L1ae
            r5 = 0
            goto L1b0
        L1ae:
            r5 = r27
        L1b0:
            r7 = r14 & 16
            r8 = 6
            if (r7 == 0) goto L1be
            androidx.compose.material3.SnackbarDefaults r7 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r7 = r7.getShape(r1, r8)
            r4 = r4 & r20
            goto L1c0
        L1be:
            r7 = r28
        L1c0:
            r9 = r14 & 32
            if (r9 == 0) goto L1cc
            androidx.compose.material3.SnackbarDefaults r9 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r12 = r9.getColor(r1, r8)
            r4 = r4 & r19
        L1cc:
            r9 = r14 & 64
            if (r9 == 0) goto L1d9
            androidx.compose.material3.SnackbarDefaults r9 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r19 = r9.getContentColor(r1, r8)
            r4 = r4 & r18
            goto L1db
        L1d9:
            r19 = r31
        L1db:
            r9 = r14 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L1e8
            androidx.compose.material3.SnackbarDefaults r9 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r21 = r9.getActionContentColor(r1, r8)
            r4 = r4 & r17
            goto L1ea
        L1e8:
            r21 = r33
        L1ea:
            r9 = r14 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L1f6
            androidx.compose.material3.SnackbarDefaults r9 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r8 = r9.getDismissActionContentColor(r1, r8)
            r4 = r4 & r3
            r10 = r8
        L1f6:
            r1.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L208
            r3 = -1
            java.lang.String r8 = "androidx.compose.material3.Snackbar (Snackbar.kt:113)"
            r9 = -1235788955(0xffffffffb6575b65, float:-3.2090695E-6)
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r4, r3, r8)
        L208:
            androidx.compose.material3.tokens.SnackbarTokens r3 = androidx.compose.material3.tokens.SnackbarTokens.INSTANCE
            float r3 = r3.m3182getContainerElevationD9Ej5fM()
            androidx.compose.material3.SnackbarKt$Snackbar$1 r8 = new androidx.compose.material3.SnackbarKt$Snackbar$1
            r24 = r8
            r25 = r5
            r26 = r6
            r27 = r37
            r28 = r2
            r29 = r21
            r31 = r10
            r24.<init>(r25, r26, r27, r28, r29, r31)
            r9 = 54
            r38 = r2
            r2 = -1829663446(0xffffffff92f18d2a, float:-1.5244038E-27)
            r16 = r5
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r5, r8, r1, r9)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r5 = r4 & 14
            r8 = 12779520(0xc30000, float:1.7907922E-38)
            r5 = r5 | r8
            int r4 = r4 >> 9
            r8 = r4 & 112(0x70, float:1.57E-43)
            r5 = r5 | r8
            r8 = r4 & 896(0x380, float:1.256E-42)
            r5 = r5 | r8
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r5
            r5 = 80
            r8 = 0
            r9 = 0
            r24 = r0
            r25 = r7
            r26 = r12
            r28 = r19
            r30 = r8
            r31 = r3
            r32 = r9
            r33 = r2
            r34 = r1
            r35 = r4
            r36 = r5
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r24, r25, r26, r28, r30, r31, r32, r33, r34, r35, r36)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L267
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L267:
            r3 = r38
            r2 = r0
            r5 = r7
            r4 = r16
            r8 = r19
            r16 = r10
            r10 = r21
        L273:
            androidx.compose.runtime.ScopeUpdateScope r7 = r1.endRestartGroup()
            if (r7 == 0) goto L296
            androidx.compose.material3.SnackbarKt$Snackbar$2 r18 = new androidx.compose.material3.SnackbarKt$Snackbar$2
            r0 = r18
            r1 = r2
            r2 = r6
            r23 = r7
            r6 = r12
            r12 = r16
            r14 = r37
            r15 = r39
            r16 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r10, r12, r14, r15, r16)
            r0 = r18
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r23
            r1.updateScope(r0)
        L296:
            return
    }

    /* renamed from: Snackbar-sDKtq54  reason: not valid java name */
    public static final void m2209SnackbarsDKtq54(androidx.compose.material3.SnackbarData r38, androidx.compose.ui.Modifier r39, boolean r40, androidx.compose.ui.graphics.Shape r41, long r42, long r44, long r46, long r48, long r50, androidx.compose.runtime.Composer r52, int r53, int r54) {
            r1 = r38
            r15 = r53
            r13 = r54
            r0 = 274621471(0x105e641f, float:4.385891E-29)
            r2 = r52
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(Snackbar)P(8,6,2,7,3:c#ui.graphics.Color,4:c#ui.graphics.Color,0:c#ui.graphics.Color,1:c#ui.graphics.Color,5:c#ui.graphics.Color)205@9602L5,206@9654L5,207@9704L12,208@9760L11,209@9822L18,210@9898L25,251@11371L38,241@10959L456:Snackbar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r13 & 1
            if (r3 == 0) goto L1b
            r3 = r15 | 6
            goto L2b
        L1b:
            r3 = r15 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r15
            goto L2b
        L2a:
            r3 = r15
        L2b:
            r4 = r13 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r5 = r15 & 48
            if (r5 != 0) goto L45
            r5 = r39
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r3 = r3 | r6
            goto L47
        L45:
            r5 = r39
        L47:
            r6 = r13 & 4
            if (r6 == 0) goto L4e
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r7 = r15 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L61
            r7 = r40
            boolean r8 = r2.changed(r7)
            if (r8 == 0) goto L5d
            r8 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r8 = 128(0x80, float:1.8E-43)
        L5f:
            r3 = r3 | r8
            goto L63
        L61:
            r7 = r40
        L63:
            r8 = r15 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7c
            r8 = r13 & 8
            if (r8 != 0) goto L76
            r8 = r41
            boolean r9 = r2.changed(r8)
            if (r9 == 0) goto L78
            r9 = 2048(0x800, float:2.87E-42)
            goto L7a
        L76:
            r8 = r41
        L78:
            r9 = 1024(0x400, float:1.435E-42)
        L7a:
            r3 = r3 | r9
            goto L7e
        L7c:
            r8 = r41
        L7e:
            r9 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L97
            r9 = r13 & 16
            if (r9 != 0) goto L91
            r9 = r42
            boolean r11 = r2.changed(r9)
            if (r11 == 0) goto L93
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L91:
            r9 = r42
        L93:
            r11 = 8192(0x2000, float:1.148E-41)
        L95:
            r3 = r3 | r11
            goto L99
        L97:
            r9 = r42
        L99:
            r11 = 196608(0x30000, float:2.75506E-40)
            r11 = r11 & r15
            if (r11 != 0) goto Lb3
            r11 = r13 & 32
            if (r11 != 0) goto Lad
            r11 = r44
            boolean r14 = r2.changed(r11)
            if (r14 == 0) goto Laf
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Lad:
            r11 = r44
        Laf:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r3 = r3 | r14
            goto Lb5
        Lb3:
            r11 = r44
        Lb5:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r15
            if (r14 != 0) goto Lce
            r14 = r13 & 64
            r0 = r46
            if (r14 != 0) goto Lc9
            boolean r16 = r2.changed(r0)
            if (r16 == 0) goto Lc9
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcb
        Lc9:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcb:
            r3 = r3 | r16
            goto Ld0
        Lce:
            r0 = r46
        Ld0:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r15 & r16
            if (r16 != 0) goto Le9
            r14 = r13 & 128(0x80, float:1.8E-43)
            r0 = r48
            if (r14 != 0) goto Le5
            boolean r14 = r2.changed(r0)
            if (r14 == 0) goto Le5
            r14 = 8388608(0x800000, float:1.1754944E-38)
            goto Le7
        Le5:
            r14 = 4194304(0x400000, float:5.877472E-39)
        Le7:
            r3 = r3 | r14
            goto Leb
        Le9:
            r0 = r48
        Leb:
            r14 = 100663296(0x6000000, float:2.4074124E-35)
            r14 = r14 & r15
            if (r14 != 0) goto L103
            r14 = r13 & 256(0x100, float:3.59E-43)
            r0 = r50
            if (r14 != 0) goto Lff
            boolean r14 = r2.changed(r0)
            if (r14 == 0) goto Lff
            r14 = 67108864(0x4000000, float:1.5046328E-36)
            goto L101
        Lff:
            r14 = 33554432(0x2000000, float:9.403955E-38)
        L101:
            r3 = r3 | r14
            goto L105
        L103:
            r0 = r50
        L105:
            r14 = 38347923(0x2492493, float:1.4777644E-37)
            r14 = r14 & r3
            r0 = 38347922(0x2492492, float:1.4777643E-37)
            if (r14 != r0) goto L126
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto L115
            goto L126
        L115:
            r2.skipToGroupEnd()
            r14 = r38
            r33 = r48
            r35 = r50
            r3 = r7
            r4 = r8
            r7 = r9
            r9 = r11
            r11 = r46
            goto L2b5
        L126:
            r2.startDefaults()
            r0 = r15 & 1
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r14 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r16 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L175
            boolean r0 = r2.getDefaultsInvalid()
            if (r0 == 0) goto L143
            goto L175
        L143:
            r2.skipToGroupEnd()
            r0 = r13 & 8
            if (r0 == 0) goto L14c
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L14c:
            r0 = r13 & 16
            if (r0 == 0) goto L152
            r3 = r3 & r18
        L152:
            r0 = r13 & 32
            if (r0 == 0) goto L158
            r3 = r3 & r17
        L158:
            r0 = r13 & 64
            if (r0 == 0) goto L15e
            r3 = r3 & r16
        L15e:
            r0 = r13 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L163
            r3 = r3 & r14
        L163:
            r0 = r13 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L168
            r3 = r3 & r1
        L168:
            r33 = r48
            r35 = r50
            r0 = r5
            r4 = r7
            r5 = r8
            r7 = r9
            r9 = r11
            r11 = r46
            goto L1e3
        L175:
            if (r4 == 0) goto L17c
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L17d
        L17c:
            r0 = r5
        L17d:
            if (r6 == 0) goto L181
            r4 = 0
            goto L182
        L181:
            r4 = r7
        L182:
            r5 = r13 & 8
            r6 = 6
            if (r5 == 0) goto L190
            androidx.compose.material3.SnackbarDefaults r5 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r5 = r5.getShape(r2, r6)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
            goto L191
        L190:
            r5 = r8
        L191:
            r7 = r13 & 16
            if (r7 == 0) goto L19e
            androidx.compose.material3.SnackbarDefaults r7 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r7 = r7.getColor(r2, r6)
            r3 = r3 & r18
            goto L19f
        L19e:
            r7 = r9
        L19f:
            r9 = r13 & 32
            if (r9 == 0) goto L1ac
            androidx.compose.material3.SnackbarDefaults r9 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r9 = r9.getContentColor(r2, r6)
            r3 = r3 & r17
            goto L1ad
        L1ac:
            r9 = r11
        L1ad:
            r11 = r13 & 64
            if (r11 == 0) goto L1ba
            androidx.compose.material3.SnackbarDefaults r11 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r11 = r11.getActionColor(r2, r6)
            r3 = r3 & r16
            goto L1bc
        L1ba:
            r11 = r46
        L1bc:
            r1 = r13 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1ca
            androidx.compose.material3.SnackbarDefaults r1 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r17 = r1.getActionContentColor(r2, r6)
            r1 = r3 & r14
            r3 = r1
            goto L1cc
        L1ca:
            r17 = r48
        L1cc:
            r1 = r13 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L1df
            androidx.compose.material3.SnackbarDefaults r1 = androidx.compose.material3.SnackbarDefaults.INSTANCE
            long r19 = r1.getDismissActionContentColor(r2, r6)
            r1 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r3 = r3 & r1
            r33 = r17
            r35 = r19
            goto L1e3
        L1df:
            r35 = r50
            r33 = r17
        L1e3:
            r2.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1f5
            r1 = -1
            java.lang.String r6 = "androidx.compose.material3.Snackbar (Snackbar.kt:211)"
            r14 = 274621471(0x105e641f, float:4.385891E-29)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r3, r1, r6)
        L1f5:
            androidx.compose.material3.SnackbarVisuals r1 = r38.getVisuals()
            java.lang.String r1 = r1.getActionLabel()
            r6 = 1561344786(0x5d103b12, float:6.495575E17)
            r2.startReplaceGroup(r6)
            java.lang.String r6 = "215@10097L267"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r6)
            if (r1 == 0) goto L222
            androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1 r6 = new androidx.compose.material3.SnackbarKt$Snackbar$actionComposable$1
            r14 = r38
            r6.<init>(r11, r14, r1)
            r1 = -1378313599(0xffffffffadd89a81, float:-2.462497E-11)
            r42 = r11
            r11 = 54
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r12, r6, r2, r11)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r17 = r1
            goto L228
        L222:
            r14 = r38
            r42 = r11
            r17 = 0
        L228:
            r2.endReplaceGroup()
            r1 = 1561358724(0x5d107184, float:6.505153E17)
            r2.startReplaceGroup(r1)
            java.lang.String r1 = "227@10548L362"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r1)
            androidx.compose.material3.SnackbarVisuals r1 = r38.getVisuals()
            boolean r1 = r1.getWithDismissAction()
            if (r1 == 0) goto L254
            androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1 r1 = new androidx.compose.material3.SnackbarKt$Snackbar$dismissActionComposable$1
            r1.<init>(r14)
            r6 = -1812633777(0xffffffff93f5674f, float:-6.1948565E-27)
            r11 = 54
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r12, r1, r2, r11)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r18 = r1
            goto L256
        L254:
            r18 = 0
        L256:
            r2.endReplaceGroup()
            r1 = 12
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r16 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r0, r1)
            androidx.compose.material3.SnackbarKt$Snackbar$3 r1 = new androidx.compose.material3.SnackbarKt$Snackbar$3
            r1.<init>(r14)
            r6 = -1266389126(0xffffffffb4846f7a, float:-2.4668026E-7)
            r11 = 54
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r12, r1, r2, r11)
            r29 = r1
            kotlin.jvm.functions.Function2 r29 = (kotlin.jvm.functions.Function2) r29
            int r1 = r3 << 3
            r6 = r1 & 7168(0x1c00, float:1.0045E-41)
            r11 = 805306368(0x30000000, float:4.656613E-10)
            r6 = r6 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r1
            r6 = r6 | r11
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r1
            r6 = r6 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r1 = r1 & r11
            r1 = r1 | r6
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r6 = r6 & r3
            r1 = r1 | r6
            r6 = 234881024(0xe000000, float:1.5777218E-30)
            r3 = r3 & r6
            r31 = r1 | r3
            r32 = 0
            r19 = r4
            r20 = r5
            r21 = r7
            r23 = r9
            r25 = r33
            r27 = r35
            r30 = r2
            m2208SnackbareQBnUkQ(r16, r17, r18, r19, r20, r21, r23, r25, r27, r29, r30, r31, r32)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2b0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2b0:
            r11 = r42
            r3 = r4
            r4 = r5
            r5 = r0
        L2b5:
            androidx.compose.runtime.ScopeUpdateScope r6 = r2.endRestartGroup()
            if (r6 == 0) goto L2dc
            androidx.compose.material3.SnackbarKt$Snackbar$4 r17 = new androidx.compose.material3.SnackbarKt$Snackbar$4
            r0 = r17
            r1 = r38
            r2 = r5
            r14 = r6
            r5 = r7
            r7 = r9
            r9 = r11
            r11 = r33
            r37 = r14
            r13 = r35
            r15 = r53
            r16 = r54
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r11, r13, r15, r16)
            r0 = r17
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r37
            r1.updateScope(r0)
        L2dc:
            return
    }

    /* renamed from: access$NewLineButtonSnackbar-kKq0p4A  reason: not valid java name */
    public static final /* synthetic */ void m2210access$NewLineButtonSnackbarkKq0p4A(kotlin.jvm.functions.Function2 r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function2 r2, androidx.compose.ui.text.TextStyle r3, long r4, long r6, androidx.compose.runtime.Composer r8, int r9) {
            m2206NewLineButtonSnackbarkKq0p4A(r0, r1, r2, r3, r4, r6, r8, r9)
            return
    }

    /* renamed from: access$OneRowSnackbar-kKq0p4A  reason: not valid java name */
    public static final /* synthetic */ void m2211access$OneRowSnackbarkKq0p4A(kotlin.jvm.functions.Function2 r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function2 r2, androidx.compose.ui.text.TextStyle r3, long r4, long r6, androidx.compose.runtime.Composer r8, int r9) {
            m2207OneRowSnackbarkKq0p4A(r0, r1, r2, r3, r4, r6, r8, r9)
            return
    }

    public static final /* synthetic */ float access$getContainerMaxWidth$p() {
            float r0 = androidx.compose.material3.SnackbarKt.ContainerMaxWidth
            return r0
    }

    public static final /* synthetic */ float access$getHeightToFirstLine$p() {
            float r0 = androidx.compose.material3.SnackbarKt.HeightToFirstLine
            return r0
    }

    public static final /* synthetic */ float access$getTextEndExtraSpacing$p() {
            float r0 = androidx.compose.material3.SnackbarKt.TextEndExtraSpacing
            return r0
    }
}
