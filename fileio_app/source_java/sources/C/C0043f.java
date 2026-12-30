package C;
/* renamed from: C.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0043f implements n.J {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f361a;

    /* renamed from: b  reason: collision with root package name */
    public final float f362b;

    /* renamed from: c  reason: collision with root package name */
    public final G.InterfaceC0088c0 f363c;

    public C0043f(boolean r1, float r2, G.InterfaceC0088c0 r3) {
            r0 = this;
            r0.<init>()
            r0.f361a = r1
            r0.f362b = r2
            r0.f363c = r3
            return
    }

    @Override // n.J
    public final n.K b(q.C0735i r12, G.C0113p r13) {
            r11 = this;
            r0 = 988743187(0x3aef0613, float:0.0018236063)
            r13.U(r0)
            G.T0 r0 = C.B.f320a
            java.lang.Object r0 = r13.k(r0)
            C.z r0 = (C.z) r0
            G.c0 r1 = r11.f363c
            java.lang.Object r2 = r1.getValue()
            Z.t r2 = (Z.C0218t) r2
            long r2 = r2.f3290a
            r4 = 16
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            if (r2 == 0) goto L31
            r2 = -303571590(0xffffffffede7dd7a, float:-8.969848E27)
            r13.U(r2)
            r13.p(r3)
            java.lang.Object r1 = r1.getValue()
            Z.t r1 = (Z.C0218t) r1
            long r1 = r1.f3290a
            goto L3e
        L31:
            r1 = -303521246(0xffffffffede8a222, float:-8.999566E27)
            r13.U(r1)
            long r1 = r0.a(r13)
            r13.p(r3)
        L3e:
            Z.t r4 = new Z.t
            r4.<init>(r1)
            G.c0 r8 = G.C0089d.M(r4, r13)
            C.h r0 = r0.b(r13)
            G.c0 r9 = G.C0089d.M(r0, r13)
            r0 = 331259447(0x13be9e37, float:4.8118755E-27)
            r13.U(r0)
            G.T0 r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3583f
            java.lang.Object r0 = r13.k(r0)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewGroup r10 = C.C.b(r0)
            boolean r0 = r13.f(r12)
            boolean r1 = r13.f(r11)
            r0 = r0 | r1
            boolean r1 = r13.f(r10)
            r0 = r0 | r1
            java.lang.Object r1 = r13.K()
            G.W r2 = G.C0105l.f1474a
            if (r0 != 0) goto L79
            if (r1 != r2) goto L86
        L79:
            C.a r1 = new C.a
            boolean r6 = r11.f361a
            float r7 = r11.f362b
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            r13.e0(r1)
        L86:
            C.a r1 = (C.C0038a) r1
            r13.p(r3)
            boolean r0 = r13.f(r12)
            boolean r4 = r13.h(r1)
            r0 = r0 | r4
            java.lang.Object r4 = r13.K()
            if (r0 != 0) goto L9c
            if (r4 != r2) goto La5
        L9c:
            C.g r4 = new C.g
            r0 = 0
            r4.<init>(r12, r1, r0)
            r13.e0(r4)
        La5:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            G.C0089d.f(r1, r12, r4, r13)
            r13.p(r3)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof C.C0043f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            C.f r5 = (C.C0043f) r5
            boolean r1 = r5.f361a
            boolean r3 = r4.f361a
            if (r3 == r1) goto L13
            return r2
        L13:
            float r1 = r4.f362b
            float r3 = r5.f362b
            boolean r1 = L0.e.a(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            G.c0 r1 = r4.f363c
            G.c0 r5 = r5.f363c
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f361a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f362b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            G.c0 r1 = r3.f363c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }
}
