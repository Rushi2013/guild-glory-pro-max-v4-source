package n;
/* renamed from: n.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0488h extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ n.C0498s f5036h;

    public C0488h(n.C0498s r1, v1.d r2) {
            r0 = this;
            r0.f5036h = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            n.h r2 = new n.h
            n.s r0 = r1.f5036h
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            Y.d.o0(r6)
            n.s r6 = r5.f5036h
            q.f r0 = r6.f5105D
            if (r0 == 0) goto L23
            q.g r1 = new q.g
            r1.<init>(r0)
            q.i r0 = r6.f5111s
            r2 = 0
            if (r0 == 0) goto L21
            M1.w r3 = r6.k0()
            n.b r4 = new n.b
            r4.<init>(r0, r1, r2)
            r0 = 3
            r1 = 0
            M1.AbstractC0157x.p(r3, r2, r1, r4, r0)
        L21:
            r6.f5105D = r2
        L23:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.h r1 = (n.C0488h) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            return r2
    }
}
