package androidx.compose.foundation.text.input.internal;
/* compiled from: EditorInfo.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/EditorInfoApi34;", "", "()V", "setHandwritingGestures", "", "editorInfo", "Landroid/view/inputmethod/EditorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class EditorInfoApi34 {
    public static final androidx.compose.foundation.text.input.internal.EditorInfoApi34 INSTANCE = null;

    static {
            androidx.compose.foundation.text.input.internal.EditorInfoApi34 r0 = new androidx.compose.foundation.text.input.internal.EditorInfoApi34
            r0.<init>()
            androidx.compose.foundation.text.input.internal.EditorInfoApi34.INSTANCE = r0
            return
    }

    private EditorInfoApi34() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void setHandwritingGestures(android.view.inputmethod.EditorInfo r9) {
            r8 = this;
            r0 = 7
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.Class<android.view.inputmethod.SelectGesture> r1 = android.view.inputmethod.SelectGesture.class
            r2 = 0
            r0[r2] = r1
            java.lang.Class<android.view.inputmethod.DeleteGesture> r1 = android.view.inputmethod.DeleteGesture.class
            r3 = 1
            r0[r3] = r1
            java.lang.Class<android.view.inputmethod.SelectRangeGesture> r1 = android.view.inputmethod.SelectRangeGesture.class
            r4 = 2
            r0[r4] = r1
            java.lang.Class<android.view.inputmethod.DeleteRangeGesture> r1 = android.view.inputmethod.DeleteRangeGesture.class
            r5 = 3
            r0[r5] = r1
            java.lang.Class<android.view.inputmethod.JoinOrSplitGesture> r1 = android.view.inputmethod.JoinOrSplitGesture.class
            r6 = 4
            r0[r6] = r1
            r1 = 5
            java.lang.Class<android.view.inputmethod.InsertGesture> r7 = android.view.inputmethod.InsertGesture.class
            r0[r1] = r7
            r1 = 6
            java.lang.Class<android.view.inputmethod.RemoveSpaceGesture> r7 = android.view.inputmethod.RemoveSpaceGesture.class
            r0[r1] = r7
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            r9.setSupportedHandwritingGestures(r0)
            java.lang.Class[] r0 = new java.lang.Class[r6]
            java.lang.Class<android.view.inputmethod.SelectGesture> r1 = android.view.inputmethod.SelectGesture.class
            r0[r2] = r1
            java.lang.Class<android.view.inputmethod.DeleteGesture> r1 = android.view.inputmethod.DeleteGesture.class
            r0[r3] = r1
            java.lang.Class<android.view.inputmethod.SelectRangeGesture> r1 = android.view.inputmethod.SelectRangeGesture.class
            r0[r4] = r1
            java.lang.Class<android.view.inputmethod.DeleteRangeGesture> r1 = android.view.inputmethod.DeleteRangeGesture.class
            r0[r5] = r1
            java.util.Set r0 = kotlin.collections.SetsKt.setOf(r0)
            r9.setSupportedHandwritingGesturePreviews(r0)
            return
    }
}
