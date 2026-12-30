package o1;
/* renamed from: o1.P  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0590P extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public G.InterfaceC0088c0 f5362h;

    /* renamed from: i  reason: collision with root package name */
    public int f5363i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ android.content.Context f5364j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f5365k;

    public C0590P(android.content.Context r1, G.InterfaceC0088c0 r2, v1.d r3) {
            r0 = this;
            r0.f5364j = r1
            r0.f5365k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            o1.P r3 = new o1.P
            android.content.Context r0 = r2.f5364j
            G.c0 r1 = r2.f5365k
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f5363i
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            G.c0 r0 = r6.f5362h
            Y.d.o0(r7)
            goto L4b
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            Y.d.o0(r7)
            p1.w r7 = p1.C0723w.f6075a
            G.c0 r1 = r6.f5365k
            r1.setValue(r7)
            java.util.concurrent.ExecutorService r7 = p1.AbstractC0713m.f6003a
            android.content.Context r7 = r6.f5364j
            D1.i.b(r7)
            android.content.Context r3 = r7.getApplicationContext()
            j1.f r4 = new j1.f
            r5 = 2
            r4.<init>(r3, r5)
            java.util.concurrent.ExecutorService r3 = p1.AbstractC0713m.f6003a
            r3.execute(r4)
            T1.c r3 = M1.D.f1956b
            o1.O r4 = new o1.O
            r5 = 0
            r4.<init>(r7, r5)
            r6.f5362h = r1
            r6.f5363i = r2
            java.lang.Object r7 = M1.AbstractC0157x.w(r3, r4, r6)
            if (r7 != r0) goto L4a
            return r0
        L4a:
            r0 = r1
        L4b:
            p1.A r7 = (p1.AbstractC0691A) r7
            r0.setValue(r7)
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            o1.P r1 = (o1.C0590P) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
