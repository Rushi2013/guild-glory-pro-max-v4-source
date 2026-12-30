package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    public final long f730a;

    /* renamed from: b  reason: collision with root package name */
    public final C.C0045h f731b;

    public j0() {
            r2 = this;
            long r0 = Z.C0218t.f3288g
            r2.<init>()
            r2.f730a = r0
            r0 = 0
            r2.f731b = r0
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof D.j0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D.j0 r8 = (D.j0) r8
            long r3 = r8.f730a
            long r5 = r7.f730a
            boolean r1 = Z.C0218t.c(r5, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            C.h r1 = r7.f731b
            C.h r8 = r8.f731b
            boolean r8 = D1.i.a(r1, r8)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = Z.C0218t.f3289h
            long r0 = r2.f730a
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 * 31
            C.h r1 = r2.f731b
            if (r1 == 0) goto L13
            int r1 = r1.hashCode()
            goto L14
        L13:
            r1 = 0
        L14:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RippleConfiguration(color="
            r0.<init>(r1)
            long r1 = r4.f730a
            java.lang.String r3 = ", rippleAlpha="
            A.AbstractC0016m.l(r1, r0, r3)
            C.h r1 = r4.f731b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
