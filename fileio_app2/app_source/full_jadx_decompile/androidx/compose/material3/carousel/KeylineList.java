package androidx.compose.material3.carousel;
/* compiled from: KeylineList.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b\u0005\b\u0000\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B\u0015\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0002\u0010\u0004J\u0011\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0002H\u0096\u0003J\u0017\u0010!\u001a\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0096\u0001J\u0013\u0010$\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0096\u0002J\u000e\u0010'\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020(J\u0011\u0010)\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\tH\u0096\u0003J\u000e\u0010+\u001a\u00020\u00022\u0006\u0010,\u001a\u00020(J\u000e\u0010-\u001a\u00020\u00022\u0006\u0010,\u001a\u00020(J\b\u0010.\u001a\u00020\tH\u0016J\u0011\u0010/\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0002H\u0096\u0001J\t\u00100\u001a\u00020\u001fH\u0096\u0001J\u0006\u00101\u001a\u00020\u001fJ\u000e\u00102\u001a\u00020\u001f2\u0006\u00103\u001a\u00020(J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000205H\u0096\u0003J\u000e\u00106\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020(J\u0011\u00107\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0002H\u0096\u0001J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000209H\u0096\u0001J\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u0002092\u0006\u0010*\u001a\u00020\tH\u0096\u0001J\u001f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\tH\u0096\u0001R\u0011\u0010\u0005\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0011\u0010\u0018\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000bR\u0012\u0010\u001c\u001a\u00020\tX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000b¨\u0006>"}, d2 = {"Landroidx/compose/material3/carousel/KeylineList;", "", "Landroidx/compose/material3/carousel/Keyline;", "keylines", "(Ljava/util/List;)V", "firstFocal", "getFirstFocal", "()Landroidx/compose/material3/carousel/Keyline;", "firstFocalIndex", "", "getFirstFocalIndex", "()I", "firstNonAnchor", "getFirstNonAnchor", "firstNonAnchorIndex", "getFirstNonAnchorIndex", "lastFocal", "getLastFocal", "lastFocalIndex", "getLastFocalIndex", "lastNonAnchor", "getLastNonAnchor", "lastNonAnchorIndex", "getLastNonAnchorIndex", "pivot", "getPivot", "pivotIndex", "getPivotIndex", "size", "getSize", "contains", "", "element", "containsAll", "elements", "", "equals", "other", "", "firstIndexAfterFocalRangeWithSize", "", "get", "index", "getKeylineAfter", "unadjustedOffset", "getKeylineBefore", "hashCode", "indexOf", "isEmpty", "isFirstFocalItemAtStartOfContainer", "isLastFocalItemAtEndOfContainer", "carouselMainAxisSize", "iterator", "", "lastIndexBeforeFocalRangeWithSize", "lastIndexOf", "listIterator", "", "subList", "fromIndex", "toIndex", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeylineList implements java.util.List<androidx.compose.material3.carousel.Keyline>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 0;
    public static final androidx.compose.material3.carousel.KeylineList.Companion Companion = null;
    private static final androidx.compose.material3.carousel.KeylineList Empty = null;
    private final /* synthetic */ java.util.List<androidx.compose.material3.carousel.Keyline> $$delegate_0;
    private final int firstFocalIndex;
    private final int firstNonAnchorIndex;
    private final int lastFocalIndex;
    private final int lastNonAnchorIndex;
    private final int pivotIndex;

    /* compiled from: KeylineList.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/carousel/KeylineList$Companion;", "", "()V", "Empty", "Landroidx/compose/material3/carousel/KeylineList;", "getEmpty", "()Landroidx/compose/material3/carousel/KeylineList;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.material3.carousel.KeylineList getEmpty() {
                r1 = this;
                androidx.compose.material3.carousel.KeylineList r0 = androidx.compose.material3.carousel.KeylineList.access$getEmpty$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.carousel.KeylineList$Companion r0 = new androidx.compose.material3.carousel.KeylineList$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.carousel.KeylineList.Companion = r0
            r0 = 8
            androidx.compose.material3.carousel.KeylineList.$stable = r0
            androidx.compose.material3.carousel.KeylineList r0 = new androidx.compose.material3.carousel.KeylineList
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            r0.<init>(r1)
            androidx.compose.material3.carousel.KeylineList.Empty = r0
            return
    }

    public KeylineList(java.util.List<androidx.compose.material3.carousel.Keyline> r6) {
            r5 = this;
            r5.<init>()
            r5.$$delegate_0 = r6
            r6 = r5
            java.util.List r6 = (java.util.List) r6
            java.util.Iterator r0 = r6.iterator()
            r1 = 0
            r2 = r1
        Le:
            boolean r3 = r0.hasNext()
            r4 = -1
            if (r3 == 0) goto L25
            java.lang.Object r3 = r0.next()
            androidx.compose.material3.carousel.Keyline r3 = (androidx.compose.material3.carousel.Keyline) r3
            boolean r3 = r3.isPivot()
            if (r3 == 0) goto L22
            goto L26
        L22:
            int r2 = r2 + 1
            goto Le
        L25:
            r2 = r4
        L26:
            r5.pivotIndex = r2
            java.util.Iterator r0 = r6.iterator()
            r2 = r1
        L2d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L43
            java.lang.Object r3 = r0.next()
            androidx.compose.material3.carousel.Keyline r3 = (androidx.compose.material3.carousel.Keyline) r3
            boolean r3 = r3.isAnchor()
            if (r3 != 0) goto L40
            goto L44
        L40:
            int r2 = r2 + 1
            goto L2d
        L43:
            r2 = r4
        L44:
            r5.firstNonAnchorIndex = r2
            int r0 = r6.size()
            java.util.ListIterator r0 = r6.listIterator(r0)
        L4e:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r0.previous()
            androidx.compose.material3.carousel.Keyline r2 = (androidx.compose.material3.carousel.Keyline) r2
            boolean r2 = r2.isAnchor()
            if (r2 != 0) goto L4e
            int r0 = r0.nextIndex()
            goto L66
        L65:
            r0 = r4
        L66:
            r5.lastNonAnchorIndex = r0
            java.util.Iterator r0 = r6.iterator()
        L6c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L82
            java.lang.Object r2 = r0.next()
            androidx.compose.material3.carousel.Keyline r2 = (androidx.compose.material3.carousel.Keyline) r2
            boolean r2 = r2.isFocal()
            if (r2 == 0) goto L7f
            goto L83
        L7f:
            int r1 = r1 + 1
            goto L6c
        L82:
            r1 = r4
        L83:
            r5.firstFocalIndex = r1
            int r0 = r6.size()
            java.util.ListIterator r6 = r6.listIterator(r0)
        L8d:
            boolean r0 = r6.hasPrevious()
            if (r0 == 0) goto La3
            java.lang.Object r0 = r6.previous()
            androidx.compose.material3.carousel.Keyline r0 = (androidx.compose.material3.carousel.Keyline) r0
            boolean r0 = r0.isFocal()
            if (r0 == 0) goto L8d
            int r4 = r6.nextIndex()
        La3:
            r5.lastFocalIndex = r4
            return
    }

    public static final /* synthetic */ androidx.compose.material3.carousel.KeylineList access$getEmpty$cp() {
            androidx.compose.material3.carousel.KeylineList r0 = androidx.compose.material3.carousel.KeylineList.Empty
            return r0
    }

    /* renamed from: add  reason: avoid collision after fix types in other method */
    public void add2(int r1, androidx.compose.material3.carousel.Keyline r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, androidx.compose.material3.carousel.Keyline r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    public boolean add(androidx.compose.material3.carousel.Keyline r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public boolean addAll(int r1, java.util.Collection<? extends androidx.compose.material3.carousel.Keyline> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection<? extends androidx.compose.material3.carousel.Keyline> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }

    public boolean contains(androidx.compose.material3.carousel.Keyline r2) {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.material3.carousel.Keyline
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.material3.carousel.Keyline r2 = (androidx.compose.material3.carousel.Keyline) r2
            boolean r2 = r1.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.material3.carousel.KeylineList
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r7.size()
            androidx.compose.material3.carousel.KeylineList r8 = (androidx.compose.material3.carousel.KeylineList) r8
            int r3 = r8.size()
            if (r1 == r3) goto L17
            return r2
        L17:
            r1 = r7
            java.util.List r1 = (java.util.List) r1
            int r3 = r1.size()
            r4 = r2
        L1f:
            if (r4 >= r3) goto L35
            java.lang.Object r5 = r1.get(r4)
            androidx.compose.material3.carousel.Keyline r5 = (androidx.compose.material3.carousel.Keyline) r5
            androidx.compose.material3.carousel.Keyline r6 = r8.get(r4)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto L32
            return r2
        L32:
            int r4 = r4 + 1
            goto L1f
        L35:
            return r0
    }

    public final int firstIndexAfterFocalRangeWithSize(float r5) {
            r4 = this;
            int r0 = r4.lastFocalIndex
            r1 = r4
            java.util.List r1 = (java.util.List) r1
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            kotlin.ranges.IntRange r3 = new kotlin.ranges.IntRange
            r3.<init>(r0, r2)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r0 = r3.iterator()
        L14:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r0.next()
            r3 = r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            androidx.compose.material3.carousel.Keyline r3 = r4.get(r3)
            float r3 = r3.getSize()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L14
            goto L33
        L32:
            r2 = 0
        L33:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L3c
            int r5 = r2.intValue()
            goto L40
        L3c:
            int r5 = kotlin.collections.CollectionsKt.getLastIndex(r1)
        L40:
            return r5
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public androidx.compose.material3.carousel.Keyline get(int r2) {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.material3.carousel.Keyline r2 = (androidx.compose.material3.carousel.Keyline) r2
            return r2
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.material3.carousel.Keyline get(int r1) {
            r0 = this;
            androidx.compose.material3.carousel.Keyline r1 = r0.get(r1)
            return r1
    }

    public final androidx.compose.material3.carousel.Keyline getFirstFocal() {
            r2 = this;
            r0 = r2
            java.util.List r0 = (java.util.List) r0
            int r1 = r2.firstFocalIndex
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            androidx.compose.material3.carousel.Keyline r0 = (androidx.compose.material3.carousel.Keyline) r0
            if (r0 == 0) goto Le
            return r0
        Le:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "All KeylineLists must have at least one focal keyline"
            r0.<init>(r1)
            throw r0
    }

    public final int getFirstFocalIndex() {
            r1 = this;
            int r0 = r1.firstFocalIndex
            return r0
    }

    public final androidx.compose.material3.carousel.Keyline getFirstNonAnchor() {
            r1 = this;
            int r0 = r1.firstNonAnchorIndex
            androidx.compose.material3.carousel.Keyline r0 = r1.get(r0)
            return r0
    }

    public final int getFirstNonAnchorIndex() {
            r1 = this;
            int r0 = r1.firstNonAnchorIndex
            return r0
    }

    public final androidx.compose.material3.carousel.Keyline getKeylineAfter(float r6) {
            r5 = this;
            r0 = r5
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
        L8:
            if (r2 >= r1) goto L1d
            java.lang.Object r3 = r0.get(r2)
            r4 = r3
            androidx.compose.material3.carousel.Keyline r4 = (androidx.compose.material3.carousel.Keyline) r4
            float r4 = r4.getUnadjustedOffset()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L1a
            goto L1e
        L1a:
            int r2 = r2 + 1
            goto L8
        L1d:
            r3 = 0
        L1e:
            androidx.compose.material3.carousel.Keyline r3 = (androidx.compose.material3.carousel.Keyline) r3
            if (r3 != 0) goto L29
            java.lang.Object r6 = kotlin.collections.CollectionsKt.last(r0)
            r3 = r6
            androidx.compose.material3.carousel.Keyline r3 = (androidx.compose.material3.carousel.Keyline) r3
        L29:
            return r3
    }

    public final androidx.compose.material3.carousel.Keyline getKeylineBefore(float r4) {
            r3 = this;
            int r0 = r3.size()
            int r0 = r0 + (-1)
            if (r0 < 0) goto L1c
        L8:
            int r1 = r0 + (-1)
            androidx.compose.material3.carousel.Keyline r0 = r3.get(r0)
            float r2 = r0.getUnadjustedOffset()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L17
            return r0
        L17:
            if (r1 >= 0) goto L1a
            goto L1c
        L1a:
            r0 = r1
            goto L8
        L1c:
            r4 = r3
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r4 = kotlin.collections.CollectionsKt.first(r4)
            androidx.compose.material3.carousel.Keyline r4 = (androidx.compose.material3.carousel.Keyline) r4
            return r4
    }

    public final androidx.compose.material3.carousel.Keyline getLastFocal() {
            r2 = this;
            r0 = r2
            java.util.List r0 = (java.util.List) r0
            int r1 = r2.lastFocalIndex
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r1)
            androidx.compose.material3.carousel.Keyline r0 = (androidx.compose.material3.carousel.Keyline) r0
            if (r0 == 0) goto Le
            return r0
        Le:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "All KeylineLists must have at least one focal keyline"
            r0.<init>(r1)
            throw r0
    }

    public final int getLastFocalIndex() {
            r1 = this;
            int r0 = r1.lastFocalIndex
            return r0
    }

    public final androidx.compose.material3.carousel.Keyline getLastNonAnchor() {
            r1 = this;
            int r0 = r1.lastNonAnchorIndex
            androidx.compose.material3.carousel.Keyline r0 = r1.get(r0)
            return r0
    }

    public final int getLastNonAnchorIndex() {
            r1 = this;
            int r0 = r1.lastNonAnchorIndex
            return r0
    }

    public final androidx.compose.material3.carousel.Keyline getPivot() {
            r1 = this;
            int r0 = r1.pivotIndex
            androidx.compose.material3.carousel.Keyline r0 = r1.get(r0)
            return r0
    }

    public final int getPivotIndex() {
            r1 = this;
            int r0 = r1.pivotIndex
            return r0
    }

    public int getSize() {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            int r0 = r0.size()
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
            r5 = this;
            r0 = r5
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L9:
            if (r2 >= r1) goto L1b
            java.lang.Object r4 = r0.get(r2)
            androidx.compose.material3.carousel.Keyline r4 = (androidx.compose.material3.carousel.Keyline) r4
            int r4 = r4.hashCode()
            int r4 = r4 * 31
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L9
        L1b:
            return r3
    }

    public int indexOf(androidx.compose.material3.carousel.Keyline r2) {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            int r2 = r0.indexOf(r2)
            return r2
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.material3.carousel.Keyline
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            androidx.compose.material3.carousel.Keyline r2 = (androidx.compose.material3.carousel.Keyline) r2
            int r2 = r1.indexOf(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            boolean r0 = r0.isEmpty()
            return r0
    }

    public final boolean isFirstFocalItemAtStartOfContainer() {
            r3 = this;
            androidx.compose.material3.carousel.Keyline r0 = r3.getFirstFocal()
            float r0 = r0.getOffset()
            androidx.compose.material3.carousel.Keyline r1 = r3.getFirstFocal()
            float r1 = r1.getSize()
            r2 = 2
            float r2 = (float) r2
            float r1 = r1 / r2
            float r0 = r0 - r1
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L29
            androidx.compose.material3.carousel.Keyline r0 = r3.getFirstFocal()
            androidx.compose.material3.carousel.Keyline r1 = r3.getFirstNonAnchor()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L29
            r0 = 1
            goto L2a
        L29:
            r0 = 0
        L2a:
            return r0
    }

    public final boolean isLastFocalItemAtEndOfContainer(float r4) {
            r3 = this;
            androidx.compose.material3.carousel.Keyline r0 = r3.getLastFocal()
            float r0 = r0.getOffset()
            androidx.compose.material3.carousel.Keyline r1 = r3.getLastFocal()
            float r1 = r1.getSize()
            r2 = 2
            float r2 = (float) r2
            float r1 = r1 / r2
            float r0 = r0 + r1
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 > 0) goto L28
            androidx.compose.material3.carousel.Keyline r4 = r3.getLastFocal()
            androidx.compose.material3.carousel.Keyline r0 = r3.getLastNonAnchor()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L28
            r4 = 1
            goto L29
        L28:
            r4 = 0
        L29:
            return r4
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<androidx.compose.material3.carousel.Keyline> iterator() {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            java.util.Iterator r0 = r0.iterator()
            return r0
    }

    public final int lastIndexBeforeFocalRangeWithSize(float r5) {
            r4 = this;
            int r0 = r4.firstFocalIndex
            int r0 = r0 + (-1)
            r1 = 0
            kotlin.ranges.IntProgression r0 = kotlin.ranges.RangesKt.downTo(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r0.next()
            r3 = r2
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            androidx.compose.material3.carousel.Keyline r3 = r4.get(r3)
            float r3 = r3.getSize()
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto Lf
            goto L2e
        L2d:
            r2 = 0
        L2e:
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L36
            int r1 = r2.intValue()
        L36:
            return r1
    }

    public int lastIndexOf(androidx.compose.material3.carousel.Keyline r2) {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            int r2 = r0.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.material3.carousel.Keyline
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            androidx.compose.material3.carousel.Keyline r2 = (androidx.compose.material3.carousel.Keyline) r2
            int r2 = r1.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public java.util.ListIterator<androidx.compose.material3.carousel.Keyline> listIterator() {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            java.util.ListIterator r0 = r0.listIterator()
            return r0
    }

    @Override // java.util.List
    public java.util.ListIterator<androidx.compose.material3.carousel.Keyline> listIterator(int r2) {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            java.util.ListIterator r2 = r0.listIterator(r2)
            return r2
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public androidx.compose.material3.carousel.Keyline remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.material3.carousel.Keyline remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public void replaceAll(java.util.function.UnaryOperator<androidx.compose.material3.carousel.Keyline> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    /* renamed from: set  reason: avoid collision after fix types in other method */
    public androidx.compose.material3.carousel.Keyline set2(int r1, androidx.compose.material3.carousel.Keyline r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.material3.carousel.Keyline set(int r1, androidx.compose.material3.carousel.Keyline r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    @Override // java.util.List
    public void sort(java.util.Comparator<? super androidx.compose.material3.carousel.Keyline> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public java.util.List<androidx.compose.material3.carousel.Keyline> subList(int r2, int r3) {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.Keyline> r0 = r1.$$delegate_0
            java.util.List r2 = r0.subList(r2, r3)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public java.lang.Object[] toArray() {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r0 = kotlin.jvm.internal.CollectionToArray.toArray(r0)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] r2) {
            r1 = this;
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
            return r2
    }
}
