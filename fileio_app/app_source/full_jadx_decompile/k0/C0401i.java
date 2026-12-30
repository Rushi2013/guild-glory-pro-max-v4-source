package k0;
/* renamed from: k0.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0401i {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f4443a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4444b;

    /* renamed from: c  reason: collision with root package name */
    public int f4445c;

    public C0401i(java.util.List r7, y.s r8) {
            r6 = this;
            r6.<init>()
            r6.f4443a = r7
            r0 = 0
            if (r8 == 0) goto L11
            java.lang.Object r1 = r8.f7950f
            y.s r1 = (y.s) r1
            java.lang.Object r1 = r1.f7950f
            android.view.MotionEvent r1 = (android.view.MotionEvent) r1
            goto L12
        L11:
            r1 = r0
        L12:
            r2 = 0
            if (r1 == 0) goto L1a
            int r1 = r1.getButtonState()
            goto L1b
        L1a:
            r1 = r2
        L1b:
            r6.f4444b = r1
            if (r8 == 0) goto L28
            java.lang.Object r1 = r8.f7950f
            y.s r1 = (y.s) r1
            java.lang.Object r1 = r1.f7950f
            android.view.MotionEvent r1 = (android.view.MotionEvent) r1
            goto L29
        L28:
            r1 = r0
        L29:
            if (r1 == 0) goto L2e
            r1.getMetaState()
        L2e:
            if (r8 == 0) goto L39
            java.lang.Object r8 = r8.f7950f
            y.s r8 = (y.s) r8
            java.lang.Object r8 = r8.f7950f
            r0 = r8
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
        L39:
            r8 = 1
            r1 = 3
            r3 = 2
            if (r0 == 0) goto L59
            int r7 = r0.getActionMasked()
            if (r7 == 0) goto L56
            if (r7 == r8) goto L54
            if (r7 == r3) goto L52
            switch(r7) {
                case 5: goto L56;
                case 6: goto L54;
                case 7: goto L52;
                case 8: goto L50;
                case 9: goto L4e;
                case 10: goto L4c;
                default: goto L4b;
            }
        L4b:
            goto L57
        L4c:
            r2 = 5
            goto L57
        L4e:
            r2 = 4
            goto L57
        L50:
            r2 = 6
            goto L57
        L52:
            r2 = r1
            goto L57
        L54:
            r2 = r3
            goto L57
        L56:
            r2 = r8
        L57:
            r8 = r2
            goto L78
        L59:
            int r0 = r7.size()
        L5d:
            if (r2 >= r0) goto L77
            java.lang.Object r4 = r7.get(r2)
            k0.s r4 = (k0.s) r4
            boolean r5 = k0.q.c(r4)
            if (r5 == 0) goto L6d
            r8 = r3
            goto L78
        L6d:
            boolean r4 = k0.q.a(r4)
            if (r4 == 0) goto L74
            goto L78
        L74:
            int r2 = r2 + 1
            goto L5d
        L77:
            r8 = r1
        L78:
            r6.f4445c = r8
            return
    }
}
