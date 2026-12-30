package p;
/* renamed from: p.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0649i extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5767h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5768i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.Y0 f5769j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ p.C0653k f5770k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ p.InterfaceC0639d f5771l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ M1.U f5772m;

    public C0649i(p.Y0 r1, p.C0653k r2, p.InterfaceC0639d r3, M1.U r4, v1.d r5) {
            r0 = this;
            r0.f5769j = r1
            r0.f5770k = r2
            r0.f5771l = r3
            r0.f5772m = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            p.i r6 = new p.i
            p.d r3 = r7.f5771l
            M1.U r4 = r7.f5772m
            p.Y0 r1 = r7.f5769j
            p.k r2 = r7.f5770k
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f5768i = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f5767h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r9)
            goto L40
        Ld:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L15:
            Y.d.o0(r9)
            java.lang.Object r9 = r8.f5768i
            p.r0 r9 = (p.C0667r0) r9
            p.d r1 = r8.f5771l
            p.k r3 = r8.f5770k
            float r4 = p.C0653k.w0(r3, r1)
            p.Y0 r5 = r8.f5769j
            r5.f5724e = r4
            P.h r4 = new P.h
            M1.U r6 = r8.f5772m
            r7 = 8
            r4.<init>(r3, r6, r9, r7)
            n.o r9 = new n.o
            r6 = 1
            r9.<init>(r3, r5, r1, r6)
            r8.f5767h = r2
            java.lang.Object r9 = r5.a(r4, r9, r8)
            if (r9 != r0) goto L40
            return r0
        L40:
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.r0 r1 = (p.C0667r0) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.i r1 = (p.C0649i) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
