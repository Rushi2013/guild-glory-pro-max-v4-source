package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f2336h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2337i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ O0.B f2338j;

    public j(O0.B r1, v1.d r2) {
            r0 = this;
            r0.f2338j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            O0.j r0 = new O0.j
            O0.B r1 = r2.f2338j
            r0.<init>(r1, r4)
            r0.f2337i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f2336h
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r1 = r8.f2337i
            M1.w r1 = (M1.InterfaceC0156w) r1
            Y.d.o0(r9)
            goto L48
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            Y.d.o0(r9)
            java.lang.Object r9 = r8.f2337i
            M1.w r9 = (M1.InterfaceC0156w) r9
            r1 = r9
        L21:
            boolean r9 = M1.AbstractC0157x.m(r1)
            if (r9 == 0) goto L68
            O0.d r9 = O0.C0163d.f2312g
            r8.f2337i = r1
            r8.f2336h = r2
            v1.i r3 = r8.f7892e
            D1.i.b(r3)
            r0.w0 r4 = r0.C0852w0.f6994d
            v1.g r4 = r3.j(r4)
            if (r4 != 0) goto L62
            D1.i.b(r3)
            G.X r3 = G.C0089d.E(r3)
            java.lang.Object r9 = r3.v(r9, r8)
            if (r9 != r0) goto L48
            return r0
        L48:
            O0.B r9 = r8.f2338j
            int[] r3 = r9.f2281D
            r4 = 0
            r5 = r3[r4]
            r6 = r3[r2]
            android.view.View r7 = r9.f2285o
            r7.getLocationOnScreen(r3)
            r4 = r3[r4]
            if (r5 != r4) goto L5e
            r3 = r3[r2]
            if (r6 == r3) goto L21
        L5e:
            r9.j()
            goto L21
        L62:
            java.lang.ClassCastException r9 = new java.lang.ClassCastException
            r9.<init>()
            throw r9
        L68:
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            O0.j r1 = (O0.j) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
