package p;
/* renamed from: p.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0655l extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public D1.q f5798h;

    /* renamed from: i  reason: collision with root package name */
    public m.C0460j f5799i;

    /* renamed from: j  reason: collision with root package name */
    public int f5800j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ float f5801k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ p.C0657m f5802l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ p.C0664p0 f5803m;

    public C0655l(float r1, p.C0657m r2, p.C0664p0 r3, v1.d r4) {
            r0 = this;
            r0.f5801k = r1
            r0.f5802l = r2
            r0.f5803m = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.l r4 = new p.l
            p.p0 r0 = r3.f5803m
            float r1 = r3.f5801k
            p.m r2 = r3.f5802l
            r4.<init>(r1, r2, r0, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r25) {
            r24 = this;
            r6 = r24
            w1.a r7 = w1.a.f7763d
            int r0 = r6.f5800j
            r1 = 1
            if (r0 == 0) goto L1c
            if (r0 != r1) goto L14
            m.j r0 = r6.f5799i
            D1.q r1 = r6.f5798h
            Y.d.o0(r25)     // Catch: java.util.concurrent.CancellationException -> L8e
            goto La2
        L14:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1c:
            Y.d.o0(r25)
            float r0 = r6.f5801k
            float r2 = java.lang.Math.abs(r0)
            r3 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto La4
            D1.q r14 = new D1.q
            r14.<init>()
            r14.f940d = r0
            D1.q r9 = new D1.q
            r9.<init>()
            m.j r5 = new m.j
            y.s r2 = m.n0.f4862a
            r3 = 0
            java.lang.Float r17 = java.lang.Float.valueOf(r3)
            m.k r3 = new m.k
            r3.<init>(r0)
            r21 = -9223372036854775808
            r23 = 0
            r19 = -9223372036854775808
            r15 = r5
            r16 = r2
            r18 = r3
            r15.<init>(r16, r17, r18, r19, r21, r23)
            p.m r12 = r6.f5802l     // Catch: java.util.concurrent.CancellationException -> L8c
            m.u r0 = r12.f5822a     // Catch: java.util.concurrent.CancellationException -> L8c
            m.a r4 = new m.a     // Catch: java.util.concurrent.CancellationException -> L8c
            p.p0 r10 = r6.f5803m     // Catch: java.util.concurrent.CancellationException -> L8c
            r13 = 2
            r8 = r4
            r11 = r14
            r8.<init>(r9, r10, r11, r12, r13)     // Catch: java.util.concurrent.CancellationException -> L8c
            r6.f5798h = r14     // Catch: java.util.concurrent.CancellationException -> L8c
            r6.f5799i = r5     // Catch: java.util.concurrent.CancellationException -> L8c
            r6.f5800j = r1     // Catch: java.util.concurrent.CancellationException -> L8c
            G.j0 r1 = r5.f4839e     // Catch: java.util.concurrent.CancellationException -> L8c
            java.lang.Object r1 = r1.getValue()     // Catch: java.util.concurrent.CancellationException -> L8c
            m.o r3 = r5.f4840f     // Catch: java.util.concurrent.CancellationException -> L8c
            m.t r8 = new m.t     // Catch: java.util.concurrent.CancellationException -> L8c
            r8.<init>(r0, r2, r1, r3)     // Catch: java.util.concurrent.CancellationException -> L8c
            r2 = -9223372036854775808
            r0 = r5
            r1 = r8
            r8 = r5
            r5 = r24
            java.lang.Object r0 = m.AbstractC0455e.b(r0, r1, r2, r4, r5)     // Catch: java.util.concurrent.CancellationException -> L89
            if (r0 != r7) goto L82
            goto L84
        L82:
            r1.m r0 = r1.C0871m.f7018a     // Catch: java.util.concurrent.CancellationException -> L89
        L84:
            if (r0 != r7) goto L87
            return r7
        L87:
            r1 = r14
            goto La2
        L89:
            r0 = r8
            r1 = r14
            goto L8e
        L8c:
            r8 = r5
            goto L89
        L8e:
            y.s r2 = r0.f4838d
            java.lang.Object r2 = r2.f7950f
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            m.o r0 = r0.f4840f
            java.lang.Object r0 = r2.invoke(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1.f940d = r0
        La2:
            float r0 = r1.f940d
        La4:
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r0)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.l r1 = (p.C0655l) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
