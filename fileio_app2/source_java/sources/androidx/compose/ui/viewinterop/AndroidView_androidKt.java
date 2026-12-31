package androidx.compose.ui.viewinterop;
/* compiled from: AndroidView.android.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ay\u0010\u0007\u001a\u00020\u0003\"\b\b\u0000\u0010\b*\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\b0\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00030\u00012\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00030\u0001H\u0007¢\u0006\u0002\u0010\u0010\u001aK\u0010\u0007\u001a\u00020\u0003\"\b\b\u0000\u0010\b*\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\b0\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u00020\u00030\u0001H\u0007¢\u0006\u0002\u0010\u0011\u001a1\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\"\b\b\u0000\u0010\b*\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\b0\u0001H\u0003¢\u0006\u0002\u0010\u0015\u001a\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\b0\u0017\"\b\b\u0000\u0010\b*\u00020\u0002*\u00020\u0014H\u0002\u001a^\u0010\u0018\u001a\u00020\u0003\"\b\b\u0000\u0010\b*\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00140\u00192\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002ø\u0001\u0000¢\u0006\u0004\b&\u0010'\"\"\u0010\u0000\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"NoOpUpdate", "Lkotlin/Function1;", "Landroid/view/View;", "", "Lkotlin/ExtensionFunctionType;", "getNoOpUpdate", "()Lkotlin/jvm/functions/Function1;", "AndroidView", "T", "factory", "Landroid/content/Context;", "modifier", "Landroidx/compose/ui/Modifier;", "onReset", "onRelease", "update", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "createAndroidViewNodeFactory", "Lkotlin/Function0;", "Landroidx/compose/ui/node/LayoutNode;", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "requireViewFactoryHolder", "Landroidx/compose/ui/viewinterop/ViewFactoryHolder;", "updateViewHolderParams", "Landroidx/compose/runtime/Updater;", "compositeKeyHash", "", "density", "Landroidx/compose/ui/unit/Density;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "savedStateRegistryOwner", "Landroidx/savedstate/SavedStateRegistryOwner;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "compositionLocalMap", "Landroidx/compose/runtime/CompositionLocalMap;", "updateViewHolderParams-6NefGtU", "(Landroidx/compose/runtime/Composer;Landroidx/compose/ui/Modifier;ILandroidx/compose/ui/unit/Density;Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/runtime/CompositionLocalMap;)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidView_androidKt {
    private static final kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> NoOpUpdate = null;

    static {
            androidx.compose.ui.viewinterop.AndroidView_androidKt$NoOpUpdate$1 r0 = androidx.compose.ui.viewinterop.AndroidView_androidKt$NoOpUpdate$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.viewinterop.AndroidView_androidKt.NoOpUpdate = r0
            return
    }

    public static final <T extends android.view.View> void AndroidView(kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> r9, androidx.compose.ui.Modifier r10, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = -1783766393(0xffffffff95ade287, float:-7.023154E-26)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(AndroidView)108@5537L130:AndroidView.android.kt#z33iqn"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L13
            r1 = r13 | 6
            goto L23
        L13:
            r1 = r13 & 6
            if (r1 != 0) goto L22
            boolean r1 = r12.changedInstance(r9)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r13
            goto L23
        L22:
            r1 = r13
        L23:
            r2 = r14 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r3 = r13 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r12.changed(r10)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r1 = r1 | r3
        L3a:
            r3 = r14 & 4
            if (r3 == 0) goto L41
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r4 = r13 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L51
            boolean r4 = r12.changedInstance(r11)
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
            if (r4 != r5) goto L64
            boolean r4 = r12.getSkipping()
            if (r4 != 0) goto L5e
            goto L64
        L5e:
            r12.skipToGroupEnd()
        L61:
            r3 = r10
            r4 = r11
            goto L9e
        L64:
            if (r2 == 0) goto L6a
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
        L6a:
            if (r3 == 0) goto L6e
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> r11 = androidx.compose.ui.viewinterop.AndroidView_androidKt.NoOpUpdate
        L6e:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L7a
            r2 = -1
            java.lang.String r3 = "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:107)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L7a:
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> r4 = androidx.compose.ui.viewinterop.AndroidView_androidKt.NoOpUpdate
            r0 = r1 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r2 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            int r1 = r1 << 6
            r1 = r1 & r2
            r7 = r0 | r1
            r8 = 4
            r3 = 0
            r1 = r9
            r2 = r10
            r5 = r11
            r6 = r12
            AndroidView(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L61
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L61
        L9e:
            androidx.compose.runtime.ScopeUpdateScope r10 = r12.endRestartGroup()
            if (r10 == 0) goto Lb2
            androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1 r11 = new androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$1
            r1 = r11
            r2 = r9
            r5 = r13
            r6 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        Lb2:
            return
    }

    public static final <T extends android.view.View> void AndroidView(kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> r21, androidx.compose.ui.Modifier r22, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r23, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r24, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
            r1 = r21
            r6 = r27
            r0 = -180024211(0xfffffffff5450c6d, float:-2.497887E32)
            r2 = r26
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(AndroidView)P(!2,3)212@11953L23,214@12100L7,215@12155L7,222@12611L7,223@12682L7:AndroidView.android.kt#z33iqn"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r28 & 1
            if (r3 == 0) goto L19
            r3 = r6 | 6
            goto L29
        L19:
            r3 = r6 & 6
            if (r3 != 0) goto L28
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L25
            r3 = 4
            goto L26
        L25:
            r3 = 2
        L26:
            r3 = r3 | r6
            goto L29
        L28:
            r3 = r6
        L29:
            r4 = r28 & 2
            if (r4 == 0) goto L30
            r3 = r3 | 48
            goto L43
        L30:
            r5 = r6 & 48
            if (r5 != 0) goto L43
            r5 = r22
            boolean r7 = r2.changed(r5)
            if (r7 == 0) goto L3f
            r7 = 32
            goto L41
        L3f:
            r7 = 16
        L41:
            r3 = r3 | r7
            goto L45
        L43:
            r5 = r22
        L45:
            r7 = r28 & 4
            if (r7 == 0) goto L4c
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L5f
        L4c:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L5f
            r8 = r23
            boolean r9 = r2.changedInstance(r8)
            if (r9 == 0) goto L5b
            r9 = 256(0x100, float:3.59E-43)
            goto L5d
        L5b:
            r9 = 128(0x80, float:1.8E-43)
        L5d:
            r3 = r3 | r9
            goto L61
        L5f:
            r8 = r23
        L61:
            r9 = r28 & 8
            if (r9 == 0) goto L68
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L68:
            r10 = r6 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L7b
            r10 = r24
            boolean r11 = r2.changedInstance(r10)
            if (r11 == 0) goto L77
            r11 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r11 = 1024(0x400, float:1.435E-42)
        L79:
            r3 = r3 | r11
            goto L7d
        L7b:
            r10 = r24
        L7d:
            r11 = r28 & 16
            if (r11 == 0) goto L84
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L97
        L84:
            r12 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L97
            r12 = r25
            boolean r13 = r2.changedInstance(r12)
            if (r13 == 0) goto L93
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r13 = 8192(0x2000, float:1.148E-41)
        L95:
            r3 = r3 | r13
            goto L99
        L97:
            r12 = r25
        L99:
            r13 = r3 & 9363(0x2493, float:1.312E-41)
            r14 = 9362(0x2492, float:1.3119E-41)
            if (r13 != r14) goto Lae
            boolean r13 = r2.getSkipping()
            if (r13 != 0) goto La6
            goto Lae
        La6:
            r2.skipToGroupEnd()
            r4 = r5
        Laa:
            r3 = r8
            r5 = r12
            goto L1f1
        Lae:
            if (r4 == 0) goto Lb5
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto Lb6
        Lb5:
            r4 = r5
        Lb6:
            if (r7 == 0) goto Lba
            r5 = 0
            r8 = r5
        Lba:
            if (r9 == 0) goto Lbf
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> r5 = androidx.compose.ui.viewinterop.AndroidView_androidKt.NoOpUpdate
            r10 = r5
        Lbf:
            if (r11 == 0) goto Lc4
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> r5 = androidx.compose.ui.viewinterop.AndroidView_androidKt.NoOpUpdate
            r12 = r5
        Lc4:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Ld0
            r5 = -1
            java.lang.String r7 = "androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:211)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r5, r7)
        Ld0:
            r0 = 0
            int r15 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r2, r0)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.viewinterop.FocusGroupNode_androidKt.focusInteropModifier(r4)
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r2, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r5 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r7 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r7)
            java.lang.Object r0 = r2.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r16 = r0
            androidx.compose.ui.unit.Density r16 = (androidx.compose.ui.unit.Density) r16
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalLayoutDirection()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r7)
            java.lang.Object r0 = r2.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r19 = r0
            androidx.compose.ui.unit.LayoutDirection r19 = (androidx.compose.ui.unit.LayoutDirection) r19
            androidx.compose.runtime.CompositionLocalMap r20 = r2.getCurrentCompositionLocalMap()
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r7)
            java.lang.Object r0 = r2.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r17 = r0
            androidx.lifecycle.LifecycleOwner r17 = (androidx.lifecycle.LifecycleOwner) r17
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalSavedStateRegistryOwner()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r5, r7)
            java.lang.Object r0 = r2.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r18 = r0
            androidx.savedstate.SavedStateRegistryOwner r18 = (androidx.savedstate.SavedStateRegistryOwner) r18
            if (r8 == 0) goto L193
            r0 = 607871394(0x243b61a2, float:4.063186E-17)
            r2.startReplaceGroup(r0)
            java.lang.String r0 = "227@12792L37,226@12726L843"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r0)
            r0 = r3 & 14
            kotlin.jvm.functions.Function0 r0 = createAndroidViewNodeFactory(r1, r2, r0)
            r3 = 1405779621(0x53ca7ea5, float:1.7394163E12)
            java.lang.String r5 = "CC(ReusableComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r3, r5)
            androidx.compose.runtime.Applier r3 = r2.getApplier()
            boolean r3 = r3 instanceof androidx.compose.ui.node.UiApplier
            if (r3 != 0) goto L15c
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L15c:
            r2.startReusableNode()
            boolean r3 = r2.getInserting()
            if (r3 == 0) goto L169
            r2.createNode(r0)
            goto L16c
        L169:
            r2.useNode()
        L16c:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            r13 = r0
            m6548updateViewHolderParams6NefGtU(r13, r14, r15, r16, r17, r18, r19, r20)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1 r3 = androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$1.INSTANCE
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.Updater.m3340setimpl(r0, r8, r3)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2 r3 = androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$2.INSTANCE
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.Updater.m3340setimpl(r0, r12, r3)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3 r3 = androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$2$3.INSTANCE
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.Updater.m3340setimpl(r0, r10, r3)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endReplaceGroup()
            goto L1e6
        L193:
            r0 = 608726777(0x24486ef9, float:4.3462084E-17)
            r2.startReplaceGroup(r0)
            java.lang.String r0 = "245@13649L37,244@13591L756"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r0)
            r0 = r3 & 14
            kotlin.jvm.functions.Function0 r0 = createAndroidViewNodeFactory(r1, r2, r0)
            r3 = 1886828752(0x7076b8d0, float:3.0542695E29)
            java.lang.String r5 = "CC(ComposeNode):Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r3, r5)
            androidx.compose.runtime.Applier r3 = r2.getApplier()
            boolean r3 = r3 instanceof androidx.compose.ui.node.UiApplier
            if (r3 != 0) goto L1b7
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1b7:
            r2.startNode()
            boolean r3 = r2.getInserting()
            if (r3 == 0) goto L1c4
            r2.createNode(r0)
            goto L1c7
        L1c4:
            r2.useNode()
        L1c7:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r2)
            r13 = r0
            m6548updateViewHolderParams6NefGtU(r13, r14, r15, r16, r17, r18, r19, r20)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1 r3 = androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$1.INSTANCE
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.Updater.m3340setimpl(r0, r12, r3)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2 r3 = androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$3$2.INSTANCE
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.Updater.m3340setimpl(r0, r10, r3)
            r2.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            r2.endReplaceGroup()
        L1e6:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Laa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Laa
        L1f1:
            androidx.compose.runtime.ScopeUpdateScope r8 = r2.endRestartGroup()
            if (r8 == 0) goto L20a
            androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4 r9 = new androidx.compose.ui.viewinterop.AndroidView_androidKt$AndroidView$4
            r0 = r9
            r1 = r21
            r2 = r4
            r4 = r10
            r6 = r27
            r7 = r28
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r8.updateScope(r9)
        L20a:
            return
    }

    public static final /* synthetic */ androidx.compose.ui.viewinterop.ViewFactoryHolder access$requireViewFactoryHolder(androidx.compose.ui.node.LayoutNode r0) {
            androidx.compose.ui.viewinterop.ViewFactoryHolder r0 = requireViewFactoryHolder(r0)
            return r0
    }

    private static final <T extends android.view.View> kotlin.jvm.functions.Function0<androidx.compose.ui.node.LayoutNode> createAndroidViewNodeFactory(kotlin.jvm.functions.Function1<? super android.content.Context, ? extends T> r9, androidx.compose.runtime.Composer r10, int r11) {
            java.lang.String r0 = "C(createAndroidViewNodeFactory)267@14499L23,268@14554L7,269@14588L28,270@14668L7,271@14706L7,273@14726L297:AndroidView.android.kt#z33iqn"
            r1 = 2030558801(0x7907de51, float:4.4091824E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:266)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r0, r2)
        L14:
            r0 = 0
            int r6 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r10, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r3 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r3)
            java.lang.Object r1 = r10.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r4 = r1
            android.content.Context r4 = (android.content.Context) r4
            androidx.compose.runtime.CompositionContext r5 = androidx.compose.runtime.ComposablesKt.rememberCompositionContext(r10, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.runtime.saveable.SaveableStateRegistryKt.getLocalSaveableStateRegistry()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r3)
            java.lang.Object r1 = r10.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r7 = r1
            androidx.compose.runtime.saveable.SaveableStateRegistry r7 = (androidx.compose.runtime.saveable.SaveableStateRegistry) r7
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalView()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r3)
            java.lang.Object r1 = r10.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r8 = r1
            android.view.View r8 = (android.view.View) r8
            r1 = -1137327224(0xffffffffbc35c388, float:-0.011093982)
            java.lang.String r2 = "CC(remember):AndroidView.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r2)
            boolean r1 = r10.changedInstance(r4)
            r2 = r11 & 14
            r2 = r2 ^ 6
            r3 = 4
            if (r2 <= r3) goto L74
            boolean r2 = r10.changed(r9)
            if (r2 != 0) goto L78
        L74:
            r11 = r11 & 6
            if (r11 != r3) goto L79
        L78:
            r0 = 1
        L79:
            r11 = r1 | r0
            boolean r0 = r10.changedInstance(r5)
            r11 = r11 | r0
            boolean r0 = r10.changedInstance(r7)
            r11 = r11 | r0
            boolean r0 = r10.changed(r6)
            r11 = r11 | r0
            boolean r0 = r10.changedInstance(r8)
            r11 = r11 | r0
            java.lang.Object r0 = r10.rememberedValue()
            if (r11 != 0) goto L9d
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r0 != r11) goto Lae
        L9d:
            androidx.compose.ui.viewinterop.AndroidView_androidKt$createAndroidViewNodeFactory$1$1 r11 = new androidx.compose.ui.viewinterop.AndroidView_androidKt$createAndroidViewNodeFactory$1$1
            r1 = r11
            r2 = r4
            r3 = r9
            r4 = r5
            r5 = r7
            r7 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0 = r11
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r10.updateRememberedValue(r0)
        Lae:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Lbc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbc:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r0
    }

    public static final kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> getNoOpUpdate() {
            kotlin.jvm.functions.Function1<android.view.View, kotlin.Unit> r0 = androidx.compose.ui.viewinterop.AndroidView_androidKt.NoOpUpdate
            return r0
    }

    private static final <T extends android.view.View> androidx.compose.ui.viewinterop.ViewFactoryHolder<T> requireViewFactoryHolder(androidx.compose.ui.node.LayoutNode r0) {
            androidx.compose.ui.viewinterop.AndroidViewHolder r0 = r0.getInteropViewFactoryHolder$ui_release()
            if (r0 == 0) goto L9
            androidx.compose.ui.viewinterop.ViewFactoryHolder r0 = (androidx.compose.ui.viewinterop.ViewFactoryHolder) r0
            return r0
        L9:
            java.lang.String r0 = "Required value was null."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    /* renamed from: updateViewHolderParams-6NefGtU  reason: not valid java name */
    private static final <T extends android.view.View> void m6548updateViewHolderParams6NefGtU(androidx.compose.runtime.Composer r1, androidx.compose.ui.Modifier r2, int r3, androidx.compose.ui.unit.Density r4, androidx.lifecycle.LifecycleOwner r5, androidx.savedstate.SavedStateRegistryOwner r6, androidx.compose.ui.unit.LayoutDirection r7, androidx.compose.runtime.CompositionLocalMap r8) {
            androidx.compose.ui.node.ComposeUiNode$Companion r0 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r0 = r0.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r8, r0)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$1 r8 = androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$1.INSTANCE
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            androidx.compose.runtime.Updater.m3340setimpl(r1, r2, r8)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$2 r2 = androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$2.INSTANCE
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.Updater.m3340setimpl(r1, r4, r2)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$3 r2 = androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$3.INSTANCE
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.Updater.m3340setimpl(r1, r5, r2)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$4 r2 = androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$4.INSTANCE
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.Updater.m3340setimpl(r1, r6, r2)
            androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$5 r2 = androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$5.INSTANCE
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.Updater.m3340setimpl(r1, r7, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r1.getInserting()
            if (r4 != 0) goto L46
            java.lang.Object r4 = r1.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L54
        L46:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r1.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.apply(r3, r2)
        L54:
            return
    }
}
