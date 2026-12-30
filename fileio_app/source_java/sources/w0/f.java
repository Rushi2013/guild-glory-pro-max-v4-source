package w0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f implements android.view.ScrollCaptureCallback {

    /* renamed from: a  reason: collision with root package name */
    public final x0.m f7745a;

    /* renamed from: b  reason: collision with root package name */
    public final L0.i f7746b;

    /* renamed from: c  reason: collision with root package name */
    public final w0.k f7747c;

    /* renamed from: d  reason: collision with root package name */
    public final R1.d f7748d;

    /* renamed from: e  reason: collision with root package name */
    public final A0.q f7749e;

    public f(x0.m r1, L0.i r2, R1.d r3, w0.k r4) {
            r0 = this;
            r0.<init>()
            r0.f7745a = r1
            r0.f7746b = r2
            r0.f7747c = r4
            w0.h r1 = w0.h.f7752d
            R1.d r4 = new R1.d
            v1.i r3 = r3.f2784d
            v1.i r1 = r3.o(r1)
            r4.<init>(r1)
            r0.f7748d = r4
            A0.q r1 = new A0.q
            int r2 = r2.a()
            w0.e r3 = new w0.e
            r4 = 0
            r3.<init>(r0, r4)
            r1.<init>(r2, r3)
            r0.f7749e = r1
            return
    }

    public static final java.lang.Object a(w0.f r11, android.view.ScrollCaptureSession r12, L0.i r13, x1.c r14) {
            r11.getClass()
            boolean r0 = r14 instanceof w0.C0966c
            if (r0 == 0) goto L16
            r0 = r14
            w0.c r0 = (w0.C0966c) r0
            int r1 = r0.f7736n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f7736n = r1
            goto L1b
        L16:
            w0.c r0 = new w0.c
            r0.<init>(r11, r14)
        L1b:
            java.lang.Object r14 = r0.f7734l
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f7736n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5a
            if (r2 == r4) goto L44
            if (r2 != r3) goto L3c
            int r11 = r0.f7733k
            int r12 = r0.f7732j
            L0.i r13 = r0.f7731i
            java.lang.Object r1 = r0.f7730h
            android.view.ScrollCaptureSession r1 = A0.n.c(r1)
            w0.f r0 = r0.f7729g
            Y.d.o0(r14)
            goto Lc3
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            int r11 = r0.f7733k
            int r12 = r0.f7732j
            L0.i r13 = r0.f7731i
            java.lang.Object r2 = r0.f7730h
            android.view.ScrollCaptureSession r2 = A0.n.c(r2)
            w0.f r4 = r0.f7729g
            Y.d.o0(r14)
            r5 = r11
            r14 = r12
            r12 = r2
            r11 = r4
            goto La1
        L5a:
            Y.d.o0(r14)
            int r14 = r13.f1913b
            A0.q r2 = r11.f7749e
            r0.f7729g = r11
            r0.f7730h = r12
            r0.f7731i = r13
            r0.f7732j = r14
            int r5 = r13.f1915d
            r0.f7733k = r5
            r0.f7736n = r4
            if (r14 > r5) goto L150
            int r4 = r5 - r14
            int r6 = r2.f270a
            if (r4 > r6) goto L13e
            float r4 = (float) r14
            float r7 = r2.f271b
            int r8 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            r1.m r9 = r1.C0871m.f7018a
            if (r8 < 0) goto L88
            float r8 = (float) r5
            float r10 = (float) r6
            float r10 = r10 + r7
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 > 0) goto L88
            goto L9d
        L88:
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 >= 0) goto L8e
            r4 = r14
            goto L90
        L8e:
            int r4 = r5 - r6
        L90:
            float r4 = (float) r4
            float r4 = r4 - r7
            java.lang.Object r2 = r2.b(r4, r0)
            if (r2 != r1) goto L99
            goto L9a
        L99:
            r2 = r9
        L9a:
            if (r2 != r1) goto L9d
            r9 = r2
        L9d:
            if (r9 != r1) goto La1
            goto L12c
        La1:
            w0.d r2 = w0.C0967d.f7737f
            r0.f7729g = r11
            r0.f7730h = r12
            r0.f7731i = r13
            r0.f7732j = r14
            r0.f7733k = r5
            r0.f7736n = r3
            v1.i r3 = r0.f7892e
            D1.i.b(r3)
            G.X r3 = G.C0089d.E(r3)
            java.lang.Object r0 = r3.v(r2, r0)
            if (r0 != r1) goto Lbf
            goto L12c
        Lbf:
            r0 = r11
            r1 = r12
            r12 = r14
            r11 = r5
        Lc3:
            A0.q r14 = r0.f7749e
            float r2 = r14.f271b
            int r2 = F1.a.a0(r2)
            int r12 = r12 - r2
            int r14 = r14.f270a
            r2 = 0
            int r12 = a.AbstractC0220a.u(r12, r2, r14)
            A0.q r14 = r0.f7749e
            float r3 = r14.f271b
            int r3 = F1.a.a0(r3)
            int r11 = r11 - r3
            int r14 = r14.f270a
            int r11 = a.AbstractC0220a.u(r11, r2, r14)
            int r14 = r13.f1912a
            if (r12 != r11) goto Le9
            L0.i r1 = L0.i.f1911e
            goto L12c
        Le9:
            x0.m r2 = r0.f7745a
            q0.Z r2 = r2.c()
            if (r2 == 0) goto L136
            android.view.Surface r3 = A0.n.e(r1)
            android.graphics.Canvas r3 = r3.lockHardwareCanvas()
            android.graphics.BlendMode r4 = A0.j.c()     // Catch: java.lang.Throwable -> L12d
            r0.J0.c(r3, r4)     // Catch: java.lang.Throwable -> L12d
            android.graphics.Canvas r4 = Z.AbstractC0203d.f3260a     // Catch: java.lang.Throwable -> L12d
            Z.c r4 = new Z.c     // Catch: java.lang.Throwable -> L12d
            r4.<init>()     // Catch: java.lang.Throwable -> L12d
            r4.f3257a = r3     // Catch: java.lang.Throwable -> L12d
            float r5 = (float) r14     // Catch: java.lang.Throwable -> L12d
            float r5 = -r5
            float r6 = (float) r12     // Catch: java.lang.Throwable -> L12d
            float r6 = -r6
            r4.q(r5, r6)     // Catch: java.lang.Throwable -> L12d
            r5 = 0
            r2.A0(r4, r5)     // Catch: java.lang.Throwable -> L12d
            android.view.Surface r1 = A0.n.e(r1)
            r1.unlockCanvasAndPost(r3)
            A0.q r0 = r0.f7749e
            float r0 = r0.f271b
            int r0 = F1.a.a0(r0)
            L0.i r1 = new L0.i
            int r12 = r12 + r0
            int r11 = r11 + r0
            int r13 = r13.f1914c
            r1.<init>(r14, r12, r13, r11)
        L12c:
            return r1
        L12d:
            r11 = move-exception
            android.view.Surface r12 = A0.n.e(r1)
            r12.unlockCanvasAndPost(r3)
            throw r11
        L136:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "Could not find coordinator for semantics node."
            r11.<init>(r12)
            throw r11
        L13e:
            java.lang.String r11 = "Expected range ("
            java.lang.String r12 = ") to be ≤ viewportSize="
            java.lang.String r11 = A.AbstractC0016m.e(r11, r4, r12, r6)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L150:
            r2.getClass()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Expected min="
            r11.<init>(r12)
            r11.append(r14)
            java.lang.String r12 = " ≤ max="
            r11.append(r12)
            r11.append(r5)
            java.lang.String r11 = r11.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
    }

    public final void onScrollCaptureEnd(java.lang.Runnable r5) {
            r4 = this;
            R1.d r0 = r4.f7748d
            M1.g0 r1 = M1.g0.f2009e
            w0.a r2 = new w0.a
            r3 = 0
            r2.<init>(r4, r5, r3)
            r5 = 2
            r3 = 0
            M1.AbstractC0157x.p(r0, r1, r3, r2, r5)
            return
    }

    public final void onScrollCaptureImageRequest(android.view.ScrollCaptureSession r9, android.os.CancellationSignal r10, android.graphics.Rect r11, java.util.function.Consumer r12) {
            r8 = this;
            R1.d r0 = r8.f7748d
            w0.b r7 = new w0.b
            r6 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = 0
            r11 = 0
            r12 = 3
            M1.k0 r9 = M1.AbstractC0157x.p(r0, r9, r11, r7, r12)
            r0.x0 r11 = new r0.x0
            r12 = 10
            r11.<init>(r12, r10)
            r9.p(r11)
            w0.g r11 = new w0.g
            r12 = 0
            r11.<init>(r12, r9)
            r10.setOnCancelListener(r11)
            return
    }

    public final void onScrollCaptureSearch(android.os.CancellationSignal r1, java.util.function.Consumer r2) {
            r0 = this;
            L0.i r1 = r0.f7746b
            android.graphics.Rect r1 = Z.J.y(r1)
            r2.accept(r1)
            return
    }

    public final void onScrollCaptureStart(android.view.ScrollCaptureSession r1, android.os.CancellationSignal r2, java.lang.Runnable r3) {
            r0 = this;
            A0.q r1 = r0.f7749e
            r2 = 0
            r1.f271b = r2
            w0.k r1 = r0.f7747c
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            G.j0 r1 = r1.f7758a
            r1.setValue(r2)
            r3.run()
            return
    }
}
