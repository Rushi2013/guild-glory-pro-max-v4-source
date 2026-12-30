package kotlin.sequences;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: Sequences.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1", f = "Sequences.kt", i = {}, l = {69, 71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
final class SequencesKt__SequencesKt$ifEmpty$1<T> extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super T>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.sequences.Sequence<T>> $defaultValue;
    final /* synthetic */ kotlin.sequences.Sequence<T> $this_ifEmpty;
    private /* synthetic */ java.lang.Object L$0;
    int label;

    SequencesKt__SequencesKt$ifEmpty$1(kotlin.sequences.Sequence<? extends T> r2, kotlin.jvm.functions.Function0<? extends kotlin.sequences.Sequence<? extends T>> r3, kotlin.coroutines.Continuation<? super kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1> r4) {
            r1 = this;
            r1.$this_ifEmpty = r2
            r1.$defaultValue = r3
            r0 = 2
            r1.<init>(r0, r4)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
            r3 = this;
            kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1 r0 = new kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1
            kotlin.sequences.Sequence<T> r1 = r3.$this_ifEmpty
            kotlin.jvm.functions.Function0<kotlin.sequences.Sequence<T>> r2 = r3.$defaultValue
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
            kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1 r0 = (kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1) r0
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            switch(r1) {
                case 0: goto L1b;
                case 1: goto L16;
                case 2: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L11:
            r0 = r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L16:
            r0 = r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L3d
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r6
            java.lang.Object r2 = r1.L$0
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.sequences.Sequence<T> r3 = r1.$this_ifEmpty
            java.util.Iterator r3 = r3.iterator()
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L3e
            r4 = r1
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5 = 1
            r1.label = r5
            java.lang.Object r2 = r2.yieldAll(r3, r4)
            if (r2 != r0) goto L3c
            return r0
        L3c:
            r0 = r1
        L3d:
            goto L55
        L3e:
            kotlin.jvm.functions.Function0<kotlin.sequences.Sequence<T>> r3 = r1.$defaultValue
            java.lang.Object r3 = r3.invoke()
            kotlin.sequences.Sequence r3 = (kotlin.sequences.Sequence) r3
            r4 = r1
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5 = 2
            r1.label = r5
            java.lang.Object r2 = r2.yieldAll(r3, r4)
            if (r2 != r0) goto L53
            return r0
        L53:
            r0 = r1
        L54:
        L55:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
