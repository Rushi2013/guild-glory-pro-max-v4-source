package A0;
/* renamed from: A0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class AbstractC0032d {
    public static /* synthetic */ android.graphics.text.LineBreakConfig.Builder a() {
            android.graphics.text.LineBreakConfig$Builder r0 = new android.graphics.text.LineBreakConfig$Builder
            r0.<init>()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.text.LineBreakConfig.Builder b(android.graphics.text.LineBreakConfig.Builder r0, int r1) {
            android.graphics.text.LineBreakConfig$Builder r0 = r0.setLineBreakStyle(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.text.LineBreakConfig c(android.graphics.text.LineBreakConfig.Builder r0) {
            android.graphics.text.LineBreakConfig r0 = r0.build()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.text.BoringLayout.Metrics d(java.lang.CharSequence r2, android.text.TextPaint r3, android.text.TextDirectionHeuristic r4) {
            r0 = 1
            r1 = 0
            android.text.BoringLayout$Metrics r2 = android.text.BoringLayout.isBoring(r2, r3, r4, r0, r1)
            return r2
    }

    public static /* synthetic */ android.text.BoringLayout e(java.lang.CharSequence r13, android.text.TextPaint r14, int r15, android.text.Layout.Alignment r16, float r17, float r18, android.text.BoringLayout.Metrics r19, boolean r20, boolean r21, android.text.TextUtils.TruncateAt r22, int r23) {
            android.text.BoringLayout r12 = new android.text.BoringLayout
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r22
            r10 = r23
            r11 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction f() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.CursorAnchorInfo.Builder g(android.view.inputmethod.CursorAnchorInfo.Builder r0, android.view.inputmethod.EditorBoundsInfo r1) {
            android.view.inputmethod.CursorAnchorInfo$Builder r0 = r0.setEditorBoundsInfo(r1)
            return r0
    }

    public static /* synthetic */ android.view.inputmethod.EditorBoundsInfo.Builder h() {
            android.view.inputmethod.EditorBoundsInfo$Builder r0 = new android.view.inputmethod.EditorBoundsInfo$Builder
            r0.<init>()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.EditorBoundsInfo.Builder i(android.view.inputmethod.EditorBoundsInfo.Builder r0, android.graphics.RectF r1) {
            android.view.inputmethod.EditorBoundsInfo$Builder r0 = r0.setEditorBounds(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.EditorBoundsInfo j(android.view.inputmethod.EditorBoundsInfo.Builder r0) {
            android.view.inputmethod.EditorBoundsInfo r0 = r0.build()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.window.OnBackInvokedDispatcher k(O0.y r0) {
            android.window.OnBackInvokedDispatcher r0 = r0.getOnBackInvokedDispatcher()
            return r0
    }

    public static /* bridge */ /* synthetic */ void l(android.text.StaticLayout.Builder r0, android.graphics.text.LineBreakConfig r1) {
            r0.setLineBreakConfig(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void m(android.view.inputmethod.InputMethodManager r0, android.view.View r1) {
            r0.startStylusHandwriting(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean n(android.text.BoringLayout r0) {
            boolean r0 = r0.isFallbackLineSpacingEnabled()
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean o(android.text.StaticLayout r0) {
            boolean r0 = r0.isFallbackLineSpacingEnabled()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.text.LineBreakConfig.Builder p(android.graphics.text.LineBreakConfig.Builder r0, int r1) {
            android.graphics.text.LineBreakConfig$Builder r0 = r0.setLineBreakWordStyle(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.EditorBoundsInfo.Builder q(android.view.inputmethod.EditorBoundsInfo.Builder r0, android.graphics.RectF r1) {
            android.view.inputmethod.EditorBoundsInfo$Builder r0 = r0.setHandwritingBounds(r1)
            return r0
    }
}
