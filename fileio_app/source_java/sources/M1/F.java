package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F implements M1.i0, kotlin.jvm.functions.Function1 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1957d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f1958e;

    public /* synthetic */ F(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f1957d = r1
            r0.f1958e = r2
            r0.<init>()
            return
    }

    public final void a(java.lang.Throwable r2) {
            r1 = this;
            int r0 = r1.f1957d
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f1958e
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r2)
            return
        Ld:
            java.lang.Object r2 = r1.f1958e
            M1.E r2 = (M1.E) r2
            r2.a()
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f1957d
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r1.a(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        Ld:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r1.a(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            int r0 = r2.f1957d
            switch(r0) {
                case 0: goto L31;
                default: goto L5;
            }
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InvokeOnCancel["
            r0.<init>(r1)
            java.lang.Object r1 = r2.f1958e
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            java.lang.String r1 = M1.AbstractC0157x.h(r2)
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
        L31:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DisposeOnCancel["
            r0.<init>(r1)
            java.lang.Object r1 = r2.f1958e
            M1.E r1 = (M1.E) r1
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
