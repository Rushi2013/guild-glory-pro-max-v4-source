package androidx.compose.foundation;
/* compiled from: AndroidExternalSurface.android.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\"\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fJ\u001e\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fJ\u000e\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000bJu\u0010\b\u001a\u00020\u00132f\u0010\b\u001ab\b\u0001\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\t¢\u0006\u0002\b\u0015H\u0016¢\u0006\u0002\u0010 JO\u0010!\u001a\u00020\u0013*\u00020\u000b2A\u0010!\u001a=\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00130\u0018¢\u0006\u0002\b\u0015H\u0016J%\u0010\"\u001a\u00020\u0013*\u00020\u000b2\u0017\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u001a¢\u0006\u0002\b\u0015H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000Rr\u0010\b\u001ad\b\u0001\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\t¢\u0006\u0002\b\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016RK\u0010\u0017\u001a?\u0012\u0004\u0012\u00020\u000b\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0018¢\u0006\u0002\b\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u001a¢\u0006\u0002\b\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006#"}, d2 = {"Landroidx/compose/foundation/BaseAndroidExternalSurfaceState;", "Landroidx/compose/foundation/AndroidExternalSurfaceScope;", "Landroidx/compose/foundation/SurfaceScope;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Lkotlinx/coroutines/CoroutineScope;)V", "job", "Lkotlinx/coroutines/Job;", "onSurface", "Lkotlin/Function5;", "Landroidx/compose/foundation/SurfaceCoroutineScope;", "Landroid/view/Surface;", "Lkotlin/ParameterName;", "name", "surface", "", "width", "height", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/jvm/functions/Function5;", "onSurfaceChanged", "Lkotlin/Function3;", "onSurfaceDestroyed", "Lkotlin/Function1;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "dispatchSurfaceChanged", "dispatchSurfaceCreated", "dispatchSurfaceDestroyed", "(Lkotlin/jvm/functions/Function5;)V", "onChanged", "onDestroyed", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
abstract class BaseAndroidExternalSurfaceState implements androidx.compose.foundation.AndroidExternalSurfaceScope, androidx.compose.foundation.SurfaceScope {
    private kotlinx.coroutines.Job job;
    private kotlin.jvm.functions.Function5<? super androidx.compose.foundation.SurfaceCoroutineScope, ? super android.view.Surface, ? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> onSurface;
    private kotlin.jvm.functions.Function3<? super android.view.Surface, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> onSurfaceChanged;
    private kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> onSurfaceDestroyed;
    private final kotlinx.coroutines.CoroutineScope scope;

    public BaseAndroidExternalSurfaceState(kotlinx.coroutines.CoroutineScope r1) {
            r0 = this;
            r0.<init>()
            r0.scope = r1
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.Job access$getJob$p(androidx.compose.foundation.BaseAndroidExternalSurfaceState r0) {
            kotlinx.coroutines.Job r0 = r0.job
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function5 access$getOnSurface$p(androidx.compose.foundation.BaseAndroidExternalSurfaceState r0) {
            kotlin.jvm.functions.Function5<? super androidx.compose.foundation.SurfaceCoroutineScope, ? super android.view.Surface, ? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r0.onSurface
            return r0
    }

    public final void dispatchSurfaceChanged(android.view.Surface r2, int r3, int r4) {
            r1 = this;
            kotlin.jvm.functions.Function3<? super android.view.Surface, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r0 = r1.onSurfaceChanged
            if (r0 == 0) goto Lf
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.invoke(r2, r3, r4)
        Lf:
            return
    }

    public final void dispatchSurfaceCreated(android.view.Surface r11, int r12, int r13) {
            r10 = this;
            kotlin.jvm.functions.Function5<? super androidx.compose.foundation.SurfaceCoroutineScope, ? super android.view.Surface, ? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r0 = r10.onSurface
            if (r0 == 0) goto L1f
            kotlinx.coroutines.CoroutineScope r1 = r10.scope
            kotlinx.coroutines.CoroutineStart r3 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1 r0 = new androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1
            r9 = 0
            r4 = r0
            r5 = r10
            r6 = r11
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 1
            r6 = 0
            r2 = 0
            kotlinx.coroutines.Job r11 = kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            r10.job = r11
        L1f:
            return
    }

    public final void dispatchSurfaceDestroyed(android.view.Surface r3) {
            r2 = this;
            kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> r0 = r2.onSurfaceDestroyed
            if (r0 == 0) goto L7
            r0.invoke(r3)
        L7:
            kotlinx.coroutines.Job r3 = r2.job
            r0 = 0
            if (r3 == 0) goto L10
            r1 = 1
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r3, r0, r1, r0)
        L10:
            r2.job = r0
            return
    }

    public final kotlinx.coroutines.CoroutineScope getScope() {
            r1 = this;
            kotlinx.coroutines.CoroutineScope r0 = r1.scope
            return r0
    }

    @Override // androidx.compose.foundation.SurfaceScope
    public void onChanged(android.view.Surface r1, kotlin.jvm.functions.Function3<? super android.view.Surface, ? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.onSurfaceChanged = r2
            return
    }

    @Override // androidx.compose.foundation.SurfaceScope
    public void onDestroyed(android.view.Surface r1, kotlin.jvm.functions.Function1<? super android.view.Surface, kotlin.Unit> r2) {
            r0 = this;
            r0.onSurfaceDestroyed = r2
            return
    }

    @Override // androidx.compose.foundation.AndroidExternalSurfaceScope
    public void onSurface(kotlin.jvm.functions.Function5<? super androidx.compose.foundation.SurfaceCoroutineScope, ? super android.view.Surface, ? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r1) {
            r0 = this;
            r0.onSurface = r1
            return
    }
}
