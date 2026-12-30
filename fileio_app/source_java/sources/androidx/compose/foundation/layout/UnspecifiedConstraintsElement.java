package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class UnspecifiedConstraintsElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final float f3473a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3474b;

    public UnspecifiedConstraintsElement(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f3473a = r1
            r0.f3474b = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.foundation.layout.UnspecifiedConstraintsElement
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.layout.UnspecifiedConstraintsElement r4 = (androidx.compose.foundation.layout.UnspecifiedConstraintsElement) r4
            float r0 = r4.f3473a
            float r2 = r3.f3473a
            boolean r0 = L0.e.a(r2, r0)
            if (r0 == 0) goto L1d
            float r0 = r3.f3474b
            float r4 = r4.f3474b
            boolean r4 = L0.e.a(r0, r4)
            if (r4 == 0) goto L1d
            r1 = 1
        L1d:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f3473a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f3474b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.Q r0 = new r.Q
            r0.<init>()
            float r1 = r2.f3473a
            r0.f6462q = r1
            float r1 = r2.f3474b
            r0.f6463r = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.Q r2 = (r.Q) r2
            float r0 = r1.f3473a
            r2.f6462q = r0
            float r0 = r1.f3474b
            r2.f6463r = r0
            return
    }
}
