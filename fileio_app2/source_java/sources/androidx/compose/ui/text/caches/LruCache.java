package androidx.compose.ui.text.caches;
/* compiled from: LruCache.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0017\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0018\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0019J\u0006\u0010\u0007\u001a\u00020\u0005J/\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00028\u00012\b\u0010\u001f\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\u001bJ\u0006\u0010\b\u001a\u00020\u0005J\u0015\u0010\"\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0002\u0010\u0019J\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\u001d\u0010#\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0001¢\u0006\u0002\u0010%J\u0006\u0010\u0013\u001a\u00020\u0005J\u0015\u0010&\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0018\u001a\u00028\u0000¢\u0006\u0002\u0010\u0019J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001d\u0010(\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0001H\u0002¢\u0006\u0002\u0010)J\u001d\u0010*\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010$\u001a\u00028\u0001H\u0014¢\u0006\u0002\u0010)J\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010,J$\u0010-\u001a\u0002H.\"\u0004\b\u0002\u0010.2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H.00H\u0080\b¢\u0006\u0004\b1\u00102J\b\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0005H\u0016R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000bj\b\u0012\u0004\u0012\u00028\u0000`\fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000ej\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00058G@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u00066"}, d2 = {"Landroidx/compose/ui/text/caches/LruCache;", "K", "V", "", "maxSize", "", "(I)V", "createCount", "evictionCount", "hitCount", "keySet", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "missCount", "monitor", "Landroidx/compose/ui/text/platform/SynchronizedObject;", "putCount", "<set-?>", "size", "()I", "create", "key", "(Ljava/lang/Object;)Ljava/lang/Object;", "entryRemoved", "", "evicted", "", "oldValue", "newValue", "(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "evictAll", "get", "put", "value", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove", "resize", "safeSizeOf", "(Ljava/lang/Object;Ljava/lang/Object;)I", "sizeOf", "snapshot", "", "synchronizedValue", "R", "block", "Lkotlin/Function0;", "synchronizedValue$ui_text_release", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "toString", "", "trimToSize", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class LruCache<K, V> {
    public static final int $stable = 8;
    private int createCount;
    private int evictionCount;
    private int hitCount;
    private final java.util.LinkedHashSet<K> keySet;
    private final java.util.HashMap<K, V> map;
    private int maxSize;
    private int missCount;
    private final androidx.compose.ui.text.platform.SynchronizedObject monitor;
    private int putCount;
    private int size;

    static {
            return
    }

    public LruCache(int r3) {
            r2 = this;
            r2.<init>()
            androidx.compose.ui.text.platform.SynchronizedObject r0 = androidx.compose.ui.text.platform.Synchronization_jvmKt.createSynchronizedObject()
            r2.monitor = r0
            if (r3 <= 0) goto L1f
            r2.maxSize = r3
            java.util.HashMap r3 = new java.util.HashMap
            r0 = 0
            r1 = 1061158912(0x3f400000, float:0.75)
            r3.<init>(r0, r1)
            r2.map = r3
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            r2.keySet = r3
            return
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "maxSize <= 0"
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
    }

    public static final /* synthetic */ androidx.compose.ui.text.platform.SynchronizedObject access$getMonitor$p(androidx.compose.ui.text.caches.LruCache r0) {
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r0.monitor
            return r0
    }

    private final int safeSizeOf(K r3, V r4) {
            r2 = this;
            int r0 = r2.sizeOf(r3, r4)
            if (r0 < 0) goto L7
            return r0
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Negative size: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            r0 = 61
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    protected V create(K r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    public final int createCount() {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getMonitor$p(r2)
            monitor-enter(r0)
            int r1 = r2.createCount     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    protected void entryRemoved(boolean r1, K r2, V r3, V r4) {
            r0 = this;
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
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getMonitor$p(r2)
            monitor-enter(r0)
            int r1 = r2.evictionCount     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final V get(K r6) {
            r5 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r5.monitor
            monitor-enter(r0)
            java.util.HashMap<K, V> r1 = r5.map     // Catch: java.lang.Throwable -> L6c
            java.lang.Object r1 = r1.get(r6)     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L1d
            java.util.LinkedHashSet<K> r2 = r5.keySet     // Catch: java.lang.Throwable -> L6c
            r2.remove(r6)     // Catch: java.lang.Throwable -> L6c
            java.util.LinkedHashSet<K> r2 = r5.keySet     // Catch: java.lang.Throwable -> L6c
            r2.add(r6)     // Catch: java.lang.Throwable -> L6c
            int r6 = r5.hitCount     // Catch: java.lang.Throwable -> L6c
            int r6 = r6 + 1
            r5.hitCount = r6     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r0)
            return r1
        L1d:
            int r2 = r5.missCount     // Catch: java.lang.Throwable -> L6c
            int r2 = r2 + 1
            r5.missCount = r2     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r0)
            java.lang.Object r0 = r5.create(r6)
            if (r0 != 0) goto L2c
            r6 = 0
            return r6
        L2c:
            androidx.compose.ui.text.platform.SynchronizedObject r2 = r5.monitor
            monitor-enter(r2)
            int r3 = r5.createCount     // Catch: java.lang.Throwable -> L69
            int r3 = r3 + 1
            r5.createCount = r3     // Catch: java.lang.Throwable -> L69
            java.util.HashMap<K, V> r3 = r5.map     // Catch: java.lang.Throwable -> L69
            java.lang.Object r3 = r3.put(r6, r0)     // Catch: java.lang.Throwable -> L69
            java.util.LinkedHashSet<K> r4 = r5.keySet     // Catch: java.lang.Throwable -> L69
            r4.remove(r6)     // Catch: java.lang.Throwable -> L69
            java.util.LinkedHashSet<K> r4 = r5.keySet     // Catch: java.lang.Throwable -> L69
            r4.add(r6)     // Catch: java.lang.Throwable -> L69
            if (r3 == 0) goto L4e
            java.util.HashMap<K, V> r1 = r5.map     // Catch: java.lang.Throwable -> L69
            r1.put(r6, r3)     // Catch: java.lang.Throwable -> L69
            r1 = r3
            goto L59
        L4e:
            int r3 = r5.size()     // Catch: java.lang.Throwable -> L69
            int r4 = r5.safeSizeOf(r6, r0)     // Catch: java.lang.Throwable -> L69
            int r3 = r3 + r4
            r5.size = r3     // Catch: java.lang.Throwable -> L69
        L59:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L69
            monitor-exit(r2)
            if (r1 == 0) goto L63
            r2 = 0
            r5.entryRemoved(r2, r6, r0, r1)
            return r1
        L63:
            int r6 = r5.maxSize
            r5.trimToSize(r6)
            return r0
        L69:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
        L6c:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
    }

    public final int hitCount() {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getMonitor$p(r2)
            monitor-enter(r0)
            int r1 = r2.hitCount     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final int maxSize() {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getMonitor$p(r2)
            monitor-enter(r0)
            int r1 = r2.maxSize     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final int missCount() {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getMonitor$p(r2)
            monitor-enter(r0)
            int r1 = r2.missCount     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final V put(K r5, V r6) {
            r4 = this;
            if (r5 == 0) goto L4d
            if (r6 == 0) goto L4d
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r4.monitor
            monitor-enter(r0)
            int r1 = r4.putCount     // Catch: java.lang.Throwable -> L4a
            int r1 = r1 + 1
            r4.putCount = r1     // Catch: java.lang.Throwable -> L4a
            int r1 = r4.size()     // Catch: java.lang.Throwable -> L4a
            int r2 = r4.safeSizeOf(r5, r6)     // Catch: java.lang.Throwable -> L4a
            int r1 = r1 + r2
            r4.size = r1     // Catch: java.lang.Throwable -> L4a
            java.util.HashMap<K, V> r1 = r4.map     // Catch: java.lang.Throwable -> L4a
            java.lang.Object r1 = r1.put(r5, r6)     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto L2b
            int r2 = r4.size()     // Catch: java.lang.Throwable -> L4a
            int r3 = r4.safeSizeOf(r5, r1)     // Catch: java.lang.Throwable -> L4a
            int r2 = r2 - r3
            r4.size = r2     // Catch: java.lang.Throwable -> L4a
        L2b:
            java.util.LinkedHashSet<K> r2 = r4.keySet     // Catch: java.lang.Throwable -> L4a
            boolean r2 = r2.contains(r5)     // Catch: java.lang.Throwable -> L4a
            if (r2 == 0) goto L38
            java.util.LinkedHashSet<K> r2 = r4.keySet     // Catch: java.lang.Throwable -> L4a
            r2.remove(r5)     // Catch: java.lang.Throwable -> L4a
        L38:
            java.util.LinkedHashSet<K> r2 = r4.keySet     // Catch: java.lang.Throwable -> L4a
            r2.add(r5)     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r0)
            if (r1 == 0) goto L44
            r0 = 0
            r4.entryRemoved(r0, r5, r1, r6)
        L44:
            int r5 = r4.maxSize
            r4.trimToSize(r5)
            return r1
        L4a:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        L4d:
            r5 = 0
            throw r5
    }

    public final int putCount() {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getMonitor$p(r2)
            monitor-enter(r0)
            int r1 = r2.putCount     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final V remove(K r5) {
            r4 = this;
            r5.getClass()
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r4.monitor
            monitor-enter(r0)
            java.util.HashMap<K, V> r1 = r4.map     // Catch: java.lang.Throwable -> L29
            java.lang.Object r1 = r1.remove(r5)     // Catch: java.lang.Throwable -> L29
            java.util.LinkedHashSet<K> r2 = r4.keySet     // Catch: java.lang.Throwable -> L29
            r2.remove(r5)     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto L1e
            int r2 = r4.size()     // Catch: java.lang.Throwable -> L29
            int r3 = r4.safeSizeOf(r5, r1)     // Catch: java.lang.Throwable -> L29
            int r2 = r2 - r3
            r4.size = r2     // Catch: java.lang.Throwable -> L29
        L1e:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            if (r1 == 0) goto L28
            r0 = 0
            r2 = 0
            r4.entryRemoved(r0, r5, r1, r2)
        L28:
            return r1
        L29:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
    }

    public void resize(int r3) {
            r2 = this;
            if (r3 <= 0) goto L11
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r2.monitor
            monitor-enter(r0)
            r2.maxSize = r3     // Catch: java.lang.Throwable -> Le
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)
            r2.trimToSize(r3)
            return
        Le:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        L11:
            java.lang.String r3 = "maxSize <= 0"
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public final int size() {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getMonitor$p(r2)
            monitor-enter(r0)
            int r1 = r2.size     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    protected int sizeOf(K r1, V r2) {
            r0 = this;
            r1 = 1
            return r1
    }

    public final java.util.Map<K, V> snapshot() {
            r5 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r5.monitor
            monitor-enter(r0)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L29
            r1.<init>()     // Catch: java.lang.Throwable -> L29
            java.util.LinkedHashSet<K> r2 = r5.keySet     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L29
        Le:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r3 == 0) goto L25
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.util.HashMap<K, V> r4 = r5.map     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r4.get(r3)     // Catch: java.lang.Throwable -> L29
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> L29
            r1.put(r3, r4)     // Catch: java.lang.Throwable -> L29
            goto Le
        L25:
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            return r1
        L29:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final <R> R synchronizedValue$ui_text_release(kotlin.jvm.functions.Function0<? extends R> r3) {
            r2 = this;
            androidx.compose.ui.text.platform.SynchronizedObject r0 = access$getMonitor$p(r2)
            monitor-enter(r0)
            r1 = 1
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L12
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            return r3
        L12:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r1)
            monitor-exit(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r1)
            throw r3
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = "LruCache[maxSize="
            androidx.compose.ui.text.platform.SynchronizedObject r1 = r4.monitor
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

    public void trimToSize(int r8) {
            r7 = this;
        L0:
            androidx.compose.ui.text.platform.SynchronizedObject r0 = r7.monitor
            monitor-enter(r0)
            int r1 = r7.size()     // Catch: java.lang.Throwable -> L99
            if (r1 < 0) goto L91
            java.util.HashMap<K, V> r1 = r7.map     // Catch: java.lang.Throwable -> L99
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L99
            if (r1 == 0) goto L17
            int r1 = r7.size()     // Catch: java.lang.Throwable -> L99
            if (r1 != 0) goto L91
        L17:
            java.util.HashMap<K, V> r1 = r7.map     // Catch: java.lang.Throwable -> L99
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L99
            java.util.LinkedHashSet<K> r2 = r7.keySet     // Catch: java.lang.Throwable -> L99
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L99
            if (r1 != r2) goto L91
            int r1 = r7.size()     // Catch: java.lang.Throwable -> L99
            r2 = 1
            r3 = 0
            if (r1 <= r8) goto L7c
            java.util.HashMap<K, V> r1 = r7.map     // Catch: java.lang.Throwable -> L99
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L99
            if (r1 != 0) goto L7c
            java.util.LinkedHashSet<K> r1 = r7.keySet     // Catch: java.lang.Throwable -> L99
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L99
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r1)     // Catch: java.lang.Throwable -> L99
            java.util.HashMap<K, V> r4 = r7.map     // Catch: java.lang.Throwable -> L99
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Throwable -> L99
            java.lang.Object r4 = r4.get(r1)     // Catch: java.lang.Throwable -> L99
            if (r4 == 0) goto L74
            java.util.HashMap<K, V> r5 = r7.map     // Catch: java.lang.Throwable -> L99
            java.util.Map r5 = (java.util.Map) r5     // Catch: java.lang.Throwable -> L99
            java.util.Map r5 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r5)     // Catch: java.lang.Throwable -> L99
            r5.remove(r1)     // Catch: java.lang.Throwable -> L99
            java.util.LinkedHashSet<K> r5 = r7.keySet     // Catch: java.lang.Throwable -> L99
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L99
            java.util.Collection r5 = kotlin.jvm.internal.TypeIntrinsics.asMutableCollection(r5)     // Catch: java.lang.Throwable -> L99
            r5.remove(r1)     // Catch: java.lang.Throwable -> L99
            int r5 = r7.size()     // Catch: java.lang.Throwable -> L99
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L99
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: java.lang.Throwable -> L99
            int r6 = r7.safeSizeOf(r1, r4)     // Catch: java.lang.Throwable -> L99
            int r5 = r5 - r6
            r7.size = r5     // Catch: java.lang.Throwable -> L99
            int r5 = r7.evictionCount     // Catch: java.lang.Throwable -> L99
            int r5 = r5 + r2
            r7.evictionCount = r5     // Catch: java.lang.Throwable -> L99
            goto L7e
        L74:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L99
            java.lang.String r1 = "inconsistent state"
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L99
            throw r8     // Catch: java.lang.Throwable -> L99
        L7c:
            r1 = r3
            r4 = r1
        L7e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L99
            monitor-exit(r0)
            if (r1 != 0) goto L86
            if (r4 != 0) goto L86
            return
        L86:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r7.entryRemoved(r2, r1, r4, r3)
            goto L0
        L91:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L99
            java.lang.String r1 = "map/keySet size inconsistency"
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L99
            throw r8     // Catch: java.lang.Throwable -> L99
        L99:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }
}
