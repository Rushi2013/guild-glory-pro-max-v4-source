package w0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public boolean f7741h;

    /* renamed from: i  reason: collision with root package name */
    public int f7742i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ float f7743j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ w0.f f7744k;

    public e(w0.f r1, v1.d r2) {
            r0 = this;
            r0.f7744k = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            w0.e r0 = new w0.e
            w0.f r1 = r2.f7744k
            r0.<init>(r1, r4)
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r0.f7743j = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f7742i
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            boolean r0 = r6.f7741h
            Y.d.o0(r7)
            goto L59
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            Y.d.o0(r7)
            float r7 = r6.f7743j
            w0.f r1 = r6.f7744k
            x0.m r3 = r1.f7745a
            x0.i r3 = r3.f7834d
            x0.s r4 = x0.h.f7803e
            java.util.LinkedHashMap r3 = r3.f7825d
            java.lang.Object r3 = r3.get(r4)
            r4 = 0
            if (r3 != 0) goto L2e
            r3 = r4
        L2e:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            if (r3 == 0) goto L6a
            x0.m r1 = r1.f7745a
            x0.i r1 = r1.f7834d
            x0.s r4 = x0.p.f7874p
            java.lang.Object r1 = r1.b(r4)
            x0.g r1 = (x0.g) r1
            boolean r1 = r1.f7797c
            if (r1 == 0) goto L43
            float r7 = -r7
        L43:
            r4 = 0
            long r4 = Y.d.z(r4, r7)
            Y.c r7 = new Y.c
            r7.<init>(r4)
            r6.f7741h = r1
            r6.f7742i = r2
            java.lang.Object r7 = r3.invoke(r7, r6)
            if (r7 != r0) goto L58
            return r0
        L58:
            r0 = r1
        L59:
            Y.c r7 = (Y.c) r7
            long r1 = r7.f3093a
            float r7 = Y.c.e(r1)
            if (r0 == 0) goto L64
            float r7 = -r7
        L64:
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r7)
            return r0
        L6a:
            java.lang.String r7 = "Required value was null."
            Y.h.J(r7)
            throw r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            v1.d r2 = (v1.d) r2
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            v1.d r1 = r0.b(r1, r2)
            w0.e r1 = (w0.e) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
