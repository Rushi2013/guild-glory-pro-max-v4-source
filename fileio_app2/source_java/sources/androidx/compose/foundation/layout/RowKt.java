package androidx.compose.foundation.layout;
/* compiled from: Row.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aJ\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u0012H\u0087\b¢\u0006\u0002\u0010\u0013\u001a5\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0019H\u0000¢\u0006\u0002\u0010\u001d\u001a\u001d\u0010\u001e\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u001f\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006 "}, d2 = {"DefaultRowMeasurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "getDefaultRowMeasurePolicy$annotations", "()V", "getDefaultRowMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "Row", "", "modifier", "Landroidx/compose/ui/Modifier;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "createRowConstraints", "Landroidx/compose/ui/unit/Constraints;", "isPrioritizing", "", "mainAxisMin", "", "crossAxisMin", "mainAxisMax", "crossAxisMax", "(ZIIII)J", "rowMeasurePolicy", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RowKt {
    private static final androidx.compose.ui.layout.MeasurePolicy DefaultRowMeasurePolicy = null;

    static {
            androidx.compose.foundation.layout.RowMeasurePolicy r0 = new androidx.compose.foundation.layout.RowMeasurePolicy
            androidx.compose.foundation.layout.Arrangement r1 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r1.getStart()
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r2 = r2.getTop()
            r0.<init>(r1, r2)
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            androidx.compose.foundation.layout.RowKt.DefaultRowMeasurePolicy = r0
            return
    }

    public static final void Row(androidx.compose.ui.Modifier r3, androidx.compose.foundation.layout.Arrangement.Horizontal r4, androidx.compose.ui.Alignment.Vertical r5, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            r0 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r1 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            r0 = r9 & 1
            if (r0 == 0) goto L10
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
        L10:
            r0 = r9 & 2
            if (r0 == 0) goto L1a
            androidx.compose.foundation.layout.Arrangement r4 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r4 = r4.getStart()
        L1a:
            r9 = r9 & 4
            if (r9 == 0) goto L24
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r5 = r5.getTop()
        L24:
            int r9 = r8 >> 3
            r9 = r9 & 126(0x7e, float:1.77E-43)
            androidx.compose.ui.layout.MeasurePolicy r4 = rowMeasurePolicy(r4, r5, r7, r9)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r5, r9)
            r5 = 0
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r7, r5)
            androidx.compose.runtime.CompositionLocalMap r9 = r7.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r7, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r0 = r0.getConstructor()
            r1 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r2)
            androidx.compose.runtime.Applier r1 = r7.getApplier()
            boolean r1 = r1 instanceof androidx.compose.runtime.Applier
            if (r1 != 0) goto L5a
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L5a:
            r7.startReusableNode()
            boolean r1 = r7.getInserting()
            if (r1 == 0) goto L67
            r7.createNode(r0)
            goto L6a
        L67:
            r7.useNode()
        L6a:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r4, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r9, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r9 = r0.getInserting()
            if (r9 != 0) goto L9a
            java.lang.Object r9 = r0.rememberedValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
            if (r9 != 0) goto La8
        L9a:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r0.updateRememberedValue(r9)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.apply(r5, r4)
        La8:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r3, r4)
            r3 = -407840262(0xffffffffe7b0d9fa, float:-1.6703149E24)
            java.lang.String r4 = "C101@5126L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r3, r4)
            androidx.compose.foundation.layout.RowScopeInstance r3 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            int r4 = r8 >> 6
            r4 = r4 & 112(0x70, float:1.57E-43)
            r4 = r4 | 6
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r6.invoke(r3, r7, r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r7.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return
    }

    public static final long createRowConstraints(boolean r0, int r1, int r2, int r3, int r4) {
            if (r0 != 0) goto L7
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r1, r3, r2, r4)
            goto Ld
        L7:
            androidx.compose.ui.unit.Constraints$Companion r0 = androidx.compose.ui.unit.Constraints.Companion
            long r0 = r0.m6261fitPrioritizingWidthZbe2FdA(r1, r3, r2, r4)
        Ld:
            return r0
    }

    public static final androidx.compose.ui.layout.MeasurePolicy getDefaultRowMeasurePolicy() {
            androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.RowKt.DefaultRowMeasurePolicy
            return r0
    }

    public static /* synthetic */ void getDefaultRowMeasurePolicy$annotations() {
            return
    }

    public static final androidx.compose.ui.layout.MeasurePolicy rowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.Horizontal r5, androidx.compose.ui.Alignment.Vertical r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(rowMeasurePolicy):Row.kt#2w3rfo"
            r1 = -837807694(0xffffffffce1011b2, float:-6.042697E8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:122)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r0.getStart()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L38
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getTop()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L38
            r5 = -849081669(0xffffffffcd640abb, float:-2.3911928E8)
            r7.startReplaceGroup(r5)
            r7.endReplaceGroup()
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.RowKt.DefaultRowMeasurePolicy
            goto L97
        L38:
            r0 = -849030798(0xffffffffcd64d172, float:-2.3993322E8)
            r7.startReplaceGroup(r0)
            java.lang.String r0 = "125@5803L224"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r0)
            r0 = -1828503104(0xffffffff930341c0, float:-1.6566942E-27)
            java.lang.String r1 = "CC(remember):Row.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            r0 = r8 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L5a
            boolean r0 = r7.changed(r5)
            if (r0 != 0) goto L5e
        L5a:
            r0 = r8 & 6
            if (r0 != r3) goto L60
        L5e:
            r0 = r2
            goto L61
        L60:
            r0 = r1
        L61:
            r3 = r8 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            if (r3 <= r4) goto L6f
            boolean r3 = r7.changed(r6)
            if (r3 != 0) goto L73
        L6f:
            r8 = r8 & 48
            if (r8 != r4) goto L74
        L73:
            r1 = r2
        L74:
            r8 = r0 | r1
            java.lang.Object r0 = r7.rememberedValue()
            if (r8 != 0) goto L84
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r0 != r8) goto L8c
        L84:
            androidx.compose.foundation.layout.RowMeasurePolicy r0 = new androidx.compose.foundation.layout.RowMeasurePolicy
            r0.<init>(r5, r6)
            r7.updateRememberedValue(r0)
        L8c:
            androidx.compose.foundation.layout.RowMeasurePolicy r0 = (androidx.compose.foundation.layout.RowMeasurePolicy) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r7.endReplaceGroup()
            r5 = r0
            androidx.compose.ui.layout.MeasurePolicy r5 = (androidx.compose.ui.layout.MeasurePolicy) r5
        L97:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto La0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La0:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return r5
    }
}
