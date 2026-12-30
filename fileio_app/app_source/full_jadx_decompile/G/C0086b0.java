package G;
/* renamed from: G.b0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0086b0 {

    /* renamed from: a  reason: collision with root package name */
    public final j.z f1438a;

    public /* synthetic */ C0086b0(j.z r1) {
            r0 = this;
            r0.<init>()
            r0.f1438a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof G.C0086b0
            r1 = 0
            if (r0 != 0) goto L6
            goto L14
        L6:
            G.b0 r3 = (G.C0086b0) r3
            j.z r3 = r3.f1438a
            j.z r0 = r2.f1438a
            boolean r3 = D1.i.a(r0, r3)
            if (r3 != 0) goto L13
            goto L14
        L13:
            r1 = 1
        L14:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            j.z r0 = r1.f1438a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MutableScatterMultiMap(map="
            r0.<init>(r1)
            j.z r1 = r2.f1438a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
