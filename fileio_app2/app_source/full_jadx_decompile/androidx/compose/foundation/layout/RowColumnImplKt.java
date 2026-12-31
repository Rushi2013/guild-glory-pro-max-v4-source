package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ae\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00172\u001d\u0010\u0018\u001a\u0019\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0002\b\u001a2\u001d\u0010\u001b\u001a\u0019\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0002\b\u001a2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015H\u0082\b\u001aF\u0010\u001e\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00172\u001d\u0010\u0018\u001a\u0019\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0002\b\u001a2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015H\u0082\b\"\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001a\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u001a\u0010\t\u001a\u00020\u0006*\u0004\u0018\u00010\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\b\"\u001a\u0010\n\u001a\u0004\u0018\u00010\u0002*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u001a\u0010\n\u001a\u0004\u0018\u00010\u0002*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000f\"\u001a\u0010\u0010\u001a\u00020\u0011*\u0004\u0018\u00010\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "}, d2 = {"crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "Landroidx/compose/foundation/layout/RowColumnParentData;", "getCrossAxisAlignment", "(Landroidx/compose/foundation/layout/RowColumnParentData;)Landroidx/compose/foundation/layout/CrossAxisAlignment;", "fill", "", "getFill", "(Landroidx/compose/foundation/layout/RowColumnParentData;)Z", "isRelative", "rowColumnParentData", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "getRowColumnParentData", "(Landroidx/compose/ui/layout/IntrinsicMeasurable;)Landroidx/compose/foundation/layout/RowColumnParentData;", "Landroidx/compose/ui/layout/Placeable;", "(Landroidx/compose/ui/layout/Placeable;)Landroidx/compose/foundation/layout/RowColumnParentData;", "weight", "", "getWeight", "(Landroidx/compose/foundation/layout/RowColumnParentData;)F", "intrinsicCrossAxisSize", "", "children", "", "mainAxisSize", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "crossAxisSize", "mainAxisAvailable", "mainAxisSpacing", "intrinsicMainAxisSize", "crossAxisAvailable", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RowColumnImplKt {
    public static final androidx.compose.foundation.layout.CrossAxisAlignment getCrossAxisAlignment(androidx.compose.foundation.layout.RowColumnParentData r0) {
            if (r0 == 0) goto L7
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = r0.getCrossAxisAlignment()
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    public static final boolean getFill(androidx.compose.foundation.layout.RowColumnParentData r0) {
            if (r0 == 0) goto L7
            boolean r0 = r0.getFill()
            goto L8
        L7:
            r0 = 1
        L8:
            return r0
    }

    public static final androidx.compose.foundation.layout.RowColumnParentData getRowColumnParentData(androidx.compose.ui.layout.IntrinsicMeasurable r1) {
            java.lang.Object r1 = r1.getParentData()
            boolean r0 = r1 instanceof androidx.compose.foundation.layout.RowColumnParentData
            if (r0 == 0) goto Lb
            androidx.compose.foundation.layout.RowColumnParentData r1 = (androidx.compose.foundation.layout.RowColumnParentData) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public static final androidx.compose.foundation.layout.RowColumnParentData getRowColumnParentData(androidx.compose.ui.layout.Placeable r1) {
            java.lang.Object r1 = r1.getParentData()
            boolean r0 = r1 instanceof androidx.compose.foundation.layout.RowColumnParentData
            if (r0 == 0) goto Lb
            androidx.compose.foundation.layout.RowColumnParentData r1 = (androidx.compose.foundation.layout.RowColumnParentData) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public static final float getWeight(androidx.compose.foundation.layout.RowColumnParentData r0) {
            if (r0 == 0) goto L7
            float r0 = r0.getWeight()
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }

    private static final int intrinsicCrossAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r11, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r12, int r13, int r14) {
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r10.size()
            int r0 = r0 + (-1)
            int r0 = r0 * r14
            int r14 = java.lang.Math.min(r0, r13)
            int r0 = r10.size()
            r2 = 0
            r3 = r1
            r5 = r3
            r4 = r2
        L1b:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r0) goto L66
            java.lang.Object r7 = r10.get(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            androidx.compose.foundation.layout.RowColumnParentData r8 = getRowColumnParentData(r7)
            float r8 = getWeight(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L5e
            if (r13 != r6) goto L36
            r8 = r6
            goto L38
        L36:
            int r8 = r13 - r14
        L38:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r6 = r11.invoke(r7, r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r6 = java.lang.Math.min(r6, r8)
            int r14 = r14 + r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object r6 = r12.invoke(r7, r6)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r5 = java.lang.Math.max(r5, r6)
            goto L63
        L5e:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L63
            float r4 = r4 + r8
        L63:
            int r3 = r3 + 1
            goto L1b
        L66:
            int r11 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r11 != 0) goto L6c
            r11 = r1
            goto L7b
        L6c:
            if (r13 != r6) goto L70
            r11 = r6
            goto L7b
        L70:
            int r13 = r13 - r14
            int r11 = java.lang.Math.max(r13, r1)
            float r11 = (float) r11
            float r11 = r11 / r4
            int r11 = java.lang.Math.round(r11)
        L7b:
            int r13 = r10.size()
        L7f:
            if (r1 >= r13) goto Lb3
            java.lang.Object r14 = r10.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            androidx.compose.foundation.layout.RowColumnParentData r0 = getRowColumnParentData(r14)
            float r0 = getWeight(r0)
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 <= 0) goto Lb0
            if (r11 == r6) goto L9c
            float r3 = (float) r11
            float r3 = r3 * r0
            int r0 = java.lang.Math.round(r3)
            goto L9d
        L9c:
            r0 = r6
        L9d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r14 = r12.invoke(r14, r0)
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            int r14 = java.lang.Math.max(r5, r14)
            r5 = r14
        Lb0:
            int r1 = r1 + 1
            goto L7f
        Lb3:
            return r5
    }

    private static final int intrinsicMainAxisSize(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r9, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r10, int r11, int r12) {
            boolean r0 = r9.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            int r0 = r9.size()
            r2 = 0
            r3 = r1
            r4 = r3
            r5 = r2
        L10:
            if (r1 >= r0) goto L46
            java.lang.Object r6 = r9.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            androidx.compose.foundation.layout.RowColumnParentData r7 = getRowColumnParentData(r6)
            float r7 = getWeight(r7)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r11)
            java.lang.Object r6 = r10.invoke(r6, r8)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L34
            int r4 = r4 + r6
            goto L43
        L34:
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 <= 0) goto L43
            float r5 = r5 + r7
            float r6 = (float) r6
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            int r3 = java.lang.Math.max(r3, r6)
        L43:
            int r1 = r1 + 1
            goto L10
        L46:
            float r10 = (float) r3
            float r10 = r10 * r5
            int r10 = java.lang.Math.round(r10)
            int r10 = r10 + r4
            int r9 = r9.size()
            int r9 = r9 + (-1)
            int r9 = r9 * r12
            int r10 = r10 + r9
            return r10
    }

    public static final boolean isRelative(androidx.compose.foundation.layout.RowColumnParentData r0) {
            androidx.compose.foundation.layout.CrossAxisAlignment r0 = getCrossAxisAlignment(r0)
            if (r0 == 0) goto Lb
            boolean r0 = r0.isRelative$foundation_layout_release()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }
}
