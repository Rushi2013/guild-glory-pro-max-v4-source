package androidx.compose.material3;
/* compiled from: TextFieldDefaults.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\bQ\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BÝ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u0003\u0012\u0006\u0010\u001c\u001a\u00020\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0006\u0010 \u001a\u00020\u0003\u0012\u0006\u0010!\u001a\u00020\u0003\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0003\u0012\u0006\u0010%\u001a\u00020\u0003\u0012\u0006\u0010&\u001a\u00020\u0003\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\u0006\u0010(\u001a\u00020\u0003\u0012\u0006\u0010)\u001a\u00020\u0003\u0012\u0006\u0010*\u001a\u00020\u0003\u0012\u0006\u0010+\u001a\u00020\u0003\u0012\u0006\u0010,\u001a\u00020\u0003\u0012\u0006\u0010-\u001a\u00020\u0003\u0012\u0006\u0010.\u001a\u00020\u0003¢\u0006\u0002\u0010/J-\u0010^\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bc\u0010dJÀ\u0003\u0010e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u001b\u001a\u00020\u00032\b\b\u0002\u0010\u001c\u001a\u00020\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\b\b\u0002\u0010 \u001a\u00020\u00032\b\b\u0002\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00032\b\b\u0002\u0010%\u001a\u00020\u00032\b\b\u0002\u0010&\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00032\b\b\u0002\u0010)\u001a\u00020\u00032\b\b\u0002\u0010*\u001a\u00020\u00032\b\b\u0002\u0010+\u001a\u00020\u00032\b\b\u0002\u0010,\u001a\u00020\u00032\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010.\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\bf\u0010gJ\u001d\u0010\u000b\u001a\u00020\u00032\u0006\u0010a\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bh\u0010iJ\u0013\u0010j\u001a\u00020`2\b\u0010k\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010l\u001a\u00020mH\u0016J-\u0010n\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bo\u0010dJ-\u0010p\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bq\u0010dJ-\u0010r\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bs\u0010dJ-\u0010t\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bu\u0010dJ-\u0010v\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bw\u0010dJ-\u0010x\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\by\u0010dJ-\u0010z\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b{\u0010dJ-\u0010|\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b}\u0010dJ-\u0010~\u001a\u00020\u00032\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020`2\u0006\u0010b\u001a\u00020`H\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u007f\u0010dJ%\u0010\u0080\u0001\u001a\u00020\u000e*\u0004\u0018\u00010\u000e2\u000e\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0082\u0001H\u0000¢\u0006\u0003\b\u0083\u0001R\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b3\u00101R\u0019\u0010\u0011\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b4\u00101R\u0019\u0010\u001d\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b5\u00101R\u0019\u0010\u0015\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b6\u00101R\u0019\u0010!\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b7\u00101R\u0019\u0010)\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b8\u00101R\u0019\u0010-\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b9\u00101R\u0019\u0010%\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b:\u00101R\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b;\u00101R\u0019\u0010\u0019\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b<\u00101R\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b=\u00101R\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b>\u00101R\u0019\u0010\u0012\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b?\u00101R\u0019\u0010\u001e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b@\u00101R\u0019\u0010\u0016\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bA\u00101R\u0019\u0010\"\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bB\u00101R\u0019\u0010*\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bC\u00101R\u0019\u0010.\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bD\u00101R\u0019\u0010&\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bE\u00101R\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bF\u00101R\u0019\u0010\u001a\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bG\u00101R\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bH\u00101R\u0019\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bI\u00101R\u0019\u0010\u001b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bJ\u00101R\u0019\u0010\u0013\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bK\u00101R\u0019\u0010\u001f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bL\u00101R\u0019\u0010'\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bM\u00101R\u0019\u0010+\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bN\u00101R\u0019\u0010#\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bO\u00101R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bP\u00101R\u0019\u0010\u0017\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bQ\u00101R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bR\u0010SR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bT\u00101R\u0019\u0010\u0010\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bU\u00101R\u0019\u0010\u001c\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bV\u00101R\u0019\u0010\u0014\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bW\u00101R\u0019\u0010 \u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bX\u00101R\u0019\u0010(\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bY\u00101R\u0019\u0010,\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\bZ\u00101R\u0019\u0010$\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b[\u00101R\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b\\\u00101R\u0019\u0010\u0018\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00102\u001a\u0004\b]\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0084\u0001"}, d2 = {"Landroidx/compose/material3/TextFieldColors;", "", "focusedTextColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "textSelectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCursorColor-0d7_KjU", "()J", "J", "getDisabledContainerColor-0d7_KjU", "getDisabledIndicatorColor-0d7_KjU", "getDisabledLabelColor-0d7_KjU", "getDisabledLeadingIconColor-0d7_KjU", "getDisabledPlaceholderColor-0d7_KjU", "getDisabledPrefixColor-0d7_KjU", "getDisabledSuffixColor-0d7_KjU", "getDisabledSupportingTextColor-0d7_KjU", "getDisabledTextColor-0d7_KjU", "getDisabledTrailingIconColor-0d7_KjU", "getErrorContainerColor-0d7_KjU", "getErrorCursorColor-0d7_KjU", "getErrorIndicatorColor-0d7_KjU", "getErrorLabelColor-0d7_KjU", "getErrorLeadingIconColor-0d7_KjU", "getErrorPlaceholderColor-0d7_KjU", "getErrorPrefixColor-0d7_KjU", "getErrorSuffixColor-0d7_KjU", "getErrorSupportingTextColor-0d7_KjU", "getErrorTextColor-0d7_KjU", "getErrorTrailingIconColor-0d7_KjU", "getFocusedContainerColor-0d7_KjU", "getFocusedIndicatorColor-0d7_KjU", "getFocusedLabelColor-0d7_KjU", "getFocusedLeadingIconColor-0d7_KjU", "getFocusedPlaceholderColor-0d7_KjU", "getFocusedPrefixColor-0d7_KjU", "getFocusedSuffixColor-0d7_KjU", "getFocusedSupportingTextColor-0d7_KjU", "getFocusedTextColor-0d7_KjU", "getFocusedTrailingIconColor-0d7_KjU", "getTextSelectionColors", "()Landroidx/compose/foundation/text/selection/TextSelectionColors;", "getUnfocusedContainerColor-0d7_KjU", "getUnfocusedIndicatorColor-0d7_KjU", "getUnfocusedLabelColor-0d7_KjU", "getUnfocusedLeadingIconColor-0d7_KjU", "getUnfocusedPlaceholderColor-0d7_KjU", "getUnfocusedPrefixColor-0d7_KjU", "getUnfocusedSuffixColor-0d7_KjU", "getUnfocusedSupportingTextColor-0d7_KjU", "getUnfocusedTextColor-0d7_KjU", "getUnfocusedTrailingIconColor-0d7_KjU", "containerColor", "enabled", "", "isError", "focused", "containerColor-XeAY9LY$material3_release", "(ZZZ)J", "copy", "copy-ejIjP34", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Landroidx/compose/material3/TextFieldColors;", "cursorColor-vNxB06k$material3_release", "(Z)J", "equals", "other", "hashCode", "", "indicatorColor", "indicatorColor-XeAY9LY$material3_release", "labelColor", "labelColor-XeAY9LY$material3_release", "leadingIconColor", "leadingIconColor-XeAY9LY$material3_release", "placeholderColor", "placeholderColor-XeAY9LY$material3_release", "prefixColor", "prefixColor-XeAY9LY$material3_release", "suffixColor", "suffixColor-XeAY9LY$material3_release", "supportingTextColor", "supportingTextColor-XeAY9LY$material3_release", "textColor", "textColor-XeAY9LY$material3_release", "trailingIconColor", "trailingIconColor-XeAY9LY$material3_release", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldColors {
    public static final int $stable = 0;
    private final long cursorColor;
    private final long disabledContainerColor;
    private final long disabledIndicatorColor;
    private final long disabledLabelColor;
    private final long disabledLeadingIconColor;
    private final long disabledPlaceholderColor;
    private final long disabledPrefixColor;
    private final long disabledSuffixColor;
    private final long disabledSupportingTextColor;
    private final long disabledTextColor;
    private final long disabledTrailingIconColor;
    private final long errorContainerColor;
    private final long errorCursorColor;
    private final long errorIndicatorColor;
    private final long errorLabelColor;
    private final long errorLeadingIconColor;
    private final long errorPlaceholderColor;
    private final long errorPrefixColor;
    private final long errorSuffixColor;
    private final long errorSupportingTextColor;
    private final long errorTextColor;
    private final long errorTrailingIconColor;
    private final long focusedContainerColor;
    private final long focusedIndicatorColor;
    private final long focusedLabelColor;
    private final long focusedLeadingIconColor;
    private final long focusedPlaceholderColor;
    private final long focusedPrefixColor;
    private final long focusedSuffixColor;
    private final long focusedSupportingTextColor;
    private final long focusedTextColor;
    private final long focusedTrailingIconColor;
    private final androidx.compose.foundation.text.selection.TextSelectionColors textSelectionColors;
    private final long unfocusedContainerColor;
    private final long unfocusedIndicatorColor;
    private final long unfocusedLabelColor;
    private final long unfocusedLeadingIconColor;
    private final long unfocusedPlaceholderColor;
    private final long unfocusedPrefixColor;
    private final long unfocusedSuffixColor;
    private final long unfocusedSupportingTextColor;
    private final long unfocusedTextColor;
    private final long unfocusedTrailingIconColor;

    static {
            return
    }

    private TextFieldColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, androidx.compose.foundation.text.selection.TextSelectionColors r24, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, long r41, long r43, long r45, long r47, long r49, long r51, long r53, long r55, long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.focusedTextColor = r1
            r1 = r6
            r0.unfocusedTextColor = r1
            r1 = r8
            r0.disabledTextColor = r1
            r1 = r10
            r0.errorTextColor = r1
            r1 = r12
            r0.focusedContainerColor = r1
            r1 = r14
            r0.unfocusedContainerColor = r1
            r1 = r16
            r0.disabledContainerColor = r1
            r1 = r18
            r0.errorContainerColor = r1
            r1 = r20
            r0.cursorColor = r1
            r1 = r22
            r0.errorCursorColor = r1
            r1 = r24
            r0.textSelectionColors = r1
            r1 = r25
            r0.focusedIndicatorColor = r1
            r1 = r27
            r0.unfocusedIndicatorColor = r1
            r1 = r29
            r0.disabledIndicatorColor = r1
            r1 = r31
            r0.errorIndicatorColor = r1
            r1 = r33
            r0.focusedLeadingIconColor = r1
            r1 = r35
            r0.unfocusedLeadingIconColor = r1
            r1 = r37
            r0.disabledLeadingIconColor = r1
            r1 = r39
            r0.errorLeadingIconColor = r1
            r1 = r41
            r0.focusedTrailingIconColor = r1
            r1 = r43
            r0.unfocusedTrailingIconColor = r1
            r1 = r45
            r0.disabledTrailingIconColor = r1
            r1 = r47
            r0.errorTrailingIconColor = r1
            r1 = r49
            r0.focusedLabelColor = r1
            r1 = r51
            r0.unfocusedLabelColor = r1
            r1 = r53
            r0.disabledLabelColor = r1
            r1 = r55
            r0.errorLabelColor = r1
            r1 = r57
            r0.focusedPlaceholderColor = r1
            r1 = r59
            r0.unfocusedPlaceholderColor = r1
            r1 = r61
            r0.disabledPlaceholderColor = r1
            r1 = r63
            r0.errorPlaceholderColor = r1
            r1 = r65
            r0.focusedSupportingTextColor = r1
            r1 = r67
            r0.unfocusedSupportingTextColor = r1
            r1 = r69
            r0.disabledSupportingTextColor = r1
            r1 = r71
            r0.errorSupportingTextColor = r1
            r1 = r73
            r0.focusedPrefixColor = r1
            r1 = r75
            r0.unfocusedPrefixColor = r1
            r1 = r77
            r0.disabledPrefixColor = r1
            r1 = r79
            r0.errorPrefixColor = r1
            r1 = r81
            r0.focusedSuffixColor = r1
            r1 = r83
            r0.unfocusedSuffixColor = r1
            r1 = r85
            r0.disabledSuffixColor = r1
            r1 = r87
            r0.errorSuffixColor = r1
            return
    }

    public /* synthetic */ TextFieldColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, androidx.compose.foundation.text.selection.TextSelectionColors r21, long r22, long r24, long r26, long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58, long r60, long r62, long r64, long r66, long r68, long r70, long r72, long r74, long r76, long r78, long r80, long r82, long r84, kotlin.jvm.internal.DefaultConstructorMarker r86) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78, r80, r82, r84)
            return
    }

    /* renamed from: copy-ejIjP34$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.TextFieldColors m2289copyejIjP34$default(androidx.compose.material3.TextFieldColors r16, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, androidx.compose.foundation.text.selection.TextSelectionColors r37, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58, long r60, long r62, long r64, long r66, long r68, long r70, long r72, long r74, long r76, long r78, long r80, long r82, long r84, long r86, long r88, long r90, long r92, long r94, long r96, long r98, long r100, int r102, int r103, java.lang.Object r104) {
            r0 = r16
            r1 = r102
            r2 = r103
            r3 = r1 & 1
            if (r3 == 0) goto Ld
            long r3 = r0.focusedTextColor
            goto Lf
        Ld:
            r3 = r17
        Lf:
            r5 = r1 & 2
            if (r5 == 0) goto L16
            long r5 = r0.unfocusedTextColor
            goto L18
        L16:
            r5 = r19
        L18:
            r7 = r1 & 4
            if (r7 == 0) goto L1f
            long r7 = r0.disabledTextColor
            goto L21
        L1f:
            r7 = r21
        L21:
            r9 = r1 & 8
            if (r9 == 0) goto L28
            long r9 = r0.errorTextColor
            goto L2a
        L28:
            r9 = r23
        L2a:
            r11 = r1 & 16
            if (r11 == 0) goto L31
            long r11 = r0.focusedContainerColor
            goto L33
        L31:
            r11 = r25
        L33:
            r13 = r1 & 32
            if (r13 == 0) goto L3a
            long r13 = r0.unfocusedContainerColor
            goto L3c
        L3a:
            r13 = r27
        L3c:
            r15 = r1 & 64
            r27 = r13
            if (r15 == 0) goto L45
            long r13 = r0.disabledContainerColor
            goto L47
        L45:
            r13 = r29
        L47:
            r15 = r1 & 128(0x80, float:1.8E-43)
            r29 = r13
            if (r15 == 0) goto L50
            long r13 = r0.errorContainerColor
            goto L52
        L50:
            r13 = r31
        L52:
            r15 = r1 & 256(0x100, float:3.59E-43)
            r31 = r13
            if (r15 == 0) goto L5b
            long r13 = r0.cursorColor
            goto L5d
        L5b:
            r13 = r33
        L5d:
            r15 = r1 & 512(0x200, float:7.17E-43)
            r33 = r13
            if (r15 == 0) goto L66
            long r13 = r0.errorCursorColor
            goto L68
        L66:
            r13 = r35
        L68:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L6f
            androidx.compose.foundation.text.selection.TextSelectionColors r15 = r0.textSelectionColors
            goto L71
        L6f:
            r15 = r37
        L71:
            r37 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            r35 = r13
            if (r15 == 0) goto L7c
            long r13 = r0.focusedIndicatorColor
            goto L7e
        L7c:
            r13 = r38
        L7e:
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            r38 = r13
            if (r15 == 0) goto L87
            long r13 = r0.unfocusedIndicatorColor
            goto L89
        L87:
            r13 = r40
        L89:
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            r40 = r13
            if (r15 == 0) goto L92
            long r13 = r0.disabledIndicatorColor
            goto L94
        L92:
            r13 = r42
        L94:
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            r42 = r13
            if (r15 == 0) goto L9d
            long r13 = r0.errorIndicatorColor
            goto L9f
        L9d:
            r13 = r44
        L9f:
            r15 = 32768(0x8000, float:4.5918E-41)
            r15 = r15 & r1
            r44 = r13
            if (r15 == 0) goto Laa
            long r13 = r0.focusedLeadingIconColor
            goto Lac
        Laa:
            r13 = r46
        Lac:
            r15 = 65536(0x10000, float:9.1835E-41)
            r15 = r15 & r1
            r46 = r13
            if (r15 == 0) goto Lb6
            long r13 = r0.unfocusedLeadingIconColor
            goto Lb8
        Lb6:
            r13 = r48
        Lb8:
            r15 = 131072(0x20000, float:1.83671E-40)
            r15 = r15 & r1
            r48 = r13
            if (r15 == 0) goto Lc2
            long r13 = r0.disabledLeadingIconColor
            goto Lc4
        Lc2:
            r13 = r50
        Lc4:
            r15 = 262144(0x40000, float:3.67342E-40)
            r15 = r15 & r1
            r50 = r13
            if (r15 == 0) goto Lce
            long r13 = r0.errorLeadingIconColor
            goto Ld0
        Lce:
            r13 = r52
        Ld0:
            r15 = 524288(0x80000, float:7.34684E-40)
            r15 = r15 & r1
            r52 = r13
            if (r15 == 0) goto Lda
            long r13 = r0.focusedTrailingIconColor
            goto Ldc
        Lda:
            r13 = r54
        Ldc:
            r15 = 1048576(0x100000, float:1.469368E-39)
            r15 = r15 & r1
            r54 = r13
            if (r15 == 0) goto Le6
            long r13 = r0.unfocusedTrailingIconColor
            goto Le8
        Le6:
            r13 = r56
        Le8:
            r15 = 2097152(0x200000, float:2.938736E-39)
            r15 = r15 & r1
            r56 = r13
            if (r15 == 0) goto Lf2
            long r13 = r0.disabledTrailingIconColor
            goto Lf4
        Lf2:
            r13 = r58
        Lf4:
            r15 = 4194304(0x400000, float:5.877472E-39)
            r15 = r15 & r1
            r58 = r13
            if (r15 == 0) goto Lfe
            long r13 = r0.errorTrailingIconColor
            goto L100
        Lfe:
            r13 = r60
        L100:
            r15 = 8388608(0x800000, float:1.1754944E-38)
            r15 = r15 & r1
            r60 = r13
            if (r15 == 0) goto L10a
            long r13 = r0.focusedLabelColor
            goto L10c
        L10a:
            r13 = r62
        L10c:
            r15 = 16777216(0x1000000, float:2.3509887E-38)
            r15 = r15 & r1
            r62 = r13
            if (r15 == 0) goto L116
            long r13 = r0.unfocusedLabelColor
            goto L118
        L116:
            r13 = r64
        L118:
            r15 = 33554432(0x2000000, float:9.403955E-38)
            r15 = r15 & r1
            r64 = r13
            if (r15 == 0) goto L122
            long r13 = r0.disabledLabelColor
            goto L124
        L122:
            r13 = r66
        L124:
            r15 = 67108864(0x4000000, float:1.5046328E-36)
            r15 = r15 & r1
            r66 = r13
            if (r15 == 0) goto L12e
            long r13 = r0.errorLabelColor
            goto L130
        L12e:
            r13 = r68
        L130:
            r15 = 134217728(0x8000000, float:3.85186E-34)
            r15 = r15 & r1
            r68 = r13
            if (r15 == 0) goto L13a
            long r13 = r0.focusedPlaceholderColor
            goto L13c
        L13a:
            r13 = r70
        L13c:
            r15 = 268435456(0x10000000, float:2.524355E-29)
            r15 = r15 & r1
            r70 = r13
            if (r15 == 0) goto L146
            long r13 = r0.unfocusedPlaceholderColor
            goto L148
        L146:
            r13 = r72
        L148:
            r15 = 536870912(0x20000000, float:1.0842022E-19)
            r15 = r15 & r1
            r72 = r13
            if (r15 == 0) goto L152
            long r13 = r0.disabledPlaceholderColor
            goto L154
        L152:
            r13 = r74
        L154:
            r15 = 1073741824(0x40000000, float:2.0)
            r15 = r15 & r1
            r74 = r13
            if (r15 == 0) goto L15e
            long r13 = r0.errorPlaceholderColor
            goto L160
        L15e:
            r13 = r76
        L160:
            r15 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r15
            r76 = r13
            if (r1 == 0) goto L16a
            long r13 = r0.focusedSupportingTextColor
            goto L16c
        L16a:
            r13 = r78
        L16c:
            r1 = r2 & 1
            r78 = r13
            if (r1 == 0) goto L175
            long r13 = r0.unfocusedSupportingTextColor
            goto L177
        L175:
            r13 = r80
        L177:
            r1 = r2 & 2
            r80 = r13
            if (r1 == 0) goto L180
            long r13 = r0.disabledSupportingTextColor
            goto L182
        L180:
            r13 = r82
        L182:
            r1 = r2 & 4
            r82 = r13
            if (r1 == 0) goto L18b
            long r13 = r0.errorSupportingTextColor
            goto L18d
        L18b:
            r13 = r84
        L18d:
            r1 = r2 & 8
            r84 = r13
            if (r1 == 0) goto L196
            long r13 = r0.focusedPrefixColor
            goto L198
        L196:
            r13 = r86
        L198:
            r1 = r2 & 16
            r86 = r13
            if (r1 == 0) goto L1a1
            long r13 = r0.unfocusedPrefixColor
            goto L1a3
        L1a1:
            r13 = r88
        L1a3:
            r1 = r2 & 32
            r88 = r13
            if (r1 == 0) goto L1ac
            long r13 = r0.disabledPrefixColor
            goto L1ae
        L1ac:
            r13 = r90
        L1ae:
            r1 = r2 & 64
            r90 = r13
            if (r1 == 0) goto L1b7
            long r13 = r0.errorPrefixColor
            goto L1b9
        L1b7:
            r13 = r92
        L1b9:
            r1 = r2 & 128(0x80, float:1.8E-43)
            r92 = r13
            if (r1 == 0) goto L1c2
            long r13 = r0.focusedSuffixColor
            goto L1c4
        L1c2:
            r13 = r94
        L1c4:
            r1 = r2 & 256(0x100, float:3.59E-43)
            r94 = r13
            if (r1 == 0) goto L1cd
            long r13 = r0.unfocusedSuffixColor
            goto L1cf
        L1cd:
            r13 = r96
        L1cf:
            r1 = r2 & 512(0x200, float:7.17E-43)
            r96 = r13
            if (r1 == 0) goto L1d8
            long r13 = r0.disabledSuffixColor
            goto L1da
        L1d8:
            r13 = r98
        L1da:
            r1 = r2 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L1e1
            long r1 = r0.errorSuffixColor
            goto L1e3
        L1e1:
            r1 = r100
        L1e3:
            r17 = r3
            r19 = r5
            r21 = r7
            r23 = r9
            r25 = r11
            r98 = r13
            r100 = r1
            androidx.compose.material3.TextFieldColors r0 = r16.m2291copyejIjP34(r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78, r80, r82, r84, r86, r88, r90, r92, r94, r96, r98, r100)
            return r0
    }

    /* renamed from: containerColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2290containerColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledContainerColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorContainerColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedContainerColor
            goto L11
        Lf:
            long r1 = r0.unfocusedContainerColor
        L11:
            return r1
    }

    /* renamed from: copy-ejIjP34  reason: not valid java name */
    public final androidx.compose.material3.TextFieldColors m2291copyejIjP34(long r93, long r95, long r97, long r99, long r101, long r103, long r105, long r107, long r109, long r111, androidx.compose.foundation.text.selection.TextSelectionColors r113, long r114, long r116, long r118, long r120, long r122, long r124, long r126, long r128, long r130, long r132, long r134, long r136, long r138, long r140, long r142, long r144, long r146, long r148, long r150, long r152, long r154, long r156, long r158, long r160, long r162, long r164, long r166, long r168, long r170, long r172, long r174, long r176) {
            r92 = this;
            r0 = r92
            r1 = 16
            int r3 = (r93 > r1 ? 1 : (r93 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r93
            goto Le
        Lb:
            long r3 = r0.focusedTextColor
            r6 = r3
        Le:
            int r3 = (r95 > r1 ? 1 : (r95 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r95
            goto L18
        L15:
            long r3 = r0.unfocusedTextColor
            r8 = r3
        L18:
            int r3 = (r97 > r1 ? 1 : (r97 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r97
            goto L22
        L1f:
            long r3 = r0.disabledTextColor
            r10 = r3
        L22:
            int r3 = (r99 > r1 ? 1 : (r99 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r99
            goto L2c
        L29:
            long r3 = r0.errorTextColor
            r12 = r3
        L2c:
            int r3 = (r101 > r1 ? 1 : (r101 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r101
            goto L36
        L33:
            long r3 = r0.focusedContainerColor
            r14 = r3
        L36:
            int r3 = (r103 > r1 ? 1 : (r103 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r103
            goto L41
        L3d:
            long r3 = r0.unfocusedContainerColor
            r16 = r3
        L41:
            int r3 = (r105 > r1 ? 1 : (r105 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r105
            goto L4c
        L48:
            long r3 = r0.disabledContainerColor
            r18 = r3
        L4c:
            int r3 = (r107 > r1 ? 1 : (r107 == r1 ? 0 : -1))
            if (r3 == 0) goto L53
            r20 = r107
            goto L57
        L53:
            long r3 = r0.errorContainerColor
            r20 = r3
        L57:
            int r3 = (r109 > r1 ? 1 : (r109 == r1 ? 0 : -1))
            if (r3 == 0) goto L5e
            r22 = r109
            goto L62
        L5e:
            long r3 = r0.cursorColor
            r22 = r3
        L62:
            int r3 = (r111 > r1 ? 1 : (r111 == r1 ? 0 : -1))
            if (r3 == 0) goto L69
            r24 = r111
            goto L6d
        L69:
            long r3 = r0.errorCursorColor
            r24 = r3
        L6d:
            androidx.compose.material3.TextFieldColors$copy$11 r3 = new androidx.compose.material3.TextFieldColors$copy$11
            r3.<init>(r0)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r4 = r113
            androidx.compose.foundation.text.selection.TextSelectionColors r26 = r0.takeOrElse$material3_release(r4, r3)
            int r3 = (r114 > r1 ? 1 : (r114 == r1 ? 0 : -1))
            if (r3 == 0) goto L81
            r27 = r114
            goto L85
        L81:
            long r3 = r0.focusedIndicatorColor
            r27 = r3
        L85:
            int r3 = (r116 > r1 ? 1 : (r116 == r1 ? 0 : -1))
            if (r3 == 0) goto L8c
            r29 = r116
            goto L90
        L8c:
            long r3 = r0.unfocusedIndicatorColor
            r29 = r3
        L90:
            int r3 = (r118 > r1 ? 1 : (r118 == r1 ? 0 : -1))
            if (r3 == 0) goto L97
            r31 = r118
            goto L9b
        L97:
            long r3 = r0.disabledIndicatorColor
            r31 = r3
        L9b:
            int r3 = (r120 > r1 ? 1 : (r120 == r1 ? 0 : -1))
            if (r3 == 0) goto La2
            r33 = r120
            goto La6
        La2:
            long r3 = r0.errorIndicatorColor
            r33 = r3
        La6:
            int r3 = (r122 > r1 ? 1 : (r122 == r1 ? 0 : -1))
            if (r3 == 0) goto Lad
            r35 = r122
            goto Lb1
        Lad:
            long r3 = r0.focusedLeadingIconColor
            r35 = r3
        Lb1:
            int r3 = (r124 > r1 ? 1 : (r124 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb8
            r37 = r124
            goto Lbc
        Lb8:
            long r3 = r0.unfocusedLeadingIconColor
            r37 = r3
        Lbc:
            int r3 = (r126 > r1 ? 1 : (r126 == r1 ? 0 : -1))
            if (r3 == 0) goto Lc3
            r39 = r126
            goto Lc7
        Lc3:
            long r3 = r0.disabledLeadingIconColor
            r39 = r3
        Lc7:
            int r3 = (r128 > r1 ? 1 : (r128 == r1 ? 0 : -1))
            if (r3 == 0) goto Lce
            r41 = r128
            goto Ld2
        Lce:
            long r3 = r0.errorLeadingIconColor
            r41 = r3
        Ld2:
            int r3 = (r130 > r1 ? 1 : (r130 == r1 ? 0 : -1))
            if (r3 == 0) goto Ld9
            r43 = r130
            goto Ldd
        Ld9:
            long r3 = r0.focusedTrailingIconColor
            r43 = r3
        Ldd:
            int r3 = (r132 > r1 ? 1 : (r132 == r1 ? 0 : -1))
            if (r3 == 0) goto Le4
            r45 = r132
            goto Le8
        Le4:
            long r3 = r0.unfocusedTrailingIconColor
            r45 = r3
        Le8:
            int r3 = (r134 > r1 ? 1 : (r134 == r1 ? 0 : -1))
            if (r3 == 0) goto Lef
            r47 = r134
            goto Lf3
        Lef:
            long r3 = r0.disabledTrailingIconColor
            r47 = r3
        Lf3:
            int r3 = (r136 > r1 ? 1 : (r136 == r1 ? 0 : -1))
            if (r3 == 0) goto Lfa
            r49 = r136
            goto Lfe
        Lfa:
            long r3 = r0.errorTrailingIconColor
            r49 = r3
        Lfe:
            int r3 = (r138 > r1 ? 1 : (r138 == r1 ? 0 : -1))
            if (r3 == 0) goto L105
            r51 = r138
            goto L109
        L105:
            long r3 = r0.focusedLabelColor
            r51 = r3
        L109:
            int r3 = (r140 > r1 ? 1 : (r140 == r1 ? 0 : -1))
            if (r3 == 0) goto L110
            r53 = r140
            goto L114
        L110:
            long r3 = r0.unfocusedLabelColor
            r53 = r3
        L114:
            int r3 = (r142 > r1 ? 1 : (r142 == r1 ? 0 : -1))
            if (r3 == 0) goto L11b
            r55 = r142
            goto L11f
        L11b:
            long r3 = r0.disabledLabelColor
            r55 = r3
        L11f:
            int r3 = (r144 > r1 ? 1 : (r144 == r1 ? 0 : -1))
            if (r3 == 0) goto L126
            r57 = r144
            goto L12a
        L126:
            long r3 = r0.errorLabelColor
            r57 = r3
        L12a:
            int r3 = (r146 > r1 ? 1 : (r146 == r1 ? 0 : -1))
            if (r3 == 0) goto L131
            r59 = r146
            goto L135
        L131:
            long r3 = r0.focusedPlaceholderColor
            r59 = r3
        L135:
            int r3 = (r148 > r1 ? 1 : (r148 == r1 ? 0 : -1))
            if (r3 == 0) goto L13c
            r61 = r148
            goto L140
        L13c:
            long r3 = r0.unfocusedPlaceholderColor
            r61 = r3
        L140:
            int r3 = (r150 > r1 ? 1 : (r150 == r1 ? 0 : -1))
            if (r3 == 0) goto L147
            r63 = r150
            goto L14b
        L147:
            long r3 = r0.disabledPlaceholderColor
            r63 = r3
        L14b:
            int r3 = (r152 > r1 ? 1 : (r152 == r1 ? 0 : -1))
            if (r3 == 0) goto L152
            r65 = r152
            goto L156
        L152:
            long r3 = r0.errorPlaceholderColor
            r65 = r3
        L156:
            int r3 = (r154 > r1 ? 1 : (r154 == r1 ? 0 : -1))
            if (r3 == 0) goto L15d
            r67 = r154
            goto L161
        L15d:
            long r3 = r0.focusedSupportingTextColor
            r67 = r3
        L161:
            int r3 = (r156 > r1 ? 1 : (r156 == r1 ? 0 : -1))
            if (r3 == 0) goto L168
            r69 = r156
            goto L16c
        L168:
            long r3 = r0.unfocusedSupportingTextColor
            r69 = r3
        L16c:
            int r3 = (r158 > r1 ? 1 : (r158 == r1 ? 0 : -1))
            if (r3 == 0) goto L173
            r71 = r158
            goto L177
        L173:
            long r3 = r0.disabledSupportingTextColor
            r71 = r3
        L177:
            int r3 = (r160 > r1 ? 1 : (r160 == r1 ? 0 : -1))
            if (r3 == 0) goto L17e
            r73 = r160
            goto L182
        L17e:
            long r3 = r0.errorSupportingTextColor
            r73 = r3
        L182:
            int r3 = (r162 > r1 ? 1 : (r162 == r1 ? 0 : -1))
            if (r3 == 0) goto L189
            r75 = r162
            goto L18d
        L189:
            long r3 = r0.focusedPrefixColor
            r75 = r3
        L18d:
            int r3 = (r164 > r1 ? 1 : (r164 == r1 ? 0 : -1))
            if (r3 == 0) goto L194
            r77 = r164
            goto L198
        L194:
            long r3 = r0.unfocusedPrefixColor
            r77 = r3
        L198:
            int r3 = (r166 > r1 ? 1 : (r166 == r1 ? 0 : -1))
            if (r3 == 0) goto L19f
            r79 = r166
            goto L1a3
        L19f:
            long r3 = r0.disabledPrefixColor
            r79 = r3
        L1a3:
            int r3 = (r168 > r1 ? 1 : (r168 == r1 ? 0 : -1))
            if (r3 == 0) goto L1aa
            r81 = r168
            goto L1ae
        L1aa:
            long r3 = r0.errorPrefixColor
            r81 = r3
        L1ae:
            int r3 = (r170 > r1 ? 1 : (r170 == r1 ? 0 : -1))
            if (r3 == 0) goto L1b5
            r83 = r170
            goto L1b9
        L1b5:
            long r3 = r0.focusedSuffixColor
            r83 = r3
        L1b9:
            int r3 = (r172 > r1 ? 1 : (r172 == r1 ? 0 : -1))
            if (r3 == 0) goto L1c0
            r85 = r172
            goto L1c4
        L1c0:
            long r3 = r0.unfocusedSuffixColor
            r85 = r3
        L1c4:
            int r3 = (r174 > r1 ? 1 : (r174 == r1 ? 0 : -1))
            if (r3 == 0) goto L1cb
            r87 = r174
            goto L1cf
        L1cb:
            long r3 = r0.disabledSuffixColor
            r87 = r3
        L1cf:
            int r1 = (r176 > r1 ? 1 : (r176 == r1 ? 0 : -1))
            if (r1 == 0) goto L1d6
            r89 = r176
            goto L1da
        L1d6:
            long r1 = r0.errorSuffixColor
            r89 = r1
        L1da:
            androidx.compose.material3.TextFieldColors r1 = new androidx.compose.material3.TextFieldColors
            r5 = r1
            r91 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49, r51, r53, r55, r57, r59, r61, r63, r65, r67, r69, r71, r73, r75, r77, r79, r81, r83, r85, r87, r89, r91)
            return r1
    }

    /* renamed from: cursorColor-vNxB06k$material3_release  reason: not valid java name */
    public final long m2292cursorColorvNxB06k$material3_release(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L5
            long r0 = r2.errorCursorColor
            goto L7
        L5:
            long r0 = r2.cursorColor
        L7:
            return r0
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L1e9
            boolean r2 = r7 instanceof androidx.compose.material3.TextFieldColors
            if (r2 != 0) goto Ld
            goto L1e9
        Ld:
            long r2 = r6.focusedTextColor
            androidx.compose.material3.TextFieldColors r7 = (androidx.compose.material3.TextFieldColors) r7
            long r4 = r7.focusedTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1a
            return r1
        L1a:
            long r2 = r6.unfocusedTextColor
            long r4 = r7.unfocusedTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L25
            return r1
        L25:
            long r2 = r6.disabledTextColor
            long r4 = r7.disabledTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L30
            return r1
        L30:
            long r2 = r6.errorTextColor
            long r4 = r7.errorTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L3b
            return r1
        L3b:
            long r2 = r6.focusedContainerColor
            long r4 = r7.focusedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L46
            return r1
        L46:
            long r2 = r6.unfocusedContainerColor
            long r4 = r7.unfocusedContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L51
            return r1
        L51:
            long r2 = r6.disabledContainerColor
            long r4 = r7.disabledContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            long r2 = r6.errorContainerColor
            long r4 = r7.errorContainerColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L67
            return r1
        L67:
            long r2 = r6.cursorColor
            long r4 = r7.cursorColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L72
            return r1
        L72:
            long r2 = r6.errorCursorColor
            long r4 = r7.errorCursorColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L7d
            return r1
        L7d:
            androidx.compose.foundation.text.selection.TextSelectionColors r2 = r6.textSelectionColors
            androidx.compose.foundation.text.selection.TextSelectionColors r3 = r7.textSelectionColors
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L88
            return r1
        L88:
            long r2 = r6.focusedIndicatorColor
            long r4 = r7.focusedIndicatorColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L93
            return r1
        L93:
            long r2 = r6.unfocusedIndicatorColor
            long r4 = r7.unfocusedIndicatorColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L9e
            return r1
        L9e:
            long r2 = r6.disabledIndicatorColor
            long r4 = r7.disabledIndicatorColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto La9
            return r1
        La9:
            long r2 = r6.errorIndicatorColor
            long r4 = r7.errorIndicatorColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto Lb4
            return r1
        Lb4:
            long r2 = r6.focusedLeadingIconColor
            long r4 = r7.focusedLeadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto Lbf
            return r1
        Lbf:
            long r2 = r6.unfocusedLeadingIconColor
            long r4 = r7.unfocusedLeadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto Lca
            return r1
        Lca:
            long r2 = r6.disabledLeadingIconColor
            long r4 = r7.disabledLeadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto Ld5
            return r1
        Ld5:
            long r2 = r6.errorLeadingIconColor
            long r4 = r7.errorLeadingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto Le0
            return r1
        Le0:
            long r2 = r6.focusedTrailingIconColor
            long r4 = r7.focusedTrailingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto Leb
            return r1
        Leb:
            long r2 = r6.unfocusedTrailingIconColor
            long r4 = r7.unfocusedTrailingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto Lf6
            return r1
        Lf6:
            long r2 = r6.disabledTrailingIconColor
            long r4 = r7.disabledTrailingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L101
            return r1
        L101:
            long r2 = r6.errorTrailingIconColor
            long r4 = r7.errorTrailingIconColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L10c
            return r1
        L10c:
            long r2 = r6.focusedLabelColor
            long r4 = r7.focusedLabelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L117
            return r1
        L117:
            long r2 = r6.unfocusedLabelColor
            long r4 = r7.unfocusedLabelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L122
            return r1
        L122:
            long r2 = r6.disabledLabelColor
            long r4 = r7.disabledLabelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L12d
            return r1
        L12d:
            long r2 = r6.errorLabelColor
            long r4 = r7.errorLabelColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L138
            return r1
        L138:
            long r2 = r6.focusedPlaceholderColor
            long r4 = r7.focusedPlaceholderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L143
            return r1
        L143:
            long r2 = r6.unfocusedPlaceholderColor
            long r4 = r7.unfocusedPlaceholderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L14e
            return r1
        L14e:
            long r2 = r6.disabledPlaceholderColor
            long r4 = r7.disabledPlaceholderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L159
            return r1
        L159:
            long r2 = r6.errorPlaceholderColor
            long r4 = r7.errorPlaceholderColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L164
            return r1
        L164:
            long r2 = r6.focusedSupportingTextColor
            long r4 = r7.focusedSupportingTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L16f
            return r1
        L16f:
            long r2 = r6.unfocusedSupportingTextColor
            long r4 = r7.unfocusedSupportingTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L17a
            return r1
        L17a:
            long r2 = r6.disabledSupportingTextColor
            long r4 = r7.disabledSupportingTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L185
            return r1
        L185:
            long r2 = r6.errorSupportingTextColor
            long r4 = r7.errorSupportingTextColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L190
            return r1
        L190:
            long r2 = r6.focusedPrefixColor
            long r4 = r7.focusedPrefixColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L19b
            return r1
        L19b:
            long r2 = r6.unfocusedPrefixColor
            long r4 = r7.unfocusedPrefixColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1a6
            return r1
        L1a6:
            long r2 = r6.disabledPrefixColor
            long r4 = r7.disabledPrefixColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1b1
            return r1
        L1b1:
            long r2 = r6.errorPrefixColor
            long r4 = r7.errorPrefixColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1bc
            return r1
        L1bc:
            long r2 = r6.focusedSuffixColor
            long r4 = r7.focusedSuffixColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1c7
            return r1
        L1c7:
            long r2 = r6.unfocusedSuffixColor
            long r4 = r7.unfocusedSuffixColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1d2
            return r1
        L1d2:
            long r2 = r6.disabledSuffixColor
            long r4 = r7.disabledSuffixColor
            boolean r2 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r2 != 0) goto L1dd
            return r1
        L1dd:
            long r2 = r6.errorSuffixColor
            long r4 = r7.errorSuffixColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto L1e8
            return r1
        L1e8:
            return r0
        L1e9:
            return r1
    }

    /* renamed from: getCursorColor-0d7_KjU  reason: not valid java name */
    public final long m2293getCursorColor0d7_KjU() {
            r2 = this;
            long r0 = r2.cursorColor
            return r0
    }

    /* renamed from: getDisabledContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2294getDisabledContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledContainerColor
            return r0
    }

    /* renamed from: getDisabledIndicatorColor-0d7_KjU  reason: not valid java name */
    public final long m2295getDisabledIndicatorColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledIndicatorColor
            return r0
    }

    /* renamed from: getDisabledLabelColor-0d7_KjU  reason: not valid java name */
    public final long m2296getDisabledLabelColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledLabelColor
            return r0
    }

    /* renamed from: getDisabledLeadingIconColor-0d7_KjU  reason: not valid java name */
    public final long m2297getDisabledLeadingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledLeadingIconColor
            return r0
    }

    /* renamed from: getDisabledPlaceholderColor-0d7_KjU  reason: not valid java name */
    public final long m2298getDisabledPlaceholderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledPlaceholderColor
            return r0
    }

    /* renamed from: getDisabledPrefixColor-0d7_KjU  reason: not valid java name */
    public final long m2299getDisabledPrefixColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledPrefixColor
            return r0
    }

    /* renamed from: getDisabledSuffixColor-0d7_KjU  reason: not valid java name */
    public final long m2300getDisabledSuffixColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledSuffixColor
            return r0
    }

    /* renamed from: getDisabledSupportingTextColor-0d7_KjU  reason: not valid java name */
    public final long m2301getDisabledSupportingTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledSupportingTextColor
            return r0
    }

    /* renamed from: getDisabledTextColor-0d7_KjU  reason: not valid java name */
    public final long m2302getDisabledTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledTextColor
            return r0
    }

    /* renamed from: getDisabledTrailingIconColor-0d7_KjU  reason: not valid java name */
    public final long m2303getDisabledTrailingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledTrailingIconColor
            return r0
    }

    /* renamed from: getErrorContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2304getErrorContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorContainerColor
            return r0
    }

    /* renamed from: getErrorCursorColor-0d7_KjU  reason: not valid java name */
    public final long m2305getErrorCursorColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorCursorColor
            return r0
    }

    /* renamed from: getErrorIndicatorColor-0d7_KjU  reason: not valid java name */
    public final long m2306getErrorIndicatorColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorIndicatorColor
            return r0
    }

    /* renamed from: getErrorLabelColor-0d7_KjU  reason: not valid java name */
    public final long m2307getErrorLabelColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorLabelColor
            return r0
    }

    /* renamed from: getErrorLeadingIconColor-0d7_KjU  reason: not valid java name */
    public final long m2308getErrorLeadingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorLeadingIconColor
            return r0
    }

    /* renamed from: getErrorPlaceholderColor-0d7_KjU  reason: not valid java name */
    public final long m2309getErrorPlaceholderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorPlaceholderColor
            return r0
    }

    /* renamed from: getErrorPrefixColor-0d7_KjU  reason: not valid java name */
    public final long m2310getErrorPrefixColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorPrefixColor
            return r0
    }

    /* renamed from: getErrorSuffixColor-0d7_KjU  reason: not valid java name */
    public final long m2311getErrorSuffixColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorSuffixColor
            return r0
    }

    /* renamed from: getErrorSupportingTextColor-0d7_KjU  reason: not valid java name */
    public final long m2312getErrorSupportingTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorSupportingTextColor
            return r0
    }

    /* renamed from: getErrorTextColor-0d7_KjU  reason: not valid java name */
    public final long m2313getErrorTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorTextColor
            return r0
    }

    /* renamed from: getErrorTrailingIconColor-0d7_KjU  reason: not valid java name */
    public final long m2314getErrorTrailingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.errorTrailingIconColor
            return r0
    }

    /* renamed from: getFocusedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2315getFocusedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedContainerColor
            return r0
    }

    /* renamed from: getFocusedIndicatorColor-0d7_KjU  reason: not valid java name */
    public final long m2316getFocusedIndicatorColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedIndicatorColor
            return r0
    }

    /* renamed from: getFocusedLabelColor-0d7_KjU  reason: not valid java name */
    public final long m2317getFocusedLabelColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedLabelColor
            return r0
    }

    /* renamed from: getFocusedLeadingIconColor-0d7_KjU  reason: not valid java name */
    public final long m2318getFocusedLeadingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedLeadingIconColor
            return r0
    }

    /* renamed from: getFocusedPlaceholderColor-0d7_KjU  reason: not valid java name */
    public final long m2319getFocusedPlaceholderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedPlaceholderColor
            return r0
    }

    /* renamed from: getFocusedPrefixColor-0d7_KjU  reason: not valid java name */
    public final long m2320getFocusedPrefixColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedPrefixColor
            return r0
    }

    /* renamed from: getFocusedSuffixColor-0d7_KjU  reason: not valid java name */
    public final long m2321getFocusedSuffixColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedSuffixColor
            return r0
    }

    /* renamed from: getFocusedSupportingTextColor-0d7_KjU  reason: not valid java name */
    public final long m2322getFocusedSupportingTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedSupportingTextColor
            return r0
    }

    /* renamed from: getFocusedTextColor-0d7_KjU  reason: not valid java name */
    public final long m2323getFocusedTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedTextColor
            return r0
    }

    /* renamed from: getFocusedTrailingIconColor-0d7_KjU  reason: not valid java name */
    public final long m2324getFocusedTrailingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.focusedTrailingIconColor
            return r0
    }

    public final androidx.compose.foundation.text.selection.TextSelectionColors getTextSelectionColors() {
            r1 = this;
            androidx.compose.foundation.text.selection.TextSelectionColors r0 = r1.textSelectionColors
            return r0
    }

    /* renamed from: getUnfocusedContainerColor-0d7_KjU  reason: not valid java name */
    public final long m2325getUnfocusedContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedContainerColor
            return r0
    }

    /* renamed from: getUnfocusedIndicatorColor-0d7_KjU  reason: not valid java name */
    public final long m2326getUnfocusedIndicatorColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedIndicatorColor
            return r0
    }

    /* renamed from: getUnfocusedLabelColor-0d7_KjU  reason: not valid java name */
    public final long m2327getUnfocusedLabelColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedLabelColor
            return r0
    }

    /* renamed from: getUnfocusedLeadingIconColor-0d7_KjU  reason: not valid java name */
    public final long m2328getUnfocusedLeadingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedLeadingIconColor
            return r0
    }

    /* renamed from: getUnfocusedPlaceholderColor-0d7_KjU  reason: not valid java name */
    public final long m2329getUnfocusedPlaceholderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedPlaceholderColor
            return r0
    }

    /* renamed from: getUnfocusedPrefixColor-0d7_KjU  reason: not valid java name */
    public final long m2330getUnfocusedPrefixColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedPrefixColor
            return r0
    }

    /* renamed from: getUnfocusedSuffixColor-0d7_KjU  reason: not valid java name */
    public final long m2331getUnfocusedSuffixColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedSuffixColor
            return r0
    }

    /* renamed from: getUnfocusedSupportingTextColor-0d7_KjU  reason: not valid java name */
    public final long m2332getUnfocusedSupportingTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedSupportingTextColor
            return r0
    }

    /* renamed from: getUnfocusedTextColor-0d7_KjU  reason: not valid java name */
    public final long m2333getUnfocusedTextColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedTextColor
            return r0
    }

    /* renamed from: getUnfocusedTrailingIconColor-0d7_KjU  reason: not valid java name */
    public final long m2334getUnfocusedTrailingIconColor0d7_KjU() {
            r2 = this;
            long r0 = r2.unfocusedTrailingIconColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.focusedTextColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.unfocusedTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.cursorColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorCursorColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.text.selection.TextSelectionColors r1 = r3.textSelectionColors
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedIndicatorColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedIndicatorColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledIndicatorColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorIndicatorColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedLeadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedLeadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledLeadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorLeadingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedTrailingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedTrailingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledTrailingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorTrailingIconColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedLabelColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedLabelColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledLabelColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorLabelColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedPlaceholderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedPlaceholderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledPlaceholderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorPlaceholderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedSupportingTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedSupportingTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledSupportingTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorSupportingTextColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedPrefixColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedPrefixColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledPrefixColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorPrefixColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.focusedSuffixColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.unfocusedSuffixColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledSuffixColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.errorSuffixColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    /* renamed from: indicatorColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2335indicatorColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledIndicatorColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorIndicatorColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedIndicatorColor
            goto L11
        Lf:
            long r1 = r0.unfocusedIndicatorColor
        L11:
            return r1
    }

    /* renamed from: labelColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2336labelColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledLabelColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorLabelColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedLabelColor
            goto L11
        Lf:
            long r1 = r0.unfocusedLabelColor
        L11:
            return r1
    }

    /* renamed from: leadingIconColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2337leadingIconColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledLeadingIconColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorLeadingIconColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedLeadingIconColor
            goto L11
        Lf:
            long r1 = r0.unfocusedLeadingIconColor
        L11:
            return r1
    }

    /* renamed from: placeholderColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2338placeholderColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledPlaceholderColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorPlaceholderColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedPlaceholderColor
            goto L11
        Lf:
            long r1 = r0.unfocusedPlaceholderColor
        L11:
            return r1
    }

    /* renamed from: prefixColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2339prefixColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledPrefixColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorPrefixColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedPrefixColor
            goto L11
        Lf:
            long r1 = r0.unfocusedPrefixColor
        L11:
            return r1
    }

    /* renamed from: suffixColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2340suffixColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledSuffixColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorSuffixColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedSuffixColor
            goto L11
        Lf:
            long r1 = r0.unfocusedSuffixColor
        L11:
            return r1
    }

    /* renamed from: supportingTextColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2341supportingTextColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledSupportingTextColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorSupportingTextColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedSupportingTextColor
            goto L11
        Lf:
            long r1 = r0.unfocusedSupportingTextColor
        L11:
            return r1
    }

    public final androidx.compose.foundation.text.selection.TextSelectionColors takeOrElse$material3_release(androidx.compose.foundation.text.selection.TextSelectionColors r1, kotlin.jvm.functions.Function0<androidx.compose.foundation.text.selection.TextSelectionColors> r2) {
            r0 = this;
            if (r1 != 0) goto L8
            java.lang.Object r1 = r2.invoke()
            androidx.compose.foundation.text.selection.TextSelectionColors r1 = (androidx.compose.foundation.text.selection.TextSelectionColors) r1
        L8:
            return r1
    }

    /* renamed from: textColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2342textColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledTextColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorTextColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedTextColor
            goto L11
        Lf:
            long r1 = r0.unfocusedTextColor
        L11:
            return r1
    }

    /* renamed from: trailingIconColor-XeAY9LY$material3_release  reason: not valid java name */
    public final long m2343trailingIconColorXeAY9LY$material3_release(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto L5
            long r1 = r0.disabledTrailingIconColor
            goto L11
        L5:
            if (r2 == 0) goto La
            long r1 = r0.errorTrailingIconColor
            goto L11
        La:
            if (r3 == 0) goto Lf
            long r1 = r0.focusedTrailingIconColor
            goto L11
        Lf:
            long r1 = r0.unfocusedTrailingIconColor
        L11:
            return r1
    }
}
