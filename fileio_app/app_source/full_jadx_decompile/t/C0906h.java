package t;
/* renamed from: t.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0906h {

    /* renamed from: a  reason: collision with root package name */
    public final int f7242a;

    /* renamed from: b  reason: collision with root package name */
    public final int f7243b;

    /* renamed from: c  reason: collision with root package name */
    public final F0.n f7244c;

    public C0906h(int r1, int r2, F0.n r3) {
            r0 = this;
            r0.<init>()
            r0.f7242a = r1
            r0.f7243b = r2
            r0.f7244c = r3
            if (r1 < 0) goto L1e
            if (r2 <= 0) goto Le
            return
        Le:
            java.lang.String r1 = "size should be >0, but was "
            java.lang.String r1 = A.AbstractC0016m.d(r1, r2)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L1e:
            java.lang.String r2 = "startIndex should be >= 0, but was "
            java.lang.String r1 = A.AbstractC0016m.d(r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }
}
