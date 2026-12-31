package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$TamperScreen$1 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ androidx.compose.runtime.State<java.lang.Float> $phase$delegate;

    /* renamed from: $r8$lambda$ySkmwEdCGLoHyX7Z2ixU1rG-zGg  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6614$r8$lambda$ySkmwEdCGLoHyX7Z2ixU1rGzGg(androidx.compose.runtime.State r0, androidx.compose.ui.graphics.GraphicsLayerScope r1) {
            kotlin.Unit r0 = invoke$lambda$2$lambda$1$lambda$0(r0, r1)
            return r0
    }

    MainActivityKt$TamperScreen$1(androidx.compose.runtime.State<java.lang.Float> r1) {
            r0 = this;
            r0.$phase$delegate = r1
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$2$lambda$1$lambda$0(androidx.compose.runtime.State r2, androidx.compose.ui.graphics.GraphicsLayerScope r3) {
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            float r2 = com.nexvo.mods.MainActivityKt.access$TamperScreen$lambda$103(r2)
            double r0 = (double) r2
            double r0 = java.lang.Math.sin(r0)
            float r2 = (float) r0
            r0 = 1096810496(0x41600000, float:14.0)
            float r2 = r2 * r0
            r3.setTranslationX(r2)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer r1, java.lang.Integer r2) {
            r0 = this;
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.invoke(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    public final void invoke(androidx.compose.runtime.Composer r30, int r31) {
            r29 = this;
            r7 = r30
            r0 = r31
            r1 = r0 & 3
            r4 = 2
            if (r1 != r4) goto L15
            boolean r1 = r30.getSkipping()
            if (r1 != 0) goto L10
            goto L15
        L10:
            r30.skipToGroupEnd()
            goto L1dc
        L15:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L24
            r1 = -1
            java.lang.String r2 = "com.nexvo.mods.TamperScreen.<anonymous> (MainActivity.kt:947)"
            r3 = -312878582(0xffffffffed59da0a, float:-4.213865E27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r0, r1, r2)
        L24:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 1
            r2 = 0
            r3 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r0, r3, r1, r2)
            r1 = 24
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r0, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getCenterHorizontally()
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r2 = r2.getCenter()
            r5 = r29
            androidx.compose.runtime.State<java.lang.Float> r3 = r5.$phase$delegate
            r6 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r8 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r6, r8)
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = (androidx.compose.foundation.layout.Arrangement.Vertical) r2
            r6 = 54
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r2, r1, r7, r6)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r6 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r6)
            r2 = 0
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r7, r2)
            androidx.compose.runtime.CompositionLocalMap r6 = r30.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r7, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r8.getConstructor()
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r10 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r9, r10)
            androidx.compose.runtime.Applier r9 = r30.getApplier()
            boolean r9 = r9 instanceof androidx.compose.runtime.Applier
            if (r9 != 0) goto L88
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L88:
            r30.startReusableNode()
            boolean r9 = r30.getInserting()
            if (r9 == 0) goto L95
            r7.createNode(r8)
            goto L98
        L95:
            r30.useNode()
        L98:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r30)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r1, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r6, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r6 = r8.getInserting()
            if (r6 != 0) goto Lc8
            java.lang.Object r6 = r8.rememberedValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r9)
            if (r6 != 0) goto Ld6
        Lc8:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            r8.updateRememberedValue(r6)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r8.apply(r2, r1)
        Ld6:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r0, r1)
            r0 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r1 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            long r25 = com.nexvo.mods.MainActivityKt.getRedC()
            r0 = 26
            long r27 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r21 = r0.getBlack()
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6188getCentere0LSkKk()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 2044541190(0x79dd3906, float:1.4358177E35)
            r7.startReplaceGroup(r2)
            boolean r2 = r7.changed(r3)
            java.lang.Object r6 = r30.rememberedValue()
            if (r2 != 0) goto L11d
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r6 != r2) goto L125
        L11d:
            com.nexvo.mods.MainActivityKt$TamperScreen$1$$ExternalSyntheticLambda0 r6 = new com.nexvo.mods.MainActivityKt$TamperScreen$1$$ExternalSyntheticLambda0
            r6.<init>(r3)
            r7.updateRememberedValue(r6)
        L125:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r30.endReplaceGroup()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r1, r6)
            androidx.compose.ui.text.style.TextAlign r12 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r0)
            r23 = 0
            r24 = 130512(0x1fdd0, float:1.82886E-40)
            java.lang.String r0 = "ये वेरीफाई एपी नहीं है"
            r6 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 200070(0x30d86, float:2.80358E-40)
            r2 = r25
            r25 = r4
            r4 = r27
            r7 = r21
            r21 = r30
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 14
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r1)
            r15 = 6
            r13 = r30
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r13, r15)
            long r2 = com.nexvo.mods.MainActivityKt.getMutC()
            r0 = 13
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            long r9 = androidx.compose.ui.unit.TextUnitKt.getSp(r25)
            r24 = 130930(0x1ff72, float:1.83472E-40)
            java.lang.String r0 = "THIS APK IS NOT VERIFIED"
            r1 = 0
            r7 = 0
            r12 = 0
            r16 = 0
            r13 = r16
            r16 = 0
            r15 = r16
            r17 = 0
            r22 = 12586374(0xc00d86, float:1.7637267E-38)
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 30
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r1)
            r15 = r30
            r1 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r15, r1)
            r0 = 40
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            r24 = 131062(0x1fff6, float:1.83657E-40)
            java.lang.String r0 = "⛔"
            r1 = 0
            r2 = 0
            r9 = 0
            r13 = 0
            r15 = r16
            r22 = 3078(0xc06, float:4.313E-42)
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            r30.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r30)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1dc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1dc:
            return
    }
}
