package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class V {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f63a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f64b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f65c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f66d;

    public V() {
            r2 = this;
            r0 = 1
            r2.f63a = r0
            r2.<init>()
            long[] r0 = j.F.f4243a
            j.z r0 = new j.z
            r0.<init>()
            r2.f65c = r0
            I.d r0 = new I.d
            r1 = 16
            kotlin.jvm.functions.Function0[] r1 = new kotlin.jvm.functions.Function0[r1]
            r0.<init>(r1)
            r2.f66d = r0
            return
    }

    public V(boolean r2, A.r r3, A.C0019p r4) {
            r1 = this;
            r0 = 0
            r1.f63a = r0
            r1.<init>()
            r1.f64b = r2
            r1.f65c = r3
            r1.f66d = r4
            return
    }

    public static final void a(A.V r4) {
            java.lang.Object r0 = r4.f65c
            j.z r0 = (j.z) r0
            r0.a()
            r0 = 0
            r4.f64b = r0
            java.lang.Object r4 = r4.f66d
            I.d r4 = (I.d) r4
            int r1 = r4.f1755f
            if (r1 <= 0) goto L1f
            java.lang.Object[] r2 = r4.f1753d
        L14:
            r3 = r2[r0]
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r3.invoke()
            int r0 = r0 + 1
            if (r0 < r1) goto L14
        L1f:
            r4.g()
            return
    }

    public static final void b(A.V r15) {
            java.lang.Object r0 = r15.f65c
            j.z r0 = (j.z) r0
            java.lang.Object[] r1 = r0.f4336b
            long[] r2 = r0.f4335a
            int r3 = r2.length
            int r3 = r3 + (-2)
            r4 = 0
            if (r3 < 0) goto L63
            r5 = r4
        Lf:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L5e
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L29:
            if (r10 >= r8) goto L5c
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L58
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r1[r11]
            X.t r11 = (X.t) r11
            r11.getClass()
            A.V r12 = X.d.F(r11)
            java.lang.Object r12 = r12.f65c
            j.z r12 = (j.z) r12
            java.lang.Object r12 = r12.e(r11)
            X.s r12 = (X.s) r12
            if (r12 == 0) goto L51
            r11.f3083s = r12
            goto L58
        L51:
            java.lang.String r15 = "committing a node that was not updated in the current transaction"
            Y.h.J(r15)
            r15 = 0
            throw r15
        L58:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L29
        L5c:
            if (r8 != r9) goto L63
        L5e:
            if (r5 == r3) goto L63
            int r5 = r5 + 1
            goto Lf
        L63:
            r0.a()
            r15.f64b = r4
            java.lang.Object r15 = r15.f66d
            I.d r15 = (I.d) r15
            r15.g()
            return
    }

    public int c() {
            r2 = this;
            java.lang.Object r0 = r2.f66d
            A.p r0 = (A.C0019p) r0
            int r1 = r0.f176b
            int r0 = r0.f177c
            if (r1 >= r0) goto Lc
            r0 = 2
            goto L11
        Lc:
            if (r1 <= r0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 3
        L11:
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            int r0 = r3.f63a
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SingleSelectionLayout(isStartHandle="
            r0.<init>(r1)
            boolean r1 = r3.f64b
            r0.append(r1)
            java.lang.String r1 = ", crossed="
            r0.append(r1)
            int r1 = r3.c()
            r2 = 1
            if (r1 == r2) goto L31
            r2 = 2
            if (r1 == r2) goto L2e
            r2 = 3
            if (r1 == r2) goto L2b
            java.lang.String r1 = "null"
            goto L33
        L2b:
            java.lang.String r1 = "COLLAPSED"
            goto L33
        L2e:
            java.lang.String r1 = "NOT_CROSSED"
            goto L33
        L31:
            java.lang.String r1 = "CROSSED"
        L33:
            r0.append(r1)
            java.lang.String r1 = ", info=\n\t"
            r0.append(r1)
            java.lang.Object r1 = r3.f66d
            A.p r1 = (A.C0019p) r1
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
