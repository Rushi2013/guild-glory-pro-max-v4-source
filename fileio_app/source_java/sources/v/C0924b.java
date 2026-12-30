package v;
/* renamed from: v.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0924b implements v.InterfaceC0923a {

    /* renamed from: a  reason: collision with root package name */
    public final float f7338a;

    public C0924b(float r1) {
            r0 = this;
            r0.<init>()
            r0.f7338a = r1
            return
    }

    @Override // v.InterfaceC0923a
    public final float a(long r1, L0.b r3) {
            r0 = this;
            float r1 = r0.f7338a
            float r1 = r3.H(r1)
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof v.C0924b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            v.b r4 = (v.C0924b) r4
            float r1 = r3.f7338a
            float r4 = r4.f7338a
            boolean r4 = L0.e.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f7338a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CornerSize(size = "
            r0.<init>(r1)
            float r1 = r2.f7338a
            r0.append(r1)
            java.lang.String r1 = ".dp)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
