package G;
/* renamed from: G.m0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0108m0 {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.ArrayList f1479a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1480b;

    /* renamed from: c  reason: collision with root package name */
    public int f1481c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.ArrayList f1482d;

    /* renamed from: e  reason: collision with root package name */
    public final j.r f1483e;

    /* renamed from: f  reason: collision with root package name */
    public final r1.C0869k f1484f;

    public C0108m0(int r6, java.util.ArrayList r7) {
            r5 = this;
            r5.<init>()
            r5.f1479a = r7
            r5.f1480b = r6
            r0 = 0
            if (r6 < 0) goto Lc
            r6 = 1
            goto Ld
        Lc:
            r6 = r0
        Ld:
            if (r6 == 0) goto L49
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.f1482d = r6
            j.r r6 = new j.r
            r6.<init>()
            int r7 = r7.size()
            r1 = r0
        L20:
            if (r0 >= r7) goto L3a
            java.util.ArrayList r2 = r5.f1479a
            java.lang.Object r2 = r2.get(r0)
            G.Q r2 = (G.Q) r2
            int r3 = r2.f1409c
            G.K r4 = new G.K
            int r2 = r2.f1410d
            r4.<init>(r0, r1, r2)
            r6.h(r3, r4)
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L20
        L3a:
            r5.f1483e = r6
            A.K r6 = new A.K
            r7 = 5
            r6.<init>(r7, r5)
            r1.k r6 = Y.h.z(r6)
            r5.f1484f = r6
            return
        L49:
            java.lang.String r6 = "Invalid start index"
            G.C0089d.R(r6)
            r6 = 0
            throw r6
    }

    public final boolean a(int r19, int r20) {
            r18 = this;
            r0 = r18
            r1 = r20
            j.r r2 = r0.f1483e
            r3 = r19
            java.lang.Object r3 = r2.e(r3)
            G.K r3 = (G.K) r3
            r4 = 0
            if (r3 == 0) goto L6f
            int r5 = r3.f1376b
            int r6 = r3.f1377c
            int r6 = r1 - r6
            r3.f1377c = r1
            if (r6 == 0) goto L6d
            java.lang.Object[] r1 = r2.f4297c
            long[] r2 = r2.f4295a
            int r7 = r2.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L6d
            r8 = r4
        L25:
            r9 = r2[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L68
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r4
        L3f:
            if (r13 >= r11) goto L66
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L62
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r1[r14]
            G.K r14 = (G.K) r14
            int r15 = r14.f1376b
            if (r15 < r5) goto L62
            boolean r15 = r14.equals(r3)
            if (r15 != 0) goto L62
            int r15 = r14.f1376b
            int r15 = r15 + r6
            if (r15 < 0) goto L62
            r14.f1376b = r15
        L62:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L3f
        L66:
            if (r11 != r12) goto L6d
        L68:
            if (r8 == r7) goto L6d
            int r8 = r8 + 1
            goto L25
        L6d:
            r1 = 1
            return r1
        L6f:
            return r4
    }
}
