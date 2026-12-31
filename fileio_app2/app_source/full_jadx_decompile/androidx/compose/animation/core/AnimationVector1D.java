package androidx.compose.animation.core;
/* compiled from: AnimationVectors.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0006H\u0090\u0002¢\u0006\u0002\b\u0014J\b\u0010\u0015\u001a\u00020\u0006H\u0016J\r\u0010\u0016\u001a\u00020\u0000H\u0010¢\u0006\u0002\b\u0017J\r\u0010\u0018\u001a\u00020\u0019H\u0010¢\u0006\u0002\b\u001aJ\u001e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0090\u0002¢\u0006\u0002\b\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0090D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u0004¨\u0006\u001f"}, d2 = {"Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/AnimationVector;", "initVal", "", "(F)V", "size", "", "getSize$animation_core_release", "()I", "<set-?>", "value", "getValue", "()F", "setValue$animation_core_release", "equals", "", "other", "", "get", "index", "get$animation_core_release", "hashCode", "newVector", "newVector$animation_core_release", "reset", "", "reset$animation_core_release", "set", "set$animation_core_release", "toString", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationVector1D extends androidx.compose.animation.core.AnimationVector {
    public static final int $stable = 8;
    private final int size;
    private float value;

    static {
            return
    }

    public AnimationVector1D(float r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.value = r2
            r2 = 1
            r1.size = r2
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.animation.core.AnimationVector1D
            if (r0 == 0) goto L10
            androidx.compose.animation.core.AnimationVector1D r2 = (androidx.compose.animation.core.AnimationVector1D) r2
            float r2 = r2.value
            float r0 = r1.value
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public float get$animation_core_release(int r1) {
            r0 = this;
            if (r1 != 0) goto L5
            float r1 = r0.value
            return r1
        L5:
            r1 = 0
            return r1
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public int getSize$animation_core_release() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final float getValue() {
            r1 = this;
            float r0 = r1.value
            return r0
    }

    public int hashCode() {
            r1 = this;
            float r0 = r1.value
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public androidx.compose.animation.core.AnimationVector1D newVector$animation_core_release() {
            r2 = this;
            androidx.compose.animation.core.AnimationVector1D r0 = new androidx.compose.animation.core.AnimationVector1D
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.AnimationVector newVector$animation_core_release() {
            r1 = this;
            androidx.compose.animation.core.AnimationVector1D r0 = r1.newVector$animation_core_release()
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void reset$animation_core_release() {
            r1 = this;
            r0 = 0
            r1.value = r0
            return
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void set$animation_core_release(int r1, float r2) {
            r0 = this;
            if (r1 != 0) goto L4
            r0.value = r2
        L4:
            return
    }

    public final void setValue$animation_core_release(float r1) {
            r0 = this;
            r0.value = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector1D: value = "
            r0.<init>(r1)
            float r1 = r2.value
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
