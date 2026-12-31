package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$DashboardScreen$3 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $busy$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Integer> $count$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $engineReady$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $guildId$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> $logs$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $note$delegate;
    final /* synthetic */ android.content.SharedPreferences $prefs;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.String> $region$delegate;
    final /* synthetic */ kotlinx.coroutines.CoroutineScope $scope;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $showTerminal$delegate;
    final /* synthetic */ androidx.compose.runtime.MutableState<org.json.JSONObject> $status$delegate;

    /* renamed from: $r8$lambda$-N1ctcr_yHzfcTRO708jZ_ozHxs  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6606$r8$lambda$N1ctcr_yHzfcTRO708jZ_ozHxs(kotlinx.coroutines.CoroutineScope r0, androidx.compose.runtime.MutableState r1, androidx.compose.runtime.MutableState r2, androidx.compose.runtime.MutableState r3, androidx.compose.runtime.MutableState r4, androidx.compose.runtime.MutableState r5) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$5$lambda$4(r0, r1, r2, r3, r4, r5)
            return r0
    }

    /* renamed from: $r8$lambda$9mb8vMP-vr5B12xaP4_e7zu3f8E  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6607$r8$lambda$9mb8vMPvr5B12xaP4_e7zu3f8E(kotlinx.coroutines.CoroutineScope r0) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$10$lambda$9$lambda$8(r0)
            return r0
    }

    /* renamed from: $r8$lambda$9yLeqMhmh7Eb6ullM5hQn0Gf-sQ  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6608$r8$lambda$9yLeqMhmh7Eb6ullM5hQn0GfsQ(androidx.compose.runtime.MutableState r0) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$12$lambda$11(r0)
            return r0
    }

    /* renamed from: $r8$lambda$BSR132V6r1Swg5scd-JcACVFYj0  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6609$r8$lambda$BSR132V6r1Swg5scdJcACVFYj0(kotlinx.coroutines.CoroutineScope r0, androidx.compose.runtime.MutableState r1, androidx.compose.runtime.MutableState r2, androidx.compose.runtime.MutableState r3) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$10$lambda$7$lambda$6(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$CUns5B3h6XRa76rOuCVBSONboHU(androidx.compose.runtime.MutableState r0) {
            kotlin.Unit r0 = invoke$lambda$17$lambda$16$lambda$15(r0)
            return r0
    }

    MainActivityKt$DashboardScreen$3(kotlinx.coroutines.CoroutineScope r1, androidx.compose.runtime.MutableState<java.lang.Boolean> r2, android.content.SharedPreferences r3, androidx.compose.runtime.MutableState<java.lang.String> r4, androidx.compose.runtime.MutableState<java.lang.String> r5, androidx.compose.runtime.MutableState<java.lang.Integer> r6, androidx.compose.runtime.MutableState<java.lang.Boolean> r7, androidx.compose.runtime.MutableState<java.lang.String> r8, androidx.compose.runtime.MutableState<java.lang.Boolean> r9, androidx.compose.runtime.MutableState<org.json.JSONObject> r10, androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> r11) {
            r0 = this;
            r0.$scope = r1
            r0.$engineReady$delegate = r2
            r0.$prefs = r3
            r0.$guildId$delegate = r4
            r0.$region$delegate = r5
            r0.$count$delegate = r6
            r0.$busy$delegate = r7
            r0.$note$delegate = r8
            r0.$showTerminal$delegate = r9
            r0.$status$delegate = r10
            r0.$logs$delegate = r11
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$10$lambda$7$lambda$6(kotlinx.coroutines.CoroutineScope r8, androidx.compose.runtime.MutableState r9, androidx.compose.runtime.MutableState r10, androidx.compose.runtime.MutableState r11) {
            java.lang.String r0 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$47(r9)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto L15
            java.lang.String r8 = "पहले Guild ID डालो"
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$72(r10, r8)
            com.nexvo.mods.ToastUtil.show(r8)
            goto L2b
        L15:
            java.lang.String r0 = ""
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$72(r10, r0)
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$1$1$1 r0 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$1$1$1
            r1 = 0
            r0.<init>(r9, r11, r10, r1)
            r5 = r0
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            r2 = r8
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
        L2b:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$10$lambda$9$lambda$8(kotlinx.coroutines.CoroutineScope r8) {
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$2$1$1 r0 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$6$2$1$1
            r1 = 0
            r0.<init>(r1)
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

    private static final kotlin.Unit invoke$lambda$17$lambda$12$lambda$11(androidx.compose.runtime.MutableState r1) {
            r0 = 1
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$69(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$16$lambda$15(androidx.compose.runtime.MutableState r1) {
            r0 = 1
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$69(r1, r0)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    private static final kotlin.Unit invoke$lambda$17$lambda$5$lambda$4(kotlinx.coroutines.CoroutineScope r8, androidx.compose.runtime.MutableState r9, androidx.compose.runtime.MutableState r10, androidx.compose.runtime.MutableState r11, androidx.compose.runtime.MutableState r12, androidx.compose.runtime.MutableState r13) {
            java.lang.String r0 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$47(r9)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto L15
            java.lang.String r8 = "पहले Guild ID डालो"
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$72(r10, r8)
            com.nexvo.mods.ToastUtil.show(r8)
            goto L34
        L15:
            r0 = 1
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$60(r11, r0)
            java.lang.String r0 = ""
            com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$72(r10, r0)
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1 r0 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$5$1$1
            r7 = 0
            r1 = r0
            r2 = r12
            r3 = r9
            r4 = r13
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r11 = r0
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r12 = 3
            r13 = 0
            r9 = 0
            r10 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
        L34:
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

    public final void invoke(androidx.compose.runtime.Composer r61, int r62) {
            r60 = this;
            r0 = r60
            r14 = r61
            r1 = r62
            r2 = r1 & 3
            r15 = 2
            if (r2 != r15) goto L17
            boolean r2 = r61.getSkipping()
            if (r2 != 0) goto L12
            goto L17
        L12:
            r61.skipToGroupEnd()
            goto Lcd3
        L17:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L26
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.DashboardScreen.<anonymous> (MainActivity.kt:537)"
            r4 = 649014610(0x26af2d52, float:1.2155348E-15)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L26:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r13 = 0
            r12 = 1
            r11 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r1, r13, r12, r11)
            r10 = 0
            androidx.compose.foundation.ScrollState r3 = androidx.compose.foundation.ScrollKt.rememberScrollState(r10, r14, r10, r12)
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.ScrollKt.verticalScroll$default(r2, r3, r4, r5, r6, r7, r8)
            r2 = 16
            float r9 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            r3 = 1103101952(0x41c00000, float:24.0)
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m682paddingVpY3zN4(r1, r2, r3)
            kotlinx.coroutines.CoroutineScope r8 = r0.$scope
            androidx.compose.runtime.MutableState<java.lang.Boolean> r7 = r0.$engineReady$delegate
            android.content.SharedPreferences r6 = r0.$prefs
            androidx.compose.runtime.MutableState<java.lang.String> r5 = r0.$guildId$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r4 = r0.$region$delegate
            androidx.compose.runtime.MutableState<java.lang.Integer> r3 = r0.$count$delegate
            androidx.compose.runtime.MutableState<java.lang.Boolean> r2 = r0.$busy$delegate
            androidx.compose.runtime.MutableState<java.lang.String> r15 = r0.$note$delegate
            r17 = r15
            androidx.compose.runtime.MutableState<java.lang.Boolean> r15 = r0.$showTerminal$delegate
            r18 = r15
            androidx.compose.runtime.MutableState<org.json.JSONObject> r15 = r0.$status$delegate
            r19 = r15
            androidx.compose.runtime.MutableState<java.util.List<java.lang.String>> r15 = r0.$logs$delegate
            r20 = r9
            r9 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            r21 = r7
            java.lang.String r7 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r9, r7)
            androidx.compose.foundation.layout.Arrangement r22 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r9 = r22.getTop()
            androidx.compose.ui.Alignment$Companion r22 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r11 = r22.getStart()
            androidx.compose.ui.layout.MeasurePolicy r9 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r9, r11, r14, r10)
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r22 = r15
            java.lang.String r15 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r11, r15)
            int r24 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r10)
            androidx.compose.runtime.CompositionLocalMap r12 = r61.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r25 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r25.getConstructor()
            r25 = r7
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r28 = r6
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r6)
            androidx.compose.runtime.Applier r7 = r61.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto Lbc
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Lbc:
            r61.startReusableNode()
            boolean r7 = r61.getInserting()
            if (r7 == 0) goto Lc9
            r14.createNode(r13)
            goto Lcc
        Lc9:
            r61.useNode()
        Lcc:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r61)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r9, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r12, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r12 = r7.getInserting()
            if (r12 != 0) goto Lfc
            java.lang.Object r12 = r7.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r24)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto L10a
        Lfc:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r24)
            r7.updateRememberedValue(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r24)
            r7.apply(r12, r9)
        L10a:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r1, r9)
            r12 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r13 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r12, r13)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r1 = r1.getCenterVertically()
            r9 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r7 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r9, r7)
            androidx.compose.ui.Modifier$Companion r24 = androidx.compose.ui.Modifier.Companion
            r9 = r24
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.foundation.layout.Arrangement r24 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r12 = r24.getStart()
            r24 = r7
            r7 = 48
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r12, r1, r14, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r11, r15)
            int r12 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r10)
            androidx.compose.runtime.CompositionLocalMap r7 = r61.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r32 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r32.getConstructor()
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r10, r6)
            androidx.compose.runtime.Applier r10 = r61.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L167
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L167:
            r61.startReusableNode()
            boolean r10 = r61.getInserting()
            if (r10 == 0) goto L174
            r14.createNode(r11)
            goto L177
        L174:
            r61.useNode()
        L177:
            androidx.compose.runtime.Composer r10 = androidx.compose.runtime.Updater.m3333constructorimpl(r61)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r1, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r7, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r7 = r10.getInserting()
            if (r7 != 0) goto L1a7
            java.lang.Object r7 = r10.rememberedValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r11)
            if (r7 != 0) goto L1b5
        L1a7:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r12)
            r10.updateRememberedValue(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r12)
            r10.apply(r7, r1)
        L1b5:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r9, r1)
            r12 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            java.lang.String r11 = "C101@5126L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r12, r11)
            androidx.compose.foundation.layout.RowScopeInstance r1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r34 = r1
            androidx.compose.foundation.layout.RowScope r34 = (androidx.compose.foundation.layout.RowScope) r34
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r7 = 42
            float r7 = (float) r7
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m726size3ABfNKs(r1, r7)
            androidx.compose.foundation.shape.RoundedCornerShape r7 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.graphics.Shape r7 = (androidx.compose.ui.graphics.Shape) r7
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.ClipKt.clip(r1, r7)
            r9 = 4609434218613702656(0x3ff8000000000000, double:1.5)
            float r7 = (float) r9
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r7)
            long r9 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.foundation.shape.RoundedCornerShape r35 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            r12 = r35
            androidx.compose.ui.graphics.Shape r12 = (androidx.compose.ui.graphics.Shape) r12
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r1, r7, r9, r12)
            r7 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r9 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r7, r9)
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r7 = r7.getTopStart()
            r9 = 0
            androidx.compose.ui.layout.MeasurePolicy r7 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r7, r9)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r10, r15)
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r9)
            androidx.compose.runtime.CompositionLocalMap r9 = r61.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r35 = r5
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r5, r6)
            androidx.compose.runtime.Applier r5 = r61.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L23a
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L23a:
            r61.startReusableNode()
            boolean r5 = r61.getInserting()
            if (r5 == 0) goto L247
            r14.createNode(r12)
            goto L24a
        L247:
            r61.useNode()
        L24a:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r61)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r7, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r9, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetCompositeKeyHash()
            boolean r9 = r5.getInserting()
            if (r9 != 0) goto L27a
            java.lang.Object r9 = r5.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r12)
            if (r9 != 0) goto L288
        L27a:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r5.updateRememberedValue(r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r5.apply(r9, r7)
        L288:
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r7)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r5 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r5)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            int r1 = com.nexvo.mods.R.drawable.nexvo_logo
            r10 = 0
            androidx.compose.ui.graphics.painter.Painter r1 = androidx.compose.ui.res.PainterResources_androidKt.painterResource(r1, r14, r10)
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r7 = 1
            r9 = 0
            r12 = 0
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r5, r9, r7, r12)
            r23 = 432(0x1b0, float:6.05E-43)
            r26 = 120(0x78, float:1.68E-43)
            java.lang.String r27 = "logo"
            r32 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r40 = r2
            r2 = r27
            r41 = r3
            r3 = r5
            r5 = r4
            r4 = r32
            r43 = r5
            r42 = r35
            r27 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r5 = r36
            r12 = r6
            r44 = r28
            r6 = r37
            r27 = r21
            r46 = r24
            r45 = r25
            r21 = r7
            r7 = r38
            r47 = r8
            r8 = r61
            r29 = r20
            r20 = r9
            r9 = r23
            r0 = r10
            r10 = r26
            androidx.compose.foundation.ImageKt.Image(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            r61.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r9 = 10
            float r8 = (float) r9
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r1, r2)
            r7 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r14, r7)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r35 = r1
            androidx.compose.ui.Modifier r35 = (androidx.compose.ui.Modifier) r35
            r38 = 2
            r39 = 0
            r36 = 1065353216(0x3f800000, float:1.0)
            r37 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.RowScope.weight$default(r34, r35, r36, r37, r38, r39)
            r2 = r45
            r3 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r2)
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r2 = r2.getTop()
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r3 = r3.getStart()
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r2, r3, r14, r0)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r10, r15)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r0)
            androidx.compose.runtime.CompositionLocalMap r4 = r61.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r6, r12)
            androidx.compose.runtime.Applier r6 = r61.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L364
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L364:
            r61.startReusableNode()
            boolean r6 = r61.getInserting()
            if (r6 == 0) goto L371
            r14.createNode(r5)
            goto L374
        L371:
            r61.useNode()
        L374:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r61)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L3a4
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L3b2
        L3a4:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L3b2:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r2)
            r1 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r13)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r3 = r1.getBlack()
            r5 = 438(0x1b6, float:6.14E-43)
            r6 = 0
            java.lang.String r1 = "NEXVO MODS"
            r2 = 19
            r4 = r61
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            com.nexvo.mods.MainActivityKt.TextGradient(r1, r2, r3, r4, r5, r6)
            long r3 = com.nexvo.mods.MainActivityKt.getMutC()
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r9)
            r1 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            long r1 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            r48 = r11
            r10 = r1
            r24 = 0
            r25 = 130930(0x1ff72, float:1.83472E-40)
            java.lang.String r1 = "NEXVO MODS GLORY BOT"
            r2 = 0
            r23 = 0
            r7 = r23
            r26 = r8
            r8 = r23
            r28 = r9
            r9 = r23
            r49 = r12
            r0 = r21
            r12 = r23
            r21 = 0
            r13 = r21
            r20 = 0
            r51 = r15
            r62 = r17
            r50 = r18
            r30 = r19
            r31 = r22
            r14 = r20
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 12586374(0xc00d86, float:1.7637267E-38)
            r22 = r61
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            r61.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 999(0x3e7, float:1.4E-42)
            float r2 = (float) r2
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.shape.RoundedCornerShape r3 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r3)
            androidx.compose.ui.graphics.Shape r3 = (androidx.compose.ui.graphics.Shape) r3
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.draw.ClipKt.clip(r1, r3)
            com.nexvo.mods.AppState r1 = com.nexvo.mods.AppState.INSTANCE
            boolean r1 = r1.getExpired()
            if (r1 == 0) goto L46c
            long r5 = com.nexvo.mods.MainActivityKt.getRedC()
            r11 = 14
            r12 = 0
            r7 = 1043878380(0x3e3851ec, float:0.18)
            r8 = 0
            r9 = 0
            r10 = 0
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r5, r7, r8, r9, r10, r11, r12)
            goto L47d
        L46c:
            long r7 = com.nexvo.mods.MainActivityKt.getGreenC()
            r13 = 14
            r14 = 0
            r9 = 1042536202(0x3e23d70a, float:0.16)
            r10 = 0
            r11 = 0
            r12 = 0
            long r5 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
        L47d:
            r8 = 2
            r9 = 0
            r7 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r4, r5, r7, r8, r9)
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            com.nexvo.mods.AppState r4 = com.nexvo.mods.AppState.INSTANCE
            boolean r4 = r4.getExpired()
            if (r4 == 0) goto L4a3
            long r5 = com.nexvo.mods.MainActivityKt.getRedC()
            r11 = 14
            r12 = 0
            r7 = 1058642330(0x3f19999a, float:0.6)
            r8 = 0
            r9 = 0
            r10 = 0
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r5, r7, r8, r9, r10, r11, r12)
            goto L4b4
        L4a3:
            long r6 = com.nexvo.mods.MainActivityKt.getGreenC()
            r12 = 14
            r13 = 0
            r8 = 1057803469(0x3f0ccccd, float:0.55)
            r9 = 0
            r10 = 0
            r11 = 0
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r6, r8, r9, r10, r11, r12, r13)
        L4b4:
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.shape.RoundedCornerShape r2 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r2)
            androidx.compose.ui.graphics.Shape r2 = (androidx.compose.ui.graphics.Shape) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.BorderKt.m247borderxT4_qwU(r1, r3, r4, r2)
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r26)
            r3 = 4
            float r3 = (float) r3
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m682paddingVpY3zN4(r1, r2, r3)
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            r8 = r61
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r3)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            r3 = 0
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r2, r3)
            r5 = r51
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r6, r5)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r61.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r7.getConstructor()
            r14 = r49
            r15 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r15, r14)
            androidx.compose.runtime.Applier r9 = r61.getApplier()
            boolean r9 = r9 instanceof androidx.compose.runtime.Applier
            if (r9 != 0) goto L512
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L512:
            r61.startReusableNode()
            boolean r9 = r61.getInserting()
            if (r9 == 0) goto L51f
            r8.createNode(r7)
            goto L522
        L51f:
            r61.useNode()
        L522:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r61)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r2, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r3 = r7.getInserting()
            if (r3 != 0) goto L552
            java.lang.Object r3 = r7.rememberedValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r9)
            if (r3 != 0) goto L560
        L552:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r7.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r7.apply(r3, r2)
        L560:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r1, r2)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            com.nexvo.mods.AppState r1 = com.nexvo.mods.AppState.INSTANCE
            boolean r1 = r1.getExpired()
            if (r1 == 0) goto L580
            java.lang.String r1 = "EXPIRED"
            goto L582
        L580:
            java.lang.String r1 = "ACTIVE"
        L582:
            long r33 = androidx.compose.ui.unit.TextUnitKt.getSp(r28)
            androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r22 = r2.getBold()
            com.nexvo.mods.AppState r2 = com.nexvo.mods.AppState.INSTANCE
            boolean r2 = r2.getExpired()
            if (r2 == 0) goto L59a
            r2 = 4294948020(0xffffb4b4, double:2.1219862674E-314)
            goto L59f
        L59a:
            r2 = 4287492272(0xff8df0b0, double:2.1183026384E-314)
        L59f:
            long r2 = androidx.compose.ui.graphics.ColorKt.Color(r2)
            r3 = r2
            long r10 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            r24 = 0
            r25 = 130898(0x1ff52, float:1.83427E-40)
            r2 = 0
            r7 = 0
            r9 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r52 = r14
            r14 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 12782592(0xc30c00, float:1.7912227E-38)
            r53 = r5
            r5 = r33
            r0 = r8
            r8 = r22
            r22 = r61
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            r61.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            r61.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r29)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r14 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r14)
            r1 = -250490725(0xfffffffff111d09b, float:-7.2204024E29)
            r0.startReplaceGroup(r1)
            boolean r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$56(r27)
            r15 = 8
            if (r1 != 0) goto L653
            long r3 = com.nexvo.mods.MainActivityKt.getAmberC()
            r1 = 13
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            r24 = 0
            r25 = 131058(0x1fff2, float:1.83651E-40)
            java.lang.String r1 = "engine loading…"
            r2 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r14 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 3462(0xd86, float:4.851E-42)
            r22 = r61
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r14 = 8
            float r2 = (float) r14
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r15 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r15)
            goto L658
        L653:
            r59 = r15
            r15 = r14
            r14 = r59
        L658:
            r61.endReplaceGroup()
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$2 r1 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$2
            r9 = r42
            r2 = r44
            r1.<init>(r2, r9)
            r3 = 337634226(0x141fe3b2, float:8.0723536E-27)
            r4 = 54
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r5, r1, r0, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            com.nexvo.mods.MainActivityKt.SectionCard(r1, r0, r15)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r3 = 12
            float r13 = (float) r3
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r13)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r3)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r15)
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$3 r1 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$3
            r12 = r43
            r1.<init>(r2, r12)
            r3 = 1027778281(0x3d42a6e9, float:0.04752246)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r5, r1, r0, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            com.nexvo.mods.MainActivityKt.SectionCard(r1, r0, r15)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r13)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r3)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r15)
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$4 r1 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$1$4
            r7 = r41
            r1.<init>(r2, r7)
            r2 = 2034700970(0x794712aa, float:6.460285E34)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r5, r1, r0, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            com.nexvo.mods.MainActivityKt.SectionCard(r1, r0, r15)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r29)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r15)
            boolean r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$59(r40)
            if (r1 == 0) goto L6d3
            java.lang.String r1 = "⏳ GENERATING…"
            goto L6d5
        L6d3:
            java.lang.String r1 = "⚡ GENERATE + JOIN GUILD"
        L6d5:
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r3 = 1
            r10 = 0
            r11 = 0
            androidx.compose.ui.Modifier r16 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r2, r11, r3, r10)
            boolean r2 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$56(r27)
            if (r2 == 0) goto L6ef
            boolean r2 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$59(r40)
            if (r2 != 0) goto L6ef
            r17 = 1
            goto L6f1
        L6ef:
            r17 = 0
        L6f1:
            androidx.compose.ui.graphics.Brush$Companion r18 = androidx.compose.ui.graphics.Brush.Companion
            r8 = 2
            androidx.compose.ui.graphics.Color[] r2 = new androidx.compose.ui.graphics.Color[r8]
            long r3 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            r4 = 0
            r2[r4] = r3
            long r3 = com.nexvo.mods.MainActivityKt.getVioletC()
            androidx.compose.ui.graphics.Color r3 = androidx.compose.ui.graphics.Color.m3830boximpl(r3)
            r4 = 1
            r2[r4] = r3
            java.util.List r19 = kotlin.collections.CollectionsKt.listOf(r2)
            r23 = 14
            r24 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            androidx.compose.ui.graphics.Brush r18 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r18, r19, r20, r21, r22, r23, r24)
            r2 = -250356542(0xfffffffff113dcc2, float:-7.321788E29)
            r0.startReplaceGroup(r2)
            r6 = r47
            boolean r2 = r0.changedInstance(r6)
            java.lang.Object r3 = r61.rememberedValue()
            if (r2 != 0) goto L73c
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L739
            goto L73c
        L739:
            r10 = r6
            r11 = r8
            goto L750
        L73c:
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda0 r5 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda0
            r2 = r5
            r3 = r6
            r4 = r9
            r14 = r5
            r5 = r62
            r10 = r6
            r6 = r40
            r11 = r8
            r8 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.updateRememberedValue(r14)
            r3 = r14
        L750:
            r5 = r3
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r61.endReplaceGroup()
            r7 = 3120(0xc30, float:4.372E-42)
            r8 = 0
            r2 = r16
            r3 = r17
            r4 = r18
            r6 = r61
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r26)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r15)
            r14 = r46
            r8 = 693286680(0x2952b718, float:4.6788176E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r8, r14)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = r2.getStart()
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r3 = r3.getTop()
            r4 = 0
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r2, r3, r0, r4)
            r7 = r53
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r6, r7)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r0, r4)
            androidx.compose.runtime.CompositionLocalMap r4 = r61.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r0, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r16 = r13
            r14 = r52
            r13 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r13, r14)
            androidx.compose.runtime.Applier r6 = r61.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L7bf
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L7bf:
            r61.startReusableNode()
            boolean r6 = r61.getInserting()
            if (r6 == 0) goto L7cc
            r0.createNode(r5)
            goto L7cf
        L7cc:
            r61.useNode()
        L7cf:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r61)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L7ff
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L80d
        L7ff:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L80d:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r2)
            r6 = r48
            r5 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r6)
            androidx.compose.foundation.layout.RowScopeInstance r1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r23 = r1
            androidx.compose.foundation.layout.RowScope r23 = (androidx.compose.foundation.layout.RowScope) r23
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r18 = r1
            androidx.compose.ui.Modifier r18 = (androidx.compose.ui.Modifier) r18
            r21 = 2
            r22 = 0
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = 0
            r17 = r23
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.RowScope.weight$default(r17, r18, r19, r20, r21, r22)
            boolean r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$56(r27)
            if (r1 == 0) goto L846
            boolean r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$59(r40)
            if (r1 != 0) goto L846
            r3 = 1
            goto L847
        L846:
            r3 = 0
        L847:
            androidx.compose.ui.graphics.Brush$Companion r33 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r11]
            long r17 = com.nexvo.mods.MainActivityKt.getGreenC()
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r17)
            r17 = 0
            r1[r17] = r4
            long r17 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r17)
            r17 = 1
            r1[r17] = r4
            java.util.List r34 = kotlin.collections.CollectionsKt.listOf(r1)
            r38 = 14
            r39 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            androidx.compose.ui.graphics.Brush r4 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r33, r34, r35, r36, r37, r38, r39)
            r1 = 282484730(0x10d65ffa, float:8.455599E-29)
            r0.startReplaceGroup(r1)
            boolean r1 = r0.changedInstance(r10)
            java.lang.Object r5 = r61.rememberedValue()
            if (r1 != 0) goto L891
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L88e
            goto L891
        L88e:
            r1 = r62
            goto L89b
        L891:
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda1 r5 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda1
            r1 = r62
            r5.<init>(r10, r9, r1, r12)
            r0.updateRememberedValue(r5)
        L89b:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r61.endReplaceGroup()
            r9 = 3078(0xc06, float:4.313E-42)
            r17 = 0
            java.lang.String r18 = "▶ START"
            r24 = r1
            r1 = r18
            r54 = r6
            r6 = r61
            r55 = r7
            r7 = r9
            r9 = r8
            r8 = r17
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r26)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r15)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r18 = r1
            androidx.compose.ui.Modifier r18 = (androidx.compose.ui.Modifier) r18
            r21 = 2
            r22 = 0
            r19 = 1065353216(0x3f800000, float:1.0)
            r20 = 0
            r17 = r23
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.RowScope.weight$default(r17, r18, r19, r20, r21, r22)
            boolean r3 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$56(r27)
            androidx.compose.ui.graphics.Brush$Companion r17 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r11]
            long r4 = com.nexvo.mods.MainActivityKt.getRedC()
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            r5 = 0
            r1[r5] = r4
            long r4 = com.nexvo.mods.MainActivityKt.getAmberC()
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            r5 = 1
            r1[r5] = r4
            java.util.List r18 = kotlin.collections.CollectionsKt.listOf(r1)
            r22 = 14
            r23 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            androidx.compose.ui.graphics.Brush r4 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r17, r18, r19, r20, r21, r22, r23)
            r1 = 282508012(0x10d6baec, float:8.4696116E-29)
            r0.startReplaceGroup(r1)
            boolean r1 = r0.changedInstance(r10)
            java.lang.Object r5 = r61.rememberedValue()
            if (r1 != 0) goto L922
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L92a
        L922:
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda2 r5 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda2
            r5.<init>(r10)
            r0.updateRememberedValue(r5)
        L92a:
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r61.endReplaceGroup()
            r7 = 3078(0xc06, float:4.313E-42)
            r8 = 0
            java.lang.String r1 = "■ STOP"
            r6 = r61
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            r61.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r26)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r15)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 1
            r8 = 0
            r10 = 0
            androidx.compose.ui.Modifier r3 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r8, r2, r10)
            androidx.compose.ui.graphics.Brush$Companion r17 = androidx.compose.ui.graphics.Brush.Companion
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r11]
            r4 = 4281549141(0xff334155, double:2.1153663415E-314)
            long r4 = androidx.compose.ui.graphics.ColorKt.Color(r4)
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            r5 = 0
            r1[r5] = r4
            r4 = 4282865001(0xff475569, double:2.116016463E-314)
            long r4 = androidx.compose.ui.graphics.ColorKt.Color(r4)
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r4)
            r1[r2] = r4
            java.util.List r18 = kotlin.collections.CollectionsKt.listOf(r1)
            r22 = 14
            r23 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            androidx.compose.ui.graphics.Brush r4 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r17, r18, r19, r20, r21, r22, r23)
            r1 = -250293991(0xfffffffff114d119, float:-7.3690504E29)
            r0.startReplaceGroup(r1)
            java.lang.Object r1 = r61.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L9b4
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda3 r1 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda3
            r11 = r50
            r1.<init>(r11)
            r0.updateRememberedValue(r1)
            goto L9b6
        L9b4:
            r11 = r50
        L9b6:
            r5 = r1
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r61.endReplaceGroup()
            r7 = 28086(0x6db6, float:3.9357E-41)
            r17 = 0
            java.lang.String r1 = "TERMINAL (mini-termux)"
            r6 = 1
            r2 = r3
            r3 = r6
            r6 = r61
            r18 = r8
            r8 = r17
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = -250292715(0xfffffffff114d615, float:-7.3700145E29)
            r0.startReplaceGroup(r1)
            java.lang.String r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$71(r24)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto La39
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r8 = 8
            float r2 = (float) r8
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r15)
            java.lang.String r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$71(r24)
            long r3 = com.nexvo.mods.MainActivityKt.getAmberC()
            r5 = 4623226492472524800(0x4029000000000000, double:12.5)
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r5)
            r24 = 0
            r25 = 131058(0x1fff2, float:1.83651E-40)
            r2 = 0
            r7 = 0
            r17 = 0
            r19 = r8
            r8 = r17
            r9 = r17
            r20 = 0
            r56 = r11
            r10 = r20
            r27 = r12
            r12 = r17
            r29 = r16
            r13 = r17
            r16 = 0
            r58 = r14
            r57 = r46
            r14 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 3456(0xd80, float:4.843E-42)
            r22 = r61
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            goto La43
        La39:
            r56 = r11
            r27 = r12
            r58 = r14
            r29 = r16
            r57 = r46
        La43:
            r61.endReplaceGroup()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 14
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r14 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r14)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 0
            r3 = 0
            r4 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r3, r4, r2)
            r2 = r57
            r3 = 693286680(0x2952b718, float:4.6788176E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = r2.getStart()
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r3 = r3.getTop()
            r4 = 0
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r2, r3, r0, r4)
            r3 = r55
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r3)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r0, r4)
            androidx.compose.runtime.CompositionLocalMap r4 = r61.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r0, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = r58
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r7, r6)
            androidx.compose.runtime.Applier r6 = r61.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto Laaa
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Laaa:
            r61.startReusableNode()
            boolean r6 = r61.getInserting()
            if (r6 == 0) goto Lab7
            r0.createNode(r5)
            goto Laba
        Lab7:
            r61.useNode()
        Laba:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r61)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto Laea
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto Laf8
        Laea:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        Laf8:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r2)
            r1 = r54
            r2 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            androidx.compose.foundation.layout.RowScopeInstance r1 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            r9 = r1
            androidx.compose.foundation.layout.RowScope r9 = (androidx.compose.foundation.layout.RowScope) r9
            org.json.JSONObject r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$62(r30)
            java.lang.String r2 = "online"
            r3 = 0
            int r1 = r1.optInt(r2, r3)
            java.lang.String r8 = java.lang.String.valueOf(r1)
            long r10 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r3 = r1
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r6 = 2
            r7 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r2 = r9
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.RowScope.weight$default(r2, r3, r4, r5, r6, r7)
            r7 = 390(0x186, float:5.47E-43)
            r12 = 0
            java.lang.String r1 = "ONLINE"
            r2 = r8
            r3 = r10
            r6 = r61
            r8 = r12
            com.nexvo.mods.MainActivityKt.m6605StatCardcf5BqRc(r1, r2, r3, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 8
            float r10 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r14)
            org.json.JSONObject r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$62(r30)
            java.lang.String r2 = "account_count"
            r3 = 0
            int r1 = r1.optInt(r2, r3)
            java.lang.String r8 = java.lang.String.valueOf(r1)
            long r11 = com.nexvo.mods.MainActivityKt.getGreenC()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r3 = r1
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r6 = 2
            r7 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r2 = r9
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.RowScope.weight$default(r2, r3, r4, r5, r6, r7)
            r7 = 390(0x186, float:5.47E-43)
            r13 = 0
            java.lang.String r1 = "ACCOUNTS"
            r2 = r8
            r3 = r11
            r6 = r61
            r8 = r13
            com.nexvo.mods.MainActivityKt.m6605StatCardcf5BqRc(r1, r2, r3, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r14)
            org.json.JSONObject r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$62(r30)
            java.lang.String r2 = "pending_count"
            r3 = 0
            int r1 = r1.optInt(r2, r3)
            java.lang.String r8 = java.lang.String.valueOf(r1)
            long r10 = com.nexvo.mods.MainActivityKt.getAmberC()
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r3 = r1
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r6 = 2
            r7 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r2 = r9
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.RowScope.weight$default(r2, r3, r4, r5, r6, r7)
            r7 = 390(0x186, float:5.47E-43)
            r9 = 0
            java.lang.String r1 = "PENDING"
            r2 = r8
            r3 = r10
            r6 = r61
            r8 = r9
            com.nexvo.mods.MainActivityKt.m6605StatCardcf5BqRc(r1, r2, r3, r5, r6, r7, r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            r61.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r26)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r14)
            org.json.JSONObject r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$62(r30)
            java.lang.String r2 = "running"
            r3 = 0
            boolean r1 = r1.optBoolean(r2, r3)
            if (r1 == 0) goto Lbea
            java.lang.String r1 = "RUNNING"
            goto Lbfb
        Lbea:
            org.json.JSONObject r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$62(r30)
            java.lang.String r2 = "busy"
            boolean r1 = r1.optBoolean(r2, r3)
            if (r1 == 0) goto Lbf9
            java.lang.String r1 = "WORKING"
            goto Lbfb
        Lbf9:
            java.lang.String r1 = "IDLE"
        Lbfb:
            org.json.JSONObject r2 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$62(r30)
            java.lang.String r3 = "region"
            java.lang.String r4 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$50(r27)
            java.lang.String r2 = r2.optString(r3, r4)
            org.json.JSONObject r3 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$62(r30)
            java.lang.String r4 = "last_error"
            java.lang.String r5 = ""
            java.lang.String r3 = r3.optString(r4, r5)
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            boolean r4 = kotlin.text.StringsKt.isBlank(r3)
            if (r4 == 0) goto Lc1f
            java.lang.String r3 = "-"
        Lc1f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "STATE: "
            r4.<init>(r5)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.String r4 = "   ·   region "
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "   ·   "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.String r1 = r1.toString()
            long r3 = com.nexvo.mods.MainActivityKt.getMutC()
            r5 = 4622663542519103488(0x4027000000000000, double:11.5)
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r5)
            r24 = 0
            r25 = 131058(0x1fff2, float:1.83651E-40)
            r2 = 0
            r7 = 0
            r8 = 0
            r9 = 0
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
            r22 = r61
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r29)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r2 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r2)
            java.util.List r1 = com.nexvo.mods.MainActivityKt.access$DashboardScreen$lambda$65(r31)
            r3 = -250254183(0xfffffffff1156c99, float:-7.3991285E29)
            r0.startReplaceGroup(r3)
            java.lang.Object r3 = r61.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r3 != r4) goto Lc9f
            com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda4 r3 = new com.nexvo.mods.MainActivityKt$DashboardScreen$3$$ExternalSyntheticLambda4
            r4 = r56
            r3.<init>(r4)
            r0.updateRememberedValue(r3)
        Lc9f:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r61.endReplaceGroup()
            r4 = 48
            com.nexvo.mods.MainActivityKt.TerminalPanel(r1, r3, r0, r4)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r3 = 20
            float r3 = (float) r3
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r3)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r0, r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            r61.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r61)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lcd3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lcd3:
            return
    }
}
