package o0;
/* renamed from: o0.z  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0574z implements o0.InterfaceC0543T {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o0.C0525A f5309a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5310b;

    public C0574z(o0.C0525A r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f5309a = r1
            r0.f5310b = r2
            return
    }

    @Override // o0.InterfaceC0543T
    public final void a() {
            r6 = this;
            o0.A r0 = r6.f5309a
            r0.e()
            java.util.HashMap r1 = r0.f5222m
            java.lang.Object r2 = r6.f5310b
            java.lang.Object r1 = r1.remove(r2)
            q0.D r1 = (q0.C0743D) r1
            if (r1 == 0) goto L68
            int r2 = r0.f5227r
            if (r2 <= 0) goto L60
            q0.D r2 = r0.f5213d
            java.util.List r3 = r2.p()
            I.a r3 = (I.a) r3
            I.d r3 = r3.f1747d
            int r1 = r3.j(r1)
            java.util.List r3 = r2.p()
            I.a r3 = (I.a) r3
            I.d r3 = r3.f1747d
            int r3 = r3.f1755f
            int r4 = r0.f5227r
            int r3 = r3 - r4
            if (r1 < r3) goto L58
            int r3 = r0.f5226q
            r5 = 1
            int r3 = r3 + r5
            r0.f5226q = r3
            int r4 = r4 + (-1)
            r0.f5227r = r4
            java.util.List r3 = r2.p()
            I.a r3 = (I.a) r3
            I.d r3 = r3.f1747d
            int r3 = r3.f1755f
            int r4 = r0.f5227r
            int r3 = r3 - r4
            int r4 = r0.f5226q
            int r3 = r3 - r4
            r2.f6109n = r5
            r2.H(r1, r3, r5)
            r1 = 0
            r2.f6109n = r1
            r0.d(r3)
            goto L68
        L58:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Item is not in pre-composed item range"
            r0.<init>(r1)
            throw r0
        L60:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No pre-composed items to dispose"
            r0.<init>(r1)
            throw r0
        L68:
            return
    }

    @Override // o0.InterfaceC0543T
    public final void b(long r4, int r6) {
            r3 = this;
            o0.A r0 = r3.f5309a
            java.util.HashMap r1 = r0.f5222m
            java.lang.Object r2 = r3.f5310b
            java.lang.Object r1 = r1.get(r2)
            q0.D r1 = (q0.C0743D) r1
            if (r1 == 0) goto L6f
            boolean r2 = r1.D()
            if (r2 == 0) goto L6f
            java.util.List r2 = r1.n()
            I.a r2 = (I.a) r2
            I.d r2 = r2.f1747d
            int r2 = r2.f1755f
            if (r6 < 0) goto L4e
            if (r6 >= r2) goto L4e
            boolean r2 = r1.E()
            if (r2 != 0) goto L46
            r2 = 1
            q0.D r0 = r0.f5213d
            r0.f6109n = r2
            q0.f0 r2 = q0.AbstractC0746G.a(r1)
            java.util.List r1 = r1.n()
            I.a r1 = (I.a) r1
            java.lang.Object r6 = r1.get(r6)
            q0.D r6 = (q0.C0743D) r6
            r0.w r2 = (r0.C0851w) r2
            r2.u(r6, r4)
            r4 = 0
            r0.f6109n = r4
            goto L6f
        L46:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Pre-measure called on node that is not placed"
            r4.<init>(r5)
            throw r4
        L4e:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Index ("
            r5.<init>(r0)
            r5.append(r6)
            java.lang.String r6 = ") is out of bound of [0, "
            r5.append(r6)
            r5.append(r2)
            r6 = 41
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L6f:
            return
    }

    @Override // o0.InterfaceC0543T
    public final void c(k0.C0404l r13) {
            r12 = this;
            o0.A r0 = r12.f5309a
            java.util.HashMap r0 = r0.f5222m
            java.lang.Object r1 = r12.f5310b
            java.lang.Object r0 = r0.get(r1)
            q0.D r0 = (q0.C0743D) r0
            if (r0 == 0) goto Lc0
            G.t r0 = r0.f6120y
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r0.f1561f
            S.p r0 = (S.p) r0
            if (r0 == 0) goto Lc0
            S.p r0 = r0.f2861d
            boolean r1 = r0.f2873p
            r2 = 0
            if (r1 == 0) goto Lba
            I.d r1 = new I.d
            r3 = 16
            S.p[] r4 = new S.p[r3]
            r1.<init>(r4)
            S.p r4 = r0.f2866i
            if (r4 != 0) goto L30
            q0.AbstractC0754f.b(r1, r0)
            goto L33
        L30:
            r1.b(r4)
        L33:
            boolean r0 = r1.l()
            if (r0 == 0) goto Lc0
            int r0 = r1.f1755f
            r4 = 1
            int r0 = r0 - r4
            java.lang.Object r0 = r1.n(r0)
            S.p r0 = (S.p) r0
            int r5 = r0.f2864g
            r6 = 262144(0x40000, float:3.67342E-40)
            r5 = r5 & r6
            if (r5 == 0) goto Lb5
            r5 = r0
        L4b:
            if (r5 == 0) goto Lb5
            int r7 = r5.f2863f
            r7 = r7 & r6
            if (r7 == 0) goto Lb2
            r8 = r2
            r7 = r5
        L54:
            if (r7 == 0) goto Lb2
            boolean r9 = r7 instanceof q0.p0
            if (r9 == 0) goto L79
            q0.p0 r7 = (q0.p0) r7
            java.lang.Object r9 = r7.t()
            java.lang.String r10 = "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode"
            boolean r9 = r10.equals(r9)
            q0.o0 r10 = q0.o0.f6332e
            if (r9 == 0) goto L6f
            r13.invoke(r7)
            r7 = r10
            goto L71
        L6f:
            q0.o0 r7 = q0.o0.f6331d
        L71:
            q0.o0 r9 = q0.o0.f6333f
            if (r7 != r9) goto L76
            goto Lc0
        L76:
            if (r7 == r10) goto L33
            goto Lad
        L79:
            int r9 = r7.f2863f
            r9 = r9 & r6
            if (r9 == 0) goto Lad
            boolean r9 = r7 instanceof q0.AbstractC0761m
            if (r9 == 0) goto Lad
            r9 = r7
            q0.m r9 = (q0.AbstractC0761m) r9
            S.p r9 = r9.f6326r
            r10 = 0
        L88:
            if (r9 == 0) goto Laa
            int r11 = r9.f2863f
            r11 = r11 & r6
            if (r11 == 0) goto La7
            int r10 = r10 + 1
            if (r10 != r4) goto L95
            r7 = r9
            goto La7
        L95:
            if (r8 != 0) goto L9e
            I.d r8 = new I.d
            S.p[] r11 = new S.p[r3]
            r8.<init>(r11)
        L9e:
            if (r7 == 0) goto La4
            r8.b(r7)
            r7 = r2
        La4:
            r8.b(r9)
        La7:
            S.p r9 = r9.f2866i
            goto L88
        Laa:
            if (r10 != r4) goto Lad
            goto L54
        Lad:
            S.p r7 = q0.AbstractC0754f.f(r8)
            goto L54
        Lb2:
            S.p r5 = r5.f2866i
            goto L4b
        Lb5:
            q0.AbstractC0754f.b(r1, r0)
            goto L33
        Lba:
            java.lang.String r13 = "visitSubtreeIf called on an unattached node"
            Y.h.I(r13)
            throw r2
        Lc0:
            return
    }

    @Override // o0.InterfaceC0543T
    public final int d() {
            r2 = this;
            o0.A r0 = r2.f5309a
            java.util.HashMap r0 = r0.f5222m
            java.lang.Object r1 = r2.f5310b
            java.lang.Object r0 = r0.get(r1)
            q0.D r0 = (q0.C0743D) r0
            if (r0 == 0) goto L19
            java.util.List r0 = r0.n()
            I.a r0 = (I.a) r0
            I.d r0 = r0.f1747d
            int r0 = r0.f1755f
            goto L1a
        L19:
            r0 = 0
        L1a:
            return r0
    }
}
