package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class FocusableElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final q.C0735i f3418a;

    public FocusableElement(q.C0735i r1) {
            r0 = this;
            r0.<init>()
            r0.f3418a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.FocusableElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.FocusableElement r4 = (androidx.compose.foundation.FocusableElement) r4
            q.i r4 = r4.f3418a
            q.i r1 = r3.f3418a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            q.i r0 = r1.f3418a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            n.E r0 = new n.E
            q.i r1 = r2.f3418a
            r0.<init>(r1)
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            n.E r2 = (n.E) r2
            q.i r0 = r1.f3418a
            r2.z0(r0)
            return
    }
}
