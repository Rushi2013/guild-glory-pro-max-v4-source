package k0;
/* renamed from: k0.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class C0400h {

    /* renamed from: a  reason: collision with root package name */
    public final I.d f4442a;

    public C0400h(int r2) {
            r1 = this;
            switch(r2) {
                case 1: goto L21;
                case 2: goto L12;
                default: goto L3;
            }
        L3:
            r1.<init>()
            I.d r2 = new I.d
            r0 = 16
            k0.g[] r0 = new k0.C0399g[r0]
            r2.<init>(r0)
            r1.f4442a = r2
            return
        L12:
            r1.<init>()
            I.d r2 = new I.d
            r0 = 16
            t.i[] r0 = new t.C0907i[r0]
            r2.<init>(r0)
            r1.f4442a = r2
            return
        L21:
            r1.<init>()
            I.d r2 = new I.d
            r0 = 16
            p.h[] r0 = new p.C0647h[r0]
            r2.<init>(r0)
            r1.f4442a = r2
            return
    }

    public boolean a(j.m r7, o0.InterfaceC0564p r8, y.s r9, boolean r10) {
            r6 = this;
            I.d r0 = r6.f4442a
            int r1 = r0.f1755f
            r2 = 0
            if (r1 <= 0) goto L20
            java.lang.Object[] r0 = r0.f1753d
            r3 = r2
            r4 = r3
        Lb:
            r5 = r0[r3]
            k0.g r5 = (k0.C0399g) r5
            boolean r5 = r5.a(r7, r8, r9, r10)
            if (r5 != 0) goto L1a
            if (r4 == 0) goto L18
            goto L1a
        L18:
            r4 = r2
            goto L1b
        L1a:
            r4 = 1
        L1b:
            int r3 = r3 + 1
            if (r3 < r1) goto Lb
            r2 = r4
        L20:
            return r2
    }

    public void b(java.util.concurrent.CancellationException r7) {
            r6 = this;
            I.d r0 = r6.f4442a
            int r1 = r0.f1755f
            M1.e[] r2 = new M1.InterfaceC0139e[r1]
            r3 = 0
            r4 = r3
        L8:
            if (r4 >= r1) goto L17
            java.lang.Object[] r5 = r0.f1753d
            r5 = r5[r4]
            p.h r5 = (p.C0647h) r5
            M1.f r5 = r5.f5764b
            r2[r4] = r5
            int r4 = r4 + 1
            goto L8
        L17:
            if (r3 >= r1) goto L21
            r4 = r2[r3]
            r4.C(r7)
            int r3 = r3 + 1
            goto L17
        L21:
            boolean r7 = r0.k()
            if (r7 == 0) goto L28
            return
        L28:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "uncancelled requests present"
            r7.<init>(r0)
            throw r7
    }

    public void c(y.s r3) {
            r2 = this;
            I.d r3 = r2.f4442a
            int r0 = r3.f1755f
            int r0 = r0 + (-1)
        L6:
            r1 = -1
            if (r1 >= r0) goto L1b
            java.lang.Object[] r1 = r3.f1753d
            r1 = r1[r0]
            k0.g r1 = (k0.C0399g) r1
            L.m r1 = r1.f4435c
            int r1 = r1.f1889b
            if (r1 != 0) goto L18
            r3.n(r0)
        L18:
            int r0 = r0 + (-1)
            goto L6
        L1b:
            return
    }

    public void d() {
            r4 = this;
            r0 = 0
        L1:
            I.d r1 = r4.f4442a
            int r2 = r1.f1755f
            if (r0 >= r2) goto L20
            java.lang.Object[] r2 = r1.f1753d
            r2 = r2[r0]
            k0.g r2 = (k0.C0399g) r2
            S.p r3 = r2.f4434b
            boolean r3 = r3.f2873p
            if (r3 != 0) goto L1a
            r2.f()
            r1.n(r0)
            goto L1
        L1a:
            int r0 = r0 + 1
            r2.d()
            goto L1
        L20:
            return
    }

    public void e() {
            r5 = this;
            I1.d r0 = new I1.d
            I.d r1 = r5.f4442a
            int r2 = r1.f1755f
            r3 = 1
            int r2 = r2 - r3
            r4 = 0
            r0.<init>(r4, r2, r3)
            int r0 = r0.f1771e
            if (r0 < 0) goto L22
        L10:
            java.lang.Object[] r2 = r1.f1753d
            r2 = r2[r4]
            p.h r2 = (p.C0647h) r2
            M1.f r2 = r2.f5764b
            r1.m r3 = r1.C0871m.f7018a
            r2.r(r3)
            if (r4 == r0) goto L22
            int r4 = r4 + 1
            goto L10
        L22:
            r1.g()
            return
    }
}
