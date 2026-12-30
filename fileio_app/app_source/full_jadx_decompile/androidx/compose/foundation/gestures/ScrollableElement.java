package androidx.compose.foundation.gestures;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class ScrollableElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final p.InterfaceC0658m0 f3447a;

    /* renamed from: b  reason: collision with root package name */
    public final p.EnumC0631N f3448b;

    /* renamed from: c  reason: collision with root package name */
    public final n.c0 f3449c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3450d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3451e;

    /* renamed from: f  reason: collision with root package name */
    public final p.C0657m f3452f;

    /* renamed from: g  reason: collision with root package name */
    public final q.C0735i f3453g;

    /* renamed from: h  reason: collision with root package name */
    public final p.InterfaceC0639d f3454h;

    public ScrollableElement(n.c0 r1, p.InterfaceC0639d r2, p.C0657m r3, p.EnumC0631N r4, p.InterfaceC0658m0 r5, q.C0735i r6, boolean r7, boolean r8) {
            r0 = this;
            r0.<init>()
            r0.f3447a = r5
            r0.f3448b = r4
            r0.f3449c = r1
            r0.f3450d = r7
            r0.f3451e = r8
            r0.f3452f = r3
            r0.f3453g = r6
            r0.f3454h = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.gestures.ScrollableElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.gestures.ScrollableElement r5 = (androidx.compose.foundation.gestures.ScrollableElement) r5
            p.m0 r1 = r5.f3447a
            p.m0 r3 = r4.f3447a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            p.N r1 = r4.f3448b
            p.N r3 = r5.f3448b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            n.c0 r1 = r4.f3449c
            n.c0 r3 = r5.f3449c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            boolean r1 = r4.f3450d
            boolean r3 = r5.f3450d
            if (r1 == r3) goto L30
            return r2
        L30:
            boolean r1 = r4.f3451e
            boolean r3 = r5.f3451e
            if (r1 == r3) goto L37
            return r2
        L37:
            p.m r1 = r4.f3452f
            p.m r3 = r5.f3452f
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L42
            return r2
        L42:
            q.i r1 = r4.f3453g
            q.i r3 = r5.f3453g
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L4d
            return r2
        L4d:
            p.d r1 = r4.f3454h
            p.d r5 = r5.f3454h
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L58
            return r2
        L58:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            p.m0 r0 = r4.f3447a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            p.N r2 = r4.f3448b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            n.c0 r3 = r4.f3449c
            if (r3 == 0) goto L1b
            int r3 = r3.hashCode()
            goto L1c
        L1b:
            r3 = r0
        L1c:
            int r2 = r2 + r3
            int r2 = r2 * r1
            boolean r3 = r4.f3450d
            int r2 = A.AbstractC0016m.c(r2, r1, r3)
            boolean r3 = r4.f3451e
            int r2 = A.AbstractC0016m.c(r2, r1, r3)
            p.m r3 = r4.f3452f
            if (r3 == 0) goto L33
            int r3 = r3.hashCode()
            goto L34
        L33:
            r3 = r0
        L34:
            int r2 = r2 + r3
            int r2 = r2 * r1
            q.i r3 = r4.f3453g
            if (r3 == 0) goto L3f
            int r3 = r3.hashCode()
            goto L40
        L3f:
            r3 = r0
        L40:
            int r2 = r2 + r3
            int r2 = r2 * r1
            p.d r1 = r4.f3454h
            if (r1 == 0) goto L4a
            int r0 = r1.hashCode()
        L4a:
            int r2 = r2 + r0
            return r2
    }

    @Override // q0.S
    public final S.p k() {
            r10 = this;
            p.l0 r9 = new p.l0
            q.i r6 = r10.f3453g
            p.d r2 = r10.f3454h
            p.m0 r5 = r10.f3447a
            n.c0 r1 = r10.f3449c
            p.m r3 = r10.f3452f
            p.N r4 = r10.f3448b
            boolean r7 = r10.f3450d
            boolean r8 = r10.f3451e
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    @Override // q0.S
    public final void l(S.p r12) {
            r11 = this;
            p.l0 r12 = (p.C0656l0) r12
            boolean r0 = r12.f5816u
            boolean r1 = r11.f3450d
            r2 = 1
            r3 = 0
            if (r0 == r1) goto L14
            p.c0 r0 = r12.f5809G
            r0.f5743b = r1
            p.V r0 = r12.f5806D
            r0.f5705q = r1
            r0 = r2
            goto L15
        L14:
            r0 = r3
        L15:
            p.m r4 = r11.f3452f
            if (r4 != 0) goto L1c
            p.m r5 = r12.f5807E
            goto L1d
        L1c:
            r5 = r4
        L1d:
            p.u0 r6 = r12.f5808F
            p.m0 r7 = r6.f5868a
            p.m0 r8 = r11.f3447a
            boolean r7 = D1.i.a(r7, r8)
            if (r7 != 0) goto L2c
            r6.f5868a = r8
            r3 = r2
        L2c:
            n.c0 r7 = r11.f3449c
            r6.f5869b = r7
            p.N r8 = r6.f5871d
            p.N r9 = r11.f3448b
            if (r8 == r9) goto L39
            r6.f5871d = r9
            r3 = r2
        L39:
            boolean r8 = r6.f5872e
            boolean r10 = r11.f3451e
            if (r8 == r10) goto L42
            r6.f5872e = r10
            r3 = r2
        L42:
            r6.f5870c = r5
            F0.n r5 = r12.f5805C
            r6.f5873f = r5
            p.k r5 = r12.f5810H
            r5.f5785q = r9
            r5.f5787s = r10
            p.d r8 = r11.f3454h
            r5.f5788t = r8
            r12.f5804A = r7
            r12.B = r4
            p.e r4 = p.C0641e.f5750g
            p.N r5 = r6.f5871d
            p.N r6 = p.EnumC0631N.f5646d
            if (r5 != r6) goto L5f
            goto L61
        L5f:
            p.N r6 = p.EnumC0631N.f5647e
        L61:
            r12.f5815t = r4
            boolean r4 = r12.f5816u
            r5 = 0
            if (r4 == r1) goto L79
            r12.f5816u = r1
            if (r1 != 0) goto L78
            r12.C0()
            k0.C r1 = r12.f5821z
            if (r1 == 0) goto L76
            r12.x0(r1)
        L76:
            r12.f5821z = r5
        L78:
            r3 = r2
        L79:
            q.i r1 = r12.f5817v
            q.i r4 = r11.f3453g
            boolean r1 = D1.i.a(r1, r4)
            if (r1 != 0) goto L88
            r12.C0()
            r12.f5817v = r4
        L88:
            p.N r1 = r12.f5814s
            if (r1 == r6) goto L8f
            r12.f5814s = r6
            goto L90
        L8f:
            r2 = r3
        L90:
            if (r2 == 0) goto L99
            k0.C r1 = r12.f5821z
            if (r1 == 0) goto L99
            r1.y0()
        L99:
            if (r0 == 0) goto La2
            r12.f5812J = r5
            r12.f5813K = r5
            q0.AbstractC0754f.o(r12)
        La2:
            return
    }
}
