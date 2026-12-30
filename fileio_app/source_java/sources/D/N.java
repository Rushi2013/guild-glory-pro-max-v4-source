package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class N {

    /* renamed from: a  reason: collision with root package name */
    public final int f587a;

    /* renamed from: b  reason: collision with root package name */
    public final int f588b;

    public /* synthetic */ N(int r1, int r2) {
            r0 = this;
            r0.f587a = r1
            r0.f588b = r2
            r0.<init>()
            return
    }

    public int a(int r2) {
            r1 = this;
            if (r2 < 0) goto Lb
            int r0 = r1.f587a
            if (r2 > r0) goto Lb
            int r0 = r1.f588b
            w.N.t(r2, r0, r2)
        Lb:
            return r2
    }

    public int b(int r2) {
            r1 = this;
            if (r2 < 0) goto Lb
            int r0 = r1.f588b
            if (r2 > r0) goto Lb
            int r0 = r1.f587a
            w.N.u(r2, r0, r2)
        Lb:
            return r2
    }
}
