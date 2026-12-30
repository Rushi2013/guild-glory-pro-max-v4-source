package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G implements G.A0 {

    /* renamed from: d  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f1343d;

    /* renamed from: e  reason: collision with root package name */
    public G.H f1344e;

    public G(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            r0.<init>()
            r0.f1343d = r1
            return
    }

    @Override // G.A0
    public final void a() {
            r1 = this;
            G.H r0 = r1.f1344e
            if (r0 == 0) goto L7
            r0.a()
        L7:
            r0 = 0
            r1.f1344e = r0
            return
    }

    @Override // G.A0
    public final void b() {
            r2 = this;
            G.I r0 = G.C0089d.f1447h
            kotlin.jvm.functions.Function1 r1 = r2.f1343d
            java.lang.Object r0 = r1.invoke(r0)
            G.H r0 = (G.H) r0
            r2.f1344e = r0
            return
    }

    @Override // G.A0
    public final void c() {
            r0 = this;
            return
    }
}
