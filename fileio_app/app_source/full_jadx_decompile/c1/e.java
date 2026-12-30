package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends Y.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c1.f f3903a;

    public e(c1.f r1) {
            r0 = this;
            r0.<init>()
            r0.f3903a = r1
            return
    }

    @Override // Y.h
    public final void A(java.lang.Throwable r2) {
            r1 = this;
            c1.f r0 = r1.f3903a
            c1.i r0 = r0.f3904a
            r0.e(r2)
            return
    }

    @Override // Y.h
    public final void B(c1.t r10) {
            r9 = this;
            c1.f r0 = r9.f3903a
            r0.f3906c = r10
            F0.n r10 = new F0.n
            c1.t r1 = r0.f3906c
            c1.i r2 = r0.f3904a
            E0.a r3 = r2.f3917g
            c1.d r2 = r2.f3919i
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 34
            if (r4 < r5) goto L19
            java.util.Set r4 = c1.n.a()
            goto L1d
        L19:
            java.util.Set r4 = Y.d.U()
        L1d:
            r10.<init>()
            r10.f1269b = r3
            r10.f1268a = r1
            r10.f1270c = r2
            boolean r1 = r4.isEmpty()
            if (r1 == 0) goto L2d
            goto L56
        L2d:
            java.util.Iterator r8 = r4.iterator()
        L31:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L56
            java.lang.Object r1 = r8.next()
            int[] r1 = (int[]) r1
            java.lang.String r2 = new java.lang.String
            int r3 = r1.length
            r4 = 0
            r2.<init>(r1, r4, r3)
            R1.u r7 = new R1.u
            r1 = 1
            r7.<init>(r2, r1)
            int r4 = r2.length()
            r3 = 0
            r5 = 1
            r6 = 1
            r1 = r10
            r1.u(r2, r3, r4, r5, r6, r7)
            goto L31
        L56:
            r0.f3905b = r10
            c1.i r10 = r0.f3904a
            r10.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r10.f3911a
            java.util.concurrent.locks.Lock r1 = r1.writeLock()
            r1.lock()
            r1 = 1
            r10.f3913c = r1     // Catch: java.lang.Throwable -> L8f
            j.g r1 = r10.f3912b     // Catch: java.lang.Throwable -> L8f
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L8f
            j.g r1 = r10.f3912b     // Catch: java.lang.Throwable -> L8f
            r1.clear()     // Catch: java.lang.Throwable -> L8f
            java.util.concurrent.locks.ReentrantReadWriteLock r1 = r10.f3911a
            java.util.concurrent.locks.Lock r1 = r1.writeLock()
            r1.unlock()
            android.os.Handler r1 = r10.f3914d
            c1.g r2 = new c1.g
            int r10 = r10.f3913c
            r3 = 0
            r2.<init>(r0, r10, r3)
            r1.post(r2)
            return
        L8f:
            r0 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock r10 = r10.f3911a
            java.util.concurrent.locks.Lock r10 = r10.writeLock()
            r10.unlock()
            throw r0
    }
}
