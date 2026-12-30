package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final java.util.ArrayList f3907d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3908e;

    public g(java.util.List r1, int r2, java.lang.Throwable r3) {
            r0 = this;
            r0.<init>()
            java.lang.String r3 = "initCallbacks cannot be null"
            F1.a.s(r1, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r1)
            r0.f3907d = r3
            r0.f3908e = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            java.util.ArrayList r0 = r7.f3907d
            int r1 = r0.size()
            r2 = 0
            int r3 = r7.f3908e
            r4 = 1
            if (r3 == r4) goto L1d
        Lc:
            if (r2 >= r1) goto L38
            java.lang.Object r3 = r0.get(r2)
            H0.h r3 = (H0.h) r3
            H0.l r4 = H0.k.f1745a
            A.Z r3 = r3.f1742b
            r3.f81e = r4
            int r2 = r2 + 1
            goto Lc
        L1d:
            if (r2 >= r1) goto L38
            java.lang.Object r3 = r0.get(r2)
            H0.h r3 = (H0.h) r3
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            G.j0 r6 = r3.f1741a
            r6.setValue(r5)
            H0.l r5 = new H0.l
            r5.<init>(r4)
            A.Z r3 = r3.f1742b
            r3.f81e = r5
            int r2 = r2 + 1
            goto L1d
        L38:
            return
    }
}
