package w0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class j implements kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionBase, java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public final I.d f7757d;

    public j(I.d r1) {
            r0 = this;
            r0.<init>()
            r0.f7757d = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof w0.j
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w0.j r4 = (w0.j) r4
            r4.getClass()
            I.d r1 = r3.f7757d
            I.d r4 = r4.f7757d
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L22
            java.lang.Class<I.d> r4 = I.d.class
            boolean r4 = r4.equals(r4)
            if (r4 == 0) goto L22
            goto L23
        L22:
            r0 = r2
        L23:
            return r0
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
            r1 = this;
            r0 = 1
            return r0
    }

    public final int hashCode() {
            r2 = this;
            I.d r0 = r2.f7757d
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Class<I.d> r1 = I.d.class
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            r0 = 96417(0x178a1, float:1.35109E-40)
            int r1 = r1 + r0
            int r1 = r1 * 31
            r0 = 1636195860(0x61865e14, float:3.0983034E20)
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r1 = r1 + 1237
            int r1 = r1 * 31
            int r1 = r1 + 1
            int r1 = r1 * 31
            int r1 = r1 + 4
            return r1
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            w0.l r2 = (w0.l) r2
            I.d r0 = r1.f7757d
            r0.b(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }

    public final java.lang.String toString() {
            r1 = this;
            D1.v r0 = D1.u.f944a
            r0.getClass()
            java.lang.String r0 = D1.v.a(r1)
            return r0
    }
}
