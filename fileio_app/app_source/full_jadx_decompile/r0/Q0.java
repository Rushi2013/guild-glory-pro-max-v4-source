package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Q0 {

    /* renamed from: a  reason: collision with root package name */
    public final x0.i f6677a;

    /* renamed from: b  reason: collision with root package name */
    public final j.s f6678b;

    public Q0(x0.m r6, j.r r7) {
            r5 = this;
            r0 = 1
            r5.<init>()
            x0.i r1 = r6.f7834d
            r5.f6677a = r1
            int[] r1 = j.k.f4272a
            j.s r1 = new j.s
            r1.<init>()
            r5.f6678b = r1
            r1 = 4
            java.util.List r6 = x0.m.h(r6, r0, r1)
            int r1 = r6.size()
            r2 = 0
        L1b:
            if (r2 >= r1) goto L34
            java.lang.Object r3 = r6.get(r2)
            x0.m r3 = (x0.m) r3
            int r4 = r3.f7837g
            boolean r4 = r7.b(r4)
            if (r4 == 0) goto L32
            j.s r4 = r5.f6678b
            int r3 = r3.f7837g
            r4.a(r3)
        L32:
            int r2 = r2 + r0
            goto L1b
        L34:
            return
    }
}
