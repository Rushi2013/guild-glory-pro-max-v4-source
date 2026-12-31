package androidx.compose.material3;
/* compiled from: SegmentedButton.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aD\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a3\u0010\u0011\u001a\u00020\u00062\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\r2\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\rH\u0003¢\u0006\u0002\u0010\u0014\u001aD\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0002\b\r¢\u0006\u0002\b\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0010\u001a\u0091\u0001\u0010\u0018\u001a\u00020\u0006*\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\u0013\b\u0002\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\r2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010&\u001a\u008b\u0001\u0010\u0018\u001a\u00020\u0006*\u00020\u00162\u0006\u0010'\u001a\u00020\u001a2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\u0013\b\u0002\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\r2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00060\u0013¢\u0006\u0002\b\rH\u0007¢\u0006\u0002\u0010)\u001a\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+*\u00020-H\u0003¢\u0006\u0002\u0010.\u001a\"\u0010/\u001a\u00020\b*\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00061"}, d2 = {"CheckedZIndexFactor", "", "IconSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "MultiChoiceSegmentedButtonRow", "", "modifier", "Landroidx/compose/ui/Modifier;", "space", "content", "Lkotlin/Function1;", "Landroidx/compose/material3/MultiChoiceSegmentedButtonRowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "MultiChoiceSegmentedButtonRow-uFdPcIQ", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SegmentedButtonContent", "icon", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SingleChoiceSegmentedButtonRow", "Landroidx/compose/material3/SingleChoiceSegmentedButtonRowScope;", "SingleChoiceSegmentedButtonRow-uFdPcIQ", "SegmentedButton", "checked", "", "onCheckedChange", "shape", "Landroidx/compose/ui/graphics/Shape;", "enabled", "colors", "Landroidx/compose/material3/SegmentedButtonColors;", "border", "Landroidx/compose/foundation/BorderStroke;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "label", "(Landroidx/compose/material3/MultiChoiceSegmentedButtonRowScope;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SegmentedButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "selected", "onClick", "(Landroidx/compose/material3/SingleChoiceSegmentedButtonRowScope;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/Modifier;ZLandroidx/compose/material3/SegmentedButtonColors;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "interactionCountAsState", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/foundation/interaction/InteractionSource;", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "interactionZIndex", "interactionCount", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SegmentedButtonKt {
    private static final float CheckedZIndexFactor = 5.0f;
    private static final float IconSpacing = 0.0f;

    static {
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SegmentedButtonKt.IconSpacing = r0
            return
    }

    /* renamed from: MultiChoiceSegmentedButtonRow-uFdPcIQ  reason: not valid java name */
    public static final void m2135MultiChoiceSegmentedButtonRowuFdPcIQ(androidx.compose.ui.Modifier r8, float r9, kotlin.jvm.functions.Function3<? super androidx.compose.material3.MultiChoiceSegmentedButtonRowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            r0 = 155922315(0x94b2f8b, float:2.445759E-33)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(MultiChoiceSegmentedButtonRow)P(1,2:c#ui.unit.Dp)307@14058L411:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L13
            r2 = r12 | 6
            goto L23
        L13:
            r2 = r12 & 6
            if (r2 != 0) goto L22
            boolean r2 = r11.changed(r8)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r12
            goto L23
        L22:
            r2 = r12
        L23:
            r3 = r13 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r4 = r12 & 48
            if (r4 != 0) goto L3a
            boolean r4 = r11.changed(r9)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r2 = r2 | r4
        L3a:
            r4 = r13 & 4
            if (r4 == 0) goto L41
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r4 = r12 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L51
            boolean r4 = r11.changedInstance(r10)
            if (r4 == 0) goto L4e
            r4 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r4 = 128(0x80, float:1.8E-43)
        L50:
            r2 = r2 | r4
        L51:
            r4 = r2 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L65
            boolean r4 = r11.getSkipping()
            if (r4 != 0) goto L5e
            goto L65
        L5e:
            r11.skipToGroupEnd()
        L61:
            r2 = r8
            r3 = r9
            goto L197
        L65:
            if (r1 == 0) goto L6b
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L6b:
            if (r3 == 0) goto L73
            androidx.compose.material3.SegmentedButtonDefaults r9 = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE
            float r9 = r9.m2133getBorderWidthD9Ej5fM()
        L73:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L7f
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.MultiChoiceSegmentedButtonRow (SegmentedButton.kt:306)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L7f:
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r0 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            float r0 = r0.m3037getContainerHeightD9Ej5fM()
            r1 = 0
            r3 = 0
            r4 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m711defaultMinSizeVpY3zN4$default(r8, r3, r0, r4, r1)
            androidx.compose.foundation.layout.IntrinsicSize r1 = androidx.compose.foundation.layout.IntrinsicSize.Min
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.IntrinsicKt.width(r0, r1)
            androidx.compose.foundation.layout.Arrangement r1 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            float r3 = -r9
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r1 = r1.m561spacedBy0680j_4(r3)
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r1
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r3 = r3.getCenterVertically()
            r4 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r5 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r5)
            r4 = 48
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r1, r3, r11, r4)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            r3 = 0
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r3)
            androidx.compose.runtime.CompositionLocalMap r4 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r7)
            androidx.compose.runtime.Applier r6 = r11.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto Le1
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Le1:
            r11.startReusableNode()
            boolean r6 = r11.getInserting()
            if (r6 == 0) goto Lee
            r11.createNode(r5)
            goto Lf1
        Lee:
            r11.useNode()
        Lf1:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L121
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L12f
        L121:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r1)
        L12f:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r1)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r1 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r1 = 1297400858(0x4d54c41a, float:2.2310134E8)
            java.lang.String r3 = "C315@14382L57,316@14454L9:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r3)
            r1 = 596041317(0x2386de65, float:1.4622497E-17)
            java.lang.String r3 = "CC(remember):SegmentedButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r3)
            java.lang.Object r1 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r1 != r3) goto L168
            androidx.compose.material3.MultiChoiceSegmentedButtonScopeWrapper r1 = new androidx.compose.material3.MultiChoiceSegmentedButtonScopeWrapper
            r1.<init>(r0)
            r11.updateRememberedValue(r1)
        L168:
            androidx.compose.material3.MultiChoiceSegmentedButtonScopeWrapper r1 = (androidx.compose.material3.MultiChoiceSegmentedButtonScopeWrapper) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            int r0 = r2 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10.invoke(r1, r11, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r11.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L61
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L61
        L197:
            androidx.compose.runtime.ScopeUpdateScope r8 = r11.endRestartGroup()
            if (r8 == 0) goto L1ab
            androidx.compose.material3.SegmentedButtonKt$MultiChoiceSegmentedButtonRow$2 r9 = new androidx.compose.material3.SegmentedButtonKt$MultiChoiceSegmentedButtonRow$2
            r1 = r9
            r4 = r10
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L1ab:
            return
    }

    public static final void SegmentedButton(androidx.compose.material3.MultiChoiceSegmentedButtonRowScope r29, boolean r30, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r31, androidx.compose.ui.graphics.Shape r32, androidx.compose.ui.Modifier r33, boolean r34, androidx.compose.material3.SegmentedButtonColors r35, androidx.compose.foundation.BorderStroke r36, androidx.compose.foundation.interaction.MutableInteractionSource r37, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.Composer r40, int r41, int r42, int r43) {
            r1 = r29
            r0 = r30
            r14 = r39
            r13 = r41
            r6 = r43
            r2 = -1596038053(0xffffffffa0de645b, float:-3.7674673E-19)
            r3 = r40
            androidx.compose.runtime.Composer r5 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(SegmentedButton)P(1,8,9,7,3,2!1,5)133@6692L8,137@6905L41,144@7279L25,163@7880L51,146@7310L621:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r3)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r6
            if (r3 == 0) goto L20
            r3 = r13 | 6
            goto L30
        L20:
            r3 = r13 & 6
            if (r3 != 0) goto L2f
            boolean r3 = r5.changed(r1)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r13
            goto L30
        L2f:
            r3 = r13
        L30:
            r8 = r6 & 1
            if (r8 == 0) goto L37
            r3 = r3 | 48
            goto L47
        L37:
            r8 = r13 & 48
            if (r8 != 0) goto L47
            boolean r8 = r5.changed(r0)
            if (r8 == 0) goto L44
            r8 = 32
            goto L46
        L44:
            r8 = 16
        L46:
            r3 = r3 | r8
        L47:
            r8 = r6 & 2
            if (r8 == 0) goto L50
            r3 = r3 | 384(0x180, float:5.38E-43)
            r12 = r31
            goto L62
        L50:
            r8 = r13 & 384(0x180, float:5.38E-43)
            r12 = r31
            if (r8 != 0) goto L62
            boolean r8 = r5.changedInstance(r12)
            if (r8 == 0) goto L5f
            r8 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r8 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r8
        L62:
            r8 = r6 & 4
            if (r8 == 0) goto L6b
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r11 = r32
            goto L7d
        L6b:
            r8 = r13 & 3072(0xc00, float:4.305E-42)
            r11 = r32
            if (r8 != 0) goto L7d
            boolean r8 = r5.changed(r11)
            if (r8 == 0) goto L7a
            r8 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r8 = 1024(0x400, float:1.435E-42)
        L7c:
            r3 = r3 | r8
        L7d:
            r8 = r6 & 8
            if (r8 == 0) goto L84
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r9 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L97
            r9 = r33
            boolean r10 = r5.changed(r9)
            if (r10 == 0) goto L93
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r10 = 8192(0x2000, float:1.148E-41)
        L95:
            r3 = r3 | r10
            goto L99
        L97:
            r9 = r33
        L99:
            r10 = r6 & 16
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La1
            r3 = r3 | r15
            goto Lb4
        La1:
            r15 = r15 & r13
            if (r15 != 0) goto Lb4
            r15 = r34
            boolean r16 = r5.changed(r15)
            if (r16 == 0) goto Laf
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r3 = r3 | r16
            goto Lb6
        Lb4:
            r15 = r34
        Lb6:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r13 & r16
            if (r16 != 0) goto Ld0
            r16 = r6 & 32
            r4 = r35
            if (r16 != 0) goto Lcb
            boolean r16 = r5.changed(r4)
            if (r16 == 0) goto Lcb
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lcb:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r3 = r3 | r16
            goto Ld2
        Ld0:
            r4 = r35
        Ld2:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r13 & r16
            if (r16 != 0) goto Lec
            r16 = r6 & 64
            r2 = r36
            if (r16 != 0) goto Le7
            boolean r17 = r5.changed(r2)
            if (r17 == 0) goto Le7
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Le9
        Le7:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Le9:
            r3 = r3 | r17
            goto Lee
        Lec:
            r2 = r36
        Lee:
            r7 = r6 & 128(0x80, float:1.8E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r7 == 0) goto Lf9
            r3 = r3 | r18
            r2 = r37
            goto L10c
        Lf9:
            r18 = r13 & r18
            r2 = r37
            if (r18 != 0) goto L10c
            boolean r18 = r5.changed(r2)
            if (r18 == 0) goto L108
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10a
        L108:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10a:
            r3 = r3 | r18
        L10c:
            r2 = r6 & 256(0x100, float:3.59E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L117
            r3 = r3 | r18
            r4 = r38
            goto L12a
        L117:
            r18 = r13 & r18
            r4 = r38
            if (r18 != 0) goto L12a
            boolean r18 = r5.changedInstance(r4)
            if (r18 == 0) goto L126
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto L128
        L126:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        L128:
            r3 = r3 | r18
        L12a:
            r4 = r6 & 512(0x200, float:7.17E-43)
            if (r4 == 0) goto L131
            r4 = r42 | 6
            goto L143
        L131:
            r4 = r42 & 6
            if (r4 != 0) goto L141
            boolean r4 = r5.changedInstance(r14)
            if (r4 == 0) goto L13d
            r4 = 4
            goto L13e
        L13d:
            r4 = 2
        L13e:
            r4 = r42 | r4
            goto L143
        L141:
            r4 = r42
        L143:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r9 = r3 & r18
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r9 != r11) goto L16b
            r9 = r4 & 3
            r11 = 2
            if (r9 != r11) goto L16b
            boolean r9 = r5.getSkipping()
            if (r9 != 0) goto L159
            goto L16b
        L159:
            r5.skipToGroupEnd()
            r7 = r35
            r8 = r36
            r9 = r37
            r10 = r38
            r20 = r5
            r6 = r15
            r5 = r33
            goto L2d7
        L16b:
            r5.startDefaults()
            r9 = r13 & 1
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = -3670017(0xffffffffffc7ffff, float:NaN)
            r11 = 6
            if (r9 == 0) goto L19d
            boolean r9 = r5.getDefaultsInvalid()
            if (r9 == 0) goto L180
            goto L19d
        L180:
            r5.skipToGroupEnd()
            r2 = r6 & 32
            if (r2 == 0) goto L189
            r3 = r3 & r18
        L189:
            r2 = r6 & 64
            if (r2 == 0) goto L18f
            r3 = r3 & r17
        L18f:
            r26 = r33
            r27 = r36
            r28 = r37
            r2 = r38
            r11 = r3
            r6 = r15
            r3 = r35
            goto L1fd
        L19d:
            if (r8 == 0) goto L1a4
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            goto L1a6
        L1a4:
            r8 = r33
        L1a6:
            if (r10 == 0) goto L1a9
            r15 = 1
        L1a9:
            r9 = r6 & 32
            if (r9 == 0) goto L1b6
            androidx.compose.material3.SegmentedButtonDefaults r9 = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE
            androidx.compose.material3.SegmentedButtonColors r9 = r9.colors(r5, r11)
            r3 = r3 & r18
            goto L1b8
        L1b6:
            r9 = r35
        L1b8:
            r10 = r6 & 64
            if (r10 == 0) goto L1cf
            androidx.compose.material3.SegmentedButtonDefaults r20 = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE
            long r21 = r9.m2114borderColorWaAFU9c$material3_release(r15, r0)
            r24 = 2
            r25 = 0
            r23 = 0
            androidx.compose.foundation.BorderStroke r10 = androidx.compose.material3.SegmentedButtonDefaults.m2130borderStrokel07J4OM$default(r20, r21, r23, r24, r25)
            r3 = r3 & r17
            goto L1d1
        L1cf:
            r10 = r36
        L1d1:
            if (r7 == 0) goto L1d5
            r7 = 0
            goto L1d7
        L1d5:
            r7 = r37
        L1d7:
            if (r2 == 0) goto L1ef
            androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1 r2 = new androidx.compose.material3.SegmentedButtonKt$SegmentedButton$1
            r2.<init>(r0)
            r11 = 970447394(0x39d7da22, float:4.1170517E-4)
            r33 = r3
            r3 = 54
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r6, r2, r5, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r11 = r33
            goto L1f5
        L1ef:
            r33 = r3
            r11 = r33
            r2 = r38
        L1f5:
            r28 = r7
            r26 = r8
            r3 = r9
            r27 = r10
            r6 = r15
        L1fd:
            r5.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L20e
            java.lang.String r7 = "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:139)"
            r8 = -1596038053(0xffffffffa0de645b, float:-3.7674673E-19)
            androidx.compose.runtime.ComposerKt.traceEventStart(r8, r11, r4, r7)
        L20e:
            r4 = 1788099965(0x6a943d7d, float:8.96057E25)
            r5.startReplaceGroup(r4)
            java.lang.String r4 = "141@7068L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r4)
            if (r28 != 0) goto L23e
            r4 = 1788100616(0x6a944008, float:8.96117E25)
            java.lang.String r7 = "CC(remember):SegmentedButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r7)
            java.lang.Object r4 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r4 != r7) goto L236
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r5.updateRememberedValue(r4)
        L236:
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = (androidx.compose.foundation.interaction.MutableInteractionSource) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r16 = r4
            goto L240
        L23e:
            r16 = r28
        L240:
            r5.endReplaceGroup()
            long r7 = r3.m2115containerColorWaAFU9c$material3_release(r6, r0)
            long r9 = r3.m2116contentColorWaAFU9c$material3_release(r6, r0)
            r4 = r16
            androidx.compose.foundation.interaction.InteractionSource r4 = (androidx.compose.foundation.interaction.InteractionSource) r4
            r15 = 0
            androidx.compose.runtime.State r4 = interactionCountAsState(r4, r5, r15)
            r20 = r1
            androidx.compose.foundation.layout.RowScope r20 = (androidx.compose.foundation.layout.RowScope) r20
            r24 = 2
            r25 = 0
            r22 = 1065353216(0x3f800000, float:1.0)
            r23 = 0
            r21 = r26
            androidx.compose.ui.Modifier r15 = androidx.compose.foundation.layout.RowScope.weight$default(r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier r4 = interactionZIndex(r15, r0, r4)
            androidx.compose.material3.ButtonDefaults r15 = androidx.compose.material3.ButtonDefaults.INSTANCE
            float r15 = r15.m1497getMinWidthD9Ej5fM()
            androidx.compose.material3.ButtonDefaults r18 = androidx.compose.material3.ButtonDefaults.INSTANCE
            float r0 = r18.m1496getMinHeightD9Ej5fM()
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.m710defaultMinSizeVpY3zN4(r4, r15, r0)
            androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2 r0 = new androidx.compose.material3.SegmentedButtonKt$SegmentedButton$2
            r0.<init>(r2, r14)
            r15 = 1635710341(0x617ef585, float:2.9394778E20)
            r20 = r2
            r1 = 54
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r2, r0, r5, r1)
            r15 = r0
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            int r0 = r11 >> 3
            r0 = r0 & 126(0x7e, float:1.77E-43)
            int r1 = r11 >> 6
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            int r2 = r11 << 3
            r1 = r1 & r2
            r0 = r0 | r1
            r1 = 1879048192(0x70000000, float:1.5845633E29)
            r2 = 6
            int r2 = r11 << 6
            r1 = r1 & r2
            r17 = r0 | r1
            r18 = 48
            r19 = 384(0x180, float:5.38E-43)
            r11 = 0
            r0 = 0
            r12 = r0
            r0 = r20
            r2 = r30
            r1 = r3
            r3 = r31
            r20 = r5
            r5 = r6
            r21 = r6
            r6 = r32
            r13 = r27
            r14 = r16
            r16 = r20
            androidx.compose.material3.SurfaceKt.m2225Surfaced85dljk(r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L2cd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2cd:
            r10 = r0
            r7 = r1
            r6 = r21
            r5 = r26
            r8 = r27
            r9 = r28
        L2d7:
            androidx.compose.runtime.ScopeUpdateScope r15 = r20.endRestartGroup()
            if (r15 == 0) goto L2fb
            androidx.compose.material3.SegmentedButtonKt$SegmentedButton$3 r16 = new androidx.compose.material3.SegmentedButtonKt$SegmentedButton$3
            r0 = r16
            r1 = r29
            r2 = r30
            r3 = r31
            r4 = r32
            r11 = r39
            r12 = r41
            r13 = r42
            r14 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L2fb:
            return
    }

    public static final void SegmentedButton(androidx.compose.material3.SingleChoiceSegmentedButtonRowScope r29, boolean r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.ui.graphics.Shape r32, androidx.compose.ui.Modifier r33, boolean r34, androidx.compose.material3.SegmentedButtonColors r35, androidx.compose.foundation.BorderStroke r36, androidx.compose.foundation.interaction.MutableInteractionSource r37, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r39, androidx.compose.runtime.Composer r40, int r41, int r42, int r43) {
            r1 = r29
            r0 = r30
            r14 = r39
            r13 = r41
            r6 = r43
            r2 = -1016574361(0xffffffffc3684e67, float:-232.30626)
            r3 = r40
            androidx.compose.runtime.Composer r5 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(SegmentedButton)P(8,7,9,6,2,1!1,4)211@10255L8,215@10469L42,222@10846L25,242@11489L51,224@10877L663:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r3)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r6
            if (r3 == 0) goto L20
            r3 = r13 | 6
            goto L30
        L20:
            r3 = r13 & 6
            if (r3 != 0) goto L2f
            boolean r3 = r5.changed(r1)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r13
            goto L30
        L2f:
            r3 = r13
        L30:
            r8 = r6 & 1
            if (r8 == 0) goto L37
            r3 = r3 | 48
            goto L47
        L37:
            r8 = r13 & 48
            if (r8 != 0) goto L47
            boolean r8 = r5.changed(r0)
            if (r8 == 0) goto L44
            r8 = 32
            goto L46
        L44:
            r8 = 16
        L46:
            r3 = r3 | r8
        L47:
            r8 = r6 & 2
            if (r8 == 0) goto L50
            r3 = r3 | 384(0x180, float:5.38E-43)
            r12 = r31
            goto L62
        L50:
            r8 = r13 & 384(0x180, float:5.38E-43)
            r12 = r31
            if (r8 != 0) goto L62
            boolean r8 = r5.changedInstance(r12)
            if (r8 == 0) goto L5f
            r8 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r8 = 128(0x80, float:1.8E-43)
        L61:
            r3 = r3 | r8
        L62:
            r8 = r6 & 4
            if (r8 == 0) goto L6b
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            r11 = r32
            goto L7d
        L6b:
            r8 = r13 & 3072(0xc00, float:4.305E-42)
            r11 = r32
            if (r8 != 0) goto L7d
            boolean r8 = r5.changed(r11)
            if (r8 == 0) goto L7a
            r8 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r8 = 1024(0x400, float:1.435E-42)
        L7c:
            r3 = r3 | r8
        L7d:
            r8 = r6 & 8
            if (r8 == 0) goto L84
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r9 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L97
            r9 = r33
            boolean r10 = r5.changed(r9)
            if (r10 == 0) goto L93
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r10 = 8192(0x2000, float:1.148E-41)
        L95:
            r3 = r3 | r10
            goto L99
        L97:
            r9 = r33
        L99:
            r10 = r6 & 16
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La1
            r3 = r3 | r15
            goto Lb4
        La1:
            r15 = r15 & r13
            if (r15 != 0) goto Lb4
            r15 = r34
            boolean r16 = r5.changed(r15)
            if (r16 == 0) goto Laf
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r3 = r3 | r16
            goto Lb6
        Lb4:
            r15 = r34
        Lb6:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r13 & r16
            if (r16 != 0) goto Ld0
            r16 = r6 & 32
            r4 = r35
            if (r16 != 0) goto Lcb
            boolean r16 = r5.changed(r4)
            if (r16 == 0) goto Lcb
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcd
        Lcb:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcd:
            r3 = r3 | r16
            goto Ld2
        Ld0:
            r4 = r35
        Ld2:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r16 = r13 & r16
            if (r16 != 0) goto Lec
            r16 = r6 & 64
            r2 = r36
            if (r16 != 0) goto Le7
            boolean r17 = r5.changed(r2)
            if (r17 == 0) goto Le7
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Le9
        Le7:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Le9:
            r3 = r3 | r17
            goto Lee
        Lec:
            r2 = r36
        Lee:
            r7 = r6 & 128(0x80, float:1.8E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r7 == 0) goto Lf9
            r3 = r3 | r18
            r2 = r37
            goto L10c
        Lf9:
            r18 = r13 & r18
            r2 = r37
            if (r18 != 0) goto L10c
            boolean r18 = r5.changed(r2)
            if (r18 == 0) goto L108
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10a
        L108:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10a:
            r3 = r3 | r18
        L10c:
            r2 = r6 & 256(0x100, float:3.59E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r2 == 0) goto L117
            r3 = r3 | r18
            r4 = r38
            goto L12a
        L117:
            r18 = r13 & r18
            r4 = r38
            if (r18 != 0) goto L12a
            boolean r18 = r5.changedInstance(r4)
            if (r18 == 0) goto L126
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto L128
        L126:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        L128:
            r3 = r3 | r18
        L12a:
            r4 = r6 & 512(0x200, float:7.17E-43)
            if (r4 == 0) goto L131
            r4 = r42 | 6
            goto L143
        L131:
            r4 = r42 & 6
            if (r4 != 0) goto L141
            boolean r4 = r5.changedInstance(r14)
            if (r4 == 0) goto L13d
            r4 = 4
            goto L13e
        L13d:
            r4 = 2
        L13e:
            r4 = r42 | r4
            goto L143
        L141:
            r4 = r42
        L143:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r9 = r3 & r18
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            if (r9 != r11) goto L16b
            r9 = r4 & 3
            r11 = 2
            if (r9 != r11) goto L16b
            boolean r9 = r5.getSkipping()
            if (r9 != 0) goto L159
            goto L16b
        L159:
            r5.skipToGroupEnd()
            r7 = r35
            r8 = r36
            r9 = r37
            r10 = r38
            r20 = r5
            r6 = r15
            r5 = r33
            goto L2e1
        L16b:
            r5.startDefaults()
            r9 = r13 & 1
            r17 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = -3670017(0xffffffffffc7ffff, float:NaN)
            r11 = 6
            if (r9 == 0) goto L19d
            boolean r9 = r5.getDefaultsInvalid()
            if (r9 == 0) goto L180
            goto L19d
        L180:
            r5.skipToGroupEnd()
            r2 = r6 & 32
            if (r2 == 0) goto L189
            r3 = r3 & r18
        L189:
            r2 = r6 & 64
            if (r2 == 0) goto L18f
            r3 = r3 & r17
        L18f:
            r26 = r33
            r27 = r36
            r28 = r37
            r2 = r38
            r11 = r3
            r6 = r15
            r3 = r35
            goto L1fd
        L19d:
            if (r8 == 0) goto L1a4
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            goto L1a6
        L1a4:
            r8 = r33
        L1a6:
            if (r10 == 0) goto L1a9
            r15 = 1
        L1a9:
            r9 = r6 & 32
            if (r9 == 0) goto L1b6
            androidx.compose.material3.SegmentedButtonDefaults r9 = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE
            androidx.compose.material3.SegmentedButtonColors r9 = r9.colors(r5, r11)
            r3 = r3 & r18
            goto L1b8
        L1b6:
            r9 = r35
        L1b8:
            r10 = r6 & 64
            if (r10 == 0) goto L1cf
            androidx.compose.material3.SegmentedButtonDefaults r20 = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE
            long r21 = r9.m2114borderColorWaAFU9c$material3_release(r15, r0)
            r24 = 2
            r25 = 0
            r23 = 0
            androidx.compose.foundation.BorderStroke r10 = androidx.compose.material3.SegmentedButtonDefaults.m2130borderStrokel07J4OM$default(r20, r21, r23, r24, r25)
            r3 = r3 & r17
            goto L1d1
        L1cf:
            r10 = r36
        L1d1:
            if (r7 == 0) goto L1d5
            r7 = 0
            goto L1d7
        L1d5:
            r7 = r37
        L1d7:
            if (r2 == 0) goto L1ef
            androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4 r2 = new androidx.compose.material3.SegmentedButtonKt$SegmentedButton$4
            r2.<init>(r0)
            r11 = 54
            r33 = r3
            r3 = 1235063168(0x499d9180, float:1290800.0)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r6, r2, r5, r11)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r11 = r33
            goto L1f5
        L1ef:
            r33 = r3
            r11 = r33
            r2 = r38
        L1f5:
            r28 = r7
            r26 = r8
            r3 = r9
            r27 = r10
            r6 = r15
        L1fd:
            r5.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L20e
            java.lang.String r7 = "androidx.compose.material3.SegmentedButton (SegmentedButton.kt:217)"
            r8 = -1016574361(0xffffffffc3684e67, float:-232.30626)
            androidx.compose.runtime.ComposerKt.traceEventStart(r8, r11, r4, r7)
        L20e:
            r4 = 1788214045(0x6a95fb1d, float:9.06579E25)
            r5.startReplaceGroup(r4)
            java.lang.String r4 = "219@10633L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r4)
            if (r28 != 0) goto L23e
            r4 = 1788214696(0x6a95fda8, float:9.06639E25)
            java.lang.String r7 = "CC(remember):SegmentedButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r7)
            java.lang.Object r4 = r5.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r4 != r7) goto L236
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r5.updateRememberedValue(r4)
        L236:
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = (androidx.compose.foundation.interaction.MutableInteractionSource) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r16 = r4
            goto L240
        L23e:
            r16 = r28
        L240:
            r5.endReplaceGroup()
            long r7 = r3.m2115containerColorWaAFU9c$material3_release(r6, r0)
            long r9 = r3.m2116contentColorWaAFU9c$material3_release(r6, r0)
            r4 = r16
            androidx.compose.foundation.interaction.InteractionSource r4 = (androidx.compose.foundation.interaction.InteractionSource) r4
            r15 = 0
            androidx.compose.runtime.State r4 = interactionCountAsState(r4, r5, r15)
            r20 = r1
            androidx.compose.foundation.layout.RowScope r20 = (androidx.compose.foundation.layout.RowScope) r20
            r24 = 2
            r25 = 0
            r22 = 1065353216(0x3f800000, float:1.0)
            r23 = 0
            r21 = r26
            androidx.compose.ui.Modifier r15 = androidx.compose.foundation.layout.RowScope.weight$default(r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier r4 = interactionZIndex(r15, r0, r4)
            androidx.compose.material3.ButtonDefaults r15 = androidx.compose.material3.ButtonDefaults.INSTANCE
            float r15 = r15.m1497getMinWidthD9Ej5fM()
            androidx.compose.material3.ButtonDefaults r18 = androidx.compose.material3.ButtonDefaults.INSTANCE
            float r0 = r18.m1496getMinHeightD9Ej5fM()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m710defaultMinSizeVpY3zN4(r4, r15, r0)
            androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5 r4 = androidx.compose.material3.SegmentedButtonKt$SegmentedButton$5.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r20 = r3
            r1 = 0
            r3 = 1
            r15 = 0
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r0, r15, r4, r3, r1)
            androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6 r0 = new androidx.compose.material3.SegmentedButtonKt$SegmentedButton$6
            r0.<init>(r2, r14)
            r1 = 54
            r15 = 383378045(0x16d9e27d, float:3.5201175E-25)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r3, r0, r5, r1)
            r15 = r0
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            int r0 = r11 >> 3
            r0 = r0 & 126(0x7e, float:1.77E-43)
            int r1 = r11 >> 6
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            int r3 = r11 << 3
            r1 = r1 & r3
            r0 = r0 | r1
            r1 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = 6
            int r3 = r11 << 6
            r1 = r1 & r3
            r17 = r0 | r1
            r18 = 48
            r19 = 384(0x180, float:5.38E-43)
            r11 = 0
            r0 = 0
            r12 = r0
            r0 = r2
            r2 = r30
            r1 = r20
            r3 = r31
            r20 = r5
            r5 = r6
            r21 = r6
            r6 = r32
            r13 = r27
            r14 = r16
            r16 = r20
            androidx.compose.material3.SurfaceKt.m2224Surfaced85dljk(r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L2d7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2d7:
            r10 = r0
            r7 = r1
            r6 = r21
            r5 = r26
            r8 = r27
            r9 = r28
        L2e1:
            androidx.compose.runtime.ScopeUpdateScope r15 = r20.endRestartGroup()
            if (r15 == 0) goto L305
            androidx.compose.material3.SegmentedButtonKt$SegmentedButton$7 r16 = new androidx.compose.material3.SegmentedButtonKt$SegmentedButton$7
            r0 = r16
            r1 = r29
            r2 = r30
            r3 = r31
            r4 = r32
            r11 = r39
            r12 = r41
            r13 = r42
            r14 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L305:
            return
    }

    private static final void SegmentedButtonContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r7, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8, androidx.compose.runtime.Composer r9, int r10) {
            r0 = 1464121570(0x5744b8e2, float:2.1629834E14)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            java.lang.String r1 = "C(SegmentedButtonContent)P(1)325@14600L595:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r10 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r9.changedInstance(r7)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r10
            goto L1c
        L1b:
            r1 = r10
        L1c:
            r2 = r10 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r9.changedInstance(r8)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3e
            boolean r2 = r9.getSkipping()
            if (r2 != 0) goto L39
            goto L3e
        L39:
            r9.skipToGroupEnd()
            goto L13f
        L3e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L4a
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.SegmentedButtonContent (SegmentedButton.kt:324)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L4a:
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getCenter()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.material3.ButtonDefaults r2 = androidx.compose.material3.ButtonDefaults.INSTANCE
            androidx.compose.foundation.layout.PaddingValues r2 = r2.getTextButtonContentPadding()
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.padding(r1, r2)
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r2, r3)
            r2 = 0
            androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r0, r2)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r3, r4)
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r9, r2)
            androidx.compose.runtime.CompositionLocalMap r3 = r9.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r9, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r5, r6)
            androidx.compose.runtime.Applier r5 = r9.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L98
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L98:
            r9.startReusableNode()
            boolean r5 = r9.getInserting()
            if (r5 == 0) goto La5
            r9.createNode(r4)
            goto La8
        La5:
            r9.useNode()
        La8:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetCompositeKeyHash()
            boolean r3 = r4.getInserting()
            if (r3 != 0) goto Ld8
            java.lang.Object r3 = r4.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto Le6
        Ld8:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4.updateRememberedValue(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.apply(r2, r0)
        Le6:
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r1, r0)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 1425737070(0x54fb056e, float:8.625023E12)
            java.lang.String r1 = "C329@14804L5,330@14847L342,330@14818L371:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r0 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getLabelTextFont()
            r1 = 6
            androidx.compose.ui.text.TextStyle r0 = androidx.compose.material3.TypographyKt.getValue(r0, r9, r1)
            androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$1$1 r1 = new androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$1$1
            r1.<init>(r7, r8)
            r2 = 54
            r3 = 1420592651(0x54ac860b, float:5.927866E12)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r4, r1, r9, r2)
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
            if (r0 == 0) goto L13f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L13f:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto L14f
            androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$2 r0 = new androidx.compose.material3.SegmentedButtonKt$SegmentedButtonContent$2
            r0.<init>(r7, r8, r10)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r9.updateScope(r0)
        L14f:
            return
    }

    /* renamed from: SingleChoiceSegmentedButtonRow-uFdPcIQ  reason: not valid java name */
    public static final void m2136SingleChoiceSegmentedButtonRowuFdPcIQ(androidx.compose.ui.Modifier r8, float r9, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SingleChoiceSegmentedButtonRowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            r0 = -1520863498(0xffffffffa55976f6, float:-1.8862055E-16)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(SingleChoiceSegmentedButtonRow)P(1,2:c#ui.unit.Dp)269@12565L447:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L13
            r2 = r12 | 6
            goto L23
        L13:
            r2 = r12 & 6
            if (r2 != 0) goto L22
            boolean r2 = r11.changed(r8)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r12
            goto L23
        L22:
            r2 = r12
        L23:
            r3 = r13 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r4 = r12 & 48
            if (r4 != 0) goto L3a
            boolean r4 = r11.changed(r9)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r2 = r2 | r4
        L3a:
            r4 = r13 & 4
            if (r4 == 0) goto L41
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r4 = r12 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L51
            boolean r4 = r11.changedInstance(r10)
            if (r4 == 0) goto L4e
            r4 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r4 = 128(0x80, float:1.8E-43)
        L50:
            r2 = r2 | r4
        L51:
            r4 = r2 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L65
            boolean r4 = r11.getSkipping()
            if (r4 != 0) goto L5e
            goto L65
        L5e:
            r11.skipToGroupEnd()
        L61:
            r2 = r8
            r3 = r9
            goto L19b
        L65:
            if (r1 == 0) goto L6b
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L6b:
            if (r3 == 0) goto L73
            androidx.compose.material3.SegmentedButtonDefaults r9 = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE
            float r9 = r9.m2133getBorderWidthD9Ej5fM()
        L73:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L7f
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.SingleChoiceSegmentedButtonRow (SegmentedButton.kt:268)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L7f:
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.selection.SelectableGroupKt.selectableGroup(r8)
            androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens r1 = androidx.compose.material3.tokens.OutlinedSegmentedButtonTokens.INSTANCE
            float r1 = r1.m3037getContainerHeightD9Ej5fM()
            r3 = 0
            r4 = 0
            r5 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m711defaultMinSizeVpY3zN4$default(r0, r4, r1, r5, r3)
            androidx.compose.foundation.layout.IntrinsicSize r1 = androidx.compose.foundation.layout.IntrinsicSize.Min
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.IntrinsicKt.width(r0, r1)
            androidx.compose.foundation.layout.Arrangement r1 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            float r3 = -r9
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r1 = r1.m561spacedBy0680j_4(r3)
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r1
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r3 = r3.getCenterVertically()
            r4 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r5 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r5)
            r4 = 48
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r1, r3, r11, r4)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            r3 = 0
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r3)
            androidx.compose.runtime.CompositionLocalMap r4 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r7)
            androidx.compose.runtime.Applier r6 = r11.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto Le5
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Le5:
            r11.startReusableNode()
            boolean r6 = r11.getInserting()
            if (r6 == 0) goto Lf2
            r11.createNode(r5)
            goto Lf5
        Lf2:
            r11.useNode()
        Lf5:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L125
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L133
        L125:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r1)
        L133:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r1)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r1 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r1)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r1 = 1586778660(0x5e945224, float:5.343822E18)
            java.lang.String r3 = "C278@12924L58,279@12997L9:SegmentedButton.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r3)
            r1 = -1334286565(0xffffffffb078671b, float:-9.0368396E-10)
            java.lang.String r3 = "CC(remember):SegmentedButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r3)
            java.lang.Object r1 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r1 != r3) goto L16c
            androidx.compose.material3.SingleChoiceSegmentedButtonScopeWrapper r1 = new androidx.compose.material3.SingleChoiceSegmentedButtonScopeWrapper
            r1.<init>(r0)
            r11.updateRememberedValue(r1)
        L16c:
            androidx.compose.material3.SingleChoiceSegmentedButtonScopeWrapper r1 = (androidx.compose.material3.SingleChoiceSegmentedButtonScopeWrapper) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            int r0 = r2 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10.invoke(r1, r11, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r11.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L61
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L61
        L19b:
            androidx.compose.runtime.ScopeUpdateScope r8 = r11.endRestartGroup()
            if (r8 == 0) goto L1af
            androidx.compose.material3.SegmentedButtonKt$SingleChoiceSegmentedButtonRow$2 r9 = new androidx.compose.material3.SegmentedButtonKt$SingleChoiceSegmentedButtonRow$2
            r1 = r9
            r4 = r10
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L1af:
            return
    }

    public static final /* synthetic */ void access$SegmentedButtonContent(kotlin.jvm.functions.Function2 r0, kotlin.jvm.functions.Function2 r1, androidx.compose.runtime.Composer r2, int r3) {
            SegmentedButtonContent(r0, r1, r2, r3)
            return
    }

    public static final /* synthetic */ float access$getIconSpacing$p() {
            float r0 = androidx.compose.material3.SegmentedButtonKt.IconSpacing
            return r0
    }

    private static final androidx.compose.runtime.State<java.lang.Integer> interactionCountAsState(androidx.compose.foundation.interaction.InteractionSource r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(interactionCountAsState)397@17381L33,398@17440L499,398@17419L520:SegmentedButton.kt#uh7d8r"
            r1 = 281890131(0x10cd4d53, float:8.097738E-29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.interactionCountAsState (SegmentedButton.kt:396)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            r0 = 408875648(0x185ef280, float:2.8815259E-24)
            java.lang.String r1 = "CC(remember):SegmentedButton.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r0, r1)
            java.lang.Object r0 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r3 = 0
            if (r0 != r2) goto L30
            androidx.compose.runtime.MutableIntState r0 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r3)
            r6.updateRememberedValue(r0)
        L30:
            androidx.compose.runtime.MutableIntState r0 = (androidx.compose.runtime.MutableIntState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r2 = 408878002(0x185efbb2, float:2.8819901E-24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r2, r1)
            r1 = r7 & 14
            r2 = r1 ^ 6
            r4 = 4
            if (r2 <= r4) goto L48
            boolean r2 = r6.changed(r5)
            if (r2 != 0) goto L4c
        L48:
            r7 = r7 & 6
            if (r7 != r4) goto L4d
        L4c:
            r3 = 1
        L4d:
            java.lang.Object r7 = r6.rememberedValue()
            if (r3 != 0) goto L5b
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r7 != r2) goto L66
        L5b:
            androidx.compose.material3.SegmentedButtonKt$interactionCountAsState$1$1 r7 = new androidx.compose.material3.SegmentedButtonKt$interactionCountAsState$1$1
            r2 = 0
            r7.<init>(r5, r0, r2)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r6.updateRememberedValue(r7)
        L66:
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r5, r7, r6, r1)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L77
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L77:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            return r0
    }

    private static final androidx.compose.ui.Modifier interactionZIndex(androidx.compose.ui.Modifier r1, boolean r2, androidx.compose.runtime.State<java.lang.Integer> r3) {
            androidx.compose.material3.SegmentedButtonKt$interactionZIndex$1 r0 = new androidx.compose.material3.SegmentedButtonKt$interactionZIndex$1
            r0.<init>(r3, r2)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.layout.LayoutModifierKt.layout(r1, r0)
            return r1
    }
}
