package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public int f2629a;

    /* renamed from: b  reason: collision with root package name */
    public int f2630b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object f2631c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object f2632d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f2633e;

    public int a(int r8) {
            r7 = this;
            int r0 = r7.f2629a
            int r0 = r0 + 1
            java.lang.Object r1 = r7.f2631c
            int[] r1 = (int[]) r1
            int r2 = r1.length
            r3 = 14
            r4 = 0
            if (r0 > r2) goto Lf
            goto L23
        Lf:
            int r2 = r2 * 2
            int[] r0 = new int[r2]
            int[] r2 = new int[r2]
            s1.k.u0(r1, r0, r4, r4, r3)
            java.lang.Object r1 = r7.f2632d
            int[] r1 = (int[]) r1
            s1.k.u0(r1, r2, r4, r4, r3)
            r7.f2631c = r0
            r7.f2632d = r2
        L23:
            int r0 = r7.f2629a
            int r1 = r0 + 1
            r7.f2629a = r1
            java.lang.Object r1 = r7.f2633e
            int[] r1 = (int[]) r1
            int r1 = r1.length
            int r2 = r7.f2630b
            if (r2 < r1) goto L48
            int r1 = r1 * 2
            int[] r2 = new int[r1]
            r5 = r4
        L37:
            if (r5 >= r1) goto L3f
            int r6 = r5 + 1
            r2[r5] = r6
            r5 = r6
            goto L37
        L3f:
            java.lang.Object r1 = r7.f2633e
            int[] r1 = (int[]) r1
            s1.k.u0(r1, r2, r4, r4, r3)
            r7.f2633e = r2
        L48:
            int r1 = r7.f2630b
            java.lang.Object r2 = r7.f2633e
            int[] r2 = (int[]) r2
            r3 = r2[r1]
            r7.f2630b = r3
            java.lang.Object r3 = r7.f2631c
            int[] r3 = (int[]) r3
            r3[r0] = r8
            java.lang.Object r8 = r7.f2632d
            int[] r8 = (int[]) r8
            r8[r0] = r1
            r2[r1] = r0
            r8 = r3[r0]
        L62:
            if (r0 <= 0) goto L73
            int r2 = r0 + 1
            int r2 = r2 >> 1
            int r2 = r2 + (-1)
            r4 = r3[r2]
            if (r4 <= r8) goto L73
            r7.b(r2, r0)
            r0 = r2
            goto L62
        L73:
            return r1
    }

    public void b(int r6, int r7) {
            r5 = this;
            java.lang.Object r0 = r5.f2631c
            int[] r0 = (int[]) r0
            java.lang.Object r1 = r5.f2632d
            int[] r1 = (int[]) r1
            java.lang.Object r2 = r5.f2633e
            int[] r2 = (int[]) r2
            r3 = r0[r6]
            r4 = r0[r7]
            r0[r6] = r4
            r0[r7] = r3
            r0 = r1[r6]
            r3 = r1[r7]
            r1[r6] = r3
            r1[r7] = r0
            r0 = r1[r6]
            r2[r0] = r6
            r6 = r1[r7]
            r2[r6] = r7
            return
    }
}
