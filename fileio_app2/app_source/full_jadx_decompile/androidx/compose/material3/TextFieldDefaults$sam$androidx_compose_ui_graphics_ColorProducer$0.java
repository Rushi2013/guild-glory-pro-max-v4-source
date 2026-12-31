package androidx.compose.material3;
/* compiled from: TextFieldDefaults.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0 implements androidx.compose.ui.graphics.ColorProducer, kotlin.jvm.internal.FunctionAdapter {
    private final /* synthetic */ kotlin.jvm.functions.Function0 function;

    TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(kotlin.jvm.functions.Function0 r1) {
            r0 = this;
            r0.<init>()
            r0.function = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.ColorProducer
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

    @Override // androidx.compose.ui.graphics.ColorProducer
    /* renamed from: invoke-0d7_KjU */
    public final /* synthetic */ long mo1740invoke0d7_KjU() {
            r2 = this;
            kotlin.jvm.functions.Function0 r0 = r2.function
            java.lang.Object r0 = r0.invoke()
            androidx.compose.ui.graphics.Color r0 = (androidx.compose.ui.graphics.Color) r0
            long r0 = r0.m3850unboximpl()
            return r0
    }
}
