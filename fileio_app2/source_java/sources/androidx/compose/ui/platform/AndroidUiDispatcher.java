package androidx.compose.ui.platform;
/* compiled from: AndroidUiDispatcher.android.kt */
@kotlin.Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b*\u0001\n\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001bH\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u001bH\u0002J\u0010\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\u0015\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u0017H\u0000¢\u0006\u0002\b(J\u0015\u0010)\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u0017H\u0000¢\u0006\u0002\b*R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Landroidx/compose/ui/platform/AndroidUiDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "choreographer", "Landroid/view/Choreographer;", "handler", "Landroid/os/Handler;", "(Landroid/view/Choreographer;Landroid/os/Handler;)V", "getChoreographer", "()Landroid/view/Choreographer;", "dispatchCallback", "androidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1", "Landroidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1;", "frameClock", "Landroidx/compose/runtime/MonotonicFrameClock;", "getFrameClock", "()Landroidx/compose/runtime/MonotonicFrameClock;", "lock", "", "scheduledFrameDispatch", "", "scheduledTrampolineDispatch", "spareToRunOnFrame", "", "Landroid/view/Choreographer$FrameCallback;", "toRunOnFrame", "toRunTrampolined", "Lkotlin/collections/ArrayDeque;", "Ljava/lang/Runnable;", "dispatch", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "nextTask", "performFrameDispatch", "frameTimeNanos", "", "performTrampolineDispatch", "postFrameCallback", "callback", "postFrameCallback$ui_release", "removeFrameCallback", "removeFrameCallback$ui_release", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidUiDispatcher extends kotlinx.coroutines.CoroutineDispatcher {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.AndroidUiDispatcher.Companion Companion = null;
    private static final kotlin.Lazy<kotlin.coroutines.CoroutineContext> Main$delegate = null;
    private static final java.lang.ThreadLocal<kotlin.coroutines.CoroutineContext> currentThread = null;
    private final android.view.Choreographer choreographer;
    private final androidx.compose.ui.platform.AndroidUiDispatcher$dispatchCallback$1 dispatchCallback;
    private final androidx.compose.runtime.MonotonicFrameClock frameClock;
    private final android.os.Handler handler;
    private final java.lang.Object lock;
    private boolean scheduledFrameDispatch;
    private boolean scheduledTrampolineDispatch;
    private java.util.List<android.view.Choreographer.FrameCallback> spareToRunOnFrame;
    private java.util.List<android.view.Choreographer.FrameCallback> toRunOnFrame;
    private final kotlin.collections.ArrayDeque<java.lang.Runnable> toRunTrampolined;

    /* compiled from: AndroidUiDispatcher.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/ui/platform/AndroidUiDispatcher$Companion;", "", "()V", "CurrentThread", "Lkotlin/coroutines/CoroutineContext;", "getCurrentThread", "()Lkotlin/coroutines/CoroutineContext;", "Main", "getMain", "Main$delegate", "Lkotlin/Lazy;", "currentThread", "Ljava/lang/ThreadLocal;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final kotlin.coroutines.CoroutineContext getCurrentThread() {
                r2 = this;
                boolean r0 = androidx.compose.ui.platform.AndroidUiDispatcher_androidKt.access$isMainThread()
                if (r0 == 0) goto Lb
                kotlin.coroutines.CoroutineContext r0 = r2.getMain()
                goto L17
            Lb:
                java.lang.ThreadLocal r0 = androidx.compose.ui.platform.AndroidUiDispatcher.access$getCurrentThread$cp()
                java.lang.Object r0 = r0.get()
                kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
                if (r0 == 0) goto L18
            L17:
                return r0
            L18:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "no AndroidUiDispatcher for this thread"
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
        }

        public final kotlin.coroutines.CoroutineContext getMain() {
                r1 = this;
                kotlin.Lazy r0 = androidx.compose.ui.platform.AndroidUiDispatcher.access$getMain$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
                return r0
        }
    }

    static {
            androidx.compose.ui.platform.AndroidUiDispatcher$Companion r0 = new androidx.compose.ui.platform.AndroidUiDispatcher$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.platform.AndroidUiDispatcher.Companion = r0
            r0 = 8
            androidx.compose.ui.platform.AndroidUiDispatcher.$stable = r0
            androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2 r0 = androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0)
            androidx.compose.ui.platform.AndroidUiDispatcher.Main$delegate = r0
            androidx.compose.ui.platform.AndroidUiDispatcher$Companion$currentThread$1 r0 = new androidx.compose.ui.platform.AndroidUiDispatcher$Companion$currentThread$1
            r0.<init>()
            java.lang.ThreadLocal r0 = (java.lang.ThreadLocal) r0
            androidx.compose.ui.platform.AndroidUiDispatcher.currentThread = r0
            return
    }

    private AndroidUiDispatcher(android.view.Choreographer r1, android.os.Handler r2) {
            r0 = this;
            r0.<init>()
            r0.choreographer = r1
            r0.handler = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r0.lock = r2
            kotlin.collections.ArrayDeque r2 = new kotlin.collections.ArrayDeque
            r2.<init>()
            r0.toRunTrampolined = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            r0.toRunOnFrame = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            r0.spareToRunOnFrame = r2
            androidx.compose.ui.platform.AndroidUiDispatcher$dispatchCallback$1 r2 = new androidx.compose.ui.platform.AndroidUiDispatcher$dispatchCallback$1
            r2.<init>(r0)
            r0.dispatchCallback = r2
            androidx.compose.ui.platform.AndroidUiFrameClock r2 = new androidx.compose.ui.platform.AndroidUiFrameClock
            r2.<init>(r1, r0)
            androidx.compose.runtime.MonotonicFrameClock r2 = (androidx.compose.runtime.MonotonicFrameClock) r2
            r0.frameClock = r2
            return
    }

    public /* synthetic */ AndroidUiDispatcher(android.view.Choreographer r1, android.os.Handler r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.ThreadLocal access$getCurrentThread$cp() {
            java.lang.ThreadLocal<kotlin.coroutines.CoroutineContext> r0 = androidx.compose.ui.platform.AndroidUiDispatcher.currentThread
            return r0
    }

    public static final /* synthetic */ android.os.Handler access$getHandler$p(androidx.compose.ui.platform.AndroidUiDispatcher r0) {
            android.os.Handler r0 = r0.handler
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getLock$p(androidx.compose.ui.platform.AndroidUiDispatcher r0) {
            java.lang.Object r0 = r0.lock
            return r0
    }

    public static final /* synthetic */ kotlin.Lazy access$getMain$delegate$cp() {
            kotlin.Lazy<kotlin.coroutines.CoroutineContext> r0 = androidx.compose.ui.platform.AndroidUiDispatcher.Main$delegate
            return r0
    }

    public static final /* synthetic */ java.util.List access$getToRunOnFrame$p(androidx.compose.ui.platform.AndroidUiDispatcher r0) {
            java.util.List<android.view.Choreographer$FrameCallback> r0 = r0.toRunOnFrame
            return r0
    }

    public static final /* synthetic */ void access$performFrameDispatch(androidx.compose.ui.platform.AndroidUiDispatcher r0, long r1) {
            r0.performFrameDispatch(r1)
            return
    }

    public static final /* synthetic */ void access$performTrampolineDispatch(androidx.compose.ui.platform.AndroidUiDispatcher r0) {
            r0.performTrampolineDispatch()
            return
    }

    public static final /* synthetic */ void access$setScheduledFrameDispatch$p(androidx.compose.ui.platform.AndroidUiDispatcher r0, boolean r1) {
            r0.scheduledFrameDispatch = r1
            return
    }

    private final java.lang.Runnable nextTask() {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            kotlin.collections.ArrayDeque<java.lang.Runnable> r1 = r2.toRunTrampolined     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r1 = r1.removeFirstOrNull()     // Catch: java.lang.Throwable -> Ld
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return r1
        Ld:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    private final void performFrameDispatch(long r5) {
            r4 = this;
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            boolean r1 = r4.scheduledFrameDispatch     // Catch: java.lang.Throwable -> L2b
            if (r1 != 0) goto L9
            monitor-exit(r0)
            return
        L9:
            r1 = 0
            r4.scheduledFrameDispatch = r1     // Catch: java.lang.Throwable -> L2b
            java.util.List<android.view.Choreographer$FrameCallback> r2 = r4.toRunOnFrame     // Catch: java.lang.Throwable -> L2b
            java.util.List<android.view.Choreographer$FrameCallback> r3 = r4.spareToRunOnFrame     // Catch: java.lang.Throwable -> L2b
            r4.toRunOnFrame = r3     // Catch: java.lang.Throwable -> L2b
            r4.spareToRunOnFrame = r2     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r0)
            int r0 = r2.size()
        L19:
            if (r1 >= r0) goto L27
            java.lang.Object r3 = r2.get(r1)
            android.view.Choreographer$FrameCallback r3 = (android.view.Choreographer.FrameCallback) r3
            r3.doFrame(r5)
            int r1 = r1 + 1
            goto L19
        L27:
            r2.clear()
            return
        L2b:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }

    private final void performTrampolineDispatch() {
            r2 = this;
        L0:
            java.lang.Runnable r0 = r2.nextTask()
        L4:
            if (r0 == 0) goto Le
            r0.run()
            java.lang.Runnable r0 = r2.nextTask()
            goto L4
        Le:
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            kotlin.collections.ArrayDeque<java.lang.Runnable> r1 = r2.toRunTrampolined     // Catch: java.lang.Throwable -> L22
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L1d
            r1 = 0
            r2.scheduledTrampolineDispatch = r1     // Catch: java.lang.Throwable -> L22
            goto L1e
        L1d:
            r1 = 1
        L1e:
            monitor-exit(r0)
            if (r1 != 0) goto L0
            return
        L22:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* renamed from: dispatch */
    public void mo8183dispatch(kotlin.coroutines.CoroutineContext r3, java.lang.Runnable r4) {
            r2 = this;
            java.lang.Object r3 = r2.lock
            monitor-enter(r3)
            kotlin.collections.ArrayDeque<java.lang.Runnable> r0 = r2.toRunTrampolined     // Catch: java.lang.Throwable -> L2b
            r0.addLast(r4)     // Catch: java.lang.Throwable -> L2b
            boolean r4 = r2.scheduledTrampolineDispatch     // Catch: java.lang.Throwable -> L2b
            if (r4 != 0) goto L27
            r4 = 1
            r2.scheduledTrampolineDispatch = r4     // Catch: java.lang.Throwable -> L2b
            android.os.Handler r0 = r2.handler     // Catch: java.lang.Throwable -> L2b
            androidx.compose.ui.platform.AndroidUiDispatcher$dispatchCallback$1 r1 = r2.dispatchCallback     // Catch: java.lang.Throwable -> L2b
            java.lang.Runnable r1 = (java.lang.Runnable) r1     // Catch: java.lang.Throwable -> L2b
            r0.post(r1)     // Catch: java.lang.Throwable -> L2b
            boolean r0 = r2.scheduledFrameDispatch     // Catch: java.lang.Throwable -> L2b
            if (r0 != 0) goto L27
            r2.scheduledFrameDispatch = r4     // Catch: java.lang.Throwable -> L2b
            android.view.Choreographer r4 = r2.choreographer     // Catch: java.lang.Throwable -> L2b
            androidx.compose.ui.platform.AndroidUiDispatcher$dispatchCallback$1 r0 = r2.dispatchCallback     // Catch: java.lang.Throwable -> L2b
            android.view.Choreographer$FrameCallback r0 = (android.view.Choreographer.FrameCallback) r0     // Catch: java.lang.Throwable -> L2b
            r4.postFrameCallback(r0)     // Catch: java.lang.Throwable -> L2b
        L27:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)
            return
        L2b:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
    }

    public final android.view.Choreographer getChoreographer() {
            r1 = this;
            android.view.Choreographer r0 = r1.choreographer
            return r0
    }

    public final androidx.compose.runtime.MonotonicFrameClock getFrameClock() {
            r1 = this;
            androidx.compose.runtime.MonotonicFrameClock r0 = r1.frameClock
            return r0
    }

    public final void postFrameCallback$ui_release(android.view.Choreographer.FrameCallback r3) {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            java.util.List<android.view.Choreographer$FrameCallback> r1 = r2.toRunOnFrame     // Catch: java.lang.Throwable -> L1c
            r1.add(r3)     // Catch: java.lang.Throwable -> L1c
            boolean r3 = r2.scheduledFrameDispatch     // Catch: java.lang.Throwable -> L1c
            if (r3 != 0) goto L18
            r3 = 1
            r2.scheduledFrameDispatch = r3     // Catch: java.lang.Throwable -> L1c
            android.view.Choreographer r3 = r2.choreographer     // Catch: java.lang.Throwable -> L1c
            androidx.compose.ui.platform.AndroidUiDispatcher$dispatchCallback$1 r1 = r2.dispatchCallback     // Catch: java.lang.Throwable -> L1c
            android.view.Choreographer$FrameCallback r1 = (android.view.Choreographer.FrameCallback) r1     // Catch: java.lang.Throwable -> L1c
            r3.postFrameCallback(r1)     // Catch: java.lang.Throwable -> L1c
        L18:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r0)
            return
        L1c:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final void removeFrameCallback$ui_release(android.view.Choreographer.FrameCallback r3) {
            r2 = this;
            java.lang.Object r0 = r2.lock
            monitor-enter(r0)
            java.util.List<android.view.Choreographer$FrameCallback> r1 = r2.toRunOnFrame     // Catch: java.lang.Throwable -> La
            r1.remove(r3)     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)
            return
        La:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }
}
