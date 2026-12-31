package androidx.compose.ui.modifier;
/* compiled from: ModifierLocalModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0090\u0002¢\u0006\u0002\b\fJ&\u0010\r\u001a\u0004\u0018\u0001H\u000e\"\u0004\b\u0000\u0010\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u000bH\u0090\u0002¢\u0006\u0004\b\u000f\u0010\u0010J,\u0010\u0011\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u000b2\u0006\u0010\u0013\u001a\u0002H\u000eH\u0090\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/modifier/BackwardsCompatLocalMap;", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "element", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "(Landroidx/compose/ui/modifier/ModifierLocalProvider;)V", "getElement", "()Landroidx/compose/ui/modifier/ModifierLocalProvider;", "setElement", "contains", "", "key", "Landroidx/compose/ui/modifier/ModifierLocal;", "contains$ui_release", "get", "T", "get$ui_release", "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;", "set", "", "value", "set$ui_release", "(Landroidx/compose/ui/modifier/ModifierLocal;Ljava/lang/Object;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BackwardsCompatLocalMap extends androidx.compose.ui.modifier.ModifierLocalMap {
    public static final int $stable = 8;
    private androidx.compose.ui.modifier.ModifierLocalProvider<?> element;

    static {
            return
    }

    public BackwardsCompatLocalMap(androidx.compose.ui.modifier.ModifierLocalProvider<?> r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.element = r2
            return
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public boolean contains$ui_release(androidx.compose.ui.modifier.ModifierLocal<?> r2) {
            r1 = this;
            androidx.compose.ui.modifier.ModifierLocalProvider<?> r0 = r1.element
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = r0.getKey()
            if (r2 != r0) goto La
            r2 = 1
            goto Lb
        La:
            r2 = 0
        Lb:
            return r2
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public <T> T get$ui_release(androidx.compose.ui.modifier.ModifierLocal<T> r2) {
            r1 = this;
            androidx.compose.ui.modifier.ModifierLocalProvider<?> r0 = r1.element
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = r0.getKey()
            if (r2 != r0) goto La
            r2 = 1
            goto Lb
        La:
            r2 = 0
        Lb:
            if (r2 != 0) goto L12
            java.lang.String r2 = "Check failed."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
        L12:
            androidx.compose.ui.modifier.ModifierLocalProvider<?> r2 = r1.element
            java.lang.Object r2 = r2.getValue()
            return r2
    }

    public final androidx.compose.ui.modifier.ModifierLocalProvider<?> getElement() {
            r1 = this;
            androidx.compose.ui.modifier.ModifierLocalProvider<?> r0 = r1.element
            return r0
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    /* renamed from: set$ui_release */
    public <T> void mo5281set$ui_release(androidx.compose.ui.modifier.ModifierLocal<T> r1, T r2) {
            r0 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Set is not allowed on a backwards compat provider"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public final void setElement(androidx.compose.ui.modifier.ModifierLocalProvider<?> r1) {
            r0 = this;
            r0.element = r1
            return
    }
}
