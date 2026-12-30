package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r0 implements o0.InterfaceC0565q {

    /* renamed from: a  reason: collision with root package name */
    public final w.n0 f7672a;

    /* renamed from: b  reason: collision with root package name */
    public final int f7673b;

    /* renamed from: c  reason: collision with root package name */
    public final F0.F f7674c;

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function0 f7675d;

    public r0(w.n0 r1, int r2, F0.F r3, kotlin.jvm.functions.Function0 r4) {
            r0 = this;
            r0.<init>()
            r0.f7672a = r1
            r0.f7673b = r2
            r0.f7674c = r3
            r0.f7675d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof w.r0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w.r0 r5 = (w.r0) r5
            w.n0 r1 = r5.f7672a
            w.n0 r3 = r4.f7672a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f7673b
            int r3 = r5.f7673b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            F0.F r1 = r4.f7674c
            F0.F r3 = r5.f7674c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            kotlin.jvm.functions.Function0 r1 = r4.f7675d
            kotlin.jvm.functions.Function0 r5 = r5.f7675d
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L34
            return r2
        L34:
            return r0
    }

    @Override // o0.InterfaceC0565q
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r9, o0.InterfaceC0528D r10, long r11) {
            r8 = this;
            r4 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            r3 = 0
            r6 = 7
            r0 = r11
            long r0 = L0.a.a(r0, r2, r3, r4, r5, r6)
            o0.M r5 = r10.a(r0)
            int r10 = r5.f5240e
            int r11 = L0.a.g(r11)
            int r10 = java.lang.Math.min(r10, r11)
            int r11 = r5.f5239d
            D.f r12 = new D.f
            r7 = 6
            r2 = r12
            r3 = r9
            r4 = r8
            r6 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            s1.u r0 = s1.u.f7170d
            o0.F r9 = r9.s(r11, r10, r0, r12)
            return r9
    }

    public final int hashCode() {
            r3 = this;
            w.n0 r0 = r3.f7672a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f7673b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            F0.F r2 = r3.f7674c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            kotlin.jvm.functions.Function0 r0 = r3.f7675d
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VerticalScrollLayoutModifier(scrollerPosition="
            r0.<init>(r1)
            w.n0 r1 = r2.f7672a
            r0.append(r1)
            java.lang.String r1 = ", cursorOffset="
            r0.append(r1)
            int r1 = r2.f7673b
            r0.append(r1)
            java.lang.String r1 = ", transformedText="
            r0.append(r1)
            F0.F r1 = r2.f7674c
            r0.append(r1)
            java.lang.String r1 = ", textLayoutResultProvider="
            r0.append(r1)
            kotlin.jvm.functions.Function0 r1 = r2.f7675d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
