package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldCoreModifier.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a$\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0002\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\u000fH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0010"}, d2 = {"DefaultCursorThickness", "Landroidx/compose/ui/unit/Dp;", "F", "isSpecified", "", "Landroidx/compose/ui/graphics/Brush;", "(Landroidx/compose/ui/graphics/Brush;)Z", "getCursorRectInScroller", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/Density;", "cursorRect", "rtl", "textLayoutSize", "", "roundToNext", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldCoreModifierKt {
    private static final float DefaultCursorThickness = 0.0f;

    static {
            r0 = 2
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierKt.DefaultCursorThickness = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$getCursorRectInScroller(androidx.compose.ui.unit.Density r0, androidx.compose.ui.geometry.Rect r1, boolean r2, int r3) {
            androidx.compose.ui.geometry.Rect r0 = getCursorRectInScroller(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ boolean access$isSpecified(androidx.compose.ui.graphics.Brush r0) {
            boolean r0 = isSpecified(r0)
            return r0
    }

    public static final /* synthetic */ float access$roundToNext(float r0) {
            float r0 = roundToNext(r0)
            return r0
    }

    private static final androidx.compose.ui.geometry.Rect getCursorRectInScroller(androidx.compose.ui.unit.Density r8, androidx.compose.ui.geometry.Rect r9, boolean r10, int r11) {
            float r0 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierKt.DefaultCursorThickness
            int r8 = r8.mo367roundToPx0680j_4(r0)
            if (r10 == 0) goto Lf
            float r0 = (float) r11
            float r1 = r9.getRight()
            float r0 = r0 - r1
            goto L13
        Lf:
            float r0 = r9.getLeft()
        L13:
            r2 = r0
            if (r10 == 0) goto L1d
            float r10 = (float) r11
            float r11 = r9.getRight()
            float r10 = r10 - r11
            goto L21
        L1d:
            float r10 = r9.getLeft()
        L21:
            float r8 = (float) r8
            float r10 = r10 + r8
            r4 = r10
            r6 = 10
            r7 = 0
            r3 = 0
            r5 = 0
            r1 = r9
            androidx.compose.ui.geometry.Rect r8 = androidx.compose.ui.geometry.Rect.copy$default(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    private static final boolean isSpecified(androidx.compose.ui.graphics.Brush r4) {
            boolean r0 = r4 instanceof androidx.compose.ui.graphics.SolidColor
            if (r0 == 0) goto L12
            androidx.compose.ui.graphics.SolidColor r4 = (androidx.compose.ui.graphics.SolidColor) r4
            long r0 = r4.m4175getValue0d7_KjU()
            r2 = 16
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L12
            r4 = 0
            goto L13
        L12:
            r4 = 1
        L13:
            return r4
    }

    private static final float roundToNext(float r2) {
            boolean r0 = java.lang.Float.isNaN(r2)
            if (r0 != 0) goto L1e
            boolean r0 = java.lang.Float.isInfinite(r2)
            if (r0 == 0) goto Ld
            goto L1e
        Ld:
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L18
            double r0 = (double) r2
            double r0 = java.lang.Math.ceil(r0)
            goto L1d
        L18:
            double r0 = (double) r2
            double r0 = java.lang.Math.floor(r0)
        L1d:
            float r2 = (float) r0
        L1e:
            return r2
    }
}
