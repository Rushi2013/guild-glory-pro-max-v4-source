package Y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class h {
    public static final void C(float[] r16, float[] r17, int r18, float[] r19) {
            r0 = r18
            if (r0 == 0) goto Lda
            r1 = 2
            if (r1 < r0) goto L9
            int r1 = r0 + (-1)
        L9:
            int r2 = r1 + 1
            float[][] r3 = new float[r2]
            r4 = 0
            r5 = r4
        Lf:
            if (r5 >= r2) goto L18
            float[] r6 = new float[r0]
            r3[r5] = r6
            int r5 = r5 + 1
            goto Lf
        L18:
            r5 = r4
        L19:
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r5 >= r0) goto L37
            r7 = r3[r4]
            r7[r5] = r6
            r6 = 1
        L22:
            if (r6 >= r2) goto L34
            int r7 = r6 + (-1)
            r7 = r3[r7]
            r7 = r7[r5]
            r8 = r16[r5]
            float r7 = r7 * r8
            r8 = r3[r6]
            r8[r5] = r7
            int r6 = r6 + 1
            goto L22
        L34:
            int r5 = r5 + 1
            goto L19
        L37:
            float[][] r5 = new float[r2]
            r7 = r4
        L3a:
            if (r7 >= r2) goto L43
            float[] r8 = new float[r0]
            r5[r7] = r8
            int r7 = r7 + 1
            goto L3a
        L43:
            float[][] r7 = new float[r2]
            r8 = r4
        L46:
            if (r8 >= r2) goto L4f
            float[] r9 = new float[r2]
            r7[r8] = r9
            int r8 = r8 + 1
            goto L46
        L4f:
            r8 = r4
        L50:
            if (r8 >= r2) goto Lb3
            r9 = r5[r8]
            r10 = r3[r8]
            java.lang.String r11 = "<this>"
            D1.i.e(r10, r11)
            java.lang.String r11 = "destination"
            D1.i.e(r9, r11)
            java.lang.System.arraycopy(r10, r4, r9, r4, r0)
            r10 = r4
        L64:
            if (r10 >= r8) goto L7d
            r11 = r5[r10]
            float r12 = m(r9, r11)
            r13 = r4
        L6d:
            if (r13 >= r0) goto L7a
            r14 = r9[r13]
            r15 = r11[r13]
            float r15 = r15 * r12
            float r14 = r14 - r15
            r9[r13] = r14
            int r13 = r13 + 1
            goto L6d
        L7a:
            int r10 = r10 + 1
            goto L64
        L7d:
            float r10 = m(r9, r9)
            double r10 = (double) r10
            double r10 = java.lang.Math.sqrt(r10)
            float r10 = (float) r10
            r11 = 897988541(0x358637bd, float:1.0E-6)
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 >= 0) goto L8f
            r10 = r11
        L8f:
            float r10 = r6 / r10
            r11 = r4
        L92:
            if (r11 >= r0) goto L9c
            r12 = r9[r11]
            float r12 = r12 * r10
            r9[r11] = r12
            int r11 = r11 + 1
            goto L92
        L9c:
            r10 = r7[r8]
            r11 = r4
        L9f:
            if (r11 >= r2) goto Lb0
            if (r11 >= r8) goto La5
            r12 = 0
            goto Lab
        La5:
            r12 = r3[r11]
            float r12 = m(r9, r12)
        Lab:
            r10[r11] = r12
            int r11 = r11 + 1
            goto L9f
        Lb0:
            int r8 = r8 + 1
            goto L50
        Lb3:
            r0 = r1
        Lb4:
            r2 = -1
            if (r2 >= r0) goto Ld9
            r2 = r5[r0]
            r3 = r17
            float r2 = m(r2, r3)
            r4 = r7[r0]
            int r6 = r0 + 1
            if (r6 > r1) goto Ld1
            r8 = r1
        Lc6:
            r9 = r4[r8]
            r10 = r19[r8]
            float r9 = r9 * r10
            float r2 = r2 - r9
            if (r8 == r6) goto Ld1
            int r8 = r8 + (-1)
            goto Lc6
        Ld1:
            r4 = r4[r0]
            float r2 = r2 / r4
            r19[r0] = r2
            int r0 = r0 + (-1)
            goto Lb4
        Ld9:
            return
        Lda:
            java.lang.String r0 = "At least one point must be provided"
            H(r0)
            r0 = 0
            throw r0
    }

    public static final z0.C1003G E(z0.C1003G r26, L0.k r27) {
            r0 = r26
            z0.G r2 = new z0.G
            z0.z r3 = r0.f8109a
            K0.k r4 = z0.AbstractC0997A.f8082d
            K0.k r4 = r3.f8253a
            K0.j r5 = K0.j.f1835a
            boolean r5 = r4.equals(r5)
            if (r5 != 0) goto L14
        L12:
            r6 = r4
            goto L17
        L14:
            K0.k r4 = z0.AbstractC0997A.f8082d
            goto L12
        L17:
            long r4 = r3.f8254b
            boolean r7 = F1.a.Q(r4)
            if (r7 == 0) goto L21
            long r4 = z0.AbstractC0997A.f8079a
        L21:
            r7 = r4
            E0.l r4 = r3.f8255c
            if (r4 != 0) goto L28
            E0.l r4 = E0.l.f990f
        L28:
            r9 = r4
            E0.j r4 = r3.f8256d
            if (r4 == 0) goto L30
            int r4 = r4.f987a
            goto L31
        L30:
            r4 = 0
        L31:
            E0.j r10 = new E0.j
            r10.<init>(r4)
            E0.k r4 = r3.f8257e
            if (r4 == 0) goto L3d
            int r4 = r4.f988a
            goto L3e
        L3d:
            r4 = 1
        L3e:
            E0.k r11 = new E0.k
            r11.<init>(r4)
            E0.r r4 = r3.f8258f
            if (r4 != 0) goto L49
            E0.c r4 = E0.r.f1001a
        L49:
            r12 = r4
            java.lang.String r4 = r3.f8259g
            if (r4 != 0) goto L50
            java.lang.String r4 = ""
        L50:
            r13 = r4
            long r14 = r3.f8260h
            boolean r4 = F1.a.Q(r14)
            if (r4 == 0) goto L5b
            long r14 = z0.AbstractC0997A.f8080b
        L5b:
            K0.a r4 = r3.f8261i
            if (r4 == 0) goto L62
            float r4 = r4.f1816a
            goto L63
        L62:
            r4 = 0
        L63:
            K0.a r1 = new K0.a
            r1.<init>(r4)
            K0.l r4 = r3.f8262j
            if (r4 != 0) goto L6e
            K0.l r4 = K0.l.f1836c
        L6e:
            r17 = r4
            G0.b r4 = r3.f8263k
            if (r4 != 0) goto Lce
            G0.b r4 = G0.b.f1652f
            F0.n r4 = G0.c.f1655a
            r4.getClass()
            android.os.LocaleList r5 = android.os.LocaleList.getDefault()
            r24 = r2
            java.lang.Object r2 = r4.f1270c
            E0.a r2 = (E0.a) r2
            monitor-enter(r2)
            java.lang.Object r0 = r4.f1268a     // Catch: java.lang.Throwable -> Lbf
            G0.b r0 = (G0.b) r0     // Catch: java.lang.Throwable -> Lbf
            if (r0 == 0) goto L9c
            r18 = r0
            java.lang.Object r0 = r4.f1269b     // Catch: java.lang.Throwable -> Lbf
            android.os.LocaleList r0 = (android.os.LocaleList) r0     // Catch: java.lang.Throwable -> Lbf
            if (r5 != r0) goto L9c
            monitor-exit(r2)
            r19 = r14
            r0 = r18
            r18 = r1
            goto Ld5
        L9c:
            int r0 = r5.size()     // Catch: java.lang.Throwable -> Lbf
            r18 = r1
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lbf
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lbf
            r19 = r14
            r14 = 0
        Laa:
            if (r14 >= r0) goto Lc1
            G0.a r15 = new G0.a     // Catch: java.lang.Throwable -> Lbf
            r16 = r0
            java.util.Locale r0 = r5.get(r14)     // Catch: java.lang.Throwable -> Lbf
            r15.<init>(r0)     // Catch: java.lang.Throwable -> Lbf
            r1.add(r15)     // Catch: java.lang.Throwable -> Lbf
            r0 = 1
            int r14 = r14 + r0
            r0 = r16
            goto Laa
        Lbf:
            r0 = move-exception
            goto Lcc
        Lc1:
            G0.b r0 = new G0.b     // Catch: java.lang.Throwable -> Lbf
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lbf
            r4.f1269b = r5     // Catch: java.lang.Throwable -> Lbf
            r4.f1268a = r0     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r2)
            goto Ld5
        Lcc:
            monitor-exit(r2)
            throw r0
        Lce:
            r18 = r1
            r24 = r2
            r19 = r14
            r0 = r4
        Ld5:
            long r1 = r3.f8264l
            r4 = 16
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 == 0) goto Lde
            goto Le0
        Lde:
            long r1 = z0.AbstractC0997A.f8081c
        Le0:
            K0.h r4 = r3.f8265m
            if (r4 != 0) goto Le6
            K0.h r4 = K0.h.f1830b
        Le6:
            r21 = r4
            Z.N r4 = r3.f8266n
            if (r4 != 0) goto Lee
            Z.N r4 = Z.N.f3230d
        Lee:
            r22 = r4
            b0.c r3 = r3.f8267o
            if (r3 != 0) goto Lf6
            b0.f r3 = b0.C0277f.f3758b
        Lf6:
            r23 = r3
            z0.z r3 = new z0.z
            r5 = r3
            r14 = r19
            r16 = r18
            r18 = r0
            r19 = r1
            r5.<init>(r6, r7, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r21, r22, r23)
            int r0 = z0.s.f8183b
            z0.r r0 = new z0.r
            r1 = r26
            z0.r r2 = r1.f8110b
            int r4 = r2.f8173a
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r4 = K0.g.a(r4, r5)
            r6 = 5
            if (r4 == 0) goto L11b
            r7 = r6
            goto L11e
        L11b:
            int r4 = r2.f8173a
            r7 = r4
        L11e:
            int r4 = r2.f8174b
            r8 = 3
            boolean r8 = K0.i.a(r4, r8)
            if (r8 == 0) goto L140
            int r4 = r27.ordinal()
            if (r4 == 0) goto L13c
            r8 = 1
            if (r4 != r8) goto L136
            r25 = r8
            r8 = r6
            r6 = r25
            goto L15d
        L136:
            M1.o r0 = new M1.o
            r0.<init>()
            throw r0
        L13c:
            r4 = 4
            r8 = r4
            r6 = 1
            goto L15d
        L140:
            boolean r6 = K0.i.a(r4, r5)
            if (r6 == 0) goto L15b
            int r4 = r27.ordinal()
            if (r4 == 0) goto L158
            r6 = 1
            if (r4 != r6) goto L152
            r4 = 2
        L150:
            r8 = r4
            goto L15d
        L152:
            M1.o r0 = new M1.o
            r0.<init>()
            throw r0
        L158:
            r6 = 1
            r8 = r6
            goto L15d
        L15b:
            r6 = 1
            goto L150
        L15d:
            long r9 = r2.f8175c
            boolean r4 = F1.a.Q(r9)
            if (r4 == 0) goto L167
            long r9 = z0.s.f8182a
        L167:
            K0.m r4 = r2.f8176d
            if (r4 != 0) goto L16d
            K0.m r4 = K0.m.f1839c
        L16d:
            r11 = r4
            int r4 = r2.f8179g
            if (r4 != 0) goto L174
            int r4 = F1.a.f1299i
        L174:
            r12 = r4
            int r4 = r2.f8180h
            boolean r5 = F1.a.F(r4, r5)
            if (r5 == 0) goto L17f
            r13 = r6
            goto L180
        L17f:
            r13 = r4
        L180:
            K0.n r4 = r2.f8181i
            if (r4 != 0) goto L186
            K0.n r4 = K0.n.f1842c
        L186:
            r14 = r4
            z0.t r15 = r2.f8177e
            K0.e r2 = r2.f8178f
            r4 = r0
            r5 = r7
            r6 = r8
            r7 = r9
            r9 = r11
            r10 = r15
            r11 = r2
            r4.<init>(r5, r6, r7, r9, r10, r11, r12, r13, r14)
            z0.u r1 = r1.f8111c
            r2 = r24
            r2.<init>(r3, r0, r1)
            return r2
    }

    public static final java.lang.Object F(p.InterfaceC0658m0 r5, float r6, x1.c r7) {
            boolean r0 = r7 instanceof p.S
            if (r0 == 0) goto L13
            r0 = r7
            p.S r0 = (p.S) r0
            int r1 = r0.f5688i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5688i = r1
            goto L18
        L13:
            p.S r0 = new p.S
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f5687h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5688i
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            D1.q r5 = r0.f5686g
            Y.d.o0(r7)
            goto L4d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            Y.d.o0(r7)
            D1.q r7 = new D1.q
            r7.<init>()
            p.T r2 = new p.T
            r4 = 0
            r2.<init>(r7, r6, r4)
            r0.f5686g = r7
            r0.f5688i = r3
            n.V r6 = n.V.f4986d
            java.lang.Object r5 = r5.b(r6, r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r5 = r7
        L4d:
            float r5 = r5.f940d
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            return r6
    }

    public static void G(android.view.Window r2, boolean r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 35
            if (r0 < r1) goto La
            U0.a.f(r2, r3)
            goto L24
        La:
            r1 = 30
            if (r0 < r1) goto L12
            U0.a.e(r2, r3)
            goto L24
        L12:
            android.view.View r2 = r2.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            if (r3 == 0) goto L1f
            r3 = r0 & (-1793(0xfffffffffffff8ff, float:NaN))
            goto L21
        L1f:
            r3 = r0 | 1792(0x700, float:2.511E-42)
        L21:
            r2.setSystemUiVisibility(r3)
        L24:
            return
    }

    public static final void H(java.lang.String r1) {
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r1)
            throw r0
    }

    public static final void I(java.lang.String r1) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static final void J(java.lang.String r1) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static final void K(java.util.List r21, Z.I r22) {
            r0 = r21
            r1 = r22
            Z.i r1 = (Z.C0208i) r1
            android.graphics.Path r2 = r1.f3271a
            android.graphics.Path$FillType r2 = r2.getFillType()
            android.graphics.Path$FillType r3 = android.graphics.Path.FillType.EVEN_ODD
            r4 = 0
            if (r2 != r3) goto L13
            r2 = 1
            goto L14
        L13:
            r2 = r4
        L14:
            android.graphics.Path r3 = r1.f3271a
            r3.rewind()
            r1.c(r2)
            boolean r2 = r21.isEmpty()
            if (r2 == 0) goto L25
            f0.h r2 = f0.C0329h.f4107b
            goto L2b
        L25:
            java.lang.Object r2 = r0.get(r4)
            f0.t r2 = (f0.AbstractC0341t) r2
        L2b:
            int r3 = r21.size()
            r5 = 0
            r6 = r5
            r7 = r6
            r8 = r7
            r9 = r8
            r10 = r9
            r11 = r10
        L36:
            if (r4 >= r3) goto L192
            java.lang.Object r12 = r0.get(r4)
            f0.t r12 = (f0.AbstractC0341t) r12
            boolean r13 = r12 instanceof f0.C0329h
            android.graphics.Path r14 = r1.f3271a
            if (r13 == 0) goto L4d
            r14.close()
            r8 = r6
            r10 = r8
            r9 = r7
            r11 = r9
            goto L18a
        L4d:
            boolean r13 = r12 instanceof f0.C0333l
            if (r13 == 0) goto L5f
            r2 = r12
            f0.l r2 = (f0.C0333l) r2
            float r6 = r2.f4117b
            float r7 = r2.f4118c
            r14.moveTo(r6, r7)
            r8 = r6
            r9 = r7
            goto L18a
        L5f:
            boolean r13 = r12 instanceof f0.C0337p
            if (r13 == 0) goto L73
            r2 = r12
            f0.p r2 = (f0.C0337p) r2
            float r13 = r2.f4130b
            float r15 = r2.f4131c
            r14.rLineTo(r13, r15)
            float r2 = r2.f4130b
            float r8 = r8 + r2
            float r9 = r9 + r15
            goto L18a
        L73:
            boolean r13 = r12 instanceof f0.C0332k
            if (r13 == 0) goto L86
            r2 = r12
            f0.k r2 = (f0.C0332k) r2
            float r8 = r2.f4115b
            float r9 = r2.f4116c
            r14.lineTo(r8, r9)
            float r2 = r2.f4115b
        L83:
            r8 = r2
            goto L18a
        L86:
            boolean r13 = r12 instanceof f0.C0336o
            if (r13 == 0) goto L97
            r2 = r12
            f0.o r2 = (f0.C0336o) r2
            float r13 = r2.f4129b
            r14.rLineTo(r13, r5)
            float r2 = r2.f4129b
            float r8 = r8 + r2
            goto L18a
        L97:
            boolean r13 = r12 instanceof f0.C0331j
            if (r13 == 0) goto La6
            r2 = r12
            f0.j r2 = (f0.C0331j) r2
            float r8 = r2.f4114b
            r14.lineTo(r8, r9)
            float r2 = r2.f4114b
            goto L83
        La6:
            boolean r13 = r12 instanceof f0.C0339r
            if (r13 == 0) goto Lb7
            r2 = r12
            f0.r r2 = (f0.C0339r) r2
            float r13 = r2.f4136b
            r14.rLineTo(r5, r13)
            float r2 = r2.f4136b
            float r9 = r9 + r2
            goto L18a
        Lb7:
            boolean r13 = r12 instanceof f0.C0340s
            if (r13 == 0) goto Lc8
            r2 = r12
            f0.s r2 = (f0.C0340s) r2
            float r9 = r2.f4137b
            r14.lineTo(r8, r9)
            float r2 = r2.f4137b
            r9 = r2
            goto L18a
        Lc8:
            boolean r13 = r12 instanceof f0.C0335n
            if (r13 == 0) goto Lf8
            r2 = r12
            f0.n r2 = (f0.C0335n) r2
            float r15 = r2.f4123b
            float r10 = r2.f4124c
            float r11 = r2.f4125d
            float r13 = r2.f4126e
            float r5 = r2.f4127f
            float r0 = r2.f4128g
            r16 = r10
            r17 = r11
            r18 = r13
            r19 = r5
            r20 = r0
            r14.rCubicTo(r15, r16, r17, r18, r19, r20)
            float r0 = r2.f4125d
            float r0 = r0 + r8
            float r5 = r2.f4126e
            float r5 = r5 + r9
            float r10 = r2.f4127f
            float r8 = r8 + r10
            float r2 = r2.f4128g
            float r9 = r9 + r2
            r10 = r0
        Lf5:
            r11 = r5
            goto L18a
        Lf8:
            boolean r0 = r12 instanceof f0.C0330i
            if (r0 == 0) goto L123
            r0 = r12
            f0.i r0 = (f0.C0330i) r0
            float r15 = r0.f4108b
            float r2 = r0.f4109c
            float r5 = r0.f4110d
            float r8 = r0.f4111e
            float r9 = r0.f4112f
            float r10 = r0.f4113g
            r16 = r2
            r17 = r5
            r18 = r8
            r19 = r9
            r20 = r10
            r14.cubicTo(r15, r16, r17, r18, r19, r20)
            float r2 = r0.f4110d
            float r5 = r0.f4111e
            float r8 = r0.f4112f
            float r0 = r0.f4113g
        L120:
            r9 = r0
        L121:
            r10 = r2
            goto Lf5
        L123:
            boolean r0 = r12 instanceof f0.C0338q
            if (r0 == 0) goto L159
            boolean r0 = r2.f4138a
            if (r0 == 0) goto L133
            float r0 = r8 - r10
            float r2 = r9 - r11
            r15 = r0
            r16 = r2
            goto L136
        L133:
            r15 = 0
            r16 = 0
        L136:
            r0 = r12
            f0.q r0 = (f0.C0338q) r0
            float r2 = r0.f4132b
            float r5 = r0.f4133c
            float r10 = r0.f4134d
            float r11 = r0.f4135e
            r17 = r2
            r18 = r5
            r19 = r10
            r20 = r11
            r14.rCubicTo(r15, r16, r17, r18, r19, r20)
            float r2 = r0.f4132b
            float r2 = r2 + r8
            float r5 = r0.f4133c
            float r5 = r5 + r9
            float r10 = r0.f4134d
            float r8 = r8 + r10
            float r0 = r0.f4135e
            float r9 = r9 + r0
            goto L121
        L159:
            boolean r0 = r12 instanceof f0.C0334m
            if (r0 == 0) goto L18a
            boolean r0 = r2.f4138a
            if (r0 == 0) goto L168
            r0 = 2
            float r0 = (float) r0
            float r8 = r8 * r0
            float r8 = r8 - r10
            float r0 = r0 * r9
            float r9 = r0 - r11
        L168:
            r15 = r8
            r16 = r9
            r0 = r12
            f0.m r0 = (f0.C0334m) r0
            float r2 = r0.f4119b
            float r5 = r0.f4120c
            float r8 = r0.f4121d
            float r9 = r0.f4122e
            r17 = r2
            r18 = r5
            r19 = r8
            r20 = r9
            r14.cubicTo(r15, r16, r17, r18, r19, r20)
            float r2 = r0.f4119b
            float r5 = r0.f4120c
            float r8 = r0.f4121d
            float r0 = r0.f4122e
            goto L120
        L18a:
            int r4 = r4 + 1
            r0 = r21
            r2 = r12
            r5 = 0
            goto L36
        L192:
            return
    }

    public static final void a(S.q r24, s.u r25, r.H r26, boolean r27, r.InterfaceC0792h r28, S.c r29, p.C0657m r30, boolean r31, kotlin.jvm.functions.Function1 r32, G.C0113p r33, int r34) {
            r15 = r33
            r14 = r34
            r0 = 1
            r1 = -740714857(0xffffffffd3d99697, float:-1.8690688E12)
            r15.W(r1)
            r1 = r14 & 6
            r13 = r24
            if (r1 != 0) goto L1c
            boolean r1 = r15.f(r13)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = 2
        L1a:
            r1 = r1 | r14
            goto L1d
        L1c:
            r1 = r14
        L1d:
            r2 = r14 & 48
            r12 = r25
            if (r2 != 0) goto L2f
            boolean r2 = r15.f(r12)
            if (r2 == 0) goto L2c
            r2 = 32
            goto L2e
        L2c:
            r2 = 16
        L2e:
            r1 = r1 | r2
        L2f:
            r2 = r14 & 384(0x180, float:5.38E-43)
            r11 = r26
            if (r2 != 0) goto L41
            boolean r2 = r15.f(r11)
            if (r2 == 0) goto L3e
            r2 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r2 = 128(0x80, float:1.8E-43)
        L40:
            r1 = r1 | r2
        L41:
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            r2 = r14 & 24576(0x6000, float:3.4438E-41)
            r10 = r28
            if (r2 != 0) goto L55
            boolean r2 = r15.f(r10)
            if (r2 == 0) goto L52
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L54
        L52:
            r2 = 8192(0x2000, float:1.148E-41)
        L54:
            r1 = r1 | r2
        L55:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 | r1
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 & r14
            if (r3 != 0) goto L60
            r2 = 720896(0xb0000, float:1.01019E-39)
            r2 = r2 | r1
        L60:
            r1 = 12582912(0xc00000, float:1.7632415E-38)
            r1 = r1 | r2
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 & r14
            r9 = r32
            if (r2 != 0) goto L76
            boolean r2 = r15.h(r9)
            if (r2 == 0) goto L73
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto L75
        L73:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        L75:
            r1 = r1 | r2
        L76:
            r2 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r2 & r1
            r3 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r3) goto L93
            boolean r2 = r33.B()
            if (r2 != 0) goto L86
            goto L93
        L86:
            r33.P()
            r4 = r27
            r6 = r29
            r7 = r30
            r8 = r31
            goto L156
        L93:
            r33.R()
            r2 = r14 & 1
            r3 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r2 == 0) goto Lb2
            boolean r2 = r33.z()
            if (r2 == 0) goto La4
            goto Lb2
        La4:
            r33.P()
            r0 = r1 & r3
            r16 = r27
            r17 = r29
            r18 = r30
            r19 = r31
            goto L101
        Lb2:
            S.g r2 = S.b.f2845p
            float r4 = l.AbstractC0425K.f4548a
            G.T0 r4 = r0.AbstractC0833m0.f6831f
            java.lang.Object r4 = r15.k(r4)
            L0.b r4 = (L0.b) r4
            float r5 = r4.b()
            boolean r5 = r15.c(r5)
            java.lang.Object r6 = r33.K()
            G.W r7 = G.C0105l.f1474a
            if (r5 != 0) goto Ld0
            if (r6 != r7) goto Ldd
        Ld0:
            A.Z r5 = new A.Z
            r5.<init>(r4)
            m.u r6 = new m.u
            r6.<init>(r5)
            r15.e0(r6)
        Ldd:
            m.u r6 = (m.C0470u) r6
            boolean r4 = r15.f(r6)
            java.lang.Object r5 = r33.K()
            if (r4 != 0) goto Leb
            if (r5 != r7) goto Lf3
        Leb:
            p.m r5 = new p.m
            r5.<init>(r6)
            r15.e0(r5)
        Lf3:
            r4 = r5
            p.m r4 = (p.C0657m) r4
            r1 = r1 & r3
            r3 = 0
            r19 = r0
            r0 = r1
            r17 = r2
            r16 = r3
            r18 = r4
        L101:
            r33.q()
            r1 = r0 & 14
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            r2 = r0 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            r2 = r0 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            r2 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            int r2 = r0 >> 3
            r3 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r3
            r1 = r1 | r2
            int r2 = r0 << 9
            r3 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r3
            r1 = r1 | r2
            int r2 = r0 << 15
            r3 = 1879048192(0x70000000, float:1.5845633E29)
            r2 = r2 & r3
            r20 = r1 | r2
            int r0 = r0 >> 18
            r8 = r0 & 896(0x380, float:1.256E-42)
            r21 = 0
            r22 = 0
            r6 = 0
            r0 = r24
            r1 = r25
            r2 = r26
            r3 = r16
            r4 = r18
            r5 = r19
            r7 = r17
            r23 = r8
            r8 = r28
            r9 = r21
            r10 = r22
            r11 = r32
            r12 = r33
            r13 = r20
            r14 = r23
            Y.d.w(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r4 = r16
            r6 = r17
            r7 = r18
            r8 = r19
        L156:
            G.s0 r11 = r33.t()
            if (r11 == 0) goto L170
            s.b r12 = new s.b
            r0 = r12
            r1 = r24
            r2 = r25
            r3 = r26
            r5 = r28
            r9 = r32
            r10 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.f1552d = r12
        L170:
            return
    }

    public static final void b(J1.c r8, S.q r9, t.C0893A r10, kotlin.jvm.functions.Function2 r11, G.C0113p r12, int r13) {
            r0 = 2002163445(0x775696f5, float:4.3523957E33)
            r12.W(r0)
            r0 = r13 & 6
            if (r0 != 0) goto L15
            boolean r0 = r12.h(r8)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r13
            goto L16
        L15:
            r0 = r13
        L16:
            r1 = r13 & 48
            if (r1 != 0) goto L26
            boolean r1 = r12.f(r9)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r13 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r12.f(r10)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r1 = r13 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L46
            boolean r1 = r12.h(r11)
            if (r1 == 0) goto L43
            r1 = 2048(0x800, float:2.87E-42)
            goto L45
        L43:
            r1 = 1024(0x400, float:1.435E-42)
        L45:
            r0 = r0 | r1
        L46:
            r0 = r0 & 1171(0x493, float:1.641E-42)
            r1 = 1170(0x492, float:1.64E-42)
            if (r0 != r1) goto L57
            boolean r0 = r12.B()
            if (r0 != 0) goto L53
            goto L57
        L53:
            r12.P()
            goto L6b
        L57:
            G.c0 r0 = G.C0089d.M(r8, r12)
            androidx.compose.foundation.lazy.layout.b r1 = new androidx.compose.foundation.lazy.layout.b
            r1.<init>(r10, r9, r11, r0)
            r0 = -1488997347(0xffffffffa73fb41d, float:-2.6604214E-15)
            O.o r0 = O.t.b(r0, r1, r12)
            r1 = 6
            Y.f.c(r0, r12, r1)
        L6b:
            G.s0 r12 = r12.t()
            if (r12 == 0) goto L7f
            D.m r7 = new D.m
            r6 = 3
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.f1552d = r7
        L7f:
            return
    }

    public static final x0.m c(q0.C0743D r8, boolean r9) {
            G.t r0 = r8.f6120y
            java.lang.Object r0 = r0.f1561f
            S.p r0 = (S.p) r0
            int r1 = r0.f2864g
            r1 = r1 & 8
            r2 = 0
            if (r1 == 0) goto L66
        Ld:
            if (r0 == 0) goto L66
            int r1 = r0.f2863f
            r1 = r1 & 8
            if (r1 == 0) goto L5d
            r1 = r0
            r3 = r2
        L17:
            if (r1 == 0) goto L5d
            boolean r4 = r1 instanceof q0.m0
            if (r4 == 0) goto L1f
            r2 = r1
            goto L66
        L1f:
            int r4 = r1.f2863f
            r4 = r4 & 8
            if (r4 == 0) goto L58
            boolean r4 = r1 instanceof q0.AbstractC0761m
            if (r4 == 0) goto L58
            r4 = r1
            q0.m r4 = (q0.AbstractC0761m) r4
            S.p r4 = r4.f6326r
            r5 = 0
        L2f:
            r6 = 1
            if (r4 == 0) goto L55
            int r7 = r4.f2863f
            r7 = r7 & 8
            if (r7 == 0) goto L52
            int r5 = r5 + 1
            if (r5 != r6) goto L3e
            r1 = r4
            goto L52
        L3e:
            if (r3 != 0) goto L49
            I.d r3 = new I.d
            r6 = 16
            S.p[] r6 = new S.p[r6]
            r3.<init>(r6)
        L49:
            if (r1 == 0) goto L4f
            r3.b(r1)
            r1 = r2
        L4f:
            r3.b(r4)
        L52:
            S.p r4 = r4.f2866i
            goto L2f
        L55:
            if (r5 != r6) goto L58
            goto L17
        L58:
            S.p r1 = q0.AbstractC0754f.f(r3)
            goto L17
        L5d:
            int r1 = r0.f2864g
            r1 = r1 & 8
            if (r1 == 0) goto L66
            S.p r0 = r0.f2866i
            goto Ld
        L66:
            D1.i.b(r2)
            q0.m0 r2 = (q0.m0) r2
            S.p r2 = (S.p) r2
            S.p r0 = r2.f2861d
            x0.i r1 = r8.o()
            D1.i.b(r1)
            x0.m r2 = new x0.m
            r2.<init>(r0, r9, r8, r1)
            return r2
    }

    public static final boolean d(java.lang.Object[] r4, int r5, int r6, java.util.List r7) {
            int r0 = r7.size()
            r1 = 0
            if (r6 == r0) goto L8
            goto L1e
        L8:
            r0 = r1
        L9:
            if (r0 >= r6) goto L1d
            int r2 = r5 + r0
            r2 = r4[r2]
            java.lang.Object r3 = r7.get(r0)
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L1a
            goto L1e
        L1a:
            int r0 = r0 + 1
            goto L9
        L1d:
            r1 = 1
        L1e:
            return r1
    }

    public static final java.lang.String e(java.lang.Object[] r3, int r4, int r5, s1.g r6) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5 * 3
            int r1 = r1 + 2
            r0.<init>(r1)
            java.lang.String r1 = "["
            r0.append(r1)
            r1 = 0
        Lf:
            if (r1 >= r5) goto L2a
            if (r1 <= 0) goto L18
            java.lang.String r2 = ", "
            r0.append(r2)
        L18:
            int r2 = r4 + r1
            r2 = r3[r2]
            if (r2 != r6) goto L24
            java.lang.String r2 = "(this Collection)"
            r0.append(r2)
            goto L27
        L24:
            r0.append(r2)
        L27:
            int r1 = r1 + 1
            goto Lf
        L2a:
            java.lang.String r3 = "]"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r4 = "toString(...)"
            D1.i.d(r3, r4)
            return r3
    }

    public static final android.view.inputmethod.ExtractedText f(F0.y r5) {
            android.view.inputmethod.ExtractedText r0 = new android.view.inputmethod.ExtractedText
            r0.<init>()
            z0.f r1 = r5.f1289a
            java.lang.String r1 = r1.f8132a
            r0.text = r1
            r2 = 0
            r0.startOffset = r2
            int r1 = r1.length()
            r0.partialEndOffset = r1
            r1 = -1
            r0.partialStartOffset = r1
            long r3 = r5.f1290b
            int r1 = z0.C1002F.e(r3)
            r0.selectionStart = r1
            int r1 = z0.C1002F.d(r3)
            r0.selectionEnd = r1
            z0.f r5 = r5.f1289a
            java.lang.String r5 = r5.f8132a
            java.lang.String r1 = "<this>"
            D1.i.e(r5, r1)
            r1 = 2
            r3 = 10
            int r5 = L1.g.u0(r5, r3, r2, r2, r1)
            r1 = 1
            if (r5 < 0) goto L39
            r2 = r1
        L39:
            r5 = r2 ^ 1
            r0.flags = r5
            return r0
    }

    public static final void g(l0.C0446c r15, k0.s r16) {
            r0 = r15
            r1 = r16
            boolean r2 = k0.q.a(r16)
            r3 = 0
            r5 = 0
            l0.b r6 = r0.f4633b
            l0.b r7 = r0.f4632a
            if (r2 == 0) goto L22
            l0.a[] r2 = r7.f4627d
            int r8 = r2.length
            s1.k.x0(r2, r5, r8)
            r7.f4628e = r5
            l0.a[] r2 = r6.f4627d
            int r8 = r2.length
            s1.k.x0(r2, r5, r8)
            r6.f4628e = r5
            r0.f4634c = r3
        L22:
            boolean r2 = k0.q.c(r16)
            long r8 = r1.f4460b
            if (r2 != 0) goto L64
            java.util.ArrayList r2 = r1.f4469k
            if (r2 != 0) goto L30
            s1.t r2 = s1.t.f7169d
        L30:
            int r10 = r2.size()
            r11 = r5
        L35:
            if (r11 >= r10) goto L54
            java.lang.Object r12 = r2.get(r11)
            k0.d r12 = (k0.C0396d) r12
            long r13 = r12.f4424a
            long r3 = r12.f4426c
            float r12 = Y.c.d(r3)
            r7.a(r12, r13)
            float r3 = Y.c.e(r3)
            r6.a(r3, r13)
            int r11 = r11 + 1
            r3 = 0
            goto L35
        L54:
            long r2 = r1.f4470l
            float r4 = Y.c.d(r2)
            r7.a(r4, r8)
            float r2 = Y.c.e(r2)
            r6.a(r2, r8)
        L64:
            boolean r1 = k0.q.c(r16)
            if (r1 == 0) goto L88
            long r1 = r0.f4634c
            long r1 = r8 - r1
            r3 = 40
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L88
            l0.a[] r1 = r7.f4627d
            int r2 = r1.length
            s1.k.x0(r1, r5, r2)
            r7.f4628e = r5
            l0.a[] r1 = r6.f4627d
            int r2 = r1.length
            s1.k.x0(r1, r5, r2)
            r6.f4628e = r5
            r1 = 0
            r0.f4634c = r1
        L88:
            r0.f4634c = r8
            return
    }

    public static final int h(int r2, int r3, int r4, boolean r5) {
            r0 = 0
            if (r3 < r4) goto L9
            if (r5 == 0) goto L6
            goto L26
        L6:
            int r0 = r4 - r3
            goto L26
        L9:
            if (r5 != 0) goto Le
            if (r3 > r2) goto L18
            goto L12
        Le:
            int r1 = r4 - r3
            if (r1 <= r2) goto L18
        L12:
            if (r5 == 0) goto L15
            goto L16
        L15:
            int r2 = r2 - r3
        L16:
            r0 = r2
            goto L26
        L18:
            if (r5 == 0) goto L1d
            if (r3 > r2) goto L24
            goto L21
        L1d:
            int r1 = r4 - r3
            if (r1 <= r2) goto L24
        L21:
            if (r5 != 0) goto L15
            goto L16
        L24:
            if (r5 != 0) goto L6
        L26:
            return r0
    }

    public static void i(int r3, int r4, int r5) {
            java.lang.String r0 = "fromIndex: "
            if (r3 < 0) goto L15
            if (r4 > r5) goto L15
            if (r3 > r4) goto L9
            return
        L9:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r1 = " > toIndex: "
            java.lang.String r3 = A.AbstractC0016m.e(r0, r3, r1, r4)
            r5.<init>(r3)
            throw r5
        L15:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r0)
            r2.append(r3)
            java.lang.String r3 = ", toIndex: "
            r2.append(r3)
            r2.append(r4)
            java.lang.String r3 = ", size: "
            r2.append(r3)
            r2.append(r5)
            java.lang.String r3 = r2.toString()
            r1.<init>(r3)
            throw r1
    }

    public static final void j(long r2, p.EnumC0631N r4) {
            p.N r0 = p.EnumC0631N.f5646d
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r0) goto L16
            int r2 = L0.a.g(r2)
            if (r2 == r1) goto Le
            goto L1c
        Le:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."
            r2.<init>(r3)
            throw r2
        L16:
            int r2 = L0.a.h(r2)
            if (r2 == r1) goto L1d
        L1c:
            return
        L1d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container."
            r2.<init>(r3)
            throw r2
    }

    public static int k(java.lang.Comparable r0, java.lang.Comparable r1) {
            if (r0 != r1) goto L4
            r0 = 0
            return r0
        L4:
            if (r0 != 0) goto L8
            r0 = -1
            return r0
        L8:
            if (r1 != 0) goto Lc
            r0 = 1
            return r0
        Lc:
            int r0 = r0.compareTo(r1)
            return r0
    }

    public static v1.d l(kotlin.jvm.functions.Function2 r2, v1.d r3, v1.d r4) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            boolean r0 = r2 instanceof x1.a
            if (r0 == 0) goto L10
            x1.a r2 = (x1.a) r2
            v1.d r2 = r2.b(r3, r4)
            goto L25
        L10:
            v1.i r0 = r4.l()
            v1.j r1 = v1.j.f7354d
            if (r0 != r1) goto L1f
            w1.b r0 = new w1.b
            r0.<init>(r2, r4, r3)
            r2 = r0
            goto L25
        L1f:
            w1.c r1 = new w1.c
            r1.<init>(r4, r0, r2, r3)
            r2 = r1
        L25:
            return r2
    }

    public static final float m(float[] r5, float[] r6) {
            int r0 = r5.length
            r1 = 0
            r2 = 0
        L3:
            if (r2 >= r0) goto Le
            r3 = r5[r2]
            r4 = r6[r2]
            float r3 = r3 * r4
            float r1 = r1 + r3
            int r2 = r2 + 1
            goto L3
        Le:
            return r1
    }

    public static final boolean n(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean o(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final int p(int r7, java.util.List r8) {
            int r0 = r8.size()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        L8:
            if (r3 > r0) goto L2a
            int r4 = r3 + r0
            int r4 = r4 >>> r1
            java.lang.Object r5 = r8.get(r4)
            z0.o r5 = (z0.o) r5
            int r6 = r5.f8164b
            if (r6 <= r7) goto L19
            r5 = r1
            goto L20
        L19:
            int r5 = r5.f8165c
            if (r5 > r7) goto L1f
            r5 = -1
            goto L20
        L1f:
            r5 = r2
        L20:
            if (r5 >= 0) goto L25
            int r3 = r4 + 1
            goto L8
        L25:
            if (r5 <= 0) goto L2c
            int r0 = r4 + (-1)
            goto L8
        L2a:
            int r3 = r3 + r1
            int r4 = -r3
        L2c:
            return r4
    }

    public static final int q(int r7, java.util.ArrayList r8) {
            int r0 = r8.size()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        L8:
            if (r3 > r0) goto L2a
            int r4 = r3 + r0
            int r4 = r4 >>> r1
            java.lang.Object r5 = r8.get(r4)
            z0.o r5 = (z0.o) r5
            int r6 = r5.f8166d
            if (r6 <= r7) goto L19
            r5 = r1
            goto L20
        L19:
            int r5 = r5.f8167e
            if (r5 > r7) goto L1f
            r5 = -1
            goto L20
        L1f:
            r5 = r2
        L20:
            if (r5 >= 0) goto L25
            int r3 = r4 + 1
            goto L8
        L25:
            if (r5 <= 0) goto L2c
            int r0 = r4 + (-1)
            goto L8
        L2a:
            int r3 = r3 + r1
            int r4 = -r3
        L2c:
            return r4
    }

    public static final int r(java.util.ArrayList r7, float r8) {
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r1 = 0
            if (r0 > 0) goto L7
            return r1
        L7:
            java.lang.Object r0 = s1.l.V(r7)
            z0.o r0 = (z0.o) r0
            float r0 = r0.f8169g
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 < 0) goto L18
            int r7 = s1.m.G(r7)
            return r7
        L18:
            int r0 = r7.size()
            r2 = 1
            int r0 = r0 - r2
            r3 = r1
        L1f:
            if (r3 > r0) goto L45
            int r4 = r3 + r0
            int r4 = r4 >>> r2
            java.lang.Object r5 = r7.get(r4)
            z0.o r5 = (z0.o) r5
            float r6 = r5.f8168f
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L32
            r5 = r2
            goto L3b
        L32:
            float r5 = r5.f8169g
            int r5 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r5 > 0) goto L3a
            r5 = -1
            goto L3b
        L3a:
            r5 = r1
        L3b:
            if (r5 >= 0) goto L40
            int r3 = r4 + 1
            goto L1f
        L40:
            if (r5 <= 0) goto L47
            int r0 = r4 + (-1)
            goto L1f
        L45:
            int r3 = r3 + r2
            int r4 = -r3
        L47:
            return r4
    }

    public static final void s(java.util.ArrayList r5, long r6, kotlin.jvm.functions.Function1 r8) {
            int r0 = z0.C1002F.e(r6)
            int r0 = p(r0, r5)
            int r1 = r5.size()
        Lc:
            if (r0 >= r1) goto L28
            java.lang.Object r2 = r5.get(r0)
            z0.o r2 = (z0.o) r2
            int r3 = r2.f8164b
            int r4 = z0.C1002F.d(r6)
            if (r3 >= r4) goto L28
            int r3 = r2.f8164b
            int r4 = r2.f8165c
            if (r3 == r4) goto L25
            r8.invoke(r2)
        L25:
            int r0 = r0 + 1
            goto Lc
        L28:
            return
    }

    public static final k1.InterfaceC0413g t(android.view.View r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            k1.h r0 = k1.C0414h.f4510f
            K1.f r1 = K1.h.l0(r1, r0)
            k1.h r0 = k1.C0414h.f4511g
            K1.d r1 = K1.h.m0(r1, r0)
            java.lang.Object r1 = K1.h.k0(r1)
            k1.g r1 = (k1.InterfaceC0413g) r1
            return r1
    }

    public static final q0.m0 u(q0.C0743D r7) {
            G.t r7 = r7.f6120y
            java.lang.Object r7 = r7.f1561f
            S.p r7 = (S.p) r7
            int r0 = r7.f2864g
            r0 = r0 & 8
            r1 = 0
            if (r0 == 0) goto L6f
        Ld:
            if (r7 == 0) goto L6f
            int r0 = r7.f2863f
            r0 = r0 & 8
            if (r0 == 0) goto L66
            r0 = r7
            r2 = r1
        L17:
            if (r0 == 0) goto L66
            boolean r3 = r0 instanceof q0.m0
            if (r3 == 0) goto L28
            r3 = r0
            q0.m0 r3 = (q0.m0) r3
            boolean r3 = r3.R()
            if (r3 == 0) goto L61
            r1 = r0
            goto L6f
        L28:
            int r3 = r0.f2863f
            r3 = r3 & 8
            if (r3 == 0) goto L61
            boolean r3 = r0 instanceof q0.AbstractC0761m
            if (r3 == 0) goto L61
            r3 = r0
            q0.m r3 = (q0.AbstractC0761m) r3
            S.p r3 = r3.f6326r
            r4 = 0
        L38:
            r5 = 1
            if (r3 == 0) goto L5e
            int r6 = r3.f2863f
            r6 = r6 & 8
            if (r6 == 0) goto L5b
            int r4 = r4 + 1
            if (r4 != r5) goto L47
            r0 = r3
            goto L5b
        L47:
            if (r2 != 0) goto L52
            I.d r2 = new I.d
            r5 = 16
            S.p[] r5 = new S.p[r5]
            r2.<init>(r5)
        L52:
            if (r0 == 0) goto L58
            r2.b(r0)
            r0 = r1
        L58:
            r2.b(r3)
        L5b:
            S.p r3 = r3.f2866i
            goto L38
        L5e:
            if (r4 != r5) goto L61
            goto L17
        L61:
            S.p r0 = q0.AbstractC0754f.f(r2)
            goto L17
        L66:
            int r0 = r7.f2864g
            r0 = r0 & 8
            if (r0 == 0) goto L6f
            S.p r7 = r7.f2866i
            goto Ld
        L6f:
            q0.m0 r1 = (q0.m0) r1
            return r1
    }

    public static final b1.C0278a v(android.view.View r2) {
            r0 = 2131034174(0x7f05003e, float:1.7678858E38)
            java.lang.Object r1 = r2.getTag(r0)
            b1.a r1 = (b1.C0278a) r1
            if (r1 != 0) goto L13
            b1.a r1 = new b1.a
            r1.<init>()
            r2.setTag(r0, r1)
        L13:
            return r1
    }

    public static v1.d w(v1.d r2) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            boolean r0 = r2 instanceof x1.c
            if (r0 == 0) goto Ld
            r0 = r2
            x1.c r0 = (x1.c) r0
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 == 0) goto L2e
            v1.d r2 = r0.f7893f
            if (r2 != 0) goto L2e
            v1.i r2 = r0.l()
            v1.e r1 = v1.e.f7353d
            v1.g r2 = r2.j(r1)
            v1.f r2 = (v1.f) r2
            if (r2 == 0) goto L2a
            M1.s r2 = (M1.AbstractC0152s) r2
            R1.g r1 = new R1.g
            r1.<init>(r2, r0)
            goto L2b
        L2a:
            r1 = r0
        L2b:
            r0.f7893f = r1
            r2 = r1
        L2e:
            return r2
    }

    public static final boolean x(Y.g r6) {
            long r0 = r6.f3107e
            float r0 = Y.a.b(r0)
            long r1 = r6.f3107e
            float r3 = Y.a.c(r1)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L60
            float r0 = Y.a.b(r1)
            long r3 = r6.f3108f
            float r5 = Y.a.b(r3)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L60
            float r0 = Y.a.b(r1)
            float r3 = Y.a.c(r3)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L60
            float r0 = Y.a.b(r1)
            long r3 = r6.f3109g
            float r5 = Y.a.b(r3)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L60
            float r0 = Y.a.b(r1)
            float r3 = Y.a.c(r3)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L60
            float r0 = Y.a.b(r1)
            long r3 = r6.f3110h
            float r6 = Y.a.b(r3)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 != 0) goto L60
            float r6 = Y.a.b(r1)
            float r0 = Y.a.c(r3)
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 != 0) goto L60
            r6 = 1
            goto L61
        L60:
            r6 = 0
        L61:
            return r6
    }

    public static r1.InterfaceC0862d y(kotlin.jvm.functions.Function0 r2) {
            r1.l r0 = r1.C0870l.f7017a
            r1.n r1 = new r1.n
            r1.<init>()
            D1.j r2 = (D1.j) r2
            r1.f7019d = r2
            r1.f7020e = r0
            return r1
    }

    public static r1.C0869k z(kotlin.jvm.functions.Function0 r1) {
            java.lang.String r0 = "initializer"
            D1.i.e(r1, r0)
            r1.k r0 = new r1.k
            r0.<init>(r1)
            return r0
    }

    public abstract void A(java.lang.Throwable r1);

    public abstract void B(c1.t r1);

    public abstract void D();
}
