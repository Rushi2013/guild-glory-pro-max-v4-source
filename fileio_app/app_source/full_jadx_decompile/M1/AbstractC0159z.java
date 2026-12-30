package M1;
/* renamed from: M1.z  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0159z {

    /* renamed from: a  reason: collision with root package name */
    public static final M1.A f2048a = null;

    static {
            java.lang.String r0 = "kotlinx.coroutines.main.delay"
            int r1 = R1.v.f2819a
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.SecurityException -> L9
            goto La
        L9:
            r0 = 0
        La:
            if (r0 == 0) goto L11
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 != 0) goto L17
            M1.y r0 = M1.RunnableC0158y.f2046m
            goto L26
        L17:
            T1.d r0 = M1.D.f1955a
            N1.d r0 = R1.n.f2811a
            N1.d r1 = r0.f2057i
            boolean r1 = r0 instanceof M1.A
            if (r1 != 0) goto L24
            M1.y r0 = M1.RunnableC0158y.f2046m
            goto L26
        L24:
            M1.A r0 = (M1.A) r0
        L26:
            M1.AbstractC0159z.f2048a = r0
            return
    }
}
