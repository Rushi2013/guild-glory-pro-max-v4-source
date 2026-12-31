package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$VerifyScreen$1 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ android.content.Context $ctx;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $joined$delegate;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onDone;

    public static /* synthetic */ kotlin.Unit $r8$lambda$3Kh6V8UfEJdjouD_307XrU1ayH4(android.content.Context r0, androidx.compose.runtime.MutableState r1) {
            kotlin.Unit r0 = invoke$lambda$5$lambda$2$lambda$1(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$Aq77lClL35FkwGPOUCggPfsNIaI(kotlin.jvm.functions.Function0 r0) {
            kotlin.Unit r0 = invoke$lambda$5$lambda$4$lambda$3(r0)
            return r0
    }

    MainActivityKt$VerifyScreen$1(android.content.Context r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2, androidx.compose.runtime.MutableState<java.lang.Boolean> r3) {
            r0 = this;
            r0.$ctx = r1
            r0.$onDone = r2
            r0.$joined$delegate = r3
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$5$lambda$2$lambda$1(android.content.Context r1, androidx.compose.runtime.MutableState r2) {
            r0 = 1
            com.nexvo.mods.MainActivityKt.access$VerifyScreen$lambda$24(r2, r0)
            com.nexvo.mods.AppState r2 = com.nexvo.mods.AppState.INSTANCE
            java.lang.String r2 = r2.getTgVerify()
            com.nexvo.mods.MainActivityKt.openUrl(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private static final kotlin.Unit invoke$lambda$5$lambda$4$lambda$3(kotlin.jvm.functions.Function0 r0) {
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

    public final void invoke(androidx.compose.runtime.Composer r31, int r32) {
            r30 = this;
            r0 = r30
            r14 = r31
            r1 = r32
            r2 = r1 & 3
            r15 = 2
            if (r2 != r15) goto L17
            boolean r2 = r31.getSkipping()
            if (r2 != 0) goto L12
            goto L17
        L12:
            r31.skipToGroupEnd()
            goto L37b
        L17:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L26
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.VerifyScreen.<anonymous> (MainActivity.kt:300)"
            r4 = 1158445618(0x450c7a32, float:2247.6372)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L26:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r13 = 0
            r12 = 1
            r11 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r1, r13, r12, r11)
            r2 = 24
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r1, r2)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r2 = r2.getCenterHorizontally()
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r3 = r3.getCenter()
            android.content.Context r10 = r0.$ctx
            kotlin.jvm.functions.Function0<kotlin.Unit> r9 = r0.$onDone
            androidx.compose.runtime.MutableState<java.lang.Boolean> r8 = r0.$joined$delegate
            r4 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r5 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r4, r5)
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = (androidx.compose.foundation.layout.Arrangement.Vertical) r3
            r4 = 54
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r2, r14, r4)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r4)
            r7 = 0
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r7)
            androidx.compose.runtime.CompositionLocalMap r6 = r31.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r16.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r12, r13)
            androidx.compose.runtime.Applier r12 = r31.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L8c
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L8c:
            r31.startReusableNode()
            boolean r12 = r31.getInserting()
            if (r12 == 0) goto L99
            r14.createNode(r11)
            goto L9c
        L99:
            r31.useNode()
        L9c:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r31)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r2, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r6, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r6 = r11.getInserting()
            if (r6 != 0) goto Lcc
            java.lang.Object r6 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r5)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r12)
            if (r6 != 0) goto Lda
        Lcc:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            r11.updateRememberedValue(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r11.apply(r5, r2)
        Lda:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r1, r2)
            r1 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r2 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 96
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r1, r2)
            androidx.compose.foundation.shape.RoundedCornerShape r2 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.graphics.Shape r2 = (androidx.compose.ui.graphics.Shape) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.ClipKt.clip(r1, r2)
            float r2 = (float) r15
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            long r5 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.foundation.shape.RoundedCornerShape r11 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.graphics.Shape r11 = (androidx.compose.ui.graphics.Shape) r11
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r1, r2, r5, r11)
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r5 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r5)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r2, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r4)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r7)
            androidx.compose.runtime.CompositionLocalMap r4 = r31.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r13)
            androidx.compose.runtime.Applier r6 = r31.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L153
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L153:
            r31.startReusableNode()
            boolean r6 = r31.getInserting()
            if (r6 == 0) goto L160
            r14.createNode(r5)
            goto L163
        L160:
            r31.useNode()
        L163:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r31)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L193
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L1a1
        L193:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L1a1:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r2)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            int r1 = com.nexvo.mods.R.drawable.nexvo_logo
            androidx.compose.ui.graphics.painter.Painter r1 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(r1, r14, r7)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r11 = 0
            r12 = 1
            r13 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r2, r13, r12, r11)
            r16 = 432(0x1b0, float:6.05E-43)
            r17 = 120(0x78, float:1.68E-43)
            java.lang.String r2 = "logo"
            r4 = 0
            r5 = 0
            r6 = 0
            r18 = 0
            r26 = r7
            r7 = r18
            r27 = r8
            r8 = r31
            r28 = r9
            r9 = r16
            r29 = r10
            r10 = r17
            androidx.compose.foundation.ImageKt.Image(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            r31.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 18
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r9 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r14, r9)
            long r3 = com.nexvo.mods.MainActivityKt.getTxtC()
            r1 = 28
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r1.getBlack()
            r1 = 3
            long r1 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            r7 = r11
            r10 = r1
            r24 = 0
            r25 = 130898(0x1ff52, float:1.83427E-40)
            java.lang.String r1 = "VERIFY"
            r2 = 0
            r16 = 0
            r7 = r16
            r9 = r16
            r12 = r16
            r13 = r16
            r16 = 0
            r14 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 12782982(0xc30d86, float:1.7912773E-38)
            r22 = r31
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 8
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r14 = r31
            r15 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r14, r15)
            long r3 = com.nexvo.mods.MainActivityKt.getMutC()
            r12 = 14
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r12)
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6188getCentere0LSkKk()
            androidx.compose.ui.text.style.TextAlign r13 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
            r25 = 130546(0x1fdf2, float:1.82934E-40)
            java.lang.String r1 = "पहले Telegram चैनल join करो,\nफिर VERIFY दबाओ"
            r2 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r16 = 0
            r12 = r16
            r16 = 0
            r14 = r16
            r16 = 0
            r17 = 0
            r23 = 3462(0xd86, float:4.851E-42)
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 26
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r9 = r31
            r10 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r11 = 0
            r12 = 0
            r13 = 1
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r12, r13, r11)
            r1 = -1368785060(0xffffffffae69ff5c, float:-5.320487E-11)
            r9.startReplaceGroup(r1)
            r1 = r29
            boolean r3 = r9.changedInstance(r1)
            java.lang.Object r4 = r31.rememberedValue()
            if (r3 != 0) goto L2cb
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L2c8
            goto L2cb
        L2c8:
            r14 = r27
            goto L2d5
        L2cb:
            com.nexvo.mods.MainActivityKt$VerifyScreen$1$$ExternalSyntheticLambda0 r4 = new com.nexvo.mods.MainActivityKt$VerifyScreen$1$$ExternalSyntheticLambda0
            r14 = r27
            r4.<init>(r1, r14)
            r9.updateRememberedValue(r4)
        L2d5:
            r5 = r4
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r31.endReplaceGroup()
            r7 = 54
            r8 = 12
            java.lang.String r1 = "① JOIN TELEGRAM"
            r3 = 0
            r4 = 0
            r6 = r31
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 14
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r12, r13, r11)
            boolean r3 = com.nexvo.mods.MainActivityKt.access$VerifyScreen$lambda$23(r14)
            androidx.compose.ui.graphics.Brush$Companion r14 = androidx.compose.ui.graphics.Brush.Companion
            r1 = 2
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r1]
            long r4 = com.nexvo.mods.MainActivityKt.getGreenC()
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            r1[r26] = r4
            long r4 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            r1[r13] = r4
            java.util.List r15 = kotlin.collections.CollectionsKt.listOf(r1)
            r19 = 14
            r20 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            androidx.compose.ui.graphics.Brush r4 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r14, r15, r16, r17, r18, r19, r20)
            r1 = -1368773433(0xffffffffae6a2cc7, float:-5.324521E-11)
            r9.startReplaceGroup(r1)
            r1 = r28
            boolean r5 = r9.changed(r1)
            java.lang.Object r6 = r31.rememberedValue()
            if (r5 != 0) goto L34b
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L353
        L34b:
            com.nexvo.mods.MainActivityKt$VerifyScreen$1$$ExternalSyntheticLambda1 r6 = new com.nexvo.mods.MainActivityKt$VerifyScreen$1$$ExternalSyntheticLambda1
            r6.<init>(r1)
            r9.updateRememberedValue(r6)
        L353:
            r5 = r6
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r31.endReplaceGroup()
            r7 = 3126(0xc36, float:4.38E-42)
            r8 = 0
            java.lang.String r1 = "② VERIFY"
            r6 = r31
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            r31.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r31)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L37b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L37b:
            return
    }
}
