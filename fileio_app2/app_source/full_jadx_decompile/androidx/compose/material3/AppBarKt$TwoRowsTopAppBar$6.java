package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AppBarKt$TwoRowsTopAppBar$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> {
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $actionsRow;
    final /* synthetic */ float $bottomTitleAlpha;
    final /* synthetic */ float $collapsedHeight;
    final /* synthetic */ androidx.compose.material3.TopAppBarColors $colors;
    final /* synthetic */ float $expandedHeight;
    final /* synthetic */ boolean $hideBottomRowSemantics;
    final /* synthetic */ boolean $hideTopRowSemantics;
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $navigationIcon;
    final /* synthetic */ androidx.compose.material3.TopAppBarScrollBehavior $scrollBehavior;
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $smallTitle;
    final /* synthetic */ androidx.compose.ui.text.TextStyle $smallTitleTextStyle;
    final /* synthetic */ kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> $title;
    final /* synthetic */ kotlin.jvm.internal.Ref.IntRef $titleBottomPaddingPx;
    final /* synthetic */ androidx.compose.ui.text.TextStyle $titleTextStyle;
    final /* synthetic */ float $topTitleAlpha;
    final /* synthetic */ androidx.compose.foundation.layout.WindowInsets $windowInsets;

    /* renamed from: $r8$lambda$YYGAb43Bf-5rBp7XbxoijyZ7u-0  reason: not valid java name */
    public static /* synthetic */ float m1459$r8$lambda$YYGAb43Bf5rBp7XbxoijyZ7u0(androidx.compose.material3.TopAppBarScrollBehavior r0) {
            float r0 = invoke$lambda$3$lambda$2$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ float $r8$lambda$YknFDCq9nUZx0IVnJFEAwj8osYw() {
            float r0 = invoke$lambda$3$lambda$0()
            return r0
    }

    AppBarKt$TwoRowsTopAppBar$6(androidx.compose.foundation.layout.WindowInsets r3, float r4, androidx.compose.material3.TopAppBarColors r5, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6, androidx.compose.ui.text.TextStyle r7, float r8, boolean r9, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r10, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r11, float r12, androidx.compose.material3.TopAppBarScrollBehavior r13, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r14, androidx.compose.ui.text.TextStyle r15, float r16, kotlin.jvm.internal.Ref.IntRef r17, boolean r18) {
            r2 = this;
            r0 = r2
            r1 = r3
            r0.$windowInsets = r1
            r1 = r4
            r0.$collapsedHeight = r1
            r1 = r5
            r0.$colors = r1
            r1 = r6
            r0.$smallTitle = r1
            r1 = r7
            r0.$smallTitleTextStyle = r1
            r1 = r8
            r0.$topTitleAlpha = r1
            r1 = r9
            r0.$hideTopRowSemantics = r1
            r1 = r10
            r0.$navigationIcon = r1
            r1 = r11
            r0.$actionsRow = r1
            r1 = r12
            r0.$expandedHeight = r1
            r1 = r13
            r0.$scrollBehavior = r1
            r1 = r14
            r0.$title = r1
            r1 = r15
            r0.$titleTextStyle = r1
            r1 = r16
            r0.$bottomTitleAlpha = r1
            r1 = r17
            r0.$titleBottomPaddingPx = r1
            r1 = r18
            r0.$hideBottomRowSemantics = r1
            r1 = 2
            r2.<init>(r1)
            return
    }

    private static final float invoke$lambda$3$lambda$0() {
            r0 = 0
            return r0
    }

    private static final float invoke$lambda$3$lambda$2$lambda$1(androidx.compose.material3.TopAppBarScrollBehavior r0) {
            if (r0 == 0) goto Ld
            androidx.compose.material3.TopAppBarState r0 = r0.getState()
            if (r0 == 0) goto Ld
            float r0 = r0.getHeightOffset()
            goto Le
        Ld:
            r0 = 0
        Le:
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

    public final void invoke(androidx.compose.runtime.Composer r35, int r36) {
            r34 = this;
            r0 = r34
            r15 = r35
            r1 = r36
            java.lang.String r2 = "C2043@93243L2293:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r2)
            r2 = r1 & 3
            r3 = 2
            if (r2 != r3) goto L1c
            boolean r2 = r35.getSkipping()
            if (r2 != 0) goto L17
            goto L1c
        L17:
            r35.skipToGroupEnd()
            goto L226
        L1c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L2b
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.TwoRowsTopAppBar.<anonymous> (AppBar.kt:2043)"
            r4 = -1350062619(0xffffffffaf87ade5, float:-2.4679916E-10)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L2b:
            androidx.compose.foundation.layout.WindowInsets r11 = r0.$windowInsets
            float r10 = r0.$collapsedHeight
            androidx.compose.material3.TopAppBarColors r9 = r0.$colors
            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r14 = r0.$smallTitle
            androidx.compose.ui.text.TextStyle r13 = r0.$smallTitleTextStyle
            float r12 = r0.$topTitleAlpha
            boolean r7 = r0.$hideTopRowSemantics
            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r8 = r0.$navigationIcon
            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r5 = r0.$actionsRow
            float r6 = r0.$expandedHeight
            androidx.compose.material3.TopAppBarScrollBehavior r3 = r0.$scrollBehavior
            kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> r4 = r0.$title
            androidx.compose.ui.text.TextStyle r2 = r0.$titleTextStyle
            float r1 = r0.$bottomTitleAlpha
            r16 = r14
            kotlin.jvm.internal.Ref$IntRef r14 = r0.$titleBottomPaddingPx
            r17 = r14
            boolean r14 = r0.$hideBottomRowSemantics
            r0 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            r18 = r1
            java.lang.String r1 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.foundation.layout.Arrangement r1 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r1 = r1.getTop()
            androidx.compose.ui.Alignment$Companion r19 = androidx.compose.ui.Alignment.Companion
            r20 = r2
            androidx.compose.ui.Alignment$Horizontal r2 = r19.getStart()
            r19 = r3
            r3 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r1, r2, r15, r3)
            r2 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r36 = r4
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r4)
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r35.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor()
            r21 = r5
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r22 = r6
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r5, r6)
            androidx.compose.runtime.Applier r5 = r35.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto La5
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        La5:
            r35.startReusableNode()
            boolean r5 = r35.getInserting()
            if (r5 == 0) goto Lb2
            r15.createNode(r4)
            goto Lb5
        Lb2:
            r35.useNode()
        Lb5:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r35)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r1, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r4.getInserting()
            if (r3 != 0) goto Le5
            java.lang.Object r3 = r4.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto Lf3
        Le5:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4.updateRememberedValue(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.apply(r2, r1)
        Lf3:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r1)
            r0 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r1 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            r0 = 251887626(0xf03800a, float:6.483458E-30)
            java.lang.String r1 = "C2044@93264L1012,2073@94812L45,2064@94289L1237:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.windowInsetsPadding(r0, r11)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.ClipKt.clipToBounds(r0)
            r5 = 0
            r6 = 1
            r3 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r0, r5, r10, r6, r3)
            r0 = r18
            androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda0 r4 = new androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda0
            r23 = r20
            r2 = r4
            r4.<init>()
            long r24 = r9.m2533getNavigationIconContentColor0d7_KjU()
            r27 = r36
            r26 = r19
            r3 = r24
            long r18 = r9.m2535getTitleContentColor0d7_KjU()
            r5 = r18
            long r18 = r9.m2531getActionIconContentColor0d7_KjU()
            r24 = r7
            r25 = r8
            r7 = r18
            androidx.compose.foundation.layout.Arrangement r18 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r18 = r18.getCenter()
            androidx.compose.foundation.layout.Arrangement$Vertical r18 = (androidx.compose.foundation.layout.Arrangement.Vertical) r18
            r28 = r12
            r12 = r18
            androidx.compose.foundation.layout.Arrangement r18 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r18 = r18.getStart()
            r29 = r13
            r13 = r18
            r19 = 905969712(0x36000030, float:1.9073595E-6)
            r20 = 3078(0xc06, float:4.313E-42)
            r18 = 0
            r36 = r0
            r30 = r14
            r0 = r17
            r14 = r18
            r31 = r9
            r9 = r16
            r32 = r10
            r10 = r29
            r33 = r11
            r11 = r28
            r15 = r24
            r16 = r25
            r17 = r21
            r18 = r35
            androidx.compose.material3.AppBarKt.m1456access$TopAppBarLayoutkXwM9vE(r1, r2, r3, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.foundation.layout.WindowInsetsSides$Companion r2 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
            int r2 = r2.m774getHorizontalJoeWqyM()
            r3 = r33
            androidx.compose.foundation.layout.WindowInsets r2 = androidx.compose.foundation.layout.WindowInsetsKt.m752onlybOOhFvg(r3, r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.windowInsetsPadding(r1, r2)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.ClipKt.clipToBounds(r1)
            float r6 = r22 - r32
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            r3 = 0
            r4 = 1
            r5 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.m714heightInVpY3zN4$default(r1, r5, r2, r4, r3)
            r2 = 1947835376(0x74199bf0, float:4.8680677E31)
            java.lang.String r3 = "CC(remember):AppBar.kt#9igjgp"
            r15 = r35
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r3)
            r2 = r26
            boolean r3 = r15.changed(r2)
            java.lang.Object r4 = r35.rememberedValue()
            if (r3 != 0) goto L1c6
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r4 != r3) goto L1ce
        L1c6:
            androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda1 r4 = new androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$6$$ExternalSyntheticLambda1
            r4.<init>(r2)
            r15.updateRememberedValue(r4)
        L1ce:
            r2 = r4
            androidx.compose.material3.ScrolledOffset r2 = (androidx.compose.material3.ScrolledOffset) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            long r3 = r31.m2533getNavigationIconContentColor0d7_KjU()
            long r5 = r31.m2535getTitleContentColor0d7_KjU()
            long r7 = r31.m2531getActionIconContentColor0d7_KjU()
            androidx.compose.foundation.layout.Arrangement r9 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r12 = r9.getBottom()
            androidx.compose.foundation.layout.Arrangement r9 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r13 = r9.getStart()
            int r14 = r0.element
            androidx.compose.material3.ComposableSingletons$AppBarKt r0 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r16 = r0.m1627getLambda17$material3_release()
            androidx.compose.material3.ComposableSingletons$AppBarKt r0 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r17 = r0.m1628getLambda18$material3_release()
            r19 = 905969664(0x36000000, float:1.9073486E-6)
            r20 = 3456(0xd80, float:4.843E-42)
            r9 = r27
            r10 = r23
            r11 = r36
            r15 = r30
            r18 = r35
            androidx.compose.material3.AppBarKt.m1456access$TopAppBarLayoutkXwM9vE(r1, r2, r3, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            r35.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r35)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L226
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L226:
            return
    }
}
