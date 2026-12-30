package q1;
/* renamed from: q1.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0774a extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f6359h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.io.File f6360i;

    public C0774a(q1.C0779f r1, java.io.File r2, v1.d r3) {
            r0 = this;
            r0.f6359h = r1
            r0.f6360i = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            q1.a r3 = new q1.a
            q1.f r0 = r2.f6359h
            java.io.File r1 = r2.f6360i
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r2) {
            r1 = this;
            Y.d.o0(r2)
            q1.f r2 = r1.f6359h
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r2 = r2.f6372d
            java.io.File r0 = r1.f6360i
            java.lang.String r2 = r2.exportAccounts(r0)
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            q1.a r1 = (q1.C0774a) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
