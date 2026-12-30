package r;
/* renamed from: r.q  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0801q implements o0.InterfaceC0529E {

    /* renamed from: a  reason: collision with root package name */
    public final S.i f6530a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f6531b;

    public C0801q(S.i r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f6530a = r1
            r0.f6531b = r2
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r18, java.util.List r19, long r20) {
            r17 = this;
            r7 = r18
            r2 = r19
            boolean r0 = r19.isEmpty()
            s1.u r8 = s1.u.f7170d
            if (r0 == 0) goto L1b
            int r0 = L0.a.j(r20)
            int r1 = L0.a.i(r20)
            r.l r2 = r.C0796l.f6509g
            o0.F r0 = r7.s(r0, r1, r8, r2)
            return r0
        L1b:
            r9 = r17
            boolean r0 = r9.f6531b
            if (r0 == 0) goto L24
            r0 = r20
            goto L30
        L24:
            r14 = 0
            r15 = 0
            r12 = 0
            r13 = 0
            r16 = 10
            r10 = r20
            long r0 = L0.a.a(r10, r12, r13, r14, r15, r16)
        L30:
            int r3 = r19.size()
            r4 = 1
            r5 = 0
            if (r3 != r4) goto L6d
            java.lang.Object r2 = r2.get(r5)
            o0.D r2 = (o0.InterfaceC0528D) r2
            java.lang.Object r3 = r2.t()
            boolean r3 = r3 instanceof r.C0795k
            o0.M r1 = r2.a(r0)
            int r0 = L0.a.j(r20)
            int r3 = r1.f5239d
            int r10 = java.lang.Math.max(r0, r3)
            int r0 = L0.a.i(r20)
            int r3 = r1.f5240e
            int r11 = java.lang.Math.max(r0, r3)
            r.o r12 = new r.o
            r0 = r12
            r3 = r18
            r4 = r10
            r5 = r11
            r6 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            o0.F r0 = r7.s(r10, r11, r8, r12)
            return r0
        L6d:
            int r3 = r19.size()
            o0.M[] r3 = new o0.AbstractC0537M[r3]
            D1.r r4 = new D1.r
            r4.<init>()
            int r6 = L0.a.j(r20)
            r4.f941d = r6
            D1.r r6 = new D1.r
            r6.<init>()
            int r10 = L0.a.i(r20)
            r6.f941d = r10
            int r10 = r19.size()
        L8d:
            if (r5 >= r10) goto Lb8
            java.lang.Object r11 = r2.get(r5)
            o0.D r11 = (o0.InterfaceC0528D) r11
            java.lang.Object r12 = r11.t()
            boolean r12 = r12 instanceof r.C0795k
            o0.M r11 = r11.a(r0)
            r3[r5] = r11
            int r12 = r4.f941d
            int r13 = r11.f5239d
            int r12 = java.lang.Math.max(r12, r13)
            r4.f941d = r12
            int r12 = r6.f941d
            int r11 = r11.f5240e
            int r11 = java.lang.Math.max(r12, r11)
            r6.f941d = r11
            int r5 = r5 + 1
            goto L8d
        Lb8:
            int r10 = r4.f941d
            int r11 = r6.f941d
            r.p r12 = new r.p
            r0 = r12
            r1 = r3
            r2 = r19
            r3 = r18
            r5 = r6
            r6 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            o0.F r0 = r7.s(r10, r11, r8, r12)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof r.C0801q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.q r5 = (r.C0801q) r5
            S.i r1 = r5.f6530a
            S.i r3 = r4.f6530a
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f6531b
            boolean r5 = r5.f6531b
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            S.i r0 = r2.f6530a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.f6531b
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BoxMeasurePolicy(alignment="
            r0.<init>(r1)
            S.i r1 = r2.f6530a
            r0.append(r1)
            java.lang.String r1 = ", propagateMinConstraints="
            r0.append(r1)
            boolean r1 = r2.f6531b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
