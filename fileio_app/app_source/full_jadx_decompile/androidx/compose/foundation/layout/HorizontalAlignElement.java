package androidx.compose.foundation.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class HorizontalAlignElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final S.g f3460a;

    public HorizontalAlignElement(S.g r1) {
            r0 = this;
            r0.<init>()
            r0.f3460a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.layout.HorizontalAlignElement
            if (r0 == 0) goto Lb
            androidx.compose.foundation.layout.HorizontalAlignElement r2 = (androidx.compose.foundation.layout.HorizontalAlignElement) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L10
            r2 = 0
            return r2
        L10:
            S.g r0 = r1.f3460a
            S.g r2 = r2.f3460a
            boolean r2 = r0.equals(r2)
            return r2
    }

    public final int hashCode() {
            r1 = this;
            S.g r0 = r1.f3460a
            float r0 = r0.f2851a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            r.A r0 = new r.A
            r0.<init>()
            S.g r1 = r2.f3460a
            r0.f6420q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r2) {
            r1 = this;
            r.A r2 = (r.C0783A) r2
            S.g r0 = r1.f3460a
            r2.f6420q = r0
            return
    }
}
