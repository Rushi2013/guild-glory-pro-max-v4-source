package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class n0 {

    /* renamed from: a  reason: collision with root package name */
    public static final java.lang.ThreadLocal f2022a = null;

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            M1.n0.f2022a = r0
            return
    }

    public static M1.L a() {
            java.lang.ThreadLocal r0 = M1.n0.f2022a
            java.lang.Object r1 = r0.get()
            M1.L r1 = (M1.L) r1
            if (r1 != 0) goto L16
            M1.d r1 = new M1.d
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r1.<init>(r2)
            r0.set(r1)
        L16:
            return r1
    }
}
