package androidx.compose.foundation.text.selection;
/* compiled from: SelectionContainer.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0002\u0010\u0005\u001a*\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0007¢\u0006\u0002\u0010\t\u001aJ\u0010\u0006\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00010\r2\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u0001¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002"}, d2 = {"DisableSelection", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "SelectionContainer", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "selection", "Landroidx/compose/foundation/text/selection/Selection;", "onSelectionChange", "Lkotlin/Function1;", "children", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/selection/Selection;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionContainerKt {
    public static final void DisableSelection(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r4, androidx.compose.runtime.Composer r5, int r6) {
            r0 = 336063542(0x1407ec36, float:6.8623426E-27)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r1 = "C(DisableSelection)68@2698L104:SelectionContainer.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r1 = r6 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r5.changedInstance(r4)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r6
            goto L1d
        L1c:
            r1 = r6
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2c
            boolean r2 = r5.getSkipping()
            if (r2 != 0) goto L28
            goto L2c
        L28:
            r5.skipToGroupEnd()
            goto L54
        L2c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L38
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.selection.DisableSelection (SelectionContainer.kt:67)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L38:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.foundation.text.selection.SelectionRegistrarKt.getLocalSelectionRegistrar()
            r2 = 0
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r2)
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            int r1 = r1 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r4, r5, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L54
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L54:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L64
            androidx.compose.foundation.text.selection.SelectionContainerKt$DisableSelection$1 r0 = new androidx.compose.foundation.text.selection.SelectionContainerKt$DisableSelection$1
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L64:
            return
    }

    public static final void SelectionContainer(androidx.compose.ui.Modifier r8, androidx.compose.foundation.text.selection.Selection r9, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.selection.Selection, kotlin.Unit> r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 2078139907(0x7bdde603, float:2.3043256E36)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(SelectionContainer)P(1,3,2)91@3403L95,95@3518L44,97@3613L7,98@3674L7,99@3725L7,103@3847L2060,103@3822L2085,149@5939L106,149@5913L132:SelectionContainer.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L13
            r2 = r13 | 6
            goto L23
        L13:
            r2 = r13 & 6
            if (r2 != 0) goto L22
            boolean r2 = r12.changed(r8)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r13
            goto L23
        L22:
            r2 = r13
        L23:
            r3 = r14 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r3 = r13 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r12.changed(r9)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r2 = r2 | r3
        L3a:
            r3 = r14 & 4
            if (r3 == 0) goto L41
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r3 = r13 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L51
            boolean r3 = r12.changedInstance(r10)
            if (r3 == 0) goto L4e
            r3 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r3 = 128(0x80, float:1.8E-43)
        L50:
            r2 = r2 | r3
        L51:
            r3 = r14 & 8
            if (r3 == 0) goto L58
            r2 = r2 | 3072(0xc00, float:4.305E-42)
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
            r2 = r2 | r3
        L68:
            r3 = r2 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            if (r3 != r4) goto L7b
            boolean r3 = r12.getSkipping()
            if (r3 != 0) goto L75
            goto L7b
        L75:
            r12.skipToGroupEnd()
        L78:
            r2 = r8
            goto L15d
        L7b:
            if (r1 == 0) goto L81
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L81:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L8d
            r1 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:90)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L8d:
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion r2 = androidx.compose.foundation.text.selection.SelectionRegistrarImpl.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.getSaver()
            androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$registrarImpl$1 r3 = androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$registrarImpl$1.INSTANCE
            r4 = r3
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r6 = 3072(0xc00, float:4.305E-42)
            r7 = 4
            r3 = 0
            r5 = r12
            java.lang.Object r1 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.foundation.text.selection.SelectionRegistrarImpl r1 = (androidx.compose.foundation.text.selection.SelectionRegistrarImpl) r1
            r2 = 882622186(0x349bbeea, float:2.9009908E-7)
            java.lang.String r3 = "CC(remember):SelectionContainer.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r3)
            java.lang.Object r2 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r2 != r4) goto Lc2
            androidx.compose.foundation.text.selection.SelectionManager r2 = new androidx.compose.foundation.text.selection.SelectionManager
            r2.<init>(r1)
            r12.updateRememberedValue(r2)
        Lc2:
            androidx.compose.foundation.text.selection.SelectionManager r2 = (androidx.compose.foundation.text.selection.SelectionManager) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalHapticFeedback()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r5 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r6 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r5, r6)
            java.lang.Object r4 = r12.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.hapticfeedback.HapticFeedback r4 = (androidx.compose.ui.hapticfeedback.HapticFeedback) r4
            r2.setHapticFeedBack(r4)
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalClipboardManager()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r5, r6)
            java.lang.Object r4 = r12.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.platform.ClipboardManager r4 = (androidx.compose.ui.platform.ClipboardManager) r4
            r2.setClipboardManager(r4)
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalTextToolbar()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r5, r6)
            java.lang.Object r4 = r12.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.platform.TextToolbar r4 = (androidx.compose.ui.platform.TextToolbar) r4
            r2.setTextToolbar(r4)
            r2.setOnSelectionChange(r10)
            r2.setSelection(r9)
            androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3 r4 = new androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$3
            r4.<init>(r1, r8, r2, r11)
            r1 = 54
            r5 = -123806316(0xfffffffff89edd94, float:-2.5777408E34)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r6, r4, r12, r1)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r4 = 48
            androidx.compose.foundation.text.ContextMenu_androidKt.ContextMenuArea(r2, r1, r12, r4)
            r1 = 882699720(0x349cedc8, float:2.9230273E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r3)
            boolean r1 = r12.changedInstance(r2)
            java.lang.Object r3 = r12.rememberedValue()
            if (r1 != 0) goto L13f
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L14a
        L13f:
            androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$4$1 r1 = new androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$4$1
            r1.<init>(r2)
            r3 = r1
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r12.updateRememberedValue(r3)
        L14a:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r2, r3, r12, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L78
        L15d:
            androidx.compose.runtime.ScopeUpdateScope r8 = r12.endRestartGroup()
            if (r8 == 0) goto L173
            androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$5 r12 = new androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$5
            r1 = r12
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r8.updateScope(r12)
        L173:
            return
    }

    public static final void SelectionContainer(androidx.compose.ui.Modifier r8, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = -1075498320(0xffffffffbfe532b0, float:-1.7906094)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(SelectionContainer)P(1)49@2177L45,53@2335L38,50@2227L180:SelectionContainer.kt#eksfi3"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r12 & 1
            r2 = 2
            if (r1 == 0) goto L14
            r3 = r11 | 6
            goto L24
        L14:
            r3 = r11 & 6
            if (r3 != 0) goto L23
            boolean r3 = r10.changed(r8)
            if (r3 == 0) goto L20
            r3 = 4
            goto L21
        L20:
            r3 = r2
        L21:
            r3 = r3 | r11
            goto L24
        L23:
            r3 = r11
        L24:
            r4 = r12 & 2
            if (r4 == 0) goto L2b
            r3 = r3 | 48
            goto L3b
        L2b:
            r4 = r11 & 48
            if (r4 != 0) goto L3b
            boolean r4 = r10.changedInstance(r9)
            if (r4 == 0) goto L38
            r4 = 32
            goto L3a
        L38:
            r4 = 16
        L3a:
            r3 = r3 | r4
        L3b:
            r4 = r3 & 19
            r5 = 18
            if (r4 != r5) goto L4d
            boolean r4 = r10.getSkipping()
            if (r4 != 0) goto L48
            goto L4d
        L48:
            r10.skipToGroupEnd()
            goto Lc1
        L4d:
            if (r1 == 0) goto L53
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L53:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5f
            r1 = -1
            java.lang.String r4 = "androidx.compose.foundation.text.selection.SelectionContainer (SelectionContainer.kt:48)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r1, r4)
        L5f:
            r0 = 882579275(0x349b174b, float:2.8887948E-7)
            java.lang.String r1 = "CC(remember):SelectionContainer.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            java.lang.Object r0 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r0 != r4) goto L7b
            r0 = 0
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r2, r0)
            r10.updateRememberedValue(r0)
        L7b:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.foundation.text.selection.Selection r2 = SelectionContainer$lambda$1(r0)
            r4 = 882584324(0x349b2b04, float:2.8902298E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r4, r1)
            java.lang.Object r1 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r1 != r4) goto La0
            androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$1$1 r1 = new androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$1$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r10.updateRememberedValue(r1)
        La0:
            r0 = r1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r1 = r3 & 14
            r1 = r1 | 384(0x180, float:5.38E-43)
            int r3 = r3 << 6
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r6 = r1 | r3
            r7 = 0
            r1 = r8
            r3 = r0
            r4 = r9
            r5 = r10
            SelectionContainer(r1, r2, r3, r4, r5, r6, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc1:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto Ld1
            androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$2 r0 = new androidx.compose.foundation.text.selection.SelectionContainerKt$SelectionContainer$2
            r0.<init>(r8, r9, r11, r12)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r10.updateScope(r0)
        Ld1:
            return
    }

    private static final androidx.compose.foundation.text.selection.Selection SelectionContainer$lambda$1(androidx.compose.runtime.MutableState<androidx.compose.foundation.text.selection.Selection> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.selection.Selection r0 = (androidx.compose.foundation.text.selection.Selection) r0
            return r0
    }

    private static final void SelectionContainer$lambda$2(androidx.compose.runtime.MutableState<androidx.compose.foundation.text.selection.Selection> r0, androidx.compose.foundation.text.selection.Selection r1) {
            r0.setValue(r1)
            return
    }

    public static final /* synthetic */ void access$SelectionContainer$lambda$2(androidx.compose.runtime.MutableState r0, androidx.compose.foundation.text.selection.Selection r1) {
            SelectionContainer$lambda$2(r0, r1)
            return
    }
}
