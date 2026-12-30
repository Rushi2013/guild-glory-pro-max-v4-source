package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f1 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f6789h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ G.z0 f6790i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ android.view.View f6791j;

    public f1(G.z0 r1, android.view.View r2, v1.d r3) {
            r0 = this;
            r0.f6790i = r1
            r0.f6791j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            r0.f1 r3 = new r0.f1
            G.z0 r0 = r2.f6790i
            android.view.View r1 = r2.f6791j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f6789h
            r1.m r2 = r1.C0871m.f7018a
            G.z0 r3 = r8.f6790i
            android.view.View r4 = r8.f6791j
            r5 = 2131034150(0x7f050026, float:1.767881E38)
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L21
            if (r1 != r7) goto L19
            Y.d.o0(r9)     // Catch: java.lang.Throwable -> L17
            goto L39
        L17:
            r9 = move-exception
            goto L43
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L21:
            Y.d.o0(r9)
            r8.f6789h = r7     // Catch: java.lang.Throwable -> L17
            P1.G r9 = r3.f1647r     // Catch: java.lang.Throwable -> L17
            G.u0 r1 = new G.u0     // Catch: java.lang.Throwable -> L17
            r7 = 2
            r1.<init>(r7, r6)     // Catch: java.lang.Throwable -> L17
            java.lang.Object r9 = P1.w.e(r9, r1, r8)     // Catch: java.lang.Throwable -> L17
            if (r9 != r0) goto L35
            goto L36
        L35:
            r9 = r2
        L36:
            if (r9 != r0) goto L39
            return r0
        L39:
            G.r r9 = r0.o1.b(r4)
            if (r9 != r3) goto L42
            r4.setTag(r5, r6)
        L42:
            return r2
        L43:
            G.r r0 = r0.o1.b(r4)
            if (r0 != r3) goto L4c
            r4.setTag(r5, r6)
        L4c:
            throw r9
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            r0.f1 r1 = (r0.f1) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
