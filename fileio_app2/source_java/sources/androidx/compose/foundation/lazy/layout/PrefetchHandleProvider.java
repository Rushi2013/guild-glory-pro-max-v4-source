package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPrefetchState.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;", "", "itemContentFactory", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "subcomposeLayoutState", "Landroidx/compose/ui/layout/SubcomposeLayoutState;", "executor", "Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;Landroidx/compose/ui/layout/SubcomposeLayoutState;Landroidx/compose/foundation/lazy/layout/PrefetchScheduler;)V", "createNestedPrefetchRequest", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "index", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/PrefetchMetrics;", "createNestedPrefetchRequest-VKLhPVY", "(IJLandroidx/compose/foundation/lazy/layout/PrefetchMetrics;)Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "schedulePrefetch", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "schedulePrefetch-VKLhPVY", "(IJLandroidx/compose/foundation/lazy/layout/PrefetchMetrics;)Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "HandleAndRequestImpl", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PrefetchHandleProvider {
    public static final int $stable = 8;
    private final androidx.compose.foundation.lazy.layout.PrefetchScheduler executor;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory itemContentFactory;
    private final androidx.compose.ui.layout.SubcomposeLayoutState subcomposeLayoutState;

    /* compiled from: LazyLayoutPrefetchState.kt */
    @kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\u001a\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\f\u0018\u00010\u0014R\u00060\u0000R\u00020\u0015H\u0002J\b\u0010 \u001a\u00020!H\u0016J\f\u0010\"\u001a\u00020\f*\u00020#H\u0016J\u0014\u0010$\u001a\u00020\f*\u00020#2\u0006\u0010%\u001a\u00020&H\u0002R\u0016\u0010\u0005\u001a\u00020\u0006X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000fR\u0018\u0010\u0013\u001a\f\u0018\u00010\u0014R\u00060\u0000R\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "index", "", "constraints", "Landroidx/compose/ui/unit/Constraints;", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/PrefetchMetrics;", "(Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;IJLandroidx/compose/foundation/lazy/layout/PrefetchMetrics;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "hasResolvedNestedPrefetches", "", "isCanceled", "isComposed", "()Z", "isMeasured", "isUrgent", "isValid", "nestedPrefetchController", "Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController;", "Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider;", "precomposeHandle", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "cancel", "", "markAsUrgent", "performComposition", "performMeasure", "performMeasure-BRTryo0", "(J)V", "resolveNestedPrefetchStates", "toString", "", "execute", "Landroidx/compose/foundation/lazy/layout/PrefetchRequestScope;", "shouldExecute", "average", "", "NestedPrefetchController", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class HandleAndRequestImpl implements androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle, androidx.compose.foundation.lazy.layout.PrefetchRequest {
        private final long constraints;
        private boolean hasResolvedNestedPrefetches;
        private final int index;
        private boolean isCanceled;
        private boolean isMeasured;
        private boolean isUrgent;
        private androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl.NestedPrefetchController nestedPrefetchController;
        private androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle precomposeHandle;
        private final androidx.compose.foundation.lazy.layout.PrefetchMetrics prefetchMetrics;
        final /* synthetic */ androidx.compose.foundation.lazy.layout.PrefetchHandleProvider this$0;

        /* compiled from: LazyLayoutPrefetchState.kt */
        @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\n\u0010\r\u001a\u00020\u000e*\u00020\u000fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00030\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController;", "", "states", "", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "(Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl;Ljava/util/List;)V", "requestIndex", "", "requestsByState", "", "Landroidx/compose/foundation/lazy/layout/PrefetchRequest;", "[Ljava/util/List;", "stateIndex", "executeNestedPrefetches", "", "Landroidx/compose/foundation/lazy/layout/PrefetchRequestScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        private final class NestedPrefetchController {
            private int requestIndex;
            private final java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest>[] requestsByState;
            private int stateIndex;
            private final java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState> states;
            final /* synthetic */ androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl this$0;

            public NestedPrefetchController(androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl r1, java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState> r2) {
                    r0 = this;
                    r0.this$0 = r1
                    r0.<init>()
                    r0.states = r2
                    int r1 = r2.size()
                    java.util.List[] r1 = new java.util.List[r1]
                    r0.requestsByState = r1
                    java.util.Collection r2 = (java.util.Collection) r2
                    boolean r1 = r2.isEmpty()
                    if (r1 != 0) goto L18
                    return
                L18:
                    java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                    java.lang.String r2 = "NestedPrefetchController shouldn't be created with no states"
                    java.lang.String r2 = r2.toString()
                    r1.<init>(r2)
                    throw r1
            }

            public final boolean executeNestedPrefetches(androidx.compose.foundation.lazy.layout.PrefetchRequestScope r8) {
                    r7 = this;
                    int r0 = r7.stateIndex
                    java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState> r1 = r7.states
                    int r1 = r1.size()
                    r2 = 0
                    if (r0 < r1) goto Lc
                    return r2
                Lc:
                    androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl r0 = r7.this$0
                    boolean r0 = androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl.access$isCanceled$p(r0)
                    if (r0 != 0) goto L88
                    java.lang.String r0 = "compose:lazy:prefetch:nested"
                    android.os.Trace.beginSection(r0)
                L19:
                    int r0 = r7.stateIndex     // Catch: java.lang.Throwable -> L83
                    java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState> r1 = r7.states     // Catch: java.lang.Throwable -> L83
                    int r1 = r1.size()     // Catch: java.lang.Throwable -> L83
                    if (r0 >= r1) goto L7d
                    java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest>[] r0 = r7.requestsByState     // Catch: java.lang.Throwable -> L83
                    int r1 = r7.stateIndex     // Catch: java.lang.Throwable -> L83
                    r0 = r0[r1]     // Catch: java.lang.Throwable -> L83
                    r1 = 1
                    if (r0 != 0) goto L4c
                    long r3 = r8.availableTimeNanos()     // Catch: java.lang.Throwable -> L83
                    r5 = 0
                    int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r0 > 0) goto L3a
                    android.os.Trace.endSection()
                    return r1
                L3a:
                    java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest>[] r0 = r7.requestsByState     // Catch: java.lang.Throwable -> L83
                    int r3 = r7.stateIndex     // Catch: java.lang.Throwable -> L83
                    java.util.List<androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState> r4 = r7.states     // Catch: java.lang.Throwable -> L83
                    java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Throwable -> L83
                    androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r4 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState) r4     // Catch: java.lang.Throwable -> L83
                    java.util.List r4 = r4.collectNestedPrefetchRequests$foundation_release()     // Catch: java.lang.Throwable -> L83
                    r0[r3] = r4     // Catch: java.lang.Throwable -> L83
                L4c:
                    java.util.List<androidx.compose.foundation.lazy.layout.PrefetchRequest>[] r0 = r7.requestsByState     // Catch: java.lang.Throwable -> L83
                    int r3 = r7.stateIndex     // Catch: java.lang.Throwable -> L83
                    r0 = r0[r3]     // Catch: java.lang.Throwable -> L83
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L83
                L55:
                    int r3 = r7.requestIndex     // Catch: java.lang.Throwable -> L83
                    int r4 = r0.size()     // Catch: java.lang.Throwable -> L83
                    if (r3 >= r4) goto L75
                    int r3 = r7.requestIndex     // Catch: java.lang.Throwable -> L83
                    java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L83
                    androidx.compose.foundation.lazy.layout.PrefetchRequest r3 = (androidx.compose.foundation.lazy.layout.PrefetchRequest) r3     // Catch: java.lang.Throwable -> L83
                    boolean r3 = r3.execute(r8)     // Catch: java.lang.Throwable -> L83
                    if (r3 == 0) goto L6f
                    android.os.Trace.endSection()
                    return r1
                L6f:
                    int r3 = r7.requestIndex     // Catch: java.lang.Throwable -> L83
                    int r3 = r3 + r1
                    r7.requestIndex = r3     // Catch: java.lang.Throwable -> L83
                    goto L55
                L75:
                    r7.requestIndex = r2     // Catch: java.lang.Throwable -> L83
                    int r0 = r7.stateIndex     // Catch: java.lang.Throwable -> L83
                    int r0 = r0 + r1
                    r7.stateIndex = r0     // Catch: java.lang.Throwable -> L83
                    goto L19
                L7d:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L83
                    android.os.Trace.endSection()
                    return r2
                L83:
                    r8 = move-exception
                    android.os.Trace.endSection()
                    throw r8
                L88:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "Should not execute nested prefetch on canceled request"
                    java.lang.String r0 = r0.toString()
                    r8.<init>(r0)
                    throw r8
            }
        }

        private HandleAndRequestImpl(androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r1, int r2, long r3, androidx.compose.foundation.lazy.layout.PrefetchMetrics r5) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.index = r2
                r0.constraints = r3
                r0.prefetchMetrics = r5
                return
        }

        public /* synthetic */ HandleAndRequestImpl(androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r1, int r2, long r3, androidx.compose.foundation.lazy.layout.PrefetchMetrics r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
                r0 = this;
                r0.<init>(r1, r2, r3, r5)
                return
        }

        public static final /* synthetic */ boolean access$isCanceled$p(androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl r0) {
                boolean r0 = r0.isCanceled
                return r0
        }

        private final boolean isComposed() {
                r1 = this;
                androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r0 = r1.precomposeHandle
                if (r0 == 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                return r0
        }

        private final boolean isValid() {
                r2 = this;
                boolean r0 = r2.isCanceled
                if (r0 != 0) goto L20
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r0 = r2.this$0
                androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r0 = androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.access$getItemContentFactory$p(r0)
                kotlin.jvm.functions.Function0 r0 = r0.getItemProvider()
                java.lang.Object r0 = r0.invoke()
                androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r0
                int r0 = r0.getItemCount()
                int r1 = r2.index
                if (r1 < 0) goto L20
                if (r1 >= r0) goto L20
                r0 = 1
                goto L21
            L20:
                r0 = 0
            L21:
                return r0
        }

        private final void performComposition() {
                r4 = this;
                boolean r0 = r4.isValid()
                if (r0 == 0) goto L4b
                androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r0 = r4.precomposeHandle
                if (r0 != 0) goto L3f
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r0 = r4.this$0
                androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r0 = androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.access$getItemContentFactory$p(r0)
                kotlin.jvm.functions.Function0 r0 = r0.getItemProvider()
                java.lang.Object r0 = r0.invoke()
                androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r0
                int r1 = r4.index
                java.lang.Object r1 = r0.getKey(r1)
                int r2 = r4.index
                java.lang.Object r0 = r0.getContentType(r2)
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r2 = r4.this$0
                androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r2 = androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.access$getItemContentFactory$p(r2)
                int r3 = r4.index
                kotlin.jvm.functions.Function2 r0 = r2.getContent(r3, r1, r0)
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r2 = r4.this$0
                androidx.compose.ui.layout.SubcomposeLayoutState r2 = androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.access$getSubcomposeLayoutState$p(r2)
                androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r0 = r2.precompose(r1, r0)
                r4.precomposeHandle = r0
                return
            L3f:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Request was already composed!"
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L4b:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Callers should check whether the request is still valid before calling performComposition()"
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
        }

        /* renamed from: performMeasure-BRTryo0  reason: not valid java name */
        private final void m867performMeasureBRTryo0(long r4) {
                r3 = this;
                boolean r0 = r3.isCanceled
                if (r0 != 0) goto L35
                boolean r0 = r3.isMeasured
                if (r0 != 0) goto L29
                r0 = 1
                r3.isMeasured = r0
                androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r0 = r3.precomposeHandle
                if (r0 == 0) goto L1d
                int r1 = r0.getPlaceablesCount()
                r2 = 0
            L14:
                if (r2 >= r1) goto L1c
                r0.mo5201premeasure0kLqBqw(r2, r4)
                int r2 = r2 + 1
                goto L14
            L1c:
                return
            L1d:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "performComposition() must be called before performMeasure()"
                java.lang.String r5 = r5.toString()
                r4.<init>(r5)
                throw r4
            L29:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "Request was already measured!"
                java.lang.String r5 = r5.toString()
                r4.<init>(r5)
                throw r4
            L35:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "Callers should check whether the request is still valid before calling performMeasure()"
                java.lang.String r5 = r5.toString()
                r4.<init>(r5)
                throw r4
        }

        private final androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.HandleAndRequestImpl.NestedPrefetchController resolveNestedPrefetchStates() {
                r4 = this;
                androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r0 = r4.precomposeHandle
                if (r0 == 0) goto L23
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$resolveNestedPrefetchStates$1 r2 = new androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$resolveNestedPrefetchStates$1
                r2.<init>(r1)
                kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
                java.lang.String r3 = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"
                r0.traverseDescendants(r3, r2)
                T r0 = r1.element
                java.util.List r0 = (java.util.List) r0
                if (r0 == 0) goto L21
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController r1 = new androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController
                r1.<init>(r4, r0)
                goto L22
            L21:
                r1 = 0
            L22:
                return r1
            L23:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Should precompose before resolving nested prefetch states"
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
        }

        private final boolean shouldExecute(androidx.compose.foundation.lazy.layout.PrefetchRequestScope r5, long r6) {
                r4 = this;
                long r0 = r5.availableTimeNanos()
                boolean r5 = r4.isUrgent
                if (r5 == 0) goto Le
                r2 = 0
                int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r5 > 0) goto L12
            Le:
                int r5 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r5 >= 0) goto L14
            L12:
                r5 = 1
                goto L15
            L14:
                r5 = 0
            L15:
                return r5
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public void cancel() {
                r1 = this;
                boolean r0 = r1.isCanceled
                if (r0 != 0) goto L11
                r0 = 1
                r1.isCanceled = r0
                androidx.compose.ui.layout.SubcomposeLayoutState$PrecomposedSlotHandle r0 = r1.precomposeHandle
                if (r0 == 0) goto Le
                r0.dispose()
            Le:
                r0 = 0
                r1.precomposeHandle = r0
            L11:
                return
        }

        @Override // androidx.compose.foundation.lazy.layout.PrefetchRequest
        public boolean execute(androidx.compose.foundation.lazy.layout.PrefetchRequestScope r12) {
                r11 = this;
                boolean r0 = r11.isValid()
                r1 = 0
                if (r0 != 0) goto L8
                return r1
            L8:
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r0 = r11.this$0
                androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r0 = androidx.compose.foundation.lazy.layout.PrefetchHandleProvider.access$getItemContentFactory$p(r0)
                kotlin.jvm.functions.Function0 r0 = r0.getItemProvider()
                java.lang.Object r0 = r0.invoke()
                androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r0 = (androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider) r0
                int r2 = r11.index
                java.lang.Object r0 = r0.getContentType(r2)
                boolean r2 = r11.isComposed()
                r3 = 0
                r5 = 1
                if (r2 != 0) goto L8b
                if (r0 == 0) goto L40
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r2 = r11.prefetchMetrics
                androidx.collection.MutableObjectLongMap r2 = r2.getAverageCompositionTimeNanosByContentType()
                boolean r2 = r2.contains(r0)
                if (r2 == 0) goto L40
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r2 = r11.prefetchMetrics
                androidx.collection.MutableObjectLongMap r2 = r2.getAverageCompositionTimeNanosByContentType()
                long r6 = r2.get(r0)
                goto L46
            L40:
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r2 = r11.prefetchMetrics
                long r6 = r2.getAverageCompositionTimeNanos()
            L46:
                boolean r2 = r11.shouldExecute(r12, r6)
                if (r2 == 0) goto L8a
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r2 = r11.prefetchMetrics
                long r6 = java.lang.System.nanoTime()
                java.lang.String r8 = "compose:lazy:prefetch:compose"
                android.os.Trace.beginSection(r8)
                r11.performComposition()     // Catch: java.lang.Throwable -> L85
                kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L85
                android.os.Trace.endSection()
                long r8 = java.lang.System.nanoTime()
                long r8 = r8 - r6
                if (r0 == 0) goto L79
                androidx.collection.MutableObjectLongMap r6 = r2.getAverageCompositionTimeNanosByContentType()
                long r6 = r6.getOrDefault(r0, r3)
                long r6 = androidx.compose.foundation.lazy.layout.PrefetchMetrics.access$calculateAverageTime(r2, r8, r6)
                androidx.collection.MutableObjectLongMap r10 = r2.getAverageCompositionTimeNanosByContentType()
                r10.set(r0, r6)
            L79:
                long r6 = r2.getAverageCompositionTimeNanos()
                long r6 = androidx.compose.foundation.lazy.layout.PrefetchMetrics.access$calculateAverageTime(r2, r8, r6)
                androidx.compose.foundation.lazy.layout.PrefetchMetrics.access$setAverageCompositionTimeNanos$p(r2, r6)
                goto L8b
            L85:
                r12 = move-exception
                android.os.Trace.endSection()
                throw r12
            L8a:
                return r5
            L8b:
                boolean r2 = r11.isUrgent
                if (r2 != 0) goto Lc1
                boolean r2 = r11.hasResolvedNestedPrefetches
                if (r2 != 0) goto Lb4
                long r6 = r12.availableTimeNanos()
                int r2 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r2 <= 0) goto Lb3
                java.lang.String r2 = "compose:lazy:prefetch:resolve-nested"
                android.os.Trace.beginSection(r2)
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController r2 = r11.resolveNestedPrefetchStates()     // Catch: java.lang.Throwable -> Lae
                r11.nestedPrefetchController = r2     // Catch: java.lang.Throwable -> Lae
                r11.hasResolvedNestedPrefetches = r5     // Catch: java.lang.Throwable -> Lae
                kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lae
                android.os.Trace.endSection()
                goto Lb4
            Lae:
                r12 = move-exception
                android.os.Trace.endSection()
                throw r12
            Lb3:
                return r5
            Lb4:
                androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController r2 = r11.nestedPrefetchController
                if (r2 == 0) goto Lbd
                boolean r2 = r2.executeNestedPrefetches(r12)
                goto Lbe
            Lbd:
                r2 = r1
            Lbe:
                if (r2 == 0) goto Lc1
                return r5
            Lc1:
                boolean r2 = r11.isMeasured
                if (r2 != 0) goto L133
                long r6 = r11.constraints
                boolean r2 = androidx.compose.ui.unit.Constraints.m6256isZeroimpl(r6)
                if (r2 != 0) goto L133
                if (r0 == 0) goto Le6
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r2 = r11.prefetchMetrics
                androidx.collection.MutableObjectLongMap r2 = r2.getAverageMeasureTimeNanosByContentType()
                boolean r2 = r2.contains(r0)
                if (r2 == 0) goto Le6
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r2 = r11.prefetchMetrics
                androidx.collection.MutableObjectLongMap r2 = r2.getAverageMeasureTimeNanosByContentType()
                long r6 = r2.get(r0)
                goto Lec
            Le6:
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r2 = r11.prefetchMetrics
                long r6 = r2.getAverageMeasureTimeNanos()
            Lec:
                boolean r12 = r11.shouldExecute(r12, r6)
                if (r12 == 0) goto L132
                androidx.compose.foundation.lazy.layout.PrefetchMetrics r12 = r11.prefetchMetrics
                long r5 = java.lang.System.nanoTime()
                java.lang.String r2 = "compose:lazy:prefetch:measure"
                android.os.Trace.beginSection(r2)
                long r7 = r11.constraints     // Catch: java.lang.Throwable -> L12d
                r11.m867performMeasureBRTryo0(r7)     // Catch: java.lang.Throwable -> L12d
                kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L12d
                android.os.Trace.endSection()
                long r7 = java.lang.System.nanoTime()
                long r7 = r7 - r5
                if (r0 == 0) goto L121
                androidx.collection.MutableObjectLongMap r2 = r12.getAverageMeasureTimeNanosByContentType()
                long r2 = r2.getOrDefault(r0, r3)
                long r2 = androidx.compose.foundation.lazy.layout.PrefetchMetrics.access$calculateAverageTime(r12, r7, r2)
                androidx.collection.MutableObjectLongMap r4 = r12.getAverageMeasureTimeNanosByContentType()
                r4.set(r0, r2)
            L121:
                long r2 = r12.getAverageMeasureTimeNanos()
                long r2 = androidx.compose.foundation.lazy.layout.PrefetchMetrics.access$calculateAverageTime(r12, r7, r2)
                androidx.compose.foundation.lazy.layout.PrefetchMetrics.access$setAverageMeasureTimeNanos$p(r12, r2)
                goto L133
            L12d:
                r12 = move-exception
                android.os.Trace.endSection()
                throw r12
            L132:
                return r5
            L133:
                return r1
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public void markAsUrgent() {
                r1 = this;
                r0 = 1
                r1.isUrgent = r0
                return
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HandleAndRequestImpl { index = "
                r0.<init>(r1)
                int r1 = r3.index
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", constraints = "
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.constraints
                java.lang.String r1 = androidx.compose.ui.unit.Constraints.m6257toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isComposed = "
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r3.isComposed()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isMeasured = "
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r3.isMeasured
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isCanceled = "
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r3.isCanceled
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = " }"
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    public PrefetchHandleProvider(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r1, androidx.compose.ui.layout.SubcomposeLayoutState r2, androidx.compose.foundation.lazy.layout.PrefetchScheduler r3) {
            r0 = this;
            r0.<init>()
            r0.itemContentFactory = r1
            r0.subcomposeLayoutState = r2
            r0.executor = r3
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory access$getItemContentFactory$p(androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r0) {
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r0 = r0.itemContentFactory
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.layout.SubcomposeLayoutState access$getSubcomposeLayoutState$p(androidx.compose.foundation.lazy.layout.PrefetchHandleProvider r0) {
            androidx.compose.ui.layout.SubcomposeLayoutState r0 = r0.subcomposeLayoutState
            return r0
    }

    /* renamed from: createNestedPrefetchRequest-VKLhPVY  reason: not valid java name */
    public final androidx.compose.foundation.lazy.layout.PrefetchRequest m865createNestedPrefetchRequestVKLhPVY(int r9, long r10, androidx.compose.foundation.lazy.layout.PrefetchMetrics r12) {
            r8 = this;
            androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl r7 = new androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r5, r6)
            androidx.compose.foundation.lazy.layout.PrefetchRequest r7 = (androidx.compose.foundation.lazy.layout.PrefetchRequest) r7
            return r7
    }

    /* renamed from: schedulePrefetch-VKLhPVY  reason: not valid java name */
    public final androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle m866schedulePrefetchVKLhPVY(int r9, long r10, androidx.compose.foundation.lazy.layout.PrefetchMetrics r12) {
            r8 = this;
            androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl r7 = new androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r5, r6)
            androidx.compose.foundation.lazy.layout.PrefetchScheduler r9 = r8.executor
            r10 = r7
            androidx.compose.foundation.lazy.layout.PrefetchRequest r10 = (androidx.compose.foundation.lazy.layout.PrefetchRequest) r10
            r9.schedulePrefetch(r10)
            androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState$PrefetchHandle r7 = (androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle) r7
            return r7
    }
}
