package w0;
/* renamed from: w0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0965b extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7724h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ w0.f f7725i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ android.view.ScrollCaptureSession f7726j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ android.graphics.Rect f7727k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ java.util.function.Consumer f7728l;

    public C0965b(w0.f r1, android.view.ScrollCaptureSession r2, android.graphics.Rect r3, java.util.function.Consumer r4, v1.d r5) {
            r0 = this;
            r0.f7725i = r1
            r0.f7726j = r2
            r0.f7727k = r3
            r0.f7728l = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r7, v1.d r8) {
            r6 = this;
            w0.b r7 = new w0.b
            android.view.ScrollCaptureSession r2 = r6.f7726j
            android.graphics.Rect r3 = r6.f7727k
            java.util.function.Consumer r4 = r6.f7728l
            w0.f r1 = r6.f7725i
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f7724h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r8)
            goto L34
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            Y.d.o0(r8)
            android.view.ScrollCaptureSession r8 = r7.f7726j
            L0.i r1 = new L0.i
            android.graphics.Rect r3 = r7.f7727k
            int r4 = r3.left
            int r5 = r3.top
            int r6 = r3.right
            int r3 = r3.bottom
            r1.<init>(r4, r5, r6, r3)
            r7.f7724h = r2
            w0.f r2 = r7.f7725i
            java.lang.Object r8 = w0.f.a(r2, r8, r1, r7)
            if (r8 != r0) goto L34
            return r0
        L34:
            L0.i r8 = (L0.i) r8
            android.graphics.Rect r8 = Z.J.y(r8)
            java.util.function.Consumer r0 = r7.f7728l
            r0.accept(r8)
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w0.b r1 = (w0.C0965b) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
