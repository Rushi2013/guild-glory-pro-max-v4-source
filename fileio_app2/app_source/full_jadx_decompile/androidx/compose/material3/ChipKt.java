package androidx.compose.material3;
/* compiled from: Chip.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a¨\u0001\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0002\u0010%\u001a¦\u0001\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010#\u001a\u00020$H\u0007¢\u0006\u0002\u0010'\u001a»\u0001\u0010(\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00012\b\u0010#\u001a\u0004\u0018\u00010$H\u0003ø\u0001\u0000¢\u0006\u0004\b/\u00100\u001a\u0094\u0001\u00101\u001a\u00020\u00112\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0013\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0006\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0001H\u0003ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a¨\u0001\u00107\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0002\u0010%\u001a¦\u0001\u00107\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010#\u001a\u00020$H\u0007¢\u0006\u0002\u0010'\u001a°\u0001\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00192\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020:2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0002\u0010<\u001a\u0091\u0001\u0010=\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010>\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0002\u0010?\u001a\u008f\u0001\u0010=\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010>\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010#\u001a\u00020$H\u0007¢\u0006\u0002\u0010@\u001a°\u0001\u0010A\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00192\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020:2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0002\u0010<\u001aÇ\u0001\u0010B\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00192\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020:2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0002\u0010C\u001aÐ\u0001\u0010D\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\u0006\u0010)\u001a\u00020*2\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0013\u00102\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020:2\b\u0010\u001f\u001a\u0004\u0018\u00010;2\b\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u00012\b\u0010#\u001a\u0004\u0018\u00010$H\u0003ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001a\u0091\u0001\u0010G\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010>\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$H\u0007¢\u0006\u0002\u0010?\u001a\u008f\u0001\u0010G\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00132\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192\u0015\b\u0002\u0010>\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010&2\b\b\u0002\u0010#\u001a\u00020$H\u0007¢\u0006\u0002\u0010@\u001a&\u0010H\u001a\u00020\u00012\b\b\u0002\u0010I\u001a\u00020\u00192\b\b\u0002\u0010J\u001a\u00020\u00192\b\b\u0002\u0010K\u001a\u00020\u0019H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\u000b\u001a\u00020\f*\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006L"}, d2 = {"AssistChipPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "FilterChipPadding", "HorizontalElementsPadding", "Landroidx/compose/ui/unit/Dp;", "F", "LabelLayoutId", "", "LeadingIconLayoutId", "SuggestionChipPadding", "TrailingIconLayoutId", "defaultSuggestionChipColors", "Landroidx/compose/material3/ChipColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultSuggestionChipColors", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/ChipColors;", "AssistChip", "", "onClick", "Lkotlin/Function0;", "label", "Landroidx/compose/runtime/Composable;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "leadingIcon", "trailingIcon", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "elevation", "Landroidx/compose/material3/ChipElevation;", "border", "Landroidx/compose/foundation/BorderStroke;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ChipColors;Landroidx/compose/material3/ChipElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/material3/ChipBorder;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ChipColors;Landroidx/compose/material3/ChipElevation;Landroidx/compose/material3/ChipBorder;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "Chip", "labelTextStyle", "Landroidx/compose/ui/text/TextStyle;", "labelColor", "Landroidx/compose/ui/graphics/Color;", "minHeight", "paddingValues", "Chip-nkUnTEs", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ChipColors;Landroidx/compose/material3/ChipElevation;Landroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "ChipContent", "avatar", "leadingIconColor", "trailingIconColor", "ChipContent-fe0OD_I", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;I)V", "ElevatedAssistChip", "ElevatedFilterChip", "selected", "Landroidx/compose/material3/SelectableChipColors;", "Landroidx/compose/material3/SelectableChipElevation;", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SelectableChipColors;Landroidx/compose/material3/SelectableChipElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "ElevatedSuggestionChip", "icon", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ChipColors;Landroidx/compose/material3/ChipElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/ChipColors;Landroidx/compose/material3/ChipElevation;Landroidx/compose/material3/ChipBorder;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "FilterChip", "InputChip", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SelectableChipColors;Landroidx/compose/material3/SelectableChipElevation;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "SelectableChip", "SelectableChip-u0RnIRE", "(ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SelectableChipColors;Landroidx/compose/material3/SelectableChipElevation;Landroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V", "SuggestionChip", "inputChipPadding", "hasAvatar", "hasLeadingIcon", "hasTrailingIcon", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ChipKt {
    private static final androidx.compose.foundation.layout.PaddingValues AssistChipPadding = null;
    private static final androidx.compose.foundation.layout.PaddingValues FilterChipPadding = null;
    private static final float HorizontalElementsPadding = 0.0f;
    private static final java.lang.String LabelLayoutId = "label";
    private static final java.lang.String LeadingIconLayoutId = "leadingIcon";
    private static final androidx.compose.foundation.layout.PaddingValues SuggestionChipPadding = null;
    private static final java.lang.String TrailingIconLayoutId = "trailingIcon";

    static {
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.ChipKt.HorizontalElementsPadding = r0
            r1 = 0
            r2 = 2
            r3 = 0
            androidx.compose.foundation.layout.PaddingValues r4 = androidx.compose.foundation.layout.PaddingKt.m676PaddingValuesYgX7TsA$default(r0, r1, r2, r3)
            androidx.compose.material3.ChipKt.AssistChipPadding = r4
            androidx.compose.foundation.layout.PaddingValues r4 = androidx.compose.foundation.layout.PaddingKt.m676PaddingValuesYgX7TsA$default(r0, r1, r2, r3)
            androidx.compose.material3.ChipKt.FilterChipPadding = r4
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m676PaddingValuesYgX7TsA$default(r0, r1, r2, r3)
            androidx.compose.material3.ChipKt.SuggestionChipPadding = r0
            return
    }

    public static final void AssistChip(kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.ui.Modifier r38, boolean r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.ui.graphics.Shape r42, androidx.compose.material3.ChipColors r43, androidx.compose.material3.ChipElevation r44, androidx.compose.foundation.BorderStroke r45, androidx.compose.foundation.interaction.MutableInteractionSource r46, androidx.compose.runtime.Composer r47, int r48, int r49, int r50) {
            r12 = r48
            r14 = r50
            r0 = 313450168(0x12aedeb8, float:1.1035848E-27)
            r1 = r47
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(AssistChip)P(8,5,7,3,6,10,9,1,2)126@6277L5,127@6328L18,128@6399L21,129@6469L25,137@6729L5,132@6561L541:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L1b
            r1 = r12 | 6
            r13 = r36
            goto L2d
        L1b:
            r1 = r12 & 6
            r13 = r36
            if (r1 != 0) goto L2c
            boolean r1 = r11.changedInstance(r13)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r12
            goto L2d
        L2c:
            r1 = r12
        L2d:
            r4 = r14 & 2
            if (r4 == 0) goto L36
            r1 = r1 | 48
            r15 = r37
            goto L48
        L36:
            r4 = r12 & 48
            r15 = r37
            if (r4 != 0) goto L48
            boolean r4 = r11.changedInstance(r15)
            if (r4 == 0) goto L45
            r4 = 32
            goto L47
        L45:
            r4 = 16
        L47:
            r1 = r1 | r4
        L48:
            r4 = r14 & 4
            if (r4 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r5 = r12 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L62
            r5 = r38
            boolean r6 = r11.changed(r5)
            if (r6 == 0) goto L5e
            r6 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r6 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r6
            goto L64
        L62:
            r5 = r38
        L64:
            r6 = r14 & 8
            if (r6 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r7 = r12 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7e
            r7 = r39
            boolean r8 = r11.changed(r7)
            if (r8 == 0) goto L7a
            r8 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r8 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r8
            goto L80
        L7e:
            r7 = r39
        L80:
            r8 = r14 & 16
            if (r8 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r9 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9a
            r9 = r40
            boolean r10 = r11.changedInstance(r9)
            if (r10 == 0) goto L96
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r10 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r10
            goto L9c
        L9a:
            r9 = r40
        L9c:
            r10 = r14 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La7
            r1 = r1 | r16
            r2 = r41
            goto Lba
        La7:
            r16 = r12 & r16
            r2 = r41
            if (r16 != 0) goto Lba
            boolean r16 = r11.changedInstance(r2)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r1 = r1 | r16
        Lba:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r12 & r16
            if (r16 != 0) goto Ld4
            r16 = r14 & 64
            r0 = r42
            if (r16 != 0) goto Lcf
            boolean r17 = r11.changed(r0)
            if (r17 == 0) goto Lcf
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r1 = r1 | r17
            goto Ld6
        Ld4:
            r0 = r42
        Ld6:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r12 & r17
            if (r17 != 0) goto Lf2
            r3 = r14 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto Leb
            r3 = r43
            boolean r18 = r11.changed(r3)
            if (r18 == 0) goto Led
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Leb:
            r3 = r43
        Led:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r1 = r1 | r18
            goto Lf4
        Lf2:
            r3 = r43
        Lf4:
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r12 & r18
            if (r18 != 0) goto L110
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L109
            r0 = r44
            boolean r18 = r11.changed(r0)
            if (r18 == 0) goto L10b
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10d
        L109:
            r0 = r44
        L10b:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10d:
            r1 = r1 | r18
            goto L112
        L110:
            r0 = r44
        L112:
            r18 = 805306368(0x30000000, float:4.656613E-10)
            r18 = r12 & r18
            if (r18 != 0) goto L12e
            r0 = r14 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L127
            r0 = r45
            boolean r18 = r11.changed(r0)
            if (r18 == 0) goto L129
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12b
        L127:
            r0 = r45
        L129:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        L12b:
            r1 = r1 | r18
            goto L130
        L12e:
            r0 = r45
        L130:
            r9 = r14 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L13d
            r18 = r49 | 6
            r35 = r18
            r18 = r9
            r9 = r35
            goto L15b
        L13d:
            r18 = r49 & 6
            if (r18 != 0) goto L155
            r18 = r9
            r9 = r46
            boolean r19 = r11.changed(r9)
            if (r19 == 0) goto L14e
            r19 = 4
            goto L150
        L14e:
            r19 = 2
        L150:
            r19 = r49 | r19
            r9 = r19
            goto L15b
        L155:
            r18 = r9
            r9 = r46
            r9 = r49
        L15b:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r19
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L185
            r0 = r9 & 3
            r2 = 2
            if (r0 != r2) goto L185
            boolean r0 = r11.getSkipping()
            if (r0 != 0) goto L171
            goto L185
        L171:
            r11.skipToGroupEnd()
            r6 = r41
            r9 = r44
            r10 = r45
            r12 = r46
            r8 = r3
            r3 = r5
            r4 = r7
            r5 = r40
            r7 = r42
            goto L304
        L185:
            r11.startDefaults()
            r0 = r12 & 1
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r17 = -3670017(0xffffffffffc7ffff, float:NaN)
            r47 = r9
            r9 = 6
            if (r0 == 0) goto L1cb
            boolean r0 = r11.getDefaultsInvalid()
            if (r0 == 0) goto L19c
            goto L1cb
        L19c:
            r11.skipToGroupEnd()
            r0 = r14 & 64
            if (r0 == 0) goto L1a5
            r1 = r1 & r17
        L1a5:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1aa
            r1 = r1 & r2
        L1aa:
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1b2
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r1 = r1 & r0
        L1b2:
            r0 = r14 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L1ba
            r0 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r1 = r1 & r0
        L1ba:
            r0 = r40
            r2 = r42
            r4 = r44
            r6 = r45
            r8 = r46
            r34 = r47
            r9 = r1
            r1 = r41
            goto L276
        L1cb:
            if (r4 == 0) goto L1d2
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1d3
        L1d2:
            r0 = r5
        L1d3:
            if (r6 == 0) goto L1d9
            r4 = 1
            r19 = r4
            goto L1db
        L1d9:
            r19 = r7
        L1db:
            r20 = 0
            if (r8 == 0) goto L1e2
            r21 = r20
            goto L1e4
        L1e2:
            r21 = r40
        L1e4:
            if (r10 == 0) goto L1e9
            r22 = r20
            goto L1eb
        L1e9:
            r22 = r41
        L1eb:
            r4 = r14 & 64
            if (r4 == 0) goto L1fa
            androidx.compose.material3.AssistChipDefaults r4 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r4 = r4.getShape(r11, r9)
            r1 = r1 & r17
            r17 = r4
            goto L1fc
        L1fa:
            r17 = r42
        L1fc:
            r4 = r14 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L207
            androidx.compose.material3.AssistChipDefaults r3 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            androidx.compose.material3.ChipColors r3 = r3.assistChipColors(r11, r9)
            r1 = r1 & r2
        L207:
            r24 = r1
            r23 = r3
            r1 = r14 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L22f
            androidx.compose.material3.AssistChipDefaults r1 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            r10 = 1572864(0x180000, float:2.204052E-39)
            r25 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r11
            r34 = r47
            r9 = r10
            r10 = r25
            androidx.compose.material3.ChipElevation r1 = r1.m1463assistChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r24 = r24 & r2
            r25 = r24
            r24 = r1
            goto L235
        L22f:
            r34 = r47
            r25 = r24
            r24 = r44
        L235:
            r1 = r14 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L255
            androidx.compose.material3.AssistChipDefaults r1 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            int r2 = r25 >> 9
            r2 = r2 & 14
            r9 = r2 | 24576(0x6000, float:3.4438E-41)
            r10 = 14
            r3 = 0
            r5 = 0
            r7 = 0
            r2 = r19
            r8 = r11
            androidx.compose.foundation.BorderStroke r1 = r1.m1461assistChipBorderh1eTWw(r2, r3, r5, r7, r8, r9, r10)
            r2 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r2 = r25 & r2
            goto L259
        L255:
            r1 = r45
            r2 = r25
        L259:
            if (r18 == 0) goto L265
            r5 = r0
            r6 = r1
            r9 = r2
            r2 = r17
            r7 = r19
            r8 = r20
            goto L26e
        L265:
            r8 = r46
            r5 = r0
            r6 = r1
            r9 = r2
            r2 = r17
            r7 = r19
        L26e:
            r0 = r21
            r1 = r22
            r3 = r23
            r4 = r24
        L276:
            r11.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L28a
            java.lang.String r10 = "androidx.compose.material3.AssistChip (Chip.kt:132)"
            r12 = r34
            r13 = 313450168(0x12aedeb8, float:1.1035848E-27)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r9, r12, r10)
            goto L28c
        L28a:
            r12 = r34
        L28c:
            androidx.compose.material3.tokens.AssistChipTokens r10 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r10 = r10.getLabelTextFont()
            r13 = 6
            androidx.compose.ui.text.TextStyle r19 = androidx.compose.material3.TypographyKt.getValue(r10, r11, r13)
            long r20 = r3.m1544labelColorvNxB06k$material3_release(r7)
            androidx.compose.material3.AssistChipDefaults r10 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            float r28 = r10.m1466getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r29 = androidx.compose.material3.ChipKt.AssistChipPadding
            int r10 = r9 >> 6
            r10 = r10 & 14
            int r13 = r9 << 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r10 = r10 | r13
            int r13 = r9 >> 3
            r13 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r13
            int r13 = r9 << 6
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r14 = r14 & r13
            r10 = r10 | r14
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r14 & r13
            r10 = r10 | r14
            r14 = 234881024(0xe000000, float:1.5777218E-30)
            r14 = r14 & r13
            r10 = r10 | r14
            r14 = 1879048192(0x70000000, float:1.5845633E29)
            r13 = r13 & r14
            r32 = r10 | r13
            int r9 = r9 >> 24
            r10 = r9 & 14
            r10 = r10 | 3456(0xd80, float:4.843E-42)
            r9 = r9 & 112(0x70, float:1.57E-43)
            r9 = r9 | r10
            int r10 = r12 << 12
            r12 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r12
            r33 = r9 | r10
            r15 = r5
            r16 = r36
            r17 = r7
            r18 = r37
            r22 = r0
            r23 = r1
            r24 = r2
            r25 = r3
            r26 = r4
            r27 = r6
            r30 = r8
            r31 = r11
            m1553ChipnkUnTEs(r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L2fb
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2fb:
            r9 = r4
            r10 = r6
            r4 = r7
            r12 = r8
            r6 = r1
            r7 = r2
            r8 = r3
            r3 = r5
            r5 = r0
        L304:
            androidx.compose.runtime.ScopeUpdateScope r15 = r11.endRestartGroup()
            if (r15 == 0) goto L323
            androidx.compose.material3.ChipKt$AssistChip$1 r16 = new androidx.compose.material3.ChipKt$AssistChip$1
            r0 = r16
            r1 = r36
            r2 = r37
            r11 = r12
            r12 = r48
            r13 = r49
            r14 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L323:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with AssistChip that take a BorderStroke instead", replaceWith = @kotlin.ReplaceWith(expression = "AssistChip(onClick, label, modifier, enabled,leadingIcon, trailingIcon, shape, colors, elevation, border, interactionSource", imports = {}))
    public static final /* synthetic */ void AssistChip(kotlin.jvm.functions.Function0 r36, kotlin.jvm.functions.Function2 r37, androidx.compose.ui.Modifier r38, boolean r39, kotlin.jvm.functions.Function2 r40, kotlin.jvm.functions.Function2 r41, androidx.compose.ui.graphics.Shape r42, androidx.compose.material3.ChipColors r43, androidx.compose.material3.ChipElevation r44, androidx.compose.material3.ChipBorder r45, androidx.compose.foundation.interaction.MutableInteractionSource r46, androidx.compose.runtime.Composer r47, int r48, int r49, int r50) {
            r12 = r48
            r14 = r50
            r0 = -1932300596(0xffffffff8cd36ecc, float:-3.257638E-31)
            r1 = r47
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(AssistChip)P(8,5,7,3,6,10,9,1,2)213@10395L5,214@10446L18,215@10517L21,216@10585L18,217@10655L39,224@10872L5,219@10704L571:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L1b
            r1 = r12 | 6
            r13 = r36
            goto L2d
        L1b:
            r1 = r12 & 6
            r13 = r36
            if (r1 != 0) goto L2c
            boolean r1 = r11.changedInstance(r13)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r12
            goto L2d
        L2c:
            r1 = r12
        L2d:
            r4 = r14 & 2
            if (r4 == 0) goto L36
            r1 = r1 | 48
            r15 = r37
            goto L48
        L36:
            r4 = r12 & 48
            r15 = r37
            if (r4 != 0) goto L48
            boolean r4 = r11.changedInstance(r15)
            if (r4 == 0) goto L45
            r4 = 32
            goto L47
        L45:
            r4 = 16
        L47:
            r1 = r1 | r4
        L48:
            r4 = r14 & 4
            if (r4 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r5 = r12 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L62
            r5 = r38
            boolean r6 = r11.changed(r5)
            if (r6 == 0) goto L5e
            r6 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r6 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r6
            goto L64
        L62:
            r5 = r38
        L64:
            r6 = r14 & 8
            if (r6 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r7 = r12 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7e
            r7 = r39
            boolean r8 = r11.changed(r7)
            if (r8 == 0) goto L7a
            r8 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r8 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r8
            goto L80
        L7e:
            r7 = r39
        L80:
            r8 = r14 & 16
            if (r8 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r9 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9a
            r9 = r40
            boolean r10 = r11.changedInstance(r9)
            if (r10 == 0) goto L96
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r10 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r10
            goto L9c
        L9a:
            r9 = r40
        L9c:
            r10 = r14 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La7
            r1 = r1 | r16
            r2 = r41
            goto Lba
        La7:
            r16 = r12 & r16
            r2 = r41
            if (r16 != 0) goto Lba
            boolean r16 = r11.changedInstance(r2)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r1 = r1 | r16
        Lba:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r12 & r16
            if (r16 != 0) goto Ld4
            r16 = r14 & 64
            r0 = r42
            if (r16 != 0) goto Lcf
            boolean r17 = r11.changed(r0)
            if (r17 == 0) goto Lcf
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r1 = r1 | r17
            goto Ld6
        Ld4:
            r0 = r42
        Ld6:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r12 & r17
            if (r17 != 0) goto Lf2
            r3 = r14 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto Leb
            r3 = r43
            boolean r18 = r11.changed(r3)
            if (r18 == 0) goto Led
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Leb:
            r3 = r43
        Led:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r1 = r1 | r18
            goto Lf4
        Lf2:
            r3 = r43
        Lf4:
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r12 & r18
            if (r18 != 0) goto L110
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L109
            r0 = r44
            boolean r18 = r11.changed(r0)
            if (r18 == 0) goto L10b
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10d
        L109:
            r0 = r44
        L10b:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10d:
            r1 = r1 | r18
            goto L112
        L110:
            r0 = r44
        L112:
            r18 = 805306368(0x30000000, float:4.656613E-10)
            r18 = r12 & r18
            if (r18 != 0) goto L12e
            r0 = r14 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L127
            r0 = r45
            boolean r18 = r11.changed(r0)
            if (r18 == 0) goto L129
            r18 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12b
        L127:
            r0 = r45
        L129:
            r18 = 268435456(0x10000000, float:2.524355E-29)
        L12b:
            r1 = r1 | r18
            goto L130
        L12e:
            r0 = r45
        L130:
            r9 = r14 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L13d
            r18 = r49 | 6
            r35 = r18
            r18 = r9
            r9 = r35
            goto L15b
        L13d:
            r18 = r49 & 6
            if (r18 != 0) goto L155
            r18 = r9
            r9 = r46
            boolean r19 = r11.changed(r9)
            if (r19 == 0) goto L14e
            r19 = 4
            goto L150
        L14e:
            r19 = 2
        L150:
            r19 = r49 | r19
            r9 = r19
            goto L15b
        L155:
            r18 = r9
            r9 = r46
            r9 = r49
        L15b:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r19
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L185
            r0 = r9 & 3
            r2 = 2
            if (r0 != r2) goto L185
            boolean r0 = r11.getSkipping()
            if (r0 != 0) goto L171
            goto L185
        L171:
            r11.skipToGroupEnd()
            r6 = r41
            r9 = r44
            r10 = r45
            r12 = r46
            r8 = r3
            r3 = r5
            r4 = r7
            r5 = r40
            r7 = r42
            goto L340
        L185:
            r11.startDefaults()
            r0 = r12 & 1
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r17 = -3670017(0xffffffffffc7ffff, float:NaN)
            r19 = 0
            r47 = r9
            r9 = 6
            if (r0 == 0) goto L1cd
            boolean r0 = r11.getDefaultsInvalid()
            if (r0 == 0) goto L19e
            goto L1cd
        L19e:
            r11.skipToGroupEnd()
            r0 = r14 & 64
            if (r0 == 0) goto L1a7
            r1 = r1 & r17
        L1a7:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1ac
            r1 = r1 & r2
        L1ac:
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1b4
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r1 = r1 & r0
        L1b4:
            r0 = r14 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L1bc
            r0 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r1 = r1 & r0
        L1bc:
            r0 = r40
            r2 = r42
            r10 = r44
            r4 = r45
            r6 = r46
            r34 = r47
            r8 = r1
            r1 = r41
            goto L283
        L1cd:
            if (r4 == 0) goto L1d4
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1d5
        L1d4:
            r0 = r5
        L1d5:
            if (r6 == 0) goto L1db
            r4 = 1
            r20 = r4
            goto L1dd
        L1db:
            r20 = r7
        L1dd:
            if (r8 == 0) goto L1e2
            r21 = r19
            goto L1e4
        L1e2:
            r21 = r40
        L1e4:
            if (r10 == 0) goto L1e9
            r22 = r19
            goto L1eb
        L1e9:
            r22 = r41
        L1eb:
            r4 = r14 & 64
            if (r4 == 0) goto L1fa
            androidx.compose.material3.AssistChipDefaults r4 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r4 = r4.getShape(r11, r9)
            r1 = r1 & r17
            r17 = r4
            goto L1fc
        L1fa:
            r17 = r42
        L1fc:
            r4 = r14 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L207
            androidx.compose.material3.AssistChipDefaults r3 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            androidx.compose.material3.ChipColors r3 = r3.assistChipColors(r11, r9)
            r1 = r1 & r2
        L207:
            r24 = r1
            r23 = r3
            r1 = r14 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L22c
            androidx.compose.material3.AssistChipDefaults r1 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            r10 = 1572864(0x180000, float:2.204052E-39)
            r25 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r11
            r34 = r47
            r9 = r10
            r10 = r25
            androidx.compose.material3.ChipElevation r1 = r1.m1463assistChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r24 = r24 & r2
            r10 = r1
            goto L230
        L22c:
            r34 = r47
            r10 = r44
        L230:
            r1 = r14 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L249
            androidx.compose.material3.AssistChipDefaults r1 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            r8 = 3072(0xc00, float:4.305E-42)
            r9 = 7
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = r11
            androidx.compose.material3.ChipBorder r1 = r1.m1460assistChipBorderd_3_b6Q(r2, r4, r6, r7, r8, r9)
            r2 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r2 = r24 & r2
            goto L24d
        L249:
            r1 = r45
            r2 = r24
        L24d:
            if (r18 == 0) goto L274
            r3 = 267303551(0xfeeba7f, float:2.3540448E-29)
            java.lang.String r4 = "CC(remember):Chip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            java.lang.Object r3 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r3 != r4) goto L26a
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r11.updateRememberedValue(r3)
        L26a:
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = (androidx.compose.foundation.interaction.MutableInteractionSource) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r5 = r0
            r4 = r1
            r8 = r2
            r6 = r3
            goto L279
        L274:
            r6 = r46
            r5 = r0
            r4 = r1
            r8 = r2
        L279:
            r2 = r17
            r7 = r20
            r0 = r21
            r1 = r22
            r3 = r23
        L283:
            r11.endDefaults()
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L297
            java.lang.String r9 = "androidx.compose.material3.AssistChip (Chip.kt:219)"
            r12 = r34
            r13 = -1932300596(0xffffffff8cd36ecc, float:-3.257638E-31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r8, r12, r9)
            goto L299
        L297:
            r12 = r34
        L299:
            androidx.compose.material3.tokens.AssistChipTokens r9 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r9 = r9.getLabelTextFont()
            r13 = 6
            androidx.compose.ui.text.TextStyle r9 = androidx.compose.material3.TypographyKt.getValue(r9, r11, r13)
            long r20 = r3.m1544labelColorvNxB06k$material3_release(r7)
            r13 = 267317901(0xfeef28d, float:2.3562039E-29)
            r11.startReplaceGroup(r13)
            java.lang.String r13 = "231@11104L21"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r13)
            if (r4 != 0) goto L2b8
            r13 = r19
            goto L2c6
        L2b8:
            int r13 = r8 >> 9
            r13 = r13 & 14
            int r16 = r8 >> 24
            r16 = r16 & 112(0x70, float:1.57E-43)
            r13 = r13 | r16
            androidx.compose.runtime.State r13 = r4.borderStroke$material3_release(r7, r11, r13)
        L2c6:
            r11.endReplaceGroup()
            if (r13 == 0) goto L2d4
            java.lang.Object r13 = r13.getValue()
            androidx.compose.foundation.BorderStroke r13 = (androidx.compose.foundation.BorderStroke) r13
            r27 = r13
            goto L2d6
        L2d4:
            r27 = r19
        L2d6:
            androidx.compose.material3.AssistChipDefaults r13 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            float r28 = r13.m1466getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r29 = androidx.compose.material3.ChipKt.AssistChipPadding
            int r13 = r8 >> 6
            r13 = r13 & 14
            int r16 = r8 << 3
            r16 = r16 & 112(0x70, float:1.57E-43)
            r13 = r13 | r16
            r38 = r4
            int r4 = r8 >> 3
            r4 = r4 & 896(0x380, float:1.256E-42)
            r4 = r4 | r13
            int r13 = r8 << 6
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r14 = r14 & r13
            r4 = r4 | r14
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r14 & r13
            r4 = r4 | r14
            r14 = 234881024(0xe000000, float:1.5777218E-30)
            r14 = r14 & r13
            r4 = r4 | r14
            r14 = 1879048192(0x70000000, float:1.5845633E29)
            r13 = r13 & r14
            r32 = r4 | r13
            int r4 = r8 >> 24
            r4 = r4 & 14
            r4 = r4 | 3456(0xd80, float:4.843E-42)
            int r8 = r12 << 12
            r12 = 57344(0xe000, float:8.0356E-41)
            r8 = r8 & r12
            r33 = r4 | r8
            r15 = r5
            r16 = r36
            r17 = r7
            r18 = r37
            r19 = r9
            r22 = r0
            r23 = r1
            r24 = r2
            r25 = r3
            r26 = r10
            r30 = r6
            r31 = r11
            m1553ChipnkUnTEs(r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L336
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L336:
            r8 = r3
            r3 = r5
            r12 = r6
            r4 = r7
            r9 = r10
            r10 = r38
            r5 = r0
            r6 = r1
            r7 = r2
        L340:
            androidx.compose.runtime.ScopeUpdateScope r15 = r11.endRestartGroup()
            if (r15 == 0) goto L35f
            androidx.compose.material3.ChipKt$AssistChip$3 r16 = new androidx.compose.material3.ChipKt$AssistChip$3
            r0 = r16
            r1 = r36
            r2 = r37
            r11 = r12
            r12 = r48
            r13 = r49
            r14 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L35f:
            return
    }

    /* renamed from: Chip-nkUnTEs  reason: not valid java name */
    private static final void m1553ChipnkUnTEs(androidx.compose.ui.Modifier r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, boolean r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.ui.text.TextStyle r30, long r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.ui.graphics.Shape r35, androidx.compose.material3.ChipColors r36, androidx.compose.material3.ChipElevation r37, androidx.compose.foundation.BorderStroke r38, float r39, androidx.compose.foundation.layout.PaddingValues r40, androidx.compose.foundation.interaction.MutableInteractionSource r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r1 = r26
            r0 = r28
            r15 = r36
            r13 = r37
            r14 = r41
            r12 = r43
            r11 = r44
            r2 = 1400504719(0x537a018f, float:1.073768E12)
            r3 = r42
            androidx.compose.runtime.Composer r10 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(Chip)P(10,11,3,5,7,6:c#ui.graphics.Color,8,14,13,1,2!1,9:c#ui.unit.Dp,12)1975@97230L477,1966@96860L847:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r3)
            r3 = r12 & 6
            r5 = 2
            if (r3 != 0) goto L2c
            boolean r3 = r10.changed(r1)
            if (r3 == 0) goto L29
            r3 = 4
            goto L2a
        L29:
            r3 = r5
        L2a:
            r3 = r3 | r12
            goto L2d
        L2c:
            r3 = r12
        L2d:
            r6 = r12 & 48
            r7 = 32
            r8 = 16
            r9 = r27
            if (r6 != 0) goto L41
            boolean r6 = r10.changedInstance(r9)
            if (r6 == 0) goto L3f
            r6 = r7
            goto L40
        L3f:
            r6 = r8
        L40:
            r3 = r3 | r6
        L41:
            r6 = r12 & 384(0x180, float:5.38E-43)
            r16 = 256(0x100, float:3.59E-43)
            r17 = 128(0x80, float:1.8E-43)
            if (r6 != 0) goto L55
            boolean r6 = r10.changed(r0)
            if (r6 == 0) goto L52
            r6 = r16
            goto L54
        L52:
            r6 = r17
        L54:
            r3 = r3 | r6
        L55:
            r6 = r12 & 3072(0xc00, float:4.305E-42)
            r18 = 2048(0x800, float:2.87E-42)
            r19 = 1024(0x400, float:1.435E-42)
            if (r6 != 0) goto L6d
            r6 = r29
            boolean r20 = r10.changedInstance(r6)
            if (r20 == 0) goto L68
            r20 = r18
            goto L6a
        L68:
            r20 = r19
        L6a:
            r3 = r3 | r20
            goto L6f
        L6d:
            r6 = r29
        L6f:
            r4 = r12 & 24576(0x6000, float:3.4438E-41)
            r20 = 16384(0x4000, float:2.2959E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            if (r4 != 0) goto L87
            r4 = r30
            boolean r22 = r10.changed(r4)
            if (r22 == 0) goto L82
            r22 = r20
            goto L84
        L82:
            r22 = r21
        L84:
            r3 = r3 | r22
            goto L89
        L87:
            r4 = r30
        L89:
            r22 = 196608(0x30000, float:2.75506E-40)
            r22 = r12 & r22
            r23 = r3
            r2 = r31
            if (r22 != 0) goto La0
            boolean r24 = r10.changed(r2)
            if (r24 == 0) goto L9c
            r24 = 131072(0x20000, float:1.83671E-40)
            goto L9e
        L9c:
            r24 = 65536(0x10000, float:9.1835E-41)
        L9e:
            r23 = r23 | r24
        La0:
            r24 = 1572864(0x180000, float:2.204052E-39)
            r24 = r12 & r24
            r9 = r33
            if (r24 != 0) goto Lb5
            boolean r24 = r10.changedInstance(r9)
            if (r24 == 0) goto Lb1
            r24 = 1048576(0x100000, float:1.469368E-39)
            goto Lb3
        Lb1:
            r24 = 524288(0x80000, float:7.34684E-40)
        Lb3:
            r23 = r23 | r24
        Lb5:
            r24 = 12582912(0xc00000, float:1.7632415E-38)
            r24 = r12 & r24
            r9 = r34
            if (r24 != 0) goto Lca
            boolean r24 = r10.changedInstance(r9)
            if (r24 == 0) goto Lc6
            r24 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc8
        Lc6:
            r24 = 4194304(0x400000, float:5.877472E-39)
        Lc8:
            r23 = r23 | r24
        Lca:
            r24 = 100663296(0x6000000, float:2.4074124E-35)
            r24 = r12 & r24
            r9 = r35
            if (r24 != 0) goto Ldf
            boolean r24 = r10.changed(r9)
            if (r24 == 0) goto Ldb
            r24 = 67108864(0x4000000, float:1.5046328E-36)
            goto Ldd
        Ldb:
            r24 = 33554432(0x2000000, float:9.403955E-38)
        Ldd:
            r23 = r23 | r24
        Ldf:
            r24 = 805306368(0x30000000, float:4.656613E-10)
            r24 = r12 & r24
            if (r24 != 0) goto Lf2
            boolean r24 = r10.changed(r15)
            if (r24 == 0) goto Lee
            r24 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lf0
        Lee:
            r24 = 268435456(0x10000000, float:2.524355E-29)
        Lf0:
            r23 = r23 | r24
        Lf2:
            r12 = r23
            r23 = r11 & 6
            if (r23 != 0) goto L101
            boolean r23 = r10.changed(r13)
            if (r23 == 0) goto Lff
            r5 = 4
        Lff:
            r5 = r5 | r11
            goto L102
        L101:
            r5 = r11
        L102:
            r23 = r11 & 48
            r9 = r38
            if (r23 != 0) goto L111
            boolean r23 = r10.changed(r9)
            if (r23 == 0) goto L10f
            goto L110
        L10f:
            r7 = r8
        L110:
            r5 = r5 | r7
        L111:
            r7 = r11 & 384(0x180, float:5.38E-43)
            r8 = r39
            if (r7 != 0) goto L122
            boolean r7 = r10.changed(r8)
            if (r7 == 0) goto L11e
            goto L120
        L11e:
            r16 = r17
        L120:
            r5 = r5 | r16
        L122:
            r7 = r11 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L134
            r7 = r40
            boolean r16 = r10.changed(r7)
            if (r16 == 0) goto L12f
            goto L131
        L12f:
            r18 = r19
        L131:
            r5 = r5 | r18
            goto L136
        L134:
            r7 = r40
        L136:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L145
            boolean r2 = r10.changed(r14)
            if (r2 == 0) goto L141
            goto L143
        L141:
            r20 = r21
        L143:
            r5 = r5 | r20
        L145:
            r2 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r2 & r12
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r3) goto L161
            r2 = r5 & 9363(0x2493, float:1.312E-41)
            r3 = 9362(0x2492, float:1.3119E-41)
            if (r2 != r3) goto L161
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L15b
            goto L161
        L15b:
            r10.skipToGroupEnd()
            r0 = r10
            goto L249
        L161:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L16f
            java.lang.String r2 = "androidx.compose.material3.Chip (Chip.kt:1963)"
            r3 = 1400504719(0x537a018f, float:1.073768E12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r12, r5, r2)
        L16f:
            r2 = 1985614987(0x765a148b, float:1.1057982E33)
            r10.startReplaceGroup(r2)
            java.lang.String r2 = "1965@96816L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            if (r14 != 0) goto L19f
            r2 = 1985615638(0x765a1716, float:1.1058486E33)
            java.lang.String r3 = "CC(remember):Chip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r3)
            java.lang.Object r2 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L197
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r10.updateRememberedValue(r2)
        L197:
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = (androidx.compose.foundation.interaction.MutableInteractionSource) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r19 = r2
            goto L1a1
        L19f:
            r19 = r14
        L1a1:
            r10.endReplaceGroup()
            androidx.compose.material3.ChipKt$Chip$1 r2 = androidx.compose.material3.ChipKt$Chip$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r3 = 0
            r14 = 1
            r4 = 0
            androidx.compose.ui.Modifier r20 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r1, r3, r2, r14, r4)
            long r21 = r15.m1534containerColorvNxB06k$material3_release(r0)
            r2 = 1985624506(0x765a39ba, float:1.1065347E33)
            r10.startReplaceGroup(r2)
            java.lang.String r2 = "1972@97093L43"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            if (r13 != 0) goto L1c1
            goto L1d2
        L1c1:
            r2 = r19
            androidx.compose.foundation.interaction.InteractionSource r2 = (androidx.compose.foundation.interaction.InteractionSource) r2
            int r4 = r12 >> 6
            r4 = r4 & 14
            int r14 = r5 << 6
            r14 = r14 & 896(0x380, float:1.256E-42)
            r4 = r4 | r14
            androidx.compose.runtime.State r4 = r13.shadowElevation$material3_release(r0, r2, r10, r4)
        L1d2:
            r10.endReplaceGroup()
            if (r4 == 0) goto L1e2
            java.lang.Object r2 = r4.getValue()
            androidx.compose.ui.unit.Dp r2 = (androidx.compose.ui.unit.Dp) r2
            float r2 = r2.m6313unboximpl()
            goto L1e7
        L1e2:
            float r2 = (float) r3
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        L1e7:
            r23 = r2
            androidx.compose.material3.ChipKt$Chip$2 r14 = new androidx.compose.material3.ChipKt$Chip$2
            r2 = r14
            r3 = r29
            r4 = r30
            r16 = r5
            r5 = r31
            r7 = r33
            r8 = r34
            r9 = r36
            r0 = r10
            r10 = r28
            r11 = r39
            r1 = r12
            r12 = r40
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12)
            r2 = 54
            r3 = -1985962652(0xffffffff89a09d64, float:-3.866661E-33)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r4, r14, r0, r2)
            r14 = r2
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            int r2 = r1 >> 3
            r2 = r2 & 14
            r3 = r1 & 896(0x380, float:1.256E-42)
            r2 = r2 | r3
            int r1 = r1 >> 15
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            int r2 = r16 << 21
            r3 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r3
            r16 = r1 | r2
            r17 = 6
            r18 = 96
            r8 = 0
            r10 = 0
            r2 = r27
            r3 = r20
            r4 = r28
            r5 = r35
            r6 = r21
            r11 = r23
            r12 = r38
            r13 = r19
            r15 = r0
            androidx.compose.material3.SurfaceKt.m2226Surfaceo_FOJdg(r2, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L249
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L249:
            androidx.compose.runtime.ScopeUpdateScope r15 = r0.endRestartGroup()
            if (r15 == 0) goto L283
            androidx.compose.material3.ChipKt$Chip$3 r19 = new androidx.compose.material3.ChipKt$Chip$3
            r0 = r19
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r8 = r33
            r9 = r34
            r10 = r35
            r11 = r36
            r12 = r37
            r13 = r38
            r14 = r39
            r25 = r15
            r15 = r40
            r16 = r41
            r17 = r43
            r18 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = r19
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r25
            r1.updateScope(r0)
        L283:
            return
    }

    /* renamed from: ChipContent-fe0OD_I  reason: not valid java name */
    private static final void m1554ChipContentfe0OD_I(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.ui.text.TextStyle r27, long r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, long r33, long r35, float r37, androidx.compose.foundation.layout.PaddingValues r38, androidx.compose.runtime.Composer r39, int r40) {
            r2 = r27
            r14 = r40
            r0 = -782878228(0xffffffffd15639ec, float:-5.7505923E10)
            r1 = r39
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(ChipContent)P(1,3,2:c#ui.graphics.Color,4!1,8,5:c#ui.graphics.Color,9:c#ui.graphics.Color,6:c#ui.unit.Dp)2055@99907L3519,2052@99781L3645:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r14 & 6
            if (r3 != 0) goto L23
            r3 = r26
            boolean r5 = r1.changedInstance(r3)
            if (r5 == 0) goto L20
            r5 = 4
            goto L21
        L20:
            r5 = 2
        L21:
            r5 = r5 | r14
            goto L26
        L23:
            r3 = r26
            r5 = r14
        L26:
            r6 = r14 & 48
            if (r6 != 0) goto L36
            boolean r6 = r1.changed(r2)
            if (r6 == 0) goto L33
            r6 = 32
            goto L35
        L33:
            r6 = 16
        L35:
            r5 = r5 | r6
        L36:
            r6 = r14 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L49
            r6 = r28
            boolean r8 = r1.changed(r6)
            if (r8 == 0) goto L45
            r8 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r8 = 128(0x80, float:1.8E-43)
        L47:
            r5 = r5 | r8
            goto L4b
        L49:
            r6 = r28
        L4b:
            r8 = r14 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L5e
            r8 = r30
            boolean r9 = r1.changedInstance(r8)
            if (r9 == 0) goto L5a
            r9 = 2048(0x800, float:2.87E-42)
            goto L5c
        L5a:
            r9 = 1024(0x400, float:1.435E-42)
        L5c:
            r5 = r5 | r9
            goto L60
        L5e:
            r8 = r30
        L60:
            r9 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L73
            r9 = r31
            boolean r10 = r1.changedInstance(r9)
            if (r10 == 0) goto L6f
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r10 = 8192(0x2000, float:1.148E-41)
        L71:
            r5 = r5 | r10
            goto L75
        L73:
            r9 = r31
        L75:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r14
            if (r10 != 0) goto L89
            r10 = r32
            boolean r11 = r1.changedInstance(r10)
            if (r11 == 0) goto L85
            r11 = 131072(0x20000, float:1.83671E-40)
            goto L87
        L85:
            r11 = 65536(0x10000, float:9.1835E-41)
        L87:
            r5 = r5 | r11
            goto L8b
        L89:
            r10 = r32
        L8b:
            r11 = 1572864(0x180000, float:2.204052E-39)
            r11 = r11 & r14
            if (r11 != 0) goto L9f
            r11 = r33
            boolean r13 = r1.changed(r11)
            if (r13 == 0) goto L9b
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L9d
        L9b:
            r13 = 524288(0x80000, float:7.34684E-40)
        L9d:
            r5 = r5 | r13
            goto La1
        L9f:
            r11 = r33
        La1:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r14
            if (r13 != 0) goto Lb6
            r13 = r5
            r4 = r35
            boolean r15 = r1.changed(r4)
            if (r15 == 0) goto Lb2
            r15 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb4
        Lb2:
            r15 = 4194304(0x400000, float:5.877472E-39)
        Lb4:
            r13 = r13 | r15
            goto Lb9
        Lb6:
            r13 = r5
            r4 = r35
        Lb9:
            r15 = 100663296(0x6000000, float:2.4074124E-35)
            r15 = r15 & r14
            if (r15 != 0) goto Lce
            r15 = r37
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lc9
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lcb
        Lc9:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        Lcb:
            r13 = r13 | r16
            goto Ld0
        Lce:
            r15 = r37
        Ld0:
            r16 = 805306368(0x30000000, float:4.656613E-10)
            r16 = r14 & r16
            r0 = r38
            if (r16 != 0) goto Le5
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Le1
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            goto Le3
        Le1:
            r17 = 268435456(0x10000000, float:2.524355E-29)
        Le3:
            r13 = r13 | r17
        Le5:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r13 & r17
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r3) goto Lfa
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Lf6
            goto Lfa
        Lf6:
            r1.skipToGroupEnd()
            goto L157
        Lfa:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L109
            r0 = -1
            java.lang.String r3 = "androidx.compose.material3.ChipContent (Chip.kt:2051)"
            r4 = -782878228(0xffffffffd15639ec, float:-5.7505923E10)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r13, r0, r3)
        L109:
            r0 = 2
            androidx.compose.runtime.ProvidedValue[] r0 = new androidx.compose.runtime.ProvidedValue[r0]
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r4 = androidx.compose.ui.graphics.Color.m3830boximpl(r28)
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r4)
            r4 = 0
            r0[r4] = r3
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.ProvidedValue r3 = r3.provides(r2)
            r4 = 1
            r0[r4] = r3
            androidx.compose.material3.ChipKt$ChipContent$1 r3 = new androidx.compose.material3.ChipKt$ChipContent$1
            r15 = r3
            r16 = r37
            r17 = r38
            r18 = r31
            r19 = r30
            r20 = r32
            r21 = r33
            r23 = r26
            r24 = r35
            r15.<init>(r16, r17, r18, r19, r20, r21, r23, r24)
            r5 = 54
            r13 = 1748799148(0x683c8eac, float:3.561747E24)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r13, r4, r3, r1, r5)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            int r4 = androidx.compose.runtime.ProvidedValue.$stable
            r4 = r4 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r3, r1, r4)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L157
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L157:
            androidx.compose.runtime.ScopeUpdateScope r15 = r1.endRestartGroup()
            if (r15 == 0) goto L181
            androidx.compose.material3.ChipKt$ChipContent$2 r16 = new androidx.compose.material3.ChipKt$ChipContent$2
            r0 = r16
            r1 = r26
            r2 = r27
            r3 = r28
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r10 = r35
            r12 = r37
            r13 = r38
            r14 = r40
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r10, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L181:
            return
    }

    public static final void ElevatedAssistChip(kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.ui.Modifier r38, boolean r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.ui.graphics.Shape r42, androidx.compose.material3.ChipColors r43, androidx.compose.material3.ChipElevation r44, androidx.compose.foundation.BorderStroke r45, androidx.compose.foundation.interaction.MutableInteractionSource r46, androidx.compose.runtime.Composer r47, int r48, int r49, int r50) {
            r12 = r48
            r14 = r50
            r0 = 1594789934(0x5f0e902e, float:1.0272761E19)
            r1 = r47
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ElevatedAssistChip)P(8,5,7,3,6,10,9,1,2)289@14186L5,290@14237L26,291@14316L29,300@14613L5,295@14445L541:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L1b
            r1 = r12 | 6
            r13 = r36
            goto L2d
        L1b:
            r1 = r12 & 6
            r13 = r36
            if (r1 != 0) goto L2c
            boolean r1 = r11.changedInstance(r13)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r12
            goto L2d
        L2c:
            r1 = r12
        L2d:
            r4 = r14 & 2
            if (r4 == 0) goto L36
            r1 = r1 | 48
            r15 = r37
            goto L48
        L36:
            r4 = r12 & 48
            r15 = r37
            if (r4 != 0) goto L48
            boolean r4 = r11.changedInstance(r15)
            if (r4 == 0) goto L45
            r4 = 32
            goto L47
        L45:
            r4 = 16
        L47:
            r1 = r1 | r4
        L48:
            r4 = r14 & 4
            if (r4 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r5 = r12 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L62
            r5 = r38
            boolean r6 = r11.changed(r5)
            if (r6 == 0) goto L5e
            r6 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r6 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r6
            goto L64
        L62:
            r5 = r38
        L64:
            r6 = r14 & 8
            if (r6 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r7 = r12 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7e
            r7 = r39
            boolean r8 = r11.changed(r7)
            if (r8 == 0) goto L7a
            r8 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r8 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r8
            goto L80
        L7e:
            r7 = r39
        L80:
            r8 = r14 & 16
            if (r8 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r9 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9a
            r9 = r40
            boolean r10 = r11.changedInstance(r9)
            if (r10 == 0) goto L96
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r10 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r10
            goto L9c
        L9a:
            r9 = r40
        L9c:
            r10 = r14 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La7
            r1 = r1 | r16
            r2 = r41
            goto Lba
        La7:
            r16 = r12 & r16
            r2 = r41
            if (r16 != 0) goto Lba
            boolean r16 = r11.changedInstance(r2)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r1 = r1 | r16
        Lba:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r12 & r16
            if (r16 != 0) goto Ld4
            r16 = r14 & 64
            r0 = r42
            if (r16 != 0) goto Lcf
            boolean r17 = r11.changed(r0)
            if (r17 == 0) goto Lcf
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r1 = r1 | r17
            goto Ld6
        Ld4:
            r0 = r42
        Ld6:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r12 & r17
            if (r17 != 0) goto Lf2
            r3 = r14 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto Leb
            r3 = r43
            boolean r18 = r11.changed(r3)
            if (r18 == 0) goto Led
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Leb:
            r3 = r43
        Led:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r1 = r1 | r18
            goto Lf4
        Lf2:
            r3 = r43
        Lf4:
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r12 & r18
            if (r18 != 0) goto L110
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L109
            r0 = r44
            boolean r18 = r11.changed(r0)
            if (r18 == 0) goto L10b
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10d
        L109:
            r0 = r44
        L10b:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10d:
            r1 = r1 | r18
            goto L112
        L110:
            r0 = r44
        L112:
            r9 = r14 & 512(0x200, float:7.17E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r9 == 0) goto L11b
            r1 = r1 | r18
            goto L131
        L11b:
            r18 = r12 & r18
            if (r18 != 0) goto L131
            r18 = r9
            r9 = r45
            boolean r19 = r11.changed(r9)
            if (r19 == 0) goto L12c
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12e
        L12c:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L12e:
            r1 = r1 | r19
            goto L135
        L131:
            r18 = r9
            r9 = r45
        L135:
            r9 = r14 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L142
            r19 = r49 | 6
            r35 = r19
            r19 = r9
            r9 = r35
            goto L160
        L142:
            r19 = r49 & 6
            if (r19 != 0) goto L15a
            r19 = r9
            r9 = r46
            boolean r20 = r11.changed(r9)
            if (r20 == 0) goto L153
            r20 = 4
            goto L155
        L153:
            r20 = 2
        L155:
            r20 = r49 | r20
            r9 = r20
            goto L160
        L15a:
            r19 = r9
            r9 = r46
            r9 = r49
        L160:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r20
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L18a
            r0 = r9 & 3
            r2 = 2
            if (r0 != r2) goto L18a
            boolean r0 = r11.getSkipping()
            if (r0 != 0) goto L176
            goto L18a
        L176:
            r11.skipToGroupEnd()
            r6 = r41
            r9 = r44
            r10 = r45
            r12 = r46
            r8 = r3
            r3 = r5
            r4 = r7
            r5 = r40
            r7 = r42
            goto L2de
        L18a:
            r11.startDefaults()
            r0 = r12 & 1
            r17 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r20 = -3670017(0xffffffffffc7ffff, float:NaN)
            r47 = r9
            r9 = 6
            if (r0 == 0) goto L1c9
            boolean r0 = r11.getDefaultsInvalid()
            if (r0 == 0) goto L1a4
            goto L1c9
        L1a4:
            r11.skipToGroupEnd()
            r0 = r14 & 64
            if (r0 == 0) goto L1ad
            r1 = r1 & r20
        L1ad:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1b2
            r1 = r1 & r2
        L1b2:
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1b8
            r1 = r1 & r17
        L1b8:
            r0 = r40
            r2 = r42
            r4 = r44
            r6 = r45
            r8 = r46
            r34 = r47
            r9 = r1
            r1 = r41
            goto L250
        L1c9:
            if (r4 == 0) goto L1d0
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1d1
        L1d0:
            r0 = r5
        L1d1:
            if (r6 == 0) goto L1d7
            r4 = 1
            r21 = r4
            goto L1d9
        L1d7:
            r21 = r7
        L1d9:
            r22 = 0
            if (r8 == 0) goto L1e0
            r23 = r22
            goto L1e2
        L1e0:
            r23 = r40
        L1e2:
            if (r10 == 0) goto L1e7
            r24 = r22
            goto L1e9
        L1e7:
            r24 = r41
        L1e9:
            r4 = r14 & 64
            if (r4 == 0) goto L1f8
            androidx.compose.material3.AssistChipDefaults r4 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r4 = r4.getShape(r11, r9)
            r1 = r1 & r20
            r20 = r4
            goto L1fa
        L1f8:
            r20 = r42
        L1fa:
            r4 = r14 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L205
            androidx.compose.material3.AssistChipDefaults r3 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            androidx.compose.material3.ChipColors r3 = r3.elevatedAssistChipColors(r11, r9)
            r1 = r1 & r2
        L205:
            r26 = r1
            r25 = r3
            r1 = r14 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L226
            androidx.compose.material3.AssistChipDefaults r1 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            r10 = 1572864(0x180000, float:2.204052E-39)
            r27 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r11
            r34 = r47
            r9 = r10
            r10 = r27
            androidx.compose.material3.ChipElevation r1 = r1.m1465elevatedAssistChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = r26 & r17
            goto L22c
        L226:
            r34 = r47
            r1 = r44
            r2 = r26
        L22c:
            if (r18 == 0) goto L231
            r3 = r22
            goto L233
        L231:
            r3 = r45
        L233:
            if (r19 == 0) goto L240
            r5 = r0
            r4 = r1
            r9 = r2
            r6 = r3
            r2 = r20
            r7 = r21
            r8 = r22
            goto L24a
        L240:
            r8 = r46
            r5 = r0
            r4 = r1
            r9 = r2
            r6 = r3
            r2 = r20
            r7 = r21
        L24a:
            r0 = r23
            r1 = r24
            r3 = r25
        L250:
            r11.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L264
            java.lang.String r10 = "androidx.compose.material3.ElevatedAssistChip (Chip.kt:295)"
            r12 = r34
            r13 = 1594789934(0x5f0e902e, float:1.0272761E19)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r9, r12, r10)
            goto L266
        L264:
            r12 = r34
        L266:
            androidx.compose.material3.tokens.AssistChipTokens r10 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r10 = r10.getLabelTextFont()
            r13 = 6
            androidx.compose.ui.text.TextStyle r19 = androidx.compose.material3.TypographyKt.getValue(r10, r11, r13)
            long r20 = r3.m1544labelColorvNxB06k$material3_release(r7)
            androidx.compose.material3.AssistChipDefaults r10 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            float r28 = r10.m1466getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r29 = androidx.compose.material3.ChipKt.AssistChipPadding
            int r10 = r9 >> 6
            r10 = r10 & 14
            int r13 = r9 << 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r10 = r10 | r13
            int r13 = r9 >> 3
            r13 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r13
            int r13 = r9 << 6
            r14 = r13 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r14 = r14 & r13
            r10 = r10 | r14
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r14 & r13
            r10 = r10 | r14
            r14 = 234881024(0xe000000, float:1.5777218E-30)
            r14 = r14 & r13
            r10 = r10 | r14
            r14 = 1879048192(0x70000000, float:1.5845633E29)
            r13 = r13 & r14
            r32 = r10 | r13
            int r9 = r9 >> 24
            r10 = r9 & 14
            r10 = r10 | 3456(0xd80, float:4.843E-42)
            r9 = r9 & 112(0x70, float:1.57E-43)
            r9 = r9 | r10
            int r10 = r12 << 12
            r12 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r12
            r33 = r9 | r10
            r15 = r5
            r16 = r36
            r17 = r7
            r18 = r37
            r22 = r0
            r23 = r1
            r24 = r2
            r25 = r3
            r26 = r4
            r27 = r6
            r30 = r8
            r31 = r11
            m1553ChipnkUnTEs(r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L2d5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2d5:
            r9 = r4
            r10 = r6
            r4 = r7
            r12 = r8
            r6 = r1
            r7 = r2
            r8 = r3
            r3 = r5
            r5 = r0
        L2de:
            androidx.compose.runtime.ScopeUpdateScope r15 = r11.endRestartGroup()
            if (r15 == 0) goto L2fd
            androidx.compose.material3.ChipKt$ElevatedAssistChip$1 r16 = new androidx.compose.material3.ChipKt$ElevatedAssistChip$1
            r0 = r16
            r1 = r36
            r2 = r37
            r11 = r12
            r12 = r48
            r13 = r49
            r14 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L2fd:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with ElevatedAssistChip that take a BorderStroke instead", replaceWith = @kotlin.ReplaceWith(expression = "ElevatedAssistChip(onClick, label, modifier, enabled,leadingIcon, trailingIcon, shape, colors, elevation, border, interactionSource", imports = {}))
    public static final /* synthetic */ void ElevatedAssistChip(kotlin.jvm.functions.Function0 r36, kotlin.jvm.functions.Function2 r37, androidx.compose.ui.Modifier r38, boolean r39, kotlin.jvm.functions.Function2 r40, kotlin.jvm.functions.Function2 r41, androidx.compose.ui.graphics.Shape r42, androidx.compose.material3.ChipColors r43, androidx.compose.material3.ChipElevation r44, androidx.compose.material3.ChipBorder r45, androidx.compose.foundation.interaction.MutableInteractionSource r46, androidx.compose.runtime.Composer r47, int r48, int r49, int r50) {
            r12 = r48
            r14 = r50
            r0 = 1295844802(0x4d3d05c2, float:1.9820445E8)
            r1 = r47
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ElevatedAssistChip)P(8,5,7,3,6,10,9,1,2)375@18287L5,376@18338L26,377@18417L29,379@18530L39,386@18746L5,381@18578L571:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r14 & 1
            if (r1 == 0) goto L1b
            r1 = r12 | 6
            r13 = r36
            goto L2d
        L1b:
            r1 = r12 & 6
            r13 = r36
            if (r1 != 0) goto L2c
            boolean r1 = r11.changedInstance(r13)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r12
            goto L2d
        L2c:
            r1 = r12
        L2d:
            r4 = r14 & 2
            if (r4 == 0) goto L36
            r1 = r1 | 48
            r15 = r37
            goto L48
        L36:
            r4 = r12 & 48
            r15 = r37
            if (r4 != 0) goto L48
            boolean r4 = r11.changedInstance(r15)
            if (r4 == 0) goto L45
            r4 = 32
            goto L47
        L45:
            r4 = 16
        L47:
            r1 = r1 | r4
        L48:
            r4 = r14 & 4
            if (r4 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r5 = r12 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L62
            r5 = r38
            boolean r6 = r11.changed(r5)
            if (r6 == 0) goto L5e
            r6 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r6 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r6
            goto L64
        L62:
            r5 = r38
        L64:
            r6 = r14 & 8
            if (r6 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r7 = r12 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7e
            r7 = r39
            boolean r8 = r11.changed(r7)
            if (r8 == 0) goto L7a
            r8 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r8 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r8
            goto L80
        L7e:
            r7 = r39
        L80:
            r8 = r14 & 16
            if (r8 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r9 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9a
            r9 = r40
            boolean r10 = r11.changedInstance(r9)
            if (r10 == 0) goto L96
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r10 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r10
            goto L9c
        L9a:
            r9 = r40
        L9c:
            r10 = r14 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La7
            r1 = r1 | r16
            r2 = r41
            goto Lba
        La7:
            r16 = r12 & r16
            r2 = r41
            if (r16 != 0) goto Lba
            boolean r16 = r11.changedInstance(r2)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r1 = r1 | r16
        Lba:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r12 & r16
            if (r16 != 0) goto Ld4
            r16 = r14 & 64
            r0 = r42
            if (r16 != 0) goto Lcf
            boolean r17 = r11.changed(r0)
            if (r17 == 0) goto Lcf
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r1 = r1 | r17
            goto Ld6
        Ld4:
            r0 = r42
        Ld6:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r12 & r17
            if (r17 != 0) goto Lf2
            r3 = r14 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto Leb
            r3 = r43
            boolean r18 = r11.changed(r3)
            if (r18 == 0) goto Led
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lef
        Leb:
            r3 = r43
        Led:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lef:
            r1 = r1 | r18
            goto Lf4
        Lf2:
            r3 = r43
        Lf4:
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            r18 = r12 & r18
            if (r18 != 0) goto L110
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L109
            r0 = r44
            boolean r18 = r11.changed(r0)
            if (r18 == 0) goto L10b
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10d
        L109:
            r0 = r44
        L10b:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10d:
            r1 = r1 | r18
            goto L112
        L110:
            r0 = r44
        L112:
            r9 = r14 & 512(0x200, float:7.17E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r9 == 0) goto L11b
            r1 = r1 | r18
            goto L131
        L11b:
            r18 = r12 & r18
            if (r18 != 0) goto L131
            r18 = r9
            r9 = r45
            boolean r19 = r11.changed(r9)
            if (r19 == 0) goto L12c
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12e
        L12c:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L12e:
            r1 = r1 | r19
            goto L135
        L131:
            r18 = r9
            r9 = r45
        L135:
            r9 = r14 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L142
            r19 = r49 | 6
            r35 = r19
            r19 = r9
            r9 = r35
            goto L160
        L142:
            r19 = r49 & 6
            if (r19 != 0) goto L15a
            r19 = r9
            r9 = r46
            boolean r20 = r11.changed(r9)
            if (r20 == 0) goto L153
            r20 = 4
            goto L155
        L153:
            r20 = 2
        L155:
            r20 = r49 | r20
            r9 = r20
            goto L160
        L15a:
            r19 = r9
            r9 = r46
            r9 = r49
        L160:
            r20 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r20
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L18a
            r0 = r9 & 3
            r2 = 2
            if (r0 != r2) goto L18a
            boolean r0 = r11.getSkipping()
            if (r0 != 0) goto L176
            goto L18a
        L176:
            r11.skipToGroupEnd()
            r6 = r41
            r9 = r44
            r10 = r45
            r12 = r46
            r8 = r3
            r3 = r5
            r4 = r7
            r5 = r40
            r7 = r42
            goto L332
        L18a:
            r11.startDefaults()
            r0 = r12 & 1
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r17 = -3670017(0xffffffffffc7ffff, float:NaN)
            r20 = 0
            r47 = r9
            r9 = 6
            if (r0 == 0) goto L1ca
            boolean r0 = r11.getDefaultsInvalid()
            if (r0 == 0) goto L1a3
            goto L1ca
        L1a3:
            r11.skipToGroupEnd()
            r0 = r14 & 64
            if (r0 == 0) goto L1ac
            r1 = r1 & r17
        L1ac:
            r0 = r14 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1b1
            r1 = r1 & r2
        L1b1:
            r0 = r14 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1b9
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r1 = r1 & r0
        L1b9:
            r0 = r40
            r2 = r42
            r4 = r44
            r6 = r45
            r8 = r46
            r34 = r47
            r9 = r1
            r1 = r41
            goto L277
        L1ca:
            if (r4 == 0) goto L1d1
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1d2
        L1d1:
            r0 = r5
        L1d2:
            if (r6 == 0) goto L1d8
            r4 = 1
            r21 = r4
            goto L1da
        L1d8:
            r21 = r7
        L1da:
            if (r8 == 0) goto L1df
            r22 = r20
            goto L1e1
        L1df:
            r22 = r40
        L1e1:
            if (r10 == 0) goto L1e6
            r23 = r20
            goto L1e8
        L1e6:
            r23 = r41
        L1e8:
            r4 = r14 & 64
            if (r4 == 0) goto L1f7
            androidx.compose.material3.AssistChipDefaults r4 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r4 = r4.getShape(r11, r9)
            r1 = r1 & r17
            r17 = r4
            goto L1f9
        L1f7:
            r17 = r42
        L1f9:
            r4 = r14 & 128(0x80, float:1.8E-43)
            if (r4 == 0) goto L204
            androidx.compose.material3.AssistChipDefaults r3 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            androidx.compose.material3.ChipColors r3 = r3.elevatedAssistChipColors(r11, r9)
            r1 = r1 & r2
        L204:
            r25 = r1
            r24 = r3
            r1 = r14 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L228
            androidx.compose.material3.AssistChipDefaults r1 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            r10 = 1572864(0x180000, float:2.204052E-39)
            r26 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r11
            r34 = r47
            r9 = r10
            r10 = r26
            androidx.compose.material3.ChipElevation r1 = r1.m1465elevatedAssistChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r2 = r25 & r2
            goto L22e
        L228:
            r34 = r47
            r1 = r44
            r2 = r25
        L22e:
            if (r18 == 0) goto L233
            r3 = r20
            goto L235
        L233:
            r3 = r45
        L235:
            if (r19 == 0) goto L267
            r4 = 1551989929(0x5c817ca9, float:2.915787E17)
            java.lang.String r5 = "CC(remember):Chip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r4, r5)
            java.lang.Object r4 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r4 != r5) goto L252
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r11.updateRememberedValue(r4)
        L252:
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = (androidx.compose.foundation.interaction.MutableInteractionSource) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r5 = r0
            r9 = r2
            r6 = r3
            r8 = r4
            r2 = r17
            r7 = r21
            r0 = r22
            r3 = r24
            r4 = r1
            r1 = r23
            goto L277
        L267:
            r8 = r46
            r5 = r0
            r4 = r1
            r9 = r2
            r6 = r3
            r2 = r17
            r7 = r21
            r0 = r22
            r1 = r23
            r3 = r24
        L277:
            r11.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L28b
            java.lang.String r10 = "androidx.compose.material3.ElevatedAssistChip (Chip.kt:381)"
            r12 = r34
            r13 = 1295844802(0x4d3d05c2, float:1.9820445E8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r9, r12, r10)
            goto L28d
        L28b:
            r12 = r34
        L28d:
            androidx.compose.material3.tokens.AssistChipTokens r10 = androidx.compose.material3.tokens.AssistChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r10 = r10.getLabelTextFont()
            r13 = 6
            androidx.compose.ui.text.TextStyle r19 = androidx.compose.material3.TypographyKt.getValue(r10, r11, r13)
            long r21 = r3.m1544labelColorvNxB06k$material3_release(r7)
            androidx.compose.material3.AssistChipDefaults r10 = androidx.compose.material3.AssistChipDefaults.INSTANCE
            float r28 = r10.m1466getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r29 = androidx.compose.material3.ChipKt.AssistChipPadding
            r10 = 1552007127(0x5c81bfd7, float:2.921696E17)
            r11.startReplaceGroup(r10)
            java.lang.String r10 = "395@19068L21"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r10)
            if (r6 != 0) goto L2b4
            r10 = r20
            goto L2c1
        L2b4:
            int r10 = r9 >> 9
            r10 = r10 & 14
            int r13 = r9 >> 24
            r13 = r13 & 112(0x70, float:1.57E-43)
            r10 = r10 | r13
            androidx.compose.runtime.State r10 = r6.borderStroke$material3_release(r7, r11, r10)
        L2c1:
            r11.endReplaceGroup()
            if (r10 == 0) goto L2cf
            java.lang.Object r10 = r10.getValue()
            androidx.compose.foundation.BorderStroke r10 = (androidx.compose.foundation.BorderStroke) r10
            r27 = r10
            goto L2d1
        L2cf:
            r27 = r20
        L2d1:
            int r10 = r9 >> 6
            r10 = r10 & 14
            int r13 = r9 << 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r10 = r10 | r13
            int r13 = r9 >> 3
            r13 = r13 & 896(0x380, float:1.256E-42)
            r10 = r10 | r13
            int r13 = r9 << 6
            r38 = r6
            r6 = r13 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r10
            r10 = 3670016(0x380000, float:5.142788E-39)
            r10 = r10 & r13
            r6 = r6 | r10
            r10 = 29360128(0x1c00000, float:7.052966E-38)
            r10 = r10 & r13
            r6 = r6 | r10
            r10 = 234881024(0xe000000, float:1.5777218E-30)
            r10 = r10 & r13
            r6 = r6 | r10
            r10 = 1879048192(0x70000000, float:1.5845633E29)
            r10 = r10 & r13
            r32 = r6 | r10
            int r6 = r9 >> 24
            r6 = r6 & 14
            r6 = r6 | 3456(0xd80, float:4.843E-42)
            int r9 = r12 << 12
            r10 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r10
            r33 = r6 | r9
            r15 = r5
            r16 = r36
            r17 = r7
            r18 = r37
            r20 = r21
            r22 = r0
            r23 = r1
            r24 = r2
            r25 = r3
            r26 = r4
            r30 = r8
            r31 = r11
            m1553ChipnkUnTEs(r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L328
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L328:
            r10 = r38
            r6 = r1
            r9 = r4
            r4 = r7
            r12 = r8
            r7 = r2
            r8 = r3
            r3 = r5
            r5 = r0
        L332:
            androidx.compose.runtime.ScopeUpdateScope r15 = r11.endRestartGroup()
            if (r15 == 0) goto L351
            androidx.compose.material3.ChipKt$ElevatedAssistChip$3 r16 = new androidx.compose.material3.ChipKt$ElevatedAssistChip$3
            r0 = r16
            r1 = r36
            r2 = r37
            r11 = r12
            r12 = r48
            r13 = r49
            r14 = r50
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r15.updateScope(r0)
        L351:
            return
    }

    public static final void ElevatedFilterChip(boolean r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r38, androidx.compose.ui.Modifier r39, boolean r40, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r42, androidx.compose.ui.graphics.Shape r43, androidx.compose.material3.SelectableChipColors r44, androidx.compose.material3.SelectableChipElevation r45, androidx.compose.foundation.BorderStroke r46, androidx.compose.foundation.interaction.MutableInteractionSource r47, androidx.compose.runtime.Composer r48, int r49, int r50, int r51) {
            r13 = r49
            r15 = r51
            r0 = -106647389(0xfffffffff9a4b0a3, float:-1.0688991E35)
            r1 = r48
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ElevatedFilterChip)P(9,8,5,7,3,6,11,10,1,2)546@26622L5,547@26683L26,548@26772L29,558@27108L5,552@26901L554:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r15 & 1
            if (r1 == 0) goto L1b
            r1 = r13 | 6
            r12 = r36
            goto L2d
        L1b:
            r1 = r13 & 6
            r12 = r36
            if (r1 != 0) goto L2c
            boolean r1 = r11.changed(r12)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r13
            goto L2d
        L2c:
            r1 = r13
        L2d:
            r4 = r15 & 2
            if (r4 == 0) goto L36
            r1 = r1 | 48
            r14 = r37
            goto L48
        L36:
            r4 = r13 & 48
            r14 = r37
            if (r4 != 0) goto L48
            boolean r4 = r11.changedInstance(r14)
            if (r4 == 0) goto L45
            r4 = 32
            goto L47
        L45:
            r4 = 16
        L47:
            r1 = r1 | r4
        L48:
            r4 = r15 & 4
            if (r4 == 0) goto L51
            r1 = r1 | 384(0x180, float:5.38E-43)
            r10 = r38
            goto L63
        L51:
            r4 = r13 & 384(0x180, float:5.38E-43)
            r10 = r38
            if (r4 != 0) goto L63
            boolean r4 = r11.changedInstance(r10)
            if (r4 == 0) goto L60
            r4 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r4 = 128(0x80, float:1.8E-43)
        L62:
            r1 = r1 | r4
        L63:
            r4 = r15 & 8
            if (r4 == 0) goto L6a
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r7 = r13 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7d
            r7 = r39
            boolean r8 = r11.changed(r7)
            if (r8 == 0) goto L79
            r8 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r8 = 1024(0x400, float:1.435E-42)
        L7b:
            r1 = r1 | r8
            goto L7f
        L7d:
            r7 = r39
        L7f:
            r8 = r15 & 16
            if (r8 == 0) goto L86
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L86:
            r9 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9a
            r9 = r40
            boolean r16 = r11.changed(r9)
            if (r16 == 0) goto L95
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L95:
            r16 = 8192(0x2000, float:1.148E-41)
        L97:
            r1 = r1 | r16
            goto L9c
        L9a:
            r9 = r40
        L9c:
            r16 = r15 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto La7
            r1 = r1 | r17
            r2 = r41
            goto Lba
        La7:
            r17 = r13 & r17
            r2 = r41
            if (r17 != 0) goto Lba
            boolean r17 = r11.changedInstance(r2)
            if (r17 == 0) goto Lb6
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r1 = r1 | r17
        Lba:
            r17 = r15 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lc5
            r1 = r1 | r18
            r3 = r42
            goto Ld8
        Lc5:
            r18 = r13 & r18
            r3 = r42
            if (r18 != 0) goto Ld8
            boolean r19 = r11.changedInstance(r3)
            if (r19 == 0) goto Ld4
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r19 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r1 = r1 | r19
        Ld8:
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            r20 = r13 & r19
            if (r20 != 0) goto Lf4
            r5 = r15 & 128(0x80, float:1.8E-43)
            if (r5 != 0) goto Led
            r5 = r43
            boolean r21 = r11.changed(r5)
            if (r21 == 0) goto Lef
            r21 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf1
        Led:
            r5 = r43
        Lef:
            r21 = 4194304(0x400000, float:5.877472E-39)
        Lf1:
            r1 = r1 | r21
            goto Lf6
        Lf4:
            r5 = r43
        Lf6:
            r21 = 100663296(0x6000000, float:2.4074124E-35)
            r21 = r13 & r21
            if (r21 != 0) goto L112
            r6 = r15 & 256(0x100, float:3.59E-43)
            if (r6 != 0) goto L10b
            r6 = r44
            boolean r22 = r11.changed(r6)
            if (r22 == 0) goto L10d
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10f
        L10b:
            r6 = r44
        L10d:
            r22 = 33554432(0x2000000, float:9.403955E-38)
        L10f:
            r1 = r1 | r22
            goto L114
        L112:
            r6 = r44
        L114:
            r22 = 805306368(0x30000000, float:4.656613E-10)
            r22 = r13 & r22
            if (r22 != 0) goto L130
            r0 = r15 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L129
            r0 = r45
            boolean r23 = r11.changed(r0)
            if (r23 == 0) goto L12b
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12d
        L129:
            r0 = r45
        L12b:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        L12d:
            r1 = r1 | r23
            goto L132
        L130:
            r0 = r45
        L132:
            r10 = r15 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L13d
            r18 = r50 | 6
            r23 = r10
            r10 = r46
            goto L159
        L13d:
            r23 = r50 & 6
            if (r23 != 0) goto L153
            r23 = r10
            r10 = r46
            boolean r24 = r11.changed(r10)
            if (r24 == 0) goto L14e
            r18 = 4
            goto L150
        L14e:
            r18 = 2
        L150:
            r18 = r50 | r18
            goto L159
        L153:
            r23 = r10
            r10 = r46
            r18 = r50
        L159:
            r10 = r15 & 2048(0x800, float:2.87E-42)
            if (r10 == 0) goto L162
            r18 = r18 | 48
            r24 = r10
            goto L17c
        L162:
            r24 = r50 & 48
            if (r24 != 0) goto L178
            r24 = r10
            r10 = r47
            boolean r25 = r11.changed(r10)
            if (r25 == 0) goto L173
            r20 = 32
            goto L175
        L173:
            r20 = 16
        L175:
            r18 = r18 | r20
            goto L17c
        L178:
            r24 = r10
            r10 = r47
        L17c:
            r10 = r18
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r18
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L1a7
            r0 = r10 & 19
            r2 = 18
            if (r0 != r2) goto L1a7
            boolean r0 = r11.getSkipping()
            if (r0 != 0) goto L195
            goto L1a7
        L195:
            r11.skipToGroupEnd()
            r10 = r45
            r12 = r46
            r13 = r47
            r8 = r5
            r4 = r7
            r5 = r9
            r7 = r3
            r9 = r6
            r6 = r41
            goto L30b
        L1a7:
            r11.startDefaults()
            r0 = r13 & 1
            r2 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r18 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r48 = r10
            r10 = 6
            if (r0 == 0) goto L1e2
            boolean r0 = r11.getDefaultsInvalid()
            if (r0 == 0) goto L1be
            goto L1e2
        L1be:
            r11.skipToGroupEnd()
            r0 = r15 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1c7
            r1 = r1 & r18
        L1c7:
            r0 = r15 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1cc
            r1 = r1 & r2
        L1cc:
            r0 = r15 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L1d4
            r0 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r1 = r1 & r0
        L1d4:
            r2 = r45
            r4 = r46
            r8 = r47
            r0 = r48
            r12 = r10
            r10 = r1
            r1 = r41
            goto L277
        L1e2:
            if (r4 == 0) goto L1e9
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1ea
        L1e9:
            r0 = r7
        L1ea:
            if (r8 == 0) goto L1f0
            r4 = 1
            r20 = r4
            goto L1f2
        L1f0:
            r20 = r9
        L1f2:
            r21 = 0
            if (r16 == 0) goto L1f9
            r16 = r21
            goto L1fb
        L1f9:
            r16 = r41
        L1fb:
            if (r17 == 0) goto L200
            r17 = r21
            goto L202
        L200:
            r17 = r3
        L202:
            r3 = r15 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L211
            androidx.compose.material3.FilterChipDefaults r3 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r3 = r3.getShape(r11, r10)
            r1 = r1 & r18
            r18 = r3
            goto L213
        L211:
            r18 = r5
        L213:
            r3 = r15 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L223
            androidx.compose.material3.FilterChipDefaults r3 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            androidx.compose.material3.SelectableChipColors r3 = r3.elevatedFilterChipColors(r11, r10)
            r1 = r1 & r2
            r26 = r1
            r25 = r3
            goto L227
        L223:
            r26 = r1
            r25 = r6
        L227:
            r1 = r15 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L249
            androidx.compose.material3.FilterChipDefaults r1 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            r9 = 1572864(0x180000, float:2.204052E-39)
            r27 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r11
            r39 = r0
            r12 = r10
            r0 = r48
            r10 = r27
            androidx.compose.material3.SelectableChipElevation r1 = r1.m1789elevatedFilterChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r2 = r26 & r2
            goto L252
        L249:
            r39 = r0
            r12 = r10
            r0 = r48
            r1 = r45
            r2 = r26
        L252:
            if (r23 == 0) goto L257
            r3 = r21
            goto L259
        L257:
            r3 = r46
        L259:
            r7 = r39
            if (r24 == 0) goto L268
            r10 = r2
            r4 = r3
            r3 = r17
            r5 = r18
            r9 = r20
            r8 = r21
            goto L272
        L268:
            r8 = r47
            r10 = r2
            r4 = r3
            r3 = r17
            r5 = r18
            r9 = r20
        L272:
            r6 = r25
            r2 = r1
            r1 = r16
        L277:
            r11.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L288
            java.lang.String r12 = "androidx.compose.material3.ElevatedFilterChip (Chip.kt:552)"
            r13 = -106647389(0xfffffffff9a4b0a3, float:-1.0688991E35)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r10, r0, r12)
        L288:
            androidx.compose.material3.tokens.FilterChipTokens r12 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r12 = r12.getLabelTextFont()
            r13 = 6
            androidx.compose.ui.text.TextStyle r21 = androidx.compose.material3.TypographyKt.getValue(r12, r11, r13)
            androidx.compose.material3.FilterChipDefaults r12 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            float r29 = r12.m1793getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r30 = androidx.compose.material3.ChipKt.FilterChipPadding
            r12 = r10 & 14
            r12 = r12 | r19
            int r13 = r10 >> 6
            r13 = r13 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            int r13 = r10 << 3
            r14 = r13 & 896(0x380, float:1.256E-42)
            r12 = r12 | r14
            int r14 = r10 >> 3
            r14 = r14 & 7168(0x1c00, float:1.0045E-41)
            r12 = r12 | r14
            int r14 = r10 << 6
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r14 & r16
            r12 = r12 | r16
            r16 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r16
            r12 = r12 | r13
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            r13 = r13 & r14
            r12 = r12 | r13
            r13 = 1879048192(0x70000000, float:1.5845633E29)
            r13 = r13 & r14
            r33 = r12 | r13
            int r10 = r10 >> 24
            r12 = r10 & 14
            r12 = r12 | 27648(0x6c00, float:3.8743E-41)
            r10 = r10 & 112(0x70, float:1.57E-43)
            r10 = r10 | r12
            int r12 = r0 << 6
            r12 = r12 & 896(0x380, float:1.256E-42)
            r10 = r10 | r12
            int r0 = r0 << 12
            r12 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r12
            r34 = r10 | r0
            r23 = 0
            r16 = r36
            r17 = r7
            r18 = r37
            r19 = r9
            r20 = r38
            r22 = r1
            r24 = r3
            r25 = r5
            r26 = r6
            r27 = r2
            r28 = r4
            r31 = r8
            r32 = r11
            m1555SelectableChipu0RnIRE(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L302
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L302:
            r10 = r2
            r12 = r4
            r4 = r7
            r13 = r8
            r7 = r3
            r8 = r5
            r5 = r9
            r9 = r6
            r6 = r1
        L30b:
            androidx.compose.runtime.ScopeUpdateScope r14 = r11.endRestartGroup()
            if (r14 == 0) goto L331
            androidx.compose.material3.ChipKt$ElevatedFilterChip$1 r16 = new androidx.compose.material3.ChipKt$ElevatedFilterChip$1
            r0 = r16
            r1 = r36
            r2 = r37
            r3 = r38
            r11 = r12
            r12 = r13
            r13 = r49
            r35 = r14
            r14 = r50
            r15 = r51
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r35
            r1.updateScope(r0)
        L331:
            return
    }

    public static final void ElevatedSuggestionChip(kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.ui.Modifier r34, boolean r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.ui.graphics.Shape r37, androidx.compose.material3.ChipColors r38, androidx.compose.material3.ChipElevation r39, androidx.compose.foundation.BorderStroke r40, androidx.compose.foundation.interaction.MutableInteractionSource r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r11 = r43
            r12 = r44
            r0 = -818834969(0xffffffffcf3191e7, float:-2.979129E9)
            r1 = r42
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ElevatedSuggestionChip)P(8,6,7,3,4,9,1,2)897@43055L5,898@43110L30,899@43197L33,908@43503L5,903@43331L538:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1b
            r1 = r11 | 6
            r14 = r32
            goto L2d
        L1b:
            r1 = r11 & 6
            r14 = r32
            if (r1 != 0) goto L2c
            boolean r1 = r15.changedInstance(r14)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r11
            goto L2d
        L2c:
            r1 = r11
        L2d:
            r2 = r12 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            r13 = r33
            goto L48
        L36:
            r2 = r11 & 48
            r13 = r33
            if (r2 != 0) goto L48
            boolean r2 = r15.changedInstance(r13)
            if (r2 == 0) goto L45
            r2 = 32
            goto L47
        L45:
            r2 = 16
        L47:
            r1 = r1 | r2
        L48:
            r2 = r12 & 4
            if (r2 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L62
            r3 = r34
            boolean r4 = r15.changed(r3)
            if (r4 == 0) goto L5e
            r4 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r4 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r4
            goto L64
        L62:
            r3 = r34
        L64:
            r4 = r12 & 8
            if (r4 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7e
            r5 = r35
            boolean r6 = r15.changed(r5)
            if (r6 == 0) goto L7a
            r6 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r6 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r6
            goto L80
        L7e:
            r5 = r35
        L80:
            r6 = r12 & 16
            if (r6 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L9a
            r7 = r36
            boolean r8 = r15.changedInstance(r7)
            if (r8 == 0) goto L96
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r8 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r8
            goto L9c
        L9a:
            r7 = r36
        L9c:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r11
            if (r8 != 0) goto Lb6
            r8 = r12 & 32
            if (r8 != 0) goto Lb0
            r8 = r37
            boolean r9 = r15.changed(r8)
            if (r9 == 0) goto Lb2
            r9 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb0:
            r8 = r37
        Lb2:
            r9 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r1 = r1 | r9
            goto Lb8
        Lb6:
            r8 = r37
        Lb8:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r11
            if (r9 != 0) goto Ld2
            r9 = r12 & 64
            if (r9 != 0) goto Lcc
            r9 = r38
            boolean r10 = r15.changed(r9)
            if (r10 == 0) goto Lce
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lcc:
            r9 = r38
        Lce:
            r10 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r1 = r1 | r10
            goto Ld4
        Ld2:
            r9 = r38
        Ld4:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r11 & r16
            if (r10 != 0) goto Lf0
            r10 = r12 & 128(0x80, float:1.8E-43)
            if (r10 != 0) goto Le9
            r10 = r39
            boolean r17 = r15.changed(r10)
            if (r17 == 0) goto Leb
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Le9:
            r10 = r39
        Leb:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r1 = r1 | r17
            goto Lf2
        Lf0:
            r10 = r39
        Lf2:
            r0 = r12 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfd
            r1 = r1 | r18
            r10 = r40
            goto L110
        Lfd:
            r18 = r11 & r18
            r10 = r40
            if (r18 != 0) goto L110
            boolean r18 = r15.changed(r10)
            if (r18 == 0) goto L10c
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10e
        L10c:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10e:
            r1 = r1 | r18
        L110:
            r10 = r12 & 512(0x200, float:7.17E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r10 == 0) goto L119
            r1 = r1 | r18
            goto L12f
        L119:
            r18 = r11 & r18
            if (r18 != 0) goto L12f
            r18 = r10
            r10 = r41
            boolean r19 = r15.changed(r10)
            if (r19 == 0) goto L12a
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12c
        L12a:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L12c:
            r1 = r1 | r19
            goto L133
        L12f:
            r18 = r10
            r10 = r41
        L133:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r1 & r19
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r5) goto L154
            boolean r3 = r15.getSkipping()
            if (r3 != 0) goto L144
            goto L154
        L144:
            r15.skipToGroupEnd()
            r3 = r34
            r4 = r35
            r6 = r8
            r11 = r10
            r5 = r15
            r8 = r39
            r10 = r40
            goto L29a
        L154:
            r15.startDefaults()
            r3 = r11 & 1
            r19 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r20 = -458753(0xfffffffffff8ffff, float:NaN)
            r10 = 6
            if (r3 == 0) goto L18e
            boolean r3 = r15.getDefaultsInvalid()
            if (r3 == 0) goto L16c
            goto L18e
        L16c:
            r15.skipToGroupEnd()
            r0 = r12 & 32
            if (r0 == 0) goto L175
            r1 = r1 & r20
        L175:
            r0 = r12 & 64
            if (r0 == 0) goto L17a
            r1 = r1 & r5
        L17a:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L180
            r1 = r1 & r19
        L180:
            r0 = r34
            r2 = r39
            r3 = r40
            r4 = r41
            r5 = r1
            r11 = r10
            r1 = r35
            goto L213
        L18e:
            if (r2 == 0) goto L197
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r21 = r2
            goto L199
        L197:
            r21 = r34
        L199:
            if (r4 == 0) goto L19f
            r2 = 1
            r22 = r2
            goto L1a1
        L19f:
            r22 = r35
        L1a1:
            r23 = 0
            if (r6 == 0) goto L1a8
            r24 = r23
            goto L1aa
        L1a8:
            r24 = r7
        L1aa:
            r2 = r12 & 32
            if (r2 == 0) goto L1b9
            androidx.compose.material3.SuggestionChipDefaults r2 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r15, r10)
            r1 = r1 & r20
            r20 = r2
            goto L1bb
        L1b9:
            r20 = r8
        L1bb:
            r2 = r12 & 64
            if (r2 == 0) goto L1cb
            androidx.compose.material3.SuggestionChipDefaults r2 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.material3.ChipColors r2 = r2.elevatedSuggestionChipColors(r15, r10)
            r1 = r1 & r5
            r26 = r1
            r25 = r2
            goto L1cf
        L1cb:
            r26 = r1
            r25 = r9
        L1cf:
            r1 = r12 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1ec
            androidx.compose.material3.SuggestionChipDefaults r1 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            r9 = 1572864(0x180000, float:2.204052E-39)
            r27 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r15
            r11 = r10
            r10 = r27
            androidx.compose.material3.ChipElevation r1 = r1.m2216elevatedSuggestionChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = r26 & r19
            r26 = r2
            goto L1ef
        L1ec:
            r11 = r10
            r1 = r39
        L1ef:
            if (r0 == 0) goto L1f4
            r0 = r23
            goto L1f6
        L1f4:
            r0 = r40
        L1f6:
            if (r18 == 0) goto L203
            r3 = r0
            r2 = r1
            r8 = r20
            r0 = r21
            r1 = r22
            r4 = r23
            goto L20d
        L203:
            r4 = r41
            r3 = r0
            r2 = r1
            r8 = r20
            r0 = r21
            r1 = r22
        L20d:
            r7 = r24
            r9 = r25
            r5 = r26
        L213:
            r15.endDefaults()
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L225
            r6 = -1
            java.lang.String r10 = "androidx.compose.material3.ElevatedSuggestionChip (Chip.kt:903)"
            r11 = -818834969(0xffffffffcf3191e7, float:-2.979129E9)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r5, r6, r10)
        L225:
            androidx.compose.material3.tokens.SuggestionChipTokens r6 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r6 = r6.getLabelTextFont()
            r10 = 6
            androidx.compose.ui.text.TextStyle r17 = androidx.compose.material3.TypographyKt.getValue(r6, r15, r10)
            long r18 = r9.m1544labelColorvNxB06k$material3_release(r1)
            androidx.compose.material3.SuggestionChipDefaults r6 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            float r26 = r6.m2217getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r27 = androidx.compose.material3.ChipKt.SuggestionChipPadding
            int r6 = r5 >> 6
            r6 = r6 & 14
            r6 = r6 | r16
            int r10 = r5 << 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r6 = r6 | r10
            int r10 = r5 >> 3
            r10 = r10 & 896(0x380, float:1.256E-42)
            r6 = r6 | r10
            int r10 = r5 << 6
            r11 = r10 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r10 = r10 & r11
            r6 = r6 | r10
            int r10 = r5 << 9
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r11 = r11 & r10
            r6 = r6 | r11
            r11 = 1879048192(0x70000000, float:1.5845633E29)
            r10 = r10 & r11
            r30 = r6 | r10
            int r6 = r5 >> 21
            r10 = r6 & 14
            r10 = r10 | 3456(0xd80, float:4.843E-42)
            r6 = r6 & 112(0x70, float:1.57E-43)
            r6 = r6 | r10
            int r5 = r5 >> 15
            r10 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r10
            r31 = r6 | r5
            r21 = 0
            r13 = r0
            r14 = r32
            r5 = r15
            r15 = r1
            r16 = r33
            r20 = r7
            r22 = r8
            r23 = r9
            r24 = r2
            r25 = r3
            r28 = r4
            r29 = r5
            m1553ChipnkUnTEs(r13, r14, r15, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L294
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L294:
            r10 = r3
            r11 = r4
            r6 = r8
            r3 = r0
            r4 = r1
            r8 = r2
        L29a:
            androidx.compose.runtime.ScopeUpdateScope r13 = r5.endRestartGroup()
            if (r13 == 0) goto L2b7
            androidx.compose.material3.ChipKt$ElevatedSuggestionChip$1 r14 = new androidx.compose.material3.ChipKt$ElevatedSuggestionChip$1
            r0 = r14
            r1 = r32
            r2 = r33
            r5 = r7
            r7 = r9
            r9 = r10
            r10 = r11
            r11 = r43
            r12 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L2b7:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with ElevatedSuggestionChip that take a BorderStroke instead", replaceWith = @kotlin.ReplaceWith(expression = "ElevatedSuggestionChip(onClick, label, modifier, enabled, icon, shape, colors, elevation, border, interactionSource", imports = {}))
    public static final /* synthetic */ void ElevatedSuggestionChip(kotlin.jvm.functions.Function0 r32, kotlin.jvm.functions.Function2 r33, androidx.compose.ui.Modifier r34, boolean r35, kotlin.jvm.functions.Function2 r36, androidx.compose.ui.graphics.Shape r37, androidx.compose.material3.ChipColors r38, androidx.compose.material3.ChipElevation r39, androidx.compose.material3.ChipBorder r40, androidx.compose.foundation.interaction.MutableInteractionSource r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r11 = r43
            r12 = r44
            r0 = 1668751803(0x637721bb, float:4.5587763E21)
            r1 = r42
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(ElevatedSuggestionChip)P(8,6,7,3,4,9,1,2)980@46960L5,981@47015L30,982@47102L33,984@47219L39,991@47440L5,986@47268L568:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1b
            r1 = r11 | 6
            r14 = r32
            goto L2d
        L1b:
            r1 = r11 & 6
            r14 = r32
            if (r1 != 0) goto L2c
            boolean r1 = r15.changedInstance(r14)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r11
            goto L2d
        L2c:
            r1 = r11
        L2d:
            r2 = r12 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            r13 = r33
            goto L48
        L36:
            r2 = r11 & 48
            r13 = r33
            if (r2 != 0) goto L48
            boolean r2 = r15.changedInstance(r13)
            if (r2 == 0) goto L45
            r2 = 32
            goto L47
        L45:
            r2 = 16
        L47:
            r1 = r1 | r2
        L48:
            r2 = r12 & 4
            if (r2 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L62
            r3 = r34
            boolean r4 = r15.changed(r3)
            if (r4 == 0) goto L5e
            r4 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r4 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r4
            goto L64
        L62:
            r3 = r34
        L64:
            r4 = r12 & 8
            if (r4 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7e
            r5 = r35
            boolean r6 = r15.changed(r5)
            if (r6 == 0) goto L7a
            r6 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r6 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r6
            goto L80
        L7e:
            r5 = r35
        L80:
            r6 = r12 & 16
            if (r6 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L9a
            r7 = r36
            boolean r8 = r15.changedInstance(r7)
            if (r8 == 0) goto L96
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r8 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r8
            goto L9c
        L9a:
            r7 = r36
        L9c:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r11
            if (r8 != 0) goto Lb6
            r8 = r12 & 32
            if (r8 != 0) goto Lb0
            r8 = r37
            boolean r9 = r15.changed(r8)
            if (r9 == 0) goto Lb2
            r9 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb0:
            r8 = r37
        Lb2:
            r9 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r1 = r1 | r9
            goto Lb8
        Lb6:
            r8 = r37
        Lb8:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r11
            if (r9 != 0) goto Ld2
            r9 = r12 & 64
            if (r9 != 0) goto Lcc
            r9 = r38
            boolean r10 = r15.changed(r9)
            if (r10 == 0) goto Lce
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lcc:
            r9 = r38
        Lce:
            r10 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r1 = r1 | r10
            goto Ld4
        Ld2:
            r9 = r38
        Ld4:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r11 & r16
            if (r10 != 0) goto Lf0
            r10 = r12 & 128(0x80, float:1.8E-43)
            if (r10 != 0) goto Le9
            r10 = r39
            boolean r17 = r15.changed(r10)
            if (r17 == 0) goto Leb
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Le9:
            r10 = r39
        Leb:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r1 = r1 | r17
            goto Lf2
        Lf0:
            r10 = r39
        Lf2:
            r0 = r12 & 256(0x100, float:3.59E-43)
            r18 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfd
            r1 = r1 | r18
            r10 = r40
            goto L110
        Lfd:
            r18 = r11 & r18
            r10 = r40
            if (r18 != 0) goto L110
            boolean r18 = r15.changed(r10)
            if (r18 == 0) goto L10c
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10e
        L10c:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10e:
            r1 = r1 | r18
        L110:
            r10 = r12 & 512(0x200, float:7.17E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r10 == 0) goto L119
            r1 = r1 | r18
            goto L12f
        L119:
            r18 = r11 & r18
            if (r18 != 0) goto L12f
            r18 = r10
            r10 = r41
            boolean r19 = r15.changed(r10)
            if (r19 == 0) goto L12a
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12c
        L12a:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L12c:
            r1 = r1 | r19
            goto L133
        L12f:
            r18 = r10
            r10 = r41
        L133:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r1 & r19
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r5) goto L154
            boolean r3 = r15.getSkipping()
            if (r3 != 0) goto L144
            goto L154
        L144:
            r15.skipToGroupEnd()
            r3 = r34
            r4 = r35
            r6 = r8
            r11 = r10
            r5 = r15
            r8 = r39
            r10 = r40
            goto L2e7
        L154:
            r15.startDefaults()
            r3 = r11 & 1
            r19 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r20 = -458753(0xfffffffffff8ffff, float:NaN)
            r21 = 0
            r10 = 6
            if (r3 == 0) goto L190
            boolean r3 = r15.getDefaultsInvalid()
            if (r3 == 0) goto L16e
            goto L190
        L16e:
            r15.skipToGroupEnd()
            r0 = r12 & 32
            if (r0 == 0) goto L177
            r1 = r1 & r20
        L177:
            r0 = r12 & 64
            if (r0 == 0) goto L17c
            r1 = r1 & r5
        L17c:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L182
            r1 = r1 & r19
        L182:
            r0 = r34
            r2 = r39
            r3 = r40
            r4 = r41
            r5 = r1
            r11 = r10
            r1 = r35
            goto L238
        L190:
            if (r2 == 0) goto L199
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r22 = r2
            goto L19b
        L199:
            r22 = r34
        L19b:
            if (r4 == 0) goto L1a1
            r2 = 1
            r23 = r2
            goto L1a3
        L1a1:
            r23 = r35
        L1a3:
            if (r6 == 0) goto L1a8
            r24 = r21
            goto L1aa
        L1a8:
            r24 = r7
        L1aa:
            r2 = r12 & 32
            if (r2 == 0) goto L1b9
            androidx.compose.material3.SuggestionChipDefaults r2 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r15, r10)
            r1 = r1 & r20
            r20 = r2
            goto L1bb
        L1b9:
            r20 = r8
        L1bb:
            r2 = r12 & 64
            if (r2 == 0) goto L1cb
            androidx.compose.material3.SuggestionChipDefaults r2 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.material3.ChipColors r2 = r2.elevatedSuggestionChipColors(r15, r10)
            r1 = r1 & r5
            r26 = r1
            r25 = r2
            goto L1cf
        L1cb:
            r26 = r1
            r25 = r9
        L1cf:
            r1 = r12 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1ec
            androidx.compose.material3.SuggestionChipDefaults r1 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            r9 = 1572864(0x180000, float:2.204052E-39)
            r27 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r15
            r11 = r10
            r10 = r27
            androidx.compose.material3.ChipElevation r1 = r1.m2216elevatedSuggestionChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = r26 & r19
            r26 = r2
            goto L1ef
        L1ec:
            r11 = r10
            r1 = r39
        L1ef:
            if (r0 == 0) goto L1f4
            r0 = r21
            goto L1f6
        L1f4:
            r0 = r40
        L1f6:
            if (r18 == 0) goto L228
            r2 = 2121795492(0x7e7807a4, float:8.2422054E37)
            java.lang.String r3 = "CC(remember):Chip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r3)
            java.lang.Object r2 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L213
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r15.updateRememberedValue(r2)
        L213:
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = (androidx.compose.foundation.interaction.MutableInteractionSource) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r3 = r0
            r4 = r2
            r8 = r20
            r0 = r22
            r7 = r24
            r9 = r25
            r5 = r26
            r2 = r1
            r1 = r23
            goto L238
        L228:
            r4 = r41
            r3 = r0
            r2 = r1
            r8 = r20
            r0 = r22
            r1 = r23
            r7 = r24
            r9 = r25
            r5 = r26
        L238:
            r15.endDefaults()
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L24a
            r6 = -1
            java.lang.String r10 = "androidx.compose.material3.ElevatedSuggestionChip (Chip.kt:986)"
            r11 = 1668751803(0x637721bb, float:4.5587763E21)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r5, r6, r10)
        L24a:
            androidx.compose.material3.tokens.SuggestionChipTokens r6 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r6 = r6.getLabelTextFont()
            r10 = 6
            androidx.compose.ui.text.TextStyle r17 = androidx.compose.material3.TypographyKt.getValue(r6, r15, r10)
            long r18 = r9.m1544labelColorvNxB06k$material3_release(r1)
            androidx.compose.material3.SuggestionChipDefaults r6 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            float r26 = r6.m2217getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r27 = androidx.compose.material3.ChipKt.SuggestionChipPadding
            r6 = 2121812626(0x7e784a92, float:8.2508934E37)
            r15.startReplaceGroup(r6)
            java.lang.String r6 = "1000@47755L21"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r6)
            if (r3 != 0) goto L271
            r6 = r21
            goto L27e
        L271:
            int r6 = r5 >> 9
            r6 = r6 & 14
            int r10 = r5 >> 21
            r10 = r10 & 112(0x70, float:1.57E-43)
            r6 = r6 | r10
            androidx.compose.runtime.State r6 = r3.borderStroke$material3_release(r1, r15, r6)
        L27e:
            r15.endReplaceGroup()
            if (r6 == 0) goto L28c
            java.lang.Object r6 = r6.getValue()
            androidx.compose.foundation.BorderStroke r6 = (androidx.compose.foundation.BorderStroke) r6
            r25 = r6
            goto L28e
        L28c:
            r25 = r21
        L28e:
            int r6 = r5 >> 6
            r6 = r6 & 14
            r6 = r6 | r16
            int r10 = r5 << 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r6 = r6 | r10
            int r10 = r5 >> 3
            r10 = r10 & 896(0x380, float:1.256E-42)
            r6 = r6 | r10
            int r10 = r5 << 6
            r11 = r10 & 7168(0x1c00, float:1.0045E-41)
            r6 = r6 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r10 = r10 & r11
            r6 = r6 | r10
            int r10 = r5 << 9
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r11 = r11 & r10
            r6 = r6 | r11
            r11 = 1879048192(0x70000000, float:1.5845633E29)
            r10 = r10 & r11
            r30 = r6 | r10
            int r6 = r5 >> 21
            r6 = r6 & 14
            r6 = r6 | 3456(0xd80, float:4.843E-42)
            int r5 = r5 >> 15
            r10 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r10
            r31 = r6 | r5
            r21 = 0
            r13 = r0
            r14 = r32
            r5 = r15
            r15 = r1
            r16 = r33
            r20 = r7
            r22 = r8
            r23 = r9
            r24 = r2
            r28 = r4
            r29 = r5
            m1553ChipnkUnTEs(r13, r14, r15, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L2e1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e1:
            r10 = r3
            r11 = r4
            r6 = r8
            r3 = r0
            r4 = r1
            r8 = r2
        L2e7:
            androidx.compose.runtime.ScopeUpdateScope r13 = r5.endRestartGroup()
            if (r13 == 0) goto L304
            androidx.compose.material3.ChipKt$ElevatedSuggestionChip$3 r14 = new androidx.compose.material3.ChipKt$ElevatedSuggestionChip$3
            r0 = r14
            r1 = r32
            r2 = r33
            r5 = r7
            r7 = r9
            r9 = r10
            r10 = r11
            r11 = r43
            r12 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L304:
            return
    }

    public static final void FilterChip(boolean r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.ui.Modifier r45, boolean r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r48, androidx.compose.ui.graphics.Shape r49, androidx.compose.material3.SelectableChipColors r50, androidx.compose.material3.SelectableChipElevation r51, androidx.compose.foundation.BorderStroke r52, androidx.compose.foundation.interaction.MutableInteractionSource r53, androidx.compose.runtime.Composer r54, int r55, int r56, int r57) {
            r13 = r55
            r15 = r57
            r0 = -1711985619(0xffffffff99f52c2d, float:-2.5350249E-23)
            r1 = r54
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(FilterChip)P(9,8,5,7,3,6,11,10,1,2)462@22511L5,463@22572L18,464@22653L21,465@22723L35,474@23031L5,468@22824L554:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r15 & 1
            if (r1 == 0) goto L1b
            r1 = r13 | 6
            r12 = r42
            goto L2d
        L1b:
            r1 = r13 & 6
            r12 = r42
            if (r1 != 0) goto L2c
            boolean r1 = r11.changed(r12)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r13
            goto L2d
        L2c:
            r1 = r13
        L2d:
            r4 = r15 & 2
            if (r4 == 0) goto L36
            r1 = r1 | 48
            r14 = r43
            goto L48
        L36:
            r4 = r13 & 48
            r14 = r43
            if (r4 != 0) goto L48
            boolean r4 = r11.changedInstance(r14)
            if (r4 == 0) goto L45
            r4 = 32
            goto L47
        L45:
            r4 = 16
        L47:
            r1 = r1 | r4
        L48:
            r4 = r15 & 4
            if (r4 == 0) goto L51
            r1 = r1 | 384(0x180, float:5.38E-43)
            r10 = r44
            goto L63
        L51:
            r4 = r13 & 384(0x180, float:5.38E-43)
            r10 = r44
            if (r4 != 0) goto L63
            boolean r4 = r11.changedInstance(r10)
            if (r4 == 0) goto L60
            r4 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r4 = 128(0x80, float:1.8E-43)
        L62:
            r1 = r1 | r4
        L63:
            r4 = r15 & 8
            if (r4 == 0) goto L6a
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7d
        L6a:
            r7 = r13 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L7d
            r7 = r45
            boolean r8 = r11.changed(r7)
            if (r8 == 0) goto L79
            r8 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r8 = 1024(0x400, float:1.435E-42)
        L7b:
            r1 = r1 | r8
            goto L7f
        L7d:
            r7 = r45
        L7f:
            r8 = r15 & 16
            if (r8 == 0) goto L86
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L86:
            r9 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L9a
            r9 = r46
            boolean r16 = r11.changed(r9)
            if (r16 == 0) goto L95
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L97
        L95:
            r16 = 8192(0x2000, float:1.148E-41)
        L97:
            r1 = r1 | r16
            goto L9c
        L9a:
            r9 = r46
        L9c:
            r16 = r15 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto La7
            r1 = r1 | r17
            r2 = r47
            goto Lba
        La7:
            r17 = r13 & r17
            r2 = r47
            if (r17 != 0) goto Lba
            boolean r17 = r11.changedInstance(r2)
            if (r17 == 0) goto Lb6
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r1 = r1 | r17
        Lba:
            r17 = r15 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lc5
            r1 = r1 | r18
            r3 = r48
            goto Ld8
        Lc5:
            r18 = r13 & r18
            r3 = r48
            if (r18 != 0) goto Ld8
            boolean r19 = r11.changedInstance(r3)
            if (r19 == 0) goto Ld4
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto Ld6
        Ld4:
            r19 = 524288(0x80000, float:7.34684E-40)
        Ld6:
            r1 = r1 | r19
        Ld8:
            r19 = 12582912(0xc00000, float:1.7632415E-38)
            r19 = r13 & r19
            if (r19 != 0) goto Lf4
            r5 = r15 & 128(0x80, float:1.8E-43)
            if (r5 != 0) goto Led
            r5 = r49
            boolean r20 = r11.changed(r5)
            if (r20 == 0) goto Lef
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf1
        Led:
            r5 = r49
        Lef:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lf1:
            r1 = r1 | r20
            goto Lf6
        Lf4:
            r5 = r49
        Lf6:
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            r20 = r13 & r20
            if (r20 != 0) goto L112
            r6 = r15 & 256(0x100, float:3.59E-43)
            if (r6 != 0) goto L10b
            r6 = r50
            boolean r21 = r11.changed(r6)
            if (r21 == 0) goto L10d
            r21 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10f
        L10b:
            r6 = r50
        L10d:
            r21 = 33554432(0x2000000, float:9.403955E-38)
        L10f:
            r1 = r1 | r21
            goto L114
        L112:
            r6 = r50
        L114:
            r21 = 805306368(0x30000000, float:4.656613E-10)
            r21 = r13 & r21
            if (r21 != 0) goto L130
            r0 = r15 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L129
            r0 = r51
            boolean r21 = r11.changed(r0)
            if (r21 == 0) goto L12b
            r21 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12d
        L129:
            r0 = r51
        L12b:
            r21 = 268435456(0x10000000, float:2.524355E-29)
        L12d:
            r1 = r1 | r21
            goto L132
        L130:
            r0 = r51
        L132:
            r21 = r56 & 6
            if (r21 != 0) goto L14c
            r0 = r15 & 1024(0x400, float:1.435E-42)
            if (r0 != 0) goto L145
            r0 = r52
            boolean r21 = r11.changed(r0)
            if (r21 == 0) goto L147
            r18 = 4
            goto L149
        L145:
            r0 = r52
        L147:
            r18 = 2
        L149:
            r18 = r56 | r18
            goto L150
        L14c:
            r0 = r52
            r18 = r56
        L150:
            r10 = r15 & 2048(0x800, float:2.87E-42)
            if (r10 == 0) goto L15d
            r18 = r18 | 48
            r21 = r10
            r33 = r18
            r10 = r53
            goto L179
        L15d:
            r21 = r56 & 48
            if (r21 != 0) goto L173
            r21 = r10
            r10 = r53
            boolean r22 = r11.changed(r10)
            if (r22 == 0) goto L16e
            r19 = 32
            goto L170
        L16e:
            r19 = 16
        L170:
            r18 = r18 | r19
            goto L177
        L173:
            r21 = r10
            r10 = r53
        L177:
            r33 = r18
        L179:
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r18
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L1a1
            r0 = r33 & 19
            r2 = 18
            if (r0 != r2) goto L1a1
            boolean r0 = r11.getSkipping()
            if (r0 != 0) goto L190
            goto L1a1
        L190:
            r11.skipToGroupEnd()
            r12 = r52
            r8 = r5
            r4 = r7
            r5 = r9
            r13 = r10
            r10 = r51
            r7 = r3
            r9 = r6
            r6 = r47
            goto L331
        L1a1:
            r11.startDefaults()
            r0 = r13 & 1
            r2 = 6
            if (r0 == 0) goto L1dd
            boolean r0 = r11.getDefaultsInvalid()
            if (r0 == 0) goto L1b0
            goto L1dd
        L1b0:
            r11.skipToGroupEnd()
            r0 = r15 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1bb
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r1 = r1 & r0
        L1bb:
            r0 = r15 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1c3
            r0 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r1 = r1 & r0
        L1c3:
            r0 = r15 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L1cb
            r0 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r1 = r1 & r0
        L1cb:
            r0 = r15 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L1d1
            r33 = r33 & (-15)
        L1d1:
            r36 = r47
            r2 = r52
            r4 = r1
            r0 = r7
            r7 = r33
            r1 = r51
            goto L29b
        L1dd:
            if (r4 == 0) goto L1e4
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1e5
        L1e4:
            r0 = r7
        L1e5:
            if (r8 == 0) goto L1eb
            r4 = 1
            r34 = r4
            goto L1ed
        L1eb:
            r34 = r9
        L1ed:
            r35 = 0
            if (r16 == 0) goto L1f4
            r36 = r35
            goto L1f6
        L1f4:
            r36 = r47
        L1f6:
            if (r17 == 0) goto L1fb
            r37 = r35
            goto L1fd
        L1fb:
            r37 = r3
        L1fd:
            r3 = r15 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L20e
            androidx.compose.material3.FilterChipDefaults r3 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r3 = r3.getShape(r11, r2)
            r4 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r1 = r1 & r4
            r38 = r3
            goto L210
        L20e:
            r38 = r5
        L210:
            r3 = r15 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L223
            androidx.compose.material3.FilterChipDefaults r3 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            androidx.compose.material3.SelectableChipColors r3 = r3.filterChipColors(r11, r2)
            r4 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r1 = r1 & r4
            r16 = r1
            r39 = r3
            goto L227
        L223:
            r16 = r1
            r39 = r6
        L227:
            r1 = r15 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L24c
            androidx.compose.material3.FilterChipDefaults r1 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            r9 = 1572864(0x180000, float:2.204052E-39)
            r17 = 63
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r11
            r40 = r21
            r10 = r17
            androidx.compose.material3.SelectableChipElevation r1 = r1.m1792filterChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r2 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r2 = r16 & r2
            goto L252
        L24c:
            r40 = r21
            r1 = r51
            r2 = r16
        L252:
            r3 = r15 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L280
            androidx.compose.material3.FilterChipDefaults r16 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            int r3 = r2 >> 12
            r3 = r3 & 14
            r4 = 100663296(0x6000000, float:2.4074124E-35)
            r3 = r3 | r4
            int r4 = r2 << 3
            r4 = r4 & 112(0x70, float:1.57E-43)
            r30 = r3 | r4
            r31 = 252(0xfc, float:3.53E-43)
            r19 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            r17 = r34
            r18 = r42
            r29 = r11
            androidx.compose.foundation.BorderStroke r3 = r16.m1790filterChipBorder_7El2pE(r17, r18, r19, r21, r23, r25, r27, r28, r29, r30, r31)
            r33 = r33 & (-15)
            goto L282
        L280:
            r3 = r52
        L282:
            if (r40 == 0) goto L28d
            r4 = r2
            r2 = r3
            r7 = r33
            r9 = r34
            r10 = r35
            goto L295
        L28d:
            r10 = r53
            r4 = r2
            r2 = r3
            r7 = r33
            r9 = r34
        L295:
            r3 = r37
            r5 = r38
            r6 = r39
        L29b:
            r11.endDefaults()
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L2ac
            java.lang.String r8 = "androidx.compose.material3.FilterChip (Chip.kt:468)"
            r12 = -1711985619(0xffffffff99f52c2d, float:-2.5350249E-23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r4, r7, r8)
        L2ac:
            androidx.compose.material3.tokens.FilterChipTokens r8 = androidx.compose.material3.tokens.FilterChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r8 = r8.getLabelTextFont()
            r12 = 6
            androidx.compose.ui.text.TextStyle r21 = androidx.compose.material3.TypographyKt.getValue(r8, r11, r12)
            androidx.compose.material3.FilterChipDefaults r8 = androidx.compose.material3.FilterChipDefaults.INSTANCE
            float r29 = r8.m1793getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r30 = androidx.compose.material3.ChipKt.FilterChipPadding
            r8 = r4 & 14
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r8 = r8 | r12
            int r12 = r4 >> 6
            r12 = r12 & 112(0x70, float:1.57E-43)
            r8 = r8 | r12
            int r12 = r4 << 3
            r13 = r12 & 896(0x380, float:1.256E-42)
            r8 = r8 | r13
            int r13 = r4 >> 3
            r13 = r13 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 | r13
            int r13 = r4 << 6
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r13 & r16
            r8 = r8 | r16
            r16 = 3670016(0x380000, float:5.142788E-39)
            r12 = r12 & r16
            r8 = r8 | r12
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            r12 = r12 & r13
            r8 = r8 | r12
            r12 = 1879048192(0x70000000, float:1.5845633E29)
            r12 = r12 & r13
            r33 = r8 | r12
            int r4 = r4 >> 24
            r8 = r4 & 14
            r8 = r8 | 27648(0x6c00, float:3.8743E-41)
            r4 = r4 & 112(0x70, float:1.57E-43)
            r4 = r4 | r8
            int r8 = r7 << 6
            r8 = r8 & 896(0x380, float:1.256E-42)
            r4 = r4 | r8
            int r7 = r7 << 12
            r8 = 458752(0x70000, float:6.42848E-40)
            r7 = r7 & r8
            r34 = r4 | r7
            r23 = 0
            r16 = r42
            r17 = r0
            r18 = r43
            r19 = r9
            r20 = r44
            r22 = r36
            r24 = r3
            r25 = r5
            r26 = r6
            r27 = r1
            r28 = r2
            r31 = r10
            r32 = r11
            m1555SelectableChipu0RnIRE(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L327
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L327:
            r4 = r0
            r12 = r2
            r7 = r3
            r8 = r5
            r5 = r9
            r13 = r10
            r10 = r1
            r9 = r6
            r6 = r36
        L331:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto L358
            androidx.compose.material3.ChipKt$FilterChip$1 r16 = new androidx.compose.material3.ChipKt$FilterChip$1
            r0 = r16
            r1 = r42
            r2 = r43
            r3 = r44
            r14 = r11
            r11 = r12
            r12 = r13
            r13 = r55
            r41 = r14
            r14 = r56
            r15 = r57
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r41
            r1.updateScope(r0)
        L358:
            return
    }

    public static final void InputChip(boolean r44, kotlin.jvm.functions.Function0<kotlin.Unit> r45, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r46, androidx.compose.ui.Modifier r47, boolean r48, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, androidx.compose.ui.graphics.Shape r52, androidx.compose.material3.SelectableChipColors r53, androidx.compose.material3.SelectableChipElevation r54, androidx.compose.foundation.BorderStroke r55, androidx.compose.foundation.interaction.MutableInteractionSource r56, androidx.compose.runtime.Composer r57, int r58, int r59, int r60) {
            r14 = r58
            r15 = r59
            r13 = r60
            r0 = 1658928131(0x62e13c03, float:2.0774209E21)
            r1 = r57
            androidx.compose.runtime.Composer r11 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(InputChip)P(10,9,6,8,4,7!1,12,11,2,3)638@30882L5,639@30942L17,640@31021L20,641@31089L34,671@32220L5,665@32014L745:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L1d
            r1 = r14 | 6
            r12 = r44
            goto L2f
        L1d:
            r1 = r14 & 6
            r12 = r44
            if (r1 != 0) goto L2e
            boolean r1 = r11.changed(r12)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r14
            goto L2f
        L2e:
            r1 = r14
        L2f:
            r4 = r13 & 2
            if (r4 == 0) goto L38
            r1 = r1 | 48
            r10 = r45
            goto L4a
        L38:
            r4 = r14 & 48
            r10 = r45
            if (r4 != 0) goto L4a
            boolean r4 = r11.changedInstance(r10)
            if (r4 == 0) goto L47
            r4 = 32
            goto L49
        L47:
            r4 = 16
        L49:
            r1 = r1 | r4
        L4a:
            r4 = r13 & 4
            if (r4 == 0) goto L53
            r1 = r1 | 384(0x180, float:5.38E-43)
            r9 = r46
            goto L65
        L53:
            r4 = r14 & 384(0x180, float:5.38E-43)
            r9 = r46
            if (r4 != 0) goto L65
            boolean r4 = r11.changedInstance(r9)
            if (r4 == 0) goto L62
            r4 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r4 = 128(0x80, float:1.8E-43)
        L64:
            r1 = r1 | r4
        L65:
            r4 = r13 & 8
            if (r4 == 0) goto L6c
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6c:
            r2 = r14 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L80
            r2 = r47
            boolean r16 = r11.changed(r2)
            if (r16 == 0) goto L7b
            r16 = 2048(0x800, float:2.87E-42)
            goto L7d
        L7b:
            r16 = 1024(0x400, float:1.435E-42)
        L7d:
            r1 = r1 | r16
            goto L82
        L80:
            r2 = r47
        L82:
            r16 = r13 & 16
            if (r16 == 0) goto L89
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9d
        L89:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L9d
            r3 = r48
            boolean r18 = r11.changed(r3)
            if (r18 == 0) goto L98
            r18 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L98:
            r18 = 8192(0x2000, float:1.148E-41)
        L9a:
            r1 = r1 | r18
            goto L9f
        L9d:
            r3 = r48
        L9f:
            r18 = r13 & 32
            r19 = 196608(0x30000, float:2.75506E-40)
            if (r18 == 0) goto Laa
            r1 = r1 | r19
            r5 = r49
            goto Lbd
        Laa:
            r19 = r14 & r19
            r5 = r49
            if (r19 != 0) goto Lbd
            boolean r20 = r11.changedInstance(r5)
            if (r20 == 0) goto Lb9
            r20 = 131072(0x20000, float:1.83671E-40)
            goto Lbb
        Lb9:
            r20 = 65536(0x10000, float:9.1835E-41)
        Lbb:
            r1 = r1 | r20
        Lbd:
            r20 = r13 & 64
            r21 = 1572864(0x180000, float:2.204052E-39)
            if (r20 == 0) goto Lc8
            r1 = r1 | r21
            r6 = r50
            goto Ldb
        Lc8:
            r21 = r14 & r21
            r6 = r50
            if (r21 != 0) goto Ldb
            boolean r22 = r11.changedInstance(r6)
            if (r22 == 0) goto Ld7
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto Ld9
        Ld7:
            r22 = 524288(0x80000, float:7.34684E-40)
        Ld9:
            r1 = r1 | r22
        Ldb:
            r7 = r13 & 128(0x80, float:1.8E-43)
            r23 = 12582912(0xc00000, float:1.7632415E-38)
            if (r7 == 0) goto Le6
            r1 = r1 | r23
            r8 = r51
            goto Lf9
        Le6:
            r23 = r14 & r23
            r8 = r51
            if (r23 != 0) goto Lf9
            boolean r24 = r11.changedInstance(r8)
            if (r24 == 0) goto Lf5
            r24 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf5:
            r24 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r1 = r1 | r24
        Lf9:
            r24 = 100663296(0x6000000, float:2.4074124E-35)
            r24 = r14 & r24
            if (r24 != 0) goto L115
            r0 = r13 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L10e
            r0 = r52
            boolean r24 = r11.changed(r0)
            if (r24 == 0) goto L110
            r24 = 67108864(0x4000000, float:1.5046328E-36)
            goto L112
        L10e:
            r0 = r52
        L110:
            r24 = 33554432(0x2000000, float:9.403955E-38)
        L112:
            r1 = r1 | r24
            goto L117
        L115:
            r0 = r52
        L117:
            r24 = 805306368(0x30000000, float:4.656613E-10)
            r24 = r14 & r24
            if (r24 != 0) goto L133
            r0 = r13 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L12c
            r0 = r53
            boolean r24 = r11.changed(r0)
            if (r24 == 0) goto L12e
            r24 = 536870912(0x20000000, float:1.0842022E-19)
            goto L130
        L12c:
            r0 = r53
        L12e:
            r24 = 268435456(0x10000000, float:2.524355E-29)
        L130:
            r1 = r1 | r24
            goto L135
        L133:
            r0 = r53
        L135:
            r24 = r15 & 6
            if (r24 != 0) goto L14f
            r0 = r13 & 1024(0x400, float:1.435E-42)
            if (r0 != 0) goto L148
            r0 = r54
            boolean r24 = r11.changed(r0)
            if (r24 == 0) goto L14a
            r17 = 4
            goto L14c
        L148:
            r0 = r54
        L14a:
            r17 = 2
        L14c:
            r17 = r15 | r17
            goto L153
        L14f:
            r0 = r54
            r17 = r15
        L153:
            r24 = r15 & 48
            if (r24 != 0) goto L16d
            r0 = r13 & 2048(0x800, float:2.87E-42)
            if (r0 != 0) goto L166
            r0 = r55
            boolean r24 = r11.changed(r0)
            if (r24 == 0) goto L168
            r19 = 32
            goto L16a
        L166:
            r0 = r55
        L168:
            r19 = 16
        L16a:
            r17 = r17 | r19
            goto L16f
        L16d:
            r0 = r55
        L16f:
            r0 = r17
            r10 = r13 & 4096(0x1000, float:5.74E-42)
            if (r10 == 0) goto L178
            r0 = r0 | 384(0x180, float:5.38E-43)
            goto L18c
        L178:
            r2 = r15 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L18c
            r2 = r56
            boolean r17 = r11.changed(r2)
            if (r17 == 0) goto L187
            r22 = 256(0x100, float:3.59E-43)
            goto L189
        L187:
            r22 = 128(0x80, float:1.8E-43)
        L189:
            r0 = r0 | r22
            goto L18e
        L18c:
            r2 = r56
        L18e:
            r17 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r1 & r17
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r3) goto L1ba
            r2 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L1ba
            boolean r2 = r11.getSkipping()
            if (r2 != 0) goto L1a5
            goto L1ba
        L1a5:
            r11.skipToGroupEnd()
            r4 = r47
            r9 = r52
            r10 = r53
            r12 = r54
            r16 = r55
            r17 = r56
            r7 = r6
            r6 = r5
            r5 = r48
            goto L39a
        L1ba:
            r11.startDefaults()
            r2 = r14 & 1
            r33 = 0
            r3 = 6
            r17 = r10
            r10 = 1
            if (r2 == 0) goto L204
            boolean r2 = r11.getDefaultsInvalid()
            if (r2 == 0) goto L1ce
            goto L204
        L1ce:
            r11.skipToGroupEnd()
            r2 = r13 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L1d9
            r2 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r1 = r1 & r2
        L1d9:
            r2 = r13 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L1e1
            r2 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r1 = r1 & r2
        L1e1:
            r2 = r13 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L1e7
            r0 = r0 & (-15)
        L1e7:
            r2 = r13 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L1ed
            r0 = r0 & (-113(0xffffffffffffff8f, float:NaN))
        L1ed:
            r35 = r48
            r39 = r52
            r40 = r53
            r2 = r55
            r3 = r56
            r4 = r0
            r36 = r5
            r38 = r8
            r12 = r10
            r0 = r47
            r5 = r1
            r1 = r54
            goto L2bd
        L204:
            if (r4 == 0) goto L20d
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r34 = r2
            goto L20f
        L20d:
            r34 = r47
        L20f:
            if (r16 == 0) goto L214
            r35 = r10
            goto L216
        L214:
            r35 = r48
        L216:
            if (r18 == 0) goto L21b
            r36 = r33
            goto L21d
        L21b:
            r36 = r5
        L21d:
            if (r20 == 0) goto L222
            r37 = r33
            goto L224
        L222:
            r37 = r6
        L224:
            if (r7 == 0) goto L229
            r38 = r33
            goto L22b
        L229:
            r38 = r8
        L22b:
            r2 = r13 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L23c
            androidx.compose.material3.InputChipDefaults r2 = androidx.compose.material3.InputChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r11, r3)
            r4 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r1 = r1 & r4
            r39 = r2
            goto L23e
        L23c:
            r39 = r52
        L23e:
            r2 = r13 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L251
            androidx.compose.material3.InputChipDefaults r2 = androidx.compose.material3.InputChipDefaults.INSTANCE
            androidx.compose.material3.SelectableChipColors r2 = r2.inputChipColors(r11, r3)
            r4 = -1879048193(0xffffffff8fffffff, float:-2.5243547E-29)
            r1 = r1 & r4
            r41 = r1
            r40 = r2
            goto L255
        L251:
            r40 = r53
            r41 = r1
        L255:
            r1 = r13 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L279
            androidx.compose.material3.InputChipDefaults r1 = androidx.compose.material3.InputChipDefaults.INSTANCE
            r16 = 1572864(0x180000, float:2.204052E-39)
            r18 = 63
            r2 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r11
            r9 = r16
            r12 = r10
            r42 = r17
            r10 = r18
            androidx.compose.material3.SelectableChipElevation r1 = r1.m1846inputChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = r0 & (-15)
            goto L27e
        L279:
            r12 = r10
            r42 = r17
            r1 = r54
        L27e:
            r2 = r13 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L2ac
            androidx.compose.material3.InputChipDefaults r16 = androidx.compose.material3.InputChipDefaults.INSTANCE
            int r2 = r41 >> 12
            r2 = r2 & 14
            r3 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 | r3
            int r3 = r41 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r30 = r2 | r3
            r31 = 252(0xfc, float:3.53E-43)
            r19 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            r17 = r35
            r18 = r44
            r29 = r11
            androidx.compose.foundation.BorderStroke r2 = r16.m1844inputChipBorder_7El2pE(r17, r18, r19, r21, r23, r25, r27, r28, r29, r30, r31)
            r0 = r0 & (-113(0xffffffffffffff8f, float:NaN))
            goto L2ae
        L2ac:
            r2 = r55
        L2ae:
            if (r42 == 0) goto L2b4
            r4 = r0
            r3 = r33
            goto L2b7
        L2b4:
            r3 = r56
            r4 = r0
        L2b7:
            r0 = r34
            r6 = r37
            r5 = r41
        L2bd:
            r11.endDefaults()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L2ce
            java.lang.String r7 = "androidx.compose.material3.InputChip (Chip.kt:643)"
            r8 = 1658928131(0x62e13c03, float:2.0774209E21)
            androidx.compose.runtime.ComposerKt.traceEventStart(r8, r5, r4, r7)
        L2ce:
            r7 = 417920884(0x18e8f774, float:6.022046E-24)
            r11.startReplaceGroup(r7)
            java.lang.String r7 = "649@31531L5,651@31584L419"
            androidx.compose.runtime.ComposerKt.sourceInformation(r11, r7)
            if (r6 == 0) goto L301
            if (r35 == 0) goto L2e0
            r7 = 1065353216(0x3f800000, float:1.0)
            goto L2e3
        L2e0:
            r7 = 1052938076(0x3ec28f5c, float:0.38)
        L2e3:
            androidx.compose.material3.tokens.InputChipTokens r8 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r8 = r8.getAvatarShape()
            r9 = 6
            androidx.compose.ui.graphics.Shape r8 = androidx.compose.material3.ShapesKt.getValue(r8, r11, r9)
            androidx.compose.material3.ChipKt$InputChip$1 r10 = new androidx.compose.material3.ChipKt$InputChip$1
            r10.<init>(r7, r8, r6)
            r7 = 54
            r8 = 1154227507(0x44cc1d33, float:1632.9125)
            androidx.compose.runtime.internal.ComposableLambda r7 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r8, r12, r10, r11, r7)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            r23 = r7
            goto L304
        L301:
            r9 = 6
            r23 = r33
        L304:
            r11.endReplaceGroup()
            androidx.compose.material3.tokens.InputChipTokens r7 = androidx.compose.material3.tokens.InputChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r7 = r7.getLabelTextFont()
            androidx.compose.ui.text.TextStyle r21 = androidx.compose.material3.TypographyKt.getValue(r7, r11, r9)
            androidx.compose.material3.InputChipDefaults r7 = androidx.compose.material3.InputChipDefaults.INSTANCE
            float r29 = r7.m1842getHeightD9Ej5fM()
            r10 = 0
            if (r23 == 0) goto L31c
            r7 = r12
            goto L31d
        L31c:
            r7 = r10
        L31d:
            if (r36 == 0) goto L321
            r8 = r12
            goto L322
        L321:
            r8 = r10
        L322:
            if (r38 == 0) goto L325
            r10 = r12
        L325:
            androidx.compose.foundation.layout.PaddingValues r30 = inputChipPadding(r7, r8, r10)
            r7 = r5 & 14
            int r8 = r5 >> 6
            r8 = r8 & 112(0x70, float:1.57E-43)
            r7 = r7 | r8
            int r8 = r5 << 3
            r9 = r8 & 896(0x380, float:1.256E-42)
            r7 = r7 | r9
            int r9 = r5 >> 3
            r9 = r9 & 7168(0x1c00, float:1.0045E-41)
            r7 = r7 | r9
            int r9 = r5 << 6
            r10 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r10
            r7 = r7 | r9
            r9 = 3670016(0x380000, float:5.142788E-39)
            r9 = r9 & r8
            r7 = r7 | r9
            r9 = 234881024(0xe000000, float:1.5777218E-30)
            r9 = r9 & r8
            r7 = r7 | r9
            r9 = 1879048192(0x70000000, float:1.5845633E29)
            r8 = r8 & r9
            r33 = r7 | r8
            int r5 = r5 >> 27
            r5 = r5 & 14
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            int r7 = r4 << 3
            r8 = r7 & 112(0x70, float:1.57E-43)
            r5 = r5 | r8
            r7 = r7 & 896(0x380, float:1.256E-42)
            r5 = r5 | r7
            int r4 = r4 << 9
            r7 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r7
            r34 = r5 | r4
            r16 = r44
            r17 = r0
            r18 = r45
            r19 = r35
            r20 = r46
            r22 = r36
            r24 = r38
            r25 = r39
            r26 = r40
            r27 = r1
            r28 = r2
            r31 = r3
            r32 = r11
            m1555SelectableChipu0RnIRE(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L389
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L389:
            r4 = r0
            r12 = r1
            r16 = r2
            r17 = r3
            r7 = r6
            r5 = r35
            r6 = r36
            r8 = r38
            r9 = r39
            r10 = r40
        L39a:
            androidx.compose.runtime.ScopeUpdateScope r11 = r11.endRestartGroup()
            if (r11 == 0) goto L3c3
            androidx.compose.material3.ChipKt$InputChip$2 r18 = new androidx.compose.material3.ChipKt$InputChip$2
            r0 = r18
            r1 = r44
            r2 = r45
            r3 = r46
            r43 = r11
            r11 = r12
            r12 = r16
            r13 = r17
            r14 = r58
            r15 = r59
            r16 = r60
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = r18
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r43
            r1.updateScope(r0)
        L3c3:
            return
    }

    /* renamed from: SelectableChip-u0RnIRE  reason: not valid java name */
    private static final void m1555SelectableChipu0RnIRE(boolean r29, androidx.compose.ui.Modifier r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, boolean r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.ui.text.TextStyle r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.ui.graphics.Shape r38, androidx.compose.material3.SelectableChipColors r39, androidx.compose.material3.SelectableChipElevation r40, androidx.compose.foundation.BorderStroke r41, float r42, androidx.compose.foundation.layout.PaddingValues r43, androidx.compose.foundation.interaction.MutableInteractionSource r44, androidx.compose.runtime.Composer r45, int r46, int r47) {
            r14 = r29
            r12 = r30
            r11 = r32
            r15 = r39
            r13 = r40
            r10 = r44
            r9 = r46
            r8 = r47
            r0 = 402951308(0x18048c8c, float:1.7131558E-24)
            r1 = r45
            androidx.compose.runtime.Composer r7 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SelectableChip)P(13,10,11,4,6,7,8!1,15,14,2,3!1,9:c#ui.unit.Dp,12)2023@98879L525,2013@98468L936:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r9 & 6
            r3 = 2
            if (r1 != 0) goto L2e
            boolean r1 = r7.changed(r14)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = r3
        L2c:
            r1 = r1 | r9
            goto L2f
        L2e:
            r1 = r9
        L2f:
            r4 = r9 & 48
            r5 = 32
            if (r4 != 0) goto L40
            boolean r4 = r7.changed(r12)
            if (r4 == 0) goto L3d
            r4 = r5
            goto L3f
        L3d:
            r4 = 16
        L3f:
            r1 = r1 | r4
        L40:
            r4 = r9 & 384(0x180, float:5.38E-43)
            r16 = 256(0x100, float:3.59E-43)
            r17 = 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L58
            r4 = r31
            boolean r18 = r7.changedInstance(r4)
            if (r18 == 0) goto L53
            r18 = r16
            goto L55
        L53:
            r18 = r17
        L55:
            r1 = r1 | r18
            goto L5a
        L58:
            r4 = r31
        L5a:
            r2 = r9 & 3072(0xc00, float:4.305E-42)
            r18 = 2048(0x800, float:2.87E-42)
            r19 = 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L6e
            boolean r2 = r7.changed(r11)
            if (r2 == 0) goto L6b
            r2 = r18
            goto L6d
        L6b:
            r2 = r19
        L6d:
            r1 = r1 | r2
        L6e:
            r2 = r9 & 24576(0x6000, float:3.4438E-41)
            r20 = 16384(0x4000, float:2.2959E-41)
            r21 = 8192(0x2000, float:1.148E-41)
            if (r2 != 0) goto L86
            r2 = r33
            boolean r22 = r7.changedInstance(r2)
            if (r22 == 0) goto L81
            r22 = r20
            goto L83
        L81:
            r22 = r21
        L83:
            r1 = r1 | r22
            goto L88
        L86:
            r2 = r33
        L88:
            r22 = 196608(0x30000, float:2.75506E-40)
            r23 = r9 & r22
            r24 = 131072(0x20000, float:1.83671E-40)
            r25 = 65536(0x10000, float:9.1835E-41)
            r0 = r34
            if (r23 != 0) goto La1
            boolean r26 = r7.changed(r0)
            if (r26 == 0) goto L9d
            r26 = r24
            goto L9f
        L9d:
            r26 = r25
        L9f:
            r1 = r1 | r26
        La1:
            r26 = 1572864(0x180000, float:2.204052E-39)
            r26 = r9 & r26
            r6 = r35
            if (r26 != 0) goto Lb6
            boolean r27 = r7.changedInstance(r6)
            if (r27 == 0) goto Lb2
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Lb4
        Lb2:
            r27 = 524288(0x80000, float:7.34684E-40)
        Lb4:
            r1 = r1 | r27
        Lb6:
            r27 = 12582912(0xc00000, float:1.7632415E-38)
            r27 = r9 & r27
            r6 = r36
            if (r27 != 0) goto Lcb
            boolean r27 = r7.changedInstance(r6)
            if (r27 == 0) goto Lc7
            r27 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc9
        Lc7:
            r27 = 4194304(0x400000, float:5.877472E-39)
        Lc9:
            r1 = r1 | r27
        Lcb:
            r27 = 100663296(0x6000000, float:2.4074124E-35)
            r27 = r9 & r27
            r6 = r37
            if (r27 != 0) goto Le0
            boolean r27 = r7.changedInstance(r6)
            if (r27 == 0) goto Ldc
            r27 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lde
        Ldc:
            r27 = 33554432(0x2000000, float:9.403955E-38)
        Lde:
            r1 = r1 | r27
        Le0:
            r27 = 805306368(0x30000000, float:4.656613E-10)
            r27 = r9 & r27
            r9 = r38
            if (r27 != 0) goto Lf5
            boolean r27 = r7.changed(r9)
            if (r27 == 0) goto Lf1
            r27 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lf3
        Lf1:
            r27 = 268435456(0x10000000, float:2.524355E-29)
        Lf3:
            r1 = r1 | r27
        Lf5:
            r27 = r8 & 6
            if (r27 != 0) goto L102
            boolean r27 = r7.changed(r15)
            if (r27 == 0) goto L100
            r3 = 4
        L100:
            r3 = r3 | r8
            goto L103
        L102:
            r3 = r8
        L103:
            r27 = r8 & 48
            if (r27 != 0) goto L111
            boolean r27 = r7.changed(r13)
            if (r27 == 0) goto L10e
            goto L110
        L10e:
            r5 = 16
        L110:
            r3 = r3 | r5
        L111:
            r5 = r8 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L123
            r5 = r41
            boolean r26 = r7.changed(r5)
            if (r26 == 0) goto L11e
            goto L120
        L11e:
            r16 = r17
        L120:
            r3 = r3 | r16
            goto L125
        L123:
            r5 = r41
        L125:
            r0 = r8 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L137
            r0 = r42
            boolean r16 = r7.changed(r0)
            if (r16 == 0) goto L132
            goto L134
        L132:
            r18 = r19
        L134:
            r3 = r3 | r18
            goto L139
        L137:
            r0 = r42
        L139:
            r0 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r0 != 0) goto L14b
            r0 = r43
            boolean r16 = r7.changed(r0)
            if (r16 == 0) goto L146
            goto L148
        L146:
            r20 = r21
        L148:
            r3 = r3 | r20
            goto L14d
        L14b:
            r0 = r43
        L14d:
            r16 = r8 & r22
            if (r16 != 0) goto L15c
            boolean r16 = r7.changed(r10)
            if (r16 == 0) goto L158
            goto L15a
        L158:
            r24 = r25
        L15a:
            r3 = r3 | r24
        L15c:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r16
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L17d
            r0 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r3
            r2 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r2) goto L17d
            boolean r0 = r7.getSkipping()
            if (r0 != 0) goto L176
            goto L17d
        L176:
            r7.skipToGroupEnd()
            r18 = r7
            goto L271
        L17d:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L18b
            java.lang.String r0 = "androidx.compose.material3.SelectableChip (Chip.kt:2009)"
            r2 = 402951308(0x18048c8c, float:1.7131558E-24)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r1, r3, r0)
        L18b:
            r0 = 2072749057(0x7b8ba401, float:1.4501113E36)
            r7.startReplaceGroup(r0)
            java.lang.String r0 = "2011@98346L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r0)
            if (r10 != 0) goto L1bb
            r0 = 2072749708(0x7b8ba68c, float:1.4502145E36)
            java.lang.String r2 = "CC(remember):Chip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r0, r2)
            java.lang.Object r0 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L1b3
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r7.updateRememberedValue(r0)
        L1b3:
            androidx.compose.foundation.interaction.MutableInteractionSource r0 = (androidx.compose.foundation.interaction.MutableInteractionSource) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r7)
            r18 = r0
            goto L1bd
        L1bb:
            r18 = r10
        L1bd:
            r7.endReplaceGroup()
            androidx.compose.material3.ChipKt$SelectableChip$1 r0 = androidx.compose.material3.ChipKt$SelectableChip$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r2 = 0
            r10 = 1
            r4 = 0
            androidx.compose.ui.Modifier r19 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r12, r2, r0, r10, r4)
            long r20 = r15.m2139containerColorWaAFU9c$material3_release(r11, r14)
            r0 = 2072762384(0x7b8bd810, float:1.452223E36)
            r7.startReplaceGroup(r0)
            java.lang.String r0 = "2020@98742L43"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r0)
            if (r13 != 0) goto L1dd
            goto L1ee
        L1dd:
            r0 = r18
            androidx.compose.foundation.interaction.InteractionSource r0 = (androidx.compose.foundation.interaction.InteractionSource) r0
            int r4 = r1 >> 9
            r4 = r4 & 14
            int r10 = r3 << 3
            r10 = r10 & 896(0x380, float:1.256E-42)
            r4 = r4 | r10
            androidx.compose.runtime.State r4 = r13.shadowElevation$material3_release(r11, r0, r7, r4)
        L1ee:
            r7.endReplaceGroup()
            if (r4 == 0) goto L1fe
            java.lang.Object r0 = r4.getValue()
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6313unboximpl()
            goto L203
        L1fe:
            float r0 = (float) r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
        L203:
            r22 = r0
            androidx.compose.material3.ChipKt$SelectableChip$2 r10 = new androidx.compose.material3.ChipKt$SelectableChip$2
            r0 = r10
            r4 = r1
            r1 = r39
            r2 = r32
            r16 = r3
            r3 = r29
            r11 = r4
            r4 = r33
            r5 = r34
            r6 = r35
            r14 = r7
            r7 = r36
            r8 = r37
            r9 = r42
            r12 = r10
            r13 = 1
            r10 = r43
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = 54
            r1 = -577614814(0xffffffffdd924c22, float:-1.3177298E18)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r13, r12, r14, r0)
            r13 = r0
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r0 = r11 & 14
            int r1 = r11 >> 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r1 = r11 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            int r1 = r11 >> 15
            r2 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r2
            r0 = r0 | r1
            int r1 = r16 << 21
            r2 = 1879048192(0x70000000, float:1.5845633E29)
            r1 = r1 & r2
            r0 = r0 | r1
            r15 = r0
            r16 = 48
            r17 = 192(0xc0, float:2.69E-43)
            r7 = 0
            r9 = 0
            r0 = r29
            r1 = r31
            r2 = r19
            r3 = r32
            r4 = r38
            r5 = r20
            r10 = r22
            r11 = r41
            r12 = r18
            r18 = r14
            androidx.compose.material3.SurfaceKt.m2224Surfaced85dljk(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L271
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L271:
            androidx.compose.runtime.ScopeUpdateScope r15 = r18.endRestartGroup()
            if (r15 == 0) goto L2ad
            androidx.compose.material3.ChipKt$SelectableChip$3 r19 = new androidx.compose.material3.ChipKt$SelectableChip$3
            r0 = r19
            r1 = r29
            r2 = r30
            r3 = r31
            r4 = r32
            r5 = r33
            r6 = r34
            r7 = r35
            r8 = r36
            r9 = r37
            r10 = r38
            r11 = r39
            r12 = r40
            r13 = r41
            r14 = r42
            r28 = r15
            r15 = r43
            r16 = r44
            r17 = r46
            r18 = r47
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = r19
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r28
            r1.updateScope(r0)
        L2ad:
            return
    }

    public static final void SuggestionChip(kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.ui.Modifier r34, boolean r35, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r36, androidx.compose.ui.graphics.Shape r37, androidx.compose.material3.ChipColors r38, androidx.compose.material3.ChipElevation r39, androidx.compose.foundation.BorderStroke r40, androidx.compose.foundation.interaction.MutableInteractionSource r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r11 = r43
            r12 = r44
            r0 = -1700130831(0xffffffff9aaa0ff1, float:-7.0336107E-23)
            r1 = r42
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SuggestionChip)P(8,6,7,3,4,9,1,2)740@35497L5,741@35552L22,742@35631L25,743@35709L29,751@35977L5,746@35805L538:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1b
            r1 = r11 | 6
            r14 = r32
            goto L2d
        L1b:
            r1 = r11 & 6
            r14 = r32
            if (r1 != 0) goto L2c
            boolean r1 = r15.changedInstance(r14)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r11
            goto L2d
        L2c:
            r1 = r11
        L2d:
            r2 = r12 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            r13 = r33
            goto L48
        L36:
            r2 = r11 & 48
            r13 = r33
            if (r2 != 0) goto L48
            boolean r2 = r15.changedInstance(r13)
            if (r2 == 0) goto L45
            r2 = 32
            goto L47
        L45:
            r2 = 16
        L47:
            r1 = r1 | r2
        L48:
            r2 = r12 & 4
            if (r2 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L62
            r3 = r34
            boolean r4 = r15.changed(r3)
            if (r4 == 0) goto L5e
            r4 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r4 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r4
            goto L64
        L62:
            r3 = r34
        L64:
            r4 = r12 & 8
            if (r4 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7e
            r5 = r35
            boolean r6 = r15.changed(r5)
            if (r6 == 0) goto L7a
            r6 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r6 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r6
            goto L80
        L7e:
            r5 = r35
        L80:
            r6 = r12 & 16
            if (r6 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L9a
            r7 = r36
            boolean r8 = r15.changedInstance(r7)
            if (r8 == 0) goto L96
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r8 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r8
            goto L9c
        L9a:
            r7 = r36
        L9c:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r11
            if (r8 != 0) goto Lb6
            r8 = r12 & 32
            if (r8 != 0) goto Lb0
            r8 = r37
            boolean r9 = r15.changed(r8)
            if (r9 == 0) goto Lb2
            r9 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb0:
            r8 = r37
        Lb2:
            r9 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r1 = r1 | r9
            goto Lb8
        Lb6:
            r8 = r37
        Lb8:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r11
            if (r9 != 0) goto Ld2
            r9 = r12 & 64
            if (r9 != 0) goto Lcc
            r9 = r38
            boolean r10 = r15.changed(r9)
            if (r10 == 0) goto Lce
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lcc:
            r9 = r38
        Lce:
            r10 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r1 = r1 | r10
            goto Ld4
        Ld2:
            r9 = r38
        Ld4:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r11 & r16
            if (r10 != 0) goto Lf0
            r10 = r12 & 128(0x80, float:1.8E-43)
            if (r10 != 0) goto Le9
            r10 = r39
            boolean r17 = r15.changed(r10)
            if (r17 == 0) goto Leb
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Le9:
            r10 = r39
        Leb:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r1 = r1 | r17
            goto Lf2
        Lf0:
            r10 = r39
        Lf2:
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            r17 = r11 & r17
            if (r17 != 0) goto L10e
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L107
            r0 = r40
            boolean r18 = r15.changed(r0)
            if (r18 == 0) goto L109
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10b
        L107:
            r0 = r40
        L109:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10b:
            r1 = r1 | r18
            goto L110
        L10e:
            r0 = r40
        L110:
            r10 = r12 & 512(0x200, float:7.17E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r10 == 0) goto L119
            r1 = r1 | r18
            goto L12f
        L119:
            r18 = r11 & r18
            if (r18 != 0) goto L12f
            r18 = r10
            r10 = r41
            boolean r19 = r15.changed(r10)
            if (r19 == 0) goto L12a
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12c
        L12a:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L12c:
            r1 = r1 | r19
            goto L133
        L12f:
            r18 = r10
            r10 = r41
        L133:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r19
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r3) goto L154
            boolean r0 = r15.getSkipping()
            if (r0 != 0) goto L144
            goto L154
        L144:
            r15.skipToGroupEnd()
            r3 = r34
            r4 = r5
            r5 = r7
            r6 = r8
            r7 = r9
            r0 = r15
            r8 = r39
            r9 = r40
            goto L2bf
        L154:
            r15.startDefaults()
            r0 = r11 & 1
            r19 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r20 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = -3670017(0xffffffffffc7ffff, float:NaN)
            r21 = -458753(0xfffffffffff8ffff, float:NaN)
            r10 = 6
            if (r0 == 0) goto L195
            boolean r0 = r15.getDefaultsInvalid()
            if (r0 == 0) goto L16f
            goto L195
        L16f:
            r15.skipToGroupEnd()
            r0 = r12 & 32
            if (r0 == 0) goto L178
            r1 = r1 & r21
        L178:
            r0 = r12 & 64
            if (r0 == 0) goto L17d
            r1 = r1 & r3
        L17d:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L183
            r1 = r1 & r20
        L183:
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L189
            r1 = r1 & r19
        L189:
            r2 = r39
            r3 = r40
            r4 = r41
            r6 = r1
            r0 = r10
        L191:
            r1 = r34
            goto L236
        L195:
            if (r2 == 0) goto L19c
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L19e
        L19c:
            r0 = r34
        L19e:
            if (r4 == 0) goto L1a4
            r2 = 1
            r22 = r2
            goto L1a6
        L1a4:
            r22 = r5
        L1a6:
            r23 = 0
            if (r6 == 0) goto L1ad
            r24 = r23
            goto L1af
        L1ad:
            r24 = r7
        L1af:
            r2 = r12 & 32
            if (r2 == 0) goto L1be
            androidx.compose.material3.SuggestionChipDefaults r2 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r15, r10)
            r1 = r1 & r21
            r21 = r2
            goto L1c0
        L1be:
            r21 = r8
        L1c0:
            r2 = r12 & 64
            if (r2 == 0) goto L1d0
            androidx.compose.material3.SuggestionChipDefaults r2 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.material3.ChipColors r2 = r2.suggestionChipColors(r15, r10)
            r1 = r1 & r3
            r26 = r1
            r25 = r2
            goto L1d4
        L1d0:
            r26 = r1
            r25 = r9
        L1d4:
            r1 = r12 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1f3
            androidx.compose.material3.SuggestionChipDefaults r1 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            r9 = 1572864(0x180000, float:2.204052E-39)
            r27 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r15
            r34 = r0
            r0 = r10
            r10 = r27
            androidx.compose.material3.ChipElevation r1 = r1.m2222suggestionChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r26 = r26 & r20
            r20 = r1
            goto L1f8
        L1f3:
            r34 = r0
            r0 = r10
            r20 = r39
        L1f8:
            r1 = r12 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L217
            androidx.compose.material3.SuggestionChipDefaults r1 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            int r2 = r26 >> 9
            r2 = r2 & 14
            r9 = r2 | 24576(0x6000, float:3.4438E-41)
            r10 = 14
            r3 = 0
            r5 = 0
            r7 = 0
            r2 = r22
            r8 = r15
            androidx.compose.foundation.BorderStroke r1 = r1.m2220suggestionChipBorderh1eTWw(r2, r3, r5, r7, r8, r9, r10)
            r2 = r26 & r19
            r26 = r2
            goto L219
        L217:
            r1 = r40
        L219:
            if (r18 == 0) goto L225
            r3 = r1
            r2 = r20
            r8 = r21
            r5 = r22
            r4 = r23
            goto L22e
        L225:
            r4 = r41
            r3 = r1
            r2 = r20
            r8 = r21
            r5 = r22
        L22e:
            r7 = r24
            r9 = r25
            r6 = r26
            goto L191
        L236:
            r15.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L248
            r10 = -1
            java.lang.String r0 = "androidx.compose.material3.SuggestionChip (Chip.kt:746)"
            r11 = -1700130831(0xffffffff9aaa0ff1, float:-7.0336107E-23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r6, r10, r0)
        L248:
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getLabelTextFont()
            r10 = 6
            androidx.compose.ui.text.TextStyle r17 = androidx.compose.material3.TypographyKt.getValue(r0, r15, r10)
            long r18 = r9.m1544labelColorvNxB06k$material3_release(r5)
            androidx.compose.material3.SuggestionChipDefaults r0 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            float r26 = r0.m2217getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r27 = androidx.compose.material3.ChipKt.SuggestionChipPadding
            int r0 = r6 >> 6
            r0 = r0 & 14
            r0 = r0 | r16
            int r10 = r6 << 3
            r10 = r10 & 112(0x70, float:1.57E-43)
            r0 = r0 | r10
            int r10 = r6 >> 3
            r10 = r10 & 896(0x380, float:1.256E-42)
            r0 = r0 | r10
            int r10 = r6 << 6
            r11 = r10 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r10 = r10 & r11
            r0 = r0 | r10
            int r10 = r6 << 9
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r11 = r11 & r10
            r0 = r0 | r11
            r11 = 1879048192(0x70000000, float:1.5845633E29)
            r10 = r10 & r11
            r30 = r0 | r10
            int r0 = r6 >> 21
            r10 = r0 & 14
            r10 = r10 | 3456(0xd80, float:4.843E-42)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r10
            int r6 = r6 >> 15
            r10 = 57344(0xe000, float:8.0356E-41)
            r6 = r6 & r10
            r31 = r0 | r6
            r21 = 0
            r13 = r1
            r14 = r32
            r0 = r15
            r15 = r5
            r16 = r33
            r20 = r7
            r22 = r8
            r23 = r9
            r24 = r2
            r25 = r3
            r28 = r4
            r29 = r0
            m1553ChipnkUnTEs(r13, r14, r15, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L2b7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2b7:
            r10 = r4
            r4 = r5
            r5 = r7
            r6 = r8
            r7 = r9
            r8 = r2
            r9 = r3
            r3 = r1
        L2bf:
            androidx.compose.runtime.ScopeUpdateScope r13 = r0.endRestartGroup()
            if (r13 == 0) goto L2d8
            androidx.compose.material3.ChipKt$SuggestionChip$1 r14 = new androidx.compose.material3.ChipKt$SuggestionChip$1
            r0 = r14
            r1 = r32
            r2 = r33
            r11 = r43
            r12 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L2d8:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use version with SuggestionChip that take a BorderStroke instead", replaceWith = @kotlin.ReplaceWith(expression = "SuggestionChip(onClick, label, modifier, enabled, icon, shape, colors, elevation, border, interactionSource", imports = {}))
    public static final /* synthetic */ void SuggestionChip(kotlin.jvm.functions.Function0 r32, kotlin.jvm.functions.Function2 r33, androidx.compose.ui.Modifier r34, boolean r35, kotlin.jvm.functions.Function2 r36, androidx.compose.ui.graphics.Shape r37, androidx.compose.material3.ChipColors r38, androidx.compose.material3.ChipElevation r39, androidx.compose.material3.ChipBorder r40, androidx.compose.foundation.interaction.MutableInteractionSource r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r11 = r43
            r12 = r44
            r0 = 170629701(0xa2b9a45, float:8.2623654E-33)
            r1 = r42
            androidx.compose.runtime.Composer r15 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SuggestionChip)P(8,6,7,3,4,9,1,2)824@39441L5,825@39496L22,826@39575L25,827@39651L22,828@39725L39,835@39946L5,830@39774L568:Chip.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1b
            r1 = r11 | 6
            r14 = r32
            goto L2d
        L1b:
            r1 = r11 & 6
            r14 = r32
            if (r1 != 0) goto L2c
            boolean r1 = r15.changedInstance(r14)
            if (r1 == 0) goto L29
            r1 = 4
            goto L2a
        L29:
            r1 = 2
        L2a:
            r1 = r1 | r11
            goto L2d
        L2c:
            r1 = r11
        L2d:
            r2 = r12 & 2
            if (r2 == 0) goto L36
            r1 = r1 | 48
            r13 = r33
            goto L48
        L36:
            r2 = r11 & 48
            r13 = r33
            if (r2 != 0) goto L48
            boolean r2 = r15.changedInstance(r13)
            if (r2 == 0) goto L45
            r2 = 32
            goto L47
        L45:
            r2 = 16
        L47:
            r1 = r1 | r2
        L48:
            r2 = r12 & 4
            if (r2 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            goto L62
        L4f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L62
            r3 = r34
            boolean r4 = r15.changed(r3)
            if (r4 == 0) goto L5e
            r4 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r4 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r4
            goto L64
        L62:
            r3 = r34
        L64:
            r4 = r12 & 8
            if (r4 == 0) goto L6b
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7e
            r5 = r35
            boolean r6 = r15.changed(r5)
            if (r6 == 0) goto L7a
            r6 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r6 = 1024(0x400, float:1.435E-42)
        L7c:
            r1 = r1 | r6
            goto L80
        L7e:
            r5 = r35
        L80:
            r6 = r12 & 16
            if (r6 == 0) goto L87
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r7 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L9a
            r7 = r36
            boolean r8 = r15.changedInstance(r7)
            if (r8 == 0) goto L96
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r8 = 8192(0x2000, float:1.148E-41)
        L98:
            r1 = r1 | r8
            goto L9c
        L9a:
            r7 = r36
        L9c:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r11
            if (r8 != 0) goto Lb6
            r8 = r12 & 32
            if (r8 != 0) goto Lb0
            r8 = r37
            boolean r9 = r15.changed(r8)
            if (r9 == 0) goto Lb2
            r9 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb0:
            r8 = r37
        Lb2:
            r9 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r1 = r1 | r9
            goto Lb8
        Lb6:
            r8 = r37
        Lb8:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r11
            if (r9 != 0) goto Ld2
            r9 = r12 & 64
            if (r9 != 0) goto Lcc
            r9 = r38
            boolean r10 = r15.changed(r9)
            if (r10 == 0) goto Lce
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lcc:
            r9 = r38
        Lce:
            r10 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r1 = r1 | r10
            goto Ld4
        Ld2:
            r9 = r38
        Ld4:
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r11 & r16
            if (r10 != 0) goto Lf0
            r10 = r12 & 128(0x80, float:1.8E-43)
            if (r10 != 0) goto Le9
            r10 = r39
            boolean r17 = r15.changed(r10)
            if (r17 == 0) goto Leb
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Le9:
            r10 = r39
        Leb:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r1 = r1 | r17
            goto Lf2
        Lf0:
            r10 = r39
        Lf2:
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            r17 = r11 & r17
            if (r17 != 0) goto L10e
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 != 0) goto L107
            r0 = r40
            boolean r18 = r15.changed(r0)
            if (r18 == 0) goto L109
            r18 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10b
        L107:
            r0 = r40
        L109:
            r18 = 33554432(0x2000000, float:9.403955E-38)
        L10b:
            r1 = r1 | r18
            goto L110
        L10e:
            r0 = r40
        L110:
            r10 = r12 & 512(0x200, float:7.17E-43)
            r18 = 805306368(0x30000000, float:4.656613E-10)
            if (r10 == 0) goto L119
            r1 = r1 | r18
            goto L12f
        L119:
            r18 = r11 & r18
            if (r18 != 0) goto L12f
            r18 = r10
            r10 = r41
            boolean r19 = r15.changed(r10)
            if (r19 == 0) goto L12a
            r19 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12c
        L12a:
            r19 = 268435456(0x10000000, float:2.524355E-29)
        L12c:
            r1 = r1 | r19
            goto L133
        L12f:
            r18 = r10
            r10 = r41
        L133:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r19
            r3 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r3) goto L154
            boolean r0 = r15.getSkipping()
            if (r0 != 0) goto L144
            goto L154
        L144:
            r15.skipToGroupEnd()
            r3 = r34
            r4 = r5
            r5 = r7
            r6 = r8
            r7 = r9
            r0 = r15
            r8 = r39
            r9 = r40
            goto L300
        L154:
            r15.startDefaults()
            r0 = r11 & 1
            r19 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r20 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = -3670017(0xffffffffffc7ffff, float:NaN)
            r21 = -458753(0xfffffffffff8ffff, float:NaN)
            r22 = 0
            r10 = 6
            if (r0 == 0) goto L197
            boolean r0 = r15.getDefaultsInvalid()
            if (r0 == 0) goto L171
            goto L197
        L171:
            r15.skipToGroupEnd()
            r0 = r12 & 32
            if (r0 == 0) goto L17a
            r1 = r1 & r21
        L17a:
            r0 = r12 & 64
            if (r0 == 0) goto L17f
            r1 = r1 & r3
        L17f:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L185
            r1 = r1 & r20
        L185:
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L18b
            r1 = r1 & r19
        L18b:
            r2 = r40
            r3 = r41
            r4 = r1
            r0 = r10
            r1 = r34
            r10 = r39
            goto L24f
        L197:
            if (r2 == 0) goto L19e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1a0
        L19e:
            r0 = r34
        L1a0:
            if (r4 == 0) goto L1a6
            r2 = 1
            r23 = r2
            goto L1a8
        L1a6:
            r23 = r5
        L1a8:
            if (r6 == 0) goto L1ad
            r24 = r22
            goto L1af
        L1ad:
            r24 = r7
        L1af:
            r2 = r12 & 32
            if (r2 == 0) goto L1be
            androidx.compose.material3.SuggestionChipDefaults r2 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getShape(r15, r10)
            r1 = r1 & r21
            r21 = r2
            goto L1c0
        L1be:
            r21 = r8
        L1c0:
            r2 = r12 & 64
            if (r2 == 0) goto L1d0
            androidx.compose.material3.SuggestionChipDefaults r2 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            androidx.compose.material3.ChipColors r2 = r2.suggestionChipColors(r15, r10)
            r1 = r1 & r3
            r26 = r1
            r25 = r2
            goto L1d4
        L1d0:
            r26 = r1
            r25 = r9
        L1d4:
            r1 = r12 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L1f2
            androidx.compose.material3.SuggestionChipDefaults r1 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            r9 = 1572864(0x180000, float:2.204052E-39)
            r27 = 63
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = r15
            r34 = r0
            r0 = r10
            r10 = r27
            androidx.compose.material3.ChipElevation r1 = r1.m2222suggestionChipElevationaqJV_2Y(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r26 = r26 & r20
            r10 = r1
            goto L1f7
        L1f2:
            r34 = r0
            r0 = r10
            r10 = r39
        L1f7:
            r1 = r12 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L20f
            androidx.compose.material3.SuggestionChipDefaults r1 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            r8 = 3072(0xc00, float:4.305E-42)
            r9 = 7
            r2 = 0
            r4 = 0
            r6 = 0
            r7 = r15
            androidx.compose.material3.ChipBorder r1 = r1.m2219suggestionChipBorderd_3_b6Q(r2, r4, r6, r7, r8, r9)
            r2 = r26 & r19
            r26 = r2
            goto L211
        L20f:
            r1 = r40
        L211:
            if (r18 == 0) goto L240
            r2 = 1248029210(0x4a636a1a, float:3725958.5)
            java.lang.String r3 = "CC(remember):Chip.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r2, r3)
            java.lang.Object r2 = r15.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r2 != r3) goto L22e
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r15.updateRememberedValue(r2)
        L22e:
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = (androidx.compose.foundation.interaction.MutableInteractionSource) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r3 = r2
            r8 = r21
            r5 = r23
            r7 = r24
            r9 = r25
            r4 = r26
            r2 = r1
            goto L24d
        L240:
            r3 = r41
            r2 = r1
            r8 = r21
            r5 = r23
            r7 = r24
            r9 = r25
            r4 = r26
        L24d:
            r1 = r34
        L24f:
            r15.endDefaults()
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L261
            r6 = -1
            java.lang.String r0 = "androidx.compose.material3.SuggestionChip (Chip.kt:830)"
            r11 = 170629701(0xa2b9a45, float:8.2623654E-33)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r4, r6, r0)
        L261:
            androidx.compose.material3.tokens.SuggestionChipTokens r0 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getLabelTextFont()
            r6 = 6
            androidx.compose.ui.text.TextStyle r17 = androidx.compose.material3.TypographyKt.getValue(r0, r15, r6)
            long r18 = r9.m1544labelColorvNxB06k$material3_release(r5)
            r0 = 1248043208(0x4a63a0c8, float:3729458.0)
            r15.startReplaceGroup(r0)
            java.lang.String r0 = "842@40163L21"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r0)
            if (r2 != 0) goto L280
            r0 = r22
            goto L28d
        L280:
            int r0 = r4 >> 9
            r0 = r0 & 14
            int r6 = r4 >> 21
            r6 = r6 & 112(0x70, float:1.57E-43)
            r0 = r0 | r6
            androidx.compose.runtime.State r0 = r2.borderStroke$material3_release(r5, r15, r0)
        L28d:
            r15.endReplaceGroup()
            if (r0 == 0) goto L29b
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.BorderStroke r0 = (androidx.compose.foundation.BorderStroke) r0
            r25 = r0
            goto L29d
        L29b:
            r25 = r22
        L29d:
            androidx.compose.material3.SuggestionChipDefaults r0 = androidx.compose.material3.SuggestionChipDefaults.INSTANCE
            float r26 = r0.m2217getHeightD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r27 = androidx.compose.material3.ChipKt.SuggestionChipPadding
            int r0 = r4 >> 6
            r0 = r0 & 14
            r0 = r0 | r16
            int r6 = r4 << 3
            r6 = r6 & 112(0x70, float:1.57E-43)
            r0 = r0 | r6
            int r6 = r4 >> 3
            r6 = r6 & 896(0x380, float:1.256E-42)
            r0 = r0 | r6
            int r6 = r4 << 6
            r11 = r6 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r6 = r6 & r11
            r0 = r0 | r6
            int r6 = r4 << 9
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r11 = r11 & r6
            r0 = r0 | r11
            r11 = 1879048192(0x70000000, float:1.5845633E29)
            r6 = r6 & r11
            r30 = r0 | r6
            int r0 = r4 >> 21
            r0 = r0 & 14
            r0 = r0 | 3456(0xd80, float:4.843E-42)
            int r4 = r4 >> 15
            r6 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r6
            r31 = r0 | r4
            r21 = 0
            r13 = r1
            r14 = r32
            r0 = r15
            r15 = r5
            r16 = r33
            r20 = r7
            r22 = r8
            r23 = r9
            r24 = r10
            r28 = r3
            r29 = r0
            m1553ChipnkUnTEs(r13, r14, r15, r16, r17, r18, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L2f8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2f8:
            r4 = r5
            r5 = r7
            r6 = r8
            r7 = r9
            r8 = r10
            r9 = r2
            r10 = r3
            r3 = r1
        L300:
            androidx.compose.runtime.ScopeUpdateScope r13 = r0.endRestartGroup()
            if (r13 == 0) goto L319
            androidx.compose.material3.ChipKt$SuggestionChip$3 r14 = new androidx.compose.material3.ChipKt$SuggestionChip$3
            r0 = r14
            r1 = r32
            r2 = r33
            r11 = r43
            r12 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L319:
            return
    }

    /* renamed from: access$Chip-nkUnTEs  reason: not valid java name */
    public static final /* synthetic */ void m1556access$ChipnkUnTEs(androidx.compose.ui.Modifier r0, kotlin.jvm.functions.Function0 r1, boolean r2, kotlin.jvm.functions.Function2 r3, androidx.compose.ui.text.TextStyle r4, long r5, kotlin.jvm.functions.Function2 r7, kotlin.jvm.functions.Function2 r8, androidx.compose.ui.graphics.Shape r9, androidx.compose.material3.ChipColors r10, androidx.compose.material3.ChipElevation r11, androidx.compose.foundation.BorderStroke r12, float r13, androidx.compose.foundation.layout.PaddingValues r14, androidx.compose.foundation.interaction.MutableInteractionSource r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            m1553ChipnkUnTEs(r0, r1, r2, r3, r4, r5, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    /* renamed from: access$ChipContent-fe0OD_I  reason: not valid java name */
    public static final /* synthetic */ void m1557access$ChipContentfe0OD_I(kotlin.jvm.functions.Function2 r0, androidx.compose.ui.text.TextStyle r1, long r2, kotlin.jvm.functions.Function2 r4, kotlin.jvm.functions.Function2 r5, kotlin.jvm.functions.Function2 r6, long r7, long r9, float r11, androidx.compose.foundation.layout.PaddingValues r12, androidx.compose.runtime.Composer r13, int r14) {
            m1554ChipContentfe0OD_I(r0, r1, r2, r4, r5, r6, r7, r9, r11, r12, r13, r14)
            return
    }

    /* renamed from: access$SelectableChip-u0RnIRE  reason: not valid java name */
    public static final /* synthetic */ void m1558access$SelectableChipu0RnIRE(boolean r0, androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function0 r2, boolean r3, kotlin.jvm.functions.Function2 r4, androidx.compose.ui.text.TextStyle r5, kotlin.jvm.functions.Function2 r6, kotlin.jvm.functions.Function2 r7, kotlin.jvm.functions.Function2 r8, androidx.compose.ui.graphics.Shape r9, androidx.compose.material3.SelectableChipColors r10, androidx.compose.material3.SelectableChipElevation r11, androidx.compose.foundation.BorderStroke r12, float r13, androidx.compose.foundation.layout.PaddingValues r14, androidx.compose.foundation.interaction.MutableInteractionSource r15, androidx.compose.runtime.Composer r16, int r17, int r18) {
            m1555SelectableChipu0RnIRE(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    public static final /* synthetic */ float access$getHorizontalElementsPadding$p() {
            float r0 = androidx.compose.material3.ChipKt.HorizontalElementsPadding
            return r0
    }

    public static final androidx.compose.material3.ChipColors getDefaultSuggestionChipColors(androidx.compose.material3.ColorScheme r24) {
            r0 = r24
            androidx.compose.material3.ChipColors r1 = r24.getDefaultSuggestionChipColorsCached$material3_release()
            if (r1 != 0) goto L79
            androidx.compose.material3.ChipColors r1 = new androidx.compose.material3.ChipColors
            r2 = r1
            androidx.compose.ui.graphics.Color$Companion r3 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r3.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.SuggestionChipTokens r5 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getLabelTextColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r5)
            androidx.compose.material3.tokens.SuggestionChipTokens r7 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r7 = r7.getLeadingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r7)
            androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.Companion
            long r9 = r9.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r11 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r11.m3875getTransparent0d7_KjU()
            androidx.compose.material3.tokens.SuggestionChipTokens r13 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r13 = r13.getDisabledLabelTextColor()
            long r14 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r13)
            androidx.compose.material3.tokens.SuggestionChipTokens r13 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r16 = r13.getDisabledLabelTextOpacity()
            r20 = 14
            r21 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            long r13 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r14, r16, r17, r18, r19, r20, r21)
            androidx.compose.material3.tokens.SuggestionChipTokens r15 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r15 = r15.getDisabledLeadingIconColor()
            long r16 = androidx.compose.material3.ColorSchemeKt.fromToken(r0, r15)
            androidx.compose.material3.tokens.SuggestionChipTokens r15 = androidx.compose.material3.tokens.SuggestionChipTokens.INSTANCE
            float r18 = r15.getDisabledLeadingIconOpacity()
            r22 = 14
            r23 = 0
            r20 = 0
            r21 = 0
            long r15 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.ui.graphics.Color$Companion r17 = androidx.compose.ui.graphics.Color.Companion
            long r17 = r17.m3876getUnspecified0d7_KjU()
            r19 = 0
            r2.<init>(r3, r5, r7, r9, r11, r13, r15, r17, r19)
            r0.setDefaultSuggestionChipColorsCached$material3_release(r1)
        L79:
            return r1
    }

    private static final androidx.compose.foundation.layout.PaddingValues inputChipPadding(boolean r8, boolean r9, boolean r10) {
            r0 = 8
            r1 = 4
            if (r8 != 0) goto La
            if (r9 != 0) goto L8
            goto La
        L8:
            float r8 = (float) r0
            goto Lb
        La:
            float r8 = (float) r1
        Lb:
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            r2 = r8
            if (r10 == 0) goto L14
            float r8 = (float) r0
            goto L15
        L14:
            float r8 = (float) r1
        L15:
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            r4 = r8
            r6 = 10
            r7 = 0
            r3 = 0
            r5 = 0
            androidx.compose.foundation.layout.PaddingValues r8 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r2, r3, r4, r5, r6, r7)
            return r8
    }

    static /* synthetic */ androidx.compose.foundation.layout.PaddingValues inputChipPadding$default(boolean r1, boolean r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r1 = r0
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lb
            r2 = r0
        Lb:
            r4 = r4 & 4
            if (r4 == 0) goto L10
            r3 = r0
        L10:
            androidx.compose.foundation.layout.PaddingValues r1 = inputChipPadding(r1, r2, r3)
            return r1
    }
}
