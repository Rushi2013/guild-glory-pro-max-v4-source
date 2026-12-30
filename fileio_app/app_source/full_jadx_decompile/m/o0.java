package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface o0 {
    boolean a();

    long b(m.AbstractC0465o r1, m.AbstractC0465o r2, m.AbstractC0465o r3);

    m.AbstractC0465o d(long r1, m.AbstractC0465o r3, m.AbstractC0465o r4, m.AbstractC0465o r5);

    m.AbstractC0465o f(long r1, m.AbstractC0465o r3, m.AbstractC0465o r4, m.AbstractC0465o r5);

    default m.AbstractC0465o k(m.AbstractC0465o r7, m.AbstractC0465o r8, m.AbstractC0465o r9) {
            r6 = this;
            long r1 = r6.b(r7, r8, r9)
            r0 = r6
            r3 = r7
            r4 = r8
            r5 = r9
            m.o r7 = r0.d(r1, r3, r4, r5)
            return r7
    }
}
