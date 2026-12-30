package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class FillElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final int f3458a;

    /* renamed from: b  reason: collision with root package name */
    public final float f3459b;

    public FillElement(float r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f3458a = r2
            r0.f3459b = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.FillElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.FillElement r5 = (androidx.compose.foundation.layout.FillElement) r5
            int r1 = r5.f3458a
            int r3 = r4.f3458a
            if (r3 == r1) goto L13
            return r2
        L13:
            float r1 = r4.f3459b
            float r5 = r5.f3459b
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L1c
            return r0
        L1c:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f3458a
            int r0 = m.AbstractC0457g.c(r0)
            int r0 = r0 * 31
            float r1 = r2.f3459b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.y r0 = new r.y
            r0.<init>()
            int r1 = r2.f3458a
            r0.f6546q = r1
            float r1 = r2.f3459b
            r0.f6547r = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.y r2 = (r.y) r2
            int r0 = r1.f3458a
            r2.f6546q = r0
            float r0 = r1.f3459b
            r2.f6547r = r0
            return
    }
}
