package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class V extends java.util.concurrent.CancellationException {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1424d;

    public V() {
            r1 = this;
            r0 = 0
            r1.f1424d = r0
            java.lang.String r0 = "The coroutine scope left the composition"
            r1.<init>(r0)
            return
    }

    public /* synthetic */ V(java.lang.String r1, int r2) {
            r0 = this;
            r0.f1424d = r2
            r0.<init>(r1)
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r1 = this;
            int r0 = r1.f1424d
            switch(r0) {
                case 0: goto L26;
                case 1: goto L1f;
                case 2: goto L19;
                case 3: goto L13;
                case 4: goto Lc;
                default: goto L5;
            }
        L5:
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1.setStackTrace(r0)
            return r1
        Lc:
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1.setStackTrace(r0)
            return r1
        L13:
            java.lang.StackTraceElement[] r0 = k0.q.f4457b
            r1.setStackTrace(r0)
            return r1
        L19:
            java.lang.StackTraceElement[] r0 = S.a.f2832e
            r1.setStackTrace(r0)
            return r1
        L1f:
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1.setStackTrace(r0)
            return r1
        L26:
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            r1.setStackTrace(r0)
            return r1
    }
}
