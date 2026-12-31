package androidx.compose.material3;
/* compiled from: ListItem.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JV\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\t\u001a\u00020\u00042,\u0010\n\u001a(\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u000eH\u0002JV\u0010\u000f\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\u0010\u001a\u00020\u00042,\u0010\n\u001a(\u0012\u0004\u0012\u00020\b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u000eH\u0002J(\u0010\u0011\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016J(\u0010\u0012\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J2\u0010\u0013\u001a\u00020\u0014*\u00020\u00152\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00070\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001b\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016J(\u0010\u001c\u001a\u00020\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00072\u0006\u0010\u0010\u001a\u00020\u0004H\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/ListItemMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "()V", "calculateIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "intrinsicMeasure", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkotlin/ExtensionFunctionType;", "calculateIntrinsicWidth", "height", "maxIntrinsicHeight", "maxIntrinsicWidth", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ListItemMeasurePolicy implements androidx.compose.ui.layout.MultiContentMeasurePolicy {
    public ListItemMeasurePolicy() {
            r0 = this;
            r0.<init>()
            return
    }

    private final int calculateIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r21, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r22, int r23, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r24) {
            r20 = this;
            r0 = r21
            r1 = r22
            r2 = r24
            r3 = 0
            java.lang.Object r4 = r1.get(r3)
            java.util.List r4 = (java.util.List) r4
            r5 = 1
            java.lang.Object r6 = r1.get(r5)
            java.util.List r6 = (java.util.List) r6
            r7 = 2
            java.lang.Object r8 = r1.get(r7)
            java.util.List r8 = (java.util.List) r8
            r9 = 3
            java.lang.Object r9 = r1.get(r9)
            java.util.List r9 = (java.util.List) r9
            r10 = 4
            java.lang.Object r1 = r1.get(r10)
            java.util.List r1 = (java.util.List) r1
            float r10 = androidx.compose.material3.ListItemKt.getListItemStartPadding()
            float r11 = androidx.compose.material3.ListItemKt.getListItemEndPadding()
            float r10 = r10 + r11
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            int r10 = r0.mo367roundToPx0680j_4(r10)
            r11 = r23
            int r10 = androidx.compose.material3.ListItemKt.access$subtractConstraintSafely(r11, r10)
            java.lang.Object r9 = kotlin.collections.CollectionsKt.firstOrNull(r9)
            androidx.compose.ui.layout.IntrinsicMeasurable r9 = (androidx.compose.ui.layout.IntrinsicMeasurable) r9
            r12 = 2147483647(0x7fffffff, float:NaN)
            if (r9 == 0) goto L62
            java.lang.Integer r13 = java.lang.Integer.valueOf(r10)
            java.lang.Object r13 = r2.invoke(r9, r13)
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            int r9 = r9.maxIntrinsicWidth(r12)
            int r10 = androidx.compose.material3.ListItemKt.access$subtractConstraintSafely(r10, r9)
            goto L63
        L62:
            r13 = r3
        L63:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            if (r1 == 0) goto L82
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            java.lang.Object r9 = r2.invoke(r1, r9)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            int r1 = r1.maxIntrinsicWidth(r12)
            int r10 = androidx.compose.material3.ListItemKt.access$subtractConstraintSafely(r10, r1)
            goto L83
        L82:
            r9 = r3
        L83:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r6)
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            if (r1 == 0) goto L9b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            java.lang.Object r1 = r2.invoke(r1, r6)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r6 = r1
            goto L9c
        L9b:
            r6 = r3
        L9c:
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            if (r1 == 0) goto Lb4
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            java.lang.Object r1 = r2.invoke(r1, r8)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r8 = r1
            goto Lb5
        Lb4:
            r8 = r3
        Lb5:
            r1 = r0
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            boolean r1 = androidx.compose.material3.ListItemKt.access$isSupportingMultilineHeuristic(r1, r8)
            androidx.compose.material3.ListItemType$Companion r10 = androidx.compose.material3.ListItemType.Companion
            if (r6 <= 0) goto Lc2
            r12 = r5
            goto Lc3
        Lc2:
            r12 = r3
        Lc3:
            if (r8 <= 0) goto Lc6
            goto Lc7
        Lc6:
            r5 = r3
        Lc7:
            int r10 = r10.m1896invokeZLSjz4$material3_release(r12, r5, r1)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            if (r1 == 0) goto Le2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r23)
            java.lang.Object r1 = r2.invoke(r1, r3)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r3 = r1
        Le2:
            float r1 = androidx.compose.material3.ListItemKt.m1880access$verticalPaddingyh95HIg(r10)
            float r2 = (float) r7
            float r1 = r1 * r2
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            int r7 = r0.mo367roundToPx0680j_4(r1)
            r18 = 15
            r19 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            long r11 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r14, r15, r16, r17, r18, r19)
            r0 = r21
            r1 = r13
            r2 = r9
            r4 = r6
            r5 = r8
            r6 = r10
            r8 = r11
            int r0 = androidx.compose.material3.ListItemKt.m1878access$calculateHeightN4Jib3Y(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    private final int calculateIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r17, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r18, int r19, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r20) {
            r16 = this;
            r0 = r18
            r1 = r20
            r2 = 0
            java.lang.Object r3 = r0.get(r2)
            java.util.List r3 = (java.util.List) r3
            r4 = 1
            java.lang.Object r4 = r0.get(r4)
            java.util.List r4 = (java.util.List) r4
            r5 = 2
            java.lang.Object r5 = r0.get(r5)
            java.util.List r5 = (java.util.List) r5
            r6 = 3
            java.lang.Object r6 = r0.get(r6)
            java.util.List r6 = (java.util.List) r6
            r7 = 4
            java.lang.Object r0 = r0.get(r7)
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r6 = kotlin.collections.CollectionsKt.firstOrNull(r6)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            if (r6 == 0) goto L3f
            java.lang.Integer r7 = java.lang.Integer.valueOf(r19)
            java.lang.Object r6 = r1.invoke(r6, r7)
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            r8 = r6
            goto L40
        L3f:
            r8 = r2
        L40:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            if (r0 == 0) goto L58
            java.lang.Integer r6 = java.lang.Integer.valueOf(r19)
            java.lang.Object r0 = r1.invoke(r0, r6)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r9 = r0
            goto L59
        L58:
            r9 = r2
        L59:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            if (r0 == 0) goto L71
            java.lang.Integer r3 = java.lang.Integer.valueOf(r19)
            java.lang.Object r0 = r1.invoke(r0, r3)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r10 = r0
            goto L72
        L71:
            r10 = r2
        L72:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r4)
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            if (r0 == 0) goto L8a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r19)
            java.lang.Object r0 = r1.invoke(r0, r3)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r11 = r0
            goto L8b
        L8a:
            r11 = r2
        L8b:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            androidx.compose.ui.layout.IntrinsicMeasurable r0 = (androidx.compose.ui.layout.IntrinsicMeasurable) r0
            if (r0 == 0) goto La1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r19)
            java.lang.Object r0 = r1.invoke(r0, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r2 = r0.intValue()
        La1:
            r12 = r2
            float r0 = androidx.compose.material3.ListItemKt.getListItemStartPadding()
            float r1 = androidx.compose.material3.ListItemKt.getListItemEndPadding()
            float r0 = r0 + r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r1 = r17
            int r13 = r1.mo367roundToPx0680j_4(r0)
            r6 = 15
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            long r14 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r2, r3, r4, r5, r6, r7)
            r7 = r17
            int r0 = androidx.compose.material3.ListItemKt.m1879access$calculateWidthyeHjK3Y(r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r3, int r4) {
            r1 = this;
            androidx.compose.material3.ListItemMeasurePolicy$maxIntrinsicHeight$1 r0 = androidx.compose.material3.ListItemMeasurePolicy$maxIntrinsicHeight$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.calculateIntrinsicHeight(r2, r3, r4, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r3, int r4) {
            r1 = this;
            androidx.compose.material3.ListItemMeasurePolicy$maxIntrinsicWidth$1 r0 = androidx.compose.material3.ListItemMeasurePolicy$maxIntrinsicWidth$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.calculateIntrinsicWidth(r2, r3, r4, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo629measure3p2s80s(androidx.compose.ui.layout.MeasureScope r36, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.Measurable>> r37, long r38) {
            r35 = this;
            r0 = r36
            r1 = r37
            r2 = 0
            java.lang.Object r3 = r1.get(r2)
            java.util.List r3 = (java.util.List) r3
            r4 = 1
            java.lang.Object r5 = r1.get(r4)
            java.util.List r5 = (java.util.List) r5
            r6 = 2
            java.lang.Object r7 = r1.get(r6)
            java.util.List r7 = (java.util.List) r7
            r8 = 3
            java.lang.Object r8 = r1.get(r8)
            java.util.List r8 = (java.util.List) r8
            r9 = 4
            java.lang.Object r1 = r1.get(r9)
            java.util.List r1 = (java.util.List) r1
            r15 = 10
            r16 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r9 = r38
            long r9 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r9, r11, r12, r13, r14, r15, r16)
            float r11 = androidx.compose.material3.ListItemKt.getListItemStartPadding()
            float r12 = androidx.compose.material3.ListItemKt.getListItemEndPadding()
            float r13 = r11 + r12
            float r13 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r13)
            int r13 = r0.mo367roundToPx0680j_4(r13)
            java.lang.Object r14 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            androidx.compose.ui.layout.Measurable r14 = (androidx.compose.ui.layout.Measurable) r14
            if (r14 == 0) goto L58
            int r15 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r38)
            int r14 = r14.minIntrinsicWidth(r15)
            goto L59
        L58:
            r14 = r2
        L59:
            java.lang.Object r15 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            androidx.compose.ui.layout.Measurable r15 = (androidx.compose.ui.layout.Measurable) r15
            if (r15 == 0) goto L6a
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r38)
            int r2 = r15.minIntrinsicWidth(r2)
            goto L6b
        L6a:
            r2 = 0
        L6b:
            int r15 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r9)
            int r14 = r14 + r2
            int r14 = r14 + r13
            int r2 = androidx.compose.material3.ListItemKt.access$subtractConstraintSafely(r15, r14)
            java.lang.Object r14 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            androidx.compose.ui.layout.Measurable r14 = (androidx.compose.ui.layout.Measurable) r14
            if (r14 == 0) goto L82
            int r2 = r14.minIntrinsicHeight(r2)
            goto L83
        L82:
            r2 = 0
        L83:
            r14 = r0
            androidx.compose.ui.unit.Density r14 = (androidx.compose.ui.unit.Density) r14
            boolean r2 = androidx.compose.material3.ListItemKt.access$isSupportingMultilineHeuristic(r14, r2)
            androidx.compose.material3.ListItemType$Companion r14 = androidx.compose.material3.ListItemType.Companion
            java.lang.Object r15 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            if (r15 == 0) goto L94
            r15 = r4
            goto L95
        L94:
            r15 = 0
        L95:
            java.lang.Object r17 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            if (r17 == 0) goto L9c
            goto L9d
        L9c:
            r4 = 0
        L9d:
            int r2 = r14.m1896invokeZLSjz4$material3_release(r15, r4, r2)
            float r2 = androidx.compose.material3.ListItemKt.m1880access$verticalPaddingyh95HIg(r2)
            float r4 = (float) r6
            float r2 = r2 * r4
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            int r2 = r0.mo367roundToPx0680j_4(r2)
            int r6 = -r13
            int r2 = -r2
            long r9 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r9, r6, r2)
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r8)
            androidx.compose.ui.layout.Measurable r2 = (androidx.compose.ui.layout.Measurable) r2
            r6 = 0
            if (r2 == 0) goto Lc4
            androidx.compose.ui.layout.Placeable r2 = r2.mo5175measureBRTryo0(r9)
            r8 = r2
            goto Lc5
        Lc4:
            r8 = r6
        Lc5:
            int r2 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r8)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            androidx.compose.ui.layout.Measurable r1 = (androidx.compose.ui.layout.Measurable) r1
            if (r1 == 0) goto Le7
            int r14 = -r2
            r22 = 2
            r23 = 0
            r21 = 0
            r18 = r9
            r20 = r14
            long r14 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r18, r20, r21, r22, r23)
            androidx.compose.ui.layout.Placeable r1 = r1.mo5175measureBRTryo0(r14)
            r24 = r1
            goto Le9
        Le7:
            r24 = r6
        Le9:
            int r1 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r24)
            int r2 = r2 + r1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r3)
            androidx.compose.ui.layout.Measurable r1 = (androidx.compose.ui.layout.Measurable) r1
            if (r1 == 0) goto L10c
            int r3 = -r2
            r22 = 2
            r23 = 0
            r21 = 0
            r18 = r9
            r20 = r3
            long r14 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r18, r20, r21, r22, r23)
            androidx.compose.ui.layout.Placeable r1 = r1.mo5175measureBRTryo0(r14)
            r23 = r1
            goto L10e
        L10c:
            r23 = r6
        L10e:
            int r1 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r23)
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r7)
            androidx.compose.ui.layout.Measurable r3 = (androidx.compose.ui.layout.Measurable) r3
            if (r3 == 0) goto L126
            int r7 = -r2
            int r14 = -r1
            long r14 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r9, r7, r14)
            androidx.compose.ui.layout.Placeable r3 = r3.mo5175measureBRTryo0(r14)
            r7 = r3
            goto L127
        L126:
            r7 = r6
        L127:
            int r3 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r7)
            int r1 = r1 + r3
            if (r7 == 0) goto L146
            androidx.compose.ui.layout.HorizontalAlignmentLine r3 = androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline()
            androidx.compose.ui.layout.AlignmentLine r3 = (androidx.compose.ui.layout.AlignmentLine) r3
            int r3 = r7.get(r3)
            androidx.compose.ui.layout.HorizontalAlignmentLine r14 = androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline()
            androidx.compose.ui.layout.AlignmentLine r14 = (androidx.compose.ui.layout.AlignmentLine) r14
            int r14 = r7.get(r14)
            if (r3 == r14) goto L146
            r3 = 1
            goto L147
        L146:
            r3 = 0
        L147:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r5)
            androidx.compose.ui.layout.Measurable r5 = (androidx.compose.ui.layout.Measurable) r5
            if (r5 == 0) goto L15a
            int r2 = -r2
            int r1 = -r1
            long r1 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r9, r2, r1)
            androidx.compose.ui.layout.Placeable r1 = r5.mo5175measureBRTryo0(r1)
            r6 = r1
        L15a:
            androidx.compose.material3.ListItemType$Companion r1 = androidx.compose.material3.ListItemType.Companion
            if (r6 == 0) goto L160
            r2 = 1
            goto L161
        L160:
            r2 = 0
        L161:
            if (r7 == 0) goto L165
            r5 = 1
            goto L166
        L165:
            r5 = 0
        L166:
            int r1 = r1.m1896invokeZLSjz4$material3_release(r2, r5, r3)
            float r2 = androidx.compose.material3.ListItemKt.m1880access$verticalPaddingyh95HIg(r1)
            float r4 = r4 * r2
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            r25 = r0
            androidx.compose.ui.layout.IntrinsicMeasureScope r25 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r25
            int r15 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r8)
            int r16 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r24)
            int r17 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r23)
            int r18 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r6)
            int r19 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r7)
            r14 = r25
            r20 = r13
            r21 = r38
            int r4 = androidx.compose.material3.ListItemKt.m1879access$calculateWidthyeHjK3Y(r14, r15, r16, r17, r18, r19, r20, r21)
            int r26 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r8)
            int r27 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r24)
            int r28 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r23)
            int r29 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r6)
            int r30 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r7)
            int r32 = r0.mo367roundToPx0680j_4(r3)
            r31 = r1
            r33 = r38
            int r3 = androidx.compose.material3.ListItemKt.m1878access$calculateHeightN4Jib3Y(r25, r26, r27, r28, r29, r30, r31, r32, r33)
            androidx.compose.material3.ListItemType$Companion r5 = androidx.compose.material3.ListItemType.Companion
            int r5 = r5.m1894getThreeLineAlXitO8()
            boolean r9 = androidx.compose.material3.ListItemType.m1888equalsimpl0(r1, r5)
            int r10 = r0.mo367roundToPx0680j_4(r11)
            int r11 = r0.mo367roundToPx0680j_4(r12)
            int r12 = r0.mo367roundToPx0680j_4(r2)
            r0 = r36
            r1 = r4
            r2 = r3
            r3 = r8
            r4 = r24
            r5 = r23
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.material3.ListItemKt.access$place(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r3, int r4) {
            r1 = this;
            androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicHeight$1 r0 = androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicHeight$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.calculateIntrinsicHeight(r2, r3, r4, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r3, int r4) {
            r1 = this;
            androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicWidth$1 r0 = androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicWidth$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.calculateIntrinsicWidth(r2, r3, r4, r0)
            return r2
    }
}
