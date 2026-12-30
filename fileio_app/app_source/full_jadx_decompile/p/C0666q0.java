package p;
/* renamed from: p.q0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0666q0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public p.C0673u0 f5847h;

    /* renamed from: i  reason: collision with root package name */
    public D1.s f5848i;

    /* renamed from: j  reason: collision with root package name */
    public long f5849j;

    /* renamed from: k  reason: collision with root package name */
    public int f5850k;

    /* renamed from: l  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5851l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ p.C0673u0 f5852m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ D1.s f5853n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ long f5854o;

    public C0666q0(p.C0673u0 r1, D1.s r2, long r3, v1.d r5) {
            r0 = this;
            r0.f5852m = r1
            r0.f5853n = r2
            r0.f5854o = r3
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            p.q0 r6 = new p.q0
            D1.s r2 = r7.f5853n
            long r3 = r7.f5854o
            p.u0 r1 = r7.f5852m
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r5)
            r6.f5851l = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r12) {
            r11 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r11.f5850k
            p.N r2 = p.EnumC0631N.f5647e
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 != r3) goto L19
            long r0 = r11.f5849j
            D1.s r4 = r11.f5848i
            p.u0 r5 = r11.f5847h
            java.lang.Object r6 = r11.f5851l
            p.u0 r6 = (p.C0673u0) r6
            Y.d.o0(r12)
            goto L66
        L19:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L21:
            Y.d.o0(r12)
            java.lang.Object r12 = r11.f5851l
            p.r0 r12 = (p.C0667r0) r12
            p.p0 r1 = new p.p0
            p.u0 r5 = r11.f5852m
            r1.<init>(r5, r12)
            p.m r12 = r5.f5870c
            D1.s r4 = r11.f5853n
            long r6 = r4.f942d
            p.N r8 = r5.f5871d
            long r9 = r11.f5854o
            if (r8 != r2) goto L40
            float r8 = L0.o.b(r9)
            goto L44
        L40:
            float r8 = L0.o.c(r9)
        L44:
            float r8 = r5.c(r8)
            r11.f5851l = r5
            r11.f5847h = r5
            r11.f5848i = r4
            r11.f5849j = r6
            r11.f5850k = r3
            r12.getClass()
            p.l r9 = new p.l
            r10 = 0
            r9.<init>(r8, r12, r1, r10)
            S.r r12 = r12.f5823b
            java.lang.Object r12 = M1.AbstractC0157x.w(r12, r9, r11)
            if (r12 != r0) goto L64
            return r0
        L64:
            r0 = r6
            r6 = r5
        L66:
            java.lang.Number r12 = (java.lang.Number) r12
            float r12 = r12.floatValue()
            float r12 = r6.c(r12)
            p.N r5 = r5.f5871d
            r6 = 0
            if (r5 != r2) goto L7b
            r2 = 2
            long r0 = L0.o.a(r0, r12, r6, r2)
            goto L7f
        L7b:
            long r0 = L0.o.a(r0, r6, r12, r3)
        L7f:
            r4.f942d = r0
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.r0 r1 = (p.C0667r0) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.q0 r1 = (p.C0666q0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
