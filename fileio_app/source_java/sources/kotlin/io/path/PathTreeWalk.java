package kotlin.io.path;
/* compiled from: PathTreeWalk.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0002J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0002J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0096\u0002JB\u0010\u0018\u001a\u00020\u0019*\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0!\u0012\u0004\u0012\u00020\u00190 H\u0082H¢\u0006\u0002\u0010\"R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000bR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lkotlin/io/path/PathTreeWalk;", "Lkotlin/sequences/Sequence;", "Ljava/nio/file/Path;", "start", "options", "", "Lkotlin/io/path/PathWalkOption;", "(Ljava/nio/file/Path;[Lkotlin/io/path/PathWalkOption;)V", "followLinks", "", "getFollowLinks", "()Z", "includeDirectories", "getIncludeDirectories", "isBFS", "linkOptions", "Ljava/nio/file/LinkOption;", "getLinkOptions", "()[Ljava/nio/file/LinkOption;", "[Lkotlin/io/path/PathWalkOption;", "bfsIterator", "", "dfsIterator", "iterator", "yieldIfNeeded", "", "Lkotlin/sequences/SequenceScope;", "node", "Lkotlin/io/path/PathNode;", "entriesReader", "Lkotlin/io/path/DirectoryEntriesReader;", "entriesAction", "Lkotlin/Function1;", "", "(Lkotlin/sequences/SequenceScope;Lkotlin/io/path/PathNode;Lkotlin/io/path/DirectoryEntriesReader;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class PathTreeWalk implements kotlin.sequences.Sequence<java.nio.file.Path> {
    private final kotlin.io.path.PathWalkOption[] options;
    private final java.nio.file.Path start;

    public PathTreeWalk(java.nio.file.Path r2, kotlin.io.path.PathWalkOption[] r3) {
            r1 = this;
            java.lang.String r0 = "start"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "options"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>()
            r1.start = r2
            r1.options = r3
            return
    }

    public static final /* synthetic */ boolean access$getFollowLinks(kotlin.io.path.PathTreeWalk r1) {
            boolean r0 = r1.getFollowLinks()
            return r0
    }

    public static final /* synthetic */ boolean access$getIncludeDirectories(kotlin.io.path.PathTreeWalk r1) {
            boolean r0 = r1.getIncludeDirectories()
            return r0
    }

    public static final /* synthetic */ java.nio.file.LinkOption[] access$getLinkOptions(kotlin.io.path.PathTreeWalk r1) {
            java.nio.file.LinkOption[] r0 = r1.getLinkOptions()
            return r0
    }

    public static final /* synthetic */ java.nio.file.Path access$getStart$p(kotlin.io.path.PathTreeWalk r1) {
            java.nio.file.Path r0 = r1.start
            return r0
    }

    private final java.util.Iterator<java.nio.file.Path> bfsIterator() {
            r2 = this;
            kotlin.io.path.PathTreeWalk$bfsIterator$1 r0 = new kotlin.io.path.PathTreeWalk$bfsIterator$1
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.util.Iterator r0 = kotlin.sequences.SequencesKt.iterator(r0)
            return r0
    }

    private final java.util.Iterator<java.nio.file.Path> dfsIterator() {
            r2 = this;
            kotlin.io.path.PathTreeWalk$dfsIterator$1 r0 = new kotlin.io.path.PathTreeWalk$dfsIterator$1
            r1 = 0
            r0.<init>(r2, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.util.Iterator r0 = kotlin.sequences.SequencesKt.iterator(r0)
            return r0
    }

    private final boolean getFollowLinks() {
            r2 = this;
            kotlin.io.path.PathWalkOption[] r0 = r2.options
            kotlin.io.path.PathWalkOption r1 = kotlin.io.path.PathWalkOption.FOLLOW_LINKS
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r1)
            return r0
    }

    private final boolean getIncludeDirectories() {
            r2 = this;
            kotlin.io.path.PathWalkOption[] r0 = r2.options
            kotlin.io.path.PathWalkOption r1 = kotlin.io.path.PathWalkOption.INCLUDE_DIRECTORIES
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r1)
            return r0
    }

    private final java.nio.file.LinkOption[] getLinkOptions() {
            r2 = this;
            kotlin.io.path.LinkFollowing r0 = kotlin.io.path.LinkFollowing.INSTANCE
            boolean r1 = r2.getFollowLinks()
            java.nio.file.LinkOption[] r0 = r0.toLinkOptions(r1)
            return r0
    }

    private final boolean isBFS() {
            r2 = this;
            kotlin.io.path.PathWalkOption[] r0 = r2.options
            kotlin.io.path.PathWalkOption r1 = kotlin.io.path.PathWalkOption.BREADTH_FIRST
            boolean r0 = kotlin.collections.ArraysKt.contains(r0, r1)
            return r0
    }

    private final java.lang.Object yieldIfNeeded(kotlin.sequences.SequenceScope<? super java.nio.file.Path> r7, kotlin.io.path.PathNode r8, kotlin.io.path.DirectoryEntriesReader r9, kotlin.jvm.functions.Function1<? super java.util.List<kotlin.io.path.PathNode>, kotlin.Unit> r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            r6 = this;
            r0 = 0
            java.nio.file.Path r1 = r8.getPath()
            java.nio.file.LinkOption[] r2 = access$getLinkOptions(r6)
            int r3 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.nio.file.LinkOption[] r2 = (java.nio.file.LinkOption[]) r2
            int r3 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.nio.file.LinkOption[] r2 = (java.nio.file.LinkOption[]) r2
            boolean r2 = java.nio.file.Files.isDirectory(r1, r2)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L5e
            boolean r2 = kotlin.io.path.PathTreeWalkKt.access$createsCycle(r8)
            if (r2 != 0) goto L54
            boolean r2 = access$getIncludeDirectories(r6)
            if (r2 == 0) goto L34
            kotlin.jvm.internal.InlineMarker.mark(r3)
            r7.yield(r1, r11)
            kotlin.jvm.internal.InlineMarker.mark(r4)
        L34:
            java.nio.file.LinkOption[] r2 = access$getLinkOptions(r6)
            int r3 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.nio.file.LinkOption[] r2 = (java.nio.file.LinkOption[]) r2
            int r3 = r2.length
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.nio.file.LinkOption[] r2 = (java.nio.file.LinkOption[]) r2
            boolean r2 = java.nio.file.Files.isDirectory(r1, r2)
            if (r2 == 0) goto L53
            java.util.List r2 = r9.readEntries(r8)
            r10.invoke(r2)
        L53:
            goto L7c
        L54:
            java.nio.file.FileSystemLoopException r2 = new java.nio.file.FileSystemLoopException
            java.lang.String r3 = r1.toString()
            r2.<init>(r3)
            throw r2
        L5e:
            java.nio.file.LinkOption[] r2 = new java.nio.file.LinkOption[r4]
            java.nio.file.LinkOption r5 = java.nio.file.LinkOption.NOFOLLOW_LINKS
            r2[r3] = r5
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r4)
            java.nio.file.LinkOption[] r2 = (java.nio.file.LinkOption[]) r2
            boolean r2 = java.nio.file.Files.exists(r1, r2)
            if (r2 == 0) goto L7c
            kotlin.jvm.internal.InlineMarker.mark(r3)
            r7.yield(r1, r11)
            kotlin.jvm.internal.InlineMarker.mark(r4)
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L7c:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    @Override // kotlin.sequences.Sequence
    public java.util.Iterator<java.nio.file.Path> iterator() {
            r1 = this;
            boolean r0 = r1.isBFS()
            if (r0 == 0) goto Lb
            java.util.Iterator r0 = r1.bfsIterator()
            goto Lf
        Lb:
            java.util.Iterator r0 = r1.dfsIterator()
        Lf:
            return r0
    }
}
