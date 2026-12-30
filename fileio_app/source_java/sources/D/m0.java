package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m0 implements n.O {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f762a;

    /* renamed from: b  reason: collision with root package name */
    public final float f763b;

    /* renamed from: c  reason: collision with root package name */
    public final long f764c;

    public m0(boolean r1, float r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f762a = r1
            r0.f763b = r2
            r0.f764c = r3
            return
    }

    @Override // n.O
    public final q0.InterfaceC0760l a(q.C0735i r5) {
            r4 = this;
            A.Z r0 = new A.Z
            r1 = 2
            r0.<init>(r1, r4)
            D.K r1 = new D.K
            float r2 = r4.f763b
            boolean r3 = r4.f762a
            r1.<init>(r5, r3, r2, r0)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            r5 = 1
            return r5
        L4:
            boolean r0 = r5 instanceof D.m0
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            D.m0 r5 = (D.m0) r5
            boolean r0 = r5.f762a
            boolean r2 = r4.f762a
            if (r2 == r0) goto L13
            return r1
        L13:
            float r0 = r4.f763b
            float r2 = r5.f763b
            boolean r0 = L0.e.a(r0, r2)
            if (r0 != 0) goto L1e
            return r1
        L1e:
            r0 = 0
            boolean r0 = D1.i.a(r0, r0)
            if (r0 != 0) goto L26
            return r1
        L26:
            long r0 = r4.f764c
            long r2 = r5.f764c
            boolean r5 = Z.C0218t.c(r0, r2)
            return r5
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f762a
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r3.f763b
            r2 = 961(0x3c1, float:1.347E-42)
            int r0 = A.AbstractC0016m.a(r1, r0, r2)
            int r1 = Z.C0218t.f3289h
            long r1 = r3.f764c
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
