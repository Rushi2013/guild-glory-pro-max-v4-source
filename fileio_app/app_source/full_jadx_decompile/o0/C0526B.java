package o0;
/* renamed from: o0.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0526B extends o0.AbstractC0536L {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f5229b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f5230c;

    public /* synthetic */ C0526B(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f5229b = r1
            r0.f5230c = r2
            r0.<init>()
            return
    }

    @Override // o0.AbstractC0536L
    public final L0.k b() {
            r1 = this;
            int r0 = r1.f5229b
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f5230c
            r0.w r0 = (r0.C0851w) r0
            L0.k r0 = r0.getLayoutDirection()
            return r0
        Le:
            java.lang.Object r0 = r1.f5230c
            q0.N r0 = (q0.N) r0
            L0.k r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // o0.AbstractC0536L
    public final int c() {
            r1 = this;
            int r0 = r1.f5229b
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f5230c
            r0.w r0 = (r0.C0851w) r0
            q0.D r0 = r0.getRoot()
            q0.K r0 = r0.f6121z
            q0.J r0 = r0.f6196r
            int r0 = r0.f5239d
            return r0
        L14:
            java.lang.Object r0 = r1.f5230c
            q0.N r0 = (q0.N) r0
            int r0 = r0.Z()
            return r0
    }
}
