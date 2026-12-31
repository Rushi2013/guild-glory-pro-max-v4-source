package androidx.compose.runtime;
/* compiled from: CompositionLocal.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\b\u0004\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\fH ¢\u0006\u0002\b\u0013R\u0018\u0010\u0006\u001a\u00028\u00008Ç\u0002¢\u0006\f\u0012\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fX\u0090\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0001\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/CompositionLocal;", "T", "", "defaultFactory", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "current", "getCurrent$annotations", "()V", "getCurrent", "(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", "defaultValueHolder", "Landroidx/compose/runtime/ValueHolder;", "getDefaultValueHolder$runtime_release", "()Landroidx/compose/runtime/ValueHolder;", "updatedStateOf", "value", "Landroidx/compose/runtime/ProvidedValue;", "previous", "updatedStateOf$runtime_release", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class CompositionLocal<T> {
    public static final int $stable = 0;
    private final androidx.compose.runtime.ValueHolder<T> defaultValueHolder;

    static {
            return
    }

    private CompositionLocal(kotlin.jvm.functions.Function0<? extends T> r2) {
            r1 = this;
            r1.<init>()
            androidx.compose.runtime.LazyValueHolder r0 = new androidx.compose.runtime.LazyValueHolder
            r0.<init>(r2)
            androidx.compose.runtime.ValueHolder r0 = (androidx.compose.runtime.ValueHolder) r0
            r1.defaultValueHolder = r0
            return
    }

    public /* synthetic */ CompositionLocal(kotlin.jvm.functions.Function0 r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void getCurrent$annotations() {
            return
    }

    public final T getCurrent(androidx.compose.runtime.Composer r2, int r3) {
            r1 = this;
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r0 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r2, r3, r0)
            java.lang.Object r3 = r2.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r2)
            return r3
    }

    public androidx.compose.runtime.ValueHolder<T> getDefaultValueHolder$runtime_release() {
            r1 = this;
            androidx.compose.runtime.ValueHolder<T> r0 = r1.defaultValueHolder
            return r0
    }

    public abstract androidx.compose.runtime.ValueHolder<T> updatedStateOf$runtime_release(androidx.compose.runtime.ProvidedValue<T> r1, androidx.compose.runtime.ValueHolder<T> r2);
}
