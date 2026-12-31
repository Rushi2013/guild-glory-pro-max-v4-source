package androidx.compose.material3;
/* compiled from: SwipeToDismissBox.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ay\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\u0013\u001aR\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f0\b2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00190\bH\u0007¢\u0006\u0002\u0010\u001d\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u001e"}, d2 = {"DismissVelocityThreshold", "Landroidx/compose/ui/unit/Dp;", "F", "SwipeToDismissBox", "", "state", "Landroidx/compose/material3/SwipeToDismissBoxState;", "backgroundContent", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "enableDismissFromStartToEnd", "", "enableDismissFromEndToStart", "gesturesEnabled", "content", "(Landroidx/compose/material3/SwipeToDismissBoxState;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;ZZZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "rememberSwipeToDismissBoxState", "initialValue", "Landroidx/compose/material3/SwipeToDismissBoxValue;", "confirmValueChange", "positionalThreshold", "", "Lkotlin/ParameterName;", "name", "totalDistance", "(Landroidx/compose/material3/SwipeToDismissBoxValue;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SwipeToDismissBoxState;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SwipeToDismissBoxKt {
    private static final float DismissVelocityThreshold = 0.0f;

    static {
            r0 = 125(0x7d, float:1.75E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SwipeToDismissBoxKt.DismissVelocityThreshold = r0
            return
    }

    public static final void SwipeToDismissBox(androidx.compose.material3.SwipeToDismissBoxState r27, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.ui.Modifier r29, boolean r30, boolean r31, boolean r32, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
            r1 = r27
            r2 = r28
            r7 = r33
            r8 = r35
            r0 = -402577235(0xffffffffe80128ad, float:-2.4397424E24)
            r3 = r34
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r4 = "C(SwipeToDismissBox)P(6!1,5,3,2,4)225@9211L7,227@9247L1205:SwipeToDismissBox.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r36 & 1
            if (r4 == 0) goto L1d
            r4 = r8 | 6
            goto L2d
        L1d:
            r4 = r8 & 6
            if (r4 != 0) goto L2c
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L29
            r4 = 4
            goto L2a
        L29:
            r4 = 2
        L2a:
            r4 = r4 | r8
            goto L2d
        L2c:
            r4 = r8
        L2d:
            r6 = r36 & 2
            if (r6 == 0) goto L34
            r4 = r4 | 48
            goto L44
        L34:
            r6 = r8 & 48
            if (r6 != 0) goto L44
            boolean r6 = r3.changedInstance(r2)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r4 = r4 | r6
        L44:
            r6 = r36 & 4
            if (r6 == 0) goto L4b
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L5e
        L4b:
            r9 = r8 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L5e
            r9 = r29
            boolean r10 = r3.changed(r9)
            if (r10 == 0) goto L5a
            r10 = 256(0x100, float:3.59E-43)
            goto L5c
        L5a:
            r10 = 128(0x80, float:1.8E-43)
        L5c:
            r4 = r4 | r10
            goto L60
        L5e:
            r9 = r29
        L60:
            r10 = r36 & 8
            if (r10 == 0) goto L67
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7a
        L67:
            r12 = r8 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L7a
            r12 = r30
            boolean r13 = r3.changed(r12)
            if (r13 == 0) goto L76
            r13 = 2048(0x800, float:2.87E-42)
            goto L78
        L76:
            r13 = 1024(0x400, float:1.435E-42)
        L78:
            r4 = r4 | r13
            goto L7c
        L7a:
            r12 = r30
        L7c:
            r13 = r36 & 16
            if (r13 == 0) goto L83
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L83:
            r15 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L97
            r15 = r31
            boolean r16 = r3.changed(r15)
            if (r16 == 0) goto L92
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L92:
            r16 = 8192(0x2000, float:1.148E-41)
        L94:
            r4 = r4 | r16
            goto L99
        L97:
            r15 = r31
        L99:
            r16 = r36 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto La4
            r4 = r4 | r17
            r5 = r32
            goto Lb7
        La4:
            r17 = r8 & r17
            r5 = r32
            if (r17 != 0) goto Lb7
            boolean r17 = r3.changed(r5)
            if (r17 == 0) goto Lb3
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb3:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r4 = r4 | r17
        Lb7:
            r17 = r36 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lc0
            r4 = r4 | r18
            goto Ld1
        Lc0:
            r17 = r8 & r18
            if (r17 != 0) goto Ld1
            boolean r17 = r3.changedInstance(r7)
            if (r17 == 0) goto Lcd
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Lcf
        Lcd:
            r17 = 524288(0x80000, float:7.34684E-40)
        Lcf:
            r4 = r4 | r17
        Ld1:
            r17 = 599187(0x92493, float:8.3964E-40)
            r14 = r4 & r17
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r14 != r11) goto Lea
            boolean r11 = r3.getSkipping()
            if (r11 != 0) goto Le2
            goto Lea
        Le2:
            r3.skipToGroupEnd()
            r6 = r5
            r4 = r12
            r5 = r15
            goto L3fe
        Lea:
            if (r6 == 0) goto Lf1
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto Lf2
        Lf1:
            r6 = r9
        Lf2:
            r9 = 1
            if (r10 == 0) goto Lf6
            r12 = r9
        Lf6:
            if (r13 == 0) goto Lf9
            r15 = r9
        Lf9:
            if (r16 == 0) goto Lfc
            r5 = r9
        Lfc:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L108
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.SwipeToDismissBox (SwipeToDismissBox.kt:224)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r10, r11)
        L108:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r10 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r11 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r10, r11)
            java.lang.Object r0 = r3.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.unit.LayoutDirection r10 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r11 = 0
            if (r0 != r10) goto L124
            r0 = r9
            goto L125
        L124:
            r0 = r11
        L125:
            androidx.compose.material3.internal.AnchoredDraggableState r20 = r27.getAnchoredDraggableState$material3_release()
            androidx.compose.foundation.gestures.Orientation r21 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r5 == 0) goto L138
            androidx.compose.material3.SwipeToDismissBoxValue r10 = r27.getCurrentValue()
            androidx.compose.material3.SwipeToDismissBoxValue r13 = androidx.compose.material3.SwipeToDismissBoxValue.Settled
            if (r10 != r13) goto L138
            r22 = r9
            goto L13a
        L138:
            r22 = r11
        L13a:
            r25 = 24
            r26 = 0
            r23 = 0
            r24 = 0
            r19 = r6
            androidx.compose.ui.Modifier r10 = androidx.compose.material3.internal.AnchoredDraggableKt.anchoredDraggable$default(r19, r20, r21, r22, r23, r24, r25, r26)
            r13 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r14 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r13, r14)
            androidx.compose.ui.Alignment$Companion r13 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r13 = r13.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r13 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r13, r9)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r14, r9)
            int r16 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r11)
            androidx.compose.runtime.CompositionLocalMap r14 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r10 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r19 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r19.getConstructor()
            r32 = r5
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r19 = r6
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r5, r6)
            androidx.compose.runtime.Applier r5 = r3.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L18b
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L18b:
            r3.startReusableNode()
            boolean r5 = r3.getInserting()
            if (r5 == 0) goto L198
            r3.createNode(r11)
            goto L19b
        L198:
            r3.useNode()
        L19b:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r13, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r14, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetCompositeKeyHash()
            boolean r13 = r5.getInserting()
            if (r13 != 0) goto L1cb
            java.lang.Object r13 = r5.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r16)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 != 0) goto L1d9
        L1cb:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r16)
            r5.updateRememberedValue(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r16)
            r5.apply(r13, r11)
        L1d9:
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r10, r11)
            r5 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r10 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r5, r10)
            androidx.compose.foundation.layout.BoxScopeInstance r5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r5 = (androidx.compose.foundation.layout.BoxScope) r5
            r10 = -586717200(0xffffffffdd0767f0, float:-6.0981444E17)
            java.lang.String r11 = "C235@9549L71,239@9784L652,236@9629L817:SwipeToDismissBox.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r10, r11)
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
            androidx.compose.ui.Modifier r5 = r5.matchParentSize(r10)
            int r10 = r4 << 6
            r10 = r10 & 7168(0x1c00, float:1.0045E-41)
            java.lang.String r11 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            r13 = 693286680(0x2952b718, float:4.6788176E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r13, r11)
            androidx.compose.foundation.layout.Arrangement r11 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r11 = r11.getStart()
            androidx.compose.ui.Alignment$Companion r14 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r14 = r14.getTop()
            r13 = 0
            androidx.compose.ui.layout.MeasurePolicy r11 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r11, r14, r3, r13)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r14, r9)
            int r14 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r13)
            androidx.compose.runtime.CompositionLocalMap r13 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r21 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r8 = r21.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r7, r6)
            androidx.compose.runtime.Applier r7 = r3.getApplier()
            boolean r7 = r7 instanceof androidx.compose.runtime.Applier
            if (r7 != 0) goto L244
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L244:
            r3.startReusableNode()
            boolean r7 = r3.getInserting()
            if (r7 == 0) goto L251
            r3.createNode(r8)
            goto L254
        L251:
            r3.useNode()
        L254:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r11, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r13, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r11 = r7.getInserting()
            if (r11 != 0) goto L284
            java.lang.Object r11 = r7.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r11 != 0) goto L292
        L284:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r14)
            r7.updateRememberedValue(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r14)
            r7.apply(r11, r8)
        L292:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r5, r8)
            r5 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r7 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r5, r7)
            androidx.compose.foundation.layout.RowScopeInstance r5 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            int r7 = r10 >> 6
            r7 = r7 & 112(0x70, float:1.57E-43)
            r7 = r7 | 6
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r2.invoke(r5, r3, r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            androidx.compose.material3.internal.AnchoredDraggableState r7 = r27.getAnchoredDraggableState$material3_release()
            androidx.compose.foundation.gestures.Orientation r8 = androidx.compose.foundation.gestures.Orientation.Horizontal
            r10 = 396722910(0x17a582de, float:1.0695911E-24)
            java.lang.String r11 = "CC(remember):SwipeToDismissBox.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r10, r11)
            r10 = r4 & 7168(0x1c00, float:1.0045E-41)
            r11 = 2048(0x800, float:2.87E-42)
            if (r10 != r11) goto L2db
            r13 = 1
            goto L2dc
        L2db:
            r13 = 0
        L2dc:
            boolean r10 = r3.changed(r0)
            r10 = r10 | r13
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r4
            r13 = 16384(0x4000, float:2.2959E-41)
            if (r11 != r13) goto L2eb
            r13 = 1
            goto L2ec
        L2eb:
            r13 = 0
        L2ec:
            r10 = r10 | r13
            r11 = r4 & 14
            r13 = 4
            if (r11 != r13) goto L2f4
            r11 = 1
            goto L2f5
        L2f4:
            r11 = 0
        L2f5:
            r10 = r10 | r11
            java.lang.Object r11 = r3.rememberedValue()
            if (r10 != 0) goto L304
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L30f
        L304:
            androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1 r10 = new androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$1$1$1
            r10.<init>(r1, r12, r0, r15)
            r11 = r10
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r3.updateRememberedValue(r11)
        L30f:
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.Modifier r0 = androidx.compose.material3.internal.AnchoredDraggableKt.draggableAnchors(r5, r7, r8, r11)
            int r4 = r4 >> 9
            r4 = r4 & 7168(0x1c00, float:1.0045E-41)
            java.lang.String r5 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            r7 = 693286680(0x2952b718, float:4.6788176E-14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r7, r5)
            androidx.compose.foundation.layout.Arrangement r5 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r5 = r5.getStart()
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r7 = r7.getTop()
            r8 = 0
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r5, r7, r3, r8)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r7, r9)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r8)
            androidx.compose.runtime.CompositionLocalMap r8 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r9.getConstructor()
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r10, r6)
            androidx.compose.runtime.Applier r6 = r3.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L35e
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L35e:
            r3.startReusableNode()
            boolean r6 = r3.getInserting()
            if (r6 == 0) goto L36b
            r3.createNode(r9)
            goto L36e
        L36b:
            r3.useNode()
        L36e:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r5, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r8, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r8 = r6.getInserting()
            if (r8 != 0) goto L39e
            java.lang.Object r8 = r6.rememberedValue()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 != 0) goto L3ac
        L39e:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r6.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.apply(r7, r5)
        L3ac:
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r0, r5)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r5 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r5)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            int r4 = r4 >> 6
            r4 = r4 & 112(0x70, float:1.57E-43)
            r4 = r4 | 6
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r7 = r33
            r7.invoke(r0, r3, r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3f8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3f8:
            r6 = r32
            r4 = r12
            r5 = r15
            r9 = r19
        L3fe:
            androidx.compose.runtime.ScopeUpdateScope r10 = r3.endRestartGroup()
            if (r10 == 0) goto L41a
            androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2 r11 = new androidx.compose.material3.SwipeToDismissBoxKt$SwipeToDismissBox$2
            r0 = r11
            r1 = r27
            r2 = r28
            r3 = r9
            r7 = r33
            r8 = r35
            r9 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L41a:
            return
    }

    public static final /* synthetic */ float access$getDismissVelocityThreshold$p() {
            float r0 = androidx.compose.material3.SwipeToDismissBoxKt.DismissVelocityThreshold
            return r0
    }

    public static final androidx.compose.material3.SwipeToDismissBoxState rememberSwipeToDismissBoxState(androidx.compose.material3.SwipeToDismissBoxValue r10, kotlin.jvm.functions.Function1<? super androidx.compose.material3.SwipeToDismissBoxValue, java.lang.Boolean> r11, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            java.lang.String r0 = "C(rememberSwipeToDismissBoxState)P(1)185@7607L19,187@7687L7,195@7929L102,188@7706L325:SwipeToDismissBox.kt#uh7d8r"
            r1 = -246335487(0xfffffffff1513801, float:-1.03600115E30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            if (r0 == 0) goto Le
            androidx.compose.material3.SwipeToDismissBoxValue r10 = androidx.compose.material3.SwipeToDismissBoxValue.Settled
        Le:
            r0 = r15 & 2
            if (r0 == 0) goto L16
            androidx.compose.material3.SwipeToDismissBoxKt$rememberSwipeToDismissBoxState$1 r11 = androidx.compose.material3.SwipeToDismissBoxKt$rememberSwipeToDismissBoxState$1.INSTANCE
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
        L16:
            r0 = 4
            r15 = r15 & r0
            r2 = 6
            if (r15 == 0) goto L21
            androidx.compose.material3.SwipeToDismissBoxDefaults r12 = androidx.compose.material3.SwipeToDismissBoxDefaults.INSTANCE
            kotlin.jvm.functions.Function1 r12 = r12.getPositionalThreshold(r13, r2)
        L21:
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L2d
            r15 = -1
            java.lang.String r3 = "androidx.compose.material3.rememberSwipeToDismissBoxState (SwipeToDismissBox.kt:186)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r15, r3)
        L2d:
            androidx.compose.runtime.ProvidableCompositionLocal r15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r15 = (androidx.compose.runtime.CompositionLocal) r15
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r3)
            java.lang.Object r15 = r13.consume(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.ui.unit.Density r15 = (androidx.compose.ui.unit.Density) r15
            r1 = 0
            java.lang.Object[] r3 = new java.lang.Object[r1]
            androidx.compose.material3.SwipeToDismissBoxState$Companion r4 = androidx.compose.material3.SwipeToDismissBoxState.Companion
            androidx.compose.runtime.saveable.Saver r4 = r4.Saver(r11, r12, r15)
            r5 = -1333458863(0xffffffffb0850851, float:-9.679387E-10)
            java.lang.String r6 = "CC(remember):SwipeToDismissBox.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r5, r6)
            r5 = r14 & 14
            r2 = r2 ^ r5
            r5 = 1
            if (r2 <= r0) goto L61
            boolean r2 = r13.changed(r10)
            if (r2 != 0) goto L65
        L61:
            r2 = r14 & 6
            if (r2 != r0) goto L67
        L65:
            r0 = r5
            goto L68
        L67:
            r0 = r1
        L68:
            boolean r2 = r13.changed(r15)
            r0 = r0 | r2
            r2 = r14 & 112(0x70, float:1.57E-43)
            r2 = r2 ^ 48
            r6 = 32
            if (r2 <= r6) goto L7b
            boolean r2 = r13.changed(r11)
            if (r2 != 0) goto L7f
        L7b:
            r2 = r14 & 48
            if (r2 != r6) goto L81
        L7f:
            r2 = r5
            goto L82
        L81:
            r2 = r1
        L82:
            r0 = r0 | r2
            r2 = r14 & 896(0x380, float:1.256E-42)
            r2 = r2 ^ 384(0x180, float:5.38E-43)
            r6 = 256(0x100, float:3.59E-43)
            if (r2 <= r6) goto L91
            boolean r2 = r13.changed(r12)
            if (r2 != 0) goto L95
        L91:
            r14 = r14 & 384(0x180, float:5.38E-43)
            if (r14 != r6) goto L96
        L95:
            r1 = r5
        L96:
            r14 = r0 | r1
            java.lang.Object r0 = r13.rememberedValue()
            if (r14 != 0) goto La6
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r0 != r14) goto Lb1
        La6:
            androidx.compose.material3.SwipeToDismissBoxKt$rememberSwipeToDismissBoxState$2$1 r14 = new androidx.compose.material3.SwipeToDismissBoxKt$rememberSwipeToDismissBoxState$2$1
            r14.<init>(r10, r15, r11, r12)
            r0 = r14
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r13.updateRememberedValue(r0)
        Lb1:
            r6 = r0
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r8 = 0
            r9 = 4
            r5 = 0
            r7 = r13
            java.lang.Object r10 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.material3.SwipeToDismissBoxState r10 = (androidx.compose.material3.SwipeToDismissBoxState) r10
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto Lca
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lca:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r10
    }
}
