package androidx.compose.material.ripple;
/* compiled from: RippleContainer.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J0\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006H\u0014J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006H\u0014J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\n\u0010\u001a\u001a\u00020\u000f*\u00020\u001bJ\n\u0010\u001c\u001a\u00020\f*\u00020\u001bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Landroidx/compose/material/ripple/RippleContainer;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "MaxRippleHosts", "", "nextHostIndex", "rippleHostMap", "Landroidx/compose/material/ripple/RippleHostMap;", "rippleHosts", "", "Landroidx/compose/material/ripple/RippleHostView;", "unusedRippleHosts", "onLayout", "", "changed", "", "l", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "requestLayout", "disposeRippleIfNeeded", "Landroidx/compose/material/ripple/RippleHostKey;", "getRippleHostView", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleContainer extends android.view.ViewGroup {
    public static final int $stable = 8;
    private final int MaxRippleHosts;
    private int nextHostIndex;
    private final androidx.compose.material.ripple.RippleHostMap rippleHostMap;
    private final java.util.List<androidx.compose.material.ripple.RippleHostView> rippleHosts;
    private final java.util.List<androidx.compose.material.ripple.RippleHostView> unusedRippleHosts;

    static {
            return
    }

    public RippleContainer(android.content.Context r4) {
            r3 = this;
            r3.<init>(r4)
            r0 = 5
            r3.MaxRippleHosts = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r3.rippleHosts = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            r3.unusedRippleHosts = r1
            androidx.compose.material.ripple.RippleHostMap r2 = new androidx.compose.material.ripple.RippleHostMap
            r2.<init>()
            r3.rippleHostMap = r2
            r2 = 0
            r3.setClipChildren(r2)
            androidx.compose.material.ripple.RippleHostView r2 = new androidx.compose.material.ripple.RippleHostView
            r2.<init>(r4)
            r4 = r2
            android.view.View r4 = (android.view.View) r4
            r3.addView(r4)
            r0.add(r2)
            r1.add(r2)
            r4 = 1
            r3.nextHostIndex = r4
            int r0 = androidx.compose.ui.R.id.hide_in_inspector_tag
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.setTag(r0, r4)
            return
    }

    public final void disposeRippleIfNeeded(androidx.compose.material.ripple.RippleHostKey r3) {
            r2 = this;
            r3.onResetRippleHostView()
            androidx.compose.material.ripple.RippleHostMap r0 = r2.rippleHostMap
            androidx.compose.material.ripple.RippleHostView r0 = r0.get(r3)
            if (r0 == 0) goto L18
            r0.disposeRipple()
            androidx.compose.material.ripple.RippleHostMap r1 = r2.rippleHostMap
            r1.remove(r3)
            java.util.List<androidx.compose.material.ripple.RippleHostView> r3 = r2.unusedRippleHosts
            r3.add(r0)
        L18:
            return
    }

    public final androidx.compose.material.ripple.RippleHostView getRippleHostView(androidx.compose.material.ripple.RippleHostKey r4) {
            r3 = this;
            androidx.compose.material.ripple.RippleHostMap r0 = r3.rippleHostMap
            androidx.compose.material.ripple.RippleHostView r0 = r0.get(r4)
            if (r0 == 0) goto L9
            return r0
        L9:
            java.util.List<androidx.compose.material.ripple.RippleHostView> r0 = r3.unusedRippleHosts
            java.lang.Object r0 = kotlin.collections.CollectionsKt.removeFirstOrNull(r0)
            androidx.compose.material.ripple.RippleHostView r0 = (androidx.compose.material.ripple.RippleHostView) r0
            if (r0 != 0) goto L61
            int r0 = r3.nextHostIndex
            java.util.List<androidx.compose.material.ripple.RippleHostView> r1 = r3.rippleHosts
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            if (r0 <= r1) goto L34
            androidx.compose.material.ripple.RippleHostView r0 = new androidx.compose.material.ripple.RippleHostView
            android.content.Context r1 = r3.getContext()
            r0.<init>(r1)
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            r3.addView(r1)
            java.util.List<androidx.compose.material.ripple.RippleHostView> r1 = r3.rippleHosts
            java.util.Collection r1 = (java.util.Collection) r1
            r1.add(r0)
            goto L51
        L34:
            java.util.List<androidx.compose.material.ripple.RippleHostView> r0 = r3.rippleHosts
            int r1 = r3.nextHostIndex
            java.lang.Object r0 = r0.get(r1)
            androidx.compose.material.ripple.RippleHostView r0 = (androidx.compose.material.ripple.RippleHostView) r0
            androidx.compose.material.ripple.RippleHostMap r1 = r3.rippleHostMap
            androidx.compose.material.ripple.RippleHostKey r1 = r1.get(r0)
            if (r1 == 0) goto L51
            r1.onResetRippleHostView()
            androidx.compose.material.ripple.RippleHostMap r2 = r3.rippleHostMap
            r2.remove(r1)
            r0.disposeRipple()
        L51:
            int r1 = r3.nextHostIndex
            int r2 = r3.MaxRippleHosts
            int r2 = r2 + (-1)
            if (r1 >= r2) goto L5e
            int r1 = r1 + 1
            r3.nextHostIndex = r1
            goto L61
        L5e:
            r1 = 0
            r3.nextHostIndex = r1
        L61:
            androidx.compose.material.ripple.RippleHostMap r1 = r3.rippleHostMap
            r1.set(r4, r0)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            return
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
            r0 = this;
            r1 = 0
            r0.setMeasuredDimension(r1, r1)
            return
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
            r0 = this;
            return
    }
}
