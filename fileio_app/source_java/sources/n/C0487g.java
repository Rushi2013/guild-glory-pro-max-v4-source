package n;
/* renamed from: n.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0487g extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ n.C0498s f5034h;

    public C0487g(n.C0498s r1, v1.d r2) {
            r0 = this;
            r0.f5034h = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            n.g r2 = new n.g
            n.s r0 = r1.f5034h
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            Y.d.o0(r7)
            n.s r7 = r6.f5034h
            q.f r0 = r7.f5105D
            if (r0 != 0) goto L23
            q.f r0 = new q.f
            r0.<init>()
            q.i r1 = r7.f5111s
            if (r1 == 0) goto L21
            M1.w r2 = r7.k0()
            n.a r3 = new n.a
            r4 = 0
            r3.<init>(r1, r0, r4)
            r1 = 3
            r5 = 0
            M1.AbstractC0157x.p(r2, r4, r5, r3, r1)
        L21:
            r7.f5105D = r0
        L23:
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.g r1 = (n.C0487g) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            return r2
    }
}
