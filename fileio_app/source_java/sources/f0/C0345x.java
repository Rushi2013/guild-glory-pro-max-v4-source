package f0;
/* renamed from: f0.x  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0345x extends f0.AbstractC0347z implements java.lang.Iterable, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f4154d;

    /* renamed from: e  reason: collision with root package name */
    public final float f4155e;

    /* renamed from: f  reason: collision with root package name */
    public final float f4156f;

    /* renamed from: g  reason: collision with root package name */
    public final float f4157g;

    /* renamed from: h  reason: collision with root package name */
    public final float f4158h;

    /* renamed from: i  reason: collision with root package name */
    public final float f4159i;

    /* renamed from: j  reason: collision with root package name */
    public final float f4160j;

    /* renamed from: k  reason: collision with root package name */
    public final float f4161k;

    /* renamed from: l  reason: collision with root package name */
    public final java.util.List f4162l;

    /* renamed from: m  reason: collision with root package name */
    public final java.util.List f4163m;

    public C0345x(java.lang.String r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8, java.util.List r9, java.util.List r10) {
            r0 = this;
            r0.<init>()
            r0.f4154d = r1
            r0.f4155e = r2
            r0.f4156f = r3
            r0.f4157g = r4
            r0.f4158h = r5
            r0.f4159i = r6
            r0.f4160j = r7
            r0.f4161k = r8
            r0.f4162l = r9
            r0.f4163m = r10
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L68
            boolean r2 = r5 instanceof f0.C0345x
            if (r2 != 0) goto Lc
            goto L68
        Lc:
            f0.x r5 = (f0.C0345x) r5
            java.lang.String r2 = r5.f4154d
            java.lang.String r3 = r4.f4154d
            boolean r2 = D1.i.a(r3, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            float r2 = r4.f4155e
            float r3 = r5.f4155e
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f4156f
            float r3 = r5.f4156f
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f4157g
            float r3 = r5.f4157g
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f4158h
            float r3 = r5.f4158h
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f4159i
            float r3 = r5.f4159i
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f4160j
            float r3 = r5.f4160j
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f4161k
            float r3 = r5.f4161k
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            java.util.List r2 = r4.f4162l
            java.util.List r3 = r5.f4162l
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            java.util.List r2 = r4.f4163m
            java.util.List r5 = r5.f4163m
            boolean r5 = D1.i.a(r2, r5)
            if (r5 != 0) goto L67
            return r1
        L67:
            return r0
        L68:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f4154d
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f4155e
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4156f
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4157g
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4158h
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4159i
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4160j
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f4161k
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            java.util.List r2 = r3.f4162l
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.util.List r0 = r3.f4163m
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            L.g r0 = new L.g
            r0.<init>(r1)
            return r0
    }
}
