package androidx.compose.foundation.layout;
/* compiled from: FlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J=\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u000bH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ2\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0014H\u0016Jg\u0010$\u001a\u00020%2\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0'2\u0006\u0010(\u001a\u00020)2\u0006\u0010#\u001a\u00020\u00142\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020\u00142\u0006\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u0014H\u0016¢\u0006\u0002\u00101J(\u00102\u001a\u0002032\u0006\u0010,\u001a\u00020\u00142\u0006\u00104\u001a\u00020+2\u0006\u0010*\u001a\u00020+2\u0006\u0010(\u001a\u00020)H\u0016J\f\u00105\u001a\u00020\u0014*\u00020\u001dH\u0016J\f\u00106\u001a\u00020\u0014*\u00020\u001dH\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u00067À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/FlowLineMeasurePolicy;", "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "crossAxisAlignment", "Landroidx/compose/foundation/layout/CrossAxisAlignment;", "getCrossAxisAlignment", "()Landroidx/compose/foundation/layout/CrossAxisAlignment;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getHorizontalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "isHorizontal", "", "()Z", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getVerticalArrangement", "()Landroidx/compose/foundation/layout/Arrangement$Vertical;", "createConstraints", "Landroidx/compose/ui/unit/Constraints;", "mainAxisMin", "", "crossAxisMin", "mainAxisMax", "crossAxisMax", "isPrioritizing", "createConstraints-xF2OJ5Q", "(IIIIZ)J", "getCrossAxisPosition", "placeable", "Landroidx/compose/ui/layout/Placeable;", "rowColumnParentData", "Landroidx/compose/foundation/layout/RowColumnParentData;", "crossAxisLayoutSize", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "beforeCrossAxisAlignmentLine", "placeHelper", "Landroidx/compose/ui/layout/MeasureResult;", "placeables", "", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "mainAxisPositions", "", "mainAxisLayoutSize", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "([Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/MeasureScope;I[III[IIII)Landroidx/compose/ui/layout/MeasureResult;", "populateMainAxisPositions", "", "childrenMainAxisSize", "crossAxisSize", "mainAxisSize", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface FlowLineMeasurePolicy extends androidx.compose.foundation.layout.RowColumnMeasurePolicy {
    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* renamed from: createConstraints-xF2OJ5Q */
    default long mo596createConstraintsxF2OJ5Q(int r2, int r3, int r4, int r5, boolean r6) {
            r1 = this;
            boolean r0 = r1.isHorizontal()
            if (r0 == 0) goto Lb
            long r2 = androidx.compose.foundation.layout.RowKt.createRowConstraints(r6, r2, r3, r4, r5)
            goto Lf
        Lb:
            long r2 = androidx.compose.foundation.layout.ColumnKt.createColumnConstraints(r6, r2, r3, r4, r5)
        Lf:
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default int crossAxisSize(androidx.compose.ui.layout.Placeable r2) {
            r1 = this;
            boolean r0 = r1.isHorizontal()
            if (r0 == 0) goto Lb
            int r2 = r2.getMeasuredHeight()
            goto Lf
        Lb:
            int r2 = r2.getMeasuredWidth()
        Lf:
            return r2
    }

    androidx.compose.foundation.layout.CrossAxisAlignment getCrossAxisAlignment();

    default int getCrossAxisPosition(androidx.compose.ui.layout.Placeable r2, androidx.compose.foundation.layout.RowColumnParentData r3, int r4, androidx.compose.ui.unit.LayoutDirection r5, int r6) {
            r1 = this;
            if (r3 == 0) goto L8
            androidx.compose.foundation.layout.CrossAxisAlignment r3 = r3.getCrossAxisAlignment()
            if (r3 != 0) goto Lc
        L8:
            androidx.compose.foundation.layout.CrossAxisAlignment r3 = r1.getCrossAxisAlignment()
        Lc:
            int r0 = r1.crossAxisSize(r2)
            int r4 = r4 - r0
            boolean r0 = r1.isHorizontal()
            if (r0 == 0) goto L19
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
        L19:
            int r2 = r3.align$foundation_layout_release(r4, r5, r2, r6)
            return r2
    }

    androidx.compose.foundation.layout.Arrangement.Horizontal getHorizontalArrangement();

    androidx.compose.foundation.layout.Arrangement.Vertical getVerticalArrangement();

    boolean isHorizontal();

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default int mainAxisSize(androidx.compose.ui.layout.Placeable r2) {
            r1 = this;
            boolean r0 = r1.isHorizontal()
            if (r0 == 0) goto Lb
            int r2 = r2.getMeasuredWidth()
            goto Lf
        Lb:
            int r2 = r2.getMeasuredHeight()
        Lf:
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default androidx.compose.ui.layout.MeasureResult placeHelper(androidx.compose.ui.layout.Placeable[] r15, androidx.compose.ui.layout.MeasureScope r16, int r17, int[] r18, int r19, int r20, int[] r21, int r22, int r23, int r24) {
            r14 = this;
            boolean r0 = r14.isHorizontal()
            if (r0 == 0) goto Lb
            r0 = r19
            r1 = r20
            goto Lf
        Lb:
            r1 = r19
            r0 = r20
        Lf:
            androidx.compose.foundation.layout.FlowLineMeasurePolicy$placeHelper$1$1 r13 = new androidx.compose.foundation.layout.FlowLineMeasurePolicy$placeHelper$1$1
            r2 = r13
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r15
            r8 = r14
            r9 = r20
            r10 = r16
            r11 = r17
            r12 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r2 = r13
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r3 = 4
            r4 = 0
            r5 = 0
            r15 = r16
            r16 = r0
            r17 = r1
            r18 = r5
            r19 = r2
            r20 = r3
            r21 = r4
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r15, r16, r17, r18, r19, r20, r21)
            return r0
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    default void populateMainAxisPositions(int r8, int[] r9, int[] r10, androidx.compose.ui.layout.MeasureScope r11) {
            r7 = this;
            boolean r0 = r7.isHorizontal()
            if (r0 == 0) goto L18
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r7.getHorizontalArrangement()
            r2 = r11
            androidx.compose.ui.unit.Density r2 = (androidx.compose.ui.unit.Density) r2
            androidx.compose.ui.unit.LayoutDirection r5 = r11.getLayoutDirection()
            r3 = r8
            r4 = r9
            r6 = r10
            r1.arrange(r2, r3, r4, r5, r6)
            goto L21
        L18:
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = r7.getVerticalArrangement()
            androidx.compose.ui.unit.Density r11 = (androidx.compose.ui.unit.Density) r11
            r0.arrange(r11, r8, r9, r10)
        L21:
            return
    }
}
