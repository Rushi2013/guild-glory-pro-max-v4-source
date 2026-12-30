package f0;
/* renamed from: f0.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0336o extends f0.AbstractC0341t {

    /* renamed from: b  reason: collision with root package name */
    public final float f4129b;

    public C0336o(float r3) {
            r2 = this;
            r0 = 3
            r1 = 0
            r2.<init>(r0, r1)
            r2.f4129b = r3
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof f0.C0336o
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            f0.o r4 = (f0.C0336o) r4
            float r1 = r3.f4129b
            float r4 = r4.f4129b
            int r4 = java.lang.Float.compare(r1, r4)
            if (r4 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f4129b
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RelativeHorizontalTo(dx="
            r0.<init>(r1)
            float r1 = r3.f4129b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
