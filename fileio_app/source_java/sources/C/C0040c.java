package C;
/* renamed from: C.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0040c extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f355h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C.p f356i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ C.C0041d f357j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ q.C0737k f358k;

    public C0040c(C.p r1, C.C0041d r2, q.C0737k r3, v1.d r4) {
            r0 = this;
            r0.f356i = r1
            r0.f357j = r2
            r0.f358k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            C.c r4 = new C.c
            C.d r0 = r3.f357j
            q.k r1 = r3.f358k
            C.p r2 = r3.f356i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f355h
            q.k r2 = r5.f358k
            r3 = 1
            C.d r4 = r5.f357j
            if (r1 == 0) goto L1b
            if (r1 != r3) goto L13
            Y.d.o0(r6)     // Catch: java.lang.Throwable -> L11
            goto L29
        L11:
            r6 = move-exception
            goto L34
        L13:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1b:
            Y.d.o0(r6)
            C.p r6 = r5.f356i     // Catch: java.lang.Throwable -> L11
            r5.f355h = r3     // Catch: java.lang.Throwable -> L11
            java.lang.Object r6 = r6.a(r5)     // Catch: java.lang.Throwable -> L11
            if (r6 != r0) goto L29
            return r0
        L29:
            j.z r6 = r4.f359A
            r6.g(r2)
            q0.AbstractC0754f.m(r4)
            r1.m r6 = r1.C0871m.f7018a
            return r6
        L34:
            j.z r0 = r4.f359A
            r0.g(r2)
            q0.AbstractC0754f.m(r4)
            throw r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            C.c r1 = (C.C0040c) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
