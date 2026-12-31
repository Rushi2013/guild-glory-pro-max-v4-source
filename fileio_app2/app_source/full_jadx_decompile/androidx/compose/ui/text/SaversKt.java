package androidx.compose.ui.text;
/* compiled from: Savers.kt */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001ay\u0010Q\u001a\u000e\u0012\u0004\u0012\u0002HR\u0012\u0004\u0012\u0002HS0\u0011\"\u0004\b\u0000\u0010R\"\b\b\u0001\u0010S*\u00020\u00032.\u0010T\u001a*\u0012\u0004\u0012\u00020V\u0012\u0013\u0012\u0011HR¢\u0006\f\bW\u0012\b\bX\u0012\u0004\b\b(Y\u0012\u0006\u0012\u0004\u0018\u0001HS0U¢\u0006\u0002\bZ2#\u0010[\u001a\u001f\u0012\u0013\u0012\u0011HS¢\u0006\f\bW\u0012\b\bX\u0012\u0004\b\b(Y\u0012\u0006\u0012\u0004\u0018\u0001HR0\\H\u0002\u001aL\u0010[\u001a\u0004\u0018\u0001H]\"\u0014\b\u0000\u0010^*\u000e\u0012\u0004\u0012\u0002HR\u0012\u0004\u0012\u0002HS0\u0001\"\u0004\b\u0001\u0010R\"\u0004\b\u0002\u0010S\"\u0006\b\u0003\u0010]\u0018\u00012\b\u0010Y\u001a\u0004\u0018\u0001HS2\u0006\u0010_\u001a\u0002H^H\u0080\b¢\u0006\u0002\u0010`\u001a\"\u0010[\u001a\u0004\u0018\u0001H]\"\u0006\b\u0000\u0010]\u0018\u00012\b\u0010Y\u001a\u0004\u0018\u00010\u0003H\u0080\b¢\u0006\u0002\u0010a\u001aI\u0010T\u001a\u00020\u0003\"\u0014\b\u0000\u0010^*\u000e\u0012\u0004\u0012\u0002HR\u0012\u0004\u0012\u0002HS0\u0001\"\u0004\b\u0001\u0010R\"\u0004\b\u0002\u0010S2\b\u0010Y\u001a\u0004\u0018\u0001HR2\u0006\u0010_\u001a\u0002H^2\u0006\u0010b\u001a\u00020VH\u0000¢\u0006\u0002\u0010c\u001a\u001f\u0010T\u001a\u0004\u0018\u0001H^\"\u0004\b\u0000\u0010^2\b\u0010Y\u001a\u0004\u0018\u0001H^H\u0000¢\u0006\u0002\u0010a\" \u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"(\u0010\u0006\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\b0\u0007\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"(\u0010\t\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\b\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\n\u0010\u000b\"\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0005\"\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00030\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0005\"\u001a\u0010%\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010'\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u0010)\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\" \u0010+\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00030\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0005\"\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001a\u00100\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00030\u0011X\u0082\u0004¢\u0006\u0002\n\u0000\" \u00102\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b4\u0010\u000b\"\u001a\u00105\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00030\u0001*\u0002088@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00030\u0001*\u00020;8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010<\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00030\u0001*\u00020=8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010>\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00030\u0001*\u00020?8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010@\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00030\u0001*\u00020A8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010B\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00030\u0001*\u00020C8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010D\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00030\u0001*\u00020E8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010F\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00030\u0001*\u00020G8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010H\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00030\u0001*\u00020I8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010J\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00030\u0001*\u00020K8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010L\"$\u00107\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00030\u0001*\u00020M8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010N\"$\u00107\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u00030\u0001*\u00020O8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010P¨\u0006d"}, d2 = {"AnnotatedStringSaver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/AnnotatedString;", "", "getAnnotatedStringSaver", "()Landroidx/compose/runtime/saveable/Saver;", "AnnotationRangeListSaver", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "AnnotationRangeSaver", "getAnnotationRangeSaver$annotations", "()V", "BaselineShiftSaver", "Landroidx/compose/ui/text/style/BaselineShift;", "ClickableSaver", "Landroidx/compose/ui/text/LinkAnnotation$Clickable;", "ColorSaver", "Landroidx/compose/ui/text/NonNullValueClassSaver;", "Landroidx/compose/ui/graphics/Color;", "FontWeightSaver", "Landroidx/compose/ui/text/font/FontWeight;", "LinkSaver", "Landroidx/compose/ui/text/LinkAnnotation$Url;", "LocaleListSaver", "Landroidx/compose/ui/text/intl/LocaleList;", "LocaleSaver", "Landroidx/compose/ui/text/intl/Locale;", "OffsetSaver", "Landroidx/compose/ui/geometry/Offset;", "ParagraphStyleSaver", "Landroidx/compose/ui/text/ParagraphStyle;", "getParagraphStyleSaver", "ShadowSaver", "Landroidx/compose/ui/graphics/Shadow;", "SpanStyleSaver", "Landroidx/compose/ui/text/SpanStyle;", "getSpanStyleSaver", "TextDecorationSaver", "Landroidx/compose/ui/text/style/TextDecoration;", "TextGeometricTransformSaver", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "TextIndentSaver", "Landroidx/compose/ui/text/style/TextIndent;", "TextLinkStylesSaver", "Landroidx/compose/ui/text/TextLinkStyles;", "getTextLinkStylesSaver", "TextRangeSaver", "Landroidx/compose/ui/text/TextRange;", "TextUnitSaver", "Landroidx/compose/ui/unit/TextUnit;", "UrlAnnotationSaver", "Landroidx/compose/ui/text/UrlAnnotation;", "getUrlAnnotationSaver$annotations", "VerbatimTtsAnnotationSaver", "Landroidx/compose/ui/text/VerbatimTtsAnnotation;", "Saver", "Landroidx/compose/ui/geometry/Offset$Companion;", "getSaver", "(Landroidx/compose/ui/geometry/Offset$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/graphics/Color$Companion;", "(Landroidx/compose/ui/graphics/Color$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/graphics/Shadow$Companion;", "(Landroidx/compose/ui/graphics/Shadow$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/TextRange$Companion;", "(Landroidx/compose/ui/text/TextRange$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/font/FontWeight$Companion;", "(Landroidx/compose/ui/text/font/FontWeight$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/intl/Locale$Companion;", "(Landroidx/compose/ui/text/intl/Locale$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/intl/LocaleList$Companion;", "(Landroidx/compose/ui/text/intl/LocaleList$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/style/BaselineShift$Companion;", "(Landroidx/compose/ui/text/style/BaselineShift$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/style/TextDecoration$Companion;", "(Landroidx/compose/ui/text/style/TextDecoration$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/style/TextGeometricTransform$Companion;", "(Landroidx/compose/ui/text/style/TextGeometricTransform$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/text/style/TextIndent$Companion;", "(Landroidx/compose/ui/text/style/TextIndent$Companion;)Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/ui/unit/TextUnit$Companion;", "(Landroidx/compose/ui/unit/TextUnit$Companion;)Landroidx/compose/runtime/saveable/Saver;", "NonNullValueClassSaver", "Original", "Saveable", "save", "Lkotlin/Function2;", "Landroidx/compose/runtime/saveable/SaverScope;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/ExtensionFunctionType;", "restore", "Lkotlin/Function1;", "Result", "T", "saver", "(Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;)Ljava/lang/Object;", "(Ljava/lang/Object;)Ljava/lang/Object;", "scope", "(Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Landroidx/compose/runtime/saveable/SaverScope;)Ljava/lang/Object;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SaversKt {
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.AnnotatedString, java.lang.Object> AnnotatedStringSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<java.util.List<androidx.compose.ui.text.AnnotatedString.Range<? extends java.lang.Object>>, java.lang.Object> AnnotationRangeListSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.AnnotatedString.Range<? extends java.lang.Object>, java.lang.Object> AnnotationRangeSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.BaselineShift, java.lang.Object> BaselineShiftSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.LinkAnnotation.Clickable, java.lang.Object> ClickableSaver = null;
    private static final androidx.compose.ui.text.NonNullValueClassSaver<androidx.compose.ui.graphics.Color, java.lang.Object> ColorSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.font.FontWeight, java.lang.Object> FontWeightSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.LinkAnnotation.Url, java.lang.Object> LinkSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.intl.LocaleList, java.lang.Object> LocaleListSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.intl.Locale, java.lang.Object> LocaleSaver = null;
    private static final androidx.compose.ui.text.NonNullValueClassSaver<androidx.compose.ui.geometry.Offset, java.lang.Object> OffsetSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.ParagraphStyle, java.lang.Object> ParagraphStyleSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.graphics.Shadow, java.lang.Object> ShadowSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.SpanStyle, java.lang.Object> SpanStyleSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextDecoration, java.lang.Object> TextDecorationSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextGeometricTransform, java.lang.Object> TextGeometricTransformSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextIndent, java.lang.Object> TextIndentSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.TextLinkStyles, java.lang.Object> TextLinkStylesSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.TextRange, java.lang.Object> TextRangeSaver = null;
    private static final androidx.compose.ui.text.NonNullValueClassSaver<androidx.compose.ui.unit.TextUnit, java.lang.Object> TextUnitSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.UrlAnnotation, java.lang.Object> UrlAnnotationSaver = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.VerbatimTtsAnnotation, java.lang.Object> VerbatimTtsAnnotationSaver = null;

    static {
            androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$1 r0 = androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$2 r1 = androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.AnnotatedStringSaver = r0
            androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$1 r0 = androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$2 r1 = androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.AnnotationRangeListSaver = r0
            androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$1 r0 = androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$2 r1 = androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.AnnotationRangeSaver = r0
            androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$1 r0 = androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$2 r1 = androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.VerbatimTtsAnnotationSaver = r0
            androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$1 r0 = androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$2 r1 = androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.UrlAnnotationSaver = r0
            androidx.compose.ui.text.SaversKt$LinkSaver$1 r0 = androidx.compose.ui.text.SaversKt$LinkSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$LinkSaver$2 r1 = androidx.compose.ui.text.SaversKt$LinkSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.LinkSaver = r0
            androidx.compose.ui.text.SaversKt$ClickableSaver$1 r0 = androidx.compose.ui.text.SaversKt$ClickableSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$ClickableSaver$2 r1 = androidx.compose.ui.text.SaversKt$ClickableSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.ClickableSaver = r0
            androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$1 r0 = androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$2 r1 = androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.ParagraphStyleSaver = r0
            androidx.compose.ui.text.SaversKt$SpanStyleSaver$1 r0 = androidx.compose.ui.text.SaversKt$SpanStyleSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$SpanStyleSaver$2 r1 = androidx.compose.ui.text.SaversKt$SpanStyleSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.SpanStyleSaver = r0
            androidx.compose.ui.text.SaversKt$TextLinkStylesSaver$1 r0 = androidx.compose.ui.text.SaversKt$TextLinkStylesSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$TextLinkStylesSaver$2 r1 = androidx.compose.ui.text.SaversKt$TextLinkStylesSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.TextLinkStylesSaver = r0
            androidx.compose.ui.text.SaversKt$TextDecorationSaver$1 r0 = androidx.compose.ui.text.SaversKt$TextDecorationSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$TextDecorationSaver$2 r1 = androidx.compose.ui.text.SaversKt$TextDecorationSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.TextDecorationSaver = r0
            androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$1 r0 = androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$2 r1 = androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.TextGeometricTransformSaver = r0
            androidx.compose.ui.text.SaversKt$TextIndentSaver$1 r0 = androidx.compose.ui.text.SaversKt$TextIndentSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$TextIndentSaver$2 r1 = androidx.compose.ui.text.SaversKt$TextIndentSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.TextIndentSaver = r0
            androidx.compose.ui.text.SaversKt$FontWeightSaver$1 r0 = androidx.compose.ui.text.SaversKt$FontWeightSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$FontWeightSaver$2 r1 = androidx.compose.ui.text.SaversKt$FontWeightSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.FontWeightSaver = r0
            androidx.compose.ui.text.SaversKt$BaselineShiftSaver$1 r0 = androidx.compose.ui.text.SaversKt$BaselineShiftSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$BaselineShiftSaver$2 r1 = androidx.compose.ui.text.SaversKt$BaselineShiftSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.BaselineShiftSaver = r0
            androidx.compose.ui.text.SaversKt$TextRangeSaver$1 r0 = androidx.compose.ui.text.SaversKt$TextRangeSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$TextRangeSaver$2 r1 = androidx.compose.ui.text.SaversKt$TextRangeSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.TextRangeSaver = r0
            androidx.compose.ui.text.SaversKt$ShadowSaver$1 r0 = androidx.compose.ui.text.SaversKt$ShadowSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$ShadowSaver$2 r1 = androidx.compose.ui.text.SaversKt$ShadowSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.ShadowSaver = r0
            androidx.compose.ui.text.SaversKt$ColorSaver$1 r0 = androidx.compose.ui.text.SaversKt$ColorSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$ColorSaver$2 r1 = androidx.compose.ui.text.SaversKt$ColorSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.text.NonNullValueClassSaver r0 = NonNullValueClassSaver(r0, r1)
            androidx.compose.ui.text.SaversKt.ColorSaver = r0
            androidx.compose.ui.text.SaversKt$TextUnitSaver$1 r0 = androidx.compose.ui.text.SaversKt$TextUnitSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$TextUnitSaver$2 r1 = androidx.compose.ui.text.SaversKt$TextUnitSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.text.NonNullValueClassSaver r0 = NonNullValueClassSaver(r0, r1)
            androidx.compose.ui.text.SaversKt.TextUnitSaver = r0
            androidx.compose.ui.text.SaversKt$OffsetSaver$1 r0 = androidx.compose.ui.text.SaversKt$OffsetSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$OffsetSaver$2 r1 = androidx.compose.ui.text.SaversKt$OffsetSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.text.NonNullValueClassSaver r0 = NonNullValueClassSaver(r0, r1)
            androidx.compose.ui.text.SaversKt.OffsetSaver = r0
            androidx.compose.ui.text.SaversKt$LocaleListSaver$1 r0 = androidx.compose.ui.text.SaversKt$LocaleListSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$LocaleListSaver$2 r1 = androidx.compose.ui.text.SaversKt$LocaleListSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.LocaleListSaver = r0
            androidx.compose.ui.text.SaversKt$LocaleSaver$1 r0 = androidx.compose.ui.text.SaversKt$LocaleSaver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.text.SaversKt$LocaleSaver$2 r1 = androidx.compose.ui.text.SaversKt$LocaleSaver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.ui.text.SaversKt.LocaleSaver = r0
            return
    }

    private static final <Original, Saveable> androidx.compose.ui.text.NonNullValueClassSaver<Original, Saveable> NonNullValueClassSaver(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.saveable.SaverScope, ? super Original, ? extends Saveable> r1, kotlin.jvm.functions.Function1<? super Saveable, ? extends Original> r2) {
            androidx.compose.ui.text.SaversKt$NonNullValueClassSaver$1 r0 = new androidx.compose.ui.text.SaversKt$NonNullValueClassSaver$1
            r0.<init>(r1, r2)
            androidx.compose.ui.text.NonNullValueClassSaver r0 = (androidx.compose.ui.text.NonNullValueClassSaver) r0
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getAnnotationRangeListSaver$p() {
            androidx.compose.runtime.saveable.Saver<java.util.List<androidx.compose.ui.text.AnnotatedString$Range<? extends java.lang.Object>>, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.AnnotationRangeListSaver
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getAnnotationRangeSaver$p() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.AnnotatedString$Range<? extends java.lang.Object>, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.AnnotationRangeSaver
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getClickableSaver$p() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.LinkAnnotation$Clickable, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.ClickableSaver
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getLinkSaver$p() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.LinkAnnotation$Url, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.LinkSaver
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getUrlAnnotationSaver$p() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.UrlAnnotation, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.UrlAnnotationSaver
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getVerbatimTtsAnnotationSaver$p() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.VerbatimTtsAnnotation, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.VerbatimTtsAnnotationSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.AnnotatedString, java.lang.Object> getAnnotatedStringSaver() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.AnnotatedString, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.AnnotatedStringSaver
            return r0
    }

    private static /* synthetic */ void getAnnotationRangeSaver$annotations() {
            return
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.ParagraphStyle, java.lang.Object> getParagraphStyleSaver() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.ParagraphStyle, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.ParagraphStyleSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.geometry.Offset, java.lang.Object> getSaver(androidx.compose.ui.geometry.Offset.Companion r0) {
            androidx.compose.ui.text.NonNullValueClassSaver<androidx.compose.ui.geometry.Offset, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.OffsetSaver
            androidx.compose.runtime.saveable.Saver r0 = (androidx.compose.runtime.saveable.Saver) r0
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.graphics.Color, java.lang.Object> getSaver(androidx.compose.ui.graphics.Color.Companion r0) {
            androidx.compose.ui.text.NonNullValueClassSaver<androidx.compose.ui.graphics.Color, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.ColorSaver
            androidx.compose.runtime.saveable.Saver r0 = (androidx.compose.runtime.saveable.Saver) r0
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.graphics.Shadow, java.lang.Object> getSaver(androidx.compose.ui.graphics.Shadow.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.graphics.Shadow, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.ShadowSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.TextRange, java.lang.Object> getSaver(androidx.compose.ui.text.TextRange.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.TextRange, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.TextRangeSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.font.FontWeight, java.lang.Object> getSaver(androidx.compose.ui.text.font.FontWeight.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.font.FontWeight, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.FontWeightSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.intl.Locale, java.lang.Object> getSaver(androidx.compose.ui.text.intl.Locale.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.intl.Locale, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.LocaleSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.intl.LocaleList, java.lang.Object> getSaver(androidx.compose.ui.text.intl.LocaleList.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.intl.LocaleList, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.LocaleListSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.BaselineShift, java.lang.Object> getSaver(androidx.compose.ui.text.style.BaselineShift.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.BaselineShift, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.BaselineShiftSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextDecoration, java.lang.Object> getSaver(androidx.compose.ui.text.style.TextDecoration.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextDecoration, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.TextDecorationSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextGeometricTransform, java.lang.Object> getSaver(androidx.compose.ui.text.style.TextGeometricTransform.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextGeometricTransform, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.TextGeometricTransformSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextIndent, java.lang.Object> getSaver(androidx.compose.ui.text.style.TextIndent.Companion r0) {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.style.TextIndent, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.TextIndentSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.unit.TextUnit, java.lang.Object> getSaver(androidx.compose.ui.unit.TextUnit.Companion r0) {
            androidx.compose.ui.text.NonNullValueClassSaver<androidx.compose.ui.unit.TextUnit, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.TextUnitSaver
            androidx.compose.runtime.saveable.Saver r0 = (androidx.compose.runtime.saveable.Saver) r0
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.SpanStyle, java.lang.Object> getSpanStyleSaver() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.SpanStyle, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.SpanStyleSaver
            return r0
    }

    public static final androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.TextLinkStyles, java.lang.Object> getTextLinkStylesSaver() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.ui.text.TextLinkStyles, java.lang.Object> r0 = androidx.compose.ui.text.SaversKt.TextLinkStylesSaver
            return r0
    }

    private static /* synthetic */ void getUrlAnnotationSaver$annotations() {
            return
    }

    public static final /* synthetic */ <Result> Result restore(java.lang.Object r2) {
            if (r2 == 0) goto Lc
            r0 = 1
            java.lang.String r1 = "Result"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r0, r1)
            r0 = r2
            java.lang.Object r0 = (java.lang.Object) r0
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    public static final /* synthetic */ <T extends androidx.compose.runtime.saveable.Saver<Original, Saveable>, Original, Saveable, Result> Result restore(Saveable r2, T r3) {
            r0 = 0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r1 = 0
            if (r0 == 0) goto L11
            boolean r0 = r3 instanceof androidx.compose.ui.text.NonNullValueClassSaver
            if (r0 != 0) goto L11
            return r1
        L11:
            if (r2 == 0) goto L23
            r0 = r3
            androidx.compose.runtime.saveable.Saver r0 = (androidx.compose.runtime.saveable.Saver) r0
            java.lang.Object r1 = r3.restore(r2)
            r2 = 1
            java.lang.String r3 = "Result"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r2, r3)
            r2 = r1
            java.lang.Object r2 = (java.lang.Object) r2
        L23:
            return r1
    }

    public static final <T> T save(T r0) {
            return r0
    }

    public static final <T extends androidx.compose.runtime.saveable.Saver<Original, Saveable>, Original, Saveable> java.lang.Object save(Original r0, T r1, androidx.compose.runtime.saveable.SaverScope r2) {
            if (r0 == 0) goto L8
            java.lang.Object r0 = r1.save(r2, r0)
            if (r0 != 0) goto Ld
        L8:
            r0 = 0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        Ld:
            return r0
    }
}
