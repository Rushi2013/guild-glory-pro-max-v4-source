package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final java.lang.Object f4278a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final java.lang.Object[] f4279b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final java.lang.Object f4280c = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            j.n.f4278a = r0
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            j.n.f4279b = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            j.n.f4280c = r0
            return
    }

    public static final void a(j.C0380g r1, int r2) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            int[] r0 = new int[r2]
            r1.f4266d = r0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.f4267e = r2
            return
    }

    public static final int b(j.C0380g r4, java.lang.Object r5, int r6) {
            java.lang.String r0 = "<this>"
            D1.i.e(r4, r0)
            int r0 = r4.f4268f
            if (r0 != 0) goto Lb
            r4 = -1
            return r4
        Lb:
            int[] r1 = r4.f4266d     // Catch: java.lang.IndexOutOfBoundsException -> L53
            int r2 = r4.f4268f     // Catch: java.lang.IndexOutOfBoundsException -> L53
            int r1 = k.AbstractC0389a.a(r1, r2, r6)     // Catch: java.lang.IndexOutOfBoundsException -> L53
            if (r1 >= 0) goto L16
            return r1
        L16:
            java.lang.Object[] r2 = r4.f4267e
            r2 = r2[r1]
            boolean r2 = D1.i.a(r5, r2)
            if (r2 == 0) goto L21
            return r1
        L21:
            int r2 = r1 + 1
        L23:
            if (r2 >= r0) goto L39
            int[] r3 = r4.f4266d
            r3 = r3[r2]
            if (r3 != r6) goto L39
            java.lang.Object[] r3 = r4.f4267e
            r3 = r3[r2]
            boolean r3 = D1.i.a(r5, r3)
            if (r3 == 0) goto L36
            return r2
        L36:
            int r2 = r2 + 1
            goto L23
        L39:
            int r1 = r1 + (-1)
        L3b:
            if (r1 < 0) goto L51
            int[] r0 = r4.f4266d
            r0 = r0[r1]
            if (r0 != r6) goto L51
            java.lang.Object[] r0 = r4.f4267e
            r0 = r0[r1]
            boolean r0 = D1.i.a(r5, r0)
            if (r0 == 0) goto L4e
            return r1
        L4e:
            int r1 = r1 + (-1)
            goto L3b
        L51:
            int r4 = ~r2
            return r4
        L53:
            java.util.ConcurrentModificationException r4 = new java.util.ConcurrentModificationException
            r4.<init>()
            throw r4
    }
}
