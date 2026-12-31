package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$DashboardScreen$3$1$4 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Integer> $count$delegate;
    final /* synthetic */ android.content.SharedPreferences $prefs;

    /* renamed from: $r8$lambda$Ohc-g95kUj5iQQd0fu3qfZ0F0X0  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6611$r8$lambda$Ohcg95kUj5iQQd0fu3qfZ0F0X0(android.content.SharedPreferences r0, androidx.compose.runtime.MutableState r1) {
            kotlin.Unit r0 = invoke$lambda$5$lambda$2$lambda$1(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$_5KJ5ZNyo6M_plrOoTZbeCtRnM8(android.content.SharedPreferences r0, androidx.compose.runtime.MutableState r1) {
            kotlin.Unit r0 = invoke$lambda$5$lambda$4$lambda$3(r0, r1)
            return r0
    }

    MainActivityKt$DashboardScreen$3$1$4(android.content.SharedPreferences r1, androidx.compose.runtime.MutableState<java.lang.Integer> r2) {
            r0 = this;
            r0.$prefs = r1
            r0.$count$delegate = r2
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$5$lambda$2$lambda$1(android.content.SharedPreferences r2, androidx.compose.runtime.MutableState r3) {
            int r0 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$53(r3)
            r1 = 4
            if (r0 <= r1) goto L20
            int r0 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$53(r3)
            int r0 = r0 - r1
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$54(r3, r0)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r0 = "count"
            int r3 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$53(r3)
            android.content.SharedPreferences$Editor r2 = r2.putInt(r0, r3)
            r2.apply()
        L20:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    private static final kotlin.Unit invoke$lambda$5$lambda$4$lambda$3(android.content.SharedPreferences r2, androidx.compose.runtime.MutableState r3) {
            int r0 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$53(r3)
            r1 = 40
            if (r0 >= r1) goto L22
            int r0 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$53(r3)
            int r0 = r0 + 4
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$54(r3, r0)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r0 = "count"
            int r3 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$53(r3)
            android.content.SharedPreferences$Editor r2 = r2.putInt(r0, r3)
            r2.apply()
        L22:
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

    public final void invoke(androidx.compose.runtime.Composer r28, int r29) {
            r27 = this;
            r0 = r27
            r14 = r28
            r1 = r29
            r2 = r1 & 3
            r3 = 2
            if (r2 != r3) goto L17
            boolean r2 = r28.getSkipping()
            if (r2 != 0) goto L12
            goto L17
        L12:
            r28.skipToGroupEnd()
            goto L29d
        L17:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L26
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.DashboardScreen.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:632)"
            r4 = 2034700970(0x794712aa, float:6.460285E34)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L26:
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            android.content.SharedPreferences r15 = r0.$prefs
            androidx.compose.runtime.MutableState<java.lang.Integer> r13 = r0.$count$delegate
            r2 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r3 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r3)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = r3.getStart()
            r4 = 48
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r3, r1, r14, r4)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r4)
            r5 = 0
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r5)
            androidx.compose.runtime.CompositionLocalMap r7 = r28.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r8.getConstructor()
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r10 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r9, r10)
            androidx.compose.runtime.Applier r11 = r28.getApplier()
            boolean r11 = r11 instanceof androidx.compose.runtime.Applier
            if (r11 != 0) goto L76
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L76:
            r28.startReusableNode()
            boolean r11 = r28.getInserting()
            if (r11 == 0) goto L83
            r14.createNode(r8)
            goto L86
        L83:
            r28.useNode()
        L86:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r28)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r1, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r7, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r7 = r8.getInserting()
            if (r7 != 0) goto Lb6
            java.lang.Object r7 = r8.rememberedValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r6)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r11)
            if (r7 != 0) goto Lc4
        Lb6:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r8.updateRememberedValue(r7)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r8.apply(r6, r1)
        Lc4:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r2, r1)
            r1 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            java.lang.String r2 = "C101@5126L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            androidx.compose.foundation.layout.RowScopeInstance r1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r16 = r1
            androidx.compose.foundation.layout.RowScope r16 = (androidx.compose.foundation.layout.RowScope) r16
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r17 = r1
            androidx.compose.ui.Modifier r17 = (androidx.compose.ui.Modifier) r17
            r20 = 2
            r21 = 0
            r18 = 1065353216(0x3f800000, float:1.0)
            r19 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.RowScope.weight$default(r16, r17, r18, r19, r20, r21)
            r2 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r6 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r2, r6)
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = r2.getTop()
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r6 = r6.getStart()
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r2, r6, r14, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r4)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r5)
            androidx.compose.runtime.CompositionLocalMap r4 = r28.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r9, r10)
            androidx.compose.runtime.Applier r6 = r28.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L128
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L128:
            r28.startReusableNode()
            boolean r6 = r28.getInserting()
            if (r6 == 0) goto L135
            r14.createNode(r5)
            goto L138
        L135:
            r28.useNode()
        L138:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r28)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L168
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L176
        L168:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L176:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r2)
            r1 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r2 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            long r3 = com.nexvo.mods.MainActivityKt.getMutC()
            r1 = 11
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r1.getBold()
            r1 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            long r10 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            r24 = 0
            r25 = 130898(0x1ff52, float:1.83427E-40)
            java.lang.String r1 = "ACCOUNTS TO ADD"
            r2 = 0
            r7 = 0
            r9 = 0
            r12 = 0
            r16 = 0
            r29 = r13
            r13 = r16
            r16 = 0
            r26 = r15
            r14 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 12782982(0xc30d86, float:1.7912773E-38)
            r22 = r28
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            int r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$53(r29)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.StringBuilder r1 = r2.append(r1)
            java.lang.String r2 = " accounts (max 40)"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            long r3 = com.nexvo.mods.MainActivityKt.getTxtC()
            r2 = 16
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r2)
            androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r2.getBold()
            r25 = 131026(0x1ffd2, float:1.83607E-40)
            r2 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r23 = 200064(0x30d80, float:2.8035E-40)
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            r28.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            r1 = -1931593478(0xffffffff8cde38fa, float:-3.4238807E-31)
            r2 = r28
            r2.startReplaceGroup(r1)
            r1 = r26
            boolean r3 = r2.changedInstance(r1)
            java.lang.Object r4 = r28.rememberedValue()
            if (r3 != 0) goto L234
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L231
            goto L234
        L231:
            r3 = r29
            goto L23e
        L234:
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$4$$ExternalSyntheticLambda0 r4 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$4$$ExternalSyntheticLambda0
            r3 = r29
            r4.<init>(r1, r3)
            r2.updateRememberedValue(r4)
        L23e:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r28.endReplaceGroup()
            java.lang.String r5 = "−"
            r6 = 6
            com.nexvo.mods.MainActivityKt.SmallBtn(r5, r4, r2, r6)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r5 = 8
            float r5 = (float) r5
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r4, r5)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r4, r2, r6)
            r4 = -1931586885(0xffffffff8cde52bb, float:-3.4254307E-31)
            r2.startReplaceGroup(r4)
            boolean r4 = r2.changedInstance(r1)
            java.lang.Object r5 = r28.rememberedValue()
            if (r4 != 0) goto L273
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L27b
        L273:
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$4$$ExternalSyntheticLambda1 r5 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$4$$ExternalSyntheticLambda1
            r5.<init>(r1, r3)
            r2.updateRememberedValue(r5)
        L27b:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r28.endReplaceGroup()
            java.lang.String r1 = "+"
            com.nexvo.mods.MainActivityKt.SmallBtn(r1, r5, r2, r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            r28.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r28)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L29d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L29d:
            return
    }
}
