package M1;
/* renamed from: M1.m  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class C0147m {

    /* renamed from: b  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicIntegerFieldUpdater f2018b = null;
    private volatile int _handled;

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Throwable f2019a;

    static {
            java.lang.Class<M1.m> r0 = M1.C0147m.class
            java.lang.String r1 = "_handled"
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = java.util.concurrent.atomic.AtomicIntegerFieldUpdater.newUpdater(r0, r1)
            M1.C0147m.f2018b = r0
            return
    }

    public C0147m(java.lang.Throwable r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f2019a = r1
            r0._handled = r2
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 91
            r0.append(r1)
            java.lang.Throwable r1 = r2.f2019a
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
