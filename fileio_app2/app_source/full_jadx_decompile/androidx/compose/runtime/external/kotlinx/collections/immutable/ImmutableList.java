package androidx.compose.runtime.external.kotlinx.collections.immutable;
/* compiled from: ImmutableList.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\bJ\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableList;", "E", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableCollection;", "subList", "fromIndex", "", "toIndex", "SubList", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ImmutableList<E> extends java.util.List<E>, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableCollection<E>, kotlin.jvm.internal.markers.KMappedMarker {

    /* compiled from: ImmutableList.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0016\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableList$SubList;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableList;", "Lkotlin/collections/AbstractList;", "source", "fromIndex", "", "toIndex", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/ImmutableList;II)V", "_size", "size", "getSize", "()I", "get", "index", "(I)Ljava/lang/Object;", "subList", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SubList<E> extends kotlin.collections.AbstractList<E> implements androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<E> {
        private int _size;
        private final int fromIndex;
        private final androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<E> source;
        private final int toIndex;

        public SubList(androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<? extends E> r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.source = r1
                r0.fromIndex = r2
                r0.toIndex = r3
                int r1 = r1.size()
                androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkRangeIndexes$runtime_release(r2, r3, r1)
                int r3 = r3 - r2
                r0._size = r3
                return
        }

        @Override // kotlin.collections.AbstractList, java.util.List
        public E get(int r3) {
                r2 = this;
                int r0 = r2._size
                androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkElementIndex$runtime_release(r3, r0)
                androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<E> r0 = r2.source
                int r1 = r2.fromIndex
                int r1 = r1 + r3
                java.lang.Object r3 = r0.get(r1)
                return r3
        }

        @Override // kotlin.collections.AbstractList, kotlin.collections.AbstractCollection
        public int getSize() {
                r1 = this;
                int r0 = r1._size
                return r0
        }

        @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList
        public androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<E> subList(int r4, int r5) {
                r3 = this;
                int r0 = r3._size
                androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation.checkRangeIndexes$runtime_release(r4, r5, r0)
                androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList$SubList r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList$SubList
                androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<E> r1 = r3.source
                int r2 = r3.fromIndex
                int r4 = r4 + r2
                int r2 = r2 + r5
                r0.<init>(r1, r4, r2)
                androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList) r0
                return r0
        }

        @Override // kotlin.collections.AbstractList, java.util.List, androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList
        public /* bridge */ /* synthetic */ java.util.List subList(int r1, int r2) {
                r0 = this;
                androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r1 = r0.subList(r1, r2)
                java.util.List r1 = (java.util.List) r1
                return r1
        }
    }

    @Override // java.util.List
    default androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList<E> subList(int r2, int r3) {
            r1 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList$SubList r0 = new androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList$SubList
            r0.<init>(r1, r2, r3)
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r0 = (androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList) r0
            return r0
    }

    @Override // java.util.List
    /* bridge */ /* synthetic */ default java.util.List subList(int r1, int r2) {
            r0 = this;
            androidx.compose.runtime.external.kotlinx.collections.immutable.ImmutableList r1 = r0.subList(r1, r2)
            java.util.List r1 = (java.util.List) r1
            return r1
    }
}
