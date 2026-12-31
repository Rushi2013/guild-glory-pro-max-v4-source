package androidx.compose.ui.layout;
/* compiled from: SubcomposeLayout.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\nJ\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "", "areCompatible", "", "slotId", "reusableSlotId", "getSlotsToRetain", "", "slotIds", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "SlotIdsSet", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface SubcomposeSlotReusePolicy {

    /* compiled from: SubcomposeLayout.kt */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010)\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0019\b\u0000\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0017\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0002\b\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0096\u0003J\u0019\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0096\u0001J\t\u0010\u0014\u001a\u00020\u000bH\u0096\u0001J\u0011\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0016H\u0096\u0002J\u0010\u0010\u0017\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0002J\u001c\u0010\u0018\u001a\u00020\u000b2\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000b0\u001aJ\u0016\u0010\u0018\u001a\u00020\u000b2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u001c\u0010\u001c\u001a\u00020\u000b2\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u000b0\u001aJ\u0016\u0010\u001c\u001a\u00020\u000b2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u0007X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "", "", "set", "", "(Ljava/util/Set;)V", "size", "", "getSize", "()I", "add", "", "slotId", "add$ui_release", "clear", "", "contains", "element", "containsAll", "elements", "isEmpty", "iterator", "", "remove", "removeAll", "predicate", "Lkotlin/Function1;", "slotIds", "retainAll", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class SlotIdsSet implements java.util.Collection<java.lang.Object>, kotlin.jvm.internal.markers.KMappedMarker {
        public static final int $stable = 8;
        private final java.util.Set<java.lang.Object> set;

        static {
                return
        }

        public SlotIdsSet() {
                r2 = this;
                r0 = 0
                r1 = 1
                r2.<init>(r0, r1, r0)
                return
        }

        public SlotIdsSet(java.util.Set<java.lang.Object> r1) {
                r0 = this;
                r0.<init>()
                r0.set = r1
                return
        }

        public /* synthetic */ SlotIdsSet(java.util.Set r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
                r0 = this;
                r2 = r2 & 1
                if (r2 == 0) goto Lb
                java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
                r1.<init>()
                java.util.Set r1 = (java.util.Set) r1
            Lb:
                r0.<init>(r1)
                return
        }

        @Override // java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
                r0 = this;
                boolean r1 = r0.add$ui_release(r1)
                return r1
        }

        public final boolean add$ui_release(java.lang.Object r2) {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                boolean r2 = r0.add(r2)
                return r2
        }

        @Override // java.util.Collection
        public boolean addAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r2.<init>(r0)
                throw r2
        }

        @Override // java.util.Collection
        public final void clear() {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                r0.clear()
                return
        }

        @Override // java.util.Collection
        public boolean contains(java.lang.Object r2) {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                boolean r2 = r0.contains(r2)
                return r2
        }

        @Override // java.util.Collection
        public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                boolean r2 = r0.containsAll(r2)
                return r2
        }

        public int getSize() {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                int r0 = r0.size()
                return r0
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.Collection, java.lang.Iterable
        public java.util.Iterator<java.lang.Object> iterator() {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                java.util.Iterator r0 = r0.iterator()
                return r0
        }

        @Override // java.util.Collection
        public final boolean remove(java.lang.Object r2) {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                boolean r2 = r0.remove(r2)
                return r2
        }

        @Override // java.util.Collection
        public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                boolean r2 = r0.remove(r2)
                return r2
        }

        public final boolean removeAll(kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r2) {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                boolean r2 = kotlin.collections.CollectionsKt.removeAll(r0, r2)
                return r2
        }

        @Override // java.util.Collection
        public boolean removeIf(java.util.function.Predicate<? super java.lang.Object> r2) {
                r1 = this;
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r2.<init>(r0)
                throw r2
        }

        @Override // java.util.Collection
        public final boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                boolean r2 = r0.retainAll(r2)
                return r2
        }

        public final boolean retainAll(kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r2) {
                r1 = this;
                java.util.Set<java.lang.Object> r0 = r1.set
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                boolean r2 = kotlin.collections.CollectionsKt.retainAll(r0, r2)
                return r2
        }

        @Override // java.util.Collection
        public final /* bridge */ int size() {
                r1 = this;
                int r0 = r1.getSize()
                return r0
        }

        @Override // java.util.Collection
        public java.lang.Object[] toArray() {
                r1 = this;
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.Object[] r0 = kotlin.jvm.internal.CollectionToArray.toArray(r0)
                return r0
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] r2) {
                r1 = this;
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
                return r2
        }
    }

    boolean areCompatible(java.lang.Object r1, java.lang.Object r2);

    void getSlotsToRetain(androidx.compose.ui.layout.SubcomposeSlotReusePolicy.SlotIdsSet r1);
}
