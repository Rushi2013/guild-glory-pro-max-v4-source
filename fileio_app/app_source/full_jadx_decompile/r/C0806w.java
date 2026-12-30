package r;
/* renamed from: r.w  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0806w {

    /* renamed from: a  reason: collision with root package name */
    public final S.g f6543a;

    public C0806w(S.g r1) {
            r0 = this;
            r0.<init>()
            r0.f6543a = r1
            return
    }

    public final int a(int r3, L0.k r4) {
            r2 = this;
            S.g r0 = r2.f6543a
            r1 = 0
            int r3 = r0.a(r1, r3, r4)
            return r3
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof r.C0806w
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.w r4 = (r.C0806w) r4
            S.g r1 = r3.f6543a
            S.g r4 = r4.f6543a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            S.g r0 = r1.f6543a
            float r0 = r0.f2851a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HorizontalCrossAxisAlignment(horizontal="
            r0.<init>(r1)
            S.g r1 = r2.f6543a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
