package Z;
/* renamed from: Z.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0208i implements Z.I {

    /* renamed from: a  reason: collision with root package name */
    public final android.graphics.Path f3271a;

    /* renamed from: b  reason: collision with root package name */
    public android.graphics.RectF f3272b;

    /* renamed from: c  reason: collision with root package name */
    public float[] f3273c;

    public C0208i(android.graphics.Path r1) {
            r0 = this;
            r0.<init>()
            r0.f3271a = r1
            return
    }

    public final void b() {
            r1 = this;
            android.graphics.Path r0 = r1.f3271a
            r0.reset()
            return
    }

    public final void c(int r2) {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L6
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.EVEN_ODD
            goto L8
        L6:
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.WINDING
        L8:
            android.graphics.Path r0 = r1.f3271a
            r0.setFillType(r2)
            return
    }
}
