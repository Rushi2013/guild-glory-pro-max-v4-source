package androidx.compose.animation.core;
/* compiled from: AnimationVectors.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\u0016\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0007H\u0090\u0002¢\u0006\u0002\b\u0017J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\r\u0010\u0019\u001a\u00020\u0000H\u0010¢\u0006\u0002\b\u001aJ\r\u0010\u001b\u001a\u00020\u001cH\u0010¢\u0006\u0002\b\u001dJ\u001e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0003H\u0090\u0002¢\u0006\u0002\b J\b\u0010!\u001a\u00020\"H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0090D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000e¨\u0006#"}, d2 = {"Landroidx/compose/animation/core/AnimationVector2D;", "Landroidx/compose/animation/core/AnimationVector;", "v1", "", "v2", "(FF)V", "size", "", "getSize$animation_core_release", "()I", "<set-?>", "getV1", "()F", "setV1$animation_core_release", "(F)V", "getV2", "setV2$animation_core_release", "equals", "", "other", "", "get", "index", "get$animation_core_release", "hashCode", "newVector", "newVector$animation_core_release", "reset", "", "reset$animation_core_release", "set", "value", "set$animation_core_release", "toString", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationVector2D extends androidx.compose.animation.core.AnimationVector {
    public static final int $stable = 8;
    private final int size;
    private float v1;
    private float v2;

    static {
            return
    }

    public AnimationVector2D(float r2, float r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.v1 = r2
            r1.v2 = r3
            r2 = 2
            r1.size = r2
            return
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.animation.core.AnimationVector2D
            if (r0 == 0) goto L18
            androidx.compose.animation.core.AnimationVector2D r3 = (androidx.compose.animation.core.AnimationVector2D) r3
            float r0 = r3.v1
            float r1 = r2.v1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L18
            float r3 = r3.v2
            float r0 = r2.v2
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L18
            r3 = 1
            goto L19
        L18:
            r3 = 0
        L19:
            return r3
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public float get$animation_core_release(int r2) {
            r1 = this;
            if (r2 == 0) goto La
            r0 = 1
            if (r2 == r0) goto L7
            r2 = 0
            goto Lc
        L7:
            float r2 = r1.v2
            goto Lc
        La:
            float r2 = r1.v1
        Lc:
            return r2
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public int getSize$animation_core_release() {
            r1 = this;
            int r0 = r1.size
            return r0
    }

    public final float getV1() {
            r1 = this;
            float r0 = r1.v1
            return r0
    }

    public final float getV2() {
            r1 = this;
            float r0 = r1.v2
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.v1
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.v2
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public androidx.compose.animation.core.AnimationVector2D newVector$animation_core_release() {
            r2 = this;
            androidx.compose.animation.core.AnimationVector2D r0 = new androidx.compose.animation.core.AnimationVector2D
            r1 = 0
            r0.<init>(r1, r1)
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.AnimationVector newVector$animation_core_release() {
            r1 = this;
            androidx.compose.animation.core.AnimationVector2D r0 = r1.newVector$animation_core_release()
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void reset$animation_core_release() {
            r1 = this;
            r0 = 0
            r1.v1 = r0
            r1.v2 = r0
            return
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void set$animation_core_release(int r2, float r3) {
            r1 = this;
            if (r2 == 0) goto L9
            r0 = 1
            if (r2 == r0) goto L6
            goto Lb
        L6:
            r1.v2 = r3
            goto Lb
        L9:
            r1.v1 = r3
        Lb:
            return
    }

    public final void setV1$animation_core_release(float r1) {
            r0 = this;
            r0.v1 = r1
            return
    }

    public final void setV2$animation_core_release(float r1) {
            r0 = this;
            r0.v2 = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector2D: v1 = "
            r0.<init>(r1)
            float r1 = r2.v1
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", v2 = "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.v2
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
