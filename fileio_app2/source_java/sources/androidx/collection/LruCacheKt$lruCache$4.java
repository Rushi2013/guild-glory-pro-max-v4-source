package androidx.collection;
/* JADX INFO: Add missing generic type declarations: [V, K] */
/* compiled from: LruCache.kt */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u0017\u0010\u0002\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0004J/\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\t\u001a\u00028\u00012\b\u0010\n\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0002\u0010\u000bJ\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u0001H\u0014¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"androidx/collection/LruCacheKt$lruCache$4", "Landroidx/collection/LruCache;", "create", "key", "(Ljava/lang/Object;)Ljava/lang/Object;", "entryRemoved", "", "evicted", "", "oldValue", "newValue", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "sizeOf", "", "value", "(Ljava/lang/Object;Ljava/lang/Object;)I", "collection"}, k = 1, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LruCacheKt$lruCache$4<K, V> extends androidx.collection.LruCache<K, V> {
    final /* synthetic */ kotlin.jvm.functions.Function1<K, V> $create;
    final /* synthetic */ kotlin.jvm.functions.Function4<java.lang.Boolean, K, V, V, kotlin.Unit> $onEntryRemoved;
    final /* synthetic */ kotlin.jvm.functions.Function2<K, V, java.lang.Integer> $sizeOf;

    public LruCacheKt$lruCache$4(int r1, kotlin.jvm.functions.Function2<? super K, ? super V, java.lang.Integer> r2, kotlin.jvm.functions.Function1<? super K, ? extends V> r3, kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super K, ? super V, ? super V, kotlin.Unit> r4) {
            r0 = this;
            r0.$sizeOf = r2
            r0.$create = r3
            r0.$onEntryRemoved = r4
            r0.<init>(r1)
            return
    }

    @Override // androidx.collection.LruCache
    protected V create(K r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.jvm.functions.Function1<K, V> r0 = r1.$create
            java.lang.Object r2 = r0.invoke(r2)
            return r2
    }

    @Override // androidx.collection.LruCache
    protected void entryRemoved(boolean r2, K r3, V r4, V r5) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "oldValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.jvm.functions.Function4<java.lang.Boolean, K, V, V, kotlin.Unit> r0 = r1.$onEntryRemoved
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.invoke(r2, r3, r4, r5)
            return
    }

    @Override // androidx.collection.LruCache
    protected int sizeOf(K r2, V r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.jvm.functions.Function2<K, V, java.lang.Integer> r0 = r1.$sizeOf
            java.lang.Object r2 = r0.invoke(r2, r3)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            return r2
    }
}
