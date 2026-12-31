package androidx.compose.animation.core;

import androidx.compose.animation.core.AnimationVector;
/* compiled from: VectorConverters.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0004B-\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\bR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/animation/core/TwoWayConverterImpl;", "T", "V", "Landroidx/compose/animation/core/AnimationVector;", "Landroidx/compose/animation/core/TwoWayConverter;", "convertToVector", "Lkotlin/Function1;", "convertFromVector", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getConvertFromVector", "()Lkotlin/jvm/functions/Function1;", "getConvertToVector", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TwoWayConverterImpl<T, V extends androidx.compose.animation.core.AnimationVector> implements androidx.compose.animation.core.TwoWayConverter<T, V> {
    private final kotlin.jvm.functions.Function1<V, T> convertFromVector;
    private final kotlin.jvm.functions.Function1<T, V> convertToVector;

    public TwoWayConverterImpl(kotlin.jvm.functions.Function1<? super T, ? extends V> r1, kotlin.jvm.functions.Function1<? super V, ? extends T> r2) {
            r0 = this;
            r0.<init>()
            r0.convertToVector = r1
            r0.convertFromVector = r2
            return
    }

    @Override // androidx.compose.animation.core.TwoWayConverter
    public kotlin.jvm.functions.Function1<V, T> getConvertFromVector() {
            r1 = this;
            kotlin.jvm.functions.Function1<V extends androidx.compose.animation.core.AnimationVector, T> r0 = r1.convertFromVector
            return r0
    }

    @Override // androidx.compose.animation.core.TwoWayConverter
    public kotlin.jvm.functions.Function1<T, V> getConvertToVector() {
            r1 = this;
            kotlin.jvm.functions.Function1<T, V extends androidx.compose.animation.core.AnimationVector> r0 = r1.convertToVector
            return r0
    }
}
