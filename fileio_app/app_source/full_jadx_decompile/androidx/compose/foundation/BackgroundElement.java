package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class BackgroundElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final long f3408a;

    /* renamed from: b  reason: collision with root package name */
    public final Z.J f3409b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3410c;

    /* renamed from: d  reason: collision with root package name */
    public final Z.O f3411d;

    public BackgroundElement(long r2, Z.C r4, float r5, Z.O r6, int r7) {
            r1 = this;
            r0 = r7 & 1
            if (r0 == 0) goto L6
            long r2 = Z.C0218t.f3288g
        L6:
            r7 = r7 & 2
            if (r7 == 0) goto Lb
            r4 = 0
        Lb:
            r1.<init>()
            r1.f3408a = r2
            r1.f3409b = r4
            r1.f3410c = r5
            r1.f3411d = r6
            return
    }

    public final boolean equals(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.BackgroundElement
            if (r0 == 0) goto L7
            androidx.compose.foundation.BackgroundElement r6 = (androidx.compose.foundation.BackgroundElement) r6
            goto L8
        L7:
            r6 = 0
        L8:
            r0 = 0
            if (r6 != 0) goto Lc
            return r0
        Lc:
            long r1 = r5.f3408a
            long r3 = r6.f3408a
            boolean r1 = Z.C0218t.c(r1, r3)
            if (r1 == 0) goto L33
            Z.J r1 = r5.f3409b
            Z.J r2 = r6.f3409b
            boolean r1 = D1.i.a(r1, r2)
            if (r1 == 0) goto L33
            float r1 = r5.f3410c
            float r2 = r6.f3410c
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L33
            Z.O r1 = r5.f3411d
            Z.O r6 = r6.f3411d
            boolean r6 = D1.i.a(r1, r6)
            if (r6 == 0) goto L33
            r0 = 1
        L33:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r3.f3408a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            Z.J r2 = r3.f3409b
            if (r2 == 0) goto L14
            int r2 = r2.hashCode()
            goto L15
        L14:
            r2 = 0
        L15:
            int r0 = r0 + r2
            int r0 = r0 * r1
            float r2 = r3.f3410c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            Z.O r1 = r3.f3411d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r3 = this;
            n.p r0 = new n.p
            r0.<init>()
            long r1 = r3.f3408a
            r0.f5083q = r1
            Z.J r1 = r3.f3409b
            r0.f5084r = r1
            float r1 = r3.f3410c
            r0.f5085s = r1
            Z.O r1 = r3.f3411d
            r0.f5086t = r1
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.f5087u = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r3) {
            r2 = this;
            n.p r3 = (n.C0496p) r3
            long r0 = r2.f3408a
            r3.f5083q = r0
            Z.J r0 = r2.f3409b
            r3.f5084r = r0
            float r0 = r2.f3410c
            r3.f5085s = r0
            Z.O r0 = r2.f3411d
            r3.f5086t = r0
            return
    }
}
