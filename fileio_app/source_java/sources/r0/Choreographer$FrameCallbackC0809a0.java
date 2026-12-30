package r0;
/* renamed from: r0.a0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Choreographer$FrameCallbackC0809a0 implements android.view.Choreographer.FrameCallback, java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ r0.C0811b0 f6756d;

    public Choreographer$FrameCallbackC0809a0(r0.C0811b0 r1) {
            r0 = this;
            r0.<init>()
            r0.f6756d = r1
            return
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r6) {
            r5 = this;
            r0.b0 r0 = r5.f6756d
            android.os.Handler r0 = r0.f6763g
            r0.removeCallbacks(r5)
            r0.b0 r0 = r5.f6756d
            r0.C0811b0.l(r0)
            r0.b0 r0 = r5.f6756d
            java.lang.Object r1 = r0.f6764h
            monitor-enter(r1)
            boolean r2 = r0.f6769m     // Catch: java.lang.Throwable -> L39
            if (r2 != 0) goto L17
            monitor-exit(r1)
            goto L38
        L17:
            r2 = 0
            r0.f6769m = r2     // Catch: java.lang.Throwable -> L39
            java.util.ArrayList r3 = r0.f6766j     // Catch: java.lang.Throwable -> L39
            java.util.ArrayList r4 = r0.f6767k     // Catch: java.lang.Throwable -> L39
            r0.f6766j = r4     // Catch: java.lang.Throwable -> L39
            r0.f6767k = r3     // Catch: java.lang.Throwable -> L39
            monitor-exit(r1)
            int r0 = r3.size()
        L27:
            if (r2 >= r0) goto L35
            java.lang.Object r1 = r3.get(r2)
            android.view.Choreographer$FrameCallback r1 = (android.view.Choreographer.FrameCallback) r1
            r1.doFrame(r6)
            int r2 = r2 + 1
            goto L27
        L35:
            r3.clear()
        L38:
            return
        L39:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            r0.b0 r0 = r3.f6756d
            r0.C0811b0.l(r0)
            r0.b0 r0 = r3.f6756d
            java.lang.Object r1 = r0.f6764h
            monitor-enter(r1)
            java.util.ArrayList r2 = r0.f6766j     // Catch: java.lang.Throwable -> L1b
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L1d
            android.view.Choreographer r2 = r0.f6762f     // Catch: java.lang.Throwable -> L1b
            r2.removeFrameCallback(r3)     // Catch: java.lang.Throwable -> L1b
            r2 = 0
            r0.f6769m = r2     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r0 = move-exception
            goto L1f
        L1d:
            monitor-exit(r1)
            return
        L1f:
            monitor-exit(r1)
            throw r0
    }
}
