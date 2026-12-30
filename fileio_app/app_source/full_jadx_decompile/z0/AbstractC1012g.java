package z0;
/* renamed from: z0.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC1012g {

    /* renamed from: a  reason: collision with root package name */
    public static final z0.C1011f f8136a = null;

    static {
            z0.f r0 = new z0.f
            java.lang.String r1 = ""
            r2 = 0
            r3 = 6
            r0.<init>(r1, r2, r3)
            z0.AbstractC1012g.f8136a = r0
            return
    }

    public static final java.util.ArrayList a(java.util.List r9, int r10, int r11) {
            if (r10 > r11) goto L69
            r0 = 0
            if (r9 != 0) goto L6
            goto L68
        L6:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r9.size()
            r1.<init>(r2)
            int r2 = r9.size()
            r3 = 0
            r4 = r3
        L15:
            if (r4 >= r2) goto L2e
            java.lang.Object r5 = r9.get(r4)
            r6 = r5
            z0.d r6 = (z0.C1009d) r6
            int r7 = r6.f8129b
            int r6 = r6.f8130c
            boolean r6 = c(r10, r11, r7, r6)
            if (r6 == 0) goto L2b
            r1.add(r5)
        L2b:
            int r4 = r4 + 1
            goto L15
        L2e:
            java.util.ArrayList r9 = new java.util.ArrayList
            int r2 = r1.size()
            r9.<init>(r2)
            int r2 = r1.size()
        L3b:
            if (r3 >= r2) goto L60
            java.lang.Object r4 = r1.get(r3)
            z0.d r4 = (z0.C1009d) r4
            z0.d r5 = new z0.d
            java.lang.Object r6 = r4.f8128a
            int r7 = r4.f8129b
            int r7 = java.lang.Math.max(r10, r7)
            int r7 = r7 - r10
            int r8 = r4.f8130c
            int r8 = java.lang.Math.min(r11, r8)
            int r8 = r8 - r10
            java.lang.String r4 = r4.f8131d
            r5.<init>(r6, r7, r8, r4)
            r9.add(r5)
            int r3 = r3 + 1
            goto L3b
        L60:
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto L67
            goto L68
        L67:
            r0 = r9
        L68:
            return r0
        L69:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "start ("
            r9.<init>(r0)
            r9.append(r10)
            java.lang.String r10 = ") should be less than or equal to end ("
            r9.append(r10)
            r9.append(r11)
            r10 = 41
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
    }

    public static final java.util.List b(z0.C1011f r7, int r8, int r9) {
            r0 = 0
            if (r8 != r9) goto L4
            return r0
        L4:
            java.util.List r1 = r7.f8133b
            if (r1 != 0) goto L9
            return r0
        L9:
            if (r8 != 0) goto L14
            java.lang.String r7 = r7.f8132a
            int r7 = r7.length()
            if (r9 < r7) goto L14
            return r1
        L14:
            java.util.ArrayList r7 = new java.util.ArrayList
            int r0 = r1.size()
            r7.<init>(r0)
            int r0 = r1.size()
            r2 = 0
            r3 = r2
        L23:
            if (r3 >= r0) goto L3c
            java.lang.Object r4 = r1.get(r3)
            r5 = r4
            z0.d r5 = (z0.C1009d) r5
            int r6 = r5.f8129b
            int r5 = r5.f8130c
            boolean r5 = c(r8, r9, r6, r5)
            if (r5 == 0) goto L39
            r7.add(r4)
        L39:
            int r3 = r3 + 1
            goto L23
        L3c:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r7.size()
            r0.<init>(r1)
            int r1 = r7.size()
        L49:
            if (r2 >= r1) goto L6c
            java.lang.Object r3 = r7.get(r2)
            z0.d r3 = (z0.C1009d) r3
            z0.d r4 = new z0.d
            java.lang.Object r5 = r3.f8128a
            int r6 = r3.f8129b
            int r6 = a.AbstractC0220a.u(r6, r8, r9)
            int r6 = r6 - r8
            int r3 = r3.f8130c
            int r3 = a.AbstractC0220a.u(r3, r8, r9)
            int r3 = r3 - r8
            r4.<init>(r6, r3, r5)
            r0.add(r4)
            int r2 = r2 + 1
            goto L49
        L6c:
            return r0
    }

    public static final boolean c(int r4, int r5, int r6, int r7) {
            int r0 = java.lang.Math.max(r4, r6)
            int r1 = java.lang.Math.min(r5, r7)
            r2 = 1
            if (r0 < r1) goto L33
            r0 = 0
            if (r4 > r6) goto L1f
            if (r7 > r5) goto L1f
            if (r5 != r7) goto L33
            if (r6 != r7) goto L16
            r1 = r2
            goto L17
        L16:
            r1 = r0
        L17:
            if (r4 != r5) goto L1b
            r3 = r2
            goto L1c
        L1b:
            r3 = r0
        L1c:
            if (r1 != r3) goto L1f
            goto L33
        L1f:
            if (r6 > r4) goto L32
            if (r5 > r7) goto L32
            if (r7 != r5) goto L33
            if (r4 != r5) goto L29
            r4 = r2
            goto L2a
        L29:
            r4 = r0
        L2a:
            if (r6 != r7) goto L2e
            r5 = r2
            goto L2f
        L2e:
            r5 = r0
        L2f:
            if (r4 != r5) goto L32
            goto L33
        L32:
            r2 = r0
        L33:
            return r2
    }
}
