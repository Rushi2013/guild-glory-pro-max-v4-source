package j1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class g {
    public static void a(java.lang.Runnable r3) {
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            F0.D r1 = new F0.D
            r2 = 1
            r1.<init>(r3, r2)
            r0.postFrameCallback(r1)
            return
    }
}
