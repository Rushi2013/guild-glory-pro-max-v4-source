package v;
/* renamed from: v.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0925c implements v.InterfaceC0923a {

    /* renamed from: a  reason: collision with root package name */
    public final float f7339a;

    public C0925c(float r2) {
            r1 = this;
            r1.<init>()
            r1.f7339a = r2
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L11
            r0 = 1120403456(0x42c80000, float:100.0)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 > 0) goto L11
            return
        L11:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "The percent should be in the range of [0, 100]"
            r2.<init>(r0)
            throw r2
    }

    @Override // v.InterfaceC0923a
    public final float a(long r1, L0.b r3) {
            r0 = this;
            float r1 = Y.i.c(r1)
            float r2 = r0.f7339a
            r3 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r3
            float r2 = r2 * r1
            return r2
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof v.C0925c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            v.c r4 = (v.C0925c) r4
            float r1 = r3.f7339a
            float r4 = r4.f7339a
            int r4 = java.lang.Float.compare(r1, r4)
            if (r4 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f7339a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CornerSize(size = "
            r0.<init>(r1)
            float r1 = r2.f7339a
            r0.append(r1)
            java.lang.String r1 = "%)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
