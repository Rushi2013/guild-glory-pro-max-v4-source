package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyCursorAnchorInfoBuilder.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/CursorAnchorInfoApi33Helper;", "", "()V", "setEditorBoundsInfo", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "decorationBoxBounds", "Landroidx/compose/ui/geometry/Rect;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CursorAnchorInfoApi33Helper {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi33Helper INSTANCE = null;

    static {
            androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi33Helper r0 = new androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi33Helper
            r0.<init>()
            androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi33Helper.INSTANCE = r0
            return
    }

    private CursorAnchorInfoApi33Helper() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final android.view.inputmethod.CursorAnchorInfo.Builder setEditorBoundsInfo(android.view.inputmethod.CursorAnchorInfo.Builder r2, androidx.compose.ui.geometry.Rect r3) {
            android.view.inputmethod.EditorBoundsInfo$Builder r0 = new android.view.inputmethod.EditorBoundsInfo$Builder
            r0.<init>()
            android.graphics.RectF r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toAndroidRectF(r3)
            android.view.inputmethod.EditorBoundsInfo$Builder r0 = r0.setEditorBounds(r1)
            android.graphics.RectF r3 = androidx.compose.ui.graphics.RectHelper_androidKt.toAndroidRectF(r3)
            android.view.inputmethod.EditorBoundsInfo$Builder r3 = r0.setHandwritingBounds(r3)
            android.view.inputmethod.EditorBoundsInfo r3 = r3.build()
            android.view.inputmethod.CursorAnchorInfo$Builder r2 = r2.setEditorBoundsInfo(r3)
            return r2
    }
}
