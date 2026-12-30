package Z;
/* renamed from: Z.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0209j {

    /* renamed from: a  reason: collision with root package name */
    public final android.graphics.PathMeasure f3274a;

    public C0209j(android.graphics.PathMeasure r1) {
            r0 = this;
            r0.<init>()
            r0.f3274a = r1
            return
    }

    public final void a(float r3, float r4, Z.C0208i r5) {
            r2 = this;
            if (r5 == 0) goto Lb
            android.graphics.Path r5 = r5.f3271a
            android.graphics.PathMeasure r0 = r2.f3274a
            r1 = 1
            r0.getSegment(r3, r4, r5, r1)
            return
        Lb:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
    }
}
