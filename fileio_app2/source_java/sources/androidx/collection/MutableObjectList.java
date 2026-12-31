package androidx.collection;
/* compiled from: ObjectList.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0003678B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000b\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u0011J\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014J\u0019\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J#\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0002\u0010\u0017J\u001e\u0010\u0012\u001a\u00020\f2\b\b\u0001\u0010\u0010\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018J\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019J\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\u0014\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bJ\u000e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eJ\u0006\u0010\u001f\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0004J\u0016\u0010!\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0086\n¢\u0006\u0002\u0010\"J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0086\u0002J\u001c\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0086\u0002¢\u0006\u0002\u0010#J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\u0002J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0086\u0002J\u0017\u0010!\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0086\u0002J\u0016\u0010$\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00028\u0000H\u0086\n¢\u0006\u0002\u0010\"J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086\u0002J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0086\u0002J\u001c\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0086\u0002¢\u0006\u0002\u0010#J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0086\u0002J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0086\u0002J\u0017\u0010$\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0086\u0002J\u0013\u0010%\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000eJ\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014J\u0019\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0002\u0010\u0016J\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019J\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aJ\u0014\u0010&\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bJ\u0015\u0010'\u001a\u00028\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u0004¢\u0006\u0002\u0010(J/\u0010)\u001a\u00020\u000f2!\u0010*\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\f0+H\u0086\bø\u0001\u0000J\u001a\u0010.\u001a\u00020\u000f2\b\b\u0001\u0010/\u001a\u00020\u00042\b\b\u0001\u00100\u001a\u00020\u0004J\u0014\u00101\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002J\u0019\u00101\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0002\u0010\u0016J\u0014\u00101\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018J\u0014\u00101\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019J\u0014\u00101\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bJ \u00102\u001a\u00028\u00002\b\b\u0001\u0010\u0010\u001a\u00020\u00042\u0006\u0010\r\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0002\u00103J\u0010\u00104\u001a\u00020\u000f2\b\b\u0002\u00105\u001a\u00020\u0004R\u0012\u0010\u0006\u001a\u00020\u00048Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00069"}, d2 = {"Landroidx/collection/MutableObjectList;", "E", "Landroidx/collection/ObjectList;", "initialCapacity", "", "(I)V", "capacity", "getCapacity", "()I", "list", "Landroidx/collection/MutableObjectList$ObjectListMutableList;", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "Landroidx/collection/ScatterSet;", "", "([Ljava/lang/Object;)Z", "(I[Ljava/lang/Object;)Z", "", "", "", "Lkotlin/sequences/Sequence;", "asList", "asMutableList", "", "clear", "ensureCapacity", "minusAssign", "(Ljava/lang/Object;)V", "([Ljava/lang/Object;)V", "plusAssign", "remove", "removeAll", "removeAt", "(I)Ljava/lang/Object;", "removeIf", "predicate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "removeRange", "start", "end", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "trim", "minCapacity", "MutableObjectListIterator", "ObjectListMutableList", "SubList", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableObjectList<E> extends androidx.collection.ObjectList<E> {
    private androidx.collection.MutableObjectList.ObjectListMutableList<E> list;

    /* compiled from: ObjectList.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fJ\t\u0010\r\u001a\u00020\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u0010\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\r\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0011J\b\u0010\u0014\u001a\u00020\u0006H\u0016J\b\u0010\u0015\u001a\u00020\nH\u0016J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\fR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/collection/MutableObjectList$MutableObjectListIterator;", "T", "", "list", "", "index", "", "(Ljava/util/List;I)V", "prevIndex", "add", "", "element", "(Ljava/lang/Object;)V", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "previous", "previousIndex", "remove", "set", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class MutableObjectListIterator<T> implements java.util.ListIterator<T>, kotlin.jvm.internal.markers.KMutableListIterator {
        private final java.util.List<T> list;
        private int prevIndex;

        public MutableObjectListIterator(java.util.List<T> r2, int r3) {
                r1 = this;
                java.lang.String r0 = "list"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r1.<init>()
                r1.list = r2
                int r3 = r3 + (-1)
                r1.prevIndex = r3
                return
        }

        @Override // java.util.ListIterator
        public void add(T r3) {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.prevIndex
                int r1 = r1 + 1
                r2.prevIndex = r1
                r0.add(r1, r3)
                return
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
                r3 = this;
                int r0 = r3.prevIndex
                java.util.List<T> r1 = r3.list
                int r1 = r1.size()
                r2 = 1
                int r1 = r1 - r2
                if (r0 >= r1) goto Ld
                goto Le
            Ld:
                r2 = 0
            Le:
                return r2
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
                r1 = this;
                int r0 = r1.prevIndex
                if (r0 < 0) goto L6
                r0 = 1
                goto L7
            L6:
                r0 = 0
            L7:
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.prevIndex
                int r1 = r1 + 1
                r2.prevIndex = r1
                java.lang.Object r0 = r0.get(r1)
                return r0
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
                r1 = this;
                int r0 = r1.prevIndex
                int r0 = r0 + 1
                return r0
        }

        @Override // java.util.ListIterator
        public T previous() {
                r3 = this;
                java.util.List<T> r0 = r3.list
                int r1 = r3.prevIndex
                int r2 = r1 + (-1)
                r3.prevIndex = r2
                java.lang.Object r0 = r0.get(r1)
                return r0
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
                r1 = this;
                int r0 = r1.prevIndex
                return r0
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.prevIndex
                r0.remove(r1)
                int r0 = r2.prevIndex
                int r0 = r0 + (-1)
                r2.prevIndex = r0
                return
        }

        @Override // java.util.ListIterator
        public void set(T r3) {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.prevIndex
                r0.set(r1, r3)
                return
        }
    }

    /* compiled from: ObjectList.kt */
    @kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rJ\u001d\u0010\n\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0016\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0016\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\rJ\u0016\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0016\u0010\u0017\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u000bH\u0016J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u001dH\u0096\u0002J\u0015\u0010\u001e\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 H\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010 2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\rJ\u0016\u0010\"\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u0015\u0010#\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\u0018J\u0016\u0010$\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013H\u0016J\u001e\u0010%\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0007H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006*"}, d2 = {"Landroidx/collection/MutableObjectList$ObjectListMutableList;", "T", "", "objectList", "Landroidx/collection/MutableObjectList;", "(Landroidx/collection/MutableObjectList;)V", "size", "", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class ObjectListMutableList<T> implements java.util.List<T>, kotlin.jvm.internal.markers.KMutableList {
        private final androidx.collection.MutableObjectList<T> objectList;

        public ObjectListMutableList(androidx.collection.MutableObjectList<T> r2) {
                r1 = this;
                java.lang.String r0 = "objectList"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r1.<init>()
                r1.objectList = r2
                return
        }

        @Override // java.util.List
        public void add(int r2, T r3) {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                r0.add(r2, r3)
                return
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T r2) {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                boolean r2 = r0.add(r2)
                return r2
        }

        @Override // java.util.List
        public boolean addAll(int r2, java.util.Collection<? extends T> r3) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                boolean r2 = r0.addAll(r2, r3)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(java.util.Collection<? extends T> r2) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                boolean r2 = r0.addAll(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                r0.clear()
                return
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(java.lang.Object r2) {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                boolean r2 = r0.contains(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                boolean r2 = r0.containsAll(r2)
                return r2
        }

        @Override // java.util.List
        public T get(int r2) {
                r1 = this;
                r0 = r1
                java.util.List r0 = (java.util.List) r0
                androidx.collection.ObjectListKt.access$checkIndex(r0, r2)
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                java.lang.Object r2 = r0.get(r2)
                return r2
        }

        public int getSize() {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                int r0 = r0.getSize()
                return r0
        }

        @Override // java.util.List
        public int indexOf(java.lang.Object r2) {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                int r2 = r0.indexOf(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                boolean r0 = r0.isEmpty()
                return r0
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<T> iterator() {
                r3 = this;
                androidx.collection.MutableObjectList$MutableObjectListIterator r0 = new androidx.collection.MutableObjectList$MutableObjectListIterator
                r1 = r3
                java.util.List r1 = (java.util.List) r1
                r2 = 0
                r0.<init>(r1, r2)
                java.util.Iterator r0 = (java.util.Iterator) r0
                return r0
        }

        @Override // java.util.List
        public int lastIndexOf(java.lang.Object r2) {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                int r2 = r0.lastIndexOf(r2)
                return r2
        }

        @Override // java.util.List
        public java.util.ListIterator<T> listIterator() {
                r3 = this;
                androidx.collection.MutableObjectList$MutableObjectListIterator r0 = new androidx.collection.MutableObjectList$MutableObjectListIterator
                r1 = r3
                java.util.List r1 = (java.util.List) r1
                r2 = 0
                r0.<init>(r1, r2)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public java.util.ListIterator<T> listIterator(int r3) {
                r2 = this;
                androidx.collection.MutableObjectList$MutableObjectListIterator r0 = new androidx.collection.MutableObjectList$MutableObjectListIterator
                r1 = r2
                java.util.List r1 = (java.util.List) r1
                r0.<init>(r1, r3)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int r1) {
                r0 = this;
                java.lang.Object r1 = r0.removeAt(r1)
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(java.lang.Object r2) {
                r1 = this;
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                boolean r2 = r0.remove(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                boolean r2 = r0.removeAll(r2)
                return r2
        }

        public T removeAt(int r2) {
                r1 = this;
                r0 = r1
                java.util.List r0 = (java.util.List) r0
                androidx.collection.ObjectListKt.access$checkIndex(r0, r2)
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                java.lang.Object r2 = r0.removeAt(r2)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                boolean r2 = r0.retainAll(r2)
                return r2
        }

        @Override // java.util.List
        public T set(int r2, T r3) {
                r1 = this;
                r0 = r1
                java.util.List r0 = (java.util.List) r0
                androidx.collection.ObjectListKt.access$checkIndex(r0, r2)
                androidx.collection.MutableObjectList<T> r0 = r1.objectList
                java.lang.Object r2 = r0.set(r2, r3)
                return r2
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
                r1 = this;
                int r0 = r1.getSize()
                return r0
        }

        @Override // java.util.List
        public java.util.List<T> subList(int r3, int r4) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.collection.ObjectListKt.access$checkSubIndex(r0, r3, r4)
                androidx.collection.MutableObjectList$SubList r1 = new androidx.collection.MutableObjectList$SubList
                r1.<init>(r0, r3, r4)
                java.util.List r1 = (java.util.List) r1
                return r1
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
                java.lang.String r0 = "array"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
                return r2
        }
    }

    /* compiled from: ObjectList.kt */
    @kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010+\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000eJ\u001d\u0010\u000b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0016\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0017\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0016\u0010\u0018\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0002\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\fH\u0016J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u001eH\u0096\u0002J\u0015\u0010\u001f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u001bJ\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010!H\u0016J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010!2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0015\u0010\"\u001a\u00020\f2\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u000eJ\u0016\u0010#\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u0015\u0010$\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0019J\u0016\u0010%\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014H\u0016J\u001e\u0010&\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010'J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u0005H\u0016R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Landroidx/collection/MutableObjectList$SubList;", "T", "", "list", "start", "", "end", "(Ljava/util/List;II)V", "size", "getSize", "()I", "add", "", "element", "(Ljava/lang/Object;)Z", "", "index", "(ILjava/lang/Object;)V", "addAll", "elements", "", "clear", "contains", "containsAll", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "iterator", "", "lastIndexOf", "listIterator", "", "remove", "removeAll", "removeAt", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "fromIndex", "toIndex", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SubList<T> implements java.util.List<T>, kotlin.jvm.internal.markers.KMutableList {
        private int end;
        private final java.util.List<T> list;
        private final int start;

        public SubList(java.util.List<T> r2, int r3, int r4) {
                r1 = this;
                java.lang.String r0 = "list"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r1.<init>()
                r1.list = r2
                r1.start = r3
                r1.end = r4
                return
        }

        @Override // java.util.List
        public void add(int r3, T r4) {
                r2 = this;
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                r0.add(r3, r4)
                int r3 = r2.end
                int r3 = r3 + 1
                r2.end = r3
                return
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(T r4) {
                r3 = this;
                java.util.List<T> r0 = r3.list
                int r1 = r3.end
                int r2 = r1 + 1
                r3.end = r2
                r0.add(r1, r4)
                r4 = 1
                return r4
        }

        @Override // java.util.List
        public boolean addAll(int r3, java.util.Collection<? extends T> r4) {
                r2 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                r0.addAll(r3, r4)
                int r3 = r2.end
                int r0 = r4.size()
                int r3 = r3 + r0
                r2.end = r3
                int r3 = r4.size()
                if (r3 <= 0) goto L1e
                r3 = 1
                goto L1f
            L1e:
                r3 = 0
            L1f:
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(java.util.Collection<? extends T> r3) {
                r2 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                java.util.List<T> r0 = r2.list
                int r1 = r2.end
                r0.addAll(r1, r3)
                int r0 = r2.end
                int r1 = r3.size()
                int r0 = r0 + r1
                r2.end = r0
                int r3 = r3.size()
                if (r3 <= 0) goto L1d
                r3 = 1
                goto L1e
            L1d:
                r3 = 0
            L1e:
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
                r3 = this;
                int r0 = r3.end
                int r0 = r0 + (-1)
                int r1 = r3.start
                if (r1 > r0) goto L12
            L8:
                java.util.List<T> r2 = r3.list
                r2.remove(r0)
                if (r0 == r1) goto L12
                int r0 = r0 + (-1)
                goto L8
            L12:
                int r0 = r3.start
                r3.end = r0
                return
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.start
                int r1 = r3.end
            L4:
                if (r0 >= r1) goto L17
                java.util.List<T> r2 = r3.list
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L14
                r4 = 1
                return r4
            L14:
                int r0 = r0 + 1
                goto L4
            L17:
                r4 = 0
                return r4
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(java.util.Collection<? extends java.lang.Object> r2) {
                r1 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            Lb:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto L1d
                java.lang.Object r0 = r2.next()
                boolean r0 = r1.contains(r0)
                if (r0 != 0) goto Lb
                r2 = 0
                return r2
            L1d:
                r2 = 1
                return r2
        }

        @Override // java.util.List
        public T get(int r3) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.collection.ObjectListKt.access$checkIndex(r0, r3)
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                java.lang.Object r3 = r0.get(r3)
                return r3
        }

        public int getSize() {
                r2 = this;
                int r0 = r2.end
                int r1 = r2.start
                int r0 = r0 - r1
                return r0
        }

        @Override // java.util.List
        public int indexOf(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.start
                int r1 = r3.end
            L4:
                if (r0 >= r1) goto L19
                java.util.List<T> r2 = r3.list
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L16
                int r4 = r3.start
                int r0 = r0 - r4
                return r0
            L16:
                int r0 = r0 + 1
                goto L4
            L19:
                r4 = -1
                return r4
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
                r2 = this;
                int r0 = r2.end
                int r1 = r2.start
                if (r0 != r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                return r0
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public java.util.Iterator<T> iterator() {
                r3 = this;
                androidx.collection.MutableObjectList$MutableObjectListIterator r0 = new androidx.collection.MutableObjectList$MutableObjectListIterator
                r1 = r3
                java.util.List r1 = (java.util.List) r1
                r2 = 0
                r0.<init>(r1, r2)
                java.util.Iterator r0 = (java.util.Iterator) r0
                return r0
        }

        @Override // java.util.List
        public int lastIndexOf(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.end
                int r0 = r0 + (-1)
                int r1 = r3.start
                if (r1 > r0) goto L1d
            L8:
                java.util.List<T> r2 = r3.list
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L18
                int r4 = r3.start
                int r0 = r0 - r4
                return r0
            L18:
                if (r0 == r1) goto L1d
                int r0 = r0 + (-1)
                goto L8
            L1d:
                r4 = -1
                return r4
        }

        @Override // java.util.List
        public java.util.ListIterator<T> listIterator() {
                r3 = this;
                androidx.collection.MutableObjectList$MutableObjectListIterator r0 = new androidx.collection.MutableObjectList$MutableObjectListIterator
                r1 = r3
                java.util.List r1 = (java.util.List) r1
                r2 = 0
                r0.<init>(r1, r2)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public java.util.ListIterator<T> listIterator(int r3) {
                r2 = this;
                androidx.collection.MutableObjectList$MutableObjectListIterator r0 = new androidx.collection.MutableObjectList$MutableObjectListIterator
                r1 = r2
                java.util.List r1 = (java.util.List) r1
                r0.<init>(r1, r3)
                java.util.ListIterator r0 = (java.util.ListIterator) r0
                return r0
        }

        @Override // java.util.List
        public final /* bridge */ T remove(int r1) {
                r0 = this;
                java.lang.Object r1 = r0.removeAt(r1)
                return r1
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(java.lang.Object r4) {
                r3 = this;
                int r0 = r3.start
                int r1 = r3.end
            L4:
                if (r0 >= r1) goto L22
                java.util.List<T> r2 = r3.list
                java.lang.Object r2 = r2.get(r0)
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
                if (r2 == 0) goto L1f
                java.util.List<T> r4 = r3.list
                r4.remove(r0)
                int r4 = r3.end
                int r4 = r4 + (-1)
                r3.end = r4
                r4 = 1
                return r4
            L1f:
                int r0 = r0 + 1
                goto L4
            L22:
                r4 = 0
                return r4
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(java.util.Collection<? extends java.lang.Object> r3) {
                r2 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                int r0 = r2.end
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
            Ld:
                boolean r1 = r3.hasNext()
                if (r1 == 0) goto L1b
                java.lang.Object r1 = r3.next()
                r2.remove(r1)
                goto Ld
            L1b:
                int r3 = r2.end
                if (r0 == r3) goto L21
                r3 = 1
                goto L22
            L21:
                r3 = 0
            L22:
                return r3
        }

        public T removeAt(int r3) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.collection.ObjectListKt.access$checkIndex(r0, r3)
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                java.lang.Object r3 = r0.remove(r3)
                int r0 = r2.end
                int r0 = r0 + (-1)
                r2.end = r0
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(java.util.Collection<? extends java.lang.Object> r5) {
                r4 = this;
                java.lang.String r0 = "elements"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                int r0 = r4.end
                int r1 = r0 + (-1)
                int r2 = r4.start
                if (r2 > r1) goto L29
            Ld:
                java.util.List<T> r3 = r4.list
                java.lang.Object r3 = r3.get(r1)
                boolean r3 = r5.contains(r3)
                if (r3 != 0) goto L24
                java.util.List<T> r3 = r4.list
                r3.remove(r1)
                int r3 = r4.end
                int r3 = r3 + (-1)
                r4.end = r3
            L24:
                if (r1 == r2) goto L29
                int r1 = r1 + (-1)
                goto Ld
            L29:
                int r5 = r4.end
                if (r0 == r5) goto L2f
                r5 = 1
                goto L30
            L2f:
                r5 = 0
            L30:
                return r5
        }

        @Override // java.util.List
        public T set(int r3, T r4) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.collection.ObjectListKt.access$checkIndex(r0, r3)
                java.util.List<T> r0 = r2.list
                int r1 = r2.start
                int r3 = r3 + r1
                java.lang.Object r3 = r0.set(r3, r4)
                return r3
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
                r1 = this;
                int r0 = r1.getSize()
                return r0
        }

        @Override // java.util.List
        public java.util.List<T> subList(int r3, int r4) {
                r2 = this;
                r0 = r2
                java.util.List r0 = (java.util.List) r0
                androidx.collection.ObjectListKt.access$checkSubIndex(r0, r3, r4)
                androidx.collection.MutableObjectList$SubList r1 = new androidx.collection.MutableObjectList$SubList
                r1.<init>(r0, r3, r4)
                java.util.List r1 = (java.util.List) r1
                return r1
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
                java.lang.String r0 = "array"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                r0 = r1
                java.util.Collection r0 = (java.util.Collection) r0
                java.lang.Object[] r2 = kotlin.jvm.internal.CollectionToArray.toArray(r0, r2)
                return r2
        }
    }

    public MutableObjectList() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public MutableObjectList(int r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public /* synthetic */ MutableObjectList(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 16
        L6:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void trim$default(androidx.collection.MutableObjectList r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0._size
        L6:
            r0.trim(r1)
            return
    }

    public final void add(int r4, E r5) {
            r3 = this;
            if (r4 < 0) goto L23
            int r0 = r3._size
            if (r4 > r0) goto L23
            int r0 = r3._size
            int r0 = r0 + 1
            r3.ensureCapacity(r0)
            java.lang.Object[] r0 = r3.content
            int r1 = r3._size
            if (r4 == r1) goto L1a
            int r1 = r4 + 1
            int r2 = r3._size
            kotlin.collections.ArraysKt.copyInto(r0, r0, r1, r4, r2)
        L1a:
            r0[r4] = r5
            int r4 = r3._size
            int r4 = r4 + 1
            r3._size = r4
            return
        L23:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Index "
            r0.<init>(r1)
            java.lang.StringBuilder r4 = r0.append(r4)
            java.lang.String r0 = " must be in 0.."
            java.lang.StringBuilder r4 = r4.append(r0)
            int r0 = r3._size
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final boolean add(E r4) {
            r3 = this;
            int r0 = r3._size
            r1 = 1
            int r0 = r0 + r1
            r3.ensureCapacity(r0)
            java.lang.Object[] r0 = r3.content
            int r2 = r3._size
            r0[r2] = r4
            int r4 = r3._size
            int r4 = r4 + r1
            r3._size = r4
            return r1
    }

    public final boolean addAll(int r5, androidx.collection.ObjectList<E> r6) {
            r4 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r5 < 0) goto L39
            int r0 = r4._size
            if (r5 > r0) goto L39
            boolean r0 = r6.isEmpty()
            r1 = 0
            if (r0 == 0) goto L13
            return r1
        L13:
            int r0 = r4._size
            int r2 = r6._size
            int r0 = r0 + r2
            r4.ensureCapacity(r0)
            java.lang.Object[] r0 = r4.content
            int r2 = r4._size
            if (r5 == r2) goto L29
            int r2 = r6._size
            int r2 = r2 + r5
            int r3 = r4._size
            kotlin.collections.ArraysKt.copyInto(r0, r0, r2, r5, r3)
        L29:
            java.lang.Object[] r2 = r6.content
            int r3 = r6._size
            kotlin.collections.ArraysKt.copyInto(r2, r0, r5, r1, r3)
            int r5 = r4._size
            int r6 = r6._size
            int r5 = r5 + r6
            r4._size = r5
            r5 = 1
            return r5
        L39:
            java.lang.IndexOutOfBoundsException r6 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Index "
            r0.<init>(r1)
            java.lang.StringBuilder r5 = r0.append(r5)
            java.lang.String r0 = " must be in 0.."
            java.lang.StringBuilder r5 = r5.append(r0)
            int r0 = r4._size
            java.lang.StringBuilder r5 = r5.append(r0)
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public final boolean addAll(int r6, java.util.Collection<? extends E> r7) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r6 < 0) goto L55
            int r0 = r5._size
            if (r6 > r0) goto L55
            boolean r0 = r7.isEmpty()
            r1 = 0
            if (r0 == 0) goto L13
            return r1
        L13:
            int r0 = r5._size
            int r2 = r7.size()
            int r0 = r0 + r2
            r5.ensureCapacity(r0)
            java.lang.Object[] r0 = r5.content
            int r2 = r5._size
            if (r6 == r2) goto L2d
            int r2 = r7.size()
            int r2 = r2 + r6
            int r3 = r5._size
            kotlin.collections.ArraysKt.copyInto(r0, r0, r2, r6, r3)
        L2d:
            r2 = r7
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L34:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4a
            java.lang.Object r3 = r2.next()
            int r4 = r1 + 1
            if (r1 >= 0) goto L45
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L45:
            int r1 = r1 + r6
            r0[r1] = r3
            r1 = r4
            goto L34
        L4a:
            int r6 = r5._size
            int r7 = r7.size()
            int r6 = r6 + r7
            r5._size = r6
            r6 = 1
            return r6
        L55:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Index "
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r0 = " must be in 0.."
            java.lang.StringBuilder r6 = r6.append(r0)
            int r0 = r5._size
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    public final boolean addAll(int r9, E[] r10) {
            r8 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            if (r9 < 0) goto L36
            int r0 = r8._size
            if (r9 > r0) goto L36
            int r0 = r10.length
            if (r0 != 0) goto L10
            r9 = 0
            return r9
        L10:
            int r0 = r8._size
            int r1 = r10.length
            int r0 = r0 + r1
            r8.ensureCapacity(r0)
            java.lang.Object[] r2 = r8.content
            int r0 = r8._size
            if (r9 == r0) goto L24
            int r0 = r10.length
            int r0 = r0 + r9
            int r1 = r8._size
            kotlin.collections.ArraysKt.copyInto(r2, r2, r0, r9, r1)
        L24:
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r1 = r10
            r3 = r9
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            int r9 = r8._size
            int r10 = r10.length
            int r9 = r9 + r10
            r8._size = r9
            r9 = 1
            return r9
        L36:
            java.lang.IndexOutOfBoundsException r10 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Index "
            r0.<init>(r1)
            java.lang.StringBuilder r9 = r0.append(r9)
            java.lang.String r0 = " must be in 0.."
            java.lang.StringBuilder r9 = r9.append(r0)
            int r0 = r8._size
            java.lang.StringBuilder r9 = r9.append(r0)
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
    }

    public final boolean addAll(androidx.collection.ObjectList<E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.plusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean addAll(androidx.collection.ScatterSet<E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.plusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean addAll(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.plusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean addAll(java.util.List<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.plusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean addAll(kotlin.sequences.Sequence<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.plusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean addAll(E[] r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.plusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    @Override // androidx.collection.ObjectList
    public java.util.List<E> asList() {
            r1 = this;
            java.util.List r0 = r1.asMutableList()
            return r0
    }

    public final java.util.List<E> asMutableList() {
            r1 = this;
            androidx.collection.MutableObjectList$ObjectListMutableList<E> r0 = r1.list
            if (r0 == 0) goto L5
            goto Lc
        L5:
            androidx.collection.MutableObjectList$ObjectListMutableList r0 = new androidx.collection.MutableObjectList$ObjectListMutableList
            r0.<init>(r1)
            r1.list = r0
        Lc:
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public final void clear() {
            r4 = this;
            java.lang.Object[] r0 = r4.content
            int r1 = r4._size
            r2 = 0
            r3 = 0
            kotlin.collections.ArraysKt.fill(r0, r2, r3, r1)
            r4._size = r3
            return
    }

    public final void ensureCapacity(int r3) {
            r2 = this;
            java.lang.Object[] r0 = r2.content
            int r1 = r0.length
            if (r1 >= r3) goto L19
            int r1 = r0.length
            int r1 = r1 * 3
            int r1 = r1 / 2
            int r3 = java.lang.Math.max(r3, r1)
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r2.content = r3
        L19:
            return
    }

    public final int getCapacity() {
            r1 = this;
            java.lang.Object[] r0 = r1.content
            int r0 = r0.length
            return r0
    }

    public final void minusAssign(androidx.collection.ObjectList<E> r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.Object[] r0 = r4.content
            int r4 = r4._size
            r1 = 0
        La:
            if (r1 >= r4) goto L14
            r2 = r0[r1]
            r3.remove(r2)
            int r1 = r1 + 1
            goto La
        L14:
            return
    }

    public final void minusAssign(androidx.collection.ScatterSet<E> r14) {
            r13 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.Object[] r0 = r14.elements
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L48
            r2 = 0
            r3 = r2
        L10:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L43
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L2a:
            if (r8 >= r6) goto L41
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L3d
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r13.remove(r9)
        L3d:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L2a
        L41:
            if (r6 != r7) goto L48
        L43:
            if (r3 == r1) goto L48
            int r3 = r3 + 1
            goto L10
        L48:
            return
    }

    public final void minusAssign(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.remove(r0)
            goto L9
        L17:
            return
    }

    public final void minusAssign(E r1) {
            r0 = this;
            r0.remove(r1)
            return
    }

    public final void minusAssign(java.util.List<? extends E> r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L16
            java.lang.Object r2 = r4.get(r1)
            r3.remove(r2)
            int r1 = r1 + 1
            goto La
        L16:
            return
    }

    public final void minusAssign(kotlin.sequences.Sequence<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.remove(r0)
            goto L9
        L17:
            return
    }

    public final void minusAssign(E[] r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.length
            r1 = 0
        L7:
            if (r1 >= r0) goto L11
            r2 = r4[r1]
            r3.remove(r2)
            int r1 = r1 + 1
            goto L7
        L11:
            return
    }

    public final void plusAssign(androidx.collection.ObjectList<E> r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto Lc
            return
        Lc:
            int r0 = r5._size
            int r1 = r6._size
            int r0 = r0 + r1
            r5.ensureCapacity(r0)
            java.lang.Object[] r0 = r5.content
            java.lang.Object[] r1 = r6.content
            int r2 = r5._size
            r3 = 0
            int r4 = r6._size
            kotlin.collections.ArraysKt.copyInto(r1, r0, r2, r3, r4)
            int r0 = r5._size
            int r6 = r6._size
            int r0 = r0 + r6
            r5._size = r0
            return
    }

    public final void plusAssign(androidx.collection.ScatterSet<E> r14) {
            r13 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto Lc
            return
        Lc:
            int r0 = r13._size
            int r1 = r14.getSize()
            int r0 = r0 + r1
            r13.ensureCapacity(r0)
            java.lang.Object[] r0 = r14.elements
            long[] r14 = r14.metadata
            int r1 = r14.length
            int r1 = r1 + (-2)
            if (r1 < 0) goto L59
            r2 = 0
            r3 = r2
        L21:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L54
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L3b:
            if (r8 >= r6) goto L52
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L4e
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r0[r9]
            r13.add(r9)
        L4e:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L3b
        L52:
            if (r6 != r7) goto L59
        L54:
            if (r3 == r1) goto L59
            int r3 = r3 + 1
            goto L21
        L59:
            return
    }

    public final void plusAssign(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.add(r0)
            goto L9
        L17:
            return
    }

    public final void plusAssign(E r1) {
            r0 = this;
            r0.add(r1)
            return
    }

    public final void plusAssign(java.util.List<? extends E> r7) {
            r6 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto Lc
            return
        Lc:
            int r0 = r6._size
            int r1 = r7.size()
            int r1 = r1 + r0
            r6.ensureCapacity(r1)
            java.lang.Object[] r1 = r6.content
            int r2 = r7.size()
            r3 = 0
        L1d:
            if (r3 >= r2) goto L2a
            int r4 = r3 + r0
            java.lang.Object r5 = r7.get(r3)
            r1[r4] = r5
            int r3 = r3 + 1
            goto L1d
        L2a:
            int r0 = r6._size
            int r7 = r7.size()
            int r0 = r0 + r7
            r6._size = r0
            return
    }

    public final void plusAssign(kotlin.sequences.Sequence<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L17
            java.lang.Object r0 = r2.next()
            r1.add(r0)
            goto L9
        L17:
            return
    }

    public final void plusAssign(E[] r9) {
            r8 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            int r0 = r9.length
            if (r0 != 0) goto L9
            return
        L9:
            int r0 = r8._size
            int r1 = r9.length
            int r0 = r0 + r1
            r8.ensureCapacity(r0)
            java.lang.Object[] r2 = r8.content
            int r3 = r8._size
            r6 = 12
            r7 = 0
            r4 = 0
            r5 = 0
            r1 = r9
            kotlin.collections.ArraysKt.copyInto$default(r1, r2, r3, r4, r5, r6, r7)
            int r0 = r8._size
            int r9 = r9.length
            int r0 = r0 + r9
            r8._size = r0
            return
    }

    public final boolean remove(E r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lb
            r0.removeAt(r1)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    public final boolean removeAll(androidx.collection.ObjectList<E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.minusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean removeAll(androidx.collection.ScatterSet<E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.minusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean removeAll(java.lang.Iterable<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.minusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean removeAll(java.util.List<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.minusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean removeAll(kotlin.sequences.Sequence<? extends E> r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.minusAssign(r2)
            int r2 = r1._size
            if (r0 == r2) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    public final boolean removeAll(E[] r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5._size
            int r1 = r6.length
            r2 = 0
            r3 = r2
        La:
            if (r3 >= r1) goto L14
            r4 = r6[r3]
            r5.remove(r4)
            int r3 = r3 + 1
            goto La
        L14:
            int r6 = r5._size
            if (r0 == r6) goto L19
            r2 = 1
        L19:
            return r2
    }

    public final E removeAt(int r5) {
            r4 = this;
            if (r5 < 0) goto L26
            int r0 = r4._size
            if (r5 >= r0) goto L26
            java.lang.Object[] r0 = r4.content
            r1 = r0[r5]
            r2 = r4
            androidx.collection.ObjectList r2 = (androidx.collection.ObjectList) r2
            int r2 = r2._size
            int r2 = r2 + (-1)
            if (r5 == r2) goto L1a
            int r2 = r5 + 1
            int r3 = r4._size
            kotlin.collections.ArraysKt.copyInto(r0, r0, r5, r2, r3)
        L1a:
            int r5 = r4._size
            int r5 = r5 + (-1)
            r4._size = r5
            int r5 = r4._size
            r2 = 0
            r0[r5] = r2
            return r1
        L26:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = " must be in 0.."
            java.lang.StringBuilder r5 = r5.append(r1)
            r1 = r4
            androidx.collection.ObjectList r1 = (androidx.collection.ObjectList) r1
            int r1 = r1._size
            int r1 = r1 + (-1)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    public final void removeIf(kotlin.jvm.functions.Function1<? super E, java.lang.Boolean> r8) {
            r7 = this;
            java.lang.String r0 = "predicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r0 = r7._size
            java.lang.Object[] r1 = r7.content
            r2 = r7
            androidx.collection.ObjectList r2 = (androidx.collection.ObjectList) r2
            int r2 = r2._size
            r3 = 0
            kotlin.ranges.IntRange r2 = kotlin.ranges.RangesKt.until(r3, r2)
            int r4 = r2.getFirst()
            int r2 = r2.getLast()
            if (r4 > r2) goto L38
        L1d:
            int r5 = r4 - r3
            r6 = r1[r4]
            r1[r5] = r6
            r5 = r1[r4]
            java.lang.Object r5 = r8.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L33
            int r3 = r3 + 1
        L33:
            if (r4 == r2) goto L38
            int r4 = r4 + 1
            goto L1d
        L38:
            r8 = 0
            int r2 = r0 - r3
            kotlin.collections.ArraysKt.fill(r1, r8, r2, r0)
            int r8 = r7._size
            int r8 = r8 - r3
            r7._size = r8
            return
    }

    public final void removeRange(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = "Start ("
            if (r4 < 0) goto L51
            int r1 = r3._size
            if (r4 > r1) goto L51
            if (r5 < 0) goto L51
            int r1 = r3._size
            if (r5 > r1) goto L51
            if (r5 < r4) goto L2e
            if (r5 == r4) goto L2d
            int r0 = r3._size
            if (r5 >= r0) goto L1f
            java.lang.Object[] r0 = r3.content
            java.lang.Object[] r1 = r3.content
            int r2 = r3._size
            kotlin.collections.ArraysKt.copyInto(r0, r1, r4, r5, r2)
        L1f:
            int r0 = r3._size
            int r5 = r5 - r4
            int r0 = r0 - r5
            java.lang.Object[] r4 = r3.content
            r5 = 0
            int r1 = r3._size
            kotlin.collections.ArraysKt.fill(r4, r5, r0, r1)
            r3._size = r0
        L2d:
            return
        L2e:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.String r0 = ") is more than end ("
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r4 = r4.append(r5)
            r5 = 41
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
        L51:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            java.lang.StringBuilder r4 = r2.append(r4)
            java.lang.String r0 = ") and end ("
            java.lang.StringBuilder r4 = r4.append(r0)
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r5 = ") must be in 0.."
            java.lang.StringBuilder r4 = r4.append(r5)
            int r5 = r3._size
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.String r4 = r4.toString()
            r1.<init>(r4)
            throw r1
    }

    public final boolean retainAll(androidx.collection.ObjectList<E> r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5._size
            java.lang.Object[] r1 = r5.content
            r2 = r5
            androidx.collection.ObjectList r2 = (androidx.collection.ObjectList) r2
            int r2 = r2._size
            r3 = 1
            int r2 = r2 - r3
        L10:
            r4 = -1
            if (r4 >= r2) goto L21
            r4 = r1[r2]
            boolean r4 = r6.contains(r4)
            if (r4 != 0) goto L1e
            r5.removeAt(r2)
        L1e:
            int r2 = r2 + (-1)
            goto L10
        L21:
            int r6 = r5._size
            if (r0 == r6) goto L26
            goto L27
        L26:
            r3 = 0
        L27:
            return r3
    }

    public final boolean retainAll(java.lang.Iterable<? extends E> r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5._size
            java.lang.Object[] r1 = r5.content
            r2 = r5
            androidx.collection.ObjectList r2 = (androidx.collection.ObjectList) r2
            int r2 = r2._size
            r3 = 1
            int r2 = r2 - r3
        L10:
            r4 = -1
            if (r4 >= r2) goto L21
            r4 = r1[r2]
            boolean r4 = kotlin.collections.CollectionsKt.contains(r6, r4)
            if (r4 != 0) goto L1e
            r5.removeAt(r2)
        L1e:
            int r2 = r2 + (-1)
            goto L10
        L21:
            int r6 = r5._size
            if (r0 == r6) goto L26
            goto L27
        L26:
            r3 = 0
        L27:
            return r3
    }

    public final boolean retainAll(java.util.Collection<? extends E> r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5._size
            java.lang.Object[] r1 = r5.content
            r2 = r5
            androidx.collection.ObjectList r2 = (androidx.collection.ObjectList) r2
            int r2 = r2._size
            r3 = 1
            int r2 = r2 - r3
        L10:
            r4 = -1
            if (r4 >= r2) goto L21
            r4 = r1[r2]
            boolean r4 = r6.contains(r4)
            if (r4 != 0) goto L1e
            r5.removeAt(r2)
        L1e:
            int r2 = r2 + (-1)
            goto L10
        L21:
            int r6 = r5._size
            if (r0 == r6) goto L26
            goto L27
        L26:
            r3 = 0
        L27:
            return r3
    }

    public final boolean retainAll(kotlin.sequences.Sequence<? extends E> r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5._size
            java.lang.Object[] r1 = r5.content
            r2 = r5
            androidx.collection.ObjectList r2 = (androidx.collection.ObjectList) r2
            int r2 = r2._size
            r3 = 1
            int r2 = r2 - r3
        L10:
            r4 = -1
            if (r4 >= r2) goto L21
            r4 = r1[r2]
            boolean r4 = kotlin.sequences.SequencesKt.contains(r6, r4)
            if (r4 != 0) goto L1e
            r5.removeAt(r2)
        L1e:
            int r2 = r2 + (-1)
            goto L10
        L21:
            int r6 = r5._size
            if (r0 == r6) goto L26
            goto L27
        L26:
            r3 = 0
        L27:
            return r3
    }

    public final boolean retainAll(E[] r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5._size
            java.lang.Object[] r1 = r5.content
            r2 = r5
            androidx.collection.ObjectList r2 = (androidx.collection.ObjectList) r2
            int r2 = r2._size
            r3 = 1
            int r2 = r2 - r3
        L10:
            r4 = -1
            if (r4 >= r2) goto L21
            r4 = r1[r2]
            int r4 = kotlin.collections.ArraysKt.indexOf(r6, r4)
            if (r4 >= 0) goto L1e
            r5.removeAt(r2)
        L1e:
            int r2 = r2 + (-1)
            goto L10
        L21:
            int r6 = r5._size
            if (r0 == r6) goto L26
            goto L27
        L26:
            r3 = 0
        L27:
            return r3
    }

    public final E set(int r3, E r4) {
            r2 = this;
            if (r3 < 0) goto Ld
            int r0 = r2._size
            if (r3 >= r0) goto Ld
            java.lang.Object[] r0 = r2.content
            r1 = r0[r3]
            r0[r3] = r4
            return r1
        Ld:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "set index "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " must be between 0 .. "
            java.lang.StringBuilder r3 = r3.append(r0)
            r0 = r2
            androidx.collection.ObjectList r0 = (androidx.collection.ObjectList) r0
            int r0 = r0._size
            int r0 = r0 + (-1)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final void trim(int r2) {
            r1 = this;
            int r0 = r1._size
            int r2 = java.lang.Math.max(r2, r0)
            java.lang.Object[] r0 = r1.content
            int r0 = r0.length
            if (r0 <= r2) goto L18
            java.lang.Object[] r0 = r1.content
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.content = r2
        L18:
            return
    }
}
