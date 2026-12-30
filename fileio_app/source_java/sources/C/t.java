package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class t implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f405d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f406e;

    public /* synthetic */ t(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f405d = r1
            r0.f406e = r2
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r27 = this;
            r1 = r27
            r2 = 0
            r3 = 2
            r4 = 0
            r5 = 1
            int r6 = r1.f405d
            switch(r6) {
                case 0: goto L408;
                case 1: goto L36a;
                case 2: goto L17a;
                case 3: goto L166;
                case 4: goto L140;
                case 5: goto L12d;
                case 6: goto L125;
                case 7: goto L5c;
                case 8: goto L54;
                case 9: goto L35;
                default: goto Lb;
            }
        Lb:
            java.lang.Object r0 = r1.f406e
            r0.I r0 = (r0.I) r0
            java.lang.String r2 = "measureAndLayout"
            android.os.Trace.beginSection(r2)
            r0.w r2 = r0.f6615d     // Catch: java.lang.Throwable -> L30
            r2.t(r5)     // Catch: java.lang.Throwable -> L30
            android.os.Trace.endSection()
            java.lang.String r2 = "checkForSemanticsChanges"
            android.os.Trace.beginSection(r2)
            r0.f()     // Catch: java.lang.Throwable -> L2a
            android.os.Trace.endSection()
            r0.f6611J = r4
            return
        L2a:
            r0 = move-exception
            r2 = r0
            android.os.Trace.endSection()
            throw r2
        L30:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        L35:
            java.lang.Object r0 = r1.f406e
            r0.w r0 = (r0.C0851w) r0
            r0.f6985v0 = r4
            android.view.MotionEvent r2 = r0.f6974p0
            D1.i.b(r2)
            int r3 = r2.getActionMasked()
            r4 = 10
            if (r3 != r4) goto L4c
            r0.G(r2)
            return
        L4c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "The ACTION_HOVER_EXIT event was not cleared."
            r0.<init>(r2)
            throw r0
        L54:
            java.lang.Object r0 = r1.f406e
            p1.u r0 = (p1.C0721u) r0
            r0.c()
            return
        L5c:
            java.lang.Object r0 = r1.f406e
            r2 = r0
            c1.q r2 = (c1.q) r2
            java.lang.String r0 = "fetchFonts result is not OK. ("
            java.lang.Object r4 = r2.f3933g
            monitor-enter(r4)
            Y.h r5 = r2.f3937k     // Catch: java.lang.Throwable -> L6d
            if (r5 != 0) goto L70
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6d
            goto L120
        L6d:
            r0 = move-exception
            goto L123
        L70:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6d
            W0.d r4 = r2.b()     // Catch: java.lang.Throwable -> L81
            int r5 = r4.f3038e     // Catch: java.lang.Throwable -> L81
            if (r5 != r3) goto L84
            java.lang.Object r3 = r2.f3933g     // Catch: java.lang.Throwable -> L81
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L81
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7e
            goto L84
        L7e:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7e
            throw r0     // Catch: java.lang.Throwable -> L81
        L81:
            r0 = move-exception
            goto L10f
        L84:
            if (r5 != 0) goto Lf8
            java.lang.String r0 = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"
            int r3 = V0.c.f3006a     // Catch: java.lang.Throwable -> Leb
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> Leb
            E0.a r0 = r2.f3932f     // Catch: java.lang.Throwable -> Leb
            android.content.Context r3 = r2.f3930d     // Catch: java.lang.Throwable -> Leb
            r0.getClass()     // Catch: java.lang.Throwable -> Leb
            W0.d[] r0 = new W0.d[]{r4}     // Catch: java.lang.Throwable -> Leb
            i0.c r5 = T0.c.f2894a     // Catch: java.lang.Throwable -> Leb
            java.lang.String r5 = "TypefaceCompat.createFromFontInfo"
            Y.d.M(r5)     // Catch: java.lang.Throwable -> Leb
            i0.c r5 = T0.c.f2894a     // Catch: java.lang.Throwable -> Led
            android.graphics.Typeface r0 = r5.m(r3, r0)     // Catch: java.lang.Throwable -> Led
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Leb
            android.content.Context r3 = r2.f3930d     // Catch: java.lang.Throwable -> Leb
            android.net.Uri r4 = r4.f3034a     // Catch: java.lang.Throwable -> Leb
            java.nio.MappedByteBuffer r3 = F1.a.S(r3, r4)     // Catch: java.lang.Throwable -> Leb
            if (r3 == 0) goto Le3
            if (r0 == 0) goto Le3
            java.lang.String r4 = "EmojiCompat.MetadataRepo.create"
            android.os.Trace.beginSection(r4)     // Catch: java.lang.Throwable -> Ldc
            c1.t r4 = new c1.t     // Catch: java.lang.Throwable -> Ldc
            d1.b r3 = Y.f.w(r3)     // Catch: java.lang.Throwable -> Ldc
            r4.<init>(r0, r3)     // Catch: java.lang.Throwable -> Ldc
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Leb
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L81
            java.lang.Object r3 = r2.f3933g     // Catch: java.lang.Throwable -> L81
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L81
            Y.h r0 = r2.f3937k     // Catch: java.lang.Throwable -> Ld3
            if (r0 == 0) goto Ld5
            r0.B(r4)     // Catch: java.lang.Throwable -> Ld3
            goto Ld5
        Ld3:
            r0 = move-exception
            goto Lda
        Ld5:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld3
            r2.a()     // Catch: java.lang.Throwable -> L81
            goto L120
        Lda:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld3
            throw r0     // Catch: java.lang.Throwable -> L81
        Ldc:
            r0 = move-exception
            int r3 = V0.c.f3006a     // Catch: java.lang.Throwable -> Leb
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Leb
            throw r0     // Catch: java.lang.Throwable -> Leb
        Le3:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> Leb
            java.lang.String r3 = "Unable to open file."
            r0.<init>(r3)     // Catch: java.lang.Throwable -> Leb
            throw r0     // Catch: java.lang.Throwable -> Leb
        Leb:
            r0 = move-exception
            goto Lf2
        Led:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Leb
            throw r0     // Catch: java.lang.Throwable -> Leb
        Lf2:
            int r3 = V0.c.f3006a     // Catch: java.lang.Throwable -> L81
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L81
            throw r0     // Catch: java.lang.Throwable -> L81
        Lf8:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L81
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L81
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L81
            r4.append(r5)     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = ")"
            r4.append(r0)     // Catch: java.lang.Throwable -> L81
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L81
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L81
            throw r3     // Catch: java.lang.Throwable -> L81
        L10f:
            java.lang.Object r3 = r2.f3933g
            monitor-enter(r3)
            Y.h r4 = r2.f3937k     // Catch: java.lang.Throwable -> L11a
            if (r4 == 0) goto L11c
            r4.A(r0)     // Catch: java.lang.Throwable -> L11a
            goto L11c
        L11a:
            r0 = move-exception
            goto L121
        L11c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L11a
            r2.a()
        L120:
            return
        L121:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L11a
            throw r0
        L123:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6d
            throw r0
        L125:
            java.lang.Object r0 = r1.f406e
            O0.y r0 = (O0.y) r0
            O0.y.a(r0)
            return
        L12d:
            java.lang.String r0 = "this$0"
            java.lang.Object r3 = r1.f406e
            b.k r3 = (b.k) r3
            D1.i.e(r3, r0)
            java.lang.Runnable r0 = r3.f3725e
            if (r0 == 0) goto L13f
            r0.run()
            r3.f3725e = r2
        L13f:
            return
        L140:
            java.lang.Object r0 = r1.f406e
            androidx.lifecycle.B r0 = (androidx.lifecycle.B) r0
            java.lang.String r2 = "this$0"
            D1.i.e(r0, r2)
            int r2 = r0.f3607e
            androidx.lifecycle.w r3 = r0.f3611i
            if (r2 != 0) goto L156
            r0.f3608f = r5
            androidx.lifecycle.n r2 = androidx.lifecycle.EnumC0254n.ON_PAUSE
            r3.e(r2)
        L156:
            int r2 = r0.f3606d
            if (r2 != 0) goto L165
            boolean r2 = r0.f3608f
            if (r2 == 0) goto L165
            androidx.lifecycle.n r2 = androidx.lifecycle.EnumC0254n.ON_STOP
            r3.e(r2)
            r0.f3609g = r5
        L165:
            return
        L166:
            java.lang.Object r0 = r1.f406e
            android.view.View r0 = (android.view.View) r0
            android.content.Context r2 = r0.getContext()
            java.lang.String r3 = "input_method"
            java.lang.Object r2 = r2.getSystemService(r3)
            android.view.inputmethod.InputMethodManager r2 = (android.view.inputmethod.InputMethodManager) r2
            r2.showSoftInput(r0, r4)
            return
        L17a:
            java.lang.Object r6 = r1.f406e
            U.d r6 = (U.d) r6
            boolean r7 = r6.g()
            if (r7 != 0) goto L186
            goto L369
        L186:
            r0.w r7 = r6.f2958d
            r7.t(r5)
            x0.n r8 = r7.getSemanticsOwner()
            x0.m r8 = r8.a()
            r0.Q0 r9 = r6.f2972r
            r6.k(r8, r9)
            x0.n r8 = r7.getSemanticsOwner()
            x0.m r8 = r8.a()
            r0.Q0 r9 = r6.f2972r
            r6.i(r8, r9)
            j.r r8 = r6.f()
            int[] r9 = r8.f4296b
            long[] r10 = r8.f4295a
            int r11 = r10.length
            int r11 = r11 - r3
            j.r r12 = r6.f2971q
            r13 = 128(0x80, double:6.3E-322)
            r15 = 255(0xff, double:1.26E-321)
            r4 = 8
            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r19 = 7
            if (r11 < 0) goto L2ee
            r20 = r6
            r3 = 0
        L1c3:
            r5 = r10[r3]
            long r0 = ~r5
            long r0 = r0 << r19
            long r0 = r0 & r5
            long r0 = r0 & r17
            int r0 = (r0 > r17 ? 1 : (r0 == r17 ? 0 : -1))
            if (r0 == 0) goto L2d3
            int r0 = r3 - r11
            int r0 = ~r0
            int r0 = r0 >>> 31
            int r0 = 8 - r0
            r1 = 0
        L1d7:
            if (r1 >= r0) goto L2c9
            long r22 = r5 & r15
            int r22 = (r22 > r13 ? 1 : (r22 == r13 ? 0 : -1))
            if (r22 >= 0) goto L2b3
            r21 = 3
            int r22 = r3 << 3
            int r22 = r22 + r1
            r13 = r9[r22]
            java.lang.Object r14 = r12.e(r13)
            r0.Q0 r14 = (r0.Q0) r14
            java.lang.Object r13 = r8.e(r13)
            r0.R0 r13 = (r0.R0) r13
            if (r13 == 0) goto L1f8
            x0.m r13 = r13.f6679a
            goto L1f9
        L1f8:
            r13 = r2
        L1f9:
            if (r13 == 0) goto L2ac
            x0.i r15 = r13.f7834d
            int r13 = r13.f7837g
            java.util.LinkedHashMap r4 = r15.f7825d
            if (r14 != 0) goto L244
            java.util.Iterator r14 = r15.iterator()
        L207:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L23d
            java.lang.Object r15 = r14.next()
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15
            java.lang.Object r15 = r15.getKey()
            x0.s r2 = x0.p.f7879u
            boolean r15 = D1.i.a(r15, r2)
            if (r15 == 0) goto L23b
            java.lang.Object r2 = r4.get(r2)
            if (r2 != 0) goto L226
            r2 = 0
        L226:
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L231
            java.lang.Object r2 = s1.l.Q(r2)
            z0.f r2 = (z0.C1011f) r2
            goto L232
        L231:
            r2 = 0
        L232:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r15 = r20
            r15.j(r2, r13)
        L23b:
            r2 = 0
            goto L207
        L23d:
            r26 = r8
            r2 = r20
        L241:
            r20 = r9
            goto L2a9
        L244:
            r2 = r20
            java.util.Iterator r15 = r15.iterator()
        L24a:
            boolean r20 = r15.hasNext()
            if (r20 == 0) goto L2a6
            java.lang.Object r20 = r15.next()
            java.util.Map$Entry r20 = (java.util.Map.Entry) r20
            java.lang.Object r20 = r20.getKey()
            r26 = r8
            r8 = r20
            x0.s r8 = (x0.s) r8
            r20 = r9
            x0.s r9 = x0.p.f7879u
            boolean r8 = D1.i.a(r8, r9)
            if (r8 == 0) goto L2a1
            x0.i r8 = r14.f6677a
            java.util.LinkedHashMap r8 = r8.f7825d
            java.lang.Object r8 = r8.get(r9)
            if (r8 != 0) goto L275
            r8 = 0
        L275:
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L280
            java.lang.Object r8 = s1.l.Q(r8)
            z0.f r8 = (z0.C1011f) r8
            goto L281
        L280:
            r8 = 0
        L281:
            java.lang.Object r9 = r4.get(r9)
            if (r9 != 0) goto L288
            r9 = 0
        L288:
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L293
            java.lang.Object r9 = s1.l.Q(r9)
            z0.f r9 = (z0.C1011f) r9
            goto L294
        L293:
            r9 = 0
        L294:
            boolean r8 = D1.i.a(r8, r9)
            if (r8 != 0) goto L2a1
            java.lang.String r8 = java.lang.String.valueOf(r9)
            r2.j(r8, r13)
        L2a1:
            r9 = r20
            r8 = r26
            goto L24a
        L2a6:
            r26 = r8
            goto L241
        L2a9:
            r4 = 8
            goto L2b9
        L2ac:
            java.lang.String r0 = "no value for specified key"
            Y.h.J(r0)
            r0 = 0
            throw r0
        L2b3:
            r26 = r8
            r2 = r20
            r20 = r9
        L2b9:
            long r5 = r5 >> r4
            r8 = 1
            int r1 = r1 + r8
            r9 = r20
            r8 = r26
            r13 = 128(0x80, double:6.3E-322)
            r15 = 255(0xff, double:1.26E-321)
            r20 = r2
            r2 = 0
            goto L1d7
        L2c9:
            r26 = r8
            r2 = r20
            r8 = 1
            r20 = r9
            if (r0 != r4) goto L2ef
            goto L2da
        L2d3:
            r26 = r8
            r2 = r20
            r8 = 1
            r20 = r9
        L2da:
            if (r3 == r11) goto L2ef
            int r3 = r3 + r8
            r1 = r27
            r9 = r20
            r8 = r26
            r4 = 8
            r13 = 128(0x80, double:6.3E-322)
            r15 = 255(0xff, double:1.26E-321)
            r20 = r2
            r2 = 0
            goto L1c3
        L2ee:
            r2 = r6
        L2ef:
            r12.a()
            j.r r0 = r2.f()
            int[] r1 = r0.f4296b
            java.lang.Object[] r3 = r0.f4297c
            long[] r0 = r0.f4295a
            int r4 = r0.length
            r5 = 2
            int r4 = r4 - r5
            if (r4 < 0) goto L353
            r5 = 0
        L302:
            r8 = r0[r5]
            long r10 = ~r8
            long r10 = r10 << r19
            long r10 = r10 & r8
            long r10 = r10 & r17
            int r6 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r6 == 0) goto L34a
            int r6 = r5 - r4
            int r6 = ~r6
            int r6 = r6 >>> 31
            r10 = 8
            int r6 = 8 - r6
            r10 = 0
        L318:
            if (r10 >= r6) goto L342
            r13 = 255(0xff, double:1.26E-321)
            long r24 = r8 & r13
            r22 = 128(0x80, double:6.3E-322)
            int r11 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r11 >= 0) goto L33c
            r11 = 3
            int r15 = r5 << 3
            int r15 = r15 + r10
            r11 = r1[r15]
            r15 = r3[r15]
            r0.R0 r15 = (r0.R0) r15
            r0.Q0 r13 = new r0.Q0
            x0.m r14 = r15.f6679a
            j.r r15 = r2.f()
            r13.<init>(r14, r15)
            r12.h(r11, r13)
        L33c:
            r11 = 8
            long r8 = r8 >> r11
            r13 = 1
            int r10 = r10 + r13
            goto L318
        L342:
            r11 = 8
            r13 = 1
            r22 = 128(0x80, double:6.3E-322)
            if (r6 != r11) goto L353
            goto L34f
        L34a:
            r11 = 8
            r13 = 1
            r22 = 128(0x80, double:6.3E-322)
        L34f:
            if (r5 == r4) goto L353
            int r5 = r5 + r13
            goto L302
        L353:
            r0.Q0 r0 = new r0.Q0
            x0.n r1 = r7.getSemanticsOwner()
            x0.m r1 = r1.a()
            j.r r3 = r2.f()
            r0.<init>(r1, r3)
            r2.f2972r = r0
            r8 = 0
            r2.f2973s = r8
        L369:
            return
        L36a:
            r8 = r4
            java.lang.Object r0 = r1.f406e
            F0.B r0 = (F0.B) r0
            r2 = 0
            r0.f1215n = r2
            I.d r3 = r0.f1214m
            int r4 = r3.f1755f
            if (r4 <= 0) goto L3b4
            java.lang.Object[] r5 = r3.f1753d
            r6 = r2
            r7 = r8
        L37c:
            r9 = r5[r7]
            F0.A r9 = (F0.A) r9
            int r10 = r9.ordinal()
            if (r10 == 0) goto L3ab
            r11 = 1
            if (r10 == r11) goto L3a5
            r11 = 2
            r12 = 3
            if (r10 == r11) goto L391
            if (r10 == r12) goto L391
        L38f:
            r9 = 1
            goto L3b0
        L391:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            boolean r10 = D1.i.a(r2, r10)
            if (r10 != 0) goto L38f
            F0.A r6 = F0.A.f1199f
            if (r9 != r6) goto L39f
            r6 = 1
            goto L3a0
        L39f:
            r6 = r8
        L3a0:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            goto L38f
        L3a5:
            r11 = 2
            r12 = 3
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
        L3a9:
            r6 = r2
            goto L38f
        L3ab:
            r11 = 2
            r12 = 3
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            goto L3a9
        L3b0:
            int r7 = r7 + r9
            if (r7 < r4) goto L37c
            goto L3b5
        L3b4:
            r6 = r2
        L3b5:
            r3.g()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r3 = D1.i.a(r2, r3)
            F0.n r0 = r0.f1203b
            if (r3 == 0) goto L3d1
            java.lang.Object r3 = r0.f1268a
            java.lang.Object r3 = r3.getValue()
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            java.lang.Object r4 = r0.f1269b
            android.view.View r4 = (android.view.View) r4
            r3.restartInput(r4)
        L3d1:
            if (r6 == 0) goto L3f0
            boolean r3 = r6.booleanValue()
            if (r3 == 0) goto L3e5
            java.lang.Object r3 = r0.f1270c
            A.Z r3 = (A.Z) r3
            java.lang.Object r3 = r3.f81e
            A.Z r3 = (A.Z) r3
            r3.A()
            goto L3f0
        L3e5:
            java.lang.Object r3 = r0.f1270c
            A.Z r3 = (A.Z) r3
            java.lang.Object r3 = r3.f81e
            A.Z r3 = (A.Z) r3
            r3.s()
        L3f0:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r2 = D1.i.a(r2, r3)
            if (r2 == 0) goto L407
            java.lang.Object r2 = r0.f1268a
            java.lang.Object r2 = r2.getValue()
            android.view.inputmethod.InputMethodManager r2 = (android.view.inputmethod.InputMethodManager) r2
            java.lang.Object r0 = r0.f1269b
            android.view.View r0 = (android.view.View) r0
            r2.restartInput(r0)
        L407:
            return
        L408:
            java.lang.Object r0 = r1.f406e
            C.u r0 = (C.u) r0
            C.u.a(r0)
            return
    }
}
