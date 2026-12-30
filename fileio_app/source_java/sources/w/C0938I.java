package w;
/* renamed from: w.I  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0938I implements o0.InterfaceC0565q {

    /* renamed from: a  reason: collision with root package name */
    public final w.n0 f7381a;

    /* renamed from: b  reason: collision with root package name */
    public final int f7382b;

    /* renamed from: c  reason: collision with root package name */
    public final F0.F f7383c;

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function0 f7384d;

    public C0938I(w.n0 r1, int r2, F0.F r3, kotlin.jvm.functions.Function0 r4) {
            r0 = this;
            r0.<init>()
            r0.f7381a = r1
            r0.f7382b = r2
            r0.f7383c = r3
            r0.f7384d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof w.C0938I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w.I r5 = (w.C0938I) r5
            w.n0 r1 = r5.f7381a
            w.n0 r3 = r4.f7381a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f7382b
            int r3 = r5.f7382b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            F0.F r1 = r4.f7383c
            F0.F r3 = r5.f7383c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            kotlin.jvm.functions.Function0 r1 = r4.f7384d
            kotlin.jvm.functions.Function0 r5 = r5.f7384d
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L34
            return r2
        L34:
            return r0
    }

    @Override // o0.InterfaceC0565q
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r10, o0.InterfaceC0528D r11, long r12) {
            r9 = this;
            int r0 = L0.a.g(r12)
            int r0 = r11.Q(r0)
            int r1 = L0.a.h(r12)
            if (r0 >= r1) goto L10
            r0 = r12
            goto L1d
        L10:
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
            r8 = 13
            r2 = r12
            long r0 = L0.a.a(r2, r4, r5, r6, r7, r8)
        L1d:
            o0.M r5 = r11.a(r0)
            int r11 = r5.f5239d
            int r12 = L0.a.h(r12)
            int r11 = java.lang.Math.min(r11, r12)
            int r12 = r5.f5240e
            D.f r13 = new D.f
            r7 = 5
            r2 = r13
            r3 = r10
            r4 = r9
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            s1.u r0 = s1.u.f7170d
            o0.F r10 = r10.s(r11, r12, r0, r13)
            return r10
    }

    public final int hashCode() {
            r3 = this;
            w.n0 r0 = r3.f7381a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f7382b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            F0.F r2 = r3.f7383c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            kotlin.jvm.functions.Function0 r0 = r3.f7384d
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HorizontalScrollLayoutModifier(scrollerPosition="
            r0.<init>(r1)
            w.n0 r1 = r2.f7381a
            r0.append(r1)
            java.lang.String r1 = ", cursorOffset="
            r0.append(r1)
            int r1 = r2.f7382b
            r0.append(r1)
            java.lang.String r1 = ", transformedText="
            r0.append(r1)
            F0.F r1 = r2.f7383c
            r0.append(r1)
            java.lang.String r1 = ", textLayoutResultProvider="
            r0.append(r1)
            kotlin.jvm.functions.Function0 r1 = r2.f7384d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
