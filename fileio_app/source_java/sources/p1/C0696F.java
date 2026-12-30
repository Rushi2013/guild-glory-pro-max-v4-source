package p1;
/* renamed from: p1.F  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0696F {
    public final synchronized com.guild.glory.updated.dbs3.engine.TargetEngineBridge a(android.content.Context r3) {
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = "context"
            D1.i.e(r3, r0)     // Catch: java.lang.Throwable -> L1f
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.access$getInstance$cp()     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L21
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = new com.guild.glory.updated.dbs3.engine.TargetEngineBridge     // Catch: java.lang.Throwable -> L1f
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = "getApplicationContext(...)"
            D1.i.d(r3, r1)     // Catch: java.lang.Throwable -> L1f
            r1 = 0
            r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L1f
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge.access$setInstance$cp(r0)     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r3 = move-exception
            goto L23
        L21:
            monitor-exit(r2)
            return r0
        L23:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r3
    }
}
