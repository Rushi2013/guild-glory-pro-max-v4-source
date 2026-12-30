package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class IntrinsicWidthElement extends q0.S {
    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof androidx.compose.foundation.layout.IntrinsicWidthElement
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.IntrinsicWidthElement r3 = (androidx.compose.foundation.layout.IntrinsicWidthElement) r3
            goto Lc
        Lb:
            r3 = 0
        Lc:
            if (r3 != 0) goto L10
            r3 = 0
            return r3
        L10:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 2
            int r0 = m.AbstractC0457g.c(r0)
            int r0 = r0 * 31
            r1 = 1
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.E r0 = new r.E
            r0.<init>()
            r1 = 2
            r0.f6434q = r1
            r1 = 1
            r0.f6435r = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.E r2 = (r.E) r2
            r0 = 2
            r2.f6434q = r0
            r0 = 1
            r2.f6435r = r0
            return
    }
}
