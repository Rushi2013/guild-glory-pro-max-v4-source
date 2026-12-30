package p;
/* renamed from: p.M  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0630M extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int f5640f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5641g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ v1.i f5642h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ x1.h f5643i;

    public C0630M(v1.i r1, kotlin.jvm.functions.Function2 r2, v1.d r3) {
            r0 = this;
            r0.f5642h = r1
            x1.h r2 = (x1.h) r2
            r0.f5643i = r2
            r0.<init>(r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.M r0 = new p.M
            x1.h r1 = r3.f5643i
            v1.i r2 = r3.f5642h
            r0.<init>(r2, r1, r5)
            r0.f5641g = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f5640f
            v1.i r2 = r8.f5642h
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L34
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r1 = r8.f5641g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r9)
            goto L28
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            java.lang.Object r1 = r8.f5641g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
        L28:
            r9 = r1
            goto L3b
        L2a:
            r9 = move-exception
            goto L5e
        L2c:
            java.lang.Object r1 = r8.f5641g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r9)     // Catch: java.util.concurrent.CancellationException -> L2a
            goto L4f
        L34:
            Y.d.o0(r9)
            java.lang.Object r9 = r8.f5641g
            k0.A r9 = (k0.C0390A) r9
        L3b:
            boolean r1 = M1.AbstractC0157x.n(r2)
            if (r1 == 0) goto L70
            x1.h r1 = r8.f5643i     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f5641g = r9     // Catch: java.util.concurrent.CancellationException -> L5a
            r8.f5640f = r5     // Catch: java.util.concurrent.CancellationException -> L5a
            java.lang.Object r1 = r1.invoke(r9, r8)     // Catch: java.util.concurrent.CancellationException -> L5a
            if (r1 != r0) goto L4e
            return r0
        L4e:
            r1 = r9
        L4f:
            r8.f5641g = r1     // Catch: java.util.concurrent.CancellationException -> L2a
            r8.f5640f = r4     // Catch: java.util.concurrent.CancellationException -> L2a
            java.lang.Object r9 = Y.f.j(r1, r8)     // Catch: java.util.concurrent.CancellationException -> L2a
            if (r9 != r0) goto L28
            return r0
        L5a:
            r1 = move-exception
            r7 = r1
            r1 = r9
            r9 = r7
        L5e:
            boolean r6 = M1.AbstractC0157x.n(r2)
            if (r6 == 0) goto L6f
            r8.f5641g = r1
            r8.f5640f = r3
            java.lang.Object r9 = Y.f.j(r1, r8)
            if (r9 != r0) goto L28
            return r0
        L6f:
            throw r9
        L70:
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.M r1 = (p.C0630M) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
