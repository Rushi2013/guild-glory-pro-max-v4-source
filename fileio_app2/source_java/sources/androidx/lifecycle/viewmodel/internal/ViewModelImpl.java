package androidx.lifecycle.viewmodel.internal;
/* compiled from: ViewModelImpl.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\nJ\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\bJ\b\u0010\u0017\u001a\u00020\u0014H\u0007J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0002J\u001f\u0010\u0019\u001a\u0004\u0018\u0001H\u001a\"\b\b\u0000\u0010\u001a*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0010¢\u0006\u0002\u0010\u001bR\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/lifecycle/viewmodel/internal/ViewModelImpl;", "", "()V", "viewModelScope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "closeables", "", "Ljava/lang/AutoCloseable;", "([Ljava/lang/AutoCloseable;)V", "(Lkotlinx/coroutines/CoroutineScope;[Ljava/lang/AutoCloseable;)V", "", "isCleared", "", "keyToCloseables", "", "", "lock", "Landroidx/lifecycle/viewmodel/internal/SynchronizedObject;", "addCloseable", "", "closeable", "key", "clear", "closeWithRuntimeException", "getCloseable", "T", "(Ljava/lang/String;)Ljava/lang/AutoCloseable;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class ViewModelImpl {
    private final java.util.Set<java.lang.AutoCloseable> closeables;
    private volatile boolean isCleared;
    private final java.util.Map<java.lang.String, java.lang.AutoCloseable> keyToCloseables;
    private final androidx.lifecycle.viewmodel.internal.SynchronizedObject lock;

    public ViewModelImpl() {
            r1 = this;
            r1.<init>()
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = new androidx.lifecycle.viewmodel.internal.SynchronizedObject
            r0.<init>()
            r1.lock = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.keyToCloseables = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Set r0 = (java.util.Set) r0
            r1.closeables = r0
            return
    }

    public ViewModelImpl(kotlinx.coroutines.CoroutineScope r2) {
            r1 = this;
            java.lang.String r0 = "viewModelScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = new androidx.lifecycle.viewmodel.internal.SynchronizedObject
            r0.<init>()
            r1.lock = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.keyToCloseables = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Set r0 = (java.util.Set) r0
            r1.closeables = r0
            androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope r2 = androidx.lifecycle.viewmodel.internal.CloseableCoroutineScopeKt.asCloseable(r2)
            java.lang.AutoCloseable r2 = (java.lang.AutoCloseable) r2
            java.lang.String r0 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            r1.addCloseable(r0, r2)
            return
    }

    public ViewModelImpl(kotlinx.coroutines.CoroutineScope r3, java.lang.AutoCloseable... r4) {
            r2 = this;
            java.lang.String r0 = "viewModelScope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r2.<init>()
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = new androidx.lifecycle.viewmodel.internal.SynchronizedObject
            r0.<init>()
            r2.lock = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r2.keyToCloseables = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Set r0 = (java.util.Set) r0
            r2.closeables = r0
            androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope r3 = androidx.lifecycle.viewmodel.internal.CloseableCoroutineScopeKt.asCloseable(r3)
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3
            java.lang.String r1 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            r2.addCloseable(r1, r3)
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r4)
            return
    }

    public ViewModelImpl(java.lang.AutoCloseable... r2) {
            r1 = this;
            java.lang.String r0 = "closeables"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1.<init>()
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = new androidx.lifecycle.viewmodel.internal.SynchronizedObject
            r0.<init>()
            r1.lock = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            r1.keyToCloseables = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Set r0 = (java.util.Set) r0
            r1.closeables = r0
            java.util.Collection r0 = (java.util.Collection) r0
            kotlin.collections.CollectionsKt.addAll(r0, r2)
            return
    }

    public static final /* synthetic */ void access$closeWithRuntimeException(androidx.lifecycle.viewmodel.internal.ViewModelImpl r0, java.lang.AutoCloseable r1) {
            r0.closeWithRuntimeException(r1)
            return
    }

    public static final /* synthetic */ java.util.Set access$getCloseables$p(androidx.lifecycle.viewmodel.internal.ViewModelImpl r0) {
            java.util.Set<java.lang.AutoCloseable> r0 = r0.closeables
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getKeyToCloseables$p(androidx.lifecycle.viewmodel.internal.ViewModelImpl r0) {
            java.util.Map<java.lang.String, java.lang.AutoCloseable> r0 = r0.keyToCloseables
            return r0
    }

    private final void closeWithRuntimeException(java.lang.AutoCloseable r2) {
            r1 = this;
            if (r2 == 0) goto Lf
            r2.close()     // Catch: java.lang.Exception -> L6
            goto Lf
        L6:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r0.<init>(r2)
            throw r0
        Lf:
            return
    }

    public final void addCloseable(java.lang.AutoCloseable r3) {
            r2 = this;
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r2.isCleared
            if (r0 == 0) goto Ld
            r2.closeWithRuntimeException(r3)
            return
        Ld:
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = r2.lock
            monitor-enter(r0)
            java.util.Set r1 = access$getCloseables$p(r2)     // Catch: java.lang.Throwable -> L1d
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L1d
            r1.add(r3)     // Catch: java.lang.Throwable -> L1d
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)
            return
        L1d:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final void addCloseable(java.lang.String r3, java.lang.AutoCloseable r4) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "closeable"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r2.isCleared
            if (r0 == 0) goto L12
            r2.closeWithRuntimeException(r4)
            return
        L12:
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = r2.lock
            monitor-enter(r0)
            java.util.Map r1 = access$getKeyToCloseables$p(r2)     // Catch: java.lang.Throwable -> L24
            java.lang.Object r3 = r1.put(r3, r4)     // Catch: java.lang.Throwable -> L24
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            r2.closeWithRuntimeException(r3)
            return
        L24:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final void clear() {
            r3 = this;
            boolean r0 = r3.isCleared
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r3.isCleared = r0
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = r3.lock
            monitor-enter(r0)
            java.util.Map r1 = access$getKeyToCloseables$p(r3)     // Catch: java.lang.Throwable -> L4a
            java.util.Collection r1 = r1.values()     // Catch: java.lang.Throwable -> L4a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L4a
        L17:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L27
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L4a
            java.lang.AutoCloseable r2 = (java.lang.AutoCloseable) r2     // Catch: java.lang.Throwable -> L4a
            access$closeWithRuntimeException(r3, r2)     // Catch: java.lang.Throwable -> L4a
            goto L17
        L27:
            java.util.Set r1 = access$getCloseables$p(r3)     // Catch: java.lang.Throwable -> L4a
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L4a
        L2f:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L4a
            java.lang.AutoCloseable r2 = (java.lang.AutoCloseable) r2     // Catch: java.lang.Throwable -> L4a
            access$closeWithRuntimeException(r3, r2)     // Catch: java.lang.Throwable -> L4a
            goto L2f
        L3f:
            java.util.Set r1 = access$getCloseables$p(r3)     // Catch: java.lang.Throwable -> L4a
            r1.clear()     // Catch: java.lang.Throwable -> L4a
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r0)
            return
        L4a:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final <T extends java.lang.AutoCloseable> T getCloseable(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.lifecycle.viewmodel.internal.SynchronizedObject r0 = r2.lock
            monitor-enter(r0)
            java.util.Map r1 = access$getKeyToCloseables$p(r2)     // Catch: java.lang.Throwable -> L14
            java.lang.Object r3 = r1.get(r3)     // Catch: java.lang.Throwable -> L14
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)
            return r3
        L14:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }
}
