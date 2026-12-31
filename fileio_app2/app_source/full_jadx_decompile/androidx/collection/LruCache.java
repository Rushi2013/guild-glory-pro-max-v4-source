package androidx.collection;
/* compiled from: LruCache.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010%\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0002B\u000f\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0011\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0007\u001a\u00020\u0005J/\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00028\u00012\b\u0010\u0019\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0002\u0010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0015J\u0006\u0010\b\u001a\u00020\u0005J\u0018\u0010\u001c\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u0010\u0013J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u000e\u001a\u00020\u0005J\u001d\u0010\u001d\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001¢\u0006\u0002\u0010\u001fJ\u0006\u0010\u000f\u001a\u00020\u0005J\u0015\u0010 \u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0002\u0010\u0013J\u0012\u0010!\u001a\u00020\u00152\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0016J\u001d\u0010\"\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010#J\u0006\u0010\u0010\u001a\u00020\u0005J\u001d\u0010$\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u0001H\u0014¢\u0006\u0002\u0010#J\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010&J\b\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Landroidx/collection/LruCache;", "K", "", "V", "maxSize", "", "(I)V", "createCount", "evictionCount", "hitCount", "lock", "Landroidx/collection/internal/Lock;", "map", "Landroidx/collection/internal/LruHashMap;", "missCount", "putCount", "size", "create", "key", "(Ljava/lang/Object;)Ljava/lang/Object;", "entryRemoved", "", "evicted", "", "oldValue", "newValue", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "evictAll", "get", "put", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "resize", "safeSizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "sizeOf", "snapshot", "", "toString", "", "trimToSize", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class LruCache<K, V> {
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final androidx.collection.internal.Lock lock;
    private final androidx.collection.internal.LruHashMap<K, V> map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public LruCache(int r3) {
            r2 = this;
            r2.<init>()
            r2.maxSize = r3
            r0 = 0
            if (r3 <= 0) goto La
            r3 = 1
            goto Lb
        La:
            r3 = r0
        Lb:
            if (r3 != 0) goto L12
            java.lang.String r3 = "maxSize <= 0"
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r3)
        L12:
            androidx.collection.internal.LruHashMap r3 = new androidx.collection.internal.LruHashMap
            r1 = 1061158912(0x3f400000, float:0.75)
            r3.<init>(r0, r1)
            r2.map = r3
            androidx.collection.internal.Lock r3 = new androidx.collection.internal.Lock
            r3.<init>()
            r2.lock = r3
            return
    }

    private final int safeSizeOf(K r4, V r5) {
            r3 = this;
            int r0 = r3.sizeOf(r4, r5)
            if (r0 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            if (r1 != 0) goto L27
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Negative size: "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            r1 = 61
            java.lang.StringBuilder r4 = r4.append(r1)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalStateException(r4)
        L27:
            return r0
    }

    protected V create(K r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r2 = 0
            return r2
    }

    public final int createCount() {
            r2 = this;
            androidx.collection.internal.Lock r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.createCount     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    protected void entryRemoved(boolean r1, K r2, V r3, V r4) {
            r0 = this;
            java.lang.String r1 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.lang.String r1 = "oldValue"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
            return
    }

    public final void evictAll() {
            r1 = this;
            r0 = -1
            r1.trimToSize(r0)
            return
    }

    public final int evictionCount() {
            r2 = this;
            androidx.collection.internal.Lock r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.evictionCount     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final V get(K r6) {
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            androidx.collection.internal.Lock r0 = r5.lock
            monitor-enter(r0)
            androidx.collection.internal.LruHashMap<K, V> r1 = r5.map     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L5b
            if (r1 == 0) goto L18
            int r6 = r5.hitCount     // Catch: java.lang.Throwable -> L5b
            int r6 = r6 + 1
            r5.hitCount = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r0)
            return r1
        L18:
            int r1 = r5.missCount     // Catch: java.lang.Throwable -> L5b
            int r1 = r1 + 1
            r5.missCount = r1     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r0)
            java.lang.Object r0 = r5.create(r6)
            if (r0 != 0) goto L27
            r6 = 0
            return r6
        L27:
            androidx.collection.internal.Lock r1 = r5.lock
            monitor-enter(r1)
            int r2 = r5.createCount     // Catch: java.lang.Throwable -> L58
            int r2 = r2 + 1
            r5.createCount = r2     // Catch: java.lang.Throwable -> L58
            androidx.collection.internal.LruHashMap<K, V> r2 = r5.map     // Catch: java.lang.Throwable -> L58
            java.lang.Object r2 = r2.put(r6, r0)     // Catch: java.lang.Throwable -> L58
            if (r2 == 0) goto L3e
            androidx.collection.internal.LruHashMap<K, V> r3 = r5.map     // Catch: java.lang.Throwable -> L58
            r3.put(r6, r2)     // Catch: java.lang.Throwable -> L58
            goto L49
        L3e:
            int r3 = r5.size     // Catch: java.lang.Throwable -> L58
            int r4 = r5.safeSizeOf(r6, r0)     // Catch: java.lang.Throwable -> L58
            int r3 = r3 + r4
            r5.size = r3     // Catch: java.lang.Throwable -> L58
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L58
        L49:
            monitor-exit(r1)
            if (r2 == 0) goto L52
            r1 = 0
            r5.entryRemoved(r1, r6, r0, r2)
            r0 = r2
            goto L57
        L52:
            int r6 = r5.maxSize
            r5.trimToSize(r6)
        L57:
            return r0
        L58:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        L5b:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    public final int hitCount() {
            r2 = this;
            androidx.collection.internal.Lock r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.hitCount     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final int maxSize() {
            r2 = this;
            androidx.collection.internal.Lock r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.maxSize     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final int missCount() {
            r2 = this;
            androidx.collection.internal.Lock r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.missCount     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final V put(K r5, V r6) {
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            androidx.collection.internal.Lock r0 = r4.lock
            monitor-enter(r0)
            int r1 = r4.putCount     // Catch: java.lang.Throwable -> L3d
            int r1 = r1 + 1
            r4.putCount = r1     // Catch: java.lang.Throwable -> L3d
            int r1 = r4.size     // Catch: java.lang.Throwable -> L3d
            int r2 = r4.safeSizeOf(r5, r6)     // Catch: java.lang.Throwable -> L3d
            int r1 = r1 + r2
            r4.size = r1     // Catch: java.lang.Throwable -> L3d
            androidx.collection.internal.LruHashMap<K, V> r1 = r4.map     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r1 = r1.put(r5, r6)     // Catch: java.lang.Throwable -> L3d
            if (r1 == 0) goto L2e
            int r2 = r4.size     // Catch: java.lang.Throwable -> L3d
            int r3 = r4.safeSizeOf(r5, r1)     // Catch: java.lang.Throwable -> L3d
            int r2 = r2 - r3
            r4.size = r2     // Catch: java.lang.Throwable -> L3d
        L2e:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r0)
            if (r1 == 0) goto L37
            r0 = 0
            r4.entryRemoved(r0, r5, r1, r6)
        L37:
            int r5 = r4.maxSize
            r4.trimToSize(r5)
            return r1
        L3d:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }

    public final int putCount() {
            r2 = this;
            androidx.collection.internal.Lock r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.putCount     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final V remove(K r5) {
            r4 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            androidx.collection.internal.Lock r0 = r4.lock
            monitor-enter(r0)
            androidx.collection.internal.LruHashMap<K, V> r1 = r4.map     // Catch: java.lang.Throwable -> L24
            java.lang.Object r1 = r1.remove(r5)     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L19
            int r2 = r4.size     // Catch: java.lang.Throwable -> L24
            int r3 = r4.safeSizeOf(r5, r1)     // Catch: java.lang.Throwable -> L24
            int r2 = r2 - r3
            r4.size = r2     // Catch: java.lang.Throwable -> L24
        L19:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)
            if (r1 == 0) goto L23
            r0 = 0
            r2 = 0
            r4.entryRemoved(r0, r5, r1, r2)
        L23:
            return r1
        L24:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }

    public void resize(int r3) {
            r2 = this;
            if (r3 <= 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            if (r0 != 0) goto Lc
            java.lang.String r0 = "maxSize <= 0"
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalArgumentException(r0)
        Lc:
            androidx.collection.internal.Lock r0 = r2.lock
            monitor-enter(r0)
            r2.maxSize = r3     // Catch: java.lang.Throwable -> L18
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)
            r2.trimToSize(r3)
            return
        L18:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    public final int size() {
            r2 = this;
            androidx.collection.internal.Lock r0 = r2.lock
            monitor-enter(r0)
            int r1 = r2.size     // Catch: java.lang.Throwable -> L7
            monitor-exit(r0)
            return r1
        L7:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    protected int sizeOf(K r2, V r3) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r2 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            r2 = 1
            return r2
    }

    public final java.util.Map<K, V> snapshot() {
            r6 = this;
            androidx.collection.internal.Lock r0 = r6.lock
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L3d
            androidx.collection.internal.LruHashMap<K, V> r2 = r6.map     // Catch: java.lang.Throwable -> L3d
            java.util.Set r2 = r2.getEntries()     // Catch: java.lang.Throwable -> L3d
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L3d
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L3d
            androidx.collection.internal.LruHashMap<K, V> r2 = r6.map     // Catch: java.lang.Throwable -> L3d
            java.util.Set r2 = r2.getEntries()     // Catch: java.lang.Throwable -> L3d
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Throwable -> L3d
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L3d
        L1e:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L3d
            if (r3 == 0) goto L39
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L3d
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r4 = r3.getKey()     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L3d
            r5 = r1
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L3d
            r5.put(r4, r3)     // Catch: java.lang.Throwable -> L3d
            goto L1e
        L39:
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r0)
            return r1
        L3d:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = "LruCache[maxSize="
            androidx.collection.internal.Lock r1 = r4.lock
            monitor-enter(r1)
            int r2 = r4.hitCount     // Catch: java.lang.Throwable -> L4a
            int r3 = r4.missCount     // Catch: java.lang.Throwable -> L4a
            int r3 = r3 + r2
            if (r3 == 0) goto L10
            int r2 = r2 * 100
            int r2 = r2 / r3
            goto L11
        L10:
            r2 = 0
        L11:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L4a
            int r0 = r4.maxSize     // Catch: java.lang.Throwable -> L4a
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r3 = ",hits="
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Throwable -> L4a
            int r3 = r4.hitCount     // Catch: java.lang.Throwable -> L4a
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r3 = ",misses="
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Throwable -> L4a
            int r3 = r4.missCount     // Catch: java.lang.Throwable -> L4a
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r3 = ",hitRate="
            java.lang.StringBuilder r0 = r0.append(r3)     // Catch: java.lang.Throwable -> L4a
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r2 = "%]"
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r1)
            return r0
        L4a:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }

    public void trimToSize(int r7) {
            r6 = this;
        L0:
            androidx.collection.internal.Lock r0 = r6.lock
            monitor-enter(r0)
            int r1 = r6.size     // Catch: java.lang.Throwable -> L60
            r2 = 1
            if (r1 < 0) goto L16
            androidx.collection.internal.LruHashMap<K, V> r1 = r6.map     // Catch: java.lang.Throwable -> L60
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L14
            int r1 = r6.size     // Catch: java.lang.Throwable -> L60
            if (r1 != 0) goto L16
        L14:
            r1 = r2
            goto L17
        L16:
            r1 = 0
        L17:
            if (r1 != 0) goto L1e
            java.lang.String r1 = "LruCache.sizeOf() is reporting inconsistent results!"
            androidx.collection.internal.RuntimeHelpersKt.throwIllegalStateException(r1)     // Catch: java.lang.Throwable -> L60
        L1e:
            int r1 = r6.size     // Catch: java.lang.Throwable -> L60
            if (r1 <= r7) goto L5e
            androidx.collection.internal.LruHashMap<K, V> r1 = r6.map     // Catch: java.lang.Throwable -> L60
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L60
            if (r1 == 0) goto L2b
            goto L5e
        L2b:
            androidx.collection.internal.LruHashMap<K, V> r1 = r6.map     // Catch: java.lang.Throwable -> L60
            java.util.Set r1 = r1.getEntries()     // Catch: java.lang.Throwable -> L60
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)     // Catch: java.lang.Throwable -> L60
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L60
            if (r1 != 0) goto L3d
            monitor-exit(r0)
            return
        L3d:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L60
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L60
            androidx.collection.internal.LruHashMap<K, V> r4 = r6.map     // Catch: java.lang.Throwable -> L60
            r4.remove(r3)     // Catch: java.lang.Throwable -> L60
            int r4 = r6.size     // Catch: java.lang.Throwable -> L60
            int r5 = r6.safeSizeOf(r3, r1)     // Catch: java.lang.Throwable -> L60
            int r4 = r4 - r5
            r6.size = r4     // Catch: java.lang.Throwable -> L60
            int r4 = r6.evictionCount     // Catch: java.lang.Throwable -> L60
            int r4 = r4 + r2
            r6.evictionCount = r4     // Catch: java.lang.Throwable -> L60
            monitor-exit(r0)
            r0 = 0
            r6.entryRemoved(r2, r3, r1, r0)
            goto L0
        L5e:
            monitor-exit(r0)
            return
        L60:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
    }
}
