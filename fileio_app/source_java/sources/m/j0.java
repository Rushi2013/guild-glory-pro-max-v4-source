package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j0 implements G.H {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4844a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4845b;

    public /* synthetic */ j0(m.h0 r1, int r2) {
            r0 = this;
            r0.f4844a = r2
            r0.f4845b = r1
            r0.<init>()
            return
    }

    @Override // G.H
    public final void a() {
            r1 = this;
            int r0 = r1.f4844a
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            m.h0 r0 = r1.f4845b
            r0.i()
            return
        Lb:
            m.h0 r0 = r1.f4845b
            r0.i()
            return
    }
}
