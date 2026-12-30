package r;
/* renamed from: r.x  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0807x implements r.T {

    /* renamed from: a  reason: collision with root package name */
    public final r.T f6544a;

    /* renamed from: b  reason: collision with root package name */
    public final r.T f6545b;

    public C0807x(r.T r1, r.T r2) {
            r0 = this;
            r0.<init>()
            r0.f6544a = r1
            r0.f6545b = r2
            return
    }

    @Override // r.T
    public final int a(L0.b r3) {
            r2 = this;
            r.T r0 = r2.f6544a
            int r0 = r0.a(r3)
            r.T r1 = r2.f6545b
            int r3 = r1.a(r3)
            int r0 = r0 - r3
            if (r0 >= 0) goto L10
            r0 = 0
        L10:
            return r0
    }

    @Override // r.T
    public final int b(L0.b r3, L0.k r4) {
            r2 = this;
            r.T r0 = r2.f6544a
            int r0 = r0.b(r3, r4)
            r.T r1 = r2.f6545b
            int r3 = r1.b(r3, r4)
            int r0 = r0 - r3
            if (r0 >= 0) goto L10
            r0 = 0
        L10:
            return r0
    }

    @Override // r.T
    public final int c(L0.b r3) {
            r2 = this;
            r.T r0 = r2.f6544a
            int r0 = r0.c(r3)
            r.T r1 = r2.f6545b
            int r3 = r1.c(r3)
            int r0 = r0 - r3
            if (r0 >= 0) goto L10
            r0 = 0
        L10:
            return r0
    }

    @Override // r.T
    public final int d(L0.b r3, L0.k r4) {
            r2 = this;
            r.T r0 = r2.f6544a
            int r0 = r0.d(r3, r4)
            r.T r1 = r2.f6545b
            int r3 = r1.d(r3, r4)
            int r0 = r0 - r3
            if (r0 >= 0) goto L10
            r0 = 0
        L10:
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof r.C0807x
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.x r5 = (r.C0807x) r5
            r.T r1 = r5.f6544a
            r.T r3 = r4.f6544a
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L21
            r.T r5 = r5.f6545b
            r.T r1 = r4.f6545b
            boolean r5 = D1.i.a(r5, r1)
            if (r5 == 0) goto L21
            goto L22
        L21:
            r0 = r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r.T r0 = r2.f6544a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            r.T r1 = r2.f6545b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            r.T r1 = r2.f6544a
            r0.append(r1)
            java.lang.String r1 = " - "
            r0.append(r1)
            r.T r1 = r2.f6545b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
