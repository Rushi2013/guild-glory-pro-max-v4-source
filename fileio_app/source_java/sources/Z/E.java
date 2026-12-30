package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E extends Z.H {

    /* renamed from: a  reason: collision with root package name */
    public final Z.C0208i f3199a;

    public E(Z.C0208i r1) {
            r0 = this;
            r0.<init>()
            r0.f3199a = r1
            return
    }

    @Override // Z.H
    public final Y.e a() {
            r5 = this;
            Z.i r0 = r5.f3199a
            android.graphics.RectF r1 = r0.f3272b
            if (r1 != 0) goto Ld
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>()
            r0.f3272b = r1
        Ld:
            android.graphics.RectF r1 = r0.f3272b
            D1.i.b(r1)
            android.graphics.Path r0 = r0.f3271a
            r2 = 1
            r0.computeBounds(r1, r2)
            Y.e r0 = new Y.e
            float r2 = r1.left
            float r3 = r1.top
            float r4 = r1.right
            float r1 = r1.bottom
            r0.<init>(r2, r3, r4, r1)
            return r0
    }
}
