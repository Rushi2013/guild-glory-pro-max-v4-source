package androidx.compose.foundation.relocation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class BringIntoViewRequesterElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final u.C0919c f3498a;

    public BringIntoViewRequesterElement(u.C0919c r1) {
            r0 = this;
            r0.<init>()
            r0.f3498a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 == r2) goto L15
            boolean r0 = r2 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterElement
            if (r0 == 0) goto L13
            androidx.compose.foundation.relocation.BringIntoViewRequesterElement r2 = (androidx.compose.foundation.relocation.BringIntoViewRequesterElement) r2
            u.c r2 = r2.f3498a
            u.c r0 = r1.f3498a
            boolean r2 = D1.i.a(r0, r2)
            if (r2 == 0) goto L13
            goto L15
        L13:
            r2 = 0
            goto L16
        L15:
            r2 = 1
        L16:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            u.c r0 = r1.f3498a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            u.d r0 = new u.d
            r0.<init>()
            u.c r1 = r2.f3498a
            r0.f7314q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r3) {
            r2 = this;
            u.d r3 = (u.C0920d) r3
            u.c r0 = r3.f7314q
            if (r0 == 0) goto Lb
            I.d r0 = r0.f7313a
            r0.m(r3)
        Lb:
            u.c r0 = r2.f3498a
            if (r0 == 0) goto L14
            I.d r1 = r0.f7313a
            r1.b(r3)
        L14:
            r3.f7314q = r0
            return
    }
}
