package Z;
/* renamed from: Z.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0210k {
    public static final a0.AbstractC0223c a(android.graphics.Bitmap r0) {
            android.graphics.ColorSpace r0 = A0.AbstractC0036h.d(r0)
            if (r0 == 0) goto Lc
            a0.c r0 = Z.y.b(r0)
            if (r0 != 0) goto Le
        Lc:
            a0.q r0 = a0.C0224d.f3334c
        Le:
            return r0
    }

    public static final android.graphics.Bitmap b(int r0, int r1, int r2, boolean r3, a0.AbstractC0223c r4) {
            android.graphics.Bitmap$Config r2 = Z.J.C(r2)
            android.graphics.ColorSpace r4 = Z.y.a(r4)
            android.graphics.Bitmap r0 = A0.AbstractC0036h.b(r0, r1, r2, r3, r4)
            return r0
    }
}
