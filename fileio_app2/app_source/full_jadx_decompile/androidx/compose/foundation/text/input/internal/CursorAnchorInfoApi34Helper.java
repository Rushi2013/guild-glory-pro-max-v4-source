package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyCursorAnchorInfoBuilder.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/input/internal/CursorAnchorInfoApi34Helper;", "", "()V", "addVisibleLineBounds", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "builder", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "innerTextFieldBounds", "Landroidx/compose/ui/geometry/Rect;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CursorAnchorInfoApi34Helper {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi34Helper INSTANCE = null;

    static {
            androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi34Helper r0 = new androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi34Helper
            r0.<init>()
            androidx.compose.foundation.text.input.internal.CursorAnchorInfoApi34Helper.INSTANCE = r0
            return
    }

    private CursorAnchorInfoApi34Helper() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final android.view.inputmethod.CursorAnchorInfo.Builder addVisibleLineBounds(android.view.inputmethod.CursorAnchorInfo.Builder r5, androidx.compose.ui.text.TextLayoutResult r6, androidx.compose.ui.geometry.Rect r7) {
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L30
            float r0 = r7.getTop()
            int r0 = r6.getLineForVerticalPosition(r0)
            float r7 = r7.getBottom()
            int r7 = r6.getLineForVerticalPosition(r7)
            if (r0 > r7) goto L30
        L18:
            float r1 = r6.getLineLeft(r0)
            float r2 = r6.getLineTop(r0)
            float r3 = r6.getLineRight(r0)
            float r4 = r6.getLineBottom(r0)
            r5.addVisibleLineBounds(r1, r2, r3, r4)
            if (r0 == r7) goto L30
            int r0 = r0 + 1
            goto L18
        L30:
            return r5
    }
}
