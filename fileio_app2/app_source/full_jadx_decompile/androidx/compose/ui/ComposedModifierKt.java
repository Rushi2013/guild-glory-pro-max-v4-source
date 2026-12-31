package androidx.compose.ui;
/* compiled from: ComposedModifier.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aH\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0019\b\u0002\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\b¢\u0006\u0002\b\u0006¢\u0006\u0002\u0010\t\u001a\\\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0019\b\u0002\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\b¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u000e\u001af\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0019\b\u0002\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\b¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0010\u001ap\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\u0019\b\u0002\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\b¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0012\u001aj\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0016\u0010\u0013\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\u0014\"\u0004\u0018\u00010\r2\u0019\b\u0002\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00062\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\b¢\u0006\u0002\b\u0006H\u0007¢\u0006\u0002\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0001H\u0002\u001a\u0019\u0010\u001b\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u0016\u001a\u0014\u0010\u001c\u001a\u00020\u0001*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¨\u0006\u001d"}, d2 = {"composed", "Landroidx/compose/ui/Modifier;", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "factory", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "fullyQualifiedName", "", "key1", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "key2", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "key3", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "keys", "", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/Modifier;", "materialize", "Landroidx/compose/runtime/Composer;", "modifier", "materializeModifier", "materializeImpl", "materializeWithCompositionLocalInjection", "materializeWithCompositionLocalInjectionInternal", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposedModifierKt {
    public static final /* synthetic */ androidx.compose.ui.Modifier access$materializeImpl(androidx.compose.runtime.Composer r0, androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.Modifier r0 = materializeImpl(r0, r1)
            return r0
    }

    public static final androidx.compose.ui.Modifier composed(androidx.compose.ui.Modifier r8, java.lang.String r9, java.lang.Object r10, java.lang.Object r11, java.lang.Object r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r13, kotlin.jvm.functions.Function3<? super androidx.compose.ui.Modifier, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.ui.Modifier> r14) {
            androidx.compose.ui.KeyedComposedModifier3 r7 = new androidx.compose.ui.KeyedComposedModifier3
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            androidx.compose.ui.Modifier r8 = r8.then(r7)
            return r8
    }

    public static final androidx.compose.ui.Modifier composed(androidx.compose.ui.Modifier r7, java.lang.String r8, java.lang.Object r9, java.lang.Object r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r11, kotlin.jvm.functions.Function3<? super androidx.compose.ui.Modifier, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.ui.Modifier> r12) {
            androidx.compose.ui.KeyedComposedModifier2 r6 = new androidx.compose.ui.KeyedComposedModifier2
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.ui.Modifier r7 = r7.then(r6)
            return r7
    }

    public static final androidx.compose.ui.Modifier composed(androidx.compose.ui.Modifier r1, java.lang.String r2, java.lang.Object r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r4, kotlin.jvm.functions.Function3<? super androidx.compose.ui.Modifier, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.ui.Modifier> r5) {
            androidx.compose.ui.KeyedComposedModifier1 r0 = new androidx.compose.ui.KeyedComposedModifier1
            r0.<init>(r2, r3, r4, r5)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static final androidx.compose.ui.Modifier composed(androidx.compose.ui.Modifier r1, java.lang.String r2, java.lang.Object[] r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r4, kotlin.jvm.functions.Function3<? super androidx.compose.ui.Modifier, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.ui.Modifier> r5) {
            androidx.compose.ui.KeyedComposedModifierN r0 = new androidx.compose.ui.KeyedComposedModifierN
            r0.<init>(r2, r3, r4, r5)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static final androidx.compose.ui.Modifier composed(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r2, kotlin.jvm.functions.Function3<? super androidx.compose.ui.Modifier, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, ? extends androidx.compose.ui.Modifier> r3) {
            androidx.compose.ui.ComposedModifier r0 = new androidx.compose.ui.ComposedModifier
            r0.<init>(r2, r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier composed$default(androidx.compose.ui.Modifier r7, java.lang.String r8, java.lang.Object r9, java.lang.Object r10, java.lang.Object r11, kotlin.jvm.functions.Function1 r12, kotlin.jvm.functions.Function3 r13, int r14, java.lang.Object r15) {
            r14 = r14 & 16
            if (r14 == 0) goto L8
            kotlin.jvm.functions.Function1 r12 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L8:
            r5 = r12
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r6 = r13
            androidx.compose.ui.Modifier r7 = composed(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static /* synthetic */ androidx.compose.ui.Modifier composed$default(androidx.compose.ui.Modifier r6, java.lang.String r7, java.lang.Object r8, java.lang.Object r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function3 r11, int r12, java.lang.Object r13) {
            r12 = r12 & 8
            if (r12 == 0) goto L8
            kotlin.jvm.functions.Function1 r10 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L8:
            r4 = r10
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
            androidx.compose.ui.Modifier r6 = composed(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static /* synthetic */ androidx.compose.ui.Modifier composed$default(androidx.compose.ui.Modifier r0, java.lang.String r1, java.lang.Object r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function3 r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L8
            kotlin.jvm.functions.Function1 r3 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L8:
            androidx.compose.ui.Modifier r0 = composed(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier composed$default(androidx.compose.ui.Modifier r0, java.lang.String r1, java.lang.Object[] r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function3 r4, int r5, java.lang.Object r6) {
            r5 = r5 & 4
            if (r5 == 0) goto L8
            kotlin.jvm.functions.Function1 r3 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L8:
            androidx.compose.ui.Modifier r0 = composed(r0, r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier composed$default(androidx.compose.ui.Modifier r0, kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function3 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L8
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L8:
            androidx.compose.ui.Modifier r0 = composed(r0, r1, r2)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Kept for backwards compatibility only. If you are recompiling, use materialize.", replaceWith = @kotlin.ReplaceWith(expression = "materialize", imports = {}))
    public static final /* synthetic */ androidx.compose.ui.Modifier materialize(androidx.compose.runtime.Composer r0, androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.Modifier r0 = materializeWithCompositionLocalInjectionInternal(r0, r1)
            return r0
    }

    private static final androidx.compose.ui.Modifier materializeImpl(androidx.compose.runtime.Composer r2, androidx.compose.ui.Modifier r3) {
            androidx.compose.ui.ComposedModifierKt$materializeImpl$1 r0 = androidx.compose.ui.ComposedModifierKt$materializeImpl$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            boolean r0 = r3.all(r0)
            if (r0 == 0) goto Lb
            return r3
        Lb:
            r0 = 1219399079(0x48ae8da7, float:357485.22)
            r2.startReplaceableGroup(r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.ComposedModifierKt$materializeImpl$result$1 r1 = new androidx.compose.ui.ComposedModifierKt$materializeImpl$result$1
            r1.<init>(r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r3 = r3.foldIn(r0, r1)
            androidx.compose.ui.Modifier r3 = (androidx.compose.ui.Modifier) r3
            r2.endReplaceableGroup()
            return r3
    }

    public static final androidx.compose.ui.Modifier materializeModifier(androidx.compose.runtime.Composer r1, androidx.compose.ui.Modifier r2) {
            r0 = 439770924(0x1a365f2c, float:3.7713597E-23)
            r1.startReplaceGroup(r0)
            androidx.compose.ui.Modifier r2 = materializeImpl(r1, r2)
            r1.endReplaceGroup()
            return r2
    }

    public static final androidx.compose.ui.Modifier materializeWithCompositionLocalInjectionInternal(androidx.compose.runtime.Composer r2, androidx.compose.ui.Modifier r3) {
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            if (r3 != r0) goto L5
            goto L16
        L5:
            androidx.compose.ui.CompositionLocalMapInjectionElement r0 = new androidx.compose.ui.CompositionLocalMapInjectionElement
            androidx.compose.runtime.CompositionLocalMap r1 = r2.getCurrentCompositionLocalMap()
            r0.<init>(r1)
            androidx.compose.ui.Modifier r3 = r0.then(r3)
            androidx.compose.ui.Modifier r3 = materializeModifier(r2, r3)
        L16:
            return r3
    }
}
