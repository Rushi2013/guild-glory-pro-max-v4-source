package R1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f2816a = 0;

    static {
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            java.lang.Class<a.a> r1 = a.AbstractC0220a.class
            java.lang.String r1 = r1.getSimpleName()
            java.lang.StackTraceElement[] r0 = r0.getStackTrace()
            r2 = 0
            r0 = r0[r2]
            java.lang.StackTraceElement r2 = new java.lang.StackTraceElement
            java.lang.String r3 = "_COROUTINE."
            java.lang.String r1 = r3.concat(r1)
            java.lang.String r3 = r0.getFileName()
            int r0 = r0.getLineNumber()
            java.lang.String r4 = "_"
            r2.<init>(r1, r4, r3, r0)
            java.lang.Class<x1.a> r0 = x1.a.class
            java.lang.String r0 = r0.getCanonicalName()     // Catch: java.lang.Throwable -> L2e
            goto L33
        L2e:
            r0 = move-exception
            r1.i r0 = Y.d.O(r0)
        L33:
            java.lang.Throwable r1 = r1.AbstractC0868j.a(r0)
            if (r1 != 0) goto L3a
            goto L3c
        L3a:
            java.lang.String r0 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl"
        L3c:
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Class<R1.t> r0 = R1.t.class
            java.lang.String r0 = r0.getCanonicalName()     // Catch: java.lang.Throwable -> L45
            goto L4a
        L45:
            r0 = move-exception
            r1.i r0 = Y.d.O(r0)
        L4a:
            java.lang.Throwable r1 = r1.AbstractC0868j.a(r0)
            if (r1 != 0) goto L51
            goto L53
        L51:
            java.lang.String r0 = "kotlinx.coroutines.internal.StackTraceRecoveryKt"
        L53:
            java.lang.String r0 = (java.lang.String) r0
            return
    }
}
