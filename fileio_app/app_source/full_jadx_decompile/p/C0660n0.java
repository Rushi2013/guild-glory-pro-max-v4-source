package p;
/* renamed from: p.n0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0660n0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5828e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f5829f;

    public /* synthetic */ C0660n0(G.InterfaceC0088c0 r1, int r2) {
            r0 = this;
            r0.f5828e = r2
            r0.f5829f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r1.m r0 = r1.C0871m.f7018a
            G.c0 r1 = r4.f5829f
            int r2 = r4.f5828e
            switch(r2) {
                case 0: goto L29;
                case 1: goto L1c;
                default: goto L9;
            }
        L9:
            Y.c r5 = (Y.c) r5
            long r2 = r5.f3093a
            java.lang.Object r5 = r1.getValue()
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            Y.c r1 = new Y.c
            r1.<init>(r2)
            r5.invoke(r1)
            return r0
        L1c:
            android.content.res.Configuration r5 = (android.content.res.Configuration) r5
            android.content.res.Configuration r2 = new android.content.res.Configuration
            r2.<init>(r5)
            G.z r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3578a
            r1.setValue(r2)
            return r0
        L29:
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            java.lang.Object r0 = r1.getValue()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Object r5 = r0.invoke(r5)
            java.lang.Float r5 = (java.lang.Float) r5
            return r5
    }
}
