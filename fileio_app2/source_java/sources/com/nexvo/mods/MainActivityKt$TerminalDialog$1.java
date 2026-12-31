package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$TerminalDialog$1 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ java.util.List<java.lang.String> $logs;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onClear;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onClose;

    /* renamed from: $r8$lambda$dOELBXe5anm_-Q8sPPW6Lnjfr3k  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6615$r8$lambda$dOELBXe5anm_Q8sPPW6Lnjfr3k(kotlin.jvm.functions.Function0 r0) {
            kotlin.Unit r0 = invoke$lambda$6$lambda$4$lambda$3$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$w6BPVdk68LQgUzqvAZPNt3ugXKY(kotlin.jvm.functions.Function0 r0) {
            kotlin.Unit r0 = invoke$lambda$6$lambda$4$lambda$1$lambda$0(r0)
            return r0
    }

    MainActivityKt$TerminalDialog$1(kotlin.jvm.functions.Function0<kotlin.Unit> r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2, java.util.List<java.lang.String> r3) {
            r0 = this;
            r0.$onClear = r1
            r0.$onClose = r2
            r0.$logs = r3
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$6$lambda$4$lambda$1$lambda$0(kotlin.jvm.functions.Function0 r0) {
            r0.invoke()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    private static final kotlin.Unit invoke$lambda$6$lambda$4$lambda$3$lambda$2(kotlin.jvm.functions.Function0 r0) {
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

    public final void invoke(androidx.compose.runtime.Composer r38, int r39) {
            r37 = this;
            r0 = r37
            r14 = r38
            r1 = r39
            r2 = r1 & 3
            r3 = 2
            if (r2 != r3) goto L17
            boolean r2 = r38.getSkipping()
            if (r2 != 0) goto L12
            goto L17
        L12:
            r38.skipToGroupEnd()
            goto L4b5
        L17:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L26
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.TerminalDialog.<anonymous> (MainActivity.kt:845)"
            r4 = 1221870645(0x48d44435, float:434721.66)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L26:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r15 = 0
            r13 = 1
            r12 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r1, r15, r13, r12)
            r3 = 4278322700(0xff02060c, double:2.113772268E-314)
            long r3 = androidx.compose.ui.graphics.ColorKt.Color(r3)
            r6 = 2
            r7 = 0
            r5 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r2, r3, r5, r6, r7)
            r2 = 14
            float r10 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r1, r2)
            kotlin.jvm.functions.Function0<kotlin.Unit> r11 = r0.$onClear
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r0.$onClose
            java.util.List<java.lang.String> r2 = r0.$logs
            r9 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r8 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r9, r8)
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = r3.getTop()
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r4 = r4.getStart()
            r5 = 0
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r4, r14, r5)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r4)
            int r16 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r5)
            androidx.compose.runtime.CompositionLocalMap r9 = r38.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r17 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r17.getConstructor()
            r15 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r15, r13)
            androidx.compose.runtime.Applier r15 = r38.getApplier()
            boolean r15 = r15 instanceof androidx.compose.runtime.Applier
            if (r15 != 0) goto L98
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L98:
            r38.startReusableNode()
            boolean r15 = r38.getInserting()
            if (r15 == 0) goto La5
            r14.createNode(r12)
            goto La8
        La5:
            r38.useNode()
        La8:
            androidx.compose.runtime.Composer r12 = androidx.compose.runtime.Updater.m3333constructorimpl(r38)
            androidx.compose.ui.node.ComposeUiNode$Companion r15 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r15 = r15.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r3, r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r9, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r9 = r12.getInserting()
            if (r9 != 0) goto Ld8
            java.lang.Object r9 = r12.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r16)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r15)
            if (r9 != 0) goto Le6
        Ld8:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r16)
            r12.updateRememberedValue(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r16)
            r12.apply(r9, r3)
        Le6:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r12, r1, r3)
            r15 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r12 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r15, r12)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            r3 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r9 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r9)
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            androidx.compose.foundation.layout.Arrangement r9 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r9 = r9.getStart()
            r15 = 48
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r9, r1, r14, r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r4)
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r5)
            androidx.compose.runtime.CompositionLocalMap r15 = r38.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r21 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r21.getConstructor()
            r21 = r12
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r12, r13)
            androidx.compose.runtime.Applier r6 = r38.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L141
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L141:
            r38.startReusableNode()
            boolean r6 = r38.getInserting()
            if (r6 == 0) goto L14e
            r14.createNode(r5)
            goto L151
        L14e:
            r38.useNode()
        L151:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r38)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r15, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r6 = r5.getInserting()
            if (r6 != 0) goto L181
            java.lang.Object r6 = r5.rememberedValue()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r9)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r15)
            if (r6 != 0) goto L18f
        L181:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            r5.updateRememberedValue(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            r5.apply(r6, r1)
        L18f:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r1)
            r1 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            java.lang.String r3 = "C101@5126L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r3)
            androidx.compose.foundation.layout.RowScopeInstance r1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r26 = r1
            androidx.compose.foundation.layout.RowScope r26 = (androidx.compose.foundation.layout.RowScope) r26
            long r5 = com.nexvo.mods.MainActivityKt.getGreenC()
            r15 = r4
            r3 = r5
            androidx.compose.ui.text.font.FontFamily$Companion r1 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r1 = r1.getMonospace()
            r5 = 13
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r5)
            r9 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.ui.text.font.FontWeight$Companion r20 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r20 = r20.getBold()
            r29 = r8
            r8 = r20
            androidx.compose.ui.text.font.FontFamily r1 = (androidx.compose.ui.text.font.FontFamily) r1
            r9 = r1
            r24 = 0
            r25 = 130962(0x1ff92, float:1.83517E-40)
            java.lang.String r1 = "nexvo@mods:~#"
            r20 = 0
            r30 = r2
            r2 = r20
            r31 = r7
            r7 = r20
            r22 = 0
            r32 = r10
            r33 = r11
            r10 = r22
            r18 = r12
            r34 = r21
            r12 = r20
            r35 = r13
            r13 = r20
            r19 = 0
            r36 = r15
            r14 = r19
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 200070(0x30d86, float:2.80358E-40)
            r22 = r38
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r24 = r1
            androidx.compose.ui.Modifier r24 = (androidx.compose.ui.Modifier) r24
            r27 = 2
            r28 = 0
            r25 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            r23 = r26
            r26 = r1
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.RowScope.weight$default(r23, r24, r25, r26, r27, r28)
            r8 = r38
            r5 = 0
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r8, r5)
            long r3 = com.nexvo.mods.MainActivityKt.getAmberC()
            r26 = 12
            long r27 = androidx.compose.ui.unit.TextUnitKt.getSp(r26)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r22 = r1.getBold()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r9 = r1
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            r1 = 1531581610(0x5b4a14aa, float:5.6880666E16)
            r8.startReplaceGroup(r1)
            r1 = r33
            boolean r2 = r8.changed(r1)
            java.lang.Object r6 = r38.rememberedValue()
            if (r2 != 0) goto L24f
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r6 != r2) goto L257
        L24f:
            com.nexvo.mods.MainActivityKt$TerminalDialog$1$$ExternalSyntheticLambda0 r6 = new com.nexvo.mods.MainActivityKt$TerminalDialog$1$$ExternalSyntheticLambda0
            r6.<init>(r1)
            r8.updateRememberedValue(r6)
        L257:
            r13 = r6
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r38.endReplaceGroup()
            r14 = 7
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ClickableKt.m269clickableXHw0xAI$default(r9, r10, r11, r12, r13, r14, r15)
            r24 = 0
            r25 = 131024(0x1ffd0, float:1.83604E-40)
            java.lang.String r1 = "CLEAR"
            r7 = 0
            r9 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 200070(0x30d86, float:2.80358E-40)
            r5 = r27
            r8 = r22
            r22 = r38
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r32)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r1, r2)
            r8 = 6
            r5 = r38
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r5, r8)
            long r3 = com.nexvo.mods.MainActivityKt.getCyanC()
            long r27 = androidx.compose.ui.unit.TextUnitKt.getSp(r26)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r22 = r1.getBold()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r9 = r1
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            r1 = 1531588138(0x5b4a2e2a, float:5.6908703E16)
            r5.startReplaceGroup(r1)
            r1 = r31
            boolean r2 = r5.changed(r1)
            java.lang.Object r6 = r38.rememberedValue()
            if (r2 != 0) goto L2cb
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r6 != r2) goto L2d3
        L2cb:
            com.nexvo.mods.MainActivityKt$TerminalDialog$1$$ExternalSyntheticLambda1 r6 = new com.nexvo.mods.MainActivityKt$TerminalDialog$1$$ExternalSyntheticLambda1
            r6.<init>(r1)
            r5.updateRememberedValue(r6)
        L2d3:
            r13 = r6
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r38.endReplaceGroup()
            r14 = 7
            r15 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ClickableKt.m269clickableXHw0xAI$default(r9, r10, r11, r12, r13, r14, r15)
            r24 = 0
            r25 = 131024(0x1ffd0, float:1.83604E-40)
            java.lang.String r1 = "CLOSE"
            r7 = 0
            r9 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 200070(0x30d86, float:2.80358E-40)
            r5 = r27
            r8 = r22
            r22 = r38
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            r38.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 8
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r14 = r38
            r2 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r14, r2)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 0
            r3 = 0
            r4 = 1
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r1, r3, r4, r2)
            r1 = 0
            androidx.compose.foundation.ScrollState r6 = androidx.compose.foundation.ScrollKt.rememberScrollState(r1, r14, r1, r4)
            r10 = 14
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ScrollKt.verticalScroll$default(r5, r6, r7, r8, r9, r10, r11)
            r3 = r29
            r4 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r4, r3)
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = r3.getTop()
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r4 = r4.getStart()
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r4, r14, r1)
            r4 = r36
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r5, r4)
            int r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r1)
            androidx.compose.runtime.CompositionLocalMap r4 = r38.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = r35
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r6)
            androidx.compose.runtime.Applier r6 = r38.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L38b
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L38b:
            r38.startReusableNode()
            boolean r6 = r38.getInserting()
            if (r6 == 0) goto L398
            r14.createNode(r5)
            goto L39b
        L398:
            r38.useNode()
        L39b:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r38)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L3cb
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r1)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L3d9
        L3cb:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r5.updateRememberedValue(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.apply(r1, r3)
        L3d9:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r1)
            r1 = r34
            r2 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r1)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            boolean r1 = r30.isEmpty()
            if (r1 == 0) goto L438
            r1 = 234866839(0xdffc897, float:1.5763879E-30)
            r14.startReplaceGroup(r1)
            r1 = 4283329162(0xff4e6a8a, double:2.116245789E-314)
            long r3 = androidx.compose.ui.graphics.ColorKt.Color(r1)
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r26)
            androidx.compose.ui.text.font.FontFamily$Companion r1 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r1 = r1.getMonospace()
            r9 = r1
            androidx.compose.ui.text.font.FontFamily r9 = (androidx.compose.ui.text.font.FontFamily) r9
            r24 = 0
            r25 = 130994(0x1ffb2, float:1.83562E-40)
            java.lang.String r1 = "no output yet…"
            r2 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r14 = r15
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 3462(0xd86, float:4.851E-42)
            r22 = r38
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r38.endReplaceGroup()
            goto L48e
        L438:
            r1 = 235015174(0xe020c06, float:1.6029526E-30)
            r14 = r38
            r14.startReplaceGroup(r1)
            java.util.Iterator r27 = r30.iterator()
        L444:
            boolean r1 = r27.hasNext()
            if (r1 == 0) goto L48b
            java.lang.Object r1 = r27.next()
            java.lang.String r1 = (java.lang.String) r1
            r2 = 4288409768(0xff9bf0a8, double:2.1187559417E-314)
            long r3 = androidx.compose.ui.graphics.ColorKt.Color(r2)
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r26)
            androidx.compose.ui.text.font.FontFamily$Companion r2 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.GenericFontFamily r2 = r2.getMonospace()
            r9 = r2
            androidx.compose.ui.text.font.FontFamily r9 = (androidx.compose.ui.text.font.FontFamily) r9
            r24 = 0
            r25 = 130994(0x1ffb2, float:1.83562E-40)
            r2 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r14 = r15
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 3456(0xd80, float:4.843E-42)
            r22 = r38
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r14 = r38
            goto L444
        L48b:
            r38.endReplaceGroup()
        L48e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            r38.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            r38.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L4b5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4b5:
            return
    }
}
