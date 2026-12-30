package u;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j implements u.InterfaceC0917a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ q0.InterfaceC0760l f7333d;

    public j(q0.InterfaceC0760l r1) {
            r0 = this;
            r0.<init>()
            r0.f7333d = r1
            return
    }

    @Override // u.InterfaceC0917a
    public final java.lang.Object M(q0.Z r4, kotlin.jvm.functions.Function0 r5, x1.c r6) {
            r3 = this;
            q0.l r6 = r3.f7333d
            android.view.View r6 = q0.AbstractC0754f.v(r6)
            r0 = 0
            long r0 = r4.M(r0)
            java.lang.Object r4 = r5.invoke()
            Y.e r4 = (Y.e) r4
            if (r4 == 0) goto L19
            Y.e r4 = r4.h(r0)
            goto L1a
        L19:
            r4 = 0
        L1a:
            if (r4 == 0) goto L31
            android.graphics.Rect r5 = new android.graphics.Rect
            float r0 = r4.f3097a
            int r0 = (int) r0
            float r1 = r4.f3098b
            int r1 = (int) r1
            float r2 = r4.f3099c
            int r2 = (int) r2
            float r4 = r4.f3100d
            int r4 = (int) r4
            r5.<init>(r0, r1, r2, r4)
            r4 = 0
            r6.requestRectangleOnScreen(r5, r4)
        L31:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
