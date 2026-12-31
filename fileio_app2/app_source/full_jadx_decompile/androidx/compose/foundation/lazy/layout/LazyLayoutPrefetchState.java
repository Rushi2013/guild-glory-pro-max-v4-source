package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPrefetchState.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002 !B.\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001b\b\u0002\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b¢\u0006\u0002\u0010\tJ\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0000¢\u0006\u0002\b\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bJ \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fR!\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\""}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "", "prefetchScheduler", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "onNestedPrefetch", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;Lkotlin/jvm/functions/Function1;)V", "prefetchHandleProvider", "Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;", "getPrefetchHandleProvider$foundation_release", "()Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;", "setPrefetchHandleProvider$foundation_release", "(Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;)V", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/PrefetchMetrics;", "getPrefetchScheduler$foundation_release", "()Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "collectNestedPrefetchRequests", "", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "collectNestedPrefetchRequests$foundation_release", "schedulePrefetch", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "index", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "schedulePrefetch-0kLqBqw", "(IJ)Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "NestedPrefetchScopeImpl", "PrefetchHandle", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutPrefetchState {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function1<androidx.compose.foundation.lazy.layout.NestedPrefetchScope, kotlin.Unit> onNestedPrefetch;
    private androidx.compose.foundation.lazy.layout.PrefetchHandleProvider prefetchHandleProvider;
    private final androidx.compose.foundation.lazy.layout.PrefetchMetrics prefetchMetrics;
    private final androidx.compose.foundation.lazy.layout.PrefetchScheduler prefetchScheduler;

    /* compiled from: LazyLayoutPrefetchState.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$NestedPrefetchScopeImpl;", "Landroidx/compose/foundation/lazy/layout/NestedPrefetchScope;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;)V", "_requests", "", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "requests", "", "getRequests", "()Ljava/util/List;", "schedulePrefetch", "", "index", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "schedulePrefetch-0kLqBqw", "(IJ)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class NestedPrefetchScopeImpl implements androidx.compose.foundation.lazy.layout.NestedPrefetchScope {
        private final java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest> _requests;
        final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState this$0;

        public NestedPrefetchScopeImpl(androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.List r1 = (java.util.List) r1
                r0._requests = r1
                return
        }

        public final java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest> getRequests() {
                r1 = this;
                java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest> r0 = r1._requests
                return r0
        }

        @Override // androidx.compose.foundation.lazy.layout.NestedPrefetchScope
        public void schedulePrefetch(int r3) {
                r2 = this;
                long r0 = androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchStateKt.access$getZeroConstraints$p()
                r2.mo854schedulePrefetch0kLqBqw(r3, r0)
                return
        }

        @Override // androidx.compose.foundation.lazy.layout.NestedPrefetchScope
        /* renamed from: schedulePrefetch-0kLqBqw  reason: not valid java name */
        public void mo854schedulePrefetch0kLqBqw(int r4, long r5) {
                r3 = this;
                androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r0 = r3.this$0
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r0 = r0.getPrefetchHandleProvider$foundation_release()
                if (r0 != 0) goto L9
                return
            L9:
                java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest> r1 = r3._requests
                androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r2 = r3.this$0
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r2 = androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.access$getPrefetchMetrics$p(r2)
                androidx.compose.foundation.lazy.layout.PrefetchRequest r4 = r0.m865createNestedPrefetchRequestVKLhPVY(r4, r5, r2)
                r1.add(r4)
                return
        }
    }

    /* compiled from: LazyLayoutPrefetchState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&\u0082\u0001\u0002\u0005\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "", "cancel", "", "markAsUrgent", "Landroidx/compose/foundation/lazy/layout/DummyHandle;", "Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface PrefetchHandle {
        void cancel();

        void markAsUrgent();
    }

    static {
            return
    }

    public LazyLayoutPrefetchState() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public LazyLayoutPrefetchState(androidx.compose.foundation.lazy.layout.PrefetchScheduler r1, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.layout.NestedPrefetchScope, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.prefetchScheduler = r1
            r0.onNestedPrefetch = r2
            androidx.compose.foundation.lazy.layout.PrefetchMetrics r1 = new androidx.compose.foundation.lazy.layout.PrefetchMetrics
            r1.<init>()
            r0.prefetchMetrics = r1
            return
    }

    public /* synthetic */ LazyLayoutPrefetchState(androidx.compose.foundation.lazy.layout.PrefetchScheduler r2, kotlin.jvm.functions.Function1 r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.layout.PrefetchMetrics access$getPrefetchMetrics$p(androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r0) {
            androidx.compose.foundation.lazy.layout.PrefetchMetrics r0 = r0.prefetchMetrics
            return r0
    }

    public final java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest> collectNestedPrefetchRequests$foundation_release() {
            r2 = this;
            kotlin.jvm.functions.Function1<androidx.compose.foundation.lazy.layout.NestedPrefetchScope, kotlin.Unit> r0 = r2.onNestedPrefetch
            if (r0 != 0) goto L9
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L9:
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$NestedPrefetchScopeImpl r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$NestedPrefetchScopeImpl
            r1.<init>(r2)
            r0.invoke(r1)
            java.util.List r0 = r1.getRequests()
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.PrefetchHandleProvider getPrefetchHandleProvider$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r0 = r1.prefetchHandleProvider
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.PrefetchScheduler getPrefetchScheduler$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.PrefetchScheduler r0 = r1.prefetchScheduler
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle schedulePrefetch(int r3) {
            r2 = this;
            long r0 = androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchStateKt.access$getZeroConstraints$p()
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r3 = r2.m853schedulePrefetch0kLqBqw(r3, r0)
            return r3
    }

    /* renamed from: schedulePrefetch-0kLqBqw  reason: not valid java name */
    public final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle m853schedulePrefetch0kLqBqw(int r3, long r4) {
            r2 = this;
            androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r0 = r2.prefetchHandleProvider
            if (r0 == 0) goto Lc
            androidx.compose.foundation.lazy.layout.PrefetchMetrics r1 = r2.prefetchMetrics
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r3 = r0.m866schedulePrefetchVKLhPVY(r3, r4, r1)
            if (r3 != 0) goto L10
        Lc:
            androidx.compose.foundation.lazy.layout.DummyHandle r3 = androidx.compose.foundation.lazy.layout.DummyHandle.INSTANCE
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r3 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle) r3
        L10:
            return r3
    }

    public final void setPrefetchHandleProvider$foundation_release(androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r1) {
            r0 = this;
            r0.prefetchHandleProvider = r1
            return
    }
}
