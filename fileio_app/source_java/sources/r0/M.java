package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class M implements android.view.translation.ViewTranslationCallback {

    /* renamed from: a  reason: collision with root package name */
    public static final r0.M f6650a = null;

    static {
            r0.M r0 = new r0.M
            r0.<init>()
            r0.M.f6650a = r0
            return
    }

    public final boolean onClearTranslation(android.view.View r15) {
            r14 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            D1.i.c(r15, r0)
            r0.w r15 = (r0.C0851w) r15
            U.d r15 = r15.getContentCaptureManager$ui_release()
            r0 = 1
            r15.f2964j = r0
            j.r r15 = r15.f()
            java.lang.Object[] r1 = r15.f4297c
            long[] r15 = r15.f4295a
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L80
            r3 = 0
            r4 = r3
        L1d:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L7b
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L37:
            if (r9 >= r7) goto L79
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L75
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            r0.R0 r10 = (r0.R0) r10
            x0.m r10 = r10.f6679a
            x0.i r10 = r10.f7834d
            x0.s r11 = x0.p.f7881w
            java.util.LinkedHashMap r10 = r10.f7825d
            java.lang.Object r11 = r10.get(r11)
            r12 = 0
            if (r11 != 0) goto L59
            r11 = r12
        L59:
            if (r11 == 0) goto L75
            x0.s r11 = x0.h.f7810l
            java.lang.Object r10 = r10.get(r11)
            if (r10 != 0) goto L64
            goto L65
        L64:
            r12 = r10
        L65:
            x0.a r12 = (x0.C0972a) r12
            if (r12 == 0) goto L75
            r1.c r10 = r12.f7786b
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            if (r10 == 0) goto L75
            java.lang.Object r10 = r10.invoke()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
        L75:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L37
        L79:
            if (r7 != r8) goto L80
        L7b:
            if (r4 == r2) goto L80
            int r4 = r4 + 1
            goto L1d
        L80:
            return r0
    }

    public final boolean onHideTranslation(android.view.View r15) {
            r14 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            D1.i.c(r15, r0)
            r0.w r15 = (r0.C0851w) r15
            U.d r15 = r15.getContentCaptureManager$ui_release()
            r0 = 1
            r15.f2964j = r0
            j.r r15 = r15.f()
            java.lang.Object[] r1 = r15.f4297c
            long[] r15 = r15.f4295a
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L88
            r3 = 0
            r4 = r3
        L1d:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L83
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L37:
            if (r9 >= r7) goto L81
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L7d
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            r0.R0 r10 = (r0.R0) r10
            x0.m r10 = r10.f6679a
            x0.i r10 = r10.f7834d
            x0.s r11 = x0.p.f7881w
            java.util.LinkedHashMap r10 = r10.f7825d
            java.lang.Object r11 = r10.get(r11)
            r12 = 0
            if (r11 != 0) goto L59
            r11 = r12
        L59:
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            boolean r11 = D1.i.a(r11, r13)
            if (r11 == 0) goto L7d
            x0.s r11 = x0.h.f7809k
            java.lang.Object r10 = r10.get(r11)
            if (r10 != 0) goto L6a
            goto L6b
        L6a:
            r12 = r10
        L6b:
            x0.a r12 = (x0.C0972a) r12
            if (r12 == 0) goto L7d
            r1.c r10 = r12.f7786b
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            if (r10 == 0) goto L7d
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.Object r10 = r10.invoke(r11)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
        L7d:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L37
        L81:
            if (r7 != r8) goto L88
        L83:
            if (r4 == r2) goto L88
            int r4 = r4 + 1
            goto L1d
        L88:
            return r0
    }

    public final boolean onShowTranslation(android.view.View r14) {
            r13 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.platform.AndroidComposeView"
            D1.i.c(r14, r0)
            r0.w r14 = (r0.C0851w) r14
            U.d r14 = r14.getContentCaptureManager$ui_release()
            r0 = 2
            r14.f2964j = r0
            j.r r14 = r14.f()
            java.lang.Object[] r1 = r14.f4297c
            long[] r14 = r14.f4295a
            int r2 = r14.length
            int r2 = r2 - r0
            if (r2 < 0) goto L87
            r0 = 0
            r3 = r0
        L1c:
            r4 = r14[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L82
            int r6 = r3 - r2
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r0
        L36:
            if (r8 >= r6) goto L80
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L7c
            int r9 = r3 << 3
            int r9 = r9 + r8
            r9 = r1[r9]
            r0.R0 r9 = (r0.R0) r9
            x0.m r9 = r9.f6679a
            x0.i r9 = r9.f7834d
            x0.s r10 = x0.p.f7881w
            java.util.LinkedHashMap r9 = r9.f7825d
            java.lang.Object r10 = r9.get(r10)
            r11 = 0
            if (r10 != 0) goto L58
            r10 = r11
        L58:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            boolean r10 = D1.i.a(r10, r12)
            if (r10 == 0) goto L7c
            x0.s r10 = x0.h.f7809k
            java.lang.Object r9 = r9.get(r10)
            if (r9 != 0) goto L69
            goto L6a
        L69:
            r11 = r9
        L6a:
            x0.a r11 = (x0.C0972a) r11
            if (r11 == 0) goto L7c
            r1.c r9 = r11.f7786b
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            if (r9 == 0) goto L7c
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            java.lang.Object r9 = r9.invoke(r10)
            java.lang.Boolean r9 = (java.lang.Boolean) r9
        L7c:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L36
        L80:
            if (r6 != r7) goto L87
        L82:
            if (r3 == r2) goto L87
            int r3 = r3 + 1
            goto L1c
        L87:
            r14 = 1
            return r14
    }
}
