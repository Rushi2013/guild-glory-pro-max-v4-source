package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayout.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aP\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u001d\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001aJ\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u001d\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0002\u0010\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"MaxItemsToRetainForReuse", "", "LazyLayout", "", "itemProvider", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;", "modifier", "Landroidx/compose/ui/Modifier;", "prefetchState", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "measurePolicy", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemProvider;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutKt {
    private static final int MaxItemsToRetainForReuse = 7;

    @kotlin.Deprecated(message = "Use an overload accepting a lambda prodicing an item provider instead", replaceWith = @kotlin.ReplaceWith(expression = "LazyLayout({ itemProvider }, modifier, prefetchState, measurePolicy)", imports = {}))
    public static final void LazyLayout(androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider r8, androidx.compose.ui.Modifier r9, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r10, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 852831187(0x32d52bd3, float:2.4816392E-8)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(LazyLayout)P(!1,2,3)54@2185L16,54@2174L68:LazyLayout.kt#wow0x6"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            r2 = 4
            if (r1 == 0) goto L14
            r1 = r13 | 6
            goto L24
        L14:
            r1 = r13 & 6
            if (r1 != 0) goto L23
            boolean r1 = r12.changed(r8)
            if (r1 == 0) goto L20
            r1 = r2
            goto L21
        L20:
            r1 = 2
        L21:
            r1 = r1 | r13
            goto L24
        L23:
            r1 = r13
        L24:
            r3 = r14 & 2
            if (r3 == 0) goto L2b
            r1 = r1 | 48
            goto L3b
        L2b:
            r4 = r13 & 48
            if (r4 != 0) goto L3b
            boolean r4 = r12.changed(r9)
            if (r4 == 0) goto L38
            r4 = 32
            goto L3a
        L38:
            r4 = 16
        L3a:
            r1 = r1 | r4
        L3b:
            r4 = r14 & 4
            if (r4 == 0) goto L42
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L52
        L42:
            r5 = r13 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L52
            boolean r5 = r12.changed(r10)
            if (r5 == 0) goto L4f
            r5 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r5 = 128(0x80, float:1.8E-43)
        L51:
            r1 = r1 | r5
        L52:
            r5 = r14 & 8
            if (r5 == 0) goto L59
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L69
        L59:
            r5 = r13 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L69
            boolean r5 = r12.changedInstance(r11)
            if (r5 == 0) goto L66
            r5 = 2048(0x800, float:2.87E-42)
            goto L68
        L66:
            r5 = 1024(0x400, float:1.435E-42)
        L68:
            r1 = r1 | r5
        L69:
            r5 = r1 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            if (r5 != r6) goto L7c
            boolean r5 = r12.getSkipping()
            if (r5 != 0) goto L76
            goto L7c
        L76:
            r12.skipToGroupEnd()
        L79:
            r3 = r9
            r4 = r10
            goto Ld4
        L7c:
            if (r3 == 0) goto L82
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
        L82:
            if (r4 == 0) goto L85
            r10 = 0
        L85:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L91
            r3 = -1
            java.lang.String r4 = "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:53)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r4)
        L91:
            r0 = 1956949074(0x74a4ac52, float:1.0437399E32)
            java.lang.String r3 = "CC(remember):LazyLayout.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r3)
            r0 = r1 & 14
            if (r0 != r2) goto L9f
            r0 = 1
            goto La0
        L9f:
            r0 = 0
        La0:
            java.lang.Object r2 = r12.rememberedValue()
            if (r0 != 0) goto Lae
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r2 != r0) goto Lb9
        Lae:
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$1$1 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$1$1
            r0.<init>(r8)
            r2 = r0
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r12.updateRememberedValue(r2)
        Lb9:
            r0 = r2
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r6 = r1 & 8176(0x1ff0, float:1.1457E-41)
            r7 = 0
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            LazyLayout(r1, r2, r3, r4, r5, r6, r7)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L79
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L79
        Ld4:
            androidx.compose.runtime.ScopeUpdateScope r9 = r12.endRestartGroup()
            if (r9 == 0) goto Le9
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2 r10 = new androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2
            r1 = r10
            r2 = r8
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        Le9:
            return
    }

    public static final void LazyLayout(kotlin.jvm.functions.Function0<? extends androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider> r8, androidx.compose.ui.Modifier r9, androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState r10, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r11, androidx.compose.runtime.Composer r12, int r13, int r14) {
            r0 = 2002163445(0x775696f5, float:4.3523957E33)
            androidx.compose.runtime.Composer r12 = r12.startRestartGroup(r0)
            java.lang.String r1 = "C(LazyLayout)P(!1,2,3)79@3266L34,81@3338L1509,81@3306L1541:LazyLayout.kt#wow0x6"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L13
            r1 = r13 | 6
            goto L23
        L13:
            r1 = r13 & 6
            if (r1 != 0) goto L22
            boolean r1 = r12.changedInstance(r8)
            if (r1 == 0) goto L1f
            r1 = 4
            goto L20
        L1f:
            r1 = 2
        L20:
            r1 = r1 | r13
            goto L23
        L22:
            r1 = r13
        L23:
            r2 = r14 & 2
            if (r2 == 0) goto L2a
            r1 = r1 | 48
            goto L3a
        L2a:
            r3 = r13 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r12.changed(r9)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r1 = r1 | r3
        L3a:
            r3 = r14 & 4
            if (r3 == 0) goto L41
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L51
        L41:
            r4 = r13 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L51
            boolean r4 = r12.changed(r10)
            if (r4 == 0) goto L4e
            r4 = 256(0x100, float:3.59E-43)
            goto L50
        L4e:
            r4 = 128(0x80, float:1.8E-43)
        L50:
            r1 = r1 | r4
        L51:
            r4 = r14 & 8
            if (r4 == 0) goto L58
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L68
        L58:
            r4 = r13 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L68
            boolean r4 = r12.changedInstance(r11)
            if (r4 == 0) goto L65
            r4 = 2048(0x800, float:2.87E-42)
            goto L67
        L65:
            r4 = 1024(0x400, float:1.435E-42)
        L67:
            r1 = r1 | r4
        L68:
            r4 = r1 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r4 != r5) goto L7b
            boolean r4 = r12.getSkipping()
            if (r4 != 0) goto L75
            goto L7b
        L75:
            r12.skipToGroupEnd()
        L78:
            r3 = r9
            r4 = r10
            goto Lb5
        L7b:
            if (r2 == 0) goto L81
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
        L81:
            if (r3 == 0) goto L84
            r10 = 0
        L84:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L90
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.lazy.layout.LazyLayout (LazyLayout.kt:78)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L90:
            r0 = r1 & 14
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r8, r12, r0)
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3 r1 = new androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3
            r1.<init>(r10, r9, r11, r0)
            r0 = 54
            r2 = -1488997347(0xffffffffa73fb41d, float:-2.6604214E-15)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r3, r1, r12, r0)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r1 = 6
            androidx.compose.foundation.lazy.layout.LazySaveableStateHolderKt.LazySaveableStateHolderProvider(r0, r12, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L78
        Lb5:
            androidx.compose.runtime.ScopeUpdateScope r9 = r12.endRestartGroup()
            if (r9 == 0) goto Lca
            androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$4 r10 = new androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$4
            r1 = r10
            r2 = r8
            r5 = r11
            r6 = r13
            r7 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r9.updateScope(r10)
        Lca:
            return
    }
}
