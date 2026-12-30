package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class R0 implements m.InterfaceC0466p {

    /* renamed from: d  reason: collision with root package name */
    public final java.util.ArrayList f1414d;

    public R0(float r5, float r6, m.AbstractC0465o r7) {
            r4 = this;
            r4.<init>()
            int r0 = r7.b()
            r1 = 0
            I1.d r0 = a.AbstractC0220a.O(r1, r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = s1.n.K(r0)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L19:
            r2 = r0
            I1.c r2 = (I1.c) r2
            boolean r2 = r2.f1775f
            if (r2 == 0) goto L34
            r2 = r0
            I1.c r2 = (I1.c) r2
            int r2 = r2.a()
            m.A r3 = new m.A
            float r2 = r7.a(r2)
            r3.<init>(r5, r6, r2)
            r1.add(r3)
            goto L19
        L34:
            r4.f1414d = r1
            return
    }

    public R0(int r2) {
            r1 = this;
            switch(r2) {
                case 1: goto Le;
                default: goto L3;
            }
        L3:
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1414d = r2
            return
        Le:
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 32
            r2.<init>(r0)
            r1.f1414d = r2
            return
    }

    public void a() {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.h r1 = f0.C0329h.f4107b
            r0.add(r1)
            return
    }

    public void b(float r10, float r11, float r12, float r13, float r14, float r15) {
            r9 = this;
            java.util.ArrayList r0 = r9.f1414d
            f0.i r8 = new f0.i
            r1 = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.add(r8)
            return
    }

    public void c(float r10, float r11, float r12, float r13, float r14, float r15) {
            r9 = this;
            java.util.ArrayList r0 = r9.f1414d
            f0.n r8 = new f0.n
            r1 = r8
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.add(r8)
            return
    }

    public void d(float r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.j r1 = new f0.j
            r1.<init>(r3)
            r0.add(r1)
            return
    }

    public void e(float r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.o r1 = new f0.o
            r1.<init>(r3)
            r0.add(r1)
            return
    }

    public void f(float r3, float r4) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.k r1 = new f0.k
            r1.<init>(r3, r4)
            r0.add(r1)
            return
    }

    public void g(float r3, float r4) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.p r1 = new f0.p
            r1.<init>(r3, r4)
            r0.add(r1)
            return
    }

    @Override // m.InterfaceC0466p
    public m.InterfaceC0475z get(int r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f1414d
            java.lang.Object r2 = r0.get(r2)
            m.A r2 = (m.C0449A) r2
            return r2
    }

    public void h(float r3, float r4) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.l r1 = new f0.l
            r1.<init>(r3, r4)
            r0.add(r1)
            return
    }

    public void i(float r3, float r4, float r5, float r6) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.q r1 = new f0.q
            r1.<init>(r3, r4, r5, r6)
            r0.add(r1)
            return
    }

    public void j(float r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.s r1 = new f0.s
            r1.<init>(r3)
            r0.add(r1)
            return
    }

    public void k(float r3) {
            r2 = this;
            java.util.ArrayList r0 = r2.f1414d
            f0.r r1 = new f0.r
            r1.<init>(r3)
            r0.add(r1)
            return
    }
}
