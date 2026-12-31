package androidx.compose.runtime.internal;
/* compiled from: ComposableLambdaN.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007\u001a(\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007\u001a-\u0010\f\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"composableLambdaN", "Landroidx/compose/runtime/internal/ComposableLambdaN;", "composer", "Landroidx/compose/runtime/Composer;", "key", "", "tracked", "", "arity", "block", "", "composableLambdaNInstance", "rememberComposableLambdaN", "(IZILjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambdaN;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposableLambdaN_jvmKt {
    @androidx.compose.runtime.ComposeCompilerApi
    public static final androidx.compose.runtime.internal.ComposableLambdaN composableLambdaN(androidx.compose.runtime.Composer r2, int r3, boolean r4, int r5, java.lang.Object r6) {
            r2.startReplaceableGroup(r3)
            java.lang.Object r0 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L18
            androidx.compose.runtime.internal.ComposableLambdaNImpl r0 = new androidx.compose.runtime.internal.ComposableLambdaNImpl
            r0.<init>(r3, r4, r5)
            r2.updateRememberedValue(r0)
            goto L1f
        L18:
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaNImpl"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            androidx.compose.runtime.internal.ComposableLambdaNImpl r0 = (androidx.compose.runtime.internal.ComposableLambdaNImpl) r0
        L1f:
            r0.update(r6)
            r2.endReplaceableGroup()
            androidx.compose.runtime.internal.ComposableLambdaN r0 = (androidx.compose.runtime.internal.ComposableLambdaN) r0
            return r0
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final androidx.compose.runtime.internal.ComposableLambdaN composableLambdaNInstance(int r1, boolean r2, int r3, java.lang.Object r4) {
            androidx.compose.runtime.internal.ComposableLambdaNImpl r0 = new androidx.compose.runtime.internal.ComposableLambdaNImpl
            r0.<init>(r1, r2, r3)
            r0.update(r4)
            androidx.compose.runtime.internal.ComposableLambdaN r0 = (androidx.compose.runtime.internal.ComposableLambdaN) r0
            return r0
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final androidx.compose.runtime.internal.ComposableLambdaN rememberComposableLambdaN(int r3, boolean r4, int r5, java.lang.Object r6, androidx.compose.runtime.Composer r7, int r8) {
            java.lang.String r0 = "C(rememberComposableLambdaN)P(2,3)*176@5693L55:ComposableLambdaN.jvm.kt#9drcc"
            r1 = -293456346(0xffffffffee823626, float:-2.0149256E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.internal.rememberComposableLambdaN (ComposableLambdaN.jvm.kt:176)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r8, r0, r2)
        L14:
            r8 = -593837686(0xffffffffdc9ac18a, float:-3.4847956E17)
            java.lang.String r0 = "CC(remember):ComposableLambdaN.jvm.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r8, r0)
            java.lang.Object r8 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r8 != r0) goto L30
            androidx.compose.runtime.internal.ComposableLambdaNImpl r8 = new androidx.compose.runtime.internal.ComposableLambdaNImpl
            r8.<init>(r3, r4, r5)
            r7.updateRememberedValue(r8)
        L30:
            androidx.compose.runtime.internal.ComposableLambdaNImpl r8 = (androidx.compose.runtime.internal.ComposableLambdaNImpl) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r8.update(r6)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L41
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L41:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            androidx.compose.runtime.internal.ComposableLambdaN r8 = (androidx.compose.runtime.internal.ComposableLambdaN) r8
            return r8
    }
}
