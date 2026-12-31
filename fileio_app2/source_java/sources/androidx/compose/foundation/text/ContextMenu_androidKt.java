package androidx.compose.foundation.text;
/* compiled from: ContextMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\t\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\f\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\r2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\bH\u0001¢\u0006\u0002\u0010\u000e\u001a5\u0010\u000f\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0004\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0080\b¨\u0006\u0016"}, d2 = {"ContextMenuArea", "", "selectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "enabled", "", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "manager", "Landroidx/compose/foundation/text/selection/SelectionManager;", "(Landroidx/compose/foundation/text/selection/SelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "(Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TextItem", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "state", "Landroidx/compose/foundation/contextmenu/ContextMenuState;", "label", "Landroidx/compose/foundation/text/TextContextMenuItems;", "operation", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenu_androidKt {
    public static final void ContextMenuArea(androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r10, boolean r11, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r12, androidx.compose.runtime.Composer r13, int r14) {
            r0 = 2103477555(0x7d608533, float:1.8652418E37)
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            java.lang.String r1 = "C(ContextMenuArea)P(2,1)52@2019L31,55@2155L17,53@2095L214:ContextMenu.android.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r14 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r13.changedInstance(r10)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r14
            goto L1c
        L1b:
            r1 = r14
        L1c:
            r2 = r14 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r13.changed(r11)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r14 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r13.changedInstance(r12)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L4e
            boolean r2 = r13.getSkipping()
            if (r2 != 0) goto L49
            goto L4e
        L49:
            r13.skipToGroupEnd()
            goto Lc2
        L4e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5a
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:51)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L5a:
            r0 = 181410547(0xad01af3, float:2.0039809E-32)
            java.lang.String r2 = "CC(remember):ContextMenu.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r2)
            java.lang.Object r0 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto L78
            androidx.compose.foundation.contextmenu.ContextMenuState r0 = new androidx.compose.foundation.contextmenu.ContextMenuState
            r3 = 1
            r4 = 0
            r0.<init>(r4, r3, r4)
            r13.updateRememberedValue(r0)
        L78:
            androidx.compose.foundation.contextmenu.ContextMenuState r0 = (androidx.compose.foundation.contextmenu.ContextMenuState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r3 = 181414885(0xad02be5, float:2.0046183E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r2)
            java.lang.Object r2 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L99
            androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$3$1 r2 = new androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$3$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r13.updateRememberedValue(r2)
        L99:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            kotlin.jvm.functions.Function1 r3 = androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt.contextMenuBuilder(r10, r0)
            int r1 = r1 << 9
            r4 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r1
            r4 = r4 | 54
            r5 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r5
            r8 = r4 | r1
            r9 = 8
            r4 = 0
            r1 = r0
            r5 = r11
            r6 = r12
            r7 = r13
            androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt.ContextMenuArea(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc2:
            androidx.compose.runtime.ScopeUpdateScope r13 = r13.endRestartGroup()
            if (r13 == 0) goto Ld2
            androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$4 r0 = new androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$4
            r0.<init>(r10, r11, r12, r14)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13.updateScope(r0)
        Ld2:
            return
    }

    public static final void ContextMenuArea(androidx.compose.foundation.text.selection.SelectionManager r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, androidx.compose.runtime.Composer r12, int r13) {
            r0 = 605522716(0x24178b1c, float:3.2860736E-17)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(ContextMenuArea)P(1)67@2449L31,70@2585L17,68@2525L180:ContextMenu.android.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r13 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r12.changedInstance(r10)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r13
            goto L1c
        L1b:
            r1 = r13
        L1c:
            r2 = r13 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r12.changedInstance(r11)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3d
            boolean r2 = r12.getSkipping()
            if (r2 != 0) goto L39
            goto L3d
        L39:
            r12.skipToGroupEnd()
            goto Lab
        L3d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L49
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:66)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L49:
            r0 = 181424307(0xad050b3, float:2.0060027E-32)
            java.lang.String r2 = "CC(remember):ContextMenu.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            java.lang.Object r0 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto L67
            androidx.compose.foundation.contextmenu.ContextMenuState r0 = new androidx.compose.foundation.contextmenu.ContextMenuState
            r3 = 1
            r4 = 0
            r0.<init>(r4, r3, r4)
            r12.updateRememberedValue(r0)
        L67:
            androidx.compose.foundation.contextmenu.ContextMenuState r0 = (androidx.compose.foundation.contextmenu.ContextMenuState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r3 = 181428645(0xad061a5, float:2.0066401E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r3, r2)
            java.lang.Object r2 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L88
            androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$5$1 r2 = new androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$5$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r12.updateRememberedValue(r2)
        L88:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            kotlin.jvm.functions.Function1 r3 = androidx.compose.foundation.text.selection.SelectionManager_androidKt.contextMenuBuilder(r10, r0)
            int r1 = r1 << 12
            r4 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r4
            r8 = r1 | 54
            r9 = 24
            r4 = 0
            r5 = 0
            r1 = r0
            r6 = r11
            r7 = r12
            androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt.ContextMenuArea(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lab:
            androidx.compose.runtime.ScopeUpdateScope r12 = r12.endRestartGroup()
            if (r12 == 0) goto Lbb
            androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$6 r0 = new androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$6
            r0.<init>(r10, r11, r13)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r12.updateScope(r0)
        Lbb:
            return
    }

    public static final void ContextMenuArea(androidx.compose.foundation.text.selection.TextFieldSelectionManager r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, androidx.compose.runtime.Composer r12, int r13) {
            r0 = -1985516685(0xffffffff89a76b73, float:-4.0304832E-33)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(ContextMenuArea)P(1)36@1552L31,39@1688L17,37@1628L215:ContextMenu.android.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r13 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r12.changedInstance(r10)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r13
            goto L1c
        L1b:
            r1 = r13
        L1c:
            r2 = r13 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r12.changedInstance(r11)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3d
            boolean r2 = r12.getSkipping()
            if (r2 != 0) goto L39
            goto L3d
        L39:
            r12.skipToGroupEnd()
            goto Lae
        L3d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L49
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:35)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L49:
            r0 = 181395603(0xacfe093, float:2.001785E-32)
            java.lang.String r2 = "CC(remember):ContextMenu.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r2)
            java.lang.Object r0 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto L67
            androidx.compose.foundation.contextmenu.ContextMenuState r0 = new androidx.compose.foundation.contextmenu.ContextMenuState
            r3 = 1
            r4 = 0
            r0.<init>(r4, r3, r4)
            r12.updateRememberedValue(r0)
        L67:
            androidx.compose.foundation.contextmenu.ContextMenuState r0 = (androidx.compose.foundation.contextmenu.ContextMenuState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r3 = 181399941(0xacff185, float:2.0024224E-32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r3, r2)
            java.lang.Object r2 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L88
            androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$1$1 r2 = new androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$1$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r12.updateRememberedValue(r2)
        L88:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            kotlin.jvm.functions.Function1 r3 = androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt.contextMenuBuilder(r10, r0)
            boolean r5 = r10.getEnabled()
            int r1 = r1 << 12
            r4 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r4
            r8 = r1 | 54
            r9 = 8
            r4 = 0
            r1 = r0
            r6 = r11
            r7 = r12
            androidx.compose.foundation.contextmenu.ContextMenuArea_androidKt.ContextMenuArea(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lae
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lae:
            androidx.compose.runtime.ScopeUpdateScope r12 = r12.endRestartGroup()
            if (r12 == 0) goto Lbe
            androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$2 r0 = new androidx.compose.foundation.text.ContextMenu_androidKt$ContextMenuArea$2
            r0.<init>(r10, r11, r13)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r12.updateScope(r0)
        Lbe:
            return
    }

    public static final void TextItem(androidx.compose.foundation.contextmenu.ContextMenuScope r9, androidx.compose.foundation.contextmenu.ContextMenuState r10, androidx.compose.foundation.text.TextContextMenuItems r11, boolean r12, kotlin.jvm.functions.Function0<kotlin.Unit> r13) {
            androidx.compose.foundation.text.ContextMenu_androidKt$TextItem$1 r0 = new androidx.compose.foundation.text.ContextMenu_androidKt$TextItem$1
            r0.<init>(r11)
            r2 = r0
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.foundation.text.ContextMenu_androidKt$TextItem$2 r11 = new androidx.compose.foundation.text.ContextMenu_androidKt$TextItem$2
            r11.<init>(r13, r10)
            r6 = r11
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r7 = 10
            r8 = 0
            r3 = 0
            r5 = 0
            r1 = r9
            r4 = r12
            androidx.compose.foundation.contextmenu.ContextMenuScope.item$default(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }
}
