package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.Matrix, kotlin.Unit> {
    final /* synthetic */ androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode $node;

    AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1(androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter.LegacyPlatformTextInputNode r7) {
            r6 = this;
            r6.$node = r7
            java.lang.Class<kotlin.jvm.internal.Intrinsics$Kotlin> r2 = kotlin.jvm.internal.Intrinsics.Kotlin.class
            java.lang.String r4 = "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V"
            r5 = 0
            r1 = 1
            java.lang.String r3 = "localToScreen"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(androidx.compose.ui.graphics.Matrix r1) {
            r0 = this;
            androidx.compose.ui.graphics.Matrix r1 = (androidx.compose.ui.graphics.Matrix) r1
            float[] r1 = r1.m4092unboximpl()
            r0.m1132invoke58bKbWc(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    /* renamed from: invoke-58bKbWc  reason: not valid java name */
    public final void m1132invoke58bKbWc(float[] r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode r0 = r1.$node
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter.access$startInput$localToScreen(r0, r2)
            return
    }
}
