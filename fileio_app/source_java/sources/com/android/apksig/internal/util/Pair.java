package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class Pair<A, B> {
    private final A mFirst;
    private final B mSecond;

    private Pair(A r1, B r2) {
            r0 = this;
            r0.<init>()
            r0.mFirst = r1
            r0.mSecond = r2
            return
    }

    public static <A, B> com.android.apksig.internal.util.Pair<A, B> of(A r1, B r2) {
            com.android.apksig.internal.util.Pair r0 = new com.android.apksig.internal.util.Pair
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            r1 = 0
            if (r6 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class r3 = r6.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            r2 = r6
            com.android.apksig.internal.util.Pair r2 = (com.android.apksig.internal.util.Pair) r2
            A r3 = r5.mFirst
            if (r3 != 0) goto L1f
            A r3 = r2.mFirst
            if (r3 == 0) goto L2a
            return r1
        L1f:
            A r3 = r5.mFirst
            A r4 = r2.mFirst
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L2a
            return r1
        L2a:
            B r3 = r5.mSecond
            if (r3 != 0) goto L33
            B r3 = r2.mSecond
            if (r3 == 0) goto L3e
            return r1
        L33:
            B r3 = r5.mSecond
            B r4 = r2.mSecond
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L3e
            return r1
        L3e:
            return r0
    }

    public A getFirst() {
            r1 = this;
            A r0 = r1.mFirst
            return r0
    }

    public B getSecond() {
            r1 = this;
            B r0 = r1.mSecond
            return r0
    }

    public int hashCode() {
            r5 = this;
            r0 = 31
            r1 = 1
            int r2 = r1 * 31
            A r3 = r5.mFirst
            r4 = 0
            if (r3 != 0) goto Lc
            r3 = r4
            goto L12
        Lc:
            A r3 = r5.mFirst
            int r3 = r3.hashCode()
        L12:
            int r2 = r2 + r3
            int r1 = r2 * 31
            B r3 = r5.mSecond
            if (r3 != 0) goto L1a
            goto L20
        L1a:
            B r3 = r5.mSecond
            int r4 = r3.hashCode()
        L20:
            int r1 = r1 + r4
            return r1
    }
}
