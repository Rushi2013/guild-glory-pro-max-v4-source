package androidx.collection;
/* JADX INFO: Add missing generic type declarations: [V, K] */
/* compiled from: ScatterMap.kt */
@kotlin.Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010)\n\u0002\u0010'\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u0096\u0002J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR,\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"androidx/collection/MutableScatterMap$MutableMapWrapper$entries$1$iterator$1", "", "", "current", "", "getCurrent", "()I", "setCurrent", "(I)V", "iterator", "", "getIterator", "()Ljava/util/Iterator;", "setIterator", "(Ljava/util/Iterator;)V", "hasNext", "", "next", "remove", "", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableScatterMap$MutableMapWrapper$entries$1$iterator$1<K, V> implements java.util.Iterator<java.util.Map.Entry<K, V>>, kotlin.jvm.internal.markers.KMutableIterator {
    private int current;
    private java.util.Iterator<? extends java.util.Map.Entry<K, V>> iterator;
    final /* synthetic */ androidx.collection.MutableScatterMap<K, V> this$0;

    /* compiled from: ScatterMap.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "K", "V", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1412}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
    /* renamed from: androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    static final class AnonymousClass1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super java.util.Map.Entry<K, V>>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        long J$0;
        private /* synthetic */ java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        final /* synthetic */ androidx.collection.MutableScatterMap<K, V> this$0;
        final /* synthetic */ androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1<K, V> this$1;

        AnonymousClass1(androidx.collection.MutableScatterMap<K, V> r1, androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1<K, V> r2, kotlin.coroutines.Continuation<? super androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1.AnonymousClass1> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.this$1 = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 r0 = new androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1
                androidx.collection.MutableScatterMap<K, V> r1 = r3.this$0
                androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1<K, V> r2 = r3.this$1
                r0.<init>(r1, r2, r5)
                r0.L$0 = r4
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

        public final java.lang.Object invoke(kotlin.sequences.SequenceScope<? super java.util.Map.Entry<K, V>> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
                androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 r1 = (androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1.AnonymousClass1) r1
                kotlin.Unit r2 = kotlin.Unit.INSTANCE
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r23) {
                r22 = this;
                r0 = r22
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r4 = 8
                r5 = 1
                if (r2 == 0) goto L37
                if (r2 != r5) goto L2f
                int r2 = r0.I$3
                int r6 = r0.I$2
                long r7 = r0.J$0
                int r9 = r0.I$1
                int r10 = r0.I$0
                java.lang.Object r11 = r0.L$3
                long[] r11 = (long[]) r11
                java.lang.Object r12 = r0.L$2
                androidx.collection.MutableScatterMap r12 = (androidx.collection.MutableScatterMap) r12
                java.lang.Object r13 = r0.L$1
                androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1 r13 = (androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1) r13
                java.lang.Object r14 = r0.L$0
                kotlin.sequences.SequenceScope r14 = (kotlin.sequences.SequenceScope) r14
                kotlin.ResultKt.throwOnFailure(r23)
                r3 = r5
                goto Lad
            L2f:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L37:
                kotlin.ResultKt.throwOnFailure(r23)
                java.lang.Object r2 = r0.L$0
                kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
                androidx.collection.MutableScatterMap<K, V> r6 = r0.this$0
                r7 = r6
                androidx.collection.ScatterMap r7 = (androidx.collection.ScatterMap) r7
                androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1<K, V> r8 = r0.this$1
                long[] r7 = r7.metadata
                int r9 = r7.length
                int r9 = r9 + (-2)
                if (r9 < 0) goto Lc9
                r10 = 0
            L4d:
                r11 = r7[r10]
                long r13 = ~r11
                r15 = 7
                long r13 = r13 << r15
                long r13 = r13 & r11
                r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r13 = r13 & r15
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 == 0) goto Lc2
                int r13 = r10 - r9
                int r13 = ~r13
                int r13 = r13 >>> 31
                int r13 = 8 - r13
                r14 = r2
                r2 = 0
                r19 = r11
                r12 = r6
                r11 = r7
                r6 = r13
                r13 = r8
                r7 = r19
                r21 = r10
                r10 = r9
                r9 = r21
            L73:
                if (r2 >= r6) goto Lb5
                r15 = 255(0xff, double:1.26E-321)
                long r15 = r15 & r7
                r17 = 128(0x80, double:6.3E-322)
                int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                if (r15 >= 0) goto Lb0
                int r15 = r9 << 3
                int r15 = r15 + r2
                r13.setCurrent(r15)
                androidx.collection.MutableMapEntry r15 = new androidx.collection.MutableMapEntry
                java.lang.Object[] r3 = r12.keys
                java.lang.Object[] r4 = r12.values
                int r5 = r13.getCurrent()
                r15.<init>(r3, r4, r5)
                r0.L$0 = r14
                r0.L$1 = r13
                r0.L$2 = r12
                r0.L$3 = r11
                r0.I$0 = r10
                r0.I$1 = r9
                r0.J$0 = r7
                r0.I$2 = r6
                r0.I$3 = r2
                r3 = 1
                r0.label = r3
                java.lang.Object r4 = r14.yield(r15, r0)
                if (r4 != r1) goto Lad
                return r1
            Lad:
                r4 = 8
                goto Lb1
            Lb0:
                r3 = r5
            Lb1:
                long r7 = r7 >> r4
                int r2 = r2 + r3
                r5 = r3
                goto L73
            Lb5:
                r3 = r5
                if (r6 != r4) goto Lc9
                r7 = r11
                r6 = r12
                r8 = r13
                r2 = r14
                r19 = r10
                r10 = r9
                r9 = r19
                goto Lc3
            Lc2:
                r3 = r5
            Lc3:
                if (r10 == r9) goto Lc9
                int r10 = r10 + 1
                r5 = r3
                goto L4d
            Lc9:
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                return r1
        }
    }

    MutableScatterMap$MutableMapWrapper$entries$1$iterator$1(androidx.collection.MutableScatterMap<K, V> r3) {
            r2 = this;
            r2.this$0 = r3
            r2.<init>()
            r0 = -1
            r2.current = r0
            androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1 r0 = new androidx.collection.MutableScatterMap$MutableMapWrapper$entries$1$iterator$1$1
            r1 = 0
            r0.<init>(r3, r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.util.Iterator r3 = kotlin.sequences.SequencesKt.iterator(r0)
            r2.iterator = r3
            return
    }

    public final int getCurrent() {
            r1 = this;
            int r0 = r1.current
            return r0
    }

    public final java.util.Iterator<java.util.Map.Entry<K, V>> getIterator() {
            r1 = this;
            java.util.Iterator<? extends java.util.Map$Entry<K, V>> r0 = r1.iterator
            return r0
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            java.util.Iterator<? extends java.util.Map$Entry<K, V>> r0 = r1.iterator
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ java.lang.Object next() {
            r1 = this;
            java.util.Map$Entry r0 = r1.next()
            return r0
    }

    @Override // java.util.Iterator
    public java.util.Map.Entry<K, V> next() {
            r1 = this;
            java.util.Iterator<? extends java.util.Map$Entry<K, V>> r0 = r1.iterator
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r3 = this;
            int r0 = r3.current
            r1 = -1
            if (r0 == r1) goto Lc
            androidx.collection.MutableScatterMap<K, V> r2 = r3.this$0
            r2.removeValueAt(r0)
            r3.current = r1
        Lc:
            return
    }

    public final void setCurrent(int r1) {
            r0 = this;
            r0.current = r1
            return
    }

    public final void setIterator(java.util.Iterator<? extends java.util.Map.Entry<K, V>> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.iterator = r2
            return
    }
}
