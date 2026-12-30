package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static final java.lang.Object[] f935a = null;

    static {
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            D1.h.f935a = r0
            return
    }

    public static final java.lang.Object[] a(java.util.Collection r5) {
            java.lang.String r0 = "collection"
            D1.i.e(r5, r0)
            int r0 = r5.size()
            java.lang.Object[] r1 = D1.h.f935a
            if (r0 != 0) goto Le
            goto L5d
        Le:
            java.util.Iterator r5 = r5.iterator()
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L19
            goto L5d
        L19:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r4 = r1
            r1 = r0
            r0 = r4
        L1f:
            int r2 = r0 + 1
            java.lang.Object r3 = r5.next()
            r1[r0] = r3
            int r0 = r1.length
            java.lang.String r3 = "copyOf(...)"
            if (r2 < r0) goto L50
            boolean r0 = r5.hasNext()
            if (r0 != 0) goto L33
            goto L5d
        L33:
            int r0 = r2 * 3
            int r0 = r0 + 1
            int r0 = r0 >>> 1
            if (r0 > r2) goto L47
            r0 = 2147483645(0x7ffffffd, float:NaN)
            if (r2 >= r0) goto L41
            goto L47
        L41:
            java.lang.OutOfMemoryError r5 = new java.lang.OutOfMemoryError
            r5.<init>()
            throw r5
        L47:
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            D1.i.d(r1, r3)
        L4e:
            r0 = r2
            goto L1f
        L50:
            boolean r0 = r5.hasNext()
            if (r0 != 0) goto L4e
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            D1.i.d(r1, r3)
        L5d:
            return r1
    }

    public static final java.lang.Object[] b(java.util.Collection r5, java.lang.Object[] r6) {
            java.lang.String r0 = "collection"
            D1.i.e(r5, r0)
            r6.getClass()
            int r0 = r5.size()
            r1 = 0
            r2 = 0
            if (r0 != 0) goto L17
            int r5 = r6.length
            if (r5 <= 0) goto L83
            r6[r2] = r1
            goto L83
        L17:
            java.util.Iterator r5 = r5.iterator()
            boolean r3 = r5.hasNext()
            if (r3 != 0) goto L27
            int r5 = r6.length
            if (r5 <= 0) goto L83
            r6[r2] = r1
            goto L83
        L27:
            int r3 = r6.length
            if (r0 > r3) goto L2c
            r0 = r6
            goto L3f
        L2c:
            java.lang.Class r3 = r6.getClass()
            java.lang.Class r3 = r3.getComponentType()
            java.lang.Object r0 = java.lang.reflect.Array.newInstance(r3, r0)
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>"
            D1.i.c(r0, r3)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
        L3f:
            int r3 = r2 + 1
            java.lang.Object r4 = r5.next()
            r0[r2] = r4
            int r2 = r0.length
            java.lang.String r4 = "copyOf(...)"
            if (r3 < r2) goto L71
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L54
            r6 = r0
            goto L83
        L54:
            int r2 = r3 * 3
            int r2 = r2 + 1
            int r2 = r2 >>> 1
            if (r2 > r3) goto L68
            r2 = 2147483645(0x7ffffffd, float:NaN)
            if (r3 >= r2) goto L62
            goto L68
        L62:
            java.lang.OutOfMemoryError r5 = new java.lang.OutOfMemoryError
            r5.<init>()
            throw r5
        L68:
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            D1.i.d(r0, r4)
        L6f:
            r2 = r3
            goto L3f
        L71:
            boolean r2 = r5.hasNext()
            if (r2 != 0) goto L6f
            if (r0 != r6) goto L7c
            r6[r3] = r1
            goto L83
        L7c:
            java.lang.Object[] r6 = java.util.Arrays.copyOf(r0, r3)
            D1.i.d(r6, r4)
        L83:
            return r6
    }
}
