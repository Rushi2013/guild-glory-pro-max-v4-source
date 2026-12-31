package androidx.compose.foundation.lazy.layout;
/* compiled from: PrefetchScheduler.android.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \u001c2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u001c\u001dB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\fH\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0014H\u0016J\b\u0010\u0019\u001a\u00020\u0014H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0011H\u0016R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler;", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "Landroidx/compose/runtime/RememberObserver;", "Ljava/lang/Runnable;", "Landroid/view/Choreographer$FrameCallback;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "choreographer", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "frameStartTimeNanos", "", "isActive", "", "prefetchRequests", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "prefetchScheduled", "doFrame", "", "frameTimeNanos", "onAbandoned", "onForgotten", "onRemembered", "run", "schedulePrefetch", "prefetchRequest", "Companion", "PrefetchRequestScopeImpl", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPrefetchScheduler implements androidx.compose.foundation.lazy.layout.PrefetchScheduler, androidx.compose.runtime.RememberObserver, java.lang.Runnable, android.view.Choreographer.FrameCallback {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.Companion Companion = null;
    private static long frameIntervalNs;
    private final android.view.Choreographer choreographer;
    private long frameStartTimeNanos;
    private boolean isActive;
    private final androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.PrefetchRequest> prefetchRequests;
    private boolean prefetchScheduled;
    private final android.view.View view;

    /* compiled from: PrefetchScheduler.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler$Companion;", "", "()V", "frameIntervalNs", "", "calculateFrameIntervalIfNeeded", "", "view", "Landroid/view/View;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static final /* synthetic */ void access$calculateFrameIntervalIfNeeded(androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.Companion r0, android.view.View r1) {
                r0.calculateFrameIntervalIfNeeded(r1)
                return
        }

        private final void calculateFrameIntervalIfNeeded(android.view.View r5) {
                r4 = this;
                long r0 = androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.access$getFrameIntervalNs$cp()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L2c
                android.view.Display r0 = r5.getDisplay()
                boolean r5 = r5.isInEditMode()
                if (r5 != 0) goto L21
                if (r0 == 0) goto L21
                float r5 = r0.getRefreshRate()
                r0 = 1106247680(0x41f00000, float:30.0)
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 < 0) goto L21
                goto L23
            L21:
                r5 = 1114636288(0x42700000, float:60.0)
            L23:
                r0 = 1000000000(0x3b9aca00, float:0.0047237873)
                float r0 = (float) r0
                float r0 = r0 / r5
                long r0 = (long) r0
                androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.access$setFrameIntervalNs$cp(r0)
            L2c:
                return
        }
    }

    /* compiled from: PrefetchScheduler.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler$PrefetchRequestScopeImpl;", "Landroidx/compose/foundation/lazy/layout/PrefetchRequestScope;", "nextFrameTimeNs", "", "(J)V", "availableTimeNanos", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class PrefetchRequestScopeImpl implements androidx.compose.foundation.lazy.layout.PrefetchRequestScope {
        public static final int $stable = 0;
        private final long nextFrameTimeNs;

        static {
                return
        }

        public PrefetchRequestScopeImpl(long r1) {
                r0 = this;
                r0.<init>()
                r0.nextFrameTimeNs = r1
                return
        }

        @Override // androidx.compose.foundation.lazy.layout.PrefetchRequestScope
        public long availableTimeNanos() {
                r4 = this;
                long r0 = r4.nextFrameTimeNs
                long r2 = java.lang.System.nanoTime()
                long r0 = r0 - r2
                r2 = 0
                long r0 = java.lang.Math.max(r2, r0)
                return r0
        }
    }

    static {
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler$Companion r0 = new androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.Companion = r0
            r0 = 8
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.$stable = r0
            return
    }

    public AndroidPrefetchScheduler(android.view.View r4) {
            r3 = this;
            r3.<init>()
            r3.view = r4
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.foundation.lazy.layout.PrefetchRequest[] r1 = new androidx.compose.foundation.lazy.layout.PrefetchRequest[r1]
            r2 = 0
            r0.<init>(r1, r2)
            r3.prefetchRequests = r0
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r3.choreographer = r0
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler$Companion r0 = androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.Companion
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.Companion.access$calculateFrameIntervalIfNeeded(r0, r4)
            return
    }

    public static final /* synthetic */ long access$getFrameIntervalNs$cp() {
            long r0 = androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.frameIntervalNs
            return r0
    }

    public static final /* synthetic */ void access$setFrameIntervalNs$cp(long r0) {
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.frameIntervalNs = r0
            return
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r2) {
            r1 = this;
            boolean r0 = r1.isActive
            if (r0 == 0) goto Le
            r1.frameStartTimeNanos = r2
            android.view.View r2 = r1.view
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.post(r3)
        Le:
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onAbandoned() {
            r0 = this;
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onForgotten() {
            r2 = this;
            r0 = 0
            r2.isActive = r0
            android.view.View r0 = r2.view
            r1 = r2
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r0.removeCallbacks(r1)
            android.view.Choreographer r0 = r2.choreographer
            r1 = r2
            android.view.Choreographer$FrameCallback r1 = (android.view.Choreographer.FrameCallback) r1
            r0.removeFrameCallback(r1)
            return
    }

    @Override // androidx.compose.runtime.RememberObserver
    public void onRemembered() {
            r1 = this;
            r0 = 1
            r1.isActive = r0
            return
    }

    @Override // java.lang.Runnable
    public void run() {
            r7 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.PrefetchRequest> r0 = r7.prefetchRequests
            boolean r0 = r0.isEmpty()
            r1 = 0
            if (r0 != 0) goto L64
            boolean r0 = r7.prefetchScheduled
            if (r0 == 0) goto L64
            boolean r0 = r7.isActive
            if (r0 == 0) goto L64
            android.view.View r0 = r7.view
            int r0 = r0.getWindowVisibility()
            if (r0 == 0) goto L1a
            goto L64
        L1a:
            long r2 = r7.frameStartTimeNanos
            long r4 = androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler.frameIntervalNs
            long r2 = r2 + r4
            androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler$PrefetchRequestScopeImpl r0 = new androidx.compose.foundation.lazy.layout.AndroidPrefetchScheduler$PrefetchRequestScopeImpl
            r0.<init>(r2)
            r2 = r1
        L25:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.PrefetchRequest> r3 = r7.prefetchRequests
            boolean r3 = r3.isNotEmpty()
            if (r3 == 0) goto L56
            if (r2 != 0) goto L56
            long r3 = r0.availableTimeNanos()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r4 = 1
            if (r3 <= 0) goto L54
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.PrefetchRequest> r3 = r7.prefetchRequests
            java.lang.Object[] r3 = r3.getContent()
            r3 = r3[r1]
            androidx.compose.foundation.lazy.layout.PrefetchRequest r3 = (androidx.compose.foundation.lazy.layout.PrefetchRequest) r3
            r5 = r0
            androidx.compose.foundation.lazy.layout.PrefetchRequestScope r5 = (androidx.compose.foundation.lazy.layout.PrefetchRequestScope) r5
            boolean r3 = r3.execute(r5)
            if (r3 == 0) goto L4e
            goto L54
        L4e:
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.PrefetchRequest> r3 = r7.prefetchRequests
            r3.removeAt(r1)
            goto L25
        L54:
            r2 = r4
            goto L25
        L56:
            if (r2 == 0) goto L61
            android.view.Choreographer r0 = r7.choreographer
            r1 = r7
            android.view.Choreographer$FrameCallback r1 = (android.view.Choreographer.FrameCallback) r1
            r0.postFrameCallback(r1)
            goto L63
        L61:
            r7.prefetchScheduled = r1
        L63:
            return
        L64:
            r7.prefetchScheduled = r1
            return
    }

    @Override // androidx.compose.foundation.lazy.layout.PrefetchScheduler
    public void schedulePrefetch(androidx.compose.foundation.lazy.layout.PrefetchRequest r2) {
            r1 = this;
            androidx.compose.runtime.collection.MutableVector<androidx.compose.foundation.lazy.layout.PrefetchRequest> r0 = r1.prefetchRequests
            r0.add(r2)
            boolean r2 = r1.prefetchScheduled
            if (r2 != 0) goto L14
            r2 = 1
            r1.prefetchScheduled = r2
            android.view.View r2 = r1.view
            r0 = r1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r2.post(r0)
        L14:
            return
    }
}
