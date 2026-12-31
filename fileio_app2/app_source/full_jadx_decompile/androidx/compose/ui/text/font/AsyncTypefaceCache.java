package androidx.compose.ui.text.font;
/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0002\u001f B\u0005¢\u0006\u0002\u0010\u0002J#\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011ø\u0001\u0001ø\u0001\u0000¢\u0006\u0002\b\u0012J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0016\u001a\u00020\u0017JH\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\u001e\u0010\u0019\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001aH\u0086@¢\u0006\u0002\u0010\u001cJ+\u0010\u001d\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eH\u0086\bR\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "", "()V", "PermanentFailure", "Landroidx/compose/ui/text/font/AsyncTypefaceCache$AsyncTypefaceResult;", "Ljava/lang/Object;", "cacheLock", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "permanentCache", "Landroidx/compose/ui/text/caches/SimpleArrayMap;", "Landroidx/compose/ui/text/font/AsyncTypefaceCache$Key;", "resultCache", "Landroidx/compose/ui/text/caches/LruCache;", "get", "font", "Landroidx/compose/ui/text/font/Font;", "platformFontLoader", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "get-1ASDuI8", "put", "", "result", "forever", "", "runCached", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Landroidx/compose/ui/text/font/Font;Landroidx/compose/ui/text/font/PlatformFontLoader;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCachedBlocking", "Lkotlin/Function0;", "AsyncTypefaceResult", "Key", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AsyncTypefaceCache {
    public static final int $stable = 8;
    private final java.lang.Object PermanentFailure;
    private final androidx.compose.ui.text.platform.SynchronizedObject cacheLock;
    private final androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache.Key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult> permanentCache;
    private final androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache.Key, androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult> resultCache;

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\u000b\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0088\u0001\u0002¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache$AsyncTypefaceResult;", "", "result", "constructor-impl", "(Ljava/lang/Object;)Ljava/lang/Object;", "isPermanentFailure", "", "isPermanentFailure-impl", "(Ljava/lang/Object;)Z", "getResult", "()Ljava/lang/Object;", "equals", "other", "equals-impl", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/Object;)I", "toString", "", "toString-impl", "(Ljava/lang/Object;)Ljava/lang/String;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class AsyncTypefaceResult {
        private final java.lang.Object result;

        private /* synthetic */ AsyncTypefaceResult(java.lang.Object r1) {
                r0 = this;
                r0.<init>()
                r0.result = r1
                return
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult m5851boximpl(java.lang.Object r1) {
                androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static java.lang.Object m5852constructorimpl(java.lang.Object r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m5853equalsimpl(java.lang.Object r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r3 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r3
                java.lang.Object r3 = r3.m5858unboximpl()
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                if (r2 != 0) goto L13
                return r1
            L13:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m5854equalsimpl0(java.lang.Object r0, java.lang.Object r1) {
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m5855hashCodeimpl(java.lang.Object r0) {
                if (r0 != 0) goto L4
                r0 = 0
                goto L8
            L4:
                int r0 = r0.hashCode()
            L8:
                return r0
        }

        /* renamed from: isPermanentFailure-impl  reason: not valid java name */
        public static final boolean m5856isPermanentFailureimpl(java.lang.Object r0) {
                if (r0 != 0) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m5857toStringimpl(java.lang.Object r2) {
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AsyncTypefaceResult(result="
                r0.<init>(r1)
                java.lang.StringBuilder r2 = r0.append(r2)
                r0 = 41
                java.lang.StringBuilder r2 = r2.append(r0)
                java.lang.String r2 = r2.toString()
                return r2
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                java.lang.Object r0 = r1.result
                boolean r2 = m5853equalsimpl(r0, r2)
                return r2
        }

        public final java.lang.Object getResult() {
                r1 = this;
                java.lang.Object r0 = r1.result
                return r0
        }

        public int hashCode() {
                r1 = this;
                java.lang.Object r0 = r1.result
                int r0 = m5855hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                java.lang.Object r0 = r1.result
                java.lang.String r0 = m5857toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ java.lang.Object m5858unboximpl() {
                r1 = this;
                java.lang.Object r0 = r1.result
                return r0
        }
    }

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/text/font/AsyncTypefaceCache$Key;", "", "font", "Landroidx/compose/ui/text/font/Font;", "loaderKey", "(Landroidx/compose/ui/text/font/Font;Ljava/lang/Object;)V", "getFont", "()Landroidx/compose/ui/text/font/Font;", "getLoaderKey", "()Ljava/lang/Object;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Key {
        public static final int $stable = 8;
        private final androidx.compose.ui.text.font.Font font;
        private final java.lang.Object loaderKey;

        static {
                return
        }

        public Key(androidx.compose.ui.text.font.Font r1, java.lang.Object r2) {
                r0 = this;
                r0.<init>()
                r0.font = r1
                r0.loaderKey = r2
                return
        }

        public static /* synthetic */ androidx.compose.ui.text.font.AsyncTypefaceCache.Key copy$default(androidx.compose.ui.text.font.AsyncTypefaceCache.Key r0, androidx.compose.ui.text.font.Font r1, java.lang.Object r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                androidx.compose.ui.text.font.Font r1 = r0.font
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                java.lang.Object r2 = r0.loaderKey
            Lc:
                androidx.compose.ui.text.font.AsyncTypefaceCache$Key r0 = r0.copy(r1, r2)
                return r0
        }

        public final androidx.compose.ui.text.font.Font component1() {
                r1 = this;
                androidx.compose.ui.text.font.Font r0 = r1.font
                return r0
        }

        public final java.lang.Object component2() {
                r1 = this;
                java.lang.Object r0 = r1.loaderKey
                return r0
        }

        public final androidx.compose.ui.text.font.AsyncTypefaceCache.Key copy(androidx.compose.ui.text.font.Font r2, java.lang.Object r3) {
                r1 = this;
                androidx.compose.ui.text.font.AsyncTypefaceCache$Key r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$Key
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache.Key
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.text.font.AsyncTypefaceCache$Key r5 = (androidx.compose.ui.text.font.AsyncTypefaceCache.Key) r5
                androidx.compose.ui.text.font.Font r1 = r4.font
                androidx.compose.ui.text.font.Font r3 = r5.font
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.Object r1 = r4.loaderKey
                java.lang.Object r5 = r5.loaderKey
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final androidx.compose.ui.text.font.Font getFont() {
                r1 = this;
                androidx.compose.ui.text.font.Font r0 = r1.font
                return r0
        }

        public final java.lang.Object getLoaderKey() {
                r1 = this;
                java.lang.Object r0 = r1.loaderKey
                return r0
        }

        public int hashCode() {
                r2 = this;
                androidx.compose.ui.text.font.Font r0 = r2.font
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.lang.Object r1 = r2.loaderKey
                if (r1 != 0) goto Le
                r1 = 0
                goto L12
            Le:
                int r1 = r1.hashCode()
            L12:
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Key(font="
                r0.<init>(r1)
                androidx.compose.ui.text.font.Font r1 = r2.font
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", loaderKey="
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.Object r1 = r2.loaderKey
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    public AsyncTypefaceCache() {
            r4 = this;
            r4.<init>()
            r0 = 0
            java.lang.Object r1 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5852constructorimpl(r0)
            r4.PermanentFailure = r1
            androidx.compose.ui.text.caches.LruCache r1 = new androidx.compose.ui.text.caches.LruCache
            r2 = 16
            r1.<init>(r2)
            r4.resultCache = r1
            androidx.compose.ui.text.caches.SimpleArrayMap r1 = new androidx.compose.ui.text.caches.SimpleArrayMap
            r2 = 0
            r3 = 1
            r1.<init>(r2, r3, r0)
            r4.permanentCache = r1
            androidx.compose.ui.text.platform.SynchronizedObject r0 = androidx.compose.ui.text.platform.Synchronization_jvmKt.createSynchronizedObject()
            r4.cacheLock = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.platform.SynchronizedObject access$getCacheLock$p(androidx.compose.ui.text.font.AsyncTypefaceCache r0) {
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r0.cacheLock
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.caches.SimpleArrayMap access$getPermanentCache$p(androidx.compose.ui.text.font.AsyncTypefaceCache r0) {
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r0 = r0.permanentCache
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.text.caches.LruCache access$getResultCache$p(androidx.compose.ui.text.font.AsyncTypefaceCache r0) {
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r0 = r0.resultCache
            return r0
    }

    public static /* synthetic */ void put$default(androidx.compose.ui.text.font.AsyncTypefaceCache r0, androidx.compose.ui.text.font.Font r1, androidx.compose.ui.text.font.PlatformFontLoader r2, java.lang.Object r3, boolean r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            r0.put(r1, r2, r3, r4)
            return
    }

    /* renamed from: get-1ASDuI8  reason: not valid java name */
    public final androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult m5850get1ASDuI8(androidx.compose.ui.text.font.Font r2, androidx.compose.ui.text.font.PlatformFontLoader r3) {
            r1 = this;
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$Key
            java.lang.Object r3 = r3.getCacheKey()
            r0.<init>(r2, r3)
            androidx.compose.ui.text.platform.SynchronizedObject r2 = r1.cacheLock
            monitor-enter(r2)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r3 = r1.resultCache     // Catch: java.lang.Throwable -> L20
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.Throwable -> L20
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r3 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r3     // Catch: java.lang.Throwable -> L20
            if (r3 != 0) goto L1e
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r3 = r1.permanentCache     // Catch: java.lang.Throwable -> L20
            java.lang.Object r3 = r3.get(r0)     // Catch: java.lang.Throwable -> L20
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r3 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r3     // Catch: java.lang.Throwable -> L20
        L1e:
            monitor-exit(r2)
            return r3
        L20:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
    }

    public final void put(androidx.compose.ui.text.font.Font r2, androidx.compose.ui.text.font.PlatformFontLoader r3, java.lang.Object r4, boolean r5) {
            r1 = this;
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$Key
            java.lang.Object r3 = r3.getCacheKey()
            r0.<init>(r2, r3)
            androidx.compose.ui.text.platform.SynchronizedObject r2 = r1.cacheLock
            monitor-enter(r2)
            if (r4 != 0) goto L1f
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r3 = r1.permanentCache     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r4 = r1.PermanentFailure     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r4 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5851boximpl(r4)     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r3 = r3.put(r0, r4)     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r3 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r3     // Catch: java.lang.Throwable -> L1d
            goto L42
        L1d:
            r3 = move-exception
            goto L44
        L1f:
            if (r5 == 0) goto L32
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r3 = r1.permanentCache     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r4 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5852constructorimpl(r4)     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r4 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5851boximpl(r4)     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r3 = r3.put(r0, r4)     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r3 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r3     // Catch: java.lang.Throwable -> L1d
            goto L42
        L32:
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r3 = r1.resultCache     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r4 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5852constructorimpl(r4)     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r4 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5851boximpl(r4)     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r3 = r3.put(r0, r4)     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r3 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r3     // Catch: java.lang.Throwable -> L1d
        L42:
            monitor-exit(r2)
            return
        L44:
            monitor-exit(r2)
            throw r3
    }

    public final java.lang.Object runCached(androidx.compose.ui.text.font.Font r6, androidx.compose.ui.text.font.PlatformFontLoader r7, boolean r8, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<java.lang.Object>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<java.lang.Object> r10) {
            r5 = this;
            boolean r0 = r10 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r0 = (androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.label
            int r10 = r10 - r2
            r0.label = r10
            goto L19
        L14:
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            r0.<init>(r5, r10)
        L19:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            boolean r8 = r0.Z$0
            java.lang.Object r6 = r0.L$1
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r6 = (androidx.compose.ui.text.font.AsyncTypefaceCache.Key) r6
            java.lang.Object r7 = r0.L$0
            androidx.compose.ui.text.font.AsyncTypefaceCache r7 = (androidx.compose.ui.text.font.AsyncTypefaceCache) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7b
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r10 = new androidx.compose.ui.text.font.AsyncTypefaceCache$Key
            java.lang.Object r7 = r7.getCacheKey()
            r10.<init>(r6, r7)
            androidx.compose.ui.text.platform.SynchronizedObject r6 = r5.cacheLock
            monitor-enter(r6)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r7 = r5.resultCache     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r7 = r7.get(r10)     // Catch: java.lang.Throwable -> Lb1
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r7 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r7     // Catch: java.lang.Throwable -> Lb1
            if (r7 != 0) goto L5d
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r7 = r5.permanentCache     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r7 = r7.get(r10)     // Catch: java.lang.Throwable -> Lb1
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r7 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r7     // Catch: java.lang.Throwable -> Lb1
        L5d:
            if (r7 == 0) goto L65
            java.lang.Object r7 = r7.m5858unboximpl()     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r6)
            return r7
        L65:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r6)
            r0.L$0 = r5
            r0.L$1 = r10
            r0.Z$0 = r8
            r0.label = r3
            java.lang.Object r6 = r9.invoke(r0)
            if (r6 != r1) goto L77
            return r1
        L77:
            r7 = r5
            r4 = r10
            r10 = r6
            r6 = r4
        L7b:
            androidx.compose.ui.text.platform.SynchronizedObject r9 = r7.cacheLock
            monitor-enter(r9)
            if (r10 != 0) goto L8e
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r8 = r7.permanentCache     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r7 = r7.PermanentFailure     // Catch: java.lang.Throwable -> L8c
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r7 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5851boximpl(r7)     // Catch: java.lang.Throwable -> L8c
            r8.put(r6, r7)     // Catch: java.lang.Throwable -> L8c
            goto Lab
        L8c:
            r6 = move-exception
            goto Laf
        L8e:
            if (r8 == 0) goto L9e
            androidx.compose.ui.text.caches.SimpleArrayMap<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r7 = r7.permanentCache     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r8 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5852constructorimpl(r10)     // Catch: java.lang.Throwable -> L8c
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r8 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5851boximpl(r8)     // Catch: java.lang.Throwable -> L8c
            r7.put(r6, r8)     // Catch: java.lang.Throwable -> L8c
            goto Lab
        L9e:
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.AsyncTypefaceCache$Key, androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult> r7 = r7.resultCache     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r8 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5852constructorimpl(r10)     // Catch: java.lang.Throwable -> L8c
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r8 = androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult.m5851boximpl(r8)     // Catch: java.lang.Throwable -> L8c
            r7.put(r6, r8)     // Catch: java.lang.Throwable -> L8c
        Lab:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r9)
            return r10
        Laf:
            monitor-exit(r9)
            throw r6
        Lb1:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
    }

    public final java.lang.Object runCachedBlocking(androidx.compose.ui.text.font.Font r11, androidx.compose.ui.text.font.PlatformFontLoader r12, kotlin.jvm.functions.Function0<? extends java.lang.Object> r13) {
            r10 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getCacheLock$p(r10)
            monitor-enter(r0)
            r1 = 1
            androidx.compose.ui.text.font.AsyncTypefaceCache$Key r2 = new androidx.compose.ui.text.font.AsyncTypefaceCache$Key     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r3 = r12.getCacheKey()     // Catch: java.lang.Throwable -> L4e
            r2.<init>(r11, r3)     // Catch: java.lang.Throwable -> L4e
            androidx.compose.ui.text.caches.LruCache r3 = access$getResultCache$p(r10)     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L4e
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r3 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r3     // Catch: java.lang.Throwable -> L4e
            if (r3 != 0) goto L26
            androidx.compose.ui.text.caches.SimpleArrayMap r3 = access$getPermanentCache$p(r10)     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r2 = r3.get(r2)     // Catch: java.lang.Throwable -> L4e
            r3 = r2
            androidx.compose.ui.text.font.AsyncTypefaceCache$AsyncTypefaceResult r3 = (androidx.compose.ui.text.font.AsyncTypefaceCache.AsyncTypefaceResult) r3     // Catch: java.lang.Throwable -> L4e
        L26:
            if (r3 == 0) goto L35
            java.lang.Object r11 = r3.m5858unboximpl()     // Catch: java.lang.Throwable -> L4e
            r12 = 2
            kotlin.jvm.internal.InlineMarker.finallyStart(r12)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r12)
            return r11
        L35:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4e
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            java.lang.Object r13 = r13.invoke()
            r8 = 8
            r9 = 0
            r7 = 0
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            put$default(r3, r4, r5, r6, r7, r8, r9)
            return r13
        L4e:
            r11 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r11
    }
}
