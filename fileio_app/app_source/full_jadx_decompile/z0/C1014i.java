package z0;
/* renamed from: z0.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1014i extends z0.AbstractC1016k {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f8145a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1001E f8146b;

    public C1014i(java.lang.String r1, z0.C1001E r2) {
            r0 = this;
            r0.<init>()
            r0.f8145a = r1
            r0.f8146b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z0.C1014i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.i r5 = (z0.C1014i) r5
            java.lang.String r1 = r5.f8145a
            java.lang.String r3 = r4.f8145a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z0.E r1 = r5.f8146b
            z0.E r3 = r4.f8146b
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L22
            return r2
        L22:
            r5.getClass()
            r5 = 0
            boolean r5 = D1.i.a(r5, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f8145a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            z0.E r1 = r2.f8146b
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LinkAnnotation.Clickable(tag="
            r0.<init>(r1)
            java.lang.String r1 = r2.f8145a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
