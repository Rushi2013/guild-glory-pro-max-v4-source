package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v implements java.util.Comparator {

    /* renamed from: a  reason: collision with root package name */
    public static final X.v f3086a = null;

    static {
            X.v r0 = new X.v
            r0.<init>()
            X.v.f3086a = r0
            return
    }

    @Override // java.util.Comparator
    public final int compare(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            X.t r9 = (X.t) r9
            X.t r10 = (X.t) r10
            boolean r0 = X.d.t(r9)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lac
            boolean r0 = X.d.t(r10)
            if (r0 != 0) goto L14
            goto Lac
        L14:
            q0.D r9 = q0.AbstractC0754f.t(r9)
            q0.D r10 = q0.AbstractC0754f.t(r10)
            boolean r0 = D1.i.a(r9, r10)
            if (r0 == 0) goto L24
            goto Lbb
        L24:
            r0 = 16
            q0.D[] r3 = new q0.C0743D[r0]
            r4 = r1
        L29:
            java.lang.String r5 = "copyOf(this, newSize)"
            if (r9 == 0) goto L50
            int r6 = r4 + 1
            int r7 = r3.length
            if (r7 >= r6) goto L40
            int r7 = r3.length
            int r7 = r7 * 2
            int r6 = java.lang.Math.max(r6, r7)
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r6)
            D1.i.d(r3, r5)
        L40:
            if (r4 == 0) goto L47
            r5 = 0
            int r5 = r5 + r2
            s1.k.t0(r3, r3, r5, r1, r4)
        L47:
            r3[r1] = r9
            int r4 = r4 + 1
            q0.D r9 = r9.s()
            goto L29
        L50:
            q0.D[] r9 = new q0.C0743D[r0]
            r0 = r1
        L53:
            if (r10 == 0) goto L78
            int r6 = r0 + 1
            int r7 = r9.length
            if (r7 >= r6) goto L68
            int r7 = r9.length
            int r7 = r7 * 2
            int r6 = java.lang.Math.max(r6, r7)
            java.lang.Object[] r9 = java.util.Arrays.copyOf(r9, r6)
            D1.i.d(r9, r5)
        L68:
            if (r0 == 0) goto L6f
            r6 = 0
            int r6 = r6 + r2
            s1.k.t0(r9, r9, r6, r1, r0)
        L6f:
            r9[r1] = r10
            int r0 = r0 + 1
            q0.D r10 = r10.s()
            goto L53
        L78:
            int r4 = r4 - r2
            int r0 = r0 - r2
            int r10 = java.lang.Math.min(r4, r0)
            if (r10 < 0) goto La4
        L80:
            r0 = r3[r1]
            r2 = r9[r1]
            boolean r0 = D1.i.a(r0, r2)
            if (r0 != 0) goto L9f
            r10 = r3[r1]
            q0.D r10 = (q0.C0743D) r10
            int r10 = r10.t()
            r9 = r9[r1]
            q0.D r9 = (q0.C0743D) r9
            int r9 = r9.t()
            int r1 = D1.i.f(r10, r9)
            goto Lbb
        L9f:
            if (r1 == r10) goto La4
            int r1 = r1 + 1
            goto L80
        La4:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Could not find a common ancestor between the two FocusModifiers."
            r9.<init>(r10)
            throw r9
        Lac:
            boolean r9 = X.d.t(r9)
            if (r9 == 0) goto Lb4
            r1 = -1
            goto Lbb
        Lb4:
            boolean r9 = X.d.t(r10)
            if (r9 == 0) goto Lbb
            r1 = r2
        Lbb:
            return r1
    }
}
