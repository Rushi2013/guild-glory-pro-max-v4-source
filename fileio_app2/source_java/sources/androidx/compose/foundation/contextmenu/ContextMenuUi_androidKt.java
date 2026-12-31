package androidx.compose.foundation.contextmenu;
/* compiled from: ContextMenuUi.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a=\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u0013H\u0001¢\u0006\u0002\u0010\u0014\u001ai\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\r\u001a\u00020\u000e2*\b\u0002\u0010\u001a\u001a$\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0010¢\u0006\u0002\b\u00122\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0 H\u0001¢\u0006\u0002\u0010!\u001aN\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0 2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00012\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0002\b\u0013H\u0001¢\u0006\u0002\u0010(\u001aF\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0 2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b0\u0010¢\u0006\u0002\b\u0013H\u0001¢\u0006\u0002\u0010)\u001a!\u0010*\u001a\u00020\u00012\b\b\u0003\u0010+\u001a\u00020,2\b\b\u0003\u0010-\u001a\u00020,H\u0001¢\u0006\u0002\u0010.\u001a \u0010/\u001a\u00020\u001b*\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a \u00104\u001a\u00020\u001b*\u0004\u0018\u0001002\u0006\u00101\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00103\u001a2\u00106\u001a\u00020\u001b*\u0002072\b\b\u0001\u00108\u001a\u00020,2\b\b\u0001\u00109\u001a\u00020,2\u0006\u00101\u001a\u00020\u001bH\u0002ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a\"\u0010<\u001a\u0004\u0018\u000100*\u0002072\b\b\u0001\u00108\u001a\u00020,2\b\b\u0001\u00109\u001a\u00020,H\u0002\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, d2 = {"DefaultContextMenuColors", "Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "getDefaultContextMenuColors$annotations", "()V", "getDefaultContextMenuColors", "()Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "DefaultPopupProperties", "Landroidx/compose/ui/window/PopupProperties;", "DisabledAlpha", "", "ContextMenuColumn", "", "colors", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/contextmenu/ContextMenuColors;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "ContextMenuItem", "label", "", "enabled", "", "leadingIcon", "Landroidx/compose/ui/graphics/Color;", "Lkotlin/ParameterName;", "name", "iconColor", "onClick", "Lkotlin/Function0;", "(Ljava/lang/String;ZLandroidx/compose/foundation/contextmenu/ContextMenuColors;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ContextMenuPopup", "popupPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "onDismiss", "contextMenuBuilderBlock", "Landroidx/compose/foundation/contextmenu/ContextMenuScope;", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/contextmenu/ContextMenuColors;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/window/PopupPositionProvider;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "computeContextMenuColors", "backgroundStyleId", "", "foregroundStyleId", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/contextmenu/ContextMenuColors;", "disabledColor", "Landroid/content/res/ColorStateList;", "defaultColor", "disabledColor-4WTKRHQ", "(Landroid/content/res/ColorStateList;J)J", "enabledColor", "enabledColor-4WTKRHQ", "resolveColor", "Landroid/content/Context;", "resId", "attrId", "resolveColor-g2O1Hgs", "(Landroid/content/Context;IIJ)J", "resolveColorStateList", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenuUi_androidKt {
    private static final androidx.compose.foundation.contextmenu.ContextMenuColors DefaultContextMenuColors = null;
    private static final androidx.compose.ui.window.PopupProperties DefaultPopupProperties = null;
    private static final float DisabledAlpha = 0.38f;

    static {
            androidx.compose.ui.window.PopupProperties r7 = new androidx.compose.ui.window.PopupProperties
            r5 = 14
            r6 = 0
            r1 = 1
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt.DefaultPopupProperties = r7
            androidx.compose.foundation.contextmenu.ContextMenuColors r0 = new androidx.compose.foundation.contextmenu.ContextMenuColors
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r9 = r1.m3877getWhite0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r1.m3866getBlack0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r13 = r1.m3866getBlack0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r15 = r1.m3866getBlack0d7_KjU()
            r21 = 14
            r22 = 0
            r17 = 1052938076(0x3ec28f5c, float:0.38)
            r18 = 0
            r19 = 0
            r20 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r15, r17, r18, r19, r20, r21, r22)
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r17 = r1.m3866getBlack0d7_KjU()
            r23 = 14
            r24 = 0
            r19 = 1052938076(0x3ec28f5c, float:0.38)
            r21 = 0
            r22 = 0
            long r17 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r17, r19, r20, r21, r22, r23, r24)
            r19 = 0
            r8 = r0
            r8.<init>(r9, r11, r13, r15, r17, r19)
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt.DefaultContextMenuColors = r0
            return
    }

    public static final void ContextMenuColumn(androidx.compose.foundation.contextmenu.ContextMenuColors r23, androidx.compose.ui.Modifier r24, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r3 = r25
            r4 = r27
            r0 = -921259293(0xffffffffc916b2e3, float:-617262.2)
            r1 = r26
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ContextMenuColumn)P(!1,2)154@5499L21,145@5128L427:ContextMenuUi.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r28 & 1
            if (r2 == 0) goto L1c
            r2 = r4 | 6
            r5 = r2
            r2 = r23
            goto L30
        L1c:
            r2 = r4 & 6
            if (r2 != 0) goto L2d
            r2 = r23
            boolean r5 = r1.changed(r2)
            if (r5 == 0) goto L2a
            r5 = 4
            goto L2b
        L2a:
            r5 = 2
        L2b:
            r5 = r5 | r4
            goto L30
        L2d:
            r2 = r23
            r5 = r4
        L30:
            r6 = r28 & 2
            if (r6 == 0) goto L37
            r5 = r5 | 48
            goto L4a
        L37:
            r7 = r4 & 48
            if (r7 != 0) goto L4a
            r7 = r24
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L46
            r8 = 32
            goto L48
        L46:
            r8 = 16
        L48:
            r5 = r5 | r8
            goto L4c
        L4a:
            r7 = r24
        L4c:
            r8 = r28 & 4
            if (r8 == 0) goto L53
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L63
        L53:
            r8 = r4 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L63
            boolean r8 = r1.changedInstance(r3)
            if (r8 == 0) goto L60
            r8 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r8 = 128(0x80, float:1.8E-43)
        L62:
            r5 = r5 | r8
        L63:
            r8 = r5 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L76
            boolean r8 = r1.getSkipping()
            if (r8 != 0) goto L70
            goto L76
        L70:
            r1.skipToGroupEnd()
            r6 = r7
            goto L1ab
        L76:
            if (r6 == 0) goto L7d
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L7e
        L7d:
            r6 = r7
        L7e:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L8a
            r7 = -1
            java.lang.String r8 = "androidx.compose.foundation.contextmenu.ContextMenuColumn (ContextMenuUi.android.kt:144)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r7, r8)
        L8a:
            androidx.compose.foundation.contextmenu.ContextMenuSpec r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r8 = r0.m356getMenuContainerElevationD9Ej5fM()
            androidx.compose.foundation.contextmenu.ContextMenuSpec r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r0 = r0.m348getCornerRadiusD9Ej5fM()
            androidx.compose.foundation.shape.RoundedCornerShape r0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.m964RoundedCornerShape0680j_4(r0)
            r9 = r0
            androidx.compose.ui.graphics.Shape r9 = (androidx.compose.ui.graphics.Shape) r9
            r15 = 28
            r16 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r7 = r6
            androidx.compose.ui.Modifier r17 = androidx.compose.ui.draw.ShadowKt.m3504shadows4CzXII$default(r7, r8, r9, r10, r11, r13, r15, r16)
            long r18 = r23.m339getBackgroundColor0d7_KjU()
            r21 = 2
            r22 = 0
            r20 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r17, r18, r20, r21, r22)
            androidx.compose.foundation.layout.IntrinsicSize r7 = androidx.compose.foundation.layout.IntrinsicSize.Max
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.IntrinsicKt.width(r0, r7)
            androidx.compose.foundation.contextmenu.ContextMenuSpec r7 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r7 = r7.m357getVerticalPaddingD9Ej5fM()
            r8 = 0
            r9 = 0
            r10 = 1
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r0, r9, r7, r10, r8)
            r0 = 0
            androidx.compose.foundation.ScrollState r12 = androidx.compose.foundation.ScrollKt.rememberScrollState(r0, r1, r0, r10)
            r16 = 14
            r17 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.ScrollKt.verticalScroll$default(r11, r12, r13, r14, r15, r16, r17)
            int r5 = r5 << 3
            r5 = r5 & 7168(0x1c00, float:1.0045E-41)
            r8 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r9 = "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r8, r9)
            androidx.compose.foundation.layout.Arrangement r8 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r8 = r8.getTop()
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r9 = r9.getStart()
            androidx.compose.ui.layout.MeasurePolicy r8 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r8, r9, r1, r0)
            r9 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r10 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r9, r10)
            int r0 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r0)
            androidx.compose.runtime.CompositionLocalMap r9 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r10 = r10.getConstructor()
            r11 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r12 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r12)
            androidx.compose.runtime.Applier r11 = r1.getApplier()
            boolean r11 = r11 instanceof androidx.compose.runtime.Applier
            if (r11 != 0) goto L125
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L125:
            r1.startReusableNode()
            boolean r11 = r1.getInserting()
            if (r11 == 0) goto L132
            r1.createNode(r10)
            goto L135
        L132:
            r1.useNode()
        L135:
            androidx.compose.runtime.Composer r10 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r8, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r9, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r9 = r10.getInserting()
            if (r9 != 0) goto L165
            java.lang.Object r9 = r10.rememberedValue()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r11)
            if (r9 != 0) goto L173
        L165:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            r10.updateRememberedValue(r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10.apply(r0, r8)
        L173:
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r10, r7, r0)
            r0 = -384784025(0xffffffffe910a967, float:-1.0930331E25)
            java.lang.String r7 = "C88@4444L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r7)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            int r5 = r5 >> 6
            r5 = r5 & 112(0x70, float:1.57E-43)
            r5 = r5 | 6
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3.invoke(r0, r1, r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1ab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ab:
            androidx.compose.runtime.ScopeUpdateScope r7 = r1.endRestartGroup()
            if (r7 == 0) goto L1c5
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuColumn$1 r8 = new androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuColumn$1
            r0 = r8
            r1 = r23
            r2 = r6
            r3 = r25
            r4 = r27
            r5 = r28
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L1c5:
            return
    }

    public static final void ContextMenuItem(java.lang.String r30, boolean r31, androidx.compose.foundation.contextmenu.ContextMenuColors r32, androidx.compose.ui.Modifier r33, kotlin.jvm.functions.Function3<? super androidx.compose.ui.graphics.Color, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.Composer r36, int r37, int r38) {
            r7 = r31
            r8 = r35
            r9 = r37
            r0 = 791018367(0x2f25fb7f, float:1.5096012E-10)
            r1 = r36
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ContextMenuItem)P(2,1!1,4)189@6696L221,182@6391L1588:ContextMenuUi.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r38 & 1
            if (r1 == 0) goto L1d
            r1 = r9 | 6
            r14 = r30
            goto L2f
        L1d:
            r1 = r9 & 6
            r14 = r30
            if (r1 != 0) goto L2e
            boolean r1 = r15.changed(r14)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r9
            goto L2f
        L2e:
            r1 = r9
        L2f:
            r2 = r38 & 2
            r3 = 32
            if (r2 == 0) goto L38
            r1 = r1 | 48
            goto L47
        L38:
            r2 = r9 & 48
            if (r2 != 0) goto L47
            boolean r2 = r15.changed(r7)
            if (r2 == 0) goto L44
            r2 = r3
            goto L46
        L44:
            r2 = 16
        L46:
            r1 = r1 | r2
        L47:
            r2 = r38 & 4
            if (r2 == 0) goto L50
            r1 = r1 | 384(0x180, float:5.38E-43)
            r13 = r32
            goto L62
        L50:
            r2 = r9 & 384(0x180, float:5.38E-43)
            r13 = r32
            if (r2 != 0) goto L62
            boolean r2 = r15.changed(r13)
            if (r2 == 0) goto L5f
            r2 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r2 = 128(0x80, float:1.8E-43)
        L61:
            r1 = r1 | r2
        L62:
            r2 = r38 & 8
            if (r2 == 0) goto L69
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7c
        L69:
            r4 = r9 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L7c
            r4 = r33
            boolean r5 = r15.changed(r4)
            if (r5 == 0) goto L78
            r5 = 2048(0x800, float:2.87E-42)
            goto L7a
        L78:
            r5 = 1024(0x400, float:1.435E-42)
        L7a:
            r1 = r1 | r5
            goto L7e
        L7c:
            r4 = r33
        L7e:
            r5 = r38 & 16
            if (r5 == 0) goto L85
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L98
        L85:
            r6 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r6 != 0) goto L98
            r6 = r34
            boolean r11 = r15.changedInstance(r6)
            if (r11 == 0) goto L94
            r11 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r11 = 8192(0x2000, float:1.148E-41)
        L96:
            r1 = r1 | r11
            goto L9a
        L98:
            r6 = r34
        L9a:
            r11 = r38 & 32
            r12 = 131072(0x20000, float:1.83671E-40)
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r11 == 0) goto La5
            r1 = r1 | r16
            goto Lb4
        La5:
            r11 = r9 & r16
            if (r11 != 0) goto Lb4
            boolean r11 = r15.changedInstance(r8)
            if (r11 == 0) goto Lb1
            r11 = r12
            goto Lb3
        Lb1:
            r11 = 65536(0x10000, float:9.1835E-41)
        Lb3:
            r1 = r1 | r11
        Lb4:
            r11 = r1
            r1 = 74899(0x12493, float:1.04956E-40)
            r1 = r1 & r11
            r10 = 74898(0x12492, float:1.04954E-40)
            if (r1 != r10) goto Lcc
            boolean r1 = r15.getSkipping()
            if (r1 != 0) goto Lc5
            goto Lcc
        Lc5:
            r15.skipToGroupEnd()
            r5 = r6
            r0 = r15
            goto L382
        Lcc:
            if (r2 == 0) goto Ld5
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r22 = r1
            goto Ld7
        Ld5:
            r22 = r4
        Ld7:
            r10 = 0
            if (r5 == 0) goto Ldb
            r6 = r10
        Ldb:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Le7
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.contextmenu.ContextMenuItem (ContextMenuUi.android.kt:181)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r11, r1, r2)
        Le7:
            androidx.compose.foundation.contextmenu.ContextMenuSpec r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            androidx.compose.ui.Alignment$Vertical r5 = r0.getLabelVerticalTextAlignment()
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.contextmenu.ContextMenuSpec r1 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r1 = r1.m350getHorizontalPaddingD9Ej5fM()
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r16 = r0.m561spacedBy0680j_4(r1)
            r0 = -1814201532(0xffffffff93dd7b44, float:-5.5909793E-27)
            java.lang.String r1 = "CC(remember):ContextMenuUi.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            r0 = r11 & 112(0x70, float:1.57E-43)
            r4 = 0
            r2 = 1
            if (r0 != r3) goto L109
            r0 = r2
            goto L10a
        L109:
            r0 = r4
        L10a:
            r1 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r11
            if (r1 != r12) goto L111
            r1 = r2
            goto L112
        L111:
            r1 = r4
        L112:
            r0 = r0 | r1
            java.lang.Object r1 = r15.rememberedValue()
            if (r0 != 0) goto L121
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L12c
        L121:
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1 r0 = new androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$1$1
            r0.<init>(r7, r8)
            r1 = r0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r15.updateRememberedValue(r1)
        L12c:
            r12 = r1
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r17 = 4
            r18 = 0
            r3 = 0
            r0 = r22
            r1 = r31
            r2 = r30
            r4 = r12
            r12 = r5
            r5 = r17
            r14 = r6
            r6 = r18
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.ClickableKt.m269clickableXHw0xAI$default(r0, r1, r2, r3, r4, r5, r6)
            r1 = 0
            r2 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r0, r1, r2, r10)
            androidx.compose.foundation.contextmenu.ContextMenuSpec r3 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r3 = r3.m347getContainerWidthMinD9Ej5fM()
            androidx.compose.foundation.contextmenu.ContextMenuSpec r4 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r4 = r4.m346getContainerWidthMaxD9Ej5fM()
            androidx.compose.foundation.contextmenu.ContextMenuSpec r5 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r5 = r5.m355getListItemHeightD9Ej5fM()
            androidx.compose.foundation.contextmenu.ContextMenuSpec r6 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r6 = r6.m355getListItemHeightD9Ej5fM()
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m729sizeInqDBjuR0(r0, r3, r5, r4, r6)
            androidx.compose.foundation.contextmenu.ContextMenuSpec r3 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r3 = r3.m350getHorizontalPaddingD9Ej5fM()
            r4 = 2
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r0, r3, r1, r4, r10)
            r1 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r3 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r3)
            r1 = r16
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r1
            r3 = 54
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r1, r12, r15, r3)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r3, r4)
            r5 = 0
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r5)
            androidx.compose.runtime.CompositionLocalMap r10 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r12 = r12.getConstructor()
            r2 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r3 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r3)
            androidx.compose.runtime.Applier r2 = r15.getApplier()
            boolean r2 = r2 instanceof androidx.compose.runtime.Applier
            if (r2 != 0) goto L1b5
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1b5:
            r15.startReusableNode()
            boolean r2 = r15.getInserting()
            if (r2 == 0) goto L1c2
            r15.createNode(r12)
            goto L1c5
        L1c2:
            r15.useNode()
        L1c5:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r1, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r10, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r10 = r2.getInserting()
            if (r10 != 0) goto L1f5
            java.lang.Object r10 = r2.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r6)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r12)
            if (r10 != 0) goto L203
        L1f5:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)
            r2.updateRememberedValue(r10)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r2.apply(r6, r1)
        L203:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r0, r1)
            r0 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            java.lang.String r1 = "C101@5126L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r1 = 554565222(0x210dfe66, float:4.810935E-19)
            java.lang.String r2 = "C212@7698L275:ContextMenuUi.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            if (r14 != 0) goto L22d
            r1 = 554568909(0x210e0ccd, float:4.8128413E-19)
            r15.startReplaceGroup(r1)
        L228:
            r15.endReplaceGroup()
            goto L32a
        L22d:
            r1 = 554568910(0x210e0cce, float:4.812842E-19)
            r15.startReplaceGroup(r1)
            java.lang.String r1 = "*204@7349L330"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            r23 = r1
            androidx.compose.ui.Modifier r23 = (androidx.compose.ui.Modifier) r23
            androidx.compose.foundation.contextmenu.ContextMenuSpec r1 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r24 = r1.m351getIconSizeD9Ej5fM()
            androidx.compose.foundation.contextmenu.ContextMenuSpec r1 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r26 = r1.m351getIconSizeD9Ej5fM()
            androidx.compose.foundation.contextmenu.ContextMenuSpec r1 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            float r27 = r1.m351getIconSizeD9Ej5fM()
            r28 = 2
            r29 = 0
            r25 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m722requiredSizeInqDBjuR0$default(r23, r24, r25, r26, r27, r28, r29)
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r6 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r6)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r2, r5)
            r6 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r6, r4)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r5)
            androidx.compose.runtime.CompositionLocalMap r6 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r10 = r10.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r12, r3)
            androidx.compose.runtime.Applier r3 = r15.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L295
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L295:
            r15.startReusableNode()
            boolean r3 = r15.getInserting()
            if (r3 == 0) goto L2a2
            r15.createNode(r10)
            goto L2a5
        L2a2:
            r15.useNode()
        L2a5:
            androidx.compose.runtime.Composer r3 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r2, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r6, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r6 = r3.getInserting()
            if (r6 != 0) goto L2d5
            java.lang.Object r6 = r3.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r10)
            if (r6 != 0) goto L2e3
        L2d5:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            r3.updateRememberedValue(r6)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.apply(r4, r2)
        L2e3:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r3, r1, r2)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            r1 = -1218311042(0xffffffffb7620c7e, float:-1.3473558E-5)
            java.lang.String r2 = "C210@7612L65:ContextMenuUi.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r2)
            if (r7 == 0) goto L307
            long r1 = r32.m342getIconColor0d7_KjU()
            goto L30b
        L307:
            long r1 = r32.m340getDisabledIconColor0d7_KjU()
        L30b:
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            r14.invoke(r1, r15, r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r15.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            goto L228
        L32a:
            androidx.compose.foundation.contextmenu.ContextMenuSpec r1 = androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE
            if (r7 == 0) goto L333
            long r2 = r32.m343getTextColor0d7_KjU()
            goto L337
        L333:
            long r2 = r32.m341getDisabledTextColor0d7_KjU()
        L337:
            androidx.compose.ui.text.TextStyle r12 = r1.m358textStyle8_81llA(r2)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 1
            androidx.compose.ui.Modifier r0 = r0.weight(r1, r2, r3)
            r1 = r11 & 14
            r2 = 1572864(0x180000, float:2.204052E-39)
            r20 = r1 | r2
            r21 = 440(0x1b8, float:6.17E-43)
            r1 = 0
            r2 = 0
            r3 = 0
            r16 = 1
            r17 = 0
            r18 = 0
            r10 = r30
            r11 = r0
            r13 = r1
            r6 = r14
            r14 = r2
            r0 = r15
            r15 = r3
            r19 = r0
            androidx.compose.foundation.text.BasicTextKt.m977BasicTextVhcvRP8(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            r0.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r0)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L37f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L37f:
            r5 = r6
            r4 = r22
        L382:
            androidx.compose.runtime.ScopeUpdateScope r10 = r0.endRestartGroup()
            if (r10 == 0) goto L39f
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$3 r11 = new androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuItem$3
            r0 = r11
            r1 = r30
            r2 = r31
            r3 = r32
            r6 = r35
            r7 = r37
            r8 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L39f:
            return
    }

    public static final void ContextMenuPopup(androidx.compose.ui.window.PopupPositionProvider r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, androidx.compose.ui.Modifier r18, androidx.compose.foundation.contextmenu.ContextMenuColors r19, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.contextmenu.ContextMenuScope, kotlin.Unit> r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
            r4 = r19
            r5 = r20
            r6 = r22
            r0 = 1447189339(0x56425b5b, float:5.3424406E13)
            r1 = r21
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(ContextMenuPopup)P(4,3,2)126@4681L257,122@4530L408:ContextMenuUi.android.kt#3xeu6s"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r23 & 1
            if (r2 == 0) goto L1e
            r2 = r6 | 6
            r3 = r2
            r2 = r16
            goto L32
        L1e:
            r2 = r6 & 6
            if (r2 != 0) goto L2f
            r2 = r16
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L2c
            r3 = 4
            goto L2d
        L2c:
            r3 = 2
        L2d:
            r3 = r3 | r6
            goto L32
        L2f:
            r2 = r16
            r3 = r6
        L32:
            r7 = r23 & 2
            if (r7 == 0) goto L3b
            r3 = r3 | 48
            r14 = r17
            goto L4d
        L3b:
            r7 = r6 & 48
            r14 = r17
            if (r7 != 0) goto L4d
            boolean r7 = r1.changedInstance(r14)
            if (r7 == 0) goto L4a
            r7 = 32
            goto L4c
        L4a:
            r7 = 16
        L4c:
            r3 = r3 | r7
        L4d:
            r7 = r23 & 4
            if (r7 == 0) goto L54
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L67
        L54:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L67
            r8 = r18
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L63
            r9 = 256(0x100, float:3.59E-43)
            goto L65
        L63:
            r9 = 128(0x80, float:1.8E-43)
        L65:
            r3 = r3 | r9
            goto L69
        L67:
            r8 = r18
        L69:
            r9 = r23 & 8
            if (r9 == 0) goto L70
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L70:
            r9 = r6 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L80
            boolean r9 = r1.changed(r4)
            if (r9 == 0) goto L7d
            r9 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r9 = 1024(0x400, float:1.435E-42)
        L7f:
            r3 = r3 | r9
        L80:
            r9 = r23 & 16
            if (r9 == 0) goto L87
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L87:
            r9 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L97
            boolean r9 = r1.changedInstance(r5)
            if (r9 == 0) goto L94
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L96
        L94:
            r9 = 8192(0x2000, float:1.148E-41)
        L96:
            r3 = r3 | r9
        L97:
            r9 = r3 & 9363(0x2493, float:1.312E-41)
            r10 = 9362(0x2492, float:1.3119E-41)
            if (r9 != r10) goto La9
            boolean r9 = r1.getSkipping()
            if (r9 != 0) goto La4
            goto La9
        La4:
            r1.skipToGroupEnd()
            r3 = r8
            goto Led
        La9:
            if (r7 == 0) goto Lb1
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            r15 = r7
            goto Lb2
        Lb1:
            r15 = r8
        Lb2:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lbe
            r7 = -1
            java.lang.String r8 = "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:121)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r7, r8)
        Lbe:
            androidx.compose.ui.window.PopupProperties r9 = androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt.DefaultPopupProperties
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$2 r0 = new androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$2
            r0.<init>(r4, r15, r5)
            r7 = 54
            r8 = 795909757(0x2f709e7d, float:2.1884179E-10)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r8, r10, r0, r1, r7)
            r10 = r0
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r0 = r3 & 14
            r0 = r0 | 3456(0xd80, float:4.843E-42)
            r3 = r3 & 112(0x70, float:1.57E-43)
            r12 = r0 | r3
            r13 = 0
            r7 = r16
            r8 = r17
            r11 = r1
            androidx.compose.ui.window.AndroidPopup_androidKt.Popup(r7, r8, r9, r10, r11, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lec
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lec:
            r3 = r15
        Led:
            androidx.compose.runtime.ScopeUpdateScope r8 = r1.endRestartGroup()
            if (r8 == 0) goto L10a
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$3 r9 = new androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$3
            r0 = r9
            r1 = r16
            r2 = r17
            r4 = r19
            r5 = r20
            r6 = r22
            r7 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L10a:
            return
    }

    public static final void ContextMenuPopup(androidx.compose.ui.window.PopupPositionProvider r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, androidx.compose.ui.Modifier r11, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.contextmenu.ContextMenuScope, kotlin.Unit> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r0 = 712057293(0x2a7121cd, float:2.1416827E-13)
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            java.lang.String r1 = "C(ContextMenuPopup)P(3,2,1)108@4164L26,104@4014L241:ContextMenuUi.android.kt#3xeu6s"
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
            if (r3 != r4) goto L7a
            boolean r3 = r13.getSkipping()
            if (r3 != 0) goto L75
            goto L7a
        L75:
            r13.skipToGroupEnd()
        L78:
            r4 = r11
            goto Lae
        L7a:
            if (r2 == 0) goto L80
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
        L80:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L8c
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.contextmenu.ContextMenuPopup (ContextMenuUi.android.kt:103)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L8c:
            r0 = 0
            r2 = 3
            androidx.compose.foundation.contextmenu.ContextMenuColors r4 = computeContextMenuColors(r0, r0, r13, r0, r2)
            r0 = r1 & 1022(0x3fe, float:1.432E-42)
            r3 = 57344(0xe000, float:8.0356E-41)
            int r1 = r1 << r2
            r1 = r1 & r3
            r7 = r0 | r1
            r8 = 0
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r12
            r6 = r13
            ContextMenuPopup(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L78
        Lae:
            androidx.compose.runtime.ScopeUpdateScope r11 = r13.endRestartGroup()
            if (r11 == 0) goto Lc4
            androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$1 r13 = new androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt$ContextMenuPopup$1
            r1 = r13
            r2 = r9
            r3 = r10
            r5 = r12
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r11.updateScope(r13)
        Lc4:
            return
    }

    public static final androidx.compose.foundation.contextmenu.ContextMenuColors computeContextMenuColors(int r20, int r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            r0 = r22
            java.lang.String r1 = "C(computeContextMenuColors)355@13081L7,356@13137L7,356@13100L846:ContextMenuUi.android.kt#3xeu6s"
            r2 = 1689505294(0x64b3ce0e, float:2.653452E22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r2, r1)
            r1 = r24 & 1
            if (r1 == 0) goto L12
            r1 = 16973958(0x1030086, float:2.4061276E-38)
            goto L14
        L12:
            r1 = r20
        L14:
            r3 = r24 & 2
            if (r3 == 0) goto L1c
            r3 = 16973952(0x1030080, float:2.406126E-38)
            goto L1e
        L1c:
            r3 = r21
        L1e:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2c
            r4 = -1
            java.lang.String r5 = "androidx.compose.foundation.contextmenu.computeContextMenuColors (ContextMenuUi.android.kt:354)"
            r6 = r23
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r6, r4, r5)
        L2c:
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r4 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r5 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r5)
            java.lang.Object r2 = r0.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            android.content.Context r2 = (android.content.Context) r2
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r4, r5)
            java.lang.Object r4 = r0.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            r5 = -753201361(0xffffffffd31b0f2f, float:-6.659747E11)
            java.lang.String r6 = "CC(remember):ContextMenuUi.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r5, r6)
            boolean r5 = r0.changed(r2)
            boolean r4 = r0.changed(r4)
            r4 = r4 | r5
            java.lang.Object r5 = r22.rememberedValue()
            if (r4 != 0) goto L74
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto La6
        L74:
            androidx.compose.foundation.contextmenu.ContextMenuColors r4 = androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt.DefaultContextMenuColors
            long r5 = r4.m339getBackgroundColor0d7_KjU()
            r7 = 16842801(0x1010031, float:2.3693695E-38)
            long r9 = m362resolveColorg2O1Hgs(r2, r1, r7, r5)
            r1 = 16842806(0x1010036, float:2.369371E-38)
            android.content.res.ColorStateList r1 = resolveColorStateList(r2, r3, r1)
            long r2 = r4.m343getTextColor0d7_KjU()
            long r13 = m361enabledColor4WTKRHQ(r1, r2)
            long r2 = r4.m341getDisabledTextColor0d7_KjU()
            long r17 = m360disabledColor4WTKRHQ(r1, r2)
            androidx.compose.foundation.contextmenu.ContextMenuColors r5 = new androidx.compose.foundation.contextmenu.ContextMenuColors
            r19 = 0
            r8 = r5
            r11 = r13
            r15 = r17
            r8.<init>(r9, r11, r13, r15, r17, r19)
            r0.updateRememberedValue(r5)
        La6:
            androidx.compose.foundation.contextmenu.ContextMenuColors r5 = (androidx.compose.foundation.contextmenu.ContextMenuColors) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Lb4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb4:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r22)
            return r5
    }

    /* renamed from: disabledColor-4WTKRHQ  reason: not valid java name */
    private static final long m360disabledColor4WTKRHQ(android.content.res.ColorStateList r2, long r3) {
            int r0 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            if (r2 == 0) goto L16
            r1 = -16842910(0xfffffffffefeff62, float:-1.6947497E38)
            int[] r1 = new int[]{r1}
            int r2 = r2.getColorForState(r1, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L17
        L16:
            r2 = 0
        L17:
            if (r2 == 0) goto L28
            int r1 = r2.intValue()
            if (r1 != r0) goto L20
            goto L28
        L20:
            int r2 = r2.intValue()
            long r3 = androidx.compose.ui.graphics.ColorKt.Color(r2)
        L28:
            return r3
    }

    /* renamed from: enabledColor-4WTKRHQ  reason: not valid java name */
    private static final long m361enabledColor4WTKRHQ(android.content.res.ColorStateList r2, long r3) {
            int r0 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            if (r2 == 0) goto L16
            r1 = 16842910(0x101009e, float:2.3694E-38)
            int[] r1 = new int[]{r1}
            int r2 = r2.getColorForState(r1, r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L17
        L16:
            r2 = 0
        L17:
            if (r2 == 0) goto L28
            int r1 = r2.intValue()
            if (r1 != r0) goto L20
            goto L28
        L20:
            int r2 = r2.intValue()
            long r3 = androidx.compose.ui.graphics.ColorKt.Color(r2)
        L28:
            return r3
    }

    public static final androidx.compose.foundation.contextmenu.ContextMenuColors getDefaultContextMenuColors() {
            androidx.compose.foundation.contextmenu.ContextMenuColors r0 = androidx.compose.foundation.contextmenu.ContextMenuUi_androidKt.DefaultContextMenuColors
            return r0
    }

    public static /* synthetic */ void getDefaultContextMenuColors$annotations() {
            return
    }

    /* renamed from: resolveColor-g2O1Hgs  reason: not valid java name */
    private static final long m362resolveColorg2O1Hgs(android.content.Context r0, int r1, int r2, long r3) {
            int[] r2 = new int[]{r2}
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r1, r2)
            int r1 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            r2 = 0
            int r2 = r0.getColor(r2, r1)
            r0.recycle()
            if (r2 != r1) goto L17
            goto L1b
        L17:
            long r3 = androidx.compose.ui.graphics.ColorKt.Color(r2)
        L1b:
            return r3
    }

    private static final android.content.res.ColorStateList resolveColorStateList(android.content.Context r0, int r1, int r2) {
            int[] r2 = new int[]{r2}
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r1, r2)
            r1 = 0
            android.content.res.ColorStateList r1 = r0.getColorStateList(r1)
            r0.recycle()
            return r1
    }
}
