package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutPrefetchState.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J&\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017H\u0080\b¢\u0006\u0002\b\u0018J&\u0010\u0019\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u0017H\u0080\b¢\u0006\u0002\b\u001bR\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/lazy/layout/PrefetchMetrics;", "", "()V", "<set-?>", "", "averageCompositionTimeNanos", "getAverageCompositionTimeNanos", "()J", "averageCompositionTimeNanosByContentType", "Landroidx/collection/MutableObjectLongMap;", "getAverageCompositionTimeNanosByContentType", "()Landroidx/collection/MutableObjectLongMap;", "averageMeasureTimeNanos", "getAverageMeasureTimeNanos", "averageMeasureTimeNanosByContentType", "getAverageMeasureTimeNanosByContentType", "calculateAverageTime", "new", "current", "recordCompositionTiming", "", "contentType", "doComposition", "Lkotlin/Function0;", "recordCompositionTiming$foundation_release", "recordMeasureTiming", "doMeasure", "recordMeasureTiming$foundation_release", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PrefetchMetrics {
    public static final int $stable = 8;
    private long averageCompositionTimeNanos;
    private final androidx.collection.MutableObjectLongMap<java.lang.Object> averageCompositionTimeNanosByContentType;
    private long averageMeasureTimeNanos;
    private final androidx.collection.MutableObjectLongMap<java.lang.Object> averageMeasureTimeNanosByContentType;

    static {
            return
    }

    public PrefetchMetrics() {
            r1 = this;
            r1.<init>()
            androidx.collection.MutableObjectLongMap r0 = androidx.collection.ObjectLongMapKt.mutableObjectLongMapOf()
            r1.averageCompositionTimeNanosByContentType = r0
            androidx.collection.MutableObjectLongMap r0 = androidx.collection.ObjectLongMapKt.mutableObjectLongMapOf()
            r1.averageMeasureTimeNanosByContentType = r0
            return
    }

    public static final /* synthetic */ long access$calculateAverageTime(androidx.compose.foundation.lazy.layout.PrefetchMetrics r0, long r1, long r3) {
            long r0 = r0.calculateAverageTime(r1, r3)
            return r0
    }

    public static final /* synthetic */ void access$setAverageCompositionTimeNanos$p(androidx.compose.foundation.lazy.layout.PrefetchMetrics r0, long r1) {
            r0.averageCompositionTimeNanos = r1
            return
    }

    public static final /* synthetic */ void access$setAverageMeasureTimeNanos$p(androidx.compose.foundation.lazy.layout.PrefetchMetrics r0, long r1) {
            r0.averageMeasureTimeNanos = r1
            return
    }

    private final long calculateAverageTime(long r5, long r7) {
            r4 = this;
            r0 = 0
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            goto Lf
        L7:
            r0 = 4
            long r0 = (long) r0
            long r7 = r7 / r0
            r2 = 3
            long r2 = (long) r2
            long r7 = r7 * r2
            long r5 = r5 / r0
            long r5 = r5 + r7
        Lf:
            return r5
    }

    public final long getAverageCompositionTimeNanos() {
            r2 = this;
            long r0 = r2.averageCompositionTimeNanos
            return r0
    }

    public final androidx.collection.MutableObjectLongMap<java.lang.Object> getAverageCompositionTimeNanosByContentType() {
            r1 = this;
            androidx.collection.MutableObjectLongMap<java.lang.Object> r0 = r1.averageCompositionTimeNanosByContentType
            return r0
    }

    public final long getAverageMeasureTimeNanos() {
            r2 = this;
            long r0 = r2.averageMeasureTimeNanos
            return r0
    }

    public final androidx.collection.MutableObjectLongMap<java.lang.Object> getAverageMeasureTimeNanosByContentType() {
            r1 = this;
            androidx.collection.MutableObjectLongMap<java.lang.Object> r0 = r1.averageMeasureTimeNanosByContentType
            return r0
    }

    public final void recordCompositionTiming$foundation_release(java.lang.Object r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r4 = this;
            long r0 = java.lang.System.nanoTime()
            r6.invoke()
            long r2 = java.lang.System.nanoTime()
            long r2 = r2 - r0
            if (r5 == 0) goto L23
            androidx.collection.MutableObjectLongMap r6 = r4.getAverageCompositionTimeNanosByContentType()
            r0 = 0
            long r0 = r6.getOrDefault(r5, r0)
            long r0 = access$calculateAverageTime(r4, r2, r0)
            androidx.collection.MutableObjectLongMap r6 = r4.getAverageCompositionTimeNanosByContentType()
            r6.set(r5, r0)
        L23:
            long r5 = r4.getAverageCompositionTimeNanos()
            long r5 = access$calculateAverageTime(r4, r2, r5)
            access$setAverageCompositionTimeNanos$p(r4, r5)
            return
    }

    public final void recordMeasureTiming$foundation_release(java.lang.Object r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
            r4 = this;
            long r0 = java.lang.System.nanoTime()
            r6.invoke()
            long r2 = java.lang.System.nanoTime()
            long r2 = r2 - r0
            if (r5 == 0) goto L23
            androidx.collection.MutableObjectLongMap r6 = r4.getAverageMeasureTimeNanosByContentType()
            r0 = 0
            long r0 = r6.getOrDefault(r5, r0)
            long r0 = access$calculateAverageTime(r4, r2, r0)
            androidx.collection.MutableObjectLongMap r6 = r4.getAverageMeasureTimeNanosByContentType()
            r6.set(r5, r0)
        L23:
            long r5 = r4.getAverageMeasureTimeNanos()
            long r5 = access$calculateAverageTime(r4, r2, r5)
            access$setAverageMeasureTimeNanos$p(r4, r5)
            return
    }
}
