package z0;
/* renamed from: z0.I  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1005I {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f8113a;

    public C1005I(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f8113a = r1
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof z0.C1005I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.I r4 = (z0.C1005I) r4
            java.lang.String r4 = r4.f8113a
            java.lang.String r1 = r3.f8113a
            boolean r4 = D1.i.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f8113a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VerbatimTtsAnnotation(verbatim="
            r0.<init>(r1)
            java.lang.String r1 = r2.f8113a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
