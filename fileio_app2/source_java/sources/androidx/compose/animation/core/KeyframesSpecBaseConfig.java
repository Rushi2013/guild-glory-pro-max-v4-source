package androidx.compose.animation.core;

import androidx.compose.animation.core.KeyframeBaseEntity;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0014\u001a\u00028\u00012\u0006\u0010\u0015\u001a\u00028\u0000H ¢\u0006\u0004\b\u0016\u0010\u0017J\u001c\u0010\u0018\u001a\u00028\u0001*\u00028\u00002\b\b\u0001\u0010\u0019\u001a\u00020\u0007H\u0096\u0004¢\u0006\u0002\u0010\u001aJ\u001c\u0010\u001b\u001a\u00028\u0001*\u00028\u00002\b\b\u0001\u0010\u001c\u001a\u00020\u001dH\u0096\u0004¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\u00028\u0001*\u00028\u00012\u0006\u0010 \u001a\u00020!H\u0086\u0004¢\u0006\u0002\u0010\"R(\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00078G@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\r\u001a\u00020\u00072\b\b\u0001\u0010\u0006\u001a\u00020\u00078G@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u0082\u0001\u0002#$¨\u0006%"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpecBaseConfig;", "T", "E", "Landroidx/compose/animation/core/KeyframeBaseEntity;", "", "()V", "<set-?>", "", "delayMillis", "getDelayMillis", "()I", "setDelayMillis", "(I)V", "durationMillis", "getDurationMillis", "setDurationMillis", "keyframes", "Landroidx/collection/MutableIntObjectMap;", "getKeyframes$animation_core_release", "()Landroidx/collection/MutableIntObjectMap;", "createEntityFor", "value", "createEntityFor$animation_core_release", "(Ljava/lang/Object;)Landroidx/compose/animation/core/KeyframeBaseEntity;", "at", "timeStamp", "(Ljava/lang/Object;I)Landroidx/compose/animation/core/KeyframeBaseEntity;", "atFraction", "fraction", "", "(Ljava/lang/Object;F)Landroidx/compose/animation/core/KeyframeBaseEntity;", "using", "easing", "Landroidx/compose/animation/core/Easing;", "(Landroidx/compose/animation/core/KeyframeBaseEntity;Landroidx/compose/animation/core/Easing;)Landroidx/compose/animation/core/KeyframeBaseEntity;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "Landroidx/compose/animation/core/KeyframesWithSplineSpec$KeyframesWithSplineSpecConfig;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class KeyframesSpecBaseConfig<T, E extends androidx.compose.animation.core.KeyframeBaseEntity<T>> {
    public static final int $stable = 8;
    private int delayMillis;
    private int durationMillis;
    private final androidx.collection.MutableIntObjectMap<E> keyframes;

    static {
            return
    }

    private KeyframesSpecBaseConfig() {
            r1 = this;
            r1.<init>()
            r0 = 300(0x12c, float:4.2E-43)
            r1.durationMillis = r0
            androidx.collection.MutableIntObjectMap r0 = androidx.collection.IntObjectMapKt.mutableIntObjectMapOf()
            r1.keyframes = r0
            return
    }

    public /* synthetic */ KeyframesSpecBaseConfig(kotlin.jvm.internal.DefaultConstructorMarker r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public E at(T r2, int r3) {
            r1 = this;
            androidx.compose.animation.core.KeyframeBaseEntity r2 = r1.createEntityFor$animation_core_release(r2)
            androidx.collection.MutableIntObjectMap<E extends androidx.compose.animation.core.KeyframeBaseEntity<T>> r0 = r1.keyframes
            r0.set(r3, r2)
            return r2
    }

    public E atFraction(T r2, float r3) {
            r1 = this;
            int r0 = r1.durationMillis
            float r0 = (float) r0
            float r0 = r0 * r3
            int r3 = java.lang.Math.round(r0)
            androidx.compose.animation.core.KeyframeBaseEntity r2 = r1.at(r2, r3)
            return r2
    }

    public abstract E createEntityFor$animation_core_release(T r1);

    public final int getDelayMillis() {
            r1 = this;
            int r0 = r1.delayMillis
            return r0
    }

    public final int getDurationMillis() {
            r1 = this;
            int r0 = r1.durationMillis
            return r0
    }

    public final androidx.collection.MutableIntObjectMap<E> getKeyframes$animation_core_release() {
            r1 = this;
            androidx.collection.MutableIntObjectMap<E extends androidx.compose.animation.core.KeyframeBaseEntity<T>> r0 = r1.keyframes
            return r0
    }

    public final void setDelayMillis(int r1) {
            r0 = this;
            r0.delayMillis = r1
            return
    }

    public final void setDurationMillis(int r1) {
            r0 = this;
            r0.durationMillis = r1
            return
    }

    public final E using(E r1, androidx.compose.animation.core.Easing r2) {
            r0 = this;
            r1.setEasing$animation_core_release(r2)
            return r1
    }
}
