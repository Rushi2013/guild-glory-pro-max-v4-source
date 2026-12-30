package c0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final c0.k f3885a = null;

    static {
            c0.k r0 = new c0.k
            r0.<init>()
            c0.k.f3885a = r0
            return
    }

    public final void a(android.graphics.Outline r2, Z.I r3) {
            r1 = this;
            boolean r0 = r3 instanceof Z.C0208i
            if (r0 == 0) goto Lc
            Z.i r3 = (Z.C0208i) r3
            android.graphics.Path r3 = r3.f3271a
            Y0.P.d(r2, r3)
            return
        Lc:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "Unable to obtain android.graphics.Path"
            r2.<init>(r3)
            throw r2
    }
}
