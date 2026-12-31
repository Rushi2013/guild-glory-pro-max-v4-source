package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\u001a2\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0014\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u001a\u000e\u0010\u0017\u001a\u0004\u0018\u00010\u0018*\u00020\u0015H\u0002\u001a\u001e\u0010\u0019\u001a\u00020\u001a*\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a.\u0010\u001d\u001a\u00020\u001a*\u00020\f2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"ONE_FRAME_120_HERTZ_IN_MILLISECONDS", "", "platformTextInputServiceInterceptor", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "getPlatformTextInputServiceInterceptor", "()Lkotlin/jvm/functions/Function1;", "setPlatformTextInputServiceInterceptor", "(Lkotlin/jvm/functions/Function1;)V", "dot", "", "m1", "Landroidx/compose/ui/graphics/Matrix;", "row", "", "m2", "column", "dot-p89u6pk", "([FI[FI)F", "containsDescendant", "", "Landroid/view/View;", "other", "getContentCaptureSessionCompat", "Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "preTransform", "", "preTransform-JiSxe2E", "([F[F)V", "preTranslate", "x", "y", "tmpMatrix", "preTranslate-cG2Xzmc", "([FFF[F)V", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidComposeView_androidKt {
    private static final long ONE_FRAME_120_HERTZ_IN_MILLISECONDS = 8;
    private static kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.PlatformTextInputService, ? extends androidx.compose.ui.text.input.PlatformTextInputService> platformTextInputServiceInterceptor;

    static {
            androidx.compose.ui.platform.AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1 r0 = androidx.compose.ui.platform.AndroidComposeView_androidKt$platformTextInputServiceInterceptor$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.platform.AndroidComposeView_androidKt.platformTextInputServiceInterceptor = r0
            return
    }

    public static final /* synthetic */ boolean access$containsDescendant(android.view.View r0, android.view.View r1) {
            boolean r0 = containsDescendant(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat access$getContentCaptureSessionCompat(android.view.View r0) {
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r0 = getContentCaptureSessionCompat(r0)
            return r0
    }

    /* renamed from: access$preTransform-JiSxe2E  reason: not valid java name */
    public static final /* synthetic */ void m5509access$preTransformJiSxe2E(float[] r0, float[] r1) {
            m5512preTransformJiSxe2E(r0, r1)
            return
    }

    /* renamed from: access$preTranslate-cG2Xzmc  reason: not valid java name */
    public static final /* synthetic */ void m5510access$preTranslatecG2Xzmc(float[] r0, float r1, float r2, float[] r3) {
            m5513preTranslatecG2Xzmc(r0, r1, r2, r3)
            return
    }

    private static final boolean containsDescendant(android.view.View r2, android.view.View r3) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            android.view.ViewParent r3 = r3.getParent()
        Lc:
            if (r3 == 0) goto L17
            if (r3 != r2) goto L12
            r2 = 1
            return r2
        L12:
            android.view.ViewParent r3 = r3.getParent()
            goto Lc
        L17:
            return r1
    }

    /* renamed from: dot-p89u6pk  reason: not valid java name */
    private static final float m5511dotp89u6pk(float[] r3, int r4, float[] r5, int r6) {
            r0 = 4
            int r4 = r4 * r0
            r1 = r3[r4]
            r2 = r5[r6]
            float r1 = r1 * r2
            int r2 = r4 + 1
            r2 = r3[r2]
            int r0 = r0 + r6
            r0 = r5[r0]
            float r2 = r2 * r0
            float r1 = r1 + r2
            int r0 = r4 + 2
            r0 = r3[r0]
            r2 = 8
            int r2 = r2 + r6
            r2 = r5[r2]
            float r0 = r0 * r2
            float r1 = r1 + r0
            int r4 = r4 + 3
            r3 = r3[r4]
            r4 = 12
            int r4 = r4 + r6
            r4 = r5[r4]
            float r3 = r3 * r4
            float r1 = r1 + r3
            return r1
    }

    private static final androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat getContentCaptureSessionCompat(android.view.View r1) {
            r0 = 1
            androidx.compose.ui.platform.coreshims.ViewCompatShims.setImportantForContentCapture(r1, r0)
            androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat r1 = androidx.compose.ui.platform.coreshims.ViewCompatShims.getContentCaptureSession(r1)
            return r1
    }

    public static final kotlin.jvm.functions.Function1<androidx.compose.ui.text.input.PlatformTextInputService, androidx.compose.ui.text.input.PlatformTextInputService> getPlatformTextInputServiceInterceptor() {
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.PlatformTextInputService, ? extends androidx.compose.ui.text.input.PlatformTextInputService> r0 = androidx.compose.ui.platform.AndroidComposeView_androidKt.platformTextInputServiceInterceptor
            return r0
    }

    /* renamed from: preTransform-JiSxe2E  reason: not valid java name */
    private static final void m5512preTransformJiSxe2E(float[] r21, float[] r22) {
            r0 = r21
            r1 = r22
            r2 = 0
            float r3 = m5511dotp89u6pk(r1, r2, r0, r2)
            r4 = 1
            float r5 = m5511dotp89u6pk(r1, r2, r0, r4)
            r6 = 2
            float r7 = m5511dotp89u6pk(r1, r2, r0, r6)
            r8 = 3
            float r9 = m5511dotp89u6pk(r1, r2, r0, r8)
            float r10 = m5511dotp89u6pk(r1, r4, r0, r2)
            float r11 = m5511dotp89u6pk(r1, r4, r0, r4)
            float r12 = m5511dotp89u6pk(r1, r4, r0, r6)
            float r13 = m5511dotp89u6pk(r1, r4, r0, r8)
            float r14 = m5511dotp89u6pk(r1, r6, r0, r2)
            float r15 = m5511dotp89u6pk(r1, r6, r0, r4)
            float r16 = m5511dotp89u6pk(r1, r6, r0, r6)
            float r17 = m5511dotp89u6pk(r1, r6, r0, r8)
            float r18 = m5511dotp89u6pk(r1, r8, r0, r2)
            float r19 = m5511dotp89u6pk(r1, r8, r0, r4)
            float r20 = m5511dotp89u6pk(r1, r8, r0, r6)
            float r1 = m5511dotp89u6pk(r1, r8, r0, r8)
            r0[r2] = r3
            r0[r4] = r5
            r0[r6] = r7
            r0[r8] = r9
            r2 = 4
            r0[r2] = r10
            r2 = 5
            r0[r2] = r11
            r2 = 6
            r0[r2] = r12
            r2 = 7
            r0[r2] = r13
            r2 = 8
            r0[r2] = r14
            r2 = 9
            r0[r2] = r15
            r2 = 10
            r0[r2] = r16
            r2 = 11
            r0[r2] = r17
            r2 = 12
            r0[r2] = r18
            r2 = 13
            r0[r2] = r19
            r2 = 14
            r0[r2] = r20
            r2 = 15
            r0[r2] = r1
            return
    }

    /* renamed from: preTranslate-cG2Xzmc  reason: not valid java name */
    private static final void m5513preTranslatecG2Xzmc(float[] r6, float r7, float r8, float[] r9) {
            androidx.compose.ui.graphics.Matrix.m4080resetimpl(r9)
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r9
            r1 = r7
            r2 = r8
            androidx.compose.ui.graphics.Matrix.m4091translateimpl$default(r0, r1, r2, r3, r4, r5)
            m5512preTransformJiSxe2E(r6, r9)
            return
    }

    public static final void setPlatformTextInputServiceInterceptor(kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.PlatformTextInputService, ? extends androidx.compose.ui.text.input.PlatformTextInputService> r0) {
            androidx.compose.ui.platform.AndroidComposeView_androidKt.platformTextInputServiceInterceptor = r0
            return
    }
}
