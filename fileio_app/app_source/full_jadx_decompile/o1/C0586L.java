package o1;
/* renamed from: o1.L  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0586L extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5345h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5346i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f5347j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f5348k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f5349l;

    public C0586L(q1.C0779f r1, kotlin.jvm.functions.Function1 r2, android.content.Context r3, v1.d r4) {
            r0 = this;
            r0.f5347j = r1
            r0.f5348k = r2
            r0.f5349l = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            o1.L r0 = new o1.L
            kotlin.jvm.functions.Function1 r1 = r4.f5348k
            android.content.Context r2 = r4.f5349l
            q1.f r3 = r4.f5347j
            r0.<init>(r3, r1, r2, r6)
            r0.f5346i = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f5345h
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            java.lang.Object r1 = r7.f5346i
            M1.w r1 = (M1.InterfaceC0156w) r1
            Y.d.o0(r8)
            goto L55
        L14:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1c:
            java.lang.Object r1 = r7.f5346i
            M1.w r1 = (M1.InterfaceC0156w) r1
            Y.d.o0(r8)
            goto L40
        L24:
            Y.d.o0(r8)
            java.lang.Object r8 = r7.f5346i
            M1.w r8 = (M1.InterfaceC0156w) r8
        L2b:
            boolean r1 = M1.AbstractC0157x.m(r8)
            if (r1 == 0) goto L6e
            r7.f5346i = r8
            r7.f5345h = r3
            r4 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r1 = M1.AbstractC0157x.e(r4, r7)
            if (r1 != r0) goto L3f
            return r0
        L3f:
            r1 = r8
        L40:
            T1.c r8 = M1.D.f1956b
            o1.K r4 = new o1.K
            android.content.Context r5 = r7.f5349l
            r6 = 0
            r4.<init>(r5, r6)
            r7.f5346i = r1
            r7.f5345h = r2
            java.lang.Object r8 = M1.AbstractC0157x.w(r8, r4, r7)
            if (r8 != r0) goto L55
            return r0
        L55:
            p1.A r8 = (p1.AbstractC0691A) r8
            boolean r4 = r8 instanceof p1.C0726z
            if (r4 == 0) goto L64
            boolean r4 = p1.AbstractC0718r.g()
            if (r4 != 0) goto L62
            goto L64
        L62:
            r8 = r1
            goto L2b
        L64:
            q1.f r0 = r7.f5347j
            r0.g()
            kotlin.jvm.functions.Function1 r0 = r7.f5348k
            r0.invoke(r8)
        L6e:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o1.L r1 = (o1.C0586L) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
