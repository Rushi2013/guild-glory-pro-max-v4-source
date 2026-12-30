package J0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends android.text.style.CharacterStyle implements android.text.style.UpdateAppearance {

    /* renamed from: a  reason: collision with root package name */
    public final Z.M f1782a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1783b;

    /* renamed from: c  reason: collision with root package name */
    public final G.C0102j0 f1784c;

    /* renamed from: d  reason: collision with root package name */
    public final G.F f1785d;

    public b(Z.M r3, float r4) {
            r2 = this;
            r2.<init>()
            r2.f1782a = r3
            r2.f1783b = r4
            Y.i r3 = new Y.i
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r3.<init>(r0)
            G.W r4 = G.W.f1429i
            G.j0 r3 = G.C0089d.J(r3, r4)
            r2.f1784c = r3
            A.K r3 = new A.K
            r4 = 7
            r3.<init>(r4, r2)
            G.F r3 = G.C0089d.B(r3)
            r2.f1785d = r3
            return
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(android.text.TextPaint r2) {
            r1 = this;
            float r0 = r1.f1783b
            H0.k.b(r2, r0)
            G.F r0 = r1.f1785d
            java.lang.Object r0 = r0.getValue()
            android.graphics.Shader r0 = (android.graphics.Shader) r0
            r2.setShader(r0)
            return
    }
}
