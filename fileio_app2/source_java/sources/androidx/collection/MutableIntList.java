package androidx.collection;
/* compiled from: IntList.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\u0018\u0010\b\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0001J\u0018\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0001J\u0018\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0003J\u0011\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0001H\u0086\u0002J\u0011\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086\u0002J\u0011\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0001H\u0086\u0002J\u0011\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0086\nJ\u0011\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086\u0002J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0001J\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u0003J\u001a\u0010\u0017\u001a\u00020\u000b2\b\b\u0001\u0010\u0018\u001a\u00020\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u0003J\u000e\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0001J\u000e\u0010\u001a\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\u001b\u0010\u001b\u001a\u00020\u00032\b\b\u0001\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0086\u0002J\u0006\u0010\u001c\u001a\u00020\u000bJ\u0006\u0010\u001d\u001a\u00020\u000bJ\u0010\u0010\u001e\u001a\u00020\u000b2\b\b\u0002\u0010\u001f\u001a\u00020\u0003R\u0012\u0010\u0005\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006 "}, d2 = {"Landroidx/collection/MutableIntList;", "Landroidx/collection/IntList;", "initialCapacity", "", "(I)V", "capacity", "getCapacity", "()I", "add", "", "element", "", "index", "addAll", "elements", "", "clear", "ensureCapacity", "minusAssign", "plusAssign", "remove", "removeAll", "removeAt", "removeRange", "start", "end", "retainAll", "set", "sort", "sortDescending", "trim", "minCapacity", "collection"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableIntList extends androidx.collection.IntList {
    public MutableIntList() {
            r3 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            r3.<init>(r2, r0, r1)
            return
    }

    public MutableIntList(int r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public /* synthetic */ MutableIntList(int r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            r1 = 16
        L6:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void trim$default(androidx.collection.MutableIntList r0, int r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            int r1 = r0._size
        L6:
            r0.trim(r1)
            return
    }

    public final void add(int r4, int r5) {
            r3 = this;
            if (r4 < 0) goto L23
            int r0 = r3._size
            if (r4 > r0) goto L23
            int r0 = r3._size
            int r0 = r0 + 1
            r3.ensureCapacity(r0)
            int[] r0 = r3.content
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

    public final boolean add(int r4) {
            r3 = this;
            int r0 = r3._size
            r1 = 1
            int r0 = r0 + r1
            r3.ensureCapacity(r0)
            int[] r0 = r3.content
            int r2 = r3._size
            r0[r2] = r4
            int r4 = r3._size
            int r4 = r4 + r1
            r3._size = r4
            return r1
    }

    public final boolean addAll(int r5, androidx.collection.IntList r6) {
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
            int[] r0 = r4.content
            int r2 = r4._size
            if (r5 == r2) goto L29
            int r2 = r6._size
            int r2 = r2 + r5
            int r3 = r4._size
            kotlin.collections.ArraysKt.copyInto(r0, r0, r2, r5, r3)
        L29:
            int[] r2 = r6.content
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

    public final boolean addAll(int r9, int[] r10) {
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
            int[] r2 = r8.content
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

    public final boolean addAll(androidx.collection.IntList r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            boolean r2 = r1.addAll(r0, r2)
            return r2
    }

    public final boolean addAll(int[] r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            boolean r2 = r1.addAll(r0, r2)
            return r2
    }

    public final void clear() {
            r1 = this;
            r0 = 0
            r1._size = r0
            return
    }

    public final void ensureCapacity(int r3) {
            r2 = this;
            int[] r0 = r2.content
            int r1 = r0.length
            if (r1 >= r3) goto L19
            int r1 = r0.length
            int r1 = r1 * 3
            int r1 = r1 / 2
            int r3 = java.lang.Math.max(r3, r1)
            int[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r2.content = r3
        L19:
            return
    }

    public final int getCapacity() {
            r1 = this;
            int[] r0 = r1.content
            int r0 = r0.length
            return r0
    }

    public final void minusAssign(int r1) {
            r0 = this;
            r0.remove(r1)
            return
    }

    public final void minusAssign(androidx.collection.IntList r4) {
            r3 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int[] r0 = r4.content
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

    public final void minusAssign(int[] r4) {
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

    public final void plusAssign(int r1) {
            r0 = this;
            r0.add(r1)
            return
    }

    public final void plusAssign(androidx.collection.IntList r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.addAll(r0, r2)
            return
    }

    public final void plusAssign(int[] r2) {
            r1 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r1._size
            r1.addAll(r0, r2)
            return
    }

    public final boolean remove(int r1) {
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

    public final boolean removeAll(androidx.collection.IntList r7) {
            r6 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r6._size
            int r1 = r7._size
            r2 = 1
            int r1 = r1 - r2
            r3 = 0
            if (r1 < 0) goto L1b
            r4 = r3
        Lf:
            int r5 = r7.get(r4)
            r6.remove(r5)
            if (r4 == r1) goto L1b
            int r4 = r4 + 1
            goto Lf
        L1b:
            int r7 = r6._size
            if (r0 == r7) goto L20
            goto L21
        L20:
            r2 = r3
        L21:
            return r2
    }

    public final boolean removeAll(int[] r6) {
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

    public final int removeAt(int r5) {
            r4 = this;
            if (r5 < 0) goto L21
            int r0 = r4._size
            if (r5 >= r0) goto L21
            int[] r0 = r4.content
            r1 = r0[r5]
            r2 = r4
            androidx.collection.IntList r2 = (androidx.collection.IntList) r2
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
            return r1
        L21:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            java.lang.StringBuilder r5 = r1.append(r5)
            java.lang.String r1 = " must be in 0.."
            java.lang.StringBuilder r5 = r5.append(r1)
            r1 = r4
            androidx.collection.IntList r1 = (androidx.collection.IntList) r1
            int r1 = r1._size
            int r1 = r1 + (-1)
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
    }

    public final void removeRange(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = "Start ("
            if (r4 < 0) goto L49
            int r1 = r3._size
            if (r4 > r1) goto L49
            if (r5 < 0) goto L49
            int r1 = r3._size
            if (r5 > r1) goto L49
            if (r5 < r4) goto L26
            if (r5 == r4) goto L25
            int r0 = r3._size
            if (r5 >= r0) goto L1f
            int[] r0 = r3.content
            int[] r1 = r3.content
            int r2 = r3._size
            kotlin.collections.ArraysKt.copyInto(r0, r1, r4, r5, r2)
        L1f:
            int r0 = r3._size
            int r5 = r5 - r4
            int r0 = r0 - r5
            r3._size = r0
        L25:
            return
        L26:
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
        L49:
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

    public final boolean retainAll(androidx.collection.IntList r6) {
            r5 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r0 = r5._size
            int[] r1 = r5.content
            r2 = r5
            androidx.collection.IntList r2 = (androidx.collection.IntList) r2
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

    public final boolean retainAll(int[] r11) {
            r10 = this;
            java.lang.String r0 = "elements"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r0 = r10._size
            int[] r1 = r10.content
            r2 = r10
            androidx.collection.IntList r2 = (androidx.collection.IntList) r2
            int r2 = r2._size
            r3 = 1
            int r2 = r2 - r3
        L10:
            r4 = 0
            r5 = -1
            if (r5 >= r2) goto L30
            r6 = r1[r2]
            int r7 = r11.length
            r8 = r4
        L18:
            if (r8 >= r7) goto L28
            r9 = r11[r8]
            if (r9 != r6) goto L20
            r9 = r3
            goto L21
        L20:
            r9 = r4
        L21:
            if (r9 == 0) goto L25
            r5 = r8
            goto L28
        L25:
            int r8 = r8 + 1
            goto L18
        L28:
            if (r5 >= 0) goto L2d
            r10.removeAt(r2)
        L2d:
            int r2 = r2 + (-1)
            goto L10
        L30:
            int r11 = r10._size
            if (r0 == r11) goto L35
            goto L36
        L35:
            r3 = r4
        L36:
            return r3
    }

    public final int set(int r3, int r4) {
            r2 = this;
            if (r3 < 0) goto Ld
            int r0 = r2._size
            if (r3 >= r0) goto Ld
            int[] r0 = r2.content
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
            androidx.collection.IntList r0 = (androidx.collection.IntList) r0
            int r0 = r0._size
            int r0 = r0 + (-1)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public final void sort() {
            r3 = this;
            int r0 = r3._size
            if (r0 != 0) goto L5
            return
        L5:
            int[] r0 = r3.content
            r1 = 0
            int r2 = r3._size
            kotlin.collections.ArraysKt.sort(r0, r1, r2)
            return
    }

    public final void sortDescending() {
            r3 = this;
            int r0 = r3._size
            if (r0 != 0) goto L5
            return
        L5:
            int[] r0 = r3.content
            r1 = 0
            int r2 = r3._size
            kotlin.collections.ArraysKt.sortDescending(r0, r1, r2)
            return
    }

    public final void trim(int r2) {
            r1 = this;
            int r0 = r1._size
            int r2 = java.lang.Math.max(r2, r0)
            int[] r0 = r1.content
            int r0 = r0.length
            if (r0 <= r2) goto L18
            int[] r0 = r1.content
            int[] r2 = java.util.Arrays.copyOf(r0, r2)
            java.lang.String r0 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r1.content = r2
        L18:
            return
    }
}
