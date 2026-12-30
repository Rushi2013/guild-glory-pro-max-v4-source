package p1;
/* renamed from: p1.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0714n {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f6004a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.String f6005b;

    public C0714n(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "time"
            D1.i.e(r2, r0)
            java.lang.String r0 = "body"
            D1.i.e(r3, r0)
            r1.<init>()
            r1.f6004a = r2
            r1.f6005b = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p1.C0714n
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.n r5 = (p1.C0714n) r5
            java.lang.String r1 = r5.f6004a
            java.lang.String r3 = r4.f6004a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f6005b
            java.lang.String r5 = r5.f6005b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f6004a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.f6005b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Entry(time="
            r0.<init>(r1)
            java.lang.String r1 = r2.f6004a
            r0.append(r1)
            java.lang.String r1 = ", body="
            r0.append(r1)
            java.lang.String r1 = r2.f6005b
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
