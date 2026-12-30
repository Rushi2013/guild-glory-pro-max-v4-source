package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n1 extends android.database.ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ O1.b f6862a;

    public n1(O1.b r1, android.os.Handler r2) {
            r0 = this;
            r0.f6862a = r1
            r0.<init>(r2)
            return
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean r1, android.net.Uri r2) {
            r0 = this;
            r1.m r1 = r1.C0871m.f7018a
            O1.b r2 = r0.f6862a
            r2.m(r1)
            return
    }
}
