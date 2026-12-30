package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E implements b.InterfaceC0264c {

    /* renamed from: d  reason: collision with root package name */
    public final b.x f3698d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ b.F f3699e;

    public E(b.F r2, b.x r3) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "onBackPressedCallback"
            D1.i.e(r3, r0)
            r1.f3699e = r2
            r1.f3698d = r3
            return
    }

    @Override // b.InterfaceC0264c
    public final void cancel() {
            r4 = this;
            b.F r0 = r4.f3699e
            s1.j r1 = r0.f3701b
            b.x r2 = r4.f3698d
            r1.remove(r2)
            b.x r1 = r0.f3702c
            boolean r1 = D1.i.a(r1, r2)
            r3 = 0
            if (r1 == 0) goto L17
            r2.getClass()
            r0.f3702c = r3
        L17:
            java.util.concurrent.CopyOnWriteArrayList r0 = r2.f3743b
            r0.remove(r4)
            D1.g r0 = r2.f3744c
            if (r0 == 0) goto L23
            r0.invoke()
        L23:
            r2.f3744c = r3
            return
    }
}
