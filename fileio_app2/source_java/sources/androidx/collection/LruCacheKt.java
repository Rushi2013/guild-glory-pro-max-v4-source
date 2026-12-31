package androidx.collection;
/* compiled from: LruCache.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u001aû\u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00050\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0006\"\b\b\u0001\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b28\b\u0006\u0010\t\u001a2\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u0011H\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b0\n2%\b\u0006\u0010\u000f\u001a\u001f\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u0001H\u00050\u00102d\b\u0006\u0010\u0011\u001a^\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u0011H\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0015\u0012\u0015\u0012\u0013\u0018\u0001H\u0005¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\u0012H\u0086\bø\u0001\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, d2 = {"MAX_SIZE", "", "lruCache", "Landroidx/collection/LruCache;", "K", "V", "", "maxSize", "", "sizeOf", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "key", "value", "create", "Lkotlin/Function1;", "onEntryRemoved", "Lkotlin/Function4;", "", "evicted", "oldValue", "newValue", "", "collection"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LruCacheKt {
    private static final long MAX_SIZE = 2147483647L;

    public static final <K, V> androidx.collection.LruCache<K, V> lruCache(int r1, kotlin.jvm.functions.Function2<? super K, ? super V, java.lang.Integer> r2, kotlin.jvm.functions.Function1<? super K, ? extends V> r3, kotlin.jvm.functions.Function4<? super java.lang.Boolean, ? super K, ? super V, ? super V, kotlin.Unit> r4) {
            java.lang.String r0 = "sizeOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "create"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "onEntryRemoved"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.collection.LruCacheKt$lruCache$4 r0 = new androidx.collection.LruCacheKt$lruCache$4
            r0.<init>(r1, r2, r3, r4)
            androidx.collection.LruCache r0 = (androidx.collection.LruCache) r0
            return r0
    }

    public static /* synthetic */ androidx.collection.LruCache lruCache$default(int r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function4 r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L8
            androidx.collection.LruCacheKt$lruCache$1 r1 = androidx.collection.LruCacheKt$lruCache$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
        L8:
            r5 = r4 & 4
            if (r5 == 0) goto L10
            androidx.collection.LruCacheKt$lruCache$2 r2 = androidx.collection.LruCacheKt$lruCache$2.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
        L10:
            r4 = r4 & 8
            if (r4 == 0) goto L18
            androidx.collection.LruCacheKt$lruCache$3 r3 = androidx.collection.LruCacheKt$lruCache$3.INSTANCE
            kotlin.jvm.functions.Function4 r3 = (kotlin.jvm.functions.Function4) r3
        L18:
            java.lang.String r4 = "sizeOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r4)
            java.lang.String r4 = "create"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r4)
            java.lang.String r4 = "onEntryRemoved"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r4)
            androidx.collection.LruCacheKt$lruCache$4 r4 = new androidx.collection.LruCacheKt$lruCache$4
            r4.<init>(r0, r1, r2, r3)
            androidx.collection.LruCache r4 = (androidx.collection.LruCache) r4
            return r4
    }
}
