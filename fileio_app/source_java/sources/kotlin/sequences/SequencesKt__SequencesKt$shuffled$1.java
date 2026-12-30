package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$shuffled$1", f = "Sequences.kt", i = {0, 0}, l = {145}, m = "invokeSuspend", n = {"$this$sequence", "buffer"}, s = {"L$0", "L$1"})
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
final class SequencesKt__SequencesKt$shuffled$1<T> extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.random.Random $random;
    final /* synthetic */ kotlin.sequences.Sequence<T> $this_shuffled;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    int label;

    SequencesKt__SequencesKt$shuffled$1(kotlin.sequences.Sequence<? extends T> r2, kotlin.random.Random r3, kotlin.coroutines.Continuation<? super kotlin.sequences.SequencesKt__SequencesKt$shuffled$1> r4) {
            r1 = this;
            r1.$this_shuffled = r2
            r1.$random = r3
            r0 = 2
            r1.<init>(r0, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            kotlin.sequences.SequencesKt__SequencesKt$shuffled$1 r0 = new kotlin.sequences.SequencesKt__SequencesKt$shuffled$1
            kotlin.sequences.Sequence<T> r1 = r3.$this_shuffled
            kotlin.random.Random r2 = r3.$random
            r0.<init>(r1, r2, r5)
            r0.L$0 = r4
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r0 = r1.invoke(r2, r3)
            return r0
    }

    public final java.lang.Object invoke(kotlin.sequences.SequenceScope<? super T> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            kotlin.coroutines.Continuation r0 = r2.create(r3, r4)
            kotlin.sequences.SequencesKt__SequencesKt$shuffled$1 r0 = (kotlin.sequences.SequencesKt__SequencesKt$shuffled$1) r0
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            switch(r1) {
                case 0: goto L1e;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L11:
            r1 = r9
            java.lang.Object r2 = r1.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r3 = r1.L$0
            kotlin.sequences.SequenceScope r3 = (kotlin.sequences.SequenceScope) r3
            kotlin.ResultKt.throwOnFailure(r10)
            goto L65
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            r1 = r9
            java.lang.Object r2 = r1.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.sequences.Sequence<T> r3 = r1.$this_shuffled
            java.util.List r3 = kotlin.sequences.SequencesKt.toMutableList(r3)
            r8 = r3
            r3 = r2
            r2 = r8
        L2f:
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r5 = 1
            r4 = r4 ^ r5
            if (r4 == 0) goto L66
            kotlin.random.Random r4 = r1.$random
            int r6 = r2.size()
            int r4 = r4.nextInt(r6)
            java.lang.Object r6 = kotlin.collections.CollectionsKt.removeLast(r2)
            int r7 = r2.size()
            if (r4 >= r7) goto L54
            java.lang.Object r7 = r2.set(r4, r6)
            r6 = r7
        L54:
            r4 = r6
            r6 = r1
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r1.L$0 = r3
            r1.L$1 = r2
            r1.label = r5
            java.lang.Object r4 = r3.yield(r4, r6)
            if (r4 != r0) goto L65
            return r0
        L65:
            goto L2f
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }
}
