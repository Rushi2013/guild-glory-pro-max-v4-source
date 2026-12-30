package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x extends android.view.ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2369a;

    public /* synthetic */ x(int r1) {
            r0 = this;
            r0.f2369a = r1
            r0.<init>()
            return
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(android.view.View r3, android.graphics.Outline r4) {
            r2 = this;
            int r0 = r2.f2369a
            switch(r0) {
                case 0: goto L38;
                case 1: goto L27;
                case 2: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer"
            D1.i.c(r3, r0)
            r0.Y0 r3 = (r0.Y0) r3
            r0.E0 r3 = r3.f6737h
            android.graphics.Outline r3 = r3.b()
            D1.i.b(r3)
            r4.set(r3)
            return
        L19:
            boolean r0 = r3 instanceof c0.o
            if (r0 == 0) goto L26
            c0.o r3 = (c0.o) r3
            android.graphics.Outline r3 = r3.f3894h
            if (r3 == 0) goto L26
            r4.set(r3)
        L26:
            return
        L27:
            int r0 = r3.getWidth()
            int r3 = r3.getHeight()
            r1 = 0
            r4.setRect(r1, r1, r0, r3)
            r3 = 0
            r4.setAlpha(r3)
            return
        L38:
            int r0 = r3.getWidth()
            int r3 = r3.getHeight()
            r1 = 0
            r4.setRect(r1, r1, r0, r3)
            r3 = 0
            r4.setAlpha(r3)
            return
    }
}
