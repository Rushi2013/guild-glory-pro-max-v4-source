package kotlin.io.path;
/* compiled from: PathTreeWalk.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Ljava/nio/file/Path;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "kotlin.io.path.PathTreeWalk$bfsIterator$1", f = "PathTreeWalk.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1}, l = {184, 190}, m = "invokeSuspend", n = {"$this$iterator", "queue", "entriesReader", "pathNode", "this_$iv", "path$iv", "$this$iterator", "queue", "entriesReader"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2"})
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
final class PathTreeWalk$bfsIterator$1 extends kotlin.coroutines.jvm.internal.RestrictedSuspendLambda implements kotlin.jvm.functions.Function2<kotlin.sequences.SequenceScope<? super java.nio.file.Path>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {
    private /* synthetic */ java.lang.Object L$0;
    java.lang.Object L$1;
    java.lang.Object L$2;
    java.lang.Object L$3;
    java.lang.Object L$4;
    java.lang.Object L$5;
    int label;
    final /* synthetic */ kotlin.io.path.PathTreeWalk this$0;

    PathTreeWalk$bfsIterator$1(kotlin.io.path.PathTreeWalk r2, kotlin.coroutines.Continuation<? super kotlin.io.path.PathTreeWalk$bfsIterator$1> r3) {
            r1 = this;
            r1.this$0 = r2
            r0 = 2
            r1.<init>(r0, r3)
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
            kotlin.io.path.PathTreeWalk$bfsIterator$1 r0 = (kotlin.io.path.PathTreeWalk$bfsIterator$1) r0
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
            switch(r2) {
                case 0: goto L4c;
                case 1: goto L2a;
                case 2: goto L14;
                default: goto Lc;
            }
        Lc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L14:
            r2 = r17
            r4 = r18
            r5 = 0
            java.lang.Object r6 = r2.L$2
            kotlin.io.path.DirectoryEntriesReader r6 = (kotlin.io.path.DirectoryEntriesReader) r6
            java.lang.Object r7 = r2.L$1
            kotlin.collections.ArrayDeque r7 = (kotlin.collections.ArrayDeque) r7
            java.lang.Object r8 = r2.L$0
            kotlin.sequences.SequenceScope r8 = (kotlin.sequences.SequenceScope) r8
            kotlin.ResultKt.throwOnFailure(r4)
            goto L151
        L2a:
            r2 = r17
            r4 = r18
            r5 = 0
            java.lang.Object r6 = r2.L$5
            java.nio.file.Path r6 = (java.nio.file.Path) r6
            java.lang.Object r7 = r2.L$4
            kotlin.io.path.PathTreeWalk r7 = (kotlin.io.path.PathTreeWalk) r7
            java.lang.Object r8 = r2.L$3
            kotlin.io.path.PathNode r8 = (kotlin.io.path.PathNode) r8
            java.lang.Object r9 = r2.L$2
            kotlin.io.path.DirectoryEntriesReader r9 = (kotlin.io.path.DirectoryEntriesReader) r9
            java.lang.Object r10 = r2.L$1
            kotlin.collections.ArrayDeque r10 = (kotlin.collections.ArrayDeque) r10
            java.lang.Object r11 = r2.L$0
            kotlin.sequences.SequenceScope r11 = (kotlin.sequences.SequenceScope) r11
            kotlin.ResultKt.throwOnFailure(r4)
            goto Lea
        L4c:
            kotlin.ResultKt.throwOnFailure(r18)
            r2 = r17
            r4 = r18
            java.lang.Object r5 = r2.L$0
            kotlin.sequences.SequenceScope r5 = (kotlin.sequences.SequenceScope) r5
            kotlin.collections.ArrayDeque r6 = new kotlin.collections.ArrayDeque
            r6.<init>()
            kotlin.io.path.DirectoryEntriesReader r7 = new kotlin.io.path.DirectoryEntriesReader
            kotlin.io.path.PathTreeWalk r8 = r2.this$0
            boolean r8 = kotlin.io.path.PathTreeWalk.access$getFollowLinks(r8)
            r7.<init>(r8)
            kotlin.io.path.PathNode r8 = new kotlin.io.path.PathNode
            kotlin.io.path.PathTreeWalk r9 = r2.this$0
            java.nio.file.Path r9 = kotlin.io.path.PathTreeWalk.access$getStart$p(r9)
            kotlin.io.path.PathTreeWalk r10 = r2.this$0
            java.nio.file.Path r10 = kotlin.io.path.PathTreeWalk.access$getStart$p(r10)
            kotlin.io.path.PathTreeWalk r11 = r2.this$0
            java.nio.file.LinkOption[] r11 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r11)
            java.lang.Object r10 = kotlin.io.path.PathTreeWalkKt.access$keyOf(r10, r11)
            r8.<init>(r9, r10, r3)
            r6.addLast(r8)
            r8 = r5
            r16 = r7
            r7 = r6
            r6 = r16
        L8b:
            r5 = r7
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            r9 = 1
            r5 = r5 ^ r9
            if (r5 == 0) goto L153
            java.lang.Object r5 = r7.removeFirst()
            kotlin.io.path.PathNode r5 = (kotlin.io.path.PathNode) r5
            kotlin.io.path.PathTreeWalk r10 = r2.this$0
            r11 = r8
            r12 = 0
            java.nio.file.Path r13 = r5.getPath()
            java.nio.file.LinkOption[] r14 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r10)
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            int r15 = r14.length
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r14, r15)
            java.nio.file.LinkOption[] r14 = (java.nio.file.LinkOption[]) r14
            boolean r14 = java.nio.file.Files.isDirectory(r13, r14)
            if (r14 == 0) goto L124
            boolean r14 = kotlin.io.path.PathTreeWalkKt.access$createsCycle(r5)
            if (r14 != 0) goto L11a
            boolean r14 = kotlin.io.path.PathTreeWalk.access$getIncludeDirectories(r10)
            if (r14 == 0) goto Lf4
            r14 = r2
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
            r2.L$0 = r8
            r2.L$1 = r7
            r2.L$2 = r6
            r2.L$3 = r5
            r2.L$4 = r10
            r2.L$5 = r13
            r2.label = r9
            java.lang.Object r9 = r11.yield(r13, r14)
            if (r9 != r0) goto Le0
            return r0
        Le0:
            r9 = r6
            r11 = r8
            r6 = r13
            r8 = r5
            r5 = r12
            r16 = r10
            r10 = r7
            r7 = r16
        Lea:
            r12 = r5
            r13 = r6
            r5 = r8
            r6 = r9
            r8 = r11
            r16 = r10
            r10 = r7
            r7 = r16
        Lf4:
            java.nio.file.LinkOption[] r9 = kotlin.io.path.PathTreeWalk.access$getLinkOptions(r10)
            int r10 = r9.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r10)
            java.nio.file.LinkOption[] r9 = (java.nio.file.LinkOption[]) r9
            int r10 = r9.length
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r10)
            java.nio.file.LinkOption[] r9 = (java.nio.file.LinkOption[]) r9
            boolean r9 = java.nio.file.Files.isDirectory(r13, r9)
            if (r9 == 0) goto L8b
            java.util.List r5 = r6.readEntries(r5)
            r9 = 0
            r10 = r5
            java.util.Collection r10 = (java.util.Collection) r10
            r7.addAll(r10)
            goto L8b
        L11a:
            java.nio.file.FileSystemLoopException r0 = new java.nio.file.FileSystemLoopException
            java.lang.String r3 = r13.toString()
            r0.<init>(r3)
            throw r0
        L124:
            java.nio.file.LinkOption[] r5 = new java.nio.file.LinkOption[r9]
            r10 = 0
            java.nio.file.LinkOption r14 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r5[r10] = r14
            java.lang.Object[] r5 = java.util.Arrays.copyOf(r5, r9)
            java.nio.file.LinkOption[] r5 = (java.nio.file.LinkOption[]) r5
            boolean r5 = java.nio.file.Files.exists(r13, r5)
            if (r5 == 0) goto L8b
            r5 = r2
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r2.L$0 = r8
            r2.L$1 = r7
            r2.L$2 = r6
            r2.L$3 = r3
            r2.L$4 = r3
            r2.L$5 = r3
            r9 = 2
            r2.label = r9
            java.lang.Object r5 = r11.yield(r13, r5)
            if (r5 != r0) goto L150
            return r0
        L150:
            r5 = r12
        L151:
            goto L8b
        L153:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }
}
