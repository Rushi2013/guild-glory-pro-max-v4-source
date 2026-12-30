package kotlin.collections;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: SlidingWindow.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "T", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", f = "SlidingWindow.kt", i = {0, 0, 0, 2, 2, 3, 3}, l = {34, 40, 49, 55, 58}, m = "invokeSuspend", n = {"$this$iterator", "buffer", "gap", "$this$iterator", "buffer", "$this$iterator", "buffer"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
final class SlidingWindowKt$windowedIterator$1<T> extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super java.util.List<? extends T>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    final /* synthetic */ java.util.Iterator<T> $iterator;
    final /* synthetic */ boolean $partialWindows;
    final /* synthetic */ boolean $reuseBuffer;
    final /* synthetic */ int $size;
    final /* synthetic */ int $step;
    int I$0;
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    int label;

    SlidingWindowKt$windowedIterator$1(int r2, int r3, java.util.Iterator<? extends T> r4, boolean r5, boolean r6, kotlin.coroutines.Continuation<? super kotlin.collections.SlidingWindowKt$windowedIterator$1> r7) {
            r1 = this;
            r1.$size = r2
            r1.$step = r3
            r1.$iterator = r4
            r1.$reuseBuffer = r5
            r1.$partialWindows = r6
            r0 = 2
            r1.<init>(r0, r7)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            kotlin.collections.SlidingWindowKt$windowedIterator$1 r7 = new kotlin.collections.SlidingWindowKt$windowedIterator$1
            int r1 = r8.$size
            int r2 = r8.$step
            java.util.Iterator<T> r3 = r8.$iterator
            boolean r4 = r8.$reuseBuffer
            boolean r5 = r8.$partialWindows
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.L$0 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r0 = r1.invoke(r2, r3)
            return r0
    }

    public final java.lang.Object invoke(kotlin.sequences.SequenceScope<? super java.util.List<? extends T>> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            kotlin.coroutines.Continuation r0 = r2.create(r3, r4)
            kotlin.collections.SlidingWindowKt$windowedIterator$1 r0 = (kotlin.collections.SlidingWindowKt$windowedIterator$1) r0
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 1
            r3 = 0
            switch(r1) {
                case 0: goto L59;
                case 1: goto L42;
                case 2: goto L3c;
                case 3: goto L2a;
                case 4: goto L19;
                case 5: goto L13;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L13:
            r0 = r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L19c
        L19:
            r1 = r13
            java.lang.Object r4 = r1.L$1
            kotlin.collections.RingBuffer r4 = (kotlin.collections.RingBuffer) r4
            java.lang.Object r5 = r1.L$0
            kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
            kotlin.ResultKt.throwOnFailure(r14)
            r11 = r1
            r1 = r0
            r0 = r11
            goto L179
        L2a:
            r1 = r13
            java.lang.Object r4 = r1.L$2
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r1.L$1
            kotlin.collections.RingBuffer r5 = (kotlin.collections.RingBuffer) r5
            java.lang.Object r6 = r1.L$0
            kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
            kotlin.ResultKt.throwOnFailure(r14)
            goto L13d
        L3c:
            r0 = r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto Le9
        L42:
            r1 = r13
            int r4 = r1.I$0
            java.lang.Object r5 = r1.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r1.L$1
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.lang.Object r7 = r1.L$0
            kotlin.sequences.SequenceScope r7 = (kotlin.sequences.SequenceScope) r7
            kotlin.ResultKt.throwOnFailure(r14)
            r8 = r7
            r11 = r1
            r1 = r0
            r0 = r11
            goto Laf
        L59:
            kotlin.ResultKt.throwOnFailure(r14)
            r1 = r13
            java.lang.Object r4 = r1.L$0
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            int r5 = r1.$size
            r6 = 1024(0x400, float:1.435E-42)
            int r5 = kotlin.ranges.RangesKt.coerceAtMost(r5, r6)
            int r6 = r1.$step
            int r7 = r1.$size
            int r6 = r6 - r7
            if (r6 < 0) goto Leb
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>(r5)
            r5 = r7
            r7 = 0
            java.util.Iterator<T> r8 = r1.$iterator
            r11 = r1
            r1 = r0
            r0 = r11
            r12 = r8
            r8 = r4
            r4 = r6
            r6 = r5
            r5 = r12
        L81:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto Lc0
            java.lang.Object r9 = r5.next()
            if (r7 <= 0) goto L90
            int r7 = r7 + (-1)
            goto L81
        L90:
            r6.add(r9)
            int r9 = r6.size()
            int r10 = r0.$size
            if (r9 != r10) goto L81
            r7 = r0
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r0.L$0 = r8
            r0.L$1 = r6
            r0.L$2 = r5
            r0.I$0 = r4
            r0.label = r2
            java.lang.Object r7 = r8.yield(r6, r7)
            if (r7 != r1) goto Laf
            return r1
        Laf:
            boolean r7 = r0.$reuseBuffer
            if (r7 == 0) goto Lb7
            r6.clear()
            goto Lbe
        Lb7:
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r0.$size
            r6.<init>(r7)
        Lbe:
            r7 = r4
            goto L81
        Lc0:
            r4 = r6
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r2 = r2 ^ r4
            if (r2 == 0) goto L19e
            boolean r2 = r0.$partialWindows
            if (r2 != 0) goto Ld6
            int r2 = r6.size()
            int r4 = r0.$size
            if (r2 != r4) goto L19e
        Ld6:
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r0.L$0 = r3
            r0.L$1 = r3
            r0.L$2 = r3
            r3 = 2
            r0.label = r3
            java.lang.Object r2 = r8.yield(r6, r2)
            if (r2 != r1) goto Le9
            return r1
        Le9:
            goto L19e
        Leb:
            kotlin.collections.RingBuffer r6 = new kotlin.collections.RingBuffer
            r6.<init>(r5)
            r5 = r6
            java.util.Iterator<T> r6 = r1.$iterator
            r11 = r6
            r6 = r4
            r4 = r11
        Lf6:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L143
            java.lang.Object r7 = r4.next()
            r5.add(r7)
            boolean r7 = r5.isFull()
            if (r7 == 0) goto Lf6
            int r7 = r5.size()
            int r8 = r1.$size
            if (r7 >= r8) goto L118
            int r7 = r1.$size
            kotlin.collections.RingBuffer r5 = r5.expanded(r7)
            goto Lf6
        L118:
            boolean r7 = r1.$reuseBuffer
            if (r7 == 0) goto L120
            r7 = r5
            java.util.List r7 = (java.util.List) r7
            goto L12a
        L120:
            java.util.ArrayList r7 = new java.util.ArrayList
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            r7.<init>(r8)
            java.util.List r7 = (java.util.List) r7
        L12a:
            r8 = r1
            kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
            r1.L$0 = r6
            r1.L$1 = r5
            r1.L$2 = r4
            r9 = 3
            r1.label = r9
            java.lang.Object r7 = r6.yield(r7, r8)
            if (r7 != r0) goto L13d
            return r0
        L13d:
            int r7 = r1.$step
            r5.removeFirst(r7)
            goto Lf6
        L143:
            boolean r4 = r1.$partialWindows
            if (r4 == 0) goto L19d
            r4 = r5
            r5 = r6
            r11 = r1
            r1 = r0
            r0 = r11
        L14c:
            int r6 = r4.size()
            int r7 = r0.$step
            if (r6 <= r7) goto L17f
            boolean r6 = r0.$reuseBuffer
            if (r6 == 0) goto L15c
            r6 = r4
            java.util.List r6 = (java.util.List) r6
            goto L166
        L15c:
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = r4
            java.util.Collection r7 = (java.util.Collection) r7
            r6.<init>(r7)
            java.util.List r6 = (java.util.List) r6
        L166:
            r7 = r0
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r0.L$0 = r5
            r0.L$1 = r4
            r0.L$2 = r3
            r8 = 4
            r0.label = r8
            java.lang.Object r6 = r5.yield(r6, r7)
            if (r6 != r1) goto L179
            return r1
        L179:
            int r6 = r0.$step
            r4.removeFirst(r6)
            goto L14c
        L17f:
            r6 = r4
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r6 = r6.isEmpty()
            r2 = r2 ^ r6
            if (r2 == 0) goto L19e
            r2 = r0
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r0.L$0 = r3
            r0.L$1 = r3
            r0.L$2 = r3
            r3 = 5
            r0.label = r3
            java.lang.Object r2 = r5.yield(r4, r2)
            if (r2 != r1) goto L19c
            return r1
        L19c:
            goto L19e
        L19d:
            r0 = r1
        L19e:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
