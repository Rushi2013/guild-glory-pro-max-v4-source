package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class P {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Integer f1397a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f1398b;

    public P(java.lang.Integer r1, java.lang.Object r2) {
            r0 = this;
            r0.<init>()
            r0.f1397a = r1
            r0.f1398b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof G.P
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            G.P r5 = (G.P) r5
            java.lang.Integer r1 = r5.f1397a
            java.lang.Integer r3 = r4.f1397a
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Object r1 = r4.f1398b
            java.lang.Object r5 = r5.f1398b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.Integer r0 = r3.f1397a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Object r1 = r3.f1398b
            boolean r2 = r1 instanceof java.lang.Enum
            if (r2 == 0) goto L15
            java.lang.Enum r1 = (java.lang.Enum) r1
            int r1 = r1.ordinal()
            goto L1d
        L15:
            if (r1 == 0) goto L1c
            int r1 = r1.hashCode()
            goto L1d
        L1c:
            r1 = 0
        L1d:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "JoinedKey(left="
            r0.<init>(r1)
            java.lang.Integer r1 = r2.f1397a
            r0.append(r1)
            java.lang.String r1 = ", right="
            r0.append(r1)
            java.lang.Object r1 = r2.f1398b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
