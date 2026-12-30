package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    public static final float f399a = 0.0f;

    static {
            r0 = 10
            float r0 = (float) r0
            C.q.f399a = r0
            return
    }

    public static final float a(L0.b r1, boolean r2, long r3) {
            float r0 = Y.i.d(r3)
            float r3 = Y.i.b(r3)
            long r3 = Y.d.z(r0, r3)
            float r3 = Y.c.c(r3)
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            if (r2 == 0) goto L1c
            float r2 = C.q.f399a
            float r1 = r1.H(r2)
            float r3 = r3 + r1
        L1c:
            return r3
    }
}
