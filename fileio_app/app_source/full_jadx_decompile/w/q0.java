package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class q0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f7664a;

    /* renamed from: b  reason: collision with root package name */
    public y.s f7665b;

    /* renamed from: c  reason: collision with root package name */
    public y.s f7666c;

    /* renamed from: d  reason: collision with root package name */
    public int f7667d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Long f7668e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f7669f;

    public q0() {
            r1 = this;
            r1.<init>()
            r0 = 100000(0x186a0, float:1.4013E-40)
            r1.f7664a = r0
            return
    }

    public final void a(F0.y r6) {
            r5 = this;
            r0 = 0
            r5.f7669f = r0
            y.s r0 = r5.f7665b
            r1 = 0
            if (r0 == 0) goto Ld
            java.lang.Object r0 = r0.f7950f
            F0.y r0 = (F0.y) r0
            goto Le
        Ld:
            r0 = r1
        Le:
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L15
            return
        L15:
            z0.f r0 = r6.f1289a
            java.lang.String r2 = r0.f8132a
            y.s r3 = r5.f7665b
            if (r3 == 0) goto L26
            java.lang.Object r3 = r3.f7950f
            F0.y r3 = (F0.y) r3
            z0.f r3 = r3.f1289a
            java.lang.String r3 = r3.f8132a
            goto L27
        L26:
            r3 = r1
        L27:
            boolean r2 = D1.i.a(r2, r3)
            if (r2 == 0) goto L35
            y.s r0 = r5.f7665b
            if (r0 != 0) goto L32
            goto L34
        L32:
            r0.f7950f = r6
        L34:
            return
        L35:
            y.s r2 = r5.f7665b
            y.s r3 = new y.s
            r4 = 22
            r3.<init>(r2, r4, r6)
            r5.f7665b = r3
            r5.f7666c = r1
            int r6 = r5.f7667d
            java.lang.String r0 = r0.f8132a
            int r0 = r0.length()
            int r0 = r0 + r6
            r5.f7667d = r0
            int r6 = r5.f7664a
            if (r0 <= r6) goto L78
            y.s r6 = r5.f7665b
            if (r6 == 0) goto L5a
            java.lang.Object r0 = r6.f7949e
            y.s r0 = (y.s) r0
            goto L5b
        L5a:
            r0 = r1
        L5b:
            if (r0 != 0) goto L5e
            goto L78
        L5e:
            if (r6 == 0) goto L6b
            java.lang.Object r0 = r6.f7949e
            y.s r0 = (y.s) r0
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r0.f7949e
            y.s r0 = (y.s) r0
            goto L6c
        L6b:
            r0 = r1
        L6c:
            if (r0 == 0) goto L73
            java.lang.Object r6 = r6.f7949e
            y.s r6 = (y.s) r6
            goto L5e
        L73:
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6.f7949e = r1
        L78:
            return
    }
}
