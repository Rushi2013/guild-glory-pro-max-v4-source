package M1;
/* renamed from: M1.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0148n {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f2020a;

    /* renamed from: b  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2021b;

    public C0148n(java.lang.Object r1, kotlin.jvm.functions.Function1 r2) {
            r0 = this;
            r0.<init>()
            r0.f2020a = r1
            r0.f2021b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof M1.C0148n
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            M1.n r5 = (M1.C0148n) r5
            java.lang.Object r1 = r5.f2020a
            java.lang.Object r3 = r4.f2020a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            kotlin.jvm.functions.Function1 r1 = r4.f2021b
            kotlin.jvm.functions.Function1 r5 = r5.f2021b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            java.lang.Object r0 = r2.f2020a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1 r1 = r2.f2021b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CompletedWithCancellation(result="
            r0.<init>(r1)
            java.lang.Object r1 = r2.f2020a
            r0.append(r1)
            java.lang.String r1 = ", onCancellation="
            r0.append(r1)
            kotlin.jvm.functions.Function1 r1 = r2.f2021b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
