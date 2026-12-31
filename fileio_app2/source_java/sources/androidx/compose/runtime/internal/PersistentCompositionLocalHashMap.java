package androidx.compose.runtime.internal;
/* compiled from: PersistentCompositionLocalMap.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u00192\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005:\u0002\u0018\u0019B1\u0012\"\u0010\u0006\u001a\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\"\u0010\u0012\u001a\u0002H\u0013\"\u0004\b\u0000\u0010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0002H\u0096\u0002¢\u0006\u0002\u0010\u0015J(\u0010\u0016\u001a\u00020\u00052\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004H\u0016R6\u0010\u000b\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMap;", "Landroidx/compose/runtime/CompositionLocal;", "", "Landroidx/compose/runtime/ValueHolder;", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "node", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "size", "", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;I)V", "entries", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableSet;", "", "getEntries", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableSet;", "builder", "Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap$Builder;", "get", "T", "key", "(Landroidx/compose/runtime/CompositionLocal;)Ljava/lang/Object;", "putValue", "value", "Builder", "Companion", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PersistentCompositionLocalHashMap extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> implements androidx.compose.runtime.PersistentCompositionLocalMap {
    public static final int $stable = 0;
    public static final androidx.compose.runtime.internal.PersistentCompositionLocalHashMap.Companion Companion = null;
    private static final androidx.compose.runtime.internal.PersistentCompositionLocalHashMap Empty = null;

    /* compiled from: PersistentCompositionLocalMap.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u001e\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00040\u00012\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\f\u001a\u00020\u0007H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap$Builder;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "Landroidx/compose/runtime/CompositionLocal;", "", "Landroidx/compose/runtime/ValueHolder;", "Landroidx/compose/runtime/PersistentCompositionLocalMap$Builder;", "map", "Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;", "(Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;)V", "getMap$runtime_release", "()Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;", "setMap$runtime_release", "build", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Builder extends androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> implements androidx.compose.runtime.PersistentCompositionLocalMap.Builder {
        public static final int $stable = 8;
        private androidx.compose.runtime.internal.PersistentCompositionLocalHashMap map;

        static {
                return
        }

        public Builder(androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r2) {
                r1 = this;
                r0 = r2
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap) r0
                r1.<init>(r0)
                r1.map = r2
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
        public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> build() {
                r1 = this;
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = r1.build()
                androidx.compose.runtime.PersistentCompositionLocalMap r0 = (androidx.compose.runtime.PersistentCompositionLocalMap) r0
                return r0
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
        /* renamed from: build  reason: avoid collision after fix types in other method */
        public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> build2() {
                r1 = this;
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = r1.build()
                androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap) r0
                return r0
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
        public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> build() {
                r1 = this;
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = r1.build()
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap) r0
                return r0
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder
        public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> build() {
                r3 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r3.getNode$runtime_release()
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r1 = r3.map
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = r1.getNode$runtime_release()
                if (r0 != r1) goto Lf
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = r3.map
                goto L24
            Lf:
                androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership
                r0.<init>()
                r3.setOwnership(r0)
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = new androidx.compose.runtime.internal.PersistentCompositionLocalHashMap
                androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = r3.getNode$runtime_release()
                int r2 = r3.size()
                r0.<init>(r1, r2)
            L24:
                r3.map = r0
                return r0
        }

        public /* bridge */ boolean containsKey(androidx.compose.runtime.CompositionLocal<java.lang.Object> r1) {
                r0 = this;
                boolean r1 = super.containsKey(r1)
                return r1
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L6:
                androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
                boolean r2 = r1.containsKey(r2)
                return r2
        }

        public /* bridge */ boolean containsValue(androidx.compose.runtime.ValueHolder<java.lang.Object> r1) {
                r0 = this;
                boolean r1 = super.containsValue(r1)
                return r1
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.runtime.ValueHolder
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L6:
                androidx.compose.runtime.ValueHolder r2 = (androidx.compose.runtime.ValueHolder) r2
                boolean r2 = r1.containsValue(r2)
                return r2
        }

        public /* bridge */ androidx.compose.runtime.ValueHolder<java.lang.Object> get(androidx.compose.runtime.CompositionLocal<java.lang.Object> r1) {
                r0 = this;
                java.lang.Object r1 = super.get(r1)
                androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
                return r1
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, java.util.AbstractMap, java.util.Map
        public final /* bridge */ androidx.compose.runtime.ValueHolder<java.lang.Object> get(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L6:
                androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
                androidx.compose.runtime.ValueHolder r2 = r1.get(r2)
                return r2
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.Object get(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L6:
                androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
                androidx.compose.runtime.ValueHolder r2 = r1.get(r2)
                return r2
        }

        public final androidx.compose.runtime.internal.PersistentCompositionLocalHashMap getMap$runtime_release() {
                r1 = this;
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = r1.map
                return r0
        }

        public /* bridge */ androidx.compose.runtime.ValueHolder<java.lang.Object> getOrDefault(androidx.compose.runtime.CompositionLocal<java.lang.Object> r1, androidx.compose.runtime.ValueHolder<java.lang.Object> r2) {
                r0 = this;
                java.lang.Object r1 = super.getOrDefault(r1, r2)
                androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
                return r1
        }

        public final /* bridge */ androidx.compose.runtime.ValueHolder getOrDefault(java.lang.Object r2, androidx.compose.runtime.ValueHolder r3) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
                if (r0 != 0) goto L5
                return r3
            L5:
                androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
                androidx.compose.runtime.ValueHolder r2 = r1.getOrDefault(r2, r3)
                return r2
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.Object getOrDefault(java.lang.Object r2, java.lang.Object r3) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
                if (r0 != 0) goto L5
                return r3
            L5:
                androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
                androidx.compose.runtime.ValueHolder r3 = (androidx.compose.runtime.ValueHolder) r3
                androidx.compose.runtime.ValueHolder r2 = r1.getOrDefault(r2, r3)
                return r2
        }

        public /* bridge */ androidx.compose.runtime.ValueHolder<java.lang.Object> remove(androidx.compose.runtime.CompositionLocal<java.lang.Object> r1) {
                r0 = this;
                java.lang.Object r1 = super.remove(r1)
                androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
                return r1
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, java.util.AbstractMap, java.util.Map
        public final /* bridge */ androidx.compose.runtime.ValueHolder<java.lang.Object> remove(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L6:
                androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
                androidx.compose.runtime.ValueHolder r2 = r1.remove(r2)
                return r2
        }

        @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ java.lang.Object remove(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L6:
                androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
                androidx.compose.runtime.ValueHolder r2 = r1.remove(r2)
                return r2
        }

        public final void setMap$runtime_release(androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r1) {
                r0 = this;
                r0.map = r1
                return
        }
    }

    /* compiled from: PersistentCompositionLocalMap.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\u00020\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap$Companion;", "", "()V", "Empty", "Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;", "getEmpty$annotations", "getEmpty", "()Landroidx/compose/runtime/internal/PersistentCompositionLocalHashMap;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getEmpty$annotations() {
                return
        }

        public final androidx.compose.runtime.internal.PersistentCompositionLocalHashMap getEmpty() {
                r1 = this;
                androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = androidx.compose.runtime.internal.PersistentCompositionLocalHashMap.access$getEmpty$cp()
                return r0
        }
    }

    static {
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Companion r0 = new androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap.Companion = r0
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = new androidx.compose.runtime.internal.PersistentCompositionLocalHashMap
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$Companion r1 = androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode.Companion
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r1 = r1.getEMPTY$runtime_release()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap.Empty = r0
            return
    }

    public PersistentCompositionLocalHashMap(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.internal.PersistentCompositionLocalHashMap access$getEmpty$cp() {
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r0 = androidx.compose.runtime.internal.PersistentCompositionLocalHashMap.Empty
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> builder() {
            r1 = this;
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Builder r0 = r1.builder()
            androidx.compose.runtime.PersistentCompositionLocalMap$Builder r0 = (androidx.compose.runtime.PersistentCompositionLocalMap.Builder) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    /* renamed from: builder  reason: avoid collision after fix types in other method */
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> builder2() {
            r1 = this;
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Builder r0 = r1.builder()
            androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap$Builder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public /* bridge */ /* synthetic */ androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> builder() {
            r1 = this;
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Builder r0 = r1.builder()
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder) r0
            return r0
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap, androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap
    public androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentMap.Builder<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>> builder() {
            r1 = this;
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Builder r0 = new androidx.compose.runtime.internal.PersistentCompositionLocalHashMap$Builder
            r0.<init>(r1)
            return r0
    }

    public /* bridge */ boolean containsKey(androidx.compose.runtime.CompositionLocal<java.lang.Object> r1) {
            r0 = this;
            boolean r1 = super.containsKey(r1)
            return r1
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            boolean r2 = r1.containsKey(r2)
            return r2
    }

    public /* bridge */ boolean containsValue(androidx.compose.runtime.ValueHolder<java.lang.Object> r1) {
            r0 = this;
            boolean r1 = super.containsValue(r1)
            return r1
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.ValueHolder
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.runtime.ValueHolder r2 = (androidx.compose.runtime.ValueHolder) r2
            boolean r2 = r1.containsValue(r2)
            return r2
    }

    @Override // androidx.compose.runtime.CompositionLocalMap
    public /* bridge */ androidx.compose.runtime.ValueHolder<java.lang.Object> get(androidx.compose.runtime.CompositionLocal<java.lang.Object> r1) {
            r0 = this;
            java.lang.Object r1 = super.get(r1)
            androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
            return r1
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ androidx.compose.runtime.ValueHolder<java.lang.Object> get(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            androidx.compose.runtime.ValueHolder r2 = r1.get(r2)
            return r2
    }

    @Override // androidx.compose.runtime.CompositionLocalMap
    public <T> T get(androidx.compose.runtime.CompositionLocal<T> r2) {
            r1 = this;
            r0 = r1
            androidx.compose.runtime.PersistentCompositionLocalMap r0 = (androidx.compose.runtime.PersistentCompositionLocalMap) r0
            java.lang.Object r2 = androidx.compose.runtime.CompositionLocalMapKt.read(r0, r2)
            return r2
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ java.lang.Object get(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            androidx.compose.runtime.ValueHolder r2 = r1.get(r2)
            return r2
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap, kotlin.collections.AbstractMap, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableMap
    public androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet<java.util.Map.Entry<androidx.compose.runtime.CompositionLocal<java.lang.Object>, androidx.compose.runtime.ValueHolder<java.lang.Object>>> getEntries() {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableSet r0 = super.getEntries()
            return r0
    }

    public /* bridge */ androidx.compose.runtime.ValueHolder<java.lang.Object> getOrDefault(androidx.compose.runtime.CompositionLocal<java.lang.Object> r1, androidx.compose.runtime.ValueHolder<java.lang.Object> r2) {
            r0 = this;
            java.lang.Object r1 = super.getOrDefault(r1, r2)
            androidx.compose.runtime.ValueHolder r1 = (androidx.compose.runtime.ValueHolder) r1
            return r1
    }

    public final /* bridge */ androidx.compose.runtime.ValueHolder getOrDefault(java.lang.Object r2, androidx.compose.runtime.ValueHolder r3) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
            if (r0 != 0) goto L5
            return r3
        L5:
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            androidx.compose.runtime.ValueHolder r2 = r1.getOrDefault(r2, r3)
            return r2
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ java.lang.Object getOrDefault(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.CompositionLocal
            if (r0 != 0) goto L5
            return r3
        L5:
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            androidx.compose.runtime.ValueHolder r3 = (androidx.compose.runtime.ValueHolder) r3
            androidx.compose.runtime.ValueHolder r2 = r1.getOrDefault(r2, r3)
            return r2
    }

    @Override // androidx.compose.runtime.PersistentCompositionLocalMap
    public androidx.compose.runtime.PersistentCompositionLocalMap putValue(androidx.compose.runtime.CompositionLocal<java.lang.Object> r4, androidx.compose.runtime.ValueHolder<java.lang.Object> r5) {
            r3 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r3.getNode$runtime_release()
            int r1 = r4.hashCode()
            r2 = 0
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode$ModificationResult r4 = r0.put(r1, r4, r5, r2)
            if (r4 != 0) goto L13
            r4 = r3
            androidx.compose.runtime.PersistentCompositionLocalMap r4 = (androidx.compose.runtime.PersistentCompositionLocalMap) r4
            return r4
        L13:
            androidx.compose.runtime.internal.PersistentCompositionLocalHashMap r5 = new androidx.compose.runtime.internal.PersistentCompositionLocalHashMap
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode r0 = r4.getNode()
            int r1 = r3.size()
            int r4 = r4.getSizeDelta()
            int r1 = r1 + r4
            r5.<init>(r0, r1)
            androidx.compose.runtime.PersistentCompositionLocalMap r5 = (androidx.compose.runtime.PersistentCompositionLocalMap) r5
            return r5
    }
}
