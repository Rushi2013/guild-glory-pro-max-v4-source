package h;
/* renamed from: h.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0355a extends Y.f {

    /* renamed from: d  reason: collision with root package name */
    public static volatile h.C0355a f4170d;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f4171c;

    public C0355a(int r2) {
            r1 = this;
            switch(r2) {
                case 1: goto Lf;
                default: goto L3;
            }
        L3:
            r1.<init>()
            h.a r2 = new h.a
            r0 = 1
            r2.<init>(r0)
            r1.f4171c = r2
            return
        Lf:
            r1.<init>()
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.f4171c = r2
            h.b r2 = new h.b
            r2.<init>()
            r0 = 4
            java.util.concurrent.Executors.newFixedThreadPool(r0, r2)
            return
    }
}
