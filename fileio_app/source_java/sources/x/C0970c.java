package x;
/* renamed from: x.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0970c extends q0.AbstractC0761m implements q0.InterfaceC0770w, q0.k0, X.c {

    /* renamed from: s  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f7781s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f7782t;

    /* renamed from: u  reason: collision with root package name */
    public final k0.C0392C f7783u;

    public C0970c(kotlin.jvm.functions.Function0 r3) {
            r2 = this;
            r2.<init>()
            r2.f7781s = r3
            x.b r3 = new x.b
            r0 = 0
            r3.<init>(r2, r0)
            k0.i r1 = k0.w.f4487a
            k0.C r1 = new k0.C
            r1.<init>(r0, r0, r0, r3)
            r2.w0(r1)
            r2.f7783u = r1
            return
    }

    @Override // X.c
    public final void L(X.s r1) {
            r0 = this;
            boolean r1 = r1.a()
            r0.f7782t = r1
            return
    }

    @Override // q0.k0
    public final void N() {
            r1 = this;
            k0.C r0 = r1.f7783u
            r0.N()
            return
    }

    @Override // q0.k0
    public final void W(k0.C0401i r2, k0.EnumC0402j r3, long r4) {
            r1 = this;
            k0.C r0 = r1.f7783u
            r0.W(r2, r3, r4)
            return
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r5, o0.InterfaceC0528D r6, long r7) {
            r4 = this;
            float r0 = androidx.compose.foundation.text.handwriting.a.f3500a
            int r0 = r5.k(r0)
            float r1 = androidx.compose.foundation.text.handwriting.a.f3501b
            int r1 = r5.k(r1)
            int r2 = r1 * 2
            int r3 = r0 * 2
            long r7 = F1.a.U(r2, r3, r7)
            o0.M r6 = r6.a(r7)
            int r7 = r6.f5240e
            int r7 = r7 - r3
            int r8 = r6.f5239d
            int r8 = r8 - r2
            D.a0 r2 = new D.a0
            r3 = 2
            r2.<init>(r6, r1, r0, r3)
            s1.u r6 = s1.u.f7170d
            o0.F r5 = r5.s(r8, r7, r6, r2)
            return r5
    }
}
