package androidx.compose.ui.layout;
/* compiled from: Layout.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a8\u0010\u0002\u001a\u00020\u00032\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0087\b¢\u0006\u0002\u0010\f\u001a \u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0087\b¢\u0006\u0002\u0010\r\u001a>\u0010\u0002\u001a\u00020\u00032\u001c\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00070\u000f2\b\b\u0002\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0010H\u0087\b¢\u0006\u0002\u0010\u0011\u001a7\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\u0013\u001a;\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u00070\u000fH\u0001¢\u0006\u0002\u0010\u0015\u001a3\u0010\u0016\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u001a2\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a3\u0010\u001d\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0004\u0012\u00020\u00030\u0017¢\u0006\u0002\b\u0006¢\u0006\u0002\b\u001a2\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0004\b\u0016\u0010\u001c\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"LargeDimension", "", "Layout", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/UiComposable;", "modifier", "Landroidx/compose/ui/Modifier;", "measurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;II)V", "contents", "", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/MultiContentMeasurePolicy;Landroidx/compose/runtime/Composer;II)V", "MultiMeasureLayout", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/runtime/Composer;II)V", "combineAsVirtualLayouts", "(Ljava/util/List;)Lkotlin/jvm/functions/Function2;", "materializerOf", "Lkotlin/Function1;", "Landroidx/compose/runtime/SkippableUpdater;", "Landroidx/compose/ui/node/ComposeUiNode;", "Lkotlin/ExtensionFunctionType;", "modifierMaterializerOf", "(Landroidx/compose/ui/Modifier;)Lkotlin/jvm/functions/Function3;", "materializerOfWithCompositionLocalInjection", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutKt {
    public static final int LargeDimension = 32767;

    public static final void Layout(androidx.compose.ui.Modifier r3, androidx.compose.ui.layout.MeasurePolicy r4, androidx.compose.runtime.Composer r5, int r6, int r7) {
            r6 = 544976794(0x207baf9a, float:2.1318629E-19)
            java.lang.String r0 = "CC(Layout)P(1)125@4862L23,128@5013L385:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r6, r0)
            r6 = r7 & 1
            if (r6 == 0) goto L10
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
        L10:
            r6 = 0
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r5, r6)
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r5, r3)
            androidx.compose.runtime.CompositionLocalMap r7 = r5.getCurrentCompositionLocalMap()
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r0 = r0.getConstructor()
            r1 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            java.lang.String r2 = "CC(ReusableComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r2)
            androidx.compose.runtime.Applier r1 = r5.getApplier()
            boolean r1 = r1 instanceof androidx.compose.runtime.Applier
            if (r1 != 0) goto L36
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L36:
            r5.startReusableNode()
            boolean r1 = r5.getInserting()
            if (r1 == 0) goto L43
            r5.createNode(r0)
            goto L46
        L43:
            r5.useNode()
        L46:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r4, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r7, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r3, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r4 = r0.getInserting()
            if (r4 != 0) goto L7f
            java.lang.Object r4 = r0.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            if (r4 != 0) goto L8d
        L7f:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            r0.updateRememberedValue(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            r0.apply(r4, r3)
        L8d:
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            return
    }

    public static final void Layout(java.util.List<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r4, androidx.compose.ui.Modifier r5, androidx.compose.ui.layout.MultiContentMeasurePolicy r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            r0 = 1399185516(0x5365e06c, float:9.873127E11)
            java.lang.String r1 = "CC(Layout)P(!1,2)174@7002L62,171@6888L182:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            r9 = r9 & 2
            if (r9 == 0) goto L10
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
        L10:
            kotlin.jvm.functions.Function2 r4 = combineAsVirtualLayouts(r4)
            r9 = -290761165(0xffffffffeeab5633, float:-2.6513073E28)
            java.lang.String r0 = "CC(remember):Layout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r9, r0)
            r9 = r8 & 896(0x380, float:1.256E-42)
            r9 = r9 ^ 384(0x180, float:5.38E-43)
            r0 = 256(0x100, float:3.59E-43)
            r1 = 0
            if (r9 <= r0) goto L2b
            boolean r9 = r7.changed(r6)
            if (r9 != 0) goto L2f
        L2b:
            r8 = r8 & 384(0x180, float:5.38E-43)
            if (r8 != r0) goto L31
        L2f:
            r8 = 1
            goto L32
        L31:
            r8 = r1
        L32:
            java.lang.Object r9 = r7.rememberedValue()
            if (r8 != 0) goto L40
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r9 != r8) goto L47
        L40:
            androidx.compose.ui.layout.MeasurePolicy r9 = androidx.compose.ui.layout.MultiContentMeasurePolicyKt.createMeasurePolicy(r6)
            r7.updateRememberedValue(r9)
        L47:
            androidx.compose.ui.layout.MeasurePolicy r9 = (androidx.compose.ui.layout.MeasurePolicy) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r8 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r6, r8)
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r7, r1)
            androidx.compose.runtime.CompositionLocalMap r8 = r7.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r7, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r0 = r0.getConstructor()
            r2 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r3)
            androidx.compose.runtime.Applier r2 = r7.getApplier()
            boolean r2 = r2 instanceof androidx.compose.runtime.Applier
            if (r2 != 0) goto L79
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L79:
            r7.startReusableNode()
            boolean r2 = r7.getInserting()
            if (r2 == 0) goto L86
            r7.createNode(r0)
            goto L89
        L86:
            r7.useNode()
        L89:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r9, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r8, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r9 = r0.getInserting()
            if (r9 != 0) goto Lb9
            java.lang.Object r9 = r0.rememberedValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
            if (r9 != 0) goto Lc7
        Lb9:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            r0.updateRememberedValue(r9)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.apply(r6, r8)
        Lc7:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r5, r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            r4.invoke(r7, r5)
            r7.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return
    }

    public static final void Layout(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r4, androidx.compose.ui.Modifier r5, androidx.compose.ui.layout.MeasurePolicy r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            r0 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r1 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            r9 = r9 & 2
            if (r9 == 0) goto L10
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
        L10:
            r9 = 0
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r7, r9)
            androidx.compose.runtime.CompositionLocalMap r0 = r7.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r7, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r1 = r1.getConstructor()
            int r8 = r8 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r8 = r8 | 6
            r2 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r3)
            androidx.compose.runtime.Applier r2 = r7.getApplier()
            boolean r2 = r2 instanceof androidx.compose.runtime.Applier
            if (r2 != 0) goto L3c
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L3c:
            r7.startReusableNode()
            boolean r2 = r7.getInserting()
            if (r2 == 0) goto L49
            r7.createNode(r1)
            goto L4c
        L49:
            r7.useNode()
        L4c:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r6, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r0, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r0 = r1.getInserting()
            if (r0 != 0) goto L7c
            java.lang.Object r0 = r1.rememberedValue()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L8a
        L7c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r1.updateRememberedValue(r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r1.apply(r9, r6)
        L8a:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r5, r6)
            int r5 = r8 >> 6
            r5 = r5 & 14
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.invoke(r7, r5)
            r7.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return
    }

    @kotlin.Deprecated(message = "This API is unsafe for UI performance at scale - using it incorrectly will lead to exponential performance issues. This API should be avoided whenever possible.")
    public static final void MultiMeasureLayout(androidx.compose.ui.Modifier r7, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8, androidx.compose.ui.layout.MeasurePolicy r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = 1949933075(0x74399e13, float:5.8824527E31)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(MultiMeasureLayout)P(2)249@9644L23,253@9796L491:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L13
            r2 = r11 | 6
            goto L23
        L13:
            r2 = r11 & 6
            if (r2 != 0) goto L22
            boolean r2 = r10.changed(r7)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r11
            goto L23
        L22:
            r2 = r11
        L23:
            r3 = r12 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r3 = r11 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r10.changedInstance(r8)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r2 = r2 | r3
        L3a:
            r3 = r12 & 4
            if (r3 == 0) goto L41
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L51
            boolean r3 = r10.changed(r9)
            if (r3 == 0) goto L4e
            r3 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r3 = 128(0x80, float:1.8E-43)
        L50:
            r2 = r2 | r3
        L51:
            r3 = r2 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L64
            boolean r3 = r10.getSkipping()
            if (r3 != 0) goto L5e
            goto L64
        L5e:
            r10.skipToGroupEnd()
        L61:
            r2 = r7
            goto L11c
        L64:
            if (r1 == 0) goto L6a
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
        L6a:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L76
            r1 = -1
            java.lang.String r3 = "androidx.compose.ui.layout.MultiMeasureLayout (Layout.kt:248)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L76:
            r0 = 0
            int r0 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r10, r0)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r10, r7)
            androidx.compose.runtime.CompositionLocalMap r3 = r10.getCurrentCompositionLocalMap()
            androidx.compose.ui.node.LayoutNode$Companion r4 = androidx.compose.ui.node.LayoutNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor$ui_release()
            int r2 = r2 << 3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r2 = r2 | 6
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r5, r6)
            androidx.compose.runtime.Applier r5 = r10.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto La2
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        La2:
            r10.startReusableNode()
            boolean r5 = r10.getInserting()
            if (r5 == 0) goto Laf
            r10.createNode(r4)
            goto Lb2
        Laf:
            r10.useNode()
        Lb2:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r9, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r5)
            androidx.compose.ui.layout.LayoutKt$MultiMeasureLayout$1$1 r3 = androidx.compose.ui.layout.LayoutKt$MultiMeasureLayout$1$1.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.Updater.m3337initimpl(r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r1, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r4.getInserting()
            if (r3 != 0) goto Lf2
            java.lang.Object r3 = r4.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto L100
        Lf2:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r4.updateRememberedValue(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.apply(r0, r1)
        L100:
            int r0 = r2 >> 6
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r10, r0)
            r10.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L61
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L61
        L11c:
            androidx.compose.runtime.ScopeUpdateScope r7 = r10.endRestartGroup()
            if (r7 == 0) goto L131
            androidx.compose.ui.layout.LayoutKt$MultiMeasureLayout$2 r10 = new androidx.compose.ui.layout.LayoutKt$MultiMeasureLayout$2
            r1 = r10
            r3 = r8
            r4 = r9
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r7.updateScope(r10)
        L131:
            return
    }

    public static final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> combineAsVirtualLayouts(java.util.List<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r2) {
            androidx.compose.ui.layout.LayoutKt$combineAsVirtualLayouts$1 r0 = new androidx.compose.ui.layout.LayoutKt$combineAsVirtualLayouts$1
            r0.<init>(r2)
            r2 = -1953651383(0xffffffff8b8da549, float:-5.455992E-32)
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r1, r0)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            return r2
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Needed only for backwards compatibility. Do not use.")
    public static final kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> materializerOf(androidx.compose.ui.Modifier r2) {
            androidx.compose.ui.layout.LayoutKt$materializerOfWithCompositionLocalInjection$1 r0 = new androidx.compose.ui.layout.LayoutKt$materializerOfWithCompositionLocalInjection$1
            r0.<init>(r2)
            r2 = -55743822(0xfffffffffcad6ab2, float:-7.203451E36)
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r1, r0)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            return r2
    }

    public static final kotlin.jvm.functions.Function3<androidx.compose.runtime.SkippableUpdater<androidx.compose.ui.node.ComposeUiNode>, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> modifierMaterializerOf(androidx.compose.ui.Modifier r2) {
            androidx.compose.ui.layout.LayoutKt$materializerOf$1 r0 = new androidx.compose.ui.layout.LayoutKt$materializerOf$1
            r0.<init>(r2)
            r2 = -1586257396(0xffffffffa173a20c, float:-8.254607E-19)
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r1, r0)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            return r2
    }
}
