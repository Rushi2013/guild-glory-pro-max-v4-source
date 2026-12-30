package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class InclusiveIntRange {
    private final int max;
    private final int min;

    private InclusiveIntRange(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.min = r1
            r0.max = r2
            return
    }

    public static com.android.apksig.internal.util.InclusiveIntRange from(int r2) {
            com.android.apksig.internal.util.InclusiveIntRange r0 = new com.android.apksig.internal.util.InclusiveIntRange
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0.<init>(r2, r1)
            return r0
    }

    public static com.android.apksig.internal.util.InclusiveIntRange fromTo(int r1, int r2) {
            com.android.apksig.internal.util.InclusiveIntRange r0 = new com.android.apksig.internal.util.InclusiveIntRange
            r0.<init>(r1, r2)
            return r0
    }

    public int getMax() {
            r1 = this;
            int r0 = r1.max
            return r0
    }

    public int getMin() {
            r1 = this;
            int r0 = r1.min
            return r0
    }

    public java.util.List<com.android.apksig.internal.util.InclusiveIntRange> getValuesNotIn(java.util.List<com.android.apksig.internal.util.InclusiveIntRange> r8) {
            r7 = this;
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto Lb
            java.util.List r0 = java.util.Collections.singletonList(r7)
            return r0
        Lb:
            int r0 = r7.min
            r1 = 0
            java.util.Iterator r2 = r8.iterator()
        L12:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L4a
            java.lang.Object r3 = r2.next()
            com.android.apksig.internal.util.InclusiveIntRange r3 = (com.android.apksig.internal.util.InclusiveIntRange) r3
            int r4 = r3.max
            if (r0 <= r4) goto L23
            goto L12
        L23:
            int r5 = r3.min
            int r6 = r3.min
            if (r0 >= r6) goto L3a
            if (r1 != 0) goto L31
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r1 = r6
        L31:
            int r6 = r5 + (-1)
            com.android.apksig.internal.util.InclusiveIntRange r6 = fromTo(r0, r6)
            r1.add(r6)
        L3a:
            int r6 = r7.max
            if (r4 < r6) goto L47
            if (r1 == 0) goto L42
            r2 = r1
            goto L46
        L42:
            java.util.List r2 = java.util.Collections.emptyList()
        L46:
            return r2
        L47:
            int r0 = r4 + 1
            goto L12
        L4a:
            int r2 = r7.max
            if (r0 > r2) goto L60
            if (r1 != 0) goto L57
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 1
            r2.<init>(r3)
            r1 = r2
        L57:
            int r2 = r7.max
            com.android.apksig.internal.util.InclusiveIntRange r2 = fromTo(r0, r2)
            r1.add(r2)
        L60:
            if (r1 == 0) goto L64
            r2 = r1
            goto L68
        L64:
            java.util.List r2 = java.util.Collections.emptyList()
        L68:
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "["
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.min
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.max
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r1 >= r2) goto L34
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r3.max
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "]"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            goto L36
        L34:
            java.lang.String r1 = "∞)"
        L36:
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
