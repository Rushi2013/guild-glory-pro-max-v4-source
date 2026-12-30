package p;
/* renamed from: p.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface InterfaceC0639d {

    /* renamed from: a  reason: collision with root package name */
    public static final p.C0637c f5744a = null;

    static {
            p.c r0 = p.C0637c.f5739a
            p.InterfaceC0639d.f5744a = r0
            return
    }

    default float a(float r3, float r4, float r5) {
            r2 = this;
            p.c r0 = p.InterfaceC0639d.f5744a
            r0.getClass()
            float r4 = r4 + r3
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 < 0) goto L11
            int r1 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r1 > 0) goto L11
        Lf:
            r3 = r0
            goto L29
        L11:
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L1a
            int r1 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r1 <= 0) goto L1a
            goto Lf
        L1a:
            float r0 = java.lang.Math.abs(r3)
            float r4 = r4 - r5
            float r5 = java.lang.Math.abs(r4)
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 >= 0) goto L28
            goto L29
        L28:
            r3 = r4
        L29:
            return r3
    }

    default m.InterfaceC0459i b() {
            r1 = this;
            p.c r0 = p.InterfaceC0639d.f5744a
            r0.getClass()
            m.Q r0 = p.C0637c.f5740b
            return r0
    }
}
