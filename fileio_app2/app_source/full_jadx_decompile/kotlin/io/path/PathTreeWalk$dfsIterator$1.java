package kotlin.io.path;
/* compiled from: PathTreeWalk.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.io.path.PathTreeWalk$dfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {192, 198, 211, 217}, m = "invokeSuspend", n = {"$this$iterator", "stack", "entriesReader", "startNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader", "$this$iterator", "stack", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "stack", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class PathTreeWalk$dfsIterator$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super java.nio.file.Path>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    int label;
    final /* synthetic */ kotlin.io.path.PathTreeWalk this$0;

    PathTreeWalk$dfsIterator$1(kotlin.io.path.PathTreeWalk r1, kotlin.coroutines.Continuation<? super kotlin.io.path.PathTreeWalk$dfsIterator$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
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
    public /* bridge */ /* synthetic */ java.lang.Object invoke(kotlin.sequences.SequenceScope<? super java.nio.file.Path> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.sequences.SequenceScope r1 = (kotlin.sequences.SequenceScope) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            java.lang.Object r1 = r0.invoke2(r1, r2)
            return r1
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Object invoke2(kotlin.sequences.SequenceScope<? super java.nio.file.Path> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.coroutines.Continuation r1 = r0.create(r1, r2)
            kotlin.io.path.PathTreeWalk$dfsIterator$1 r1 = (kotlin.io.path.PathTreeWalk$dfsIterator$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 0
            r8 = 1
            if (r2 == 0) goto L6c
            if (r2 == r8) goto L4f
            if (r2 == r6) goto L3e
            if (r2 == r5) goto L21
            if (r2 != r4) goto L19
            goto L3e
        L19:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L21:
            java.lang.Object r2 = r0.L$5
            java.nio.file.Path r2 = (java.nio.file.Path) r2
            java.lang.Object r6 = r0.L$4
            kotlin.io.path.PathTreeWalk r6 = (kotlin.io.path.PathTreeWalk) r6
            java.lang.Object r9 = r0.L$3
            kotlin.io.path.PathNode r9 = (kotlin.io.path.PathNode) r9
            java.lang.Object r10 = r0.L$2
            kotlin.io.path.DirectoryEntriesReader r10 = (kotlin.io.path.DirectoryEntriesReader) r10
            java.lang.Object r11 = r0.L$1
            kotlin.collections.ArrayDeque r11 = (kotlin.collections.ArrayDeque) r11
            java.lang.Object r12 = r0.L$0
            kotlin.sequences.SequenceScope r12 = (kotlin.sequences.SequenceScope) r12
            kotlin.ResultKt.throwOnFailure(r19)
            goto L1c4
        L3e:
            java.lang.Object r2 = r0.L$2
            kotlin.io.path.DirectoryEntriesReader r2 = (kotlin.io.path.DirectoryEntriesReader) r2
            java.lang.Object r6 = r0.L$1
            kotlin.collections.ArrayDeque r6 = (kotlin.collections.ArrayDeque) r6
            java.lang.Object r9 = r0.L$0
            kotlin.sequences.SequenceScope r9 = (kotlin.sequences.SequenceScope) r9
            kotlin.ResultKt.throwOnFailure(r19)
            goto L14b
        L4f:
            java.lang.Object r2 = r0.L$5
            java.nio.file.Path r2 = (java.nio.file.Path) r2
            java.lang.Object r6 = r0.L$4
            kotlin.io.path.PathTreeWalk r6 = (kotlin.io.path.PathTreeWalk) r6
            java.lang.Object r9 = r0.L$3
            kotlin.io.path.PathNode r9 = (kotlin.io.path.PathNode) r9
            java.lang.Object r10 = r0.L$2
            kotlin.io.path.DirectoryEntriesReader r10 = (kotlin.io.path.DirectoryEntriesReader) r10
            java.lang.Object r11 = r0.L$1
            kotlin.collections.ArrayDeque r11 = (kotlin.collections.ArrayDeque) r11
            java.lang.Object r12 = r0.L$0
            kotlin.sequences.SequenceScope r12 = (kotlin.sequences.SequenceScope) r12
            kotlin.ResultKt.throwOnFailure(r19)
            goto Lef
        L6c:
            kotlin.ResultKt.throwOnFailure(r19)
            java.lang.Object r2 = r0.L$0
            r9 = r2
            kotlin.sequences.SequenceScope r9 = (kotlin.sequences.SequenceScope) r9
            kotlin.collections.ArrayDeque r2 = new kotlin.collections.ArrayDeque
            r2.<init>()
            kotlin.io.path.DirectoryEntriesReader r10 = new kotlin.io.path.DirectoryEntriesReader
            kotlin.io.path.PathTreeWalk r11 = r0.this$0
            boolean r11 = kotlin.io.path.PathTreeWalk.access$getFollowLinks(r11)
            r10.<init>(r11)
            kotlin.io.path.PathNode r11 = new kotlin.io.path.PathNode
            kotlin.io.path.PathTreeWalk r12 = r0.this$0
            java.nio.file.Path r12 = kotlin.io.path.PathTreeWalk.access$getStart$p(r12)
            kotlin.io.path.PathTreeWalk r13 = r0.this$0
            java.nio.file.Path r13 = kotlin.io.path.PathTreeWalk.access$getStart$p(r13)
            kotlin.io.path.PathTreeWalk r14 = r0.this$0
            java.nio.file.LinkOption[] r14 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r14)
            java.lang.Object r13 = kotlin.io.path.PathTreeWalkKt.access$keyOf(r13, r14)
            r11.<init>(r12, r13, r7)
            kotlin.io.path.PathTreeWalk r12 = r0.this$0
            java.nio.file.Path r13 = r11.getPath()
            kotlin.io.path.PathNode r14 = r11.getParent()
            if (r14 == 0) goto Lae
            kotlin.io.path.PathsKt.checkFileName(r13)
        Lae:
            java.nio.file.LinkOption[] r14 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r12)
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            boolean r14 = java.nio.file.Files.isDirectory(r13, r14)
            if (r14 == 0) goto L125
            boolean r6 = kotlin.io.path.PathTreeWalkKt.access$createsCycle(r11)
            if (r6 != 0) goto L11b
            boolean r6 = kotlin.io.path.PathTreeWalk.access$getIncludeDirectories(r12)
            if (r6 == 0) goto Lf4
            r6 = r0
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r0.L$0 = r9
            r0.L$1 = r2
            r0.L$2 = r10
            r0.L$3 = r11
            r0.L$4 = r12
            r0.L$5 = r13
            r0.label = r8
            java.lang.Object r6 = r9.yield(r13, r6)
            if (r6 != r1) goto Lea
            return r1
        Lea:
            r6 = r12
            r12 = r9
            r9 = r11
            r11 = r2
            r2 = r13
        Lef:
            r13 = r2
            r2 = r11
            r11 = r9
            r9 = r12
            r12 = r6
        Lf4:
            java.nio.file.LinkOption[] r6 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r12)
            int r12 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r12)
            java.nio.file.LinkOption[] r6 = (java.nio.file.LinkOption[]) r6
            int r12 = r6.length
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r6, r12)
            java.nio.file.LinkOption[] r6 = (java.nio.file.LinkOption[]) r6
            boolean r6 = java.nio.file.Files.isDirectory(r13, r6)
            if (r6 == 0) goto L149
            java.util.List r6 = r10.readEntries(r11)
            java.util.Iterator r6 = r6.iterator()
            r11.setContentIterator(r6)
            r2.addLast(r11)
            goto L149
        L11b:
            java.nio.file.FileSystemLoopException r1 = new java.nio.file.FileSystemLoopException
            java.lang.String r2 = r13.toString()
            r1.<init>(r2)
            throw r1
        L125:
            java.nio.file.LinkOption[] r11 = new java.nio.file.LinkOption[r8]
            java.nio.file.LinkOption r12 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r11[r3] = r12
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r8)
            java.nio.file.LinkOption[] r11 = (java.nio.file.LinkOption[]) r11
            boolean r11 = java.nio.file.Files.exists(r13, r11)
            if (r11 == 0) goto L149
            r11 = r0
            kotlin.coroutines.Continuation r11 = (kotlin.coroutines.Continuation) r11
            r0.L$0 = r9
            r0.L$1 = r2
            r0.L$2 = r10
            r0.label = r6
            java.lang.Object r6 = r9.yield(r13, r11)
            if (r6 != r1) goto L149
            return r1
        L149:
            r6 = r2
            r2 = r10
        L14b:
            r10 = r6
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto L231
            java.lang.Object r10 = r6.last()
            kotlin.io.path.PathNode r10 = (kotlin.io.path.PathNode) r10
            java.util.Iterator r10 = r10.getContentIterator()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L22c
            java.lang.Object r10 = r10.next()
            kotlin.io.path.PathNode r10 = (kotlin.io.path.PathNode) r10
            kotlin.io.path.PathTreeWalk r11 = r0.this$0
            java.nio.file.Path r12 = r10.getPath()
            kotlin.io.path.PathNode r13 = r10.getParent()
            if (r13 == 0) goto L17c
            kotlin.io.path.PathsKt.checkFileName(r12)
        L17c:
            java.nio.file.LinkOption[] r13 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r11)
            int r14 = r13.length
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r14)
            java.nio.file.LinkOption[] r13 = (java.nio.file.LinkOption[]) r13
            int r14 = r13.length
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r14)
            java.nio.file.LinkOption[] r13 = (java.nio.file.LinkOption[]) r13
            boolean r13 = java.nio.file.Files.isDirectory(r12, r13)
            if (r13 == 0) goto L202
            boolean r13 = kotlin.io.path.PathTreeWalkKt.access$createsCycle(r10)
            if (r13 != 0) goto L1f8
            boolean r13 = kotlin.io.path.PathTreeWalk.access$getIncludeDirectories(r11)
            if (r13 == 0) goto L1d0
            r13 = r0
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r0.L$0 = r9
            r0.L$1 = r6
            r0.L$2 = r2
            r0.L$3 = r10
            r0.L$4 = r11
            r0.L$5 = r12
            r0.label = r5
            java.lang.Object r13 = r9.yield(r12, r13)
            if (r13 != r1) goto L1b8
            return r1
        L1b8:
            r16 = r10
            r10 = r2
            r2 = r12
            r12 = r9
            r9 = r16
            r17 = r11
            r11 = r6
            r6 = r17
        L1c4:
            r16 = r12
            r12 = r2
            r2 = r10
            r10 = r9
            r9 = r16
            r17 = r11
            r11 = r6
            r6 = r17
        L1d0:
            java.nio.file.LinkOption[] r11 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r11)
            int r13 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r13)
            java.nio.file.LinkOption[] r11 = (java.nio.file.LinkOption[]) r11
            int r13 = r11.length
            java.lang.Object[] r11 = java.util.Arrays.copyOf(r11, r13)
            java.nio.file.LinkOption[] r11 = (java.nio.file.LinkOption[]) r11
            boolean r11 = java.nio.file.Files.isDirectory(r12, r11)
            if (r11 == 0) goto L14b
            java.util.List r11 = r2.readEntries(r10)
            java.util.Iterator r11 = r11.iterator()
            r10.setContentIterator(r11)
            r6.addLast(r10)
            goto L14b
        L1f8:
            java.nio.file.FileSystemLoopException r1 = new java.nio.file.FileSystemLoopException
            java.lang.String r2 = r12.toString()
            r1.<init>(r2)
            throw r1
        L202:
            java.nio.file.LinkOption[] r10 = new java.nio.file.LinkOption[r8]
            java.nio.file.LinkOption r11 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r10[r3] = r11
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r10, r8)
            java.nio.file.LinkOption[] r10 = (java.nio.file.LinkOption[]) r10
            boolean r10 = java.nio.file.Files.exists(r12, r10)
            if (r10 == 0) goto L14b
            r10 = r0
            kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
            r0.L$0 = r9
            r0.L$1 = r6
            r0.L$2 = r2
            r0.L$3 = r7
            r0.L$4 = r7
            r0.L$5 = r7
            r0.label = r4
            java.lang.Object r10 = r9.yield(r12, r10)
            if (r10 != r1) goto L14b
            return r1
        L22c:
            r6.removeLast()
            goto L14b
        L231:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }
}
