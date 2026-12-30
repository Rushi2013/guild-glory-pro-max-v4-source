package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.x f1711c = null;

    static {
            H.x r0 = new H.x
            r1 = 0
            r2 = 2
            r3 = 1
            r0.<init>(r3, r1, r2)
            H.x.f1711c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r8, F0.n r9, G.H0 r10, G.C0120t r11) {
            r7 = this;
            r9 = 0
            int r8 = r8.c(r9)
            int r0 = r10.o()
            int r1 = r10.f1369v
            int[] r2 = r10.f1349b
            int r3 = r10.p(r1)
            int r2 = r10.E(r2, r3)
            int[] r3 = r10.f1349b
            r4 = 1
            int r1 = r1 + r4
            int r1 = r10.p(r1)
            int r1 = r10.f(r3, r1)
            int r3 = r1 - r8
            int r2 = java.lang.Math.max(r2, r3)
        L27:
            if (r2 >= r1) goto L4c
            java.lang.Object[] r3 = r10.f1350c
            int r5 = r10.g(r2)
            r3 = r3[r5]
            boolean r5 = r3 instanceof G.B0
            if (r5 == 0) goto L40
            int r5 = r0 - r2
            G.B0 r3 = (G.B0) r3
            G.A0 r3 = r3.f1300a
            r6 = -1
            r11.h(r3, r5, r6, r6)
            goto L49
        L40:
            boolean r5 = r3 instanceof G.C0119s0
            if (r5 == 0) goto L49
            G.s0 r3 = (G.C0119s0) r3
            r3.d()
        L49:
            int r2 = r2 + 1
            goto L27
        L4c:
            if (r8 <= 0) goto L50
            r11 = r4
            goto L51
        L50:
            r11 = r9
        L51:
            G.C0089d.O(r11)
            int r11 = r10.f1369v
            int[] r0 = r10.f1349b
            int r1 = r10.p(r11)
            int r0 = r10.E(r0, r1)
            int[] r1 = r10.f1349b
            int r2 = r11 + 1
            int r2 = r10.p(r2)
            int r1 = r10.f(r1, r2)
            int r1 = r1 - r8
            if (r1 < r0) goto L70
            r9 = r4
        L70:
            G.C0089d.O(r9)
            r10.C(r1, r8, r11)
            int r9 = r10.f1356i
            if (r9 < r0) goto L7d
            int r9 = r9 - r8
            r10.f1356i = r9
        L7d:
            return
    }

    @Override // H.C
    public final java.lang.String b(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "count"
            goto Le
        La:
            java.lang.String r2 = super.b(r2)
        Le:
            return r2
    }
}
