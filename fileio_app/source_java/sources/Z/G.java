package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G extends Z.H {

    /* renamed from: a  reason: collision with root package name */
    public final Y.g f3201a;

    /* renamed from: b  reason: collision with root package name */
    public final Z.C0208i f3202b;

    public G(Y.g r2) {
            r1 = this;
            r1.<init>()
            r1.f3201a = r2
            boolean r0 = Y.h.x(r2)
            if (r0 != 0) goto L13
            Z.i r0 = Z.J.h()
            Z.I.a(r0, r2)
            goto L14
        L13:
            r0 = 0
        L14:
            r1.f3202b = r0
            return
    }

    @Override // Z.H
    public final Y.e a() {
            r5 = this;
            Y.e r0 = new Y.e
            Y.g r1 = r5.f3201a
            float r2 = r1.f3103a
            float r3 = r1.f3105c
            float r4 = r1.f3106d
            float r1 = r1.f3104b
            r0.<init>(r2, r1, r3, r4)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof Z.G
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Z.G r4 = (Z.G) r4
            Y.g r4 = r4.f3201a
            Y.g r1 = r3.f3201a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            Y.g r0 = r1.f3201a
            int r0 = r0.hashCode()
            return r0
    }
}
