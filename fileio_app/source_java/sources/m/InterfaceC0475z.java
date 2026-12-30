package m;
/* renamed from: m.z  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface InterfaceC0475z extends m.InterfaceC0459i {
    @Override // m.InterfaceC0459i
    default m.o0 a(y.s r1) {
            r0 = this;
            c1.t r1 = new c1.t
            r1.<init>(r0)
            return r1
    }

    float b(long r1, float r3, float r4, float r5);

    float c(long r1, float r3, float r4, float r5);

    long d(float r1, float r2, float r3);

    default float e(float r7, float r8, float r9) {
            r6 = this;
            long r1 = r6.d(r7, r8, r9)
            r0 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            float r7 = r0.c(r1, r3, r4, r5)
            return r7
    }
}
