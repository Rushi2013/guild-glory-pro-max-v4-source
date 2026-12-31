package kotlin.io.path;
/* compiled from: PathTreeWalk.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {192, 198}, m = "invokeSuspend", n = {"$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "queue", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
final class PathTreeWalk$bfsIterator$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super java.nio.file.Path>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    int label;
    final /* synthetic */ kotlin.io.path.PathTreeWalk this$0;

    PathTreeWalk$bfsIterator$1(kotlin.io.path.PathTreeWalk r1, kotlin.coroutines.Continuation<? super kotlin.io.path.PathTreeWalk$bfsIterator$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            kotlin.io.path.PathTreeWalk$bfsIterator$1 r0 = new kotlin.io.path.PathTreeWalk$bfsIterator$1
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
            kotlin.io.path.PathTreeWalk$bfsIterator$1 r1 = (kotlin.io.path.PathTreeWalk$bfsIterator$1) r1
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            java.lang.Object r1 = r1.invokeSuspend(r2)
            return r1
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L44
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r1 = r12.L$2
            kotlin.io.path.DirectoryEntriesReader r1 = (kotlin.io.path.DirectoryEntriesReader) r1
            java.lang.Object r5 = r12.L$1
            kotlin.collections.ArrayDeque r5 = (kotlin.collections.ArrayDeque) r5
            java.lang.Object r6 = r12.L$0
            kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
            kotlin.ResultKt.throwOnFailure(r13)
            goto L7d
        L1f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L27:
            java.lang.Object r1 = r12.L$5
            java.nio.file.Path r1 = (java.nio.file.Path) r1
            java.lang.Object r5 = r12.L$4
            kotlin.io.path.PathTreeWalk r5 = (kotlin.io.path.PathTreeWalk) r5
            java.lang.Object r6 = r12.L$3
            kotlin.io.path.PathNode r6 = (kotlin.io.path.PathNode) r6
            java.lang.Object r7 = r12.L$2
            kotlin.io.path.DirectoryEntriesReader r7 = (kotlin.io.path.DirectoryEntriesReader) r7
            java.lang.Object r8 = r12.L$1
            kotlin.collections.ArrayDeque r8 = (kotlin.collections.ArrayDeque) r8
            java.lang.Object r9 = r12.L$0
            kotlin.sequences.SequenceScope r9 = (kotlin.sequences.SequenceScope) r9
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lde
        L44:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            kotlin.sequences.SequenceScope r13 = (kotlin.sequences.SequenceScope) r13
            kotlin.collections.ArrayDeque r1 = new kotlin.collections.ArrayDeque
            r1.<init>()
            kotlin.io.path.DirectoryEntriesReader r5 = new kotlin.io.path.DirectoryEntriesReader
            kotlin.io.path.PathTreeWalk r6 = r12.this$0
            boolean r6 = kotlin.io.path.PathTreeWalk.access$getFollowLinks(r6)
            r5.<init>(r6)
            kotlin.io.path.PathNode r6 = new kotlin.io.path.PathNode
            kotlin.io.path.PathTreeWalk r7 = r12.this$0
            java.nio.file.Path r7 = kotlin.io.path.PathTreeWalk.access$getStart$p(r7)
            kotlin.io.path.PathTreeWalk r8 = r12.this$0
            java.nio.file.Path r8 = kotlin.io.path.PathTreeWalk.access$getStart$p(r8)
            kotlin.io.path.PathTreeWalk r9 = r12.this$0
            java.nio.file.LinkOption[] r9 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r9)
            java.lang.Object r8 = kotlin.io.path.PathTreeWalkKt.access$keyOf(r8, r9)
            r6.<init>(r7, r8, r4)
            r1.addLast(r6)
            r6 = r13
            r11 = r5
            r5 = r1
            r1 = r11
        L7d:
            r13 = r5
            java.util.Collection r13 = (java.util.Collection) r13
            boolean r13 = r13.isEmpty()
            if (r13 != 0) goto L13d
            java.lang.Object r13 = r5.removeFirst()
            kotlin.io.path.PathNode r13 = (kotlin.io.path.PathNode) r13
            kotlin.io.path.PathTreeWalk r7 = r12.this$0
            java.nio.file.Path r8 = r13.getPath()
            kotlin.io.path.PathNode r9 = r13.getParent()
            if (r9 == 0) goto L9b
            kotlin.io.path.PathsKt.checkFileName(r8)
        L9b:
            java.nio.file.LinkOption[] r9 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r7)
            int r10 = r9.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r10)
            java.nio.file.LinkOption[] r9 = (java.nio.file.LinkOption[]) r9
            int r10 = r9.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r10)
            java.nio.file.LinkOption[] r9 = (java.nio.file.LinkOption[]) r9
            boolean r9 = java.nio.file.Files.isDirectory(r8, r9)
            if (r9 == 0) goto L112
            boolean r9 = kotlin.io.path.PathTreeWalkKt.access$createsCycle(r13)
            if (r9 != 0) goto L108
            boolean r9 = kotlin.io.path.PathTreeWalk.access$getIncludeDirectories(r7)
            if (r9 == 0) goto Le5
            r9 = r12
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r12.L$0 = r6
            r12.L$1 = r5
            r12.L$2 = r1
            r12.L$3 = r13
            r12.L$4 = r7
            r12.L$5 = r8
            r12.label = r3
            java.lang.Object r9 = r6.yield(r8, r9)
            if (r9 != r0) goto Ld7
            return r0
        Ld7:
            r9 = r6
            r6 = r13
            r11 = r7
            r7 = r1
            r1 = r8
            r8 = r5
            r5 = r11
        Lde:
            r13 = r6
            r6 = r9
            r11 = r8
            r8 = r1
            r1 = r7
            r7 = r5
            r5 = r11
        Le5:
            java.nio.file.LinkOption[] r7 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r7)
            int r9 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r9)
            java.nio.file.LinkOption[] r7 = (java.nio.file.LinkOption[]) r7
            int r9 = r7.length
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r9)
            java.nio.file.LinkOption[] r7 = (java.nio.file.LinkOption[]) r7
            boolean r7 = java.nio.file.Files.isDirectory(r8, r7)
            if (r7 == 0) goto L7d
            java.util.List r13 = r1.readEntries(r13)
            java.util.Collection r13 = (java.util.Collection) r13
            r5.addAll(r13)
            goto L7d
        L108:
            java.nio.file.FileSystemLoopException r13 = new java.nio.file.FileSystemLoopException
            java.lang.String r0 = r8.toString()
            r13.<init>(r0)
            throw r13
        L112:
            java.nio.file.LinkOption[] r13 = new java.nio.file.LinkOption[r3]
            r7 = 0
            java.nio.file.LinkOption r9 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r13[r7] = r9
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r3)
            java.nio.file.LinkOption[] r13 = (java.nio.file.LinkOption[]) r13
            boolean r13 = java.nio.file.Files.exists(r8, r13)
            if (r13 == 0) goto L7d
            r13 = r12
            kotlin.coroutines.Continuation r13 = (kotlin.coroutines.Continuation) r13
            r12.L$0 = r6
            r12.L$1 = r5
            r12.L$2 = r1
            r12.L$3 = r4
            r12.L$4 = r4
            r12.L$5 = r4
            r12.label = r2
            java.lang.Object r13 = r6.yield(r8, r13)
            if (r13 != r0) goto L7d
            return r0
        L13d:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
    }
}
