package r;
/* renamed from: r.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0797m implements o0.InterfaceC0529E {

    /* renamed from: b  reason: collision with root package name */
    public static final r.C0797m f6512b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final r.C0797m f6513c = null;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6514a;

    static {
            r.m r0 = new r.m
            r1 = 0
            r0.<init>(r1)
            r.C0797m.f6512b = r0
            r.m r0 = new r.m
            r1 = 1
            r0.<init>(r1)
            r.C0797m.f6513c = r0
            return
    }

    public /* synthetic */ C0797m(int r1) {
            r0 = this;
            r0.f6514a = r1
            r0.<init>()
            return
    }

    @Override // o0.InterfaceC0529E
    public final o0.InterfaceC0530F c(o0.InterfaceC0531G r3, java.util.List r4, long r5) {
            r2 = this;
            int r4 = r2.f6514a
            switch(r4) {
                case 0: goto L25;
                default: goto L5;
            }
        L5:
            boolean r4 = L0.a.f(r5)
            r0 = 0
            if (r4 == 0) goto L11
            int r4 = L0.a.h(r5)
            goto L12
        L11:
            r4 = r0
        L12:
            boolean r1 = L0.a.e(r5)
            if (r1 == 0) goto L1c
            int r0 = L0.a.g(r5)
        L1c:
            r.l r5 = r.C0796l.f6510h
            s1.u r6 = s1.u.f7170d
            o0.F r3 = r3.s(r4, r0, r6, r5)
            return r3
        L25:
            int r4 = L0.a.j(r5)
            int r5 = L0.a.i(r5)
            r.l r6 = r.C0796l.f6508f
            s1.u r0 = s1.u.f7170d
            o0.F r3 = r3.s(r4, r5, r0, r6)
            return r3
    }
}
