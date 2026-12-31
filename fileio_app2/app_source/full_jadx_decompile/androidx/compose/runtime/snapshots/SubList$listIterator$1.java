package androidx.compose.runtime.snapshots;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: SnapshotStateList.kt */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010+\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0096\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\u000e\u0010\t\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\r\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\nJ\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016J\u0015\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0005¨\u0006\u0011"}, d2 = {"androidx/compose/runtime/snapshots/SubList$listIterator$1", "", "add", "", "element", "(Ljava/lang/Object;)Ljava/lang/Void;", "hasNext", "", "hasPrevious", "next", "()Ljava/lang/Object;", "nextIndex", "", "previous", "previousIndex", "remove", "set", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SubList$listIterator$1<T> implements java.util.ListIterator<T>, kotlin.jvm.internal.markers.KMutableListIterator {
    final /* synthetic */ kotlin.jvm.internal.Ref.IntRef $current;
    final /* synthetic */ androidx.compose.runtime.snapshots.SubList<T> this$0;

    SubList$listIterator$1(kotlin.jvm.internal.Ref.IntRef r1, androidx.compose.runtime.snapshots.SubList<T> r2) {
            r0 = this;
            r0.$current = r1
            r0.this$0 = r2
            r0.<init>()
            return
    }

    @Override // java.util.ListIterator
    public java.lang.Void add(T r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$modificationError()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void add(java.lang.Object r1) {
            r0 = this;
            r0.add(r1)
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
            r3 = this;
            kotlin.jvm.internal.Ref$IntRef r0 = r3.$current
            int r0 = r0.element
            androidx.compose.runtime.snapshots.SubList<T> r1 = r3.this$0
            int r1 = r1.size()
            r2 = 1
            int r1 = r1 - r2
            if (r0 >= r1) goto Lf
            goto L10
        Lf:
            r2 = 0
        L10:
            return r2
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
            r1 = this;
            kotlin.jvm.internal.Ref$IntRef r0 = r1.$current
            int r0 = r0.element
            if (r0 < 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
            r2 = this;
            kotlin.jvm.internal.Ref$IntRef r0 = r2.$current
            int r0 = r0.element
            int r0 = r0 + 1
            androidx.compose.runtime.snapshots.SubList<T> r1 = r2.this$0
            int r1 = r1.size()
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$validateRange(r0, r1)
            kotlin.jvm.internal.Ref$IntRef r1 = r2.$current
            r1.element = r0
            androidx.compose.runtime.snapshots.SubList<T> r1 = r2.this$0
            java.lang.Object r0 = r1.get(r0)
            return r0
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
            r1 = this;
            kotlin.jvm.internal.Ref$IntRef r0 = r1.$current
            int r0 = r0.element
            int r0 = r0 + 1
            return r0
    }

    @Override // java.util.ListIterator
    public T previous() {
            r3 = this;
            kotlin.jvm.internal.Ref$IntRef r0 = r3.$current
            int r0 = r0.element
            androidx.compose.runtime.snapshots.SubList<T> r1 = r3.this$0
            int r1 = r1.size()
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$validateRange(r0, r1)
            kotlin.jvm.internal.Ref$IntRef r1 = r3.$current
            int r2 = r0 + (-1)
            r1.element = r2
            androidx.compose.runtime.snapshots.SubList<T> r1 = r3.this$0
            java.lang.Object r0 = r1.get(r0)
            return r0
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
            r1 = this;
            kotlin.jvm.internal.Ref$IntRef r0 = r1.$current
            int r0 = r0.element
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public java.lang.Void remove() {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$modificationError()
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public /* bridge */ /* synthetic */ void remove() {
            r0 = this;
            r0.remove()
            return
    }

    @Override // java.util.ListIterator
    public java.lang.Void set(T r1) {
            r0 = this;
            androidx.compose.runtime.snapshots.SnapshotStateListKt.access$modificationError()
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void set(java.lang.Object r1) {
            r0 = this;
            r0.set(r1)
            return
    }
}
