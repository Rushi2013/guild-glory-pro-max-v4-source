package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$WelcomeScreen$1 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onDone;

    /* renamed from: $r8$lambda$8uRjzgMk76izSl14EffFtAQT_-Q  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6616$r8$lambda$8uRjzgMk76izSl14EffFtAQT_Q(kotlin.jvm.functions.Function0 r0) {
            kotlin.Unit r0 = invoke$lambda$3$lambda$2$lambda$1(r0)
            return r0
    }

    MainActivityKt$WelcomeScreen$1(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.$onDone = r1
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$3$lambda$2$lambda$1(kotlin.jvm.functions.Function0 r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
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

    public final void invoke(androidx.compose.runtime.Composer r29, int r30) {
            r28 = this;
            r15 = r29
            r0 = r30
            r1 = r0 & 3
            r2 = 2
            if (r1 != r2) goto L15
            boolean r1 = r29.getSkipping()
            if (r1 != 0) goto L10
            goto L15
        L10:
            r29.skipToGroupEnd()
            goto L311
        L15:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L24
            r1 = -1
            java.lang.String r3 = "com.nexvo.mods.WelcomeScreen.<anonymous> (MainActivity.kt:342)"
            r4 = 1274446635(0x4bf6832b, float:3.231087E7)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r0, r1, r3)
        L24:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r13 = 0
            r14 = 1
            r12 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r0, r13, r14, r12)
            r1 = 24
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r0, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r1 = r1.getCenterHorizontally()
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r3 = r3.getCenter()
            r11 = r28
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r11.$onDone
            r4 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r5 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r4, r5)
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = (androidx.compose.foundation.layout.Arrangement.Vertical) r3
            r4 = 54
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r1, r15, r4)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r4)
            r5 = 0
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r5)
            androidx.compose.runtime.CompositionLocalMap r7 = r29.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r8.getConstructor()
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r12 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r9, r12)
            androidx.compose.runtime.Applier r13 = r29.getApplier()
            boolean r13 = r13 instanceof androidx.compose.runtime.Applier
            if (r13 != 0) goto L88
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L88:
            r29.startReusableNode()
            boolean r13 = r29.getInserting()
            if (r13 == 0) goto L95
            r15.createNode(r8)
            goto L98
        L95:
            r29.useNode()
        L98:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r29)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r1, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r7, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r7 = r8.getInserting()
            if (r7 != 0) goto Lc8
            java.lang.Object r7 = r8.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r6)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r13)
            if (r7 != 0) goto Ld6
        Lc8:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r8.updateRememberedValue(r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8.apply(r6, r1)
        Ld6:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r0, r1)
            r0 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r1 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 120(0x78, float:1.68E-43)
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r0, r1)
            androidx.compose.foundation.shape.RoundedCornerShape r1 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.ClipKt.clip(r0, r1)
            float r13 = (float) r2
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r13)
            long r6 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.foundation.shape.RoundedCornerShape r2 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.graphics.Shape r2 = (androidx.compose.ui.graphics.Shape) r2
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r0, r1, r6, r2)
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r2 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r4)
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r5)
            androidx.compose.runtime.CompositionLocalMap r3 = r29.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r9, r12)
            androidx.compose.runtime.Applier r6 = r29.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L14c
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L14c:
            r29.startReusableNode()
            boolean r6 = r29.getInserting()
            if (r6 == 0) goto L159
            r15.createNode(r4)
            goto L15c
        L159:
            r29.useNode()
        L15c:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r29)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r4.getInserting()
            if (r3 != 0) goto L18c
            java.lang.Object r3 = r4.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 != 0) goto L19a
        L18c:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4.updateRememberedValue(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.apply(r2, r1)
        L19a:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            int r0 = com.nexvo.mods.R.drawable.nexvo_logo
            androidx.compose.ui.graphics.painter.Painter r0 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(r0, r15, r5)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r9 = 0
            r12 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r1, r9, r14, r12)
            r8 = 432(0x1b0, float:6.05E-43)
            r16 = 120(0x78, float:1.68E-43)
            java.lang.String r1 = "logo"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = r29
            r17 = r9
            r9 = r16
            androidx.compose.foundation.ImageKt.Image(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            r29.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 22
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r1)
            r8 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r15, r8)
            long r2 = com.nexvo.mods.MainActivityKt.getMutC()
            r25 = 14
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r25)
            r6 = 4
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r6)
            r7 = r10
            r9 = r0
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r0 = r0.getBold()
            r1 = r7
            r7 = r0
            r23 = 0
            r24 = 130898(0x1ff52, float:1.83427E-40)
            java.lang.String r0 = "WELCOME TO"
            r16 = 0
            r26 = r1
            r1 = r16
            r6 = r16
            r8 = r16
            r11 = r16
            r12 = r16
            r18 = 0
            r27 = r13
            r13 = r18
            r16 = 0
            r15 = r16
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 12782982(0xc30d86, float:1.7912773E-38)
            r21 = r29
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 4
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r1)
            r15 = r29
            r13 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r15, r13)
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r2 = r0.getBlack()
            r4 = 438(0x1b6, float:6.14E-43)
            r5 = 0
            java.lang.String r0 = "NEXVO"
            r1 = 46
            r3 = r29
            com.nexvo.mods.MainActivityKt.TextGradient(r0, r1, r2, r3, r4, r5)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r27)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r1)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r15, r13)
            long r2 = com.nexvo.mods.MainActivityKt.getAmberC()
            long r4 = androidx.compose.ui.unit.TextUnitKt.getSp(r25)
            r0 = 3
            long r9 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r7 = r0.getBold()
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6188getCentere0LSkKk()
            androidx.compose.ui.text.style.TextAlign r12 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r0)
            r24 = 130386(0x1fd52, float:1.8271E-40)
            java.lang.String r0 = "NEXVO MODS GLORY BOT"
            r1 = 0
            r6 = 0
            r8 = 0
            r11 = 0
            r16 = 0
            r13 = r16
            r16 = 0
            r15 = r16
            r17 = 0
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r0, r1, r2, r4, r6, r7, r8, r9, r11, r12, r13, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 40
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r0, r1)
            r8 = r29
            r1 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r8, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 0
            r2 = 1
            r3 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r3, r2, r1)
            r0 = -166481764(0xfffffffff613b09c, float:-7.488767E32)
            r8.startReplaceGroup(r0)
            r0 = r26
            boolean r2 = r8.changed(r0)
            java.lang.Object r3 = r29.rememberedValue()
            if (r2 != 0) goto L2de
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L2e6
        L2de:
            com.nexvo.mods.MainActivityKt$WelcomeScreen$1$$ExternalSyntheticLambda0 r3 = new com.nexvo.mods.MainActivityKt$WelcomeScreen$1$$ExternalSyntheticLambda0
            r3.<init>(r0)
            r8.updateRememberedValue(r3)
        L2e6:
            r4 = r3
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r29.endReplaceGroup()
            r6 = 54
            r7 = 12
            java.lang.String r0 = "GET STARTED"
            r2 = 0
            r3 = 0
            r5 = r29
            com.nexvo.mods.MainActivityKt.NexvoButton(r0, r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            r29.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r29)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L311
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L311:
            return
    }
}
