package androidx.compose.ui.draw;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class ShadowGraphicsLayerElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final float f3532a;

    /* renamed from: b  reason: collision with root package name */
    public final Z.O f3533b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f3534c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3535d;

    /* renamed from: e  reason: collision with root package name */
    public final long f3536e;

    public ShadowGraphicsLayerElement(float r1, Z.O r2, boolean r3, long r4, long r6) {
            r0 = this;
            r0.<init>()
            r0.f3532a = r1
            r0.f3533b = r2
            r0.f3534c = r3
            r0.f3535d = r4
            r0.f3536e = r6
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.draw.ShadowGraphicsLayerElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.draw.ShadowGraphicsLayerElement r8 = (androidx.compose.ui.draw.ShadowGraphicsLayerElement) r8
            float r1 = r8.f3532a
            float r3 = r7.f3532a
            boolean r1 = L0.e.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            Z.O r1 = r7.f3533b
            Z.O r3 = r8.f3533b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r7.f3534c
            boolean r3 = r8.f3534c
            if (r1 == r3) goto L29
            return r2
        L29:
            long r3 = r7.f3535d
            long r5 = r8.f3535d
            boolean r1 = Z.C0218t.c(r3, r5)
            if (r1 != 0) goto L34
            return r2
        L34:
            long r3 = r7.f3536e
            long r5 = r8.f3536e
            boolean r8 = Z.C0218t.c(r3, r5)
            if (r8 != 0) goto L3f
            return r2
        L3f:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f3532a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            Z.O r2 = r4.f3533b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r4.f3534c
            int r0 = A.AbstractC0016m.c(r2, r1, r0)
            int r2 = Z.C0218t.f3289h
            long r2 = r4.f3535d
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r1 = r4.f3536e
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r3 = this;
            Z.n r0 = new Z.n
            A.h0 r1 = new A.h0
            r2 = 11
            r1.<init>(r2, r3)
            r0.<init>(r1)
            return r0
    }

    @Override // q0.S
    public final void l(S.p r3) {
            r2 = this;
            Z.n r3 = (Z.C0213n) r3
            A.h0 r0 = new A.h0
            r1 = 11
            r0.<init>(r1, r2)
            r3.f3279q = r0
            r0 = 2
            q0.Z r0 = q0.AbstractC0754f.r(r3, r0)
            q0.Z r0 = r0.f6265p
            if (r0 == 0) goto L1a
            kotlin.jvm.functions.Function1 r3 = r3.f3279q
            r1 = 1
            r0.d1(r3, r1)
        L1a:
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ShadowGraphicsLayerElement(elevation="
            r0.<init>(r1)
            float r1 = r4.f3532a
            java.lang.String r1 = L0.e.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", shape="
            r0.append(r1)
            Z.O r1 = r4.f3533b
            r0.append(r1)
            java.lang.String r1 = ", clip="
            r0.append(r1)
            boolean r1 = r4.f3534c
            r0.append(r1)
            java.lang.String r1 = ", ambientColor="
            r0.append(r1)
            long r1 = r4.f3535d
            java.lang.String r3 = ", spotColor="
            A.AbstractC0016m.l(r1, r0, r3)
            long r1 = r4.f3536e
            java.lang.String r1 = Z.C0218t.i(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
