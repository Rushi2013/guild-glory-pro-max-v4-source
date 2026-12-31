package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextFieldMagnifier.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"calculateSelectionMagnifierCenterAndroid", "Landroidx/compose/ui/geometry/Offset;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "selectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "magnifierSize", "Landroidx/compose/ui/unit/IntSize;", "calculateSelectionMagnifierCenterAndroid-hUlJWOE", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;J)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldMagnifierKt {

    /* compiled from: TextFieldMagnifier.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.foundation.text.Handle[] r0 = androidx.compose.foundation.text.Handle.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.Cursor     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionStart     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionEnd     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* renamed from: calculateSelectionMagnifierCenterAndroid-hUlJWOE  reason: not valid java name */
    public static final long m1245calculateSelectionMagnifierCenterAndroidhUlJWOE(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r6, androidx.compose.foundation.text.input.internal.TextLayoutState r7, long r8) {
            long r0 = r6.m1269getHandleDragPositionF1C5BW0()
            boolean r2 = androidx.compose.ui.geometry.OffsetKt.m3620isUnspecifiedk4lQ0M(r0)
            if (r2 != 0) goto Lca
            androidx.compose.foundation.text.input.TextFieldCharSequence r2 = r5.getVisualText()
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            int r2 = r2.length()
            if (r2 != 0) goto L18
            goto Lca
        L18:
            androidx.compose.foundation.text.input.TextFieldCharSequence r5 = r5.getVisualText()
            long r2 = r5.m1108getSelectiond9O1mEE()
            androidx.compose.foundation.text.Handle r5 = r6.getDraggingHandle()
            r6 = -1
            if (r5 != 0) goto L29
            r5 = r6
            goto L31
        L29:
            int[] r4 = androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierKt.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r4[r5]
        L31:
            if (r5 == r6) goto Lc3
            r6 = 1
            r4 = 2
            if (r5 == r6) goto L47
            if (r5 == r4) goto L47
            r6 = 3
            if (r5 != r6) goto L41
            int r5 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            goto L4b
        L41:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L47:
            int r5 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
        L4b:
            androidx.compose.ui.text.TextLayoutResult r6 = r7.getLayoutResult()
            if (r6 != 0) goto L58
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3614getUnspecifiedF1C5BW0()
            return r5
        L58:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            int r5 = r6.getLineForOffset(r5)
            float r1 = r6.getLineLeft(r5)
            float r2 = r6.getLineRight(r5)
            float r3 = java.lang.Math.min(r1, r2)
            float r1 = java.lang.Math.max(r1, r2)
            float r1 = kotlin.ranges.RangesKt.coerceIn(r0, r3, r1)
            androidx.compose.ui.unit.IntSize$Companion r2 = androidx.compose.ui.unit.IntSize.Companion
            long r2 = r2.m6474getZeroYbymL2g()
            boolean r2 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r8, r2)
            if (r2 != 0) goto L96
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r8 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r8)
            int r8 = r8 / r4
            float r8 = (float) r8
            int r8 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r8 <= 0) goto L96
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3614getUnspecifiedF1C5BW0()
            return r5
        L96:
            float r8 = r6.getLineTop(r5)
            float r5 = r6.getLineBottom(r5)
            float r5 = r5 - r8
            float r6 = (float) r4
            float r5 = r5 / r6
            float r5 = r5 + r8
            long r5 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r5)
            androidx.compose.ui.layout.LayoutCoordinates r8 = r7.getTextLayoutNodeCoordinates()
            if (r8 == 0) goto Lbe
            boolean r9 = r8.isAttached()
            if (r9 == 0) goto Lb3
            goto Lb4
        Lb3:
            r8 = 0
        Lb4:
            if (r8 == 0) goto Lbe
            androidx.compose.ui.geometry.Rect r8 = androidx.compose.foundation.text.selection.SelectionManagerKt.visibleBounds(r8)
            long r5 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m1220coerceIn3MmeM6k(r5, r8)
        Lbe:
            long r5 = androidx.compose.foundation.text.input.internal.TextLayoutStateKt.m1222fromTextLayoutToCoreUv8p0NA(r7, r5)
            return r5
        Lc3:
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3614getUnspecifiedF1C5BW0()
            return r5
        Lca:
            androidx.compose.ui.geometry.Offset$Companion r5 = androidx.compose.ui.geometry.Offset.Companion
            long r5 = r5.m3614getUnspecifiedF1C5BW0()
            return r5
    }
}
