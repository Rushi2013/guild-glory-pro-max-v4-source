package androidx.lifecycle.compose;
/* compiled from: FlowExt.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aG\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001aI\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000e\u001a?\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0010\u001aA\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"collectAsStateWithLifecycle", "Landroidx/compose/runtime/State;", "T", "Lkotlinx/coroutines/flow/Flow;", "initialValue", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "minActiveState", "Landroidx/lifecycle/Lifecycle$State;", "context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "Lkotlinx/coroutines/flow/StateFlow;", "(Lkotlinx/coroutines/flow/StateFlow;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "(Lkotlinx/coroutines/flow/StateFlow;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "lifecycle-runtime-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class FlowExtKt {
    public static final <T> androidx.compose.runtime.State<T> collectAsStateWithLifecycle(kotlinx.coroutines.flow.Flow<? extends T> r7, T r8, androidx.lifecycle.Lifecycle r9, androidx.lifecycle.Lifecycle.State r10, kotlin.coroutines.CoroutineContext r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 1977777920(0x75e27f00, float:5.742358E32)
            r12.startReplaceableGroup(r0)
            java.lang.String r1 = "C(collectAsStateWithLifecycle)P(1,2,3)170@7594L359,170@7525L428:FlowExt.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 4
            if (r1 == 0) goto L11
            androidx.lifecycle.Lifecycle$State r10 = androidx.lifecycle.Lifecycle.State.STARTED
        L11:
            r3 = r10
            r10 = r14 & 8
            if (r10 == 0) goto L1b
            kotlin.coroutines.EmptyCoroutineContext r10 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            r11 = r10
            kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
        L1b:
            r4 = r11
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L28
            r10 = -1
            java.lang.String r11 = "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:169)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r10, r11)
        L28:
            java.lang.Object[] r10 = new java.lang.Object[]{r7, r9, r3, r4}
            r11 = 710004817(0x2a51d051, float:1.8635203E-13)
            r12.startReplaceableGroup(r11)
            java.lang.String r11 = "CC(remember):FlowExt.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r11)
            boolean r11 = r12.changedInstance(r9)
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r14 = r14 ^ 3072(0xc00, float:4.305E-42)
            r0 = 2048(0x800, float:2.87E-42)
            if (r14 <= r0) goto L49
            boolean r14 = r12.changed(r3)
            if (r14 != 0) goto L4d
        L49:
            r14 = r13 & 3072(0xc00, float:4.305E-42)
            if (r14 != r0) goto L4f
        L4d:
            r14 = 1
            goto L50
        L4f:
            r14 = 0
        L50:
            r11 = r11 | r14
            boolean r14 = r12.changedInstance(r4)
            r11 = r11 | r14
            boolean r14 = r12.changedInstance(r7)
            r11 = r11 | r14
            java.lang.Object r14 = r12.rememberedValue()
            if (r11 != 0) goto L69
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r14 != r11) goto L78
        L69:
            androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1 r11 = new androidx.lifecycle.compose.FlowExtKt$collectAsStateWithLifecycle$1$1
            r6 = 0
            r1 = r11
            r2 = r9
            r5 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r14 = r11
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r12.updateRememberedValue(r14)
        L78:
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r12.endReplaceableGroup()
            int r7 = r13 >> 3
            r7 = r7 & 14
            androidx.compose.runtime.State r7 = androidx.compose.runtime.SnapshotStateKt.produceState(r8, r10, r14, r12, r7)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L8e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8e:
            r12.endReplaceableGroup()
            return r7
    }

    public static final <T> androidx.compose.runtime.State<T> collectAsStateWithLifecycle(kotlinx.coroutines.flow.Flow<? extends T> r9, T r10, androidx.lifecycle.LifecycleOwner r11, androidx.lifecycle.Lifecycle.State r12, kotlin.coroutines.CoroutineContext r13, androidx.compose.runtime.Composer r14, int r15, int r16) {
            r8 = r14
            r0 = r15
            r1 = -1485997211(0xffffffffa76d7b65, float:-3.295725E-15)
            r14.startReplaceableGroup(r1)
            java.lang.String r2 = "C(collectAsStateWithLifecycle)P(1,2,3)130@5826L7,133@5966L164:FlowExt.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r2)
            r2 = r16 & 2
            if (r2 == 0) goto L29
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r4 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r4)
            java.lang.Object r2 = r14.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.lifecycle.LifecycleOwner r2 = (androidx.lifecycle.LifecycleOwner) r2
            goto L2a
        L29:
            r2 = r11
        L2a:
            r3 = r16 & 4
            if (r3 == 0) goto L31
            androidx.lifecycle.Lifecycle$State r3 = androidx.lifecycle.Lifecycle.State.STARTED
            goto L32
        L31:
            r3 = r12
        L32:
            r4 = r16 & 8
            if (r4 == 0) goto L3b
            kotlin.coroutines.EmptyCoroutineContext r4 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r4 = (kotlin.coroutines.CoroutineContext) r4
            goto L3c
        L3b:
            r4 = r13
        L3c:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L48
            r5 = -1
            java.lang.String r6 = "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:133)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r15, r5, r6)
        L48:
            androidx.lifecycle.Lifecycle r2 = r2.getLifecycle()
            r1 = r0 & 14
            int r5 = r0 >> 3
            r5 = r5 & 8
            int r5 = r5 << 3
            r1 = r1 | r5
            r5 = r0 & 112(0x70, float:1.57E-43)
            r1 = r1 | r5
            r5 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r5
            r6 = r1 | r0
            r7 = 0
            r0 = r9
            r1 = r10
            r5 = r14
            androidx.compose.runtime.State r0 = collectAsStateWithLifecycle(r0, r1, r2, r3, r4, r5, r6, r7)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L72
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L72:
            r14.endReplaceableGroup()
            return r0
    }

    public static final <T> androidx.compose.runtime.State<T> collectAsStateWithLifecycle(kotlinx.coroutines.flow.StateFlow<? extends T> r9, androidx.lifecycle.Lifecycle r10, androidx.lifecycle.Lifecycle.State r11, kotlin.coroutines.CoroutineContext r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r0 = -1858162195(0xffffffff913eb1ed, float:-1.5043185E-28)
            r13.startReplaceableGroup(r0)
            java.lang.String r1 = "C(collectAsStateWithLifecycle)P(1,2)95@4299L147:FlowExt.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r15 & 2
            if (r1 == 0) goto L11
            androidx.lifecycle.Lifecycle$State r11 = androidx.lifecycle.Lifecycle.State.STARTED
        L11:
            r4 = r11
            r11 = r15 & 4
            if (r11 == 0) goto L1b
            kotlin.coroutines.EmptyCoroutineContext r11 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            r12 = r11
            kotlin.coroutines.CoroutineContext r12 = (kotlin.coroutines.CoroutineContext) r12
        L1b:
            r5 = r12
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L28
            r11 = -1
            java.lang.String r12 = "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:95)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r14, r11, r12)
        L28:
            r1 = r9
            kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
            java.lang.Object r2 = r9.getValue()
            r9 = r14 & 14
            int r11 = r14 << 3
            r12 = r11 & 896(0x380, float:1.256E-42)
            r9 = r9 | r12
            r12 = r11 & 7168(0x1c00, float:1.0045E-41)
            r9 = r9 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r12
            r7 = r9 | r11
            r8 = 0
            r3 = r10
            r6 = r13
            androidx.compose.runtime.State r9 = collectAsStateWithLifecycle(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            r13.endReplaceableGroup()
            return r9
    }

    public static final <T> androidx.compose.runtime.State<T> collectAsStateWithLifecycle(kotlinx.coroutines.flow.StateFlow<? extends T> r9, androidx.lifecycle.LifecycleOwner r10, androidx.lifecycle.Lifecycle.State r11, kotlin.coroutines.CoroutineContext r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r0 = 743249048(0x2c4d1498, float:2.9143684E-12)
            r13.startReplaceableGroup(r0)
            java.lang.String r1 = "C(collectAsStateWithLifecycle)P(1,2)57@2548L7,60@2688L162:FlowExt.kt#2vxrgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r15 & 1
            if (r1 == 0) goto L26
            androidx.compose.runtime.ProvidableCompositionLocal r10 = androidx.lifecycle.compose.LocalLifecycleOwnerKt.getLocalLifecycleOwner()
            androidx.compose.runtime.CompositionLocal r10 = (androidx.compose.runtime.CompositionLocal) r10
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r2)
            java.lang.Object r10 = r13.consume(r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.lifecycle.LifecycleOwner r10 = (androidx.lifecycle.LifecycleOwner) r10
        L26:
            r1 = r15 & 2
            if (r1 == 0) goto L2c
            androidx.lifecycle.Lifecycle$State r11 = androidx.lifecycle.Lifecycle.State.STARTED
        L2c:
            r4 = r11
            r11 = r15 & 4
            if (r11 == 0) goto L36
            kotlin.coroutines.EmptyCoroutineContext r11 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            r12 = r11
            kotlin.coroutines.CoroutineContext r12 = (kotlin.coroutines.CoroutineContext) r12
        L36:
            r5 = r12
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L43
            r11 = -1
            java.lang.String r12 = "androidx.lifecycle.compose.collectAsStateWithLifecycle (FlowExt.kt:60)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r14, r11, r12)
        L43:
            r1 = r9
            kotlinx.coroutines.flow.Flow r1 = (kotlinx.coroutines.flow.Flow) r1
            java.lang.Object r2 = r9.getValue()
            androidx.lifecycle.Lifecycle r3 = r10.getLifecycle()
            r9 = r14 & 14
            int r10 = r14 << 3
            r11 = r10 & 7168(0x1c00, float:1.0045E-41)
            r9 = r9 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r11
            r7 = r9 | r10
            r8 = 0
            r6 = r13
            androidx.compose.runtime.State r9 = collectAsStateWithLifecycle(r1, r2, r3, r4, r5, r6, r7, r8)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L6a
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6a:
            r13.endReplaceableGroup()
            return r9
    }
}
