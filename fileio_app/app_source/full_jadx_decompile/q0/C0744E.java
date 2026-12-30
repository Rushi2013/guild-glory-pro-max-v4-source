package q0;
/* renamed from: q0.E  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0744E {

    /* renamed from: a  reason: collision with root package name */
    public final o0.AbstractC0537M f6122a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f6123b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6124c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6125d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6126e;

    /* renamed from: f  reason: collision with root package name */
    public q0.InterfaceC0749a f6127f;

    /* renamed from: g  reason: collision with root package name */
    public final java.util.HashMap f6128g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f6129h;

    public C0744E(q0.InterfaceC0749a r1, int r2) {
            r0 = this;
            r0.f6129h = r2
            r0.<init>()
            o0.M r1 = (o0.AbstractC0537M) r1
            r0.f6122a = r1
            r1 = 1
            r0.f6123b = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f6128g = r1
            return
    }

    public static final void a(q0.C0744E r6, o0.C0560l r7, int r8, q0.Z r9) {
            r6.getClass()
            float r8 = (float) r8
            long r0 = Y.d.z(r8, r8)
        L8:
            int r8 = r6.f6129h
            switch(r8) {
                case 0: goto L2d;
                default: goto Ld;
            }
        Ld:
            q0.O r8 = r9.G0()
            D1.i.b(r8)
            long r2 = r8.f6213p
            r8 = 32
            long r4 = r2 >> r8
            int r8 = (int) r4
            float r8 = (float) r8
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            float r2 = (float) r2
            long r2 = Y.d.z(r8, r2)
            long r0 = Y.c.h(r2, r0)
            goto L34
        L2d:
            Z.L r8 = q0.Z.f6253H
            r8 = 1
            long r0 = r9.a1(r0, r8)
        L34:
            q0.Z r9 = r9.f6266q
            D1.i.b(r9)
            o0.M r8 = r6.f6122a
            q0.t r8 = r8.O()
            boolean r8 = r9.equals(r8)
            if (r8 != 0) goto L59
            java.util.Map r8 = r6.b(r9)
            boolean r8 = r8.containsKey(r7)
            if (r8 == 0) goto L8
            int r8 = r6.c(r9, r7)
            float r8 = (float) r8
            long r0 = Y.d.z(r8, r8)
            goto L8
        L59:
            boolean r8 = r7 instanceof o0.C0560l
            if (r8 == 0) goto L62
            float r8 = Y.c.e(r0)
            goto L66
        L62:
            float r8 = Y.c.d(r0)
        L66:
            int r8 = java.lang.Math.round(r8)
            java.util.HashMap r6 = r6.f6128g
            boolean r9 = r6.containsKey(r7)
            if (r9 == 0) goto Lb9
            java.lang.String r9 = "<this>"
            D1.i.e(r6, r9)
            java.lang.Object r9 = r6.get(r7)
            if (r9 != 0) goto L9d
            boolean r0 = r6.containsKey(r7)
            if (r0 == 0) goto L84
            goto L9d
        L84:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Key "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = " is missing in the map."
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
        L9d:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            o0.l r0 = o0.AbstractC0551c.f5263a
            D1.g r0 = r7.f5277a
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            java.lang.Object r8 = r0.invoke(r9, r8)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
        Lb9:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r6.put(r7, r8)
            return
    }

    public final java.util.Map b(q0.Z r2) {
            r1 = this;
            int r0 = r1.f6129h
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            q0.O r2 = r2.G0()
            D1.i.b(r2)
            o0.F r2 = r2.r0()
            java.util.Map r2 = r2.i()
            return r2
        L15:
            o0.F r2 = r2.r0()
            java.util.Map r2 = r2.i()
            return r2
    }

    public final int c(q0.Z r2, o0.C0560l r3) {
            r1 = this;
            int r0 = r1.f6129h
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            q0.O r2 = r2.G0()
            D1.i.b(r2)
            int r2 = r2.m0(r3)
            return r2
        L11:
            int r2 = r2.m0(r3)
            return r2
    }

    public final boolean d() {
            r1 = this;
            boolean r0 = r1.f6124c
            if (r0 != 0) goto Lf
            boolean r0 = r1.f6125d
            if (r0 != 0) goto Lf
            boolean r0 = r1.f6126e
            if (r0 == 0) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            return r0
    }

    public final boolean e() {
            r1 = this;
            r1.h()
            q0.a r0 = r1.f6127f
            if (r0 == 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public final void f() {
            r3 = this;
            r0 = 1
            r3.f6123b = r0
            o0.M r0 = r3.f6122a
            q0.a r1 = r0.f()
            if (r1 != 0) goto Lc
            return
        Lc:
            boolean r2 = r3.f6124c
            if (r2 != 0) goto L11
            goto L14
        L11:
            r1.requestLayout()
        L14:
            boolean r2 = r3.f6125d
            if (r2 == 0) goto L1b
            r0.P()
        L1b:
            boolean r2 = r3.f6126e
            if (r2 == 0) goto L22
            r0.requestLayout()
        L22:
            q0.E r0 = r1.i()
            r0.f()
            return
    }

    public final void g() {
            r3 = this;
            java.util.HashMap r0 = r3.f6128g
            r0.clear()
            A.h0 r1 = new A.h0
            r2 = 25
            r1.<init>(r2, r3)
            o0.M r2 = r3.f6122a
            r2.G(r1)
            q0.t r1 = r2.O()
            java.util.Map r1 = r3.b(r1)
            r0.putAll(r1)
            r0 = 0
            r3.f6123b = r0
            return
    }

    public final void h() {
            r2 = this;
            boolean r0 = r2.d()
            o0.M r1 = r2.f6122a
            if (r0 == 0) goto L9
            goto L51
        L9:
            q0.a r0 = r1.f()
            if (r0 != 0) goto L10
            return
        L10:
            q0.E r0 = r0.i()
            q0.a r1 = r0.f6127f
            if (r1 == 0) goto L23
            q0.E r0 = r1.i()
            boolean r0 = r0.d()
            if (r0 == 0) goto L23
            goto L51
        L23:
            q0.a r0 = r2.f6127f
            if (r0 == 0) goto L53
            q0.E r1 = r0.i()
            boolean r1 = r1.d()
            if (r1 == 0) goto L32
            goto L53
        L32:
            q0.a r1 = r0.f()
            if (r1 == 0) goto L41
            q0.E r1 = r1.i()
            if (r1 == 0) goto L41
            r1.h()
        L41:
            q0.a r0 = r0.f()
            if (r0 == 0) goto L50
            q0.E r0 = r0.i()
            if (r0 == 0) goto L50
            q0.a r1 = r0.f6127f
            goto L51
        L50:
            r1 = 0
        L51:
            r2.f6127f = r1
        L53:
            return
    }
}
