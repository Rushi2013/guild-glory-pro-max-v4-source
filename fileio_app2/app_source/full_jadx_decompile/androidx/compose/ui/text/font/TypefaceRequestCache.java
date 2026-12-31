package androidx.compose.ui.text.font;
/* compiled from: FontFamilyResolver.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0017\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0011J(\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0017J4\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u00192\u0006\u0010\u0010\u001a\u00020\t2\u001e\u0010\u0016\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\u0017\u0012\u0004\u0012\u00020\n0\u0017R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceRequestCache;", "", "()V", "lock", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "getLock$ui_text_release", "()Landroidx/compose/ui/text/platform/SynchronizedObject;", "resultCache", "Landroidx/compose/ui/text/caches/LruCache;", "Landroidx/compose/ui/text/font/TypefaceRequest;", "Landroidx/compose/ui/text/font/TypefaceResult;", "size", "", "getSize$ui_text_release", "()I", "get", "typefaceRequest", "get$ui_text_release", "preWarmCache", "", "typefaceRequests", "", "resolveTypeface", "Lkotlin/Function1;", "runCached", "Landroidx/compose/runtime/State;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TypefaceRequestCache {
    public static final int $stable = 8;
    private final androidx.compose.ui.text.platform.SynchronizedObject lock;
    private final androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> resultCache;

    static {
            return
    }

    public TypefaceRequestCache() {
            r2 = this;
            r2.<init>()
            androidx.compose.ui.text.platform.SynchronizedObject r0 = androidx.compose.ui.text.platform.Synchronization_jvmKt.createSynchronizedObject()
            r2.lock = r0
            androidx.compose.ui.text.caches.LruCache r0 = new androidx.compose.ui.text.caches.LruCache
            r1 = 16
            r0.<init>(r1)
            r2.resultCache = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.caches.LruCache access$getResultCache$p(androidx.compose.ui.text.font.TypefaceRequestCache r0) {
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r0 = r0.resultCache
            return r0
    }

    public final androidx.compose.ui.text.font.TypefaceResult get$ui_text_release(androidx.compose.ui.text.font.TypefaceRequest r3) {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r2.lock
            monitor-enter(r0)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r1 = r2.resultCache     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> Ld
            androidx.compose.ui.text.font.TypefaceResult r3 = (androidx.compose.ui.text.font.TypefaceResult) r3     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return r3
        Ld:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final androidx.compose.ui.text.platform.SynchronizedObject getLock$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r1.lock
            return r0
    }

    public final int getSize$ui_text_release() {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r2.lock
            monitor-enter(r0)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r1 = r2.resultCache     // Catch: java.lang.Throwable -> Lb
            int r1 = r1.size()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return r1
        Lb:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final void preWarmCache(java.util.List<androidx.compose.ui.text.font.TypefaceRequest> r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.font.TypefaceRequest, ? extends androidx.compose.ui.text.font.TypefaceResult> r8) {
            r6 = this;
            int r0 = r7.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L46
            java.lang.Object r2 = r7.get(r1)
            androidx.compose.ui.text.font.TypefaceRequest r2 = (androidx.compose.ui.text.font.TypefaceRequest) r2
            androidx.compose.ui.text.platform.SynchronizedObject r3 = r6.lock
            monitor-enter(r3)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r4 = r6.resultCache     // Catch: java.lang.Throwable -> L43
            java.lang.Object r4 = r4.get(r2)     // Catch: java.lang.Throwable -> L43
            androidx.compose.ui.text.font.TypefaceResult r4 = (androidx.compose.ui.text.font.TypefaceResult) r4     // Catch: java.lang.Throwable -> L43
            monitor-exit(r3)
            if (r4 != 0) goto L40
            java.lang.Object r3 = r8.invoke(r2)     // Catch: java.lang.Exception -> L35
            androidx.compose.ui.text.font.TypefaceResult r3 = (androidx.compose.ui.text.font.TypefaceResult) r3     // Catch: java.lang.Exception -> L35
            boolean r4 = r3 instanceof androidx.compose.ui.text.font.TypefaceResult.Async
            if (r4 != 0) goto L40
            androidx.compose.ui.text.platform.SynchronizedObject r4 = r6.lock
            monitor-enter(r4)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r5 = r6.resultCache     // Catch: java.lang.Throwable -> L32
            java.lang.Object r2 = r5.put(r2, r3)     // Catch: java.lang.Throwable -> L32
            androidx.compose.ui.text.font.TypefaceResult r2 = (androidx.compose.ui.text.font.TypefaceResult) r2     // Catch: java.lang.Throwable -> L32
            monitor-exit(r4)
            goto L40
        L32:
            r7 = move-exception
            monitor-exit(r4)
            throw r7
        L35:
            r7 = move-exception
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not load font"
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            r8.<init>(r0, r7)
            throw r8
        L40:
            int r1 = r1 + 1
            goto L5
        L43:
            r7 = move-exception
            monitor-exit(r3)
            throw r7
        L46:
            return
    }

    public final androidx.compose.runtime.State<java.lang.Object> runCached(androidx.compose.ui.text.font.TypefaceRequest r4, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.font.TypefaceResult, kotlin.Unit>, ? extends androidx.compose.ui.text.font.TypefaceResult> r5) {
            r3 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r3.lock
            monitor-enter(r0)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r1 = r3.resultCache     // Catch: java.lang.Throwable -> L55
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L55
            androidx.compose.ui.text.font.TypefaceResult r1 = (androidx.compose.ui.text.font.TypefaceResult) r1     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L1f
            boolean r2 = r1.getCacheable()     // Catch: java.lang.Throwable -> L55
            if (r2 == 0) goto L17
            androidx.compose.runtime.State r1 = (androidx.compose.runtime.State) r1     // Catch: java.lang.Throwable -> L55
            monitor-exit(r0)
            return r1
        L17:
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r1 = r3.resultCache     // Catch: java.lang.Throwable -> L55
            java.lang.Object r1 = r1.remove(r4)     // Catch: java.lang.Throwable -> L55
            androidx.compose.ui.text.font.TypefaceResult r1 = (androidx.compose.ui.text.font.TypefaceResult) r1     // Catch: java.lang.Throwable -> L55
        L1f:
            monitor-exit(r0)
            androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1 r0 = new androidx.compose.ui.text.font.TypefaceRequestCache$runCached$currentTypefaceResult$1     // Catch: java.lang.Exception -> L4a
            r0.<init>(r3, r4)     // Catch: java.lang.Exception -> L4a
            java.lang.Object r5 = r5.invoke(r0)     // Catch: java.lang.Exception -> L4a
            androidx.compose.ui.text.font.TypefaceResult r5 = (androidx.compose.ui.text.font.TypefaceResult) r5     // Catch: java.lang.Exception -> L4a
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r3.lock
            monitor-enter(r0)
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r1 = r3.resultCache     // Catch: java.lang.Throwable -> L47
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L47
            if (r1 != 0) goto L41
            boolean r1 = r5.getCacheable()     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L41
            androidx.compose.ui.text.caches.LruCache<androidx.compose.ui.text.font.TypefaceRequest, androidx.compose.ui.text.font.TypefaceResult> r1 = r3.resultCache     // Catch: java.lang.Throwable -> L47
            r1.put(r4, r5)     // Catch: java.lang.Throwable -> L47
        L41:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L47
            monitor-exit(r0)
            androidx.compose.runtime.State r5 = (androidx.compose.runtime.State) r5
            return r5
        L47:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L4a:
            r4 = move-exception
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Could not load font"
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            r5.<init>(r0, r4)
            throw r5
        L55:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }
}
