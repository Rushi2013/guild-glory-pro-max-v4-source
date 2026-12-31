package androidx.compose.material3;
/* compiled from: SegmentedButton.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J2\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/SegmentedButtonContentMeasurePolicy;", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "animatable", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "getAnimatable", "()Landroidx/compose/animation/core/Animatable;", "setAnimatable", "(Landroidx/compose/animation/core/Animatable;)V", "initialOffset", "Ljava/lang/Integer;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SegmentedButtonContentMeasurePolicy implements androidx.compose.ui.layout.MultiContentMeasurePolicy {
    public static final int $stable = 0;
    private androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> animatable;
    private java.lang.Integer initialOffset;
    private final kotlinx.coroutines.CoroutineScope scope;

    static {
            return
    }

    public SegmentedButtonContentMeasurePolicy(kotlinx.coroutines.CoroutineScope r1) {
            r0 = this;
            r0.<init>()
            r0.scope = r1
            return
    }

    public final androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> getAnimatable() {
            r1 = this;
            androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> r0 = r1.animatable
            return r0
    }

    public final kotlinx.coroutines.CoroutineScope getScope() {
            r1 = this;
            kotlinx.coroutines.CoroutineScope r0 = r1.scope
            return r0
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo629measure3p2s80s(androidx.compose.ui.layout.MeasureScope r21, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.Measurable>> r22, long r23) {
            r20 = this;
            r7 = r20
            r8 = r21
            r0 = r22
            r1 = r23
            r3 = 0
            java.lang.Object r4 = r0.get(r3)
            java.util.List r4 = (java.util.List) r4
            r5 = 1
            java.lang.Object r0 = r0.get(r5)
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r6 = new java.util.ArrayList
            int r9 = r4.size()
            r6.<init>(r9)
            int r9 = r4.size()
            r10 = r3
        L24:
            if (r10 >= r9) goto L39
            java.lang.Object r11 = r4.get(r10)
            r12 = r6
            java.util.Collection r12 = (java.util.Collection) r12
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            androidx.compose.ui.layout.Placeable r11 = r11.mo5175measureBRTryo0(r1)
            r12.add(r11)
            int r10 = r10 + 1
            goto L24
        L39:
            r4 = r6
            java.util.List r4 = (java.util.List) r4
            boolean r6 = r4.isEmpty()
            r9 = 0
            if (r6 == 0) goto L45
            r6 = r9
            goto L6b
        L45:
            java.lang.Object r6 = r4.get(r3)
            r10 = r6
            androidx.compose.ui.layout.Placeable r10 = (androidx.compose.ui.layout.Placeable) r10
            int r10 = r10.getWidth()
            int r11 = kotlin.collections.CollectionsKt.getLastIndex(r4)
            if (r5 > r11) goto L6b
            r12 = r5
        L57:
            java.lang.Object r13 = r4.get(r12)
            r14 = r13
            androidx.compose.ui.layout.Placeable r14 = (androidx.compose.ui.layout.Placeable) r14
            int r14 = r14.getWidth()
            if (r10 >= r14) goto L66
            r6 = r13
            r10 = r14
        L66:
            if (r12 == r11) goto L6b
            int r12 = r12 + 1
            goto L57
        L6b:
            androidx.compose.ui.layout.Placeable r6 = (androidx.compose.ui.layout.Placeable) r6
            if (r6 == 0) goto L74
            int r6 = r6.getWidth()
            goto L75
        L74:
            r6 = r3
        L75:
            java.util.ArrayList r10 = new java.util.ArrayList
            int r11 = r0.size()
            r10.<init>(r11)
            int r11 = r0.size()
            r12 = r3
        L83:
            if (r12 >= r11) goto L98
            java.lang.Object r13 = r0.get(r12)
            r14 = r10
            java.util.Collection r14 = (java.util.Collection) r14
            androidx.compose.ui.layout.Measurable r13 = (androidx.compose.ui.layout.Measurable) r13
            androidx.compose.ui.layout.Placeable r13 = r13.mo5175measureBRTryo0(r1)
            r14.add(r13)
            int r12 = r12 + 1
            goto L83
        L98:
            java.util.List r10 = (java.util.List) r10
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto La2
            r0 = r9
            goto Lc8
        La2:
            java.lang.Object r0 = r10.get(r3)
            r1 = r0
            androidx.compose.ui.layout.Placeable r1 = (androidx.compose.ui.layout.Placeable) r1
            int r1 = r1.getWidth()
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r10)
            if (r5 > r2) goto Lc8
            r11 = r5
        Lb4:
            java.lang.Object r12 = r10.get(r11)
            r13 = r12
            androidx.compose.ui.layout.Placeable r13 = (androidx.compose.ui.layout.Placeable) r13
            int r13 = r13.getWidth()
            if (r1 >= r13) goto Lc3
            r0 = r12
            r1 = r13
        Lc3:
            if (r11 == r2) goto Lc8
            int r11 = r11 + 1
            goto Lb4
        Lc8:
            androidx.compose.ui.layout.Placeable r0 = (androidx.compose.ui.layout.Placeable) r0
            if (r0 == 0) goto Ld5
            int r0 = r0.getWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto Ld6
        Ld5:
            r0 = r9
        Ld6:
            boolean r1 = r10.isEmpty()
            if (r1 == 0) goto Lde
            r1 = r9
            goto L103
        Lde:
            java.lang.Object r1 = r10.get(r3)
            r2 = r1
            androidx.compose.ui.layout.Placeable r2 = (androidx.compose.ui.layout.Placeable) r2
            int r2 = r2.getHeight()
            int r11 = kotlin.collections.CollectionsKt.getLastIndex(r10)
            if (r5 > r11) goto L103
        Lef:
            java.lang.Object r12 = r10.get(r5)
            r13 = r12
            androidx.compose.ui.layout.Placeable r13 = (androidx.compose.ui.layout.Placeable) r13
            int r13 = r13.getHeight()
            if (r2 >= r13) goto Lfe
            r1 = r12
            r2 = r13
        Lfe:
            if (r5 == r11) goto L103
            int r5 = r5 + 1
            goto Lef
        L103:
            androidx.compose.ui.layout.Placeable r1 = (androidx.compose.ui.layout.Placeable) r1
            if (r1 == 0) goto L10d
            int r1 = r1.getHeight()
            r11 = r1
            goto L10e
        L10d:
            r11 = r3
        L10e:
            androidx.compose.material3.SegmentedButtonDefaults r1 = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE
            float r1 = r1.m2134getIconSizeD9Ej5fM()
            int r1 = r8.mo367roundToPx0680j_4(r1)
            int r1 = java.lang.Math.max(r1, r6)
            float r2 = androidx.compose.material3.SegmentedButtonKt.access$getIconSpacing$p()
            int r2 = r8.mo367roundToPx0680j_4(r2)
            int r1 = r1 + r2
            if (r0 == 0) goto L12c
            int r0 = r0.intValue()
            goto L12d
        L12c:
            r0 = r3
        L12d:
            int r12 = r1 + r0
            if (r6 != 0) goto L149
            androidx.compose.material3.SegmentedButtonDefaults r0 = androidx.compose.material3.SegmentedButtonDefaults.INSTANCE
            float r0 = r0.m2134getIconSizeD9Ej5fM()
            int r0 = r8.mo367roundToPx0680j_4(r0)
            float r1 = androidx.compose.material3.SegmentedButtonKt.access$getIconSpacing$p()
            int r1 = r8.mo367roundToPx0680j_4(r1)
            int r0 = r0 + r1
            int r0 = -r0
            int r0 = r0 / 2
            r5 = r0
            goto L14a
        L149:
            r5 = r3
        L14a:
            java.lang.Integer r0 = r7.initialOffset
            if (r0 != 0) goto L155
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            r7.initialOffset = r0
            goto L194
        L155:
            androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> r0 = r7.animatable
            if (r0 != 0) goto L174
            androidx.compose.animation.core.Animatable r0 = new androidx.compose.animation.core.Animatable
            java.lang.Integer r14 = r7.initialOffset
            kotlin.jvm.internal.Intrinsics.checkNotNull(r14)
            kotlin.jvm.internal.IntCompanionObject r1 = kotlin.jvm.internal.IntCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r15 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r1)
            r18 = 12
            r19 = 0
            r16 = 0
            r17 = 0
            r13 = r0
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r7.animatable = r0
        L174:
            java.lang.Object r1 = r0.getTargetValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 == r5) goto L194
            kotlinx.coroutines.CoroutineScope r13 = r7.scope
            androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$1 r1 = new androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$1
            r1.<init>(r0, r5, r9)
            r16 = r1
            kotlin.jvm.functions.Function2 r16 = (kotlin.jvm.functions.Function2) r16
            r17 = 3
            r18 = 0
            r14 = 0
            r15 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r13, r14, r15, r16, r17, r18)
        L194:
            androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$2 r9 = new androidx.compose.material3.SegmentedButtonContentMeasurePolicy$measure$2
            r0 = r9
            r1 = r4
            r2 = r21
            r3 = r20
            r4 = r5
            r5 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r4 = r9
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r21
            r1 = r12
            r2 = r11
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }

    public final void setAnimatable(androidx.compose.animation.core.Animatable<java.lang.Integer, androidx.compose.animation.core.AnimationVector1D> r1) {
            r0 = this;
            r0.animatable = r1
            return
    }
}
