package androidx.compose.runtime.tooling;
/* compiled from: CompositionObserver.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"observe", "Landroidx/compose/runtime/tooling/CompositionObserverHandle;", "Landroidx/compose/runtime/Composition;", "observer", "Landroidx/compose/runtime/tooling/CompositionObserver;", "Landroidx/compose/runtime/RecomposeScope;", "Landroidx/compose/runtime/tooling/RecomposeScopeObserver;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CompositionObserverKt {
    public static final androidx.compose.runtime.tooling.CompositionObserverHandle observe(androidx.compose.runtime.Composition r1, androidx.compose.runtime.tooling.CompositionObserver r2) {
            androidx.compose.runtime.CompositionServiceKey r0 = androidx.compose.runtime.CompositionKt.getCompositionImplServiceKey()
            java.lang.Object r1 = androidx.compose.runtime.CompositionKt.getCompositionService(r1, r0)
            androidx.compose.runtime.CompositionImpl r1 = (androidx.compose.runtime.CompositionImpl) r1
            if (r1 == 0) goto L11
            androidx.compose.runtime.tooling.CompositionObserverHandle r1 = r1.observe$runtime_release(r2)
            goto L12
        L11:
            r1 = 0
        L12:
            return r1
    }

    public static final androidx.compose.runtime.tooling.CompositionObserverHandle observe(androidx.compose.runtime.RecomposeScope r1, androidx.compose.runtime.tooling.RecomposeScopeObserver r2) {
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.compose.runtime.RecomposeScopeImpl r1 = (androidx.compose.runtime.RecomposeScopeImpl) r1
            androidx.compose.runtime.tooling.CompositionObserverHandle r1 = r1.observe$runtime_release(r2)
            return r1
    }
}
