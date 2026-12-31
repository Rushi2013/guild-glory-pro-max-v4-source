package androidx.compose.material3;
/* compiled from: DatePicker.kt */
@kotlin.Metadata(d1 = {"\u0000Ì\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0084\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00032\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001ak\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010'\u001a\u00020(2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010+\u001a\u008d\u0001\u0010,\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020.2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0014012!\u00105\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0014012\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010'\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010=\u001aZ\u0010>\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u00032\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001aT\u0010E\u001a\u00020&2\n\u0010F\u001a\u00060Gj\u0002`H2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010.2\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010K\u001a\u00020L2\b\b\u0002\u0010;\u001a\u00020<H\u0007ø\u0001\u0000¢\u0006\u0004\bM\u0010N\u001an\u0010O\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010P\u001a\u00020*2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010R\u001a\u00020*2\u0006\u0010S\u001a\u00020*2\u0006\u0010T\u001a\u00020*2\u0006\u0010U\u001a\u00020*2\u0006\u0010V\u001a\u00020W2\u0006\u0010\u001c\u001a\u00020\u001d2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0002\u0010X\u001a6\u0010Y\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010Z\u001a\u00020L2\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\u001401H\u0001ø\u0001\u0000¢\u0006\u0004\b\\\u0010]\u001a\u008d\u0001\u0010^\u001a\u00020\u00142\u0006\u0010_\u001a\u00020`2\b\u0010-\u001a\u0004\u0018\u00010.2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0014012!\u00105\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0014012\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010'\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010a\u001av\u0010b\u001a\u00020\u00142\u0006\u0010c\u001a\u00020d2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0014012\u0006\u0010e\u001a\u00020.2\b\u0010f\u001a\u0004\u0018\u00010.2\b\u0010g\u001a\u0004\u0018\u00010.2\b\u0010h\u001a\u0004\u0018\u00010i2\u0006\u0010'\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\u0010j\u001ag\u0010k\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010l\u001a\u00020*2\u0006\u0010m\u001a\u00020*2\u0006\u0010n\u001a\u00020*2\u0006\u0010o\u001a\u00020W2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010s\u001a\u009c\u0001\u0010t\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020.2\u0006\u0010Z\u001a\u00020L2#\u00100\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0014012!\u00105\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0014012\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010'\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003ø\u0001\u0000¢\u0006\u0004\bu\u0010v\u001a\u001d\u0010w\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\u0010x\u001a^\u0010y\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010P\u001a\u00020*2\u0006\u0010z\u001a\u00020*2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010S\u001a\u00020*2\u0006\u0010V\u001a\u00020W2\u0006\u0010\u001c\u001a\u00020\u001d2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0002\u0010{\u001a`\u0010|\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010/\u001a\u00020.2!\u0010}\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(~\u0012\u0004\u0012\u00020\u0014012\u0006\u0010;\u001a\u00020<2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010\u007f\u001aC\u0010\u0080\u0001\u001a\u00020\u00142\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0007\u0010\u0081\u0001\u001a\u00020*2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0003\u0010\u0082\u0001\u001a6\u0010\u0083\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u00012\u0007\u0010%\u001a\u00030\u0086\u00012\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0089\u0001\u001a\u00020W2\u0007\u0010\u008a\u0001\u001a\u00020WH\u0002\u001a>\u0010\u008b\u0001\u001a\u0004\u0018\u00010W2\u0007\u0010\u008c\u0001\u001a\u00020*2\u0007\u0010\u008d\u0001\u001a\u00020*2\u0007\u0010\u008e\u0001\u001a\u00020*2\u0007\u0010\u008f\u0001\u001a\u00020*2\u0007\u0010\u0090\u0001\u001a\u00020*H\u0003¢\u0006\u0003\u0010\u0091\u0001\u001a\u0011\u0010\u0092\u0001\u001a\u00020\f2\u0006\u00109\u001a\u00020:H\u0000\u001aK\u0010\u0093\u0001\u001a\u00020&2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010.2\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010K\u001a\u00020L2\b\b\u0002\u0010;\u001a\u00020<H\u0007ø\u0001\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001aK\u0010\u0096\u0001\u001a\u00020\u00142\u0006\u0010_\u001a\u00020`2!\u00105\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0014012\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0080@¢\u0006\u0003\u0010\u0097\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\r\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u000e\u0010\u0005\"\u0016\u0010\u000f\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0010\u0010\u0005\"\u000e\u0010\u0011\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0098\u0001²\u0006\n\u0010n\u001a\u00020*X\u008a\u008e\u0002"}, d2 = {"DatePickerHeadlinePadding", "Landroidx/compose/foundation/layout/PaddingValues;", "DatePickerHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "getDatePickerHorizontalPadding", "()F", "F", "DatePickerModeTogglePadding", "getDatePickerModeTogglePadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "DatePickerTitlePadding", "MaxCalendarRows", "", "MonthYearHeight", "getMonthYearHeight", "RecommendedSizeForAccessibility", "getRecommendedSizeForAccessibility", "YearsInRow", "YearsVerticalPadding", "DateEntryContainer", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "headline", "modeToggleButton", "colors", "Landroidx/compose/material3/DatePickerColors;", "headlineTextStyle", "Landroidx/compose/ui/text/TextStyle;", "headerMinHeight", "content", "DateEntryContainer-au3_HiA", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/ui/text/TextStyle;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DatePicker", "state", "Landroidx/compose/material3/DatePickerState;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "showModeToggle", "", "(Landroidx/compose/material3/DatePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/DatePickerFormatter;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "DatePickerContent", "selectedDateMillis", "", "displayedMonthMillis", "onDateSelectionChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "dateInMillis", "onDisplayedMonthChange", "monthInMillis", "calendarModel", "Landroidx/compose/material3/internal/CalendarModel;", "yearRange", "Lkotlin/ranges/IntRange;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "DatePickerHeader", "titleContentColor", "Landroidx/compose/ui/graphics/Color;", "headlineContentColor", "minHeight", "DatePickerHeader-pc5RIQQ", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DatePickerState", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "initialDisplayMode", "Landroidx/compose/material3/DisplayMode;", "DatePickerState-sHin3Bw", "(Ljava/util/Locale;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;)Landroidx/compose/material3/DatePickerState;", "Day", "selected", "onClick", "animateChecked", "enabled", "today", "inRange", "description", "", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;ZZZZLjava/lang/String;Landroidx/compose/material3/DatePickerColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DisplayModeToggleButton", "displayMode", "onDisplayModeChange", "DisplayModeToggleButton-tER2X8s", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "HorizontalMonthsList", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "Month", "month", "Landroidx/compose/material3/internal/CalendarMonth;", "todayMillis", "startDateMillis", "endDateMillis", "rangeSelectionInfo", "Landroidx/compose/material3/SelectedRangeInfo;", "(Landroidx/compose/material3/internal/CalendarMonth;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;Ljava/lang/Long;Landroidx/compose/material3/SelectedRangeInfo;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "MonthsNavigation", "nextAvailable", "previousAvailable", "yearPickerVisible", "yearPickerText", "onNextClicked", "onPreviousClicked", "onYearPickerButtonClicked", "(Landroidx/compose/ui/Modifier;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "SwitchableDateEntryContent", "SwitchableDateEntryContent-d7iavvg", "(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "WeekDays", "(Landroidx/compose/material3/DatePickerColors;Landroidx/compose/material3/internal/CalendarModel;Landroidx/compose/runtime/Composer;I)V", "Year", "currentYear", "(Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/material3/DatePickerColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "YearPicker", "onYearSelected", "year", "(Landroidx/compose/ui/Modifier;JLkotlin/jvm/functions/Function1;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "YearPickerMenuButton", "expanded", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "customScrollActions", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "scrollUpLabel", "scrollDownLabel", "dayContentDescription", "rangeSelectionEnabled", "isToday", "isStartDate", "isEndDate", "isInRange", "(ZZZZZLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "numberOfMonthsInRange", "rememberDatePickerState", "rememberDatePickerState-EU0dCGE", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/DatePickerState;", "updateDisplayedMonth", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/internal/CalendarModel;Lkotlin/ranges/IntRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DatePickerKt {
    private static final androidx.compose.foundation.layout.PaddingValues DatePickerHeadlinePadding = null;
    private static final float DatePickerHorizontalPadding = 0.0f;
    private static final androidx.compose.foundation.layout.PaddingValues DatePickerModeTogglePadding = null;
    private static final androidx.compose.foundation.layout.PaddingValues DatePickerTitlePadding = null;
    private static final int MaxCalendarRows = 6;
    private static final float MonthYearHeight = 0.0f;
    private static final float RecommendedSizeForAccessibility = 0.0f;
    private static final int YearsInRow = 3;
    private static final float YearsVerticalPadding = 0.0f;

    static {
            r0 = 48
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.DatePickerKt.RecommendedSizeForAccessibility = r0
            r0 = 56
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.DatePickerKt.MonthYearHeight = r0
            r0 = 12
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.DatePickerKt.DatePickerHorizontalPadding = r1
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r6 = 3
            r7 = 0
            r2 = 0
            r3 = 0
            androidx.compose.foundation.layout.PaddingValues r1 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r2, r3, r4, r5, r6, r7)
            androidx.compose.material3.DatePickerKt.DatePickerModeTogglePadding = r1
            r1 = 24
            float r1 = (float) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r3 = 16
            float r8 = (float) r3
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            r6 = 8
            r5 = 0
            androidx.compose.foundation.layout.PaddingValues r2 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r2, r3, r4, r5, r6, r7)
            androidx.compose.material3.DatePickerKt.DatePickerTitlePadding = r2
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r12 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r13 = 2
            r14 = 0
            r10 = 0
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.foundation.layout.PaddingKt.m678PaddingValuesa9UjIt4$default(r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.DatePickerKt.DatePickerHeadlinePadding = r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            androidx.compose.material3.DatePickerKt.YearsVerticalPadding = r0
            return
    }

    /* renamed from: DateEntryContainer-au3_HiA  reason: not valid java name */
    public static final void m1705DateEntryContainerau3_HiA(androidx.compose.ui.Modifier r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.material3.DatePickerColors r26, androidx.compose.ui.text.TextStyle r27, float r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, androidx.compose.runtime.Composer r30, int r31) {
            r8 = r29
            r9 = r31
            r0 = 1507356255(0x59d86e5f, float:7.6149937E15)
            r1 = r30
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(DateEntryContainer)P(6,7,3,5!1,4,2:c#ui.unit.Dp)1303@60987L1775:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r9 & 6
            if (r2 != 0) goto L23
            r2 = r22
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L20
            r3 = 4
            goto L21
        L20:
            r3 = 2
        L21:
            r3 = r3 | r9
            goto L26
        L23:
            r2 = r22
            r3 = r9
        L26:
            r4 = r9 & 48
            if (r4 != 0) goto L39
            r4 = r23
            boolean r5 = r1.changedInstance(r4)
            if (r5 == 0) goto L35
            r5 = 32
            goto L37
        L35:
            r5 = 16
        L37:
            r3 = r3 | r5
            goto L3b
        L39:
            r4 = r23
        L3b:
            r5 = r9 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4e
            r5 = r24
            boolean r6 = r1.changedInstance(r5)
            if (r6 == 0) goto L4a
            r6 = 256(0x100, float:3.59E-43)
            goto L4c
        L4a:
            r6 = 128(0x80, float:1.8E-43)
        L4c:
            r3 = r3 | r6
            goto L50
        L4e:
            r5 = r24
        L50:
            r6 = r9 & 3072(0xc00, float:4.305E-42)
            if (r6 != 0) goto L63
            r6 = r25
            boolean r7 = r1.changedInstance(r6)
            if (r7 == 0) goto L5f
            r7 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r7 = 1024(0x400, float:1.435E-42)
        L61:
            r3 = r3 | r7
            goto L65
        L63:
            r6 = r25
        L65:
            r7 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto L78
            r7 = r26
            boolean r10 = r1.changed(r7)
            if (r10 == 0) goto L74
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L76
        L74:
            r10 = 8192(0x2000, float:1.148E-41)
        L76:
            r3 = r3 | r10
            goto L7a
        L78:
            r7 = r26
        L7a:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r9
            r15 = r27
            if (r10 != 0) goto L8d
            boolean r10 = r1.changed(r15)
            if (r10 == 0) goto L8a
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L8c
        L8a:
            r10 = 65536(0x10000, float:9.1835E-41)
        L8c:
            r3 = r3 | r10
        L8d:
            r10 = 1572864(0x180000, float:2.204052E-39)
            r10 = r10 & r9
            r14 = r28
            if (r10 != 0) goto La0
            boolean r10 = r1.changed(r14)
            if (r10 == 0) goto L9d
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L9f
        L9d:
            r10 = 524288(0x80000, float:7.34684E-40)
        L9f:
            r3 = r3 | r10
        La0:
            r10 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r10 & r9
            if (r10 != 0) goto Lb1
            boolean r10 = r1.changedInstance(r8)
            if (r10 == 0) goto Lae
            r10 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb0
        Lae:
            r10 = 4194304(0x400000, float:5.877472E-39)
        Lb0:
            r3 = r3 | r10
        Lb1:
            r10 = 4793491(0x492493, float:6.717112E-39)
            r10 = r10 & r3
            r11 = 4793490(0x492492, float:6.71711E-39)
            if (r10 != r11) goto Lc6
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto Lc1
            goto Lc6
        Lc1:
            r1.skipToGroupEnd()
            goto L220
        Lc6:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Ld2
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.DateEntryContainer (DatePicker.kt:1302)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r10, r11)
        Ld2:
            androidx.compose.material3.tokens.DatePickerModalTokens r0 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            float r11 = r0.m2821getContainerWidthD9Ej5fM()
            r0 = 14
            r16 = 0
            r12 = 0
            r13 = 0
            r17 = 0
            r10 = r22
            r14 = r17
            r15 = r0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m730sizeInqDBjuR0$default(r10, r11, r12, r13, r14, r15, r16)
            androidx.compose.material3.DatePickerKt$DateEntryContainer$1 r10 = androidx.compose.material3.DatePickerKt$DateEntryContainer$1.INSTANCE
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r11 = 0
            r12 = 0
            r15 = 1
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r0, r12, r10, r15, r11)
            long r17 = r26.m1676getContainerColor0d7_KjU()
            r20 = 2
            r21 = 0
            r19 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.BackgroundKt.m236backgroundbw27NRU$default(r16, r17, r19, r20, r21)
            r10 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r11 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r10, r11)
            androidx.compose.foundation.layout.Arrangement r10 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r10 = r10.getTop()
            androidx.compose.ui.Alignment$Companion r11 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r11 = r11.getStart()
            androidx.compose.ui.layout.MeasurePolicy r10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r10, r11, r1, r12)
            r11 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r13 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r11, r13)
            int r11 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r1, r12)
            androidx.compose.runtime.CompositionLocalMap r12 = r1.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r1, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r13.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r15 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r15)
            androidx.compose.runtime.Applier r14 = r1.getApplier()
            boolean r14 = r14 instanceof androidx.compose.runtime.Applier
            if (r14 != 0) goto L147
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L147:
            r1.startReusableNode()
            boolean r14 = r1.getInserting()
            if (r14 == 0) goto L154
            r1.createNode(r13)
            goto L157
        L154:
            r1.useNode()
        L157:
            androidx.compose.runtime.Composer r13 = androidx.compose.runtime.Updater.m3333constructorimpl(r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r10, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r12, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetCompositeKeyHash()
            boolean r12 = r13.getInserting()
            if (r12 != 0) goto L187
            java.lang.Object r12 = r13.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r11)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r14)
            if (r12 != 0) goto L195
        L187:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            r13.updateRememberedValue(r12)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r13.apply(r11, r10)
        L195:
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r0, r10)
            r0 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r10 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r10)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            r0 = 133224346(0x7f0d79a, float:3.6237906E-34)
            java.lang.String r10 = "C1319@61556L1182,1313@61306L1432,1345@62747L9:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r0, r10)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            long r16 = r26.m1695getTitleContentColor0d7_KjU()
            long r18 = r26.m1688getHeadlineContentColor0d7_KjU()
            androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1 r15 = new androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1
            r10 = r15
            r11 = r24
            r12 = r25
            r13 = r23
            r14 = r26
            r2 = r15
            r4 = 1
            r15 = r27
            r10.<init>(r11, r12, r13, r14, r15)
            r10 = 54
            r11 = -229007058(0xfffffffff259a12e, float:-4.3105985E30)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r4, r2, r1, r10)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r4 = r3 & 112(0x70, float:1.57E-43)
            r10 = 196614(0x30006, float:2.75515E-40)
            r4 = r4 | r10
            r10 = 57344(0xe000, float:8.0356E-41)
            int r11 = r3 >> 6
            r10 = r10 & r11
            r4 = r4 | r10
            r10 = r0
            r11 = r23
            r12 = r16
            r14 = r18
            r16 = r28
            r17 = r2
            r18 = r1
            r19 = r4
            m1706DatePickerHeaderpc5RIQQ(r10, r11, r12, r14, r16, r17, r18, r19)
            int r0 = r3 >> 21
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.invoke(r1, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r1.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L220
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L220:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L243
            androidx.compose.material3.DatePickerKt$DateEntryContainer$3 r11 = new androidx.compose.material3.DatePickerKt$DateEntryContainer$3
            r0 = r11
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r9 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L243:
            return
    }

    public static final void DatePicker(androidx.compose.material3.DatePickerState r26, androidx.compose.ui.Modifier r27, androidx.compose.material3.DatePickerFormatter r28, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r29, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, boolean r31, androidx.compose.material3.DatePickerColors r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r1 = r26
            r0 = r28
            r8 = r34
            r2 = 809701813(0x304311b5, float:7.096575E-10)
            r3 = r33
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r2)
            java.lang.String r4 = "C(DatePicker)P(5,3,1,6,2,4)171@8197L47,172@8285L170,178@8499L278,187@8865L8,189@8902L15,190@8942L62,207@9637L5,210@9746L655,191@9009L1392:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r35 & 1
            if (r4 == 0) goto L1b
            r4 = r8 | 6
            goto L2b
        L1b:
            r4 = r8 & 6
            if (r4 != 0) goto L2a
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L27
            r4 = 4
            goto L28
        L27:
            r4 = 2
        L28:
            r4 = r4 | r8
            goto L2b
        L2a:
            r4 = r8
        L2b:
            r5 = r35 & 2
            if (r5 == 0) goto L32
            r4 = r4 | 48
            goto L45
        L32:
            r6 = r8 & 48
            if (r6 != 0) goto L45
            r6 = r27
            boolean r7 = r3.changed(r6)
            if (r7 == 0) goto L41
            r7 = 32
            goto L43
        L41:
            r7 = 16
        L43:
            r4 = r4 | r7
            goto L47
        L45:
            r6 = r27
        L47:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L64
            r7 = r35 & 4
            if (r7 != 0) goto L61
            r7 = r8 & 512(0x200, float:7.17E-43)
            if (r7 != 0) goto L58
            boolean r7 = r3.changed(r0)
            goto L5c
        L58:
            boolean r7 = r3.changedInstance(r0)
        L5c:
            if (r7 == 0) goto L61
            r7 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r7 = 128(0x80, float:1.8E-43)
        L63:
            r4 = r4 | r7
        L64:
            r7 = r35 & 8
            if (r7 == 0) goto L6b
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r9 = r8 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7e
            r9 = r29
            boolean r10 = r3.changedInstance(r9)
            if (r10 == 0) goto L7a
            r10 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r10 = 1024(0x400, float:1.435E-42)
        L7c:
            r4 = r4 | r10
            goto L80
        L7e:
            r9 = r29
        L80:
            r10 = r35 & 16
            if (r10 == 0) goto L87
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9a
            r11 = r30
            boolean r12 = r3.changedInstance(r11)
            if (r12 == 0) goto L96
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r12 = 8192(0x2000, float:1.148E-41)
        L98:
            r4 = r4 | r12
            goto L9c
        L9a:
            r11 = r30
        L9c:
            r12 = r35 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r12 == 0) goto La4
            r4 = r4 | r13
            goto Lb6
        La4:
            r13 = r13 & r8
            if (r13 != 0) goto Lb6
            r13 = r31
            boolean r14 = r3.changed(r13)
            if (r14 == 0) goto Lb2
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb2:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r4 = r4 | r14
            goto Lb8
        Lb6:
            r13 = r31
        Lb8:
            r14 = 1572864(0x180000, float:2.204052E-39)
            r14 = r14 & r8
            if (r14 != 0) goto Ld2
            r14 = r35 & 64
            if (r14 != 0) goto Lcc
            r14 = r32
            boolean r15 = r3.changed(r14)
            if (r15 == 0) goto Lce
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lcc:
            r14 = r32
        Lce:
            r15 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r4 = r4 | r15
            goto Ld4
        Ld2:
            r14 = r32
        Ld4:
            r15 = 599187(0x92493, float:8.3964E-40)
            r15 = r15 & r4
            r2 = 599186(0x92492, float:8.39638E-40)
            if (r15 != r2) goto Lee
            boolean r2 = r3.getSkipping()
            if (r2 != 0) goto Le4
            goto Lee
        Le4:
            r3.skipToGroupEnd()
            r4 = r0
            r2 = r6
            r5 = r11
            r6 = r13
            r7 = r14
            goto L24a
        Lee:
            r3.startDefaults()
            r2 = r8 & 1
            java.lang.String r15 = "CC(remember):DatePicker.kt#9igjgp"
            r0 = 1
            if (r2 == 0) goto L11b
            boolean r2 = r3.getDefaultsInvalid()
            if (r2 == 0) goto Lff
            goto L11b
        Lff:
            r3.skipToGroupEnd()
            r2 = r35 & 4
            if (r2 == 0) goto L108
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L108:
            r2 = r35 & 64
            if (r2 == 0) goto L110
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r2
        L110:
            r2 = r28
        L112:
            r5 = r11
            r7 = r13
            r25 = r9
            r9 = r4
            r4 = r25
            goto L196
        L11b:
            if (r5 == 0) goto L122
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r6 = r2
        L122:
            r2 = r35 & 4
            if (r2 == 0) goto L153
            r2 = 255556878(0xf3b7d0e, float:9.2438965E-30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r15)
            java.lang.Object r2 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r2 != r5) goto L14b
            androidx.compose.material3.DatePickerDefaults r19 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            r23 = 7
            r24 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            androidx.compose.material3.DatePickerFormatter r2 = androidx.compose.material3.DatePickerDefaults.dateFormatter$default(r19, r20, r21, r22, r23, r24)
            r3.updateRememberedValue(r2)
        L14b:
            androidx.compose.material3.DatePickerFormatter r2 = (androidx.compose.material3.DatePickerFormatter) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            goto L155
        L153:
            r2 = r28
        L155:
            if (r7 == 0) goto L16d
            androidx.compose.material3.DatePickerKt$DatePicker$2 r5 = new androidx.compose.material3.DatePickerKt$DatePicker$2
            r5.<init>(r1)
            r7 = -1504998463(0xffffffffa64b8bc1, float:-7.0619175E-16)
            r9 = 54
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r7, r0, r5, r3, r9)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r25 = r9
            r9 = r5
            r5 = r25
            goto L16f
        L16d:
            r5 = 54
        L16f:
            if (r10 == 0) goto L181
            androidx.compose.material3.DatePickerKt$DatePicker$3 r7 = new androidx.compose.material3.DatePickerKt$DatePicker$3
            r7.<init>(r1, r2)
            r10 = -1780043561(0xffffffff95e6b0d7, float:-9.3175264E-26)
            androidx.compose.runtime.internal.ComposableLambda r7 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r0, r7, r3, r5)
            r5 = r7
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r11 = r5
        L181:
            if (r12 == 0) goto L184
            r13 = r0
        L184:
            r5 = r35 & 64
            if (r5 == 0) goto L112
            androidx.compose.material3.DatePickerDefaults r5 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            r7 = 6
            androidx.compose.material3.DatePickerColors r5 = r5.colors(r3, r7)
            r7 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r7
            r14 = r5
            goto L112
        L196:
            r3.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L1a8
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.DatePicker (DatePicker.kt:188)"
            r12 = 809701813(0x304311b5, float:7.096575E-10)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r9, r10, r11)
        L1a8:
            r10 = 0
            java.util.Locale r10 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r3, r10)
            r11 = 255580733(0xf3bda3d, float:9.261843E-30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r11, r15)
            boolean r11 = r3.changed(r10)
            java.lang.Object r12 = r3.rememberedValue()
            if (r11 != 0) goto L1c5
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L1cc
        L1c5:
            androidx.compose.material3.internal.CalendarModel r12 = androidx.compose.material3.internal.CalendarModel_androidKt.createCalendarModel(r10)
            r3.updateRememberedValue(r12)
        L1cc:
            androidx.compose.material3.internal.CalendarModel r12 = (androidx.compose.material3.internal.CalendarModel) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r10 = 255587712(0xf3bf580, float:9.2670934E-30)
            r3.startReplaceGroup(r10)
            java.lang.String r10 = "197@9187L323"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r10)
            if (r7 == 0) goto L1ef
            androidx.compose.material3.DatePickerKt$DatePicker$4 r10 = new androidx.compose.material3.DatePickerKt$DatePicker$4
            r10.<init>(r1)
            r11 = 1982226759(0x76266147, float:8.436468E32)
            r13 = 54
            androidx.compose.runtime.internal.ComposableLambda r10 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r0, r10, r3, r13)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            goto L1f0
        L1ef:
            r10 = 0
        L1f0:
            r13 = r10
            r3.endReplaceGroup()
            androidx.compose.material3.tokens.DatePickerModalTokens r10 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r10 = r10.getHeaderHeadlineFont()
            r11 = 6
            androidx.compose.ui.text.TextStyle r15 = androidx.compose.material3.TypographyKt.getValue(r10, r3, r11)
            androidx.compose.material3.tokens.DatePickerModalTokens r10 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            float r16 = r10.m2827getHeaderContainerHeightD9Ej5fM()
            androidx.compose.material3.DatePickerKt$DatePicker$5 r10 = new androidx.compose.material3.DatePickerKt$DatePicker$5
            r10.<init>(r1, r12, r2, r14)
            r11 = -1840727866(0xffffffff9248b8c6, float:-6.3336623E-28)
            r12 = 54
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r0, r10, r3, r12)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            int r10 = r9 >> 3
            r10 = r10 & 14
            r11 = 14155776(0xd80000, float:1.9836467E-38)
            r10 = r10 | r11
            r11 = 6
            int r9 = r9 >> r11
            r11 = r9 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r9 = r9 & r11
            r18 = r10 | r9
            r9 = r6
            r10 = r4
            r11 = r5
            r12 = r13
            r13 = r14
            r19 = r14
            r14 = r15
            r15 = r16
            r16 = r0
            r17 = r3
            m1705DateEntryContainerau3_HiA(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L244
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L244:
            r9 = r4
            r4 = r2
            r2 = r6
            r6 = r7
            r7 = r19
        L24a:
            androidx.compose.runtime.ScopeUpdateScope r10 = r3.endRestartGroup()
            if (r10 == 0) goto L263
            androidx.compose.material3.DatePickerKt$DatePicker$6 r11 = new androidx.compose.material3.DatePickerKt$DatePicker$6
            r0 = r11
            r1 = r26
            r3 = r4
            r4 = r9
            r8 = r34
            r9 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L263:
            return
    }

    private static final void DatePickerContent(java.lang.Long r34, long r35, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r37, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r38, androidx.compose.material3.internal.CalendarModel r39, kotlin.ranges.IntRange r40, androidx.compose.material3.DatePickerFormatter r41, androidx.compose.material3.SelectableDates r42, androidx.compose.material3.DatePickerColors r43, androidx.compose.runtime.Composer r44, int r45) {
            r11 = r35
            r13 = r39
            r14 = r40
            r15 = r41
            r10 = r43
            r9 = r45
            r0 = -434467002(0xffffffffe61a8f46, float:-1.8247184E23)
            r1 = r44
            androidx.compose.runtime.Composer r8 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DatePickerContent)P(7,3,4,5!1,8,2,6)1488@68600L87,1489@68713L24,1490@68767L42,1491@68834L15,1492@68854L5031:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r9 & 6
            r6 = r34
            if (r1 != 0) goto L2b
            boolean r1 = r8.changed(r6)
            if (r1 == 0) goto L28
            r1 = 4
            goto L29
        L28:
            r1 = 2
        L29:
            r1 = r1 | r9
            goto L2c
        L2b:
            r1 = r9
        L2c:
            r2 = r9 & 48
            if (r2 != 0) goto L3c
            boolean r2 = r8.changed(r11)
            if (r2 == 0) goto L39
            r2 = 32
            goto L3b
        L39:
            r2 = 16
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r9 & 384(0x180, float:5.38E-43)
            r5 = r37
            if (r2 != 0) goto L4e
            boolean r2 = r8.changedInstance(r5)
            if (r2 == 0) goto L4b
            r2 = 256(0x100, float:3.59E-43)
            goto L4d
        L4b:
            r2 = 128(0x80, float:1.8E-43)
        L4d:
            r1 = r1 | r2
        L4e:
            r2 = r9 & 3072(0xc00, float:4.305E-42)
            r4 = r38
            if (r2 != 0) goto L60
            boolean r2 = r8.changedInstance(r4)
            if (r2 == 0) goto L5d
            r2 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r2 = 1024(0x400, float:1.435E-42)
        L5f:
            r1 = r1 | r2
        L60:
            r2 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L70
            boolean r2 = r8.changedInstance(r13)
            if (r2 == 0) goto L6d
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L6f
        L6d:
            r2 = 8192(0x2000, float:1.148E-41)
        L6f:
            r1 = r1 | r2
        L70:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r9
            if (r2 != 0) goto L81
            boolean r2 = r8.changedInstance(r14)
            if (r2 == 0) goto L7e
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L80
        L7e:
            r2 = 65536(0x10000, float:9.1835E-41)
        L80:
            r1 = r1 | r2
        L81:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r9
            if (r2 != 0) goto L9c
            r2 = 2097152(0x200000, float:2.938736E-39)
            r2 = r2 & r9
            if (r2 != 0) goto L90
            boolean r2 = r8.changed(r15)
            goto L94
        L90:
            boolean r2 = r8.changedInstance(r15)
        L94:
            if (r2 == 0) goto L99
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L9b
        L99:
            r2 = 524288(0x80000, float:7.34684E-40)
        L9b:
            r1 = r1 | r2
        L9c:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 & r9
            r3 = r42
            if (r2 != 0) goto Laf
            boolean r2 = r8.changed(r3)
            if (r2 == 0) goto Lac
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto Lae
        Lac:
            r2 = 4194304(0x400000, float:5.877472E-39)
        Lae:
            r1 = r1 | r2
        Laf:
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 & r9
            if (r2 != 0) goto Lc0
            boolean r2 = r8.changed(r10)
            if (r2 == 0) goto Lbd
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbf
        Lbd:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        Lbf:
            r1 = r1 | r2
        Lc0:
            r2 = r1
            r1 = 38347923(0x2492493, float:1.4777644E-37)
            r1 = r1 & r2
            r7 = 38347922(0x2492492, float:1.4777643E-37)
            if (r1 != r7) goto Ld7
            boolean r1 = r8.getSkipping()
            if (r1 != 0) goto Ld1
            goto Ld7
        Ld1:
            r8.skipToGroupEnd()
            r15 = r8
            goto L548
        Ld7:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Le3
            r1 = -1
            java.lang.String r7 = "androidx.compose.material3.DatePickerContent (DatePicker.kt:1485)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r7)
        Le3:
            androidx.compose.material3.internal.CalendarMonth r0 = r13.getMonth(r11)
            int r1 = r0.indexIn(r14)
            r7 = 0
            r6 = 2
            androidx.compose.foundation.lazy.LazyListState r1 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(r1, r7, r8, r7, r6)
            r6 = 773894976(0x2e20b340, float:3.6538994E-11)
            java.lang.String r7 = "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r6, r7)
            r6 = -954363344(0xffffffffc71d9230, float:-40338.188)
            java.lang.String r7 = "CC(remember):Effects.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r6, r7)
            java.lang.Object r6 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r7 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r7 = r7.getEmpty()
            if (r6 != r7) goto L11e
            kotlin.coroutines.EmptyCoroutineContext r6 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            kotlinx.coroutines.CoroutineScope r6 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r6, r8)
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r7 = new androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller
            r7.<init>(r6)
            r8.updateRememberedValue(r7)
            r6 = r7
        L11e:
            androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller r6 = (androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            kotlinx.coroutines.CoroutineScope r7 = r6.getCoroutineScope()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r16 = r0
            r6 = 0
            java.lang.Object[] r0 = new java.lang.Object[r6]
            androidx.compose.material3.DatePickerKt$DatePickerContent$yearPickerVisible$2 r17 = androidx.compose.material3.DatePickerKt$DatePickerContent$yearPickerVisible$2.INSTANCE
            kotlin.jvm.functions.Function0 r17 = (kotlin.jvm.functions.Function0) r17
            r18 = 3072(0xc00, float:4.305E-42)
            r19 = 6
            r20 = 0
            r21 = 0
            r22 = r1
            r1 = r0
            r0 = r2
            r2 = r20
            r3 = r21
            r4 = r17
            r5 = r8
            r20 = r6
            r17 = 2
            r6 = r18
            r11 = r7
            r12 = r20
            r7 = r19
            java.lang.Object r1 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r1, r2, r3, r4, r5, r6, r7)
            r7 = r1
            androidx.compose.runtime.MutableState r7 = (androidx.compose.runtime.MutableState) r7
            java.util.Locale r1 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r8, r12)
            r6 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r5 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r6, r5)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.foundation.layout.Arrangement r3 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r3 = r3.getTop()
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r4 = r4.getStart()
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r3, r4, r8, r12)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r14 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r4, r14)
            int r17 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r8, r12)
            androidx.compose.runtime.CompositionLocalMap r4 = r8.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r8, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r19 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r6 = r19.getConstructor()
            r12 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r13 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r12, r13)
            androidx.compose.runtime.Applier r12 = r8.getApplier()
            boolean r12 = r12 instanceof androidx.compose.runtime.Applier
            if (r12 != 0) goto L1a5
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1a5:
            r8.startReusableNode()
            boolean r12 = r8.getInserting()
            if (r12 == 0) goto L1b2
            r8.createNode(r6)
            goto L1b5
        L1b2:
            r8.useNode()
        L1b5:
            androidx.compose.runtime.Composer r6 = androidx.compose.runtime.Updater.m3333constructorimpl(r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r12 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r12 = r12.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r3, r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r4, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetCompositeKeyHash()
            boolean r4 = r6.getInserting()
            if (r4 != 0) goto L1e5
            java.lang.Object r4 = r6.rememberedValue()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r17)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r12)
            if (r4 != 0) goto L1f3
        L1e5:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r17)
            r6.updateRememberedValue(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r17)
            r6.apply(r4, r3)
        L1f3:
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r6, r2, r3)
            r12 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r6 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r12, r6)
            androidx.compose.foundation.layout.ColumnScopeInstance r2 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r2 = (androidx.compose.foundation.layout.ColumnScope) r2
            r2 = -1437690694(0xffffffffaa4e94ba, float:-1.8348075E-13)
            java.lang.String r3 = "C1503@69381L511,1515@69926L520,1527@70488L42,1493@68871L1698,1531@70579L3300:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r3)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            float r4 = androidx.compose.material3.DatePickerKt.DatePickerHorizontalPadding
            r3 = 0
            r12 = 0
            r23 = r5
            r5 = 2
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r2, r4, r3, r5, r12)
            boolean r5 = r22.getCanScrollForward()
            boolean r24 = r22.getCanScrollBackward()
            boolean r25 = DatePickerContent$lambda$8(r7)
            java.lang.Long r3 = java.lang.Long.valueOf(r35)
            java.lang.String r1 = r15.formatMonthYear(r3, r1)
            if (r1 != 0) goto L237
            java.lang.String r1 = "-"
        L237:
            r26 = r1
            r1 = 230729368(0xdc0a698, float:1.187302E-30)
            java.lang.String r3 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r3)
            boolean r1 = r8.changedInstance(r11)
            r12 = r22
            boolean r22 = r8.changed(r12)
            r1 = r1 | r22
            r22 = r4
            java.lang.Object r4 = r8.rememberedValue()
            if (r1 != 0) goto L25d
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L268
        L25d:
            androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1 r1 = new androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1
            r1.<init>(r11, r12)
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r8.updateRememberedValue(r4)
        L268:
            r27 = r4
            kotlin.jvm.functions.Function0 r27 = (kotlin.jvm.functions.Function0) r27
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r1 = 230746817(0xdc0eac1, float:1.18894285E-30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r3)
            boolean r1 = r8.changedInstance(r11)
            boolean r4 = r8.changed(r12)
            r1 = r1 | r4
            java.lang.Object r4 = r8.rememberedValue()
            if (r1 != 0) goto L28c
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L297
        L28c:
            androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1 r1 = new androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1
            r1.<init>(r11, r12)
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r8.updateRememberedValue(r4)
        L297:
            r28 = r4
            kotlin.jvm.functions.Function0 r28 = (kotlin.jvm.functions.Function0) r28
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r1 = 230764323(0xdc12f23, float:1.1905891E-30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r3)
            boolean r1 = r8.changed(r7)
            java.lang.Object r3 = r8.rememberedValue()
            if (r1 != 0) goto L2b6
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r3 != r1) goto L2c1
        L2b6:
            androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1 r1 = new androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
            r1.<init>(r7)
            r3 = r1
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r8.updateRememberedValue(r3)
        L2c1:
            r29 = r3
            kotlin.jvm.functions.Function0 r29 = (kotlin.jvm.functions.Function0) r29
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r1 = 234881024(0xe000000, float:1.5777218E-30)
            r30 = r0 & r1
            r31 = r30 | 6
            r4 = r0
            r0 = r2
            r1 = r5
            r2 = r24
            r5 = 0
            r3 = r25
            r15 = r4
            r18 = r11
            r11 = r22
            r22 = r12
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r4 = r26
            r32 = r23
            r5 = r27
            r33 = r6
            r6 = r28
            r20 = r7
            r7 = r29
            r23 = r8
            r8 = r43
            r9 = r23
            r10 = r31
            MonthsNavigation(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r1 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            r10 = r23
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Alignment$Companion r1 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r1 = r1.getTopStart()
            r2 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r1, r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r12, r14)
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r10, r2)
            androidx.compose.runtime.CompositionLocalMap r2 = r10.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r10, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r5, r13)
            androidx.compose.runtime.Applier r5 = r10.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L338
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L338:
            r10.startReusableNode()
            boolean r5 = r10.getInserting()
            if (r5 == 0) goto L345
            r10.createNode(r4)
            goto L348
        L345:
            r10.useNode()
        L348:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r1, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r2, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r2 = r4.getInserting()
            if (r2 != 0) goto L378
            java.lang.Object r2 = r4.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r2 != 0) goto L386
        L378:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r4.updateRememberedValue(r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            r4.apply(r2, r1)
        L386:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r1)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 2145148451(0x7fdc5e23, float:NaN)
            java.lang.String r1 = "C1532@70597L683,1551@71579L2290,1546@71320L2549:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = 2
            r2 = 0
            r9 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r0, r11, r9, r1, r2)
            r1 = r32
            r2 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r1)
            androidx.compose.foundation.layout.Arrangement r1 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Vertical r1 = r1.getTop()
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r2 = r2.getStart()
            r3 = 0
            androidx.compose.ui.layout.MeasurePolicy r1 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r1, r2, r10, r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r12, r14)
            int r2 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r10, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r10.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r10, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r4 = r4.getConstructor()
            r5 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r5, r13)
            androidx.compose.runtime.Applier r5 = r10.getApplier()
            boolean r5 = r5 instanceof androidx.compose.runtime.Applier
            if (r5 != 0) goto L3ed
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L3ed:
            r10.startReusableNode()
            boolean r5 = r10.getInserting()
            if (r5 == 0) goto L3fa
            r10.createNode(r4)
            goto L3fd
        L3fa:
            r10.useNode()
        L3fd:
            androidx.compose.runtime.Composer r4 = androidx.compose.runtime.Updater.m3333constructorimpl(r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r1, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r4.getInserting()
            if (r3 != 0) goto L42d
            java.lang.Object r3 = r4.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r3 != 0) goto L43b
        L42d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4.updateRememberedValue(r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.apply(r2, r1)
        L43b:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r4, r0, r1)
            r0 = r33
            r1 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            r0 = 454425903(0x1b15fd2f, float:1.2406799E-22)
            java.lang.String r1 = "C1533@70693L31,1534@70741L525:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            int r0 = r15 >> 24
            r0 = r0 & 14
            int r1 = r15 >> 9
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            r11 = r39
            r12 = r43
            WeekDays(r12, r11, r10, r0)
            int r0 = r15 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r1 = r15 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            r1 = r15 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r15
            r0 = r0 | r1
            r1 = 458752(0x70000, float:6.42848E-40)
            r1 = r1 & r15
            r0 = r0 | r1
            r1 = 3670016(0x380000, float:5.142788E-39)
            r1 = r1 & r15
            r0 = r0 | r1
            r1 = 29360128(0x1c00000, float:7.052966E-38)
            r1 = r1 & r15
            r0 = r0 | r1
            r13 = r0 | r30
            r0 = r22
            r1 = r34
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r14 = r9
            r9 = r10
            r15 = r10
            r10 = r13
            HorizontalMonthsList(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r15.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            boolean r13 = DatePickerContent$lambda$8(r20)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r17 = androidx.compose.ui.draw.ClipKt.clipToBounds(r0)
            r4 = 15
            r5 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            androidx.compose.animation.EnterTransition r0 = androidx.compose.animation.EnterExitTransitionKt.expandVertically$default(r0, r1, r2, r3, r4, r5)
            r1 = 1058642330(0x3f19999a, float:0.6)
            r10 = 1
            r2 = 0
            androidx.compose.animation.EnterTransition r1 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r2, r1, r10, r2)
            androidx.compose.animation.EnterTransition r19 = r0.plus(r1)
            r0 = 0
            r1 = 0
            r2 = 0
            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.EnterExitTransitionKt.shrinkVertically$default(r0, r1, r2, r3, r4, r5)
            r1 = 3
            r2 = 0
            androidx.compose.animation.ExitTransition r1 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r2, r14, r1, r2)
            androidx.compose.animation.ExitTransition r14 = r0.plus(r1)
            androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2 r9 = new androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
            r0 = r9
            r1 = r35
            r3 = r20
            r4 = r18
            r5 = r22
            r6 = r40
            r7 = r16
            r8 = r42
            r11 = r9
            r9 = r39
            r12 = r10
            r10 = r43
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = 54
            r1 = 1193716082(0x4726a972, float:42665.445)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r12, r11, r15, r0)
            r6 = r0
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            r8 = 200112(0x30db0, float:2.80417E-40)
            r9 = 16
            r5 = 0
            r1 = r13
            r2 = r17
            r3 = r19
            r4 = r14
            r7 = r15
            androidx.compose.animation.AnimatedVisibilityKt.AnimatedVisibility(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r15.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r15.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L548
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L548:
            androidx.compose.runtime.ScopeUpdateScope r12 = r15.endRestartGroup()
            if (r12 == 0) goto L56d
            androidx.compose.material3.DatePickerKt$DatePickerContent$2 r13 = new androidx.compose.material3.DatePickerKt$DatePickerContent$2
            r0 = r13
            r1 = r34
            r2 = r35
            r4 = r37
            r5 = r38
            r6 = r39
            r7 = r40
            r8 = r41
            r9 = r42
            r10 = r43
            r11 = r45
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L56d:
            return
    }

    private static final boolean DatePickerContent$lambda$8(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void DatePickerContent$lambda$9(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    /* renamed from: DatePickerHeader-pc5RIQQ  reason: not valid java name */
    public static final void m1706DatePickerHeaderpc5RIQQ(androidx.compose.ui.Modifier r17, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r18, long r19, long r21, float r23, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.runtime.Composer r25, int r26) {
            r1 = r17
            r2 = r18
            r7 = r23
            r8 = r24
            r9 = r26
            r0 = -996037719(0xffffffffc4a1aba9, float:-1293.3644)
            r3 = r25
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r4 = "C(DatePickerHeader)P(3,4,5:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.unit.Dp)1609@74344L539:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r9 & 6
            if (r4 != 0) goto L27
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L24
            r4 = 4
            goto L25
        L24:
            r4 = 2
        L25:
            r4 = r4 | r9
            goto L28
        L27:
            r4 = r9
        L28:
            r5 = r9 & 48
            if (r5 != 0) goto L38
            boolean r5 = r3.changedInstance(r2)
            if (r5 == 0) goto L35
            r5 = 32
            goto L37
        L35:
            r5 = 16
        L37:
            r4 = r4 | r5
        L38:
            r5 = r9 & 384(0x180, float:5.38E-43)
            if (r5 != 0) goto L4b
            r5 = r19
            boolean r10 = r3.changed(r5)
            if (r10 == 0) goto L47
            r10 = 256(0x100, float:3.59E-43)
            goto L49
        L47:
            r10 = 128(0x80, float:1.8E-43)
        L49:
            r4 = r4 | r10
            goto L4d
        L4b:
            r5 = r19
        L4d:
            r10 = r9 & 3072(0xc00, float:4.305E-42)
            r14 = r21
            if (r10 != 0) goto L5f
            boolean r10 = r3.changed(r14)
            if (r10 == 0) goto L5c
            r10 = 2048(0x800, float:2.87E-42)
            goto L5e
        L5c:
            r10 = 1024(0x400, float:1.435E-42)
        L5e:
            r4 = r4 | r10
        L5f:
            r10 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L6f
            boolean r10 = r3.changed(r7)
            if (r10 == 0) goto L6c
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L6e
        L6c:
            r10 = 8192(0x2000, float:1.148E-41)
        L6e:
            r4 = r4 | r10
        L6f:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r9
            if (r10 != 0) goto L80
            boolean r10 = r3.changedInstance(r8)
            if (r10 == 0) goto L7d
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L7f
        L7d:
            r10 = 65536(0x10000, float:9.1835E-41)
        L7f:
            r4 = r4 | r10
        L80:
            r10 = 74899(0x12493, float:1.04956E-40)
            r10 = r10 & r4
            r11 = 74898(0x12492, float:1.04954E-40)
            if (r10 != r11) goto L95
            boolean r10 = r3.getSkipping()
            if (r10 != 0) goto L90
            goto L95
        L90:
            r3.skipToGroupEnd()
            goto L1da
        L95:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto La1
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.DatePickerHeader (DatePicker.kt:1601)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r10, r11)
        La1:
            r0 = 0
            r10 = 0
            r11 = 1
            if (r2 == 0) goto Laf
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            androidx.compose.ui.Modifier r12 = androidx.compose.foundation.layout.SizeKt.m711defaultMinSizeVpY3zN4$default(r12, r10, r7, r11, r0)
            goto Lb3
        Laf:
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
        Lb3:
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r10, r11, r0)
            androidx.compose.ui.Modifier r0 = r0.then(r12)
            androidx.compose.foundation.layout.Arrangement r10 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r10 = r10.getSpaceBetween()
            androidx.compose.foundation.layout.Arrangement$Vertical r10 = (androidx.compose.foundation.layout.Arrangement.Vertical) r10
            r12 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r13 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r12, r13)
            androidx.compose.ui.Alignment$Companion r12 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r12 = r12.getStart()
            r13 = 6
            androidx.compose.ui.layout.MeasurePolicy r10 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r10, r12, r3, r13)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r11 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r12, r11)
            r11 = 0
            int r11 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r11)
            androidx.compose.runtime.CompositionLocalMap r12 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r16.getConstructor()
            r1 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r5 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r5)
            androidx.compose.runtime.Applier r1 = r3.getApplier()
            boolean r1 = r1 instanceof androidx.compose.runtime.Applier
            if (r1 != 0) goto L104
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L104:
            r3.startReusableNode()
            boolean r1 = r3.getInserting()
            if (r1 == 0) goto L111
            r3.createNode(r13)
            goto L114
        L111:
            r3.useNode()
        L114:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r10, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r12, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r6 = r1.getInserting()
            if (r6 != 0) goto L144
            java.lang.Object r6 = r1.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r10)
            if (r6 != 0) goto L152
        L144:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)
            r1.updateRememberedValue(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r11)
            r1.apply(r6, r5)
        L152:
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r0, r5)
            r0 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r1 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            r0 = 1243392968(0x4a1cabc8, float:2566898.0)
            java.lang.String r1 = "C1619@74785L92:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            r0 = 594298678(0x236c4736, float:1.2808665E-17)
            r3.startReplaceGroup(r0)
            java.lang.String r0 = "1614@74573L5,1615@74677L89,1615@74591L175"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r0)
            if (r2 == 0) goto L1a6
            androidx.compose.material3.tokens.DatePickerModalTokens r0 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getHeaderSupportingTextFont()
            r1 = 6
            androidx.compose.ui.text.TextStyle r12 = androidx.compose.material3.TypographyKt.getValue(r0, r3, r1)
            androidx.compose.material3.DatePickerKt$DatePickerHeader$1$1 r0 = new androidx.compose.material3.DatePickerKt$DatePickerHeader$1$1
            r0.<init>(r2)
            r1 = 54
            r5 = 1936268514(0x73691ce2, float:1.8469101E31)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r6, r0, r3, r1)
            r13 = r0
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            int r0 = r4 >> 6
            r0 = r0 & 14
            r0 = r0 | 384(0x180, float:5.38E-43)
            r10 = r19
            r14 = r3
            r15 = r0
            androidx.compose.material3.internal.ProvideContentColorTextStyleKt.m2583ProvideContentColorTextStyle3JVO9M(r10, r12, r13, r14, r15)
        L1a6:
            r3.endReplaceGroup()
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r21)
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r1)
            int r1 = androidx.compose.runtime.ProvidedValue.$stable
            int r4 = r4 >> 12
            r4 = r4 & 112(0x70, float:1.57E-43)
            r1 = r1 | r4
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r8, r3, r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1da
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1da:
            androidx.compose.runtime.ScopeUpdateScope r10 = r3.endRestartGroup()
            if (r10 == 0) goto L1f9
            androidx.compose.material3.DatePickerKt$DatePickerHeader$2 r11 = new androidx.compose.material3.DatePickerKt$DatePickerHeader$2
            r0 = r11
            r1 = r17
            r2 = r18
            r3 = r19
            r5 = r21
            r7 = r23
            r8 = r24
            r9 = r26
            r0.<init>(r1, r2, r3, r5, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L1f9:
            return
    }

    /* renamed from: DatePickerState-sHin3Bw  reason: not valid java name */
    public static final androidx.compose.material3.DatePickerState m1707DatePickerStatesHin3Bw(java.util.Locale r9, java.lang.Long r10, java.lang.Long r11, kotlin.ranges.IntRange r12, int r13, androidx.compose.material3.SelectableDates r14) {
            androidx.compose.material3.DatePickerStateImpl r8 = new androidx.compose.material3.DatePickerStateImpl
            r7 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.material3.DatePickerState r8 = (androidx.compose.material3.DatePickerState) r8
            return r8
    }

    /* renamed from: DatePickerState-sHin3Bw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.DatePickerState m1708DatePickerStatesHin3Bw$default(java.util.Locale r3, java.lang.Long r4, java.lang.Long r5, kotlin.ranges.IntRange r6, int r7, androidx.compose.material3.SelectableDates r8, int r9, java.lang.Object r10) {
            r10 = r9 & 2
            if (r10 == 0) goto L5
            r4 = 0
        L5:
            r10 = r9 & 4
            if (r10 == 0) goto Lb
            r10 = r4
            goto Lc
        Lb:
            r10 = r5
        Lc:
            r5 = r9 & 8
            if (r5 == 0) goto L16
            androidx.compose.material3.DatePickerDefaults r5 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            kotlin.ranges.IntRange r6 = r5.getYearRange()
        L16:
            r0 = r6
            r5 = r9 & 16
            if (r5 == 0) goto L21
            androidx.compose.material3.DisplayMode$Companion r5 = androidx.compose.material3.DisplayMode.Companion
            int r7 = r5.m1749getPickerjFl4v0()
        L21:
            r1 = r7
            r5 = r9 & 32
            if (r5 == 0) goto L2c
            androidx.compose.material3.DatePickerDefaults r5 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            androidx.compose.material3.SelectableDates r8 = r5.getAllDates()
        L2c:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.material3.DatePickerState r3 = m1707DatePickerStatesHin3Bw(r5, r6, r7, r8, r9, r10)
            return r3
    }

    private static final void Day(androidx.compose.ui.Modifier r26, boolean r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, boolean r29, boolean r30, boolean r31, boolean r32, java.lang.String r33, androidx.compose.material3.DatePickerColors r34, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r35, androidx.compose.runtime.Composer r36, int r37) {
            r1 = r26
            r0 = r27
            r13 = r31
            r9 = r33
            r10 = r35
            r14 = r37
            r2 = -1434777861(0xffffffffaa7b06fb, float:-2.22957E-13)
            r3 = r36
            androidx.compose.runtime.Composer r12 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(Day)P(6,8,7!1,4,9,5,3)1931@87580L114,1936@87780L5,1939@87839L83,1943@88006L190,1959@88508L319,1922@87151L1676:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r3)
            r3 = r14 & 6
            if (r3 != 0) goto L29
            boolean r3 = r12.changed(r1)
            if (r3 == 0) goto L26
            r3 = 4
            goto L27
        L26:
            r3 = 2
        L27:
            r3 = r3 | r14
            goto L2a
        L29:
            r3 = r14
        L2a:
            r4 = r14 & 48
            if (r4 != 0) goto L3a
            boolean r4 = r12.changed(r0)
            if (r4 == 0) goto L37
            r4 = 32
            goto L39
        L37:
            r4 = 16
        L39:
            r3 = r3 | r4
        L3a:
            r4 = r14 & 384(0x180, float:5.38E-43)
            r11 = r28
            if (r4 != 0) goto L4c
            boolean r4 = r12.changedInstance(r11)
            if (r4 == 0) goto L49
            r4 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r4 = 128(0x80, float:1.8E-43)
        L4b:
            r3 = r3 | r4
        L4c:
            r4 = r14 & 3072(0xc00, float:4.305E-42)
            r15 = r29
            if (r4 != 0) goto L5e
            boolean r4 = r12.changed(r15)
            if (r4 == 0) goto L5b
            r4 = 2048(0x800, float:2.87E-42)
            goto L5d
        L5b:
            r4 = 1024(0x400, float:1.435E-42)
        L5d:
            r3 = r3 | r4
        L5e:
            r4 = r14 & 24576(0x6000, float:3.4438E-41)
            r8 = r30
            if (r4 != 0) goto L70
            boolean r4 = r12.changed(r8)
            if (r4 == 0) goto L6d
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L6f
        L6d:
            r4 = 8192(0x2000, float:1.148E-41)
        L6f:
            r3 = r3 | r4
        L70:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r14
            if (r4 != 0) goto L81
            boolean r4 = r12.changed(r13)
            if (r4 == 0) goto L7e
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L80
        L7e:
            r4 = 65536(0x10000, float:9.1835E-41)
        L80:
            r3 = r3 | r4
        L81:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r14
            r7 = r32
            if (r4 != 0) goto L94
            boolean r4 = r12.changed(r7)
            if (r4 == 0) goto L91
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto L93
        L91:
            r4 = 524288(0x80000, float:7.34684E-40)
        L93:
            r3 = r3 | r4
        L94:
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r14
            if (r4 != 0) goto La5
            boolean r4 = r12.changed(r9)
            if (r4 == 0) goto La2
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto La4
        La2:
            r4 = 4194304(0x400000, float:5.877472E-39)
        La4:
            r3 = r3 | r4
        La5:
            r4 = 100663296(0x6000000, float:2.4074124E-35)
            r4 = r4 & r14
            r6 = r34
            if (r4 != 0) goto Lb8
            boolean r4 = r12.changed(r6)
            if (r4 == 0) goto Lb5
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb7
        Lb5:
            r4 = 33554432(0x2000000, float:9.403955E-38)
        Lb7:
            r3 = r3 | r4
        Lb8:
            r4 = 805306368(0x30000000, float:4.656613E-10)
            r4 = r4 & r14
            if (r4 != 0) goto Lc9
            boolean r4 = r12.changedInstance(r10)
            if (r4 == 0) goto Lc6
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lc8
        Lc6:
            r4 = 268435456(0x10000000, float:2.524355E-29)
        Lc8:
            r3 = r3 | r4
        Lc9:
            r4 = r3
            r3 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r3 & r4
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r5) goto Le1
            boolean r3 = r12.getSkipping()
            if (r3 != 0) goto Lda
            goto Le1
        Lda:
            r12.skipToGroupEnd()
            r25 = r12
            goto L1da
        Le1:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Led
            r3 = -1
            java.lang.String r5 = "androidx.compose.material3.Day (DatePicker.kt:1921)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r4, r3, r5)
        Led:
            r2 = 67481739(0x405b08b, float:1.571514E-36)
            java.lang.String r3 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r3)
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r4
            r5 = 1
            r3 = 8388608(0x800000, float:1.1754944E-38)
            if (r2 != r3) goto Lff
            r2 = r5
            goto L100
        Lff:
            r2 = 0
        L100:
            java.lang.Object r3 = r12.rememberedValue()
            if (r2 != 0) goto L10e
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L119
        L10e:
            androidx.compose.material3.DatePickerKt$Day$1$1 r2 = new androidx.compose.material3.DatePickerKt$Day$1$1
            r2.<init>(r9)
            r3 = r2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r12.updateRememberedValue(r3)
        L119:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r1, r5, r3)
            androidx.compose.material3.tokens.DatePickerModalTokens r2 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r2 = r2.getDateContainerShape()
            r3 = 6
            androidx.compose.ui.graphics.Shape r20 = androidx.compose.material3.ShapesKt.getValue(r2, r12, r3)
            int r3 = r4 >> 3
            r2 = r3 & 14
            int r17 = r4 >> 9
            r17 = r17 & 112(0x70, float:1.57E-43)
            r2 = r2 | r17
            r5 = r3 & 896(0x380, float:1.256E-42)
            r2 = r2 | r5
            int r5 = r4 >> 15
            r1 = r5 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            r2 = r34
            r9 = r3
            r3 = r27
            r17 = r4
            r4 = r30
            r18 = r5
            r11 = 1
            r5 = r29
            r6 = r12
            r7 = r1
            androidx.compose.runtime.State r1 = r2.dayContainerColor$material3_release(r3, r4, r5, r6, r7)
            java.lang.Object r1 = r1.getValue()
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r21 = r1.m3850unboximpl()
            r1 = r18 & 14
            r2 = r17 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            int r2 = r17 >> 12
            r3 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r3
            r3 = r9 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r3
            r1 = r1 | r2
            r2 = r34
            r3 = r31
            r4 = r27
            r5 = r32
            r6 = r30
            r7 = r12
            r8 = r1
            androidx.compose.runtime.State r1 = r2.dayContentColor$material3_release(r3, r4, r5, r6, r7, r8)
            java.lang.Object r1 = r1.getValue()
            androidx.compose.ui.graphics.Color r1 = (androidx.compose.ui.graphics.Color) r1
            long r23 = r1.m3850unboximpl()
            if (r13 == 0) goto L19c
            if (r0 != 0) goto L19c
            androidx.compose.material3.tokens.DatePickerModalTokens r1 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            float r1 = r1.m2826getDateTodayContainerOutlineWidthD9Ej5fM()
            long r2 = r34.m1697getTodayDateBorderColor0d7_KjU()
            androidx.compose.foundation.BorderStroke r1 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r1, r2)
            goto L19d
        L19c:
            r1 = 0
        L19d:
            androidx.compose.material3.DatePickerKt$Day$2 r2 = new androidx.compose.material3.DatePickerKt$Day$2
            r2.<init>(r10)
            r3 = 54
            r4 = -2031780827(0xffffffff86e57c25, float:-8.632264E-35)
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r11, r2, r12, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r15 = r2
            r2 = r9 & 7294(0x1c7e, float:1.0221E-41)
            r17 = r2
            r18 = 48
            r19 = 1408(0x580, float:1.973E-42)
            r11 = 0
            r2 = 0
            r25 = r12
            r12 = r2
            r2 = 0
            r14 = r2
            r2 = r27
            r3 = r28
            r4 = r16
            r5 = r30
            r6 = r20
            r7 = r21
            r9 = r23
            r13 = r1
            r16 = r25
            androidx.compose.material3.SurfaceKt.m2224Surfaced85dljk(r2, r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1da
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1da:
            androidx.compose.runtime.ScopeUpdateScope r12 = r25.endRestartGroup()
            if (r12 == 0) goto L201
            androidx.compose.material3.DatePickerKt$Day$3 r13 = new androidx.compose.material3.DatePickerKt$Day$3
            r0 = r13
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r9 = r34
            r10 = r35
            r11 = r37
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L201:
            return
    }

    /* renamed from: DisplayModeToggleButton-tER2X8s  reason: not valid java name */
    public static final void m1709DisplayModeToggleButtontER2X8s(androidx.compose.ui.Modifier r10, int r11, kotlin.jvm.functions.Function1<? super androidx.compose.material3.DisplayMode, kotlin.Unit> r12, androidx.compose.runtime.Composer r13, int r14) {
            r0 = 1393846115(0x53146763, float:6.373897E11)
            androidx.compose.runtime.Composer r13 = r13.startRestartGroup(r0)
            java.lang.String r1 = "C(DisplayModeToggleButton)P(1,0:c#material3.DisplayMode):DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r14 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r13.changed(r10)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r14
            goto L1c
        L1b:
            r1 = r14
        L1c:
            r2 = r14 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r13.changed(r11)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r14 & 384(0x180, float:5.38E-43)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L3d
            boolean r2 = r13.changedInstance(r12)
            if (r2 == 0) goto L3a
            r2 = r3
            goto L3c
        L3a:
            r2 = 128(0x80, float:1.8E-43)
        L3c:
            r1 = r1 | r2
        L3d:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r4 = 146(0x92, float:2.05E-43)
            if (r2 != r4) goto L4f
            boolean r2 = r13.getSkipping()
            if (r2 != 0) goto L4a
            goto L4f
        L4a:
            r13.skipToGroupEnd()
            goto L113
        L4f:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L5b
            r2 = -1
            java.lang.String r4 = "androidx.compose.material3.DisplayModeToggleButton (DatePicker.kt:1355)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r4)
        L5b:
            androidx.compose.material3.DisplayMode$Companion r0 = androidx.compose.material3.DisplayMode.Companion
            int r0 = r0.m1749getPickerjFl4v0()
            boolean r0 = androidx.compose.material3.DisplayMode.m1744equalsimpl0(r11, r0)
            r2 = 196608(0x30000, float:2.75506E-40)
            r4 = 1
            r5 = 0
            java.lang.String r6 = "CC(remember):DatePicker.kt#9igjgp"
            if (r0 == 0) goto Lbc
            r0 = -411460444(0xffffffffe7799ca4, float:-1.17875876E24)
            r13.startReplaceGroup(r0)
            java.lang.String r0 = "1357@63035L42,1357@63014L262"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r0)
            r0 = -428914158(0xffffffffe66f4a12, float:-2.8250299E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r6)
            r0 = r1 & 896(0x380, float:1.256E-42)
            if (r0 != r3) goto L83
            goto L84
        L83:
            r4 = r5
        L84:
            java.lang.Object r0 = r13.rememberedValue()
            if (r4 != 0) goto L92
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto L9c
        L92:
            androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$1$1 r0 = new androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$1$1
            r0.<init>(r12)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r13.updateRememberedValue(r0)
        L9c:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.material3.ComposableSingletons$DatePickerKt r3 = androidx.compose.material3.ComposableSingletons$DatePickerKt.INSTANCE
            kotlin.jvm.functions.Function2 r6 = r3.m1640getLambda1$material3_release()
            int r1 = r1 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r8 = r1 | r2
            r9 = 28
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r0
            r2 = r10
            r7 = r13
            androidx.compose.material3.IconButtonKt.IconButton(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r13.endReplaceGroup()
            goto L10a
        Lbc:
            r0 = -411178437(0xffffffffe77dea3b, float:-1.1990795E24)
            r13.startReplaceGroup(r0)
            java.lang.String r0 = "1364@63319L43,1364@63298L271"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r0)
            r0 = -428905069(0xffffffffe66f6d93, float:-2.8266672E23)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r6)
            r0 = r1 & 896(0x380, float:1.256E-42)
            if (r0 != r3) goto Ld2
            goto Ld3
        Ld2:
            r4 = r5
        Ld3:
            java.lang.Object r0 = r13.rememberedValue()
            if (r4 != 0) goto Le1
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto Leb
        Le1:
            androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$2$1 r0 = new androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$2$1
            r0.<init>(r12)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r13.updateRememberedValue(r0)
        Leb:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.material3.ComposableSingletons$DatePickerKt r3 = androidx.compose.material3.ComposableSingletons$DatePickerKt.INSTANCE
            kotlin.jvm.functions.Function2 r6 = r3.m1641getLambda2$material3_release()
            int r1 = r1 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r8 = r1 | r2
            r9 = 28
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r0
            r2 = r10
            r7 = r13
            androidx.compose.material3.IconButtonKt.IconButton(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r13.endReplaceGroup()
        L10a:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L113
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L113:
            androidx.compose.runtime.ScopeUpdateScope r13 = r13.endRestartGroup()
            if (r13 == 0) goto L123
            androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$3 r0 = new androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$3
            r0.<init>(r10, r11, r12, r14)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13.updateScope(r0)
        L123:
            return
    }

    private static final void HorizontalMonthsList(androidx.compose.foundation.lazy.LazyListState r17, java.lang.Long r18, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r20, androidx.compose.material3.internal.CalendarModel r21, kotlin.ranges.IntRange r22, androidx.compose.material3.DatePickerFormatter r23, androidx.compose.material3.SelectableDates r24, androidx.compose.material3.DatePickerColors r25, androidx.compose.runtime.Composer r26, int r27) {
            r11 = r17
            r12 = r21
            r13 = r22
            r14 = r23
            r15 = r27
            r0 = -1994757941(0xffffffff891a68cb, float:-1.858635E-33)
            r1 = r26
            androidx.compose.runtime.Composer r10 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(HorizontalMonthsList)P(3,7,4,5!1,8,2,6)1639@75443L158,1645@75663L5,1645@75670L1365,1645@75606L1429,1676@77071L228,1676@77041L258:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r15 & 6
            if (r1 != 0) goto L27
            boolean r1 = r10.changed(r11)
            if (r1 == 0) goto L24
            r1 = 4
            goto L25
        L24:
            r1 = 2
        L25:
            r1 = r1 | r15
            goto L28
        L27:
            r1 = r15
        L28:
            r2 = r15 & 48
            r8 = r18
            if (r2 != 0) goto L3a
            boolean r2 = r10.changed(r8)
            if (r2 == 0) goto L37
            r2 = 32
            goto L39
        L37:
            r2 = 16
        L39:
            r1 = r1 | r2
        L3a:
            r2 = r15 & 384(0x180, float:5.38E-43)
            r7 = r19
            if (r2 != 0) goto L4c
            boolean r2 = r10.changedInstance(r7)
            if (r2 == 0) goto L49
            r2 = 256(0x100, float:3.59E-43)
            goto L4b
        L49:
            r2 = 128(0x80, float:1.8E-43)
        L4b:
            r1 = r1 | r2
        L4c:
            r2 = r15 & 3072(0xc00, float:4.305E-42)
            r5 = r20
            if (r2 != 0) goto L5e
            boolean r2 = r10.changedInstance(r5)
            if (r2 == 0) goto L5b
            r2 = 2048(0x800, float:2.87E-42)
            goto L5d
        L5b:
            r2 = 1024(0x400, float:1.435E-42)
        L5d:
            r1 = r1 | r2
        L5e:
            r2 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto L6e
            boolean r2 = r10.changedInstance(r12)
            if (r2 == 0) goto L6b
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L6d
        L6b:
            r2 = 8192(0x2000, float:1.148E-41)
        L6d:
            r1 = r1 | r2
        L6e:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r15
            if (r2 != 0) goto L7f
            boolean r2 = r10.changedInstance(r13)
            if (r2 == 0) goto L7c
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L7e
        L7c:
            r2 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r1 = r1 | r2
        L7f:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r15
            if (r2 != 0) goto L9a
            r2 = 2097152(0x200000, float:2.938736E-39)
            r2 = r2 & r15
            if (r2 != 0) goto L8e
            boolean r2 = r10.changed(r14)
            goto L92
        L8e:
            boolean r2 = r10.changedInstance(r14)
        L92:
            if (r2 == 0) goto L97
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L99
        L97:
            r2 = 524288(0x80000, float:7.34684E-40)
        L99:
            r1 = r1 | r2
        L9a:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 & r15
            r4 = r24
            if (r2 != 0) goto Lad
            boolean r2 = r10.changed(r4)
            if (r2 == 0) goto Laa
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto Lac
        Laa:
            r2 = 4194304(0x400000, float:5.877472E-39)
        Lac:
            r1 = r1 | r2
        Lad:
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 & r15
            r3 = r25
            if (r2 != 0) goto Lc0
            boolean r2 = r10.changed(r3)
            if (r2 == 0) goto Lbd
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbf
        Lbd:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        Lbf:
            r1 = r1 | r2
        Lc0:
            r2 = r1
            r1 = 38347923(0x2492493, float:1.4777644E-37)
            r1 = r1 & r2
            r6 = 38347922(0x2492492, float:1.4777643E-37)
            if (r1 != r6) goto Ld9
            boolean r1 = r10.getSkipping()
            if (r1 != 0) goto Ld1
            goto Ld9
        Ld1:
            r10.skipToGroupEnd()
            r2 = r11
            r7 = r13
            r13 = r10
            goto L1ac
        Ld9:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Le5
            r1 = -1
            java.lang.String r6 = "androidx.compose.material3.HorizontalMonthsList (DatePicker.kt:1636)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r6)
        Le5:
            androidx.compose.material3.internal.CalendarDate r6 = r21.getToday()
            r0 = -1217547306(0xffffffffb76db3d6, float:-1.4168172E-5)
            java.lang.String r1 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            boolean r0 = r10.changed(r13)
            java.lang.Object r9 = r10.rememberedValue()
            r14 = 1
            if (r0 != 0) goto L104
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r9 != r0) goto L10f
        L104:
            int r0 = r22.getFirst()
            androidx.compose.material3.internal.CalendarMonth r9 = r12.getMonth(r0, r14)
            r10.updateRememberedValue(r9)
        L10f:
            androidx.compose.material3.internal.CalendarMonth r9 = (androidx.compose.material3.internal.CalendarMonth) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            androidx.compose.material3.tokens.DatePickerModalTokens r0 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getDateLabelTextFont()
            r14 = 6
            androidx.compose.ui.text.TextStyle r14 = androidx.compose.material3.TypographyKt.getValue(r0, r10, r14)
            androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1 r0 = new androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1
            r16 = r0
            r15 = r1
            r1 = r17
            r11 = r2
            r2 = r22
            r3 = r21
            r4 = r9
            r5 = r19
            r9 = 2048(0x800, float:2.87E-42)
            r7 = r18
            r8 = r23
            r13 = 4
            r9 = r24
            r13 = r10
            r10 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = 54
            r1 = 1504086906(0x59a68b7a, float:5.8597753E15)
            r2 = r16
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r3, r2, r13, r0)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = 48
            androidx.compose.material3.TextKt.ProvideTextStyle(r14, r0, r13, r1)
            r0 = -1217495140(0xffffffffb76e7f9c, float:-1.4215617E-5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r15)
            r6 = r11 & 14
            r0 = 0
            r1 = 4
            if (r6 != r1) goto L15e
            r1 = r3
            goto L15f
        L15e:
            r1 = r0
        L15f:
            r2 = r11 & 7168(0x1c00, float:1.0045E-41)
            r4 = 2048(0x800, float:2.87E-42)
            if (r2 != r4) goto L167
            r14 = r3
            goto L168
        L167:
            r14 = r0
        L168:
            r0 = r1 | r14
            boolean r1 = r13.changedInstance(r12)
            r0 = r0 | r1
            r7 = r22
            boolean r1 = r13.changedInstance(r7)
            r0 = r0 | r1
            java.lang.Object r1 = r13.rememberedValue()
            if (r0 != 0) goto L184
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L199
        L184:
            androidx.compose.material3.DatePickerKt$HorizontalMonthsList$2$1 r8 = new androidx.compose.material3.DatePickerKt$HorizontalMonthsList$2$1
            r5 = 0
            r0 = r8
            r1 = r17
            r2 = r20
            r3 = r21
            r4 = r22
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r8
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r13.updateRememberedValue(r1)
        L199:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r2 = r17
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r2, r1, r13, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1ac
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ac:
            androidx.compose.runtime.ScopeUpdateScope r11 = r13.endRestartGroup()
            if (r11 == 0) goto L1d1
            androidx.compose.material3.DatePickerKt$HorizontalMonthsList$3 r13 = new androidx.compose.material3.DatePickerKt$HorizontalMonthsList$3
            r0 = r13
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r11.updateScope(r13)
        L1d1:
            return
    }

    public static final void Month(androidx.compose.material3.internal.CalendarMonth r39, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r40, long r41, java.lang.Long r43, java.lang.Long r44, androidx.compose.material3.SelectedRangeInfo r45, androidx.compose.material3.DatePickerFormatter r46, androidx.compose.material3.SelectableDates r47, androidx.compose.material3.DatePickerColors r48, androidx.compose.runtime.Composer r49, int r50) {
            r2 = r40
            r3 = r41
            r5 = r43
            r6 = r44
            r7 = r45
            r8 = r46
            r9 = r47
            r1 = r48
            r0 = r50
            r10 = -1912870997(0xffffffff8dfbe7ab, float:-1.5524841E-30)
            r11 = r49
            androidx.compose.runtime.Composer r15 = r11.startRestartGroup(r10)
            java.lang.String r11 = "C(Month)P(3,4,8,7,2,5,1,6)1773@80392L15,1775@80434L5256:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r11)
            r11 = r0 & 6
            r13 = r39
            if (r11 != 0) goto L31
            boolean r11 = r15.changed(r13)
            if (r11 == 0) goto L2e
            r11 = 4
            goto L2f
        L2e:
            r11 = 2
        L2f:
            r11 = r11 | r0
            goto L32
        L31:
            r11 = r0
        L32:
            r12 = r0 & 48
            if (r12 != 0) goto L42
            boolean r12 = r15.changedInstance(r2)
            if (r12 == 0) goto L3f
            r12 = 32
            goto L41
        L3f:
            r12 = 16
        L41:
            r11 = r11 | r12
        L42:
            r12 = r0 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L52
            boolean r12 = r15.changed(r3)
            if (r12 == 0) goto L4f
            r12 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r12 = 128(0x80, float:1.8E-43)
        L51:
            r11 = r11 | r12
        L52:
            r12 = r0 & 3072(0xc00, float:4.305E-42)
            if (r12 != 0) goto L62
            boolean r12 = r15.changed(r5)
            if (r12 == 0) goto L5f
            r12 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r12 = 1024(0x400, float:1.435E-42)
        L61:
            r11 = r11 | r12
        L62:
            r12 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L72
            boolean r12 = r15.changed(r6)
            if (r12 == 0) goto L6f
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r12 = 8192(0x2000, float:1.148E-41)
        L71:
            r11 = r11 | r12
        L72:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r0
            if (r12 != 0) goto L83
            boolean r12 = r15.changed(r7)
            if (r12 == 0) goto L80
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L82
        L80:
            r12 = 65536(0x10000, float:9.1835E-41)
        L82:
            r11 = r11 | r12
        L83:
            r12 = 1572864(0x180000, float:2.204052E-39)
            r12 = r12 & r0
            if (r12 != 0) goto L9e
            r12 = 2097152(0x200000, float:2.938736E-39)
            r12 = r12 & r0
            if (r12 != 0) goto L92
            boolean r12 = r15.changed(r8)
            goto L96
        L92:
            boolean r12 = r15.changedInstance(r8)
        L96:
            if (r12 == 0) goto L9b
            r12 = 1048576(0x100000, float:1.469368E-39)
            goto L9d
        L9b:
            r12 = 524288(0x80000, float:7.34684E-40)
        L9d:
            r11 = r11 | r12
        L9e:
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r12 = r12 & r0
            if (r12 != 0) goto Laf
            boolean r12 = r15.changed(r9)
            if (r12 == 0) goto Lac
            r12 = 8388608(0x800000, float:1.1754944E-38)
            goto Lae
        Lac:
            r12 = 4194304(0x400000, float:5.877472E-39)
        Lae:
            r11 = r11 | r12
        Laf:
            r12 = 100663296(0x6000000, float:2.4074124E-35)
            r12 = r12 & r0
            if (r12 != 0) goto Lc0
            boolean r12 = r15.changed(r1)
            if (r12 == 0) goto Lbd
            r12 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbf
        Lbd:
            r12 = 33554432(0x2000000, float:9.403955E-38)
        Lbf:
            r11 = r11 | r12
        Lc0:
            r12 = r11
            r11 = 38347923(0x2492493, float:1.4777644E-37)
            r11 = r11 & r12
            r14 = 38347922(0x2492492, float:1.4777643E-37)
            if (r11 != r14) goto Ld8
            boolean r11 = r15.getSkipping()
            if (r11 != 0) goto Ld1
            goto Ld8
        Ld1:
            r15.skipToGroupEnd()
            r7 = r9
            r5 = r15
            goto L5aa
        Ld8:
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto Le7
            r11 = -1
            java.lang.String r14 = "androidx.compose.material3.Month (DatePicker.kt:1762)"
            r10 = -1912870997(0xffffffff8dfbe7ab, float:-1.5524841E-30)
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r12, r11, r14)
        Le7:
            r10 = 1821406531(0x6c907543, float:1.3971126E27)
            r15.startReplaceGroup(r10)
            java.lang.String r10 = "1765@80175L143"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r10)
            r22 = 234881024(0xe000000, float:1.5777218E-30)
            r23 = 458752(0x70000, float:6.42848E-40)
            java.lang.String r10 = "CC(remember):DatePicker.kt#9igjgp"
            if (r7 == 0) goto L13c
            androidx.compose.ui.Modifier$Companion r16 = androidx.compose.ui.Modifier.Companion
            r14 = r16
            androidx.compose.ui.Modifier r14 = (androidx.compose.ui.Modifier) r14
            r11 = 1821408684(0x6c907dac, float:1.3974303E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r11, r10)
            r11 = r12 & r23
            r0 = 131072(0x20000, float:1.83671E-40)
            if (r11 != r0) goto L10e
            r0 = 1
            goto L10f
        L10e:
            r0 = 0
        L10f:
            r11 = r12 & r22
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            if (r11 != r13) goto L117
            r11 = 1
            goto L118
        L117:
            r11 = 0
        L118:
            r0 = r0 | r11
            java.lang.Object r11 = r15.rememberedValue()
            if (r0 != 0) goto L127
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r11 != r0) goto L132
        L127:
            androidx.compose.material3.DatePickerKt$Month$rangeSelectionDrawModifier$1$1 r0 = new androidx.compose.material3.DatePickerKt$Month$rangeSelectionDrawModifier$1$1
            r0.<init>(r7, r1)
            r11 = r0
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r15.updateRememberedValue(r11)
        L132:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.DrawModifierKt.drawWithContent(r14, r11)
            goto L140
        L13c:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        L140:
            r15.endReplaceGroup()
            r11 = 0
            java.util.Locale r14 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r15, r11)
            androidx.compose.ui.Modifier$Companion r11 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r11 = (androidx.compose.ui.Modifier) r11
            float r13 = androidx.compose.material3.DatePickerKt.RecommendedSizeForAccessibility
            r1 = 6
            r18 = r14
            float r14 = (float) r1
            float r13 = r13 * r14
            float r13 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r13)
            androidx.compose.ui.Modifier r11 = androidx.compose.foundation.layout.SizeKt.m715requiredHeight3ABfNKs(r11, r13)
            androidx.compose.ui.Modifier r0 = r11.then(r0)
            androidx.compose.foundation.layout.Arrangement r11 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r11 = r11.getSpaceEvenly()
            androidx.compose.foundation.layout.Arrangement$Vertical r11 = (androidx.compose.foundation.layout.Arrangement.Vertical) r11
            r13 = -483455358(0xffffffffe32f0e82, float:-3.2292256E21)
            java.lang.String r14 = "CC(Column)P(2,3,1)85@4251L61,86@4317L133:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r13, r14)
            androidx.compose.ui.Alignment$Companion r13 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r13 = r13.getStart()
            androidx.compose.ui.layout.MeasurePolicy r11 = androidx.compose.foundation.layout.ColumnKt.columnMeasurePolicy(r11, r13, r15, r1)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r13 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r14, r13)
            r14 = 0
            int r24 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r14)
            androidx.compose.runtime.CompositionLocalMap r14 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r25 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r1 = r25.getConstructor()
            r9 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r2 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r9, r2)
            androidx.compose.runtime.Applier r9 = r15.getApplier()
            boolean r9 = r9 instanceof androidx.compose.runtime.Applier
            if (r9 != 0) goto L1a7
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1a7:
            r15.startReusableNode()
            boolean r9 = r15.getInserting()
            if (r9 == 0) goto L1b4
            r15.createNode(r1)
            goto L1b7
        L1b4:
            r15.useNode()
        L1b7:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r11, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r14, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetCompositeKeyHash()
            boolean r11 = r1.getInserting()
            if (r11 != 0) goto L1e7
            java.lang.Object r11 = r1.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r24)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r14)
            if (r11 != 0) goto L1f5
        L1e7:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r24)
            r1.updateRememberedValue(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r24)
            r1.apply(r11, r9)
        L1f5:
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r9 = r9.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r0, r9)
            r0 = -384862393(0xffffffffe90f7747, float:-1.0839979E25)
            java.lang.String r1 = "C87@4365L9:Column.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            androidx.compose.foundation.layout.ColumnScopeInstance r0 = androidx.compose.foundation.layout.ColumnScopeInstance.INSTANCE
            androidx.compose.foundation.layout.ColumnScope r0 = (androidx.compose.foundation.layout.ColumnScope) r0
            r0 = 1402700144(0x539b8170, float:1.335783E12)
            java.lang.String r1 = "C:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            r0 = -647488269(0xffffffffd9681cf3, float:-4.0833765E15)
            r15.startReplaceGroup(r0)
            java.lang.String r0 = "*1782@80726L4948"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r0)
            r0 = 0
            r9 = 6
            r11 = 0
        L220:
            if (r0 >= r9) goto L589
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            r14 = 0
            r24 = r0
            r0 = 0
            r8 = 1
            androidx.compose.ui.Modifier r9 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r9, r14, r8, r0)
            androidx.compose.foundation.layout.Arrangement r14 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r14 = r14.getSpaceEvenly()
            androidx.compose.foundation.layout.Arrangement$Horizontal r14 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r14
            androidx.compose.ui.Alignment$Companion r20 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r8 = r20.getCenterVertically()
            r0 = 693286680(0x2952b718, float:4.6788176E-14)
            r20 = r11
            java.lang.String r11 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r11)
            r0 = 54
            androidx.compose.ui.layout.MeasurePolicy r8 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r14, r8, r15, r0)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r14, r13)
            r11 = 0
            int r16 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r11)
            androidx.compose.runtime.CompositionLocalMap r11 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r9 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r9)
            androidx.compose.ui.node.ComposeUiNode$Companion r28 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r14 = r28.getConstructor()
            r0 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r2)
            androidx.compose.runtime.Applier r0 = r15.getApplier()
            boolean r0 = r0 instanceof androidx.compose.runtime.Applier
            if (r0 != 0) goto L277
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L277:
            r15.startReusableNode()
            boolean r0 = r15.getInserting()
            if (r0 == 0) goto L284
            r15.createNode(r14)
            goto L287
        L284:
            r15.useNode()
        L287:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r8, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r11, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetCompositeKeyHash()
            boolean r11 = r0.getInserting()
            if (r11 != 0) goto L2b7
            java.lang.Object r11 = r0.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r16)
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r14)
            if (r11 != 0) goto L2c5
        L2b7:
            java.lang.Integer r11 = java.lang.Integer.valueOf(r16)
            r0.updateRememberedValue(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r16)
            r0.apply(r11, r8)
        L2c5:
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r9, r8)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r8 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r8)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r0 = 1553857275(0x5c9dfafb, float:3.5574022E17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r0, r1)
            r0 = -88422904(0xfffffffffabac608, float:-4.848919E35)
            r15.startReplaceGroup(r0)
            java.lang.String r0 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r0)
            r9 = r20
            r8 = 0
        L2ee:
            r11 = 7
            if (r8 >= r11) goto L545
            int r11 = r39.getDaysFromStartOfWeekToFirstOfMonth()
            if (r9 < r11) goto L4ed
            int r11 = r39.getDaysFromStartOfWeekToFirstOfMonth()
            int r14 = r39.getNumberOfDays()
            int r11 = r11 + r14
            if (r9 < r11) goto L304
            goto L4ed
        L304:
            r11 = 1554536112(0x5ca856b0, float:3.7906488E17)
            r15.startReplaceGroup(r11)
            java.lang.String r11 = "1822@82897L365,1838@83755L39,1844@84162L550,1862@85212L376,1835@83586L2002"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r11)
            int r11 = r39.getDaysFromStartOfWeekToFirstOfMonth()
            int r14 = r9 - r11
            long r30 = r39.getStartUtcTimeMillis()
            r33 = r0
            r32 = r1
            long r0 = (long) r14
            r34 = 86400000(0x5265c00, double:4.2687272E-316)
            long r0 = r0 * r34
            long r0 = r30 + r0
            int r11 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r11 != 0) goto L32c
            r20 = 1
            goto L32e
        L32c:
            r20 = 0
        L32e:
            if (r5 != 0) goto L331
            goto L33c
        L331:
            long r30 = r43.longValue()
            int r11 = (r0 > r30 ? 1 : (r0 == r30 ? 0 : -1))
            if (r11 != 0) goto L33c
            r30 = 1
            goto L33e
        L33c:
            r30 = 0
        L33e:
            if (r6 != 0) goto L341
            goto L34c
        L341:
            long r34 = r44.longValue()
            int r11 = (r0 > r34 ? 1 : (r0 == r34 ? 0 : -1))
            if (r11 != 0) goto L34c
            r31 = 1
            goto L34e
        L34c:
            r31 = 0
        L34e:
            r11 = -88387804(0xfffffffffabb4f24, float:-4.8628234E35)
            r15.startReplaceGroup(r11)
            java.lang.String r11 = "1810@82233L435"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r11)
            if (r7 == 0) goto L3c1
            r11 = -88385906(0xfffffffffabb568e, float:-4.8635753E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r11, r10)
            r11 = r12 & r23
            r34 = r2
            r2 = 131072(0x20000, float:1.83671E-40)
            if (r11 != r2) goto L36b
            r11 = 1
            goto L36c
        L36b:
            r11 = 0
        L36c:
            boolean r16 = r15.changed(r0)
            r11 = r11 | r16
            java.lang.Object r2 = r15.rememberedValue()
            if (r11 != 0) goto L384
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r2 != r11) goto L381
            goto L384
        L381:
            r3 = 0
            r11 = 2
            goto L3b1
        L384:
            if (r5 == 0) goto L38b
            long r35 = r43.longValue()
            goto L390
        L38b:
            r35 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L390:
            int r2 = (r0 > r35 ? 1 : (r0 == r35 ? 0 : -1))
            if (r2 < 0) goto L3a3
            if (r6 == 0) goto L39b
            long r35 = r44.longValue()
            goto L39d
        L39b:
            r35 = -9223372036854775808
        L39d:
            int r2 = (r0 > r35 ? 1 : (r0 == r35 ? 0 : -1))
            if (r2 > 0) goto L3a3
            r11 = 1
            goto L3a4
        L3a3:
            r11 = 0
        L3a4:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            r3 = 0
            r11 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r11, r3)
            r15.updateRememberedValue(r2)
        L3b1:
            androidx.compose.runtime.MutableState r2 = (androidx.compose.runtime.MutableState) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            goto L3c6
        L3c1:
            r34 = r2
            r3 = 0
            r11 = 2
            r2 = 0
        L3c6:
            r15.endReplaceGroup()
            if (r7 == 0) goto L3cd
            r4 = 1
            goto L3ce
        L3cd:
            r4 = 0
        L3ce:
            r27 = 0
            r16 = r11
            r35 = 0
            r11 = r4
            r4 = r12
            r12 = r20
            r36 = r13
            r13 = r30
            r37 = r14
            r29 = r16
            r5 = r18
            r3 = 1
            r26 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r14 = r31
            r38 = r15
            r15 = r2
            r16 = r38
            r17 = r27
            java.lang.String r11 = dayContentDescription(r11, r12, r13, r14, r15, r16, r17)
            java.lang.Long r12 = java.lang.Long.valueOf(r0)
            r15 = r46
            java.lang.String r12 = r15.formatDate(r12, r5, r3)
            if (r12 != 0) goto L401
            r12 = r33
        L401:
            androidx.compose.ui.Modifier$Companion r13 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r13 = (androidx.compose.ui.Modifier) r13
            if (r30 != 0) goto L40d
            if (r31 == 0) goto L40a
            goto L40d
        L40a:
            r14 = r35
            goto L40e
        L40d:
            r14 = r3
        L40e:
            r3 = -88337598(0xfffffffffabc1342, float:-4.882712E35)
            r31 = r5
            r5 = r38
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r3, r10)
            r3 = r4 & 112(0x70, float:1.57E-43)
            r6 = 32
            if (r3 != r6) goto L420
            r3 = 1
            goto L422
        L420:
            r3 = r35
        L422:
            boolean r16 = r5.changed(r0)
            r3 = r3 | r16
            java.lang.Object r6 = r5.rememberedValue()
            if (r3 != 0) goto L43b
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r6 != r3) goto L437
            goto L43b
        L437:
            r3 = r6
            r6 = r40
            goto L447
        L43b:
            androidx.compose.material3.DatePickerKt$Month$1$1$1$1 r3 = new androidx.compose.material3.DatePickerKt$Month$1$1$1$1
            r6 = r40
            r3.<init>(r6, r0)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r5.updateRememberedValue(r3)
        L447:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r6 = -88324063(0xfffffffffabc4821, float:-4.8880738E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r6, r10)
            boolean r6 = r5.changed(r0)
            java.lang.Object r7 = r5.rememberedValue()
            if (r6 != 0) goto L46c
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L465
            goto L46c
        L465:
            r0 = r7
            r25 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r7 = r47
            goto L48c
        L46c:
            int r6 = r39.getYear()
            r7 = r47
            r25 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            boolean r6 = r7.isSelectableYear(r6)
            if (r6 == 0) goto L483
            boolean r0 = r7.isSelectableDate(r0)
            if (r0 == 0) goto L483
            r0 = 1
            goto L485
        L483:
            r0 = r35
        L485:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5.updateRememberedValue(r0)
        L48c:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            if (r11 == 0) goto L4b1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r11)
            java.lang.String r6 = ", "
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.StringBuilder r1 = r1.append(r12)
            java.lang.String r1 = r1.toString()
            r17 = r1
            goto L4b3
        L4b1:
            r17 = r12
        L4b3:
            androidx.compose.material3.DatePickerKt$Month$1$1$3 r1 = new androidx.compose.material3.DatePickerKt$Month$1$1$3
            r6 = r37
            r1.<init>(r6)
            r6 = -2095706591(0xffffffff83160e21, float:-4.4097257E-37)
            r11 = 1
            r12 = 54
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r11, r1, r5, r12)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r6 = 805306374(0x30000006, float:4.656616E-10)
            r16 = r4 & r22
            r21 = r16 | r6
            r27 = r10
            r6 = 131072(0x20000, float:1.83671E-40)
            r10 = r13
            r28 = r11
            r11 = r14
            r37 = r12
            r12 = r3
            r13 = r30
            r14 = r0
            r15 = r20
            r16 = r2
            r18 = r48
            r19 = r1
            r20 = r5
            Day(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r5.endReplaceGroup()
            r1 = 6
            goto L529
        L4ed:
            r7 = r47
            r33 = r0
            r32 = r1
            r34 = r2
            r27 = r10
            r4 = r12
            r36 = r13
            r5 = r15
            r31 = r18
            r6 = 131072(0x20000, float:1.83671E-40)
            r25 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r26 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r28 = 1
            r29 = 2
            r35 = 0
            r37 = 54
            r0 = 1554022070(0x5ca07eb6, float:3.6140253E17)
            r5.startReplaceGroup(r0)
            java.lang.String r0 = "1794@81308L315"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r0)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            float r1 = androidx.compose.material3.DatePickerKt.RecommendedSizeForAccessibility
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m720requiredSizeVpY3zN4(r0, r1, r1)
            r1 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r0, r5, r1)
            r5.endReplaceGroup()
        L529:
            int r9 = r9 + 1
            int r8 = r8 + 1
            r6 = r44
            r7 = r45
            r12 = r4
            r15 = r5
            r10 = r27
            r18 = r31
            r1 = r32
            r0 = r33
            r2 = r34
            r13 = r36
            r3 = r41
            r5 = r43
            goto L2ee
        L545:
            r7 = r47
            r32 = r1
            r34 = r2
            r27 = r10
            r4 = r12
            r36 = r13
            r5 = r15
            r31 = r18
            r1 = 6
            r6 = 131072(0x20000, float:1.83671E-40)
            r25 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r26 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r28 = 1
            r29 = 2
            r35 = 0
            r5.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            int r0 = r24 + 1
            r6 = r44
            r7 = r45
            r8 = r46
            r11 = r9
            r3 = r41
            r5 = r43
            r9 = r1
            r1 = r32
            goto L220
        L589:
            r7 = r47
            r5 = r15
            r5.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r5.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5aa
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5aa:
            androidx.compose.runtime.ScopeUpdateScope r12 = r5.endRestartGroup()
            if (r12 == 0) goto L5cf
            androidx.compose.material3.DatePickerKt$Month$2 r13 = new androidx.compose.material3.DatePickerKt$Month$2
            r0 = r13
            r1 = r39
            r2 = r40
            r3 = r41
            r5 = r43
            r6 = r44
            r7 = r45
            r8 = r46
            r9 = r47
            r10 = r48
            r11 = r50
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L5cf:
            return
    }

    private static final void MonthsNavigation(androidx.compose.ui.Modifier r17, boolean r18, boolean r19, boolean r20, java.lang.String r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.material3.DatePickerColors r25, androidx.compose.runtime.Composer r26, int r27) {
            r1 = r17
            r10 = r20
            r11 = r27
            r0 = -773929258(0xffffffffd1dec6d6, float:-1.1960233E11)
            r2 = r26
            androidx.compose.runtime.Composer r12 = r2.startRestartGroup(r0)
            java.lang.String r2 = "C(MonthsNavigation)P(1,2,6,8,7,3,4,5)2131@95632L2049:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r2)
            r2 = r11 & 6
            if (r2 != 0) goto L23
            boolean r2 = r12.changed(r1)
            if (r2 == 0) goto L20
            r2 = 4
            goto L21
        L20:
            r2 = 2
        L21:
            r2 = r2 | r11
            goto L24
        L23:
            r2 = r11
        L24:
            r3 = r11 & 48
            r13 = r18
            if (r3 != 0) goto L36
            boolean r3 = r12.changed(r13)
            if (r3 == 0) goto L33
            r3 = 32
            goto L35
        L33:
            r3 = 16
        L35:
            r2 = r2 | r3
        L36:
            r3 = r11 & 384(0x180, float:5.38E-43)
            r14 = r19
            if (r3 != 0) goto L48
            boolean r3 = r12.changed(r14)
            if (r3 == 0) goto L45
            r3 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r3 = 128(0x80, float:1.8E-43)
        L47:
            r2 = r2 | r3
        L48:
            r3 = r11 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L58
            boolean r3 = r12.changed(r10)
            if (r3 == 0) goto L55
            r3 = 2048(0x800, float:2.87E-42)
            goto L57
        L55:
            r3 = 1024(0x400, float:1.435E-42)
        L57:
            r2 = r2 | r3
        L58:
            r3 = r11 & 24576(0x6000, float:3.4438E-41)
            r15 = r21
            if (r3 != 0) goto L6a
            boolean r3 = r12.changed(r15)
            if (r3 == 0) goto L67
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L69
        L67:
            r3 = 8192(0x2000, float:1.148E-41)
        L69:
            r2 = r2 | r3
        L6a:
            r3 = 196608(0x30000, float:2.75506E-40)
            r3 = r3 & r11
            r9 = r22
            if (r3 != 0) goto L7d
            boolean r3 = r12.changedInstance(r9)
            if (r3 == 0) goto L7a
            r3 = 131072(0x20000, float:1.83671E-40)
            goto L7c
        L7a:
            r3 = 65536(0x10000, float:9.1835E-41)
        L7c:
            r2 = r2 | r3
        L7d:
            r3 = 1572864(0x180000, float:2.204052E-39)
            r3 = r3 & r11
            r8 = r23
            if (r3 != 0) goto L90
            boolean r3 = r12.changedInstance(r8)
            if (r3 == 0) goto L8d
            r3 = 1048576(0x100000, float:1.469368E-39)
            goto L8f
        L8d:
            r3 = 524288(0x80000, float:7.34684E-40)
        L8f:
            r2 = r2 | r3
        L90:
            r3 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r3 & r11
            r7 = r24
            if (r3 != 0) goto La3
            boolean r3 = r12.changedInstance(r7)
            if (r3 == 0) goto La0
            r3 = 8388608(0x800000, float:1.1754944E-38)
            goto La2
        La0:
            r3 = 4194304(0x400000, float:5.877472E-39)
        La2:
            r2 = r2 | r3
        La3:
            r3 = 100663296(0x6000000, float:2.4074124E-35)
            r3 = r3 & r11
            r6 = r25
            if (r3 != 0) goto Lb6
            boolean r3 = r12.changed(r6)
            if (r3 == 0) goto Lb3
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lb5
        Lb3:
            r3 = 33554432(0x2000000, float:9.403955E-38)
        Lb5:
            r2 = r2 | r3
        Lb6:
            r3 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r3 & r2
            r4 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r4) goto Lcb
            boolean r3 = r12.getSkipping()
            if (r3 != 0) goto Lc6
            goto Lcb
        Lc6:
            r12.skipToGroupEnd()
            goto L1f7
        Lcb:
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Ld7
            r3 = -1
            java.lang.String r4 = "androidx.compose.material3.MonthsNavigation (DatePicker.kt:2130)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r3, r4)
        Ld7:
            r0 = 0
            r2 = 0
            r5 = 1
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r0, r5, r2)
            float r2 = androidx.compose.material3.DatePickerKt.MonthYearHeight
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.SizeKt.m715requiredHeight3ABfNKs(r0, r2)
            if (r10 == 0) goto Led
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = r2.getStart()
            goto Lf5
        Led:
            androidx.compose.foundation.layout.Arrangement r2 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r2 = r2.getSpaceBetween()
            androidx.compose.foundation.layout.Arrangement$Horizontal r2 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r2
        Lf5:
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r3 = r3.getCenterVertically()
            r4 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r5 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r4, r5)
            r5 = 48
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r2, r3, r12, r5)
            r3 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r4 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r3, r4)
            r3 = 0
            int r3 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r12, r3)
            androidx.compose.runtime.CompositionLocalMap r4 = r12.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r12, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r16.getConstructor()
            r1 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r6)
            androidx.compose.runtime.Applier r1 = r12.getApplier()
            boolean r1 = r1 instanceof androidx.compose.runtime.Applier
            if (r1 != 0) goto L137
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L137:
            r12.startReusableNode()
            boolean r1 = r12.getInserting()
            if (r1 == 0) goto L144
            r12.createNode(r5)
            goto L147
        L144:
            r12.useNode()
        L147:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r12)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r2, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r4, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r4 = r1.getInserting()
            if (r4 != 0) goto L177
            java.lang.Object r4 = r1.rememberedValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L185
        L177:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r1.updateRememberedValue(r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.apply(r3, r2)
        L185:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r0, r2)
            r0 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r1 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            androidx.compose.foundation.layout.RowScopeInstance r0 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r0 = (androidx.compose.foundation.layout.RowScope) r0
            r0 = -857484277(0xffffffffcce3d40b, float:-1.1944764E8)
            java.lang.String r1 = "C2141@96047L1628,2141@95964L1711:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r0, r1)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            long r1 = r25.m1689getNavigationContentColor0d7_KjU()
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r1)
            androidx.compose.runtime.ProvidedValue r0 = r0.provides(r1)
            androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1 r1 = new androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1
            r2 = r1
            r3 = r24
            r4 = r20
            r6 = 1
            r16 = 48
            r5 = r21
            r10 = r6
            r6 = r23
            r7 = r19
            r8 = r22
            r9 = r18
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r2 = 54
            r3 = -962805198(0xffffffffc69cc232, float:-20065.098)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r10, r1, r12, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            r2 = r2 | 48
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r0, r1, r12, r2)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r12.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1f7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1f7:
            androidx.compose.runtime.ScopeUpdateScope r12 = r12.endRestartGroup()
            if (r12 == 0) goto L21f
            androidx.compose.material3.DatePickerKt$MonthsNavigation$2 r16 = new androidx.compose.material3.DatePickerKt$MonthsNavigation$2
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            r4 = r20
            r5 = r21
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r12.updateScope(r0)
        L21f:
            return
    }

    /* renamed from: SwitchableDateEntryContent-d7iavvg  reason: not valid java name */
    private static final void m1710SwitchableDateEntryContentd7iavvg(java.lang.Long r20, long r21, int r23, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r24, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r25, androidx.compose.material3.internal.CalendarModel r26, kotlin.ranges.IntRange r27, androidx.compose.material3.DatePickerFormatter r28, androidx.compose.material3.SelectableDates r29, androidx.compose.material3.DatePickerColors r30, androidx.compose.runtime.Composer r31, int r32) {
            r11 = r28
            r12 = r32
            r0 = -895379221(0xffffffffcaa198eb, float:-5295221.5)
            r1 = r31
            androidx.compose.runtime.Composer r13 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SwitchableDateEntryContent)P(8,4,3:c#material3.DisplayMode,5,6!1,9,2,7)*1393@64365L7,1401@64621L2301,1445@66979L1081,1394@64401L3659:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r12 & 6
            r14 = r20
            if (r1 != 0) goto L23
            boolean r1 = r13.changed(r14)
            if (r1 == 0) goto L20
            r1 = 4
            goto L21
        L20:
            r1 = 2
        L21:
            r1 = r1 | r12
            goto L24
        L23:
            r1 = r12
        L24:
            r2 = r12 & 48
            r9 = r21
            if (r2 != 0) goto L36
            boolean r2 = r13.changed(r9)
            if (r2 == 0) goto L33
            r2 = 32
            goto L35
        L33:
            r2 = 16
        L35:
            r1 = r1 | r2
        L36:
            r2 = r12 & 384(0x180, float:5.38E-43)
            r15 = r23
            if (r2 != 0) goto L48
            boolean r2 = r13.changed(r15)
            if (r2 == 0) goto L45
            r2 = 256(0x100, float:3.59E-43)
            goto L47
        L45:
            r2 = 128(0x80, float:1.8E-43)
        L47:
            r1 = r1 | r2
        L48:
            r2 = r12 & 3072(0xc00, float:4.305E-42)
            r8 = r24
            if (r2 != 0) goto L5a
            boolean r2 = r13.changedInstance(r8)
            if (r2 == 0) goto L57
            r2 = 2048(0x800, float:2.87E-42)
            goto L59
        L57:
            r2 = 1024(0x400, float:1.435E-42)
        L59:
            r1 = r1 | r2
        L5a:
            r2 = r12 & 24576(0x6000, float:3.4438E-41)
            r7 = r25
            if (r2 != 0) goto L6c
            boolean r2 = r13.changedInstance(r7)
            if (r2 == 0) goto L69
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r2 = 8192(0x2000, float:1.148E-41)
        L6b:
            r1 = r1 | r2
        L6c:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r12
            r6 = r26
            if (r2 != 0) goto L7f
            boolean r2 = r13.changedInstance(r6)
            if (r2 == 0) goto L7c
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L7e
        L7c:
            r2 = 65536(0x10000, float:9.1835E-41)
        L7e:
            r1 = r1 | r2
        L7f:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r12
            r5 = r27
            if (r2 != 0) goto L92
            boolean r2 = r13.changedInstance(r5)
            if (r2 == 0) goto L8f
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L91
        L8f:
            r2 = 524288(0x80000, float:7.34684E-40)
        L91:
            r1 = r1 | r2
        L92:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = r2 & r12
            if (r2 != 0) goto Lad
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            r2 = r2 & r12
            if (r2 != 0) goto La1
            boolean r2 = r13.changed(r11)
            goto La5
        La1:
            boolean r2 = r13.changedInstance(r11)
        La5:
            if (r2 == 0) goto Laa
            r2 = 8388608(0x800000, float:1.1754944E-38)
            goto Lac
        Laa:
            r2 = 4194304(0x400000, float:5.877472E-39)
        Lac:
            r1 = r1 | r2
        Lad:
            r2 = 100663296(0x6000000, float:2.4074124E-35)
            r2 = r2 & r12
            r4 = r29
            if (r2 != 0) goto Lc0
            boolean r2 = r13.changed(r4)
            if (r2 == 0) goto Lbd
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lbf
        Lbd:
            r2 = 33554432(0x2000000, float:9.403955E-38)
        Lbf:
            r1 = r1 | r2
        Lc0:
            r2 = 805306368(0x30000000, float:4.656613E-10)
            r2 = r2 & r12
            if (r2 != 0) goto Ld4
            r2 = r30
            boolean r3 = r13.changed(r2)
            if (r3 == 0) goto Ld0
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            goto Ld2
        Ld0:
            r3 = 268435456(0x10000000, float:2.524355E-29)
        Ld2:
            r1 = r1 | r3
            goto Ld6
        Ld4:
            r2 = r30
        Ld6:
            r3 = r1
            r1 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r1 & r3
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r0) goto Lec
            boolean r0 = r13.getSkipping()
            if (r0 != 0) goto Le7
            goto Lec
        Le7:
            r13.skipToGroupEnd()
            goto L1a8
        Lec:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lfb
            r0 = -1
            java.lang.String r1 = "androidx.compose.material3.SwitchableDateEntryContent (DatePicker.kt:1390)"
            r2 = -895379221(0xffffffffcaa198eb, float:-5295221.5)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r3, r0, r1)
        Lfb:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r1 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r2 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r2)
            java.lang.Object r0 = r13.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            r1 = 48
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            int r0 = r0.mo367roundToPx0680j_4(r1)
            int r0 = -r0
            androidx.compose.material3.DisplayMode r16 = androidx.compose.material3.DisplayMode.m1741boximpl(r23)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$1 r2 = androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r31 = r3
            r3 = 0
            r4 = 0
            r11 = 1
            androidx.compose.ui.Modifier r17 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r1, r4, r2, r11, r3)
            r1 = -742574493(0xffffffffd3bd3663, float:-1.6253226E12)
            java.lang.String r2 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r2)
            boolean r1 = r13.changed(r0)
            java.lang.Object r2 = r13.rememberedValue()
            if (r1 != 0) goto L14d
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L158
        L14d:
            androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1 r1 = new androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1
            r1.<init>(r0)
            r2 = r1
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r13.updateRememberedValue(r2)
        L158:
            r18 = r2
            kotlin.jvm.functions.Function1 r18 = (kotlin.jvm.functions.Function1) r18
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$3 r4 = new androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$3
            r0 = r4
            r1 = r20
            r19 = r31
            r2 = r21
            r12 = r4
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r10 = r30
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10)
            r0 = 54
            r1 = -459778869(0xffffffffe49854cb, float:-2.248012E22)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r11, r12, r13, r0)
            r7 = r0
            kotlin.jvm.functions.Function4 r7 = (kotlin.jvm.functions.Function4) r7
            int r0 = r19 >> 6
            r0 = r0 & 14
            r1 = 1597440(0x186000, float:2.23849E-39)
            r9 = r0 | r1
            r10 = 40
            r4 = 0
            java.lang.String r5 = "DatePickerDisplayModeAnimation"
            r6 = 0
            r1 = r16
            r2 = r17
            r3 = r18
            r8 = r13
            androidx.compose.animation.AnimatedContentKt.AnimatedContent(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1a8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1a8:
            androidx.compose.runtime.ScopeUpdateScope r13 = r13.endRestartGroup()
            if (r13 == 0) goto L1d2
            androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$4 r16 = new androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$4
            r0 = r16
            r1 = r20
            r2 = r21
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r32
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13.updateScope(r0)
        L1d2:
            return
    }

    public static final void WeekDays(androidx.compose.material3.DatePickerColors r39, androidx.compose.material3.internal.CalendarModel r40, androidx.compose.runtime.Composer r41, int r42) {
            r0 = r39
            r1 = r40
            r2 = r42
            r3 = -1849465391(0xffffffff91c365d1, float:-3.0828325E-28)
            r4 = r41
            androidx.compose.runtime.Composer r15 = r4.startRestartGroup(r3)
            java.lang.String r4 = "C(WeekDays)P(1)1719@78602L5,1721@78613L974:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r4)
            r4 = r2 & 6
            if (r4 != 0) goto L23
            boolean r4 = r15.changed(r0)
            if (r4 == 0) goto L20
            r4 = 4
            goto L21
        L20:
            r4 = 2
        L21:
            r4 = r4 | r2
            goto L24
        L23:
            r4 = r2
        L24:
            r5 = r2 & 48
            if (r5 != 0) goto L34
            boolean r5 = r15.changedInstance(r1)
            if (r5 == 0) goto L31
            r5 = 32
            goto L33
        L31:
            r5 = 16
        L33:
            r4 = r4 | r5
        L34:
            r5 = r4 & 19
            r6 = 18
            if (r5 != r6) goto L48
            boolean r5 = r15.getSkipping()
            if (r5 != 0) goto L41
            goto L48
        L41:
            r15.skipToGroupEnd()
            r38 = r15
            goto L2f7
        L48:
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L54
            r5 = -1
            java.lang.String r6 = "androidx.compose.material3.WeekDays (DatePicker.kt:1708)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r5, r6)
        L54:
            int r3 = r40.getFirstDayOfWeek()
            java.util.List r4 = r40.getWeekdayNames()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 1
            int r3 = r3 - r6
            int r7 = r4.size()
            r8 = r3
        L68:
            if (r8 >= r7) goto L74
            java.lang.Object r9 = r4.get(r8)
            r5.add(r9)
            int r8 = r8 + 1
            goto L68
        L74:
            r13 = 0
            r7 = r13
        L76:
            if (r7 >= r3) goto L82
            java.lang.Object r8 = r4.get(r7)
            r5.add(r8)
            int r7 = r7 + 1
            goto L76
        L82:
            androidx.compose.material3.tokens.DatePickerModalTokens r3 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r3 = r3.getWeekdaysLabelTextFont()
            r4 = 6
            androidx.compose.ui.text.TextStyle r3 = androidx.compose.material3.TypographyKt.getValue(r3, r15, r4)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            float r7 = androidx.compose.material3.DatePickerKt.RecommendedSizeForAccessibility
            r8 = 0
            r14 = 0
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.m711defaultMinSizeVpY3zN4$default(r4, r8, r7, r6, r14)
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r4, r8, r6, r14)
            androidx.compose.foundation.layout.Arrangement r6 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            androidx.compose.foundation.layout.Arrangement$HorizontalOrVertical r6 = r6.getSpaceEvenly()
            androidx.compose.foundation.layout.Arrangement$Horizontal r6 = (androidx.compose.foundation.layout.Arrangement.Horizontal) r6
            androidx.compose.ui.Alignment$Companion r7 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r7 = r7.getCenterVertically()
            r8 = 693286680(0x2952b718, float:4.6788176E-14)
            java.lang.String r9 = "CC(Row)P(2,1,3)98@4939L58,99@5002L130:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r9)
            r8 = 54
            androidx.compose.ui.layout.MeasurePolicy r6 = androidx.compose.foundation.layout.RowKt.rowMeasurePolicy(r6, r7, r15, r8)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r11 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r12, r11)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r13)
            androidx.compose.runtime.CompositionLocalMap r8 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r9 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r9 = r9.getConstructor()
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r14 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r10, r14)
            androidx.compose.runtime.Applier r10 = r15.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto Le6
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        Le6:
            r15.startReusableNode()
            boolean r10 = r15.getInserting()
            if (r10 == 0) goto Lf3
            r15.createNode(r9)
            goto Lf6
        Lf3:
            r15.useNode()
        Lf6:
            androidx.compose.runtime.Composer r9 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r6, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r8, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r8 = r9.getInserting()
            if (r8 != 0) goto L126
            java.lang.Object r8 = r9.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r10)
            if (r8 != 0) goto L134
        L126:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            r9.updateRememberedValue(r8)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9.apply(r7, r6)
        L134:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r9, r4, r6)
            r4 = -407918630(0xffffffffe7afa7da, float:-1.6590209E24)
            java.lang.String r6 = "C100@5047L9:Row.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r4, r6)
            androidx.compose.foundation.layout.RowScopeInstance r4 = androidx.compose.foundation.layout.RowScopeInstance.INSTANCE
            androidx.compose.foundation.layout.RowScope r4 = (androidx.compose.foundation.layout.RowScope) r4
            r4 = -603629529(0xffffffffdc055827, float:-1.5013239E17)
            java.lang.String r6 = "C:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r4, r6)
            r4 = 396170355(0x179d1473, float:1.0151049E-24)
            r15.startReplaceGroup(r4)
            java.lang.String r4 = "*1730@78979L33,1728@78897L674"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r4)
            r10 = r5
            java.util.List r10 = (java.util.List) r10
            int r8 = r10.size()
            r9 = r13
        L164:
            if (r9 >= r8) goto L2d7
            java.lang.Object r4 = r10.get(r9)
            kotlin.Pair r4 = (kotlin.Pair) r4
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r6 = -1458727475(0xffffffffa90d95cd, float:-3.143822E-14)
            java.lang.String r7 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r6, r7)
            boolean r6 = r15.changed(r4)
            java.lang.Object r7 = r15.rememberedValue()
            if (r6 != 0) goto L18a
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r7 != r6) goto L195
        L18a:
            androidx.compose.material3.DatePickerKt$WeekDays$1$1$1$1 r6 = new androidx.compose.material3.DatePickerKt$WeekDays$1$1$1$1
            r6.<init>(r4)
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r15.updateRememberedValue(r7)
        L195:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(r5, r7)
            float r6 = androidx.compose.material3.DatePickerKt.RecommendedSizeForAccessibility
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.SizeKt.m728sizeVpY3zN4(r5, r6, r6)
            androidx.compose.ui.Alignment$Companion r6 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r6 = r6.getCenter()
            r7 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r12 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r7, r12)
            androidx.compose.ui.layout.MeasurePolicy r6 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r6, r13)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r12, r11)
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r15, r13)
            androidx.compose.runtime.CompositionLocalMap r12 = r15.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r15, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r16.getConstructor()
            r20 = r8
            r8 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r14)
            androidx.compose.runtime.Applier r8 = r15.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L1e1
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1e1:
            r15.startReusableNode()
            boolean r8 = r15.getInserting()
            if (r8 == 0) goto L1ee
            r15.createNode(r13)
            goto L1f1
        L1ee:
            r15.useNode()
        L1f1:
            androidx.compose.runtime.Composer r8 = androidx.compose.runtime.Updater.m3333constructorimpl(r15)
            androidx.compose.ui.node.ComposeUiNode$Companion r13 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r13 = r13.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r6, r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r12, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetCompositeKeyHash()
            boolean r12 = r8.getInserting()
            if (r12 != 0) goto L221
            java.lang.Object r12 = r8.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r7)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto L22f
        L221:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r7)
            r8.updateRememberedValue(r12)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r8.apply(r7, r6)
        L22f:
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r8, r5, r6)
            r5 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r6 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r5, r6)
            androidx.compose.foundation.layout.BoxScopeInstance r5 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r5 = (androidx.compose.foundation.layout.BoxScope) r5
            r5 = 87052400(0x5305070, float:8.290254E-36)
            java.lang.String r6 = "C1737@79293L264:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r5, r6)
            java.lang.Object r4 = r4.getSecond()
            java.lang.String r4 = (java.lang.String) r4
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            r6 = 3
            r12 = 0
            r13 = 0
            androidx.compose.ui.Modifier r5 = androidx.compose.foundation.layout.SizeKt.wrapContentSize$default(r5, r13, r12, r6, r13)
            long r6 = r39.m1698getWeekdayContentColor0d7_KjU()
            androidx.compose.ui.text.style.TextAlign$Companion r8 = androidx.compose.ui.text.style.TextAlign.Companion
            int r8 = r8.m6188getCentere0LSkKk()
            androidx.compose.ui.text.style.TextAlign r16 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r8)
            r27 = 0
            r28 = 65016(0xfdf8, float:9.1107E-41)
            r21 = 0
            r30 = r9
            r29 = r20
            r17 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            r8 = r21
            r19 = 0
            r31 = r10
            r32 = r17
            r10 = r19
            r17 = 0
            r33 = r11
            r11 = r17
            r18 = r12
            r34 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            r12 = r17
            r19 = 0
            r36 = r13
            r35 = r14
            r37 = r18
            r13 = r19
            r38 = r15
            r15 = r17
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r26 = 48
            r24 = r3
            r25 = r38
            androidx.compose.material3.TextKt.m2373Text4IGK_g(r4, r5, r6, r8, r10, r11, r12, r13, r15, r16, r17, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            r38.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            int r9 = r30 + 1
            r8 = r29
            r10 = r31
            r11 = r33
            r12 = r34
            r14 = r35
            r13 = r37
            r15 = r38
            goto L164
        L2d7:
            r38 = r15
            r38.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            r38.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r38)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L2f7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2f7:
            androidx.compose.runtime.ScopeUpdateScope r3 = r38.endRestartGroup()
            if (r3 == 0) goto L307
            androidx.compose.material3.DatePickerKt$WeekDays$2 r4 = new androidx.compose.material3.DatePickerKt$WeekDays$2
            r4.<init>(r0, r1, r2)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r3.updateScope(r4)
        L307:
            return
    }

    private static final void Year(androidx.compose.ui.Modifier r26, boolean r27, boolean r28, kotlin.jvm.functions.Function0<kotlin.Unit> r29, boolean r30, java.lang.String r31, androidx.compose.material3.DatePickerColors r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.Composer r34, int r35) {
            r1 = r26
            r0 = r27
            r11 = r28
            r9 = r30
            r8 = r31
            r15 = r32
            r7 = r33
            r6 = r35
            r2 = 238547184(0xe37f0f0, float:2.2672499E-30)
            r3 = r34
            androidx.compose.runtime.Composer r5 = r3.startRestartGroup(r2)
            java.lang.String r3 = "C(Year)P(5,7,2,6,4,3)2079@93760L393,2097@94528L102,2102@94726L5,2103@94756L58,2106@94881L83,2109@95020L106,2090@94158L968:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r3)
            r3 = r6 & 6
            if (r3 != 0) goto L2d
            boolean r3 = r5.changed(r1)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r6
            goto L2e
        L2d:
            r3 = r6
        L2e:
            r4 = r6 & 48
            if (r4 != 0) goto L3e
            boolean r4 = r5.changed(r0)
            if (r4 == 0) goto L3b
            r4 = 32
            goto L3d
        L3b:
            r4 = 16
        L3d:
            r3 = r3 | r4
        L3e:
            r4 = r6 & 384(0x180, float:5.38E-43)
            r12 = 256(0x100, float:3.59E-43)
            if (r4 != 0) goto L4f
            boolean r4 = r5.changed(r11)
            if (r4 == 0) goto L4c
            r4 = r12
            goto L4e
        L4c:
            r4 = 128(0x80, float:1.8E-43)
        L4e:
            r3 = r3 | r4
        L4f:
            r4 = r6 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L62
            r4 = r29
            boolean r13 = r5.changedInstance(r4)
            if (r13 == 0) goto L5e
            r13 = 2048(0x800, float:2.87E-42)
            goto L60
        L5e:
            r13 = 1024(0x400, float:1.435E-42)
        L60:
            r3 = r3 | r13
            goto L64
        L62:
            r4 = r29
        L64:
            r13 = r6 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L74
            boolean r13 = r5.changed(r9)
            if (r13 == 0) goto L71
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L73
        L71:
            r13 = 8192(0x2000, float:1.148E-41)
        L73:
            r3 = r3 | r13
        L74:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r6
            if (r13 != 0) goto L85
            boolean r13 = r5.changed(r8)
            if (r13 == 0) goto L82
            r13 = 131072(0x20000, float:1.83671E-40)
            goto L84
        L82:
            r13 = 65536(0x10000, float:9.1835E-41)
        L84:
            r3 = r3 | r13
        L85:
            r13 = 1572864(0x180000, float:2.204052E-39)
            r13 = r13 & r6
            if (r13 != 0) goto L96
            boolean r13 = r5.changed(r15)
            if (r13 == 0) goto L93
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L95
        L93:
            r13 = 524288(0x80000, float:7.34684E-40)
        L95:
            r3 = r3 | r13
        L96:
            r13 = 12582912(0xc00000, float:1.7632415E-38)
            r13 = r13 & r6
            if (r13 != 0) goto La7
            boolean r13 = r5.changedInstance(r7)
            if (r13 == 0) goto La4
            r13 = 8388608(0x800000, float:1.1754944E-38)
            goto La6
        La4:
            r13 = 4194304(0x400000, float:5.877472E-39)
        La6:
            r3 = r3 | r13
        La7:
            r13 = 4793491(0x492493, float:6.717112E-39)
            r13 = r13 & r3
            r14 = 4793490(0x492492, float:6.71711E-39)
            if (r13 != r14) goto Lbe
            boolean r13 = r5.getSkipping()
            if (r13 != 0) goto Lb7
            goto Lbe
        Lb7:
            r5.skipToGroupEnd()
            r4 = r5
            r1 = r7
            goto L1e1
        Lbe:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto Lca
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.Year (DatePicker.kt:2077)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r3, r13, r14)
        Lca:
            r2 = -1682614743(0xffffffff9bb55629, float:-2.9999618E-22)
            java.lang.String r13 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r2, r13)
            r2 = r3 & 896(0x380, float:1.256E-42)
            if (r2 != r12) goto Ld8
            r2 = 1
            goto Ld9
        Ld8:
            r2 = 0
        Ld9:
            r12 = r3 & 112(0x70, float:1.57E-43)
            r14 = 32
            if (r12 != r14) goto Le1
            r14 = 1
            goto Le2
        Le1:
            r14 = 0
        Le2:
            r2 = r2 | r14
            java.lang.Object r14 = r5.rememberedValue()
            if (r2 != 0) goto Lf4
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r14 != r2) goto Lf2
            goto Lf4
        Lf2:
            r2 = r14
            goto L10b
        Lf4:
            if (r11 == 0) goto L107
            if (r0 != 0) goto L107
            androidx.compose.material3.tokens.DatePickerModalTokens r2 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            float r2 = r2.m2826getDateTodayContainerOutlineWidthD9Ej5fM()
            long r10 = r32.m1697getTodayDateBorderColor0d7_KjU()
            androidx.compose.foundation.BorderStroke r2 = androidx.compose.foundation.BorderStrokeKt.m263BorderStrokecXLIe8U(r2, r10)
            goto L108
        L107:
            r2 = 0
        L108:
            r5.updateRememberedValue(r2)
        L10b:
            r19 = r2
            androidx.compose.foundation.BorderStroke r19 = (androidx.compose.foundation.BorderStroke) r19
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r2 = -1682590458(0xffffffff9bb5b506, float:-3.0060922E-22)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r2, r13)
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r3
            r10 = 131072(0x20000, float:1.83671E-40)
            if (r2 != r10) goto L122
            r17 = 1
            goto L124
        L122:
            r17 = 0
        L124:
            java.lang.Object r2 = r5.rememberedValue()
            if (r17 != 0) goto L132
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r2 != r10) goto L13c
        L132:
            androidx.compose.material3.DatePickerKt$Year$1$1 r2 = new androidx.compose.material3.DatePickerKt$Year$1$1
            r2.<init>(r8)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r5.updateRememberedValue(r2)
        L13c:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            r10 = 1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r1, r10, r2)
            r11 = r10
            r10 = r2
            androidx.compose.material3.tokens.DatePickerModalTokens r2 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r2 = r2.getSelectionYearStateLayerShape()
            r13 = 6
            androidx.compose.ui.graphics.Shape r2 = androidx.compose.material3.ShapesKt.getValue(r2, r5, r13)
            r16 = r12
            r12 = r2
            int r2 = r3 >> 3
            r17 = r2 & 14
            int r14 = r3 >> 9
            r18 = r14 & 112(0x70, float:1.57E-43)
            r18 = r17 | r18
            int r13 = r3 >> 12
            r13 = r13 & 896(0x380, float:1.256E-42)
            r13 = r18 | r13
            androidx.compose.runtime.State r13 = r15.yearContainerColor$material3_release(r0, r9, r5, r13)
            java.lang.Object r13 = r13.getValue()
            androidx.compose.ui.graphics.Color r13 = (androidx.compose.ui.graphics.Color) r13
            long r20 = r13.m3850unboximpl()
            r11 = r14
            r22 = 6
            r13 = r20
            int r3 = r3 >> 6
            r20 = r3 & 14
            r16 = r20 | r16
            r0 = r3 & 896(0x380, float:1.256E-42)
            r0 = r16 | r0
            r11 = r11 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r11
            r11 = r2
            r2 = r32
            r20 = r3
            r3 = r28
            r4 = r27
            r34 = r5
            r5 = r30
            r6 = r34
            r1 = r7
            r7 = r0
            androidx.compose.runtime.State r0 = r2.yearContentColor$material3_release(r3, r4, r5, r6, r7)
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.graphics.Color r0 = (androidx.compose.ui.graphics.Color) r0
            long r2 = r0.m3850unboximpl()
            r15 = r2
            androidx.compose.material3.DatePickerKt$Year$2 r0 = new androidx.compose.material3.DatePickerKt$Year$2
            r0.<init>(r1)
            r2 = 54
            r3 = -1573188346(0xffffffffa23b0d06, float:-2.535012E-18)
            r4 = r34
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r3, r5, r0, r4, r2)
            r21 = r0
            kotlin.jvm.functions.Function2 r21 = (kotlin.jvm.functions.Function2) r21
            r0 = r20 & 112(0x70, float:1.57E-43)
            r0 = r17 | r0
            r2 = r11 & 7168(0x1c00, float:1.0045E-41)
            r23 = r0 | r2
            r24 = 48
            r25 = 1408(0x580, float:1.973E-42)
            r17 = 0
            r18 = 0
            r20 = 0
            r8 = r27
            r9 = r29
            r11 = r30
            r22 = r4
            androidx.compose.material3.SurfaceKt.m2224Surfaced85dljk(r8, r9, r10, r11, r12, r13, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1e1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1e1:
            androidx.compose.runtime.ScopeUpdateScope r10 = r4.endRestartGroup()
            if (r10 == 0) goto L204
            androidx.compose.material3.DatePickerKt$Year$3 r11 = new androidx.compose.material3.DatePickerKt$Year$3
            r0 = r11
            r1 = r26
            r2 = r27
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            r9 = r35
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L204:
            return
    }

    private static final void YearPicker(androidx.compose.ui.Modifier r19, long r20, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.material3.SelectableDates r23, androidx.compose.material3.internal.CalendarModel r24, kotlin.ranges.IntRange r25, androidx.compose.material3.DatePickerColors r26, androidx.compose.runtime.Composer r27, int r28) {
            r9 = r28
            r0 = -1286899812(0xffffffffb34b779c, float:-4.7373405E-8)
            r1 = r27
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(YearPicker)P(3,2,4,5!1,6)1984@89212L5,1984@89219L4227,1984@89138L4308:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r9 & 6
            if (r2 != 0) goto L21
            r2 = r19
            boolean r3 = r1.changed(r2)
            if (r3 == 0) goto L1e
            r3 = 4
            goto L1f
        L1e:
            r3 = 2
        L1f:
            r3 = r3 | r9
            goto L24
        L21:
            r2 = r19
            r3 = r9
        L24:
            r4 = r9 & 48
            if (r4 != 0) goto L37
            r4 = r20
            boolean r6 = r1.changed(r4)
            if (r6 == 0) goto L33
            r6 = 32
            goto L35
        L33:
            r6 = 16
        L35:
            r3 = r3 | r6
            goto L39
        L37:
            r4 = r20
        L39:
            r6 = r9 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L4c
            r6 = r22
            boolean r7 = r1.changedInstance(r6)
            if (r7 == 0) goto L48
            r7 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r7 = 128(0x80, float:1.8E-43)
        L4a:
            r3 = r3 | r7
            goto L4e
        L4c:
            r6 = r22
        L4e:
            r7 = r9 & 3072(0xc00, float:4.305E-42)
            if (r7 != 0) goto L61
            r7 = r23
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L5d
            r8 = 2048(0x800, float:2.87E-42)
            goto L5f
        L5d:
            r8 = 1024(0x400, float:1.435E-42)
        L5f:
            r3 = r3 | r8
            goto L63
        L61:
            r7 = r23
        L63:
            r8 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r8 != 0) goto L76
            r8 = r24
            boolean r10 = r1.changedInstance(r8)
            if (r10 == 0) goto L72
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L74
        L72:
            r10 = 8192(0x2000, float:1.148E-41)
        L74:
            r3 = r3 | r10
            goto L78
        L76:
            r8 = r24
        L78:
            r10 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r9
            r15 = r25
            if (r10 != 0) goto L8b
            boolean r10 = r1.changedInstance(r15)
            if (r10 == 0) goto L88
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L8a
        L88:
            r10 = 65536(0x10000, float:9.1835E-41)
        L8a:
            r3 = r3 | r10
        L8b:
            r10 = 1572864(0x180000, float:2.204052E-39)
            r10 = r10 & r9
            r14 = r26
            if (r10 != 0) goto L9e
            boolean r10 = r1.changed(r14)
            if (r10 == 0) goto L9b
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L9d
        L9b:
            r10 = 524288(0x80000, float:7.34684E-40)
        L9d:
            r3 = r3 | r10
        L9e:
            r10 = 599187(0x92493, float:8.3964E-40)
            r10 = r10 & r3
            r11 = 599186(0x92492, float:8.39638E-40)
            if (r10 != r11) goto Lb2
            boolean r10 = r1.getSkipping()
            if (r10 != 0) goto Lae
            goto Lb2
        Lae:
            r1.skipToGroupEnd()
            goto Lf7
        Lb2:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto Lbe
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.YearPicker (DatePicker.kt:1983)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r3, r10, r11)
        Lbe:
            androidx.compose.material3.tokens.DatePickerModalTokens r0 = androidx.compose.material3.tokens.DatePickerModalTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r0 = r0.getSelectionYearLabelTextFont()
            r3 = 6
            androidx.compose.ui.text.TextStyle r0 = androidx.compose.material3.TypographyKt.getValue(r0, r1, r3)
            androidx.compose.material3.DatePickerKt$YearPicker$1 r3 = new androidx.compose.material3.DatePickerKt$YearPicker$1
            r10 = r3
            r11 = r24
            r12 = r20
            r14 = r25
            r15 = r26
            r16 = r19
            r17 = r22
            r18 = r23
            r10.<init>(r11, r12, r14, r15, r16, r17, r18)
            r10 = 54
            r11 = 1301915789(0x4d99a88d, float:3.2224502E8)
            r12 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r11, r12, r3, r1, r10)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r10 = 48
            androidx.compose.material3.TextKt.ProvideTextStyle(r0, r3, r1, r10)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lf7:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L118
            androidx.compose.material3.DatePickerKt$YearPicker$2 r11 = new androidx.compose.material3.DatePickerKt$YearPicker$2
            r0 = r11
            r1 = r19
            r2 = r20
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r28
            r0.<init>(r1, r2, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r10.updateScope(r11)
        L118:
            return
    }

    private static final void YearPickerMenuButton(kotlin.jvm.functions.Function0<kotlin.Unit> r20, boolean r21, androidx.compose.ui.Modifier r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.Composer r24, int r25, int r26) {
            r2 = r21
            r4 = r23
            r5 = r25
            r0 = 409654418(0x186ad492, float:3.0351112E-24)
            r1 = r24
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r3 = "C(YearPickerMenuButton)P(3,1,2)2192@98101L7,2192@98051L58,2195@98166L453,2188@97922L697:DatePicker.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = r26 & 1
            if (r3 == 0) goto L1e
            r3 = r5 | 6
            r6 = r3
            r3 = r20
            goto L32
        L1e:
            r3 = r5 & 6
            if (r3 != 0) goto L2f
            r3 = r20
            boolean r6 = r1.changedInstance(r3)
            if (r6 == 0) goto L2c
            r6 = 4
            goto L2d
        L2c:
            r6 = 2
        L2d:
            r6 = r6 | r5
            goto L32
        L2f:
            r3 = r20
            r6 = r5
        L32:
            r7 = r26 & 2
            if (r7 == 0) goto L39
            r6 = r6 | 48
            goto L49
        L39:
            r7 = r5 & 48
            if (r7 != 0) goto L49
            boolean r7 = r1.changed(r2)
            if (r7 == 0) goto L46
            r7 = 32
            goto L48
        L46:
            r7 = 16
        L48:
            r6 = r6 | r7
        L49:
            r7 = r26 & 4
            if (r7 == 0) goto L50
            r6 = r6 | 384(0x180, float:5.38E-43)
            goto L63
        L50:
            r8 = r5 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L63
            r8 = r22
            boolean r9 = r1.changed(r8)
            if (r9 == 0) goto L5f
            r9 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r9 = 128(0x80, float:1.8E-43)
        L61:
            r6 = r6 | r9
            goto L65
        L63:
            r8 = r22
        L65:
            r9 = r26 & 8
            if (r9 == 0) goto L6c
            r6 = r6 | 3072(0xc00, float:4.305E-42)
            goto L7c
        L6c:
            r9 = r5 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L7c
            boolean r9 = r1.changedInstance(r4)
            if (r9 == 0) goto L79
            r9 = 2048(0x800, float:2.87E-42)
            goto L7b
        L79:
            r9 = 1024(0x400, float:1.435E-42)
        L7b:
            r6 = r6 | r9
        L7c:
            r15 = r6
            r6 = r15 & 1171(0x493, float:1.641E-42)
            r9 = 1170(0x492, float:1.64E-42)
            if (r6 != r9) goto L91
            boolean r6 = r1.getSkipping()
            if (r6 != 0) goto L8a
            goto L91
        L8a:
            r1.skipToGroupEnd()
            r19 = r8
            goto L113
        L91:
            if (r7 == 0) goto L9a
            androidx.compose.ui.Modifier$Companion r6 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            r19 = r6
            goto L9c
        L9a:
            r19 = r8
        L9c:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto La8
            r6 = -1
            java.lang.String r7 = "androidx.compose.material3.YearPickerMenuButton (DatePicker.kt:2187)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r15, r6, r7)
        La8:
            androidx.compose.foundation.shape.RoundedCornerShape r0 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.graphics.Shape r0 = (androidx.compose.ui.graphics.Shape) r0
            androidx.compose.material3.ButtonDefaults r6 = androidx.compose.material3.ButtonDefaults.INSTANCE
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r8 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r9 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r8, r9)
            java.lang.Object r7 = r1.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.graphics.Color r7 = (androidx.compose.ui.graphics.Color) r7
            long r9 = r7.m3850unboximpl()
            r16 = 24576(0x6000, float:3.4438E-41)
            r17 = 13
            r7 = 0
            r11 = 0
            r13 = 0
            r18 = r15
            r15 = r1
            androidx.compose.material3.ButtonColors r10 = r6.m1499textButtonColorsro_MJ88(r7, r9, r11, r13, r15, r16, r17)
            androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1 r6 = new androidx.compose.material3.DatePickerKt$YearPickerMenuButton$1
            r6.<init>(r4, r2)
            r7 = 54
            r8 = 1899012021(0x71309fb5, float:8.74599E29)
            r9 = 1
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r8, r9, r6, r1, r7)
            r15 = r6
            kotlin.jvm.functions.Function3 r15 = (kotlin.jvm.functions.Function3) r15
            r6 = r18 & 14
            r7 = 807075840(0x301b0000, float:5.638867E-10)
            r6 = r6 | r7
            int r7 = r18 >> 3
            r7 = r7 & 112(0x70, float:1.57E-43)
            r17 = r6 | r7
            r18 = 388(0x184, float:5.44E-43)
            r8 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r6 = r20
            r7 = r19
            r9 = r0
            r16 = r1
            androidx.compose.material3.ButtonKt.TextButton(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L113
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L113:
            androidx.compose.runtime.ScopeUpdateScope r7 = r1.endRestartGroup()
            if (r7 == 0) goto L130
            androidx.compose.material3.DatePickerKt$YearPickerMenuButton$2 r8 = new androidx.compose.material3.DatePickerKt$YearPickerMenuButton$2
            r0 = r8
            r1 = r20
            r2 = r21
            r3 = r19
            r4 = r23
            r5 = r25
            r6 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.updateScope(r8)
        L130:
            return
    }

    public static final /* synthetic */ void access$DatePickerContent(java.lang.Long r0, long r1, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, androidx.compose.material3.internal.CalendarModel r5, kotlin.ranges.IntRange r6, androidx.compose.material3.DatePickerFormatter r7, androidx.compose.material3.SelectableDates r8, androidx.compose.material3.DatePickerColors r9, androidx.compose.runtime.Composer r10, int r11) {
            DatePickerContent(r0, r1, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public static final /* synthetic */ boolean access$DatePickerContent$lambda$8(androidx.compose.runtime.MutableState r0) {
            boolean r0 = DatePickerContent$lambda$8(r0)
            return r0
    }

    public static final /* synthetic */ void access$DatePickerContent$lambda$9(androidx.compose.runtime.MutableState r0, boolean r1) {
            DatePickerContent$lambda$9(r0, r1)
            return
    }

    public static final /* synthetic */ void access$Day(androidx.compose.ui.Modifier r0, boolean r1, kotlin.jvm.functions.Function0 r2, boolean r3, boolean r4, boolean r5, boolean r6, java.lang.String r7, androidx.compose.material3.DatePickerColors r8, kotlin.jvm.functions.Function2 r9, androidx.compose.runtime.Composer r10, int r11) {
            Day(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
    }

    public static final /* synthetic */ void access$HorizontalMonthsList(androidx.compose.foundation.lazy.LazyListState r0, java.lang.Long r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, androidx.compose.material3.internal.CalendarModel r4, kotlin.ranges.IntRange r5, androidx.compose.material3.DatePickerFormatter r6, androidx.compose.material3.SelectableDates r7, androidx.compose.material3.DatePickerColors r8, androidx.compose.runtime.Composer r9, int r10) {
            HorizontalMonthsList(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static final /* synthetic */ void access$MonthsNavigation(androidx.compose.ui.Modifier r0, boolean r1, boolean r2, boolean r3, java.lang.String r4, kotlin.jvm.functions.Function0 r5, kotlin.jvm.functions.Function0 r6, kotlin.jvm.functions.Function0 r7, androidx.compose.material3.DatePickerColors r8, androidx.compose.runtime.Composer r9, int r10) {
            MonthsNavigation(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    /* renamed from: access$SwitchableDateEntryContent-d7iavvg  reason: not valid java name */
    public static final /* synthetic */ void m1711access$SwitchableDateEntryContentd7iavvg(java.lang.Long r0, long r1, int r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function1 r5, androidx.compose.material3.internal.CalendarModel r6, kotlin.ranges.IntRange r7, androidx.compose.material3.DatePickerFormatter r8, androidx.compose.material3.SelectableDates r9, androidx.compose.material3.DatePickerColors r10, androidx.compose.runtime.Composer r11, int r12) {
            m1710SwitchableDateEntryContentd7iavvg(r0, r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public static final /* synthetic */ void access$Year(androidx.compose.ui.Modifier r0, boolean r1, boolean r2, kotlin.jvm.functions.Function0 r3, boolean r4, java.lang.String r5, androidx.compose.material3.DatePickerColors r6, kotlin.jvm.functions.Function2 r7, androidx.compose.runtime.Composer r8, int r9) {
            Year(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static final /* synthetic */ void access$YearPicker(androidx.compose.ui.Modifier r0, long r1, kotlin.jvm.functions.Function1 r3, androidx.compose.material3.SelectableDates r4, androidx.compose.material3.internal.CalendarModel r5, kotlin.ranges.IntRange r6, androidx.compose.material3.DatePickerColors r7, androidx.compose.runtime.Composer r8, int r9) {
            YearPicker(r0, r1, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static final /* synthetic */ void access$YearPickerMenuButton(kotlin.jvm.functions.Function0 r0, boolean r1, androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function2 r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
            YearPickerMenuButton(r0, r1, r2, r3, r4, r5, r6)
            return
    }

    public static final /* synthetic */ java.util.List access$customScrollActions(androidx.compose.foundation.lazy.grid.LazyGridState r0, kotlinx.coroutines.CoroutineScope r1, java.lang.String r2, java.lang.String r3) {
            java.util.List r0 = customScrollActions(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.PaddingValues access$getDatePickerHeadlinePadding$p() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.DatePickerKt.DatePickerHeadlinePadding
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.layout.PaddingValues access$getDatePickerTitlePadding$p() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.DatePickerKt.DatePickerTitlePadding
            return r0
    }

    public static final /* synthetic */ float access$getYearsVerticalPadding$p() {
            float r0 = androidx.compose.material3.DatePickerKt.YearsVerticalPadding
            return r0
    }

    private static final java.util.List<androidx.compose.ui.semantics.CustomAccessibilityAction> customScrollActions(androidx.compose.foundation.lazy.grid.LazyGridState r2, kotlinx.coroutines.CoroutineScope r3, java.lang.String r4, java.lang.String r5) {
            androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1 r0 = new androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1
            r0.<init>(r2, r3)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1 r1 = new androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1
            r1.<init>(r2, r3)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r2 = 2
            androidx.compose.ui.semantics.CustomAccessibilityAction[] r2 = new androidx.compose.ui.semantics.CustomAccessibilityAction[r2]
            androidx.compose.ui.semantics.CustomAccessibilityAction r3 = new androidx.compose.ui.semantics.CustomAccessibilityAction
            r3.<init>(r4, r0)
            r4 = 0
            r2[r4] = r3
            androidx.compose.ui.semantics.CustomAccessibilityAction r3 = new androidx.compose.ui.semantics.CustomAccessibilityAction
            r3.<init>(r5, r1)
            r4 = 1
            r2[r4] = r3
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            return r2
    }

    private static final java.lang.String dayContentDescription(boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, androidx.compose.runtime.Composer r8, int r9) {
            java.lang.String r0 = "C(dayContentDescription)P(4,3,2):DatePicker.kt#uh7d8r"
            r1 = 502032503(0x1dec6877, float:6.2576694E-21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.dayContentDescription (DatePicker.kt:1889)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r9, r0, r2)
        L14:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r0 = -647758197(0xffffffffd963fe8b, float:-4.0109183E15)
            r8.startReplaceGroup(r0)
            java.lang.String r0 = ""
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r0)
            r0 = 0
            if (r3 == 0) goto L90
            if (r5 == 0) goto L47
            r3 = -647755172(0xffffffffd9640a5c, float:-4.0117303E15)
            r8.startReplaceGroup(r3)
            java.lang.String r3 = "1894@86219L56"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r3)
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_date_range_picker_start_headline
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r8, r0)
            r9.append(r3)
            r8.endReplaceGroup()
            goto L90
        L47:
            if (r6 == 0) goto L67
            r3 = -647751174(0xffffffffd96419fa, float:-4.0128035E15)
            r8.startReplaceGroup(r3)
            java.lang.String r3 = "1896@86344L54"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r3)
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_date_range_picker_end_headline
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r8, r0)
            r9.append(r3)
            r8.endReplaceGroup()
            goto L90
        L67:
            if (r7 == 0) goto L87
            r3 = -647747239(0xffffffffd9642959, float:-4.0138598E15)
            r8.startReplaceGroup(r3)
            java.lang.String r3 = "1898@86467L53"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r3)
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_date_range_picker_day_in_range
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r8, r0)
            r9.append(r3)
            r8.endReplaceGroup()
            goto L90
        L87:
            r3 = 1394740614(0x53220d86, float:6.960116E11)
            r8.startReplaceGroup(r3)
            r8.endReplaceGroup()
        L90:
            r8.endReplaceGroup()
            r3 = -647744489(0xffffffffd9643417, float:-4.014598E15)
            r8.startReplaceGroup(r3)
            java.lang.String r3 = "1903@86668L54"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r3)
            if (r4 == 0) goto Lbd
            r3 = r9
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 <= 0) goto Lae
            java.lang.String r3 = ", "
            r9.append(r3)
        Lae:
            androidx.compose.material3.internal.Strings$Companion r3 = androidx.compose.material3.internal.Strings.Companion
            int r3 = androidx.compose.material3.R.string.m3c_date_picker_today_description
            int r3 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r3)
            java.lang.String r3 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r3, r8, r0)
            r9.append(r3)
        Lbd:
            r8.endReplaceGroup()
            r3 = r9
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 != 0) goto Lcb
            r3 = 0
            goto Lcf
        Lcb:
            java.lang.String r3 = r9.toString()
        Lcf:
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto Ld8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Ld8:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            return r3
    }

    public static final float getDatePickerHorizontalPadding() {
            float r0 = androidx.compose.material3.DatePickerKt.DatePickerHorizontalPadding
            return r0
    }

    public static final androidx.compose.foundation.layout.PaddingValues getDatePickerModeTogglePadding() {
            androidx.compose.foundation.layout.PaddingValues r0 = androidx.compose.material3.DatePickerKt.DatePickerModeTogglePadding
            return r0
    }

    public static final float getMonthYearHeight() {
            float r0 = androidx.compose.material3.DatePickerKt.MonthYearHeight
            return r0
    }

    public static final float getRecommendedSizeForAccessibility() {
            float r0 = androidx.compose.material3.DatePickerKt.RecommendedSizeForAccessibility
            return r0
    }

    public static final int numberOfMonthsInRange(kotlin.ranges.IntRange r1) {
            int r0 = r1.getLast()
            int r1 = r1.getFirst()
            int r0 = r0 - r1
            int r0 = r0 + 1
            int r0 = r0 * 12
            return r0
    }

    /* renamed from: rememberDatePickerState-EU0dCGE  reason: not valid java name */
    public static final androidx.compose.material3.DatePickerState m1712rememberDatePickerStateEU0dCGE(java.lang.Long r15, java.lang.Long r16, kotlin.ranges.IntRange r17, int r18, androidx.compose.material3.SelectableDates r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
            r7 = r20
            r0 = r21
            java.lang.String r1 = "C(rememberDatePickerState)P(2,1,4,0:c#material3.DisplayMode)365@15667L15,366@15771L347,366@15694L424:DatePicker.kt#uh7d8r"
            r2 = 2065763010(0x7b210ac2, float:8.36178E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r2, r1)
            r1 = r22 & 1
            if (r1 == 0) goto L13
            r1 = 0
            r9 = r1
            goto L14
        L13:
            r9 = r15
        L14:
            r1 = r22 & 2
            if (r1 == 0) goto L1a
            r10 = r9
            goto L1c
        L1a:
            r10 = r16
        L1c:
            r1 = r22 & 4
            if (r1 == 0) goto L28
            androidx.compose.material3.DatePickerDefaults r1 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            kotlin.ranges.IntRange r1 = r1.getYearRange()
            r11 = r1
            goto L2a
        L28:
            r11 = r17
        L2a:
            r1 = r22 & 8
            if (r1 == 0) goto L36
            androidx.compose.material3.DisplayMode$Companion r1 = androidx.compose.material3.DisplayMode.Companion
            int r1 = r1.m1749getPickerjFl4v0()
            r12 = r1
            goto L38
        L36:
            r12 = r18
        L38:
            r1 = r22 & 16
            if (r1 == 0) goto L44
            androidx.compose.material3.DatePickerDefaults r1 = androidx.compose.material3.DatePickerDefaults.INSTANCE
            androidx.compose.material3.SelectableDates r1 = r1.getAllDates()
            r13 = r1
            goto L46
        L44:
            r13 = r19
        L46:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L52
            r1 = -1
            java.lang.String r3 = "androidx.compose.material3.rememberDatePickerState (DatePicker.kt:364)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r0, r1, r3)
        L52:
            r1 = 0
            java.util.Locale r14 = androidx.compose.material3.CalendarLocale_androidKt.defaultLocale(r7, r1)
            java.lang.Object[] r2 = new java.lang.Object[r1]
            androidx.compose.material3.DatePickerStateImpl$Companion r3 = androidx.compose.material3.DatePickerStateImpl.Companion
            androidx.compose.runtime.saveable.Saver r3 = r3.Saver(r13, r14)
            r4 = -390857696(0xffffffffe8b3fc20, float:-6.799636E24)
            java.lang.String r5 = "CC(remember):DatePicker.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r7, r4, r5)
            r4 = r0 & 14
            r4 = r4 ^ 6
            r5 = 4
            r6 = 1
            if (r4 <= r5) goto L75
            boolean r4 = r7.changed(r9)
            if (r4 != 0) goto L79
        L75:
            r4 = r0 & 6
            if (r4 != r5) goto L7b
        L79:
            r4 = r6
            goto L7c
        L7b:
            r4 = r1
        L7c:
            r5 = r0 & 112(0x70, float:1.57E-43)
            r5 = r5 ^ 48
            r8 = 32
            if (r5 <= r8) goto L8a
            boolean r5 = r7.changed(r10)
            if (r5 != 0) goto L8e
        L8a:
            r5 = r0 & 48
            if (r5 != r8) goto L90
        L8e:
            r5 = r6
            goto L91
        L90:
            r5 = r1
        L91:
            r4 = r4 | r5
            boolean r5 = r7.changedInstance(r11)
            r4 = r4 | r5
            r5 = r0 & 7168(0x1c00, float:1.0045E-41)
            r5 = r5 ^ 3072(0xc00, float:4.305E-42)
            r8 = 2048(0x800, float:2.87E-42)
            if (r5 <= r8) goto La5
            boolean r5 = r7.changed(r12)
            if (r5 != 0) goto La9
        La5:
            r5 = r0 & 3072(0xc00, float:4.305E-42)
            if (r5 != r8) goto Lab
        La9:
            r5 = r6
            goto Lac
        Lab:
            r5 = r1
        Lac:
            r4 = r4 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r0
            r5 = r5 ^ 24576(0x6000, float:3.4438E-41)
            r8 = 16384(0x4000, float:2.2959E-41)
            if (r5 <= r8) goto Lbd
            boolean r5 = r7.changed(r13)
            if (r5 != 0) goto Lc1
        Lbd:
            r0 = r0 & 24576(0x6000, float:3.4438E-41)
            if (r0 != r8) goto Lc2
        Lc1:
            r1 = r6
        Lc2:
            r0 = r4 | r1
            boolean r1 = r7.changedInstance(r14)
            r0 = r0 | r1
            java.lang.Object r1 = r20.rememberedValue()
            if (r0 != 0) goto Ld7
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto Le3
        Ld7:
            androidx.compose.material3.DatePickerKt$rememberDatePickerState$1$1 r0 = new androidx.compose.material3.DatePickerKt$rememberDatePickerState$1$1
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r1 = r0
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r7.updateRememberedValue(r1)
        Le3:
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            r5 = 0
            r6 = 4
            r8 = 0
            r0 = r2
            r1 = r3
            r2 = r8
            r3 = r4
            r4 = r20
            java.lang.Object r0 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.material3.DatePickerStateImpl r0 = (androidx.compose.material3.DatePickerStateImpl) r0
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L101
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L101:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r20)
            androidx.compose.material3.DatePickerState r0 = (androidx.compose.material3.DatePickerState) r0
            return r0
    }

    public static final java.lang.Object updateDisplayedMonth(androidx.compose.foundation.lazy.LazyListState r2, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r3, androidx.compose.material3.internal.CalendarModel r4, kotlin.ranges.IntRange r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            androidx.compose.material3.DatePickerKt$updateDisplayedMonth$2 r0 = new androidx.compose.material3.DatePickerKt$updateDisplayedMonth$2
            r0.<init>(r2)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlinx.coroutines.flow.Flow r0 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r0)
            androidx.compose.material3.DatePickerKt$updateDisplayedMonth$3 r1 = new androidx.compose.material3.DatePickerKt$updateDisplayedMonth$3
            r1.<init>(r2, r3, r4, r5)
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            java.lang.Object r2 = r0.collect(r1, r6)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L1d
            return r2
        L1d:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }
}
