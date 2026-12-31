package androidx.compose.runtime.internal;
/* compiled from: ThreadMap.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/internal/ThreadMap;", "", "size", "", "keys", "", "values", "", "(I[J[Ljava/lang/Object;)V", "[Ljava/lang/Object;", "find", "key", "", "get", "newWith", "value", "trySet", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ThreadMap {
    public static final int $stable = 8;
    private final long[] keys;
    private final int size;
    private final java.lang.Object[] values;

    static {
            return
    }

    public ThreadMap(int r1, long[] r2, java.lang.Object[] r3) {
            r0 = this;
            r0.<init>()
            r0.size = r1
            r0.keys = r2
            r0.values = r3
            return
    }

    private final int find(long r9) {
            r8 = this;
            int r0 = r8.size
            int r0 = r0 + (-1)
            r1 = -1
            if (r0 == r1) goto L37
            r2 = 0
            if (r0 == 0) goto L28
        La:
            if (r2 > r0) goto L24
            int r1 = r2 + r0
            int r1 = r1 >>> 1
            long[] r3 = r8.keys
            r4 = r3[r1]
            long r4 = r4 - r9
            r6 = 0
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 >= 0) goto L1e
            int r2 = r1 + 1
            goto La
        L1e:
            if (r3 <= 0) goto L23
            int r0 = r1 + (-1)
            goto La
        L23:
            return r1
        L24:
            int r2 = r2 + 1
            int r9 = -r2
            return r9
        L28:
            long[] r0 = r8.keys
            r3 = r0[r2]
            int r0 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r0 != 0) goto L32
            r1 = r2
            goto L37
        L32:
            int r9 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r9 <= 0) goto L37
            r1 = -2
        L37:
            return r1
    }

    public final java.lang.Object get(long r1) {
            r0 = this;
            int r1 = r0.find(r1)
            if (r1 < 0) goto Lb
            java.lang.Object[] r2 = r0.values
            r1 = r2[r1]
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public final androidx.compose.runtime.internal.ThreadMap newWith(long r12, java.lang.Object r14) {
            r11 = this;
            int r0 = r11.size
            java.lang.Object[] r1 = r11.values
            int r2 = r1.length
            r3 = 0
            r4 = r3
            r5 = r4
        L8:
            if (r4 >= r2) goto L13
            r6 = r1[r4]
            if (r6 == 0) goto L10
            int r5 = r5 + 1
        L10:
            int r4 = r4 + 1
            goto L8
        L13:
            int r1 = r5 + 1
            long[] r2 = new long[r1]
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r6 = 1
            if (r1 <= r6) goto L5b
            r6 = r3
        L1d:
            if (r3 >= r1) goto L3f
            if (r6 >= r0) goto L3f
            long[] r7 = r11.keys
            r8 = r7[r6]
            java.lang.Object[] r7 = r11.values
            r7 = r7[r6]
            int r10 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r10 <= 0) goto L34
            r2[r3] = r12
            r4[r3] = r14
            int r3 = r3 + 1
            goto L3f
        L34:
            if (r7 == 0) goto L3c
            r2[r3] = r8
            r4[r3] = r7
            int r3 = r3 + 1
        L3c:
            int r6 = r6 + 1
            goto L1d
        L3f:
            if (r6 != r0) goto L46
            r2[r5] = r12
            r4[r5] = r14
            goto L5f
        L46:
            if (r3 >= r1) goto L5f
            long[] r12 = r11.keys
            r13 = r12[r6]
            java.lang.Object[] r12 = r11.values
            r12 = r12[r6]
            if (r12 == 0) goto L58
            r2[r3] = r13
            r4[r3] = r12
            int r3 = r3 + 1
        L58:
            int r6 = r6 + 1
            goto L46
        L5b:
            r2[r3] = r12
            r4[r3] = r14
        L5f:
            androidx.compose.runtime.internal.ThreadMap r12 = new androidx.compose.runtime.internal.ThreadMap
            r12.<init>(r1, r2, r4)
            return r12
    }

    public final boolean trySet(long r1, java.lang.Object r3) {
            r0 = this;
            int r1 = r0.find(r1)
            if (r1 >= 0) goto L8
            r1 = 0
            return r1
        L8:
            java.lang.Object[] r2 = r0.values
            r2[r1] = r3
            r1 = 1
            return r1
    }
}
