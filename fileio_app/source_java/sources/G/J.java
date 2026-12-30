package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class J implements G.V0 {

    /* renamed from: a  reason: collision with root package name */
    public final G.C0102j0 f1373a;

    public J(G.C0102j0 r1) {
            r0 = this;
            r0.<init>()
            r0.f1373a = r1
            return
    }

    @Override // G.V0
    public final java.lang.Object a(G.InterfaceC0110n0 r1) {
            r0 = this;
            G.j0 r1 = r0.f1373a
            java.lang.Object r1 = r1.getValue()
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof G.J
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G.J r4 = (G.J) r4
            G.j0 r1 = r3.f1373a
            G.j0 r4 = r4.f1373a
            boolean r4 = r1.equals(r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            G.j0 r0 = r1.f1373a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DynamicValueHolder(state="
            r0.<init>(r1)
            G.j0 r1 = r2.f1373a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
