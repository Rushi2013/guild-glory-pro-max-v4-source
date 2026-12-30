package l0;
/* renamed from: l0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0445b {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4624a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4625b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4626c;

    /* renamed from: d  reason: collision with root package name */
    public final l0.C0444a[] f4627d;

    /* renamed from: e  reason: collision with root package name */
    public int f4628e;

    /* renamed from: f  reason: collision with root package name */
    public final float[] f4629f;

    /* renamed from: g  reason: collision with root package name */
    public final float[] f4630g;

    /* renamed from: h  reason: collision with root package name */
    public final float[] f4631h;

    public C0445b() {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f4624a = r0
            r0 = 1
            r3.f4625b = r0
            int r1 = m.AbstractC0457g.c(r0)
            r2 = 3
            if (r1 == 0) goto L1a
            if (r1 != r0) goto L14
            r0 = 2
            goto L1b
        L14:
            M1.o r0 = new M1.o
            r0.<init>()
            throw r0
        L1a:
            r0 = r2
        L1b:
            r3.f4626c = r0
            r0 = 20
            l0.a[] r1 = new l0.C0444a[r0]
            r3.f4627d = r1
            float[] r1 = new float[r0]
            r3.f4629f = r1
            float[] r0 = new float[r0]
            r3.f4630g = r0
            float[] r0 = new float[r2]
            r3.f4631h = r0
            return
    }

    public final void a(float r4, long r5) {
            r3 = this;
            int r0 = r3.f4628e
            int r0 = r0 + 1
            int r0 = r0 % 20
            r3.f4628e = r0
            l0.a[] r1 = r3.f4627d
            r2 = r1[r0]
            if (r2 != 0) goto L1a
            l0.a r2 = new l0.a
            r2.<init>()
            r2.f4622a = r5
            r2.f4623b = r4
            r1[r0] = r2
            goto L1e
        L1a:
            r2.f4622a = r5
            r2.f4623b = r4
        L1e:
            return
    }

    public final float b(float r19) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 <= 0) goto Lfb
            int r3 = r0.f4628e
            l0.a[] r4 = r0.f4627d
            r5 = r4[r3]
            if (r5 != 0) goto L14
            r3 = r2
            goto Lde
        L14:
            r6 = 0
            r7 = r5
        L16:
            r8 = r4[r3]
            boolean r10 = r0.f4624a
            int r11 = r0.f4625b
            float[] r12 = r0.f4629f
            float[] r13 = r0.f4630g
            if (r8 != 0) goto L25
            r17 = r10
            goto L66
        L25:
            long r14 = r5.f4622a
            r16 = r3
            long r2 = r8.f4622a
            long r14 = r14 - r2
            float r14 = (float) r14
            r17 = r10
            long r9 = r7.f4622a
            long r2 = r2 - r9
            long r2 = java.lang.Math.abs(r2)
            float r2 = (float) r2
            r3 = 1
            if (r11 == r3) goto L3f
            if (r17 == 0) goto L3d
            goto L3f
        L3d:
            r7 = r5
            goto L40
        L3f:
            r7 = r8
        L40:
            r3 = 1120403456(0x42c80000, float:100.0)
            int r3 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r3 > 0) goto L66
            r3 = 1109393408(0x42200000, float:40.0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L4d
            goto L66
        L4d:
            float r2 = r8.f4623b
            r12[r6] = r2
            float r2 = -r14
            r13[r6] = r2
            r2 = 20
            if (r16 != 0) goto L5b
            r3 = r2
        L59:
            r8 = 1
            goto L5e
        L5b:
            r3 = r16
            goto L59
        L5e:
            int r3 = r3 - r8
            int r6 = r6 + 1
            if (r6 < r2) goto L64
            goto L66
        L64:
            r2 = 0
            goto L16
        L66:
            int r2 = r0.f4626c
            if (r6 < r2) goto Ldc
            int r2 = m.AbstractC0457g.c(r11)
            if (r2 == 0) goto Lcc
            r3 = 1
            if (r2 != r3) goto Lc6
            int r6 = r6 - r3
            r2 = r13[r6]
            r3 = r6
            r4 = 0
        L78:
            r5 = 2
            if (r3 <= 0) goto Lb4
            int r7 = r3 + (-1)
            r8 = r13[r7]
            int r9 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r9 != 0) goto L84
            goto Lb0
        L84:
            if (r17 == 0) goto L8a
            r7 = r12[r7]
            float r7 = -r7
            goto L90
        L8a:
            r9 = r12[r3]
            r7 = r12[r7]
            float r7 = r9 - r7
        L90:
            float r2 = r2 - r8
            float r7 = r7 / r2
            float r2 = java.lang.Math.signum(r4)
            float r5 = (float) r5
            float r9 = java.lang.Math.abs(r4)
            float r9 = r9 * r5
            double r9 = (double) r9
            double r9 = java.lang.Math.sqrt(r9)
            float r5 = (float) r9
            float r2 = r2 * r5
            float r2 = r7 - r2
            float r5 = java.lang.Math.abs(r7)
            float r5 = r5 * r2
            float r4 = r4 + r5
            if (r3 != r6) goto Lb0
            r2 = 1056964608(0x3f000000, float:0.5)
            float r4 = r4 * r2
        Lb0:
            int r3 = r3 + (-1)
            r2 = r8
            goto L78
        Lb4:
            float r2 = java.lang.Math.signum(r4)
            float r3 = (float) r5
            float r4 = java.lang.Math.abs(r4)
            float r4 = r4 * r3
            double r3 = (double) r4
            double r3 = java.lang.Math.sqrt(r3)
            float r3 = (float) r3
            float r2 = r2 * r3
            goto Ld6
        Lc6:
            M1.o r1 = new M1.o
            r1.<init>()
            throw r1
        Lcc:
            float[] r2 = r0.f4631h     // Catch: java.lang.IllegalArgumentException -> Ld5
            Y.h.C(r13, r12, r6, r2)     // Catch: java.lang.IllegalArgumentException -> Ld5
            r3 = 1
            r2 = r2[r3]     // Catch: java.lang.IllegalArgumentException -> Ld5
            goto Ld6
        Ld5:
            r2 = 0
        Ld6:
            r3 = 1000(0x3e8, float:1.401E-42)
            float r3 = (float) r3
            float r2 = r2 * r3
        Lda:
            r3 = 0
            goto Lde
        Ldc:
            r2 = 0
            goto Lda
        Lde:
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 != 0) goto Le3
            goto Le9
        Le3:
            boolean r4 = java.lang.Float.isNaN(r2)
            if (r4 == 0) goto Leb
        Le9:
            r2 = r3
            goto Lfa
        Leb:
            int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r3 <= 0) goto Lf4
            float r2 = a.AbstractC0220a.r(r2, r1)
            goto Lfa
        Lf4:
            float r1 = -r1
            int r3 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r3 >= 0) goto Lfa
            r2 = r1
        Lfa:
            return r2
        Lfb:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "maximumVelocity should be a positive value. You specified="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            Y.h.I(r1)
            r1 = 0
            throw r1
    }
}
