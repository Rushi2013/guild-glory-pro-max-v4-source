package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a0 {

    /* renamed from: a  reason: collision with root package name */
    public final long f5009a;

    /* renamed from: b  reason: collision with root package name */
    public final r.H f5010b;

    public a0() {
            r4 = this;
            r0 = 4284900966(0xff666666, double:2.117022363E-314)
            long r0 = Z.J.d(r0)
            r2 = 0
            float r2 = (float) r2
            r.H r3 = new r.H
            r3.<init>(r2, r2, r2, r2)
            r4.<init>()
            r4.f5009a = r0
            r4.f5010b = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            if (r8 == 0) goto Lb
            java.lang.Class r1 = r8.getClass()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            java.lang.Class<n.a0> r2 = n.a0.class
            boolean r1 = r2.equals(r1)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration"
            D1.i.c(r8, r1)
            n.a0 r8 = (n.a0) r8
            long r3 = r7.f5009a
            long r5 = r8.f5009a
            boolean r1 = Z.C0218t.c(r3, r5)
            if (r1 != 0) goto L28
            return r2
        L28:
            r.H r1 = r7.f5010b
            r.H r8 = r8.f5010b
            boolean r8 = D1.i.a(r1, r8)
            if (r8 != 0) goto L33
            return r2
        L33:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r2.f5009a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            r.H r1 = r2.f5010b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OverscrollConfiguration(glowColor="
            r0.<init>(r1)
            long r1 = r4.f5009a
            java.lang.String r3 = ", drawPadding="
            A.AbstractC0016m.l(r1, r0, r3)
            r.H r1 = r4.f5010b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
