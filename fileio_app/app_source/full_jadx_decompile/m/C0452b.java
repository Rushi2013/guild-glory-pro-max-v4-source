package m;
/* renamed from: m.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0452b extends x1.i implements kotlin.jvm.functions.Function1 {

    /* renamed from: h  reason: collision with root package name */
    public m.C0460j f4767h;

    /* renamed from: i  reason: collision with root package name */
    public D1.p f4768i;

    /* renamed from: j  reason: collision with root package name */
    public int f4769j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ m.C0454d f4770k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4771l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ m.Y f4772m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ long f4773n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f4774o;

    public C0452b(m.C0454d r1, java.lang.Object r2, m.Y r3, long r4, kotlin.jvm.functions.Function1 r6, v1.d r7) {
            r0 = this;
            r0.f4770k = r1
            r0.f4771l = r2
            r0.f4772m = r3
            r0.f4773n = r4
            r0.f4774o = r6
            r1 = 1
            r0.<init>(r1, r7)
            return
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r26) {
            r25 = this;
            r7 = r25
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f4769j
            r8 = 1
            m.d r15 = r7.f4770k
            if (r1 == 0) goto L21
            if (r1 != r8) goto L19
            D1.p r0 = r7.f4768i
            m.j r1 = r7.f4767h
            Y.d.o0(r26)     // Catch: java.util.concurrent.CancellationException -> L16
            goto L93
        L16:
            r0 = move-exception
            goto La3
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            Y.d.o0(r26)
            m.j r1 = r15.f4781c     // Catch: java.util.concurrent.CancellationException -> L16
            y.s r2 = r15.f4779a     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Object r2 = r2.f7949e     // Catch: java.util.concurrent.CancellationException -> L16
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Object r3 = r7.f4771l     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Object r2 = r2.invoke(r3)     // Catch: java.util.concurrent.CancellationException -> L16
            m.o r2 = (m.AbstractC0465o) r2     // Catch: java.util.concurrent.CancellationException -> L16
            r1.f4840f = r2     // Catch: java.util.concurrent.CancellationException -> L16
            m.Y r2 = r7.f4772m
            java.lang.Object r1 = r2.f4748c     // Catch: java.util.concurrent.CancellationException -> L16
            G.j0 r3 = r15.f4783e     // Catch: java.util.concurrent.CancellationException -> L16
            r3.setValue(r1)     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch: java.util.concurrent.CancellationException -> L16
            G.j0 r3 = r15.f4782d     // Catch: java.util.concurrent.CancellationException -> L16
            r3.setValue(r1)     // Catch: java.util.concurrent.CancellationException -> L16
            m.j r1 = r15.f4781c     // Catch: java.util.concurrent.CancellationException -> L16
            G.j0 r3 = r1.f4839e     // Catch: java.util.concurrent.CancellationException -> L16
            java.lang.Object r18 = r3.getValue()     // Catch: java.util.concurrent.CancellationException -> L16
            m.o r3 = r1.f4840f     // Catch: java.util.concurrent.CancellationException -> L16
            m.o r19 = m.AbstractC0455e.f(r3)     // Catch: java.util.concurrent.CancellationException -> L16
            long r3 = r1.f4841g     // Catch: java.util.concurrent.CancellationException -> L16
            boolean r5 = r1.f4843i     // Catch: java.util.concurrent.CancellationException -> L16
            m.j r6 = new m.j     // Catch: java.util.concurrent.CancellationException -> L16
            y.s r1 = r1.f4838d     // Catch: java.util.concurrent.CancellationException -> L16
            r22 = -9223372036854775808
            r16 = r6
            r17 = r1
            r20 = r3
            r24 = r5
            r16.<init>(r17, r18, r19, r20, r22, r24)     // Catch: java.util.concurrent.CancellationException -> L16
            D1.p r5 = new D1.p     // Catch: java.util.concurrent.CancellationException -> L16
            r5.<init>()     // Catch: java.util.concurrent.CancellationException -> L16
            long r3 = r7.f4773n     // Catch: java.util.concurrent.CancellationException -> L16
            m.a r16 = new m.a     // Catch: java.util.concurrent.CancellationException -> L16
            kotlin.jvm.functions.Function1 r12 = r7.f4774o     // Catch: java.util.concurrent.CancellationException -> L16
            r14 = 0
            r9 = r16
            r10 = r15
            r11 = r6
            r13 = r5
            r9.<init>(r10, r11, r12, r13, r14)     // Catch: java.util.concurrent.CancellationException -> L16
            r7.f4767h = r6     // Catch: java.util.concurrent.CancellationException -> L16
            r7.f4768i = r5     // Catch: java.util.concurrent.CancellationException -> L16
            r7.f4769j = r8     // Catch: java.util.concurrent.CancellationException -> L16
            r1 = r6
            r9 = r5
            r5 = r16
            r10 = r6
            r6 = r25
            java.lang.Object r1 = m.AbstractC0455e.b(r1, r2, r3, r5, r6)     // Catch: java.util.concurrent.CancellationException -> L16
            if (r1 != r0) goto L91
            return r0
        L91:
            r0 = r9
            r1 = r10
        L93:
            boolean r0 = r0.f939d     // Catch: java.util.concurrent.CancellationException -> L16
            if (r0 == 0) goto L98
            goto L99
        L98:
            r8 = 2
        L99:
            m.C0454d.b(r15)     // Catch: java.util.concurrent.CancellationException -> L16
            L.m r0 = new L.m     // Catch: java.util.concurrent.CancellationException -> L16
            r2 = 3
            r0.<init>(r8, r2, r1)     // Catch: java.util.concurrent.CancellationException -> L16
            return r0
        La3:
            m.C0454d.b(r15)
            throw r0
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r7 = r9
            v1.d r7 = (v1.d) r7
            m.b r9 = new m.b
            m.Y r3 = r8.f4772m
            m.d r1 = r8.f4770k
            java.lang.Object r2 = r8.f4771l
            long r4 = r8.f4773n
            kotlin.jvm.functions.Function1 r6 = r8.f4774o
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r1.m r0 = r1.C0871m.f7018a
            java.lang.Object r9 = r9.d(r0)
            return r9
    }
}
