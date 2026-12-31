package androidx.compose.material3;
/* compiled from: TextField.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ8\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\n2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010H\u0002J<\u0010\u0011\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\n2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010H\u0002J\"\u0010\u0014\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\"\u0010\u0015\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016J,\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00190\f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u001e\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\"\u0010\u001f\u001a\u00020\n*\u00020\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Landroidx/compose/material3/TextFieldMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "singleLine", "", "animationProgress", "", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(ZFLandroidx/compose/foundation/layout/PaddingValues;)V", "intrinsicWidth", "", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "intrinsicMeasurer", "Lkotlin/Function2;", "intrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "width", "maxIntrinsicHeight", "maxIntrinsicWidth", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private final float animationProgress;
    private final androidx.compose.foundation.layout.PaddingValues paddingValues;
    private final boolean singleLine;

    public TextFieldMeasurePolicy(boolean r1, float r2, androidx.compose.foundation.layout.PaddingValues r3) {
            r0 = this;
            r0.<init>()
            r0.singleLine = r1
            r0.animationProgress = r2
            r0.paddingValues = r3
            return
    }

    public static final /* synthetic */ float access$getAnimationProgress$p(androidx.compose.material3.TextFieldMeasurePolicy r0) {
            float r0 = r0.animationProgress
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.PaddingValues access$getPaddingValues$p(androidx.compose.material3.TextFieldMeasurePolicy r0) {
            androidx.compose.foundation.layout.PaddingValues r0 = r0.paddingValues
            return r0
    }

    public static final /* synthetic */ boolean access$getSingleLine$p(androidx.compose.material3.TextFieldMeasurePolicy r0) {
            boolean r0 = r0.singleLine
            return r0
    }

    private final int intrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r21, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r22, int r23, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r24) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r24
            int r3 = r22.size()
            r5 = 0
        Lb:
            if (r5 >= r3) goto L24
            java.lang.Object r7 = r1.get(r5)
            r8 = r7
            androidx.compose.ui.layout.IntrinsicMeasurable r8 = (androidx.compose.ui.layout.IntrinsicMeasurable) r8
            java.lang.Object r8 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r8)
            java.lang.String r9 = "Leading"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 == 0) goto L21
            goto L25
        L21:
            int r5 = r5 + 1
            goto Lb
        L24:
            r7 = 0
        L25:
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r7 == 0) goto L46
            int r5 = r7.maxIntrinsicWidth(r3)
            r8 = r23
            int r5 = androidx.compose.material3.TextFieldKt.access$substractConstraintSafely(r8, r5)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r23)
            java.lang.Object r7 = r2.invoke(r7, r9)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r9 = r7
            goto L4a
        L46:
            r8 = r23
            r5 = r8
            r9 = 0
        L4a:
            int r7 = r22.size()
            r10 = 0
        L4f:
            if (r10 >= r7) goto L68
            java.lang.Object r11 = r1.get(r10)
            r12 = r11
            androidx.compose.ui.layout.IntrinsicMeasurable r12 = (androidx.compose.ui.layout.IntrinsicMeasurable) r12
            java.lang.Object r12 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r12)
            java.lang.String r13 = "Trailing"
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 == 0) goto L65
            goto L69
        L65:
            int r10 = r10 + 1
            goto L4f
        L68:
            r11 = 0
        L69:
            androidx.compose.ui.layout.IntrinsicMeasurable r11 = (androidx.compose.ui.layout.IntrinsicMeasurable) r11
            if (r11 == 0) goto L85
            int r7 = r11.maxIntrinsicWidth(r3)
            int r5 = androidx.compose.material3.TextFieldKt.access$substractConstraintSafely(r5, r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r23)
            java.lang.Object r7 = r2.invoke(r11, r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r10 = r7
            goto L86
        L85:
            r10 = 0
        L86:
            int r7 = r22.size()
            r11 = 0
        L8b:
            if (r11 >= r7) goto La4
            java.lang.Object r12 = r1.get(r11)
            r13 = r12
            androidx.compose.ui.layout.IntrinsicMeasurable r13 = (androidx.compose.ui.layout.IntrinsicMeasurable) r13
            java.lang.Object r13 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r13)
            java.lang.String r14 = "Label"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto La1
            goto La5
        La1:
            int r11 = r11 + 1
            goto L8b
        La4:
            r12 = 0
        La5:
            androidx.compose.ui.layout.IntrinsicMeasurable r12 = (androidx.compose.ui.layout.IntrinsicMeasurable) r12
            if (r12 == 0) goto Lb9
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object r7 = r2.invoke(r12, r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r11 = r7
            goto Lba
        Lb9:
            r11 = 0
        Lba:
            int r7 = r22.size()
            r12 = 0
        Lbf:
            if (r12 >= r7) goto Ld8
            java.lang.Object r13 = r1.get(r12)
            r14 = r13
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            java.lang.Object r14 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r14)
            java.lang.String r15 = "Prefix"
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 == 0) goto Ld5
            goto Ld9
        Ld5:
            int r12 = r12 + 1
            goto Lbf
        Ld8:
            r13 = 0
        Ld9:
            androidx.compose.ui.layout.IntrinsicMeasurable r13 = (androidx.compose.ui.layout.IntrinsicMeasurable) r13
            if (r13 == 0) goto Lf5
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Object r7 = r2.invoke(r13, r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            int r12 = r13.maxIntrinsicWidth(r3)
            int r5 = androidx.compose.material3.TextFieldKt.access$substractConstraintSafely(r5, r12)
            r12 = r7
            goto Lf6
        Lf5:
            r12 = 0
        Lf6:
            int r7 = r22.size()
            r13 = 0
        Lfb:
            if (r13 >= r7) goto L114
            java.lang.Object r14 = r1.get(r13)
            r15 = r14
            androidx.compose.ui.layout.IntrinsicMeasurable r15 = (androidx.compose.ui.layout.IntrinsicMeasurable) r15
            java.lang.Object r15 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r15)
            java.lang.String r4 = "Suffix"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r4)
            if (r4 == 0) goto L111
            goto L115
        L111:
            int r13 = r13 + 1
            goto Lfb
        L114:
            r14 = 0
        L115:
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            if (r14 == 0) goto L130
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            java.lang.Object r4 = r2.invoke(r14, r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            int r3 = r14.maxIntrinsicWidth(r3)
            int r5 = androidx.compose.material3.TextFieldKt.access$substractConstraintSafely(r5, r3)
            goto L131
        L130:
            r4 = 0
        L131:
            int r3 = r22.size()
            r7 = 0
        L136:
            if (r7 >= r3) goto L1db
            java.lang.Object r13 = r1.get(r7)
            r14 = r13
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            java.lang.Object r14 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r14)
            java.lang.String r15 = "TextField"
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 == 0) goto L1d7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.Object r3 = r2.invoke(r13, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r7 = r3.intValue()
            int r3 = r22.size()
            r13 = 0
        L15e:
            if (r13 >= r3) goto L177
            java.lang.Object r14 = r1.get(r13)
            r15 = r14
            androidx.compose.ui.layout.IntrinsicMeasurable r15 = (androidx.compose.ui.layout.IntrinsicMeasurable) r15
            java.lang.Object r15 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r15)
            java.lang.String r6 = "Hint"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r6)
            if (r6 == 0) goto L174
            goto L178
        L174:
            int r13 = r13 + 1
            goto L15e
        L177:
            r14 = 0
        L178:
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            if (r14 == 0) goto L18c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.Object r3 = r2.invoke(r14, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r13 = r3
            goto L18d
        L18c:
            r13 = 0
        L18d:
            int r3 = r22.size()
            r5 = 0
        L192:
            if (r5 >= r3) goto L1ab
            java.lang.Object r6 = r1.get(r5)
            r14 = r6
            androidx.compose.ui.layout.IntrinsicMeasurable r14 = (androidx.compose.ui.layout.IntrinsicMeasurable) r14
            java.lang.Object r14 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r14)
            java.lang.String r15 = "Supporting"
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 == 0) goto L1a8
            goto L1ac
        L1a8:
            int r5 = r5 + 1
            goto L192
        L1ab:
            r6 = 0
        L1ac:
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            if (r6 == 0) goto L1c0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r23)
            java.lang.Object r1 = r2.invoke(r6, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r14 = r1
            goto L1c1
        L1c0:
            r14 = 0
        L1c1:
            float r15 = r0.animationProgress
            long r16 = androidx.compose.material3.internal.TextFieldImplKt.getZeroConstraints()
            float r18 = r21.getDensity()
            androidx.compose.foundation.layout.PaddingValues r1 = r0.paddingValues
            r8 = r11
            r11 = r12
            r12 = r4
            r19 = r1
            int r1 = androidx.compose.material3.TextFieldKt.m2368access$calculateHeightmKXJcVc(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19)
            return r1
        L1d7:
            int r7 = r7 + 1
            goto L136
        L1db:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r2 = "Collection contains no element matching the predicate."
            r1.<init>(r2)
            throw r1
    }

    private final int intrinsicWidth(java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r16, int r17, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.IntrinsicMeasurable, ? super java.lang.Integer, java.lang.Integer> r18) {
            r15 = this;
            r0 = r16
            r1 = r18
            int r2 = r16.size()
            r3 = 0
            r4 = r3
        La:
            if (r4 >= r2) goto L170
            java.lang.Object r5 = r0.get(r4)
            r6 = r5
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            java.lang.Object r6 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r6)
            java.lang.String r7 = "TextField"
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r6 == 0) goto L16c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            java.lang.Object r2 = r1.invoke(r5, r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r8 = r2.intValue()
            int r2 = r16.size()
            r4 = r3
        L32:
            r5 = 0
            if (r4 >= r2) goto L4c
            java.lang.Object r6 = r0.get(r4)
            r7 = r6
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            java.lang.Object r7 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r7)
            java.lang.String r9 = "Label"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r9)
            if (r7 == 0) goto L49
            goto L4d
        L49:
            int r4 = r4 + 1
            goto L32
        L4c:
            r6 = r5
        L4d:
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            if (r6 == 0) goto L61
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            java.lang.Object r2 = r1.invoke(r6, r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r9 = r2
            goto L62
        L61:
            r9 = r3
        L62:
            int r2 = r16.size()
            r4 = r3
        L67:
            if (r4 >= r2) goto L80
            java.lang.Object r6 = r0.get(r4)
            r7 = r6
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            java.lang.Object r7 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r7)
            java.lang.String r10 = "Trailing"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r10)
            if (r7 == 0) goto L7d
            goto L81
        L7d:
            int r4 = r4 + 1
            goto L67
        L80:
            r6 = r5
        L81:
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            if (r6 == 0) goto L94
            java.lang.Integer r2 = java.lang.Integer.valueOf(r17)
            java.lang.Object r2 = r1.invoke(r6, r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            goto L95
        L94:
            r2 = r3
        L95:
            int r4 = r16.size()
            r6 = r3
        L9a:
            if (r6 >= r4) goto Lb3
            java.lang.Object r7 = r0.get(r6)
            r10 = r7
            androidx.compose.ui.layout.IntrinsicMeasurable r10 = (androidx.compose.ui.layout.IntrinsicMeasurable) r10
            java.lang.Object r10 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r10)
            java.lang.String r11 = "Prefix"
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            if (r10 == 0) goto Lb0
            goto Lb4
        Lb0:
            int r6 = r6 + 1
            goto L9a
        Lb3:
            r7 = r5
        Lb4:
            androidx.compose.ui.layout.IntrinsicMeasurable r7 = (androidx.compose.ui.layout.IntrinsicMeasurable) r7
            if (r7 == 0) goto Lc8
            java.lang.Integer r4 = java.lang.Integer.valueOf(r17)
            java.lang.Object r4 = r1.invoke(r7, r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r6 = r4
            goto Lc9
        Lc8:
            r6 = r3
        Lc9:
            int r4 = r16.size()
            r7 = r3
        Lce:
            if (r7 >= r4) goto Le7
            java.lang.Object r10 = r0.get(r7)
            r11 = r10
            androidx.compose.ui.layout.IntrinsicMeasurable r11 = (androidx.compose.ui.layout.IntrinsicMeasurable) r11
            java.lang.Object r11 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r11)
            java.lang.String r12 = "Suffix"
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r12)
            if (r11 == 0) goto Le4
            goto Le8
        Le4:
            int r7 = r7 + 1
            goto Lce
        Le7:
            r10 = r5
        Le8:
            androidx.compose.ui.layout.IntrinsicMeasurable r10 = (androidx.compose.ui.layout.IntrinsicMeasurable) r10
            if (r10 == 0) goto Lfc
            java.lang.Integer r4 = java.lang.Integer.valueOf(r17)
            java.lang.Object r4 = r1.invoke(r10, r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r7 = r4
            goto Lfd
        Lfc:
            r7 = r3
        Lfd:
            int r4 = r16.size()
            r10 = r3
        L102:
            if (r10 >= r4) goto L11b
            java.lang.Object r11 = r0.get(r10)
            r12 = r11
            androidx.compose.ui.layout.IntrinsicMeasurable r12 = (androidx.compose.ui.layout.IntrinsicMeasurable) r12
            java.lang.Object r12 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r12)
            java.lang.String r13 = "Leading"
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 == 0) goto L118
            goto L11c
        L118:
            int r10 = r10 + 1
            goto L102
        L11b:
            r11 = r5
        L11c:
            androidx.compose.ui.layout.IntrinsicMeasurable r11 = (androidx.compose.ui.layout.IntrinsicMeasurable) r11
            if (r11 == 0) goto L12f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r17)
            java.lang.Object r4 = r1.invoke(r11, r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            goto L130
        L12f:
            r4 = r3
        L130:
            int r10 = r16.size()
            r11 = r3
        L135:
            if (r11 >= r10) goto L14f
            java.lang.Object r12 = r0.get(r11)
            r13 = r12
            androidx.compose.ui.layout.IntrinsicMeasurable r13 = (androidx.compose.ui.layout.IntrinsicMeasurable) r13
            java.lang.Object r13 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r13)
            java.lang.String r14 = "Hint"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto L14c
            r5 = r12
            goto L14f
        L14c:
            int r11 = r11 + 1
            goto L135
        L14f:
            androidx.compose.ui.layout.IntrinsicMeasurable r5 = (androidx.compose.ui.layout.IntrinsicMeasurable) r5
            if (r5 == 0) goto L161
            java.lang.Integer r0 = java.lang.Integer.valueOf(r17)
            java.lang.Object r0 = r1.invoke(r5, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
        L161:
            r10 = r3
            long r11 = androidx.compose.material3.internal.TextFieldImplKt.getZeroConstraints()
            r5 = r2
            int r0 = androidx.compose.material3.TextFieldKt.m2369access$calculateWidthyeHjK3Y(r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
        L16c:
            int r4 = r4 + 1
            goto La
        L170:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Collection contains no element matching the predicate."
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicHeight$1 r0 = androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicHeight$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.intrinsicHeight(r2, r3, r4, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
            r0 = this;
            androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicWidth$1 r1 = androidx.compose.material3.TextFieldMeasurePolicy$maxIntrinsicWidth$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r1 = r0.intrinsicWidth(r2, r3, r1)
            return r1
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r41, java.util.List<? extends androidx.compose.ui.layout.Measurable> r42, long r43) {
            r40 = this;
            r15 = r40
            r14 = r41
            r0 = r42
            androidx.compose.foundation.layout.PaddingValues r1 = r15.paddingValues
            float r1 = r1.mo634calculateTopPaddingD9Ej5fM()
            int r13 = r14.mo367roundToPx0680j_4(r1)
            androidx.compose.foundation.layout.PaddingValues r1 = r15.paddingValues
            float r1 = r1.mo631calculateBottomPaddingD9Ej5fM()
            int r1 = r14.mo367roundToPx0680j_4(r1)
            r8 = 10
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r2 = r43
            long r2 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r2, r4, r5, r6, r7, r8, r9)
            int r4 = r42.size()
            r6 = r5
        L2c:
            if (r6 >= r4) goto L45
            java.lang.Object r8 = r0.get(r6)
            r9 = r8
            androidx.compose.ui.layout.Measurable r9 = (androidx.compose.ui.layout.Measurable) r9
            java.lang.Object r9 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r9)
            java.lang.String r10 = "Leading"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            if (r9 == 0) goto L42
            goto L46
        L42:
            int r6 = r6 + 1
            goto L2c
        L45:
            r8 = 0
        L46:
            androidx.compose.ui.layout.Measurable r8 = (androidx.compose.ui.layout.Measurable) r8
            if (r8 == 0) goto L50
            androidx.compose.ui.layout.Placeable r4 = r8.mo5175measureBRTryo0(r2)
            r6 = r4
            goto L51
        L50:
            r6 = 0
        L51:
            int r4 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r6)
            int r8 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r6)
            int r8 = java.lang.Math.max(r5, r8)
            int r9 = r42.size()
            r10 = r5
        L62:
            if (r10 >= r9) goto L7c
            java.lang.Object r11 = r0.get(r10)
            r12 = r11
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            java.lang.Object r12 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r12)
            java.lang.String r5 = "Trailing"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r5)
            if (r5 == 0) goto L78
            goto L7d
        L78:
            int r10 = r10 + 1
            r5 = 0
            goto L62
        L7c:
            r11 = 0
        L7d:
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            if (r11 == 0) goto L96
            int r5 = -r4
            r20 = 2
            r21 = 0
            r19 = 0
            r16 = r2
            r18 = r5
            long r9 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r16, r18, r19, r20, r21)
            androidx.compose.ui.layout.Placeable r5 = r11.mo5175measureBRTryo0(r9)
            r9 = r5
            goto L97
        L96:
            r9 = 0
        L97:
            int r5 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r9)
            int r4 = r4 + r5
            int r5 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r9)
            int r5 = java.lang.Math.max(r8, r5)
            int r8 = r42.size()
            r10 = 0
        La9:
            if (r10 >= r8) goto Lc2
            java.lang.Object r11 = r0.get(r10)
            r12 = r11
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            java.lang.Object r12 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r12)
            java.lang.String r7 = "Prefix"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r7)
            if (r7 == 0) goto Lbf
            goto Lc3
        Lbf:
            int r10 = r10 + 1
            goto La9
        Lc2:
            r11 = 0
        Lc3:
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            if (r11 == 0) goto Ldc
            int r7 = -r4
            r20 = 2
            r21 = 0
            r19 = 0
            r16 = r2
            r18 = r7
            long r7 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r16, r18, r19, r20, r21)
            androidx.compose.ui.layout.Placeable r7 = r11.mo5175measureBRTryo0(r7)
            r8 = r7
            goto Ldd
        Ldc:
            r8 = 0
        Ldd:
            int r7 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r8)
            int r4 = r4 + r7
            int r7 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r8)
            int r5 = java.lang.Math.max(r5, r7)
            int r7 = r42.size()
            r10 = 0
        Lef:
            if (r10 >= r7) goto L10c
            java.lang.Object r11 = r0.get(r10)
            r12 = r11
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            java.lang.Object r12 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r12)
            r16 = r7
            java.lang.String r7 = "Suffix"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r7)
            if (r7 == 0) goto L107
            goto L10d
        L107:
            int r10 = r10 + 1
            r7 = r16
            goto Lef
        L10c:
            r11 = 0
        L10d:
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            if (r11 == 0) goto L126
            int r7 = -r4
            r20 = 2
            r21 = 0
            r19 = 0
            r16 = r2
            r18 = r7
            long r14 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r16, r18, r19, r20, r21)
            androidx.compose.ui.layout.Placeable r7 = r11.mo5175measureBRTryo0(r14)
            r10 = r7
            goto L127
        L126:
            r10 = 0
        L127:
            int r7 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r10)
            int r4 = r4 + r7
            int r7 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r10)
            int r5 = java.lang.Math.max(r5, r7)
            int r7 = -r1
            int r4 = -r4
            long r11 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r2, r4, r7)
            int r7 = r42.size()
            r14 = 0
        L13f:
            if (r14 >= r7) goto L161
            java.lang.Object r15 = r0.get(r14)
            r16 = r15
            androidx.compose.ui.layout.Measurable r16 = (androidx.compose.ui.layout.Measurable) r16
            r17 = r7
            java.lang.Object r7 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r16)
            r16 = r15
            java.lang.String r15 = "Label"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r15)
            if (r7 == 0) goto L15c
            r15 = r16
            goto L162
        L15c:
            int r14 = r14 + 1
            r7 = r17
            goto L13f
        L161:
            r15 = 0
        L162:
            androidx.compose.ui.layout.Measurable r15 = (androidx.compose.ui.layout.Measurable) r15
            if (r15 == 0) goto L16b
            androidx.compose.ui.layout.Placeable r7 = r15.mo5175measureBRTryo0(r11)
            goto L16c
        L16b:
            r7 = 0
        L16c:
            int r11 = r42.size()
            r12 = 0
        L171:
            if (r12 >= r11) goto L18e
            java.lang.Object r14 = r0.get(r12)
            r15 = r14
            androidx.compose.ui.layout.Measurable r15 = (androidx.compose.ui.layout.Measurable) r15
            java.lang.Object r15 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r15)
            r16 = r11
            java.lang.String r11 = "Supporting"
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r11)
            if (r11 == 0) goto L189
            goto L18f
        L189:
            int r12 = r12 + 1
            r11 = r16
            goto L171
        L18e:
            r14 = 0
        L18f:
            androidx.compose.ui.layout.Measurable r14 = (androidx.compose.ui.layout.Measurable) r14
            if (r14 == 0) goto L19c
            int r11 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r43)
            int r11 = r14.minIntrinsicHeight(r11)
            goto L19d
        L19c:
            r11 = 0
        L19d:
            int r12 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r7)
            int r12 = r12 + r13
            r29 = 11
            r30 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r23 = r43
            r15 = r13
            r31 = r14
            long r13 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r23, r25, r26, r27, r28, r29, r30)
            r23 = r15
            int r15 = -r12
            int r15 = r15 - r1
            int r15 = r15 - r11
            long r13 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r13, r4, r15)
            int r4 = r42.size()
            r11 = 0
        L1c5:
            java.lang.String r15 = "Collection contains no element matching the predicate."
            if (r11 >= r4) goto L336
            java.lang.Object r16 = r0.get(r11)
            r17 = r4
            r4 = r16
            androidx.compose.ui.layout.Measurable r4 = (androidx.compose.ui.layout.Measurable) r4
            r16 = r11
            java.lang.Object r11 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r4)
            r24 = r15
            java.lang.String r15 = "TextField"
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r15)
            if (r11 == 0) goto L32c
            androidx.compose.ui.layout.Placeable r4 = r4.mo5175measureBRTryo0(r13)
            r38 = 14
            r39 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r32 = r13
            long r13 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r32, r34, r35, r36, r37, r38, r39)
            int r11 = r42.size()
            r15 = 0
        L1fe:
            if (r15 >= r11) goto L21e
            java.lang.Object r16 = r0.get(r15)
            r17 = r16
            androidx.compose.ui.layout.Measurable r17 = (androidx.compose.ui.layout.Measurable) r17
            r18 = r11
            java.lang.Object r11 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r17)
            java.lang.String r0 = "Hint"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r0 == 0) goto L217
            goto L220
        L217:
            int r15 = r15 + 1
            r0 = r42
            r11 = r18
            goto L1fe
        L21e:
            r16 = 0
        L220:
            r0 = r16
            androidx.compose.ui.layout.Measurable r0 = (androidx.compose.ui.layout.Measurable) r0
            if (r0 == 0) goto L22c
            androidx.compose.ui.layout.Placeable r0 = r0.mo5175measureBRTryo0(r13)
            r11 = r0
            goto L22d
        L22c:
            r11 = 0
        L22d:
            int r0 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r4)
            int r13 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r11)
            int r0 = java.lang.Math.max(r0, r13)
            int r0 = r0 + r12
            int r0 = r0 + r1
            int r0 = java.lang.Math.max(r5, r0)
            int r12 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r6)
            int r13 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r9)
            int r14 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r8)
            int r15 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r10)
            int r16 = r4.getWidth()
            int r17 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r7)
            int r18 = androidx.compose.material3.internal.TextFieldImplKt.widthOrZero(r11)
            r19 = r43
            int r15 = androidx.compose.material3.TextFieldKt.m2369access$calculateWidthyeHjK3Y(r12, r13, r14, r15, r16, r17, r18, r19)
            int r0 = -r0
            r20 = 1
            r21 = 0
            r18 = 0
            r16 = r2
            r19 = r0
            long r32 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r16, r18, r19, r20, r21)
            r38 = 9
            r39 = 0
            r34 = 0
            r36 = 0
            r37 = 0
            r35 = r15
            long r0 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r32, r34, r35, r36, r37, r38, r39)
            if (r31 == 0) goto L28b
            r2 = r31
            androidx.compose.ui.layout.Placeable r0 = r2.mo5175measureBRTryo0(r0)
            r22 = r0
            goto L28d
        L28b:
            r22 = 0
        L28d:
            int r0 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r22)
            int r25 = r4.getHeight()
            int r26 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r7)
            int r27 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r6)
            int r28 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r9)
            int r29 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r8)
            int r30 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r10)
            int r31 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r11)
            int r32 = androidx.compose.material3.internal.TextFieldImplKt.heightOrZero(r22)
            r14 = r40
            float r1 = r14.animationProgress
            float r36 = r41.getDensity()
            androidx.compose.foundation.layout.PaddingValues r2 = r14.paddingValues
            r33 = r1
            r34 = r43
            r37 = r2
            int r16 = androidx.compose.material3.TextFieldKt.m2368access$calculateHeightmKXJcVc(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r36, r37)
            int r0 = r16 - r0
            int r1 = r42.size()
            r2 = 0
        L2cc:
            if (r2 >= r1) goto L324
            r3 = r42
            java.lang.Object r5 = r3.get(r2)
            androidx.compose.ui.layout.Measurable r5 = (androidx.compose.ui.layout.Measurable) r5
            java.lang.Object r12 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r5)
            java.lang.String r13 = "Container"
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 == 0) goto L31f
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r15 == r1) goto L2e9
            r2 = r15
            goto L2ea
        L2e9:
            r2 = 0
        L2ea:
            if (r0 == r1) goto L2ee
            r1 = r0
            goto L2ef
        L2ee:
            r1 = 0
        L2ef:
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r2, r15, r1, r0)
            androidx.compose.ui.layout.Placeable r12 = r5.mo5175measureBRTryo0(r0)
            androidx.compose.material3.TextFieldMeasurePolicy$measure$1 r17 = new androidx.compose.material3.TextFieldMeasurePolicy$measure$1
            r0 = r17
            r1 = r7
            r2 = r15
            r3 = r16
            r5 = r11
            r7 = r9
            r9 = r10
            r10 = r12
            r11 = r22
            r12 = r40
            r13 = r23
            r14 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r4 = r17
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r41
            r1 = r15
            r2 = r16
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r0
        L31f:
            int r2 = r2 + 1
            r14 = r40
            goto L2cc
        L324:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r4 = r24
            r0.<init>(r4)
            throw r0
        L32c:
            r0 = r31
            int r11 = r16 + 1
            r4 = r17
            r0 = r42
            goto L1c5
        L336:
            r4 = r15
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>(r4)
            throw r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicHeight$1 r0 = androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicHeight$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r2 = r1.intrinsicHeight(r2, r3, r4, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
            r0 = this;
            androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicWidth$1 r1 = androidx.compose.material3.TextFieldMeasurePolicy$minIntrinsicWidth$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r1 = r0.intrinsicWidth(r2, r3, r1)
            return r1
    }
}
