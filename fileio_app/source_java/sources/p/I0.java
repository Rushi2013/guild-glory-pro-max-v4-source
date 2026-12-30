package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I0 extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int f5622f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5623g;

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            p.I0 r0 = new p.I0
            r0.<init>(r3)
            r0.f5623g = r2
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f5622f
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            java.lang.Object r4 = r3.f5623g
            k0.A r4 = (k0.C0390A) r4
            r3.f5622f = r2
            k0.j r1 = k0.EnumC0402j.f4447e
            java.lang.Object r4 = p.U0.e(r4, r1, r3)
            if (r4 != r0) goto L27
            return r0
        L27:
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.I0 r1 = (p.I0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
