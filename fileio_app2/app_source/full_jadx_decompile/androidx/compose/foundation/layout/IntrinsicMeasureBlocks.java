package androidx.compose.foundation.layout;
/* compiled from: RowColumnImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J$\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J$\u0010\f\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J$\u0010\r\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J$\u0010\u000e\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J$\u0010\u000f\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J$\u0010\u0010\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J$\u0010\u0011\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/layout/IntrinsicMeasureBlocks;", "", "()V", "HorizontalMaxHeight", "", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "availableWidth", "mainAxisSpacing", "HorizontalMaxWidth", "availableHeight", "HorizontalMinHeight", "HorizontalMinWidth", "VerticalMaxHeight", "VerticalMaxWidth", "VerticalMinHeight", "VerticalMinWidth", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntrinsicMeasureBlocks {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.layout.IntrinsicMeasureBlocks INSTANCE = null;

    static {
            androidx.compose.foundation.layout.IntrinsicMeasureBlocks r0 = new androidx.compose.foundation.layout.IntrinsicMeasureBlocks
            r0.<init>()
            androidx.compose.foundation.layout.IntrinsicMeasureBlocks.INSTANCE = r0
            return
    }

    private IntrinsicMeasureBlocks() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int HorizontalMaxHeight(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r11, int r12, int r13) {
            r10 = this;
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 == 0) goto L9
            goto L96
        L9:
            int r0 = r11.size()
            int r0 = r0 + (-1)
            int r0 = r0 * r13
            int r13 = java.lang.Math.min(r0, r12)
            int r0 = r11.size()
            r2 = 0
            r3 = r1
            r5 = r3
            r4 = r2
        L1c:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r0) goto L53
            java.lang.Object r7 = r11.get(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            androidx.compose.foundation.layout.RowColumnParentData r8 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r7)
            float r8 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L4b
            if (r12 != r6) goto L37
            r8 = r6
            goto L39
        L37:
            int r8 = r12 - r13
        L39:
            int r6 = r7.maxIntrinsicWidth(r6)
            int r6 = java.lang.Math.min(r6, r8)
            int r13 = r13 + r6
            int r6 = r7.maxIntrinsicHeight(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L50
        L4b:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L50
            float r4 = r4 + r8
        L50:
            int r3 = r3 + 1
            goto L1c
        L53:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L59
            r12 = r1
            goto L68
        L59:
            if (r12 != r6) goto L5d
            r12 = r6
            goto L68
        L5d:
            int r12 = r12 - r13
            int r12 = java.lang.Math.max(r12, r1)
            float r12 = (float) r12
            float r12 = r12 / r4
            int r12 = java.lang.Math.round(r12)
        L68:
            int r13 = r11.size()
        L6c:
            if (r1 >= r13) goto L95
            java.lang.Object r0 = r11.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            androidx.compose.foundation.layout.RowColumnParentData r3 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r0)
            float r3 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r3)
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 <= 0) goto L92
            if (r12 == r6) goto L89
            float r4 = (float) r12
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            goto L8a
        L89:
            r3 = r6
        L8a:
            int r0 = r0.maxIntrinsicHeight(r3)
            int r5 = java.lang.Math.max(r5, r0)
        L92:
            int r1 = r1 + 1
            goto L6c
        L95:
            r1 = r5
        L96:
            return r1
    }

    public final int HorizontalMaxWidth(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int r11, int r12) {
            r9 = this;
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            goto L4c
        L8:
            int r0 = r10.size()
            r2 = 0
            r3 = r1
            r4 = r3
            r5 = r2
        L10:
            if (r1 >= r0) goto L3c
            java.lang.Object r6 = r10.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            androidx.compose.foundation.layout.RowColumnParentData r7 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r6)
            float r7 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r7)
            int r6 = r6.maxIntrinsicWidth(r11)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L2a
            int r4 = r4 + r6
            goto L39
        L2a:
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 <= 0) goto L39
            float r5 = r5 + r7
            float r6 = (float) r6
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            int r3 = java.lang.Math.max(r3, r6)
        L39:
            int r1 = r1 + 1
            goto L10
        L3c:
            float r11 = (float) r3
            float r11 = r11 * r5
            int r11 = java.lang.Math.round(r11)
            int r11 = r11 + r4
            int r10 = r10.size()
            int r10 = r10 + (-1)
            int r10 = r10 * r12
            int r1 = r11 + r10
        L4c:
            return r1
    }

    public final int HorizontalMinHeight(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r11, int r12, int r13) {
            r10 = this;
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 == 0) goto L9
            goto L96
        L9:
            int r0 = r11.size()
            int r0 = r0 + (-1)
            int r0 = r0 * r13
            int r13 = java.lang.Math.min(r0, r12)
            int r0 = r11.size()
            r2 = 0
            r3 = r1
            r5 = r3
            r4 = r2
        L1c:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r0) goto L53
            java.lang.Object r7 = r11.get(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            androidx.compose.foundation.layout.RowColumnParentData r8 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r7)
            float r8 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L4b
            if (r12 != r6) goto L37
            r8 = r6
            goto L39
        L37:
            int r8 = r12 - r13
        L39:
            int r6 = r7.maxIntrinsicWidth(r6)
            int r6 = java.lang.Math.min(r6, r8)
            int r13 = r13 + r6
            int r6 = r7.minIntrinsicHeight(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L50
        L4b:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L50
            float r4 = r4 + r8
        L50:
            int r3 = r3 + 1
            goto L1c
        L53:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L59
            r12 = r1
            goto L68
        L59:
            if (r12 != r6) goto L5d
            r12 = r6
            goto L68
        L5d:
            int r12 = r12 - r13
            int r12 = java.lang.Math.max(r12, r1)
            float r12 = (float) r12
            float r12 = r12 / r4
            int r12 = java.lang.Math.round(r12)
        L68:
            int r13 = r11.size()
        L6c:
            if (r1 >= r13) goto L95
            java.lang.Object r0 = r11.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            androidx.compose.foundation.layout.RowColumnParentData r3 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r0)
            float r3 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r3)
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 <= 0) goto L92
            if (r12 == r6) goto L89
            float r4 = (float) r12
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            goto L8a
        L89:
            r3 = r6
        L8a:
            int r0 = r0.minIntrinsicHeight(r3)
            int r5 = java.lang.Math.max(r5, r0)
        L92:
            int r1 = r1 + 1
            goto L6c
        L95:
            r1 = r5
        L96:
            return r1
    }

    public final int HorizontalMinWidth(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int r11, int r12) {
            r9 = this;
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            goto L4c
        L8:
            int r0 = r10.size()
            r2 = 0
            r3 = r1
            r4 = r3
            r5 = r2
        L10:
            if (r1 >= r0) goto L3c
            java.lang.Object r6 = r10.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            androidx.compose.foundation.layout.RowColumnParentData r7 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r6)
            float r7 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r7)
            int r6 = r6.minIntrinsicWidth(r11)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L2a
            int r4 = r4 + r6
            goto L39
        L2a:
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 <= 0) goto L39
            float r5 = r5 + r7
            float r6 = (float) r6
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            int r3 = java.lang.Math.max(r3, r6)
        L39:
            int r1 = r1 + 1
            goto L10
        L3c:
            float r11 = (float) r3
            float r11 = r11 * r5
            int r11 = java.lang.Math.round(r11)
            int r11 = r11 + r4
            int r10 = r10.size()
            int r10 = r10 + (-1)
            int r10 = r10 * r12
            int r1 = r11 + r10
        L4c:
            return r1
    }

    public final int VerticalMaxHeight(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int r11, int r12) {
            r9 = this;
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            goto L4c
        L8:
            int r0 = r10.size()
            r2 = 0
            r3 = r1
            r4 = r3
            r5 = r2
        L10:
            if (r1 >= r0) goto L3c
            java.lang.Object r6 = r10.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            androidx.compose.foundation.layout.RowColumnParentData r7 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r6)
            float r7 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r7)
            int r6 = r6.maxIntrinsicHeight(r11)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L2a
            int r4 = r4 + r6
            goto L39
        L2a:
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 <= 0) goto L39
            float r5 = r5 + r7
            float r6 = (float) r6
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            int r3 = java.lang.Math.max(r3, r6)
        L39:
            int r1 = r1 + 1
            goto L10
        L3c:
            float r11 = (float) r3
            float r11 = r11 * r5
            int r11 = java.lang.Math.round(r11)
            int r11 = r11 + r4
            int r10 = r10.size()
            int r10 = r10 + (-1)
            int r10 = r10 * r12
            int r1 = r11 + r10
        L4c:
            return r1
    }

    public final int VerticalMaxWidth(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r11, int r12, int r13) {
            r10 = this;
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 == 0) goto L9
            goto L96
        L9:
            int r0 = r11.size()
            int r0 = r0 + (-1)
            int r0 = r0 * r13
            int r13 = java.lang.Math.min(r0, r12)
            int r0 = r11.size()
            r2 = 0
            r3 = r1
            r5 = r3
            r4 = r2
        L1c:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r0) goto L53
            java.lang.Object r7 = r11.get(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            androidx.compose.foundation.layout.RowColumnParentData r8 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r7)
            float r8 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L4b
            if (r12 != r6) goto L37
            r8 = r6
            goto L39
        L37:
            int r8 = r12 - r13
        L39:
            int r6 = r7.maxIntrinsicHeight(r6)
            int r6 = java.lang.Math.min(r6, r8)
            int r13 = r13 + r6
            int r6 = r7.maxIntrinsicWidth(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L50
        L4b:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L50
            float r4 = r4 + r8
        L50:
            int r3 = r3 + 1
            goto L1c
        L53:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L59
            r12 = r1
            goto L68
        L59:
            if (r12 != r6) goto L5d
            r12 = r6
            goto L68
        L5d:
            int r12 = r12 - r13
            int r12 = java.lang.Math.max(r12, r1)
            float r12 = (float) r12
            float r12 = r12 / r4
            int r12 = java.lang.Math.round(r12)
        L68:
            int r13 = r11.size()
        L6c:
            if (r1 >= r13) goto L95
            java.lang.Object r0 = r11.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            androidx.compose.foundation.layout.RowColumnParentData r3 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r0)
            float r3 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r3)
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 <= 0) goto L92
            if (r12 == r6) goto L89
            float r4 = (float) r12
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            goto L8a
        L89:
            r3 = r6
        L8a:
            int r0 = r0.maxIntrinsicWidth(r3)
            int r5 = java.lang.Math.max(r5, r0)
        L92:
            int r1 = r1 + 1
            goto L6c
        L95:
            r1 = r5
        L96:
            return r1
    }

    public final int VerticalMinHeight(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int r11, int r12) {
            r9 = this;
            boolean r0 = r10.isEmpty()
            r1 = 0
            if (r0 == 0) goto L8
            goto L4c
        L8:
            int r0 = r10.size()
            r2 = 0
            r3 = r1
            r4 = r3
            r5 = r2
        L10:
            if (r1 >= r0) goto L3c
            java.lang.Object r6 = r10.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            androidx.compose.foundation.layout.RowColumnParentData r7 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r6)
            float r7 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r7)
            int r6 = r6.minIntrinsicHeight(r11)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L2a
            int r4 = r4 + r6
            goto L39
        L2a:
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 <= 0) goto L39
            float r5 = r5 + r7
            float r6 = (float) r6
            float r6 = r6 / r7
            int r6 = java.lang.Math.round(r6)
            int r3 = java.lang.Math.max(r3, r6)
        L39:
            int r1 = r1 + 1
            goto L10
        L3c:
            float r11 = (float) r3
            float r11 = r11 * r5
            int r11 = java.lang.Math.round(r11)
            int r11 = r11 + r4
            int r10 = r10.size()
            int r10 = r10 + (-1)
            int r10 = r10 * r12
            int r1 = r11 + r10
        L4c:
            return r1
    }

    public final int VerticalMinWidth(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r11, int r12, int r13) {
            r10 = this;
            boolean r0 = r11.isEmpty()
            r1 = 0
            if (r0 == 0) goto L9
            goto L96
        L9:
            int r0 = r11.size()
            int r0 = r0 + (-1)
            int r0 = r0 * r13
            int r13 = java.lang.Math.min(r0, r12)
            int r0 = r11.size()
            r2 = 0
            r3 = r1
            r5 = r3
            r4 = r2
        L1c:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r3 >= r0) goto L53
            java.lang.Object r7 = r11.get(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            androidx.compose.foundation.layout.RowColumnParentData r8 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r7)
            float r8 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r8)
            int r9 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r9 != 0) goto L4b
            if (r12 != r6) goto L37
            r8 = r6
            goto L39
        L37:
            int r8 = r12 - r13
        L39:
            int r6 = r7.maxIntrinsicHeight(r6)
            int r6 = java.lang.Math.min(r6, r8)
            int r13 = r13 + r6
            int r6 = r7.minIntrinsicWidth(r6)
            int r5 = java.lang.Math.max(r5, r6)
            goto L50
        L4b:
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L50
            float r4 = r4 + r8
        L50:
            int r3 = r3 + 1
            goto L1c
        L53:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L59
            r12 = r1
            goto L68
        L59:
            if (r12 != r6) goto L5d
            r12 = r6
            goto L68
        L5d:
            int r12 = r12 - r13
            int r12 = java.lang.Math.max(r12, r1)
            float r12 = (float) r12
            float r12 = r12 / r4
            int r12 = java.lang.Math.round(r12)
        L68:
            int r13 = r11.size()
        L6c:
            if (r1 >= r13) goto L95
            java.lang.Object r0 = r11.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            androidx.compose.foundation.layout.RowColumnParentData r3 = androidx.compose.foundation.layout.RowColumnImplKt.getRowColumnParentData(r0)
            float r3 = androidx.compose.foundation.layout.RowColumnImplKt.getWeight(r3)
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 <= 0) goto L92
            if (r12 == r6) goto L89
            float r4 = (float) r12
            float r4 = r4 * r3
            int r3 = java.lang.Math.round(r4)
            goto L8a
        L89:
            r3 = r6
        L8a:
            int r0 = r0.minIntrinsicWidth(r3)
            int r5 = java.lang.Math.max(r5, r0)
        L92:
            int r1 = r1 + 1
            goto L6c
        L95:
            r1 = r5
        L96:
            return r1
    }
}
