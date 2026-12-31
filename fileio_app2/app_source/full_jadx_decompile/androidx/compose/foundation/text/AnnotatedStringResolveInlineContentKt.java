package androidx.compose.foundation.text;
/* compiled from: AnnotatedStringResolveInlineContent.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a>\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2'\u0010\u000e\u001a#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u0003j\u0002`\n0\u0002H\u0001¢\u0006\u0002\u0010\u000f\u001a\f\u0010\u0010\u001a\u00020\u0011*\u00020\rH\u0000\u001a_\u0010\u0012\u001a?\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00050\u0002\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u0003j\u0002`\n0\u00020\u0001*\u00020\r2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0000\"K\u0010\u0000\u001a?\u0012\u0014\u0012\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u00050\u0002\u0012%\u0012#\u0012\u001f\u0012\u001d\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u0003j\u0002`\n0\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000*:\b\u0000\u0010\u0016\"\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u00032\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t0\u0003*\u0018\b\u0000\u0010\u0017\"\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0018"}, d2 = {"EmptyInlineContent", "Lkotlin/Pair;", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "Landroidx/compose/foundation/text/PlaceholderRange;", "Lkotlin/Function1;", "", "", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/foundation/text/InlineContentRange;", "InlineChildren", "text", "Landroidx/compose/ui/text/AnnotatedString;", "inlineContents", "(Landroidx/compose/ui/text/AnnotatedString;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "hasInlineContent", "", "resolveInlineContent", "inlineContent", "", "Landroidx/compose/foundation/text/InlineTextContent;", "InlineContentRange", "PlaceholderRange", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnnotatedStringResolveInlineContentKt {
    private static final kotlin.Pair<java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>>, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.jvm.functions.Function3<java.lang.String, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>>>> EmptyInlineContent = null;

    static {
            kotlin.Pair r0 = new kotlin.Pair
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt.EmptyInlineContent = r0
            return
    }

    public static final void InlineChildren(androidx.compose.ui.text.AnnotatedString r16, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.jvm.functions.Function3<java.lang.String, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>>> r17, androidx.compose.runtime.Composer r18, int r19) {
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = -1794596951(0xffffffff95089fa9, float:-2.759093E-26)
            r4 = r18
            androidx.compose.runtime.Composer r4 = r4.startRestartGroup(r3)
            java.lang.String r5 = "C(InlineChildren)P(1)*75@2735L356:AnnotatedStringResolveInlineContent.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r5)
            r5 = r2 & 6
            if (r5 != 0) goto L23
            boolean r5 = r4.changed(r0)
            if (r5 == 0) goto L20
            r5 = 4
            goto L21
        L20:
            r5 = 2
        L21:
            r5 = r5 | r2
            goto L24
        L23:
            r5 = r2
        L24:
            r6 = r2 & 48
            if (r6 != 0) goto L34
            boolean r6 = r4.changedInstance(r1)
            if (r6 == 0) goto L31
            r6 = 32
            goto L33
        L31:
            r6 = 16
        L33:
            r5 = r5 | r6
        L34:
            r6 = r5 & 19
            r7 = 18
            if (r6 != r7) goto L46
            boolean r6 = r4.getSkipping()
            if (r6 != 0) goto L41
            goto L46
        L41:
            r4.skipToGroupEnd()
            goto L12c
        L46:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L52
            r6 = -1
            java.lang.String r7 = "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:73)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r5, r6, r7)
        L52:
            int r3 = r17.size()
            r5 = 0
            r6 = r5
        L58:
            if (r6 >= r3) goto L123
            java.lang.Object r7 = r1.get(r6)
            androidx.compose.ui.text.AnnotatedString$Range r7 = (androidx.compose.ui.text.AnnotatedString.Range) r7
            java.lang.Object r8 = r7.component1()
            kotlin.jvm.functions.Function3 r8 = (kotlin.jvm.functions.Function3) r8
            int r9 = r7.component2()
            int r7 = r7.component3()
            androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$1$2 r10 = androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$1$2.INSTANCE
            androidx.compose.ui.layout.MeasurePolicy r10 = (androidx.compose.ui.layout.MeasurePolicy) r10
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r12 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r11, r12)
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            int r12 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r4, r5)
            androidx.compose.runtime.CompositionLocalMap r13 = r4.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r4, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r14 = r14.getConstructor()
            r15 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r5 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r15, r5)
            androidx.compose.runtime.Applier r5 = r4.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto La3
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        La3:
            r4.startReusableNode()
            boolean r5 = r4.getInserting()
            if (r5 == 0) goto Lb0
            r4.createNode(r14)
            goto Lb3
        Lb0:
            r4.useNode()
        Lb3:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r10, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r13, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetCompositeKeyHash()
            boolean r13 = r5.getInserting()
            if (r13 != 0) goto Le3
            java.lang.Object r13 = r5.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r12)
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 != 0) goto Lf1
        Le3:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r5.updateRememberedValue(r13)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r5.apply(r12, r10)
        Lf1:
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r11, r10)
            r5 = 256183196(0xf450b9c, float:9.715086E-30)
            java.lang.String r10 = "C76@2767L42:AnnotatedStringResolveInlineContent.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r5, r10)
            androidx.compose.ui.text.AnnotatedString r5 = r0.subSequence(r9, r7)
            java.lang.String r5 = r5.getText()
            r7 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            r8.invoke(r5, r4, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            r4.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            int r6 = r6 + 1
            r5 = r7
            goto L58
        L123:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L12c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L12c:
            androidx.compose.runtime.ScopeUpdateScope r3 = r4.endRestartGroup()
            if (r3 == 0) goto L13c
            androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$2 r4 = new androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt$InlineChildren$2
            r4.<init>(r0, r1, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r3.updateScope(r4)
        L13c:
            return
    }

    public static final boolean hasInlineContent(androidx.compose.ui.text.AnnotatedString r3) {
            java.lang.String r0 = r3.getText()
            int r0 = r0.length()
            java.lang.String r1 = "androidx.compose.foundation.text.inlineContent"
            r2 = 0
            boolean r3 = r3.hasStringAnnotations(r1, r2, r0)
            return r3
    }

    public static final kotlin.Pair<java.util.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.Placeholder>>, java.util.List<androidx.compose.ui.text.AnnotatedString.Range<kotlin.jvm.functions.Function3<java.lang.String, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>>>> resolveInlineContent(androidx.compose.ui.text.AnnotatedString r10, java.util.Map<java.lang.String, androidx.compose.foundation.text.InlineTextContent> r11) {
            if (r11 == 0) goto L6f
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto L9
            goto L6f
        L9:
            java.lang.String r0 = r10.getText()
            int r0 = r0.length()
            java.lang.String r1 = "androidx.compose.foundation.text.inlineContent"
            r2 = 0
            java.util.List r10 = r10.getStringAnnotations(r1, r2, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.List r1 = (java.util.List) r1
            int r3 = r10.size()
        L2a:
            if (r2 >= r3) goto L69
            java.lang.Object r4 = r10.get(r2)
            androidx.compose.ui.text.AnnotatedString$Range r4 = (androidx.compose.ui.text.AnnotatedString.Range) r4
            java.lang.Object r5 = r4.getItem()
            java.lang.Object r5 = r11.get(r5)
            androidx.compose.foundation.text.InlineTextContent r5 = (androidx.compose.foundation.text.InlineTextContent) r5
            if (r5 == 0) goto L66
            androidx.compose.ui.text.AnnotatedString$Range r6 = new androidx.compose.ui.text.AnnotatedString$Range
            androidx.compose.ui.text.Placeholder r7 = r5.getPlaceholder()
            int r8 = r4.getStart()
            int r9 = r4.getEnd()
            r6.<init>(r7, r8, r9)
            r0.add(r6)
            androidx.compose.ui.text.AnnotatedString$Range r6 = new androidx.compose.ui.text.AnnotatedString$Range
            kotlin.jvm.functions.Function3 r5 = r5.getChildren()
            int r7 = r4.getStart()
            int r4 = r4.getEnd()
            r6.<init>(r5, r7, r4)
            r1.add(r6)
        L66:
            int r2 = r2 + 1
            goto L2a
        L69:
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r0, r1)
            return r10
        L6f:
            kotlin.Pair<java.util.List<androidx.compose.ui.text.AnnotatedString$Range<androidx.compose.ui.text.Placeholder>>, java.util.List<androidx.compose.ui.text.AnnotatedString$Range<kotlin.jvm.functions.Function3<java.lang.String, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit>>>> r10 = androidx.compose.foundation.text.AnnotatedStringResolveInlineContentKt.EmptyInlineContent
            return r10
    }
}
