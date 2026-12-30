package r;
/* renamed from: r.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0788d implements r.InterfaceC0792h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6496a;

    public /* synthetic */ C0788d() {
            r1 = this;
            r0 = 1
            r1.f6496a = r0
            r1.<init>()
            return
    }

    @Override // r.InterfaceC0792h
    public final void c(int r1, o0.InterfaceC0531G r2, int[] r3, int[] r4) {
            r0 = this;
            int r2 = r0.f6496a
            switch(r2) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            r1 = 0
            r.AbstractC0794j.b(r3, r4, r1)
            return
        La:
            r2 = 0
            r.AbstractC0794j.c(r1, r3, r4, r2)
            return
    }

    public final java.lang.String toString() {
            r1 = this;
            int r0 = r1.f6496a
            switch(r0) {
                case 0: goto L8;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "Arrangement#Top"
            return r0
        L8:
            java.lang.String r0 = "Arrangement#Bottom"
            return r0
    }
}
