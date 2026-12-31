package androidx.compose.foundation.layout;
/* compiled from: Box.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0003HÂ\u0003J\t\u0010\b\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J,\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/layout/BoxMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "alignment", "Landroidx/compose/ui/Alignment;", "propagateMinConstraints", "", "(Landroidx/compose/ui/Alignment;Z)V", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BoxMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private final androidx.compose.ui.Alignment alignment;
    private final boolean propagateMinConstraints;

    public BoxMeasurePolicy(androidx.compose.ui.Alignment r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.alignment = r1
            r0.propagateMinConstraints = r2
            return
    }

    public static final /* synthetic */ androidx.compose.ui.Alignment access$getAlignment$p(androidx.compose.foundation.layout.BoxMeasurePolicy r0) {
            androidx.compose.ui.Alignment r0 = r0.alignment
            return r0
    }

    private final androidx.compose.ui.Alignment component1() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    private final boolean component2() {
            r1 = this;
            boolean r0 = r1.propagateMinConstraints
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.layout.BoxMeasurePolicy copy$default(androidx.compose.foundation.layout.BoxMeasurePolicy r0, androidx.compose.ui.Alignment r1, boolean r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            androidx.compose.ui.Alignment r1 = r0.alignment
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            boolean r2 = r0.propagateMinConstraints
        Lc:
            androidx.compose.foundation.layout.BoxMeasurePolicy r0 = r0.copy(r1, r2)
            return r0
    }

    public final androidx.compose.foundation.layout.BoxMeasurePolicy copy(androidx.compose.ui.Alignment r2, boolean r3) {
            r1 = this;
            androidx.compose.foundation.layout.BoxMeasurePolicy r0 = new androidx.compose.foundation.layout.BoxMeasurePolicy
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.BoxMeasurePolicy
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.BoxMeasurePolicy r5 = (androidx.compose.foundation.layout.BoxMeasurePolicy) r5
            androidx.compose.ui.Alignment r1 = r4.alignment
            androidx.compose.ui.Alignment r3 = r5.alignment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.propagateMinConstraints
            boolean r5 = r5.propagateMinConstraints
            if (r1 == r5) goto L1e
            return r2
        L1e:
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.Alignment r0 = r2.alignment
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.propagateMinConstraints
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r18, java.util.List<? extends androidx.compose.ui.layout.Measurable> r19, long r20) {
            r17 = this;
            r2 = r19
            boolean r0 = r19.isEmpty()
            if (r0 == 0) goto L1f
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r20)
            int r3 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r20)
            androidx.compose.foundation.layout.BoxMeasurePolicy$measure$1 r0 = androidx.compose.foundation.layout.BoxMeasurePolicy$measure$1.INSTANCE
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r7 = 0
            r4 = 0
            r1 = r18
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            return r0
        L1f:
            r8 = r17
            boolean r0 = r8.propagateMinConstraints
            if (r0 == 0) goto L28
            r0 = r20
            goto L36
        L28:
            r15 = 10
            r16 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r9 = r20
            long r0 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r9, r11, r12, r13, r14, r15, r16)
        L36:
            int r3 = r19.size()
            r4 = 1
            r5 = 0
            if (r3 != r4) goto L9e
            java.lang.Object r2 = r2.get(r5)
            r3 = r2
            androidx.compose.ui.layout.Measurable r3 = (androidx.compose.ui.layout.Measurable) r3
            boolean r2 = androidx.compose.foundation.layout.BoxKt.access$getMatchesParentSize(r3)
            if (r2 != 0) goto L68
            androidx.compose.ui.layout.Placeable r0 = r3.mo5175measureBRTryo0(r0)
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r20)
            int r2 = r0.getWidth()
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r20)
            int r4 = r0.getHeight()
            int r2 = java.lang.Math.max(r2, r4)
            goto L82
        L68:
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r20)
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r20)
            androidx.compose.ui.unit.Constraints$Companion r0 = androidx.compose.ui.unit.Constraints.Companion
            int r4 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r20)
            int r5 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r20)
            long r4 = r0.m6262fixedJhjzzOo(r4, r5)
            androidx.compose.ui.layout.Placeable r0 = r3.mo5175measureBRTryo0(r4)
        L82:
            r10 = r1
            r11 = r2
            r2 = r0
            androidx.compose.foundation.layout.BoxMeasurePolicy$measure$2 r0 = new androidx.compose.foundation.layout.BoxMeasurePolicy$measure$2
            r1 = r0
            r4 = r18
            r5 = r10
            r6 = r11
            r7 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r13 = r0
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r14 = 4
            r15 = 0
            r12 = 0
            r9 = r18
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r9, r10, r11, r12, r13, r14, r15)
            return r0
        L9e:
            int r3 = r19.size()
            androidx.compose.ui.layout.Placeable[] r3 = new androidx.compose.ui.layout.Placeable[r3]
            kotlin.jvm.internal.Ref$IntRef r6 = new kotlin.jvm.internal.Ref$IntRef
            r6.<init>()
            int r7 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r20)
            r6.element = r7
            kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
            r7.<init>()
            int r9 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r20)
            r7.element = r9
            int r9 = r19.size()
            r10 = r5
            r11 = r10
        Lc0:
            if (r10 >= r9) goto Lf1
            java.lang.Object r12 = r2.get(r10)
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            boolean r13 = androidx.compose.foundation.layout.BoxKt.access$getMatchesParentSize(r12)
            if (r13 != 0) goto Led
            androidx.compose.ui.layout.Placeable r12 = r12.mo5175measureBRTryo0(r0)
            r3[r10] = r12
            int r13 = r6.element
            int r14 = r12.getWidth()
            int r13 = java.lang.Math.max(r13, r14)
            r6.element = r13
            int r13 = r7.element
            int r12 = r12.getHeight()
            int r12 = java.lang.Math.max(r13, r12)
            r7.element = r12
            goto Lee
        Led:
            r11 = r4
        Lee:
            int r10 = r10 + 1
            goto Lc0
        Lf1:
            if (r11 == 0) goto L129
            int r0 = r6.element
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r0 == r1) goto Lfd
            int r0 = r6.element
            goto Lfe
        Lfd:
            r0 = r5
        Lfe:
            int r4 = r7.element
            if (r4 == r1) goto L105
            int r1 = r7.element
            goto L106
        L105:
            r1 = r5
        L106:
            int r4 = r6.element
            int r9 = r7.element
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r0, r4, r1, r9)
            int r4 = r19.size()
        L112:
            if (r5 >= r4) goto L129
            java.lang.Object r9 = r2.get(r5)
            androidx.compose.ui.layout.Measurable r9 = (androidx.compose.ui.layout.Measurable) r9
            boolean r10 = androidx.compose.foundation.layout.BoxKt.access$getMatchesParentSize(r9)
            if (r10 == 0) goto L126
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r0)
            r3[r5] = r9
        L126:
            int r5 = r5 + 1
            goto L112
        L129:
            int r10 = r6.element
            int r11 = r7.element
            androidx.compose.foundation.layout.BoxMeasurePolicy$measure$5 r9 = new androidx.compose.foundation.layout.BoxMeasurePolicy$measure$5
            r0 = r9
            r1 = r3
            r2 = r19
            r3 = r18
            r4 = r6
            r5 = r7
            r6 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r13 = r9
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r14 = 4
            r15 = 0
            r12 = 0
            r9 = r18
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r9, r10, r11, r12, r13, r14, r15)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BoxMeasurePolicy(alignment="
            r0.<init>(r1)
            androidx.compose.ui.Alignment r1 = r2.alignment
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", propagateMinConstraints="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.propagateMinConstraints
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
