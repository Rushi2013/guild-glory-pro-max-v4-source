package androidx.compose.animation;
/* compiled from: Crossfade.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u001aN\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\f\u001aX\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\u000f\u001a\u0086\u0001\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n2&\u0010\t\u001a\"\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00010\n¢\u0006\u0002\b\u000bH\u0007¢\u0006\u0002\u0010\u0015¨\u0006\u0016²\u0006\u0010\u0010\u0017\u001a\u00020\b\"\u0004\b\u0000\u0010\u0002X\u008a\u0084\u0002"}, d2 = {"Crossfade", "", "T", "targetState", "modifier", "Landroidx/compose/ui/Modifier;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "content", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "label", "", "(Ljava/lang/Object;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Ljava/lang/String;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/animation/core/Transition;", "contentKey", "Lkotlin/ParameterName;", "name", "", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Modifier;Landroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "animation_release", "alpha"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CrossfadeKt {
    public static final <T> void Crossfade(androidx.compose.animation.core.Transition<T> r16, androidx.compose.ui.Modifier r17, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r18, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r19, kotlin.jvm.functions.Function3<? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
            r1 = r16
            r5 = r20
            r6 = r22
            r0 = 679005231(0x2878cc2f, float:1.3811041E-14)
            r2 = r21
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(Crossfade)P(3!1,2)104@4422L64,105@4508L61,137@5785L159:Crossfade.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r23 & r3
            r4 = 4
            if (r3 == 0) goto L1e
            r3 = r6 | 6
            goto L2e
        L1e:
            r3 = r6 & 6
            if (r3 != 0) goto L2d
            boolean r3 = r2.changed(r1)
            if (r3 == 0) goto L2a
            r3 = r4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r6
            goto L2e
        L2d:
            r3 = r6
        L2e:
            r7 = r23 & 1
            if (r7 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r8 = r6 & 48
            if (r8 != 0) goto L48
            r8 = r17
            boolean r9 = r2.changed(r8)
            if (r9 == 0) goto L44
            r9 = 32
            goto L46
        L44:
            r9 = 16
        L46:
            r3 = r3 | r9
            goto L4a
        L48:
            r8 = r17
        L4a:
            r9 = r23 & 2
            if (r9 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r10 = r6 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L64
            r10 = r18
            boolean r11 = r2.changedInstance(r10)
            if (r11 == 0) goto L60
            r11 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r11 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r11
            goto L66
        L64:
            r10 = r18
        L66:
            r11 = r23 & 4
            if (r11 == 0) goto L6d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r12 = r6 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L80
            r12 = r19
            boolean r13 = r2.changedInstance(r12)
            if (r13 == 0) goto L7c
            r13 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r13 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r13
            goto L82
        L80:
            r12 = r19
        L82:
            r13 = r23 & 8
            if (r13 == 0) goto L89
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L99
        L89:
            r13 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L99
            boolean r13 = r2.changedInstance(r5)
            if (r13 == 0) goto L96
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r13 = 8192(0x2000, float:1.148E-41)
        L98:
            r3 = r3 | r13
        L99:
            r13 = r3 & 9363(0x2493, float:1.312E-41)
            r14 = 9362(0x2492, float:1.3119E-41)
            if (r13 != r14) goto Lad
            boolean r13 = r2.getSkipping()
            if (r13 != 0) goto La6
            goto Lad
        La6:
            r2.skipToGroupEnd()
            r3 = r10
            r4 = r12
            goto L345
        Lad:
            if (r7 == 0) goto Lb4
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            r8 = r7
        Lb4:
            r7 = 0
            if (r9 == 0) goto Lc0
            r9 = 7
            r10 = 0
            androidx.compose.animation.core.TweenSpec r9 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r7, r7, r10, r9, r10)
            androidx.compose.animation.core.FiniteAnimationSpec r9 = (androidx.compose.animation.core.FiniteAnimationSpec) r9
            goto Lc1
        Lc0:
            r9 = r10
        Lc1:
            if (r11 == 0) goto Lc8
            androidx.compose.animation.CrossfadeKt$Crossfade$3 r10 = androidx.compose.animation.CrossfadeKt$Crossfade$3.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            goto Lc9
        Lc8:
            r10 = r12
        Lc9:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            r12 = -1
            if (r11 == 0) goto Ld5
            java.lang.String r11 = "androidx.compose.animation.Crossfade (Crossfade.kt:103)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r12, r11)
        Ld5:
            r0 = 1274683025(0x4bfa1e91, float:3.278365E7)
            java.lang.String r11 = "CC(remember):Crossfade.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r11)
            java.lang.Object r0 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r0 != r13) goto Lf7
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            java.lang.Object r13 = r16.getCurrentState()
            r0.add(r13)
            r2.updateRememberedValue(r0)
        Lf7:
            androidx.compose.runtime.snapshots.SnapshotStateList r0 = (androidx.compose.runtime.snapshots.SnapshotStateList) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r13 = 1274685774(0x4bfa294e, float:3.2789148E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r13, r11)
            java.lang.Object r13 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r13 != r14) goto L115
            androidx.collection.MutableScatterMap r13 = androidx.collection.ScatterMapKt.mutableScatterMapOf()
            r2.updateRememberedValue(r13)
        L115:
            androidx.collection.MutableScatterMap r13 = (androidx.collection.MutableScatterMap) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            java.lang.Object r14 = r16.getCurrentState()
            java.lang.Object r15 = r16.getTargetState()
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            java.lang.String r15 = ""
            r12 = 1
            if (r14 == 0) goto L199
            r14 = 860660313(0x334ca259, float:4.7645106E-8)
            r2.startReplaceGroup(r14)
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r15)
            int r14 = r0.size()
            if (r14 != r12) goto L153
            java.lang.Object r14 = r0.get(r7)
            java.lang.Object r7 = r16.getTargetState()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r7)
            if (r7 != 0) goto L149
            goto L153
        L149:
            r3 = 860984945(0x33519671, float:4.879843E-8)
            r2.startReplaceGroup(r3)
            r2.endReplaceGroup()
            goto L195
        L153:
            r7 = 860794667(0x334eaf2b, float:4.8122427E-8)
            r2.startReplaceGroup(r7)
            java.lang.String r7 = "110@4883L21"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r7)
            r7 = r0
            java.util.List r7 = (java.util.List) r7
            r14 = 1274697734(0x4bfa5806, float:3.2813068E7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r14, r11)
            r3 = r3 & 14
            if (r3 != r4) goto L16d
            r3 = r12
            goto L16e
        L16d:
            r3 = 0
        L16e:
            java.lang.Object r4 = r2.rememberedValue()
            if (r3 != 0) goto L17c
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L187
        L17c:
            androidx.compose.animation.CrossfadeKt$Crossfade$4$1 r3 = new androidx.compose.animation.CrossfadeKt$Crossfade$4$1
            r3.<init>(r1)
            r4 = r3
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r2.updateRememberedValue(r4)
        L187:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            kotlin.collections.CollectionsKt.removeAll(r7, r4)
            r13.clear()
            r2.endReplaceGroup()
        L195:
            r2.endReplaceGroup()
            goto L1a2
        L199:
            r3 = 860990897(0x3351adb1, float:4.8819576E-8)
            r2.startReplaceGroup(r3)
            r2.endReplaceGroup()
        L1a2:
            java.lang.Object r3 = r16.getTargetState()
            boolean r3 = r13.contains(r3)
            if (r3 != 0) goto L21f
            r3 = 861052122(0x33529cda, float:4.903709E-8)
            r2.startReplaceGroup(r3)
            java.lang.String r3 = "*126@5458L305"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r0
            java.util.List r3 = (java.util.List) r3
            java.util.Iterator r4 = r3.iterator()
            r7 = 0
        L1bf:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L1e0
            java.lang.Object r11 = r4.next()
            java.lang.Object r11 = r10.invoke(r11)
            java.lang.Object r14 = r16.getTargetState()
            java.lang.Object r14 = r10.invoke(r14)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r14)
            if (r11 == 0) goto L1dd
            r4 = -1
            goto L1e2
        L1dd:
            int r7 = r7 + 1
            goto L1bf
        L1e0:
            r4 = -1
            r7 = -1
        L1e2:
            if (r7 != r4) goto L1ec
            java.lang.Object r4 = r16.getTargetState()
            r0.add(r4)
            goto L1f3
        L1ec:
            java.lang.Object r4 = r16.getTargetState()
            r0.set(r7, r4)
        L1f3:
            r13.clear()
            int r4 = r3.size()
            r7 = 0
        L1fb:
            if (r7 >= r4) goto L21b
            java.lang.Object r11 = r3.get(r7)
            androidx.compose.animation.CrossfadeKt$Crossfade$5$1 r14 = new androidx.compose.animation.CrossfadeKt$Crossfade$5$1
            r14.<init>(r1, r9, r11, r5)
            r1 = 54
            r17 = r3
            r3 = -1426421288(0xffffffffaafa89d8, float:-4.450457E-13)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r12, r14, r2, r1)
            r13.set(r11, r1)
            int r7 = r7 + 1
            r1 = r16
            r3 = r17
            goto L1fb
        L21b:
            r2.endReplaceGroup()
            goto L228
        L21f:
            r1 = 861812273(0x335e3631, float:5.173769E-8)
            r2.startReplaceGroup(r1)
            r2.endReplaceGroup()
        L228:
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r3)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            r3 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r3)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r7 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r4, r7)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r14)
            androidx.compose.runtime.Applier r12 = r2.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L268
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L268:
            r2.startReusableNode()
            boolean r12 = r2.getInserting()
            if (r12 == 0) goto L275
            r2.createNode(r11)
            goto L278
        L275:
            r2.useNode()
        L278:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r1, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r11.getInserting()
            if (r3 != 0) goto L2a8
            java.lang.Object r3 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r12)
            if (r3 != 0) goto L2b6
        L2a8:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r11.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r11.apply(r3, r1)
        L2b6:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r7, r1)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r3 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r3)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            r1 = -1517004430(0xffffffffa5945972, float:-2.5734518E-16)
            java.lang.String r3 = "C:Crossfade.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r3)
            r1 = -187482432(0xfffffffff4d33ec0, float:-1.338925E32)
            r2.startReplaceGroup(r1)
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r15)
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r3 = 0
        L2e3:
            if (r3 >= r1) goto L325
            java.lang.Object r4 = r0.get(r3)
            r7 = -1081873445(0xffffffffbf83ebdb, float:-1.0306352)
            java.lang.Object r11 = r10.invoke(r4)
            r2.startMovableGroup(r7, r11)
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r15)
            java.lang.Object r4 = r13.get(r4)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            if (r4 != 0) goto L309
            r4 = 821713034(0x30fa588a, float:1.8215058E-9)
            r2.startReplaceGroup(r4)
            r2.endReplaceGroup()
            r7 = 0
            goto L31f
        L309:
            r7 = -1081871785(0xffffffffbf83f257, float:-1.0308331)
            r2.startReplaceGroup(r7)
            java.lang.String r7 = "140@5906L8"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r7)
            r7 = 0
            java.lang.Integer r11 = java.lang.Integer.valueOf(r7)
            r4.invoke(r2, r11)
            r2.endReplaceGroup()
        L31f:
            r2.endMovableGroup()
            int r3 = r3 + 1
            goto L2e3
        L325:
            r2.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L343
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L343:
            r3 = r9
            r4 = r10
        L345:
            androidx.compose.runtime.ScopeUpdateScope r9 = r2.endRestartGroup()
            if (r9 == 0) goto L35f
            androidx.compose.animation.CrossfadeKt$Crossfade$7 r10 = new androidx.compose.animation.CrossfadeKt$Crossfade$7
            r0 = r10
            r1 = r16
            r2 = r8
            r5 = r20
            r6 = r22
            r7 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        L35f:
            return
    }

    public static final <T> void Crossfade(T r17, androidx.compose.ui.Modifier r18, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r19, java.lang.String r20, kotlin.jvm.functions.Function3<? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
            r1 = r17
            r6 = r23
            r0 = -310686752(0xffffffffed7b4be0, float:-4.860779E27)
            r2 = r22
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(Crossfade)P(4,3!1,2)56@2327L36,57@2379L53:Crossfade.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r24 & 1
            if (r3 == 0) goto L19
            r3 = r6 | 6
            goto L32
        L19:
            r3 = r6 & 6
            if (r3 != 0) goto L31
            r3 = r6 & 8
            if (r3 != 0) goto L26
            boolean r3 = r2.changed(r1)
            goto L2a
        L26:
            boolean r3 = r2.changedInstance(r1)
        L2a:
            if (r3 == 0) goto L2e
            r3 = 4
            goto L2f
        L2e:
            r3 = 2
        L2f:
            r3 = r3 | r6
            goto L32
        L31:
            r3 = r6
        L32:
            r4 = r24 & 2
            if (r4 == 0) goto L39
            r3 = r3 | 48
            goto L4c
        L39:
            r5 = r6 & 48
            if (r5 != 0) goto L4c
            r5 = r18
            boolean r7 = r2.changed(r5)
            if (r7 == 0) goto L48
            r7 = 32
            goto L4a
        L48:
            r7 = 16
        L4a:
            r3 = r3 | r7
            goto L4e
        L4c:
            r5 = r18
        L4e:
            r7 = r24 & 4
            if (r7 == 0) goto L55
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L68
        L55:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L68
            r8 = r19
            boolean r9 = r2.changedInstance(r8)
            if (r9 == 0) goto L64
            r9 = 256(0x100, float:3.59E-43)
            goto L66
        L64:
            r9 = 128(0x80, float:1.8E-43)
        L66:
            r3 = r3 | r9
            goto L6a
        L68:
            r8 = r19
        L6a:
            r9 = r24 & 8
            if (r9 == 0) goto L71
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L84
        L71:
            r10 = r6 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L84
            r10 = r20
            boolean r11 = r2.changed(r10)
            if (r11 == 0) goto L80
            r11 = 2048(0x800, float:2.87E-42)
            goto L82
        L80:
            r11 = 1024(0x400, float:1.435E-42)
        L82:
            r3 = r3 | r11
            goto L86
        L84:
            r10 = r20
        L86:
            r11 = r24 & 16
            if (r11 == 0) goto L8f
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            r15 = r21
            goto La1
        L8f:
            r11 = r6 & 24576(0x6000, float:3.4438E-41)
            r15 = r21
            if (r11 != 0) goto La1
            boolean r11 = r2.changedInstance(r15)
            if (r11 == 0) goto L9e
            r11 = 16384(0x4000, float:2.2959E-41)
            goto La0
        L9e:
            r11 = 8192(0x2000, float:1.148E-41)
        La0:
            r3 = r3 | r11
        La1:
            r11 = r3 & 9363(0x2493, float:1.312E-41)
            r12 = 9362(0x2492, float:1.3119E-41)
            if (r11 != r12) goto Lb4
            boolean r11 = r2.getSkipping()
            if (r11 != 0) goto Lae
            goto Lb4
        Lae:
            r2.skipToGroupEnd()
            r4 = r5
            r3 = r8
            goto L108
        Lb4:
            if (r4 == 0) goto Lbb
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Lbc
        Lbb:
            r4 = r5
        Lbc:
            r5 = 0
            if (r7 == 0) goto Lca
            r7 = 7
            r8 = 0
            androidx.compose.animation.core.TweenSpec r7 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r5, r5, r8, r7, r8)
            androidx.compose.animation.core.FiniteAnimationSpec r7 = (androidx.compose.animation.core.FiniteAnimationSpec) r7
            r16 = r7
            goto Lcc
        Lca:
            r16 = r8
        Lcc:
            if (r9 == 0) goto Ld2
            java.lang.String r7 = "Crossfade"
            r14 = r7
            goto Ld3
        Ld2:
            r14 = r10
        Ld3:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Ldf
            r7 = -1
            java.lang.String r8 = "androidx.compose.animation.Crossfade (Crossfade.kt:55)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r7, r8)
        Ldf:
            r0 = r3 & 14
            int r7 = r3 >> 6
            r7 = r7 & 112(0x70, float:1.57E-43)
            r0 = r0 | r7
            androidx.compose.animation.core.Transition r7 = androidx.compose.animation.core.TransitionKt.updateTransition(r1, r14, r2, r0, r5)
            r0 = 58352(0xe3f0, float:8.1769E-41)
            r13 = r3 & r0
            r0 = 4
            r10 = 0
            r8 = r4
            r9 = r16
            r11 = r21
            r12 = r2
            r3 = r14
            r14 = r0
            Crossfade(r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L105
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L105:
            r10 = r3
            r3 = r16
        L108:
            androidx.compose.runtime.ScopeUpdateScope r8 = r2.endRestartGroup()
            if (r8 == 0) goto L123
            androidx.compose.animation.CrossfadeKt$Crossfade$1 r9 = new androidx.compose.animation.CrossfadeKt$Crossfade$1
            r0 = r9
            r1 = r17
            r2 = r4
            r4 = r10
            r5 = r21
            r6 = r23
            r7 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L123:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Crossfade API now has a new label parameter added.")
    public static final /* synthetic */ void Crossfade(java.lang.Object r9, androidx.compose.ui.Modifier r10, androidx.compose.animation.core.FiniteAnimationSpec r11, kotlin.jvm.functions.Function3 r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r0 = 523603005(0x1f358c3d, float:3.8444243E-20)
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            java.lang.String r1 = "C(Crossfade)P(3,2)72@2790L29,73@2835L53:Crossfade.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r15 & 1
            r2 = 2
            if (r1 == 0) goto L14
            r1 = r14 | 6
            goto L2d
        L14:
            r1 = r14 & 6
            if (r1 != 0) goto L2c
            r1 = r14 & 8
            if (r1 != 0) goto L21
            boolean r1 = r13.changed(r9)
            goto L25
        L21:
            boolean r1 = r13.changedInstance(r9)
        L25:
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = r2
        L2a:
            r1 = r1 | r14
            goto L2d
        L2c:
            r1 = r14
        L2d:
            r3 = r15 & 2
            if (r3 == 0) goto L34
            r1 = r1 | 48
            goto L44
        L34:
            r4 = r14 & 48
            if (r4 != 0) goto L44
            boolean r4 = r13.changed(r10)
            if (r4 == 0) goto L41
            r4 = 32
            goto L43
        L41:
            r4 = 16
        L43:
            r1 = r1 | r4
        L44:
            r4 = r15 & 4
            if (r4 == 0) goto L4b
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L5b
        L4b:
            r5 = r14 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L5b
            boolean r5 = r13.changedInstance(r11)
            if (r5 == 0) goto L58
            r5 = 256(0x100, float:3.59E-43)
            goto L5a
        L58:
            r5 = 128(0x80, float:1.8E-43)
        L5a:
            r1 = r1 | r5
        L5b:
            r5 = r15 & 8
            if (r5 == 0) goto L62
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L72
        L62:
            r5 = r14 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L72
            boolean r5 = r13.changedInstance(r12)
            if (r5 == 0) goto L6f
            r5 = 2048(0x800, float:2.87E-42)
            goto L71
        L6f:
            r5 = 1024(0x400, float:1.435E-42)
        L71:
            r1 = r1 | r5
        L72:
            r5 = r1 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L85
            boolean r5 = r13.getSkipping()
            if (r5 != 0) goto L7f
            goto L85
        L7f:
            r13.skipToGroupEnd()
        L82:
            r3 = r10
            r4 = r11
            goto Lc6
        L85:
            if (r3 == 0) goto L8b
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
        L8b:
            r3 = 0
            if (r4 == 0) goto L96
            r11 = 7
            r4 = 0
            androidx.compose.animation.core.TweenSpec r11 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r4, r4, r3, r11, r3)
            androidx.compose.animation.core.FiniteAnimationSpec r11 = (androidx.compose.animation.core.FiniteAnimationSpec) r11
        L96:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto La2
            r4 = -1
            java.lang.String r5 = "androidx.compose.animation.Crossfade (Crossfade.kt:71)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r4, r5)
        La2:
            r0 = r1 & 14
            androidx.compose.animation.core.Transition r0 = androidx.compose.animation.core.TransitionKt.updateTransition(r9, r3, r13, r0, r2)
            r2 = r1 & 1008(0x3f0, float:1.413E-42)
            int r1 = r1 << 3
            r3 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r3
            r7 = r2 | r1
            r8 = 4
            r4 = 0
            r1 = r0
            r2 = r10
            r3 = r11
            r5 = r12
            r6 = r13
            Crossfade(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L82
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L82
        Lc6:
            androidx.compose.runtime.ScopeUpdateScope r10 = r13.endRestartGroup()
            if (r10 == 0) goto Ldb
            androidx.compose.animation.CrossfadeKt$Crossfade$2 r11 = new androidx.compose.animation.CrossfadeKt$Crossfade$2
            r1 = r11
            r2 = r9
            r5 = r12
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        Ldb:
            return
    }
}
