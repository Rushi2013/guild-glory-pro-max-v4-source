package p1;
/* renamed from: p1.J  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0700J {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f5952a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.String f5953b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.String f5954c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f5955d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Integer f5956e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Integer f5957f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Integer f5958g;

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.Long f5959h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f5960i;

    public C0700J(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.Integer r8, java.lang.Long r9, boolean r10) {
            r1 = this;
            java.lang.String r0 = "name"
            D1.i.e(r4, r0)
            java.lang.String r0 = "region"
            D1.i.e(r5, r0)
            r1.<init>()
            r1.f5952a = r2
            r1.f5953b = r3
            r1.f5954c = r4
            r1.f5955d = r5
            r1.f5956e = r6
            r1.f5957f = r7
            r1.f5958g = r8
            r1.f5959h = r9
            r1.f5960i = r10
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p1.C0700J
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.J r5 = (p1.C0700J) r5
            java.lang.String r1 = r5.f5952a
            java.lang.String r3 = r4.f5952a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f5953b
            java.lang.String r3 = r5.f5953b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f5954c
            java.lang.String r3 = r5.f5954c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.f5955d
            java.lang.String r3 = r5.f5955d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Integer r1 = r4.f5956e
            java.lang.Integer r3 = r5.f5956e
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Integer r1 = r4.f5957f
            java.lang.Integer r3 = r5.f5957f
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.Integer r1 = r4.f5958g
            java.lang.Integer r3 = r5.f5958g
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.Long r1 = r4.f5959h
            java.lang.Long r3 = r5.f5959h
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            boolean r1 = r4.f5960i
            boolean r5 = r5.f5960i
            if (r1 == r5) goto L6b
            return r2
        L6b:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f5952a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r3.f5953b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r0 = r3.f5954c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r3.f5955d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            r0 = 0
            java.lang.Integer r2 = r3.f5956e
            if (r2 != 0) goto L2a
            r2 = r0
            goto L2e
        L2a:
            int r2 = r2.hashCode()
        L2e:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Integer r2 = r3.f5957f
            if (r2 != 0) goto L37
            r2 = r0
            goto L3b
        L37:
            int r2 = r2.hashCode()
        L3b:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Integer r2 = r3.f5958g
            if (r2 != 0) goto L44
            r2 = r0
            goto L48
        L44:
            int r2 = r2.hashCode()
        L48:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Long r2 = r3.f5959h
            if (r2 != 0) goto L50
            goto L54
        L50:
            int r0 = r2.hashCode()
        L54:
            int r1 = r1 + r0
            int r1 = r1 * 31
            boolean r0 = r3.f5960i
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransferAccount(uid="
            r0.<init>(r1)
            java.lang.String r1 = r2.f5952a
            r0.append(r1)
            java.lang.String r1 = ", password="
            r0.append(r1)
            java.lang.String r1 = r2.f5953b
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = r2.f5954c
            r0.append(r1)
            java.lang.String r1 = ", region="
            r0.append(r1)
            java.lang.String r1 = r2.f5955d
            r0.append(r1)
            java.lang.String r1 = ", honorScore="
            r0.append(r1)
            java.lang.Integer r1 = r2.f5956e
            r0.append(r1)
            java.lang.String r1 = ", brRank="
            r0.append(r1)
            java.lang.Integer r1 = r2.f5957f
            r0.append(r1)
            java.lang.String r1 = ", level="
            r0.append(r1)
            java.lang.Integer r1 = r2.f5958g
            r0.append(r1)
            java.lang.String r1 = ", ingameId="
            r0.append(r1)
            java.lang.Long r1 = r2.f5959h
            r0.append(r1)
            java.lang.String r1 = ", enabled="
            r0.append(r1)
            boolean r1 = r2.f5960i
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
