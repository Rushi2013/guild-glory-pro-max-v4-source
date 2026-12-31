package androidx.compose.foundation.text.selection;
/* compiled from: SelectionContainer.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SelectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0 implements androidx.compose.foundation.text.selection.OffsetProvider, kotlin.jvm.internal.FunctionAdapter {
    private final /* synthetic */ kotlin.jvm.functions.Function0 function;

    SelectionContainerKt$sam$androidx_compose_foundation_text_selection_OffsetProvider$0(kotlin.jvm.functions.Function0 r1) {
            r0 = this;
            r0.<init>()
            r0.function = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.foundation.text.selection.OffsetProvider
            r1 = 0
            if (r0 == 0) goto L17
            boolean r0 = r3 instanceof kotlin.jvm.internal.FunctionAdapter
            if (r0 == 0) goto L17
            kotlin.Function r0 = r2.getFunctionDelegate()
            kotlin.jvm.internal.FunctionAdapter r3 = (kotlin.jvm.internal.FunctionAdapter) r3
            kotlin.Function r3 = r3.getFunctionDelegate()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
        L17:
            return r1
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final kotlin.Function<?> getFunctionDelegate() {
            r1 = this;
            kotlin.jvm.functions.Function0 r0 = r1.function
            kotlin.Function r0 = (kotlin.Function) r0
            return r0
    }

    public final int hashCode() {
            r1 = this;
            kotlin.Function r0 = r1.getFunctionDelegate()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.foundation.text.selection.OffsetProvider
    /* renamed from: provide-F1C5BW0 */
    public final /* synthetic */ long mo971provideF1C5BW0() {
            r2 = this;
            kotlin.jvm.functions.Function0 r0 = r2.function
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.geometry.Offset r0 = (androidx.compose.ui.geometry.Offset) r0
            long r0 = r0.m3609unboximpl()
            return r0
    }
}
