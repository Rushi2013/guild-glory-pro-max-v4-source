package p1;
/* renamed from: p1.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class View$OnClickListenerC0704d implements android.view.View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5979a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f5980b;

    public /* synthetic */ View$OnClickListenerC0704d(kotlin.jvm.functions.Function0 r1, int r2) {
            r0 = this;
            r0.f5979a = r2
            r0.f5980b = r1
            r0.<init>()
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r2) {
            r1 = this;
            int r0 = r1.f5979a
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            kotlin.jvm.functions.Function0 r0 = r1.f5980b
            com.guild.glory.updated.dbs3.engine.BotService.c(r0, r2)
            return
        Lb:
            kotlin.jvm.functions.Function0 r0 = r1.f5980b
            com.guild.glory.updated.dbs3.engine.BotService.g(r0, r2)
            return
    }
}
