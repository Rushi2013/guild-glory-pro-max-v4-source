package androidx.compose.foundation.text;
/* compiled from: TextLinkScope.kt */
@kotlin.Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010\u001e\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u001fJ>\u0010 \u001a\u00020\t2\u0016\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\"\"\u0004\u0018\u00010\u00012\u0017\u0010#\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0003¢\u0006\u0002\u0010$J\r\u0010%\u001a\u00020\u0003H\u0000¢\u0006\u0002\b&J\u0018\u0010'\u001a\u00020\t2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u001c\u0010,\u001a\u0004\u0018\u00010-2\u0010\u0010.\u001a\f\u0012\u0004\u0012\u00020)0/j\u0002`0H\u0002J\u001c\u00101\u001a\u0004\u0018\u0001022\u0010\u0010.\u001a\f\u0012\u0004\u0012\u00020)0/j\u0002`0H\u0002J\u001a\u00103\u001a\u0004\u0018\u000104*\u0004\u0018\u0001042\b\u00105\u001a\u0004\u0018\u000104H\u0002J\u001c\u00106\u001a\u000207*\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u000209H\u0002R%\u0010\u0005\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u0004R/\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00168F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006;"}, d2 = {"Landroidx/compose/foundation/text/TextLinkScope;", "", "initialText", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/text/AnnotatedString;)V", "annotators", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/TextAnnotatorScope;", "", "Lkotlin/ExtensionFunctionType;", "getInitialText$foundation_release", "()Landroidx/compose/ui/text/AnnotatedString;", "shouldMeasureLinks", "Lkotlin/Function0;", "", "getShouldMeasureLinks", "()Lkotlin/jvm/functions/Function0;", "text", "getText$foundation_release", "setText$foundation_release", "<set-?>", "Landroidx/compose/ui/text/TextLayoutResult;", "textLayoutResult", "getTextLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "setTextLayoutResult", "(Landroidx/compose/ui/text/TextLayoutResult;)V", "textLayoutResult$delegate", "Landroidx/compose/runtime/MutableState;", "LinksComposables", "(Landroidx/compose/runtime/Composer;I)V", "StyleAnnotation", "keys", "", "block", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "applyAnnotators", "applyAnnotators$foundation_release", "handleLink", "link", "Landroidx/compose/ui/text/LinkAnnotation;", "uriHandler", "Landroidx/compose/ui/platform/UriHandler;", "pathForRangeInRangeCoordinates", "Landroidx/compose/ui/graphics/Path;", "range", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/foundation/text/LinkRange;", "shapeForRange", "Landroidx/compose/ui/graphics/Shape;", "mergeOrUse", "Landroidx/compose/ui/text/SpanStyle;", "other", "textRange", "Landroidx/compose/ui/Modifier;", "start", "", "end", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLinkScope {
    public static final int $stable = 8;
    private final androidx.compose.runtime.snapshots.SnapshotStateList<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.TextAnnotatorScope, kotlin.Unit>> annotators;
    private final androidx.compose.ui.text.AnnotatedString initialText;
    private androidx.compose.ui.text.AnnotatedString text;
    private final androidx.compose.runtime.MutableState textLayoutResult$delegate;

    public static /* synthetic */ androidx.compose.foundation.text.TextRangeLayoutMeasureResult $r8$lambda$wUliv7MpU312Vdu_yMFwbwK7l9M(androidx.compose.foundation.text.TextLinkScope r0, int r1, int r2, androidx.compose.foundation.text.TextRangeLayoutMeasureScope r3) {
            androidx.compose.foundation.text.TextRangeLayoutMeasureResult r0 = textRange$lambda$3(r0, r1, r2, r3)
            return r0
    }

    static {
            return
    }

    public TextLinkScope(androidx.compose.ui.text.AnnotatedString r7) {
            r6 = this;
            r6.<init>()
            r6.initialText = r7
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r0, r1, r0)
            r6.textLayoutResult$delegate = r0
            androidx.compose.ui.text.AnnotatedString$Builder r0 = new androidx.compose.ui.text.AnnotatedString$Builder
            r0.<init>(r7)
            int r1 = r7.length()
            r2 = 0
            java.util.List r7 = r7.getLinkAnnotations(r2, r1)
            int r1 = r7.size()
        L1f:
            if (r2 >= r1) goto L47
            java.lang.Object r3 = r7.get(r2)
            androidx.compose.ui.text.AnnotatedString$Range r3 = (androidx.compose.ui.text.AnnotatedString.Range) r3
            java.lang.Object r4 = r3.getItem()
            androidx.compose.ui.text.LinkAnnotation r4 = (androidx.compose.ui.text.LinkAnnotation) r4
            androidx.compose.ui.text.TextLinkStyles r4 = r4.getStyles()
            if (r4 == 0) goto L44
            androidx.compose.ui.text.SpanStyle r4 = r4.getStyle()
            if (r4 == 0) goto L44
            int r5 = r3.getStart()
            int r3 = r3.getEnd()
            r0.addStyle(r4, r5, r3)
        L44:
            int r2 = r2 + 1
            goto L1f
        L47:
            androidx.compose.ui.text.AnnotatedString r7 = r0.toAnnotatedString()
            r6.text = r7
            androidx.compose.runtime.snapshots.SnapshotStateList r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r6.annotators = r7
            return
    }

    private final void StyleAnnotation(java.lang.Object[] r8, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.TextAnnotatorScope, kotlin.Unit> r9, androidx.compose.runtime.Composer r10, int r11) {
            r7 = this;
            r0 = -2083052099(0xffffffff83d725bd, float:-1.2645229E-36)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(StyleAnnotation)P(1)248@10770L117,248@10739L148:TextLinkScope.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 48
            r2 = 32
            if (r1 != 0) goto L1e
            boolean r1 = r10.changedInstance(r9)
            if (r1 == 0) goto L1a
            r1 = r2
            goto L1c
        L1a:
            r1 = 16
        L1c:
            r1 = r1 | r11
            goto L1f
        L1e:
            r1 = r11
        L1f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L2f
            boolean r3 = r10.changedInstance(r7)
            if (r3 == 0) goto L2c
            r3 = 256(0x100, float:3.59E-43)
            goto L2e
        L2c:
            r3 = 128(0x80, float:1.8E-43)
        L2e:
            r1 = r1 | r3
        L2f:
            int r3 = r8.length
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = -416702999(0xffffffffe7299de9, float:-8.0099286E23)
            r10.startMovableGroup(r4, r3)
            int r3 = r8.length
            r4 = 0
            r5 = r4
        L3d:
            if (r5 >= r3) goto L4e
            r6 = r8[r5]
            boolean r6 = r10.changedInstance(r6)
            if (r6 == 0) goto L49
            r6 = 4
            goto L4a
        L49:
            r6 = r4
        L4a:
            r1 = r1 | r6
            int r5 = r5 + 1
            goto L3d
        L4e:
            r10.endMovableGroup()
            r3 = r1 & 14
            if (r3 != 0) goto L57
            r1 = r1 | 2
        L57:
            r3 = r1 & 147(0x93, float:2.06E-43)
            r5 = 146(0x92, float:2.05E-43)
            if (r3 != r5) goto L68
            boolean r3 = r10.getSkipping()
            if (r3 != 0) goto L64
            goto L68
        L64:
            r10.skipToGroupEnd()
            goto Lc8
        L68:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L74
            r3 = -1
            java.lang.String r5 = "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:247)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r3, r5)
        L74:
            kotlin.jvm.internal.SpreadBuilder r0 = new kotlin.jvm.internal.SpreadBuilder
            r3 = 2
            r0.<init>(r3)
            r0.add(r9)
            r0.addSpread(r8)
            int r3 = r0.size()
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.Object[] r0 = r0.toArray(r3)
            r3 = -416699763(0xffffffffe729aa8d, float:-8.0122604E23)
            java.lang.String r5 = "CC(remember):TextLinkScope.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r3, r5)
            boolean r3 = r10.changedInstance(r7)
            r1 = r1 & 112(0x70, float:1.57E-43)
            if (r1 != r2) goto L9c
            r1 = 1
            goto L9d
        L9c:
            r1 = r4
        L9d:
            r1 = r1 | r3
            java.lang.Object r2 = r10.rememberedValue()
            if (r1 != 0) goto Lac
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto Lb7
        Lac:
            androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$1$1 r1 = new androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$1$1
            r1.<init>(r7, r9)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r10.updateRememberedValue(r2)
        Lb7:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r0, r2, r10, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc8:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto Ld8
            androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$2 r0 = new androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$2
            r0.<init>(r7, r8, r9, r11)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r10.updateScope(r0)
        Ld8:
            return
    }

    public static final /* synthetic */ void access$StyleAnnotation(androidx.compose.foundation.text.TextLinkScope r0, java.lang.Object[] r1, kotlin.jvm.functions.Function1 r2, androidx.compose.runtime.Composer r3, int r4) {
            r0.StyleAnnotation(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.snapshots.SnapshotStateList access$getAnnotators$p(androidx.compose.foundation.text.TextLinkScope r0) {
            androidx.compose.runtime.snapshots.SnapshotStateList<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.TextAnnotatorScope, kotlin.Unit>> r0 = r0.annotators
            return r0
    }

    public static final /* synthetic */ void access$handleLink(androidx.compose.foundation.text.TextLinkScope r0, androidx.compose.ui.text.LinkAnnotation r1, androidx.compose.ui.platform.UriHandler r2) {
            r0.handleLink(r1, r2)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.SpanStyle access$mergeOrUse(androidx.compose.foundation.text.TextLinkScope r0, androidx.compose.ui.text.SpanStyle r1, androidx.compose.ui.text.SpanStyle r2) {
            androidx.compose.ui.text.SpanStyle r0 = r0.mergeOrUse(r1, r2)
            return r0
    }

    private final void handleLink(androidx.compose.ui.text.LinkAnnotation r2, androidx.compose.ui.platform.UriHandler r3) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.ui.text.LinkAnnotation.Url
            if (r0 == 0) goto L1d
            androidx.compose.ui.text.LinkInteractionListener r0 = r2.getLinkInteractionListener()
            if (r0 == 0) goto L10
            r0.onClick(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 != 0) goto L2a
            androidx.compose.ui.text.LinkAnnotation$Url r2 = (androidx.compose.ui.text.LinkAnnotation.Url) r2     // Catch: java.lang.IllegalArgumentException -> L2a
            java.lang.String r2 = r2.getUrl()     // Catch: java.lang.IllegalArgumentException -> L2a
            r3.openUri(r2)     // Catch: java.lang.IllegalArgumentException -> L2a
            goto L2a
        L1d:
            boolean r3 = r2 instanceof androidx.compose.ui.text.LinkAnnotation.Clickable
            if (r3 == 0) goto L2a
            androidx.compose.ui.text.LinkInteractionListener r3 = r2.getLinkInteractionListener()
            if (r3 == 0) goto L2a
            r3.onClick(r2)
        L2a:
            return
    }

    private final androidx.compose.ui.text.SpanStyle mergeOrUse(androidx.compose.ui.text.SpanStyle r1, androidx.compose.ui.text.SpanStyle r2) {
            r0 = this;
            if (r1 == 0) goto La
            androidx.compose.ui.text.SpanStyle r1 = r1.merge(r2)
            if (r1 != 0) goto L9
            goto La
        L9:
            r2 = r1
        La:
            return r2
    }

    private final androidx.compose.ui.graphics.Path pathForRangeInRangeCoordinates(androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation> r6) {
            r5 = this;
            kotlin.jvm.functions.Function0 r0 = r5.getShouldMeasureLinks()
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L11
            goto L65
        L11:
            androidx.compose.ui.text.TextLayoutResult r0 = r5.getTextLayoutResult()
            if (r0 == 0) goto L65
            int r1 = r6.getStart()
            int r2 = r6.getEnd()
            androidx.compose.ui.graphics.Path r1 = r0.getPathForRange(r1, r2)
            int r2 = r6.getStart()
            androidx.compose.ui.geometry.Rect r2 = r0.getBoundingBox(r2)
            int r3 = r6.getEnd()
            int r3 = r3 + (-1)
            androidx.compose.ui.geometry.Rect r3 = r0.getBoundingBox(r3)
            int r4 = r6.getStart()
            int r4 = r0.getLineForOffset(r4)
            int r6 = r6.getEnd()
            int r6 = r0.getLineForOffset(r6)
            if (r4 != r6) goto L54
            float r6 = r3.getLeft()
            float r0 = r2.getLeft()
            float r6 = java.lang.Math.min(r6, r0)
            goto L55
        L54:
            r6 = 0
        L55:
            float r0 = r2.getTop()
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r6, r0)
            long r2 = androidx.compose.ui.geometry.Offset.m3608unaryMinusF1C5BW0(r2)
            r1.mo3735translatek4lQ0M(r2)
            return r1
        L65:
            r6 = 0
            return r6
    }

    private final androidx.compose.ui.graphics.Shape shapeForRange(androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation> r2) {
            r1 = this;
            androidx.compose.ui.graphics.Path r2 = r1.pathForRangeInRangeCoordinates(r2)
            if (r2 == 0) goto Lc
            androidx.compose.foundation.text.TextLinkScope$shapeForRange$1$1 r0 = new androidx.compose.foundation.text.TextLinkScope$shapeForRange$1$1
            r0.<init>(r2)
            goto Ld
        Lc:
            r0 = 0
        Ld:
            androidx.compose.ui.graphics.Shape r0 = (androidx.compose.ui.graphics.Shape) r0
            return r0
    }

    private final androidx.compose.ui.Modifier textRange(androidx.compose.ui.Modifier r3, int r4, int r5) {
            r2 = this;
            androidx.compose.foundation.text.TextRangeLayoutModifier r0 = new androidx.compose.foundation.text.TextRangeLayoutModifier
            androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda0 r1 = new androidx.compose.foundation.text.TextLinkScope$$ExternalSyntheticLambda0
            r1.<init>(r2, r4, r5)
            r0.<init>(r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r3 = r3.then(r0)
            return r3
    }

    private static final androidx.compose.foundation.text.TextRangeLayoutMeasureResult textRange$lambda$3(androidx.compose.foundation.text.TextLinkScope r1, int r2, int r3, androidx.compose.foundation.text.TextRangeLayoutMeasureScope r4) {
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getTextLayoutResult()
            if (r1 != 0) goto L10
            androidx.compose.foundation.text.TextLinkScope$textRange$1$layoutResult$1 r1 = androidx.compose.foundation.text.TextLinkScope$textRange$1$layoutResult$1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r2 = 0
            androidx.compose.foundation.text.TextRangeLayoutMeasureResult r1 = r4.layout(r2, r2, r1)
            return r1
        L10:
            androidx.compose.ui.graphics.Path r1 = r1.getPathForRange(r2, r3)
            androidx.compose.ui.geometry.Rect r1 = r1.getBounds()
            androidx.compose.ui.unit.IntRect r1 = androidx.compose.ui.unit.IntRectKt.roundToIntRect(r1)
            int r2 = r1.getWidth()
            int r3 = r1.getHeight()
            androidx.compose.foundation.text.TextLinkScope$textRange$1$1 r0 = new androidx.compose.foundation.text.TextLinkScope$textRange$1$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.foundation.text.TextRangeLayoutMeasureResult r1 = r4.layout(r2, r3, r0)
            return r1
    }

    public final void LinksComposables(androidx.compose.runtime.Composer r27, int r28) {
            r26 = this;
            r0 = r26
            r1 = r28
            r2 = 1154651354(0x44d294da, float:1684.6516)
            r3 = r27
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r2)
            java.lang.String r4 = "C(LinksComposables)152@6664L7,*158@6927L39,168@7355L38,160@6980L449:TextLinkScope.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r1 & 6
            r5 = 2
            if (r4 != 0) goto L22
            boolean r4 = r3.changedInstance(r0)
            if (r4 == 0) goto L1f
            r4 = 4
            goto L20
        L1f:
            r4 = r5
        L20:
            r4 = r4 | r1
            goto L23
        L22:
            r4 = r1
        L23:
            r6 = r4 & 3
            if (r6 != r5) goto L33
            boolean r6 = r3.getSkipping()
            if (r6 != 0) goto L2e
            goto L33
        L2e:
            r3.skipToGroupEnd()
            goto L228
        L33:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L3f
            r6 = -1
            java.lang.String r7 = "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:151)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r6, r7)
        L3f:
            androidx.compose.runtime.ProvidableCompositionLocal r2 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalUriHandler()
            androidx.compose.runtime.CompositionLocal r2 = (androidx.compose.runtime.CompositionLocal) r2
            r6 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r7 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r6, r7)
            java.lang.Object r2 = r3.consume(r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.platform.UriHandler r2 = (androidx.compose.ui.platform.UriHandler) r2
            androidx.compose.ui.text.AnnotatedString r6 = r0.text
            int r7 = r6.length()
            r8 = 0
            java.util.List r6 = r6.getLinkAnnotations(r8, r7)
            int r7 = r6.size()
            r9 = r8
        L66:
            if (r9 >= r7) goto L21f
            java.lang.Object r10 = r6.get(r9)
            androidx.compose.ui.text.AnnotatedString$Range r10 = (androidx.compose.ui.text.AnnotatedString.Range) r10
            androidx.compose.ui.graphics.Shape r11 = r0.shapeForRange(r10)
            if (r11 == 0) goto L7e
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            androidx.compose.ui.Modifier r11 = androidx.compose.ui.draw.ClipKt.clip(r12, r11)
            if (r11 != 0) goto L82
        L7e:
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
        L82:
            r12 = -371009605(0xffffffffe9e2d7bb, float:-3.42795E25)
            java.lang.String r13 = "CC(remember):TextLinkScope.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r12, r13)
            java.lang.Object r12 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r12 != r14) goto L9d
            androidx.compose.foundation.interaction.MutableInteractionSource r12 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r3.updateRememberedValue(r12)
        L9d:
            androidx.compose.foundation.interaction.MutableInteractionSource r12 = (androidx.compose.foundation.interaction.MutableInteractionSource) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            int r14 = r10.getStart()
            int r15 = r10.getEnd()
            androidx.compose.ui.Modifier r11 = r0.textRange(r11, r14, r15)
            r15 = 0
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.HoverableKt.hoverable$default(r11, r12, r8, r5, r15)
            androidx.compose.ui.input.pointer.PointerIcon$Companion r14 = androidx.compose.ui.input.pointer.PointerIcon.Companion
            androidx.compose.ui.input.pointer.PointerIcon r14 = r14.getHand()
            androidx.compose.ui.Modifier r14 = androidx.compose.ui.input.pointer.PointerIconKt.pointerHoverIcon$default(r11, r14, r8, r5, r15)
            r11 = -370995910(0xffffffffe9e30d3a, float:-3.4311078E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r11, r13)
            boolean r11 = r3.changedInstance(r0)
            boolean r16 = r3.changed(r10)
            r11 = r11 | r16
            boolean r16 = r3.changedInstance(r2)
            r11 = r11 | r16
            java.lang.Object r5 = r3.rememberedValue()
            if (r11 != 0) goto Le1
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r5 != r11) goto Leb
        Le1:
            androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$1$1 r5 = new androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$1$1
            r5.<init>(r0, r10, r2)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            r3.updateRememberedValue(r5)
        Leb:
            r23 = r5
            kotlin.jvm.functions.Function0 r23 = (kotlin.jvm.functions.Function0) r23
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r24 = 252(0xfc, float:3.53E-43)
            r25 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r5 = r15
            r15 = r12
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.ClickableKt.m271combinedClickableXVZzFYc$default(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            androidx.compose.foundation.layout.BoxKt.Box(r11, r3, r8)
            java.lang.Object r11 = r10.getItem()
            androidx.compose.ui.text.LinkAnnotation r11 = (androidx.compose.ui.text.LinkAnnotation) r11
            androidx.compose.ui.text.TextLinkStyles r11 = r11.getStyles()
            boolean r11 = androidx.compose.foundation.text.TextLinkScopeKt.access$isNullOrEmpty(r11)
            if (r11 != 0) goto L211
            r11 = 1384210340(0x52815fa4, float:2.7782768E11)
            r3.startReplaceGroup(r11)
            java.lang.String r11 = "173@7525L49,174@7625L104,174@7591L138,186@8134L1137,178@7747L1524"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r11)
            r11 = -370990459(0xffffffffe9e32285, float:-3.4323647E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r11, r13)
            java.lang.Object r11 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r14 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r14 = r14.getEmpty()
            if (r11 != r14) goto L142
            androidx.compose.foundation.text.LinkStateInteractionSourceObserver r11 = new androidx.compose.foundation.text.LinkStateInteractionSourceObserver
            r11.<init>()
            r3.updateRememberedValue(r11)
        L142:
            androidx.compose.foundation.text.LinkStateInteractionSourceObserver r11 = (androidx.compose.foundation.text.LinkStateInteractionSourceObserver) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r14 = -370987204(0xffffffffe9e32f3c, float:-3.4331152E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r14, r13)
            java.lang.Object r14 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r14 != r15) goto L163
            androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$2$1 r14 = new androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$2$1
            r14.<init>(r11, r12, r5)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r3.updateRememberedValue(r14)
        L163:
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r15 = 6
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r12, r14, r3, r15)
            boolean r12 = r11.isHovered()
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r12)
            boolean r12 = r11.isFocused()
            java.lang.Boolean r17 = java.lang.Boolean.valueOf(r12)
            boolean r12 = r11.isPressed()
            java.lang.Boolean r18 = java.lang.Boolean.valueOf(r12)
            java.lang.Object r12 = r10.getItem()
            androidx.compose.ui.text.LinkAnnotation r12 = (androidx.compose.ui.text.LinkAnnotation) r12
            androidx.compose.ui.text.TextLinkStyles r12 = r12.getStyles()
            if (r12 == 0) goto L197
            androidx.compose.ui.text.SpanStyle r12 = r12.getStyle()
            r19 = r12
            goto L199
        L197:
            r19 = r5
        L199:
            java.lang.Object r12 = r10.getItem()
            androidx.compose.ui.text.LinkAnnotation r12 = (androidx.compose.ui.text.LinkAnnotation) r12
            androidx.compose.ui.text.TextLinkStyles r12 = r12.getStyles()
            if (r12 == 0) goto L1ac
            androidx.compose.ui.text.SpanStyle r12 = r12.getFocusedStyle()
            r20 = r12
            goto L1ae
        L1ac:
            r20 = r5
        L1ae:
            java.lang.Object r12 = r10.getItem()
            androidx.compose.ui.text.LinkAnnotation r12 = (androidx.compose.ui.text.LinkAnnotation) r12
            androidx.compose.ui.text.TextLinkStyles r12 = r12.getStyles()
            if (r12 == 0) goto L1c1
            androidx.compose.ui.text.SpanStyle r12 = r12.getHoveredStyle()
            r21 = r12
            goto L1c3
        L1c1:
            r21 = r5
        L1c3:
            java.lang.Object r12 = r10.getItem()
            androidx.compose.ui.text.LinkAnnotation r12 = (androidx.compose.ui.text.LinkAnnotation) r12
            androidx.compose.ui.text.TextLinkStyles r12 = r12.getStyles()
            if (r12 == 0) goto L1d3
            androidx.compose.ui.text.SpanStyle r5 = r12.getPressedStyle()
        L1d3:
            r22 = r5
            java.lang.Object[] r5 = new java.lang.Object[]{r16, r17, r18, r19, r20, r21, r22}
            r12 = -370969883(0xffffffffe9e372e5, float:-3.4371092E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r12, r13)
            boolean r12 = r3.changedInstance(r0)
            boolean r13 = r3.changed(r10)
            r12 = r12 | r13
            java.lang.Object r13 = r3.rememberedValue()
            if (r12 != 0) goto L1f6
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L201
        L1f6:
            androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1 r12 = new androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$3$1
            r12.<init>(r0, r10, r11)
            r13 = r12
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            r3.updateRememberedValue(r13)
        L201:
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            int r10 = r4 << 6
            r10 = r10 & 896(0x380, float:1.256E-42)
            r0.StyleAnnotation(r5, r13, r3, r10)
            r3.endReplaceGroup()
            goto L21a
        L211:
            r5 = 1385942062(0x529bcc2e, float:3.3457275E11)
            r3.startReplaceGroup(r5)
            r3.endReplaceGroup()
        L21a:
            int r9 = r9 + 1
            r5 = 2
            goto L66
        L21f:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L228
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L228:
            androidx.compose.runtime.ScopeUpdateScope r2 = r3.endRestartGroup()
            if (r2 == 0) goto L238
            androidx.compose.foundation.text.TextLinkScope$LinksComposables$2 r3 = new androidx.compose.foundation.text.TextLinkScope$LinksComposables$2
            r3.<init>(r0, r1)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r2.updateScope(r3)
        L238:
            return
    }

    public final androidx.compose.ui.text.AnnotatedString applyAnnotators$foundation_release() {
            r6 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.TextAnnotatorScope, kotlin.Unit>> r0 = r6.annotators
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lb
            androidx.compose.ui.text.AnnotatedString r0 = r6.text
            goto L37
        Lb:
            androidx.compose.ui.text.AnnotatedString$Builder r0 = new androidx.compose.ui.text.AnnotatedString$Builder
            r1 = 0
            r2 = 0
            r3 = 1
            r0.<init>(r2, r3, r1)
            androidx.compose.ui.text.AnnotatedString r1 = r6.initialText
            r0.append(r1)
            androidx.compose.foundation.text.TextAnnotatorScope r1 = new androidx.compose.foundation.text.TextAnnotatorScope
            r1.<init>(r0)
            androidx.compose.runtime.snapshots.SnapshotStateList<kotlin.jvm.functions.Function1<androidx.compose.foundation.text.TextAnnotatorScope, kotlin.Unit>> r3 = r6.annotators
            java.util.List r3 = (java.util.List) r3
            int r4 = r3.size()
        L25:
            if (r2 >= r4) goto L33
            java.lang.Object r5 = r3.get(r2)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r5.invoke(r1)
            int r2 = r2 + 1
            goto L25
        L33:
            androidx.compose.ui.text.AnnotatedString r0 = r0.toAnnotatedString()
        L37:
            r6.text = r0
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getInitialText$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.initialText
            return r0
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getShouldMeasureLinks() {
            r1 = this;
            androidx.compose.foundation.text.TextLinkScope$shouldMeasureLinks$1 r0 = new androidx.compose.foundation.text.TextLinkScope$shouldMeasureLinks$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            return r0
    }

    public final androidx.compose.ui.text.AnnotatedString getText$foundation_release() {
            r1 = this;
            androidx.compose.ui.text.AnnotatedString r0 = r1.text
            return r0
    }

    public final androidx.compose.ui.text.TextLayoutResult getTextLayoutResult() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.textLayoutResult$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.text.TextLayoutResult r0 = (androidx.compose.ui.text.TextLayoutResult) r0
            return r0
    }

    public final void setText$foundation_release(androidx.compose.ui.text.AnnotatedString r1) {
            r0 = this;
            r0.text = r1
            return
    }

    public final void setTextLayoutResult(androidx.compose.ui.text.TextLayoutResult r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.textLayoutResult$delegate
            r0.setValue(r2)
            return
    }
}
