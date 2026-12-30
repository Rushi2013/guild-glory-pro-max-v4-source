package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends java.lang.RuntimeException {

    /* renamed from: d  reason: collision with root package name */
    public final transient v1.i f2786d;

    public f(v1.i r1) {
            r0 = this;
            r0.<init>()
            r0.f2786d = r1
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r1 = this;
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1.setStackTrace(r0)
            return r1
    }

    @Override // java.lang.Throwable
    public final java.lang.String getLocalizedMessage() {
            r1 = this;
            v1.i r0 = r1.f2786d
            java.lang.String r0 = r0.toString()
            return r0
    }
}
