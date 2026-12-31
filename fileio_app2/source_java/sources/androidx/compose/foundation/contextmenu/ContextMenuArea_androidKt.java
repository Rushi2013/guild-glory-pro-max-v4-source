package androidx.compose.foundation.contextmenu;
/* compiled from: ContextMenuArea.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aF\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u000bH\u0001¢\u0006\u0002\u0010\f\u001ac\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0011H\u0001¢\u0006\u0002\u0010\u0012¨\u0006\u0013"}, d2 = {"ContextMenu", "", "state", "Landroidx/compose/foundation/contextmenu/ContextMenuState;", "onDismiss", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "contextMenuBuilderBlock", "Lkotlin/Function1;", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/contextmenu/ContextMenuState;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ContextMenuArea", "enabled", "", "content", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/contextmenu/ContextMenuState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenuArea_androidKt {
    public static final void ContextMenu(androidx.compose.foundation.contextmenu.ContextMenuState r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, androidx.compose.ui.Modifier r11, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.contextmenu.ContextMenuScope, kotlin.Unit> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r0 = 645832757(0x267ea035, float:8.8341074E-16)
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            java.lang.String r1 = "C(ContextMenu)P(3,2,1)67@2412L88,71@2506L197:ContextMenuArea.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r15 & 1
            if (r1 == 0) goto L13
            r1 = r14 | 6
            goto L23
        L13:
            r1 = r14 & 6
            if (r1 != 0) goto L22
            boolean r1 = r13.changed(r9)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r14
            goto L23
        L22:
            r1 = r14
        L23:
            r2 = r15 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r2 = r14 & 48
            if (r2 != 0) goto L3a
            boolean r2 = r13.changedInstance(r10)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r15 & 4
            if (r2 == 0) goto L41
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r3 = r14 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L51
            boolean r3 = r13.changed(r11)
            if (r3 == 0) goto L4e
            r3 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r3 = 128(0x80, float:1.8E-43)
        L50:
            r1 = r1 | r3
        L51:
            r3 = r15 & 8
            if (r3 == 0) goto L58
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L68
        L58:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L68
            boolean r3 = r13.changedInstance(r12)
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
            boolean r3 = r13.getSkipping()
            if (r3 != 0) goto L75
            goto L7b
        L75:
            r13.skipToGroupEnd()
        L78:
            r4 = r11
            goto L101
        L7b:
            if (r2 == 0) goto L81
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
        L81:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L8d
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.contextmenu.ContextMenu (ContextMenuArea.android.kt:63)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L8d:
            androidx.compose.foundation.contextmenu.ContextMenuState$Status r0 = r9.getStatus()
            boolean r2 = r0 instanceof androidx.compose.foundation.contextmenu.ContextMenuState.Status.Open
            if (r2 != 0) goto Lb6
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L9e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9e:
            androidx.compose.runtime.ScopeUpdateScope r13 = r13.endRestartGroup()
            if (r13 == 0) goto Lb5
            androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt$ContextMenu$1 r0 = new androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt$ContextMenu$1
            r2 = r0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r14
            r8 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13.updateScope(r0)
        Lb5:
            return
        Lb6:
            r2 = -1573318964(0xffffffffa2390ecc, float:-2.5080009E-18)
            java.lang.String r3 = "CC(remember):ContextMenuArea.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r3)
            boolean r2 = r13.changed(r0)
            java.lang.Object r3 = r13.rememberedValue()
            if (r2 != 0) goto Ld0
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto Le3
        Ld0:
            androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider r3 = new androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider
            androidx.compose.foundation.contextmenu.ContextMenuState$Status$Open r0 = (androidx.compose.foundation.contextmenu.ContextMenuState.Status.Open) r0
            long r4 = r0.m359getOffsetF1C5BW0()
            long r4 = androidx.compose.ui.unit.IntOffsetKt.m6443roundk4lQ0M(r4)
            r0 = 0
            r3.<init>(r4, r0)
            r13.updateRememberedValue(r3)
        Le3:
            androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider r3 = (androidx.compose.foundation.contextmenu.ContextMenuPopupPositionProvider) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r0 = r3
            androidx.compose.ui.window.PopupPositionProvider r0 = (androidx.compose.ui.window.PopupPositionProvider) r0
            r6 = r1 & 8176(0x1ff0, float:1.1457E-41)
            r7 = 0
            r1 = r0
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt.ContextMenuPopup(r1, r2, r3, r4, r5, r6, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L78
        L101:
            androidx.compose.runtime.ScopeUpdateScope r11 = r13.endRestartGroup()
            if (r11 == 0) goto L117
            androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt$ContextMenu$2 r13 = new androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt$ContextMenu$2
            r1 = r13
            r2 = r9
            r3 = r10
            r5 = r12
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r11.updateScope(r13)
        L117:
            return
    }

    public static final void ContextMenuArea(androidx.compose.foundation.contextmenu.ContextMenuState r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.contextmenu.ContextMenuScope, kotlin.Unit> r18, androidx.compose.ui.Modifier r19, boolean r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            r7 = r16
            r8 = r21
            r9 = r23
            r0 = -84584070(0xfffffffffaf5597a, float:-6.3696377E35)
            r1 = r22
            androidx.compose.runtime.Composer r10 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ContextMenuArea)P(5,4,1,3,2)46@1865L231:ContextMenuArea.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r24 & 1
            if (r1 == 0) goto L1b
            r1 = r9 | 6
            goto L2b
        L1b:
            r1 = r9 & 6
            if (r1 != 0) goto L2a
            boolean r1 = r10.changed(r7)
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
            r2 = r24 & 2
            if (r2 == 0) goto L34
            r1 = r1 | 48
            r11 = r17
            goto L46
        L34:
            r2 = r9 & 48
            r11 = r17
            if (r2 != 0) goto L46
            boolean r2 = r10.changedInstance(r11)
            if (r2 == 0) goto L43
            r2 = 32
            goto L45
        L43:
            r2 = 16
        L45:
            r1 = r1 | r2
        L46:
            r2 = r24 & 4
            if (r2 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            r12 = r18
            goto L61
        L4f:
            r2 = r9 & 384(0x180, float:5.38E-43)
            r12 = r18
            if (r2 != 0) goto L61
            boolean r2 = r10.changedInstance(r12)
            if (r2 == 0) goto L5e
            r2 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r2 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r2
        L61:
            r2 = r24 & 8
            if (r2 == 0) goto L68
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L68:
            r3 = r9 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L7b
            r3 = r19
            boolean r4 = r10.changed(r3)
            if (r4 == 0) goto L77
            r4 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r4 = 1024(0x400, float:1.435E-42)
        L79:
            r1 = r1 | r4
            goto L7d
        L7b:
            r3 = r19
        L7d:
            r4 = r24 & 16
            if (r4 == 0) goto L84
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r5 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r5 != 0) goto L97
            r5 = r20
            boolean r6 = r10.changed(r5)
            if (r6 == 0) goto L93
            r6 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r6 = 8192(0x2000, float:1.148E-41)
        L95:
            r1 = r1 | r6
            goto L99
        L97:
            r5 = r20
        L99:
            r6 = r24 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r6 == 0) goto La1
            r1 = r1 | r13
            goto Lb1
        La1:
            r6 = r9 & r13
            if (r6 != 0) goto Lb1
            boolean r6 = r10.changedInstance(r8)
            if (r6 == 0) goto Lae
            r6 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lae:
            r6 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r1 = r1 | r6
        Lb1:
            r6 = 74899(0x12493, float:1.04956E-40)
            r6 = r6 & r1
            r13 = 74898(0x12492, float:1.04954E-40)
            if (r6 != r13) goto Lc7
            boolean r6 = r10.getSkipping()
            if (r6 != 0) goto Lc1
            goto Lc7
        Lc1:
            r10.skipToGroupEnd()
            r4 = r3
            goto L1d1
        Lc7:
            if (r2 == 0) goto Lcf
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r13 = r2
            goto Ld0
        Lcf:
            r13 = r3
        Ld0:
            r2 = 1
            if (r4 == 0) goto Ld5
            r14 = r2
            goto Ld6
        Ld5:
            r14 = r5
        Ld6:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Le2
            r3 = -1
            java.lang.String r4 = "androidx.compose.foundation.contextmenu.ContextMenuArea (ContextMenuArea.android.kt:44)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        Le2:
            if (r14 == 0) goto Le9
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt.contextMenuGestures(r13, r7)
            goto Lea
        Le9:
            r0 = r13
        Lea:
            r3 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r4 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r4)
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r3 = r3.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r3, r2)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r4)
            r3 = 0
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r10, r3)
            androidx.compose.runtime.CompositionLocalMap r4 = r10.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r10, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r6, r15)
            androidx.compose.runtime.Applier r6 = r10.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L12a
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L12a:
            r10.startReusableNode()
            boolean r6 = r10.getInserting()
            if (r6 == 0) goto L137
            r10.createNode(r5)
            goto L13a
        L137:
            r10.useNode()
        L13a:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L16a
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L178
        L16a:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L178:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r2)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = -1754330561(0xffffffff976f0a3f, float:-7.7237997E-25)
            java.lang.String r2 = "C47@1926L9,48@1944L146:ContextMenuArea.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r2)
            int r0 = r1 >> 15
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r10, r0)
            r0 = r1 & 126(0x7e, float:1.77E-43)
            int r1 = r1 << 3
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r5 = r0 | r1
            r6 = 4
            r2 = 0
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = r10
            ContextMenu(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r10.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1cf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1cf:
            r4 = r13
            r5 = r14
        L1d1:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto L1ee
            androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt$ContextMenuArea$2 r13 = new androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt$ContextMenuArea$2
            r0 = r13
            r1 = r16
            r2 = r17
            r3 = r18
            r6 = r21
            r7 = r23
            r8 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r10.updateScope(r13)
        L1ee:
            return
    }
}
