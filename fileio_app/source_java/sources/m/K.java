package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class K implements m.InterfaceC0471v {

    /* renamed from: a  reason: collision with root package name */
    public final m.J f4677a;

    public K(m.J r1) {
            r0 = this;
            r0.<init>()
            r0.f4677a = r1
            return
    }

    @Override // m.InterfaceC0459i
    public final /* bridge */ /* synthetic */ m.o0 a(y.s r1) {
            r0 = this;
            m.t0 r1 = r0.f(r1)
            return r1
    }

    @Override // m.InterfaceC0471v, m.InterfaceC0459i
    public final /* bridge */ /* synthetic */ m.p0 a(y.s r1) {
            r0 = this;
            m.t0 r1 = r0.f(r1)
            return r1
    }

    public final m.t0 f(y.s r21) {
            r20 = this;
            j.q r0 = new j.q
            r1 = r20
            m.J r2 = r1.f4677a
            j.r r3 = r2.f4676b
            int r4 = r3.f4299e
            int r4 = r4 + 2
            r0.<init>(r4)
            j.r r4 = new j.r
            int r5 = r3.f4299e
            r4.<init>(r5)
            int[] r5 = r3.f4296b
            java.lang.Object[] r6 = r3.f4297c
            long[] r7 = r3.f4295a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L90
            r10 = 0
        L22:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L92
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L3c:
            if (r15 >= r13) goto L88
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L78
            int r16 = r10 << 3
            int r16 = r16 + r15
            r9 = r5[r16]
            r16 = r6[r16]
            r14 = r16
            m.I r14 = (m.I) r14
            r0.a(r9)
            m.s0 r1 = new m.s0
            r16 = r5
            r19 = r6
            r5 = r21
            java.lang.Object r6 = r5.f7949e
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            java.lang.Float r5 = r14.f4672a
            java.lang.Object r5 = r6.invoke(r5)
            m.o r5 = (m.AbstractC0465o) r5
            m.w r6 = r14.f4673b
            int r14 = r14.f4674c
            r1.<init>(r5, r6, r14)
            r4.h(r9, r1)
            r1 = 8
            goto L7d
        L78:
            r16 = r5
            r19 = r6
            r1 = r14
        L7d:
            long r11 = r11 >> r1
            int r15 = r15 + 1
            r14 = r1
            r5 = r16
            r6 = r19
            r1 = r20
            goto L3c
        L88:
            r16 = r5
            r19 = r6
            r1 = r14
            if (r13 != r1) goto L90
            goto L96
        L90:
            r1 = 0
            goto La1
        L92:
            r16 = r5
            r19 = r6
        L96:
            if (r10 == r8) goto L90
            int r10 = r10 + 1
            r1 = r20
            r5 = r16
            r6 = r19
            goto L22
        La1:
            boolean r5 = r3.b(r1)
            if (r5 != 0) goto Ld7
            int r5 = r0.f4294b
            if (r5 < 0) goto Lc1
            r6 = 1
            int r5 = r5 + r6
            r0.b(r5)
            int[] r5 = r0.f4293a
            int r7 = r0.f4294b
            if (r7 == 0) goto Lb9
            s1.k.s0(r5, r5, r6, r1, r7)
        Lb9:
            r5[r1] = r1
            int r1 = r0.f4294b
            int r1 = r1 + r6
            r0.f4294b = r1
            goto Ld7
        Lc1:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Index 0 must be in 0.."
            r2.<init>(r3)
            int r0 = r0.f4294b
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        Ld7:
            int r1 = r2.f4675a
            boolean r1 = r3.b(r1)
            if (r1 != 0) goto Le4
            int r1 = r2.f4675a
            r0.a(r1)
        Le4:
            int r1 = r0.f4294b
            if (r1 != 0) goto Le9
            goto Lf4
        Le9:
            int[] r3 = r0.f4293a
            java.lang.String r5 = "<this>"
            D1.i.e(r3, r5)
            r5 = 0
            java.util.Arrays.sort(r3, r5, r1)
        Lf4:
            m.t0 r1 = new m.t0
            int r2 = r2.f4675a
            A.s r3 = m.AbstractC0473x.f4932c
            r1.<init>(r0, r4, r2, r3)
            return r1
    }
}
