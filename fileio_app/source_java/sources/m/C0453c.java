package m;
/* renamed from: m.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0453c extends x1.i implements kotlin.jvm.functions.Function1 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ m.C0454d f4775h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4776i;

    public C0453c(m.C0454d r1, java.lang.Object r2, v1.d r3) {
            r0 = this;
            r0.f4775h = r1
            r0.f4776i = r2
            r1 = 1
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r3) {
            r2 = this;
            Y.d.o0(r3)
            m.d r3 = r2.f4775h
            m.C0454d.b(r3)
            java.lang.Object r0 = r2.f4776i
            java.lang.Object r0 = m.C0454d.a(r3, r0)
            m.j r1 = r3.f4781c
            G.j0 r1 = r1.f4839e
            r1.setValue(r0)
            G.j0 r3 = r3.f4783e
            r3.setValue(r0)
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            v1.d r4 = (v1.d) r4
            m.c r0 = new m.c
            m.d r1 = r3.f4775h
            java.lang.Object r2 = r3.f4776i
            r0.<init>(r1, r2, r4)
            r1.m r4 = r1.C0871m.f7018a
            r0.d(r4)
            return r4
    }
}
