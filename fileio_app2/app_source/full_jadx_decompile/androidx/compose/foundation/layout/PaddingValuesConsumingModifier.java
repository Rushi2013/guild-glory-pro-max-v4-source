package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsPadding.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesConsumingModifier;", "Landroidx/compose/foundation/layout/InsetsConsumingModifier;", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "calculateInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "modifierLocalInsets", "equals", "", "other", "", "hashCode", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PaddingValuesConsumingModifier extends androidx.compose.foundation.layout.InsetsConsumingModifier {
    private final androidx.compose.foundation.layout.PaddingValues paddingValues;

    public PaddingValuesConsumingModifier(androidx.compose.foundation.layout.PaddingValues r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.paddingValues = r2
            return
    }

    @Override // androidx.compose.foundation.layout.InsetsConsumingModifier
    public androidx.compose.foundation.layout.WindowInsets calculateInsets(androidx.compose.foundation.layout.WindowInsets r2) {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            androidx.compose.foundation.layout.WindowInsets r0 = androidx.compose.foundation.layout.WindowInsetsKt.asInsets(r0)
            androidx.compose.foundation.layout.WindowInsets r2 = androidx.compose.foundation.layout.WindowInsetsKt.add(r0, r2)
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.layout.PaddingValuesConsumingModifier
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.compose.foundation.layout.PaddingValuesConsumingModifier r2 = (androidx.compose.foundation.layout.PaddingValuesConsumingModifier) r2
            androidx.compose.foundation.layout.PaddingValues r2 = r2.paddingValues
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            return r2
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            int r0 = r0.hashCode()
            return r0
    }
}
