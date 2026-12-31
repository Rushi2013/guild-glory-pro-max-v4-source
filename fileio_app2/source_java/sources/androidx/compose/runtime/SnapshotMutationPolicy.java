package androidx.compose.runtime;
/* compiled from: SnapshotMutationPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0007J'\u0010\b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/SnapshotMutationPolicy;", "T", "", "equivalent", "", "a", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "merge", "previous", "current", "applied", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface SnapshotMutationPolicy<T> {

    /* compiled from: SnapshotMutationPolicy.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static <T> T merge(androidx.compose.runtime.SnapshotMutationPolicy<T> r0, T r1, T r2, T r3) {
                java.lang.Object r0 = androidx.compose.runtime.SnapshotMutationPolicy.access$merge$jd(r0, r1, r2, r3)
                return r0
        }
    }

    static /* synthetic */ java.lang.Object access$merge$jd(androidx.compose.runtime.SnapshotMutationPolicy r0, java.lang.Object r1, java.lang.Object r2, java.lang.Object r3) {
            java.lang.Object r0 = super.merge(r1, r2, r3)
            return r0
    }

    boolean equivalent(T r1, T r2);

    default T merge(T r1, T r2, T r3) {
            r0 = this;
            r1 = 0
            return r1
    }
}
