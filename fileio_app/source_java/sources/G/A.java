package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A implements G.V0 {
    @Override // G.V0
    public final java.lang.Object a(G.InterfaceC0110n0 r2) {
            r1 = this;
            p.e r0 = p.C0641e.f5749f
            java.lang.Object r2 = r0.invoke(r2)
            return r2
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof G.A
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G.A r4 = (G.A) r4
            p.e r1 = p.C0641e.f5749f
            r4.getClass()
            boolean r4 = r1.equals(r1)
            if (r4 != 0) goto L18
            return r2
        L18:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            p.e r0 = p.C0641e.f5749f
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ComputedValueHolder(compute="
            r0.<init>(r1)
            p.e r1 = p.C0641e.f5749f
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
