package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class O {

    /* renamed from: a  reason: collision with root package name */
    public static final r0.O f6666a = null;

    static {
            r0.O r0 = new r0.O
            r0.<init>()
            r0.O.f6666a = r0
            return
    }

    public final void a(android.view.View r2, k0.o r3) {
            r1 = this;
            boolean r0 = r3 instanceof k0.C0393a
            if (r0 == 0) goto L11
            android.content.Context r0 = r2.getContext()
            k0.a r3 = (k0.C0393a) r3
            int r3 = r3.f4420b
            android.view.PointerIcon r3 = android.view.PointerIcon.getSystemIcon(r0, r3)
            goto L1b
        L11:
            android.content.Context r3 = r2.getContext()
            r0 = 1000(0x3e8, float:1.401E-42)
            android.view.PointerIcon r3 = android.view.PointerIcon.getSystemIcon(r3, r0)
        L1b:
            android.view.PointerIcon r0 = r2.getPointerIcon()
            boolean r0 = D1.i.a(r0, r3)
            if (r0 != 0) goto L28
            r2.setPointerIcon(r3)
        L28:
            return
    }
}
