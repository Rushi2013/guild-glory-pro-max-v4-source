package l;
/* renamed from: l.L  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0426L {

    /* renamed from: a  reason: collision with root package name */
    public final l.C0420F f4549a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4550b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.Map f4551c;

    public /* synthetic */ C0426L(l.C0420F r3, Y.f r4, boolean r5, java.util.LinkedHashMap r6, int r7) {
            r2 = this;
            r0 = r7 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r0 = r7 & 8
            if (r0 == 0) goto Lb
            r4 = r1
        Lb:
            r0 = r7 & 16
            if (r0 == 0) goto L10
            r5 = 0
        L10:
            r7 = r7 & 32
            if (r7 == 0) goto L16
            s1.u r6 = s1.u.f7170d
        L16:
            r2.<init>(r3, r4, r5, r6)
            return
    }

    public C0426L(l.C0420F r1, Y.f r2, boolean r3, java.util.Map r4) {
            r0 = this;
            r0.<init>()
            r0.f4549a = r1
            r0.f4550b = r3
            r0.f4551c = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof l.C0426L
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l.L r5 = (l.C0426L) r5
            l.F r1 = r5.f4549a
            l.F r3 = r4.f4549a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            r1 = 0
            boolean r3 = D1.i.a(r1, r1)
            if (r3 != 0) goto L1f
            return r2
        L1f:
            boolean r1 = D1.i.a(r1, r1)
            if (r1 != 0) goto L26
            return r2
        L26:
            r1 = 0
            r3 = 0
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2f
            return r2
        L2f:
            boolean r1 = r4.f4550b
            boolean r3 = r5.f4550b
            if (r1 == r3) goto L36
            return r2
        L36:
            java.util.Map r1 = r4.f4551c
            java.util.Map r5 = r5.f4551c
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L41
            return r2
        L41:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            l.F r1 = r3.f4549a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 29791
            int r1 = r1 + r0
            r0 = 31
            int r1 = r1 * r0
            boolean r2 = r3.f4550b
            int r0 = A.AbstractC0016m.c(r1, r0, r2)
            java.util.Map r1 = r3.f4551c
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransitionData(fade="
            r0.<init>(r1)
            l.F r1 = r2.f4549a
            r0.append(r1)
            java.lang.String r1 = ", slide=null, changeSize=null, scale="
            r0.append(r1)
            r1 = 0
            r0.append(r1)
            java.lang.String r1 = ", hold="
            r0.append(r1)
            boolean r1 = r2.f4550b
            r0.append(r1)
            java.lang.String r1 = ", effectsMap="
            r0.append(r1)
            java.util.Map r1 = r2.f4551c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
