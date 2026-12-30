package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class N {

    /* renamed from: a  reason: collision with root package name */
    public static final r.N f6454a = null;

    static {
            r.N r0 = new r.N
            r0.<init>()
            r.N.f6454a = r0
            return
    }

    public static S.q a(float r4) {
            double r0 = (double) r4
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L15
            androidx.compose.foundation.layout.LayoutWeightElement r0 = new androidx.compose.foundation.layout.LayoutWeightElement
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r4 = a.AbstractC0220a.r(r4, r1)
            r1 = 1
            r0.<init>(r4, r1)
            return r0
        L15:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invalid weight "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = "; must be greater than zero"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
    }
}
