package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class n {
    public static /* bridge */ /* synthetic */ int a(android.content.res.Configuration r0) {
            int r0 = r0.fontWeightAdjustment
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Shader.TileMode b() {
            android.graphics.Shader$TileMode r0 = android.graphics.Shader.TileMode.DECAL
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.ScrollCaptureSession c(java.lang.Object r0) {
            android.view.ScrollCaptureSession r0 = (android.view.ScrollCaptureSession) r0
            return r0
    }

    public static /* synthetic */ android.view.ScrollCaptureTarget d(android.view.View r1, android.graphics.Rect r2, android.graphics.Point r3, android.view.ScrollCaptureCallback r4) {
            android.view.ScrollCaptureTarget r0 = new android.view.ScrollCaptureTarget
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.Surface e(android.view.ScrollCaptureSession r0) {
            android.view.Surface r0 = r0.getSurface()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.translation.TranslationRequestValue f(z0.C1011f r0) {
            android.view.translation.TranslationRequestValue r0 = android.view.translation.TranslationRequestValue.forText(r0)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.translation.TranslationResponseValue g(android.view.translation.ViewTranslationResponse r1) {
            java.lang.String r0 = "android:text"
            android.view.translation.TranslationResponseValue r1 = r1.getValue(r0)
            return r1
    }

    public static /* synthetic */ android.view.translation.ViewTranslationRequest.Builder h(android.view.autofill.AutofillId r1, long r2) {
            android.view.translation.ViewTranslationRequest$Builder r0 = new android.view.translation.ViewTranslationRequest$Builder
            r0.<init>(r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.translation.ViewTranslationRequest i(android.view.translation.ViewTranslationRequest.Builder r0) {
            android.view.translation.ViewTranslationRequest r0 = r0.build()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.translation.ViewTranslationResponse j(java.lang.Object r0) {
            android.view.translation.ViewTranslationResponse r0 = (android.view.translation.ViewTranslationResponse) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.CharSequence k(android.view.translation.TranslationResponseValue r0) {
            java.lang.CharSequence r0 = r0.getText()
            return r0
    }

    public static /* synthetic */ void l() {
            android.view.translation.ViewTranslationRequest$Builder r0 = new android.view.translation.ViewTranslationRequest$Builder
            return
    }

    public static /* bridge */ /* synthetic */ void m(android.graphics.Canvas r0, android.graphics.NinePatch r1, android.graphics.Rect r2, android.graphics.Paint r3) {
            r0.drawPatch(r1, r2, r3)
            return
    }

    public static /* bridge */ /* synthetic */ void n(android.graphics.Canvas r0, android.graphics.NinePatch r1, android.graphics.RectF r2, android.graphics.Paint r3) {
            r0.drawPatch(r1, r2, r3)
            return
    }

    public static /* bridge */ /* synthetic */ void o(android.graphics.Canvas r0, int[] r1, int r2, float[] r3, int r4, int r5, android.graphics.fonts.Font r6, android.graphics.Paint r7) {
            r0.drawGlyphs(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public static /* bridge */ /* synthetic */ void p(android.graphics.RenderNode r1) {
            r0 = 0
            r1.setRenderEffect(r0)
            return
    }

    public static /* bridge */ /* synthetic */ void q(android.view.ScrollCaptureTarget r0, android.graphics.Rect r1) {
            r0.setScrollBounds(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void r(android.view.View r1) {
            r0 = 0
            r1.setRenderEffect(r0)
            return
    }

    public static /* bridge */ /* synthetic */ void s(android.view.View r0, android.view.translation.ViewTranslationCallback r1) {
            r0.setViewTranslationCallback(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void t(android.view.translation.ViewTranslationRequest.Builder r1, android.view.translation.TranslationRequestValue r2) {
            java.lang.String r0 = "android:text"
            r1.setValue(r0, r2)
            return
    }

    public static /* bridge */ /* synthetic */ void u(android.view.View r0) {
            r0.clearViewTranslationCallback()
            return
    }
}
