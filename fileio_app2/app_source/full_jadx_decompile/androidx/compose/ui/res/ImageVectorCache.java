package androidx.compose.ui.res;
/* compiled from: VectorResources.android.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0012\u0013B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0005H\u0086\u0002J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0019\u0010\u0010\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0086\u0002R6\u0010\u0003\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/res/ImageVectorCache;", "", "()V", "map", "Ljava/util/HashMap;", "Landroidx/compose/ui/res/ImageVectorCache$Key;", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/res/ImageVectorCache$ImageVectorEntry;", "Lkotlin/collections/HashMap;", "clear", "", "get", "key", "prune", "configChanges", "", "set", "imageVectorEntry", "ImageVectorEntry", "Key", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImageVectorCache {
    public static final int $stable = 8;
    private final java.util.HashMap<androidx.compose.ui.res.ImageVectorCache.Key, java.lang.ref.WeakReference<androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry>> map;

    /* compiled from: VectorResources.android.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/res/ImageVectorCache$ImageVectorEntry;", "", "imageVector", "Landroidx/compose/ui/graphics/vector/ImageVector;", "configFlags", "", "(Landroidx/compose/ui/graphics/vector/ImageVector;I)V", "getConfigFlags", "()I", "getImageVector", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ImageVectorEntry {
        public static final int $stable = 0;
        private final int configFlags;
        private final androidx.compose.ui.graphics.vector.ImageVector imageVector;

        static {
                return
        }

        public ImageVectorEntry(androidx.compose.ui.graphics.vector.ImageVector r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.imageVector = r1
                r0.configFlags = r2
                return
        }

        public static /* synthetic */ androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry copy$default(androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry r0, androidx.compose.ui.graphics.vector.ImageVector r1, int r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                androidx.compose.ui.graphics.vector.ImageVector r1 = r0.imageVector
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                int r2 = r0.configFlags
            Lc:
                androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r0 = r0.copy(r1, r2)
                return r0
        }

        public final androidx.compose.ui.graphics.vector.ImageVector component1() {
                r1 = this;
                androidx.compose.ui.graphics.vector.ImageVector r0 = r1.imageVector
                return r0
        }

        public final int component2() {
                r1 = this;
                int r0 = r1.configFlags
                return r0
        }

        public final androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry copy(androidx.compose.ui.graphics.vector.ImageVector r2, int r3) {
                r1 = this;
                androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r0 = new androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r5 = (androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry) r5
                androidx.compose.ui.graphics.vector.ImageVector r1 = r4.imageVector
                androidx.compose.ui.graphics.vector.ImageVector r3 = r5.imageVector
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.configFlags
                int r5 = r5.configFlags
                if (r1 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int getConfigFlags() {
                r1 = this;
                int r0 = r1.configFlags
                return r0
        }

        public final androidx.compose.ui.graphics.vector.ImageVector getImageVector() {
                r1 = this;
                androidx.compose.ui.graphics.vector.ImageVector r0 = r1.imageVector
                return r0
        }

        public int hashCode() {
                r2 = this;
                androidx.compose.ui.graphics.vector.ImageVector r0 = r2.imageVector
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r2.configFlags
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ImageVectorEntry(imageVector="
                r0.<init>(r1)
                androidx.compose.ui.graphics.vector.ImageVector r1 = r2.imageVector
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", configFlags="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.configFlags
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: VectorResources.android.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\n\u0010\u0002\u001a\u00060\u0003R\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010\f\u001a\u00060\u0003R\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003R\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0002\u001a\u00060\u0003R\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/res/ImageVectorCache$Key;", "", "theme", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "id", "", "(Landroid/content/res/Resources$Theme;I)V", "getId", "()I", "getTheme", "()Landroid/content/res/Resources$Theme;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Key {
        public static final int $stable = 8;
        private final int id;
        private final android.content.res.Resources.Theme theme;

        static {
                return
        }

        public Key(android.content.res.Resources.Theme r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.theme = r1
                r0.id = r2
                return
        }

        public static /* synthetic */ androidx.compose.ui.res.ImageVectorCache.Key copy$default(androidx.compose.ui.res.ImageVectorCache.Key r0, android.content.res.Resources.Theme r1, int r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                android.content.res.Resources$Theme r1 = r0.theme
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                int r2 = r0.id
            Lc:
                androidx.compose.ui.res.ImageVectorCache$Key r0 = r0.copy(r1, r2)
                return r0
        }

        public final android.content.res.Resources.Theme component1() {
                r1 = this;
                android.content.res.Resources$Theme r0 = r1.theme
                return r0
        }

        public final int component2() {
                r1 = this;
                int r0 = r1.id
                return r0
        }

        public final androidx.compose.ui.res.ImageVectorCache.Key copy(android.content.res.Resources.Theme r2, int r3) {
                r1 = this;
                androidx.compose.ui.res.ImageVectorCache$Key r0 = new androidx.compose.ui.res.ImageVectorCache$Key
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.res.ImageVectorCache.Key
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.res.ImageVectorCache$Key r5 = (androidx.compose.ui.res.ImageVectorCache.Key) r5
                android.content.res.Resources$Theme r1 = r4.theme
                android.content.res.Resources$Theme r3 = r5.theme
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.id
                int r5 = r5.id
                if (r1 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int getId() {
                r1 = this;
                int r0 = r1.id
                return r0
        }

        public final android.content.res.Resources.Theme getTheme() {
                r1 = this;
                android.content.res.Resources$Theme r0 = r1.theme
                return r0
        }

        public int hashCode() {
                r2 = this;
                android.content.res.Resources$Theme r0 = r2.theme
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r2.id
                int r1 = java.lang.Integer.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Key(theme="
                r0.<init>(r1)
                android.content.res.Resources$Theme r1 = r2.theme
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", id="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.id
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    public ImageVectorCache() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.map = r0
            return
    }

    public final void clear() {
            r1 = this;
            java.util.HashMap<androidx.compose.ui.res.ImageVectorCache$Key, java.lang.ref.WeakReference<androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry>> r0 = r1.map
            r0.clear()
            return
    }

    public final androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry get(androidx.compose.ui.res.ImageVectorCache.Key r2) {
            r1 = this;
            java.util.HashMap<androidx.compose.ui.res.ImageVectorCache$Key, java.lang.ref.WeakReference<androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry>> r0 = r1.map
            java.lang.Object r2 = r0.get(r2)
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            if (r2 == 0) goto L11
            java.lang.Object r2 = r2.get()
            androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r2 = (androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry) r2
            goto L12
        L11:
            r2 = 0
        L12:
            return r2
    }

    public final void prune(int r3) {
            r2 = this;
            java.util.HashMap<androidx.compose.ui.res.ImageVectorCache$Key, java.lang.ref.WeakReference<androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry>> r0 = r2.map
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r1 = r1.get()
            androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry r1 = (androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry) r1
            if (r1 == 0) goto L2e
            int r1 = r1.getConfigFlags()
            boolean r1 = android.content.res.Configuration.needNewResources(r3, r1)
            if (r1 == 0) goto La
        L2e:
            r0.remove()
            goto La
        L32:
            return
    }

    public final void set(androidx.compose.ui.res.ImageVectorCache.Key r3, androidx.compose.ui.res.ImageVectorCache.ImageVectorEntry r4) {
            r2 = this;
            java.util.HashMap<androidx.compose.ui.res.ImageVectorCache$Key, java.lang.ref.WeakReference<androidx.compose.ui.res.ImageVectorCache$ImageVectorEntry>> r0 = r2.map
            java.util.Map r0 = (java.util.Map) r0
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r4)
            r0.put(r3, r1)
            return
    }
}
