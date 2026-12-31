package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "C", "R", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", i = {0, 0}, l = {350}, m = "invokeSuspend", n = {"$this$sequence", "index"}, s = {"L$0", "I$0"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class SequencesKt__SequencesKt$flatMapIndexed$1<R> extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super R>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function1<C, java.util.Iterator<R>> $iterator;
    final /* synthetic */ kotlin.sequences.Sequence<T> $source;
    final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Integer, T, C> $transform;
    int I$0;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    int label;

    SequencesKt__SequencesKt$flatMapIndexed$1(kotlin.sequences.Sequence<? extends T> r1, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends C> r2, kotlin.jvm.functions.Function1<? super C, ? extends java.util.Iterator<? extends R>> r3, kotlin.coroutines.Continuation<? super kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1> r4) {
            r0 = this;
            r0.$source = r1
            r0.$transform = r2
            r0.$iterator = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r5, kotlin.coroutines.Continuation<?> r6) {
            r4 = this;
            kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1 r0 = new kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1
            kotlin.sequences.Sequence<T> r1 = r4.$source
            kotlin.jvm.functions.Function2<java.lang.Integer, T, C> r2 = r4.$transform
            kotlin.jvm.functions.Function1<C, java.util.Iterator<R>> r3 = r4.$iterator
            r0.<init>(r1, r2, r3, r6)
            r0.L$0 = r5
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke(r1, r2)
            return r1
    }

    public final java.lang.Object invoke(kotlin.sequences.SequenceScope<? super R> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1 r1 = (kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L22
            if (r1 != r2) goto L1a
            int r1 = r7.I$0
            java.lang.Object r3 = r7.L$1
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r7.L$0
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r1
            goto L33
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.L$0
            kotlin.sequences.SequenceScope r8 = (kotlin.sequences.SequenceScope) r8
            kotlin.sequences.Sequence<T> r1 = r7.$source
            java.util.Iterator r1 = r1.iterator()
            r3 = 0
            r4 = r8
            r8 = r3
            r3 = r1
        L33:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L6a
            java.lang.Object r1 = r3.next()
            kotlin.jvm.functions.Function2<java.lang.Integer, T, C> r5 = r7.$transform
            int r6 = r8 + 1
            if (r8 >= 0) goto L46
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L46:
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            java.lang.Object r8 = r5.invoke(r8, r1)
            kotlin.jvm.functions.Function1<C, java.util.Iterator<R>> r1 = r7.$iterator
            java.lang.Object r8 = r1.invoke(r8)
            java.util.Iterator r8 = (java.util.Iterator) r8
            r1 = r7
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r7.L$0 = r4
            r7.L$1 = r3
            r7.I$0 = r6
            r7.label = r2
            java.lang.Object r8 = r4.yieldAll(r8, r1)
            if (r8 != r0) goto L68
            return r0
        L68:
            r8 = r6
            goto L33
        L6a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }
}
