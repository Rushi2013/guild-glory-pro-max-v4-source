package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k1 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f6808h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f6809i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ D1.t f6810j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ G.z0 f6811k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.InterfaceC0260u f6812l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ r0.l1 f6813m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ android.view.View f6814n;

    public k1(D1.t r1, G.z0 r2, androidx.lifecycle.InterfaceC0260u r3, r0.l1 r4, android.view.View r5, v1.d r6) {
            r0 = this;
            r0.f6810j = r1
            r0.f6811k = r2
            r0.f6812l = r3
            r0.f6813m = r4
            r0.f6814n = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r9, v1.d r10) {
            r8 = this;
            r0.k1 r7 = new r0.k1
            r0.l1 r4 = r8.f6813m
            android.view.View r5 = r8.f6814n
            D1.t r1 = r8.f6810j
            G.z0 r2 = r8.f6811k
            androidx.lifecycle.u r3 = r8.f6812l
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f6809i = r9
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r12) {
            r11 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r11.f6808h
            androidx.lifecycle.u r2 = r11.f6812l
            r1.m r3 = r1.C0871m.f7018a
            r4 = 0
            r0.l1 r5 = r11.f6813m
            r6 = 1
            if (r1 == 0) goto L24
            if (r1 != r6) goto L1c
            java.lang.Object r0 = r11.f6809i
            M1.U r0 = (M1.U) r0
            Y.d.o0(r12)     // Catch: java.lang.Throwable -> L19
            goto L8c
        L19:
            r12 = move-exception
            goto L9f
        L1c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L24:
            Y.d.o0(r12)
            java.lang.Object r12 = r11.f6809i
            M1.w r12 = (M1.InterfaceC0156w) r12
            D1.t r1 = r11.f6810j     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r1 = r1.f943d     // Catch: java.lang.Throwable -> L5e
            r0.C0 r1 = (r0.C0) r1     // Catch: java.lang.Throwable -> L5e
            if (r1 == 0) goto L60
            android.view.View r7 = r11.f6814n     // Catch: java.lang.Throwable -> L5e
            android.content.Context r7 = r7.getContext()     // Catch: java.lang.Throwable -> L5e
            android.content.Context r7 = r7.getApplicationContext()     // Catch: java.lang.Throwable -> L5e
            P1.E r7 = r0.o1.a(r7)     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r8 = r7.getValue()     // Catch: java.lang.Throwable -> L5e
            java.lang.Number r8 = (java.lang.Number) r8     // Catch: java.lang.Throwable -> L5e
            float r8 = r8.floatValue()     // Catch: java.lang.Throwable -> L5e
            G.f0 r9 = r1.f6561d     // Catch: java.lang.Throwable -> L5e
            r9.h(r8)     // Catch: java.lang.Throwable -> L5e
            r0.j1 r8 = new r0.j1     // Catch: java.lang.Throwable -> L5e
            r8.<init>(r7, r1, r4)     // Catch: java.lang.Throwable -> L5e
            r1 = 0
            r7 = 3
            M1.k0 r12 = M1.AbstractC0157x.p(r12, r4, r1, r8, r7)     // Catch: java.lang.Throwable -> L5e
            goto L61
        L5c:
            r0 = r4
            goto L9f
        L5e:
            r12 = move-exception
            goto L5c
        L60:
            r12 = r4
        L61:
            G.z0 r1 = r11.f6811k     // Catch: java.lang.Throwable -> L9d
            r11.f6809i = r12     // Catch: java.lang.Throwable -> L9d
            r11.f6808h = r6     // Catch: java.lang.Throwable -> L9d
            G.y0 r6 = new G.y0     // Catch: java.lang.Throwable -> L9d
            r6.<init>(r1, r4)     // Catch: java.lang.Throwable -> L9d
            v1.i r7 = r11.f7892e     // Catch: java.lang.Throwable -> L9d
            D1.i.b(r7)     // Catch: java.lang.Throwable -> L9d
            G.X r7 = G.C0089d.E(r7)     // Catch: java.lang.Throwable -> L9d
            G.w0 r8 = new G.w0     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r1, r6, r7, r4)     // Catch: java.lang.Throwable -> L9d
            G.g r1 = r1.f1630a     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r1 = M1.AbstractC0157x.w(r1, r8, r11)     // Catch: java.lang.Throwable -> L9d
            if (r1 != r0) goto L83
            goto L84
        L83:
            r1 = r3
        L84:
            if (r1 != r0) goto L87
            goto L88
        L87:
            r1 = r3
        L88:
            if (r1 != r0) goto L8b
            return r0
        L8b:
            r0 = r12
        L8c:
            if (r0 == 0) goto L91
            r0.a(r4)
        L91:
            androidx.lifecycle.p r12 = r2.getLifecycle()
            r12.b(r5)
            return r3
        L99:
            r10 = r0
            r0 = r12
            r12 = r10
            goto L9f
        L9d:
            r0 = move-exception
            goto L99
        L9f:
            if (r0 == 0) goto La4
            r0.a(r4)
        La4:
            androidx.lifecycle.p r0 = r2.getLifecycle()
            r0.b(r5)
            throw r12
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            r0.k1 r1 = (r0.k1) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
