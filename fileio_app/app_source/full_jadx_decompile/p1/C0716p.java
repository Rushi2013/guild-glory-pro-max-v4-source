package p1;
/* renamed from: p1.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0716p {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.ArrayList f6023a;

    /* renamed from: b  reason: collision with root package name */
    public final int f6024b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6025c;

    public C0716p(java.util.ArrayList r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f6023a = r1
            r0.f6024b = r2
            r0.f6025c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p1.C0716p
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.p r5 = (p1.C0716p) r5
            java.util.ArrayList r1 = r5.f6023a
            java.util.ArrayList r3 = r4.f6023a
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f6024b
            int r3 = r5.f6024b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.f6025c
            int r5 = r5.f6025c
            if (r1 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.util.ArrayList r0 = r3.f6023a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f6024b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r1 = r3.f6025c
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParsedAccounts(accounts="
            r0.<init>(r1)
            java.util.ArrayList r1 = r2.f6023a
            r0.append(r1)
            java.lang.String r1 = ", skipped="
            r0.append(r1)
            int r1 = r2.f6024b
            r0.append(r1)
            java.lang.String r1 = ", truncated="
            r0.append(r1)
            int r1 = r2.f6025c
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
