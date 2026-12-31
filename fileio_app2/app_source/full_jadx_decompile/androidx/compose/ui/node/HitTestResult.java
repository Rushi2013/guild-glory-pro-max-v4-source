package androidx.compose.ui.node;
/* compiled from: HitTestResult.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\n\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002=>B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0011\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\u001b\u001a\u00020\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\u0015\u0010\u001f\u001a\u00020 H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0007H\u0096\u0002J\u0006\u0010%\u001a\u00020\tJ$\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170*J,\u0010+\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00022\u0006\u0010,\u001a\u00020-2\u0006\u0010(\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170*J\u0010\u0010.\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\b\u0010/\u001a\u00020\tH\u0016J\u0016\u00100\u001a\u00020\t2\u0006\u0010,\u001a\u00020-2\u0006\u0010(\u001a\u00020\tJ\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000202H\u0096\u0002J\u0010\u00103\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\u000e\u00104\u001a\b\u0012\u0004\u0012\u00020\u000205H\u0016J\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u0002052\u0006\u0010$\u001a\u00020\u0007H\u0016J\b\u00106\u001a\u00020\u0017H\u0002J\u0017\u00107\u001a\u00020\u00172\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00170*H\u0086\bJ,\u00109\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00022\u0006\u0010,\u001a\u00020-2\u0006\u0010(\u001a\u00020\t2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170*J\u001e\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u0007H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0015\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006?"}, d2 = {"Landroidx/compose/ui/node/HitTestResult;", "", "Landroidx/compose/ui/Modifier$Node;", "()V", "distanceFromEdgeAndInLayer", "", "hitDepth", "", "shouldSharePointerInputWithSibling", "", "getShouldSharePointerInputWithSibling", "()Z", "setShouldSharePointerInputWithSibling", "(Z)V", "<set-?>", "size", "getSize", "()I", "values", "", "", "[Ljava/lang/Object;", "acceptHits", "", "clear", "contains", "element", "containsAll", "elements", "", "ensureContainerSize", "findBestHitDistance", "Landroidx/compose/ui/node/DistanceAndInLayer;", "findBestHitDistance-ptXAw2c", "()J", "get", "index", "hasHit", "hit", "node", "isInLayer", "childHitTest", "Lkotlin/Function0;", "hitInMinimumTouchTarget", "distanceFromEdge", "", "indexOf", "isEmpty", "isHitInMinimumTouchTargetBetter", "iterator", "", "lastIndexOf", "listIterator", "", "resizeToHitDepth", "siblingHits", "block", "speculativeHit", "subList", "fromIndex", "toIndex", "HitTestResultIterator", "SubList", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HitTestResult implements java.util.List<androidx.compose.ui.Modifier.Node>, kotlin.jvm.internal.markers.KMappedMarker {
    public static final int $stable = 8;
    private long[] distanceFromEdgeAndInLayer;
    private int hitDepth;
    private boolean shouldSharePointerInputWithSibling;
    private int size;
    private java.lang.Object[] values;

    /* compiled from: HitTestResult.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u000fH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\t\u0010\u0011\u001a\u00020\u0002H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0016J\b\u0010\u0013\u001a\u00020\u0002H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/node/HitTestResult$HitTestResultIterator;", "", "Landroidx/compose/ui/Modifier$Node;", "index", "", "minIndex", "maxIndex", "(Landroidx/compose/ui/node/HitTestResult;III)V", "getIndex", "()I", "setIndex", "(I)V", "getMaxIndex", "getMinIndex", "hasNext", "", "hasPrevious", "next", "nextIndex", "previous", "previousIndex", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class HitTestResultIterator implements java.util.ListIterator<androidx.compose.ui.Modifier.Node>, kotlin.jvm.internal.markers.KMappedMarker {
        private int index;
        private final int maxIndex;
        private final int minIndex;
        final /* synthetic */ androidx.compose.ui.node.HitTestResult this$0;

        public HitTestResultIterator(androidx.compose.ui.node.HitTestResult r1, int r2, int r3, int r4) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.index = r2
                r0.minIndex = r3
                r0.maxIndex = r4
                return
        }

        public /* synthetic */ HitTestResultIterator(androidx.compose.ui.node.HitTestResult r2, int r3, int r4, int r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
                r1 = this;
                r7 = r6 & 1
                r0 = 0
                if (r7 == 0) goto L6
                r3 = r0
            L6:
                r7 = r6 & 2
                if (r7 == 0) goto Lb
                r4 = r0
            Lb:
                r6 = r6 & 4
                if (r6 == 0) goto L13
                int r5 = r2.size()
            L13:
                r1.<init>(r2, r3, r4, r5)
                return
        }

        /* renamed from: add  reason: avoid collision after fix types in other method */
        public void add2(androidx.compose.ui.Modifier.Node r2) {
                r1 = this;
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r2.<init>(r0)
                throw r2
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(androidx.compose.ui.Modifier.Node r2) {
                r1 = this;
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r2.<init>(r0)
                throw r2
        }

        public final int getIndex() {
                r1 = this;
                int r0 = r1.index
                return r0
        }

        public final int getMaxIndex() {
                r1 = this;
                int r0 = r1.maxIndex
                return r0
        }

        public final int getMinIndex() {
                r1 = this;
                int r0 = r1.minIndex
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
                r2 = this;
                int r0 = r2.index
                int r1 = r2.maxIndex
                if (r0 >= r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
                r2 = this;
                int r0 = r2.index
                int r1 = r2.minIndex
                if (r0 <= r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public androidx.compose.ui.Modifier.Node next() {
                r3 = this;
                androidx.compose.ui.node.HitTestResult r0 = r3.this$0
                java.lang.Object[] r0 = androidx.compose.ui.node.HitTestResult.access$getValues$p(r0)
                int r1 = r3.index
                int r2 = r1 + 1
                r3.index = r2
                r0 = r0[r1]
                java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public /* bridge */ /* synthetic */ java.lang.Object next() {
                r1 = this;
                androidx.compose.ui.Modifier$Node r0 = r1.next()
                return r0
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
                r2 = this;
                int r0 = r2.index
                int r1 = r2.minIndex
                int r0 = r0 - r1
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.ListIterator
        public androidx.compose.ui.Modifier.Node previous() {
                r2 = this;
                androidx.compose.ui.node.HitTestResult r0 = r2.this$0
                java.lang.Object[] r0 = androidx.compose.ui.node.HitTestResult.access$getValues$p(r0)
                int r1 = r2.index
                int r1 = r1 + (-1)
                r2.index = r1
                r0 = r0[r1]
                java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
                androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
                return r0
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node previous() {
                r1 = this;
                androidx.compose.ui.Modifier$Node r0 = r1.previous()
                return r0
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
                r2 = this;
                int r0 = r2.index
                int r1 = r2.minIndex
                int r0 = r0 - r1
                int r0 = r0 + (-1)
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
                r2 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "Operation is not supported for read-only collection"
                r0.<init>(r1)
                throw r0
        }

        /* renamed from: set  reason: avoid collision after fix types in other method */
        public void set2(androidx.compose.ui.Modifier.Node r2) {
                r1 = this;
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r2.<init>(r0)
                throw r2
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(androidx.compose.ui.Modifier.Node r2) {
                r1 = this;
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r2.<init>(r0)
                throw r2
        }

        public final void setIndex(int r1) {
                r0 = this;
                r0.index = r1
                return
        }
    }

    /* compiled from: HitTestResult.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010*\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0002H\u0096\u0002J\u0016\u0010\u000f\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0016J\u0011\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0004H\u0096\u0002J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096\u0002J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0004H\u0016J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004H\u0016R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\b¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/node/HitTestResult$SubList;", "", "Landroidx/compose/ui/Modifier$Node;", "minIndex", "", "maxIndex", "(Landroidx/compose/ui/node/HitTestResult;II)V", "getMaxIndex", "()I", "getMinIndex", "size", "getSize", "contains", "", "element", "containsAll", "elements", "", "get", "index", "indexOf", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "subList", "fromIndex", "toIndex", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class SubList implements java.util.List<androidx.compose.ui.Modifier.Node>, kotlin.jvm.internal.markers.KMappedMarker {
        private final int maxIndex;
        private final int minIndex;
        final /* synthetic */ androidx.compose.ui.node.HitTestResult this$0;

        public SubList(androidx.compose.ui.node.HitTestResult r1, int r2, int r3) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.minIndex = r2
                r0.maxIndex = r3
                return
        }

        /* renamed from: add  reason: avoid collision after fix types in other method */
        public void add2(int r1, androidx.compose.ui.Modifier.Node r2) {
                r0 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "Operation is not supported for read-only collection"
                r1.<init>(r2)
                throw r1
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int r1, androidx.compose.ui.Modifier.Node r2) {
                r0 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "Operation is not supported for read-only collection"
                r1.<init>(r2)
                throw r1
        }

        public boolean add(androidx.compose.ui.Modifier.Node r2) {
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
        public boolean addAll(int r1, java.util.Collection<? extends androidx.compose.ui.Modifier.Node> r2) {
                r0 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "Operation is not supported for read-only collection"
                r1.<init>(r2)
                throw r1
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(java.util.Collection<? extends androidx.compose.ui.Modifier.Node> r2) {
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

        public boolean contains(androidx.compose.ui.Modifier.Node r2) {
                r1 = this;
                int r2 = r1.indexOf(r2)
                r0 = -1
                if (r2 == r0) goto L9
                r2 = 1
                goto La
            L9:
                r2 = 0
            La:
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.ui.Modifier.Node
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L6:
                androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
                boolean r2 = r1.contains(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L6:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1a
                java.lang.Object r0 = r2.next()
                androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
                boolean r0 = r1.contains(r0)
                if (r0 != 0) goto L6
                r2 = 0
                return r2
            L1a:
                r2 = 1
                return r2
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.List
        public androidx.compose.ui.Modifier.Node get(int r3) {
                r2 = this;
                androidx.compose.ui.node.HitTestResult r0 = r2.this$0
                java.lang.Object[] r0 = androidx.compose.ui.node.HitTestResult.access$getValues$p(r0)
                int r1 = r2.minIndex
                int r3 = r3 + r1
                r3 = r0[r3]
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
                return r3
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node get(int r1) {
                r0 = this;
                androidx.compose.ui.Modifier$Node r1 = r0.get(r1)
                return r1
        }

        public final int getMaxIndex() {
                r1 = this;
                int r0 = r1.maxIndex
                return r0
        }

        public final int getMinIndex() {
                r1 = this;
                int r0 = r1.minIndex
                return r0
        }

        public int getSize() {
                r2 = this;
                int r0 = r2.maxIndex
                int r1 = r2.minIndex
                int r0 = r0 - r1
                return r0
        }

        public int indexOf(androidx.compose.ui.Modifier.Node r4) {
                r3 = this;
                int r0 = r3.minIndex
                int r1 = r3.maxIndex
                if (r0 > r1) goto L1d
            L6:
                androidx.compose.ui.node.HitTestResult r2 = r3.this$0
                java.lang.Object[] r2 = androidx.compose.ui.node.HitTestResult.access$getValues$p(r2)
                r2 = r2[r0]
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L18
                int r4 = r3.minIndex
                int r0 = r0 - r4
                return r0
            L18:
                if (r0 == r1) goto L1d
                int r0 = r0 + 1
                goto L6
            L1d:
                r4 = -1
                return r4
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.ui.Modifier.Node
                if (r0 != 0) goto L6
                r2 = -1
                return r2
            L6:
                androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
                int r2 = r1.indexOf(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
                r1 = this;
                int r0 = r1.size()
                if (r0 != 0) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<androidx.compose.ui.Modifier.Node> iterator() {
                r4 = this;
                androidx.compose.ui.node.HitTestResult$HitTestResultIterator r0 = new androidx.compose.ui.node.HitTestResult$HitTestResultIterator
                androidx.compose.ui.node.HitTestResult r1 = r4.this$0
                int r2 = r4.minIndex
                int r3 = r4.maxIndex
                r0.<init>(r1, r2, r2, r3)
                java.util.Iterator r0 = (java.util.Iterator) r0
                return r0
        }

        public int lastIndexOf(androidx.compose.ui.Modifier.Node r4) {
                r3 = this;
                int r0 = r3.maxIndex
                int r1 = r3.minIndex
                if (r1 > r0) goto L1d
            L6:
                androidx.compose.ui.node.HitTestResult r2 = r3.this$0
                java.lang.Object[] r2 = androidx.compose.ui.node.HitTestResult.access$getValues$p(r2)
                r2 = r2[r0]
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L18
                int r4 = r3.minIndex
                int r0 = r0 - r4
                return r0
            L18:
                if (r0 == r1) goto L1d
                int r0 = r0 + (-1)
                goto L6
            L1d:
                r4 = -1
                return r4
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
                r1 = this;
                boolean r0 = r2 instanceof androidx.compose.ui.Modifier.Node
                if (r0 != 0) goto L6
                r2 = -1
                return r2
            L6:
                androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
                int r2 = r1.lastIndexOf(r2)
                return r2
        }

        @Override // java.util.List
        public java.util.ListIterator<androidx.compose.ui.Modifier.Node> listIterator() {
                r4 = this;
                androidx.compose.ui.node.HitTestResult$HitTestResultIterator r0 = new androidx.compose.ui.node.HitTestResult$HitTestResultIterator
                androidx.compose.ui.node.HitTestResult r1 = r4.this$0
                int r2 = r4.minIndex
                int r3 = r4.maxIndex
                r0.<init>(r1, r2, r2, r3)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public java.util.ListIterator<androidx.compose.ui.Modifier.Node> listIterator(int r5) {
                r4 = this;
                androidx.compose.ui.node.HitTestResult$HitTestResultIterator r0 = new androidx.compose.ui.node.HitTestResult$HitTestResultIterator
                androidx.compose.ui.node.HitTestResult r1 = r4.this$0
                int r2 = r4.minIndex
                int r5 = r5 + r2
                int r3 = r4.maxIndex
                r0.<init>(r1, r5, r2, r3)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.List
        public androidx.compose.ui.Modifier.Node remove(int r2) {
                r1 = this;
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r2.<init>(r0)
                throw r2
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node remove(int r2) {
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
        public void replaceAll(java.util.function.UnaryOperator<androidx.compose.ui.Modifier.Node> r2) {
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
        public androidx.compose.ui.Modifier.Node set2(int r1, androidx.compose.ui.Modifier.Node r2) {
                r0 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r2 = "Operation is not supported for read-only collection"
                r1.<init>(r2)
                throw r1
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node set(int r1, androidx.compose.ui.Modifier.Node r2) {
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
        public void sort(java.util.Comparator<? super androidx.compose.ui.Modifier.Node> r2) {
                r1 = this;
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r2.<init>(r0)
                throw r2
        }

        @Override // java.util.List
        public java.util.List<androidx.compose.ui.Modifier.Node> subList(int r4, int r5) {
                r3 = this;
                androidx.compose.ui.node.HitTestResult$SubList r0 = new androidx.compose.ui.node.HitTestResult$SubList
                androidx.compose.ui.node.HitTestResult r1 = r3.this$0
                int r2 = r3.minIndex
                int r4 = r4 + r2
                int r2 = r2 + r5
                r0.<init>(r1, r4, r2)
                java.util.List r0 = (java.util.List) r0
                return r0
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

    static {
            return
    }

    public HitTestResult() {
            r2 = this;
            r2.<init>()
            r0 = 16
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2.values = r1
            long[] r0 = new long[r0]
            r2.distanceFromEdgeAndInLayer = r0
            r0 = -1
            r2.hitDepth = r0
            r0 = 1
            r2.shouldSharePointerInputWithSibling = r0
            return
    }

    public static final /* synthetic */ int access$getHitDepth$p(androidx.compose.ui.node.HitTestResult r0) {
            int r0 = r0.hitDepth
            return r0
    }

    public static final /* synthetic */ java.lang.Object[] access$getValues$p(androidx.compose.ui.node.HitTestResult r0) {
            java.lang.Object[] r0 = r0.values
            return r0
    }

    public static final /* synthetic */ void access$setHitDepth$p(androidx.compose.ui.node.HitTestResult r0, int r1) {
            r0.hitDepth = r1
            return
    }

    private final void ensureContainerSize() {
            r3 = this;
            int r0 = r3.hitDepth
            java.lang.Object[] r1 = r3.values
            int r2 = r1.length
            if (r0 < r2) goto L20
            int r0 = r1.length
            int r0 = r0 + 16
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r3.values = r1
            long[] r1 = r3.distanceFromEdgeAndInLayer
            long[] r0 = java.util.Arrays.copyOf(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r3.distanceFromEdgeAndInLayer = r0
        L20:
            return
    }

    /* renamed from: findBestHitDistance-ptXAw2c  reason: not valid java name */
    private final long m5318findBestHitDistanceptXAw2c() {
            r7 = this;
            r0 = 2139095040(0x7f800000, float:Infinity)
            r1 = 0
            long r0 = androidx.compose.ui.node.HitTestResultKt.access$DistanceAndInLayer(r0, r1)
            int r2 = r7.hitDepth
            int r2 = r2 + 1
            r3 = r7
            java.util.List r3 = (java.util.List) r3
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r3)
            if (r2 > r3) goto L38
        L14:
            long[] r4 = r7.distanceFromEdgeAndInLayer
            r5 = r4[r2]
            long r4 = androidx.compose.ui.node.DistanceAndInLayer.m5310constructorimpl(r5)
            int r6 = androidx.compose.ui.node.DistanceAndInLayer.m5309compareToS_HNhKs(r4, r0)
            if (r6 >= 0) goto L23
            r0 = r4
        L23:
            float r4 = androidx.compose.ui.node.DistanceAndInLayer.m5313getDistanceimpl(r0)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 >= 0) goto L33
            boolean r4 = androidx.compose.ui.node.DistanceAndInLayer.m5315isInLayerimpl(r0)
            if (r4 == 0) goto L33
            return r0
        L33:
            if (r2 == r3) goto L38
            int r2 = r2 + 1
            goto L14
        L38:
            return r0
    }

    private final void resizeToHitDepth() {
            r4 = this;
            int r0 = r4.hitDepth
            int r0 = r0 + 1
            r1 = r4
            java.util.List r1 = (java.util.List) r1
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            if (r0 > r1) goto L17
        Ld:
            java.lang.Object[] r2 = r4.values
            r3 = 0
            r2[r0] = r3
            if (r0 == r1) goto L17
            int r0 = r0 + 1
            goto Ld
        L17:
            int r0 = r4.hitDepth
            int r0 = r0 + 1
            r4.size = r0
            return
    }

    public final void acceptHits() {
            r1 = this;
            int r0 = r1.size()
            int r0 = r0 + (-1)
            r1.hitDepth = r0
            return
    }

    /* renamed from: add  reason: avoid collision after fix types in other method */
    public void add2(int r1, androidx.compose.ui.Modifier.Node r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int r1, androidx.compose.ui.Modifier.Node r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    public boolean add(androidx.compose.ui.Modifier.Node r2) {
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
    public boolean addAll(int r1, java.util.Collection<? extends androidx.compose.ui.Modifier.Node> r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(java.util.Collection<? extends androidx.compose.ui.Modifier.Node> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r1 = this;
            r0 = -1
            r1.hitDepth = r0
            r1.resizeToHitDepth()
            r0 = 1
            r1.shouldSharePointerInputWithSibling = r0
            return
    }

    public boolean contains(androidx.compose.ui.Modifier.Node r2) {
            r1 = this;
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 == r0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.Modifier.Node
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            boolean r2 = r1.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
            r1 = this;
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r2.next()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L1a:
            r2 = 1
            return r2
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public androidx.compose.ui.Modifier.Node get(int r2) {
            r1 = this;
            java.lang.Object[] r0 = r1.values
            r2 = r0[r2]
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            return r2
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node get(int r1) {
            r0 = this;
            androidx.compose.ui.Modifier$Node r1 = r0.get(r1)
            return r1
    }

    public final boolean getShouldSharePointerInputWithSibling() {
            r1 = this;
            boolean r0 = r1.shouldSharePointerInputWithSibling
            return r0
    }

    public int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final boolean hasHit() {
            r4 = this;
            long r0 = r4.m5318findBestHitDistanceptXAw2c()
            float r2 = androidx.compose.ui.node.DistanceAndInLayer.m5313getDistanceimpl(r0)
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 >= 0) goto L15
            boolean r0 = androidx.compose.ui.node.DistanceAndInLayer.m5315isInLayerimpl(r0)
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
    }

    public final void hit(androidx.compose.ui.Modifier.Node r2, boolean r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4) {
            r1 = this;
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.hitInMinimumTouchTarget(r2, r0, r3, r4)
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getCoordinator$ui_release()
            if (r2 == 0) goto L14
            boolean r2 = r2.shouldSharePointerInputWithSiblings()
            if (r2 != 0) goto L14
            r2 = 0
            r1.shouldSharePointerInputWithSibling = r2
        L14:
            return
    }

    public final void hitInMinimumTouchTarget(androidx.compose.ui.Modifier.Node r4, float r5, boolean r6, kotlin.jvm.functions.Function0<kotlin.Unit> r7) {
            r3 = this;
            int r0 = r3.hitDepth
            int r1 = r0 + 1
            r3.hitDepth = r1
            r3.ensureContainerSize()
            java.lang.Object[] r1 = r3.values
            int r2 = r3.hitDepth
            r1[r2] = r4
            long[] r4 = r3.distanceFromEdgeAndInLayer
            long r5 = androidx.compose.ui.node.HitTestResultKt.access$DistanceAndInLayer(r5, r6)
            r4[r2] = r5
            r3.resizeToHitDepth()
            r7.invoke()
            r3.hitDepth = r0
            return
    }

    public int indexOf(androidx.compose.ui.Modifier.Node r4) {
            r3 = this;
            r0 = r3
            java.util.List r0 = (java.util.List) r0
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            if (r0 < 0) goto L1a
            r1 = 0
        La:
            java.lang.Object[] r2 = r3.values
            r2 = r2[r1]
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto L15
            return r1
        L15:
            if (r1 == r0) goto L1a
            int r1 = r1 + 1
            goto La
        L1a:
            r4 = -1
            return r4
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.Modifier.Node
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r2 = r1.indexOf(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
            r1 = this;
            int r0 = r1.size()
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean isHitInMinimumTouchTargetBetter(float r4, boolean r5) {
            r3 = this;
            int r0 = r3.hitDepth
            r1 = r3
            java.util.List r1 = (java.util.List) r1
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            r2 = 1
            if (r0 != r1) goto Ld
            return r2
        Ld:
            long r4 = androidx.compose.ui.node.HitTestResultKt.access$DistanceAndInLayer(r4, r5)
            long r0 = r3.m5318findBestHitDistanceptXAw2c()
            int r4 = androidx.compose.ui.node.DistanceAndInLayer.m5309compareToS_HNhKs(r0, r4)
            if (r4 <= 0) goto L1c
            goto L1d
        L1c:
            r2 = 0
        L1d:
            return r2
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public java.util.Iterator<androidx.compose.ui.Modifier.Node> iterator() {
            r8 = this;
            androidx.compose.ui.node.HitTestResult$HitTestResultIterator r7 = new androidx.compose.ui.node.HitTestResult$HitTestResultIterator
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.Iterator r7 = (java.util.Iterator) r7
            return r7
    }

    public int lastIndexOf(androidx.compose.ui.Modifier.Node r3) {
            r2 = this;
            r0 = r2
            java.util.List r0 = (java.util.List) r0
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
        L7:
            r1 = -1
            if (r1 >= r0) goto L18
            java.lang.Object[] r1 = r2.values
            r1 = r1[r0]
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L15
            return r0
        L15:
            int r0 = r0 + (-1)
            goto L7
        L18:
            return r1
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.Modifier.Node
            if (r0 != 0) goto L6
            r2 = -1
            return r2
        L6:
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            int r2 = r1.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public java.util.ListIterator<androidx.compose.ui.Modifier.Node> listIterator() {
            r8 = this;
            androidx.compose.ui.node.HitTestResult$HitTestResultIterator r7 = new androidx.compose.ui.node.HitTestResult$HitTestResultIterator
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.ListIterator r7 = (java.util.ListIterator) r7
            return r7
    }

    @Override // java.util.List
    public java.util.ListIterator<androidx.compose.ui.Modifier.Node> listIterator(int r9) {
            r8 = this;
            androidx.compose.ui.node.HitTestResult$HitTestResultIterator r7 = new androidx.compose.ui.node.HitTestResult$HitTestResultIterator
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.ListIterator r7 = (java.util.ListIterator) r7
            return r7
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.List
    public androidx.compose.ui.Modifier.Node remove(int r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node remove(int r2) {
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
    public void replaceAll(java.util.function.UnaryOperator<androidx.compose.ui.Modifier.Node> r2) {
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
    public androidx.compose.ui.Modifier.Node set2(int r1, androidx.compose.ui.Modifier.Node r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ androidx.compose.ui.Modifier.Node set(int r1, androidx.compose.ui.Modifier.Node r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Operation is not supported for read-only collection"
            r1.<init>(r2)
            throw r1
    }

    public final void setShouldSharePointerInputWithSibling(boolean r1) {
            r0 = this;
            r0.shouldSharePointerInputWithSibling = r1
            return
    }

    public final void siblingHits(kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r1 = this;
            int r0 = access$getHitDepth$p(r1)
            r2.invoke()
            access$setHitDepth$p(r1, r0)
            return
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
            r1 = this;
            int r0 = r1.getSize()
            return r0
    }

    @Override // java.util.List
    public void sort(java.util.Comparator<? super androidx.compose.ui.Modifier.Node> r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    public final void speculativeHit(androidx.compose.ui.Modifier.Node r6, float r7, boolean r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9) {
            r5 = this;
            int r0 = r5.hitDepth
            r1 = r5
            java.util.List r1 = (java.util.List) r1
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            if (r0 != r2) goto L1c
            r5.hitInMinimumTouchTarget(r6, r7, r8, r9)
            int r6 = r5.hitDepth
            int r6 = r6 + 1
            int r7 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            if (r6 != r7) goto L1b
            r5.resizeToHitDepth()
        L1b:
            return
        L1c:
            long r2 = r5.m5318findBestHitDistanceptXAw2c()
            int r0 = r5.hitDepth
            int r4 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            r5.hitDepth = r4
            r5.hitInMinimumTouchTarget(r6, r7, r8, r9)
            int r6 = r5.hitDepth
            int r6 = r6 + 1
            int r7 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            if (r6 >= r7) goto L63
            long r6 = r5.m5318findBestHitDistanceptXAw2c()
            int r6 = androidx.compose.ui.node.DistanceAndInLayer.m5309compareToS_HNhKs(r2, r6)
            if (r6 <= 0) goto L63
            int r6 = r5.hitDepth
            int r6 = r6 + 1
            int r7 = r0 + 1
            java.lang.Object[] r8 = r5.values
            int r9 = r5.size()
            kotlin.collections.ArraysKt.copyInto(r8, r8, r7, r6, r9)
            long[] r8 = r5.distanceFromEdgeAndInLayer
            int r9 = r5.size()
            kotlin.collections.ArraysKt.copyInto(r8, r8, r7, r6, r9)
            int r6 = r5.size()
            int r6 = r6 + r0
            int r7 = r5.hitDepth
            int r6 = r6 - r7
            int r6 = r6 + (-1)
            r5.hitDepth = r6
        L63:
            r5.resizeToHitDepth()
            r5.hitDepth = r0
            return
    }

    @Override // java.util.List
    public java.util.List<androidx.compose.ui.Modifier.Node> subList(int r2, int r3) {
            r1 = this;
            androidx.compose.ui.node.HitTestResult$SubList r0 = new androidx.compose.ui.node.HitTestResult$SubList
            r0.<init>(r1, r2, r3)
            java.util.List r0 = (java.util.List) r0
            return r0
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
