package Y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public float f3089a;

    /* renamed from: b  reason: collision with root package name */
    public float f3090b;

    /* renamed from: c  reason: collision with root package name */
    public float f3091c;

    /* renamed from: d  reason: collision with root package name */
    public float f3092d;

    public final void a(float r2, float r3, float r4, float r5) {
            r1 = this;
            float r0 = r1.f3089a
            float r2 = java.lang.Math.max(r2, r0)
            r1.f3089a = r2
            float r2 = r1.f3090b
            float r2 = java.lang.Math.max(r3, r2)
            r1.f3090b = r2
            float r2 = r1.f3091c
            float r2 = java.lang.Math.min(r4, r2)
            r1.f3091c = r2
            float r2 = r1.f3092d
            float r2 = java.lang.Math.min(r5, r2)
            r1.f3092d = r2
            return
    }

    public final boolean b() {
            r2 = this;
            float r0 = r2.f3089a
            float r1 = r2.f3091c
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L13
            float r0 = r2.f3090b
            float r1 = r2.f3092d
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MutableRect("
            r0.<init>(r1)
            float r1 = r3.f3089a
            java.lang.String r1 = i0.c.J(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            float r2 = r3.f3090b
            java.lang.String r2 = i0.c.J(r2)
            r0.append(r2)
            r0.append(r1)
            float r2 = r3.f3091c
            java.lang.String r2 = i0.c.J(r2)
            r0.append(r2)
            r0.append(r1)
            float r1 = r3.f3092d
            java.lang.String r1 = i0.c.J(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
