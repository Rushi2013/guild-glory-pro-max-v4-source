package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final android.util.SparseArray f3942a;

    /* renamed from: b  reason: collision with root package name */
    public c1.u f3943b;

    public s(int r2) {
            r1 = this;
            r1.<init>()
            android.util.SparseArray r0 = new android.util.SparseArray
            r0.<init>(r2)
            r1.f3942a = r0
            return
    }

    public final void a(c1.u r5, int r6, int r7) {
            r4 = this;
            int r0 = r5.a(r6)
            android.util.SparseArray r1 = r4.f3942a
            if (r1 != 0) goto La
            r0 = 0
            goto L10
        La:
            java.lang.Object r0 = r1.get(r0)
            c1.s r0 = (c1.s) r0
        L10:
            r2 = 1
            if (r0 != 0) goto L1f
            c1.s r0 = new c1.s
            r0.<init>(r2)
            int r3 = r5.a(r6)
            r1.put(r3, r0)
        L1f:
            if (r7 <= r6) goto L26
            int r6 = r6 + r2
            r0.a(r5, r6, r7)
            goto L28
        L26:
            r0.f3943b = r5
        L28:
            return
    }
}
