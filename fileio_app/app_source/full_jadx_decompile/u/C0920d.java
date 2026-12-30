package u;
/* renamed from: u.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0920d extends S.p {

    /* renamed from: q  reason: collision with root package name */
    public u.C0919c f7314q;

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // S.p
    public final void o0() {
            r2 = this;
            u.c r0 = r2.f7314q
            if (r0 == 0) goto L9
            I.d r1 = r0.f7313a
            r1.m(r2)
        L9:
            if (r0 == 0) goto L10
            I.d r1 = r0.f7313a
            r1.b(r2)
        L10:
            r2.f7314q = r0
            return
    }

    @Override // S.p
    public final void p0() {
            r2 = this;
            u.c r0 = r2.f7314q
            if (r0 == 0) goto Le
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl"
            D1.i.c(r0, r1)
            I.d r0 = r0.f7313a
            r0.m(r2)
        Le:
            return
    }
}
