package androidx.compose.foundation.layout;
/* compiled from: Row.kt */
@kotlin.Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\b\u001a\u00020\u0004HÂ\u0003J\t\u0010\t\u001a\u00020\u0006HÂ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J=\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J*\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002J\t\u0010 \u001a\u00020\u000eHÖ\u0001Jg\u0010!\u001a\u00020\"2\u000e\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010.J(\u0010/\u001a\u0002002\u0006\u0010)\u001a\u00020\u000e2\u0006\u00101\u001a\u00020(2\u0006\u0010'\u001a\u00020(2\u0006\u0010%\u001a\u00020&H\u0016J\t\u00102\u001a\u000203HÖ\u0001J\f\u00104\u001a\u00020\u000e*\u00020\u001bH\u0016J\f\u00105\u001a\u00020\u000e*\u00020\u001bH\u0016J\"\u00106\u001a\u00020\u000e*\u0002072\f\u00108\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u0010;\u001a\u00020\u000eH\u0016J\"\u0010<\u001a\u00020\u000e*\u0002072\f\u00108\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u0010=\u001a\u00020\u000eH\u0016J,\u0010>\u001a\u00020\"*\u00020&2\f\u00108\u001a\b\u0012\u0004\u0012\u00020?092\u0006\u0010@\u001a\u00020\fH\u0016ø\u0001\u0001¢\u0006\u0004\bA\u0010BJ\"\u0010C\u001a\u00020\u000e*\u0002072\f\u00108\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u0010;\u001a\u00020\u000eH\u0016J\"\u0010D\u001a\u00020\u000e*\u0002072\f\u00108\u001a\b\u0012\u0004\u0012\u00020:092\u0006\u0010=\u001a\u00020\u000eH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006E"}, d2 = {"Landroidx/compose/foundation/layout/RowMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "Landroidx/compose/foundation/layout/RowColumnMeasurePolicy;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "(Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;)V", "component1", "component2", "copy", "createConstraints", "Landroidx/compose/ui/unit/Constraints;", "mainAxisMin", "", "crossAxisMin", "mainAxisMax", "crossAxisMax", "isPrioritizing", "", "createConstraints-xF2OJ5Q", "(IIIIZ)J", "equals", "other", "", "getCrossAxisPosition", "placeable", "Landroidx/compose/ui/layout/Placeable;", "parentData", "Landroidx/compose/foundation/layout/RowColumnParentData;", "crossAxisLayoutSize", "beforeCrossAxisAlignmentLine", "hashCode", "placeHelper", "Landroidx/compose/ui/layout/MeasureResult;", "placeables", "", "measureScope", "Landroidx/compose/ui/layout/MeasureScope;", "mainAxisPositions", "", "mainAxisLayoutSize", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "([Landroidx/compose/ui/layout/Placeable;Landroidx/compose/ui/layout/MeasureScope;I[III[IIII)Landroidx/compose/ui/layout/MeasureResult;", "populateMainAxisPositions", "", "childrenMainAxisSize", "toString", "", "crossAxisSize", "mainAxisSize", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RowMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy, androidx.compose.foundation.layout.RowColumnMeasurePolicy {
    public static final int $stable = 0;
    private final androidx.compose.foundation.layout.Arrangement.Horizontal horizontalArrangement;
    private final androidx.compose.ui.Alignment.Vertical verticalAlignment;

    static {
            return
    }

    public RowMeasurePolicy(androidx.compose.foundation.layout.Arrangement.Horizontal r1, androidx.compose.ui.Alignment.Vertical r2) {
            r0 = this;
            r0.<init>()
            r0.horizontalArrangement = r1
            r0.verticalAlignment = r2
            return
    }

    public static final /* synthetic */ int access$getCrossAxisPosition(androidx.compose.foundation.layout.RowMeasurePolicy r0, androidx.compose.ui.layout.Placeable r1, androidx.compose.foundation.layout.RowColumnParentData r2, int r3, int r4) {
            int r0 = r0.getCrossAxisPosition(r1, r2, r3, r4)
            return r0
    }

    private final androidx.compose.foundation.layout.Arrangement.Horizontal component1() {
            r1 = this;
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r1.horizontalArrangement
            return r0
    }

    private final androidx.compose.ui.Alignment.Vertical component2() {
            r1 = this;
            androidx.compose.ui.Alignment$Vertical r0 = r1.verticalAlignment
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.layout.RowMeasurePolicy copy$default(androidx.compose.foundation.layout.RowMeasurePolicy r0, androidx.compose.foundation.layout.Arrangement.Horizontal r1, androidx.compose.ui.Alignment.Vertical r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r0.horizontalArrangement
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.ui.Alignment$Vertical r2 = r0.verticalAlignment
        Lc:
            androidx.compose.foundation.layout.RowMeasurePolicy r0 = r0.copy(r1, r2)
            return r0
    }

    private final int getCrossAxisPosition(androidx.compose.ui.layout.Placeable r2, androidx.compose.foundation.layout.RowColumnParentData r3, int r4, int r5) {
            r1 = this;
            if (r3 == 0) goto L7
            androidx.compose.foundation.layout.CrossAxisAlignment r3 = r3.getCrossAxisAlignment()
            goto L8
        L7:
            r3 = 0
        L8:
            if (r3 == 0) goto L16
            int r0 = r2.getHeight()
            int r4 = r4 - r0
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            int r2 = r3.align$foundation_layout_release(r4, r0, r2, r5)
            goto L22
        L16:
            androidx.compose.ui.Alignment$Vertical r3 = r1.verticalAlignment
            int r2 = r2.getHeight()
            int r4 = r4 - r2
            r2 = 0
            int r2 = r3.align(r2, r4)
        L22:
            return r2
    }

    public final androidx.compose.foundation.layout.RowMeasurePolicy copy(androidx.compose.foundation.layout.Arrangement.Horizontal r2, androidx.compose.ui.Alignment.Vertical r3) {
            r1 = this;
            androidx.compose.foundation.layout.RowMeasurePolicy r0 = new androidx.compose.foundation.layout.RowMeasurePolicy
            r0.<init>(r2, r3)
            return r0
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    /* renamed from: createConstraints-xF2OJ5Q */
    public long mo596createConstraintsxF2OJ5Q(int r1, int r2, int r3, int r4, boolean r5) {
            r0 = this;
            long r1 = androidx.compose.foundation.layout.RowKt.createRowConstraints(r5, r1, r2, r3, r4)
            return r1
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public int crossAxisSize(androidx.compose.ui.layout.Placeable r1) {
            r0 = this;
            int r1 = r1.getHeight()
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.RowMeasurePolicy
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.RowMeasurePolicy r5 = (androidx.compose.foundation.layout.RowMeasurePolicy) r5
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r4.horizontalArrangement
            androidx.compose.foundation.layout.Arrangement$Horizontal r3 = r5.horizontalArrangement
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.Alignment$Vertical r1 = r4.verticalAlignment
            androidx.compose.ui.Alignment$Vertical r5 = r5.verticalAlignment
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r2.horizontalArrangement
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.Alignment$Vertical r1 = r2.verticalAlignment
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public int mainAxisSize(androidx.compose.ui.layout.Placeable r1) {
            r0 = this;
            int r1 = r1.getWidth()
            return r1
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r3, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r4, int r5) {
            r2 = this;
            androidx.compose.foundation.layout.IntrinsicMeasureBlocks r0 = androidx.compose.foundation.layout.IntrinsicMeasureBlocks.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r2.horizontalArrangement
            float r1 = r1.mo567getSpacingD9Ej5fM()
            int r3 = r3.mo367roundToPx0680j_4(r1)
            int r3 = r0.HorizontalMaxHeight(r4, r5, r3)
            return r3
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r3, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r4, int r5) {
            r2 = this;
            androidx.compose.foundation.layout.IntrinsicMeasureBlocks r0 = androidx.compose.foundation.layout.IntrinsicMeasureBlocks.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r2.horizontalArrangement
            float r1 = r1.mo567getSpacingD9Ej5fM()
            int r3 = r3.mo367roundToPx0680j_4(r1)
            int r3 = r0.HorizontalMaxWidth(r4, r5, r3)
            return r3
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r17, java.util.List<? extends androidx.compose.ui.layout.Measurable> r18, long r19) {
            r16 = this;
            r0 = r16
            r1 = r0
            androidx.compose.foundation.layout.RowColumnMeasurePolicy r1 = (androidx.compose.foundation.layout.RowColumnMeasurePolicy) r1
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r19)
            int r3 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r19)
            int r4 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r19)
            int r5 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r19)
            androidx.compose.foundation.layout.Arrangement$Horizontal r6 = r0.horizontalArrangement
            float r6 = r6.mo567getSpacingD9Ej5fM()
            r7 = r17
            int r6 = r7.mo367roundToPx0680j_4(r6)
            int r8 = r18.size()
            androidx.compose.ui.layout.Placeable[] r9 = new androidx.compose.ui.layout.Placeable[r8]
            int r11 = r18.size()
            r14 = 3072(0xc00, float:4.305E-42)
            r15 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r8 = r18
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.foundation.layout.RowColumnMeasurePolicyKt.measure$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r1
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r3, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r4, int r5) {
            r2 = this;
            androidx.compose.foundation.layout.IntrinsicMeasureBlocks r0 = androidx.compose.foundation.layout.IntrinsicMeasureBlocks.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r2.horizontalArrangement
            float r1 = r1.mo567getSpacingD9Ej5fM()
            int r3 = r3.mo367roundToPx0680j_4(r1)
            int r3 = r0.HorizontalMinHeight(r4, r5, r3)
            return r3
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r3, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r4, int r5) {
            r2 = this;
            androidx.compose.foundation.layout.IntrinsicMeasureBlocks r0 = androidx.compose.foundation.layout.IntrinsicMeasureBlocks.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r2.horizontalArrangement
            float r1 = r1.mo567getSpacingD9Ej5fM()
            int r3 = r3.mo367roundToPx0680j_4(r1)
            int r3 = r0.HorizontalMinWidth(r4, r5, r3)
            return r3
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public androidx.compose.ui.layout.MeasureResult placeHelper(androidx.compose.ui.layout.Placeable[] r15, androidx.compose.ui.layout.MeasureScope r16, int r17, int[] r18, int r19, int r20, int[] r21, int r22, int r23, int r24) {
            r14 = this;
            androidx.compose.foundation.layout.RowMeasurePolicy$placeHelper$1$1 r6 = new androidx.compose.foundation.layout.RowMeasurePolicy$placeHelper$1$1
            r0 = r6
            r1 = r15
            r2 = r14
            r3 = r20
            r4 = r17
            r5 = r18
            r0.<init>(r1, r2, r3, r4, r5)
            r11 = r6
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r12 = 4
            r13 = 0
            r10 = 0
            r7 = r16
            r8 = r19
            r9 = r20
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    @Override // androidx.compose.foundation.layout.RowColumnMeasurePolicy
    public void populateMainAxisPositions(int r7, int[] r8, int[] r9, androidx.compose.ui.layout.MeasureScope r10) {
            r6 = this;
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r6.horizontalArrangement
            r1 = r10
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            androidx.compose.ui.unit.LayoutDirection r4 = r10.getLayoutDirection()
            r2 = r7
            r3 = r8
            r5 = r9
            r0.arrange(r1, r2, r3, r4, r5)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RowMeasurePolicy(horizontalArrangement="
            r0.<init>(r1)
            androidx.compose.foundation.layout.Arrangement$Horizontal r1 = r2.horizontalArrangement
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", verticalAlignment="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.Alignment$Vertical r1 = r2.verticalAlignment
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
