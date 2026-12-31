package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.android.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0014H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u001e\u0010\"\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0$H\u0016J\u0018\u0010%\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010'\u001a\u00020&H\u0016J\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001bH\u0016J\b\u0010+\u001a\u00020\u001eH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006,"}, d2 = {"Landroidx/compose/foundation/layout/InsetsListener;", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Ljava/lang/Runnable;", "Landroidx/core/view/OnApplyWindowInsetsListener;", "Landroid/view/View$OnAttachStateChangeListener;", "composeInsets", "Landroidx/compose/foundation/layout/WindowInsetsHolder;", "(Landroidx/compose/foundation/layout/WindowInsetsHolder;)V", "getComposeInsets", "()Landroidx/compose/foundation/layout/WindowInsetsHolder;", "prepared", "", "getPrepared", "()Z", "setPrepared", "(Z)V", "runningAnimation", "getRunningAnimation", "setRunningAnimation", "savedInsets", "Landroidx/core/view/WindowInsetsCompat;", "getSavedInsets", "()Landroidx/core/view/WindowInsetsCompat;", "setSavedInsets", "(Landroidx/core/view/WindowInsetsCompat;)V", "onApplyWindowInsets", "view", "Landroid/view/View;", "insets", "onEnd", "", "animation", "Landroidx/core/view/WindowInsetsAnimationCompat;", "onPrepare", "onProgress", "runningAnimations", "", "onStart", "Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;", "bounds", "onViewAttachedToWindow", "onViewDetachedFromWindow", "v", "run", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class InsetsListener extends androidx.core.view.WindowInsetsAnimationCompat.Callback implements java.lang.Runnable, androidx.core.view.OnApplyWindowInsetsListener, android.view.View.OnAttachStateChangeListener {
    private final androidx.compose.foundation.layout.WindowInsetsHolder composeInsets;
    private boolean prepared;
    private boolean runningAnimation;
    private androidx.core.view.WindowInsetsCompat savedInsets;

    public InsetsListener(androidx.compose.foundation.layout.WindowInsetsHolder r2) {
            r1 = this;
            boolean r0 = r2.getConsumes()
            r0 = r0 ^ 1
            r1.<init>(r0)
            r1.composeInsets = r2
            return
    }

    public final androidx.compose.foundation.layout.WindowInsetsHolder getComposeInsets() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsetsHolder r0 = r1.composeInsets
            return r0
    }

    public final boolean getPrepared() {
            r1 = this;
            boolean r0 = r1.prepared
            return r0
    }

    public final boolean getRunningAnimation() {
            r1 = this;
            boolean r0 = r1.runningAnimation
            return r0
    }

    public final androidx.core.view.WindowInsetsCompat getSavedInsets() {
            r1 = this;
            androidx.core.view.WindowInsetsCompat r0 = r1.savedInsets
            return r0
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View r4, androidx.core.view.WindowInsetsCompat r5) {
            r3 = this;
            r3.savedInsets = r5
            androidx.compose.foundation.layout.WindowInsetsHolder r0 = r3.composeInsets
            r0.updateImeAnimationTarget(r5)
            boolean r0 = r3.prepared
            if (r0 == 0) goto L18
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 != r1) goto L29
            r0 = r3
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r4.post(r0)
            goto L29
        L18:
            boolean r4 = r3.runningAnimation
            if (r4 != 0) goto L29
            androidx.compose.foundation.layout.WindowInsetsHolder r4 = r3.composeInsets
            r4.updateImeAnimationSource(r5)
            androidx.compose.foundation.layout.WindowInsetsHolder r4 = r3.composeInsets
            r0 = 2
            r1 = 0
            r2 = 0
            androidx.compose.foundation.layout.WindowInsetsHolder.update$default(r4, r5, r2, r0, r1)
        L29:
            androidx.compose.foundation.layout.WindowInsetsHolder r4 = r3.composeInsets
            boolean r4 = r4.getConsumes()
            if (r4 == 0) goto L33
            androidx.core.view.WindowInsetsCompat r5 = androidx.core.view.WindowInsetsCompat.CONSUMED
        L33:
            return r5
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onEnd(androidx.core.view.WindowInsetsAnimationCompat r7) {
            r6 = this;
            r0 = 0
            r6.prepared = r0
            r6.runningAnimation = r0
            androidx.core.view.WindowInsetsCompat r1 = r6.savedInsets
            long r2 = r7.getDurationMillis()
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r3 = 0
            if (r2 == 0) goto L24
            if (r1 == 0) goto L24
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r6.composeInsets
            r2.updateImeAnimationSource(r1)
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r6.composeInsets
            r2.updateImeAnimationTarget(r1)
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r6.composeInsets
            r4 = 2
            androidx.compose.foundation.layout.WindowInsetsHolder.update$default(r2, r1, r0, r4, r3)
        L24:
            r6.savedInsets = r3
            super.onEnd(r7)
            return
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onPrepare(androidx.core.view.WindowInsetsAnimationCompat r2) {
            r1 = this;
            r0 = 1
            r1.prepared = r0
            r1.runningAnimation = r0
            super.onPrepare(r2)
            return
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public androidx.core.view.WindowInsetsCompat onProgress(androidx.core.view.WindowInsetsCompat r4, java.util.List<androidx.core.view.WindowInsetsAnimationCompat> r5) {
            r3 = this;
            androidx.compose.foundation.layout.WindowInsetsHolder r5 = r3.composeInsets
            r0 = 2
            r1 = 0
            r2 = 0
            androidx.compose.foundation.layout.WindowInsetsHolder.update$default(r5, r4, r2, r0, r1)
            androidx.compose.foundation.layout.WindowInsetsHolder r5 = r3.composeInsets
            boolean r5 = r5.getConsumes()
            if (r5 == 0) goto L12
            androidx.core.view.WindowInsetsCompat r4 = androidx.core.view.WindowInsetsCompat.CONSUMED
        L12:
            return r4
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat onStart(androidx.core.view.WindowInsetsAnimationCompat r2, androidx.core.view.WindowInsetsAnimationCompat.BoundsCompat r3) {
            r1 = this;
            r0 = 0
            r1.prepared = r0
            androidx.core.view.WindowInsetsAnimationCompat$BoundsCompat r2 = super.onStart(r2, r3)
            return r2
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            r1.requestApplyInsets()
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // java.lang.Runnable
    public void run() {
            r5 = this;
            boolean r0 = r5.prepared
            if (r0 == 0) goto L1b
            r0 = 0
            r5.prepared = r0
            r5.runningAnimation = r0
            androidx.core.view.WindowInsetsCompat r1 = r5.savedInsets
            if (r1 == 0) goto L1b
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r5.composeInsets
            r2.updateImeAnimationSource(r1)
            androidx.compose.foundation.layout.WindowInsetsHolder r2 = r5.composeInsets
            r3 = 2
            r4 = 0
            androidx.compose.foundation.layout.WindowInsetsHolder.update$default(r2, r1, r0, r3, r4)
            r5.savedInsets = r4
        L1b:
            return
    }

    public final void setPrepared(boolean r1) {
            r0 = this;
            r0.prepared = r1
            return
    }

    public final void setRunningAnimation(boolean r1) {
            r0 = this;
            r0.runningAnimation = r1
            return
    }

    public final void setSavedInsets(androidx.core.view.WindowInsetsCompat r1) {
            r0 = this;
            r0.savedInsets = r1
            return
    }
}
