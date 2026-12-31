package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0017\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J7\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00050\u000f\"\b\b\u0001\u0010\u0010*\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00100\u0013H\u0000¢\u0006\u0002\b\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u00028\u0000X\u0080\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0001\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/core/KeyframeBaseEntity;", "T", "", "value", "easing", "Landroidx/compose/animation/core/Easing;", "(Ljava/lang/Object;Landroidx/compose/animation/core/Easing;)V", "getEasing$animation_core_release", "()Landroidx/compose/animation/core/Easing;", "setEasing$animation_core_release", "(Landroidx/compose/animation/core/Easing;)V", "getValue$animation_core_release", "()Ljava/lang/Object;", "Ljava/lang/Object;", "toPair", "Lkotlin/Pair;", "V", "Landroidx/compose/animation/core/AnimationVector;", "convertToVector", "Lkotlin/Function1;", "toPair$animation_core_release", "Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class KeyframeBaseEntity<T> {
    public static final int $stable = 8;
    private androidx.compose.animation.core.Easing easing;
    private final T value;

    static {
            return
    }

    private KeyframeBaseEntity(T r1, androidx.compose.animation.core.Easing r2) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            r0.easing = r2
            return
    }

    public /* synthetic */ KeyframeBaseEntity(java.lang.Object r1, androidx.compose.animation.core.Easing r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public final androidx.compose.animation.core.Easing getEasing$animation_core_release() {
            r1 = this;
            androidx.compose.animation.core.Easing r0 = r1.easing
            return r0
    }

    public final T getValue$animation_core_release() {
            r1 = this;
            T r0 = r1.value
            return r0
    }

    public final void setEasing$animation_core_release(androidx.compose.animation.core.Easing r1) {
            r0 = this;
            r0.easing = r1
            return
    }

    public final <V extends androidx.compose.animation.core.AnimationVector> kotlin.Pair<V, androidx.compose.animation.core.Easing> toPair$animation_core_release(kotlin.jvm.functions.Function1<? super T, ? extends V> r2) {
            r1 = this;
            T r0 = r1.value
            java.lang.Object r2 = r2.invoke(r0)
            androidx.compose.animation.core.Easing r0 = r1.easing
            kotlin.Pair r2 = kotlin.TuplesKt.to(r2, r0)
            return r2
    }
}
