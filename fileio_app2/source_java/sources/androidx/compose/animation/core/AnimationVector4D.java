package androidx.compose.animation.core;
/* compiled from: AnimationVectors.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\u0016\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\tH\u0090\u0002¢\u0006\u0002\b\u001dJ\b\u0010\u001e\u001a\u00020\tH\u0016J\r\u0010\u001f\u001a\u00020\u0000H\u0010¢\u0006\u0002\b J\r\u0010!\u001a\u00020\"H\u0010¢\u0006\u0002\b#J\u001e\u0010$\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u0003H\u0090\u0002¢\u0006\u0002\b&J\b\u0010'\u001a\u00020(H\u0016R\u0014\u0010\b\u001a\u00020\tX\u0090D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R$\u0010\u0005\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R$\u0010\u0006\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010¨\u0006)"}, d2 = {"Landroidx/compose/animation/core/AnimationVector4D;", "Landroidx/compose/animation/core/AnimationVector;", "v1", "", "v2", "v3", "v4", "(FFFF)V", "size", "", "getSize$animation_core_release", "()I", "<set-?>", "getV1", "()F", "setV1$animation_core_release", "(F)V", "getV2", "setV2$animation_core_release", "getV3", "setV3$animation_core_release", "getV4", "setV4$animation_core_release", "equals", "", "other", "", "get", "index", "get$animation_core_release", "hashCode", "newVector", "newVector$animation_core_release", "reset", "", "reset$animation_core_release", "set", "value", "set$animation_core_release", "toString", "", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimationVector4D extends androidx.compose.animation.core.AnimationVector {
    public static final int $stable = 8;
    private final int size;
    private float v1;
    private float v2;
    private float v3;
    private float v4;

    static {
            return
    }

    public AnimationVector4D(float r2, float r3, float r4, float r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.v1 = r2
            r1.v2 = r3
            r1.v3 = r4
            r1.v4 = r5
            r2 = 4
            r1.size = r2
            return
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.animation.core.AnimationVector4D
            if (r0 == 0) goto L28
            androidx.compose.animation.core.AnimationVector4D r3 = (androidx.compose.animation.core.AnimationVector4D) r3
            float r0 = r3.v1
            float r1 = r2.v1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r3.v2
            float r1 = r2.v2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r0 = r3.v3
            float r1 = r2.v3
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L28
            float r3 = r3.v4
            float r0 = r2.v4
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L28
            r3 = 1
            goto L29
        L28:
            r3 = 0
        L29:
            return r3
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public float get$animation_core_release(int r2) {
            r1 = this;
            if (r2 == 0) goto L16
            r0 = 1
            if (r2 == r0) goto L13
            r0 = 2
            if (r2 == r0) goto L10
            r0 = 3
            if (r2 == r0) goto Ld
            r2 = 0
            goto L18
        Ld:
            float r2 = r1.v4
            goto L18
        L10:
            float r2 = r1.v3
            goto L18
        L13:
            float r2 = r1.v2
            goto L18
        L16:
            float r2 = r1.v1
        L18:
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

    public final float getV3() {
            r1 = this;
            float r0 = r1.v3
            return r0
    }

    public final float getV4() {
            r1 = this;
            float r0 = r1.v4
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
            int r0 = r0 * 31
            float r1 = r2.v3
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.v4
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public androidx.compose.animation.core.AnimationVector4D newVector$animation_core_release() {
            r2 = this;
            androidx.compose.animation.core.AnimationVector4D r0 = new androidx.compose.animation.core.AnimationVector4D
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.AnimationVector newVector$animation_core_release() {
            r1 = this;
            androidx.compose.animation.core.AnimationVector4D r0 = r1.newVector$animation_core_release()
            androidx.compose.animation.core.AnimationVector r0 = (androidx.compose.animation.core.AnimationVector) r0
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void reset$animation_core_release() {
            r1 = this;
            r0 = 0
            r1.v1 = r0
            r1.v2 = r0
            r1.v3 = r0
            r1.v4 = r0
            return
    }

    @Override // androidx.compose.animation.core.AnimationVector
    public void set$animation_core_release(int r2, float r3) {
            r1 = this;
            if (r2 == 0) goto L15
            r0 = 1
            if (r2 == r0) goto L12
            r0 = 2
            if (r2 == r0) goto Lf
            r0 = 3
            if (r2 == r0) goto Lc
            goto L17
        Lc:
            r1.v4 = r3
            goto L17
        Lf:
            r1.v3 = r3
            goto L17
        L12:
            r1.v2 = r3
            goto L17
        L15:
            r1.v1 = r3
        L17:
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

    public final void setV3$animation_core_release(float r1) {
            r0 = this;
            r0.v3 = r1
            return
    }

    public final void setV4$animation_core_release(float r1) {
            r0 = this;
            r0.v4 = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationVector4D: v1 = "
            r0.<init>(r1)
            float r1 = r2.v1
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", v2 = "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.v2
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", v3 = "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.v3
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", v4 = "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.v4
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
