package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class PaddingValuesElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final r.H f3467a;

    public PaddingValuesElement(r.H r1, r.C0796l r2) {
            r0 = this;
            r0.<init>()
            r0.f3467a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.foundation.layout.PaddingValuesElement
            if (r0 == 0) goto L7
            androidx.compose.foundation.layout.PaddingValuesElement r2 = (androidx.compose.foundation.layout.PaddingValuesElement) r2
            goto L8
        L7:
            r2 = 0
        L8:
            if (r2 != 0) goto Lc
            r2 = 0
            return r2
        Lc:
            r.H r0 = r1.f3467a
            r.H r2 = r2.f3467a
            boolean r2 = D1.i.a(r0, r2)
            return r2
    }

    public final int hashCode() {
            r1 = this;
            r.H r0 = r1.f3467a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.I r0 = new r.I
            r0.<init>()
            r.H r1 = r2.f3467a
            r0.f6447q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.I r2 = (r.I) r2
            r.H r0 = r1.f3467a
            r2.f6447q = r0
            return
    }
}
