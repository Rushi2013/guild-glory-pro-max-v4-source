package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H {

    /* renamed from: a  reason: collision with root package name */
    public final float f6443a;

    /* renamed from: b  reason: collision with root package name */
    public final float f6444b;

    /* renamed from: c  reason: collision with root package name */
    public final float f6445c;

    /* renamed from: d  reason: collision with root package name */
    public final float f6446d;

    public H(float r2, float r3, float r4, float r5) {
            r1 = this;
            r1.<init>()
            r1.f6443a = r2
            r1.f6444b = r3
            r1.f6445c = r4
            r1.f6446d = r5
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 < 0) goto L35
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 < 0) goto L2d
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 < 0) goto L25
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 < 0) goto L1d
            return
        L1d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Bottom padding must be non-negative"
            r2.<init>(r3)
            throw r2
        L25:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "End padding must be non-negative"
            r2.<init>(r3)
            throw r2
        L2d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Top padding must be non-negative"
            r2.<init>(r3)
            throw r2
        L35:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Start padding must be non-negative"
            r2.<init>(r3)
            throw r2
    }

    public final float a() {
            r1 = this;
            float r0 = r1.f6446d
            return r0
    }

    public final float b(L0.k r2) {
            r1 = this;
            L0.k r0 = L0.k.f1917d
            if (r2 != r0) goto L7
            float r2 = r1.f6443a
            goto L9
        L7:
            float r2 = r1.f6445c
        L9:
            return r2
    }

    public final float c(L0.k r2) {
            r1 = this;
            L0.k r0 = L0.k.f1917d
            if (r2 != r0) goto L7
            float r2 = r1.f6445c
            goto L9
        L7:
            float r2 = r1.f6443a
        L9:
            return r2
    }

    public final float d() {
            r1 = this;
            float r0 = r1.f6444b
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof r.H
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            r.H r4 = (r.H) r4
            float r0 = r4.f6443a
            float r2 = r3.f6443a
            boolean r0 = L0.e.a(r2, r0)
            if (r0 == 0) goto L31
            float r0 = r3.f6444b
            float r2 = r4.f6444b
            boolean r0 = L0.e.a(r0, r2)
            if (r0 == 0) goto L31
            float r0 = r3.f6445c
            float r2 = r4.f6445c
            boolean r0 = L0.e.a(r0, r2)
            if (r0 == 0) goto L31
            float r0 = r3.f6446d
            float r4 = r4.f6446d
            boolean r4 = L0.e.a(r0, r4)
            if (r4 == 0) goto L31
            r1 = 1
        L31:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f6443a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f6444b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f6445c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r1 = r3.f6446d
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PaddingValues(start="
            r0.<init>(r1)
            float r1 = r2.f6443a
            java.lang.String r1 = L0.e.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            float r1 = r2.f6444b
            java.lang.String r1 = L0.e.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            float r1 = r2.f6445c
            java.lang.String r1 = L0.e.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            float r1 = r2.f6446d
            java.lang.String r1 = L0.e.b(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
