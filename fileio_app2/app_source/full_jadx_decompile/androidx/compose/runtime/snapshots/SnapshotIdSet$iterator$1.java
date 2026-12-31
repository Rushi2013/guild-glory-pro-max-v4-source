package androidx.compose.runtime.snapshots;
/* compiled from: SnapshotIdSet.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", f = "SnapshotIdSet.kt", i = {0, 0, 1, 1, 2, 2}, l = {295, 300, 307}, m = "invokeSuspend", n = {"$this$sequence", "belowBound", "$this$sequence", "index", "$this$sequence", "index"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SnapshotIdSet$iterator$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super java.lang.Integer>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    int I$0;
    int I$1;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    int label;
    final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotIdSet this$0;

    SnapshotIdSet$iterator$1(androidx.compose.runtime.snapshots.SnapshotIdSet r1, kotlin.coroutines.Continuation<? super androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1 r0 = new androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1
            androidx.compose.runtime.snapshots.SnapshotIdSet r1 = r2.this$0
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.sequences.SequenceScope<? super java.lang.Integer> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.sequences.SequenceScope<? super java.lang.Integer> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1 r1 = (androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            r20 = this;
            r0 = r20
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            r6 = 3
            r7 = 2
            r8 = 64
            r10 = 0
            r12 = 1
            if (r2 == 0) goto L49
            if (r2 == r12) goto L39
            if (r2 == r7) goto L2e
            if (r2 != r6) goto L26
            int r2 = r0.I$0
            java.lang.Object r7 = r0.L$0
            kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
            kotlin.ResultKt.throwOnFailure(r21)
            r13 = r6
            goto Lf6
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2e:
            int r2 = r0.I$0
            java.lang.Object r13 = r0.L$0
            kotlin.sequences.SequenceScope r13 = (kotlin.sequences.SequenceScope) r13
            kotlin.ResultKt.throwOnFailure(r21)
            goto Lb6
        L39:
            int r2 = r0.I$1
            int r13 = r0.I$0
            java.lang.Object r14 = r0.L$1
            int[] r14 = (int[]) r14
            java.lang.Object r15 = r0.L$0
            kotlin.sequences.SequenceScope r15 = (kotlin.sequences.SequenceScope) r15
            kotlin.ResultKt.throwOnFailure(r21)
            goto L79
        L49:
            kotlin.ResultKt.throwOnFailure(r21)
            java.lang.Object r2 = r0.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            androidx.compose.runtime.snapshots.SnapshotIdSet r13 = r0.this$0
            int[] r13 = androidx.compose.runtime.snapshots.SnapshotIdSet.access$getBelowBound$p(r13)
            if (r13 == 0) goto L7d
            int r14 = r13.length
            r15 = r2
            r2 = r14
            r14 = r13
            r13 = 0
        L5d:
            if (r13 >= r2) goto L7c
            r16 = r14[r13]
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r16)
            r6 = r0
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r0.L$0 = r15
            r0.L$1 = r14
            r0.I$0 = r13
            r0.I$1 = r2
            r0.label = r12
            java.lang.Object r6 = r15.yield(r9, r6)
            if (r6 != r1) goto L79
            return r1
        L79:
            int r13 = r13 + r12
            r6 = 3
            goto L5d
        L7c:
            r2 = r15
        L7d:
            androidx.compose.runtime.snapshots.SnapshotIdSet r6 = r0.this$0
            long r13 = androidx.compose.runtime.snapshots.SnapshotIdSet.access$getLowerSet$p(r6)
            int r6 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r6 == 0) goto Lb9
            r13 = r2
            r2 = 0
        L89:
            if (r2 >= r8) goto Lb8
            androidx.compose.runtime.snapshots.SnapshotIdSet r6 = r0.this$0
            long r14 = androidx.compose.runtime.snapshots.SnapshotIdSet.access$getLowerSet$p(r6)
            long r18 = r4 << r2
            long r14 = r14 & r18
            int r6 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r6 == 0) goto Lb6
            androidx.compose.runtime.snapshots.SnapshotIdSet r6 = r0.this$0
            int r6 = androidx.compose.runtime.snapshots.SnapshotIdSet.access$getLowerBound$p(r6)
            int r6 = r6 + r2
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r6)
            r9 = r0
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r0.L$0 = r13
            r0.L$1 = r3
            r0.I$0 = r2
            r0.label = r7
            java.lang.Object r6 = r13.yield(r6, r9)
            if (r6 != r1) goto Lb6
            return r1
        Lb6:
            int r2 = r2 + r12
            goto L89
        Lb8:
            r2 = r13
        Lb9:
            androidx.compose.runtime.snapshots.SnapshotIdSet r6 = r0.this$0
            long r6 = androidx.compose.runtime.snapshots.SnapshotIdSet.access$getUpperSet$p(r6)
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 == 0) goto Lfb
            r7 = r2
            r9 = 0
        Lc5:
            if (r9 >= r8) goto Lfb
            androidx.compose.runtime.snapshots.SnapshotIdSet r2 = r0.this$0
            long r13 = androidx.compose.runtime.snapshots.SnapshotIdSet.access$getUpperSet$p(r2)
            long r17 = r4 << r9
            long r13 = r13 & r17
            int r2 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r2 == 0) goto Lf8
            int r2 = r9 + 64
            androidx.compose.runtime.snapshots.SnapshotIdSet r6 = r0.this$0
            int r6 = androidx.compose.runtime.snapshots.SnapshotIdSet.access$getLowerBound$p(r6)
            int r2 = r2 + r6
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r6 = r0
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r0.L$0 = r7
            r0.L$1 = r3
            r0.I$0 = r9
            r13 = 3
            r0.label = r13
            java.lang.Object r2 = r7.yield(r2, r6)
            if (r2 != r1) goto Lf5
            return r1
        Lf5:
            r2 = r9
        Lf6:
            r9 = r2
            goto Lf9
        Lf8:
            r13 = 3
        Lf9:
            int r9 = r9 + r12
            goto Lc5
        Lfb:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
