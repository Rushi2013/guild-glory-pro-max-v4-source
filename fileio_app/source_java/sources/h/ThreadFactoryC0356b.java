package h;
/* renamed from: h.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class ThreadFactoryC0356b implements java.util.concurrent.ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f4172a;

    public ThreadFactoryC0356b() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicInteger r0 = new java.util.concurrent.atomic.AtomicInteger
            r1 = 0
            r0.<init>(r1)
            r2.f4172a = r0
            return
    }

    @Override // java.util.concurrent.ThreadFactory
    public final java.lang.Thread newThread(java.lang.Runnable r3) {
            r2 = this;
            java.lang.Thread r0 = new java.lang.Thread
            r0.<init>(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "arch_disk_io_"
            r3.<init>(r1)
            java.util.concurrent.atomic.AtomicInteger r1 = r2.f4172a
            int r1 = r1.getAndIncrement()
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            r0.setName(r3)
            return r0
    }
}
