package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridSpanLayoutProvider.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0003()*B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0006J\u000e\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006J\b\u0010$\u001a\u00020%H\u0002J\u0016\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\b¨\u0006+"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "", "gridContent", "Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "(Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;)V", "bucketSize", "", "getBucketSize", "()I", "buckets", "Ljava/util/ArrayList;", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$Bucket;", "Lkotlin/collections/ArrayList;", "cachedBucket", "", "cachedBucketIndex", "lastLineIndex", "lastLineStartItemIndex", "lastLineStartKnownSpan", "previousDefaultSpans", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "value", "slotsPerLine", "getSlotsPerLine", "setSlotsPerLine", "(I)V", "totalSize", "getTotalSize", "getDefaultSpans", "currentSlotsPerLine", "getLineConfiguration", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "lineIndex", "getLineIndexOfItem", "itemIndex", "invalidateCache", "", "spanOf", "maxSpan", "Bucket", "LazyGridItemSpanScopeImpl", "LineConfiguration", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridSpanLayoutProvider {
    public static final int $stable = 8;
    private final java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.Bucket> buckets;
    private final java.util.List<java.lang.Integer> cachedBucket;
    private int cachedBucketIndex;
    private final androidx.compose.foundation.lazy.grid.LazyGridIntervalContent gridContent;
    private int lastLineIndex;
    private int lastLineStartItemIndex;
    private int lastLineStartKnownSpan;
    private java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> previousDefaultSpans;
    private int slotsPerLine;

    /* compiled from: LazyGridSpanLayoutProvider.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$Bucket;", "", "firstItemIndex", "", "firstItemKnownSpan", "(II)V", "getFirstItemIndex", "()I", "getFirstItemKnownSpan", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Bucket {
        private final int firstItemIndex;
        private final int firstItemKnownSpan;

        public Bucket(int r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.firstItemIndex = r1
                r0.firstItemKnownSpan = r2
                return
        }

        public /* synthetic */ Bucket(int r1, int r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r3 = r3 & 2
                if (r3 == 0) goto L5
                r2 = 0
            L5:
                r0.<init>(r1, r2)
                return
        }

        public final int getFirstItemIndex() {
                r1 = this;
                int r0 = r1.firstItemIndex
                return r0
        }

        public final int getFirstItemKnownSpan() {
                r1 = this;
                int r0 = r1.firstItemKnownSpan
                return r0
        }
    }

    /* compiled from: LazyGridSpanLayoutProvider.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "()V", "maxCurrentLineSpan", "", "getMaxCurrentLineSpan", "()I", "setMaxCurrentLineSpan", "(I)V", "maxLineSpan", "getMaxLineSpan", "setMaxLineSpan", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class LazyGridItemSpanScopeImpl implements androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope {
        public static final androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LazyGridItemSpanScopeImpl INSTANCE = null;
        private static int maxCurrentLineSpan;
        private static int maxLineSpan;

        static {
                androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl r0 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl
                r0.<init>()
                androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LazyGridItemSpanScopeImpl.INSTANCE = r0
                return
        }

        private LazyGridItemSpanScopeImpl() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope
        public int getMaxCurrentLineSpan() {
                r1 = this;
                int r0 = androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LazyGridItemSpanScopeImpl.maxCurrentLineSpan
                return r0
        }

        @Override // androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope
        public int getMaxLineSpan() {
                r1 = this;
                int r0 = androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LazyGridItemSpanScopeImpl.maxLineSpan
                return r0
        }

        public void setMaxCurrentLineSpan(int r1) {
                r0 = this;
                androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LazyGridItemSpanScopeImpl.maxCurrentLineSpan = r1
                return
        }

        public void setMaxLineSpan(int r1) {
                r0 = this;
                androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LazyGridItemSpanScopeImpl.maxLineSpan = r1
                return
        }
    }

    /* compiled from: LazyGridSpanLayoutProvider.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider$LineConfiguration;", "", "firstItemIndex", "", "spans", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "(ILjava/util/List;)V", "getFirstItemIndex", "()I", "getSpans", "()Ljava/util/List;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class LineConfiguration {
        public static final int $stable = 8;
        private final int firstItemIndex;
        private final java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> spans;

        static {
                return
        }

        public LineConfiguration(int r1, java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> r2) {
                r0 = this;
                r0.<init>()
                r0.firstItemIndex = r1
                r0.spans = r2
                return
        }

        public final int getFirstItemIndex() {
                r1 = this;
                int r0 = r1.firstItemIndex
                return r0
        }

        public final java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> getSpans() {
                r1 = this;
                java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> r0 = r1.spans
                return r0
        }
    }

    static {
            return
    }

    public LazyGridSpanLayoutProvider(androidx.compose.foundation.lazy.grid.LazyGridIntervalContent r5) {
            r4 = this;
            r4.<init>()
            r4.gridContent = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket r0 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket
            r1 = 2
            r2 = 0
            r3 = 0
            r0.<init>(r3, r3, r1, r2)
            r5.add(r0)
            r4.buckets = r5
            r5 = -1
            r4.cachedBucketIndex = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r5 = (java.util.List) r5
            r4.cachedBucket = r5
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            r4.previousDefaultSpans = r5
            return
    }

    private final int getBucketSize() {
            r4 = this;
            int r0 = r4.getTotalSize()
            double r0 = (double) r0
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 * r2
            int r2 = r4.slotsPerLine
            double r2 = (double) r2
            double r0 = r0 / r2
            double r0 = java.lang.Math.sqrt(r0)
            int r0 = (int) r0
            int r0 = r0 + 1
            return r0
    }

    private final java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> getDefaultSpans(int r5) {
            r4 = this;
            java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> r0 = r4.previousDefaultSpans
            int r0 = r0.size()
            if (r5 != r0) goto Lb
            java.util.List<androidx.compose.foundation.lazy.grid.GridItemSpan> r5 = r4.previousDefaultSpans
            goto L27
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r5)
            r1 = 0
        L11:
            if (r1 >= r5) goto L22
            r2 = 1
            long r2 = androidx.compose.foundation.lazy.grid.LazyGridSpanKt.GridItemSpan(r2)
            androidx.compose.foundation.lazy.grid.GridItemSpan r2 = androidx.compose.foundation.lazy.grid.GridItemSpan.m800boximpl(r2)
            r0.add(r2)
            int r1 = r1 + 1
            goto L11
        L22:
            r5 = r0
            java.util.List r5 = (java.util.List) r5
            r4.previousDefaultSpans = r5
        L27:
            return r5
    }

    private final void invalidateCache() {
            r5 = this;
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r0 = r5.buckets
            r0.clear()
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r0 = r5.buckets
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket r1 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket
            r2 = 2
            r3 = 0
            r4 = 0
            r1.<init>(r4, r4, r2, r3)
            r0.add(r1)
            r5.lastLineIndex = r4
            r5.lastLineStartItemIndex = r4
            r5.lastLineStartKnownSpan = r4
            r0 = -1
            r5.cachedBucketIndex = r0
            java.util.List<java.lang.Integer> r0 = r5.cachedBucket
            r0.clear()
            return
    }

    public final androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LineConfiguration getLineConfiguration(int r11) {
            r10 = this;
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent r0 = r10.gridContent
            boolean r0 = r0.getHasCustomSpans$foundation_release()
            r1 = 0
            if (r0 != 0) goto L25
            int r0 = r10.slotsPerLine
            int r11 = r11 * r0
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LineConfiguration r0 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LineConfiguration
            int r2 = r10.slotsPerLine
            int r3 = r10.getTotalSize()
            int r3 = r3 - r11
            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r2, r3)
            int r1 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r1)
            java.util.List r1 = r10.getDefaultSpans(r1)
            r0.<init>(r11, r1)
            return r0
        L25:
            int r0 = r10.getBucketSize()
            int r0 = r11 / r0
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r2 = r10.buckets
            int r2 = r2.size()
            r3 = 1
            int r2 = r2 - r3
            int r0 = java.lang.Math.min(r0, r2)
            int r2 = r10.getBucketSize()
            int r2 = r2 * r0
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r4 = r10.buckets
            java.lang.Object r4 = r4.get(r0)
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket r4 = (androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.Bucket) r4
            int r4 = r4.getFirstItemIndex()
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r5 = r10.buckets
            java.lang.Object r5 = r5.get(r0)
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket r5 = (androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.Bucket) r5
            int r5 = r5.getFirstItemKnownSpan()
            int r6 = r10.lastLineIndex
            if (r2 > r6) goto L60
            if (r6 > r11) goto L60
            int r4 = r10.lastLineStartItemIndex
            int r5 = r10.lastLineStartKnownSpan
            r2 = r6
            goto L7c
        L60:
            int r6 = r10.cachedBucketIndex
            if (r0 != r6) goto L7c
            int r6 = r11 - r2
            java.util.List<java.lang.Integer> r7 = r10.cachedBucket
            int r7 = r7.size()
            if (r6 >= r7) goto L7c
            java.util.List<java.lang.Integer> r2 = r10.cachedBucket
            java.lang.Object r2 = r2.get(r6)
            java.lang.Number r2 = (java.lang.Number) r2
            int r4 = r2.intValue()
            r2 = r11
            r5 = r1
        L7c:
            int r6 = r10.getBucketSize()
            int r6 = r2 % r6
            if (r6 != 0) goto L90
            int r6 = r10.getBucketSize()
            int r7 = r11 - r2
            r8 = 2
            if (r8 > r7) goto L90
            if (r7 >= r6) goto L90
            goto L91
        L90:
            r3 = r1
        L91:
            if (r3 == 0) goto L9a
            r10.cachedBucketIndex = r0
            java.util.List<java.lang.Integer> r0 = r10.cachedBucket
            r0.clear()
        L9a:
            if (r2 > r11) goto L148
        L9c:
            if (r2 >= r11) goto L107
            int r0 = r10.getTotalSize()
            if (r4 >= r0) goto L107
            if (r3 == 0) goto Laf
            java.util.List<java.lang.Integer> r0 = r10.cachedBucket
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            r0.add(r6)
        Laf:
            r0 = r1
        Lb0:
            int r6 = r10.slotsPerLine
            if (r0 >= r6) goto Ld2
            int r6 = r10.getTotalSize()
            if (r4 >= r6) goto Ld2
            if (r5 != 0) goto Lc7
            int r6 = r10.slotsPerLine
            int r6 = r6 - r0
            int r6 = r10.spanOf(r4, r6)
            r9 = r6
            r6 = r5
            r5 = r9
            goto Lc8
        Lc7:
            r6 = r1
        Lc8:
            int r0 = r0 + r5
            int r7 = r10.slotsPerLine
            if (r0 <= r7) goto Lce
            goto Ld2
        Lce:
            int r4 = r4 + 1
            r5 = r6
            goto Lb0
        Ld2:
            int r2 = r2 + 1
            int r0 = r10.getBucketSize()
            int r0 = r2 % r0
            if (r0 != 0) goto L9c
            int r0 = r10.getTotalSize()
            if (r4 >= r0) goto L9c
            int r0 = r10.getBucketSize()
            int r0 = r2 / r0
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r6 = r10.buckets
            int r6 = r6.size()
            if (r6 != r0) goto Lfb
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r0 = r10.buckets
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket r6 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket
            r6.<init>(r4, r5)
            r0.add(r6)
            goto L9c
        Lfb:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "invalid starting point"
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
        L107:
            r10.lastLineIndex = r11
            r10.lastLineStartItemIndex = r4
            r10.lastLineStartKnownSpan = r5
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.List r11 = (java.util.List) r11
            r0 = r1
            r2 = r4
        L116:
            int r3 = r10.slotsPerLine
            if (r0 >= r3) goto L142
            int r3 = r10.getTotalSize()
            if (r2 >= r3) goto L142
            if (r5 != 0) goto L12d
            int r3 = r10.slotsPerLine
            int r3 = r3 - r0
            int r3 = r10.spanOf(r2, r3)
            r9 = r5
            r5 = r3
            r3 = r9
            goto L12e
        L12d:
            r3 = r1
        L12e:
            int r0 = r0 + r5
            int r6 = r10.slotsPerLine
            if (r0 > r6) goto L142
            int r2 = r2 + 1
            long r5 = androidx.compose.foundation.lazy.grid.LazyGridSpanKt.GridItemSpan(r5)
            androidx.compose.foundation.lazy.grid.GridItemSpan r5 = androidx.compose.foundation.lazy.grid.GridItemSpan.m800boximpl(r5)
            r11.add(r5)
            r5 = r3
            goto L116
        L142:
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LineConfiguration r0 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LineConfiguration
            r0.<init>(r4, r11)
            return r0
        L148:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "currentLine > lineIndex"
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
    }

    public final int getLineIndexOfItem(int r10) {
            r9 = this;
            int r0 = r9.getTotalSize()
            r1 = 0
            if (r0 > 0) goto L8
            return r1
        L8:
            int r0 = r9.getTotalSize()
            if (r10 >= r0) goto La8
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent r0 = r9.gridContent
            boolean r0 = r0.getHasCustomSpans$foundation_release()
            if (r0 != 0) goto L1a
            int r0 = r9.slotsPerLine
            int r10 = r10 / r0
            return r10
        L1a:
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r0 = r9.buckets
            r2 = r0
            java.util.List r2 = (java.util.List) r2
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1 r0 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$getLineIndexOfItem$lowerBoundBucket$1
            r0.<init>(r10)
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 3
            r7 = 0
            r3 = 0
            r4 = 0
            int r0 = kotlin.collections.CollectionsKt.binarySearch$default(r2, r3, r4, r5, r6, r7)
            r2 = 2
            if (r0 < 0) goto L33
            goto L35
        L33:
            int r0 = -r0
            int r0 = r0 - r2
        L35:
            int r3 = r9.getBucketSize()
            int r3 = r3 * r0
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r4 = r9.buckets
            java.lang.Object r0 = r4.get(r0)
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket r0 = (androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.Bucket) r0
            int r0 = r0.getFirstItemIndex()
            if (r0 > r10) goto L9c
            r4 = r1
        L49:
            if (r0 >= r10) goto L8d
            int r5 = r0 + 1
            int r6 = r9.slotsPerLine
            int r6 = r6 - r4
            int r0 = r9.spanOf(r0, r6)
            int r4 = r4 + r0
            int r6 = r9.slotsPerLine
            if (r4 >= r6) goto L5a
            goto L63
        L5a:
            if (r4 != r6) goto L60
            int r3 = r3 + 1
            r4 = r1
            goto L63
        L60:
            int r3 = r3 + 1
            r4 = r0
        L63:
            int r0 = r9.getBucketSize()
            int r0 = r3 % r0
            if (r0 != 0) goto L8b
            int r0 = r9.getBucketSize()
            int r0 = r3 / r0
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r6 = r9.buckets
            int r6 = r6.size()
            if (r0 < r6) goto L8b
            java.util.ArrayList<androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket> r0 = r9.buckets
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket r6 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$Bucket
            if (r4 <= 0) goto L81
            r7 = 1
            goto L82
        L81:
            r7 = r1
        L82:
            int r7 = r5 - r7
            r8 = 0
            r6.<init>(r7, r1, r2, r8)
            r0.add(r6)
        L8b:
            r0 = r5
            goto L49
        L8d:
            int r0 = r9.slotsPerLine
            int r0 = r0 - r4
            int r10 = r9.spanOf(r10, r0)
            int r4 = r4 + r10
            int r10 = r9.slotsPerLine
            if (r4 <= r10) goto L9b
            int r3 = r3 + 1
        L9b:
            return r3
        L9c:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "currentItemIndex > itemIndex"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        La8:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "ItemIndex > total count"
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
    }

    public final int getSlotsPerLine() {
            r1 = this;
            int r0 = r1.slotsPerLine
            return r0
    }

    public final int getTotalSize() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent r0 = r1.gridContent
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = r0.getIntervals2()
            int r0 = r0.getSize()
            return r0
    }

    public final void setSlotsPerLine(int r2) {
            r1 = this;
            int r0 = r1.slotsPerLine
            if (r2 == r0) goto L9
            r1.slotsPerLine = r2
            r1.invalidateCache()
        L9:
            return
    }

    public final int spanOf(int r3, int r4) {
            r2 = this;
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider$LazyGridItemSpanScopeImpl r0 = androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider.LazyGridItemSpanScopeImpl.INSTANCE
            r0.setMaxCurrentLineSpan(r4)
            int r4 = r2.slotsPerLine
            r0.setMaxLineSpan(r4)
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent r4 = r2.gridContent
            androidx.compose.foundation.lazy.layout.MutableIntervalList r4 = r4.getIntervals2()
            androidx.compose.foundation.lazy.layout.IntervalList$Interval r4 = r4.get(r3)
            int r1 = r4.getStartIndex()
            int r3 = r3 - r1
            java.lang.Object r4 = r4.getValue()
            androidx.compose.foundation.lazy.grid.LazyGridInterval r4 = (androidx.compose.foundation.lazy.grid.LazyGridInterval) r4
            kotlin.jvm.functions.Function2 r4 = r4.getSpan()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r3 = r4.invoke(r0, r3)
            androidx.compose.foundation.lazy.grid.GridItemSpan r3 = (androidx.compose.foundation.lazy.grid.GridItemSpan) r3
            long r3 = r3.m807unboximpl()
            int r3 = androidx.compose.foundation.lazy.grid.GridItemSpan.m804getCurrentLineSpanimpl(r3)
            return r3
    }
}
