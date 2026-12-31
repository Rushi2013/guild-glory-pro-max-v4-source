package androidx.compose.material3;
/* compiled from: SnackbarHost.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a:\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\fH\u0003¢\u0006\u0002\u0010\r\u001a:\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\b\u001a\u00020\t2\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\fH\u0007¢\u0006\u0002\u0010\u0012\u001a9\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u001bH\u0003¢\u0006\u0002\u0010\u001c\u001a)\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0003¢\u0006\u0002\u0010\u001e\u001a\u001e\u0010\u001f\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020\u00192\b\u0010#\u001a\u0004\u0018\u00010$H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000*b\b\u0002\u0010%\"-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\f2-\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\f¢\u0006\f\b&\u0012\b\b'\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\u0002\b\f¨\u0006("}, d2 = {"SnackbarFadeInMillis", "", "SnackbarFadeOutMillis", "SnackbarInBetweenDelayMillis", "FadeInFadeOutWithScale", "", "current", "Landroidx/compose/material3/SnackbarData;", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material3/SnackbarData;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SnackbarHost", "hostState", "Landroidx/compose/material3/SnackbarHostState;", "snackbar", "(Landroidx/compose/material3/SnackbarHostState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "animatedOpacity", "Landroidx/compose/runtime/State;", "", "animation", "Landroidx/compose/animation/core/AnimationSpec;", "visible", "", "onAnimationFinish", "Lkotlin/Function0;", "(Landroidx/compose/animation/core/AnimationSpec;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "animatedScale", "(Landroidx/compose/animation/core/AnimationSpec;ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "toMillis", "", "Landroidx/compose/material3/SnackbarDuration;", "hasAction", "accessibilityManager", "Landroidx/compose/ui/platform/AccessibilityManager;", "FadeInFadeOutTransition", "Lkotlin/ParameterName;", "name", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SnackbarHostKt {
    private static final int SnackbarFadeInMillis = 150;
    private static final int SnackbarFadeOutMillis = 75;
    private static final int SnackbarInBetweenDelayMillis = 0;

    /* compiled from: SnackbarHost.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.material3.SnackbarDuration[] r0 = androidx.compose.material3.SnackbarDuration.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.material3.SnackbarDuration r1 = androidx.compose.material3.SnackbarDuration.Indefinite     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.material3.SnackbarDuration r1 = androidx.compose.material3.SnackbarDuration.Long     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.material3.SnackbarDuration r1 = androidx.compose.material3.SnackbarDuration.Short     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.material3.SnackbarHostKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    private static final void FadeInFadeOutWithScale(androidx.compose.material3.SnackbarData r16, androidx.compose.ui.Modifier r17, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SnackbarData, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r18, androidx.compose.runtime.Composer r19, int r20, int r21) {
            r1 = r16
            r3 = r18
            r4 = r20
            r0 = -1316639904(0xffffffffb185ab60, float:-3.8902925E-9)
            r2 = r19
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r5 = "C(FadeInFadeOutWithScale)P(1,2)328@12730L48,393@15387L162:SnackbarHost.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r5)
            r5 = r21 & 1
            if (r5 == 0) goto L1b
            r5 = r4 | 6
            goto L2b
        L1b:
            r5 = r4 & 6
            if (r5 != 0) goto L2a
            boolean r5 = r2.changed(r1)
            if (r5 == 0) goto L27
            r5 = 4
            goto L28
        L27:
            r5 = 2
        L28:
            r5 = r5 | r4
            goto L2b
        L2a:
            r5 = r4
        L2b:
            r6 = r21 & 2
            if (r6 == 0) goto L32
            r5 = r5 | 48
            goto L45
        L32:
            r7 = r4 & 48
            if (r7 != 0) goto L45
            r7 = r17
            boolean r8 = r2.changed(r7)
            if (r8 == 0) goto L41
            r8 = 32
            goto L43
        L41:
            r8 = 16
        L43:
            r5 = r5 | r8
            goto L47
        L45:
            r7 = r17
        L47:
            r8 = r21 & 4
            if (r8 == 0) goto L4e
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L5e
        L4e:
            r8 = r4 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L5e
            boolean r8 = r2.changedInstance(r3)
            if (r8 == 0) goto L5b
            r8 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r8 = 128(0x80, float:1.8E-43)
        L5d:
            r5 = r5 | r8
        L5e:
            r8 = r5 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r8 != r9) goto L71
            boolean r8 = r2.getSkipping()
            if (r8 != 0) goto L6b
            goto L71
        L6b:
            r2.skipToGroupEnd()
            r6 = r7
            goto L255
        L71:
            if (r6 == 0) goto L78
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            goto L79
        L78:
            r6 = r7
        L79:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L85
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.FadeInFadeOutWithScale (SnackbarHost.kt:327)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r7, r8)
        L85:
            r0 = -1256815738(0xffffffffb5168386, float:-5.6070746E-7)
            java.lang.String r5 = "CC(remember):SnackbarHost.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r0, r5)
            java.lang.Object r0 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r0 != r5) goto La1
            androidx.compose.material3.FadeInFadeOutState r0 = new androidx.compose.material3.FadeInFadeOutState
            r0.<init>()
            r2.updateRememberedValue(r0)
        La1:
            androidx.compose.material3.FadeInFadeOutState r0 = (androidx.compose.material3.FadeInFadeOutState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r5 = -1256811491(0xffffffffb516941d, float:-5.609489E-7)
            r2.startReplaceGroup(r5)
            java.lang.String r5 = "*337@13129L2237"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r5)
            java.lang.Object r5 = r0.getCurrent()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            r7 = 54
            r9 = 1
            if (r5 != 0) goto L136
            r0.setCurrent(r1)
            java.util.List r5 = r0.getItems()
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r5.size()
            r10.<init>(r11)
            int r11 = r5.size()
            r12 = 0
        Ld3:
            if (r12 >= r11) goto Lea
            java.lang.Object r13 = r5.get(r12)
            r14 = r10
            java.util.Collection r14 = (java.util.Collection) r14
            androidx.compose.material3.FadeInFadeOutAnimationItem r13 = (androidx.compose.material3.FadeInFadeOutAnimationItem) r13
            java.lang.Object r13 = r13.getKey()
            androidx.compose.material3.SnackbarData r13 = (androidx.compose.material3.SnackbarData) r13
            r14.add(r13)
            int r12 = r12 + 1
            goto Ld3
        Lea:
            java.util.List r10 = (java.util.List) r10
            java.util.Collection r10 = (java.util.Collection) r10
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r10)
            boolean r10 = r5.contains(r1)
            if (r10 != 0) goto Lfb
            r5.add(r1)
        Lfb:
            java.util.List r10 = r0.getItems()
            r10.clear()
            java.util.List r10 = androidx.compose.ui.util.ListUtilsKt.fastFilterNotNull(r5)
            java.util.List r11 = r0.getItems()
            java.util.Collection r11 = (java.util.Collection) r11
            int r12 = r10.size()
            r13 = 0
        L111:
            if (r13 >= r12) goto L134
            java.lang.Object r14 = r10.get(r13)
            androidx.compose.material3.SnackbarData r14 = (androidx.compose.material3.SnackbarData) r14
            androidx.compose.material3.FadeInFadeOutAnimationItem r15 = new androidx.compose.material3.FadeInFadeOutAnimationItem
            androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1 r8 = new androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$1$1
            r8.<init>(r14, r1, r5, r0)
            r1 = -1654683077(0xffffffff9d5f8a3b, float:-2.9585268E-21)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r9, r8, r2, r7)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            r15.<init>(r14, r1)
            r11.add(r15)
            int r13 = r13 + 1
            r1 = r16
            goto L111
        L134:
            java.util.List r11 = (java.util.List) r11
        L136:
            r2.endReplaceGroup()
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r5 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r5)
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            r5 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r5)
            r8 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r10 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r8, r10)
            int r8 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r5)
            androidx.compose.runtime.CompositionLocalMap r5 = r2.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r10 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r11 = r11.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r12, r13)
            androidx.compose.runtime.Applier r12 = r2.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L179
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L179:
            r2.startReusableNode()
            boolean r12 = r2.getInserting()
            if (r12 == 0) goto L186
            r2.createNode(r11)
            goto L189
        L186:
            r2.useNode()
        L189:
            androidx.compose.runtime.Composer r11 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r1, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r5, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r5 = r11.getInserting()
            if (r5 != 0) goto L1b9
            java.lang.Object r5 = r11.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r12)
            if (r5 != 0) goto L1c7
        L1b9:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r11.updateRememberedValue(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            r11.apply(r5, r1)
        L1c7:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r11, r10, r1)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r5 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r5)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            r1 = -1643979990(0xffffffff9e02db2a, float:-6.927465E-21)
            java.lang.String r5 = "C394@15425L21:SnackbarHost.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r1, r5)
            r1 = 0
            androidx.compose.runtime.RecomposeScope r5 = androidx.compose.runtime.ComposablesKt.getCurrentRecomposeScope(r2, r1)
            r0.setScope(r5)
            r5 = 1748085441(0x6831aac1, float:3.356035E24)
            r2.startReplaceGroup(r5)
            java.lang.String r5 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r5)
            java.util.List r0 = r0.getItems()
            int r5 = r0.size()
            r8 = r1
        L200:
            if (r8 >= r5) goto L237
            java.lang.Object r1 = r0.get(r8)
            androidx.compose.material3.FadeInFadeOutAnimationItem r1 = (androidx.compose.material3.FadeInFadeOutAnimationItem) r1
            java.lang.Object r10 = r1.component1()
            androidx.compose.material3.SnackbarData r10 = (androidx.compose.material3.SnackbarData) r10
            kotlin.jvm.functions.Function3 r1 = r1.component2()
            r11 = 1201076541(0x4796f93d, float:77298.48)
            r2.startMovableGroup(r11, r10)
            java.lang.String r11 = "395@15520L19,395@15512L27"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r11)
            androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1 r11 = new androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$2$1$1
            r11.<init>(r3, r10)
            r10 = -1135367807(0xffffffffbc53a981, float:-0.012918831)
            androidx.compose.runtime.internal.ComposableLambda r10 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r9, r11, r2, r7)
            r11 = 6
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r1.invoke(r10, r2, r11)
            r2.endMovableGroup()
            int r8 = r8 + 1
            goto L200
        L237:
            r2.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L255
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L255:
            androidx.compose.runtime.ScopeUpdateScope r7 = r2.endRestartGroup()
            if (r7 == 0) goto L26f
            androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$3 r8 = new androidx.compose.material3.SnackbarHostKt$FadeInFadeOutWithScale$3
            r0 = r8
            r1 = r16
            r2 = r6
            r3 = r18
            r4 = r20
            r5 = r21
            r0.<init>(r1, r2, r3, r4, r5)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L26f:
            return
    }

    public static final void SnackbarHost(androidx.compose.material3.SnackbarHostState r7, androidx.compose.ui.Modifier r8, kotlin.jvm.functions.Function3<? super androidx.compose.material3.SnackbarData, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            r0 = 464178177(0x1baacc01, float:2.8255975E-22)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(SnackbarHost)223@9468L7,224@9516L348,224@9480L384,235@9869L134:SnackbarHost.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L13
            r1 = r11 | 6
            goto L23
        L13:
            r1 = r11 & 6
            if (r1 != 0) goto L22
            boolean r1 = r10.changed(r7)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r11
            goto L23
        L22:
            r1 = r11
        L23:
            r2 = r12 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r3 = r11 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r10.changed(r8)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r1 = r1 | r3
        L3a:
            r3 = r12 & 4
            if (r3 == 0) goto L41
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r4 = r11 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L51
            boolean r4 = r10.changedInstance(r9)
            if (r4 == 0) goto L4e
            r4 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r4 = 128(0x80, float:1.8E-43)
        L50:
            r1 = r1 | r4
        L51:
            r4 = r1 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r4 != r5) goto L65
            boolean r4 = r10.getSkipping()
            if (r4 != 0) goto L5e
            goto L65
        L5e:
            r10.skipToGroupEnd()
        L61:
            r3 = r8
            r4 = r9
            goto Le7
        L65:
            if (r2 == 0) goto L6b
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L6b:
            if (r3 == 0) goto L73
            androidx.compose.material3.ComposableSingletons$SnackbarHostKt r9 = androidx.compose.material3.ComposableSingletons$SnackbarHostKt.INSTANCE
            kotlin.jvm.functions.Function3 r9 = r9.m1660getLambda1$material3_release()
        L73:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L7f
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.SnackbarHost (SnackbarHost.kt:221)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L7f:
            androidx.compose.material3.SnackbarData r0 = r7.getCurrentSnackbarData()
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalAccessibilityManager()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r4)
            java.lang.Object r2 = r10.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.ui.platform.AccessibilityManager r2 = (androidx.compose.ui.platform.AccessibilityManager) r2
            r3 = -487334772(0xffffffffe2f3dc8c, float:-2.2492254E21)
            java.lang.String r4 = "CC(remember):SnackbarHost.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r4)
            boolean r3 = r10.changed(r0)
            boolean r4 = r10.changedInstance(r2)
            r3 = r3 | r4
            java.lang.Object r4 = r10.rememberedValue()
            if (r3 != 0) goto Lb9
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto Lc5
        Lb9:
            androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1 r3 = new androidx.compose.material3.SnackbarHostKt$SnackbarHost$1$1
            r4 = 0
            r3.<init>(r0, r2, r4)
            r4 = r3
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r10.updateRememberedValue(r4)
        Lc5:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r2 = 0
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r4, r10, r2)
            androidx.compose.material3.SnackbarData r0 = r7.getCurrentSnackbarData()
            r5 = r1 & 1008(0x3f0, float:1.413E-42)
            r6 = 0
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            FadeInFadeOutWithScale(r1, r2, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L61
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L61
        Le7:
            androidx.compose.runtime.ScopeUpdateScope r8 = r10.endRestartGroup()
            if (r8 == 0) goto Lfb
            androidx.compose.material3.SnackbarHostKt$SnackbarHost$2 r9 = new androidx.compose.material3.SnackbarHostKt$SnackbarHost$2
            r1 = r9
            r2 = r7
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        Lfb:
            return
    }

    public static final /* synthetic */ void access$FadeInFadeOutWithScale(androidx.compose.material3.SnackbarData r0, androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function3 r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
            FadeInFadeOutWithScale(r0, r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.State access$animatedOpacity(androidx.compose.animation.core.AnimationSpec r0, boolean r1, kotlin.jvm.functions.Function0 r2, androidx.compose.runtime.Composer r3, int r4, int r5) {
            androidx.compose.runtime.State r0 = animatedOpacity(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.State access$animatedScale(androidx.compose.animation.core.AnimationSpec r0, boolean r1, androidx.compose.runtime.Composer r2, int r3) {
            androidx.compose.runtime.State r0 = animatedScale(r0, r1, r2, r3)
            return r0
    }

    private static final androidx.compose.runtime.State<java.lang.Float> animatedOpacity(androidx.compose.animation.core.AnimationSpec<java.lang.Float> r8, boolean r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            java.lang.String r0 = "C(animatedOpacity)P(!1,2)419@16197L49,420@16275L111,420@16251L135:SnackbarHost.kt#uh7d8r"
            r1 = 1431889134(0x5558e4ee, float:1.490486E13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            r13 = r13 & 4
            if (r13 == 0) goto L10
            androidx.compose.material3.SnackbarHostKt$animatedOpacity$1 r10 = androidx.compose.material3.SnackbarHostKt$animatedOpacity$1.INSTANCE
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
        L10:
            r6 = r10
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L1d
            r10 = -1
            java.lang.String r13 = "androidx.compose.material3.animatedOpacity (SnackbarHost.kt:418)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r10, r13)
        L1d:
            r10 = 2104079446(0x7d69b456, float:1.9415405E37)
            java.lang.String r13 = "CC(remember):SnackbarHost.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r10, r13)
            java.lang.Object r10 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r10 != r0) goto L41
            r10 = 0
            if (r9 != 0) goto L37
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L38
        L37:
            r0 = r10
        L38:
            r1 = 2
            r2 = 0
            androidx.compose.animation.core.Animatable r10 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r0, r10, r1, r2)
            r11.updateRememberedValue(r10)
        L41:
            androidx.compose.animation.core.Animatable r10 = (androidx.compose.animation.core.Animatable) r10
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r9)
            r1 = 2104082004(0x7d69be54, float:1.9418648E37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r13)
            boolean r13 = r11.changedInstance(r10)
            r1 = r12 & 112(0x70, float:1.57E-43)
            r1 = r1 ^ 48
            r2 = 0
            r3 = 1
            r4 = 32
            if (r1 <= r4) goto L64
            boolean r1 = r11.changed(r9)
            if (r1 != 0) goto L68
        L64:
            r1 = r12 & 48
            if (r1 != r4) goto L6a
        L68:
            r1 = r3
            goto L6b
        L6a:
            r1 = r2
        L6b:
            r13 = r13 | r1
            boolean r1 = r11.changedInstance(r8)
            r13 = r13 | r1
            r1 = r12 & 896(0x380, float:1.256E-42)
            r1 = r1 ^ 384(0x180, float:5.38E-43)
            r4 = 256(0x100, float:3.59E-43)
            if (r1 <= r4) goto L7f
            boolean r1 = r11.changed(r6)
            if (r1 != 0) goto L83
        L7f:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != r4) goto L84
        L83:
            r2 = r3
        L84:
            r13 = r13 | r2
            java.lang.Object r1 = r11.rememberedValue()
            if (r13 != 0) goto L93
            androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r13 = r13.getEmpty()
            if (r1 != r13) goto La3
        L93:
            androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1 r13 = new androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1
            r7 = 0
            r2 = r13
            r3 = r10
            r4 = r9
            r5 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            r1 = r13
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r11.updateRememberedValue(r1)
        La3:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            int r8 = r12 >> 3
            r8 = r8 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r1, r11, r8)
            androidx.compose.runtime.State r8 = r10.asState()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Lbc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbc:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            return r8
    }

    private static final androidx.compose.runtime.State<java.lang.Float> animatedScale(androidx.compose.animation.core.AnimationSpec<java.lang.Float> r6, boolean r7, androidx.compose.runtime.Composer r8, int r9) {
            java.lang.String r0 = "C(animatedScale)429@16538L51,430@16618L85,430@16594L109:SnackbarHost.kt#uh7d8r"
            r1 = 1966809761(0x753b22a1, float:2.3722214E32)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.animatedScale (SnackbarHost.kt:428)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r2)
        L14:
            r0 = 1433330423(0x556ee2f7, float:1.6416161E13)
            java.lang.String r1 = "CC(remember):SnackbarHost.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r1)
            java.lang.Object r0 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r3 = 0
            if (r0 != r2) goto L3a
            if (r7 != 0) goto L2e
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L31
        L2e:
            r0 = 1061997773(0x3f4ccccd, float:0.8)
        L31:
            r2 = 0
            r4 = 2
            androidx.compose.animation.core.Animatable r0 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r0, r2, r4, r3)
            r8.updateRememberedValue(r0)
        L3a:
            androidx.compose.animation.core.Animatable r0 = (androidx.compose.animation.core.Animatable) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r7)
            r4 = 1433333017(0x556eed19, float:1.6418881E13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r4, r1)
            boolean r1 = r8.changedInstance(r0)
            r4 = r9 & 112(0x70, float:1.57E-43)
            r4 = r4 ^ 48
            r5 = 32
            if (r4 <= r5) goto L5b
            boolean r4 = r8.changed(r7)
            if (r4 != 0) goto L5f
        L5b:
            r4 = r9 & 48
            if (r4 != r5) goto L61
        L5f:
            r4 = 1
            goto L62
        L61:
            r4 = 0
        L62:
            r1 = r1 | r4
            boolean r4 = r8.changedInstance(r6)
            r1 = r1 | r4
            java.lang.Object r4 = r8.rememberedValue()
            if (r1 != 0) goto L76
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L81
        L76:
            androidx.compose.material3.SnackbarHostKt$animatedScale$1$1 r1 = new androidx.compose.material3.SnackbarHostKt$animatedScale$1$1
            r1.<init>(r0, r7, r6, r3)
            r4 = r1
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r8.updateRememberedValue(r4)
        L81:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            int r6 = r9 >> 3
            r6 = r6 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r2, r4, r8, r6)
            androidx.compose.runtime.State r6 = r0.asState()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L9a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L9a:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            return r6
    }

    public static final long toMillis(androidx.compose.material3.SnackbarDuration r8, boolean r9, androidx.compose.ui.platform.AccessibilityManager r10) {
            int[] r0 = androidx.compose.material3.SnackbarHostKt.WhenMappings.$EnumSwitchMapping$0
            int r8 = r8.ordinal()
            r8 = r0[r8]
            r0 = 1
            if (r8 == r0) goto L1d
            r0 = 2
            if (r8 == r0) goto L1a
            r0 = 3
            if (r8 != r0) goto L14
            r0 = 4000(0xfa0, double:1.9763E-320)
            goto L22
        L14:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L1a:
            r0 = 10000(0x2710, double:4.9407E-320)
            goto L22
        L1d:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L22:
            r3 = r0
            if (r10 != 0) goto L26
            return r3
        L26:
            r5 = 1
            r6 = 1
            r2 = r10
            r7 = r9
            long r8 = r2.calculateRecommendedTimeoutMillis(r3, r5, r6, r7)
            return r8
    }
}
