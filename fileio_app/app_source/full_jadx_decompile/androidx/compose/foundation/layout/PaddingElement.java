package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class PaddingElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final float f3463a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3464b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3465c;

    /* renamed from: d  reason: collision with root package name */
    public final float f3466d;

    public PaddingElement(float r3, float r4, float r5, float r6, kotlin.jvm.functions.Function1 r7) {
            r2 = this;
            r2.<init>()
            r2.f3463a = r3
            r2.f3464b = r4
            r2.f3465c = r5
            r2.f3466d = r6
            r7 = 0
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            r1 = 2143289344(0x7fc00000, float:NaN)
            if (r0 >= 0) goto L18
            boolean r3 = L0.e.a(r3, r1)
            if (r3 == 0) goto L37
        L18:
            int r3 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r3 >= 0) goto L22
            boolean r3 = L0.e.a(r4, r1)
            if (r3 == 0) goto L37
        L22:
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 >= 0) goto L2c
            boolean r3 = L0.e.a(r5, r1)
            if (r3 == 0) goto L37
        L2c:
            int r3 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r3 >= 0) goto L3f
            boolean r3 = L0.e.a(r6, r1)
            if (r3 == 0) goto L37
            goto L3f
        L37:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Padding must be non-negative"
            r3.<init>(r4)
            throw r3
        L3f:
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.foundation.layout.PaddingElement
            if (r0 == 0) goto L7
            androidx.compose.foundation.layout.PaddingElement r4 = (androidx.compose.foundation.layout.PaddingElement) r4
            goto L8
        L7:
            r4 = 0
        L8:
            r0 = 0
            if (r4 != 0) goto Lc
            return r0
        Lc:
            float r1 = r3.f3463a
            float r2 = r4.f3463a
            boolean r1 = L0.e.a(r1, r2)
            if (r1 == 0) goto L35
            float r1 = r3.f3464b
            float r2 = r4.f3464b
            boolean r1 = L0.e.a(r1, r2)
            if (r1 == 0) goto L35
            float r1 = r3.f3465c
            float r2 = r4.f3465c
            boolean r1 = L0.e.a(r1, r2)
            if (r1 == 0) goto L35
            float r1 = r3.f3466d
            float r4 = r4.f3466d
            boolean r4 = L0.e.a(r1, r4)
            if (r4 == 0) goto L35
            r0 = 1
        L35:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f3463a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f3464b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f3465c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f3466d
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            r1 = 1
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.G r0 = new r.G
            r0.<init>()
            float r1 = r2.f3463a
            r0.f6438q = r1
            float r1 = r2.f3464b
            r0.f6439r = r1
            float r1 = r2.f3465c
            r0.f6440s = r1
            float r1 = r2.f3466d
            r0.f6441t = r1
            r1 = 1
            r0.f6442u = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.G r2 = (r.G) r2
            float r0 = r1.f3463a
            r2.f6438q = r0
            float r0 = r1.f3464b
            r2.f6439r = r0
            float r0 = r1.f3465c
            r2.f6440s = r0
            float r0 = r1.f3466d
            r2.f6441t = r0
            r0 = 1
            r2.f6442u = r0
            return
    }
}
