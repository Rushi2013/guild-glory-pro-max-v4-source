package androidx.compose.runtime.internal;
/* compiled from: ComposableLambda.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007\u001a \u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007\u001a\u0010\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a%\u0010\u0012\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0013\u001a\u0010\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a\u0016\u0010\u0015\u001a\u00020\u000e*\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"BITS_PER_SLOT", "", "SLOTS_PER_INT", "lambdaKey", "", "bitsForSlot", "bits", "slot", "composableLambda", "Landroidx/compose/runtime/internal/ComposableLambda;", "composer", "Landroidx/compose/runtime/Composer;", "key", "tracked", "", "block", "composableLambdaInstance", "differentBits", "rememberComposableLambda", "(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;", "sameBits", "replacableWith", "Landroidx/compose/runtime/RecomposeScope;", "other", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposableLambdaKt {
    private static final int BITS_PER_SLOT = 3;
    public static final int SLOTS_PER_INT = 10;
    private static final java.lang.Object lambdaKey = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.compose.runtime.internal.ComposableLambdaKt.lambdaKey = r0
            return
    }

    public static final int bitsForSlot(int r0, int r1) {
            int r1 = r1 % 10
            int r1 = r1 * 3
            int r1 = r1 + 1
            int r0 = r0 << r1
            return r0
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final androidx.compose.runtime.internal.ComposableLambda composableLambda(androidx.compose.runtime.Composer r2, int r3, boolean r4, java.lang.Object r5) {
            r0 = 1
            int r0 = java.lang.Integer.rotateLeft(r3, r0)
            java.lang.Object r1 = androidx.compose.runtime.internal.ComposableLambdaKt.lambdaKey
            r2.startMovableGroup(r0, r1)
            java.lang.Object r0 = r2.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L1f
            androidx.compose.runtime.internal.ComposableLambdaImpl r0 = new androidx.compose.runtime.internal.ComposableLambdaImpl
            r0.<init>(r3, r4, r5)
            r2.updateRememberedValue(r0)
            goto L29
        L1f:
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            androidx.compose.runtime.internal.ComposableLambdaImpl r0 = (androidx.compose.runtime.internal.ComposableLambdaImpl) r0
            r0.update(r5)
        L29:
            r2.endMovableGroup()
            androidx.compose.runtime.internal.ComposableLambda r0 = (androidx.compose.runtime.internal.ComposableLambda) r0
            return r0
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final androidx.compose.runtime.internal.ComposableLambda composableLambdaInstance(int r1, boolean r2, java.lang.Object r3) {
            androidx.compose.runtime.internal.ComposableLambdaImpl r0 = new androidx.compose.runtime.internal.ComposableLambdaImpl
            r0.<init>(r1, r2, r3)
            androidx.compose.runtime.internal.ComposableLambda r0 = (androidx.compose.runtime.internal.ComposableLambda) r0
            return r0
    }

    public static final int differentBits(int r1) {
            r0 = 2
            int r1 = bitsForSlot(r0, r1)
            return r1
    }

    @androidx.compose.runtime.ComposeCompilerApi
    public static final androidx.compose.runtime.internal.ComposableLambda rememberComposableLambda(int r3, boolean r4, java.lang.Object r5, androidx.compose.runtime.Composer r6, int r7) {
            java.lang.String r0 = "C(rememberComposableLambda)P(1,2)*628@13280L54:ComposableLambda.kt#9drcc"
            r1 = -1573003438(0xffffffffa23ddf52, float:-2.5732501E-18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:628)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r7, r0, r2)
        L14:
            r7 = 1920923313(0x727ef6b1, float:5.050075E30)
            java.lang.String r0 = "CC(remember):ComposableLambda.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r7, r0)
            java.lang.Object r7 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r7 != r0) goto L30
            androidx.compose.runtime.internal.ComposableLambdaImpl r7 = new androidx.compose.runtime.internal.ComposableLambdaImpl
            r7.<init>(r3, r4, r5)
            r6.updateRememberedValue(r7)
        L30:
            androidx.compose.runtime.internal.ComposableLambdaImpl r7 = (androidx.compose.runtime.internal.ComposableLambdaImpl) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r7.update(r5)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L41
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L41:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.runtime.internal.ComposableLambda r7 = (androidx.compose.runtime.internal.ComposableLambda) r7
            return r7
    }

    public static final boolean replacableWith(androidx.compose.runtime.RecomposeScope r2, androidx.compose.runtime.RecomposeScope r3) {
            if (r2 == 0) goto L2c
            boolean r0 = r2 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r0 == 0) goto L2a
            boolean r0 = r3 instanceof androidx.compose.runtime.RecomposeScopeImpl
            if (r0 == 0) goto L2a
            r0 = r2
            androidx.compose.runtime.RecomposeScopeImpl r0 = (androidx.compose.runtime.RecomposeScopeImpl) r0
            boolean r1 = r0.getValid()
            if (r1 == 0) goto L2c
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L2c
            androidx.compose.runtime.Anchor r2 = r0.getAnchor()
            androidx.compose.runtime.RecomposeScopeImpl r3 = (androidx.compose.runtime.RecomposeScopeImpl) r3
            androidx.compose.runtime.Anchor r3 = r3.getAnchor()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 == 0) goto L2a
            goto L2c
        L2a:
            r2 = 0
            goto L2d
        L2c:
            r2 = 1
        L2d:
            return r2
    }

    public static final int sameBits(int r1) {
            r0 = 1
            int r1 = bitsForSlot(r0, r1)
            return r1
    }
}
