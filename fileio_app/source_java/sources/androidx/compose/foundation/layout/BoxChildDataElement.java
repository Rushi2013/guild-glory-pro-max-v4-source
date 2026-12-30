package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class BoxChildDataElement extends q0.S {
    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.layout.BoxChildDataElement
            if (r0 == 0) goto Lb
            androidx.compose.foundation.layout.BoxChildDataElement r2 = (androidx.compose.foundation.layout.BoxChildDataElement) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            r0 = 0
            if (r2 != 0) goto L10
            return r0
        L10:
            S.i r2 = S.b.f2840k
            boolean r2 = r2.equals(r2)
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            r2 = 1065353216(0x3f800000, float:1.0)
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            r1 = 0
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.k r0 = new r.k
            r0.<init>()
            S.i r1 = S.b.f2840k
            r0.f6507q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.k r2 = (r.C0795k) r2
            S.i r0 = S.b.f2840k
            r2.f6507q = r0
            return
    }
}
