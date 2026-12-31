package androidx.compose.foundation;
/* compiled from: BasicTooltip.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u000f\u001a@\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0015\u001a,\u0010\u0016\u001a\u00020\n*\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\u001c\u0010\u001a\u001a\u00020\n*\u00020\n2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u001b"}, d2 = {"BasicTooltipBox", "", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "tooltip", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "state", "Landroidx/compose/foundation/BasicTooltipState;", "modifier", "Landroidx/compose/ui/Modifier;", "focusable", "", "enableUserInput", "content", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TooltipPopup", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/compose/ui/window/PopupPositionProvider;Landroidx/compose/foundation/BasicTooltipState;Lkotlinx/coroutines/CoroutineScope;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "WrappedAnchor", "(ZLandroidx/compose/foundation/BasicTooltipState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "anchorSemantics", "label", "", "enabled", "handleGestures", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BasicTooltip_androidKt {
    public static final void BasicTooltipBox(androidx.compose.ui.window.PopupPositionProvider r18, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r19, androidx.compose.foundation.BasicTooltipState r20, androidx.compose.ui.Modifier r21, boolean r22, boolean r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r7 = r20
            r8 = r26
            r0 = -868234445(0xffffffffcc3fcb33, float:-5.027758E7)
            r1 = r25
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(BasicTooltipBox)P(4,6,5,3,2,1)75@3416L24,76@3445L451,95@3926L47,95@3902L71:BasicTooltip.android.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r27 & 1
            if (r1 == 0) goto L1b
            r1 = r8 | 6
            r10 = r18
            goto L2d
        L1b:
            r1 = r8 & 6
            r10 = r18
            if (r1 != 0) goto L2c
            boolean r1 = r9.changed(r10)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r8
            goto L2d
        L2c:
            r1 = r8
        L2d:
            r2 = r27 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            r11 = r19
            goto L48
        L36:
            r2 = r8 & 48
            r11 = r19
            if (r2 != 0) goto L48
            boolean r2 = r9.changedInstance(r11)
            if (r2 == 0) goto L45
            r2 = 32
            goto L47
        L45:
            r2 = 16
        L47:
            r1 = r1 | r2
        L48:
            r2 = r27 & 4
            if (r2 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5f
        L4f:
            r2 = r8 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L5f
            boolean r2 = r9.changed(r7)
            if (r2 == 0) goto L5c
            r2 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r2 = 128(0x80, float:1.8E-43)
        L5e:
            r1 = r1 | r2
        L5f:
            r2 = r27 & 8
            if (r2 == 0) goto L66
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L79
        L66:
            r3 = r8 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L79
            r3 = r21
            boolean r4 = r9.changed(r3)
            if (r4 == 0) goto L75
            r4 = 2048(0x800, float:2.87E-42)
            goto L77
        L75:
            r4 = 1024(0x400, float:1.435E-42)
        L77:
            r1 = r1 | r4
            goto L7b
        L79:
            r3 = r21
        L7b:
            r4 = r27 & 16
            if (r4 == 0) goto L82
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L95
        L82:
            r5 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L95
            r5 = r22
            boolean r6 = r9.changed(r5)
            if (r6 == 0) goto L91
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L93
        L91:
            r6 = 8192(0x2000, float:1.148E-41)
        L93:
            r1 = r1 | r6
            goto L97
        L95:
            r5 = r22
        L97:
            r6 = r27 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r6 == 0) goto L9f
            r1 = r1 | r13
            goto Lb1
        L9f:
            r13 = r13 & r8
            if (r13 != 0) goto Lb1
            r13 = r23
            boolean r14 = r9.changed(r13)
            if (r14 == 0) goto Lad
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Laf
        Lad:
            r14 = 65536(0x10000, float:9.1835E-41)
        Laf:
            r1 = r1 | r14
            goto Lb3
        Lb1:
            r13 = r23
        Lb3:
            r14 = r27 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lbb
            r1 = r1 | r15
            goto Lce
        Lbb:
            r14 = r8 & r15
            if (r14 != 0) goto Lce
            r14 = r24
            boolean r15 = r9.changedInstance(r14)
            if (r15 == 0) goto Lca
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Lcc
        Lca:
            r15 = 524288(0x80000, float:7.34684E-40)
        Lcc:
            r1 = r1 | r15
            goto Ld0
        Lce:
            r14 = r24
        Ld0:
            r15 = r1
            r1 = 599187(0x92493, float:8.3964E-40)
            r1 = r1 & r15
            r12 = 599186(0x92492, float:8.39638E-40)
            if (r1 != r12) goto Le8
            boolean r1 = r9.getSkipping()
            if (r1 != 0) goto Le1
            goto Le8
        Le1:
            r9.skipToGroupEnd()
            r4 = r3
            r6 = r13
            goto L2a1
        Le8:
            if (r2 == 0) goto Lf0
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r12 = r1
            goto Lf1
        Lf0:
            r12 = r3
        Lf1:
            r16 = 1
            if (r4 == 0) goto Lf8
            r17 = r16
            goto Lfa
        Lf8:
            r17 = r5
        Lfa:
            if (r6 == 0) goto Lfe
            r13 = r16
        Lfe:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L10a
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.BasicTooltipBox (BasicTooltip.android.kt:74)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r15, r1, r2)
        L10a:
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r1 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            r0 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            java.lang.Object r0 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L137
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r9)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r1 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r1.<init>(r0)
            r9.updateRememberedValue(r1)
            r0 = r1
        L137:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            kotlinx.coroutines.CoroutineScope r2 = r0.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r0 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r1 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            r6 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r6)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r3, r4)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r9, r6)
            androidx.compose.runtime.CompositionLocalMap r4 = r9.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r9, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r8 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r6, r8)
            androidx.compose.runtime.Applier r6 = r9.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L187
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L187:
            r9.startReusableNode()
            boolean r6 = r9.getInserting()
            if (r6 == 0) goto L194
            r9.createNode(r5)
            goto L197
        L194:
            r9.useNode()
        L197:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r1, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L1c7
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L1d5
        L1c7:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r1)
        L1d5:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 136799737(0x82765f9, float:5.0374603E-34)
            java.lang.String r1 = "C87@3729L161:BasicTooltip.android.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            boolean r0 = r20.isVisible()
            if (r0 == 0) goto L226
            r0 = 136814616(0x827a018, float:5.0442924E-34)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = "78@3494L215"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            r0 = r15 & 14
            int r1 = r15 >> 3
            r3 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r3
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            int r1 = r15 << 9
            r3 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r3
            r6 = r0 | r1
            r0 = r18
            r1 = r20
            r3 = r17
            r4 = r19
            r5 = r9
            r8 = 0
            TooltipPopup(r0, r1, r2, r3, r4, r5, r6)
            r9.endReplaceGroup()
            goto L230
        L226:
            r8 = 0
            r0 = 137044295(0x82b2147, float:5.149756E-34)
            r9.startReplaceGroup(r0)
            r9.endReplaceGroup()
        L230:
            int r0 = r15 >> 15
            r0 = r0 & 14
            int r1 = r15 >> 3
            r2 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            int r1 = r15 >> 9
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r5 = r0 | r1
            r6 = 0
            r0 = r13
            r1 = r20
            r2 = r12
            r3 = r24
            r4 = r9
            WrappedAnchor(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r9.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r0 = 740291627(0x2c1ff42b, float:2.27308E-12)
            java.lang.String r1 = "CC(remember):BasicTooltip.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            r0 = r15 & 896(0x380, float:1.256E-42)
            r1 = 256(0x100, float:3.59E-43)
            if (r0 != r1) goto L26e
            goto L270
        L26e:
            r16 = r8
        L270:
            java.lang.Object r0 = r9.rememberedValue()
            if (r16 != 0) goto L27e
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L288
        L27e:
            androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1 r0 = new androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$2$1
            r0.<init>(r7)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r9.updateRememberedValue(r0)
        L288:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            int r1 = r15 >> 6
            r1 = r1 & 14
            androidx.compose.runtime.EffectsKt.DisposableEffect(r7, r0, r9, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L29d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L29d:
            r4 = r12
            r6 = r13
            r5 = r17
        L2a1:
            androidx.compose.runtime.ScopeUpdateScope r12 = r9.endRestartGroup()
            if (r12 == 0) goto L2be
            androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3 r13 = new androidx.compose.foundation.BasicTooltip_androidKt$BasicTooltipBox$3
            r0 = r13
            r1 = r18
            r2 = r19
            r3 = r20
            r7 = r24
            r8 = r26
            r9 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L2be:
            return
    }

    private static final void TooltipPopup(androidx.compose.ui.window.PopupPositionProvider r19, androidx.compose.foundation.BasicTooltipState r20, kotlinx.coroutines.CoroutineScope r21, boolean r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, int r25) {
            r2 = r20
            r3 = r21
            r5 = r23
            r6 = r25
            r0 = -73658727(0xfffffffffb9c0e99, float:-1.6205888E36)
            r1 = r24
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r4 = "C(TooltipPopup)P(2,4,3,1)125@4750L44,128@4883L109,134@5060L203,126@4799L464:BasicTooltip.android.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r4)
            r4 = r6 & 6
            if (r4 != 0) goto L27
            r4 = r19
            boolean r7 = r1.changed(r4)
            if (r7 == 0) goto L24
            r7 = 4
            goto L25
        L24:
            r7 = 2
        L25:
            r7 = r7 | r6
            goto L2a
        L27:
            r4 = r19
            r7 = r6
        L2a:
            r8 = r6 & 48
            r9 = 32
            if (r8 != 0) goto L3b
            boolean r8 = r1.changed(r2)
            if (r8 == 0) goto L38
            r8 = r9
            goto L3a
        L38:
            r8 = 16
        L3a:
            r7 = r7 | r8
        L3b:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L4b
            boolean r8 = r1.changedInstance(r3)
            if (r8 == 0) goto L48
            r8 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r8 = 128(0x80, float:1.8E-43)
        L4a:
            r7 = r7 | r8
        L4b:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L5e
            r8 = r22
            boolean r10 = r1.changed(r8)
            if (r10 == 0) goto L5a
            r10 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r10 = 1024(0x400, float:1.435E-42)
        L5c:
            r7 = r7 | r10
            goto L60
        L5e:
            r8 = r22
        L60:
            r10 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L70
            boolean r10 = r1.changedInstance(r5)
            if (r10 == 0) goto L6d
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L6f
        L6d:
            r10 = 8192(0x2000, float:1.148E-41)
        L6f:
            r7 = r7 | r10
        L70:
            r10 = r7 & 9363(0x2493, float:1.312E-41)
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r10 != r11) goto L82
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto L7d
            goto L82
        L7d:
            r1.skipToGroupEnd()
            goto L103
        L82:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L8e
            r10 = -1
            java.lang.String r11 = "androidx.compose.foundation.TooltipPopup (BasicTooltip.android.kt:124)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r10, r11)
        L8e:
            int r0 = androidx.compose.foundation.R.string.tooltip_description
            r10 = 0
            java.lang.String r0 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r0, r1, r10)
            r11 = -1255640176(0xffffffffb5287390, float:-6.275304E-7)
            java.lang.String r12 = "CC(remember):BasicTooltip.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            r11 = r7 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r11 != r9) goto La3
            r10 = r15
        La3:
            boolean r9 = r1.changedInstance(r3)
            r9 = r9 | r10
            java.lang.Object r10 = r1.rememberedValue()
            if (r9 != 0) goto Lb6
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto Lc1
        Lb6:
            androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1 r9 = new androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$1$1
            r9.<init>(r2, r3)
            r10 = r9
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r1.updateRememberedValue(r10)
        Lc1:
            r9 = r10
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.window.PopupProperties r17 = new androidx.compose.ui.window.PopupProperties
            r16 = 14
            r18 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r10 = r17
            r11 = r22
            r15 = r16
            r16 = r18
            r10.<init>(r11, r12, r13, r14, r15, r16)
            androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2 r10 = new androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$2
            r10.<init>(r0, r5)
            r0 = 54
            r11 = -1147839433(0xffffffffbb955c37, float:-0.004558112)
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r12, r10, r1, r0)
            r10 = r0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r0 = r7 & 14
            r12 = r0 | 3072(0xc00, float:4.305E-42)
            r7 = r19
            r8 = r9
            r9 = r17
            r11 = r1
            androidx.compose.ui.window.AndroidPopup_androidKt.Popup(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L103
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L103:
            androidx.compose.runtime.ScopeUpdateScope r7 = r1.endRestartGroup()
            if (r7 == 0) goto L120
            androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$3 r8 = new androidx.compose.foundation.BasicTooltip_androidKt$TooltipPopup$3
            r0 = r8
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L120:
            return
    }

    private static final void WrappedAnchor(boolean r8, androidx.compose.foundation.BasicTooltipState r9, androidx.compose.ui.Modifier r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 1712976033(0x6619f0a1, float:1.8174022E23)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(WrappedAnchor)P(1,3,2)108@4208L24,109@4258L38,110@4301L171:BasicTooltip.android.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L13
            r1 = r13 | 6
            goto L23
        L13:
            r1 = r13 & 6
            if (r1 != 0) goto L22
            boolean r1 = r12.changed(r8)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r13
            goto L23
        L22:
            r1 = r13
        L23:
            r2 = r14 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r2 = r13 & 48
            if (r2 != 0) goto L3a
            boolean r2 = r12.changed(r9)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r14 & 4
            if (r2 == 0) goto L41
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r3 = r13 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L51
            boolean r3 = r12.changed(r10)
            if (r3 == 0) goto L4e
            r3 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r3 = 128(0x80, float:1.8E-43)
        L50:
            r1 = r1 | r3
        L51:
            r3 = r14 & 8
            if (r3 == 0) goto L58
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L68
        L58:
            r3 = r13 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L68
            boolean r3 = r12.changedInstance(r11)
            if (r3 == 0) goto L65
            r3 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r3 = 1024(0x400, float:1.435E-42)
        L67:
            r1 = r1 | r3
        L68:
            r3 = r1 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r3 != r4) goto L7b
            boolean r3 = r12.getSkipping()
            if (r3 != 0) goto L75
            goto L7b
        L75:
            r12.skipToGroupEnd()
        L78:
            r4 = r10
            goto L1a7
        L7b:
            if (r2 == 0) goto L81
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
        L81:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L8d
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.WrappedAnchor (BasicTooltip.android.kt:107)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L8d:
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r2 = "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            r0 = -954367824(0xffffffffc71d80b0, float:-40320.688)
            java.lang.String r2 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            java.lang.Object r0 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto Lba
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r12)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r2.<init>(r0)
            r12.updateRememberedValue(r2)
            r0 = r2
        Lba:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r0 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            kotlinx.coroutines.CoroutineScope r0 = r0.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            int r2 = androidx.compose.foundation.R.string.tooltip_label
            r3 = 0
            java.lang.String r2 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r2, r12, r3)
            androidx.compose.ui.Modifier r4 = handleGestures(r10, r8, r9)
            androidx.compose.ui.Modifier r0 = anchorSemantics(r4, r2, r8, r9, r0)
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r4 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r4)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r2, r3)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r5 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r4, r5)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r12, r3)
            androidx.compose.runtime.CompositionLocalMap r4 = r12.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r12, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r6, r7)
            androidx.compose.runtime.Applier r6 = r12.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L114
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L114:
            r12.startReusableNode()
            boolean r6 = r12.getInserting()
            if (r6 == 0) goto L121
            r12.createNode(r5)
            goto L124
        L121:
            r12.useNode()
        L124:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L154
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L162
        L154:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L162:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r2)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 1506105755(0x59c5599b, float:6.9436366E15)
            java.lang.String r2 = "C113@4461L9:BasicTooltip.android.kt#71ulvw"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            int r0 = r1 >> 9
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r12, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r12.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L78
        L1a7:
            androidx.compose.runtime.ScopeUpdateScope r10 = r12.endRestartGroup()
            if (r10 == 0) goto L1bd
            androidx.compose.foundation.BasicTooltip_androidKt$WrappedAnchor$2 r12 = new androidx.compose.foundation.BasicTooltip_androidKt$WrappedAnchor$2
            r1 = r12
            r2 = r8
            r3 = r9
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L1bd:
            return
    }

    public static final /* synthetic */ void access$TooltipPopup(androidx.compose.ui.window.PopupPositionProvider r0, androidx.compose.foundation.BasicTooltipState r1, kotlinx.coroutines.CoroutineScope r2, boolean r3, kotlin.jvm.functions.Function2 r4, androidx.compose.runtime.Composer r5, int r6) {
            TooltipPopup(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ void access$WrappedAnchor(boolean r0, androidx.compose.foundation.BasicTooltipState r1, androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function2 r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
            WrappedAnchor(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private static final androidx.compose.ui.Modifier anchorSemantics(androidx.compose.ui.Modifier r0, java.lang.String r1, boolean r2, androidx.compose.foundation.BasicTooltipState r3, kotlinx.coroutines.CoroutineScope r4) {
            if (r2 == 0) goto Le
            androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1 r2 = new androidx.compose.foundation.BasicTooltip_androidKt$anchorSemantics$1
            r2.<init>(r1, r4, r3)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r0, r1, r2)
        Le:
            return r0
    }

    private static final androidx.compose.ui.Modifier handleGestures(androidx.compose.ui.Modifier r1, boolean r2, androidx.compose.foundation.BasicTooltipState r3) {
            if (r2 == 0) goto L19
            androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1 r2 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$1
            r0 = 0
            r2.<init>(r3, r0)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r1, r3, r2)
            androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2 r2 = new androidx.compose.foundation.BasicTooltip_androidKt$handleGestures$2
            r2.<init>(r3, r0)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r1, r3, r2)
        L19:
            return r1
    }
}
