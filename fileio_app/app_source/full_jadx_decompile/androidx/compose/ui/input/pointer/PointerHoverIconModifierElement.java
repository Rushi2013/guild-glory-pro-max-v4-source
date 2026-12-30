package androidx.compose.ui.input.pointer;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class PointerHoverIconModifierElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3570a;

    public PointerHoverIconModifierElement(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f3570a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.input.pointer.PointerHoverIconModifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.input.pointer.PointerHoverIconModifierElement r4 = (androidx.compose.ui.input.pointer.PointerHoverIconModifierElement) r4
            r4.getClass()
            k0.a r1 = w.N.f7389b
            boolean r1 = r1.equals(r1)
            if (r1 != 0) goto L18
            return r2
        L18:
            boolean r1 = r3.f3570a
            boolean r4 = r4.f3570a
            if (r1 == r4) goto L1f
            return r2
        L1f:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r0 = 1008(0x3f0, float:1.413E-42)
            int r0 = r0 * 31
            boolean r1 = r2.f3570a
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r2 = this;
            k0.m r0 = new k0.m
            r0.<init>()
            boolean r1 = r2.f3570a
            r0.f4452q = r1
            return r0
    }

    @Override // q0.S
    public final void l(S.p r4) {
            r3 = this;
            k0.m r4 = (k0.C0405m) r4
            r4.getClass()
            k0.a r0 = w.N.f7389b
            boolean r0 = r0.equals(r0)
            if (r0 != 0) goto L14
            boolean r0 = r4.f4453r
            if (r0 == 0) goto L14
            r4.x0()
        L14:
            boolean r0 = r4.f4452q
            boolean r1 = r3.f3570a
            if (r0 == r1) goto L47
            r4.f4452q = r1
            if (r1 == 0) goto L26
            boolean r0 = r4.f4453r
            if (r0 == 0) goto L47
            r4.w0()
            goto L47
        L26:
            boolean r0 = r4.f4453r
            if (r0 == 0) goto L47
            if (r0 != 0) goto L2d
            goto L47
        L2d:
            if (r1 != 0) goto L44
            D1.t r0 = new D1.t
            r0.<init>()
            k0.l r1 = new k0.l
            r2 = 1
            r1.<init>(r0, r2)
            q0.AbstractC0754f.x(r4, r1)
            java.lang.Object r0 = r0.f943d
            k0.m r0 = (k0.C0405m) r0
            if (r0 == 0) goto L44
            r4 = r0
        L44:
            r4.w0()
        L47:
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerHoverIconModifierElement(icon="
            r0.<init>(r1)
            k0.a r1 = w.N.f7389b
            r0.append(r1)
            java.lang.String r1 = ", overrideDescendants="
            r0.append(r1)
            boolean r1 = r2.f3570a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
