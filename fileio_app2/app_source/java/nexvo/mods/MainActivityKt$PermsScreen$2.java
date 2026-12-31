package com.nexvo.mods;
/* compiled from: MainActivity.kt */
@kotlin.Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class MainActivityKt$PermsScreen$2 implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $batteryOk$delegate;
    final /* synthetic */ android.content.Context $ctx;
    final /* synthetic */ androidx.activity.compose.ManagedActivityResultLauncher<java.lang.String, java.lang.Boolean> $notifLauncher;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $notifOk$delegate;
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onDone;
    final /* synthetic */ androidx.compose.runtime.MutableState<java.lang.Boolean> $overlayOk$delegate;

    /* renamed from: $r8$lambda$4-Z9amEHHk2Js4ujr6a3BWis00Q  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6612$r8$lambda$4Z9amEHHk2Js4ujr6a3BWis00Q(android.content.Context r0) {
            kotlin.Unit r0 = invoke$lambda$8$lambda$1$lambda$0(r0)
            return r0
    }

    /* renamed from: $r8$lambda$M4IynHO_7os-uT5X5odiiprkKiA  reason: not valid java name */
    public static /* synthetic */ kotlin.Unit m6613$r8$lambda$M4IynHO_7osuT5X5odiiprkKiA(kotlin.jvm.functions.Function0 r0) {
            kotlin.Unit r0 = invoke$lambda$8$lambda$7$lambda$6(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$lPvXGisz5OXg6y1bCtAp_N_kFsc(androidx.activity.compose.ManagedActivityResultLauncher r0, androidx.compose.runtime.MutableState r1) {
            kotlin.Unit r0 = invoke$lambda$8$lambda$5$lambda$4(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit $r8$lambda$rxJwNW2xfQQKsWwIvUhZQBSxwnc(android.content.Context r0) {
            kotlin.Unit r0 = invoke$lambda$8$lambda$3$lambda$2(r0)
            return r0
    }

    MainActivityKt$PermsScreen$2(android.content.Context r1, androidx.activity.compose.ManagedActivityResultLauncher<java.lang.String, java.lang.Boolean> r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3, androidx.compose.runtime.MutableState<java.lang.Boolean> r4, androidx.compose.runtime.MutableState<java.lang.Boolean> r5, androidx.compose.runtime.MutableState<java.lang.Boolean> r6) {
            r0 = this;
            r0.$ctx = r1
            r0.$notifLauncher = r2
            r0.$onDone = r3
            r0.$batteryOk$delegate = r4
            r0.$overlayOk$delegate = r5
            r0.$notifOk$delegate = r6
            r0.<init>()
            return
    }

    private static final kotlin.Unit invoke$lambda$8$lambda$1$lambda$0(android.content.Context r5) {
            java.lang.String r0 = "package:"
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> L21
            java.lang.String r2 = "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS"
            java.lang.String r3 = r5.getPackageName()     // Catch: java.lang.Exception -> L21
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L21
            r4.<init>(r0)     // Catch: java.lang.Exception -> L21
            java.lang.StringBuilder r0 = r4.append(r3)     // Catch: java.lang.Exception -> L21
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L21
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L21
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L21
            r5.startActivity(r1)     // Catch: java.lang.Exception -> L21
        L21:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    private static final kotlin.Unit invoke$lambda$8$lambda$3$lambda$2(android.content.Context r5) {
            java.lang.String r0 = "package:"
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> L21
            java.lang.String r2 = "android.settings.action.MANAGE_OVERLAY_PERMISSION"
            java.lang.String r3 = r5.getPackageName()     // Catch: java.lang.Exception -> L21
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L21
            r4.<init>(r0)     // Catch: java.lang.Exception -> L21
            java.lang.StringBuilder r0 = r4.append(r3)     // Catch: java.lang.Exception -> L21
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L21
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Exception -> L21
            r1.<init>(r2, r0)     // Catch: java.lang.Exception -> L21
            r5.startActivity(r1)     // Catch: java.lang.Exception -> L21
        L21:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    private static final kotlin.Unit invoke$lambda$8$lambda$5$lambda$4(androidx.activity.compose.ManagedActivityResultLauncher r2, androidx.compose.runtime.MutableState r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Lc
            java.lang.String r3 = "android.permission.POST_NOTIFICATIONS"
            r2.launch(r3)
            goto L10
        Lc:
            r2 = 1
            com.nexvo.mods.MainActivityKt.access$PermsScreen$lambda$35(r3, r2)
        L10:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    private static final kotlin.Unit invoke$lambda$8$lambda$7$lambda$6(kotlin.jvm.functions.Function0 r0) {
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

    public final void invoke(androidx.compose.runtime.Composer r36, int r37) {
            r35 = this;
            r0 = r35
            r14 = r36
            r1 = r37
            r2 = r1 & 3
            r15 = 2
            if (r2 != r15) goto L17
            boolean r2 = r36.getSkipping()
            if (r2 != 0) goto L12
            goto L17
        L12:
            r36.skipToGroupEnd()
            goto L318
        L17:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L26
            r2 = -1
            java.lang.String r3 = "com.nexvo.mods.PermsScreen.<anonymous> (MainActivity.kt:398)"
            r4 = -1902049558(0xffffffff8ea106ea, float:-3.9696222E-30)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L26:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r12 = 0
            r10 = 1
            r11 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxSize$default(r1, r12, r10, r11)
            r2 = 22
            float r9 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            androidx.compose.ui.Modifier r16 = androidx.compose.foundation.layout.PaddingKt.m681padding3ABfNKs(r1, r2)
            r8 = 0
            androidx.compose.foundation.ScrollState r17 = androidx.compose.foundation.ScrollKt.rememberScrollState(r8, r14, r8, r10)
            r21 = 14
            r22 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.ScrollKt.verticalScroll$default(r16, r17, r18, r19, r20, r21, r22)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r2 = r2.getCenterHorizontally()
            android.content.Context r7 = r0.$ctx
            androidx.activity.compose.ManagedActivityResultLauncher<java.lang.String, java.lang.Boolean> r13 = r0.$notifLauncher
            kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r0.$onDone
            androidx.compose.runtime.MutableState<java.lang.Boolean> r5 = r0.$batteryOk$delegate
            androidx.compose.runtime.MutableState<java.lang.Boolean> r4 = r0.$overlayOk$delegate
            androidx.compose.runtime.MutableState<java.lang.Boolean> r3 = r0.$notifOk$delegate
            r10 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r11 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r10, r11)
            androidx.compose.foundation.layout.Arrangement r10 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r10 = r10.getTop()
            r11 = 48
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r10, r2, r14, r11)
            r10 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r11 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r10, r11)
            int r10 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r14, r8)
            androidx.compose.runtime.CompositionLocalMap r11 = r36.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r14, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r17 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r17.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r12, r15)
            androidx.compose.runtime.Applier r12 = r36.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto La2
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        La2:
            r36.startReusableNode()
            boolean r12 = r36.getInserting()
            if (r12 == 0) goto Laf
            r14.createNode(r8)
            goto Lb2
        Laf:
            r36.useNode()
        Lb2:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r36)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r2, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r11, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r11 = r8.getInserting()
            if (r11 != 0) goto Le2
            java.lang.Object r11 = r8.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r12)
            if (r11 != 0) goto Lf0
        Le2:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r8.updateRememberedValue(r11)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r8.apply(r10, r2)
        Lf0:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r1, r2)
            r1 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r2 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r1, r2)
            androidx.compose.foundation.layout.ColumnScopeInstance r1 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r1 = (androidx.compose.foundation.layout.ColumnScope) r1
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 30
            float r15 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r15)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r12 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r14, r12)
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r8 = r1.getBlack()
            r10 = 438(0x1b6, float:6.14E-43)
            r11 = 0
            java.lang.String r1 = "PERMISSIONS"
            r2 = 26
            r26 = r3
            r3 = r8
            r27 = r4
            r4 = r36
            r28 = r5
            r5 = r10
            r10 = r6
            r6 = r11
            com.nexvo.mods.MainActivityKt.TextGradient(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = (float) r12
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r14, r12)
            long r3 = com.nexvo.mods.MainActivityKt.getMutC()
            r1 = 13
            long r5 = androidx.compose.ui.unit.TextUnitKt.getSp(r1)
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6188getCentere0LSkKk()
            androidx.compose.ui.text.style.TextAlign r1 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
            r11 = r13
            r13 = r1
            r24 = 0
            r25 = 130546(0x1fdf2, float:1.82934E-40)
            java.lang.String r1 = "ऐप को सही से चलाने के लिए ये 3 चीज़ें allow करो"
            r2 = 0
            r8 = 0
            r29 = r7
            r7 = r8
            r30 = 0
            r18 = 0
            r31 = r9
            r9 = r18
            r20 = 0
            r33 = r10
            r32 = r11
            r10 = r20
            r16 = 0
            r12 = r16
            r16 = 0
            r34 = r15
            r14 = r16
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 3462(0xd86, float:4.851E-42)
            r22 = r36
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r31)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            r9 = r36
            r10 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            boolean r3 = com.nexvo.mods.MainActivityKt.access$PermsScreen$lambda$28(r28)
            r1 = -998888480(0xffffffffc4762be0, float:-984.68555)
            r9.startReplaceGroup(r1)
            r7 = r29
            boolean r1 = r9.changedInstance(r7)
            java.lang.Object r2 = r36.rememberedValue()
            if (r1 != 0) goto L1c3
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L1cb
        L1c3:
            com.nexvo.mods.MainActivityKt$PermsScreen$2$$ExternalSyntheticLambda0 r2 = new com.nexvo.mods.MainActivityKt$PermsScreen$2$$ExternalSyntheticLambda0
            r2.<init>(r7)
            r9.updateRememberedValue(r2)
        L1cb:
            r4 = r2
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r36.endReplaceGroup()
            r6 = 54
            java.lang.String r1 = "Background / Battery"
            java.lang.String r2 = "ऐप background में चलता रहे"
            r5 = r36
            com.nexvo.mods.MainActivityKt.PermCard(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 12
            float r8 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            boolean r3 = com.nexvo.mods.MainActivityKt.access$PermsScreen$lambda$31(r27)
            r1 = -998872299(0xffffffffc4766b15, float:-985.67316)
            r9.startReplaceGroup(r1)
            boolean r1 = r9.changedInstance(r7)
            java.lang.Object r2 = r36.rememberedValue()
            if (r1 != 0) goto L20a
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L212
        L20a:
            com.nexvo.mods.MainActivityKt$PermsScreen$2$$ExternalSyntheticLambda1 r2 = new com.nexvo.mods.MainActivityKt$PermsScreen$2$$ExternalSyntheticLambda1
            r2.<init>(r7)
            r9.updateRememberedValue(r2)
        L212:
            r4 = r2
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r36.endReplaceGroup()
            r6 = 54
            java.lang.String r1 = "Display Over Other Apps"
            java.lang.String r2 = "Floating Logo दिखेगा"
            r5 = r36
            com.nexvo.mods.MainActivityKt.PermCard(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            boolean r3 = com.nexvo.mods.MainActivityKt.access$PermsScreen$lambda$34(r26)
            r1 = -998856885(0xffffffffc476a74b, float:-986.61395)
            r9.startReplaceGroup(r1)
            r1 = r32
            boolean r2 = r9.changedInstance(r1)
            java.lang.Object r4 = r36.rememberedValue()
            if (r2 != 0) goto L250
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L25a
        L250:
            com.nexvo.mods.MainActivityKt$PermsScreen$2$$ExternalSyntheticLambda2 r4 = new com.nexvo.mods.MainActivityKt$PermsScreen$2$$ExternalSyntheticLambda2
            r2 = r26
            r4.<init>(r1, r2)
            r9.updateRememberedValue(r4)
        L25a:
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r36.endReplaceGroup()
            r6 = 54
            java.lang.String r1 = "Notifications"
            java.lang.String r2 = "Status notification"
            r5 = r36
            com.nexvo.mods.MainActivityKt.PermCard(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 26
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 0
            r3 = 0
            r4 = 1
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r3, r4, r2)
            boolean r1 = com.nexvo.mods.MainActivityKt.access$PermsScreen$lambda$28(r28)
            if (r1 == 0) goto L295
            boolean r1 = com.nexvo.mods.MainActivityKt.access$PermsScreen$lambda$31(r27)
            if (r1 == 0) goto L295
            r3 = r4
            goto L297
        L295:
            r3 = r30
        L297:
            androidx.compose.ui.graphics.Brush$Companion r11 = androidx.compose.ui.graphics.Brush.Companion
            r1 = 2
            androidx.compose.ui.graphics.Color[] r1 = new androidx.compose.ui.graphics.Color[r1]
            long r5 = com.nexvo.mods.MainActivityKt.getGreenC()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            r1[r30] = r5
            long r5 = com.nexvo.mods.MainActivityKt.getCyanC()
            androidx.compose.ui.graphics.Color r5 = androidx.compose.ui.graphics.Color.m3830boximpl(r5)
            r1[r4] = r5
            java.util.List r12 = kotlin.collections.CollectionsKt.listOf(r1)
            r16 = 14
            r17 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            androidx.compose.ui.graphics.Brush r4 = androidx.compose.ui.graphics.Brush.Companion.m3789horizontalGradient8A3gB4$default(r11, r12, r13, r14, r15, r16, r17)
            r1 = -998839427(0xffffffffc476eb7d, float:-987.6795)
            r9.startReplaceGroup(r1)
            r1 = r33
            boolean r5 = r9.changed(r1)
            java.lang.Object r6 = r36.rememberedValue()
            if (r5 != 0) goto L2d9
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L2e1
        L2d9:
            com.nexvo.mods.MainActivityKt$PermsScreen$2$$ExternalSyntheticLambda3 r6 = new com.nexvo.mods.MainActivityKt$PermsScreen$2$$ExternalSyntheticLambda3
            r6.<init>(r1)
            r9.updateRememberedValue(r6)
        L2e1:
            r5 = r6
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r36.endReplaceGroup()
            r7 = 3126(0xc36, float:4.38E-42)
            r8 = 0
            java.lang.String r1 = "CONTINUE"
            r6 = r36
            com.nexvo.mods.MainActivityKt.NexvoButton(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r34)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m712height3ABfNKs(r1, r2)
            androidx.compose.foundation.layout.SpacerKt.Spacer(r1, r9, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r36)
            r36.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r36)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L318
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L318:
            return
    }
}
