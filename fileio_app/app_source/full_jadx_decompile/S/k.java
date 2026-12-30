package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class k implements S.q {

    /* renamed from: a  reason: collision with root package name */
    public final S.q f2856a;

    /* renamed from: b  reason: collision with root package name */
    public final S.q f2857b;

    public k(S.q r1, S.q r2) {
            r0 = this;
            r0.<init>()
            r0.f2856a = r1
            r0.f2857b = r2
            return
    }

    @Override // S.q
    public final java.lang.Object b(java.lang.Object r2, kotlin.jvm.functions.Function2 r3) {
            r1 = this;
            S.q r0 = r1.f2856a
            java.lang.Object r2 = r0.b(r2, r3)
            S.q r0 = r1.f2857b
            java.lang.Object r2 = r0.b(r2, r3)
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof S.k
            if (r0 == 0) goto L1c
            S.k r3 = (S.k) r3
            S.q r0 = r3.f2856a
            S.q r1 = r2.f2856a
            boolean r0 = D1.i.a(r1, r0)
            if (r0 == 0) goto L1c
            S.q r0 = r2.f2857b
            S.q r3 = r3.f2857b
            boolean r3 = D1.i.a(r0, r3)
            if (r3 == 0) goto L1c
            r3 = 1
            goto L1d
        L1c:
            r3 = 0
        L1d:
            return r3
    }

    @Override // S.q
    public final boolean g(kotlin.jvm.functions.Function1 r2) {
            r1 = this;
            S.q r0 = r1.f2856a
            boolean r0 = r0.g(r2)
            if (r0 == 0) goto L12
            S.q r0 = r1.f2857b
            boolean r2 = r0.g(r2)
            if (r2 == 0) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            S.q r0 = r2.f2856a
            int r0 = r0.hashCode()
            S.q r1 = r2.f2857b
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            S.j r1 = S.j.f2855e
            java.lang.String r2 = ""
            java.lang.Object r1 = r3.b(r2, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
