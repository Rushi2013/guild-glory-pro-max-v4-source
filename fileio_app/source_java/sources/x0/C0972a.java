package x0;
/* renamed from: x0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0972a {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f7785a;

    /* renamed from: b  reason: collision with root package name */
    public final r1.InterfaceC0861c f7786b;

    public C0972a(java.lang.String r1, r1.InterfaceC0861c r2) {
            r0 = this;
            r0.<init>()
            r0.f7785a = r1
            r0.f7786b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof x0.C0972a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            x0.a r5 = (x0.C0972a) r5
            java.lang.String r1 = r5.f7785a
            java.lang.String r3 = r4.f7785a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            r1.c r1 = r4.f7786b
            r1.c r5 = r5.f7786b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f7785a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            r1.c r2 = r3.f7786b
            if (r2 == 0) goto L15
            int r0 = r2.hashCode()
        L15:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AccessibilityAction(label="
            r0.<init>(r1)
            java.lang.String r1 = r2.f7785a
            r0.append(r1)
            java.lang.String r1 = ", action="
            r0.append(r1)
            r1.c r1 = r2.f7786b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
