package Z;
/* renamed from: Z.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0213n extends S.p implements q0.InterfaceC0770w {

    /* renamed from: q  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f3279q;

    public C0213n(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            r0.<init>()
            r0.f3279q = r1
            return
    }

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r3, o0.InterfaceC0528D r4, long r5) {
            r2 = this;
            o0.M r4 = r4.a(r5)
            int r5 = r4.f5239d
            int r6 = r4.f5240e
            A.y r0 = new A.y
            r1 = 10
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
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BlockGraphicsLayerModifier(block="
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r1 = r2.f3279q
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
