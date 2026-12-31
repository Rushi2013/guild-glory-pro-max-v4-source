package androidx.compose.ui.modifier;
/* compiled from: ModifierLocalModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0006\u0010\u0000\u001a\u00020\u0001\u001a?\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00032\u001a\u0010\u0005\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0006\"\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0007\u001a\u001a\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\u0003\u001a)\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0005\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0006\"\u0006\u0012\u0002\b\u00030\u0003H\u0007¢\u0006\u0002\u0010\n\u001aA\u0010\u0000\u001a\u00020\u000122\u0010\u000b\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\r0\f0\u0006\"\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0002\u0010\u000e\u001ao\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u000f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\r0\f2\u0016\u0010\u0010\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\r0\f22\u0010\u000b\u001a\u001a\u0012\u0016\b\u0001\u0012\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\r0\f0\u0006\"\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u0011\u001a&\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\b2\u0018\u0010\u0012\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u0003\u0012\u0004\u0012\u0002H\b0\f¨\u0006\u0013"}, d2 = {"modifierLocalMapOf", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "key1", "Landroidx/compose/ui/modifier/ModifierLocal;", "key2", "keys", "", "(Landroidx/compose/ui/modifier/ModifierLocal;Landroidx/compose/ui/modifier/ModifierLocal;[Landroidx/compose/ui/modifier/ModifierLocal;)Landroidx/compose/ui/modifier/ModifierLocalMap;", "T", "key", "([Landroidx/compose/ui/modifier/ModifierLocal;)Landroidx/compose/ui/modifier/ModifierLocalMap;", "entries", "Lkotlin/Pair;", "", "([Lkotlin/Pair;)Landroidx/compose/ui/modifier/ModifierLocalMap;", "entry1", "entry2", "(Lkotlin/Pair;Lkotlin/Pair;[Lkotlin/Pair;)Landroidx/compose/ui/modifier/ModifierLocalMap;", "entry", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ModifierLocalModifierNodeKt {
    public static final androidx.compose.ui.modifier.ModifierLocalMap modifierLocalMapOf() {
            androidx.compose.ui.modifier.EmptyMap r0 = androidx.compose.ui.modifier.EmptyMap.INSTANCE
            androidx.compose.ui.modifier.ModifierLocalMap r0 = (androidx.compose.ui.modifier.ModifierLocalMap) r0
            return r0
    }

    public static final <T> androidx.compose.ui.modifier.ModifierLocalMap modifierLocalMapOf(androidx.compose.ui.modifier.ModifierLocal<T> r1) {
            androidx.compose.ui.modifier.SingleLocalMap r0 = new androidx.compose.ui.modifier.SingleLocalMap
            r0.<init>(r1)
            androidx.compose.ui.modifier.ModifierLocalMap r0 = (androidx.compose.ui.modifier.ModifierLocalMap) r0
            return r0
    }

    public static final androidx.compose.ui.modifier.ModifierLocalMap modifierLocalMapOf(androidx.compose.ui.modifier.ModifierLocal<?> r6, androidx.compose.ui.modifier.ModifierLocal<?> r7, androidx.compose.ui.modifier.ModifierLocal<?>... r8) {
            r0 = 0
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r0)
            kotlin.jvm.internal.SpreadBuilder r1 = new kotlin.jvm.internal.SpreadBuilder
            r2 = 2
            r1.<init>(r2)
            kotlin.Pair r7 = kotlin.TuplesKt.to(r7, r0)
            r1.add(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            int r2 = r8.length
            r7.<init>(r2)
            java.util.Collection r7 = (java.util.Collection) r7
            int r2 = r8.length
            r3 = 0
            r4 = r3
        L1d:
            if (r4 >= r2) goto L2b
            r5 = r8[r4]
            kotlin.Pair r5 = kotlin.TuplesKt.to(r5, r0)
            r7.add(r5)
            int r4 = r4 + 1
            goto L1d
        L2b:
            java.util.List r7 = (java.util.List) r7
            java.util.Collection r7 = (java.util.Collection) r7
            kotlin.Pair[] r8 = new kotlin.Pair[r3]
            java.lang.Object[] r7 = r7.toArray(r8)
            r1.addSpread(r7)
            int r7 = r1.size()
            kotlin.Pair[] r7 = new kotlin.Pair[r7]
            java.lang.Object[] r7 = r1.toArray(r7)
            kotlin.Pair[] r7 = (kotlin.Pair[]) r7
            androidx.compose.ui.modifier.MultiLocalMap r8 = new androidx.compose.ui.modifier.MultiLocalMap
            r8.<init>(r6, r7)
            androidx.compose.ui.modifier.ModifierLocalMap r8 = (androidx.compose.ui.modifier.ModifierLocalMap) r8
            return r8
    }

    public static final <T> androidx.compose.ui.modifier.ModifierLocalMap modifierLocalMapOf(kotlin.Pair<? extends androidx.compose.ui.modifier.ModifierLocal<T>, ? extends T> r2) {
            androidx.compose.ui.modifier.SingleLocalMap r0 = new androidx.compose.ui.modifier.SingleLocalMap
            java.lang.Object r1 = r2.getFirst()
            androidx.compose.ui.modifier.ModifierLocal r1 = (androidx.compose.ui.modifier.ModifierLocal) r1
            r0.<init>(r1)
            java.lang.Object r1 = r2.getFirst()
            androidx.compose.ui.modifier.ModifierLocal r1 = (androidx.compose.ui.modifier.ModifierLocal) r1
            java.lang.Object r2 = r2.getSecond()
            r0.mo5281set$ui_release(r1, r2)
            androidx.compose.ui.modifier.ModifierLocalMap r0 = (androidx.compose.ui.modifier.ModifierLocalMap) r0
            return r0
    }

    public static final androidx.compose.ui.modifier.ModifierLocalMap modifierLocalMapOf(kotlin.Pair<? extends androidx.compose.ui.modifier.ModifierLocal<?>, ? extends java.lang.Object> r3, kotlin.Pair<? extends androidx.compose.ui.modifier.ModifierLocal<?>, ? extends java.lang.Object> r4, kotlin.Pair<? extends androidx.compose.ui.modifier.ModifierLocal<?>, ? extends java.lang.Object>... r5) {
            androidx.compose.ui.modifier.MultiLocalMap r0 = new androidx.compose.ui.modifier.MultiLocalMap
            kotlin.jvm.internal.SpreadBuilder r1 = new kotlin.jvm.internal.SpreadBuilder
            r2 = 2
            r1.<init>(r2)
            r1.add(r4)
            r1.addSpread(r5)
            int r4 = r1.size()
            kotlin.Pair[] r4 = new kotlin.Pair[r4]
            java.lang.Object[] r4 = r1.toArray(r4)
            kotlin.Pair[] r4 = (kotlin.Pair[]) r4
            r0.<init>(r3, r4)
            androidx.compose.ui.modifier.ModifierLocalMap r0 = (androidx.compose.ui.modifier.ModifierLocalMap) r0
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use a different overloaded version of this function")
    public static final /* synthetic */ androidx.compose.ui.modifier.ModifierLocalMap modifierLocalMapOf(androidx.compose.ui.modifier.ModifierLocal... r8) {
            int r0 = r8.length
            if (r0 == 0) goto L61
            r1 = 1
            if (r0 == r1) goto L52
            java.lang.Object r0 = kotlin.collections.ArraysKt.first(r8)
            r2 = 0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            java.util.List r8 = kotlin.collections.ArraysKt.drop(r8, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r8.size()
            r1.<init>(r3)
            int r3 = r8.size()
            r4 = 0
            r5 = r4
        L22:
            if (r5 >= r3) goto L37
            java.lang.Object r6 = r8.get(r5)
            r7 = r1
            java.util.Collection r7 = (java.util.Collection) r7
            androidx.compose.ui.modifier.ModifierLocal r6 = (androidx.compose.ui.modifier.ModifierLocal) r6
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r2)
            r7.add(r6)
            int r5 = r5 + 1
            goto L22
        L37:
            java.util.List r1 = (java.util.List) r1
            java.util.Collection r1 = (java.util.Collection) r1
            kotlin.Pair[] r8 = new kotlin.Pair[r4]
            java.lang.Object[] r8 = r1.toArray(r8)
            kotlin.Pair[] r8 = (kotlin.Pair[]) r8
            int r1 = r8.length
            java.lang.Object[] r8 = java.util.Arrays.copyOf(r8, r1)
            kotlin.Pair[] r8 = (kotlin.Pair[]) r8
            androidx.compose.ui.modifier.MultiLocalMap r1 = new androidx.compose.ui.modifier.MultiLocalMap
            r1.<init>(r0, r8)
            androidx.compose.ui.modifier.ModifierLocalMap r1 = (androidx.compose.ui.modifier.ModifierLocalMap) r1
            goto L66
        L52:
            androidx.compose.ui.modifier.SingleLocalMap r0 = new androidx.compose.ui.modifier.SingleLocalMap
            java.lang.Object r8 = kotlin.collections.ArraysKt.first(r8)
            androidx.compose.ui.modifier.ModifierLocal r8 = (androidx.compose.ui.modifier.ModifierLocal) r8
            r0.<init>(r8)
            r1 = r0
            androidx.compose.ui.modifier.ModifierLocalMap r1 = (androidx.compose.ui.modifier.ModifierLocalMap) r1
            goto L66
        L61:
            androidx.compose.ui.modifier.EmptyMap r8 = androidx.compose.ui.modifier.EmptyMap.INSTANCE
            r1 = r8
            androidx.compose.ui.modifier.ModifierLocalMap r1 = (androidx.compose.ui.modifier.ModifierLocalMap) r1
        L66:
            return r1
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use a different overloaded version of this function")
    public static final /* synthetic */ androidx.compose.ui.modifier.ModifierLocalMap modifierLocalMapOf(kotlin.Pair... r4) {
            int r0 = r4.length
            if (r0 == 0) goto L3a
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L2a
            androidx.compose.ui.modifier.MultiLocalMap r0 = new androidx.compose.ui.modifier.MultiLocalMap
            java.lang.Object r3 = kotlin.collections.ArraysKt.first(r4)
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.util.List r4 = kotlin.collections.ArraysKt.drop(r4, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            kotlin.Pair[] r1 = new kotlin.Pair[r1]
            java.lang.Object[] r4 = r4.toArray(r1)
            kotlin.Pair[] r4 = (kotlin.Pair[]) r4
            int r1 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r1)
            kotlin.Pair[] r4 = (kotlin.Pair[]) r4
            r0.<init>(r3, r4)
            androidx.compose.ui.modifier.ModifierLocalMap r0 = (androidx.compose.ui.modifier.ModifierLocalMap) r0
            goto L3f
        L2a:
            androidx.compose.ui.modifier.MultiLocalMap r0 = new androidx.compose.ui.modifier.MultiLocalMap
            java.lang.Object r4 = kotlin.collections.ArraysKt.first(r4)
            kotlin.Pair r4 = (kotlin.Pair) r4
            kotlin.Pair[] r1 = new kotlin.Pair[r1]
            r0.<init>(r4, r1)
            androidx.compose.ui.modifier.ModifierLocalMap r0 = (androidx.compose.ui.modifier.ModifierLocalMap) r0
            goto L3f
        L3a:
            androidx.compose.ui.modifier.EmptyMap r4 = androidx.compose.ui.modifier.EmptyMap.INSTANCE
            r0 = r4
            androidx.compose.ui.modifier.ModifierLocalMap r0 = (androidx.compose.ui.modifier.ModifierLocalMap) r0
        L3f:
            return r0
    }
}
