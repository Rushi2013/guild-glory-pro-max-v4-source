package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$DashboardScreen$3$1$3 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ android.content.SharedPreferences $prefs;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $region$delegate;

    /* renamed from: $r8$lambda$dKUzGdWZOvn8PIh8l-Vu00o5ipQ  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6610$r8$lambda$dKUzGdWZOvn8PIh8lVu00o5ipQ(java.lang.String r0, android.content.SharedPreferences r1, androidx.compose.runtime.MutableState r2) {
            kotlin.Unit r0 = invoke$lambda$3$lambda$1$lambda$0(r0, r1, r2)
            return r0
    }

    MainActivityKt$DashboardScreen$3$1$3(android.content.SharedPreferences r1, androidx.compose.runtime.MutableState<java.lang.String> r2) {
            r0 = this;
            r0.$prefs = r1
            r0.$region$delegate = r2
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$3$lambda$1$lambda$0(java.lang.String r0, android.content.SharedPreferences r1, androidx.compose.runtime.MutableState r2) {
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$51(r2, r0)
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r2 = "region"
            android.content.SharedPreferences$Editor r0 = r1.putString(r2, r0)
            r0.apply()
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
            goto L34d
        L17:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L26
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.DashboardScreen.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:605)"
            r4 = 1027778281(0x3d42a6e9, float:0.04752246)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L26:
            long r3 = com.nexvo.mods.MainActivityKt.getMutC()
            r1 = 11
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r1.getBold()
            r1 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            long r10 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            r24 = 0
            r25 = 130898(0x1ff52, float:1.83427E-40)
            java.lang.String r1 = "SERVER REGION"
            r2 = 0
            r7 = 0
            r9 = 0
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
            r23 = 12782982(0xc30d86, float:1.7912773E-38)
            r22 = r38
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 8
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r2 = 6
            r3 = r38
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r3, r2)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r4 = r1
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r1 = 0
            r14 = 1
            androidx.compose.foundation.ScrollState r5 = androidx.compose.foundation.ScrollKt.rememberScrollState(r1, r3, r1, r14)
            r9 = 14
            r10 = 0
            r6 = 0
            r8 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.ScrollKt.horizontalScroll$default(r4, r5, r6, r7, r8, r9, r10)
            android.content.SharedPreferences r4 = r0.$prefs
            androidx.compose.runtime.MutableState<java.lang.String> r15 = r0.$region$delegate
            r5 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r6 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r5, r6)
            androidx.compose.foundation.layout.Arrangement r5 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r5 = r5.getStart()
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r6 = r6.getTop()
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r5, r6, r3, r1)
            r13 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r12 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r13, r12)
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r1)
            androidx.compose.runtime.CompositionLocalMap r7 = r38.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r8.getConstructor()
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r11 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r10, r11)
            androidx.compose.runtime.Applier r9 = r38.getApplier()
            boolean r9 = r9 instanceof androidx.compose.runtime.Applier
            if (r9 != 0) goto Ld4
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Ld4:
            r38.startReusableNode()
            boolean r9 = r38.getInserting()
            if (r9 == 0) goto Le1
            r3.createNode(r8)
            goto Le4
        Le1:
            r38.useNode()
        Le4:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r38)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r5, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r7, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r7 = r8.getInserting()
            if (r7 != 0) goto L114
            java.lang.Object r7 = r8.rememberedValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r9)
            if (r7 != 0) goto L122
        L114:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r8.updateRememberedValue(r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8.apply(r6, r5)
        L122:
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r2, r5)
            r2 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            java.lang.String r5 = "C101@5126L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r5)
            androidx.compose.foundation.layout.RowScopeInstance r2 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r2 = (androidx.compose.foundation.layout.RowScope) r2
            r2 = -1931640592(0xffffffff8cdd80f0, float:-3.4128043E-31)
            r3.startReplaceGroup(r2)
            java.util.List r2 = com.nexvo.mods.MainActivityKt.access$getREGIONS$p()
            java.util.Iterator r26 = r2.iterator()
        L145:
            boolean r2 = r26.hasNext()
            if (r2 == 0) goto L332
            java.lang.Object r2 = r26.next()
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9
            java.lang.String r2 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$50(r15)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            r16 = r5
            androidx.compose.ui.Modifier r16 = (androidx.compose.ui.Modifier) r16
            r5 = 7
            float r5 = (float) r5
            float r19 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            r21 = 11
            r22 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r16, r17, r18, r19, r20, r21, r22)
            r7 = 10
            float r7 = (float) r7
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            androidx.compose.foundation.shape.RoundedCornerShape r8 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r8)
            androidx.compose.ui.graphics.Shape r8 = (androidx.compose.ui.graphics.Shape) r8
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.draw.ClipKt.clip(r6, r8)
            if (r2 == 0) goto L19d
            long r17 = com.nexvo.mods.MainActivityKt.getCyanC()
            r23 = 14
            r24 = 0
            r19 = 1043878380(0x3e3851ec, float:0.18)
            r20 = 0
            r21 = 0
            r22 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r17, r19, r20, r21, r22, r23, r24)
            goto L1a6
        L19d:
            r17 = 4278718496(0xff081020, double:2.113967817E-314)
            long r17 = androidx.compose.ui.graphics.ColorKt.Color(r17)
        L1a6:
            r20 = 2
            r21 = 0
            r19 = 0
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r16, r17, r19, r20, r21)
            float r8 = (float) r14
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            if (r2 == 0) goto L1bc
            long r16 = com.nexvo.mods.MainActivityKt.getCyanC()
            goto L1c0
        L1bc:
            long r16 = com.nexvo.mods.MainActivityKt.getLineC()
        L1c0:
            r18 = r11
            r10 = r16
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            androidx.compose.foundation.shape.RoundedCornerShape r7 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r7)
            androidx.compose.ui.graphics.Shape r7 = (androidx.compose.ui.graphics.Shape) r7
            androidx.compose.ui.Modifier r19 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r6, r8, r10, r7)
            r6 = -1931625118(0xffffffff8cddbd62, float:-3.4164422E-31)
            r3.startReplaceGroup(r6)
            boolean r6 = r3.changed(r9)
            boolean r7 = r3.changedInstance(r4)
            r6 = r6 | r7
            java.lang.Object r7 = r38.rememberedValue()
            if (r6 != 0) goto L1ef
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L1f7
        L1ef:
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$3$$ExternalSyntheticLambda0 r7 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$3$$ExternalSyntheticLambda0
            r7.<init>(r9, r4, r15)
            r3.updateRememberedValue(r7)
        L1f7:
            r23 = r7
            kotlin.jvm.functions.Function0 r23 = (kotlin.jvm.functions.Function0) r23
            r38.endReplaceGroup()
            r24 = 7
            r25 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            androidx.compose.ui.Modifier r6 = androidx.compose.foundation.ClickableKt.m269clickableXHw0xAI$default(r19, r20, r21, r22, r23, r24, r25)
            r7 = 12
            float r7 = (float) r7
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.PaddingKt.m682paddingVpY3zN4(r6, r7, r5)
            r6 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r7 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r6, r7)
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r6 = r6.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r6 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r6, r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r13, r12)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r1)
            androidx.compose.runtime.CompositionLocalMap r8 = r38.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r10 = r10.getConstructor()
            r11 = r18
            r1 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r11)
            androidx.compose.runtime.Applier r1 = r38.getApplier()
            boolean r1 = r1 instanceof androidx.compose.runtime.Applier
            if (r1 != 0) goto L255
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L255:
            r38.startReusableNode()
            boolean r1 = r38.getInserting()
            if (r1 == 0) goto L262
            r3.createNode(r10)
            goto L265
        L262:
            r38.useNode()
        L265:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r38)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r6, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r8, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r8 = r1.getInserting()
            if (r8 != 0) goto L295
            java.lang.Object r8 = r1.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 != 0) goto L2a3
        L295:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r1.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r1.apply(r7, r6)
        L2a3:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r5, r6)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r5 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r5)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            if (r2 == 0) goto L2bf
            long r1 = com.nexvo.mods.MainActivityKt.getCyanC()
            goto L2c3
        L2bf:
            long r1 = com.nexvo.mods.MainActivityKt.getMutC()
        L2c3:
            r27 = r1
            r1 = 4623226492472524800(0x4029000000000000, double:12.5)
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r1.getBold()
            r24 = 0
            r25 = 131026(0x1ffd2, float:1.83607E-40)
            r2 = 0
            r7 = 0
            r1 = 0
            r22 = r9
            r9 = r1
            r17 = 0
            r29 = r11
            r30 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r10 = r17
            r31 = r12
            r12 = r1
            r32 = r13
            r13 = r1
            r16 = 0
            r34 = r14
            r33 = r15
            r14 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 199680(0x30c00, float:2.79811E-40)
            r35 = 0
            r1 = r22
            r36 = r4
            r3 = r27
            r22 = r38
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            r38.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            r3 = r38
            r11 = r29
            r10 = r30
            r12 = r31
            r13 = r32
            r15 = r33
            r14 = r34
            r1 = r35
            r4 = r36
            goto L145
        L332:
            r38.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            r38.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L34d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L34d:
            return
    }
}
