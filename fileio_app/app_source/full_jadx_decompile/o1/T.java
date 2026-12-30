package o1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class T implements kotlin.jvm.functions.Function0 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5369d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5370e;

    public /* synthetic */ T(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f5369d = r1
            r0.f5370e = r2
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f5369d
            switch(r0) {
                case 0: goto L18;
                case 1: goto Le;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f5370e
            android.content.Context r0 = (android.content.Context) r0
            p1.v r0 = com.guild.glory.updated.dbs3.engine.EngineSpoofContext.a(r0)
            return r0
        Le:
            java.lang.Object r0 = r1.f5370e
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L18:
            java.lang.Object r0 = r1.f5370e
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r0.invoke()
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
