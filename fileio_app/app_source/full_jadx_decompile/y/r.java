package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r implements F0.i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ F0.i[] f7947a;

    public r(F0.i[] r1) {
            r0 = this;
            r0.<init>()
            r0.f7947a = r1
            return
    }

    @Override // F0.i
    public final void a(F0.j r5) {
            r4 = this;
            F0.i[] r0 = r4.f7947a
            int r1 = r0.length
            r2 = 0
        L4:
            if (r2 >= r1) goto Le
            r3 = r0[r2]
            r3.a(r5)
            int r2 = r2 + 1
            goto L4
        Le:
            return
    }
}
