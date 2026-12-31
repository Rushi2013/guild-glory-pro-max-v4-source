package androidx.compose.runtime;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: SnapshotFlow.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", f = "SnapshotFlow.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {148, 152, 174}, m = "invokeSuspend", n = {"$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue", "$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue", "found", "$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1<T> extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2<kotlinx.coroutines.flow.FlowCollector<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function0<T> $block;
    int I$0;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    int label;

    SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(kotlin.jvm.functions.Function0<? extends T> r1, kotlin.coroutines.Continuation<? super androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1> r2) {
            r0 = this;
            r0.$block = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 r0 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1
            kotlin.jvm.functions.Function0<T> r1 = r2.$block
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke(r1, r2)
            return r1
    }

    public final java.lang.Object invoke(kotlinx.coroutines.flow.FlowCollector<? super T> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 r1 = (androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L6d
            if (r1 == r5) goto L56
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r1 = r13.L$5
            java.lang.Object r6 = r13.L$4
            androidx.compose.runtime.snapshots.ObserverHandle r6 = (androidx.compose.runtime.snapshots.ObserverHandle) r6
            java.lang.Object r7 = r13.L$3
            kotlinx.coroutines.channels.Channel r7 = (kotlinx.coroutines.channels.Channel) r7
            java.lang.Object r8 = r13.L$2
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r9 = r13.L$1
            androidx.collection.MutableScatterSet r9 = (androidx.collection.MutableScatterSet) r9
            java.lang.Object r10 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
        L28:
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L156
            goto Lc6
        L2d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L35:
            int r1 = r13.I$0
            java.lang.Object r6 = r13.L$5
            java.lang.Object r7 = r13.L$4
            androidx.compose.runtime.snapshots.ObserverHandle r7 = (androidx.compose.runtime.snapshots.ObserverHandle) r7
            java.lang.Object r8 = r13.L$3
            kotlinx.coroutines.channels.Channel r8 = (kotlinx.coroutines.channels.Channel) r8
            java.lang.Object r9 = r13.L$2
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r10 = r13.L$1
            androidx.collection.MutableScatterSet r10 = (androidx.collection.MutableScatterSet) r10
            java.lang.Object r11 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Throwable -> L52
            goto Le7
        L52:
            r14 = move-exception
            r6 = r7
            goto L157
        L56:
            java.lang.Object r1 = r13.L$5
            java.lang.Object r6 = r13.L$4
            androidx.compose.runtime.snapshots.ObserverHandle r6 = (androidx.compose.runtime.snapshots.ObserverHandle) r6
            java.lang.Object r7 = r13.L$3
            kotlinx.coroutines.channels.Channel r7 = (kotlinx.coroutines.channels.Channel) r7
            java.lang.Object r8 = r13.L$2
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r9 = r13.L$1
            androidx.collection.MutableScatterSet r9 = (androidx.collection.MutableScatterSet) r9
            java.lang.Object r10 = r13.L$0
            kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
            goto L28
        L6d:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            r10 = r14
            kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
            androidx.collection.MutableScatterSet r9 = new androidx.collection.MutableScatterSet
            r14 = 0
            r9.<init>(r4, r5, r14)
            androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$readObserver$1 r1 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$readObserver$1
            r1.<init>(r9)
            r8 = r1
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r1 = 2147483647(0x7fffffff, float:NaN)
            r6 = 6
            kotlinx.coroutines.channels.Channel r7 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r14, r14, r6, r14)
            androidx.compose.runtime.snapshots.Snapshot$Companion r14 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$1 r1 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$1
            r1.<init>(r7)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.snapshots.ObserverHandle r6 = r14.registerApplyObserver(r1)
            androidx.compose.runtime.snapshots.Snapshot$Companion r14 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L156
            androidx.compose.runtime.snapshots.Snapshot r14 = r14.takeSnapshot(r8)     // Catch: java.lang.Throwable -> L156
            kotlin.jvm.functions.Function0<T> r1 = r13.$block     // Catch: java.lang.Throwable -> L156
            androidx.compose.runtime.snapshots.Snapshot r11 = r14.makeCurrent()     // Catch: java.lang.Throwable -> L151
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Throwable -> L14c
            r14.restoreCurrent(r11)     // Catch: java.lang.Throwable -> L151
            r14.dispose()     // Catch: java.lang.Throwable -> L156
            r14 = r13
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14     // Catch: java.lang.Throwable -> L156
            r13.L$0 = r10     // Catch: java.lang.Throwable -> L156
            r13.L$1 = r9     // Catch: java.lang.Throwable -> L156
            r13.L$2 = r8     // Catch: java.lang.Throwable -> L156
            r13.L$3 = r7     // Catch: java.lang.Throwable -> L156
            r13.L$4 = r6     // Catch: java.lang.Throwable -> L156
            r13.L$5 = r1     // Catch: java.lang.Throwable -> L156
            r13.label = r5     // Catch: java.lang.Throwable -> L156
            java.lang.Object r14 = r10.emit(r1, r14)     // Catch: java.lang.Throwable -> L156
            if (r14 != r0) goto Lc6
            return r0
        Lc6:
            r14 = r13
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14     // Catch: java.lang.Throwable -> L156
            r13.L$0 = r10     // Catch: java.lang.Throwable -> L156
            r13.L$1 = r9     // Catch: java.lang.Throwable -> L156
            r13.L$2 = r8     // Catch: java.lang.Throwable -> L156
            r13.L$3 = r7     // Catch: java.lang.Throwable -> L156
            r13.L$4 = r6     // Catch: java.lang.Throwable -> L156
            r13.L$5 = r1     // Catch: java.lang.Throwable -> L156
            r13.I$0 = r4     // Catch: java.lang.Throwable -> L156
            r13.label = r3     // Catch: java.lang.Throwable -> L156
            java.lang.Object r14 = r7.receive(r14)     // Catch: java.lang.Throwable -> L156
            if (r14 != r0) goto Le0
            return r0
        Le0:
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r1
            r1 = r4
        Le7:
            java.util.Set r14 = (java.util.Set) r14     // Catch: java.lang.Throwable -> L52
        Le9:
            if (r1 != 0) goto Lf4
            boolean r14 = androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt.access$intersects(r10, r14)     // Catch: java.lang.Throwable -> L52
            if (r14 == 0) goto Lf2
            goto Lf4
        Lf2:
            r1 = r4
            goto Lf5
        Lf4:
            r1 = r5
        Lf5:
            java.lang.Object r14 = r8.mo8131tryReceivePtdJZtk()     // Catch: java.lang.Throwable -> L52
            java.lang.Object r14 = kotlinx.coroutines.channels.ChannelResult.m8141getOrNullimpl(r14)     // Catch: java.lang.Throwable -> L52
            java.util.Set r14 = (java.util.Set) r14     // Catch: java.lang.Throwable -> L52
            if (r14 != 0) goto Le9
            if (r1 == 0) goto L144
            r10.clear()     // Catch: java.lang.Throwable -> L52
            androidx.compose.runtime.snapshots.Snapshot$Companion r14 = androidx.compose.runtime.snapshots.Snapshot.Companion     // Catch: java.lang.Throwable -> L52
            androidx.compose.runtime.snapshots.Snapshot r14 = r14.takeSnapshot(r9)     // Catch: java.lang.Throwable -> L52
            kotlin.jvm.functions.Function0<T> r1 = r13.$block     // Catch: java.lang.Throwable -> L52
            androidx.compose.runtime.snapshots.Snapshot r12 = r14.makeCurrent()     // Catch: java.lang.Throwable -> L13f
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Throwable -> L13a
            r14.restoreCurrent(r12)     // Catch: java.lang.Throwable -> L13f
            r14.dispose()     // Catch: java.lang.Throwable -> L52
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)     // Catch: java.lang.Throwable -> L52
            if (r14 != 0) goto L144
            r14 = r13
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14     // Catch: java.lang.Throwable -> L52
            r13.L$0 = r11     // Catch: java.lang.Throwable -> L52
            r13.L$1 = r10     // Catch: java.lang.Throwable -> L52
            r13.L$2 = r9     // Catch: java.lang.Throwable -> L52
            r13.L$3 = r8     // Catch: java.lang.Throwable -> L52
            r13.L$4 = r7     // Catch: java.lang.Throwable -> L52
            r13.L$5 = r1     // Catch: java.lang.Throwable -> L52
            r13.label = r2     // Catch: java.lang.Throwable -> L52
            java.lang.Object r14 = r11.emit(r1, r14)     // Catch: java.lang.Throwable -> L52
            if (r14 != r0) goto L145
            return r0
        L13a:
            r0 = move-exception
            r14.restoreCurrent(r12)     // Catch: java.lang.Throwable -> L13f
            throw r0     // Catch: java.lang.Throwable -> L13f
        L13f:
            r0 = move-exception
            r14.dispose()     // Catch: java.lang.Throwable -> L52
            throw r0     // Catch: java.lang.Throwable -> L52
        L144:
            r1 = r6
        L145:
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            goto Lc6
        L14c:
            r0 = move-exception
            r14.restoreCurrent(r11)     // Catch: java.lang.Throwable -> L151
            throw r0     // Catch: java.lang.Throwable -> L151
        L151:
            r0 = move-exception
            r14.dispose()     // Catch: java.lang.Throwable -> L156
            throw r0     // Catch: java.lang.Throwable -> L156
        L156:
            r14 = move-exception
        L157:
            r6.dispose()
            throw r14
    }
}
