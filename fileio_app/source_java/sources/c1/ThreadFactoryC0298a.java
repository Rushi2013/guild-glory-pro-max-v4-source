package c1;
/* renamed from: c1.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class ThreadFactoryC0298a implements java.util.concurrent.ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ java.lang.String f3900a;

    public /* synthetic */ ThreadFactoryC0298a(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f3900a = r1
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r3) {
            r2 = this;
            java.lang.Thread r0 = new java.lang.Thread
            java.lang.String r1 = r2.f3900a
            r0.<init>(r3, r1)
            r3 = 10
            r0.setPriority(r3)
            return r0
    }
}
