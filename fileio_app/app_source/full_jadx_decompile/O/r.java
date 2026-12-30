package O;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r extends L.c implements G.InterfaceC0110n0 {

    /* renamed from: g  reason: collision with root package name */
    public static final O.r f2269g = null;

    static {
            O.r r0 = new O.r
            L.n r1 = L.n.f1891e
            r2 = 0
            r0.<init>(r1, r2)
            O.r.f2269g = r0
            return
    }

    @Override // L.c, java.util.Map
    public final /* bridge */ boolean containsKey(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G.AbstractC0114p0
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            G.p0 r2 = (G.AbstractC0114p0) r2
            boolean r2 = super.containsKey(r2)
            return r2
    }

    @Override // s1.f, java.util.Map
    public final /* bridge */ boolean containsValue(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G.V0
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            G.V0 r2 = (G.V0) r2
            boolean r2 = super.containsValue(r2)
            return r2
    }

    @Override // L.c, java.util.Map
    public final /* bridge */ java.lang.Object get(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof G.AbstractC0114p0
            if (r0 != 0) goto L6
            r2 = 0
            return r2
        L6:
            G.p0 r2 = (G.AbstractC0114p0) r2
            java.lang.Object r2 = super.get(r2)
            G.V0 r2 = (G.V0) r2
            return r2
    }

    @Override // java.util.Map
    public final /* bridge */ java.lang.Object getOrDefault(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            boolean r0 = r2 instanceof G.AbstractC0114p0
            if (r0 != 0) goto L5
            return r3
        L5:
            G.p0 r2 = (G.AbstractC0114p0) r2
            G.V0 r3 = (G.V0) r3
            java.lang.Object r2 = super.getOrDefault(r2, r3)
            G.V0 r2 = (G.V0) r2
            return r2
    }
}
