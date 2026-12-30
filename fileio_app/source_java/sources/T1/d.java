package T1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends T1.g {

    /* renamed from: g  reason: collision with root package name */
    public static final T1.d f2928g = null;

    static {
            T1.d r0 = new T1.d
            int r2 = T1.k.f2937c
            int r3 = T1.k.f2938d
            long r4 = T1.k.f2939e
            java.lang.String r6 = T1.k.f2935a
            r0.<init>()
            T1.b r7 = new T1.b
            r1 = r7
            r1.<init>(r2, r3, r4, r6)
            r0.f2930f = r7
            T1.d.f2928g = r0
            return
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Dispatchers.Default cannot be closed"
            r0.<init>(r1)
            throw r0
    }

    @Override // M1.AbstractC0152s
    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "Dispatchers.Default"
            return r0
    }
}
