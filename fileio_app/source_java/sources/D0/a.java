package D0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f907a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final java.lang.Object[] f908b = null;

    static {
            r0 = 0
            int[] r1 = new int[r0]
            D0.a.f907a = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            D0.a.f908b = r0
            return
    }

    public static final int a(int[] r3, int r4, int r5) {
            int r4 = r4 + (-1)
            r0 = 0
        L3:
            if (r0 > r4) goto L16
            int r1 = r0 + r4
            int r1 = r1 >>> 1
            r2 = r3[r1]
            if (r2 >= r5) goto L10
            int r0 = r1 + 1
            goto L3
        L10:
            if (r2 <= r5) goto L15
            int r4 = r1 + (-1)
            goto L3
        L15:
            return r1
        L16:
            int r3 = ~r0
            return r3
    }
}
