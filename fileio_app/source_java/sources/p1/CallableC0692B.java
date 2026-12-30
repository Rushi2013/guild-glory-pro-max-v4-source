package p1;
/* renamed from: p1.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class CallableC0692B implements java.util.concurrent.Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5916a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.guild.glory.updated.dbs3.engine.TargetEngineBridge f5917b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5918c;

    public /* synthetic */ CallableC0692B(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1, java.lang.Object r2, int r3) {
            r0 = this;
            r0.f5916a = r3
            r0.f5917b = r1
            r0.f5918c = r2
            r0.<init>()
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() {
            r2 = this;
            int r0 = r2.f5916a
            switch(r0) {
                case 0: goto L1b;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = r2.f5917b
            java.lang.Object r1 = r2.f5918c
            java.util.List r1 = (java.util.List) r1
            java.lang.String r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.e(r0, r1)
            return r0
        L10:
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = r2.f5917b
            java.lang.Object r1 = r2.f5918c
            java.io.File r1 = (java.io.File) r1
            java.lang.String r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.i(r0, r1)
            return r0
        L1b:
            java.lang.Object r0 = r2.f5918c
            java.lang.String r0 = (java.lang.String) r0
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1 = r2.f5917b
            java.lang.Boolean r0 = com.guild.glory.updated.dbs3.engine.TargetEngineBridge.f(r1, r0)
            return r0
    }
}
