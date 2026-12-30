package p1;
/* renamed from: p1.y  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0725y extends p1.AbstractC0691A {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f6076a;

    public C0725y(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f6076a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof p1.C0725y
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.y r4 = (p1.C0725y) r4
            r4.getClass()
            java.lang.String r1 = r3.f6076a
            java.lang.String r4 = r4.f6076a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.f6076a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            r1 = 499245618(0x1dc1e232, float:5.1320555E-21)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Paused(reason=Service is temporarily unavailable.\nPlease try again later., link="
            r0.<init>(r1)
            java.lang.String r1 = r2.f6076a
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
