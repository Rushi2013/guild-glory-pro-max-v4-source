package androidx.compose.runtime;
/* compiled from: SnapshotMutationPolicy.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\u001a\u0012\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\u001a\u0012\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002¨\u0006\u0005"}, d2 = {"neverEqualPolicy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "T", "referentialEqualityPolicy", "structuralEqualityPolicy", "runtime_release"}, k = 5, mv = {1, 8, 0}, xi = 48, xs = "androidx/compose/runtime/SnapshotStateKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final /* synthetic */ class SnapshotStateKt__SnapshotMutationPolicyKt {
    public static final <T> androidx.compose.runtime.SnapshotMutationPolicy<T> neverEqualPolicy() {
            androidx.compose.runtime.NeverEqualPolicy r0 = androidx.compose.runtime.NeverEqualPolicy.INSTANCE
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.SnapshotMutationPolicy r0 = (androidx.compose.runtime.SnapshotMutationPolicy) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.SnapshotMutationPolicy<T> referentialEqualityPolicy() {
            androidx.compose.runtime.ReferentialEqualityPolicy r0 = androidx.compose.runtime.ReferentialEqualityPolicy.INSTANCE
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.referentialEqualityPolicy>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.SnapshotMutationPolicy r0 = (androidx.compose.runtime.SnapshotMutationPolicy) r0
            return r0
    }

    public static final <T> androidx.compose.runtime.SnapshotMutationPolicy<T> structuralEqualityPolicy() {
            androidx.compose.runtime.StructuralEqualityPolicy r0 = androidx.compose.runtime.StructuralEqualityPolicy.INSTANCE
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.runtime.SnapshotMutationPolicy r0 = (androidx.compose.runtime.SnapshotMutationPolicy) r0
            return r0
    }
}
