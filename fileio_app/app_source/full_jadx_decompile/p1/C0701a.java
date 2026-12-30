package p1;
/* renamed from: p1.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0701a {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f5961a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.String f5962b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.String f5963c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Integer f5964d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Integer f5965e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Integer f5966f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Long f5967g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f5968h;

    public /* synthetic */ C0701a(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.Integer r13) {
            r9 = this;
            r8 = 1
            r5 = 0
            r6 = 0
            r7 = 0
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public C0701a(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.Integer r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.Long r8, boolean r9) {
            r1 = this;
            java.lang.String r0 = "uid"
            D1.i.e(r2, r0)
            java.lang.String r0 = "name"
            D1.i.e(r3, r0)
            java.lang.String r0 = "region"
            D1.i.e(r4, r0)
            r1.<init>()
            r1.f5961a = r2
            r1.f5962b = r3
            r1.f5963c = r4
            r1.f5964d = r5
            r1.f5965e = r6
            r1.f5966f = r7
            r1.f5967g = r8
            r1.f5968h = r9
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p1.C0701a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p1.a r5 = (p1.C0701a) r5
            java.lang.String r1 = r5.f5961a
            java.lang.String r3 = r4.f5961a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f5962b
            java.lang.String r3 = r5.f5962b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.f5963c
            java.lang.String r3 = r5.f5963c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Integer r1 = r4.f5964d
            java.lang.Integer r3 = r5.f5964d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Integer r1 = r4.f5965e
            java.lang.Integer r3 = r5.f5965e
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Integer r1 = r4.f5966f
            java.lang.Integer r3 = r5.f5966f
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.Long r1 = r4.f5967g
            java.lang.Long r3 = r5.f5967g
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            boolean r1 = r4.f5968h
            boolean r5 = r5.f5968h
            if (r1 == r5) goto L60
            return r2
        L60:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f5961a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r3.f5962b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r0 = r3.f5963c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            r1 = 0
            java.lang.Integer r2 = r3.f5964d
            if (r2 != 0) goto L21
            r2 = r1
            goto L25
        L21:
            int r2 = r2.hashCode()
        L25:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.f5965e
            if (r2 != 0) goto L2e
            r2 = r1
            goto L32
        L2e:
            int r2 = r2.hashCode()
        L32:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Integer r2 = r3.f5966f
            if (r2 != 0) goto L3b
            r2 = r1
            goto L3f
        L3b:
            int r2 = r2.hashCode()
        L3f:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.Long r2 = r3.f5967g
            if (r2 != 0) goto L47
            goto L4b
        L47:
            int r1 = r2.hashCode()
        L4b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.f5968h
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AccountRow(uid="
            r0.<init>(r1)
            java.lang.String r1 = r2.f5961a
            r0.append(r1)
            java.lang.String r1 = ", name="
            r0.append(r1)
            java.lang.String r1 = r2.f5962b
            r0.append(r1)
            java.lang.String r1 = ", region="
            r0.append(r1)
            java.lang.String r1 = r2.f5963c
            r0.append(r1)
            java.lang.String r1 = ", honorScore="
            r0.append(r1)
            java.lang.Integer r1 = r2.f5964d
            r0.append(r1)
            java.lang.String r1 = ", brRank="
            r0.append(r1)
            java.lang.Integer r1 = r2.f5965e
            r0.append(r1)
            java.lang.String r1 = ", level="
            r0.append(r1)
            java.lang.Integer r1 = r2.f5966f
            r0.append(r1)
            java.lang.String r1 = ", ingameId="
            r0.append(r1)
            java.lang.Long r1 = r2.f5967g
            r0.append(r1)
            java.lang.String r1 = ", enabled="
            r0.append(r1)
            boolean r1 = r2.f5968h
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
