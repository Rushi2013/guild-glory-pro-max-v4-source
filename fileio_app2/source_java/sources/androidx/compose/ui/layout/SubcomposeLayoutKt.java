package androidx.compose.ui.layout;
/* compiled from: SubcomposeLayout.kt */
@kotlin.Metadata(d1 = {"\u0000A\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0001\u001a6\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\r\u001a>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\u0010\u001a\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0015"}, d2 = {"ReusedSlotId", "androidx/compose/ui/layout/SubcomposeLayoutKt$ReusedSlotId$1", "Landroidx/compose/ui/layout/SubcomposeLayoutKt$ReusedSlotId$1;", "SubcomposeLayout", "", "modifier", "Landroidx/compose/ui/Modifier;", "measurePolicy", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/SubcomposeMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "state", "Landroidx/compose/ui/layout/SubcomposeLayoutState;", "(Landroidx/compose/ui/layout/SubcomposeLayoutState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "SubcomposeSlotReusePolicy", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "maxSlotsToRetainForReuse", "", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SubcomposeLayoutKt {
    private static final androidx.compose.ui.layout.SubcomposeLayoutKt$ReusedSlotId$1 ReusedSlotId = null;

    static {
            androidx.compose.ui.layout.SubcomposeLayoutKt$ReusedSlotId$1 r0 = new androidx.compose.ui.layout.SubcomposeLayoutKt$ReusedSlotId$1
            r0.<init>()
            androidx.compose.ui.layout.SubcomposeLayoutKt.ReusedSlotId = r0
            return
    }

    public static final void SubcomposeLayout(androidx.compose.ui.Modifier r7, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.SubcomposeMeasureScope, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
            r0 = -1298353104(0xffffffffb29cb430, float:-1.824273E-8)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            java.lang.String r1 = "C(SubcomposeLayout)P(1)80@3810L36,79@3776L144:SubcomposeLayout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r11 & 1
            if (r1 == 0) goto L13
            r2 = r10 | 6
            goto L23
        L13:
            r2 = r10 & 6
            if (r2 != 0) goto L22
            boolean r2 = r9.changed(r7)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r10
            goto L23
        L22:
            r2 = r10
        L23:
            r3 = r11 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r3 = r10 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r9.changedInstance(r8)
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
            if (r3 != r4) goto L4b
            boolean r3 = r9.getSkipping()
            if (r3 != 0) goto L47
            goto L4b
        L47:
            r9.skipToGroupEnd()
            goto L93
        L4b:
            if (r1 == 0) goto L51
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
        L51:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5d
            r1 = -1
            java.lang.String r3 = "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:78)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L5d:
            r0 = -1663495477(0xffffffff9cd912cb, float:-1.4364713E-21)
            java.lang.String r1 = "CC(remember):SubcomposeLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r0, r1)
            java.lang.Object r0 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L79
            androidx.compose.ui.layout.SubcomposeLayoutState r0 = new androidx.compose.ui.layout.SubcomposeLayoutState
            r0.<init>()
            r9.updateRememberedValue(r0)
        L79:
            r1 = r0
            androidx.compose.ui.layout.SubcomposeLayoutState r1 = (androidx.compose.ui.layout.SubcomposeLayoutState) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            int r0 = r2 << 3
            r5 = r0 & 1008(0x3f0, float:1.413E-42)
            r6 = 0
            r2 = r7
            r3 = r8
            r4 = r9
            SubcomposeLayout(r1, r2, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L93
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L93:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto La3
            androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$2 r0 = new androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$2
            r0.<init>(r7, r8, r10, r11)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r9.updateScope(r0)
        La3:
            return
    }

    public static final void SubcomposeLayout(androidx.compose.ui.layout.SubcomposeLayoutState r8, androidx.compose.ui.Modifier r9, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.SubcomposeMeasureScope, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            r0 = -511989831(0xffffffffe17ba7b9, float:-2.9013865E20)
            androidx.compose.runtime.Composer r11 = r11.startRestartGroup(r0)
            java.lang.String r1 = "C(SubcomposeLayout)P(2,1)113@5266L23,114@5319L28,117@5475L487:SubcomposeLayout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L13
            r1 = r12 | 6
            goto L23
        L13:
            r1 = r12 & 6
            if (r1 != 0) goto L22
            boolean r1 = r11.changedInstance(r8)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r12
            goto L23
        L22:
            r1 = r12
        L23:
            r2 = r13 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r3 = r12 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r11.changed(r9)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r1 = r1 | r3
        L3a:
            r3 = r13 & 4
            if (r3 == 0) goto L41
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r3 = r12 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L51
            boolean r3 = r11.changedInstance(r10)
            if (r3 == 0) goto L4e
            r3 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r3 = 128(0x80, float:1.8E-43)
        L50:
            r1 = r1 | r3
        L51:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r3 != r4) goto L64
            boolean r3 = r11.getSkipping()
            if (r3 != 0) goto L5e
            goto L64
        L5e:
            r11.skipToGroupEnd()
        L61:
            r3 = r9
            goto L15f
        L64:
            if (r2 == 0) goto L6a
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
        L6a:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L76
            r2 = -1
            java.lang.String r3 = "androidx.compose.ui.layout.SubcomposeLayout (SubcomposeLayout.kt:112)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L76:
            r0 = 0
            int r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r11, r0)
            androidx.compose.runtime.CompositionContext r2 = androidx.compose.runtime.ComposablesKt.rememberCompositionContext(r11, r0)
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r11, r9)
            androidx.compose.runtime.CompositionLocalMap r4 = r11.getCurrentCompositionLocalMap()
            androidx.compose.ui.node.LayoutNode$Companion r5 = androidx.compose.ui.node.LayoutNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor$ui_release()
            r6 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            java.lang.String r7 = "CC(ReusableComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r6, r7)
            androidx.compose.runtime.Applier r6 = r11.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto La0
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        La0:
            r11.startReusableNode()
            boolean r6 = r11.getInserting()
            if (r6 == 0) goto Lad
            r11.createNode(r5)
            goto Lb0
        Lad:
            r11.useNode()
        Lb0:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r11)
            kotlin.jvm.functions.Function2 r6 = r8.getSetRoot$ui_release()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r8, r6)
            kotlin.jvm.functions.Function2 r6 = r8.getSetCompositionContext$ui_release()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            kotlin.jvm.functions.Function2 r2 = r8.getSetMeasurePolicy$ui_release()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r10, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r3 = r5.getInserting()
            if (r3 != 0) goto Lf5
            java.lang.Object r3 = r5.rememberedValue()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L103
        Lf5:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r5.updateRememberedValue(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.apply(r1, r2)
        L103:
            r11.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            boolean r1 = r11.getSkipping()
            if (r1 != 0) goto L14b
            r1 = -26580342(0xfffffffffe6a6a8a, float:-7.7898133E37)
            r11.startReplaceGroup(r1)
            java.lang.String r1 = "130@6019L54,130@6008L65"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = -1663424771(0xffffffff9cda26fd, float:-1.4436108E-21)
            java.lang.String r2 = "CC(remember):SubcomposeLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r2)
            boolean r1 = r11.changedInstance(r8)
            java.lang.Object r2 = r11.rememberedValue()
            if (r1 != 0) goto L134
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L13f
        L134:
            androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$4$1 r1 = new androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$4$1
            r1.<init>(r8)
            r2 = r1
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r11.updateRememberedValue(r2)
        L13f:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            androidx.compose.runtime.EffectsKt.SideEffect(r2, r11, r0)
            r11.endReplaceGroup()
            goto L154
        L14b:
            r0 = -26502501(0xfffffffffe6b9a9b, float:-7.8292834E37)
            r11.startReplaceGroup(r0)
            r11.endReplaceGroup()
        L154:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L61
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L61
        L15f:
            androidx.compose.runtime.ScopeUpdateScope r9 = r11.endRestartGroup()
            if (r9 == 0) goto L174
            androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$5 r11 = new androidx.compose.ui.layout.SubcomposeLayoutKt$SubcomposeLayout$5
            r1 = r11
            r2 = r8
            r4 = r10
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r9.updateScope(r11)
        L174:
            return
    }

    public static final androidx.compose.ui.layout.SubcomposeSlotReusePolicy SubcomposeSlotReusePolicy(int r1) {
            androidx.compose.ui.layout.FixedCountSubcomposeSlotReusePolicy r0 = new androidx.compose.ui.layout.FixedCountSubcomposeSlotReusePolicy
            r0.<init>(r1)
            androidx.compose.ui.layout.SubcomposeSlotReusePolicy r0 = (androidx.compose.ui.layout.SubcomposeSlotReusePolicy) r0
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.SubcomposeLayoutKt$ReusedSlotId$1 access$getReusedSlotId$p() {
            androidx.compose.ui.layout.SubcomposeLayoutKt$ReusedSlotId$1 r0 = androidx.compose.ui.layout.SubcomposeLayoutKt.ReusedSlotId
            return r0
    }
}
