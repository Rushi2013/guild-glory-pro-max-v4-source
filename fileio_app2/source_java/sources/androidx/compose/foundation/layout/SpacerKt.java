package androidx.compose.foundation.layout;
/* compiled from: Spacer.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Spacer", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SpacerKt {
    public static final void Spacer(androidx.compose.ui.Modifier r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(Spacer)39@1433L64:Spacer.kt#2w3rfo"
            r1 = -72882467(0xfffffffffba7e6dd, float:-1.743592E36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.layout.Spacer (Spacer.kt:38)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            androidx.compose.foundation.layout.SpacerMeasurePolicy r7 = androidx.compose.foundation.layout.SpacerMeasurePolicy.INSTANCE
            r0 = 544976794(0x207baf9a, float:2.1318629E-19)
            java.lang.String r1 = "CC(Layout)P(1)125@4862L23,128@5013L385:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r0, r1)
            r0 = 0
            int r0 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r6, r0)
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r6, r5)
            androidx.compose.runtime.CompositionLocalMap r1 = r6.getCurrentCompositionLocalMap()
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r2 = r2.getConstructor()
            r3 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            java.lang.String r4 = "CC(ReusableComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r3, r4)
            androidx.compose.runtime.Applier r3 = r6.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L44
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L44:
            r6.startReusableNode()
            boolean r3 = r6.getInserting()
            if (r3 == 0) goto L51
            r6.createNode(r2)
            goto L54
        L51:
            r6.useNode()
        L54:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r6)
            androidx.compose.ui.layout.MeasurePolicy r7 = (androidx.compose.ui.layout.MeasurePolicy) r7
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r7, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r1, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r5, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r7 = r2.getInserting()
            if (r7 != 0) goto L8f
            java.lang.Object r7 = r2.rememberedValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r1)
            if (r7 != 0) goto L9d
        L8f:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r2.updateRememberedValue(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r2.apply(r7, r5)
        L9d:
            r6.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Laf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Laf:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            return
    }
}
