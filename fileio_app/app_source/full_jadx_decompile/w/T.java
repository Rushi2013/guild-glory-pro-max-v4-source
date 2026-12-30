package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7432h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f7433i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ w.Z f7434j;

    public T(k0.C0392C r1, w.Z r2, v1.d r3) {
            r0 = this;
            r0.f7433i = r1
            r0.f7434j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            w.T r3 = new w.T
            k0.C r0 = r2.f7433i
            w.Z r1 = r2.f7434j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r18) {
            r17 = this;
            r0 = r17
            r1 = 1
            w1.a r2 = w1.a.f7763d
            int r3 = r0.f7432h
            r1.m r4 = r1.C0871m.f7018a
            if (r3 == 0) goto L19
            if (r3 != r1) goto L11
            Y.d.o0(r18)
            goto L6b
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L19:
            Y.d.o0(r18)
            r0.f7432h = r1
            A.C r3 = new A.C
            w.Z r5 = r0.f7434j
            r3.<init>(r5, r1)
            w.V r6 = new w.V
            r7 = 0
            r6.<init>(r5, r7)
            w.V r14 = new w.V
            r14.<init>(r5, r1)
            D.z r13 = new D.z
            r1 = 12
            r13.<init>(r1, r5)
            float r1 = p.AbstractC0620C.f5572a
            A.j0 r12 = new A.j0
            r1 = 2
            r12.<init>(r1, r3)
            A.h0 r15 = new A.h0
            r1 = 22
            r15.<init>(r1, r6)
            p.z r9 = p.C0682z.f5904e
            D1.s r10 = new D1.s
            r10.<init>()
            p.A r1 = new p.A
            r16 = 0
            r11 = 0
            r8 = r1
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            k0.C r3 = r0.f7433i
            java.lang.Object r1 = Y.f.k(r3, r1, r0)
            if (r1 != r2) goto L5f
            goto L60
        L5f:
            r1 = r4
        L60:
            if (r1 != r2) goto L63
            goto L64
        L63:
            r1 = r4
        L64:
            if (r1 != r2) goto L67
            goto L68
        L67:
            r1 = r4
        L68:
            if (r1 != r2) goto L6b
            return r2
        L6b:
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.T r1 = (w.T) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
