package androidx.compose.runtime;
/* compiled from: CompositionLocal.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\b\u001a\u00028\u0000H\u0010¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/runtime/StaticProvidableCompositionLocal;", "T", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "defaultFactory", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "defaultProvidedValue", "Landroidx/compose/runtime/ProvidedValue;", "value", "defaultProvidedValue$runtime_release", "(Ljava/lang/Object;)Landroidx/compose/runtime/ProvidedValue;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StaticProvidableCompositionLocal<T> extends androidx.compose.runtime.ProvidableCompositionLocal<T> {
    public static final int $stable = 0;

    static {
            return
    }

    public StaticProvidableCompositionLocal(kotlin.jvm.functions.Function0<? extends T> r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.runtime.ProvidableCompositionLocal
    public androidx.compose.runtime.ProvidedValue<T> defaultProvidedValue$runtime_release(T r10) {
            r9 = this;
            androidx.compose.runtime.ProvidedValue r8 = new androidx.compose.runtime.ProvidedValue
            r1 = r9
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            if (r10 != 0) goto L9
            r0 = 1
            goto La
        L9:
            r0 = 0
        La:
            r3 = r0
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r0 = r8
            r2 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }
}
