package o;
/* renamed from: o.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0516h implements O0.E {

    /* renamed from: a  reason: collision with root package name */
    public final long f5186a;

    public C0516h(long r1) {
            r0 = this;
            r0.<init>()
            r0.f5186a = r1
            return
    }

    @Override // O0.E
    public final long a(L0.i r8, long r9, L0.k r11, long r12) {
            r7 = this;
            int r0 = r8.f1912a
            long r1 = r7.f5186a
            r3 = 32
            long r4 = r1 >> r3
            int r4 = (int) r4
            int r0 = r0 + r4
            long r4 = r12 >> r3
            int r4 = (int) r4
            long r5 = r9 >> r3
            int r3 = (int) r5
            L0.k r5 = L0.k.f1917d
            r6 = 1
            if (r11 != r5) goto L17
            r11 = r6
            goto L18
        L17:
            r11 = 0
        L18:
            int r11 = Y.h.h(r0, r4, r3, r11)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r1 & r3
            int r0 = (int) r0
            int r8 = r8.f1913b
            int r8 = r8 + r0
            long r12 = r12 & r3
            int r12 = (int) r12
            long r9 = r9 & r3
            int r9 = (int) r9
            int r8 = Y.h.h(r8, r12, r9, r6)
            long r8 = a.AbstractC0220a.d(r11, r8)
            return r8
    }
}
