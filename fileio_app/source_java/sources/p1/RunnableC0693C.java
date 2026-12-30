package p1;
/* renamed from: p1.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class RunnableC0693C implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5919d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ com.guild.glory.updated.dbs3.engine.TargetEngineBridge f5920e;

    public /* synthetic */ RunnableC0693C(com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1, int r2) {
            r0 = this;
            r0.f5919d = r2
            r0.f5920e = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f5919d
            switch(r0) {
                case 0: goto L11;
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = r1.f5920e
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge.a(r0)
            return
        Lb:
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = r1.f5920e
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge.g(r0)
            return
        L11:
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r0 = r1.f5920e
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge.d(r0)
            return
    }
}
