package androidx.compose.foundation.lazy;
/* compiled from: LazyListItemProvider.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\tH\u0001¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"rememberLazyListItemProviderLambda", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Lkotlin/jvm/functions/Function0;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListItemProviderKt {
    public static final kotlin.jvm.functions.Function0<androidx.compose.foundation.lazy.LazyListItemProvider> rememberLazyListItemProviderLambda(androidx.compose.foundation.lazy.LazyListState r3, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.LazyListScope, kotlin.Unit> r4, androidx.compose.runtime.Composer r5, int r6) {
            java.lang.String r0 = "C(rememberLazyListItemProviderLambda)P(1)44@1787L29,45@1828L679:LazyListItemProvider.kt#428nma"
            r1 = -343736148(0xffffffffeb8300ac, float:-3.167449E26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.foundation.lazy.rememberLazyListItemProviderLambda (LazyListItemProvider.kt:43)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r6, r0, r2)
        L14:
            int r0 = r6 >> 3
            r0 = r0 & 14
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r4, r5, r0)
            r0 = 464137073(0x1baa2b71, float:2.8152214E-22)
            java.lang.String r1 = "CC(remember):LazyListItemProvider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r1)
            r0 = r6 & 14
            r0 = r0 ^ 6
            r1 = 4
            if (r0 <= r1) goto L31
            boolean r0 = r5.changed(r3)
            if (r0 != 0) goto L35
        L31:
            r6 = r6 & 6
            if (r6 != r1) goto L37
        L35:
            r6 = 1
            goto L38
        L37:
            r6 = 0
        L38:
            java.lang.Object r0 = r5.rememberedValue()
            if (r6 != 0) goto L46
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L74
        L46:
            androidx.compose.foundation.lazy.LazyItemScopeImpl r6 = new androidx.compose.foundation.lazy.LazyItemScopeImpl
            r6.<init>()
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
            androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1 r1 = new androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$intervalContentState$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r4 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r0, r1)
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.referentialEqualityPolicy()
            androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1 r1 = new androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$itemProviderState$1
            r1.<init>(r4, r3, r6)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r3 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r0, r1)
            androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1 r4 = new androidx.compose.foundation.lazy.LazyListItemProviderKt$rememberLazyListItemProviderLambda$1$1
            r4.<init>(r3)
            r0 = r4
            kotlin.reflect.KProperty0 r0 = (kotlin.reflect.KProperty0) r0
            r5.updateRememberedValue(r0)
        L74:
            kotlin.reflect.KProperty0 r0 = (kotlin.reflect.KProperty0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L82
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L82:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            return r0
    }
}
