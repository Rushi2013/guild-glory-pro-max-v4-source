package kotlin.io.path;
/* compiled from: PathTreeWalk.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {184, 190, 199, 205}, m = "invokeSuspend", n = {"$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader", "$this$iterator", "stack", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
final class PathTreeWalk$dfsIterator$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super java.nio.file.Path>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    int label;
    final /* synthetic */ kotlin.io.path.PathTreeWalk this$0;

    PathTreeWalk$dfsIterator$1(kotlin.io.path.PathTreeWalk r2, kotlin.coroutines.Continuation<? super kotlin.io.path.PathTreeWalk$dfsIterator$1> r3) {
            r1 = this;
            r1.this$0 = r2
            r0 = 2
            r1.<init>(r0, r3)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            kotlin.io.path.PathTreeWalk$dfsIterator$1 r0 = new kotlin.io.path.PathTreeWalk$dfsIterator$1
            kotlin.io.path.PathTreeWalk r1 = r2.this$0
            r0.<init>(r1, r4)
            r0.L$0 = r3
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.sequences.SequenceScope<? super java.nio.file.Path> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            kotlin.sequences.SequenceScope r2 = (kotlin.sequences.SequenceScope) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            java.lang.Object r0 = r1.invoke2(r2, r3)
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.sequences.SequenceScope<? super java.nio.file.Path> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            kotlin.coroutines.Continuation r0 = r2.create(r3, r4)
            kotlin.io.path.PathTreeWalk$dfsIterator$1 r0 = (kotlin.io.path.PathTreeWalk$dfsIterator$1) r0
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            r17 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r1 = r17
            int r2 = r1.label
            r3 = 0
            r4 = 1
            r5 = 0
            switch(r2) {
                case 0: goto L88;
                case 1: goto L66;
                case 2: goto L50;
                case 3: goto L2e;
                case 4: goto L16;
                default: goto Le;
            }
        Le:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L16:
            r2 = r17
            r6 = r18
            r7 = 0
            java.lang.Object r8 = r2.L$2
            kotlin.io.path.DirectoryEntriesReader r8 = (kotlin.io.path.DirectoryEntriesReader) r8
            java.lang.Object r9 = r2.L$1
            kotlin.collections.ArrayDeque r9 = (kotlin.collections.ArrayDeque) r9
            java.lang.Object r10 = r2.L$0
            kotlin.sequences.SequenceScope r10 = (kotlin.sequences.SequenceScope) r10
            kotlin.ResultKt.throwOnFailure(r6)
            r12 = r7
            r7 = r5
            goto L251
        L2e:
            r2 = r17
            r6 = r18
            r7 = 0
            java.lang.Object r8 = r2.L$5
            java.nio.file.Path r8 = (java.nio.file.Path) r8
            java.lang.Object r9 = r2.L$4
            kotlin.io.path.PathTreeWalk r9 = (kotlin.io.path.PathTreeWalk) r9
            java.lang.Object r10 = r2.L$3
            kotlin.io.path.PathNode r10 = (kotlin.io.path.PathNode) r10
            java.lang.Object r11 = r2.L$2
            kotlin.io.path.DirectoryEntriesReader r11 = (kotlin.io.path.DirectoryEntriesReader) r11
            java.lang.Object r12 = r2.L$1
            kotlin.collections.ArrayDeque r12 = (kotlin.collections.ArrayDeque) r12
            java.lang.Object r13 = r2.L$0
            kotlin.sequences.SequenceScope r13 = (kotlin.sequences.SequenceScope) r13
            kotlin.ResultKt.throwOnFailure(r6)
            goto L1e7
        L50:
            r2 = r17
            r6 = r18
            r7 = 0
            java.lang.Object r8 = r2.L$2
            kotlin.io.path.DirectoryEntriesReader r8 = (kotlin.io.path.DirectoryEntriesReader) r8
            java.lang.Object r9 = r2.L$1
            kotlin.collections.ArrayDeque r9 = (kotlin.collections.ArrayDeque) r9
            java.lang.Object r10 = r2.L$0
            kotlin.sequences.SequenceScope r10 = (kotlin.sequences.SequenceScope) r10
            kotlin.ResultKt.throwOnFailure(r6)
            goto L172
        L66:
            r2 = r17
            r6 = r18
            r7 = 0
            java.lang.Object r8 = r2.L$5
            java.nio.file.Path r8 = (java.nio.file.Path) r8
            java.lang.Object r9 = r2.L$4
            kotlin.io.path.PathTreeWalk r9 = (kotlin.io.path.PathTreeWalk) r9
            java.lang.Object r10 = r2.L$3
            kotlin.io.path.PathNode r10 = (kotlin.io.path.PathNode) r10
            java.lang.Object r11 = r2.L$2
            kotlin.io.path.DirectoryEntriesReader r11 = (kotlin.io.path.DirectoryEntriesReader) r11
            java.lang.Object r12 = r2.L$1
            kotlin.collections.ArrayDeque r12 = (kotlin.collections.ArrayDeque) r12
            java.lang.Object r13 = r2.L$0
            kotlin.sequences.SequenceScope r13 = (kotlin.sequences.SequenceScope) r13
            kotlin.ResultKt.throwOnFailure(r6)
            goto L10f
        L88:
            kotlin.ResultKt.throwOnFailure(r18)
            r2 = r17
            r6 = r18
            java.lang.Object r7 = r2.L$0
            r10 = r7
            kotlin.sequences.SequenceScope r10 = (kotlin.sequences.SequenceScope) r10
            kotlin.collections.ArrayDeque r7 = new kotlin.collections.ArrayDeque
            r7.<init>()
            r9 = r7
            kotlin.io.path.DirectoryEntriesReader r7 = new kotlin.io.path.DirectoryEntriesReader
            kotlin.io.path.PathTreeWalk r8 = r2.this$0
            boolean r8 = kotlin.io.path.PathTreeWalk.access$getFollowLinks(r8)
            r7.<init>(r8)
            r8 = r7
            kotlin.io.path.PathNode r7 = new kotlin.io.path.PathNode
            kotlin.io.path.PathTreeWalk r11 = r2.this$0
            java.nio.file.Path r11 = kotlin.io.path.PathTreeWalk.access$getStart$p(r11)
            kotlin.io.path.PathTreeWalk r12 = r2.this$0
            java.nio.file.Path r12 = kotlin.io.path.PathTreeWalk.access$getStart$p(r12)
            kotlin.io.path.PathTreeWalk r13 = r2.this$0
            java.nio.file.LinkOption[] r13 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r13)
            java.lang.Object r12 = kotlin.io.path.PathTreeWalkKt.access$keyOf(r12, r13)
            r7.<init>(r11, r12, r5)
            kotlin.io.path.PathTreeWalk r11 = r2.this$0
            r12 = r10
            r13 = 0
            java.nio.file.Path r14 = r7.getPath()
            java.nio.file.LinkOption[] r15 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r11)
            int r5 = r15.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r15, r5)
            java.nio.file.LinkOption[] r5 = (java.nio.file.LinkOption[]) r5
            int r15 = r5.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r15)
            java.nio.file.LinkOption[] r5 = (java.nio.file.LinkOption[]) r5
            boolean r5 = java.nio.file.Files.isDirectory(r14, r5)
            if (r5 == 0) goto L14c
            boolean r5 = kotlin.io.path.PathTreeWalkKt.access$createsCycle(r7)
            if (r5 != 0) goto L142
            boolean r5 = kotlin.io.path.PathTreeWalk.access$getIncludeDirectories(r11)
            if (r5 == 0) goto L119
            r5 = r2
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r2.L$0 = r10
            r2.L$1 = r9
            r2.L$2 = r8
            r2.L$3 = r7
            r2.L$4 = r11
            r2.L$5 = r14
            r2.label = r4
            java.lang.Object r5 = r12.yield(r14, r5)
            if (r5 != r0) goto L105
            return r0
        L105:
            r12 = r9
            r9 = r11
            r11 = r8
            r8 = r14
            r16 = r10
            r10 = r7
            r7 = r13
            r13 = r16
        L10f:
            r14 = r8
            r8 = r11
            r11 = r9
            r9 = r12
            r16 = r13
            r13 = r7
            r7 = r10
            r10 = r16
        L119:
            java.nio.file.LinkOption[] r5 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r11)
            int r11 = r5.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r11)
            java.nio.file.LinkOption[] r5 = (java.nio.file.LinkOption[]) r5
            int r11 = r5.length
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r11)
            java.nio.file.LinkOption[] r5 = (java.nio.file.LinkOption[]) r5
            boolean r5 = java.nio.file.Files.isDirectory(r14, r5)
            if (r5 == 0) goto L173
            java.util.List r5 = r8.readEntries(r7)
            r11 = 0
            java.util.Iterator r12 = r5.iterator()
            r7.setContentIterator(r12)
            r9.addLast(r7)
            goto L173
        L142:
            java.nio.file.FileSystemLoopException r0 = new java.nio.file.FileSystemLoopException
            java.lang.String r3 = r14.toString()
            r0.<init>(r3)
            throw r0
        L14c:
            java.nio.file.LinkOption[] r5 = new java.nio.file.LinkOption[r4]
            java.nio.file.LinkOption r7 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r5[r3] = r7
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r4)
            java.nio.file.LinkOption[] r5 = (java.nio.file.LinkOption[]) r5
            boolean r5 = java.nio.file.Files.exists(r14, r5)
            if (r5 == 0) goto L173
            r5 = r2
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r2.L$0 = r10
            r2.L$1 = r9
            r2.L$2 = r8
            r7 = 2
            r2.label = r7
            java.lang.Object r5 = r12.yield(r14, r5)
            if (r5 != r0) goto L171
            return r0
        L171:
            r7 = r13
        L172:
        L173:
            r5 = r9
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r4
            if (r5 == 0) goto L25c
            java.lang.Object r5 = r9.last()
            kotlin.io.path.PathNode r5 = (kotlin.io.path.PathNode) r5
            java.util.Iterator r7 = r5.getContentIterator()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            r5 = r7
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L256
            java.lang.Object r7 = r5.next()
            r5 = r7
            kotlin.io.path.PathNode r5 = (kotlin.io.path.PathNode) r5
            kotlin.io.path.PathTreeWalk r7 = r2.this$0
            r11 = r10
            r12 = 0
            java.nio.file.Path r13 = r5.getPath()
            java.nio.file.LinkOption[] r14 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r7)
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            boolean r14 = java.nio.file.Files.isDirectory(r13, r14)
            if (r14 == 0) goto L225
            boolean r14 = kotlin.io.path.PathTreeWalkKt.access$createsCycle(r5)
            if (r14 != 0) goto L21b
            boolean r14 = kotlin.io.path.PathTreeWalk.access$getIncludeDirectories(r7)
            if (r14 == 0) goto L1f1
            r14 = r2
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
            r2.L$0 = r10
            r2.L$1 = r9
            r2.L$2 = r8
            r2.L$3 = r5
            r2.L$4 = r7
            r2.L$5 = r13
            r15 = 3
            r2.label = r15
            java.lang.Object r11 = r11.yield(r13, r14)
            if (r11 != r0) goto L1dd
            return r0
        L1dd:
            r11 = r8
            r8 = r13
            r13 = r10
            r10 = r5
            r16 = r9
            r9 = r7
            r7 = r12
            r12 = r16
        L1e7:
            r5 = r10
            r10 = r13
            r13 = r8
            r8 = r11
            r16 = r12
            r12 = r7
            r7 = r9
            r9 = r16
        L1f1:
            java.nio.file.LinkOption[] r11 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r7)
            int r7 = r11.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r11, r7)
            java.nio.file.LinkOption[] r7 = (java.nio.file.LinkOption[]) r7
            int r11 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r11)
            java.nio.file.LinkOption[] r7 = (java.nio.file.LinkOption[]) r7
            boolean r7 = java.nio.file.Files.isDirectory(r13, r7)
            if (r7 == 0) goto L173
            java.util.List r7 = r8.readEntries(r5)
            r11 = 0
            java.util.Iterator r13 = r7.iterator()
            r5.setContentIterator(r13)
            r9.addLast(r5)
            goto L173
        L21b:
            java.nio.file.FileSystemLoopException r0 = new java.nio.file.FileSystemLoopException
            java.lang.String r3 = r13.toString()
            r0.<init>(r3)
            throw r0
        L225:
            java.nio.file.LinkOption[] r5 = new java.nio.file.LinkOption[r4]
            java.nio.file.LinkOption r7 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r5[r3] = r7
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r4)
            java.nio.file.LinkOption[] r5 = (java.nio.file.LinkOption[]) r5
            boolean r5 = java.nio.file.Files.exists(r13, r5)
            if (r5 == 0) goto L253
            r5 = r2
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r2.L$0 = r10
            r2.L$1 = r9
            r2.L$2 = r8
            r7 = 0
            r2.L$3 = r7
            r2.L$4 = r7
            r2.L$5 = r7
            r14 = 4
            r2.label = r14
            java.lang.Object r5 = r11.yield(r13, r5)
            if (r5 != r0) goto L251
            return r0
        L251:
            goto L173
        L253:
            r7 = 0
            goto L173
        L256:
            r7 = 0
            r9.removeLast()
            goto L173
        L25c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }
}
