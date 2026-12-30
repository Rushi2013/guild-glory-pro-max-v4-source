package m;
/* renamed from: m.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface InterfaceC0456f {
    boolean a();

    java.lang.Object b(long r1);

    long c();

    y.s d();

    java.lang.Object e();

    default boolean f(long r3) {
            r2 = this;
            long r0 = r2.c()
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 < 0) goto La
            r3 = 1
            goto Lb
        La:
            r3 = 0
        Lb:
            return r3
    }

    m.AbstractC0465o g(long r1);
}
