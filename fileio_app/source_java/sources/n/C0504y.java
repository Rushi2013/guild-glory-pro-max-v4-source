package n;
/* renamed from: n.y  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0504y extends r0.A0 implements W.e {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5131b;

    /* renamed from: c  reason: collision with root package name */
    public final n.C0493m f5132c;

    /* renamed from: d  reason: collision with root package name */
    public final n.C0505z f5133d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f5134e;

    public C0504y(n.C0493m r2, n.C0505z r3) {
            r1 = this;
            r0 = 1
            r1.f5131b = r0
            r0.n r0 = r0.C0834n.f6859k
            r1.<init>(r0)
            r1.f5132c = r2
            r1.f5133d = r3
            return
    }

    public C0504y(n.C0493m r2, n.C0505z r3, n.a0 r4) {
            r1 = this;
            r0 = 0
            r1.f5131b = r0
            r0.n r0 = r0.C0834n.f6859k
            r1.<init>(r0)
            r1.f5132c = r2
            r1.f5133d = r3
            r1.f5134e = r4
            return
    }

    public static boolean k(float r1, android.widget.EdgeEffect r2, android.graphics.Canvas r3) {
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto La
            boolean r1 = r2.draw(r3)
            return r1
        La:
            int r0 = r3.save()
            r3.rotate(r1)
            boolean r1 = r2.draw(r3)
            r3.restoreToCount(r0)
            return r1
    }

    public static boolean l(float r1, long r2, android.widget.EdgeEffect r4, android.graphics.Canvas r5) {
            int r0 = r5.save()
            r5.rotate(r1)
            float r1 = Y.c.d(r2)
            float r2 = Y.c.e(r2)
            r5.translate(r1, r2)
            boolean r1 = r4.draw(r5)
            r5.restoreToCount(r0)
            return r1
    }

    @Override // W.e
    public final void e(q0.C0745F r24) {
            r23 = this;
            r1 = r23
            r0 = r24
            int r2 = r1.f5131b
            switch(r2) {
                case 0: goto L32d;
                default: goto L9;
            }
        L9:
            b0.b r2 = r0.f6130d
            long r3 = r2.g()
            n.m r5 = r1.f5132c
            r5.l(r3)
            long r3 = r2.g()
            boolean r3 = Y.i.e(r3)
            if (r3 == 0) goto L23
            r24.a()
            goto L32c
        L23:
            G.j0 r3 = r5.f5060f
            r3.getValue()
            float r3 = n.AbstractC0500u.f5121a
            float r3 = r0.H(r3)
            F0.n r4 = r2.f3754e
            Z.p r4 = r4.h()
            android.graphics.Canvas r4 = Z.AbstractC0203d.a(r4)
            n.z r6 = r1.f5133d
            android.widget.EdgeEffect r7 = r6.f5138d
            boolean r7 = n.C0505z.f(r7)
            if (r7 != 0) goto L5d
            android.widget.EdgeEffect r7 = r6.f5142h
            boolean r7 = n.C0505z.g(r7)
            if (r7 != 0) goto L5d
            android.widget.EdgeEffect r7 = r6.f5139e
            boolean r7 = n.C0505z.f(r7)
            if (r7 != 0) goto L5d
            android.widget.EdgeEffect r7 = r6.f5143i
            boolean r7 = n.C0505z.g(r7)
            if (r7 == 0) goto L5b
            goto L5d
        L5b:
            r7 = 0
            goto L5e
        L5d:
            r7 = 1
        L5e:
            android.widget.EdgeEffect r10 = r6.f5140f
            boolean r10 = n.C0505z.f(r10)
            if (r10 != 0) goto L81
            android.widget.EdgeEffect r10 = r6.f5144j
            boolean r10 = n.C0505z.g(r10)
            if (r10 != 0) goto L81
            android.widget.EdgeEffect r10 = r6.f5141g
            boolean r10 = n.C0505z.f(r10)
            if (r10 != 0) goto L81
            android.widget.EdgeEffect r10 = r6.f5145k
            boolean r10 = n.C0505z.g(r10)
            if (r10 == 0) goto L7f
            goto L81
        L7f:
            r10 = 0
            goto L82
        L81:
            r10 = 1
        L82:
            if (r7 == 0) goto L96
            if (r10 == 0) goto L96
            android.graphics.RenderNode r11 = r23.m()
            int r12 = r4.getWidth()
            int r13 = r4.getHeight()
            c0.AbstractC0293f.j(r11, r12, r13)
            goto Lc7
        L96:
            if (r7 == 0) goto Laf
            android.graphics.RenderNode r11 = r23.m()
            int r12 = r4.getWidth()
            int r13 = F1.a.a0(r3)
            int r13 = r13 * 2
            int r13 = r13 + r12
            int r12 = r4.getHeight()
            c0.AbstractC0293f.j(r11, r13, r12)
            goto Lc7
        Laf:
            if (r10 == 0) goto L329
            android.graphics.RenderNode r11 = r23.m()
            int r12 = r4.getWidth()
            int r13 = r4.getHeight()
            int r14 = F1.a.a0(r3)
            int r14 = r14 * 2
            int r14 = r14 + r13
            c0.AbstractC0293f.j(r11, r12, r14)
        Lc7:
            android.graphics.RenderNode r11 = r23.m()
            android.graphics.RecordingCanvas r11 = c0.AbstractC0293f.d(r11)
            android.widget.EdgeEffect r12 = r6.f5144j
            boolean r12 = n.C0505z.g(r12)
            r13 = 1119092736(0x42b40000, float:90.0)
            if (r12 == 0) goto Le9
            android.widget.EdgeEffect r12 = r6.f5144j
            if (r12 != 0) goto Le3
            android.widget.EdgeEffect r12 = r6.a()
            r6.f5144j = r12
        Le3:
            k(r13, r12, r11)
            r12.finish()
        Le9:
            android.widget.EdgeEffect r12 = r6.f5140f
            boolean r12 = n.C0505z.f(r12)
            n.n r14 = n.C0494n.f5067a
            r15 = 1132920832(0x43870000, float:270.0)
            r13 = 31
            if (r12 == 0) goto L13a
            android.widget.EdgeEffect r12 = r6.c()
            boolean r17 = k(r15, r12, r11)
            android.widget.EdgeEffect r15 = r6.f5140f
            boolean r15 = n.C0505z.g(r15)
            if (r15 == 0) goto L137
            long r18 = r5.d()
            float r15 = Y.c.e(r18)
            android.widget.EdgeEffect r9 = r6.f5144j
            if (r9 != 0) goto L119
            android.widget.EdgeEffect r9 = r6.a()
            r6.f5144j = r9
        L119:
            int r8 = android.os.Build.VERSION.SDK_INT
            if (r8 < r13) goto L125
            float r12 = r14.b(r12)
            r20 = r3
        L123:
            r13 = 1
            goto L129
        L125:
            r20 = r3
            r12 = 0
            goto L123
        L129:
            float r3 = (float) r13
            float r3 = r3 - r15
            r13 = 31
            if (r8 < r13) goto L133
            r14.c(r9, r12, r3)
            goto L13e
        L133:
            r9.onPull(r12, r3)
            goto L13e
        L137:
            r20 = r3
            goto L13e
        L13a:
            r20 = r3
            r17 = 0
        L13e:
            android.widget.EdgeEffect r3 = r6.f5142h
            boolean r3 = n.C0505z.g(r3)
            r8 = 1127481344(0x43340000, float:180.0)
            if (r3 == 0) goto L158
            android.widget.EdgeEffect r3 = r6.f5142h
            if (r3 != 0) goto L152
            android.widget.EdgeEffect r3 = r6.a()
            r6.f5142h = r3
        L152:
            k(r8, r3, r11)
            r3.finish()
        L158:
            android.widget.EdgeEffect r3 = r6.f5138d
            boolean r3 = n.C0505z.f(r3)
            if (r3 == 0) goto L1a2
            android.widget.EdgeEffect r3 = r6.e()
            r9 = 0
            boolean r12 = k(r9, r3, r11)
            if (r12 != 0) goto L170
            if (r17 == 0) goto L16e
            goto L170
        L16e:
            r13 = 0
            goto L171
        L170:
            r13 = 1
        L171:
            android.widget.EdgeEffect r9 = r6.f5138d
            boolean r9 = n.C0505z.g(r9)
            if (r9 == 0) goto L1a0
            long r21 = r5.d()
            float r9 = Y.c.d(r21)
            android.widget.EdgeEffect r12 = r6.f5142h
            if (r12 != 0) goto L18b
            android.widget.EdgeEffect r12 = r6.a()
            r6.f5142h = r12
        L18b:
            int r15 = android.os.Build.VERSION.SDK_INT
            r8 = 31
            if (r15 < r8) goto L196
            float r3 = r14.b(r3)
            goto L197
        L196:
            r3 = 0
        L197:
            if (r15 < r8) goto L19d
            r14.c(r12, r3, r9)
            goto L1a0
        L19d:
            r12.onPull(r3, r9)
        L1a0:
            r17 = r13
        L1a2:
            android.widget.EdgeEffect r3 = r6.f5145k
            boolean r3 = n.C0505z.g(r3)
            if (r3 == 0) goto L1bc
            android.widget.EdgeEffect r3 = r6.f5145k
            if (r3 != 0) goto L1b4
            android.widget.EdgeEffect r3 = r6.a()
            r6.f5145k = r3
        L1b4:
            r8 = 1132920832(0x43870000, float:270.0)
            k(r8, r3, r11)
            r3.finish()
        L1bc:
            android.widget.EdgeEffect r3 = r6.f5141g
            boolean r3 = n.C0505z.f(r3)
            if (r3 == 0) goto L207
            android.widget.EdgeEffect r3 = r6.d()
            r8 = 1119092736(0x42b40000, float:90.0)
            boolean r8 = k(r8, r3, r11)
            if (r8 != 0) goto L1d5
            if (r17 == 0) goto L1d3
            goto L1d5
        L1d3:
            r13 = 0
            goto L1d6
        L1d5:
            r13 = 1
        L1d6:
            android.widget.EdgeEffect r8 = r6.f5141g
            boolean r8 = n.C0505z.g(r8)
            if (r8 == 0) goto L205
            long r8 = r5.d()
            float r8 = Y.c.e(r8)
            android.widget.EdgeEffect r9 = r6.f5145k
            if (r9 != 0) goto L1f0
            android.widget.EdgeEffect r9 = r6.a()
            r6.f5145k = r9
        L1f0:
            int r12 = android.os.Build.VERSION.SDK_INT
            r15 = 31
            if (r12 < r15) goto L1fb
            float r3 = r14.b(r3)
            goto L1fc
        L1fb:
            r3 = 0
        L1fc:
            if (r12 < r15) goto L202
            r14.c(r9, r3, r8)
            goto L205
        L202:
            r9.onPull(r3, r8)
        L205:
            r17 = r13
        L207:
            android.widget.EdgeEffect r3 = r6.f5143i
            boolean r3 = n.C0505z.g(r3)
            if (r3 == 0) goto L221
            android.widget.EdgeEffect r3 = r6.f5143i
            if (r3 != 0) goto L219
            android.widget.EdgeEffect r3 = r6.a()
            r6.f5143i = r3
        L219:
            r9 = 0
            k(r9, r3, r11)
            r3.finish()
            goto L222
        L221:
            r9 = 0
        L222:
            android.widget.EdgeEffect r3 = r6.f5139e
            boolean r3 = n.C0505z.f(r3)
            if (r3 == 0) goto L273
            android.widget.EdgeEffect r3 = r6.b()
            r8 = 1127481344(0x43340000, float:180.0)
            boolean r8 = k(r8, r3, r11)
            if (r8 != 0) goto L23c
            if (r17 == 0) goto L239
            goto L23c
        L239:
            r16 = 0
            goto L23e
        L23c:
            r16 = 1
        L23e:
            android.widget.EdgeEffect r8 = r6.f5139e
            boolean r8 = n.C0505z.g(r8)
            if (r8 == 0) goto L271
            long r12 = r5.d()
            float r8 = Y.c.d(r12)
            android.widget.EdgeEffect r12 = r6.f5143i
            if (r12 != 0) goto L258
            android.widget.EdgeEffect r12 = r6.a()
            r6.f5143i = r12
        L258:
            int r6 = android.os.Build.VERSION.SDK_INT
            r13 = 31
            if (r6 < r13) goto L264
            float r3 = r14.b(r3)
        L262:
            r15 = 1
            goto L266
        L264:
            r3 = r9
            goto L262
        L266:
            float r15 = (float) r15
            float r15 = r15 - r8
            if (r6 < r13) goto L26e
            r14.c(r12, r3, r15)
            goto L271
        L26e:
            r12.onPull(r3, r15)
        L271:
            r17 = r16
        L273:
            if (r17 == 0) goto L278
            r5.g()
        L278:
            if (r10 == 0) goto L27c
            r3 = r9
            goto L27e
        L27c:
            r3 = r20
        L27e:
            if (r7 == 0) goto L281
            goto L283
        L281:
            r9 = r20
        L283:
            L0.k r5 = r24.getLayoutDirection()
            Z.c r6 = new Z.c
            r6.<init>()
            r6.f3257a = r11
            long r7 = r2.g()
            F0.n r10 = r2.f3754e
            L0.b r10 = r10.j()
            F0.n r11 = r2.f3754e
            L0.k r11 = r11.n()
            F0.n r12 = r2.f3754e
            Z.p r12 = r12.h()
            F0.n r13 = r2.f3754e
            long r13 = r13.p()
            F0.n r15 = r2.f3754e
            java.lang.Object r1 = r15.f1268a
            c0.b r1 = (c0.C0289b) r1
            r15.x(r0)
            r15.z(r5)
            r15.w(r6)
            r15.A(r7)
            r5 = 0
            r15.f1268a = r5
            r6.h()
            F0.n r5 = r2.f3754e     // Catch: java.lang.Throwable -> L305
            java.lang.Object r5 = r5.f1269b     // Catch: java.lang.Throwable -> L305
            A.Z r5 = (A.Z) r5     // Catch: java.lang.Throwable -> L305
            r5.C(r3, r9)     // Catch: java.lang.Throwable -> L305
            r24.a()     // Catch: java.lang.Throwable -> L307
            F0.n r0 = r2.f3754e     // Catch: java.lang.Throwable -> L305
            java.lang.Object r0 = r0.f1269b     // Catch: java.lang.Throwable -> L305
            A.Z r0 = (A.Z) r0     // Catch: java.lang.Throwable -> L305
            float r3 = -r3
            float r5 = -r9
            r0.C(r3, r5)     // Catch: java.lang.Throwable -> L305
            r6.b()
            F0.n r0 = r2.f3754e
            r0.x(r10)
            r0.z(r11)
            r0.w(r12)
            r0.A(r13)
            r0.f1268a = r1
            android.graphics.RenderNode r0 = r23.m()
            c0.AbstractC0293f.g(r0)
            int r0 = r4.save()
            r4.translate(r3, r5)
            android.graphics.RenderNode r1 = r23.m()
            c0.AbstractC0293f.f(r4, r1)
            r4.restoreToCount(r0)
            goto L32c
        L305:
            r0 = move-exception
            goto L315
        L307:
            r0 = move-exception
            r4 = r0
            F0.n r0 = r2.f3754e     // Catch: java.lang.Throwable -> L305
            java.lang.Object r0 = r0.f1269b     // Catch: java.lang.Throwable -> L305
            A.Z r0 = (A.Z) r0     // Catch: java.lang.Throwable -> L305
            float r3 = -r3
            float r5 = -r9
            r0.C(r3, r5)     // Catch: java.lang.Throwable -> L305
            throw r4     // Catch: java.lang.Throwable -> L305
        L315:
            r6.b()
            F0.n r2 = r2.f3754e
            r2.x(r10)
            r2.z(r11)
            r2.w(r12)
            r2.A(r13)
            r2.f1268a = r1
            throw r0
        L329:
            r24.a()
        L32c:
            return
        L32d:
            b0.b r1 = r0.f6130d
            long r2 = r1.g()
            r4 = r23
            n.m r5 = r4.f5132c
            r5.l(r2)
            long r2 = r1.g()
            boolean r2 = Y.i.e(r2)
            if (r2 == 0) goto L349
            r24.a()
            goto L42c
        L349:
            r24.a()
            G.j0 r2 = r5.f5060f
            r2.getValue()
            F0.n r2 = r1.f3754e
            Z.p r2 = r2.h()
            android.graphics.Canvas r2 = Z.AbstractC0203d.a(r2)
            n.z r3 = r4.f5133d
            android.widget.EdgeEffect r6 = r3.f5140f
            boolean r6 = n.C0505z.f(r6)
            java.lang.Object r7 = r4.f5134e
            n.a0 r7 = (n.a0) r7
            r.H r7 = r7.f5010b
            r8 = 0
            if (r6 == 0) goto L390
            android.widget.EdgeEffect r6 = r3.c()
            long r9 = r1.g()
            float r9 = Y.i.b(r9)
            float r9 = -r9
            L0.k r10 = r24.getLayoutDirection()
            float r10 = r7.b(r10)
            float r10 = r0.H(r10)
            long r9 = Y.d.z(r9, r10)
            r11 = 1132920832(0x43870000, float:270.0)
            boolean r6 = l(r11, r9, r6, r2)
            goto L391
        L390:
            r6 = r8
        L391:
            android.widget.EdgeEffect r9 = r3.f5138d
            boolean r9 = n.C0505z.f(r9)
            r10 = 0
            r11 = 1
            if (r9 == 0) goto L3b7
            android.widget.EdgeEffect r9 = r3.e()
            float r12 = r7.d()
            float r12 = r0.H(r12)
            long r12 = Y.d.z(r10, r12)
            boolean r9 = l(r10, r12, r9, r2)
            if (r9 != 0) goto L3b6
            if (r6 == 0) goto L3b4
            goto L3b6
        L3b4:
            r6 = r8
            goto L3b7
        L3b6:
            r6 = r11
        L3b7:
            android.widget.EdgeEffect r9 = r3.f5141g
            boolean r9 = n.C0505z.f(r9)
            if (r9 == 0) goto L3f0
            android.widget.EdgeEffect r9 = r3.d()
            long r12 = r1.g()
            float r12 = Y.i.d(r12)
            int r12 = F1.a.a0(r12)
            L0.k r13 = r24.getLayoutDirection()
            float r13 = r7.c(r13)
            float r12 = (float) r12
            float r12 = -r12
            float r13 = r0.H(r13)
            float r13 = r13 + r12
            long r12 = Y.d.z(r10, r13)
            r10 = 1119092736(0x42b40000, float:90.0)
            boolean r9 = l(r10, r12, r9, r2)
            if (r9 != 0) goto L3ef
            if (r6 == 0) goto L3ed
            goto L3ef
        L3ed:
            r6 = r8
            goto L3f0
        L3ef:
            r6 = r11
        L3f0:
            android.widget.EdgeEffect r9 = r3.f5139e
            boolean r9 = n.C0505z.f(r9)
            if (r9 == 0) goto L427
            android.widget.EdgeEffect r3 = r3.b()
            float r7 = r7.a()
            float r0 = r0.H(r7)
            long r9 = r1.g()
            float r7 = Y.i.d(r9)
            float r7 = -r7
            long r9 = r1.g()
            float r1 = Y.i.b(r9)
            float r1 = -r1
            float r1 = r1 + r0
            long r0 = Y.d.z(r7, r1)
            r7 = 1127481344(0x43340000, float:180.0)
            boolean r0 = l(r7, r0, r3, r2)
            if (r0 != 0) goto L425
            if (r6 == 0) goto L426
        L425:
            r8 = r11
        L426:
            r6 = r8
        L427:
            if (r6 == 0) goto L42c
            r5.g()
        L42c:
            return
    }

    public android.graphics.RenderNode m() {
            r1 = this;
            java.lang.Object r0 = r1.f5134e
            android.graphics.RenderNode r0 = (android.graphics.RenderNode) r0
            if (r0 != 0) goto Lc
            android.graphics.RenderNode r0 = c0.AbstractC0293f.e()
            r1.f5134e = r0
        Lc:
            return r0
    }
}
