package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m implements java.lang.Runnable {
    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.String r0 = "EmojiCompat.EmojiCompatInitializer.run"
            int r1 = V0.c.f3006a     // Catch: java.lang.Throwable -> L15
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L15
            boolean r0 = c1.i.c()     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L17
            c1.i r0 = c1.i.a()     // Catch: java.lang.Throwable -> L15
            r0.d()     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r0 = move-exception
            goto L1b
        L17:
            android.os.Trace.endSection()
            return
        L1b:
            int r1 = V0.c.f3006a
            android.os.Trace.endSection()
            throw r0
    }
}
