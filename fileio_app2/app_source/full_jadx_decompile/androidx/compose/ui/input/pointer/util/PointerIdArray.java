package androidx.compose.ui.input.pointer.util;
/* compiled from: PointerIdArray.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0011J\u000e\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0013J\u001e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0006H\u0086\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0006\u0010\u001d\u001a\u00020\rJ\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0011J\u000e\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0013J\u000e\u0010 \u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0006J#\u0010!\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0019\u0010!\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013H\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/ui/input/pointer/util/PointerIdArray;", "", "()V", "internalArray", "", "lastIndex", "", "getLastIndex", "()I", "<set-?>", "size", "getSize", "add", "", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "add-0FcD4WY", "(J)Z", "value", "", "clear", "", "contains", "contains-0FcD4WY", "pointerIdValue", "get", "index", "get-_I2yYro", "(I)J", "isEmpty", "remove", "remove-0FcD4WY", "removeAt", "set", "set-DmW0f2w", "(IJ)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerIdArray {
    public static final int $stable = 8;
    private long[] internalArray;
    private int size;

    static {
            return
    }

    public PointerIdArray() {
            r1 = this;
            r1.<init>()
            r0 = 2
            long[] r0 = new long[r0]
            r1.internalArray = r0
            return
    }

    public final boolean add(long r2) {
            r1 = this;
            boolean r0 = r1.contains(r2)
            if (r0 != 0) goto Ld
            int r0 = r1.size
            r1.set(r0, r2)
            r2 = 1
            return r2
        Ld:
            r2 = 0
            return r2
    }

    /* renamed from: add-0FcD4WY  reason: not valid java name */
    public final boolean m5139add0FcD4WY(long r1) {
            r0 = this;
            boolean r1 = r0.add(r1)
            return r1
    }

    public final void clear() {
            r1 = this;
            r0 = 0
            r1.size = r0
            return
    }

    public final boolean contains(long r7) {
            r6 = this;
            int r0 = r6.size
            r1 = 0
            r2 = r1
        L4:
            if (r2 >= r0) goto L13
            long[] r3 = r6.internalArray
            r4 = r3[r2]
            int r3 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r3 != 0) goto L10
            r7 = 1
            return r7
        L10:
            int r2 = r2 + 1
            goto L4
        L13:
            return r1
    }

    /* renamed from: contains-0FcD4WY  reason: not valid java name */
    public final boolean m5140contains0FcD4WY(long r1) {
            r0 = this;
            boolean r1 = r0.contains(r1)
            return r1
    }

    /* renamed from: get-_I2yYro  reason: not valid java name */
    public final long m5141get_I2yYro(int r4) {
            r3 = this;
            long[] r0 = r3.internalArray
            r1 = r0[r4]
            long r0 = androidx.compose.ui.input.pointer.PointerId.m5026constructorimpl(r1)
            return r0
    }

    public final int getLastIndex() {
            r1 = this;
            int r0 = r1.getSize()
            int r0 = r0 + (-1)
            return r0
    }

    public final int getSize() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.size
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final boolean remove(long r6) {
            r5 = this;
            int r0 = r5.size
            r1 = 0
            r2 = r1
        L4:
            if (r2 >= r0) goto L16
            long r3 = r5.m5141get_I2yYro(r2)
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 != 0) goto L13
            r5.removeAt(r2)
            r6 = 1
            return r6
        L13:
            int r2 = r2 + 1
            goto L4
        L16:
            return r1
    }

    /* renamed from: remove-0FcD4WY  reason: not valid java name */
    public final boolean m5142remove0FcD4WY(long r1) {
            r0 = this;
            boolean r1 = r0.remove(r1)
            return r1
    }

    public final boolean removeAt(int r7) {
            r6 = this;
            int r0 = r6.size
            if (r7 >= r0) goto L19
            r1 = 1
            int r0 = r0 - r1
        L6:
            if (r7 >= r0) goto L12
            long[] r2 = r6.internalArray
            int r3 = r7 + 1
            r4 = r2[r3]
            r2[r7] = r4
            r7 = r3
            goto L6
        L12:
            int r7 = r6.size
            int r7 = r7 + (-1)
            r6.size = r7
            return r1
        L19:
            r7 = 0
            return r7
    }

    public final void set(int r4, long r5) {
            r3 = this;
            long[] r0 = r3.internalArray
            int r1 = r0.length
            if (r4 < r1) goto L19
            int r1 = r4 + 1
            int r2 = r0.length
            int r2 = r2 * 2
            int r1 = java.lang.Math.max(r1, r2)
            long[] r0 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r1 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r3.internalArray = r0
        L19:
            long[] r0 = r3.internalArray
            r0[r4] = r5
            int r5 = r3.size
            if (r4 < r5) goto L25
            int r4 = r4 + 1
            r3.size = r4
        L25:
            return
    }

    /* renamed from: set-DmW0f2w  reason: not valid java name */
    public final void m5143setDmW0f2w(int r1, long r2) {
            r0 = this;
            r0.set(r1, r2)
            return
    }
}
