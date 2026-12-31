package androidx.compose.foundation.layout;
/* compiled from: Box.kt */
@kotlin.Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001aJ\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u00102\u001c\u0010\u001a\u001a\u0018\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00140\u001b¢\u0006\u0002\b\u001d¢\u0006\u0002\b\u001eH\u0087\b¢\u0006\u0002\u0010\u001f\u001a,\u0010 \u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001`\b2\u0006\u0010\u0019\u001a\u00020\u0010H\u0002\u001a\u0018\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0010H\u0001\u001a\u001d\u0010#\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010$\u001a<\u0010%\u001a\u00020\u0014*\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u0010\"\u001a\u00020\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0002\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"*\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001`\bX\u0082\u0004¢\u0006\u0002\n\u0000\"*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001`\bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u0018\u0010\u000f\u001a\u00020\u0010*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006/"}, d2 = {"DefaultBoxMeasurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "EmptyBoxMeasurePolicy", "getEmptyBoxMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "cache1", "Ljava/util/HashMap;", "Landroidx/compose/ui/Alignment;", "Lkotlin/collections/HashMap;", "cache2", "boxChildDataNode", "Landroidx/compose/foundation/layout/BoxChildDataNode;", "Landroidx/compose/ui/layout/Measurable;", "getBoxChildDataNode", "(Landroidx/compose/ui/layout/Measurable;)Landroidx/compose/foundation/layout/BoxChildDataNode;", "matchesParentSize", "", "getMatchesParentSize", "(Landroidx/compose/ui/layout/Measurable;)Z", "Box", "", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "contentAlignment", "propagateMinConstraints", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "cacheFor", "maybeCachedBoxMeasurePolicy", "alignment", "rememberBoxMeasurePolicy", "(Landroidx/compose/ui/Alignment;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/layout/MeasurePolicy;", "placeInBox", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "placeable", "Landroidx/compose/ui/layout/Placeable;", "measurable", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "boxWidth", "", "boxHeight", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BoxKt {
    private static final androidx.compose.ui.layout.MeasurePolicy DefaultBoxMeasurePolicy = null;
    private static final androidx.compose.ui.layout.MeasurePolicy EmptyBoxMeasurePolicy = null;
    private static final java.util.HashMap<androidx.compose.ui.Alignment, androidx.compose.ui.layout.MeasurePolicy> cache1 = null;
    private static final java.util.HashMap<androidx.compose.ui.Alignment, androidx.compose.ui.layout.MeasurePolicy> cache2 = null;

    static {
            r0 = 1
            java.util.HashMap r0 = cacheFor(r0)
            androidx.compose.foundation.layout.BoxKt.cache1 = r0
            r0 = 0
            java.util.HashMap r1 = cacheFor(r0)
            androidx.compose.foundation.layout.BoxKt.cache2 = r1
            androidx.compose.foundation.layout.BoxMeasurePolicy r1 = new androidx.compose.foundation.layout.BoxMeasurePolicy
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            r1.<init>(r2, r0)
            androidx.compose.ui.layout.MeasurePolicy r1 = (androidx.compose.ui.layout.MeasurePolicy) r1
            androidx.compose.foundation.layout.BoxKt.DefaultBoxMeasurePolicy = r1
            androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1 r0 = androidx.compose.foundation.layout.BoxKt$EmptyBoxMeasurePolicy$1.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            androidx.compose.foundation.layout.BoxKt.EmptyBoxMeasurePolicy = r0
            return
    }

    public static final void Box(androidx.compose.ui.Modifier r7, androidx.compose.runtime.Composer r8, int r9) {
            r0 = -211209833(0xfffffffff3693197, float:-1.8475509E31)
            androidx.compose.runtime.Composer r8 = r8.startRestartGroup(r0)
            java.lang.String r1 = "C(Box)237@9098L66:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r9 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r8.changed(r7)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r9
            goto L1d
        L1c:
            r1 = r9
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r2 = r8.getSkipping()
            if (r2 != 0) goto L28
            goto L2d
        L28:
            r8.skipToGroupEnd()
            goto Ld2
        L2d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L39
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.layout.Box (Box.kt:236)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L39:
            androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.BoxKt.EmptyBoxMeasurePolicy
            r1 = 544976794(0x207baf9a, float:2.1318629E-19)
            java.lang.String r2 = "CC(Layout)P(1)125@4862L23,128@5013L385:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r2)
            r1 = 0
            int r1 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r1)
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r7)
            androidx.compose.runtime.CompositionLocalMap r3 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor()
            r5 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            java.lang.String r6 = "CC(ReusableComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r5, r6)
            androidx.compose.runtime.Applier r5 = r8.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L69
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L69:
            r8.startReusableNode()
            boolean r5 = r8.getInserting()
            if (r5 == 0) goto L76
            r8.createNode(r4)
            goto L79
        L76:
            r8.useNode()
        L79:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r2, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetCompositeKeyHash()
            boolean r2 = r4.getInserting()
            if (r2 != 0) goto Lb2
            java.lang.Object r2 = r4.rememberedValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto Lc0
        Lb2:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r4.updateRememberedValue(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4.apply(r1, r0)
        Lc0:
            r8.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Ld2
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld2:
            androidx.compose.runtime.ScopeUpdateScope r8 = r8.endRestartGroup()
            if (r8 == 0) goto Le2
            androidx.compose.foundation.layout.BoxKt$Box$2 r0 = new androidx.compose.foundation.layout.BoxKt$Box$2
            r0.<init>(r7, r9)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r8.updateScope(r0)
        Le2:
            return
    }

    public static final void Box(androidx.compose.ui.Modifier r3, androidx.compose.ui.Alignment r4, boolean r5, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.BoxScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            r0 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r1 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            r0 = r9 & 1
            if (r0 == 0) goto L10
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
        L10:
            r0 = r9 & 2
            if (r0 == 0) goto L1a
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getTopStart()
        L1a:
            r9 = r9 & 4
            r0 = 0
            if (r9 == 0) goto L20
            r5 = r0
        L20:
            androidx.compose.ui.layout.MeasurePolicy r4 = maybeCachedBoxMeasurePolicy(r4, r5)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r9 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r5, r9)
            int r5 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r7, r0)
            androidx.compose.runtime.CompositionLocalMap r9 = r7.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r7, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r0 = r0.getConstructor()
            r1 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r2)
            androidx.compose.runtime.Applier r1 = r7.getApplier()
            boolean r1 = r1 instanceof androidx.compose.runtime.Applier
            if (r1 != 0) goto L51
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L51:
            r7.startReusableNode()
            boolean r1 = r7.getInserting()
            if (r1 == 0) goto L5e
            r7.createNode(r0)
            goto L61
        L5e:
            r7.useNode()
        L61:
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
            if (r9 != 0) goto L91
            java.lang.Object r9 = r0.rememberedValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r1)
            if (r9 != 0) goto L9f
        L91:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r0.updateRememberedValue(r9)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.apply(r5, r4)
        L9f:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r3, r4)
            r3 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r4 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r3, r4)
            androidx.compose.foundation.layout.BoxScopeInstance r3 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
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

    public static final /* synthetic */ boolean access$getMatchesParentSize(androidx.compose.ui.layout.Measurable r0) {
            boolean r0 = getMatchesParentSize(r0)
            return r0
    }

    public static final /* synthetic */ void access$placeInBox(androidx.compose.ui.layout.Placeable.PlacementScope r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.ui.layout.Measurable r2, androidx.compose.ui.unit.LayoutDirection r3, int r4, int r5, androidx.compose.ui.Alignment r6) {
            placeInBox(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    private static final java.util.HashMap<androidx.compose.ui.Alignment, androidx.compose.ui.layout.MeasurePolicy> cacheFor(boolean r2) {
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 9
            r0.<init>(r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopCenter()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopEnd()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenterStart()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenter()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getCenterEnd()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getBottomStart()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getBottomCenter()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getBottomEnd()
            cacheFor$lambda$1$putAlignment(r0, r2, r1)
            return r0
    }

    private static final void cacheFor$lambda$1$putAlignment(java.util.HashMap<androidx.compose.ui.Alignment, androidx.compose.ui.layout.MeasurePolicy> r1, boolean r2, androidx.compose.ui.Alignment r3) {
            androidx.compose.foundation.layout.BoxMeasurePolicy r0 = new androidx.compose.foundation.layout.BoxMeasurePolicy
            r0.<init>(r3, r2)
            r1.put(r3, r0)
            return
    }

    private static final androidx.compose.foundation.layout.BoxChildDataNode getBoxChildDataNode(androidx.compose.ui.layout.Measurable r1) {
            java.lang.Object r1 = r1.getParentData()
            boolean r0 = r1 instanceof androidx.compose.foundation.layout.BoxChildDataNode
            if (r0 == 0) goto Lb
            androidx.compose.foundation.layout.BoxChildDataNode r1 = (androidx.compose.foundation.layout.BoxChildDataNode) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public static final androidx.compose.ui.layout.MeasurePolicy getEmptyBoxMeasurePolicy() {
            androidx.compose.ui.layout.MeasurePolicy r0 = androidx.compose.foundation.layout.BoxKt.EmptyBoxMeasurePolicy
            return r0
    }

    private static final boolean getMatchesParentSize(androidx.compose.ui.layout.Measurable r0) {
            androidx.compose.foundation.layout.BoxChildDataNode r0 = getBoxChildDataNode(r0)
            if (r0 == 0) goto Lb
            boolean r0 = r0.getMatchParentSize()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }

    public static final androidx.compose.ui.layout.MeasurePolicy maybeCachedBoxMeasurePolicy(androidx.compose.ui.Alignment r1, boolean r2) {
            if (r2 == 0) goto L5
            java.util.HashMap<androidx.compose.ui.Alignment, androidx.compose.ui.layout.MeasurePolicy> r0 = androidx.compose.foundation.layout.BoxKt.cache1
            goto L7
        L5:
            java.util.HashMap<androidx.compose.ui.Alignment, androidx.compose.ui.layout.MeasurePolicy> r0 = androidx.compose.foundation.layout.BoxKt.cache2
        L7:
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
            if (r0 != 0) goto L16
            androidx.compose.foundation.layout.BoxMeasurePolicy r0 = new androidx.compose.foundation.layout.BoxMeasurePolicy
            r0.<init>(r1, r2)
            androidx.compose.ui.layout.MeasurePolicy r0 = (androidx.compose.ui.layout.MeasurePolicy) r0
        L16:
            return r0
    }

    private static final void placeInBox(androidx.compose.ui.layout.Placeable.PlacementScope r13, androidx.compose.ui.layout.Placeable r14, androidx.compose.ui.layout.Measurable r15, androidx.compose.ui.unit.LayoutDirection r16, int r17, int r18, androidx.compose.ui.Alignment r19) {
            androidx.compose.foundation.layout.BoxChildDataNode r0 = getBoxChildDataNode(r15)
            if (r0 == 0) goto Lf
            androidx.compose.ui.Alignment r0 = r0.getAlignment()
            if (r0 != 0) goto Ld
            goto Lf
        Ld:
            r1 = r0
            goto L11
        Lf:
            r1 = r19
        L11:
            int r0 = r14.getWidth()
            int r2 = r14.getHeight()
            long r2 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r2)
            long r4 = androidx.compose.ui.unit.IntSizeKt.IntSize(r17, r18)
            r6 = r16
            long r8 = r1.mo3445alignKFBX0sM(r2, r4, r6)
            r11 = 2
            r12 = 0
            r10 = 0
            r6 = r13
            r7 = r14
            androidx.compose.ui.layout.Placeable.PlacementScope.m5239place70tqf50$default(r6, r7, r8, r10, r11, r12)
            return
    }

    public static final androidx.compose.ui.layout.MeasurePolicy rememberBoxMeasurePolicy(androidx.compose.ui.Alignment r5, boolean r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(rememberBoxMeasurePolicy):Box.kt#2w3rfo"
            r1 = 56522820(0x35e7844, float:6.5377995E-37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.layout.rememberBoxMeasurePolicy (Box.kt:113)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getTopStart()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L2e
            if (r6 != 0) goto L2e
            r5 = -1710139705(0xffffffff9a1156c7, float:-3.0055395E-23)
            r7.startReplaceGroup(r5)
            r7.endReplaceGroup()
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.BoxKt.DefaultBoxMeasurePolicy
            goto L8d
        L2e:
            r0 = -1710100211(0xffffffff9a11f10d, float:-3.0180016E-23)
            r7.startReplaceGroup(r0)
            java.lang.String r0 = "116@4696L113"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r0)
            r0 = -55164339(0xfffffffffcb6424d, float:-7.570742E36)
            java.lang.String r1 = "CC(remember):Box.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r1)
            r0 = r8 & 14
            r0 = r0 ^ 6
            r1 = 0
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L50
            boolean r0 = r7.changed(r5)
            if (r0 != 0) goto L54
        L50:
            r0 = r8 & 6
            if (r0 != r3) goto L56
        L54:
            r0 = r2
            goto L57
        L56:
            r0 = r1
        L57:
            r3 = r8 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            if (r3 <= r4) goto L65
            boolean r3 = r7.changed(r6)
            if (r3 != 0) goto L69
        L65:
            r8 = r8 & 48
            if (r8 != r4) goto L6a
        L69:
            r1 = r2
        L6a:
            r8 = r0 | r1
            java.lang.Object r0 = r7.rememberedValue()
            if (r8 != 0) goto L7a
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r0 != r8) goto L82
        L7a:
            androidx.compose.foundation.layout.BoxMeasurePolicy r0 = new androidx.compose.foundation.layout.BoxMeasurePolicy
            r0.<init>(r5, r6)
            r7.updateRememberedValue(r0)
        L82:
            androidx.compose.foundation.layout.BoxMeasurePolicy r0 = (androidx.compose.foundation.layout.BoxMeasurePolicy) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r7.endReplaceGroup()
            r5 = r0
            androidx.compose.ui.layout.MeasurePolicy r5 = (androidx.compose.ui.layout.MeasurePolicy) r5
        L8d:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L96
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L96:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            return r5
    }
}
