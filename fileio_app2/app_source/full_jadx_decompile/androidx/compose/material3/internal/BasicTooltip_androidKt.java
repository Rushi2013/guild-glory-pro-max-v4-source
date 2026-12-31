package androidx.compose.material3.internal;
/* compiled from: BasicTooltip.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aa\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0011\u0010\u0004\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0002\u0010\u000f\u001a@\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0002\u0010\u0015\u001a,\u0010\u0016\u001a\u00020\n*\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\u001c\u0010\u001a\u001a\u00020\n*\u00020\n2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0002¨\u0006\u001b"}, d2 = {"BasicTooltipBox", "", "positionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "tooltip", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "state", "Landroidx/compose/material3/TooltipState;", "modifier", "Landroidx/compose/ui/Modifier;", "focusable", "", "enableUserInput", "content", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TooltipState;Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TooltipPopup", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/compose/ui/window/PopupPositionProvider;Landroidx/compose/material3/TooltipState;Lkotlinx/coroutines/CoroutineScope;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "WrappedAnchor", "(ZLandroidx/compose/material3/TooltipState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "anchorSemantics", "label", "", "enabled", "handleGestures", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BasicTooltip_androidKt {
    public static final void BasicTooltipBox(androidx.compose.ui.window.PopupPositionProvider r18, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r19, androidx.compose.material3.TooltipState r20, androidx.compose.ui.Modifier r21, boolean r22, boolean r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
            r7 = r20
            r8 = r26
            r0 = -550509567(0xffffffffdf2fe401, float:-1.2674256E19)
            r1 = r25
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(BasicTooltipBox)P(4,6,5,3,2,1)86@3910L24,87@3939L451,106@4420L35,106@4396L59:BasicTooltip.android.kt#mqatfk"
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
            goto L68
        L4f:
            r2 = r8 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L68
            r2 = r8 & 512(0x200, float:7.17E-43)
            if (r2 != 0) goto L5c
            boolean r2 = r9.changed(r7)
            goto L60
        L5c:
            boolean r2 = r9.changedInstance(r7)
        L60:
            if (r2 == 0) goto L65
            r2 = 256(0x100, float:3.59E-43)
            goto L67
        L65:
            r2 = 128(0x80, float:1.8E-43)
        L67:
            r1 = r1 | r2
        L68:
            r2 = r27 & 8
            if (r2 == 0) goto L6f
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r3 = r8 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L82
            r3 = r21
            boolean r4 = r9.changed(r3)
            if (r4 == 0) goto L7e
            r4 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r4 = 1024(0x400, float:1.435E-42)
        L80:
            r1 = r1 | r4
            goto L84
        L82:
            r3 = r21
        L84:
            r4 = r27 & 16
            if (r4 == 0) goto L8b
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r5 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L9e
            r5 = r22
            boolean r6 = r9.changed(r5)
            if (r6 == 0) goto L9a
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r6 = 8192(0x2000, float:1.148E-41)
        L9c:
            r1 = r1 | r6
            goto La0
        L9e:
            r5 = r22
        La0:
            r6 = r27 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r6 == 0) goto La8
            r1 = r1 | r13
            goto Lba
        La8:
            r13 = r13 & r8
            if (r13 != 0) goto Lba
            r13 = r23
            boolean r14 = r9.changed(r13)
            if (r14 == 0) goto Lb6
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r1 = r1 | r14
            goto Lbc
        Lba:
            r13 = r23
        Lbc:
            r14 = r27 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r14 == 0) goto Lc4
            r1 = r1 | r15
            goto Ld7
        Lc4:
            r14 = r8 & r15
            if (r14 != 0) goto Ld7
            r14 = r24
            boolean r15 = r9.changedInstance(r14)
            if (r15 == 0) goto Ld3
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Ld5
        Ld3:
            r15 = 524288(0x80000, float:7.34684E-40)
        Ld5:
            r1 = r1 | r15
            goto Ld9
        Ld7:
            r14 = r24
        Ld9:
            r15 = r1
            r1 = 599187(0x92493, float:8.3964E-40)
            r1 = r1 & r15
            r12 = 599186(0x92492, float:8.39638E-40)
            if (r1 != r12) goto Lf1
            boolean r1 = r9.getSkipping()
            if (r1 != 0) goto Lea
            goto Lf1
        Lea:
            r9.skipToGroupEnd()
            r4 = r3
            r6 = r13
            goto L2ab
        Lf1:
            if (r2 == 0) goto Lf9
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r12 = r1
            goto Lfa
        Lf9:
            r12 = r3
        Lfa:
            r16 = 1
            if (r4 == 0) goto L101
            r17 = r16
            goto L103
        L101:
            r17 = r5
        L103:
            if (r6 == 0) goto L107
            r13 = r16
        L107:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L113
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.android.kt:85)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r15, r1, r2)
        L113:
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r1 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            r0 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r1 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            java.lang.Object r0 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L140
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r9)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r1 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r1.<init>(r0)
            r9.updateRememberedValue(r1)
            r0 = r1
        L140:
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
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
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
            if (r6 != 0) goto L190
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L190:
            r9.startReusableNode()
            boolean r6 = r9.getInserting()
            if (r6 == 0) goto L19d
            r9.createNode(r5)
            goto L1a0
        L19d:
            r9.useNode()
        L1a0:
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
            if (r4 != 0) goto L1d0
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L1de
        L1d0:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r1)
        L1de:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 2072656365(0x7b8a39ed, float:1.4354237E36)
            java.lang.String r1 = "C98@4223L161:BasicTooltip.android.kt#mqatfk"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            r0 = -625876949(0xffffffffdab1e02b, float:-2.5033773E16)
            r9.startReplaceGroup(r0)
            java.lang.String r0 = "89@3988L215"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r0)
            boolean r0 = r20.isVisible()
            if (r0 == 0) goto L22c
            r0 = r15 & 14
            int r1 = r15 >> 3
            r3 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r3
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            int r3 = r15 << 9
            r1 = r1 & r3
            r6 = r0 | r1
            r0 = r18
            r1 = r20
            r3 = r17
            r4 = r19
            r5 = r9
            r8 = 0
            TooltipPopup(r0, r1, r2, r3, r4, r5, r6)
            goto L22d
        L22c:
            r8 = 0
        L22d:
            r9.endReplaceGroup()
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
            r0 = -1907285077(0xffffffff8e5123ab, float:-2.5778412E-30)
            java.lang.String r1 = "CC(remember):BasicTooltip.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            r0 = r15 & 896(0x380, float:1.256E-42)
            r1 = 256(0x100, float:3.59E-43)
            if (r0 == r1) goto L27a
            r0 = r15 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L278
            boolean r0 = r9.changedInstance(r7)
            if (r0 == 0) goto L278
            goto L27a
        L278:
            r16 = r8
        L27a:
            java.lang.Object r0 = r9.rememberedValue()
            if (r16 != 0) goto L288
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L292
        L288:
            androidx.compose.material3.internal.BasicTooltip_androidKt$BasicTooltipBox$2$1 r0 = new androidx.compose.material3.internal.BasicTooltip_androidKt$BasicTooltipBox$2$1
            r0.<init>(r7)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r9.updateRememberedValue(r0)
        L292:
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            int r1 = r15 >> 6
            r1 = r1 & 14
            androidx.compose.runtime.EffectsKt.DisposableEffect(r7, r0, r9, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L2a7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2a7:
            r4 = r12
            r6 = r13
            r5 = r17
        L2ab:
            androidx.compose.runtime.ScopeUpdateScope r12 = r9.endRestartGroup()
            if (r12 == 0) goto L2c8
            androidx.compose.material3.internal.BasicTooltip_androidKt$BasicTooltipBox$3 r13 = new androidx.compose.material3.internal.BasicTooltip_androidKt$BasicTooltipBox$3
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
        L2c8:
            return
    }

    private static final void TooltipPopup(androidx.compose.ui.window.PopupPositionProvider r19, androidx.compose.material3.TooltipState r20, kotlinx.coroutines.CoroutineScope r21, boolean r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, int r25) {
            r2 = r20
            r3 = r21
            r5 = r23
            r6 = r25
            r0 = -273292979(0xffffffffefb5e14d, float:-1.1257832E29)
            r1 = r24
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r4 = "C(TooltipPopup)P(2,4,3,1)136@5181L44,139@5314L109,145@5491L251,137@5230L512:BasicTooltip.android.kt#mqatfk"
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
            if (r8 != 0) goto L44
            r8 = r6 & 64
            if (r8 != 0) goto L39
            boolean r8 = r1.changed(r2)
            goto L3d
        L39:
            boolean r8 = r1.changedInstance(r2)
        L3d:
            if (r8 == 0) goto L41
            r8 = r9
            goto L43
        L41:
            r8 = 16
        L43:
            r7 = r7 | r8
        L44:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L54
            boolean r8 = r1.changedInstance(r3)
            if (r8 == 0) goto L51
            r8 = 256(0x100, float:3.59E-43)
            goto L53
        L51:
            r8 = 128(0x80, float:1.8E-43)
        L53:
            r7 = r7 | r8
        L54:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L67
            r8 = r22
            boolean r10 = r1.changed(r8)
            if (r10 == 0) goto L63
            r10 = 2048(0x800, float:2.87E-42)
            goto L65
        L63:
            r10 = 1024(0x400, float:1.435E-42)
        L65:
            r7 = r7 | r10
            goto L69
        L67:
            r8 = r22
        L69:
            r10 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L79
            boolean r10 = r1.changedInstance(r5)
            if (r10 == 0) goto L76
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L78
        L76:
            r10 = 8192(0x2000, float:1.148E-41)
        L78:
            r7 = r7 | r10
        L79:
            r10 = r7 & 9363(0x2493, float:1.312E-41)
            r11 = 9362(0x2492, float:1.3119E-41)
            if (r10 != r11) goto L8b
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto L86
            goto L8b
        L86:
            r1.skipToGroupEnd()
            goto L116
        L8b:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L97
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.internal.TooltipPopup (BasicTooltip.android.kt:135)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r10, r11)
        L97:
            int r0 = androidx.compose.foundation.R.string.tooltip_description
            r10 = 0
            java.lang.String r0 = androidx.compose.ui.res.StringResources_androidKt.stringResource(r0, r1, r10)
            r11 = 162917156(0x9b5eb24, float:4.379529E-33)
            java.lang.String r12 = "CC(remember):BasicTooltip.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            r11 = r7 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r11 == r9) goto Lb5
            r9 = r7 & 64
            if (r9 == 0) goto Lb6
            boolean r9 = r1.changedInstance(r2)
            if (r9 == 0) goto Lb6
        Lb5:
            r10 = r15
        Lb6:
            boolean r9 = r1.changedInstance(r3)
            r9 = r9 | r10
            java.lang.Object r10 = r1.rememberedValue()
            if (r9 != 0) goto Lc9
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto Ld4
        Lc9:
            androidx.compose.material3.internal.BasicTooltip_androidKt$TooltipPopup$1$1 r9 = new androidx.compose.material3.internal.BasicTooltip_androidKt$TooltipPopup$1$1
            r9.<init>(r2, r3)
            r10 = r9
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            r1.updateRememberedValue(r10)
        Ld4:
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
            androidx.compose.material3.internal.BasicTooltip_androidKt$TooltipPopup$2 r10 = new androidx.compose.material3.internal.BasicTooltip_androidKt$TooltipPopup$2
            r10.<init>(r0, r5)
            r0 = 54
            r11 = 610617071(0x246546ef, float:4.9716543E-17)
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
            if (r0 == 0) goto L116
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L116:
            androidx.compose.runtime.ScopeUpdateScope r7 = r1.endRestartGroup()
            if (r7 == 0) goto L133
            androidx.compose.material3.internal.BasicTooltip_androidKt$TooltipPopup$3 r8 = new androidx.compose.material3.internal.BasicTooltip_androidKt$TooltipPopup$3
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
        L133:
            return
    }

    private static final void WrappedAnchor(boolean r8, androidx.compose.material3.TooltipState r9, androidx.compose.ui.Modifier r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 1848240995(0x6e29eb63, float:1.3146883E28)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(WrappedAnchor)P(1,3,2)116@4644L24,117@4694L38,118@4737L212:BasicTooltip.android.kt#mqatfk"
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
            goto L43
        L2a:
            r2 = r13 & 48
            if (r2 != 0) goto L43
            r2 = r13 & 64
            if (r2 != 0) goto L37
            boolean r2 = r12.changed(r9)
            goto L3b
        L37:
            boolean r2 = r12.changedInstance(r9)
        L3b:
            if (r2 == 0) goto L40
            r2 = 32
            goto L42
        L40:
            r2 = 16
        L42:
            r1 = r1 | r2
        L43:
            r2 = r14 & 4
            if (r2 == 0) goto L4a
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5a
        L4a:
            r3 = r13 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L5a
            boolean r3 = r12.changed(r10)
            if (r3 == 0) goto L57
            r3 = 256(0x100, float:3.59E-43)
            goto L59
        L57:
            r3 = 128(0x80, float:1.8E-43)
        L59:
            r1 = r1 | r3
        L5a:
            r3 = r14 & 8
            if (r3 == 0) goto L61
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L71
        L61:
            r3 = r13 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L71
            boolean r3 = r12.changedInstance(r11)
            if (r3 == 0) goto L6e
            r3 = 2048(0x800, float:2.87E-42)
            goto L70
        L6e:
            r3 = 1024(0x400, float:1.435E-42)
        L70:
            r1 = r1 | r3
        L71:
            r3 = r1 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r3 != r4) goto L84
            boolean r3 = r12.getSkipping()
            if (r3 != 0) goto L7e
            goto L84
        L7e:
            r12.skipToGroupEnd()
        L81:
            r4 = r10
            goto L1b0
        L84:
            if (r2 == 0) goto L8a
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
        L8a:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L96
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.android.kt:115)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L96:
            r0 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r2 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            r0 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r2 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            java.lang.Object r0 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto Lc3
            kotlin.coroutines.EmptyCoroutineContext r0 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r0 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r0, r12)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r2 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r2.<init>(r0)
            r12.updateRememberedValue(r2)
            r0 = r2
        Lc3:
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
            java.lang.String r5 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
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
            if (r6 != 0) goto L11d
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L11d:
            r12.startReusableNode()
            boolean r6 = r12.getInserting()
            if (r6 == 0) goto L12a
            r12.createNode(r5)
            goto L12d
        L12a:
            r12.useNode()
        L12d:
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
            if (r4 != 0) goto L15d
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L16b
        L15d:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L16b:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r2)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 400210223(0x17dab92f, float:1.4134667E-24)
            java.lang.String r2 = "C124@4934L9:BasicTooltip.android.kt#mqatfk"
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
            if (r0 == 0) goto L81
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L81
        L1b0:
            androidx.compose.runtime.ScopeUpdateScope r10 = r12.endRestartGroup()
            if (r10 == 0) goto L1c6
            androidx.compose.material3.internal.BasicTooltip_androidKt$WrappedAnchor$2 r12 = new androidx.compose.material3.internal.BasicTooltip_androidKt$WrappedAnchor$2
            r1 = r12
            r2 = r8
            r3 = r9
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L1c6:
            return
    }

    public static final /* synthetic */ void access$TooltipPopup(androidx.compose.ui.window.PopupPositionProvider r0, androidx.compose.material3.TooltipState r1, kotlinx.coroutines.CoroutineScope r2, boolean r3, kotlin.jvm.functions.Function2 r4, androidx.compose.runtime.Composer r5, int r6) {
            TooltipPopup(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ void access$WrappedAnchor(boolean r0, androidx.compose.material3.TooltipState r1, androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function2 r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
            WrappedAnchor(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private static final androidx.compose.ui.Modifier anchorSemantics(androidx.compose.ui.Modifier r0, java.lang.String r1, boolean r2, androidx.compose.material3.TooltipState r3, kotlinx.coroutines.CoroutineScope r4) {
            if (r2 == 0) goto Le
            androidx.compose.material3.internal.BasicTooltip_androidKt$anchorSemantics$1 r2 = new androidx.compose.material3.internal.BasicTooltip_androidKt$anchorSemantics$1
            r2.<init>(r1, r4, r3)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r0, r1, r2)
        Le:
            return r0
    }

    private static final androidx.compose.ui.Modifier handleGestures(androidx.compose.ui.Modifier r1, boolean r2, androidx.compose.material3.TooltipState r3) {
            if (r2 == 0) goto L19
            androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1 r2 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$1
            r0 = 0
            r2.<init>(r3, r0)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r1, r3, r2)
            androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2 r2 = new androidx.compose.material3.internal.BasicTooltip_androidKt$handleGestures$2
            r2.<init>(r3, r0)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r1, r3, r2)
        L19:
            return r1
    }
}
