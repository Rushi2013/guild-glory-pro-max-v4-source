package androidx.compose.foundation.text.selection;
/* compiled from: SelectionHandles.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0000\u001a \u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0012H\u0000\"\u0016\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0005\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, d2 = {"HandleHeight", "Landroidx/compose/ui/unit/Dp;", "getHandleHeight", "()F", "F", "HandleWidth", "getHandleWidth", "SelectionHandleInfoKey", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/foundation/text/selection/SelectionHandleInfo;", "getSelectionHandleInfoKey", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "getAdjustedCoordinates", "Landroidx/compose/ui/geometry/Offset;", "position", "getAdjustedCoordinates-k-4lQ0M", "(J)J", "isHandleLtrDirection", "", "direction", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "areHandlesCrossed", "isLeftSelectionHandle", "isStartHandle", "handlesCrossed", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SelectionHandlesKt {
    private static final float HandleHeight = 0.0f;
    private static final float HandleWidth = 0.0f;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.foundation.text.selection.SelectionHandleInfo> SelectionHandleInfoKey = null;

    static {
            r0 = 25
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.text.selection.SelectionHandlesKt.HandleWidth = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.text.selection.SelectionHandlesKt.HandleHeight = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            r1 = 0
            r2 = 2
            java.lang.String r3 = "SelectionHandleInfo"
            r0.<init>(r3, r1, r2, r1)
            androidx.compose.foundation.text.selection.SelectionHandlesKt.SelectionHandleInfoKey = r0
            return
    }

    /* renamed from: getAdjustedCoordinates-k-4lQ0M  reason: not valid java name */
    public static final long m1343getAdjustedCoordinatesk4lQ0M(long r1) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            r2 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 - r2
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r1
    }

    public static final float getHandleHeight() {
            float r0 = androidx.compose.foundation.text.selection.SelectionHandlesKt.HandleHeight
            return r0
    }

    public static final float getHandleWidth() {
            float r0 = androidx.compose.foundation.text.selection.SelectionHandlesKt.HandleWidth
            return r0
    }

    public static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.foundation.text.selection.SelectionHandleInfo> getSelectionHandleInfoKey() {
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.foundation.text.selection.SelectionHandleInfo> r0 = androidx.compose.foundation.text.selection.SelectionHandlesKt.SelectionHandleInfoKey
            return r0
    }

    public static final boolean isHandleLtrDirection(androidx.compose.ui.text.style.ResolvedTextDirection r1, boolean r2) {
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.text.style.ResolvedTextDirection.Ltr
            if (r1 != r0) goto L6
            if (r2 == 0) goto Lc
        L6:
            androidx.compose.ui.text.style.ResolvedTextDirection r0 = androidx.compose.ui.text.style.ResolvedTextDirection.Rtl
            if (r1 != r0) goto Le
            if (r2 == 0) goto Le
        Lc:
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            return r1
    }

    public static final boolean isLeftSelectionHandle(boolean r0, androidx.compose.ui.text.style.ResolvedTextDirection r1, boolean r2) {
            if (r0 == 0) goto L7
            boolean r0 = isHandleLtrDirection(r1, r2)
            goto L10
        L7:
            boolean r0 = isHandleLtrDirection(r1, r2)
            if (r0 != 0) goto Lf
            r0 = 1
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }
}
