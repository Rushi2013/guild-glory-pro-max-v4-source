package O;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public int f2262a;

    public p(int r1) {
            r0 = this;
            r0.<init>()
            r0.f2262a = r1
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IntRef(element = "
            r0.<init>(r1)
            int r1 = r3.f2262a
            r0.append(r1)
            java.lang.String r1 = ")@"
            r0.append(r1)
            int r1 = r3.hashCode()
            r2 = 16
            i0.c.j(r2)
            java.lang.String r1 = java.lang.Integer.toString(r1, r2)
            java.lang.String r2 = "toString(this, checkRadix(radix))"
            D1.i.d(r1, r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
