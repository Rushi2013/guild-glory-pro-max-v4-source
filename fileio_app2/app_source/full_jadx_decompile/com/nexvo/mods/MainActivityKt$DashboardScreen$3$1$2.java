package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$DashboardScreen$3$1$2 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $guildId$delegate;
    final /* synthetic */ android.content.SharedPreferences $prefs;

    public static /* synthetic */ kotlin.Unit $r8$lambda$yDDdKN1IFJ96jc7i_h4B3mlnR8g(android.content.SharedPreferences r0, androidx.compose.runtime.MutableState r1, java.lang.String r2) {
            kotlin.Unit r0 = invoke$lambda$3$lambda$2$lambda$1(r0, r1, r2)
            return r0
    }

    MainActivityKt$DashboardScreen$3$1$2(android.content.SharedPreferences r1, androidx.compose.runtime.MutableState<java.lang.String> r2) {
            r0 = this;
            r0.$prefs = r1
            r0.$guildId$delegate = r2
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$3$lambda$2$lambda$1(android.content.SharedPreferences r5, androidx.compose.runtime.MutableState r6, java.lang.String r7) {
            java.lang.String r0 = "v"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Appendable r0 = (java.lang.Appendable) r0
            int r1 = r7.length()
            r2 = 0
        L13:
            if (r2 >= r1) goto L25
            char r3 = r7.charAt(r2)
            boolean r4 = java.lang.Character.isDigit(r3)
            if (r4 == 0) goto L22
            r0.append(r3)
        L22:
            int r2 = r2 + 1
            goto L13
        L25:
            java.lang.StringBuilder r0 = (java.lang.StringBuilder) r0
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$48(r6, r7)
            android.content.SharedPreferences$Editor r5 = r5.edit()
            java.lang.String r7 = "guild"
            java.lang.String r6 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$47(r6)
            android.content.SharedPreferences$Editor r5 = r5.putString(r7, r6)
            r5.apply()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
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

    public final void invoke(androidx.compose.runtime.Composer r42, int r43) {
            r41 = this;
            r0 = r41
            r14 = r42
            r1 = r43
            r2 = r1 & 3
            r3 = 2
            if (r2 != r3) goto L17
            boolean r2 = r42.getSkipping()
            if (r2 != 0) goto L12
            goto L17
        L12:
            r42.skipToGroupEnd()
            goto L231
        L17:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L26
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.DashboardScreen.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:573)"
            r4 = 337634226(0x141fe3b2, float:8.0723536E-27)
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
            java.lang.String r1 = "GUILD ID"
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
            r22 = r42
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 6
            float r3 = (float) r2
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r3)
            r6 = r42
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r6, r2)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 0
            r3 = 1
            r4 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r2, r3, r4)
            r5 = 12
            float r5 = (float) r5
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            androidx.compose.foundation.shape.RoundedCornerShape r7 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r7)
            androidx.compose.ui.graphics.Shape r7 = (androidx.compose.ui.graphics.Shape) r7
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.draw.ClipKt.clip(r1, r7)
            r9 = 4278718496(0xff081020, double:2.113967817E-314)
            long r9 = androidx.compose.ui.graphics.ColorKt.Color(r9)
            r12 = 2
            r11 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r8, r9, r11, r12, r13)
            float r7 = (float) r3
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            long r8 = com.nexvo.mods.MainActivityKt.getLineC()
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            androidx.compose.foundation.shape.RoundedCornerShape r10 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r10)
            androidx.compose.ui.graphics.Shape r10 = (androidx.compose.ui.graphics.Shape) r10
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r1, r7, r8, r10)
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m682paddingVpY3zN4(r1, r7, r5)
            android.content.SharedPreferences r5 = r0.$prefs
            androidx.compose.runtime.MutableState<java.lang.String> r7 = r0.$guildId$delegate
            r8 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r9 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r8, r9)
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r8 = r8.getTopStart()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r8 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r8, r9)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r11 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r10, r11)
            int r9 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r6, r9)
            androidx.compose.runtime.CompositionLocalMap r10 = r42.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r6, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r12, r13)
            androidx.compose.runtime.Applier r12 = r42.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L107
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L107:
            r42.startReusableNode()
            boolean r12 = r42.getInserting()
            if (r12 == 0) goto L114
            r6.createNode(r11)
            goto L117
        L114:
            r42.useNode()
        L117:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r42)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r8, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r10, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r10 = r11.getInserting()
            if (r10 != 0) goto L147
            java.lang.Object r10 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L155
        L147:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            r11.updateRememberedValue(r10)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r11.apply(r9, r8)
        L155:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r1, r8)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r8 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r8)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            java.lang.String r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$47(r7)
            androidx.compose.ui.text.TextStyle r40 = new androidx.compose.ui.text.TextStyle
            r8 = r40
            long r9 = com.nexvo.mods.MainActivityKt.getTxtC()
            r11 = 16
            long r11 = androidx.compose.ui.unit.TextUnitKt.getSp(r11)
            androidx.compose.ui.text.font.FontWeight$Companion r13 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r13 = r13.getSemiBold()
            r38 = 16777208(0xfffff8, float:2.3509876E-38)
            r39 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r8.<init>(r9, r11, r13, r14, r15, r16, r17, r18, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r32, r33, r34, r35, r36, r37, r38, r39)
            androidx.compose.ui.graphics.SolidColor r8 = new androidx.compose.ui.graphics.SolidColor
            long r9 = com.nexvo.mods.MainActivityKt.getCyanC()
            r8.<init>(r9, r4)
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r17 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r9, r2, r3, r4)
            r2 = -1931676655(0xffffffff8cdcf411, float:-3.404326E-31)
            r6.startReplaceGroup(r2)
            boolean r2 = r6.changedInstance(r5)
            java.lang.Object r4 = r42.rememberedValue()
            if (r2 != 0) goto L1db
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L1e3
        L1db:
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$2$$ExternalSyntheticLambda0 r4 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$2$$ExternalSyntheticLambda0
            r4.<init>(r5, r7)
            r6.updateRememberedValue(r4)
        L1e3:
            r2 = r4
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r42.endReplaceGroup()
            r15 = r8
            androidx.compose.ui.graphics.Brush r15 = (androidx.compose.ui.graphics.Brush) r15
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$2$1$2 r4 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$2$1$2
            r4.<init>(r7)
            r5 = 54
            r7 = 211566543(0xc9c3fcf, float:2.407401E-31)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r3, r4, r6, r5)
            r16 = r3
            kotlin.jvm.functions.Function3 r16 = (kotlin.jvm.functions.Function3) r16
            r19 = 221184(0x36000, float:3.09945E-40)
            r20 = 16088(0x3ed8, float:2.2544E-41)
            r4 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 1
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r18 = 100860288(0x6030180, float:2.4639464E-35)
            r3 = r17
            r6 = r40
            r17 = r42
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r42)
            r42.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r42)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r42)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r42)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L231
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L231:
            return
    }
}
