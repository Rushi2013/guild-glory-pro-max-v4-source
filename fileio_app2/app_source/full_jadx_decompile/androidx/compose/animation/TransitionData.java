package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\u0019\u0010\"\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0003J]\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u000f0\rHÆ\u0001J\u0013\u0010$\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020)HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R!\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Landroidx/compose/animation/TransitionData;", "", "fade", "Landroidx/compose/animation/Fade;", "slide", "Landroidx/compose/animation/Slide;", "changeSize", "Landroidx/compose/animation/ChangeSize;", "scale", "Landroidx/compose/animation/Scale;", "hold", "", "effectsMap", "", "Landroidx/compose/animation/TransitionEffectKey;", "Landroidx/compose/animation/TransitionEffect;", "(Landroidx/compose/animation/Fade;Landroidx/compose/animation/Slide;Landroidx/compose/animation/ChangeSize;Landroidx/compose/animation/Scale;ZLjava/util/Map;)V", "getChangeSize", "()Landroidx/compose/animation/ChangeSize;", "getEffectsMap", "()Ljava/util/Map;", "getFade", "()Landroidx/compose/animation/Fade;", "getHold", "()Z", "getScale", "()Landroidx/compose/animation/Scale;", "getSlide", "()Landroidx/compose/animation/Slide;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TransitionData {
    public static final int $stable = 0;
    private final androidx.compose.animation.ChangeSize changeSize;
    private final java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> effectsMap;
    private final androidx.compose.animation.Fade fade;
    private final boolean hold;
    private final androidx.compose.animation.Scale scale;
    private final androidx.compose.animation.Slide slide;

    static {
            return
    }

    public TransitionData() {
            r9 = this;
            r7 = 63
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public TransitionData(androidx.compose.animation.Fade r1, androidx.compose.animation.Slide r2, androidx.compose.animation.ChangeSize r3, androidx.compose.animation.Scale r4, boolean r5, java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, ? extends androidx.compose.animation.TransitionEffect> r6) {
            r0 = this;
            r0.<init>()
            r0.fade = r1
            r0.slide = r2
            r0.changeSize = r3
            r0.scale = r4
            r0.hold = r5
            r0.effectsMap = r6
            return
    }

    public /* synthetic */ TransitionData(androidx.compose.animation.Fade r5, androidx.compose.animation.Slide r6, androidx.compose.animation.ChangeSize r7, androidx.compose.animation.Scale r8, boolean r9, java.util.Map r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r4 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L7
            r12 = r0
            goto L8
        L7:
            r12 = r5
        L8:
            r5 = r11 & 2
            if (r5 == 0) goto Le
            r1 = r0
            goto Lf
        Le:
            r1 = r6
        Lf:
            r5 = r11 & 4
            if (r5 == 0) goto L15
            r2 = r0
            goto L16
        L15:
            r2 = r7
        L16:
            r5 = r11 & 8
            if (r5 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r8
        L1c:
            r5 = r11 & 16
            if (r5 == 0) goto L21
            r9 = 0
        L21:
            r3 = r9
            r5 = r11 & 32
            if (r5 == 0) goto L2a
            java.util.Map r10 = kotlin.collections.MapsKt.emptyMap()
        L2a:
            r11 = r10
            r5 = r4
            r6 = r12
            r7 = r1
            r8 = r2
            r9 = r0
            r10 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return
    }

    public static /* synthetic */ androidx.compose.animation.TransitionData copy$default(androidx.compose.animation.TransitionData r4, androidx.compose.animation.Fade r5, androidx.compose.animation.Slide r6, androidx.compose.animation.ChangeSize r7, androidx.compose.animation.Scale r8, boolean r9, java.util.Map r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L6
            androidx.compose.animation.Fade r5 = r4.fade
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            androidx.compose.animation.Slide r6 = r4.slide
        Lc:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L13
            androidx.compose.animation.ChangeSize r7 = r4.changeSize
        L13:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L1a
            androidx.compose.animation.Scale r8 = r4.scale
        L1a:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L21
            boolean r9 = r4.hold
        L21:
            r2 = r9
            r6 = r11 & 32
            if (r6 == 0) goto L28
            java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> r10 = r4.effectsMap
        L28:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            androidx.compose.animation.TransitionData r4 = r6.copy(r7, r8, r9, r10, r11, r12)
            return r4
    }

    public final androidx.compose.animation.Fade component1() {
            r1 = this;
            androidx.compose.animation.Fade r0 = r1.fade
            return r0
    }

    public final androidx.compose.animation.Slide component2() {
            r1 = this;
            androidx.compose.animation.Slide r0 = r1.slide
            return r0
    }

    public final androidx.compose.animation.ChangeSize component3() {
            r1 = this;
            androidx.compose.animation.ChangeSize r0 = r1.changeSize
            return r0
    }

    public final androidx.compose.animation.Scale component4() {
            r1 = this;
            androidx.compose.animation.Scale r0 = r1.scale
            return r0
    }

    public final boolean component5() {
            r1 = this;
            boolean r0 = r1.hold
            return r0
    }

    public final java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> component6() {
            r1 = this;
            java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> r0 = r1.effectsMap
            return r0
    }

    public final androidx.compose.animation.TransitionData copy(androidx.compose.animation.Fade r9, androidx.compose.animation.Slide r10, androidx.compose.animation.ChangeSize r11, androidx.compose.animation.Scale r12, boolean r13, java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, ? extends androidx.compose.animation.TransitionEffect> r14) {
            r8 = this;
            androidx.compose.animation.TransitionData r7 = new androidx.compose.animation.TransitionData
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.animation.TransitionData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.TransitionData r5 = (androidx.compose.animation.TransitionData) r5
            androidx.compose.animation.Fade r1 = r4.fade
            androidx.compose.animation.Fade r3 = r5.fade
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.animation.Slide r1 = r4.slide
            androidx.compose.animation.Slide r3 = r5.slide
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.animation.ChangeSize r1 = r4.changeSize
            androidx.compose.animation.ChangeSize r3 = r5.changeSize
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.animation.Scale r1 = r4.scale
            androidx.compose.animation.Scale r3 = r5.scale
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            boolean r1 = r4.hold
            boolean r3 = r5.hold
            if (r1 == r3) goto L3f
            return r2
        L3f:
            java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> r1 = r4.effectsMap
            java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> r5 = r5.effectsMap
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L4a
            return r2
        L4a:
            return r0
    }

    public final androidx.compose.animation.ChangeSize getChangeSize() {
            r1 = this;
            androidx.compose.animation.ChangeSize r0 = r1.changeSize
            return r0
    }

    public final java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> getEffectsMap() {
            r1 = this;
            java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> r0 = r1.effectsMap
            return r0
    }

    public final androidx.compose.animation.Fade getFade() {
            r1 = this;
            androidx.compose.animation.Fade r0 = r1.fade
            return r0
    }

    public final boolean getHold() {
            r1 = this;
            boolean r0 = r1.hold
            return r0
    }

    public final androidx.compose.animation.Scale getScale() {
            r1 = this;
            androidx.compose.animation.Scale r0 = r1.scale
            return r0
    }

    public final androidx.compose.animation.Slide getSlide() {
            r1 = this;
            androidx.compose.animation.Slide r0 = r1.slide
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.animation.Fade r0 = r3.fade
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            androidx.compose.animation.Slide r2 = r3.slide
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.animation.ChangeSize r2 = r3.changeSize
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.animation.Scale r2 = r3.scale
            if (r2 != 0) goto L2c
            goto L30
        L2c:
            int r1 = r2.hashCode()
        L30:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.hold
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> r1 = r3.effectsMap
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TransitionData(fade="
            r0.<init>(r1)
            androidx.compose.animation.Fade r1 = r2.fade
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", slide="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.Slide r1 = r2.slide
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", changeSize="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.ChangeSize r1 = r2.changeSize
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", scale="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.Scale r1 = r2.scale
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", hold="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.hold
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", effectsMap="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.util.Map<androidx.compose.animation.TransitionEffectKey<?>, androidx.compose.animation.TransitionEffect> r1 = r2.effectsMap
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
