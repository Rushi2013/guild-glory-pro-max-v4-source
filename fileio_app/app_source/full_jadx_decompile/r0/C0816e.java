package r0;
/* renamed from: r0.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0816e extends r0.AbstractC0810b {

    /* renamed from: c  reason: collision with root package name */
    public static r0.C0816e f6786c;

    @Override // r0.AbstractC0810b
    public final int[] a(int r5) {
            r4 = this;
            java.lang.String r0 = r4.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            if (r5 < r0) goto Lf
            return r1
        Lf:
            if (r5 >= 0) goto L12
            r5 = 0
        L12:
            if (r5 >= r0) goto L29
            java.lang.String r2 = r4.c()
            char r2 = r2.charAt(r5)
            r3 = 10
            if (r2 != r3) goto L29
            boolean r2 = r4.f(r5)
            if (r2 != 0) goto L29
            int r5 = r5 + 1
            goto L12
        L29:
            if (r5 < r0) goto L2c
            return r1
        L2c:
            int r1 = r5 + 1
        L2e:
            if (r1 >= r0) goto L39
            boolean r2 = r4.e(r1)
            if (r2 != 0) goto L39
            int r1 = r1 + 1
            goto L2e
        L39:
            int[] r5 = r4.b(r5, r1)
            return r5
    }

    @Override // r0.AbstractC0810b
    public final int[] d(int r4) {
            r3 = this;
            java.lang.String r0 = r3.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            if (r4 > 0) goto Lf
            return r1
        Lf:
            if (r4 <= r0) goto L12
            r4 = r0
        L12:
            if (r4 <= 0) goto L2b
            java.lang.String r0 = r3.c()
            int r2 = r4 + (-1)
            char r0 = r0.charAt(r2)
            r2 = 10
            if (r0 != r2) goto L2b
            boolean r0 = r3.e(r4)
            if (r0 != 0) goto L2b
            int r4 = r4 + (-1)
            goto L12
        L2b:
            if (r4 > 0) goto L2e
            return r1
        L2e:
            int r0 = r4 + (-1)
        L30:
            if (r0 <= 0) goto L3b
            boolean r1 = r3.f(r0)
            if (r1 != 0) goto L3b
            int r0 = r0 + (-1)
            goto L30
        L3b:
            int[] r4 = r3.b(r0, r4)
            return r4
    }

    public final boolean e(int r3) {
            r2 = this;
            if (r3 <= 0) goto L26
            java.lang.String r0 = r2.c()
            int r1 = r3 + (-1)
            char r0 = r0.charAt(r1)
            r1 = 10
            if (r0 == r1) goto L26
            java.lang.String r0 = r2.c()
            int r0 = r0.length()
            if (r3 == r0) goto L24
            java.lang.String r0 = r2.c()
            char r3 = r0.charAt(r3)
            if (r3 != r1) goto L26
        L24:
            r3 = 1
            goto L27
        L26:
            r3 = 0
        L27:
            return r3
    }

    public final boolean f(int r4) {
            r3 = this;
            java.lang.String r0 = r3.c()
            char r0 = r0.charAt(r4)
            r1 = 10
            if (r0 == r1) goto L1b
            r0 = 1
            if (r4 == 0) goto L1c
            java.lang.String r2 = r3.c()
            int r4 = r4 - r0
            char r4 = r2.charAt(r4)
            if (r4 != r1) goto L1b
            goto L1c
        L1b:
            r0 = 0
        L1c:
            return r0
    }
}
