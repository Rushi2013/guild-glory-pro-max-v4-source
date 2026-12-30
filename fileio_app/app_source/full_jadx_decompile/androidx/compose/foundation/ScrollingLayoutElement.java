package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class ScrollingLayoutElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final n.o0 f3435a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3436b;

    public ScrollingLayoutElement(n.o0 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f3435a = r1
            r0.f3436b = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.foundation.ScrollingLayoutElement
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.foundation.ScrollingLayoutElement r4 = (androidx.compose.foundation.ScrollingLayoutElement) r4
            n.o0 r0 = r4.f3435a
            n.o0 r2 = r3.f3435a
            boolean r0 = D1.i.a(r2, r0)
            if (r0 == 0) goto L19
            boolean r0 = r3.f3436b
            boolean r4 = r4.f3436b
            if (r0 != r4) goto L19
            r1 = 1
        L19:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            n.o0 r0 = r3.f3435a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f3436b
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            r1 = 1
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            n.p0 r0 = new n.p0
            r0.<init>()
            n.o0 r1 = r2.f3435a
            r0.f5091q = r1
            boolean r1 = r2.f3436b
            r0.f5092r = r1
            r1 = 1
            r0.f5093s = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            n.p0 r2 = (n.p0) r2
            n.o0 r0 = r1.f3435a
            r2.f5091q = r0
            boolean r0 = r1.f3436b
            r2.f5092r = r0
            r0 = 1
            r2.f5093s = r0
            return
    }
}
