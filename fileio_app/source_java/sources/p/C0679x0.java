package p;
/* renamed from: p.x0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0679x0 extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public long f5891f;

    /* renamed from: g  reason: collision with root package name */
    public int f5892g;

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5893h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ k0.s f5894i;

    public C0679x0(k0.s r1, v1.d r2) {
            r0 = this;
            r0.f5894i = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            p.x0 r0 = new p.x0
            k0.s r1 = r2.f5894i
            r0.<init>(r1, r4)
            r0.f5893h = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f5892g
            r2 = 1
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            long r3 = r7.f5891f
            java.lang.Object r1 = r7.f5893h
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r8)
            goto L40
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            Y.d.o0(r8)
            java.lang.Object r8 = r7.f5893h
            k0.A r8 = (k0.C0390A) r8
            k0.s r1 = r7.f5894i
            long r3 = r1.f4460b
            r0.W0 r1 = r8.d()
            r1.getClass()
            r5 = 40
            long r5 = r5 + r3
            r1 = r8
            r3 = r5
        L32:
            r7.f5893h = r1
            r7.f5891f = r3
            r7.f5892g = r2
            r8 = 3
            java.lang.Object r8 = p.U0.c(r1, r7, r8)
            if (r8 != r0) goto L40
            return r0
        L40:
            k0.s r8 = (k0.s) r8
            long r5 = r8.f4460b
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L32
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.x0 r1 = (p.C0679x0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
