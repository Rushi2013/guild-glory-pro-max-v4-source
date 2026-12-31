package androidx.compose.ui.modifier;
/* compiled from: ModifierLocalModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006H\u0090\u0002¢\u0006\u0002\b\u0007J$\u0010\b\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\t0\u0006H\u0090\u0002¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\t2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\t0\u00062\u0006\u0010\u000e\u001a\u0002H\tH\u0090\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/modifier/EmptyMap;", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "()V", "contains", "", "key", "Landroidx/compose/ui/modifier/ModifierLocal;", "contains$ui_release", "get", "T", "get$ui_release", "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;", "set", "", "value", "set$ui_release", "(Landroidx/compose/ui/modifier/ModifierLocal;Ljava/lang/Object;)Ljava/lang/Void;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EmptyMap extends androidx.compose.ui.modifier.ModifierLocalMap {
    public static final int $stable = 0;
    public static final androidx.compose.ui.modifier.EmptyMap INSTANCE = null;

    static {
            androidx.compose.ui.modifier.EmptyMap r0 = new androidx.compose.ui.modifier.EmptyMap
            r0.<init>()
            androidx.compose.ui.modifier.EmptyMap.INSTANCE = r0
            return
    }

    private EmptyMap() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public boolean contains$ui_release(androidx.compose.ui.modifier.ModifierLocal<?> r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    public <T> T get$ui_release(androidx.compose.ui.modifier.ModifierLocal<T> r2) {
            r1 = this;
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = ""
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }

    public <T> java.lang.Void set$ui_release(androidx.compose.ui.modifier.ModifierLocal<T> r1, T r2) {
            r0 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = ""
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalMap
    /* renamed from: set$ui_release  reason: collision with other method in class */
    public /* bridge */ /* synthetic */ void mo5281set$ui_release(androidx.compose.ui.modifier.ModifierLocal r1, java.lang.Object r2) {
            r0 = this;
            r0.set$ui_release(r1, r2)
            return
    }
}
