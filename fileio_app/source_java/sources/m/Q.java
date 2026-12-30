package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Q implements m.InterfaceC0474y {

    /* renamed from: a  reason: collision with root package name */
    public final float f4700a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4701b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f4702c;

    public Q(float r1, float r2, java.lang.Object r3) {
            r0 = this;
            r0.<init>()
            r0.f4700a = r1
            r0.f4701b = r2
            r0.f4702c = r3
            return
    }

    public /* synthetic */ Q(java.lang.Object r3) {
            r2 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 1153138688(0x44bb8000, float:1500.0)
            r2.<init>(r0, r1, r3)
            return
    }

    @Override // m.InterfaceC0459i
    public final m.o0 a(y.s r4) {
            r3 = this;
            A.Z r0 = new A.Z
            java.lang.Object r1 = r3.f4702c
            if (r1 != 0) goto L8
            r4 = 0
            goto L12
        L8:
            java.lang.Object r4 = r4.f7949e
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            java.lang.Object r4 = r4.invoke(r1)
            m.o r4 = (m.AbstractC0465o) r4
        L12:
            float r1 = r3.f4700a
            float r2 = r3.f4701b
            r0.<init>(r1, r2, r4)
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof m.Q
            r1 = 0
            if (r0 == 0) goto L22
            m.Q r4 = (m.Q) r4
            float r0 = r4.f4700a
            float r2 = r3.f4700a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L22
            float r0 = r4.f4701b
            float r2 = r3.f4701b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L22
            java.lang.Object r4 = r4.f4702c
            java.lang.Object r0 = r3.f4702c
            boolean r4 = D1.i.a(r4, r0)
            if (r4 == 0) goto L22
            r1 = 1
        L22:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.Object r0 = r3.f4702c
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f4700a
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r1 = r3.f4701b
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
