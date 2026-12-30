package androidx.compose.ui.draw;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
final class PainterElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final f0.C0320A f3526a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f3527b;

    /* renamed from: c  reason: collision with root package name */
    public final S.d f3528c;

    /* renamed from: d  reason: collision with root package name */
    public final o0.C0532H f3529d;

    /* renamed from: e  reason: collision with root package name */
    public final float f3530e;

    /* renamed from: f  reason: collision with root package name */
    public final Z.C0211l f3531f;

    public PainterElement(f0.C0320A r1, boolean r2, S.d r3, o0.C0532H r4, float r5, Z.C0211l r6) {
            r0 = this;
            r0.<init>()
            r0.f3526a = r1
            r0.f3527b = r2
            r0.f3528c = r3
            r0.f3529d = r4
            r0.f3530e = r5
            r0.f3531f = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.draw.PainterElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.draw.PainterElement r5 = (androidx.compose.ui.draw.PainterElement) r5
            f0.A r1 = r5.f3526a
            f0.A r3 = r4.f3526a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.f3527b
            boolean r3 = r5.f3527b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            S.d r1 = r4.f3528c
            S.d r3 = r5.f3528c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            o0.H r1 = r4.f3529d
            o0.H r3 = r5.f3529d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            float r1 = r4.f3530e
            float r3 = r5.f3530e
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L3f
            return r2
        L3f:
            Z.l r1 = r4.f3531f
            Z.l r5 = r5.f3531f
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L4a
            return r2
        L4a:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            f0.A r0 = r3.f3526a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f3527b
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            S.d r2 = r3.f3528c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            o0.H r0 = r3.f3529d
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            float r2 = r3.f3530e
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            Z.l r1 = r3.f3531f
            if (r1 != 0) goto L2b
            r1 = 0
            goto L2f
        L2b:
            int r1 = r1.hashCode()
        L2f:
            int r0 = r0 + r1
            return r0
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            W.h r0 = new W.h
            r0.<init>()
            f0.A r1 = r2.f3526a
            r0.f3017q = r1
            boolean r1 = r2.f3527b
            r0.f3018r = r1
            S.d r1 = r2.f3528c
            r0.f3019s = r1
            o0.H r1 = r2.f3529d
            r0.f3020t = r1
            float r1 = r2.f3530e
            r0.f3021u = r1
            Z.l r1 = r2.f3531f
            r0.f3022v = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r8) {
            r7 = this;
            W.h r8 = (W.h) r8
            boolean r0 = r8.f3018r
            f0.A r1 = r7.f3526a
            boolean r2 = r7.f3527b
            if (r0 != r2) goto L1f
            if (r2 == 0) goto L1d
            f0.A r0 = r8.f3017q
            long r3 = r0.b()
            long r5 = r1.b()
            boolean r0 = Y.i.a(r3, r5)
            if (r0 != 0) goto L1d
            goto L1f
        L1d:
            r0 = 0
            goto L20
        L1f:
            r0 = 1
        L20:
            r8.f3017q = r1
            r8.f3018r = r2
            S.d r1 = r7.f3528c
            r8.f3019s = r1
            o0.H r1 = r7.f3529d
            r8.f3020t = r1
            float r1 = r7.f3530e
            r8.f3021u = r1
            Z.l r1 = r7.f3531f
            r8.f3022v = r1
            if (r0 == 0) goto L39
            q0.AbstractC0754f.n(r8)
        L39:
            q0.AbstractC0754f.m(r8)
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PainterElement(painter="
            r0.<init>(r1)
            f0.A r1 = r2.f3526a
            r0.append(r1)
            java.lang.String r1 = ", sizeToIntrinsics="
            r0.append(r1)
            boolean r1 = r2.f3527b
            r0.append(r1)
            java.lang.String r1 = ", alignment="
            r0.append(r1)
            S.d r1 = r2.f3528c
            r0.append(r1)
            java.lang.String r1 = ", contentScale="
            r0.append(r1)
            o0.H r1 = r2.f3529d
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r2.f3530e
            r0.append(r1)
            java.lang.String r1 = ", colorFilter="
            r0.append(r1)
            Z.l r1 = r2.f3531f
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
