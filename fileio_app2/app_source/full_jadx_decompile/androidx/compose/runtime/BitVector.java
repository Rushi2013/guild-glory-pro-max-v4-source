package androidx.compose.runtime;
/* compiled from: SlotTable.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tH\u0086\u0002J\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tJ\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\rH\u0086\u0002J\u0016\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/BitVector;", "", "()V", "first", "", "others", "", "second", "size", "", "getSize", "()I", "get", "", "index", "nextClear", "nextSet", "set", "", "value", "setRange", "start", "end", "toString", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BitVector {
    public static final int $stable = 8;
    private long first;
    private long[] others;
    private long second;

    static {
            return
    }

    public BitVector() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean get(int r11) {
            r10 = this;
            if (r11 < 0) goto L46
            int r0 = r10.getSize()
            if (r11 >= r0) goto L46
            r0 = 1
            r1 = 0
            r3 = 1
            r5 = 64
            r6 = 0
            if (r11 >= r5) goto L1d
            long r7 = r10.first
            long r3 = r3 << r11
            long r3 = r3 & r7
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r6
        L1c:
            return r0
        L1d:
            r7 = 128(0x80, float:1.8E-43)
            if (r11 >= r7) goto L2d
            long r7 = r10.second
            int r11 = r11 - r5
            long r3 = r3 << r11
            long r3 = r3 & r7
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 == 0) goto L2b
            goto L2c
        L2b:
            r0 = r6
        L2c:
            return r0
        L2d:
            long[] r7 = r10.others
            if (r7 != 0) goto L32
            return r6
        L32:
            int r8 = r11 / 64
            int r8 = r8 + (-2)
            int r9 = r7.length
            if (r8 < r9) goto L3a
            return r6
        L3a:
            int r11 = r11 % r5
            r8 = r7[r8]
            long r3 = r3 << r11
            long r3 = r3 & r8
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 == 0) goto L44
            goto L45
        L44:
            r0 = r6
        L45:
            return r0
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            java.lang.StringBuilder r11 = r1.append(r11)
            java.lang.String r1 = " out of bound"
            java.lang.StringBuilder r11 = r11.append(r1)
            java.lang.String r11 = r11.toString()
            java.lang.String r11 = r11.toString()
            r0.<init>(r11)
            throw r0
    }

    public final int getSize() {
            r1 = this;
            long[] r0 = r1.others
            if (r0 == 0) goto La
            int r0 = r0.length
            int r0 = r0 + 2
            int r0 = r0 * 64
            goto Lc
        La:
            r0 = 128(0x80, float:1.8E-43)
        Lc:
            return r0
    }

    public final int nextClear(int r3) {
            r2 = this;
            int r0 = r2.getSize()
        L4:
            if (r3 >= r0) goto L10
            boolean r1 = r2.get(r3)
            if (r1 != 0) goto Ld
            return r3
        Ld:
            int r3 = r3 + 1
            goto L4
        L10:
            r3 = 2147483647(0x7fffffff, float:NaN)
            return r3
    }

    public final int nextSet(int r3) {
            r2 = this;
            int r0 = r2.getSize()
        L4:
            if (r3 >= r0) goto L10
            boolean r1 = r2.get(r3)
            if (r1 == 0) goto Ld
            return r3
        Ld:
            int r3 = r3 + 1
            goto L4
        L10:
            r3 = 2147483647(0x7fffffff, float:NaN)
            return r3
    }

    public final void set(int r6, boolean r7) {
            r5 = this;
            r0 = 1
            r2 = 64
            if (r6 >= r2) goto L14
            long r0 = r0 << r6
            if (r7 == 0) goto Ld
            long r6 = r5.first
            long r6 = r6 | r0
            goto L11
        Ld:
            long r6 = r5.first
            long r0 = ~r0
            long r6 = r6 & r0
        L11:
            r5.first = r6
            return
        L14:
            r3 = 128(0x80, float:1.8E-43)
            if (r6 >= r3) goto L27
            int r6 = r6 - r2
            long r0 = r0 << r6
            if (r7 == 0) goto L20
            long r6 = r5.second
            long r6 = r6 | r0
            goto L24
        L20:
            long r6 = r5.second
            long r0 = ~r0
            long r6 = r6 & r0
        L24:
            r5.second = r6
            return
        L27:
            int r3 = r6 / 64
            int r4 = r3 + (-2)
            int r6 = r6 % r2
            long r0 = r0 << r6
            long[] r6 = r5.others
            if (r6 != 0) goto L3a
            r6 = r5
            androidx.compose.runtime.BitVector r6 = (androidx.compose.runtime.BitVector) r6
            int r6 = r3 + (-1)
            long[] r6 = new long[r6]
            r5.others = r6
        L3a:
            int r2 = r6.length
            if (r4 < r2) goto L4a
            int r3 = r3 + (-1)
            long[] r6 = java.util.Arrays.copyOf(r6, r3)
            java.lang.String r2 = "copyOf(this, newSize)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
            r5.others = r6
        L4a:
            r2 = r6[r4]
            if (r7 == 0) goto L50
            long r0 = r0 | r2
            goto L52
        L50:
            long r0 = ~r0
            long r0 = r0 & r2
        L52:
            r6[r4] = r0
            return
    }

    public final void setRange(int r2, int r3) {
            r1 = this;
        L0:
            if (r2 >= r3) goto L9
            r0 = 1
            r1.set(r2, r0)
            int r2 = r2 + 1
            goto L0
        L9:
            return
    }

    public java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BitVector ["
            r0.<init>(r1)
            int r1 = r6.getSize()
            r2 = 1
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r1) goto L24
            boolean r5 = r6.get(r4)
            if (r5 == 0) goto L21
            if (r2 != 0) goto L1d
            java.lang.String r2 = ", "
            r0.append(r2)
        L1d:
            r0.append(r4)
            r2 = r3
        L21:
            int r4 = r4 + 1
            goto Le
        L24:
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
    }
}
