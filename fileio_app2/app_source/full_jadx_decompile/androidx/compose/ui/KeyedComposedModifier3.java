package androidx.compose.ui;
/* compiled from: ComposedModifier.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001Bb\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f\u0012\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0002\b\u000f¢\u0006\u0002\b\f¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/KeyedComposedModifier3;", "Landroidx/compose/ui/ComposedModifier;", "fqName", "", "key1", "", "key2", "key3", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "factory", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "getFqName", "()Ljava/lang/String;", "getKey1", "()Ljava/lang/Object;", "getKey2", "getKey3", "equals", "", "other", "hashCode", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class KeyedComposedModifier3 extends androidx.compose.ui.ComposedModifier {
    private final java.lang.String fqName;
    private final java.lang.Object key1;
    private final java.lang.Object key2;
    private final java.lang.Object key3;

    public KeyedComposedModifier3(java.lang.String r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r5, kotlin.jvm.functions.Function3<? super androidx.compose.ui.Modifier, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.ui.Modifier> r6) {
            r0 = this;
            r0.<init>(r5, r6)
            r0.fqName = r1
            r0.key1 = r2
            r0.key2 = r3
            r0.key3 = r4
            return
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof androidx.compose.ui.KeyedComposedModifier3
            if (r0 == 0) goto L30
            java.lang.String r0 = r2.fqName
            androidx.compose.ui.KeyedComposedModifier3 r3 = (androidx.compose.ui.KeyedComposedModifier3) r3
            java.lang.String r1 = r3.fqName
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r2.key1
            java.lang.Object r1 = r3.key1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r2.key2
            java.lang.Object r1 = r3.key2
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r2.key3
            java.lang.Object r3 = r3.key3
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r3 == 0) goto L30
            r3 = 1
            goto L31
        L30:
            r3 = 0
        L31:
            return r3
    }

    public final java.lang.String getFqName() {
            r1 = this;
            java.lang.String r0 = r1.fqName
            return r0
    }

    public final java.lang.Object getKey1() {
            r1 = this;
            java.lang.Object r0 = r1.key1
            return r0
    }

    public final java.lang.Object getKey2() {
            r1 = this;
            java.lang.Object r0 = r1.key2
            return r0
    }

    public final java.lang.Object getKey3() {
            r1 = this;
            java.lang.Object r0 = r1.key3
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.fqName
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Object r1 = r3.key1
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Object r1 = r3.key2
            if (r1 == 0) goto L1f
            int r1 = r1.hashCode()
            goto L20
        L1f:
            r1 = r2
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Object r1 = r3.key3
            if (r1 == 0) goto L2b
            int r2 = r1.hashCode()
        L2b:
            int r0 = r0 + r2
            return r0
    }
}
