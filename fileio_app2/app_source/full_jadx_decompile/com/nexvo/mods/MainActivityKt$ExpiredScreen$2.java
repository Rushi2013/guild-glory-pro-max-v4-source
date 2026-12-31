package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$ExpiredScreen$2 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ android.content.Context $ctx;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onRecover;
    final /* synthetic */ kotlinx.coroutines.CoroutineScope $scope;

    public static /* synthetic */ kotlin.Unit $r8$lambda$9kfaAOXW5hSk8DdDPpJKSRaST_k(android.content.Context r0) {
            kotlin.Unit r0 = invoke$lambda$4$lambda$1$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$HG7IsFFHHm1Ajykye1ddrcDlhzo(kotlinx.coroutines.CoroutineScope r0, android.content.Context r1, kotlin.jvm.functions.Function0 r2) {
            kotlin.Unit r0 = invoke$lambda$4$lambda$3$lambda$2(r0, r1, r2)
            return r0
    }

    MainActivityKt$ExpiredScreen$2(android.content.Context r1, kotlinx.coroutines.CoroutineScope r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r0 = this;
            r0.$ctx = r1
            r0.$scope = r2
            r0.$onRecover = r3
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$4$lambda$1$lambda$0(android.content.Context r1) {
            com.nexvo.mods.AppState r0 = com.nexvo.mods.AppState.INSTANCE
            java.lang.String r0 = r0.getTgExpired()
            com.nexvo.mods.MainActivityKt.openUrl(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private static final kotlin.Unit invoke$lambda$4$lambda$3$lambda$2(kotlinx.coroutines.CoroutineScope r8, android.content.Context r9, kotlin.jvm.functions.Function0 r10) {
            com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1 r0 = new com.nexvo.mods.MainActivityKt$ExpiredScreen$2$1$2$1$1
            r1 = 0
            r0.<init>(r9, r10, r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r8
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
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

    public final void invoke(androidx.compose.runtime.Composer r33, int r34) {
            r32 = this;
            r0 = r32
            r14 = r33
            r1 = r34
            r2 = r1 & 3
            r15 = 2
            if (r2 != r15) goto L17
            boolean r2 = r33.getSkipping()
            if (r2 != 0) goto L12
            goto L17
        L12:
            r33.skipToGroupEnd()
            goto L2cf
        L17:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L26
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.ExpiredScreen.<anonymous> (MainActivity.kt:894)"
            r4 = 1631215176(0x613a5e48, float:2.14868E20)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L26:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r13 = 0
            r12 = 1
            r10 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r1, r13, r12, r10)
            r2 = 26
            float r11 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r11)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r1, r2)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r2 = r2.getCenterHorizontally()
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r3 = r3.getCenter()
            android.content.Context r9 = r0.$ctx
            kotlinx.coroutines.CoroutineScope r8 = r0.$scope
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r0.$onRecover
            r4 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r5 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r4, r5)
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = (androidx.compose.foundation.layout.Arrangement.Vertical) r3
            r4 = 54
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r2, r14, r4)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r4)
            r3 = 0
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r3)
            androidx.compose.runtime.CompositionLocalMap r5 = r33.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r6.getConstructor()
            r3 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r10 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r10)
            androidx.compose.runtime.Applier r3 = r33.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L8c
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L8c:
            r33.startReusableNode()
            boolean r3 = r33.getInserting()
            if (r3 == 0) goto L99
            r14.createNode(r6)
            goto L9c
        L99:
            r33.useNode()
        L9c:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r33)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r5, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r5 = r3.getInserting()
            if (r5 != 0) goto Lcc
            java.lang.Object r5 = r3.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto Lda
        Lcc:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r3.updateRememberedValue(r5)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.apply(r4, r2)
        Lda:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r1, r2)
            r1 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r2 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            r1 = 46
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            r24 = 0
            r25 = 131062(0x1fff6, float:1.83657E-40)
            java.lang.String r1 = "⛔"
            r2 = 0
            r3 = 0
            r26 = 0
            r10 = 0
            r27 = r7
            r7 = r10
            r28 = r8
            r8 = r10
            r29 = r9
            r9 = r10
            r17 = 0
            r30 = r11
            r10 = r17
            r16 = 0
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
            r23 = 3078(0xc06, float:4.313E-42)
            r22 = r33
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 10
            float r14 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r14)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r15 = 6
            r13 = r33
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r13, r15)
            long r3 = com.nexvo.mods.MainActivityKt.getRedC()
            r1 = 34
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r1.getBlack()
            r1 = 4
            long r10 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            r25 = 130898(0x1ff52, float:1.83427E-40)
            java.lang.String r1 = "EXPIRED"
            r2 = 0
            r7 = 0
            r9 = 0
            r12 = 0
            r16 = 0
            r13 = r16
            r16 = 0
            r31 = r14
            r14 = r16
            r16 = 0
            r17 = 0
            r23 = 12782982(0xc30d86, float:1.7912773E-38)
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r31)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r14 = r33
            r15 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r14, r15)
            long r3 = com.nexvo.mods.MainActivityKt.getMutC()
            r1 = 14
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6188getCentere0LSkKk()
            androidx.compose.ui.text.style.TextAlign r13 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
            r25 = 130546(0x1fdf2, float:1.82934E-40)
            java.lang.String r1 = "App expired\nUpdate available — contact on Telegram"
            r2 = 0
            r8 = 0
            r10 = 0
            r16 = 0
            r14 = r16
            r16 = 0
            r17 = 0
            r23 = 3462(0xd86, float:4.851E-42)
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r30)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r9 = r33
            r10 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r11 = 0
            r12 = 0
            r13 = 1
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r12, r13, r11)
            androidx.compose.ui.graphics.Brush$Companion r14 = androidx.compose.ui.graphics.Brush.Companion
            r8 = 2
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r8]
            long r3 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            r1[r26] = r3
            long r3 = com.nexvo.mods.MainActivityKt.getVioletC()
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            r1[r13] = r3
            java.util.List r15 = kotlin.collections.CollectionsKt.listOf(r1)
            r19 = 14
            r16 = 0
            r17 = 0
            androidx.compose.ui.graphics.Brush r4 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r14, r15, r16, r17, r18, r19, r20)
            r1 = -486684969(0xffffffffe2fdc6d7, float:-2.3406771E21)
            r9.startReplaceGroup(r1)
            r14 = r29
            boolean r1 = r9.changedInstance(r14)
            java.lang.Object r3 = r33.rememberedValue()
            if (r1 != 0) goto L20f
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L217
        L20f:
            com.nexvo.mods.MainActivityKt$ExpiredScreen$2$$ExternalSyntheticLambda0 r3 = new com.nexvo.mods.MainActivityKt$ExpiredScreen$2$$ExternalSyntheticLambda0
            r3.<init>(r14)
            r9.updateRememberedValue(r3)
        L217:
            r5 = r3
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r33.endReplaceGroup()
            r7 = 3126(0xc36, float:4.38E-42)
            r15 = 4
            java.lang.String r1 = "OPEN TELEGRAM"
            r3 = 0
            r6 = r33
            r8 = r15
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 12
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r12, r13, r11)
            androidx.compose.ui.graphics.Brush$Companion r15 = androidx.compose.ui.graphics.Brush.Companion
            r1 = 2
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r1]
            r3 = 4281549141(0xff334155, double:2.1153663415E-314)
            long r3 = androidx.compose.ui.graphics.ColorKt.Color(r3)
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            r1[r26] = r3
            r3 = 4282865001(0xff475569, double:2.116016463E-314)
            long r3 = androidx.compose.ui.graphics.ColorKt.Color(r3)
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            r1[r13] = r3
            java.util.List r16 = kotlin.collections.CollectionsKt.listOf(r1)
            r20 = 14
            r21 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            androidx.compose.ui.graphics.Brush r4 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r15, r16, r17, r18, r19, r20, r21)
            r1 = -486674834(0xffffffffe2fdee6e, float:-2.3421035E21)
            r9.startReplaceGroup(r1)
            r1 = r28
            boolean r3 = r9.changedInstance(r1)
            boolean r5 = r9.changedInstance(r14)
            r3 = r3 | r5
            r5 = r27
            boolean r6 = r9.changed(r5)
            r3 = r3 | r6
            java.lang.Object r6 = r33.rememberedValue()
            if (r3 != 0) goto L29e
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r6 != r3) goto L2a6
        L29e:
            com.nexvo.mods.MainActivityKt$ExpiredScreen$2$$ExternalSyntheticLambda1 r6 = new com.nexvo.mods.MainActivityKt$ExpiredScreen$2$$ExternalSyntheticLambda1
            r6.<init>(r1, r14, r5)
            r9.updateRememberedValue(r6)
        L2a6:
            r5 = r6
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r33.endReplaceGroup()
            r7 = 3126(0xc36, float:4.38E-42)
            r8 = 4
            java.lang.String r1 = "CHECK AGAIN"
            r3 = 0
            r6 = r33
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r33)
            r33.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r33)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L2cf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2cf:
            return
    }
}
