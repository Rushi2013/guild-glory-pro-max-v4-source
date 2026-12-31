package androidx.compose.ui.modifier;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: ModifierLocalProvider.kt */
@kotlin.Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0007\u001a\u00028\u00008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"androidx/compose/ui/modifier/ModifierLocalProviderKt$modifierLocalProvider$1", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "key", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "getKey", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "value", "getValue", "()Ljava/lang/Object;", "value$delegate", "Landroidx/compose/runtime/State;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ModifierLocalProviderKt$modifierLocalProvider$1<T> extends androidx.compose.ui.platform.InspectorValueInfo implements androidx.compose.ui.modifier.ModifierLocalProvider<T> {
    private final androidx.compose.ui.modifier.ProvidableModifierLocal<T> key;
    private final androidx.compose.runtime.State value$delegate;

    ModifierLocalProviderKt$modifierLocalProvider$1(androidx.compose.ui.modifier.ProvidableModifierLocal<T> r1, kotlin.jvm.functions.Function0<? extends T> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r3) {
            r0 = this;
            r0.<init>(r3)
            r0.key = r1
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r2)
            r0.value$delegate = r1
            return
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public androidx.compose.ui.modifier.ProvidableModifierLocal<T> getKey() {
            r1 = this;
            androidx.compose.ui.modifier.ProvidableModifierLocal<T> r0 = r1.key
            return r0
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public T getValue() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.value$delegate
            java.lang.Object r0 = r0.getValue()
            return r0
    }
}
