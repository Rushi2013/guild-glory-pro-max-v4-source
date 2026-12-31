package androidx.compose.ui.modifier;
/* compiled from: ModifierLocal.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0015\b\u0004\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0002\u0010\u0005R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/modifier/ModifierLocal;", "T", "", "defaultFactory", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "getDefaultFactory$ui_release", "()Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class ModifierLocal<T> {
    public static final int $stable = 0;
    private final kotlin.jvm.functions.Function0<T> defaultFactory;

    static {
            return
    }

    private ModifierLocal(kotlin.jvm.functions.Function0<? extends T> r1) {
            r0 = this;
            r0.<init>()
            r0.defaultFactory = r1
            return
    }

    public /* synthetic */ ModifierLocal(kotlin.jvm.functions.Function0 r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public final kotlin.jvm.functions.Function0<T> getDefaultFactory$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function0<T> r0 = r1.defaultFactory
            return r0
    }
}
