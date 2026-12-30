package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [R] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "C", "R", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1", f = "Sequences.kt", i = {0, 0}, l = {332}, m = "invokeSuspend", n = {"$this$sequence", "index"}, s = {"L$0", "I$0"})
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
final class SequencesKt__SequencesKt$flatMapIndexed$1<R> extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super R>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function1<C, java.util.Iterator<R>> $iterator;
    final /* synthetic */ kotlin.sequences.Sequence<T> $source;
    final /* synthetic */ kotlin.jvm.functions.Function2<java.lang.Integer, T, C> $transform;
    int I$0;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    int label;

    SequencesKt__SequencesKt$flatMapIndexed$1(kotlin.sequences.Sequence<? extends T> r2, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends C> r3, kotlin.jvm.functions.Function1<? super C, ? extends java.util.Iterator<? extends R>> r4, kotlin.coroutines.Continuation<? super kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1> r5) {
            r1 = this;
            r1.$source = r2
            r1.$transform = r3
            r1.$iterator = r4
            r0 = 2
            r1.<init>(r0, r5)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r0 = r1.invoke(r2, r3)
            return r0
    }

    public final java.lang.Object invoke(kotlin.sequences.SequenceScope<? super R> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            kotlin.coroutines.Continuation r0 = r2.create(r3, r4)
            kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1 r0 = (kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1) r0
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            switch(r1) {
                case 0: goto L20;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L11:
            r1 = r10
            int r2 = r1.I$0
            java.lang.Object r3 = r1.L$1
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r1.L$0
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6a
        L20:
            kotlin.ResultKt.throwOnFailure(r11)
            r1 = r10
            java.lang.Object r2 = r1.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            r3 = 0
            kotlin.sequences.Sequence<T> r4 = r1.$source
            java.util.Iterator r4 = r4.iterator()
            r9 = r4
            r4 = r2
            r2 = r3
            r3 = r9
        L33:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L6b
            java.lang.Object r5 = r3.next()
            kotlin.jvm.functions.Function2<java.lang.Integer, T, C> r6 = r1.$transform
            int r7 = r2 + 1
            if (r2 >= 0) goto L46
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L46:
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            java.lang.Object r2 = r6.invoke(r2, r5)
            kotlin.jvm.functions.Function1<C, java.util.Iterator<R>> r5 = r1.$iterator
            java.lang.Object r5 = r5.invoke(r2)
            java.util.Iterator r5 = (java.util.Iterator) r5
            r6 = r1
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r1.L$0 = r4
            r1.L$1 = r3
            r1.I$0 = r7
            r8 = 1
            r1.label = r8
            java.lang.Object r2 = r4.yieldAll(r5, r6)
            if (r2 != r0) goto L69
            return r0
        L69:
            r2 = r7
        L6a:
            goto L33
        L6b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }
}
