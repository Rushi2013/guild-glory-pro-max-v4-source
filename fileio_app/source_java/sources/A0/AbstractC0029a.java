package A0;
/* renamed from: A0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class AbstractC0029a {
    public static /* bridge */ /* synthetic */ java.lang.Class A() {
            java.lang.Class<android.view.inputmethod.JoinOrSplitGesture> r0 = android.view.inputmethod.JoinOrSplitGesture.class
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean B(java.lang.Object r0) {
            boolean r0 = r0 instanceof android.view.inputmethod.RemoveSpaceGesture
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Class C() {
            java.lang.Class<android.view.inputmethod.InsertGesture> r0 = android.view.inputmethod.InsertGesture.class
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Class D() {
            java.lang.Class<android.view.inputmethod.RemoveSpaceGesture> r0 = android.view.inputmethod.RemoveSpaceGesture.class
            return r0
    }

    public static /* bridge */ /* synthetic */ int a(android.view.ViewConfiguration r0) {
            int r0 = r0.getScaledHandwritingSlop()
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(android.view.inputmethod.DeleteGesture r0) {
            int r0 = r0.getGranularity()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RectF c(android.view.inputmethod.DeleteGesture r0) {
            android.graphics.RectF r0 = r0.getDeletionArea()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RectF d(android.view.inputmethod.SelectRangeGesture r0) {
            android.graphics.RectF r0 = r0.getSelectionStartArea()
            return r0
    }

    public static /* synthetic */ android.text.GraphemeClusterSegmentFinder e(java.lang.CharSequence r1, android.text.TextPaint r2) {
            android.text.GraphemeClusterSegmentFinder r0 = new android.text.GraphemeClusterSegmentFinder
            r0.<init>(r1, r2)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.text.SegmentFinder f(java.lang.Object r0) {
            android.text.SegmentFinder r0 = (android.text.SegmentFinder) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.DeleteGesture g(java.lang.Object r0) {
            android.view.inputmethod.DeleteGesture r0 = (android.view.inputmethod.DeleteGesture) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.DeleteRangeGesture h(java.lang.Object r0) {
            android.view.inputmethod.DeleteRangeGesture r0 = (android.view.inputmethod.DeleteRangeGesture) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.InsertGesture i(java.lang.Object r0) {
            android.view.inputmethod.InsertGesture r0 = (android.view.inputmethod.InsertGesture) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.RemoveSpaceGesture j(java.lang.Object r0) {
            android.view.inputmethod.RemoveSpaceGesture r0 = (android.view.inputmethod.RemoveSpaceGesture) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.SelectRangeGesture k(java.lang.Object r0) {
            android.view.inputmethod.SelectRangeGesture r0 = (android.view.inputmethod.SelectRangeGesture) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Class l() {
            java.lang.Class<android.view.inputmethod.SelectGesture> r0 = android.view.inputmethod.SelectGesture.class
            return r0
    }

    public static /* synthetic */ void m() {
            android.text.GraphemeClusterSegmentFinder r0 = new android.text.GraphemeClusterSegmentFinder
            return
    }

    public static /* bridge */ /* synthetic */ void n(android.view.inputmethod.CursorAnchorInfo.Builder r0, float r1, float r2, float r3, float r4) {
            r0.addVisibleLineBounds(r1, r2, r3, r4)
            return
    }

    public static /* bridge */ /* synthetic */ void o(android.view.inputmethod.EditorInfo r0, java.util.List r1) {
            r0.setSupportedHandwritingGestures(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void p(android.view.inputmethod.EditorInfo r0, java.util.Set r1) {
            r0.setSupportedHandwritingGesturePreviews(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean q(java.lang.Object r0) {
            boolean r0 = r0 instanceof android.view.inputmethod.DeleteGesture
            return r0
    }

    public static /* bridge */ /* synthetic */ int[] r(android.text.Layout r0, android.graphics.RectF r1, android.text.SegmentFinder r2, A0.C0030b r3) {
            int[] r0 = r0.getRangeForRect(r1, r2, r3)
            return r0
    }

    public static /* bridge */ /* synthetic */ int s(android.view.ViewConfiguration r0) {
            int r0 = r0.getScaledHandwritingGestureLineMargin()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RectF t(android.view.inputmethod.SelectRangeGesture r0) {
            android.graphics.RectF r0 = r0.getSelectionEndArea()
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Class u() {
            java.lang.Class<android.view.inputmethod.SelectRangeGesture> r0 = android.view.inputmethod.SelectRangeGesture.class
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean v(java.lang.Object r0) {
            boolean r0 = r0 instanceof android.view.inputmethod.SelectRangeGesture
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Class w() {
            java.lang.Class<android.view.inputmethod.DeleteRangeGesture> r0 = android.view.inputmethod.DeleteRangeGesture.class
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean x(java.lang.Object r0) {
            boolean r0 = r0 instanceof android.view.inputmethod.DeleteRangeGesture
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Class y() {
            java.lang.Class<android.view.inputmethod.DeleteGesture> r0 = android.view.inputmethod.DeleteGesture.class
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean z(java.lang.Object r0) {
            boolean r0 = r0 instanceof android.view.inputmethod.InsertGesture
            return r0
    }
}
