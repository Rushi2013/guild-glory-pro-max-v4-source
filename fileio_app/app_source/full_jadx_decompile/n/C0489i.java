package n;
/* renamed from: n.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0489i extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5037h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5038i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ n.C0498s f5039j;

    public C0489i(n.C0498s r1, v1.d r2) {
            r0 = this;
            r0.f5039j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            n.i r0 = new n.i
            n.s r1 = r2.f5039j
            r0.<init>(r1, r4)
            r0.f5038i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f5037h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r11)
            goto L50
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            Y.d.o0(r11)
            java.lang.Object r11 = r10.f5038i
            r5 = r11
            k0.C r5 = (k0.C0392C) r5
            r10.f5037h = r3
            n.s r11 = r10.f5039j
            r11.getClass()
            n.r r6 = new n.r
            r1 = 0
            r6.<init>(r11, r1)
            A.h0 r7 = new A.h0
            r1 = 18
            r7.<init>(r1, r11)
            p.v0 r11 = p.U0.f5703a
            p.Q r8 = new p.Q
            r8.<init>(r5)
            p.E0 r11 = new p.E0
            r9 = 0
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r11 = M1.AbstractC0157x.d(r11, r10)
            if (r11 != r0) goto L48
            goto L49
        L48:
            r11 = r2
        L49:
            if (r11 != r0) goto L4c
            goto L4d
        L4c:
            r11 = r2
        L4d:
            if (r11 != r0) goto L50
            return r0
        L50:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.C r1 = (k0.C0392C) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.i r1 = (n.C0489i) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
