package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class P extends S.p implements q0.InterfaceC0770w {

    /* renamed from: A  reason: collision with root package name */
    public long f3234A;
    public Z.O B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f3235C;

    /* renamed from: D  reason: collision with root package name */
    public long f3236D;

    /* renamed from: E  reason: collision with root package name */
    public long f3237E;

    /* renamed from: F  reason: collision with root package name */
    public int f3238F;

    /* renamed from: G  reason: collision with root package name */
    public A.h0 f3239G;

    /* renamed from: q  reason: collision with root package name */
    public float f3240q;

    /* renamed from: r  reason: collision with root package name */
    public float f3241r;

    /* renamed from: s  reason: collision with root package name */
    public float f3242s;

    /* renamed from: t  reason: collision with root package name */
    public float f3243t;

    /* renamed from: u  reason: collision with root package name */
    public float f3244u;

    /* renamed from: v  reason: collision with root package name */
    public float f3245v;

    /* renamed from: w  reason: collision with root package name */
    public float f3246w;

    /* renamed from: x  reason: collision with root package name */
    public float f3247x;

    /* renamed from: y  reason: collision with root package name */
    public float f3248y;

    /* renamed from: z  reason: collision with root package name */
    public float f3249z;

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r3, o0.InterfaceC0528D r4, long r5) {
            r2 = this;
            o0.M r4 = r4.a(r5)
            int r5 = r4.f5239d
            int r6 = r4.f5240e
            A.y r0 = new A.y
            r1 = 11
            r0.<init>(r4, r1, r2)
            s1.u r4 = s1.u.f7170d
            o0.F r3 = r3.s(r5, r6, r4, r0)
            return r3
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SimpleGraphicsLayerModifier(scaleX="
            r0.<init>(r1)
            float r1 = r4.f3240q
            r0.append(r1)
            java.lang.String r1 = ", scaleY="
            r0.append(r1)
            float r1 = r4.f3241r
            r0.append(r1)
            java.lang.String r1 = ", alpha = "
            r0.append(r1)
            float r1 = r4.f3242s
            r0.append(r1)
            java.lang.String r1 = ", translationX="
            r0.append(r1)
            float r1 = r4.f3243t
            r0.append(r1)
            java.lang.String r1 = ", translationY="
            r0.append(r1)
            float r1 = r4.f3244u
            r0.append(r1)
            java.lang.String r1 = ", shadowElevation="
            r0.append(r1)
            float r1 = r4.f3245v
            r0.append(r1)
            java.lang.String r1 = ", rotationX="
            r0.append(r1)
            float r1 = r4.f3246w
            r0.append(r1)
            java.lang.String r1 = ", rotationY="
            r0.append(r1)
            float r1 = r4.f3247x
            r0.append(r1)
            java.lang.String r1 = ", rotationZ="
            r0.append(r1)
            float r1 = r4.f3248y
            r0.append(r1)
            java.lang.String r1 = ", cameraDistance="
            r0.append(r1)
            float r1 = r4.f3249z
            r0.append(r1)
            java.lang.String r1 = ", transformOrigin="
            r0.append(r1)
            long r1 = r4.f3234A
            java.lang.String r1 = Z.T.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", shape="
            r0.append(r1)
            Z.O r1 = r4.B
            r0.append(r1)
            java.lang.String r1 = ", clip="
            r0.append(r1)
            boolean r1 = r4.f3235C
            r0.append(r1)
            java.lang.String r1 = ", renderEffect=null, ambientShadowColor="
            r0.append(r1)
            long r1 = r4.f3236D
            java.lang.String r3 = ", spotShadowColor="
            A.AbstractC0016m.l(r1, r0, r3)
            long r1 = r4.f3237E
            java.lang.String r3 = ", compositingStrategy="
            A.AbstractC0016m.l(r1, r0, r3)
            int r1 = r4.f3238F
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "CompositingStrategy(value="
            r2.<init>(r3)
            r2.append(r1)
            r1 = 41
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
