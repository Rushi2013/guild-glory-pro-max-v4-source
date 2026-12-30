package p;
/* renamed from: p.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0643f implements p.InterfaceC0639d {

    /* renamed from: b  reason: collision with root package name */
    public final m.m0 f5755b;

    public C0643f() {
            r4 = this;
            r4.<init>()
            m.s r0 = new m.s
            r1 = 1036831949(0x3dcccccd, float:0.1)
            r2 = 1048576000(0x3e800000, float:0.25)
            r0.<init>(r2, r1, r2)
            r1 = 125(0x7d, float:1.75E-43)
            r2 = 0
            r3 = 2
            m.m0 r0 = m.AbstractC0455e.l(r1, r2, r0, r3)
            r4.f5755b = r0
            return
    }

    @Override // p.InterfaceC0639d
    public final float a(float r4, float r5, float r6) {
            r3 = this;
            float r5 = r5 + r4
            float r5 = r5 - r4
            float r5 = java.lang.Math.abs(r5)
            int r0 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r0 > 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            r1 = 1050253722(0x3e99999a, float:0.3)
            float r1 = r1 * r6
            r2 = 0
            float r2 = r2 * r5
            float r1 = r1 - r2
            float r2 = r6 - r1
            if (r0 == 0) goto L1e
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 >= 0) goto L1e
            float r1 = r6 - r5
        L1e:
            float r4 = r4 - r1
            return r4
    }

    @Override // p.InterfaceC0639d
    public final m.InterfaceC0459i b() {
            r1 = this;
            m.m0 r0 = r1.f5755b
            return r0
    }
}
