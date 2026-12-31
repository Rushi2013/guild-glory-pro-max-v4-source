package androidx.compose.ui;
/* compiled from: Modifier.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0002\u0010\u0004J\u001c\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000bH\u0016J\u001c\u0010\r\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000bH\u0016J\u0013\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J5\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u0002H\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\u00120\u0015H\u0016¢\u0006\u0002\u0010\u0016J5\u0010\u0017\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0013\u001a\u0002H\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00120\u0015H\u0016¢\u0006\u0002\u0010\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0014\u0010\u0003\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0002\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0006¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/CombinedModifier;", "Landroidx/compose/ui/Modifier;", "outer", "inner", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;)V", "getInner$ui_release", "()Landroidx/compose/ui/Modifier;", "getOuter$ui_release", "all", "", "predicate", "Lkotlin/Function1;", "Landroidx/compose/ui/Modifier$Element;", "any", "equals", "other", "", "foldIn", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "foldOut", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CombinedModifier implements androidx.compose.ui.Modifier {
    public static final int $stable = 0;
    private final androidx.compose.ui.Modifier inner;
    private final androidx.compose.ui.Modifier outer;

    static {
            return
    }

    public CombinedModifier(androidx.compose.ui.Modifier r1, androidx.compose.ui.Modifier r2) {
            r0 = this;
            r0.<init>()
            r0.outer = r1
            r0.inner = r2
            return
    }

    @Override // androidx.compose.ui.Modifier
    public boolean all(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r2) {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.outer
            boolean r0 = r0.all(r2)
            if (r0 == 0) goto L12
            androidx.compose.ui.Modifier r0 = r1.inner
            boolean r2 = r0.all(r2)
            if (r2 == 0) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            return r2
    }

    @Override // androidx.compose.ui.Modifier
    public boolean any(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r2) {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.outer
            boolean r0 = r0.any(r2)
            if (r0 != 0) goto L13
            androidx.compose.ui.Modifier r0 = r1.inner
            boolean r2 = r0.any(r2)
            if (r2 == 0) goto L11
            goto L13
        L11:
            r2 = 0
            goto L14
        L13:
            r2 = 1
        L14:
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.CombinedModifier
            if (r0 == 0) goto L1c
            androidx.compose.ui.Modifier r0 = r2.outer
            androidx.compose.ui.CombinedModifier r3 = (androidx.compose.ui.CombinedModifier) r3
            androidx.compose.ui.Modifier r1 = r3.outer
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L1c
            androidx.compose.ui.Modifier r0 = r2.inner
            androidx.compose.ui.Modifier r3 = r3.inner
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L1c
            r3 = 1
            goto L1d
        L1c:
            r3 = 0
        L1d:
            return r3
    }

    @Override // androidx.compose.ui.Modifier
    public <R> R foldIn(R r3, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r4) {
            r2 = this;
            androidx.compose.ui.Modifier r0 = r2.inner
            androidx.compose.ui.Modifier r1 = r2.outer
            java.lang.Object r3 = r1.foldIn(r3, r4)
            java.lang.Object r3 = r0.foldIn(r3, r4)
            return r3
    }

    @Override // androidx.compose.ui.Modifier
    public <R> R foldOut(R r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r4) {
            r2 = this;
            androidx.compose.ui.Modifier r0 = r2.outer
            androidx.compose.ui.Modifier r1 = r2.inner
            java.lang.Object r3 = r1.foldOut(r3, r4)
            java.lang.Object r3 = r0.foldOut(r3, r4)
            return r3
    }

    public final androidx.compose.ui.Modifier getInner$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.inner
            return r0
    }

    public final androidx.compose.ui.Modifier getOuter$ui_release() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.outer
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.Modifier r0 = r2.outer
            int r0 = r0.hashCode()
            androidx.compose.ui.Modifier r1 = r2.inner
            int r1 = r1.hashCode()
            int r1 = r1 * 31
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "["
            r0.<init>(r1)
            androidx.compose.ui.CombinedModifier$toString$1 r1 = androidx.compose.ui.CombinedModifier$toString$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.String r2 = ""
            java.lang.Object r1 = r3.foldIn(r2, r1)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 93
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
