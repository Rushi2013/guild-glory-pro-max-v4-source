package p0;
/* renamed from: p0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0683a extends Y.d {

    /* renamed from: c  reason: collision with root package name */
    public p0.InterfaceC0688f f5907c;

    @Override // Y.d
    public final boolean N(p0.C0690h r2) {
            r1 = this;
            p0.f r0 = r1.f5907c
            p0.h r0 = r0.getKey()
            if (r2 != r0) goto La
            r2 = 1
            goto Lb
        La:
            r2 = 0
        Lb:
            return r2
    }

    @Override // Y.d
    public final java.lang.Object S(p0.C0690h r2) {
            r1 = this;
            p0.f r0 = r1.f5907c
            p0.h r0 = r0.getKey()
            if (r2 != r0) goto Lf
            p0.f r2 = r1.f5907c
            java.lang.Object r2 = r2.getValue()
            return r2
        Lf:
            java.lang.String r2 = "Check failed."
            Y.h.I(r2)
            r2 = 0
            throw r2
    }
}
