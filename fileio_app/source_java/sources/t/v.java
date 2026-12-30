package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v implements G.S0 {

    /* renamed from: d  reason: collision with root package name */
    public final G.C0102j0 f7279d;

    /* renamed from: e  reason: collision with root package name */
    public int f7280e;

    static {
            return
    }

    public v(int r4) {
            r3 = this;
            r3.<init>()
            int r0 = r4 / 30
            int r0 = r0 * 30
            int r1 = r0 + (-100)
            r2 = 0
            int r1 = java.lang.Math.max(r1, r2)
            int r0 = r0 + 130
            I1.d r0 = a.AbstractC0220a.O(r1, r0)
            G.W r1 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r0, r1)
            r3.f7279d = r0
            r3.f7280e = r4
            return
    }

    @Override // G.S0
    public final java.lang.Object getValue() {
            r1 = this;
            G.j0 r0 = r1.f7279d
            java.lang.Object r0 = r0.getValue()
            I1.d r0 = (I1.d) r0
            return r0
    }
}
