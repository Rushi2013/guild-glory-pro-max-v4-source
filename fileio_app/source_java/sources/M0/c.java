package M0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements M0.a {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f1951a;

    /* renamed from: b  reason: collision with root package name */
    public final float[] f1952b;

    static {
            return
    }

    public c(float[] r3, float[] r4) {
            r2 = this;
            r2.<init>()
            int r0 = r3.length
            int r1 = r4.length
            if (r0 != r1) goto Lf
            int r0 = r3.length
            if (r0 == 0) goto Lf
            r2.f1951a = r3
            r2.f1952b = r4
            return
        Lf:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Array lengths must match and be nonzero"
            r3.<init>(r4)
            throw r3
    }

    @Override // M0.a
    public final float a(float r3) {
            r2 = this;
            float[] r0 = r2.f1952b
            float[] r1 = r2.f1951a
            float r3 = E0.a.d(r3, r0, r1)
            return r3
    }

    @Override // M0.a
    public final float b(float r3) {
            r2 = this;
            float[] r0 = r2.f1951a
            float[] r1 = r2.f1952b
            float r3 = E0.a.d(r3, r0, r1)
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            boolean r2 = r5 instanceof M0.c
            if (r2 != 0) goto Ld
            return r1
        Ld:
            M0.c r5 = (M0.c) r5
            float[] r2 = r5.f1951a
            float[] r3 = r4.f1951a
            boolean r2 = java.util.Arrays.equals(r3, r2)
            if (r2 == 0) goto L24
            float[] r2 = r4.f1952b
            float[] r5 = r5.f1952b
            boolean r5 = java.util.Arrays.equals(r2, r5)
            if (r5 == 0) goto L24
            goto L25
        L24:
            r0 = r1
        L25:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            float[] r0 = r2.f1951a
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 * 31
            float[] r1 = r2.f1952b
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FontScaleConverter{fromSpValues="
            r0.<init>(r1)
            float[] r1 = r3.f1951a
            java.lang.String r1 = java.util.Arrays.toString(r1)
            java.lang.String r2 = "toString(this)"
            D1.i.d(r1, r2)
            r0.append(r1)
            java.lang.String r1 = ", toDpValues="
            r0.append(r1)
            float[] r1 = r3.f1952b
            java.lang.String r1 = java.util.Arrays.toString(r1)
            D1.i.d(r1, r2)
            r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
