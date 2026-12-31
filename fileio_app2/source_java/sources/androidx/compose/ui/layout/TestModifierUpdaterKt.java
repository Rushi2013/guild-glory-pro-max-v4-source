package androidx.compose.ui.layout;
/* compiled from: TestModifierUpdater.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"TestModifierUpdaterLayout", "", "onAttached", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/TestModifierUpdater;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TestModifierUpdaterKt {
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.ERROR, message = "It is a test API, do not use it in the real applications")
    public static final void TestModifierUpdaterLayout(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.TestModifierUpdater, kotlin.Unit> r5, androidx.compose.runtime.Composer r6, int r7) {
            r0 = -1673066036(0xffffffff9c4709cc, float:-6.585624E-22)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            java.lang.String r1 = "C(TestModifierUpdaterLayout)50@1816L23,54@1971L330:TestModifierUpdater.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r7 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r6.changedInstance(r5)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r7
            goto L1d
        L1c:
            r1 = r7
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r2 = r6.getSkipping()
            if (r2 != 0) goto L28
            goto L2d
        L28:
            r6.skipToGroupEnd()
            goto Lb9
        L2d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L39
            r2 = -1
            java.lang.String r3 = "androidx.compose.ui.layout.TestModifierUpdaterLayout (TestModifierUpdater.kt:49)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L39:
            r0 = 0
            int r0 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r6, r0)
            androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$1 r1 = androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$measurePolicy$1.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r1 = (androidx.compose.ui.layout.MeasurePolicy) r1
            androidx.compose.ui.node.LayoutNode$Companion r2 = androidx.compose.ui.node.LayoutNode.Companion
            kotlin.jvm.functions.Function0 r2 = r2.getConstructor$ui_release()
            r3 = 1886828752(0x7076b8d0, float:3.0542695E29)
            java.lang.String r4 = "CC(ComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r3, r4)
            androidx.compose.runtime.Applier r3 = r6.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L5b
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L5b:
            r6.startNode()
            boolean r3 = r6.getInserting()
            if (r3 == 0) goto L68
            r6.createNode(r2)
            goto L6b
        L68:
            r6.useNode()
        L6b:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r1, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r2.getInserting()
            if (r3 != 0) goto L92
            java.lang.Object r3 = r2.rememberedValue()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto La0
        L92:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r2.updateRememberedValue(r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.apply(r0, r1)
        La0:
            androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$1$1 r0 = new androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$1$1
            r0.<init>(r5)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.runtime.Updater.m3337initimpl(r2, r0)
            r6.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb9:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto Lc9
            androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$2 r0 = new androidx.compose.ui.layout.TestModifierUpdaterKt$TestModifierUpdaterLayout$2
            r0.<init>(r5, r7)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r6.updateScope(r0)
        Lc9:
            return
    }
}
