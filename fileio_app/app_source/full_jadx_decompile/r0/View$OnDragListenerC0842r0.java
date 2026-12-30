package r0;
/* renamed from: r0.r0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class View$OnDragListenerC0842r0 implements android.view.View.OnDragListener, V.b {

    /* renamed from: a  reason: collision with root package name */
    public final V.f f6875a;

    /* renamed from: b  reason: collision with root package name */
    public final j.C0380g f6876b;

    /* renamed from: c  reason: collision with root package name */
    public final androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1 f6877c;

    public View$OnDragListenerC0842r0(r0.C0836o r2) {
            r1 = this;
            r1.<init>()
            V.f r2 = new V.f
            r2.<init>()
            r1.f6875a = r2
            j.g r2 = new j.g
            r0 = 0
            r2.<init>(r0)
            r1.f6876b = r2
            androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1 r2 = new androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
            r2.<init>(r1)
            r1.f6877c = r2
            return
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(android.view.View r5, android.view.DragEvent r6) {
            r4 = this;
            A.Z r5 = new A.Z
            r0 = 11
            r5.<init>(r0, r6)
            int r6 = r6.getAction()
            V.f r0 = r4.f6875a
            q0.o0 r1 = q0.o0.f6331d
            r2 = 0
            switch(r6) {
                case 1: goto L36;
                case 2: goto L32;
                case 3: goto L2d;
                case 4: goto L1c;
                case 5: goto L18;
                case 6: goto L14;
                default: goto L13;
            }
        L13:
            goto L66
        L14:
            r0.y0(r5)
            goto L66
        L18:
            r0.x0(r5)
            goto L66
        L1c:
            V.e r5 = new V.e
            r6 = 1
            r5.<init>(r6)
            java.lang.Object r6 = r5.invoke(r0)
            if (r6 == r1) goto L29
            goto L66
        L29:
            q0.AbstractC0754f.x(r0, r5)
            goto L66
        L2d:
            boolean r2 = r0.w0(r5)
            goto L66
        L32:
            r0.z0(r5)
            goto L66
        L36:
            D1.p r6 = new D1.p
            r6.<init>()
            V.d r2 = new V.d
            r2.<init>(r5, r0, r6)
            java.lang.Object r3 = r2.invoke(r0)
            if (r3 == r1) goto L47
            goto L4a
        L47:
            q0.AbstractC0754f.x(r0, r2)
        L4a:
            boolean r2 = r6.f939d
            j.g r6 = r4.f6876b
            r6.getClass()
            j.b r0 = new j.b
            r0.<init>(r6)
        L56:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L66
            java.lang.Object r6 = r0.next()
            V.f r6 = (V.f) r6
            r6.A0(r5)
            goto L56
        L66:
            return r2
    }
}
