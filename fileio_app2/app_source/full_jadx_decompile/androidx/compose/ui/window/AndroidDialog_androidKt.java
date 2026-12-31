package androidx.compose.ui.window;
/* compiled from: AndroidDialog.android.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0002\u0010\b\u001a*\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0007H\u0003¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\u0015\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0007X\u008a\u0084\u0002"}, d2 = {"Dialog", "", "onDismissRequest", "Lkotlin/Function0;", "properties", "Landroidx/compose/ui/window/DialogProperties;", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/DialogProperties;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DialogLayout", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ui_release", "currentContent"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidDialog_androidKt {
    public static final void Dialog(kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.ui.window.DialogProperties r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r7 = r23
            r8 = r25
            r9 = r27
            r0 = -2032877254(0xffffffff86d4c13a, float:-8.002946E-35)
            r1 = r26
            androidx.compose.runtime.Composer r6 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(Dialog)P(1,2)167@7096L7,168@7135L7,169@7190L7,170@7220L28,171@7275L29,172@7324L38,173@7380L616,194@8027L129,194@8002L154,203@8173L182,203@8162L193:AndroidDialog.android.kt#2oxthz"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r28 & 1
            if (r1 == 0) goto L1b
            r1 = r9 | 6
            goto L2b
        L1b:
            r1 = r9 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r6.changedInstance(r7)
            if (r1 == 0) goto L27
            r1 = 4
            goto L28
        L27:
            r1 = 2
        L28:
            r1 = r1 | r9
            goto L2b
        L2a:
            r1 = r9
        L2b:
            r2 = r28 & 2
            r4 = 32
            if (r2 == 0) goto L34
            r1 = r1 | 48
            goto L46
        L34:
            r3 = r9 & 48
            if (r3 != 0) goto L46
            r3 = r24
            boolean r10 = r6.changed(r3)
            if (r10 == 0) goto L42
            r10 = r4
            goto L44
        L42:
            r10 = 16
        L44:
            r1 = r1 | r10
            goto L48
        L46:
            r3 = r24
        L48:
            r10 = r28 & 4
            if (r10 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5f
        L4f:
            r10 = r9 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L5f
            boolean r10 = r6.changedInstance(r8)
            if (r10 == 0) goto L5c
            r10 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r10 = 128(0x80, float:1.8E-43)
        L5e:
            r1 = r1 | r10
        L5f:
            r10 = r1 & 147(0x93, float:2.06E-43)
            r11 = 146(0x92, float:2.05E-43)
            if (r10 != r11) goto L73
            boolean r10 = r6.getSkipping()
            if (r10 != 0) goto L6c
            goto L73
        L6c:
            r6.skipToGroupEnd()
            r2 = r3
            r11 = r6
            goto L1d5
        L73:
            if (r2 == 0) goto L82
            androidx.compose.ui.window.DialogProperties r2 = new androidx.compose.ui.window.DialogProperties
            r15 = 7
            r16 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r11 = r2
            r11.<init>(r12, r13, r14, r15, r16)
            r3 = r2
        L82:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L8e
            r2 = -1
            java.lang.String r10 = "androidx.compose.ui.window.Dialog (AndroidDialog.android.kt:166)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r10)
        L8e:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r10 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r2, r10)
            java.lang.Object r0 = r6.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            android.view.View r0 = (android.view.View) r0
            androidx.compose.runtime.ProvidableCompositionLocal r11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r11 = (androidx.compose.runtime.CompositionLocal) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r2, r10)
            java.lang.Object r11 = r6.consume(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r15 = r11
            androidx.compose.ui.unit.Density r15 = (androidx.compose.ui.unit.Density) r15
            androidx.compose.runtime.ProvidableCompositionLocal r11 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r11 = (androidx.compose.runtime.CompositionLocal) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r2, r10)
            java.lang.Object r2 = r6.consume(r11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.ui.unit.LayoutDirection r2 = (androidx.compose.ui.unit.LayoutDirection) r2
            r14 = 0
            androidx.compose.runtime.CompositionContext r13 = androidx.compose.runtime.ComposablesKt.rememberCompositionContext(r6, r14)
            int r10 = r1 >> 6
            r10 = r10 & 14
            androidx.compose.runtime.State r12 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r8, r6, r10)
            java.lang.Object[] r10 = new java.lang.Object[r14]
            androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialogId$1 r11 = androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialogId$1.INSTANCE
            r16 = r11
            kotlin.jvm.functions.Function0 r16 = (kotlin.jvm.functions.Function0) r16
            r17 = 3072(0xc00, float:4.305E-42)
            r18 = 6
            r11 = 0
            r19 = 0
            r20 = r12
            r12 = r19
            r21 = r13
            r13 = r16
            r14 = r6
            r5 = r15
            r15 = r17
            r16 = r18
            java.lang.Object r10 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r10, r11, r12, r13, r14, r15, r16)
            java.util.UUID r10 = (java.util.UUID) r10
            r11 = -464840651(0xffffffffe44b1835, float:-1.4985733E22)
            java.lang.String r12 = "CC(remember):AndroidDialog.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r11, r12)
            boolean r11 = r6.changed(r0)
            boolean r13 = r6.changed(r5)
            r11 = r11 | r13
            java.lang.Object r13 = r6.rememberedValue()
            r14 = 1
            if (r11 != 0) goto L122
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r13 != r11) goto L11b
            goto L122
        L11b:
            r15 = r1
            r24 = r2
            r22 = r3
            r11 = r6
            goto L150
        L122:
            androidx.compose.ui.window.DialogWrapper r13 = new androidx.compose.ui.window.DialogWrapper
            r11 = r0
            r0 = r13
            r15 = r1
            r1 = r23
            r24 = r2
            r2 = r3
            r22 = r3
            r3 = r11
            r11 = r4
            r4 = r24
            r11 = 4
            r11 = r6
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1 r0 = new androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$dialog$1$1$1
            r1 = r20
            r0.<init>(r1)
            r1 = 488261145(0x1d1a4619, float:2.041797E-21)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r1, r14, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r21
            r13.setContent(r1, r0)
            r11.updateRememberedValue(r13)
        L150:
            androidx.compose.ui.window.DialogWrapper r13 = (androidx.compose.ui.window.DialogWrapper) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = -464820434(0xffffffffe44b672e, float:-1.5008496E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r0, r12)
            boolean r0 = r11.changedInstance(r13)
            java.lang.Object r1 = r11.rememberedValue()
            if (r0 != 0) goto L16d
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L178
        L16d:
            androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1 r0 = new androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$1$1
            r0.<init>(r13)
            r1 = r0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r11.updateRememberedValue(r1)
        L178:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r0 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r13, r1, r11, r0)
            r1 = -464815709(0xffffffffe44b79a3, float:-1.5013816E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r12)
            boolean r1 = r11.changedInstance(r13)
            r2 = r15 & 14
            r3 = 4
            if (r2 != r3) goto L192
            r2 = r14
            goto L193
        L192:
            r2 = r0
        L193:
            r1 = r1 | r2
            r2 = r15 & 112(0x70, float:1.57E-43)
            r3 = 32
            if (r2 != r3) goto L19b
            goto L19c
        L19b:
            r14 = r0
        L19c:
            r1 = r1 | r14
            r2 = r24
            boolean r3 = r11.changed(r2)
            r1 = r1 | r3
            java.lang.Object r3 = r11.rememberedValue()
            if (r1 != 0) goto L1b7
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L1b3
            goto L1b7
        L1b3:
            r1 = r3
            r3 = r22
            goto L1c3
        L1b7:
            androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1 r1 = new androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$2$1
            r3 = r22
            r1.<init>(r13, r7, r3, r2)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r11.updateRememberedValue(r1)
        L1c3:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.EffectsKt.SideEffect(r1, r11, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1d4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1d4:
            r2 = r3
        L1d5:
            androidx.compose.runtime.ScopeUpdateScope r6 = r11.endRestartGroup()
            if (r6 == 0) goto L1ee
            androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3 r10 = new androidx.compose.ui.window.AndroidDialog_androidKt$Dialog$3
            r0 = r10
            r1 = r23
            r3 = r25
            r4 = r27
            r5 = r28
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r6.updateScope(r10)
        L1ee:
            return
    }

    private static final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> Dialog$lambda$0(androidx.compose.runtime.State<? extends kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit>> r0) {
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            return r0
    }

    private static final void DialogLayout(androidx.compose.ui.Modifier r8, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = -1177876616(0xffffffffb9cb0778, float:-3.8724742E-4)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(DialogLayout)P(1)465@18400L455:AndroidDialog.android.kt#2oxthz"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L13
            r2 = r11 | 6
            goto L23
        L13:
            r2 = r11 & 6
            if (r2 != 0) goto L22
            boolean r2 = r10.changed(r8)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r11
            goto L23
        L22:
            r2 = r11
        L23:
            r3 = r12 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r3 = r11 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r10.changedInstance(r9)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r2 = r2 | r3
        L3a:
            r3 = r2 & 19
            r4 = 18
            if (r3 != r4) goto L4c
            boolean r3 = r10.getSkipping()
            if (r3 != 0) goto L47
            goto L4c
        L47:
            r10.skipToGroupEnd()
            goto L115
        L4c:
            if (r1 == 0) goto L52
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L52:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5e
            r1 = -1
            java.lang.String r3 = "androidx.compose.ui.window.DialogLayout (AndroidDialog.android.kt:464)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L5e:
            androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$1 r0 = androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$1.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            int r1 = r2 >> 3
            r1 = r1 & 14
            r1 = r1 | 384(0x180, float:5.38E-43)
            int r2 = r2 << 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r3)
            r2 = 0
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r10, r2)
            androidx.compose.runtime.CompositionLocalMap r3 = r10.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r10, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            int r1 = r1 << 6
            r1 = r1 & 896(0x380, float:1.256E-42)
            r1 = r1 | 6
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r6, r7)
            androidx.compose.runtime.Applier r6 = r10.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto La1
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        La1:
            r10.startReusableNode()
            boolean r6 = r10.getInserting()
            if (r6 == 0) goto Lae
            r10.createNode(r5)
            goto Lb1
        Lae:
            r10.useNode()
        Lb1:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetCompositeKeyHash()
            boolean r3 = r5.getInserting()
            if (r3 != 0) goto Le1
            java.lang.Object r3 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 != 0) goto Lef
        Le1:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r5.updateRememberedValue(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5.apply(r2, r0)
        Lef:
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r0)
            int r0 = r1 >> 6
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r9.invoke(r10, r0)
            r10.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L115
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L115:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto L125
            androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$2 r0 = new androidx.compose.ui.window.AndroidDialog_androidKt$DialogLayout$2
            r0.<init>(r8, r9, r11, r12)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r10.updateScope(r0)
        L125:
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$Dialog$lambda$0(androidx.compose.runtime.State r0) {
            kotlin.jvm.functions.Function2 r0 = Dialog$lambda$0(r0)
            return r0
    }

    public static final /* synthetic */ void access$DialogLayout(androidx.compose.ui.Modifier r0, kotlin.jvm.functions.Function2 r1, androidx.compose.runtime.Composer r2, int r3, int r4) {
            DialogLayout(r0, r1, r2, r3, r4)
            return
    }
}
