package G;
/* renamed from: G.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0087c {

    /* renamed from: a  reason: collision with root package name */
    public int f1439a;

    public C0087c(int r1) {
            r0 = this;
            r0.<init>()
            r0.f1439a = r1
            return
    }

    public final boolean a() {
            r2 = this;
            int r0 = r2.f1439a
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = "{ location = "
            r0.append(r1)
            int r1 = r2.f1439a
            r0.append(r1)
            java.lang.String r1 = " }"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
