package androidx.compose.ui.text;
/* compiled from: SpanStyle.kt */
@kotlin.Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B§\u0001\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001cB³\u0001\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001fB¿\u0001\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010\"BÉ\u0001\b\u0016\u0012\b\u0010#\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010%\u001a\u00020&\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010'B½\u0001\b\u0000\u0012\u0006\u0010(\u001a\u00020)\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0002\u0010*JÒ\u0001\u0010O\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ²\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0007ø\u0001\u0000¢\u0006\u0004\bR\u0010SJ¾\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007ø\u0001\u0000¢\u0006\u0004\bT\u0010UJÈ\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!ø\u0001\u0000¢\u0006\u0004\bV\u0010WJ\u0013\u0010X\u001a\u00020Y2\b\u0010Z\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0015\u0010[\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\\J\u0015\u0010]\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u0000H\u0000¢\u0006\u0002\b^J\b\u0010_\u001a\u00020`H\u0016J\r\u0010a\u001a\u00020`H\u0000¢\u0006\u0002\bbJ\u0014\u0010c\u001a\u00020\u00002\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0000H\u0007J\u0011\u0010d\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\u0000H\u0087\u0002J\b\u0010e\u001a\u00020\u000fH\u0016R\u0011\u0010%\u001a\u00020&8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0019\u0010\u0017\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u0012ø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010#\u001a\u0004\u0018\u00010$8F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0017\u0010\u0002\u001a\u00020\u00038Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b4\u0010.R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010/\u001a\u0004\b;\u0010.R\u0019\u0010\b\u001a\u0004\u0018\u00010\tø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0019\u0010\n\u001a\u0004\u0018\u00010\u000bø\u0001\u0000ø\u0001\u0001¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0019\u0010\u0010\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010/\u001a\u0004\bB\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\b\n\u0000\u001a\u0004\bC\u0010DR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0014\u0010(\u001a\u00020)X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bK\u0010LR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\bM\u0010N\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006f"}, d2 = {"Landroidx/compose/ui/text/SpanStyle;", "", "color", "Landroidx/compose/ui/graphics/Color;", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontFeatureSettings", "", "letterSpacing", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "textGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "background", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "platformStyle", "Landroidx/compose/ui/text/PlatformSpanStyle;", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "", "(Landroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "textForegroundStyle", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "(Landroidx/compose/ui/text/style/TextForegroundStyle;JLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAlpha", "()F", "getBackground-0d7_KjU", "()J", "J", "getBaselineShift-5SSeXJ0", "()Landroidx/compose/ui/text/style/BaselineShift;", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "getColor-0d7_KjU", "getDrawStyle", "()Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "getFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "getFontFeatureSettings", "()Ljava/lang/String;", "getFontSize-XSAIIZE", "getFontStyle-4Lr2A7w", "()Landroidx/compose/ui/text/font/FontStyle;", "getFontSynthesis-ZQGJjVo", "()Landroidx/compose/ui/text/font/FontSynthesis;", "getFontWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "getLetterSpacing-XSAIIZE", "getLocaleList", "()Landroidx/compose/ui/text/intl/LocaleList;", "getPlatformStyle", "()Landroidx/compose/ui/text/PlatformSpanStyle;", "getShadow", "()Landroidx/compose/ui/graphics/Shadow;", "getTextDecoration", "()Landroidx/compose/ui/text/style/TextDecoration;", "getTextForegroundStyle$ui_text_release", "()Landroidx/compose/ui/text/style/TextForegroundStyle;", "getTextGeometricTransform", "()Landroidx/compose/ui/text/style/TextGeometricTransform;", "copy", "copy-NcG25M8", "(Landroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;)Landroidx/compose/ui/text/SpanStyle;", "copy-IuqyXdg", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;)Landroidx/compose/ui/text/SpanStyle;", "copy-2BkPm_w", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;)Landroidx/compose/ui/text/SpanStyle;", "copy-GSF8kmg", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;)Landroidx/compose/ui/text/SpanStyle;", "equals", "", "other", "hasSameLayoutAffectingAttributes", "hasSameLayoutAffectingAttributes$ui_text_release", "hasSameNonLayoutAttributes", "hasSameNonLayoutAttributes$ui_text_release", "hashCode", "", "hashCodeLayoutAffectingAttributes", "hashCodeLayoutAffectingAttributes$ui_text_release", "merge", "plus", "toString", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SpanStyle {
    public static final int $stable = 0;
    private final long background;
    private final androidx.compose.ui.text.style.BaselineShift baselineShift;
    private final androidx.compose.ui.graphics.drawscope.DrawStyle drawStyle;
    private final androidx.compose.ui.text.font.FontFamily fontFamily;
    private final java.lang.String fontFeatureSettings;
    private final long fontSize;
    private final androidx.compose.ui.text.font.FontStyle fontStyle;
    private final androidx.compose.ui.text.font.FontSynthesis fontSynthesis;
    private final androidx.compose.ui.text.font.FontWeight fontWeight;
    private final long letterSpacing;
    private final androidx.compose.ui.text.intl.LocaleList localeList;
    private final androidx.compose.ui.text.PlatformSpanStyle platformStyle;
    private final androidx.compose.ui.graphics.Shadow shadow;
    private final androidx.compose.ui.text.style.TextDecoration textDecoration;
    private final androidx.compose.ui.text.style.TextForegroundStyle textForegroundStyle;
    private final androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform;

    static {
            return
    }

    private SpanStyle(long r23, long r25, androidx.compose.ui.text.font.FontWeight r27, androidx.compose.ui.text.font.FontStyle r28, androidx.compose.ui.text.font.FontSynthesis r29, androidx.compose.ui.text.font.FontFamily r30, java.lang.String r31, long r32, androidx.compose.ui.text.style.BaselineShift r34, androidx.compose.ui.text.style.TextGeometricTransform r35, androidx.compose.ui.text.intl.LocaleList r36, long r37, androidx.compose.ui.text.style.TextDecoration r39, androidx.compose.ui.graphics.Shadow r40) {
            r22 = this;
            r0 = r22
            r2 = r25
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r11 = r34
            r12 = r35
            r13 = r36
            r14 = r37
            r16 = r39
            r17 = r40
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r1 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            r2 = r23
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.m6209from8_81llA(r2)
            r20 = 32768(0x8000, float:4.5918E-41)
            r21 = 0
            r18 = 0
            r19 = 0
            r2 = r25
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21)
            return
    }

    public /* synthetic */ SpanStyle(long r20, long r22, androidx.compose.ui.text.font.FontWeight r24, androidx.compose.ui.text.font.FontStyle r25, androidx.compose.ui.text.font.FontSynthesis r26, androidx.compose.ui.text.font.FontFamily r27, java.lang.String r28, long r29, androidx.compose.ui.text.style.BaselineShift r31, androidx.compose.ui.text.style.TextGeometricTransform r32, androidx.compose.ui.text.intl.LocaleList r33, long r34, androidx.compose.ui.text.style.TextDecoration r36, androidx.compose.ui.graphics.Shadow r37, int r38, kotlin.jvm.internal.DefaultConstructorMarker r39) {
            r19 = this;
            r0 = r38
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r20
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r22
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r24
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r25
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r26
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r27
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r28
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r29
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r31
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r32
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r33
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r34
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r36
        L7e:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L84
            r0 = 0
            goto L86
        L84:
            r0 = r37
        L86:
            r18 = 0
            r39 = r18
            r20 = r19
            r21 = r1
            r23 = r3
            r25 = r5
            r26 = r7
            r27 = r8
            r28 = r9
            r29 = r10
            r30 = r11
            r32 = r13
            r33 = r14
            r34 = r15
            r35 = r16
            r37 = r6
            r38 = r0
            r20.<init>(r21, r23, r25, r26, r27, r28, r29, r30, r32, r33, r34, r35, r37, r38, r39)
            return
    }

    private SpanStyle(long r23, long r25, androidx.compose.ui.text.font.FontWeight r27, androidx.compose.ui.text.font.FontStyle r28, androidx.compose.ui.text.font.FontSynthesis r29, androidx.compose.ui.text.font.FontFamily r30, java.lang.String r31, long r32, androidx.compose.ui.text.style.BaselineShift r34, androidx.compose.ui.text.style.TextGeometricTransform r35, androidx.compose.ui.text.intl.LocaleList r36, long r37, androidx.compose.ui.text.style.TextDecoration r39, androidx.compose.ui.graphics.Shadow r40, androidx.compose.ui.text.PlatformSpanStyle r41) {
            r22 = this;
            r0 = r22
            r2 = r25
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r11 = r34
            r12 = r35
            r13 = r36
            r14 = r37
            r16 = r39
            r17 = r40
            r18 = r41
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r1 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            r2 = r23
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.m6209from8_81llA(r2)
            r20 = 32768(0x8000, float:4.5918E-41)
            r21 = 0
            r19 = 0
            r2 = r25
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21)
            return
    }

    public /* synthetic */ SpanStyle(long r21, long r23, androidx.compose.ui.text.font.FontWeight r25, androidx.compose.ui.text.font.FontStyle r26, androidx.compose.ui.text.font.FontSynthesis r27, androidx.compose.ui.text.font.FontFamily r28, java.lang.String r29, long r30, androidx.compose.ui.text.style.BaselineShift r32, androidx.compose.ui.text.style.TextGeometricTransform r33, androidx.compose.ui.text.intl.LocaleList r34, long r35, androidx.compose.ui.text.style.TextDecoration r37, androidx.compose.ui.graphics.Shadow r38, androidx.compose.ui.text.PlatformSpanStyle r39, int r40, kotlin.jvm.internal.DefaultConstructorMarker r41) {
            r20 = this;
            r0 = r40
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r21
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r23
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r25
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r26
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r27
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r28
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r29
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r30
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r32
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r33
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r34
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r35
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r37
        L7e:
            r18 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r38
        L88:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8e
            r0 = 0
            goto L90
        L8e:
            r0 = r39
        L90:
            r19 = 0
            r41 = r19
            r21 = r20
            r22 = r1
            r24 = r3
            r26 = r5
            r27 = r7
            r28 = r8
            r29 = r9
            r30 = r10
            r31 = r11
            r33 = r13
            r34 = r14
            r35 = r15
            r36 = r16
            r38 = r18
            r39 = r6
            r40 = r0
            r21.<init>(r22, r24, r26, r27, r28, r29, r30, r31, r33, r34, r35, r36, r38, r39, r40, r41)
            return
    }

    private SpanStyle(long r22, long r24, androidx.compose.ui.text.font.FontWeight r26, androidx.compose.ui.text.font.FontStyle r27, androidx.compose.ui.text.font.FontSynthesis r28, androidx.compose.ui.text.font.FontFamily r29, java.lang.String r30, long r31, androidx.compose.ui.text.style.BaselineShift r33, androidx.compose.ui.text.style.TextGeometricTransform r34, androidx.compose.ui.text.intl.LocaleList r35, long r36, androidx.compose.ui.text.style.TextDecoration r38, androidx.compose.ui.graphics.Shadow r39, androidx.compose.ui.text.PlatformSpanStyle r40, androidx.compose.ui.graphics.drawscope.DrawStyle r41) {
            r21 = this;
            r0 = r21
            r2 = r24
            r4 = r26
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r11 = r33
            r12 = r34
            r13 = r35
            r14 = r36
            r16 = r38
            r17 = r39
            r18 = r40
            r19 = r41
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r1 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            r2 = r22
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.m6209from8_81llA(r2)
            r20 = 0
            r2 = r24
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19, r20)
            return
    }

    public /* synthetic */ SpanStyle(long r22, long r24, androidx.compose.ui.text.font.FontWeight r26, androidx.compose.ui.text.font.FontStyle r27, androidx.compose.ui.text.font.FontSynthesis r28, androidx.compose.ui.text.font.FontFamily r29, java.lang.String r30, long r31, androidx.compose.ui.text.style.BaselineShift r33, androidx.compose.ui.text.style.TextGeometricTransform r34, androidx.compose.ui.text.intl.LocaleList r35, long r36, androidx.compose.ui.text.style.TextDecoration r38, androidx.compose.ui.graphics.Shadow r39, androidx.compose.ui.text.PlatformSpanStyle r40, androidx.compose.ui.graphics.drawscope.DrawStyle r41, int r42, kotlin.jvm.internal.DefaultConstructorMarker r43) {
            r21 = this;
            r0 = r42
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r22
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r24
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r26
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r27
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r28
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r29
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r30
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r31
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r33
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r34
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r35
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r36
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r38
        L7e:
            r18 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r39
        L88:
            r19 = r6
            r6 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L90
            r6 = 0
            goto L92
        L90:
            r6 = r40
        L92:
            r20 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r20
            if (r0 == 0) goto L9b
            r0 = 0
            goto L9d
        L9b:
            r0 = r41
        L9d:
            r20 = 0
            r43 = r20
            r22 = r21
            r23 = r1
            r25 = r3
            r27 = r5
            r28 = r7
            r29 = r8
            r30 = r9
            r31 = r10
            r32 = r11
            r34 = r13
            r35 = r14
            r36 = r15
            r37 = r16
            r39 = r18
            r40 = r19
            r41 = r6
            r42 = r0
            r22.<init>(r23, r25, r27, r28, r29, r30, r31, r32, r34, r35, r36, r37, r39, r40, r41, r42, r43)
            return
    }

    public /* synthetic */ SpanStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.text.PlatformSpanStyle r19, androidx.compose.ui.graphics.drawscope.DrawStyle r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "SpanStyle constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable constructor.")
    public /* synthetic */ SpanStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.text.PlatformSpanStyle r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "SpanStyle constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable constructor.")
    public /* synthetic */ SpanStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18)
            return
    }

    private SpanStyle(androidx.compose.ui.graphics.Brush r23, float r24, long r25, androidx.compose.ui.text.font.FontWeight r27, androidx.compose.ui.text.font.FontStyle r28, androidx.compose.ui.text.font.FontSynthesis r29, androidx.compose.ui.text.font.FontFamily r30, java.lang.String r31, long r32, androidx.compose.ui.text.style.BaselineShift r34, androidx.compose.ui.text.style.TextGeometricTransform r35, androidx.compose.ui.text.intl.LocaleList r36, long r37, androidx.compose.ui.text.style.TextDecoration r39, androidx.compose.ui.graphics.Shadow r40, androidx.compose.ui.text.PlatformSpanStyle r41, androidx.compose.ui.graphics.drawscope.DrawStyle r42) {
            r22 = this;
            r0 = r22
            r2 = r25
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r11 = r34
            r12 = r35
            r13 = r36
            r14 = r37
            r16 = r39
            r17 = r40
            r18 = r41
            r19 = r42
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r1 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            r21 = r0
            r0 = r23
            r2 = r24
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.from(r0, r2)
            r20 = 0
            r2 = r25
            r0 = r21
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19, r20)
            return
    }

    public /* synthetic */ SpanStyle(androidx.compose.ui.graphics.Brush r25, float r26, long r27, androidx.compose.ui.text.font.FontWeight r29, androidx.compose.ui.text.font.FontStyle r30, androidx.compose.ui.text.font.FontSynthesis r31, androidx.compose.ui.text.font.FontFamily r32, java.lang.String r33, long r34, androidx.compose.ui.text.style.BaselineShift r36, androidx.compose.ui.text.style.TextGeometricTransform r37, androidx.compose.ui.text.intl.LocaleList r38, long r39, androidx.compose.ui.text.style.TextDecoration r41, androidx.compose.ui.graphics.Shadow r42, androidx.compose.ui.text.PlatformSpanStyle r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44, int r45, kotlin.jvm.internal.DefaultConstructorMarker r46) {
            r24 = this;
            r0 = r45
            r1 = r0 & 2
            if (r1 == 0) goto La
            r1 = 2143289344(0x7fc00000, float:NaN)
            r4 = r1
            goto Lc
        La:
            r4 = r26
        Lc:
            r1 = r0 & 4
            if (r1 == 0) goto L18
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r1 = r1.m6503getUnspecifiedXSAIIZE()
            r5 = r1
            goto L1a
        L18:
            r5 = r27
        L1a:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L21
            r7 = r2
            goto L23
        L21:
            r7 = r29
        L23:
            r1 = r0 & 16
            if (r1 == 0) goto L29
            r8 = r2
            goto L2b
        L29:
            r8 = r30
        L2b:
            r1 = r0 & 32
            if (r1 == 0) goto L31
            r9 = r2
            goto L33
        L31:
            r9 = r31
        L33:
            r1 = r0 & 64
            if (r1 == 0) goto L39
            r10 = r2
            goto L3b
        L39:
            r10 = r32
        L3b:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L41
            r11 = r2
            goto L43
        L41:
            r11 = r33
        L43:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4e
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r12 = r1.m6503getUnspecifiedXSAIIZE()
            goto L50
        L4e:
            r12 = r34
        L50:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L56
            r14 = r2
            goto L58
        L56:
            r14 = r36
        L58:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L5e
            r15 = r2
            goto L60
        L5e:
            r15 = r37
        L60:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L67
            r16 = r2
            goto L69
        L67:
            r16 = r38
        L69:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r17 = r1.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r17 = r39
        L76:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L7d
            r19 = r2
            goto L7f
        L7d:
            r19 = r41
        L7f:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L86
            r20 = r2
            goto L88
        L86:
            r20 = r42
        L88:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L91
            r21 = r2
            goto L93
        L91:
            r21 = r43
        L93:
            r1 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L9b
            r22 = r2
            goto L9d
        L9b:
            r22 = r44
        L9d:
            r23 = 0
            r2 = r24
            r3 = r25
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23)
            return
    }

    public /* synthetic */ SpanStyle(androidx.compose.ui.graphics.Brush r1, float r2, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.text.PlatformSpanStyle r19, androidx.compose.ui.graphics.drawscope.DrawStyle r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20)
            return
    }

    private SpanStyle(androidx.compose.ui.text.style.TextForegroundStyle r4, long r5, androidx.compose.ui.text.font.FontWeight r7, androidx.compose.ui.text.font.FontStyle r8, androidx.compose.ui.text.font.FontSynthesis r9, androidx.compose.ui.text.font.FontFamily r10, java.lang.String r11, long r12, androidx.compose.ui.text.style.BaselineShift r14, androidx.compose.ui.text.style.TextGeometricTransform r15, androidx.compose.ui.text.intl.LocaleList r16, long r17, androidx.compose.ui.text.style.TextDecoration r19, androidx.compose.ui.graphics.Shadow r20, androidx.compose.ui.text.PlatformSpanStyle r21, androidx.compose.ui.graphics.drawscope.DrawStyle r22) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.textForegroundStyle = r1
            r1 = r5
            r0.fontSize = r1
            r1 = r7
            r0.fontWeight = r1
            r1 = r8
            r0.fontStyle = r1
            r1 = r9
            r0.fontSynthesis = r1
            r1 = r10
            r0.fontFamily = r1
            r1 = r11
            r0.fontFeatureSettings = r1
            r1 = r12
            r0.letterSpacing = r1
            r1 = r14
            r0.baselineShift = r1
            r1 = r15
            r0.textGeometricTransform = r1
            r1 = r16
            r0.localeList = r1
            r1 = r17
            r0.background = r1
            r1 = r19
            r0.textDecoration = r1
            r1 = r20
            r0.shadow = r1
            r1 = r21
            r0.platformStyle = r1
            r1 = r22
            r0.drawStyle = r1
            return
    }

    public /* synthetic */ SpanStyle(androidx.compose.ui.text.style.TextForegroundStyle r25, long r26, androidx.compose.ui.text.font.FontWeight r28, androidx.compose.ui.text.font.FontStyle r29, androidx.compose.ui.text.font.FontSynthesis r30, androidx.compose.ui.text.font.FontFamily r31, java.lang.String r32, long r33, androidx.compose.ui.text.style.BaselineShift r35, androidx.compose.ui.text.style.TextGeometricTransform r36, androidx.compose.ui.text.intl.LocaleList r37, long r38, androidx.compose.ui.text.style.TextDecoration r40, androidx.compose.ui.graphics.Shadow r41, androidx.compose.ui.text.PlatformSpanStyle r42, androidx.compose.ui.graphics.drawscope.DrawStyle r43, int r44, kotlin.jvm.internal.DefaultConstructorMarker r45) {
            r24 = this;
            r0 = r44
            r1 = r0 & 2
            if (r1 == 0) goto Le
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r1 = r1.m6503getUnspecifiedXSAIIZE()
            r5 = r1
            goto L10
        Le:
            r5 = r26
        L10:
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L17
            r7 = r2
            goto L19
        L17:
            r7 = r28
        L19:
            r1 = r0 & 8
            if (r1 == 0) goto L1f
            r8 = r2
            goto L21
        L1f:
            r8 = r29
        L21:
            r1 = r0 & 16
            if (r1 == 0) goto L27
            r9 = r2
            goto L29
        L27:
            r9 = r30
        L29:
            r1 = r0 & 32
            if (r1 == 0) goto L2f
            r10 = r2
            goto L31
        L2f:
            r10 = r31
        L31:
            r1 = r0 & 64
            if (r1 == 0) goto L37
            r11 = r2
            goto L39
        L37:
            r11 = r32
        L39:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L45
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r1.m6503getUnspecifiedXSAIIZE()
            r12 = r3
            goto L47
        L45:
            r12 = r33
        L47:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4d
            r14 = r2
            goto L4f
        L4d:
            r14 = r35
        L4f:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L55
            r15 = r2
            goto L57
        L55:
            r15 = r36
        L57:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L5e
            r16 = r2
            goto L60
        L5e:
            r16 = r37
        L60:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L6d
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r1.m3876getUnspecified0d7_KjU()
            r17 = r3
            goto L6f
        L6d:
            r17 = r38
        L6f:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L76
            r19 = r2
            goto L78
        L76:
            r19 = r40
        L78:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L7f
            r20 = r2
            goto L81
        L7f:
            r20 = r41
        L81:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L88
            r21 = r2
            goto L8a
        L88:
            r21 = r42
        L8a:
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r1
            if (r0 == 0) goto L93
            r22 = r2
            goto L95
        L93:
            r22 = r43
        L95:
            r23 = 0
            r3 = r24
            r4 = r25
            r3.<init>(r4, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23)
            return
    }

    public /* synthetic */ SpanStyle(androidx.compose.ui.text.style.TextForegroundStyle r1, long r2, androidx.compose.ui.text.font.FontWeight r4, androidx.compose.ui.text.font.FontStyle r5, androidx.compose.ui.text.font.FontSynthesis r6, androidx.compose.ui.text.font.FontFamily r7, java.lang.String r8, long r9, androidx.compose.ui.text.style.BaselineShift r11, androidx.compose.ui.text.style.TextGeometricTransform r12, androidx.compose.ui.text.intl.LocaleList r13, long r14, androidx.compose.ui.text.style.TextDecoration r16, androidx.compose.ui.graphics.Shadow r17, androidx.compose.ui.text.PlatformSpanStyle r18, androidx.compose.ui.graphics.drawscope.DrawStyle r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
            r0 = this;
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19)
            return
    }

    /* renamed from: copy-2BkPm_w$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.SpanStyle m5724copy2BkPm_w$default(androidx.compose.ui.text.SpanStyle r16, long r17, long r19, androidx.compose.ui.text.font.FontWeight r21, androidx.compose.ui.text.font.FontStyle r22, androidx.compose.ui.text.font.FontSynthesis r23, androidx.compose.ui.text.font.FontFamily r24, java.lang.String r25, long r26, androidx.compose.ui.text.style.BaselineShift r28, androidx.compose.ui.text.style.TextGeometricTransform r29, androidx.compose.ui.text.intl.LocaleList r30, long r31, androidx.compose.ui.text.style.TextDecoration r33, androidx.compose.ui.graphics.Shadow r34, androidx.compose.ui.text.PlatformSpanStyle r35, int r36, java.lang.Object r37) {
            r0 = r16
            r1 = r36
            r2 = r1 & 1
            if (r2 == 0) goto Ld
            long r2 = r16.m5734getColor0d7_KjU()
            goto Lf
        Ld:
            r2 = r17
        Lf:
            r4 = r1 & 2
            if (r4 == 0) goto L16
            long r4 = r0.fontSize
            goto L18
        L16:
            r4 = r19
        L18:
            r6 = r1 & 4
            if (r6 == 0) goto L1f
            androidx.compose.ui.text.font.FontWeight r6 = r0.fontWeight
            goto L21
        L1f:
            r6 = r21
        L21:
            r7 = r1 & 8
            if (r7 == 0) goto L28
            androidx.compose.ui.text.font.FontStyle r7 = r0.fontStyle
            goto L2a
        L28:
            r7 = r22
        L2a:
            r8 = r1 & 16
            if (r8 == 0) goto L31
            androidx.compose.ui.text.font.FontSynthesis r8 = r0.fontSynthesis
            goto L33
        L31:
            r8 = r23
        L33:
            r9 = r1 & 32
            if (r9 == 0) goto L3a
            androidx.compose.ui.text.font.FontFamily r9 = r0.fontFamily
            goto L3c
        L3a:
            r9 = r24
        L3c:
            r10 = r1 & 64
            if (r10 == 0) goto L43
            java.lang.String r10 = r0.fontFeatureSettings
            goto L45
        L43:
            r10 = r25
        L45:
            r11 = r1 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4c
            long r11 = r0.letterSpacing
            goto L4e
        L4c:
            r11 = r26
        L4e:
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L55
            androidx.compose.ui.text.style.BaselineShift r13 = r0.baselineShift
            goto L57
        L55:
            r13 = r28
        L57:
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5e
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r0.textGeometricTransform
            goto L60
        L5e:
            r14 = r29
        L60:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            androidx.compose.ui.text.intl.LocaleList r15 = r0.localeList
            goto L69
        L67:
            r15 = r30
        L69:
            r30 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            r29 = r14
            if (r15 == 0) goto L74
            long r14 = r0.background
            goto L76
        L74:
            r14 = r31
        L76:
            r31 = r14
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L7f
            androidx.compose.ui.text.style.TextDecoration r14 = r0.textDecoration
            goto L81
        L7f:
            r14 = r33
        L81:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L88
            androidx.compose.ui.graphics.Shadow r15 = r0.shadow
            goto L8a
        L88:
            r15 = r34
        L8a:
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L91
            androidx.compose.ui.text.PlatformSpanStyle r1 = r0.platformStyle
            goto L93
        L91:
            r1 = r35
        L93:
            r17 = r2
            r19 = r4
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r28 = r13
            r33 = r14
            r34 = r15
            r35 = r1
            androidx.compose.ui.text.SpanStyle r0 = r16.m5728copy2BkPm_w(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
            return r0
    }

    /* renamed from: copy-GSF8kmg$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.SpanStyle m5725copyGSF8kmg$default(androidx.compose.ui.text.SpanStyle r17, long r18, long r20, androidx.compose.ui.text.font.FontWeight r22, androidx.compose.ui.text.font.FontStyle r23, androidx.compose.ui.text.font.FontSynthesis r24, androidx.compose.ui.text.font.FontFamily r25, java.lang.String r26, long r27, androidx.compose.ui.text.style.BaselineShift r29, androidx.compose.ui.text.style.TextGeometricTransform r30, androidx.compose.ui.text.intl.LocaleList r31, long r32, androidx.compose.ui.text.style.TextDecoration r34, androidx.compose.ui.graphics.Shadow r35, androidx.compose.ui.text.PlatformSpanStyle r36, androidx.compose.ui.graphics.drawscope.DrawStyle r37, int r38, java.lang.Object r39) {
            r0 = r17
            r1 = r38
            r2 = r1 & 1
            if (r2 == 0) goto Ld
            long r2 = r17.m5734getColor0d7_KjU()
            goto Lf
        Ld:
            r2 = r18
        Lf:
            r4 = r1 & 2
            if (r4 == 0) goto L16
            long r4 = r0.fontSize
            goto L18
        L16:
            r4 = r20
        L18:
            r6 = r1 & 4
            if (r6 == 0) goto L1f
            androidx.compose.ui.text.font.FontWeight r6 = r0.fontWeight
            goto L21
        L1f:
            r6 = r22
        L21:
            r7 = r1 & 8
            if (r7 == 0) goto L28
            androidx.compose.ui.text.font.FontStyle r7 = r0.fontStyle
            goto L2a
        L28:
            r7 = r23
        L2a:
            r8 = r1 & 16
            if (r8 == 0) goto L31
            androidx.compose.ui.text.font.FontSynthesis r8 = r0.fontSynthesis
            goto L33
        L31:
            r8 = r24
        L33:
            r9 = r1 & 32
            if (r9 == 0) goto L3a
            androidx.compose.ui.text.font.FontFamily r9 = r0.fontFamily
            goto L3c
        L3a:
            r9 = r25
        L3c:
            r10 = r1 & 64
            if (r10 == 0) goto L43
            java.lang.String r10 = r0.fontFeatureSettings
            goto L45
        L43:
            r10 = r26
        L45:
            r11 = r1 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4c
            long r11 = r0.letterSpacing
            goto L4e
        L4c:
            r11 = r27
        L4e:
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L55
            androidx.compose.ui.text.style.BaselineShift r13 = r0.baselineShift
            goto L57
        L55:
            r13 = r29
        L57:
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5e
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r0.textGeometricTransform
            goto L60
        L5e:
            r14 = r30
        L60:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            androidx.compose.ui.text.intl.LocaleList r15 = r0.localeList
            goto L69
        L67:
            r15 = r31
        L69:
            r31 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            r30 = r14
            if (r15 == 0) goto L74
            long r14 = r0.background
            goto L76
        L74:
            r14 = r32
        L76:
            r32 = r14
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L7f
            androidx.compose.ui.text.style.TextDecoration r14 = r0.textDecoration
            goto L81
        L7f:
            r14 = r34
        L81:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto L88
            androidx.compose.ui.graphics.Shadow r15 = r0.shadow
            goto L8a
        L88:
            r15 = r35
        L8a:
            r35 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto L93
            androidx.compose.ui.text.PlatformSpanStyle r15 = r0.platformStyle
            goto L95
        L93:
            r15 = r36
        L95:
            r16 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r16
            if (r1 == 0) goto L9f
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = r0.drawStyle
            goto La1
        L9f:
            r1 = r37
        La1:
            r18 = r2
            r20 = r4
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r27 = r11
            r29 = r13
            r34 = r14
            r36 = r15
            r37 = r1
            androidx.compose.ui.text.SpanStyle r0 = r17.m5729copyGSF8kmg(r18, r20, r22, r23, r24, r25, r26, r27, r29, r30, r31, r32, r34, r35, r36, r37)
            return r0
    }

    /* renamed from: copy-IuqyXdg$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.SpanStyle m5726copyIuqyXdg$default(androidx.compose.ui.text.SpanStyle r16, long r17, long r19, androidx.compose.ui.text.font.FontWeight r21, androidx.compose.ui.text.font.FontStyle r22, androidx.compose.ui.text.font.FontSynthesis r23, androidx.compose.ui.text.font.FontFamily r24, java.lang.String r25, long r26, androidx.compose.ui.text.style.BaselineShift r28, androidx.compose.ui.text.style.TextGeometricTransform r29, androidx.compose.ui.text.intl.LocaleList r30, long r31, androidx.compose.ui.text.style.TextDecoration r33, androidx.compose.ui.graphics.Shadow r34, int r35, java.lang.Object r36) {
            r0 = r16
            r1 = r35
            r2 = r1 & 1
            if (r2 == 0) goto Ld
            long r2 = r16.m5734getColor0d7_KjU()
            goto Lf
        Ld:
            r2 = r17
        Lf:
            r4 = r1 & 2
            if (r4 == 0) goto L16
            long r4 = r0.fontSize
            goto L18
        L16:
            r4 = r19
        L18:
            r6 = r1 & 4
            if (r6 == 0) goto L1f
            androidx.compose.ui.text.font.FontWeight r6 = r0.fontWeight
            goto L21
        L1f:
            r6 = r21
        L21:
            r7 = r1 & 8
            if (r7 == 0) goto L28
            androidx.compose.ui.text.font.FontStyle r7 = r0.fontStyle
            goto L2a
        L28:
            r7 = r22
        L2a:
            r8 = r1 & 16
            if (r8 == 0) goto L31
            androidx.compose.ui.text.font.FontSynthesis r8 = r0.fontSynthesis
            goto L33
        L31:
            r8 = r23
        L33:
            r9 = r1 & 32
            if (r9 == 0) goto L3a
            androidx.compose.ui.text.font.FontFamily r9 = r0.fontFamily
            goto L3c
        L3a:
            r9 = r24
        L3c:
            r10 = r1 & 64
            if (r10 == 0) goto L43
            java.lang.String r10 = r0.fontFeatureSettings
            goto L45
        L43:
            r10 = r25
        L45:
            r11 = r1 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4c
            long r11 = r0.letterSpacing
            goto L4e
        L4c:
            r11 = r26
        L4e:
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L55
            androidx.compose.ui.text.style.BaselineShift r13 = r0.baselineShift
            goto L57
        L55:
            r13 = r28
        L57:
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5e
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r0.textGeometricTransform
            goto L60
        L5e:
            r14 = r29
        L60:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            androidx.compose.ui.text.intl.LocaleList r15 = r0.localeList
            goto L69
        L67:
            r15 = r30
        L69:
            r30 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            r29 = r14
            if (r15 == 0) goto L74
            long r14 = r0.background
            goto L76
        L74:
            r14 = r31
        L76:
            r31 = r14
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L7f
            androidx.compose.ui.text.style.TextDecoration r14 = r0.textDecoration
            goto L81
        L7f:
            r14 = r33
        L81:
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L88
            androidx.compose.ui.graphics.Shadow r1 = r0.shadow
            goto L8a
        L88:
            r1 = r34
        L8a:
            r17 = r2
            r19 = r4
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r28 = r13
            r33 = r14
            r34 = r1
            androidx.compose.ui.text.SpanStyle r0 = r16.m5730copyIuqyXdg(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34)
            return r0
    }

    /* renamed from: copy-NcG25M8$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.SpanStyle m5727copyNcG25M8$default(androidx.compose.ui.text.SpanStyle r20, androidx.compose.ui.graphics.Brush r21, float r22, long r23, androidx.compose.ui.text.font.FontWeight r25, androidx.compose.ui.text.font.FontStyle r26, androidx.compose.ui.text.font.FontSynthesis r27, androidx.compose.ui.text.font.FontFamily r28, java.lang.String r29, long r30, androidx.compose.ui.text.style.BaselineShift r32, androidx.compose.ui.text.style.TextGeometricTransform r33, androidx.compose.ui.text.intl.LocaleList r34, long r35, androidx.compose.ui.text.style.TextDecoration r37, androidx.compose.ui.graphics.Shadow r38, androidx.compose.ui.text.PlatformSpanStyle r39, androidx.compose.ui.graphics.drawscope.DrawStyle r40, int r41, java.lang.Object r42) {
            r0 = r20
            r1 = r41
            r2 = r1 & 2
            if (r2 == 0) goto Ld
            float r2 = r20.getAlpha()
            goto Lf
        Ld:
            r2 = r22
        Lf:
            r3 = r1 & 4
            if (r3 == 0) goto L16
            long r3 = r0.fontSize
            goto L18
        L16:
            r3 = r23
        L18:
            r5 = r1 & 8
            if (r5 == 0) goto L1f
            androidx.compose.ui.text.font.FontWeight r5 = r0.fontWeight
            goto L21
        L1f:
            r5 = r25
        L21:
            r6 = r1 & 16
            if (r6 == 0) goto L28
            androidx.compose.ui.text.font.FontStyle r6 = r0.fontStyle
            goto L2a
        L28:
            r6 = r26
        L2a:
            r7 = r1 & 32
            if (r7 == 0) goto L31
            androidx.compose.ui.text.font.FontSynthesis r7 = r0.fontSynthesis
            goto L33
        L31:
            r7 = r27
        L33:
            r8 = r1 & 64
            if (r8 == 0) goto L3a
            androidx.compose.ui.text.font.FontFamily r8 = r0.fontFamily
            goto L3c
        L3a:
            r8 = r28
        L3c:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L43
            java.lang.String r9 = r0.fontFeatureSettings
            goto L45
        L43:
            r9 = r29
        L45:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L4c
            long r10 = r0.letterSpacing
            goto L4e
        L4c:
            r10 = r30
        L4e:
            r12 = r1 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L55
            androidx.compose.ui.text.style.BaselineShift r12 = r0.baselineShift
            goto L57
        L55:
            r12 = r32
        L57:
            r13 = r1 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L5e
            androidx.compose.ui.text.style.TextGeometricTransform r13 = r0.textGeometricTransform
            goto L60
        L5e:
            r13 = r33
        L60:
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L67
            androidx.compose.ui.text.intl.LocaleList r14 = r0.localeList
            goto L69
        L67:
            r14 = r34
        L69:
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            r42 = r14
            if (r15 == 0) goto L72
            long r14 = r0.background
            goto L74
        L72:
            r14 = r35
        L74:
            r16 = r14
            r14 = r1 & 8192(0x2000, float:1.148E-41)
            if (r14 == 0) goto L7d
            androidx.compose.ui.text.style.TextDecoration r14 = r0.textDecoration
            goto L7f
        L7d:
            r14 = r37
        L7f:
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto L86
            androidx.compose.ui.graphics.Shadow r15 = r0.shadow
            goto L88
        L86:
            r15 = r38
        L88:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r1 & r18
            if (r18 == 0) goto L94
            r18 = r15
            androidx.compose.ui.text.PlatformSpanStyle r15 = r0.platformStyle
            goto L98
        L94:
            r18 = r15
            r15 = r39
        L98:
            r19 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r19
            if (r1 == 0) goto La1
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = r0.drawStyle
            goto La3
        La1:
            r1 = r40
        La3:
            r22 = r20
            r23 = r21
            r24 = r2
            r25 = r3
            r27 = r5
            r28 = r6
            r29 = r7
            r30 = r8
            r31 = r9
            r32 = r10
            r34 = r12
            r35 = r13
            r36 = r42
            r37 = r16
            r39 = r14
            r40 = r18
            r41 = r15
            r42 = r1
            androidx.compose.ui.text.SpanStyle r0 = r22.m5731copyNcG25M8(r23, r24, r25, r27, r28, r29, r30, r31, r32, r34, r35, r36, r37, r39, r40, r41, r42)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.SpanStyle merge$default(androidx.compose.ui.text.SpanStyle r0, androidx.compose.ui.text.SpanStyle r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.ui.text.SpanStyle r0 = r0.merge(r1)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "SpanStyle copy constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable copy constructor.")
    /* renamed from: copy-2BkPm_w  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.SpanStyle m5728copy2BkPm_w(long r24, long r26, androidx.compose.ui.text.font.FontWeight r28, androidx.compose.ui.text.font.FontStyle r29, androidx.compose.ui.text.font.FontSynthesis r30, androidx.compose.ui.text.font.FontFamily r31, java.lang.String r32, long r33, androidx.compose.ui.text.style.BaselineShift r35, androidx.compose.ui.text.style.TextGeometricTransform r36, androidx.compose.ui.text.intl.LocaleList r37, long r38, androidx.compose.ui.text.style.TextDecoration r40, androidx.compose.ui.graphics.Shadow r41, androidx.compose.ui.text.PlatformSpanStyle r42) {
            r23 = this;
            r0 = r24
            androidx.compose.ui.text.SpanStyle r22 = new androidx.compose.ui.text.SpanStyle
            long r2 = r23.m5734getColor0d7_KjU()
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r2)
            if (r2 == 0) goto L13
            r14 = r23
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r14.textForegroundStyle
            goto L1b
        L13:
            r14 = r23
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r2 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r2.m6209from8_81llA(r0)
        L1b:
            r1 = r0
            r20 = 32768(0x8000, float:4.5918E-41)
            r21 = 0
            r19 = 0
            r0 = r22
            r2 = r26
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r11 = r35
            r12 = r36
            r13 = r37
            r14 = r38
            r16 = r40
            r17 = r41
            r18 = r42
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19, r20, r21)
            return r22
    }

    /* renamed from: copy-GSF8kmg  reason: not valid java name */
    public final androidx.compose.ui.text.SpanStyle m5729copyGSF8kmg(long r23, long r25, androidx.compose.ui.text.font.FontWeight r27, androidx.compose.ui.text.font.FontStyle r28, androidx.compose.ui.text.font.FontSynthesis r29, androidx.compose.ui.text.font.FontFamily r30, java.lang.String r31, long r32, androidx.compose.ui.text.style.BaselineShift r34, androidx.compose.ui.text.style.TextGeometricTransform r35, androidx.compose.ui.text.intl.LocaleList r36, long r37, androidx.compose.ui.text.style.TextDecoration r39, androidx.compose.ui.graphics.Shadow r40, androidx.compose.ui.text.PlatformSpanStyle r41, androidx.compose.ui.graphics.drawscope.DrawStyle r42) {
            r22 = this;
            r0 = r23
            androidx.compose.ui.text.SpanStyle r21 = new androidx.compose.ui.text.SpanStyle
            long r2 = r22.m5734getColor0d7_KjU()
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r2)
            if (r2 == 0) goto L13
            r14 = r22
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r14.textForegroundStyle
            goto L1b
        L13:
            r14 = r22
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r2 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r2.m6209from8_81llA(r0)
        L1b:
            r1 = r0
            r20 = 0
            r0 = r21
            r2 = r25
            r4 = r27
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r11 = r34
            r12 = r35
            r13 = r36
            r14 = r37
            r16 = r39
            r17 = r40
            r18 = r41
            r19 = r42
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19, r20)
            return r21
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "SpanStyle copy constructors that do not take new stable parameters like PlatformStyle, DrawStyle are deprecated. Please use the new stable copy constructor.")
    /* renamed from: copy-IuqyXdg  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.SpanStyle m5730copyIuqyXdg(long r24, long r26, androidx.compose.ui.text.font.FontWeight r28, androidx.compose.ui.text.font.FontStyle r29, androidx.compose.ui.text.font.FontSynthesis r30, androidx.compose.ui.text.font.FontFamily r31, java.lang.String r32, long r33, androidx.compose.ui.text.style.BaselineShift r35, androidx.compose.ui.text.style.TextGeometricTransform r36, androidx.compose.ui.text.intl.LocaleList r37, long r38, androidx.compose.ui.text.style.TextDecoration r40, androidx.compose.ui.graphics.Shadow r41) {
            r23 = this;
            r0 = r23
            r1 = r24
            androidx.compose.ui.text.SpanStyle r22 = new androidx.compose.ui.text.SpanStyle
            long r3 = r23.m5734getColor0d7_KjU()
            boolean r3 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r3)
            if (r3 == 0) goto L13
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r0.textForegroundStyle
            goto L19
        L13:
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r3 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r3.m6209from8_81llA(r1)
        L19:
            r2 = r1
            androidx.compose.ui.text.PlatformSpanStyle r1 = r0.platformStyle
            r19 = r1
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = r0.drawStyle
            r20 = r1
            r21 = 0
            r1 = r22
            r3 = r26
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r33
            r12 = r35
            r13 = r36
            r14 = r37
            r15 = r38
            r17 = r40
            r18 = r41
            r1.<init>(r2, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21)
            return r22
    }

    /* renamed from: copy-NcG25M8  reason: not valid java name */
    public final androidx.compose.ui.text.SpanStyle m5731copyNcG25M8(androidx.compose.ui.graphics.Brush r25, float r26, long r27, androidx.compose.ui.text.font.FontWeight r29, androidx.compose.ui.text.font.FontStyle r30, androidx.compose.ui.text.font.FontSynthesis r31, androidx.compose.ui.text.font.FontFamily r32, java.lang.String r33, long r34, androidx.compose.ui.text.style.BaselineShift r36, androidx.compose.ui.text.style.TextGeometricTransform r37, androidx.compose.ui.text.intl.LocaleList r38, long r39, androidx.compose.ui.text.style.TextDecoration r41, androidx.compose.ui.graphics.Shadow r42, androidx.compose.ui.text.PlatformSpanStyle r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44) {
            r24 = this;
            r2 = r27
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r9 = r34
            r11 = r36
            r12 = r37
            r13 = r38
            r14 = r39
            r16 = r41
            r17 = r42
            r18 = r43
            r19 = r44
            androidx.compose.ui.text.SpanStyle r21 = new androidx.compose.ui.text.SpanStyle
            r0 = r21
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r1 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            r27 = r0
            r22 = r2
            r0 = r25
            r2 = r26
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.from(r0, r2)
            r20 = 0
            r0 = r27
            r2 = r22
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r16, r17, r18, r19, r20)
            return r21
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.text.SpanStyle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.SpanStyle r4 = (androidx.compose.ui.text.SpanStyle) r4
            boolean r1 = r3.hasSameLayoutAffectingAttributes$ui_text_release(r4)
            if (r1 == 0) goto L19
            boolean r4 = r3.hasSameNonLayoutAttributes$ui_text_release(r4)
            if (r4 == 0) goto L19
            goto L1a
        L19:
            r0 = r2
        L1a:
            return r0
    }

    public final float getAlpha() {
            r1 = this;
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r1.textForegroundStyle
            float r0 = r0.getAlpha()
            return r0
    }

    /* renamed from: getBackground-0d7_KjU  reason: not valid java name */
    public final long m5732getBackground0d7_KjU() {
            r2 = this;
            long r0 = r2.background
            return r0
    }

    /* renamed from: getBaselineShift-5SSeXJ0  reason: not valid java name */
    public final androidx.compose.ui.text.style.BaselineShift m5733getBaselineShift5SSeXJ0() {
            r1 = this;
            androidx.compose.ui.text.style.BaselineShift r0 = r1.baselineShift
            return r0
    }

    public final androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r1.textForegroundStyle
            androidx.compose.ui.graphics.Brush r0 = r0.getBrush()
            return r0
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m5734getColor0d7_KjU() {
            r2 = this;
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r2.textForegroundStyle
            long r0 = r0.mo6086getColor0d7_KjU()
            return r0
    }

    public final androidx.compose.ui.graphics.drawscope.DrawStyle getDrawStyle() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r1.drawStyle
            return r0
    }

    public final androidx.compose.ui.text.font.FontFamily getFontFamily() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily r0 = r1.fontFamily
            return r0
    }

    public final java.lang.String getFontFeatureSettings() {
            r1 = this;
            java.lang.String r0 = r1.fontFeatureSettings
            return r0
    }

    /* renamed from: getFontSize-XSAIIZE  reason: not valid java name */
    public final long m5735getFontSizeXSAIIZE() {
            r2 = this;
            long r0 = r2.fontSize
            return r0
    }

    /* renamed from: getFontStyle-4Lr2A7w  reason: not valid java name */
    public final androidx.compose.ui.text.font.FontStyle m5736getFontStyle4Lr2A7w() {
            r1 = this;
            androidx.compose.ui.text.font.FontStyle r0 = r1.fontStyle
            return r0
    }

    /* renamed from: getFontSynthesis-ZQGJjVo  reason: not valid java name */
    public final androidx.compose.ui.text.font.FontSynthesis m5737getFontSynthesisZQGJjVo() {
            r1 = this;
            androidx.compose.ui.text.font.FontSynthesis r0 = r1.fontSynthesis
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight getFontWeight() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = r1.fontWeight
            return r0
    }

    /* renamed from: getLetterSpacing-XSAIIZE  reason: not valid java name */
    public final long m5738getLetterSpacingXSAIIZE() {
            r2 = this;
            long r0 = r2.letterSpacing
            return r0
    }

    public final androidx.compose.ui.text.intl.LocaleList getLocaleList() {
            r1 = this;
            androidx.compose.ui.text.intl.LocaleList r0 = r1.localeList
            return r0
    }

    public final androidx.compose.ui.text.PlatformSpanStyle getPlatformStyle() {
            r1 = this;
            androidx.compose.ui.text.PlatformSpanStyle r0 = r1.platformStyle
            return r0
    }

    public final androidx.compose.ui.graphics.Shadow getShadow() {
            r1 = this;
            androidx.compose.ui.graphics.Shadow r0 = r1.shadow
            return r0
    }

    public final androidx.compose.ui.text.style.TextDecoration getTextDecoration() {
            r1 = this;
            androidx.compose.ui.text.style.TextDecoration r0 = r1.textDecoration
            return r0
    }

    public final androidx.compose.ui.text.style.TextForegroundStyle getTextForegroundStyle$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r1.textForegroundStyle
            return r0
    }

    public final androidx.compose.ui.text.style.TextGeometricTransform getTextGeometricTransform() {
            r1 = this;
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r1.textGeometricTransform
            return r0
    }

    public final boolean hasSameLayoutAffectingAttributes$ui_text_release(androidx.compose.ui.text.SpanStyle r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            long r1 = r7.fontSize
            long r3 = r8.fontSize
            boolean r1 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r1, r3)
            r2 = 0
            if (r1 != 0) goto L10
            return r2
        L10:
            androidx.compose.ui.text.font.FontWeight r1 = r7.fontWeight
            androidx.compose.ui.text.font.FontWeight r3 = r8.fontWeight
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1b
            return r2
        L1b:
            androidx.compose.ui.text.font.FontStyle r1 = r7.fontStyle
            androidx.compose.ui.text.font.FontStyle r3 = r8.fontStyle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L26
            return r2
        L26:
            androidx.compose.ui.text.font.FontSynthesis r1 = r7.fontSynthesis
            androidx.compose.ui.text.font.FontSynthesis r3 = r8.fontSynthesis
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L31
            return r2
        L31:
            androidx.compose.ui.text.font.FontFamily r1 = r7.fontFamily
            androidx.compose.ui.text.font.FontFamily r3 = r8.fontFamily
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L3c
            return r2
        L3c:
            java.lang.String r1 = r7.fontFeatureSettings
            java.lang.String r3 = r8.fontFeatureSettings
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L47
            return r2
        L47:
            long r3 = r7.letterSpacing
            long r5 = r8.letterSpacing
            boolean r1 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r3, r5)
            if (r1 != 0) goto L52
            return r2
        L52:
            androidx.compose.ui.text.style.BaselineShift r1 = r7.baselineShift
            androidx.compose.ui.text.style.BaselineShift r3 = r8.baselineShift
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L5d
            return r2
        L5d:
            androidx.compose.ui.text.style.TextGeometricTransform r1 = r7.textGeometricTransform
            androidx.compose.ui.text.style.TextGeometricTransform r3 = r8.textGeometricTransform
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L68
            return r2
        L68:
            androidx.compose.ui.text.intl.LocaleList r1 = r7.localeList
            androidx.compose.ui.text.intl.LocaleList r3 = r8.localeList
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L73
            return r2
        L73:
            long r3 = r7.background
            long r5 = r8.background
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L7e
            return r2
        L7e:
            androidx.compose.ui.text.PlatformSpanStyle r1 = r7.platformStyle
            androidx.compose.ui.text.PlatformSpanStyle r8 = r8.platformStyle
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L89
            return r2
        L89:
            return r0
    }

    public final boolean hasSameNonLayoutAttributes$ui_text_release(androidx.compose.ui.text.SpanStyle r4) {
            r3 = this;
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r3.textForegroundStyle
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r4.textForegroundStyle
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 0
            if (r0 != 0) goto Lc
            return r1
        Lc:
            androidx.compose.ui.text.style.TextDecoration r0 = r3.textDecoration
            androidx.compose.ui.text.style.TextDecoration r2 = r4.textDecoration
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L17
            return r1
        L17:
            androidx.compose.ui.graphics.Shadow r0 = r3.shadow
            androidx.compose.ui.graphics.Shadow r2 = r4.shadow
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L22
            return r1
        L22:
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r3.drawStyle
            androidx.compose.ui.graphics.drawscope.DrawStyle r4 = r4.drawStyle
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r4 != 0) goto L2d
            return r1
        L2d:
            r4 = 1
            return r4
    }

    public int hashCode() {
            r5 = this;
            long r0 = r5.m5734getColor0d7_KjU()
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Brush r1 = r5.getBrush()
            r2 = 0
            if (r1 == 0) goto L16
            int r1 = r1.hashCode()
            goto L17
        L16:
            r1 = r2
        L17:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.getAlpha()
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r3 = r5.fontSize
            int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r3)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontWeight r1 = r5.fontWeight
            if (r1 == 0) goto L37
            int r1 = r1.hashCode()
            goto L38
        L37:
            r1 = r2
        L38:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontStyle r1 = r5.fontStyle
            if (r1 == 0) goto L48
            int r1 = r1.m5897unboximpl()
            int r1 = androidx.compose.ui.text.font.FontStyle.m5895hashCodeimpl(r1)
            goto L49
        L48:
            r1 = r2
        L49:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontSynthesis r1 = r5.fontSynthesis
            if (r1 == 0) goto L59
            int r1 = r1.m5910unboximpl()
            int r1 = androidx.compose.ui.text.font.FontSynthesis.m5906hashCodeimpl(r1)
            goto L5a
        L59:
            r1 = r2
        L5a:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontFamily r1 = r5.fontFamily
            if (r1 == 0) goto L66
            int r1 = r1.hashCode()
            goto L67
        L66:
            r1 = r2
        L67:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r5.fontFeatureSettings
            if (r1 == 0) goto L73
            int r1 = r1.hashCode()
            goto L74
        L73:
            r1 = r2
        L74:
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r3 = r5.letterSpacing
            int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r3)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.BaselineShift r1 = r5.baselineShift
            if (r1 == 0) goto L8d
            float r1 = r1.m6078unboximpl()
            int r1 = androidx.compose.ui.text.style.BaselineShift.m6076hashCodeimpl(r1)
            goto L8e
        L8d:
            r1 = r2
        L8e:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.TextGeometricTransform r1 = r5.textGeometricTransform
            if (r1 == 0) goto L9a
            int r1 = r1.hashCode()
            goto L9b
        L9a:
            r1 = r2
        L9b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.intl.LocaleList r1 = r5.localeList
            if (r1 == 0) goto La7
            int r1 = r1.hashCode()
            goto La8
        La7:
            r1 = r2
        La8:
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r3 = r5.background
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r3)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.TextDecoration r1 = r5.textDecoration
            if (r1 == 0) goto Lbd
            int r1 = r1.hashCode()
            goto Lbe
        Lbd:
            r1 = r2
        Lbe:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Shadow r1 = r5.shadow
            if (r1 == 0) goto Lca
            int r1 = r1.hashCode()
            goto Lcb
        Lca:
            r1 = r2
        Lcb:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.PlatformSpanStyle r1 = r5.platformStyle
            if (r1 == 0) goto Ld7
            int r1 = r1.hashCode()
            goto Ld8
        Ld7:
            r1 = r2
        Ld8:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = r5.drawStyle
            if (r1 == 0) goto Le3
            int r2 = r1.hashCode()
        Le3:
            int r0 = r0 + r2
            return r0
    }

    public final int hashCodeLayoutAffectingAttributes$ui_text_release() {
            r5 = this;
            long r0 = r5.fontSize
            int r0 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontWeight r1 = r5.fontWeight
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontStyle r1 = r5.fontStyle
            if (r1 == 0) goto L23
            int r1 = r1.m5897unboximpl()
            int r1 = androidx.compose.ui.text.font.FontStyle.m5895hashCodeimpl(r1)
            goto L24
        L23:
            r1 = r2
        L24:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontSynthesis r1 = r5.fontSynthesis
            if (r1 == 0) goto L34
            int r1 = r1.m5910unboximpl()
            int r1 = androidx.compose.ui.text.font.FontSynthesis.m5906hashCodeimpl(r1)
            goto L35
        L34:
            r1 = r2
        L35:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.font.FontFamily r1 = r5.fontFamily
            if (r1 == 0) goto L41
            int r1 = r1.hashCode()
            goto L42
        L41:
            r1 = r2
        L42:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r1 = r5.fontFeatureSettings
            if (r1 == 0) goto L4e
            int r1 = r1.hashCode()
            goto L4f
        L4e:
            r1 = r2
        L4f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r3 = r5.letterSpacing
            int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r3)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.BaselineShift r1 = r5.baselineShift
            if (r1 == 0) goto L68
            float r1 = r1.m6078unboximpl()
            int r1 = androidx.compose.ui.text.style.BaselineShift.m6076hashCodeimpl(r1)
            goto L69
        L68:
            r1 = r2
        L69:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.style.TextGeometricTransform r1 = r5.textGeometricTransform
            if (r1 == 0) goto L75
            int r1 = r1.hashCode()
            goto L76
        L75:
            r1 = r2
        L76:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.intl.LocaleList r1 = r5.localeList
            if (r1 == 0) goto L82
            int r1 = r1.hashCode()
            goto L83
        L82:
            r1 = r2
        L83:
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r3 = r5.background
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r3)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.PlatformSpanStyle r1 = r5.platformStyle
            if (r1 == 0) goto L97
            int r2 = r1.hashCode()
        L97:
            int r0 = r0 + r2
            return r0
    }

    public final androidx.compose.ui.text.SpanStyle merge(androidx.compose.ui.text.SpanStyle r27) {
            r26 = this;
            r0 = r27
            if (r0 != 0) goto L5
            return r26
        L5:
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r0.textForegroundStyle
            long r2 = r1.mo6086getColor0d7_KjU()
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r0.textForegroundStyle
            androidx.compose.ui.graphics.Brush r4 = r1.getBrush()
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r0.textForegroundStyle
            float r5 = r1.getAlpha()
            long r6 = r0.fontSize
            androidx.compose.ui.text.font.FontWeight r8 = r0.fontWeight
            androidx.compose.ui.text.font.FontStyle r9 = r0.fontStyle
            androidx.compose.ui.text.font.FontSynthesis r10 = r0.fontSynthesis
            androidx.compose.ui.text.font.FontFamily r11 = r0.fontFamily
            java.lang.String r12 = r0.fontFeatureSettings
            long r13 = r0.letterSpacing
            androidx.compose.ui.text.style.BaselineShift r15 = r0.baselineShift
            androidx.compose.ui.text.style.TextGeometricTransform r1 = r0.textGeometricTransform
            r16 = r1
            androidx.compose.ui.text.intl.LocaleList r1 = r0.localeList
            r17 = r1
            r24 = r2
            long r1 = r0.background
            r18 = r1
            androidx.compose.ui.text.style.TextDecoration r1 = r0.textDecoration
            r20 = r1
            androidx.compose.ui.graphics.Shadow r1 = r0.shadow
            r21 = r1
            androidx.compose.ui.text.PlatformSpanStyle r1 = r0.platformStyle
            r22 = r1
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r0.drawStyle
            r23 = r0
            r1 = r26
            r2 = r24
            androidx.compose.ui.text.SpanStyle r0 = androidx.compose.ui.text.SpanStyleKt.m5739fastMergedSHsh3o(r1, r2, r4, r5, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r22, r23)
            return r0
    }

    public final androidx.compose.ui.text.SpanStyle plus(androidx.compose.ui.text.SpanStyle r1) {
            r0 = this;
            androidx.compose.ui.text.SpanStyle r1 = r0.merge(r1)
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SpanStyle(color="
            r0.<init>(r1)
            long r1 = r4.m5734getColor0d7_KjU()
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", brush="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.graphics.Brush r2 = r4.getBrush()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", alpha="
            java.lang.StringBuilder r1 = r1.append(r2)
            float r2 = r4.getAlpha()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontSize="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.fontSize
            java.lang.String r2 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontWeight="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontWeight r2 = r4.fontWeight
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontStyle="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontStyle r2 = r4.fontStyle
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontSynthesis="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontSynthesis r2 = r4.fontSynthesis
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontFamily="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontFamily r2 = r4.fontFamily
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontFeatureSettings="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r4.fontFeatureSettings
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", letterSpacing="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.letterSpacing
            java.lang.String r2 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", baselineShift="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.style.BaselineShift r2 = r4.baselineShift
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", textGeometricTransform="
            r1.append(r2)
            androidx.compose.ui.text.style.TextGeometricTransform r1 = r4.textGeometricTransform
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", localeList="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.intl.LocaleList r2 = r4.localeList
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", background="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.background
            java.lang.String r2 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", textDecoration="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.style.TextDecoration r2 = r4.textDecoration
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", shadow="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.graphics.Shadow r2 = r4.shadow
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", platformStyle="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.PlatformSpanStyle r2 = r4.platformStyle
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", drawStyle="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.graphics.drawscope.DrawStyle r2 = r4.drawStyle
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
