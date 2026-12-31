package kotlin.io.path;
/* compiled from: PathRecursiveFunctions.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0082\b¢\u0006\u0002\b\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b\n\u001a'\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b\u000e\u001a&\u0010\u000f\u001a\u0004\u0018\u0001H\u0010\"\u0004\b\u0000\u0010\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0005H\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a\f\u0010\u0013\u001a\u00020\u0001*\u00020\tH\u0000\u001a\u0019\u0010\u0014\u001a\u00020\u0001*\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0002\b\u0015\u001aw\u0010\u0016\u001a\u00020\t*\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2Q\b\u0002\u0010\u0018\u001aK\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0017\u0012\u00150\u001dj\u0002`\u001e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0007\u001a´\u0001\u0010\u0016\u001a\u00020\t*\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2Q\b\u0002\u0010\u0018\u001aK\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0017\u0012\u00150\u001dj\u0002`\u001e¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020 0\u00192\u0006\u0010!\u001a\u00020\"2C\b\u0002\u0010$\u001a=\u0012\u0004\u0012\u00020%\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020&0\u0019¢\u0006\u0002\b'H\u0007\u001a\f\u0010(\u001a\u00020\u0001*\u00020\tH\u0007\u001a\u001b\u0010)\u001a\f\u0012\b\u0012\u00060\u001dj\u0002`\u001e0**\u00020\tH\u0002¢\u0006\u0002\b+\u001a'\u0010,\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\t0-2\u0006\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b.\u001a1\u0010/\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\t0-2\u0006\u0010\u001b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b0\u001a5\u00101\u001a\u00020\"*\b\u0012\u0004\u0012\u00020\t0-2\u0006\u00102\u001a\u00020\t2\u0012\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020504\"\u000205H\u0002¢\u0006\u0004\b6\u00107\u001a\u0011\u00108\u001a\u000209*\u00020&H\u0003¢\u0006\u0002\b:\u001a\u0011\u00108\u001a\u000209*\u00020 H\u0003¢\u0006\u0002\b:¨\u0006;"}, d2 = {"collectIfThrows", "", "collector", "Lkotlin/io/path/ExceptionsCollector;", "function", "Lkotlin/Function0;", "collectIfThrows$PathsKt__PathRecursiveFunctionsKt", "insecureEnterDirectory", "path", "Ljava/nio/file/Path;", "insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt", "insecureHandleEntry", "entry", "parent", "insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt", "tryIgnoreNoSuchFileException", "R", "tryIgnoreNoSuchFileException$PathsKt__PathRecursiveFunctionsKt", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "checkFileName", "checkNotSameAs", "checkNotSameAs$PathsKt__PathRecursiveFunctionsKt", "copyToRecursively", "target", "onError", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "source", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "Lkotlin/io/path/OnErrorResult;", "followLinks", "", "overwrite", "copyAction", "Lkotlin/io/path/CopyActionContext;", "Lkotlin/io/path/CopyActionResult;", "Lkotlin/ExtensionFunctionType;", "deleteRecursively", "deleteRecursivelyImpl", "", "deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt", "enterDirectory", "Ljava/nio/file/SecureDirectoryStream;", "enterDirectory$PathsKt__PathRecursiveFunctionsKt", "handleEntry", "handleEntry$PathsKt__PathRecursiveFunctionsKt", "isDirectory", "entryName", "options", "", "Ljava/nio/file/LinkOption;", "isDirectory$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z", "toFileVisitResult", "Ljava/nio/file/FileVisitResult;", "toFileVisitResult$PathsKt__PathRecursiveFunctionsKt", "kotlin-stdlib-jdk7"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/io/path/PathsKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class PathsKt__PathRecursiveFunctionsKt extends kotlin.io.path.PathsKt__PathReadWriteKt {

    /* compiled from: PathRecursiveFunctions.kt */
    @kotlin.Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                kotlin.io.path.CopyActionResult[] r0 = kotlin.io.path.CopyActionResult.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                kotlin.io.path.CopyActionResult r2 = kotlin.io.path.CopyActionResult.CONTINUE     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                kotlin.io.path.CopyActionResult r3 = kotlin.io.path.CopyActionResult.TERMINATE     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                kotlin.io.path.CopyActionResult r3 = kotlin.io.path.CopyActionResult.SKIP_SUBTREE     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r4 = 3
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.WhenMappings.$EnumSwitchMapping$0 = r0
                kotlin.io.path.OnErrorResult[] r0 = kotlin.io.path.OnErrorResult.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.io.path.OnErrorResult r3 = kotlin.io.path.OnErrorResult.TERMINATE     // Catch: java.lang.NoSuchFieldError -> L33
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                kotlin.io.path.OnErrorResult r1 = kotlin.io.path.OnErrorResult.SKIP_SUBTREE     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    public PathsKt__PathRecursiveFunctionsKt() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ java.nio.file.FileVisitResult access$copyToRecursively$copy(java.util.ArrayList r0, kotlin.jvm.functions.Function3 r1, java.nio.file.Path r2, java.nio.file.Path r3, java.nio.file.Path r4, kotlin.jvm.functions.Function3 r5, java.nio.file.Path r6, java.nio.file.attribute.BasicFileAttributes r7) {
            java.nio.file.FileVisitResult r0 = copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ java.nio.file.FileVisitResult access$copyToRecursively$error(kotlin.jvm.functions.Function3 r0, java.nio.file.Path r1, java.nio.file.Path r2, java.nio.file.Path r3, java.nio.file.Path r4, java.lang.Exception r5) {
            java.nio.file.FileVisitResult r0 = copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final void checkFileName(java.nio.file.Path r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = kotlin.io.path.PathsKt.getName(r3)
            int r1 = r0.hashCode()
            r2 = 46
            if (r1 == r2) goto L55
            r2 = 1518(0x5ee, float:2.127E-42)
            if (r1 == r2) goto L4c
            r2 = 45679(0xb26f, float:6.401E-41)
            if (r1 == r2) goto L43
            r2 = 45724(0xb29c, float:6.4073E-41)
            if (r1 == r2) goto L3a
            r2 = 1472(0x5c0, float:2.063E-42)
            if (r1 == r2) goto L31
            r2 = 1473(0x5c1, float:2.064E-42)
            if (r1 == r2) goto L28
            goto L5d
        L28:
            java.lang.String r1 = "./"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
            goto L5d
        L31:
            java.lang.String r1 = ".."
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
            goto L5d
        L3a:
            java.lang.String r1 = "..\\"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
            goto L5d
        L43:
            java.lang.String r1 = "../"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
            goto L5d
        L4c:
            java.lang.String r1 = ".\\"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
            goto L5d
        L55:
            java.lang.String r1 = "."
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L5e
        L5d:
            return
        L5e:
            kotlin.io.path.IllegalFileNameException r0 = new kotlin.io.path.IllegalFileNameException
            r0.<init>(r3)
            throw r0
    }

    private static final void checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(java.nio.file.Path r1, java.nio.file.Path r2) {
            boolean r0 = java.nio.file.Files.isSymbolicLink(r1)
            if (r0 != 0) goto L17
            boolean r2 = java.nio.file.Files.isSameFile(r1, r2)
            if (r2 != 0) goto Ld
            goto L17
        Ld:
            java.nio.file.FileSystemLoopException r2 = new java.nio.file.FileSystemLoopException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L17:
            return
    }

    private static final void collectIfThrows$PathsKt__PathRecursiveFunctionsKt(kotlin.io.path.ExceptionsCollector r0, kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r1.invoke()     // Catch: java.lang.Exception -> L4
            goto L8
        L4:
            r1 = move-exception
            r0.collect(r1)
        L8:
            return
    }

    public static final java.nio.file.Path copyToRecursively(java.nio.file.Path r8, java.nio.file.Path r9, kotlin.jvm.functions.Function3<? super java.nio.file.Path, ? super java.nio.file.Path, ? super java.lang.Exception, ? extends kotlin.io.path.OnErrorResult> r10, boolean r11, kotlin.jvm.functions.Function3<? super kotlin.io.path.CopyActionContext, ? super java.nio.file.Path, ? super java.nio.file.Path, ? extends kotlin.io.path.CopyActionResult> r12) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "onError"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "copyAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            kotlin.io.path.LinkFollowing r0 = kotlin.io.path.LinkFollowing.INSTANCE
            java.nio.file.LinkOption[] r0 = r0.toLinkOptions(r11)
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.nio.file.LinkOption[] r0 = (java.nio.file.LinkOption[]) r0
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.nio.file.LinkOption[] r0 = (java.nio.file.LinkOption[]) r0
            boolean r0 = java.nio.file.Files.exists(r8, r0)
            if (r0 == 0) goto Le0
            r0 = 0
            java.nio.file.LinkOption[] r1 = new java.nio.file.LinkOption[r0]
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.nio.file.LinkOption[] r1 = (java.nio.file.LinkOption[]) r1
            boolean r1 = java.nio.file.Files.exists(r8, r1)
            if (r1 == 0) goto Lc1
            if (r11 != 0) goto L45
            boolean r1 = java.nio.file.Files.isSymbolicLink(r8)
            if (r1 != 0) goto Lc1
        L45:
            java.nio.file.LinkOption[] r1 = new java.nio.file.LinkOption[r0]
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.nio.file.LinkOption[] r1 = (java.nio.file.LinkOption[]) r1
            boolean r1 = java.nio.file.Files.exists(r9, r1)
            r3 = 1
            if (r1 == 0) goto L5c
            boolean r1 = java.nio.file.Files.isSymbolicLink(r9)
            if (r1 != 0) goto L5c
            r1 = r3
            goto L5d
        L5c:
            r1 = r0
        L5d:
            if (r1 == 0) goto L65
            boolean r4 = java.nio.file.Files.isSameFile(r8, r9)
            if (r4 != 0) goto Lc1
        L65:
            java.nio.file.FileSystem r4 = r8.getFileSystem()
            java.nio.file.FileSystem r5 = r9.getFileSystem()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L74
            goto Lae
        L74:
            if (r1 == 0) goto L87
            java.nio.file.LinkOption[] r1 = new java.nio.file.LinkOption[r0]
            java.nio.file.Path r1 = r9.toRealPath(r1)
            java.nio.file.LinkOption[] r0 = new java.nio.file.LinkOption[r0]
            java.nio.file.Path r0 = r8.toRealPath(r0)
            boolean r0 = r1.startsWith(r0)
            goto Lae
        L87:
            java.nio.file.Path r1 = r9.getParent()
            if (r1 == 0) goto Lae
            java.nio.file.LinkOption[] r4 = new java.nio.file.LinkOption[r0]
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)
            java.nio.file.LinkOption[] r4 = (java.nio.file.LinkOption[]) r4
            boolean r4 = java.nio.file.Files.exists(r1, r4)
            if (r4 == 0) goto Lae
            java.nio.file.LinkOption[] r4 = new java.nio.file.LinkOption[r0]
            java.nio.file.Path r1 = r1.toRealPath(r4)
            java.nio.file.LinkOption[] r4 = new java.nio.file.LinkOption[r0]
            java.nio.file.Path r4 = r8.toRealPath(r4)
            boolean r1 = r1.startsWith(r4)
            if (r1 == 0) goto Lae
            r0 = r3
        Lae:
            if (r0 != 0) goto Lb1
            goto Lc1
        Lb1:
            java.nio.file.FileSystemException r0 = new java.nio.file.FileSystemException
            java.lang.String r1 = r8.toString()
            java.lang.String r2 = r9.toString()
            java.lang.String r3 = "Recursively copying a directory into its subdirectory is prohibited."
            r0.<init>(r1, r2, r3)
            throw r0
        Lc1:
            java.nio.file.Path r5 = r9.normalize()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5 r7 = new kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5
            r0 = r7
            r2 = r12
            r3 = r8
            r4 = r9
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r3 = r7
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = 1
            r5 = 0
            r1 = 0
            r0 = r8
            r2 = r11
            kotlin.io.path.PathsKt.visitFileTree$default(r0, r1, r2, r3, r4, r5)
            return r9
        Le0:
            java.nio.file.NoSuchFileException r0 = new java.nio.file.NoSuchFileException
            java.lang.String r1 = r8.toString()
            java.lang.String r2 = r9.toString()
            java.lang.String r3 = "The source file doesn't exist."
            r0.<init>(r1, r2, r3)
            throw r0
    }

    public static final java.nio.file.Path copyToRecursively(java.nio.file.Path r7, java.nio.file.Path r8, kotlin.jvm.functions.Function3<? super java.nio.file.Path, ? super java.nio.file.Path, ? super java.lang.Exception, ? extends kotlin.io.path.OnErrorResult> r9, boolean r10, boolean r11) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "target"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "onError"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r11 == 0) goto L1d
            kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2 r11 = new kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$2
            r11.<init>(r10)
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            java.nio.file.Path r7 = kotlin.io.path.PathsKt.copyToRecursively(r7, r8, r9, r10, r11)
            goto L29
        L1d:
            r5 = 8
            r6 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            java.nio.file.Path r7 = kotlin.io.path.PathsKt.copyToRecursively$default(r0, r1, r2, r3, r4, r5, r6)
        L29:
            return r7
    }

    private static final java.nio.file.FileVisitResult copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(java.util.ArrayList<java.nio.file.Path> r6, kotlin.jvm.functions.Function3<? super kotlin.io.path.CopyActionContext, ? super java.nio.file.Path, ? super java.nio.file.Path, ? extends kotlin.io.path.CopyActionResult> r7, java.nio.file.Path r8, java.nio.file.Path r9, java.nio.file.Path r10, kotlin.jvm.functions.Function3<? super java.nio.file.Path, ? super java.nio.file.Path, ? super java.lang.Exception, ? extends kotlin.io.path.OnErrorResult> r11, java.nio.file.Path r12, java.nio.file.attribute.BasicFileAttributes r13) {
            r13 = r6
            java.util.Collection r13 = (java.util.Collection) r13     // Catch: java.lang.Exception -> L28
            boolean r13 = r13.isEmpty()     // Catch: java.lang.Exception -> L28
            if (r13 != 0) goto L17
            kotlin.io.path.PathsKt.checkFileName(r12)     // Catch: java.lang.Exception -> L28
            java.util.List r6 = (java.util.List) r6     // Catch: java.lang.Exception -> L28
            java.lang.Object r6 = kotlin.collections.CollectionsKt.last(r6)     // Catch: java.lang.Exception -> L28
            java.nio.file.Path r6 = (java.nio.file.Path) r6     // Catch: java.lang.Exception -> L28
            checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(r12, r6)     // Catch: java.lang.Exception -> L28
        L17:
            kotlin.io.path.DefaultCopyActionContext r6 = kotlin.io.path.DefaultCopyActionContext.INSTANCE     // Catch: java.lang.Exception -> L28
            java.nio.file.Path r13 = copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(r8, r9, r10, r12)     // Catch: java.lang.Exception -> L28
            java.lang.Object r6 = r7.invoke(r6, r12, r13)     // Catch: java.lang.Exception -> L28
            kotlin.io.path.CopyActionResult r6 = (kotlin.io.path.CopyActionResult) r6     // Catch: java.lang.Exception -> L28
            java.nio.file.FileVisitResult r6 = toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(r6)     // Catch: java.lang.Exception -> L28
            goto L33
        L28:
            r6 = move-exception
            r5 = r6
            r0 = r11
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r12
            java.nio.file.FileVisitResult r6 = copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(r0, r1, r2, r3, r4, r5)
        L33:
            return r6
    }

    public static /* synthetic */ java.nio.file.Path copyToRecursively$default(java.nio.file.Path r0, java.nio.file.Path r1, kotlin.jvm.functions.Function3 r2, boolean r3, kotlin.jvm.functions.Function3 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L8
            kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3 r2 = kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$3.INSTANCE
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
        L8:
            r5 = r5 & 8
            if (r5 == 0) goto L13
            kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$4 r4 = new kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$4
            r4.<init>(r3)
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
        L13:
            java.nio.file.Path r0 = kotlin.io.path.PathsKt.copyToRecursively(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ java.nio.file.Path copyToRecursively$default(java.nio.file.Path r0, java.nio.file.Path r1, kotlin.jvm.functions.Function3 r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            if (r5 == 0) goto L8
            kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1 r2 = kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$1.INSTANCE
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
        L8:
            java.nio.file.Path r0 = kotlin.io.path.PathsKt.copyToRecursively(r0, r1, r2, r3, r4)
            return r0
    }

    private static final java.nio.file.Path copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(java.nio.file.Path r0, java.nio.file.Path r1, java.nio.file.Path r2, java.nio.file.Path r3) {
            java.nio.file.Path r0 = kotlin.io.path.PathsKt.relativeTo(r3, r0)
            java.lang.String r0 = r0.toString()
            java.nio.file.Path r0 = r1.resolve(r0)
            java.nio.file.Path r1 = r0.normalize()
            boolean r1 = r1.startsWith(r2)
            if (r1 == 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L1a:
            kotlin.io.path.IllegalFileNameException r1 = new kotlin.io.path.IllegalFileNameException
            java.lang.String r2 = "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name."
            r1.<init>(r3, r0, r2)
            throw r1
    }

    private static final java.nio.file.FileVisitResult copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(kotlin.jvm.functions.Function3<? super java.nio.file.Path, ? super java.nio.file.Path, ? super java.lang.Exception, ? extends kotlin.io.path.OnErrorResult> r0, java.nio.file.Path r1, java.nio.file.Path r2, java.nio.file.Path r3, java.nio.file.Path r4, java.lang.Exception r5) {
            java.nio.file.Path r1 = copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(r1, r2, r3, r4)
            java.lang.Object r0 = r0.invoke(r4, r1, r5)
            kotlin.io.path.OnErrorResult r0 = (kotlin.io.path.OnErrorResult) r0
            java.nio.file.FileVisitResult r0 = toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(r0)
            return r0
    }

    public static final void deleteRecursively(java.nio.file.Path r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.List r3 = deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(r3)
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L37
            java.nio.file.FileSystemException r0 = new java.nio.file.FileSystemException
            java.lang.String r1 = "Failed to delete one or more files. See suppressed exceptions for details."
            r0.<init>(r1)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L1f:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r3.next()
            java.lang.Exception r1 = (java.lang.Exception) r1
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            kotlin.ExceptionsKt.addSuppressed(r2, r1)
            goto L1f
        L34:
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            throw r0
        L37:
            return
    }

    private static final java.util.List<java.lang.Exception> deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(java.nio.file.Path r8) {
            kotlin.io.path.ExceptionsCollector r0 = new kotlin.io.path.ExceptionsCollector
            r1 = 0
            r2 = 1
            r3 = 0
            r0.<init>(r1, r2, r3)
            java.nio.file.Path r4 = r8.getParent()
            if (r4 == 0) goto L40
            java.nio.file.DirectoryStream r5 = java.nio.file.Files.newDirectoryStream(r4)     // Catch: java.lang.Throwable -> L13
            goto L14
        L13:
            r5 = r3
        L14:
            if (r5 == 0) goto L40
            java.io.Closeable r5 = (java.io.Closeable) r5
            r6 = r5
            java.nio.file.DirectoryStream r6 = (java.nio.file.DirectoryStream) r6     // Catch: java.lang.Throwable -> L39
            boolean r7 = r6 instanceof java.nio.file.SecureDirectoryStream     // Catch: java.lang.Throwable -> L39
            if (r7 == 0) goto L31
            r0.setPath(r4)     // Catch: java.lang.Throwable -> L39
            java.nio.file.SecureDirectoryStream r6 = (java.nio.file.SecureDirectoryStream) r6     // Catch: java.lang.Throwable -> L39
            java.nio.file.Path r2 = r8.getFileName()     // Catch: java.lang.Throwable -> L39
            java.lang.String r4 = "getFileName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)     // Catch: java.lang.Throwable -> L39
            handleEntry$PathsKt__PathRecursiveFunctionsKt(r6, r2, r3, r0)     // Catch: java.lang.Throwable -> L39
            goto L32
        L31:
            r1 = r2
        L32:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L39
            kotlin.io.CloseableKt.closeFinally(r5, r3)
            r2 = r1
            goto L40
        L39:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L3b
        L3b:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r5, r8)
            throw r0
        L40:
            if (r2 == 0) goto L45
            insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(r8, r3, r0)
        L45:
            java.util.List r8 = r0.getCollectedExceptions()
            return r8
    }

    private static final void enterDirectory$PathsKt__PathRecursiveFunctionsKt(java.nio.file.SecureDirectoryStream<java.nio.file.Path> r4, java.nio.file.Path r5, kotlin.io.path.ExceptionsCollector r6) {
            r0 = 1
            r1 = 0
            java.nio.file.LinkOption[] r0 = new java.nio.file.LinkOption[r0]     // Catch: java.lang.Exception -> Le java.nio.file.NoSuchFileException -> L10
            java.nio.file.LinkOption r2 = java.nio.file.LinkOption.NOFOLLOW_LINKS     // Catch: java.lang.Exception -> Le java.nio.file.NoSuchFileException -> L10
            r3 = 0
            r0[r3] = r2     // Catch: java.lang.Exception -> Le java.nio.file.NoSuchFileException -> L10
            java.nio.file.SecureDirectoryStream r4 = r4.newDirectoryStream(r5, r0)     // Catch: java.lang.Exception -> Le java.nio.file.NoSuchFileException -> L10
            goto L11
        Le:
            r4 = move-exception
            goto L46
        L10:
            r4 = r1
        L11:
            if (r4 == 0) goto L49
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: java.lang.Exception -> Le
            r5 = r4
            java.nio.file.SecureDirectoryStream r5 = (java.nio.file.SecureDirectoryStream) r5     // Catch: java.lang.Throwable -> L3f
            java.util.Iterator r0 = r5.iterator()     // Catch: java.lang.Throwable -> L3f
        L1c:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L39
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L3f
            java.nio.file.Path r2 = (java.nio.file.Path) r2     // Catch: java.lang.Throwable -> L3f
            java.nio.file.Path r2 = r2.getFileName()     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = "getFileName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)     // Catch: java.lang.Throwable -> L3f
            java.nio.file.Path r3 = r6.getPath()     // Catch: java.lang.Throwable -> L3f
            handleEntry$PathsKt__PathRecursiveFunctionsKt(r5, r2, r3, r6)     // Catch: java.lang.Throwable -> L3f
            goto L1c
        L39:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3f
            kotlin.io.CloseableKt.closeFinally(r4, r1)     // Catch: java.lang.Exception -> Le
            goto L49
        L3f:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L41
        L41:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r5)     // Catch: java.lang.Exception -> Le
            throw r0     // Catch: java.lang.Exception -> Le
        L46:
            r6.collect(r4)
        L49:
            return
    }

    private static final void handleEntry$PathsKt__PathRecursiveFunctionsKt(java.nio.file.SecureDirectoryStream<java.nio.file.Path> r2, java.nio.file.Path r3, java.nio.file.Path r4, kotlin.io.path.ExceptionsCollector r5) {
            r5.enterEntry(r3)
            if (r4 == 0) goto L12
            java.nio.file.Path r0 = r5.getPath()     // Catch: java.lang.Exception -> L39
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L39
            kotlin.io.path.PathsKt.checkFileName(r0)     // Catch: java.lang.Exception -> L39
            checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(r0, r4)     // Catch: java.lang.Exception -> L39
        L12:
            r4 = 1
            java.nio.file.LinkOption[] r4 = new java.nio.file.LinkOption[r4]     // Catch: java.lang.Exception -> L39
            java.nio.file.LinkOption r0 = java.nio.file.LinkOption.NOFOLLOW_LINKS     // Catch: java.lang.Exception -> L39
            r1 = 0
            r4[r1] = r0     // Catch: java.lang.Exception -> L39
            boolean r4 = isDirectory$PathsKt__PathRecursiveFunctionsKt(r2, r3, r4)     // Catch: java.lang.Exception -> L39
            if (r4 == 0) goto L33
            int r4 = r5.getTotalExceptions()     // Catch: java.lang.Exception -> L39
            enterDirectory$PathsKt__PathRecursiveFunctionsKt(r2, r3, r5)     // Catch: java.lang.Exception -> L39
            int r0 = r5.getTotalExceptions()     // Catch: java.lang.Exception -> L39
            if (r4 != r0) goto L3d
            r2.deleteDirectory(r3)     // Catch: java.lang.Exception -> L39 java.nio.file.NoSuchFileException -> L3d
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L39 java.nio.file.NoSuchFileException -> L3d
            goto L3d
        L33:
            r2.deleteFile(r3)     // Catch: java.lang.Exception -> L39 java.nio.file.NoSuchFileException -> L3d
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L39 java.nio.file.NoSuchFileException -> L3d
            goto L3d
        L39:
            r2 = move-exception
            r5.collect(r2)
        L3d:
            r5.exitEntry(r3)
            return
    }

    private static final void insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(java.nio.file.Path r4, kotlin.io.path.ExceptionsCollector r5) {
            r0 = 0
            java.nio.file.DirectoryStream r1 = java.nio.file.Files.newDirectoryStream(r4)     // Catch: java.lang.Exception -> L6 java.nio.file.NoSuchFileException -> L8
            goto L9
        L6:
            r4 = move-exception
            goto L34
        L8:
            r1 = r0
        L9:
            if (r1 == 0) goto L37
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Exception -> L6
            r2 = r1
            java.nio.file.DirectoryStream r2 = (java.nio.file.DirectoryStream) r2     // Catch: java.lang.Throwable -> L2d
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2d
        L14:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L2d
            if (r3 == 0) goto L27
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L2d
            java.nio.file.Path r3 = (java.nio.file.Path) r3     // Catch: java.lang.Throwable -> L2d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Throwable -> L2d
            insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(r3, r4, r5)     // Catch: java.lang.Throwable -> L2d
            goto L14
        L27:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2d
            kotlin.io.CloseableKt.closeFinally(r1, r0)     // Catch: java.lang.Exception -> L6
            goto L37
        L2d:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L2f
        L2f:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r4)     // Catch: java.lang.Exception -> L6
            throw r0     // Catch: java.lang.Exception -> L6
        L34:
            r5.collect(r4)
        L37:
            return
    }

    private static final void insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(java.nio.file.Path r3, java.nio.file.Path r4, kotlin.io.path.ExceptionsCollector r5) {
            if (r4 == 0) goto L8
            kotlin.io.path.PathsKt.checkFileName(r3)     // Catch: java.lang.Exception -> L31
            checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(r3, r4)     // Catch: java.lang.Exception -> L31
        L8:
            r4 = 1
            java.nio.file.LinkOption[] r0 = new java.nio.file.LinkOption[r4]     // Catch: java.lang.Exception -> L31
            java.nio.file.LinkOption r1 = java.nio.file.LinkOption.NOFOLLOW_LINKS     // Catch: java.lang.Exception -> L31
            r2 = 0
            r0[r2] = r1     // Catch: java.lang.Exception -> L31
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r4)     // Catch: java.lang.Exception -> L31
            java.nio.file.LinkOption[] r4 = (java.nio.file.LinkOption[]) r4     // Catch: java.lang.Exception -> L31
            boolean r4 = java.nio.file.Files.isDirectory(r3, r4)     // Catch: java.lang.Exception -> L31
            if (r4 == 0) goto L2d
            int r4 = r5.getTotalExceptions()     // Catch: java.lang.Exception -> L31
            insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(r3, r5)     // Catch: java.lang.Exception -> L31
            int r0 = r5.getTotalExceptions()     // Catch: java.lang.Exception -> L31
            if (r4 != r0) goto L35
            java.nio.file.Files.deleteIfExists(r3)     // Catch: java.lang.Exception -> L31
            goto L35
        L2d:
            java.nio.file.Files.deleteIfExists(r3)     // Catch: java.lang.Exception -> L31
            goto L35
        L31:
            r3 = move-exception
            r5.collect(r3)
        L35:
            return
    }

    private static final boolean isDirectory$PathsKt__PathRecursiveFunctionsKt(java.nio.file.SecureDirectoryStream<java.nio.file.Path> r2, java.nio.file.Path r3, java.nio.file.LinkOption... r4) {
            java.lang.Class<java.nio.file.attribute.BasicFileAttributeView> r0 = java.nio.file.attribute.BasicFileAttributeView.class
            int r1 = r4.length     // Catch: java.nio.file.NoSuchFileException -> L1c
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)     // Catch: java.nio.file.NoSuchFileException -> L1c
            java.nio.file.LinkOption[] r4 = (java.nio.file.LinkOption[]) r4     // Catch: java.nio.file.NoSuchFileException -> L1c
            java.nio.file.attribute.FileAttributeView r2 = r2.getFileAttributeView(r3, r0, r4)     // Catch: java.nio.file.NoSuchFileException -> L1c
            java.nio.file.attribute.BasicFileAttributeView r2 = (java.nio.file.attribute.BasicFileAttributeView) r2     // Catch: java.nio.file.NoSuchFileException -> L1c
            java.nio.file.attribute.BasicFileAttributes r2 = r2.readAttributes()     // Catch: java.nio.file.NoSuchFileException -> L1c
            boolean r2 = r2.isDirectory()     // Catch: java.nio.file.NoSuchFileException -> L1c
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.nio.file.NoSuchFileException -> L1c
            goto L1d
        L1c:
            r2 = 0
        L1d:
            if (r2 == 0) goto L24
            boolean r2 = r2.booleanValue()
            goto L25
        L24:
            r2 = 0
        L25:
            return r2
    }

    private static final java.nio.file.FileVisitResult toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(kotlin.io.path.CopyActionResult r1) {
            int[] r0 = kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L1d
            r0 = 2
            if (r1 == r0) goto L1a
            r0 = 3
            if (r1 != r0) goto L14
            java.nio.file.FileVisitResult r1 = java.nio.file.FileVisitResult.SKIP_SUBTREE
            goto L1f
        L14:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L1a:
            java.nio.file.FileVisitResult r1 = java.nio.file.FileVisitResult.TERMINATE
            goto L1f
        L1d:
            java.nio.file.FileVisitResult r1 = java.nio.file.FileVisitResult.CONTINUE
        L1f:
            return r1
    }

    private static final java.nio.file.FileVisitResult toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(kotlin.io.path.OnErrorResult r1) {
            int[] r0 = kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.WhenMappings.$EnumSwitchMapping$1
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L17
            r0 = 2
            if (r1 != r0) goto L11
            java.nio.file.FileVisitResult r1 = java.nio.file.FileVisitResult.SKIP_SUBTREE
            goto L19
        L11:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L17:
            java.nio.file.FileVisitResult r1 = java.nio.file.FileVisitResult.TERMINATE
        L19:
            return r1
    }

    private static final <R> R tryIgnoreNoSuchFileException$PathsKt__PathRecursiveFunctionsKt(kotlin.jvm.functions.Function0<? extends R> r0) {
            java.lang.Object r0 = r0.invoke()     // Catch: java.nio.file.NoSuchFileException -> L5
            goto L6
        L5:
            r0 = 0
        L6:
            return r0
    }
}
