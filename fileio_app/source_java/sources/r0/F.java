package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6588e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r0.I f6589f;

    public /* synthetic */ F(r0.I r1, int r2) {
            r0 = this;
            r0.f6588e = r2
            r0.f6589f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f6588e
            switch(r0) {
                case 0: goto L2a;
                default: goto L5;
            }
        L5:
            r0.P0 r5 = (r0.P0) r5
            r0.I r0 = r4.f6589f
            r0.getClass()
            java.util.ArrayList r1 = r5.f6670e
            boolean r1 = r1.contains(r5)
            if (r1 != 0) goto L15
            goto L27
        L15:
            r0.w r1 = r0.f6615d
            q0.h0 r1 = r1.getSnapshotObserver()
            A.g0 r2 = new A.g0
            r3 = 9
            r2.<init>(r5, r3, r0)
            r0.F r0 = r0.f6614M
            r1.a(r5, r0, r2)
        L27:
            r1.m r5 = r1.C0871m.f7018a
            return r5
        L2a:
            android.view.accessibility.AccessibilityEvent r5 = (android.view.accessibility.AccessibilityEvent) r5
            r0.I r0 = r4.f6589f
            r0.w r1 = r0.f6615d
            android.view.ViewParent r1 = r1.getParent()
            r0.w r0 = r0.f6615d
            boolean r5 = r1.requestSendAccessibilityEvent(r0, r5)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
    }
}
