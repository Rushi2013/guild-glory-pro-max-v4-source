package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class LayoutWeightElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final float f3461a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3462b;

    public LayoutWeightElement(float r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f3461a = r1
            r0.f3462b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.LayoutWeightElement
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.LayoutWeightElement r5 = (androidx.compose.foundation.layout.LayoutWeightElement) r5
            goto Lc
        Lb:
            r5 = 0
        Lc:
            r1 = 0
            if (r5 != 0) goto L10
            return r1
        L10:
            float r2 = r4.f3461a
            float r3 = r5.f3461a
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L1f
            boolean r2 = r4.f3462b
            boolean r5 = r5.f3462b
            if (r2 != r5) goto L1f
            goto L20
        L1f:
            r0 = r1
        L20:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f3461a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            boolean r1 = r2.f3462b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.F r0 = new r.F
            r0.<init>()
            float r1 = r2.f3461a
            r0.f6436q = r1
            boolean r1 = r2.f3462b
            r0.f6437r = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.F r2 = (r.F) r2
            float r0 = r1.f3461a
            r2.f6436q = r0
            boolean r0 = r1.f3462b
            r2.f6437r = r0
            return
    }
}
