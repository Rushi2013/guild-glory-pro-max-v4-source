package androidx.compose.foundation;
/* compiled from: AndroidExternalSurface.android.kt */
@kotlin.Metadata(d1 = {"\u0000?\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003JP\u0010\b\u001a\u00020\t*\u00020\n2A\u0010\b\u001a=\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0002\b\u0011H\u0096\u0001J&\u0010\u0012\u001a\u00020\t*\u00020\n2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\t0\u0013¢\u0006\u0002\b\u0011H\u0096\u0001R\u0012\u0010\u0004\u001a\u00020\u0005X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"androidx/compose/foundation/BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1", "Landroidx/compose/foundation/SurfaceCoroutineScope;", "Landroidx/compose/foundation/SurfaceScope;", "Lkotlinx/coroutines/CoroutineScope;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "onChanged", "", "Landroid/view/Surface;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "width", "height", "Lkotlin/ExtensionFunctionType;", "onDestroyed", "Lkotlin/Function1;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1 implements androidx.compose.foundation.SurfaceCoroutineScope, androidx.compose.foundation.SurfaceScope, kotlinx.coroutines.CoroutineScope {
    private final /* synthetic */ androidx.compose.foundation.BaseAndroidExternalSurfaceState $$delegate_0;
    private final /* synthetic */ kotlinx.coroutines.CoroutineScope $$delegate_1;

    BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1(androidx.compose.foundation.BaseAndroidExternalSurfaceState r1, kotlinx.coroutines.CoroutineScope r2) {
            r0 = this;
            r0.<init>()
            r0.$$delegate_0 = r1
            r0.$$delegate_1 = r2
            return
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public kotlin.coroutines.CoroutineContext getCoroutineContext() {
            r1 = this;
            kotlinx.coroutines.CoroutineScope r0 = r1.$$delegate_1
            kotlin.coroutines.CoroutineContext r0 = r0.getCoroutineContext()
            return r0
    }

    @Override // androidx.compose.foundation.SurfaceScope
    public void onChanged(android.view.Surface r2, kotlin.jvm.functions.Function3<? super android.view.Surface, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.foundation.BaseAndroidExternalSurfaceState r0 = r1.$$delegate_0
            r0.onChanged(r2, r3)
            return
    }

    @Override // androidx.compose.foundation.SurfaceScope
    public void onDestroyed(android.view.Surface r2, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.foundation.BaseAndroidExternalSurfaceState r0 = r1.$$delegate_0
            r0.onDestroyed(r2, r3)
            return
    }
}
