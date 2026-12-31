package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BJ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012#\b\u0002\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J$\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bHÆ\u0003J\t\u0010\u001a\u001a\u00020\rHÆ\u0003JR\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032#\b\u0002\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R,\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Landroidx/compose/animation/ChangeSize;", "", "alignment", "Landroidx/compose/ui/Alignment;", "size", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "Lkotlin/ParameterName;", "name", "fullSize", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "clip", "", "(Landroidx/compose/ui/Alignment;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/FiniteAnimationSpec;Z)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "getAnimationSpec", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "getClip", "()Z", "getSize", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ChangeSize {
    public static final int $stable = 0;
    private final androidx.compose.ui.Alignment alignment;
    private final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> animationSpec;
    private final boolean clip;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> size;


    static {
            return
    }

    public ChangeSize(androidx.compose.ui.Alignment r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.alignment = r1
            r0.size = r2
            r0.animationSpec = r3
            r0.clip = r4
            return
    }

    public /* synthetic */ ChangeSize(androidx.compose.ui.Alignment r1, kotlin.jvm.functions.Function1 r2, androidx.compose.animation.core.FiniteAnimationSpec r3, boolean r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r6 = r5 & 2
            if (r6 == 0) goto L8
            androidx.compose.animation.ChangeSize$1 r2 = androidx.compose.animation.ChangeSize.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
        L8:
            r5 = r5 & 8
            if (r5 == 0) goto Ld
            r4 = 1
        Ld:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static /* synthetic */ androidx.compose.animation.ChangeSize copy$default(androidx.compose.animation.ChangeSize r0, androidx.compose.ui.Alignment r1, kotlin.jvm.functions.Function1 r2, androidx.compose.animation.core.FiniteAnimationSpec r3, boolean r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            androidx.compose.ui.Alignment r1 = r0.alignment
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r2 = r0.size
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r3 = r0.animationSpec
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            boolean r4 = r0.clip
        L18:
            androidx.compose.animation.ChangeSize r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final androidx.compose.ui.Alignment component1() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> component2() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r0 = r1.size
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> component3() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r0 = r1.animationSpec
            return r0
    }

    public final boolean component4() {
            r1 = this;
            boolean r0 = r1.clip
            return r0
    }

    public final androidx.compose.animation.ChangeSize copy(androidx.compose.ui.Alignment r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r3, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r4, boolean r5) {
            r1 = this;
            androidx.compose.animation.ChangeSize r0 = new androidx.compose.animation.ChangeSize
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.animation.ChangeSize
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.ChangeSize r5 = (androidx.compose.animation.ChangeSize) r5
            androidx.compose.ui.Alignment r1 = r4.alignment
            androidx.compose.ui.Alignment r3 = r5.alignment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r1 = r4.size
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r3 = r5.size
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1 = r4.animationSpec
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r3 = r5.animationSpec
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            boolean r1 = r4.clip
            boolean r5 = r5.clip
            if (r1 == r5) goto L34
            return r2
        L34:
            return r0
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r0 = r1.animationSpec
            return r0
    }

    public final boolean getClip() {
            r1 = this;
            boolean r0 = r1.clip
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> getSize() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r0 = r1.size
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.Alignment r0 = r2.alignment
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r1 = r2.size
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1 = r2.animationSpec
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.clip
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChangeSize(alignment="
            r0.<init>(r1)
            androidx.compose.ui.Alignment r1 = r2.alignment
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", size="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.IntSize> r1 = r2.size
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", animationSpec="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> r1 = r2.animationSpec
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", clip="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.clip
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
