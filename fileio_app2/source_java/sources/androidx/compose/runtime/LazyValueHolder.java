package androidx.compose.runtime;
/* compiled from: ValueHolders.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u0015\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0016R\u001b\u0010\u0006\u001a\u00028\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Landroidx/compose/runtime/LazyValueHolder;", "T", "Landroidx/compose/runtime/ValueHolder;", "valueProducer", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "current", "getCurrent", "()Ljava/lang/Object;", "current$delegate", "Lkotlin/Lazy;", "readValue", "map", "Landroidx/compose/runtime/PersistentCompositionLocalMap;", "(Landroidx/compose/runtime/PersistentCompositionLocalMap;)Ljava/lang/Object;", "toProvided", "Landroidx/compose/runtime/ProvidedValue;", "local", "Landroidx/compose/runtime/CompositionLocal;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyValueHolder<T> implements androidx.compose.runtime.ValueHolder<T> {
    public static final int $stable = 8;
    private final kotlin.Lazy current$delegate;

    static {
            return
    }

    public LazyValueHolder(kotlin.jvm.functions.Function0<? extends T> r1) {
            r0 = this;
            r0.<init>()
            kotlin.Lazy r1 = kotlin.LazyKt.lazy(r1)
            r0.current$delegate = r1
            return
    }

    private final T getCurrent() {
            r1 = this;
            kotlin.Lazy r0 = r1.current$delegate
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    @Override // androidx.compose.runtime.ValueHolder
    public T readValue(androidx.compose.runtime.PersistentCompositionLocalMap r1) {
            r0 = this;
            java.lang.Object r1 = r0.getCurrent()
            return r1
    }

    @Override // androidx.compose.runtime.ValueHolder
    public androidx.compose.runtime.ProvidedValue<T> toProvided(androidx.compose.runtime.CompositionLocal<T> r1) {
            r0 = this;
            java.lang.String r1 = "Cannot produce a provider from a lazy value holder"
            androidx.compose.runtime.ComposerKt.composeRuntimeError(r1)
            kotlin.KotlinNothingValueException r1 = new kotlin.KotlinNothingValueException
            r1.<init>()
            throw r1
    }
}
