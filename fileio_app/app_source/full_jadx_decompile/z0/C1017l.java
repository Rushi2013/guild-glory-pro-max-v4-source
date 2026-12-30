package z0;
/* renamed from: z0.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1017l extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f8149e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float[] f8150f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ D1.r f8151g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ D1.q f8152h;

    public C1017l(long r1, float[] r3, D1.r r4, D1.q r5) {
            r0 = this;
            r0.f8149e = r1
            r0.f8150f = r3
            r0.f8151g = r4
            r0.f8152h = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r25) {
            r24 = this;
            r0 = r24
            r1 = r25
            z0.o r1 = (z0.o) r1
            int r2 = r1.f8164b
            long r3 = r0.f8149e
            int r5 = z0.C1002F.e(r3)
            if (r2 <= r5) goto L13
            int r2 = r1.f8164b
            goto L17
        L13:
            int r2 = z0.C1002F.e(r3)
        L17:
            int r5 = z0.C1002F.d(r3)
            int r6 = r1.f8165c
            if (r6 >= r5) goto L20
            goto L24
        L20:
            int r6 = z0.C1002F.d(r3)
        L24:
            int r2 = r1.b(r2)
            int r3 = r1.b(r6)
            long r2 = Y.f.e(r2, r3)
            D1.r r4 = r0.f8151g
            int r5 = r4.f941d
            z0.a r1 = r1.f8163a
            int r6 = z0.C1002F.e(r2)
            int r7 = z0.C1002F.d(r2)
            A0.H r8 = r1.f8117d
            android.text.Layout r9 = r8.f246f
            java.lang.CharSequence r10 = r9.getText()
            int r10 = r10.length()
            if (r6 < 0) goto L16d
            if (r6 >= r10) goto L165
            if (r7 <= r6) goto L15d
            if (r7 > r10) goto L155
            int r10 = r7 - r6
            int r10 = r10 * 4
            float[] r11 = r0.f8150f
            int r12 = r11.length
            int r12 = r12 - r5
            if (r12 < r10) goto L14d
            int r10 = r9.getLineForOffset(r6)
            int r12 = r7 + (-1)
            int r12 = r9.getLineForOffset(r12)
            A0.q r13 = new A0.q
            r13.<init>(r8)
            if (r10 > r12) goto L11d
        L6d:
            int r14 = r9.getLineStart(r10)
            int r15 = r8.f(r10)
            int r14 = java.lang.Math.max(r6, r14)
            int r15 = java.lang.Math.min(r7, r15)
            float r16 = r8.g(r10)
            float r17 = r8.e(r10)
            r25 = r5
            int r5 = r9.getParagraphDirection(r10)
            r18 = r6
            r6 = 1
            r19 = r7
            r7 = 0
            if (r5 != r6) goto L95
            r5 = r6
            goto L96
        L95:
            r5 = r7
        L96:
            r6 = r14
            r14 = r25
        L99:
            if (r6 >= r15) goto L10a
            boolean r20 = r9.isRtlCharAt(r6)
            if (r5 == 0) goto Lb6
            if (r20 != 0) goto Lb6
            r21 = r8
            r8 = 1
            float r20 = r13.a(r6, r7, r7, r8)
            int r7 = r6 + 1
            float r7 = r13.a(r7, r8, r8, r8)
            r8 = r7
            r22 = r9
            r7 = 0
            r9 = 1
            goto Lf3
        Lb6:
            r21 = r8
            if (r5 == 0) goto Ld3
            if (r20 == 0) goto Ld3
            r7 = 0
            float r8 = r13.a(r6, r7, r7, r7)
            r20 = r8
            int r8 = r6 + 1
            r22 = r9
            r9 = 1
            float r8 = r13.a(r8, r9, r9, r7)
            r23 = r20
            r20 = r8
            r8 = r23
            goto Lf3
        Ld3:
            r22 = r9
            r7 = 0
            r9 = 1
            if (r5 != 0) goto Le9
            if (r20 == 0) goto Le9
            float r8 = r13.a(r6, r7, r7, r9)
            int r7 = r6 + 1
            float r7 = r13.a(r7, r9, r9, r9)
            r20 = r7
            r7 = 0
            goto Lf3
        Le9:
            float r20 = r13.a(r6, r7, r7, r7)
            int r8 = r6 + 1
            float r8 = r13.a(r8, r9, r9, r7)
        Lf3:
            r11[r14] = r20
            int r20 = r14 + 1
            r11[r20] = r16
            int r20 = r14 + 2
            r11[r20] = r8
            int r8 = r14 + 3
            r11[r8] = r17
            int r14 = r14 + 4
            int r6 = r6 + 1
            r8 = r21
            r9 = r22
            goto L99
        L10a:
            r21 = r8
            r22 = r9
            if (r10 == r12) goto L11d
            int r10 = r10 + 1
            r5 = r14
            r6 = r18
            r7 = r19
            r8 = r21
            r9 = r22
            goto L6d
        L11d:
            int r5 = r4.f941d
            int r2 = z0.C1002F.c(r2)
            int r2 = r2 * 4
            int r2 = r2 + r5
            int r3 = r4.f941d
        L128:
            D1.q r5 = r0.f8152h
            if (r3 >= r2) goto L13f
            int r6 = r3 + 1
            r7 = r11[r6]
            float r5 = r5.f940d
            float r7 = r7 + r5
            r11[r6] = r7
            int r6 = r3 + 3
            r7 = r11[r6]
            float r7 = r7 + r5
            r11[r6] = r7
            int r3 = r3 + 4
            goto L128
        L13f:
            r4.f941d = r2
            float r2 = r5.f940d
            float r1 = r1.b()
            float r1 = r1 + r2
            r5.f940d = r1
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L14d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4"
            r1.<init>(r2)
            throw r1
        L155:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "endOffset must be smaller or equal to text length"
            r1.<init>(r2)
            throw r1
        L15d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "endOffset must be greater than startOffset"
            r1.<init>(r2)
            throw r1
        L165:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "startOffset must be less than text length"
            r1.<init>(r2)
            throw r1
        L16d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "startOffset must be > 0"
            r1.<init>(r2)
            throw r1
    }
}
