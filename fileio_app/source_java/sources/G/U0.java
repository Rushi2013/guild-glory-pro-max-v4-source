package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class U0 implements G.V0 {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f1423a;

    public U0(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f1423a = r1
            return
    }

    @Override // G.V0
    public final java.lang.Object a(G.InterfaceC0110n0 r1) {
            r0 = this;
            java.lang.Object r1 = r0.f1423a
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof G.U0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G.U0 r4 = (G.U0) r4
            java.lang.Object r1 = r3.f1423a
            java.lang.Object r4 = r4.f1423a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.Object r0 = r1.f1423a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "StaticValueHolder(value="
            r0.<init>(r1)
            java.lang.Object r1 = r2.f1423a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
