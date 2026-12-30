package l;
/* renamed from: l.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0440n implements o0.InterfaceC0529E {

    /* renamed from: a  reason: collision with root package name */
    public final l.r f4588a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4589b;

    public C0440n(l.r r1) {
            r0 = this;
            r0.<init>()
            r0.f4588a = r1
            return
    }

    @Override // o0.InterfaceC0529E
    public final int a(o0.InterfaceC0561m r6, java.util.List r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L38
        L9:
            java.lang.Object r6 = r7.get(r0)
            o0.D r6 = (o0.InterfaceC0528D) r6
            int r6 = r6.N(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = s1.m.G(r7)
            r2 = 1
            if (r2 > r1) goto L38
        L1e:
            java.lang.Object r3 = r7.get(r2)
            o0.D r3 = (o0.InterfaceC0528D) r3
            int r3 = r3.N(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L33
            r6 = r3
        L33:
            if (r2 == r1) goto L38
            int r2 = r2 + 1
            goto L1e
        L38:
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
        L3e:
            return r0
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r8, java.util.List r9, long r10) {
            r7 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r9.size()
            r0.<init>(r1)
            int r1 = r9.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L21
            java.lang.Object r4 = r9.get(r3)
            o0.D r4 = (o0.InterfaceC0528D) r4
            o0.M r4 = r4.a(r10)
            r0.add(r4)
            int r3 = r3 + 1
            goto Lf
        L21:
            boolean r9 = r0.isEmpty()
            r10 = 1
            r11 = 0
            if (r9 == 0) goto L2b
            r9 = r11
            goto L4d
        L2b:
            java.lang.Object r9 = r0.get(r2)
            r1 = r9
            o0.M r1 = (o0.AbstractC0537M) r1
            int r1 = r1.f5239d
            int r3 = s1.m.G(r0)
            if (r10 > r3) goto L4d
            r4 = r10
        L3b:
            java.lang.Object r5 = r0.get(r4)
            r6 = r5
            o0.M r6 = (o0.AbstractC0537M) r6
            int r6 = r6.f5239d
            if (r1 >= r6) goto L48
            r9 = r5
            r1 = r6
        L48:
            if (r4 == r3) goto L4d
            int r4 = r4 + 1
            goto L3b
        L4d:
            o0.M r9 = (o0.AbstractC0537M) r9
            if (r9 == 0) goto L54
            int r9 = r9.f5239d
            goto L55
        L54:
            r9 = r2
        L55:
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L5c
            goto L7e
        L5c:
            java.lang.Object r11 = r0.get(r2)
            r1 = r11
            o0.M r1 = (o0.AbstractC0537M) r1
            int r1 = r1.f5240e
            int r3 = s1.m.G(r0)
            if (r10 > r3) goto L7e
            r4 = r10
        L6c:
            java.lang.Object r5 = r0.get(r4)
            r6 = r5
            o0.M r6 = (o0.AbstractC0537M) r6
            int r6 = r6.f5240e
            if (r1 >= r6) goto L79
            r11 = r5
            r1 = r6
        L79:
            if (r4 == r3) goto L7e
            int r4 = r4 + 1
            goto L6c
        L7e:
            o0.M r11 = (o0.AbstractC0537M) r11
            if (r11 == 0) goto L84
            int r2 = r11.f5240e
        L84:
            boolean r11 = r8.A()
            l.r r1 = r7.f4588a
            if (r11 == 0) goto L9d
            r7.f4589b = r10
            G.j0 r10 = r1.f4596a
            long r3 = i0.c.c(r9, r2)
            L0.j r11 = new L0.j
            r11.<init>(r3)
            r10.setValue(r11)
            goto Laf
        L9d:
            boolean r10 = r7.f4589b
            if (r10 != 0) goto Laf
            G.j0 r10 = r1.f4596a
            long r3 = i0.c.c(r9, r2)
            L0.j r11 = new L0.j
            r11.<init>(r3)
            r10.setValue(r11)
        Laf:
            A.S r10 = new A.S
            r11 = 3
            r10.<init>(r11, r0)
            s1.u r11 = s1.u.f7170d
            o0.F r8 = r8.s(r9, r2, r11, r10)
            return r8
    }

    @Override // o0.InterfaceC0529E
    public final int f(o0.InterfaceC0561m r6, java.util.List r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L38
        L9:
            java.lang.Object r6 = r7.get(r0)
            o0.D r6 = (o0.InterfaceC0528D) r6
            int r6 = r6.c(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = s1.m.G(r7)
            r2 = 1
            if (r2 > r1) goto L38
        L1e:
            java.lang.Object r3 = r7.get(r2)
            o0.D r3 = (o0.InterfaceC0528D) r3
            int r3 = r3.c(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L33
            r6 = r3
        L33:
            if (r2 == r1) goto L38
            int r2 = r2 + 1
            goto L1e
        L38:
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
        L3e:
            return r0
    }

    @Override // o0.InterfaceC0529E
    public final int g(o0.InterfaceC0561m r6, java.util.List r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L38
        L9:
            java.lang.Object r6 = r7.get(r0)
            o0.D r6 = (o0.InterfaceC0528D) r6
            int r6 = r6.R(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = s1.m.G(r7)
            r2 = 1
            if (r2 > r1) goto L38
        L1e:
            java.lang.Object r3 = r7.get(r2)
            o0.D r3 = (o0.InterfaceC0528D) r3
            int r3 = r3.R(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L33
            r6 = r3
        L33:
            if (r2 == r1) goto L38
            int r2 = r2 + 1
            goto L1e
        L38:
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
        L3e:
            return r0
    }

    @Override // o0.InterfaceC0529E
    public final int h(o0.InterfaceC0561m r6, java.util.List r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L38
        L9:
            java.lang.Object r6 = r7.get(r0)
            o0.D r6 = (o0.InterfaceC0528D) r6
            int r6 = r6.Q(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r1 = s1.m.G(r7)
            r2 = 1
            if (r2 > r1) goto L38
        L1e:
            java.lang.Object r3 = r7.get(r2)
            o0.D r3 = (o0.InterfaceC0528D) r3
            int r3 = r3.Q(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L33
            r6 = r3
        L33:
            if (r2 == r1) goto L38
            int r2 = r2 + 1
            goto L1e
        L38:
            if (r6 == 0) goto L3e
            int r0 = r6.intValue()
        L3e:
            return r0
    }
}
