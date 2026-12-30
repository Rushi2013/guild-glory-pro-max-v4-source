package p;
/* renamed from: p.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0647h {

    /* renamed from: a  reason: collision with root package name */
    public final u.e f5763a;

    /* renamed from: b  reason: collision with root package name */
    public final M1.C0140f f5764b;

    public C0647h(u.e r1, M1.C0140f r2) {
            r0 = this;
            r0.<init>()
            r0.f5763a = r1
            r0.f5764b = r2
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            M1.f r0 = r4.f5764b
            M1.t r1 = M1.AbstractC0155v.f2035e
            v1.i r2 = r0.f2007h
            v1.g r1 = r2.j(r1)
            if (r1 != 0) goto L48
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Request@"
            r1.<init>(r2)
            int r2 = r4.hashCode()
            r3 = 16
            i0.c.j(r3)
            java.lang.String r2 = java.lang.Integer.toString(r2, r3)
            java.lang.String r3 = "toString(this, checkRadix(radix))"
            D1.i.d(r2, r3)
            r1.append(r2)
            java.lang.String r2 = "(currentBounds()="
            r1.append(r2)
            u.e r2 = r4.f5763a
            java.lang.Object r2 = r2.invoke()
            r1.append(r2)
            java.lang.String r2 = ", continuation="
            r1.append(r2)
            r1.append(r0)
            r0 = 41
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        L48:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
    }
}
