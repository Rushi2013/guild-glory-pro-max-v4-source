package androidx.compose.material3;
/* compiled from: OutlinedTextField.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ<\u0010\r\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000e2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0015H\u0002J<\u0010\u0016\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0017\u001a\u00020\u000e2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0015H\u0002J\"\u0010\u0018\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\"\u0010\u0019\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0017\u001a\u00020\u000eH\u0016J,\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00112\u0006\u0010\u001e\u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!J\"\u0010\"\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\"\u0010#\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0017\u001a\u00020\u000eH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Landroidx/compose/material3/OutlinedTextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "onLabelMeasured", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Size;", "", "singleLine", "", "animationProgress", "", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Lkotlin/jvm/functions/Function1;ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "intrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "intrinsicMeasurer", "Lkotlin/Function2;", "intrinsicWidth", "height", "maxIntrinsicHeight", "maxIntrinsicWidth", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class OutlinedTextFieldMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private final float animationProgress;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Size, kotlin.Unit> onLabelMeasured;
    private final androidx.compose.foundation.layout.PaddingValues paddingValues;
    private final boolean singleLine;

    public OutlinedTextFieldMeasurePolicy(kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Size, kotlin.Unit> r1, boolean r2, float r3, androidx.compose.foundation.layout.PaddingValues r4) {
            r0 = this;
            r0.<init>()
            r0.onLabelMeasured = r1
            r0.singleLine = r2
            r0.animationProgress = r3
            r0.paddingValues = r4
            return
    }

    public static final /* synthetic */ float access$getAnimationProgress$p(androidx.compose.material3.OutlinedTextFieldMeasurePolicy r0) {
            float r0 = r0.animationProgress
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.PaddingValues access$getPaddingValues$p(androidx.compose.material3.OutlinedTextFieldMeasurePolicy r0) {
            androidx.compose.foundation.layout.PaddingValues r0 = r0.paddingValues
            return r0
    }

    public static final /* synthetic */ boolean access$getSingleLine$p(androidx.compose.material3.OutlinedTextFieldMeasurePolicy r0) {
            boolean r0 = r0.singleLine
            return r0
    }

    private final int intrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r22, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r23, int r24, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r25) {
            r21 = this;
            r0 = r21
            r1 = r23
            r2 = r24
            r3 = r25
            int r4 = r23.size()
            r6 = 0
        Ld:
            if (r6 >= r4) goto L26
            java.lang.Object r8 = r1.get(r6)
            r9 = r8
            androidx.compose.ui.layout.IntrinsicMeasurable r9 = (androidx.compose.ui.layout.IntrinsicMeasurable) r9
            java.lang.Object r9 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r9)
            java.lang.String r10 = "Leading"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            if (r9 == 0) goto L23
            goto L27
        L23:
            int r6 = r6 + 1
            goto Ld
        L26:
            r8 = 0
        L27:
            androidx.compose.ui.layout.IntrinsicMeasurable r8 = (androidx.compose.ui.layout.IntrinsicMeasurable) r8
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r8 == 0) goto L45
            int r6 = r8.maxIntrinsicWidth(r4)
            int r6 = androidx.compose.material3.OutlinedTextFieldKt.access$substractConstraintSafely(r2, r6)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r24)
            java.lang.Object r8 = r3.invoke(r8, r9)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            goto L47
        L45:
            r6 = r2
            r8 = 0
        L47:
            int r9 = r23.size()
            r10 = 0
        L4c:
            if (r10 >= r9) goto L65
            java.lang.Object r11 = r1.get(r10)
            r12 = r11
            androidx.compose.ui.layout.IntrinsicMeasurable r12 = (androidx.compose.ui.layout.IntrinsicMeasurable) r12
            java.lang.Object r12 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r12)
            java.lang.String r13 = "Trailing"
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 == 0) goto L62
            goto L66
        L62:
            int r10 = r10 + 1
            goto L4c
        L65:
            r11 = 0
        L66:
            androidx.compose.ui.layout.IntrinsicMeasurable r11 = (androidx.compose.ui.layout.IntrinsicMeasurable) r11
            if (r11 == 0) goto L81
            int r9 = r11.maxIntrinsicWidth(r4)
            int r6 = androidx.compose.material3.OutlinedTextFieldKt.access$substractConstraintSafely(r6, r9)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r24)
            java.lang.Object r9 = r3.invoke(r11, r9)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            goto L82
        L81:
            r9 = 0
        L82:
            int r10 = r23.size()
            r11 = 0
        L87:
            if (r11 >= r10) goto La0
            java.lang.Object r12 = r1.get(r11)
            r13 = r12
            androidx.compose.ui.layout.IntrinsicMeasurable r13 = (androidx.compose.ui.layout.IntrinsicMeasurable) r13
            java.lang.Object r13 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r13)
            java.lang.String r14 = "Label"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto L9d
            goto La1
        L9d:
            int r11 = r11 + 1
            goto L87
        La0:
            r12 = 0
        La1:
            androidx.compose.ui.layout.IntrinsicMeasurable r12 = (androidx.compose.ui.layout.IntrinsicMeasurable) r12
            if (r12 == 0) goto Lbb
            float r10 = r0.animationProgress
            int r10 = androidx.compose.ui.util.MathHelpersKt.lerp(r6, r2, r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object r10 = r3.invoke(r12, r10)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r13 = r10
            goto Lbc
        Lbb:
            r13 = 0
        Lbc:
            int r10 = r23.size()
            r11 = 0
        Lc1:
            if (r11 >= r10) goto Lda
            java.lang.Object r12 = r1.get(r11)
            r14 = r12
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            java.lang.Object r14 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r14)
            java.lang.String r15 = "Prefix"
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 == 0) goto Ld7
            goto Ldb
        Ld7:
            int r11 = r11 + 1
            goto Lc1
        Lda:
            r12 = 0
        Ldb:
            androidx.compose.ui.layout.IntrinsicMeasurable r12 = (androidx.compose.ui.layout.IntrinsicMeasurable) r12
            if (r12 == 0) goto Lf6
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)
            java.lang.Object r10 = r3.invoke(r12, r10)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r11 = r12.maxIntrinsicWidth(r4)
            int r6 = androidx.compose.material3.OutlinedTextFieldKt.access$substractConstraintSafely(r6, r11)
            goto Lf7
        Lf6:
            r10 = 0
        Lf7:
            int r11 = r23.size()
            r12 = 0
        Lfc:
            if (r12 >= r11) goto L115
            java.lang.Object r14 = r1.get(r12)
            r15 = r14
            androidx.compose.ui.layout.IntrinsicMeasurable r15 = (androidx.compose.ui.layout.IntrinsicMeasurable) r15
            java.lang.Object r15 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r15)
            java.lang.String r5 = "Suffix"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r5)
            if (r5 == 0) goto L112
            goto L116
        L112:
            int r12 = r12 + 1
            goto Lfc
        L115:
            r14 = 0
        L116:
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            if (r14 == 0) goto L132
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            java.lang.Object r5 = r3.invoke(r14, r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            int r4 = r14.maxIntrinsicWidth(r4)
            int r6 = androidx.compose.material3.OutlinedTextFieldKt.access$substractConstraintSafely(r6, r4)
            r11 = r5
            goto L133
        L132:
            r11 = 0
        L133:
            int r4 = r23.size()
            r5 = 0
        L138:
            if (r5 >= r4) goto L1dd
            java.lang.Object r12 = r1.get(r5)
            r14 = r12
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            java.lang.Object r14 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r14)
            java.lang.String r15 = "TextField"
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 == 0) goto L1d9
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.Object r4 = r3.invoke(r12, r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r12 = r4.intValue()
            int r4 = r23.size()
            r5 = 0
        L160:
            if (r5 >= r4) goto L179
            java.lang.Object r14 = r1.get(r5)
            r15 = r14
            androidx.compose.ui.layout.IntrinsicMeasurable r15 = (androidx.compose.ui.layout.IntrinsicMeasurable) r15
            java.lang.Object r15 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r15)
            java.lang.String r7 = "Hint"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r7)
            if (r7 == 0) goto L176
            goto L17a
        L176:
            int r5 = r5 + 1
            goto L160
        L179:
            r14 = 0
        L17a:
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            if (r14 == 0) goto L18e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)
            java.lang.Object r4 = r3.invoke(r14, r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r14 = r4
            goto L18f
        L18e:
            r14 = 0
        L18f:
            int r4 = r23.size()
            r5 = 0
        L194:
            if (r5 >= r4) goto L1ae
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            java.lang.Object r7 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r7)
            java.lang.String r15 = "Supporting"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r15)
            if (r7 == 0) goto L1ab
            r7 = r6
            goto L1af
        L1ab:
            int r5 = r5 + 1
            goto L194
        L1ae:
            r7 = 0
        L1af:
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            if (r7 == 0) goto L1c3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r24)
            java.lang.Object r1 = r3.invoke(r7, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r5 = r1.intValue()
            r15 = r5
            goto L1c4
        L1c3:
            r15 = 0
        L1c4:
            float r1 = r0.animationProgress
            long r17 = androidx.compose.material3.internal.TextFieldImplKt.getZeroConstraints()
            float r19 = r22.getDensity()
            androidx.compose.foundation.layout.PaddingValues r2 = r0.paddingValues
            r16 = r1
            r20 = r2
            int r1 = androidx.compose.material3.OutlinedTextFieldKt.m2029access$calculateHeightmKXJcVc(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r20)
            return r1
        L1d9:
            int r5 = r5 + 1
            goto L138
        L1dd:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r2 = "Collection contains no element matching the predicate."
            r1.<init>(r2)
            throw r1
    }

    private final int intrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r18, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r19, int r20, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r21) {
            r17 = this;
            r0 = r17
            r1 = r19
            r2 = r21
            int r3 = r19.size()
            r4 = 0
            r5 = r4
        Lc:
            if (r5 >= r3) goto L17a
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            java.lang.Object r7 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r7)
            java.lang.String r8 = "TextField"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L176
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r2.invoke(r6, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r9 = r3.intValue()
            int r3 = r19.size()
            r5 = r4
        L34:
            r6 = 0
            if (r5 >= r3) goto L4e
            java.lang.Object r7 = r1.get(r5)
            r8 = r7
            androidx.compose.ui.layout.IntrinsicMeasurable r8 = (androidx.compose.ui.layout.IntrinsicMeasurable) r8
            java.lang.Object r8 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r8)
            java.lang.String r10 = "Label"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 == 0) goto L4b
            goto L4f
        L4b:
            int r5 = r5 + 1
            goto L34
        L4e:
            r7 = r6
        L4f:
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            if (r7 == 0) goto L63
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r2.invoke(r7, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r10 = r3
            goto L64
        L63:
            r10 = r4
        L64:
            int r3 = r19.size()
            r5 = r4
        L69:
            if (r5 >= r3) goto L82
            java.lang.Object r7 = r1.get(r5)
            r8 = r7
            androidx.compose.ui.layout.IntrinsicMeasurable r8 = (androidx.compose.ui.layout.IntrinsicMeasurable) r8
            java.lang.Object r8 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r8)
            java.lang.String r11 = "Trailing"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r11)
            if (r8 == 0) goto L7f
            goto L83
        L7f:
            int r5 = r5 + 1
            goto L69
        L82:
            r7 = r6
        L83:
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            if (r7 == 0) goto L96
            java.lang.Integer r3 = java.lang.Integer.valueOf(r20)
            java.lang.Object r3 = r2.invoke(r7, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            goto L97
        L96:
            r3 = r4
        L97:
            int r5 = r19.size()
            r7 = r4
        L9c:
            if (r7 >= r5) goto Lb5
            java.lang.Object r8 = r1.get(r7)
            r11 = r8
            androidx.compose.ui.layout.IntrinsicMeasurable r11 = (androidx.compose.ui.layout.IntrinsicMeasurable) r11
            java.lang.Object r11 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r11)
            java.lang.String r12 = "Leading"
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r12)
            if (r11 == 0) goto Lb2
            goto Lb6
        Lb2:
            int r7 = r7 + 1
            goto L9c
        Lb5:
            r8 = r6
        Lb6:
            androidx.compose.ui.layout.IntrinsicMeasurable r8 = (androidx.compose.ui.layout.IntrinsicMeasurable) r8
            if (r8 == 0) goto Lc9
            java.lang.Integer r5 = java.lang.Integer.valueOf(r20)
            java.lang.Object r5 = r2.invoke(r8, r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            goto Lca
        Lc9:
            r5 = r4
        Lca:
            int r7 = r19.size()
            r8 = r4
        Lcf:
            if (r8 >= r7) goto Le8
            java.lang.Object r11 = r1.get(r8)
            r12 = r11
            androidx.compose.ui.layout.IntrinsicMeasurable r12 = (androidx.compose.ui.layout.IntrinsicMeasurable) r12
            java.lang.Object r12 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r12)
            java.lang.String r13 = "Prefix"
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 == 0) goto Le5
            goto Le9
        Le5:
            int r8 = r8 + 1
            goto Lcf
        Le8:
            r11 = r6
        Le9:
            androidx.compose.ui.layout.IntrinsicMeasurable r11 = (androidx.compose.ui.layout.IntrinsicMeasurable) r11
            if (r11 == 0) goto Lfc
            java.lang.Integer r7 = java.lang.Integer.valueOf(r20)
            java.lang.Object r7 = r2.invoke(r11, r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto Lfd
        Lfc:
            r7 = r4
        Lfd:
            int r8 = r19.size()
            r11 = r4
        L102:
            if (r11 >= r8) goto L11b
            java.lang.Object r12 = r1.get(r11)
            r13 = r12
            androidx.compose.ui.layout.IntrinsicMeasurable r13 = (androidx.compose.ui.layout.IntrinsicMeasurable) r13
            java.lang.Object r13 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r13)
            java.lang.String r14 = "Suffix"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto L118
            goto L11c
        L118:
            int r11 = r11 + 1
            goto L102
        L11b:
            r12 = r6
        L11c:
            androidx.compose.ui.layout.IntrinsicMeasurable r12 = (androidx.compose.ui.layout.IntrinsicMeasurable) r12
            if (r12 == 0) goto L12f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r20)
            java.lang.Object r8 = r2.invoke(r12, r8)
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            goto L130
        L12f:
            r8 = r4
        L130:
            int r11 = r19.size()
            r12 = r4
        L135:
            if (r12 >= r11) goto L14f
            java.lang.Object r13 = r1.get(r12)
            r14 = r13
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            java.lang.Object r14 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r14)
            java.lang.String r15 = "Hint"
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 == 0) goto L14c
            r6 = r13
            goto L14f
        L14c:
            int r12 = r12 + 1
            goto L135
        L14f:
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            if (r6 == 0) goto L161
            java.lang.Integer r1 = java.lang.Integer.valueOf(r20)
            java.lang.Object r1 = r2.invoke(r6, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r4 = r1.intValue()
        L161:
            r11 = r4
            float r12 = r0.animationProgress
            long r13 = androidx.compose.material3.internal.TextFieldImplKt.getZeroConstraints()
            float r15 = r18.getDensity()
            androidx.compose.foundation.layout.PaddingValues r1 = r0.paddingValues
            r6 = r3
            r16 = r1
            int r1 = androidx.compose.material3.OutlinedTextFieldKt.m2030access$calculateWidthDHJA7U0(r5, r6, r7, r8, r9, r10, r11, r12, r13, r15, r16)
            return r1
        L176:
            int r5 = r5 + 1
            goto Lc
        L17a:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r2 = "Collection contains no element matching the predicate."
            r1.<init>(r2)
            throw r1
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.material3.OutlinedTextFieldMeasurePolicy$maxIntrinsicHeight$1 r0 = androidx.compose.material3.OutlinedTextFieldMeasurePolicy$maxIntrinsicHeight$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.intrinsicHeight(r2, r3, r4, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.material3.OutlinedTextFieldMeasurePolicy$maxIntrinsicWidth$1 r0 = androidx.compose.material3.OutlinedTextFieldMeasurePolicy$maxIntrinsicWidth$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.intrinsicWidth(r2, r3, r4, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r49, java.util.List<? extends androidx.compose.ui.layout.Measurable> r50, long r51) {
            r48 = this;
            r14 = r48
            r15 = r49
            r0 = r50
            androidx.compose.foundation.layout.PaddingValues r1 = r14.paddingValues
            float r1 = r1.mo631calculateBottomPaddingD9Ej5fM()
            int r1 = r15.mo367roundToPx0680j_4(r1)
            r8 = 10
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r51
            long r2 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r2, r4, r5, r6, r7, r8, r9)
            int r4 = r50.size()
            r6 = r5
        L22:
            if (r6 >= r4) goto L3b
            java.lang.Object r8 = r0.get(r6)
            r9 = r8
            androidx.compose.ui.layout.Measurable r9 = (androidx.compose.ui.layout.Measurable) r9
            java.lang.Object r9 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r9)
            java.lang.String r10 = "Leading"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            if (r9 == 0) goto L38
            goto L3c
        L38:
            int r6 = r6 + 1
            goto L22
        L3b:
            r8 = 0
        L3c:
            androidx.compose.ui.layout.Measurable r8 = (androidx.compose.ui.layout.Measurable) r8
            if (r8 == 0) goto L45
            androidx.compose.ui.layout.Placeable r4 = r8.mo5175measureBRTryo0(r2)
            goto L46
        L45:
            r4 = 0
        L46:
            int r6 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r4)
            int r8 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r4)
            int r8 = java.lang.Math.max(r5, r8)
            int r9 = r50.size()
            r10 = r5
        L57:
            if (r10 >= r9) goto L70
            java.lang.Object r11 = r0.get(r10)
            r12 = r11
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            java.lang.Object r12 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r12)
            java.lang.String r13 = "Trailing"
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 == 0) goto L6d
            goto L71
        L6d:
            int r10 = r10 + 1
            goto L57
        L70:
            r11 = 0
        L71:
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            if (r11 == 0) goto L89
            int r9 = -r6
            r20 = 2
            r21 = 0
            r19 = 0
            r16 = r2
            r18 = r9
            long r9 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r16, r18, r19, r20, r21)
            androidx.compose.ui.layout.Placeable r9 = r11.mo5175measureBRTryo0(r9)
            goto L8a
        L89:
            r9 = 0
        L8a:
            int r10 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r9)
            int r6 = r6 + r10
            int r10 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r9)
            int r8 = java.lang.Math.max(r8, r10)
            int r10 = r50.size()
            r11 = r5
        L9c:
            if (r11 >= r10) goto Lb6
            java.lang.Object r12 = r0.get(r11)
            r13 = r12
            androidx.compose.ui.layout.Measurable r13 = (androidx.compose.ui.layout.Measurable) r13
            java.lang.Object r13 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r13)
            java.lang.String r5 = "Prefix"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r5)
            if (r5 == 0) goto Lb2
            goto Lb7
        Lb2:
            int r11 = r11 + 1
            r5 = 0
            goto L9c
        Lb6:
            r12 = 0
        Lb7:
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            if (r12 == 0) goto Lcf
            int r5 = -r6
            r20 = 2
            r21 = 0
            r19 = 0
            r16 = r2
            r18 = r5
            long r10 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r16, r18, r19, r20, r21)
            androidx.compose.ui.layout.Placeable r5 = r12.mo5175measureBRTryo0(r10)
            goto Ld0
        Lcf:
            r5 = 0
        Ld0:
            int r10 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r5)
            int r6 = r6 + r10
            int r10 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r5)
            int r8 = java.lang.Math.max(r8, r10)
            int r10 = r50.size()
            r11 = 0
        Le2:
            if (r11 >= r10) goto Lfb
            java.lang.Object r12 = r0.get(r11)
            r13 = r12
            androidx.compose.ui.layout.Measurable r13 = (androidx.compose.ui.layout.Measurable) r13
            java.lang.Object r13 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r13)
            java.lang.String r7 = "Suffix"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r7)
            if (r7 == 0) goto Lf8
            goto Lfc
        Lf8:
            int r11 = r11 + 1
            goto Le2
        Lfb:
            r12 = 0
        Lfc:
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            if (r12 == 0) goto L114
            int r7 = -r6
            r20 = 2
            r21 = 0
            r19 = 0
            r16 = r2
            r18 = r7
            long r10 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r16, r18, r19, r20, r21)
            androidx.compose.ui.layout.Placeable r7 = r12.mo5175measureBRTryo0(r10)
            goto L115
        L114:
            r7 = 0
        L115:
            int r10 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r7)
            int r6 = r6 + r10
            int r10 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r7)
            int r8 = java.lang.Math.max(r8, r10)
            androidx.compose.foundation.layout.PaddingValues r10 = r14.paddingValues
            androidx.compose.ui.unit.LayoutDirection r11 = r49.getLayoutDirection()
            float r10 = r10.mo632calculateLeftPaddingu2uoSUM(r11)
            int r10 = r15.mo367roundToPx0680j_4(r10)
            androidx.compose.foundation.layout.PaddingValues r11 = r14.paddingValues
            androidx.compose.ui.unit.LayoutDirection r12 = r49.getLayoutDirection()
            float r11 = r11.mo633calculateRightPaddingu2uoSUM(r12)
            int r11 = r15.mo367roundToPx0680j_4(r11)
            int r10 = r10 + r11
            int r6 = -r6
            int r11 = r6 - r10
            int r10 = -r10
            float r12 = r14.animationProgress
            int r10 = androidx.compose.ui.util.MathHelpersKt.lerp(r11, r10, r12)
            int r11 = -r1
            long r12 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r2, r10, r11)
            int r10 = r50.size()
            r16 = r2
            r2 = 0
        L155:
            if (r2 >= r10) goto L177
            java.lang.Object r3 = r0.get(r2)
            r18 = r3
            androidx.compose.ui.layout.Measurable r18 = (androidx.compose.ui.layout.Measurable) r18
            r19 = r3
            java.lang.Object r3 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r18)
            r18 = r10
            java.lang.String r10 = "Label"
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r10)
            if (r3 == 0) goto L172
            r3 = r19
            goto L178
        L172:
            int r2 = r2 + 1
            r10 = r18
            goto L155
        L177:
            r3 = 0
        L178:
            androidx.compose.ui.layout.Measurable r3 = (androidx.compose.ui.layout.Measurable) r3
            if (r3 == 0) goto L182
            androidx.compose.ui.layout.Placeable r2 = r3.mo5175measureBRTryo0(r12)
            r10 = r2
            goto L183
        L182:
            r10 = 0
        L183:
            if (r10 == 0) goto L194
            int r2 = r10.getWidth()
            float r2 = (float) r2
            int r3 = r10.getHeight()
            float r3 = (float) r3
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r2, r3)
            goto L19a
        L194:
            androidx.compose.ui.geometry.Size$Companion r2 = androidx.compose.ui.geometry.Size.Companion
            long r2 = r2.m3677getZeroNHjbRc()
        L19a:
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Size, kotlin.Unit> r12 = r14.onLabelMeasured
            androidx.compose.ui.geometry.Size r2 = androidx.compose.ui.geometry.Size.m3656boximpl(r2)
            r12.invoke(r2)
            int r2 = r50.size()
            r3 = 0
        L1a8:
            if (r3 >= r2) goto L1c5
            java.lang.Object r12 = r0.get(r3)
            r13 = r12
            androidx.compose.ui.layout.Measurable r13 = (androidx.compose.ui.layout.Measurable) r13
            java.lang.Object r13 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r13)
            r18 = r2
            java.lang.String r2 = "Supporting"
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r2)
            if (r2 == 0) goto L1c0
            goto L1c6
        L1c0:
            int r3 = r3 + 1
            r2 = r18
            goto L1a8
        L1c5:
            r12 = 0
        L1c6:
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            if (r12 == 0) goto L1d3
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r51)
            int r2 = r12.minIntrinsicHeight(r2)
            goto L1d4
        L1d3:
            r2 = 0
        L1d4:
            int r3 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r10)
            int r3 = r3 / 2
            androidx.compose.foundation.layout.PaddingValues r13 = r14.paddingValues
            float r13 = r13.mo634calculateTopPaddingD9Ej5fM()
            int r13 = r15.mo367roundToPx0680j_4(r13)
            int r3 = java.lang.Math.max(r3, r13)
            int r11 = r11 - r3
            int r11 = r11 - r2
            r2 = r12
            r12 = r51
            long r23 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r12, r6, r11)
            r29 = 11
            r30 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            long r11 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r23, r25, r26, r27, r28, r29, r30)
            int r6 = r50.size()
            r13 = 0
        L206:
            java.lang.String r15 = "Collection contains no element matching the predicate."
            if (r13 >= r6) goto L378
            java.lang.Object r18 = r0.get(r13)
            r19 = r6
            r6 = r18
            androidx.compose.ui.layout.Measurable r6 = (androidx.compose.ui.layout.Measurable) r6
            r18 = r13
            java.lang.Object r13 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r6)
            r39 = r15
            java.lang.String r15 = "TextField"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r15)
            if (r13 == 0) goto L371
            androidx.compose.ui.layout.Placeable r13 = r6.mo5175measureBRTryo0(r11)
            r37 = 14
            r38 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r31 = r11
            long r11 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r31, r33, r34, r35, r36, r37, r38)
            int r6 = r50.size()
            r15 = 0
        L23f:
            if (r15 >= r6) goto L25f
            java.lang.Object r18 = r0.get(r15)
            r19 = r18
            androidx.compose.ui.layout.Measurable r19 = (androidx.compose.ui.layout.Measurable) r19
            r20 = r6
            java.lang.Object r6 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r19)
            java.lang.String r0 = "Hint"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L258
            goto L261
        L258:
            int r15 = r15 + 1
            r0 = r50
            r6 = r20
            goto L23f
        L25f:
            r18 = 0
        L261:
            r0 = r18
            androidx.compose.ui.layout.Measurable r0 = (androidx.compose.ui.layout.Measurable) r0
            if (r0 == 0) goto L26d
            androidx.compose.ui.layout.Placeable r0 = r0.mo5175measureBRTryo0(r11)
            r11 = r0
            goto L26e
        L26d:
            r11 = 0
        L26e:
            int r0 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r13)
            int r6 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r11)
            int r0 = java.lang.Math.max(r0, r6)
            int r0 = r0 + r3
            int r0 = r0 + r1
            int r0 = java.lang.Math.max(r8, r0)
            int r23 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r4)
            int r24 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r9)
            int r25 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r5)
            int r26 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r7)
            int r27 = r13.getWidth()
            int r28 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r10)
            int r29 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r11)
            float r1 = r14.animationProgress
            float r33 = r49.getDensity()
            androidx.compose.foundation.layout.PaddingValues r3 = r14.paddingValues
            r30 = r1
            r31 = r51
            r34 = r3
            int r15 = androidx.compose.material3.OutlinedTextFieldKt.m2030access$calculateWidthDHJA7U0(r23, r24, r25, r26, r27, r28, r29, r30, r31, r33, r34)
            int r0 = -r0
            r20 = 1
            r21 = 0
            r18 = 0
            r19 = r0
            long r40 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r16, r18, r19, r20, r21)
            r46 = 9
            r47 = 0
            r42 = 0
            r44 = 0
            r45 = 0
            r43 = r15
            long r0 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r40, r42, r43, r44, r45, r46, r47)
            if (r2 == 0) goto L2d4
            androidx.compose.ui.layout.Placeable r0 = r2.mo5175measureBRTryo0(r0)
            r22 = r0
            goto L2d6
        L2d4:
            r22 = 0
        L2d6:
            int r0 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r22)
            int r23 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r4)
            int r24 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r9)
            int r25 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r5)
            int r26 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r7)
            int r27 = r13.getHeight()
            int r28 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r10)
            int r29 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r11)
            int r30 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r22)
            float r1 = r14.animationProgress
            float r34 = r49.getDensity()
            androidx.compose.foundation.layout.PaddingValues r2 = r14.paddingValues
            r31 = r1
            r32 = r51
            r35 = r2
            int r16 = androidx.compose.material3.OutlinedTextFieldKt.m2029access$calculateHeightmKXJcVc(r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r34, r35)
            int r0 = r16 - r0
            int r1 = r50.size()
            r2 = 0
        L313:
            if (r2 >= r1) goto L369
            r6 = r50
            java.lang.Object r3 = r6.get(r2)
            androidx.compose.ui.layout.Measurable r3 = (androidx.compose.ui.layout.Measurable) r3
            java.lang.Object r8 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r3)
            java.lang.String r12 = "Container"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r12)
            if (r8 == 0) goto L366
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r15 == r1) goto L330
            r2 = r15
            goto L331
        L330:
            r2 = 0
        L331:
            if (r0 == r1) goto L335
            r1 = r0
            goto L336
        L335:
            r1 = 0
        L336:
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r2, r15, r1, r0)
            androidx.compose.ui.layout.Placeable r12 = r3.mo5175measureBRTryo0(r0)
            androidx.compose.material3.OutlinedTextFieldMeasurePolicy$measure$1 r17 = new androidx.compose.material3.OutlinedTextFieldMeasurePolicy$measure$1
            r0 = r17
            r1 = r16
            r2 = r15
            r3 = r4
            r4 = r9
            r6 = r7
            r7 = r13
            r8 = r10
            r9 = r11
            r10 = r12
            r11 = r22
            r12 = r48
            r13 = r49
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r4 = r17
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r49
            r1 = r15
            r2 = r16
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r0
        L366:
            int r2 = r2 + 1
            goto L313
        L369:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r13 = r39
            r0.<init>(r13)
            throw r0
        L371:
            r6 = r0
            int r13 = r18 + 1
            r6 = r19
            goto L206
        L378:
            r13 = r15
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>(r13)
            throw r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.material3.OutlinedTextFieldMeasurePolicy$minIntrinsicHeight$1 r0 = androidx.compose.material3.OutlinedTextFieldMeasurePolicy$minIntrinsicHeight$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.intrinsicHeight(r2, r3, r4, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.material3.OutlinedTextFieldMeasurePolicy$minIntrinsicWidth$1 r0 = androidx.compose.material3.OutlinedTextFieldMeasurePolicy$minIntrinsicWidth$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.intrinsicWidth(r2, r3, r4, r0)
            return r2
    }
}
