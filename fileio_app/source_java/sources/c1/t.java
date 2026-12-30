package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t implements m.q0 {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f3944d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f3945e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f3946f;

    /* renamed from: g  reason: collision with root package name */
    public java.lang.Object f3947g;

    public t(android.graphics.Typeface r6, d1.C0304b r7) {
            r5 = this;
            r5.<init>()
            r5.f3947g = r6
            r5.f3944d = r7
            c1.s r6 = new c1.s
            r0 = 1024(0x400, float:1.435E-42)
            r6.<init>(r0)
            r5.f3946f = r6
            r6 = 6
            int r0 = r7.a(r6)
            r1 = 0
            if (r0 == 0) goto L29
            int r2 = r7.f3971a
            int r0 = r0 + r2
            java.nio.ByteBuffer r2 = r7.f3972b
            int r2 = r2.getInt(r0)
            int r2 = r2 + r0
            java.nio.ByteBuffer r0 = r7.f3972b
            int r0 = r0.getInt(r2)
            goto L2a
        L29:
            r0 = r1
        L2a:
            int r0 = r0 * 2
            char[] r0 = new char[r0]
            r5.f3945e = r0
            int r6 = r7.a(r6)
            if (r6 == 0) goto L47
            int r0 = r7.f3971a
            int r6 = r6 + r0
            java.nio.ByteBuffer r0 = r7.f3972b
            int r0 = r0.getInt(r6)
            int r0 = r0 + r6
            java.nio.ByteBuffer r6 = r7.f3972b
            int r6 = r6.getInt(r0)
            goto L48
        L47:
            r6 = r1
        L48:
            r7 = r1
        L49:
            if (r7 >= r6) goto L92
            c1.u r0 = new c1.u
            r0.<init>(r5, r7)
            d1.a r2 = r0.c()
            r3 = 4
            int r3 = r2.a(r3)
            if (r3 == 0) goto L65
            java.nio.ByteBuffer r4 = r2.f3972b
            int r2 = r2.f3971a
            int r3 = r3 + r2
            int r2 = r4.getInt(r3)
            goto L66
        L65:
            r2 = r1
        L66:
            int r3 = r7 * 2
            java.lang.Object r4 = r5.f3945e
            char[] r4 = (char[]) r4
            java.lang.Character.toChars(r2, r4, r3)
            int r2 = r0.b()
            r3 = 1
            if (r2 <= 0) goto L78
            r2 = r3
            goto L79
        L78:
            r2 = r1
        L79:
            if (r2 == 0) goto L8a
            int r2 = r0.b()
            int r2 = r2 - r3
            java.lang.Object r3 = r5.f3946f
            c1.s r3 = (c1.s) r3
            r3.a(r0, r1, r2)
            int r7 = r7 + 1
            goto L49
        L8a:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "invalid metadata codepoint length"
            r6.<init>(r7)
            throw r6
        L92:
            return
    }

    public /* synthetic */ t(java.lang.Object r1) {
            r0 = this;
            r0.f3944d = r1
            r0.<init>()
            return
    }

    public t(m.InterfaceC0475z r3) {
            r2 = this;
            A.Z r0 = new A.Z
            r1 = 27
            r0.<init>(r1, r3)
            r2.<init>(r0)
            return
    }

    @Override // m.o0
    public long b(m.AbstractC0465o r8, m.AbstractC0465o r9, m.AbstractC0465o r10) {
            r7 = this;
            int r0 = r8.b()
            r1 = 0
            I1.d r0 = a.AbstractC0220a.O(r1, r0)
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        Lf:
            r3 = r0
            I1.c r3 = (I1.c) r3
            boolean r3 = r3.f1775f
            if (r3 == 0) goto L3a
            r3 = r0
            I1.c r3 = (I1.c) r3
            int r3 = r3.a()
            java.lang.Object r4 = r7.f3944d
            m.p r4 = (m.InterfaceC0466p) r4
            m.z r4 = r4.get(r3)
            float r5 = r8.a(r3)
            float r6 = r9.a(r3)
            float r3 = r10.a(r3)
            long r3 = r4.d(r5, r6, r3)
            long r1 = java.lang.Math.max(r1, r3)
            goto Lf
        L3a:
            return r1
    }

    public m.AbstractC0465o c(long r16, m.AbstractC0465o r18, m.AbstractC0465o r19) {
            r15 = this;
            r0 = r15
            java.lang.Object r1 = r0.f3946f
            m.o r1 = (m.AbstractC0465o) r1
            if (r1 != 0) goto Ld
            m.o r1 = r18.c()
            r0.f3946f = r1
        Ld:
            java.lang.Object r1 = r0.f3946f
            m.o r1 = (m.AbstractC0465o) r1
            r2 = 0
            java.lang.String r3 = "velocityVector"
            if (r1 == 0) goto L75
            int r1 = r1.b()
            r4 = 0
        L1b:
            if (r4 >= r1) goto L6a
            java.lang.Object r5 = r0.f3946f
            m.o r5 = (m.AbstractC0465o) r5
            if (r5 == 0) goto L66
            r18.getClass()
            r6 = r19
            float r7 = r6.a(r4)
            java.lang.Object r8 = r0.f3944d
            A.Z r8 = (A.Z) r8
            r9 = 1000000(0xf4240, double:4.940656E-318)
            long r9 = r16 / r9
            java.lang.Object r8 = r8.f81e
            l.H r8 = (l.C0422H) r8
            l.G r7 = r8.a(r7)
            long r11 = r7.f4542c
            r13 = 0
            int r8 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r8 <= 0) goto L49
            float r8 = (float) r9
            float r9 = (float) r11
            float r8 = r8 / r9
            goto L4b
        L49:
            r8 = 1065353216(0x3f800000, float:1.0)
        L4b:
            l.a r8 = l.AbstractC0428b.a(r8)
            float r9 = r7.f4540a
            float r9 = java.lang.Math.signum(r9)
            float r8 = r8.f4553b
            float r9 = r9 * r8
            float r7 = r7.f4541b
            float r9 = r9 * r7
            float r7 = (float) r11
            float r9 = r9 / r7
            r7 = 1148846080(0x447a0000, float:1000.0)
            float r9 = r9 * r7
            r5.e(r9, r4)
            int r4 = r4 + 1
            goto L1b
        L66:
            D1.i.h(r3)
            throw r2
        L6a:
            java.lang.Object r1 = r0.f3946f
            m.o r1 = (m.AbstractC0465o) r1
            if (r1 == 0) goto L71
            return r1
        L71:
            D1.i.h(r3)
            throw r2
        L75:
            D1.i.h(r3)
            throw r2
    }

    @Override // m.o0
    public m.AbstractC0465o d(long r16, m.AbstractC0465o r18, m.AbstractC0465o r19, m.AbstractC0465o r20) {
            r15 = this;
            r0 = r15
            java.lang.Object r1 = r0.f3946f
            m.o r1 = (m.AbstractC0465o) r1
            if (r1 != 0) goto Ld
            m.o r1 = r20.c()
            r0.f3946f = r1
        Ld:
            java.lang.Object r1 = r0.f3946f
            m.o r1 = (m.AbstractC0465o) r1
            r2 = 0
            java.lang.String r3 = "velocityVector"
            if (r1 == 0) goto L58
            int r1 = r1.b()
            r4 = 0
        L1b:
            if (r4 >= r1) goto L4d
            java.lang.Object r5 = r0.f3946f
            m.o r5 = (m.AbstractC0465o) r5
            if (r5 == 0) goto L49
            java.lang.Object r6 = r0.f3944d
            m.p r6 = (m.InterfaceC0466p) r6
            m.z r7 = r6.get(r4)
            r6 = r18
            float r10 = r6.a(r4)
            r13 = r19
            float r11 = r13.a(r4)
            r14 = r20
            float r12 = r14.a(r4)
            r8 = r16
            float r7 = r7.c(r8, r10, r11, r12)
            r5.e(r7, r4)
            int r4 = r4 + 1
            goto L1b
        L49:
            D1.i.h(r3)
            throw r2
        L4d:
            java.lang.Object r1 = r0.f3946f
            m.o r1 = (m.AbstractC0465o) r1
            if (r1 == 0) goto L54
            return r1
        L54:
            D1.i.h(r3)
            throw r2
        L58:
            D1.i.h(r3)
            throw r2
    }

    @Override // m.o0
    public m.AbstractC0465o f(long r16, m.AbstractC0465o r18, m.AbstractC0465o r19, m.AbstractC0465o r20) {
            r15 = this;
            r0 = r15
            java.lang.Object r1 = r0.f3945e
            m.o r1 = (m.AbstractC0465o) r1
            if (r1 != 0) goto Ld
            m.o r1 = r18.c()
            r0.f3945e = r1
        Ld:
            java.lang.Object r1 = r0.f3945e
            m.o r1 = (m.AbstractC0465o) r1
            r2 = 0
            java.lang.String r3 = "valueVector"
            if (r1 == 0) goto L58
            int r1 = r1.b()
            r4 = 0
        L1b:
            if (r4 >= r1) goto L4d
            java.lang.Object r5 = r0.f3945e
            m.o r5 = (m.AbstractC0465o) r5
            if (r5 == 0) goto L49
            java.lang.Object r6 = r0.f3944d
            m.p r6 = (m.InterfaceC0466p) r6
            m.z r7 = r6.get(r4)
            r6 = r18
            float r10 = r6.a(r4)
            r13 = r19
            float r11 = r13.a(r4)
            r14 = r20
            float r12 = r14.a(r4)
            r8 = r16
            float r7 = r7.b(r8, r10, r11, r12)
            r5.e(r7, r4)
            int r4 = r4 + 1
            goto L1b
        L49:
            D1.i.h(r3)
            throw r2
        L4d:
            java.lang.Object r1 = r0.f3945e
            m.o r1 = (m.AbstractC0465o) r1
            if (r1 == 0) goto L54
            return r1
        L54:
            D1.i.h(r3)
            throw r2
        L58:
            D1.i.h(r3)
            throw r2
    }

    @Override // m.o0
    public m.AbstractC0465o k(m.AbstractC0465o r10, m.AbstractC0465o r11, m.AbstractC0465o r12) {
            r9 = this;
            java.lang.Object r0 = r9.f3947g
            m.o r0 = (m.AbstractC0465o) r0
            if (r0 != 0) goto Lc
            m.o r0 = r12.c()
            r9.f3947g = r0
        Lc:
            java.lang.Object r0 = r9.f3947g
            m.o r0 = (m.AbstractC0465o) r0
            r1 = 0
            java.lang.String r2 = "endVelocityVector"
            if (r0 == 0) goto L4f
            int r0 = r0.b()
            r3 = 0
        L1a:
            if (r3 >= r0) goto L44
            java.lang.Object r4 = r9.f3947g
            m.o r4 = (m.AbstractC0465o) r4
            if (r4 == 0) goto L40
            java.lang.Object r5 = r9.f3944d
            m.p r5 = (m.InterfaceC0466p) r5
            m.z r5 = r5.get(r3)
            float r6 = r10.a(r3)
            float r7 = r11.a(r3)
            float r8 = r12.a(r3)
            float r5 = r5.e(r6, r7, r8)
            r4.e(r5, r3)
            int r3 = r3 + 1
            goto L1a
        L40:
            D1.i.h(r2)
            throw r1
        L44:
            java.lang.Object r10 = r9.f3947g
            m.o r10 = (m.AbstractC0465o) r10
            if (r10 == 0) goto L4b
            return r10
        L4b:
            D1.i.h(r2)
            throw r1
        L4f:
            D1.i.h(r2)
            throw r1
    }
}
