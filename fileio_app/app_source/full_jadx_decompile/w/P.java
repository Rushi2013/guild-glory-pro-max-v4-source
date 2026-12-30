package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class P {

    /* renamed from: a  reason: collision with root package name */
    public final int f7398a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Boolean f7399b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7400c;

    /* renamed from: d  reason: collision with root package name */
    public final int f7401d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Boolean f7402e;

    /* renamed from: f  reason: collision with root package name */
    public final G0.b f7403f;

    static {
            return
    }

    public P(int r2, int r3) {
            r1 = this;
            r3 = r3 & 4
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r1.<init>()
            r3 = -1
            r1.f7398a = r3
            r0 = 0
            r1.f7399b = r0
            r1.f7400c = r2
            r1.f7401d = r3
            r1.f7402e = r0
            r1.f7403f = r0
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof w.P
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            w.P r5 = (w.P) r5
            int r1 = r5.f7398a
            int r3 = r4.f7398a
            boolean r1 = F0.o.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Boolean r1 = r4.f7399b
            java.lang.Boolean r3 = r5.f7399b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.f7400c
            int r3 = r5.f7400c
            boolean r1 = F0.p.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            int r1 = r4.f7401d
            int r3 = r5.f7401d
            boolean r1 = F0.l.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            r1 = 0
            boolean r1 = D1.i.a(r1, r1)
            if (r1 != 0) goto L40
            return r2
        L40:
            java.lang.Boolean r1 = r4.f7402e
            java.lang.Boolean r3 = r5.f7402e
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L4b
            return r2
        L4b:
            G0.b r1 = r4.f7403f
            G0.b r5 = r5.f7403f
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L56
            return r2
        L56:
            return r0
    }

    public final int hashCode() {
            r5 = this;
            int r0 = r5.f7398a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.Boolean r3 = r5.f7399b
            if (r3 == 0) goto L13
            int r3 = r3.hashCode()
            goto L14
        L13:
            r3 = r2
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            int r3 = r5.f7400c
            int r0 = m.AbstractC0457g.a(r3, r0, r1)
            int r3 = r5.f7401d
            r4 = 961(0x3c1, float:1.347E-42)
            int r0 = m.AbstractC0457g.a(r3, r0, r4)
            java.lang.Boolean r3 = r5.f7402e
            if (r3 == 0) goto L2d
            int r3 = r3.hashCode()
            goto L2e
        L2d:
            r3 = r2
        L2e:
            int r0 = r0 + r3
            int r0 = r0 * r1
            G0.b r1 = r5.f7403f
            if (r1 == 0) goto L3a
            java.util.List r1 = r1.f1653d
            int r2 = r1.hashCode()
        L3a:
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "KeyboardOptions(capitalization="
            r0.<init>(r1)
            int r1 = r2.f7398a
            java.lang.String r1 = F0.o.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", autoCorrectEnabled="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f7399b
            r0.append(r1)
            java.lang.String r1 = ", keyboardType="
            r0.append(r1)
            int r1 = r2.f7400c
            java.lang.String r1 = F0.p.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", imeAction="
            r0.append(r1)
            int r1 = r2.f7401d
            java.lang.String r1 = F0.l.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", platformImeOptions=nullshowKeyboardOnFocus="
            r0.append(r1)
            java.lang.Boolean r1 = r2.f7402e
            r0.append(r1)
            java.lang.String r1 = ", hintLocales="
            r0.append(r1)
            G0.b r1 = r2.f7403f
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
