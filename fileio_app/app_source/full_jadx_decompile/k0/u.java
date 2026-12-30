package k0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u {

    /* renamed from: a  reason: collision with root package name */
    public final long f4475a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4476b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4477c;

    /* renamed from: d  reason: collision with root package name */
    public final long f4478d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f4479e;

    /* renamed from: f  reason: collision with root package name */
    public final float f4480f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4481g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f4482h;

    /* renamed from: i  reason: collision with root package name */
    public final java.util.ArrayList f4483i;

    /* renamed from: j  reason: collision with root package name */
    public final long f4484j;

    /* renamed from: k  reason: collision with root package name */
    public final long f4485k;

    public u(long r4, long r6, long r8, long r10, boolean r12, float r13, int r14, boolean r15, java.util.ArrayList r16, long r17, long r19) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.f4475a = r1
            r1 = r6
            r0.f4476b = r1
            r1 = r8
            r0.f4477c = r1
            r1 = r10
            r0.f4478d = r1
            r1 = r12
            r0.f4479e = r1
            r1 = r13
            r0.f4480f = r1
            r1 = r14
            r0.f4481g = r1
            r1 = r15
            r0.f4482h = r1
            r1 = r16
            r0.f4483i = r1
            r1 = r17
            r0.f4484j = r1
            r1 = r19
            r0.f4485k = r1
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof k0.u
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            k0.u r8 = (k0.u) r8
            long r3 = r8.f4475a
            long r5 = r7.f4475a
            boolean r1 = k0.r.a(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f4476b
            long r5 = r8.f4476b
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L20
            return r2
        L20:
            long r3 = r7.f4477c
            long r5 = r8.f4477c
            boolean r1 = Y.c.b(r3, r5)
            if (r1 != 0) goto L2b
            return r2
        L2b:
            long r3 = r7.f4478d
            long r5 = r8.f4478d
            boolean r1 = Y.c.b(r3, r5)
            if (r1 != 0) goto L36
            return r2
        L36:
            boolean r1 = r7.f4479e
            boolean r3 = r8.f4479e
            if (r1 == r3) goto L3d
            return r2
        L3d:
            float r1 = r7.f4480f
            float r3 = r8.f4480f
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L48
            return r2
        L48:
            int r1 = r7.f4481g
            int r3 = r8.f4481g
            boolean r1 = k0.q.e(r1, r3)
            if (r1 != 0) goto L53
            return r2
        L53:
            boolean r1 = r7.f4482h
            boolean r3 = r8.f4482h
            if (r1 == r3) goto L5a
            return r2
        L5a:
            java.util.ArrayList r1 = r7.f4483i
            java.util.ArrayList r3 = r8.f4483i
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L65
            return r2
        L65:
            long r3 = r7.f4484j
            long r5 = r8.f4484j
            boolean r1 = Y.c.b(r3, r5)
            if (r1 != 0) goto L70
            return r2
        L70:
            long r3 = r7.f4485k
            long r5 = r8.f4485k
            boolean r8 = Y.c.b(r3, r5)
            if (r8 != 0) goto L7b
            return r2
        L7b:
            return r0
    }

    public final int hashCode() {
            r5 = this;
            long r0 = r5.f4475a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r5.f4476b
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r5.f4477c
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            long r2 = r5.f4478d
            int r0 = A.AbstractC0016m.b(r0, r1, r2)
            boolean r2 = r5.f4479e
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            float r2 = r5.f4480f
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            int r2 = r5.f4481g
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            boolean r2 = r5.f4482h
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            java.util.ArrayList r2 = r5.f4483i
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r3 = r5.f4484j
            int r0 = A.AbstractC0016m.b(r2, r1, r3)
            long r1 = r5.f4485k
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerInputEventData(id="
            r0.<init>(r1)
            long r1 = r3.f4475a
            java.lang.String r1 = k0.r.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", uptime="
            r0.append(r1)
            long r1 = r3.f4476b
            r0.append(r1)
            java.lang.String r1 = ", positionOnScreen="
            r0.append(r1)
            long r1 = r3.f4477c
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f4478d
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            java.lang.String r1 = ", down="
            r0.append(r1)
            boolean r1 = r3.f4479e
            r0.append(r1)
            java.lang.String r1 = ", pressure="
            r0.append(r1)
            float r1 = r3.f4480f
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            r1 = 1
            int r2 = r3.f4481g
            if (r2 == r1) goto L69
            r1 = 2
            if (r2 == r1) goto L66
            r1 = 3
            if (r2 == r1) goto L63
            r1 = 4
            if (r2 == r1) goto L60
            java.lang.String r1 = "Unknown"
            goto L6b
        L60:
            java.lang.String r1 = "Eraser"
            goto L6b
        L63:
            java.lang.String r1 = "Stylus"
            goto L6b
        L66:
            java.lang.String r1 = "Mouse"
            goto L6b
        L69:
            java.lang.String r1 = "Touch"
        L6b:
            r0.append(r1)
            java.lang.String r1 = ", activeHover="
            r0.append(r1)
            boolean r1 = r3.f4482h
            r0.append(r1)
            java.lang.String r1 = ", historical="
            r0.append(r1)
            java.util.ArrayList r1 = r3.f4483i
            r0.append(r1)
            java.lang.String r1 = ", scrollDelta="
            r0.append(r1)
            long r1 = r3.f4484j
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            java.lang.String r1 = ", originalEventPosition="
            r0.append(r1)
            long r1 = r3.f4485k
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
