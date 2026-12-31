package androidx.compose.material3;
/* compiled from: SnackbarHost.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/FadeInFadeOutState;", "T", "", "()V", "current", "getCurrent", "()Ljava/lang/Object;", "setCurrent", "(Ljava/lang/Object;)V", "items", "", "Landroidx/compose/material3/FadeInFadeOutAnimationItem;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "scope", "Landroidx/compose/runtime/RecomposeScope;", "getScope", "()Landroidx/compose/runtime/RecomposeScope;", "setScope", "(Landroidx/compose/runtime/RecomposeScope;)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FadeInFadeOutState<T> {
    private java.lang.Object current;
    private java.util.List<androidx.compose.material3.FadeInFadeOutAnimationItem<T>> items;
    private androidx.compose.runtime.RecomposeScope scope;

    public FadeInFadeOutState() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.current = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.items = r0
            return
    }

    public final java.lang.Object getCurrent() {
            r1 = this;
            java.lang.Object r0 = r1.current
            return r0
    }

    public final java.util.List<androidx.compose.material3.FadeInFadeOutAnimationItem<T>> getItems() {
            r1 = this;
            java.util.List<androidx.compose.material3.FadeInFadeOutAnimationItem<T>> r0 = r1.items
            return r0
    }

    public final androidx.compose.runtime.RecomposeScope getScope() {
            r1 = this;
            androidx.compose.runtime.RecomposeScope r0 = r1.scope
            return r0
    }

    public final void setCurrent(java.lang.Object r1) {
            r0 = this;
            r0.current = r1
            return
    }

    public final void setItems(java.util.List<androidx.compose.material3.FadeInFadeOutAnimationItem<T>> r1) {
            r0 = this;
            r0.items = r1
            return
    }

    public final void setScope(androidx.compose.runtime.RecomposeScope r1) {
            r0 = this;
            r0.scope = r1
            return
    }
}
