package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorizedAnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u000e\u0010\u0012\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\u0016\u0010\u0014\u001a\u00020\bHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u000bJ7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/animation/core/VectorizedKeyframeSpecElementInfo;", "V", "Landroidx/compose/animation/core/AnimationVector;", "", "vectorValue", "easing", "Landroidx/compose/animation/core/Easing;", "arcMode", "Landroidx/compose/animation/core/ArcMode;", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/Easing;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getArcMode--9T-Mq4", "()I", "I", "getEasing", "()Landroidx/compose/animation/core/Easing;", "getVectorValue", "()Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/AnimationVector;", "component1", "component2", "component3", "component3--9T-Mq4", "copy", "copy-2NF0KzA", "(Landroidx/compose/animation/core/AnimationVector;Landroidx/compose/animation/core/Easing;I)Landroidx/compose/animation/core/VectorizedKeyframeSpecElementInfo;", "equals", "", "other", "hashCode", "", "toString", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class VectorizedKeyframeSpecElementInfo<V extends androidx.compose.animation.core.AnimationVector> {
    public static final int $stable = 0;
    private final int arcMode;
    private final androidx.compose.animation.core.Easing easing;
    private final V vectorValue;

    static {
            return
    }

    private VectorizedKeyframeSpecElementInfo(V r1, androidx.compose.animation.core.Easing r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.vectorValue = r1
            r0.easing = r2
            r0.arcMode = r3
            return
    }

    public /* synthetic */ VectorizedKeyframeSpecElementInfo(androidx.compose.animation.core.AnimationVector r1, androidx.compose.animation.core.Easing r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    /* renamed from: copy-2NF0KzA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo m203copy2NF0KzA$default(androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r0, androidx.compose.animation.core.AnimationVector r1, androidx.compose.animation.core.Easing r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            V extends androidx.compose.animation.core.AnimationVector r1 = r0.vectorValue
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            androidx.compose.animation.core.Easing r2 = r0.easing
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            int r3 = r0.arcMode
        L12:
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r0 = r0.m205copy2NF0KzA(r1, r2, r3)
            return r0
    }

    public final V component1() {
            r1 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r1.vectorValue
            return r0
    }

    public final androidx.compose.animation.core.Easing component2() {
            r1 = this;
            androidx.compose.animation.core.Easing r0 = r1.easing
            return r0
    }

    /* renamed from: component3--9T-Mq4  reason: not valid java name */
    public final int m204component39TMq4() {
            r1 = this;
            int r0 = r1.arcMode
            return r0
    }

    /* renamed from: copy-2NF0KzA  reason: not valid java name */
    public final androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo<V> m205copy2NF0KzA(V r3, androidx.compose.animation.core.Easing r4, int r5) {
            r2 = this;
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r0 = new androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo
            r1 = 0
            r0.<init>(r3, r4, r5, r1)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo r5 = (androidx.compose.animation.core.VectorizedKeyframeSpecElementInfo) r5
            V extends androidx.compose.animation.core.AnimationVector r1 = r4.vectorValue
            V extends androidx.compose.animation.core.AnimationVector r3 = r5.vectorValue
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.animation.core.Easing r1 = r4.easing
            androidx.compose.animation.core.Easing r3 = r5.easing
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.arcMode
            int r5 = r5.arcMode
            boolean r5 = androidx.compose.animation.core.ArcMode.m146equalsimpl0(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    /* renamed from: getArcMode--9T-Mq4  reason: not valid java name */
    public final int m206getArcMode9TMq4() {
            r1 = this;
            int r0 = r1.arcMode
            return r0
    }

    public final androidx.compose.animation.core.Easing getEasing() {
            r1 = this;
            androidx.compose.animation.core.Easing r0 = r1.easing
            return r0
    }

    public final V getVectorValue() {
            r1 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r1.vectorValue
            return r0
    }

    public int hashCode() {
            r2 = this;
            V extends androidx.compose.animation.core.AnimationVector r0 = r2.vectorValue
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.animation.core.Easing r1 = r2.easing
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.arcMode
            int r1 = androidx.compose.animation.core.ArcMode.m147hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VectorizedKeyframeSpecElementInfo(vectorValue="
            r0.<init>(r1)
            V extends androidx.compose.animation.core.AnimationVector r1 = r2.vectorValue
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", easing="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.Easing r1 = r2.easing
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", arcMode="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.arcMode
            java.lang.String r1 = androidx.compose.animation.core.ArcMode.m148toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
