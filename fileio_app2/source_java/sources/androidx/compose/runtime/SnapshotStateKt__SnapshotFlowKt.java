package androidx.compose.runtime;
/* compiled from: SnapshotFlow.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\u001a?\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\b\b\u0000\u0010\u0002*\u0002H\u0007\"\u0004\b\u0001\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\b\u001a\u0002H\u00072\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\f2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\r\u001a%\u0010\u000e\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013H\u0002¢\u0006\u0002\b\u0014¨\u0006\u0015"}, d2 = {"snapshotFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "block", "Lkotlin/Function0;", "collectAsState", "Landroidx/compose/runtime/State;", "R", "initial", "context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "Lkotlinx/coroutines/flow/StateFlow;", "(Lkotlinx/coroutines/flow/StateFlow;Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "intersects", "", "Landroidx/collection/MutableScatterSet;", "", "set", "", "intersects$SnapshotStateKt__SnapshotFlowKt", "runtime_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class SnapshotStateKt__SnapshotFlowKt {
    public static final /* synthetic */ boolean access$intersects(androidx.collection.MutableScatterSet r0, java.util.Set r1) {
            boolean r0 = intersects$SnapshotStateKt__SnapshotFlowKt(r0, r1)
            return r0
    }

    public static final <T extends R, R> androidx.compose.runtime.State<R> collectAsState(kotlinx.coroutines.flow.Flow<? extends T> r8, R r9, kotlin.coroutines.CoroutineContext r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            java.lang.String r0 = "C(collectAsState)P(1)65@2578L149,65@2541L186:SnapshotFlow.kt#9igjgp"
            r1 = -606625098(0xffffffffdbd7a2b6, float:-1.21392045E17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            r13 = r13 & 2
            if (r13 == 0) goto L10
            kotlin.coroutines.EmptyCoroutineContext r10 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10
        L10:
            r4 = r10
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L1d
            r10 = -1
            java.lang.String r13 = "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:65)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r10, r13)
        L1d:
            r10 = -498556383(0xffffffffe248a221, float:-9.2525786E20)
            java.lang.String r13 = "CC(remember):SnapshotFlow.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r10, r13)
            boolean r10 = r11.changedInstance(r4)
            boolean r13 = r11.changedInstance(r8)
            r10 = r10 | r13
            java.lang.Object r13 = r11.rememberedValue()
            if (r10 != 0) goto L3c
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r13 != r10) goto L48
        L3c:
            androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1 r10 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$collectAsState$1$1
            r13 = 0
            r10.<init>(r4, r8, r13)
            r13 = r10
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r11.updateRememberedValue(r13)
        L48:
            r5 = r13
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            int r10 = r12 >> 3
            r10 = r10 & 14
            int r13 = r12 << 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r10 = r10 | r13
            r12 = r12 & 896(0x380, float:1.256E-42)
            r7 = r10 | r12
            r2 = r9
            r3 = r8
            r6 = r11
            androidx.compose.runtime.State r8 = androidx.compose.runtime.SnapshotStateKt.produceState(r2, r3, r4, r5, r6, r7)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            return r8
    }

    public static final <T> androidx.compose.runtime.State<T> collectAsState(kotlinx.coroutines.flow.StateFlow<? extends T> r8, kotlin.coroutines.CoroutineContext r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            java.lang.String r0 = "C(collectAsState)49@1909L30:SnapshotFlow.kt#9igjgp"
            r1 = -1439883919(0xffffffffaa2d1d71, float:-1.5375701E-13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            r12 = r12 & 1
            if (r12 == 0) goto L10
            kotlin.coroutines.EmptyCoroutineContext r9 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r9 = (kotlin.coroutines.CoroutineContext) r9
        L10:
            r4 = r9
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1d
            r9 = -1
            java.lang.String r12 = "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:49)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r9, r12)
        L1d:
            r2 = r8
            kotlinx.coroutines.flow.Flow r2 = (kotlinx.coroutines.flow.Flow) r2
            java.lang.Object r3 = r8.getValue()
            r8 = r11 & 14
            int r9 = r11 << 3
            r9 = r9 & 896(0x380, float:1.256E-42)
            r6 = r8 | r9
            r7 = 0
            r5 = r10
            androidx.compose.runtime.State r8 = androidx.compose.runtime.SnapshotStateKt.collectAsState(r2, r3, r4, r5, r6, r7)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L3b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r8
    }

    private static final boolean intersects$SnapshotStateKt__SnapshotFlowKt(androidx.collection.MutableScatterSet<java.lang.Object> r13, java.util.Set<? extends java.lang.Object> r14) {
            androidx.collection.ScatterSet r13 = (androidx.collection.ScatterSet) r13
            java.lang.Object[] r0 = r13.elements
            long[] r13 = r13.metadata
            int r1 = r13.length
            int r1 = r1 + (-2)
            r2 = 0
            if (r1 < 0) goto L4a
            r3 = r2
        Ld:
            r4 = r13[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L45
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L27:
            if (r8 >= r6) goto L43
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L3f
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            boolean r9 = r14.contains(r9)
            if (r9 == 0) goto L3f
            r2 = 1
            goto L4a
        L3f:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L27
        L43:
            if (r6 != r7) goto L4a
        L45:
            if (r3 == r1) goto L4a
            int r3 = r3 + 1
            goto Ld
        L4a:
            return r2
    }

    public static final <T> kotlinx.coroutines.flow.Flow<T> snapshotFlow(kotlin.jvm.functions.Function0<? extends T> r2) {
            androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 r0 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            kotlinx.coroutines.flow.Flow r2 = kotlinx.coroutines.flow.FlowKt.flow(r0)
            return r2
    }
}
