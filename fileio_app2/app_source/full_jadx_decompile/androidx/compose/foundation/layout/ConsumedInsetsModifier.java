package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsPadding.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/layout/ConsumedInsetsModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "block", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/WindowInsets;", "", "(Lkotlin/jvm/functions/Function1;)V", "oldWindowInsets", "equals", "", "other", "", "hashCode", "", "onModifierLocalsUpdated", "scope", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ConsumedInsetsModifier implements androidx.compose.ui.modifier.ModifierLocalConsumer {
    private final kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.WindowInsets, kotlin.Unit> block;
    private androidx.compose.foundation.layout.WindowInsets oldWindowInsets;

    public ConsumedInsetsModifier(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.WindowInsets, kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.block = r1
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.layout.ConsumedInsetsModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.ConsumedInsetsModifier r4 = (androidx.compose.foundation.layout.ConsumedInsetsModifier) r4
            kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.WindowInsets, kotlin.Unit> r4 = r4.block
            kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.WindowInsets, kotlin.Unit> r1 = r3.block
            if (r4 != r1) goto L13
            goto L14
        L13:
            r0 = r2
        L14:
            return r0
    }

    public int hashCode() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.WindowInsets, kotlin.Unit> r0 = r1.block
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
    public void onModifierLocalsUpdated(androidx.compose.ui.modifier.ModifierLocalReadScope r2) {
            r1 = this;
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets()
            androidx.compose.ui.modifier.ModifierLocal r0 = (androidx.compose.ui.modifier.ModifierLocal) r0
            java.lang.Object r2 = r2.getCurrent(r0)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            androidx.compose.foundation.layout.WindowInsets r0 = r1.oldWindowInsets
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L1b
            r1.oldWindowInsets = r2
            kotlin.jvm.functions.Function1<androidx.compose.foundation.layout.WindowInsets, kotlin.Unit> r0 = r1.block
            r0.invoke(r2)
        L1b:
            return
    }
}
