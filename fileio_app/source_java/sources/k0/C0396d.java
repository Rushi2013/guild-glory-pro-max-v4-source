package k0;
/* renamed from: k0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0396d {

    /* renamed from: a  reason: collision with root package name */
    public final long f4424a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4425b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4426c;

    public C0396d(long r1, long r3, long r5) {
            r0 = this;
            r0.<init>()
            r0.f4424a = r1
            r0.f4425b = r3
            r0.f4426c = r5
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HistoricalChange(uptimeMillis="
            r0.<init>(r1)
            long r1 = r3.f4424a
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f4425b
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
