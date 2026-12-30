package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class o {
    public static /* bridge */ /* synthetic */ int a(android.view.inputmethod.DeleteRangeGesture r0) {
            int r0 = r0.getGranularity()
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(android.view.inputmethod.SelectGesture r0) {
            int r0 = r0.getGranularity()
            return r0
    }

    public static /* bridge */ /* synthetic */ int c(android.view.inputmethod.SelectRangeGesture r0) {
            int r0 = r0.getGranularity()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.PointF d(android.view.inputmethod.InsertGesture r0) {
            android.graphics.PointF r0 = r0.getInsertionPoint()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.PointF e(android.view.inputmethod.JoinOrSplitGesture r0) {
            android.graphics.PointF r0 = r0.getJoinOrSplitPoint()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.PointF f(android.view.inputmethod.RemoveSpaceGesture r0) {
            android.graphics.PointF r0 = r0.getStartPoint()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RectF g(android.view.inputmethod.DeleteRangeGesture r0) {
            android.graphics.RectF r0 = r0.getDeletionStartArea()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RectF h(android.view.inputmethod.SelectGesture r0) {
            android.graphics.RectF r0 = r0.getSelectionArea()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.HandwritingGesture i(java.lang.Object r0) {
            android.view.inputmethod.HandwritingGesture r0 = (android.view.inputmethod.HandwritingGesture) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.JoinOrSplitGesture j(java.lang.Object r0) {
            android.view.inputmethod.JoinOrSplitGesture r0 = (android.view.inputmethod.JoinOrSplitGesture) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.inputmethod.SelectGesture k(java.lang.Object r0) {
            android.view.inputmethod.SelectGesture r0 = (android.view.inputmethod.SelectGesture) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.String l(android.view.inputmethod.HandwritingGesture r0) {
            java.lang.String r0 = r0.getFallbackText()
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.String m(android.view.inputmethod.InsertGesture r0) {
            java.lang.String r0 = r0.getTextToInsert()
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean n(java.lang.Object r0) {
            boolean r0 = r0 instanceof android.view.inputmethod.JoinOrSplitGesture
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.PointF o(android.view.inputmethod.RemoveSpaceGesture r0) {
            android.graphics.PointF r0 = r0.getEndPoint()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.RectF p(android.view.inputmethod.DeleteRangeGesture r0) {
            android.graphics.RectF r0 = r0.getDeletionEndArea()
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean q(java.lang.Object r0) {
            boolean r0 = r0 instanceof android.view.inputmethod.SelectGesture
            return r0
    }
}
