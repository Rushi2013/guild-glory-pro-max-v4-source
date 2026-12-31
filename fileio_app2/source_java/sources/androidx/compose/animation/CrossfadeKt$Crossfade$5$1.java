package androidx.compose.animation;
/* compiled from: Crossfade.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "T", "invoke", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CrossfadeKt$Crossfade$5$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> $animationSpec;
    final /* synthetic */ kotlin.jvm.functions.Function3<T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $content;
    final /* synthetic */ T $stateForContent;
    final /* synthetic */ androidx.compose.animation.core.Transition<T> $this_Crossfade;

    CrossfadeKt$Crossfade$5$1(androidx.compose.animation.core.Transition<T> r1, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2, T r3, kotlin.jvm.functions.Function3<? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r4) {
            r0 = this;
            r0.$this_Crossfade = r1
            r0.$animationSpec = r2
            r0.$stateForContent = r3
            r0.$content = r4
            r1 = 2
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ float access$invoke$lambda$1(androidx.compose.runtime.State r0) {
            float r0 = invoke$lambda$1(r0)
            return r0
    }

    private static final float invoke$lambda$1(androidx.compose.runtime.State<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer r1, java.lang.Integer r2) {
            r0 = this;
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r0.invoke(r1, r2)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    public final void invoke(androidx.compose.runtime.Composer r13, int r14) {
            r12 = this;
            java.lang.String r0 = "C127@5489L128,130@5661L22,130@5634L115:Crossfade.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r0)
            r0 = r14 & 3
            r1 = 2
            if (r0 != r1) goto L16
            boolean r0 = r13.getSkipping()
            if (r0 != 0) goto L11
            goto L16
        L11:
            r13.skipToGroupEnd()
            goto L1ca
        L16:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r1 = -1
            if (r0 == 0) goto L25
            r0 = -1426421288(0xffffffffaafa89d8, float:-4.450457E-13)
            java.lang.String r2 = "androidx.compose.animation.Crossfade.<anonymous>.<anonymous> (Crossfade.kt:127)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r14, r1, r2)
        L25:
            androidx.compose.animation.core.Transition<T> r3 = r12.$this_Crossfade
            androidx.compose.animation.CrossfadeKt$Crossfade$5$1$alpha$2 r14 = new androidx.compose.animation.CrossfadeKt$Crossfade$5$1$alpha$2
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r12.$animationSpec
            r14.<init>(r0)
            kotlin.jvm.functions.Function3 r14 = (kotlin.jvm.functions.Function3) r14
            T r0 = r12.$stateForContent
            r2 = -1338768149(0xffffffffb03404eb, float:-6.549061E-10)
            java.lang.String r4 = "CC(animateFloat)P(2)1968@80576L78:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r4)
            kotlin.jvm.internal.FloatCompanionObject r2 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r7 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r2)
            r2 = -142660079(0xfffffffff77f2e11, float:-5.1756642E33)
            java.lang.String r4 = "CC(animateValue)P(3,2)1885@77139L32,1886@77194L31,1887@77250L23,1889@77286L89:Transition.kt#pdpnli"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r4)
            java.lang.Object r2 = r3.getCurrentState()
            r4 = -438678252(0xffffffffe5da4d14, float:-1.2886222E23)
            r13.startReplaceGroup(r4)
            java.lang.String r5 = "C:Crossfade.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r5)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            java.lang.String r8 = "androidx.compose.animation.Crossfade.<anonymous>.<anonymous>.<anonymous> (Crossfade.kt:129)"
            r11 = 0
            if (r6 == 0) goto L63
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r11, r1, r8)
        L63:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r6 = 1065353216(0x3f800000, float:1.0)
            r9 = 0
            if (r2 == 0) goto L6e
            r2 = r6
            goto L6f
        L6e:
            r2 = r9
        L6f:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            r13.endReplaceGroup()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Object r10 = r3.getTargetState()
            r13.startReplaceGroup(r4)
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r5)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r11, r1, r8)
        L92:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto L99
            goto L9a
        L99:
            r6 = r9
        L9a:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto La3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La3:
            r13.endReplaceGroup()
            java.lang.Float r5 = java.lang.Float.valueOf(r6)
            androidx.compose.animation.core.Transition$Segment r0 = r3.getSegment()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            java.lang.Object r14 = r14.invoke(r0, r13, r1)
            r6 = r14
            androidx.compose.animation.core.FiniteAnimationSpec r6 = (androidx.compose.animation.core.FiniteAnimationSpec) r6
            r10 = 0
            java.lang.String r8 = "FloatAnimation"
            r4 = r2
            r9 = r13
            androidx.compose.runtime.State r14 = androidx.compose.animation.core.TransitionKt.createTransitionAnimation(r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = -1081879611(0xffffffffbf83d3c5, float:-1.0299002)
            java.lang.String r2 = "CC(remember):Crossfade.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r2)
            boolean r1 = r13.changed(r14)
            java.lang.Object r2 = r13.rememberedValue()
            if (r1 != 0) goto Le6
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Lf1
        Le6:
            androidx.compose.animation.CrossfadeKt$Crossfade$5$1$1$1 r1 = new androidx.compose.animation.CrossfadeKt$Crossfade$5$1$1$1
            r1.<init>(r14)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r13.updateRememberedValue(r2)
        Lf1:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r0, r2)
            kotlin.jvm.functions.Function3<T, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r0 = r12.$content
            T r1 = r12.$stateForContent
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r2, r3)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r2, r11)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r3, r4)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r11)
            androidx.compose.runtime.CompositionLocalMap r4 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r6 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r7 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r6, r7)
            androidx.compose.runtime.Applier r6 = r13.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L13d
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L13d:
            r13.startReusableNode()
            boolean r6 = r13.getInserting()
            if (r6 == 0) goto L14a
            r13.createNode(r5)
            goto L14d
        L14a:
            r13.useNode()
        L14d:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r5.getInserting()
            if (r4 != 0) goto L17d
            java.lang.Object r4 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r6)
            if (r4 != 0) goto L18b
        L17d:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5.apply(r3, r2)
        L18b:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r14, r2)
            r14 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r2 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r14, r2)
            androidx.compose.foundation.layout.BoxScopeInstance r14 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r14 = (androidx.compose.foundation.layout.BoxScope) r14
            r14 = -1437785155(0xffffffffaa4d23bd, float:-1.8220057E-13)
            java.lang.String r2 = "C131@5707L24:Crossfade.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r14, r2)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r11)
            r0.invoke(r1, r13, r14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1ca
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ca:
            return
    }
}
