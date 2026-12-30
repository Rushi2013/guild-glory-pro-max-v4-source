package d1;
/* renamed from: d1.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0305c {

    /* renamed from: a  reason: collision with root package name */
    public int f3971a;

    /* renamed from: b  reason: collision with root package name */
    public java.nio.ByteBuffer f3972b;

    /* renamed from: c  reason: collision with root package name */
    public int f3973c;

    /* renamed from: d  reason: collision with root package name */
    public int f3974d;

    public AbstractC0305c() {
            r2 = this;
            r2.<init>()
            E0.a r0 = E0.a.f977e
            if (r0 != 0) goto L10
            E0.a r0 = new E0.a
            r1 = 17
            r0.<init>(r1)
            E0.a.f977e = r0
        L10:
            return
    }

    public final int a(int r3) {
            r2 = this;
            int r0 = r2.f3974d
            if (r3 >= r0) goto Le
            java.nio.ByteBuffer r0 = r2.f3972b
            int r1 = r2.f3973c
            int r1 = r1 + r3
            short r3 = r0.getShort(r1)
            goto Lf
        Le:
            r3 = 0
        Lf:
            return r3
    }
}
