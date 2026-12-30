package z0;
/* renamed from: z0.E  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1001E {

    /* renamed from: a  reason: collision with root package name */
    public final z0.z f8101a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.z f8102b;

    /* renamed from: c  reason: collision with root package name */
    public final z0.z f8103c;

    /* renamed from: d  reason: collision with root package name */
    public final z0.z f8104d;

    public C1001E(z0.z r1, z0.z r2, z0.z r3, z0.z r4) {
            r0 = this;
            r0.<init>()
            r0.f8101a = r1
            r0.f8102b = r2
            r0.f8103c = r3
            r0.f8104d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3b
            boolean r2 = r5 instanceof z0.C1001E
            if (r2 != 0) goto Lc
            goto L3b
        Lc:
            z0.E r5 = (z0.C1001E) r5
            z0.z r2 = r5.f8101a
            z0.z r3 = r4.f8101a
            boolean r2 = D1.i.a(r3, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            z0.z r2 = r4.f8102b
            z0.z r3 = r5.f8102b
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L24
            return r1
        L24:
            z0.z r2 = r4.f8103c
            z0.z r3 = r5.f8103c
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L2f
            return r1
        L2f:
            z0.z r2 = r4.f8104d
            z0.z r5 = r5.f8104d
            boolean r5 = D1.i.a(r2, r5)
            if (r5 != 0) goto L3a
            return r1
        L3a:
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            z0.z r1 = r3.f8101a
            if (r1 == 0) goto La
            int r1 = r1.hashCode()
            goto Lb
        La:
            r1 = r0
        Lb:
            int r1 = r1 * 31
            z0.z r2 = r3.f8102b
            if (r2 == 0) goto L16
            int r2 = r2.hashCode()
            goto L17
        L16:
            r2 = r0
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            z0.z r2 = r3.f8103c
            if (r2 == 0) goto L23
            int r2 = r2.hashCode()
            goto L24
        L23:
            r2 = r0
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            z0.z r2 = r3.f8104d
            if (r2 == 0) goto L2f
            int r0 = r2.hashCode()
        L2f:
            int r1 = r1 + r0
            return r1
    }
}
