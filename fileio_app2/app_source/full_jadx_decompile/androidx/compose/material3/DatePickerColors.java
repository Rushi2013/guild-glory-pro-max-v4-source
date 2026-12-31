package androidx.compose.material3;
/* compiled from: DatePicker.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BÍ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003\u0012\u0006\u0010\u0019\u001a\u00020\u0003\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010\u001dJ\u008c\u0002\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cø\u0001\u0000¢\u0006\u0004\b;\u0010<J-\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@H\u0001¢\u0006\u0004\bC\u0010DJ5\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010E\u001a\u00020@2\u0006\u0010?\u001a\u00020@2\u0006\u0010F\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0001¢\u0006\u0004\bG\u0010HJ\u0013\u0010I\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010K\u001a\u00020LH\u0016J%\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0001¢\u0006\u0004\bN\u0010OJ-\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030>2\u0006\u0010P\u001a\u00020@2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0001¢\u0006\u0004\bQ\u0010DJ!\u0010R\u001a\u00020\u001c*\u0004\u0018\u00010\u001c2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001c0TH\u0000¢\u0006\u0002\bUR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0019\u0010\u0010\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b$\u0010\u001fR\u0019\u0010\u0018\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b%\u0010\u001fR\u0019\u0010\u0019\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b&\u0010\u001fR\u0019\u0010\u0011\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b'\u0010\u001fR\u0019\u0010\u0015\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b(\u0010\u001fR\u0019\u0010\u0013\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b)\u0010\u001fR\u0019\u0010\u000f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b*\u0010\u001fR\u0019\u0010\r\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b+\u0010\u001fR\u0019\u0010\n\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b,\u0010\u001fR\u0019\u0010\u001a\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b-\u0010\u001fR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b.\u0010\u001fR\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b/\u0010\u001fR\u0019\u0010\u0014\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b0\u0010\u001fR\u0019\u0010\u0012\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b1\u0010\u001fR\u0019\u0010\u000e\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b2\u0010\u001fR\u0019\u0010\f\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b3\u0010\u001fR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b4\u0010\u001fR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b5\u0010\u001fR\u0019\u0010\u0016\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b6\u0010\u001fR\u0019\u0010\u0017\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b7\u0010\u001fR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b8\u0010\u001fR\u0019\u0010\t\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010 \u001a\u0004\b9\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006V"}, d2 = {"Landroidx/compose/material3/DatePickerColors;", "", "containerColor", "Landroidx/compose/ui/graphics/Color;", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContainerColor", "dayInSelectionRangeContentColor", "dividerColor", "dateTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getContainerColor-0d7_KjU", "()J", "J", "getCurrentYearContentColor-0d7_KjU", "getDateTextFieldColors", "()Landroidx/compose/material3/TextFieldColors;", "getDayContentColor-0d7_KjU", "getDayInSelectionRangeContainerColor-0d7_KjU", "getDayInSelectionRangeContentColor-0d7_KjU", "getDisabledDayContentColor-0d7_KjU", "getDisabledSelectedDayContainerColor-0d7_KjU", "getDisabledSelectedDayContentColor-0d7_KjU", "getDisabledSelectedYearContainerColor-0d7_KjU", "getDisabledSelectedYearContentColor-0d7_KjU", "getDisabledYearContentColor-0d7_KjU", "getDividerColor-0d7_KjU", "getHeadlineContentColor-0d7_KjU", "getNavigationContentColor-0d7_KjU", "getSelectedDayContainerColor-0d7_KjU", "getSelectedDayContentColor-0d7_KjU", "getSelectedYearContainerColor-0d7_KjU", "getSelectedYearContentColor-0d7_KjU", "getSubheadContentColor-0d7_KjU", "getTitleContentColor-0d7_KjU", "getTodayContentColor-0d7_KjU", "getTodayDateBorderColor-0d7_KjU", "getWeekdayContentColor-0d7_KjU", "getYearContentColor-0d7_KjU", "copy", "copy-tNwlRmA", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;)Landroidx/compose/material3/DatePickerColors;", "dayContainerColor", "Landroidx/compose/runtime/State;", "selected", "", "enabled", "animate", "dayContainerColor$material3_release", "(ZZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "isToday", "inRange", "dayContentColor$material3_release", "(ZZZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "yearContainerColor", "yearContainerColor$material3_release", "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "currentYear", "yearContentColor$material3_release", "takeOrElse", "block", "Lkotlin/Function0;", "takeOrElse$material3_release", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DatePickerColors {
    public static final int $stable = 0;
    private final long containerColor;
    private final long currentYearContentColor;
    private final androidx.compose.material3.TextFieldColors dateTextFieldColors;
    private final long dayContentColor;
    private final long dayInSelectionRangeContainerColor;
    private final long dayInSelectionRangeContentColor;
    private final long disabledDayContentColor;
    private final long disabledSelectedDayContainerColor;
    private final long disabledSelectedDayContentColor;
    private final long disabledSelectedYearContainerColor;
    private final long disabledSelectedYearContentColor;
    private final long disabledYearContentColor;
    private final long dividerColor;
    private final long headlineContentColor;
    private final long navigationContentColor;
    private final long selectedDayContainerColor;
    private final long selectedDayContentColor;
    private final long selectedYearContainerColor;
    private final long selectedYearContentColor;
    private final long subheadContentColor;
    private final long titleContentColor;
    private final long todayContentColor;
    private final long todayDateBorderColor;
    private final long weekdayContentColor;
    private final long yearContentColor;

    static {
            return
    }

    private DatePickerColors(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18, long r20, long r22, long r24, long r26, long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, androidx.compose.material3.TextFieldColors r52) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.containerColor = r1
            r1 = r6
            r0.titleContentColor = r1
            r1 = r8
            r0.headlineContentColor = r1
            r1 = r10
            r0.weekdayContentColor = r1
            r1 = r12
            r0.subheadContentColor = r1
            r1 = r14
            r0.navigationContentColor = r1
            r1 = r16
            r0.yearContentColor = r1
            r1 = r18
            r0.disabledYearContentColor = r1
            r1 = r20
            r0.currentYearContentColor = r1
            r1 = r22
            r0.selectedYearContentColor = r1
            r1 = r24
            r0.disabledSelectedYearContentColor = r1
            r1 = r26
            r0.selectedYearContainerColor = r1
            r1 = r28
            r0.disabledSelectedYearContainerColor = r1
            r1 = r30
            r0.dayContentColor = r1
            r1 = r32
            r0.disabledDayContentColor = r1
            r1 = r34
            r0.selectedDayContentColor = r1
            r1 = r36
            r0.disabledSelectedDayContentColor = r1
            r1 = r38
            r0.selectedDayContainerColor = r1
            r1 = r40
            r0.disabledSelectedDayContainerColor = r1
            r1 = r42
            r0.todayContentColor = r1
            r1 = r44
            r0.todayDateBorderColor = r1
            r1 = r46
            r0.dayInSelectionRangeContainerColor = r1
            r1 = r48
            r0.dayInSelectionRangeContentColor = r1
            r1 = r50
            r0.dividerColor = r1
            r1 = r52
            r0.dateTextFieldColors = r1
            return
    }

    public /* synthetic */ DatePickerColors(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, long r35, long r37, long r39, long r41, long r43, long r45, long r47, androidx.compose.material3.TextFieldColors r49, kotlin.jvm.internal.DefaultConstructorMarker r50) {
            r0 = this;
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r23, r25, r27, r29, r31, r33, r35, r37, r39, r41, r43, r45, r47, r49)
            return
    }

    /* renamed from: copy-tNwlRmA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.DatePickerColors m1674copytNwlRmA$default(androidx.compose.material3.DatePickerColors r17, long r18, long r20, long r22, long r24, long r26, long r28, long r30, long r32, long r34, long r36, long r38, long r40, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, long r58, long r60, long r62, long r64, androidx.compose.material3.TextFieldColors r66, int r67, java.lang.Object r68) {
            r0 = r17
            r1 = r67
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            long r2 = r0.containerColor
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L14
            long r4 = r0.titleContentColor
            goto L16
        L14:
            r4 = r20
        L16:
            r6 = r1 & 4
            if (r6 == 0) goto L1d
            long r6 = r0.headlineContentColor
            goto L1f
        L1d:
            r6 = r22
        L1f:
            r8 = r1 & 8
            if (r8 == 0) goto L26
            long r8 = r0.weekdayContentColor
            goto L28
        L26:
            r8 = r24
        L28:
            r10 = r1 & 16
            if (r10 == 0) goto L2f
            long r10 = r0.subheadContentColor
            goto L31
        L2f:
            r10 = r26
        L31:
            r12 = r1 & 32
            if (r12 == 0) goto L38
            long r12 = r0.navigationContentColor
            goto L3a
        L38:
            r12 = r28
        L3a:
            r14 = r1 & 64
            if (r14 == 0) goto L41
            long r14 = r0.yearContentColor
            goto L43
        L41:
            r14 = r30
        L43:
            r30 = r14
            r14 = r1 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L4c
            long r14 = r0.disabledYearContentColor
            goto L4e
        L4c:
            r14 = r32
        L4e:
            r32 = r14
            r14 = r1 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L57
            long r14 = r0.currentYearContentColor
            goto L59
        L57:
            r14 = r34
        L59:
            r34 = r14
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L62
            long r14 = r0.selectedYearContentColor
            goto L64
        L62:
            r14 = r36
        L64:
            r36 = r14
            r14 = r1 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L6d
            long r14 = r0.disabledSelectedYearContentColor
            goto L6f
        L6d:
            r14 = r38
        L6f:
            r38 = r14
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L78
            long r14 = r0.selectedYearContainerColor
            goto L7a
        L78:
            r14 = r40
        L7a:
            r40 = r14
            r14 = r1 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L83
            long r14 = r0.disabledSelectedYearContainerColor
            goto L85
        L83:
            r14 = r42
        L85:
            r42 = r14
            r14 = r1 & 8192(0x2000, float:1.148E-41)
            if (r14 == 0) goto L8e
            long r14 = r0.dayContentColor
            goto L90
        L8e:
            r14 = r44
        L90:
            r44 = r14
            r14 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r14 == 0) goto L99
            long r14 = r0.disabledDayContentColor
            goto L9b
        L99:
            r14 = r46
        L9b:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            r46 = r14
            if (r16 == 0) goto La7
            long r14 = r0.selectedDayContentColor
            goto La9
        La7:
            r14 = r48
        La9:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r1 & r16
            r48 = r14
            if (r16 == 0) goto Lb4
            long r14 = r0.disabledSelectedDayContentColor
            goto Lb6
        Lb4:
            r14 = r50
        Lb6:
            r16 = 131072(0x20000, float:1.83671E-40)
            r16 = r1 & r16
            r50 = r14
            if (r16 == 0) goto Lc1
            long r14 = r0.selectedDayContainerColor
            goto Lc3
        Lc1:
            r14 = r52
        Lc3:
            r16 = 262144(0x40000, float:3.67342E-40)
            r16 = r1 & r16
            r52 = r14
            if (r16 == 0) goto Lce
            long r14 = r0.disabledSelectedDayContainerColor
            goto Ld0
        Lce:
            r14 = r54
        Ld0:
            r16 = 524288(0x80000, float:7.34684E-40)
            r16 = r1 & r16
            r54 = r14
            if (r16 == 0) goto Ldb
            long r14 = r0.todayContentColor
            goto Ldd
        Ldb:
            r14 = r56
        Ldd:
            r16 = 1048576(0x100000, float:1.469368E-39)
            r16 = r1 & r16
            r56 = r14
            if (r16 == 0) goto Le8
            long r14 = r0.todayDateBorderColor
            goto Lea
        Le8:
            r14 = r58
        Lea:
            r16 = 2097152(0x200000, float:2.938736E-39)
            r16 = r1 & r16
            r58 = r14
            if (r16 == 0) goto Lf5
            long r14 = r0.dayInSelectionRangeContainerColor
            goto Lf7
        Lf5:
            r14 = r60
        Lf7:
            r16 = 4194304(0x400000, float:5.877472E-39)
            r16 = r1 & r16
            r60 = r14
            if (r16 == 0) goto L102
            long r14 = r0.dayInSelectionRangeContentColor
            goto L104
        L102:
            r14 = r62
        L104:
            r16 = 8388608(0x800000, float:1.1754944E-38)
            r16 = r1 & r16
            r62 = r14
            if (r16 == 0) goto L10f
            long r14 = r0.dividerColor
            goto L111
        L10f:
            r14 = r64
        L111:
            r16 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r16
            if (r1 == 0) goto L11a
            androidx.compose.material3.TextFieldColors r1 = r0.dateTextFieldColors
            goto L11c
        L11a:
            r1 = r66
        L11c:
            r18 = r2
            r20 = r4
            r22 = r6
            r24 = r8
            r26 = r10
            r28 = r12
            r64 = r14
            r66 = r1
            androidx.compose.material3.DatePickerColors r0 = r17.m1675copytNwlRmA(r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66)
            return r0
    }

    /* renamed from: copy-tNwlRmA  reason: not valid java name */
    public final androidx.compose.material3.DatePickerColors m1675copytNwlRmA(long r57, long r59, long r61, long r63, long r65, long r67, long r69, long r71, long r73, long r75, long r77, long r79, long r81, long r83, long r85, long r87, long r89, long r91, long r93, long r95, long r97, long r99, long r101, long r103, androidx.compose.material3.TextFieldColors r105) {
            r56 = this;
            r0 = r56
            r1 = 16
            int r3 = (r57 > r1 ? 1 : (r57 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb
            r6 = r57
            goto Le
        Lb:
            long r3 = r0.containerColor
            r6 = r3
        Le:
            int r3 = (r59 > r1 ? 1 : (r59 == r1 ? 0 : -1))
            if (r3 == 0) goto L15
            r8 = r59
            goto L18
        L15:
            long r3 = r0.titleContentColor
            r8 = r3
        L18:
            int r3 = (r61 > r1 ? 1 : (r61 == r1 ? 0 : -1))
            if (r3 == 0) goto L1f
            r10 = r61
            goto L22
        L1f:
            long r3 = r0.headlineContentColor
            r10 = r3
        L22:
            int r3 = (r63 > r1 ? 1 : (r63 == r1 ? 0 : -1))
            if (r3 == 0) goto L29
            r12 = r63
            goto L2c
        L29:
            long r3 = r0.weekdayContentColor
            r12 = r3
        L2c:
            int r3 = (r65 > r1 ? 1 : (r65 == r1 ? 0 : -1))
            if (r3 == 0) goto L33
            r14 = r65
            goto L36
        L33:
            long r3 = r0.subheadContentColor
            r14 = r3
        L36:
            int r3 = (r67 > r1 ? 1 : (r67 == r1 ? 0 : -1))
            if (r3 == 0) goto L3d
            r16 = r67
            goto L41
        L3d:
            long r3 = r0.navigationContentColor
            r16 = r3
        L41:
            int r3 = (r69 > r1 ? 1 : (r69 == r1 ? 0 : -1))
            if (r3 == 0) goto L48
            r18 = r69
            goto L4c
        L48:
            long r3 = r0.yearContentColor
            r18 = r3
        L4c:
            int r3 = (r71 > r1 ? 1 : (r71 == r1 ? 0 : -1))
            if (r3 == 0) goto L53
            r20 = r71
            goto L57
        L53:
            long r3 = r0.disabledYearContentColor
            r20 = r3
        L57:
            int r3 = (r73 > r1 ? 1 : (r73 == r1 ? 0 : -1))
            if (r3 == 0) goto L5e
            r22 = r73
            goto L62
        L5e:
            long r3 = r0.currentYearContentColor
            r22 = r3
        L62:
            int r3 = (r75 > r1 ? 1 : (r75 == r1 ? 0 : -1))
            if (r3 == 0) goto L69
            r24 = r75
            goto L6d
        L69:
            long r3 = r0.selectedYearContentColor
            r24 = r3
        L6d:
            int r3 = (r77 > r1 ? 1 : (r77 == r1 ? 0 : -1))
            if (r3 == 0) goto L74
            r26 = r77
            goto L78
        L74:
            long r3 = r0.disabledSelectedYearContentColor
            r26 = r3
        L78:
            int r3 = (r79 > r1 ? 1 : (r79 == r1 ? 0 : -1))
            if (r3 == 0) goto L7f
            r28 = r79
            goto L83
        L7f:
            long r3 = r0.selectedYearContainerColor
            r28 = r3
        L83:
            int r3 = (r81 > r1 ? 1 : (r81 == r1 ? 0 : -1))
            if (r3 == 0) goto L8a
            r30 = r81
            goto L8e
        L8a:
            long r3 = r0.disabledSelectedYearContainerColor
            r30 = r3
        L8e:
            int r3 = (r83 > r1 ? 1 : (r83 == r1 ? 0 : -1))
            if (r3 == 0) goto L95
            r32 = r83
            goto L99
        L95:
            long r3 = r0.dayContentColor
            r32 = r3
        L99:
            int r3 = (r85 > r1 ? 1 : (r85 == r1 ? 0 : -1))
            if (r3 == 0) goto La0
            r34 = r85
            goto La4
        La0:
            long r3 = r0.disabledDayContentColor
            r34 = r3
        La4:
            int r3 = (r87 > r1 ? 1 : (r87 == r1 ? 0 : -1))
            if (r3 == 0) goto Lab
            r36 = r87
            goto Laf
        Lab:
            long r3 = r0.selectedDayContentColor
            r36 = r3
        Laf:
            int r3 = (r89 > r1 ? 1 : (r89 == r1 ? 0 : -1))
            if (r3 == 0) goto Lb6
            r38 = r89
            goto Lba
        Lb6:
            long r3 = r0.disabledSelectedDayContentColor
            r38 = r3
        Lba:
            int r3 = (r91 > r1 ? 1 : (r91 == r1 ? 0 : -1))
            if (r3 == 0) goto Lc1
            r40 = r91
            goto Lc5
        Lc1:
            long r3 = r0.selectedDayContainerColor
            r40 = r3
        Lc5:
            int r3 = (r93 > r1 ? 1 : (r93 == r1 ? 0 : -1))
            if (r3 == 0) goto Lcc
            r42 = r93
            goto Ld0
        Lcc:
            long r3 = r0.disabledSelectedDayContainerColor
            r42 = r3
        Ld0:
            int r3 = (r95 > r1 ? 1 : (r95 == r1 ? 0 : -1))
            if (r3 == 0) goto Ld7
            r44 = r95
            goto Ldb
        Ld7:
            long r3 = r0.todayContentColor
            r44 = r3
        Ldb:
            int r3 = (r97 > r1 ? 1 : (r97 == r1 ? 0 : -1))
            if (r3 == 0) goto Le2
            r46 = r97
            goto Le6
        Le2:
            long r3 = r0.todayDateBorderColor
            r46 = r3
        Le6:
            int r3 = (r99 > r1 ? 1 : (r99 == r1 ? 0 : -1))
            if (r3 == 0) goto Led
            r48 = r99
            goto Lf1
        Led:
            long r3 = r0.dayInSelectionRangeContainerColor
            r48 = r3
        Lf1:
            int r3 = (r101 > r1 ? 1 : (r101 == r1 ? 0 : -1))
            if (r3 == 0) goto Lf8
            r50 = r101
            goto Lfc
        Lf8:
            long r3 = r0.dayInSelectionRangeContentColor
            r50 = r3
        Lfc:
            int r1 = (r103 > r1 ? 1 : (r103 == r1 ? 0 : -1))
            if (r1 == 0) goto L103
            r52 = r103
            goto L107
        L103:
            long r1 = r0.dividerColor
            r52 = r1
        L107:
            androidx.compose.material3.DatePickerColors$copy$25 r1 = new androidx.compose.material3.DatePickerColors$copy$25
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r2 = r105
            androidx.compose.material3.TextFieldColors r54 = r0.takeOrElse$material3_release(r2, r1)
            androidx.compose.material3.DatePickerColors r1 = new androidx.compose.material3.DatePickerColors
            r5 = r1
            r55 = 0
            r5.<init>(r6, r8, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r55)
            return r1
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> dayContainerColor$material3_release(boolean r9, boolean r10, boolean r11, androidx.compose.runtime.Composer r12, int r13) {
            r8 = this;
            java.lang.String r0 = "C(dayContainerColor)P(2,1):DatePicker.kt#uh7d8r"
            r1 = -1240482658(0xffffffffb60fbc9e, float:-2.141845E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.DatePickerColors.dayContainerColor (DatePicker.kt:929)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r0, r2)
        L14:
            if (r9 == 0) goto L1e
            if (r10 == 0) goto L1b
            long r9 = r8.selectedDayContainerColor
            goto L24
        L1b:
            long r9 = r8.disabledSelectedDayContainerColor
            goto L24
        L1e:
            androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.Companion
            long r9 = r9.m3875getTransparent0d7_KjU()
        L24:
            r0 = r9
            r9 = 0
            if (r11 == 0) goto L4c
            r10 = -217548653(0xfffffffff3087893, float:-1.0812346E31)
            r12.startReplaceGroup(r10)
            java.lang.String r10 = "937@45329L88"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r10)
            r10 = 100
            r11 = 6
            r13 = 0
            androidx.compose.animation.core.TweenSpec r9 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r10, r9, r13, r11, r13)
            r2 = r9
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            r6 = 0
            r7 = 12
            r3 = 0
            r4 = 0
            r5 = r12
            androidx.compose.runtime.State r9 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r0, r2, r3, r4, r5, r6, r7)
            r12.endReplaceGroup()
            goto L62
        L4c:
            r10 = -217433457(0xfffffffff30a3a8f, float:-1.095161E31)
            r12.startReplaceGroup(r10)
            java.lang.String r10 = "939@45447L28"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r10)
            androidx.compose.ui.graphics.Color r10 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
            androidx.compose.runtime.State r9 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r10, r12, r9)
            r12.endReplaceGroup()
        L62:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L6b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6b:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r9
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> dayContentColor$material3_release(boolean r9, boolean r10, boolean r11, boolean r12, androidx.compose.runtime.Composer r13, int r14) {
            r8 = this;
            java.lang.String r0 = "C(dayContentColor)P(2,3,1):DatePicker.kt#uh7d8r"
            r1 = -1233694918(0xffffffffb6774f3a, float:-3.6851984E-6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.DatePickerColors.dayContentColor (DatePicker.kt:897)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r0, r2)
        L14:
            if (r10 == 0) goto L1c
            if (r12 == 0) goto L1c
            long r9 = r8.selectedDayContentColor
        L1a:
            r0 = r9
            goto L3e
        L1c:
            if (r10 == 0) goto L23
            if (r12 != 0) goto L23
            long r9 = r8.disabledSelectedDayContentColor
            goto L1a
        L23:
            if (r11 == 0) goto L2a
            if (r12 == 0) goto L2a
            long r9 = r8.dayInSelectionRangeContentColor
            goto L1a
        L2a:
            if (r11 == 0) goto L31
            if (r12 != 0) goto L31
            long r9 = r8.disabledDayContentColor
            goto L1a
        L31:
            if (r9 == 0) goto L36
            long r9 = r8.todayContentColor
            goto L1a
        L36:
            if (r12 == 0) goto L3b
            long r9 = r8.dayContentColor
            goto L1a
        L3b:
            long r9 = r8.disabledDayContentColor
            goto L1a
        L3e:
            r9 = 0
            if (r11 == 0) goto L58
            r10 = -828488761(0xffffffffce9e43c7, float:-1.327621E9)
            r13.startReplaceGroup(r10)
            java.lang.String r10 = "910@44387L28"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r10)
            androidx.compose.ui.graphics.Color r10 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
            androidx.compose.runtime.State r9 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r10, r13, r9)
            r13.endReplaceGroup()
            goto L7b
        L58:
            r10 = -828426947(0xffffffffce9f353d, float:-1.3355332E9)
            r13.startReplaceGroup(r10)
            java.lang.String r10 = "913@44523L88"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r10)
            r10 = 100
            r11 = 6
            r12 = 0
            androidx.compose.animation.core.TweenSpec r9 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r10, r9, r12, r11, r12)
            r2 = r9
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            r6 = 0
            r7 = 12
            r3 = 0
            r4 = 0
            r5 = r13
            androidx.compose.runtime.State r9 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r0, r2, r3, r4, r5, r6, r7)
            r13.endReplaceGroup()
        L7b:
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L84
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L84:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r9
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof androidx.compose.material3.DatePickerColors
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            long r2 = r6.containerColor
            androidx.compose.material3.DatePickerColors r7 = (androidx.compose.material3.DatePickerColors) r7
            long r4 = r7.containerColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L13
            return r1
        L13:
            long r2 = r6.titleContentColor
            long r4 = r7.titleContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L1e
            return r1
        L1e:
            long r2 = r6.headlineContentColor
            long r4 = r7.headlineContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L29
            return r1
        L29:
            long r2 = r6.weekdayContentColor
            long r4 = r7.weekdayContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L34
            return r1
        L34:
            long r2 = r6.subheadContentColor
            long r4 = r7.subheadContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L3f
            return r1
        L3f:
            long r2 = r6.yearContentColor
            long r4 = r7.yearContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L4a
            return r1
        L4a:
            long r2 = r6.disabledYearContentColor
            long r4 = r7.disabledYearContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L55
            return r1
        L55:
            long r2 = r6.currentYearContentColor
            long r4 = r7.currentYearContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L60
            return r1
        L60:
            long r2 = r6.selectedYearContentColor
            long r4 = r7.selectedYearContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L6b
            return r1
        L6b:
            long r2 = r6.disabledSelectedYearContentColor
            long r4 = r7.disabledSelectedYearContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L76
            return r1
        L76:
            long r2 = r6.selectedYearContainerColor
            long r4 = r7.selectedYearContainerColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L81
            return r1
        L81:
            long r2 = r6.disabledSelectedYearContainerColor
            long r4 = r7.disabledSelectedYearContainerColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L8c
            return r1
        L8c:
            long r2 = r6.dayContentColor
            long r4 = r7.dayContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto L97
            return r1
        L97:
            long r2 = r6.disabledDayContentColor
            long r4 = r7.disabledDayContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto La2
            return r1
        La2:
            long r2 = r6.selectedDayContentColor
            long r4 = r7.selectedDayContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto Lad
            return r1
        Lad:
            long r2 = r6.disabledSelectedDayContentColor
            long r4 = r7.disabledSelectedDayContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto Lb8
            return r1
        Lb8:
            long r2 = r6.selectedDayContainerColor
            long r4 = r7.selectedDayContainerColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto Lc3
            return r1
        Lc3:
            long r2 = r6.disabledSelectedDayContainerColor
            long r4 = r7.disabledSelectedDayContainerColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto Lce
            return r1
        Lce:
            long r2 = r6.todayContentColor
            long r4 = r7.todayContentColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto Ld9
            return r1
        Ld9:
            long r2 = r6.todayDateBorderColor
            long r4 = r7.todayDateBorderColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto Le4
            return r1
        Le4:
            long r2 = r6.dayInSelectionRangeContainerColor
            long r4 = r7.dayInSelectionRangeContainerColor
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r0 != 0) goto Lef
            return r1
        Lef:
            long r2 = r6.dayInSelectionRangeContentColor
            long r4 = r7.dayInSelectionRangeContentColor
            boolean r7 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r2, r4)
            if (r7 != 0) goto Lfa
            return r1
        Lfa:
            r7 = 1
            return r7
    }

    /* renamed from: getContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1676getContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.containerColor
            return r0
    }

    /* renamed from: getCurrentYearContentColor-0d7_KjU  reason: not valid java name */
    public final long m1677getCurrentYearContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.currentYearContentColor
            return r0
    }

    public final androidx.compose.material3.TextFieldColors getDateTextFieldColors() {
            r1 = this;
            androidx.compose.material3.TextFieldColors r0 = r1.dateTextFieldColors
            return r0
    }

    /* renamed from: getDayContentColor-0d7_KjU  reason: not valid java name */
    public final long m1678getDayContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.dayContentColor
            return r0
    }

    /* renamed from: getDayInSelectionRangeContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1679getDayInSelectionRangeContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.dayInSelectionRangeContainerColor
            return r0
    }

    /* renamed from: getDayInSelectionRangeContentColor-0d7_KjU  reason: not valid java name */
    public final long m1680getDayInSelectionRangeContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.dayInSelectionRangeContentColor
            return r0
    }

    /* renamed from: getDisabledDayContentColor-0d7_KjU  reason: not valid java name */
    public final long m1681getDisabledDayContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledDayContentColor
            return r0
    }

    /* renamed from: getDisabledSelectedDayContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1682getDisabledSelectedDayContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledSelectedDayContainerColor
            return r0
    }

    /* renamed from: getDisabledSelectedDayContentColor-0d7_KjU  reason: not valid java name */
    public final long m1683getDisabledSelectedDayContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledSelectedDayContentColor
            return r0
    }

    /* renamed from: getDisabledSelectedYearContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1684getDisabledSelectedYearContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledSelectedYearContainerColor
            return r0
    }

    /* renamed from: getDisabledSelectedYearContentColor-0d7_KjU  reason: not valid java name */
    public final long m1685getDisabledSelectedYearContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledSelectedYearContentColor
            return r0
    }

    /* renamed from: getDisabledYearContentColor-0d7_KjU  reason: not valid java name */
    public final long m1686getDisabledYearContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.disabledYearContentColor
            return r0
    }

    /* renamed from: getDividerColor-0d7_KjU  reason: not valid java name */
    public final long m1687getDividerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.dividerColor
            return r0
    }

    /* renamed from: getHeadlineContentColor-0d7_KjU  reason: not valid java name */
    public final long m1688getHeadlineContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.headlineContentColor
            return r0
    }

    /* renamed from: getNavigationContentColor-0d7_KjU  reason: not valid java name */
    public final long m1689getNavigationContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.navigationContentColor
            return r0
    }

    /* renamed from: getSelectedDayContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1690getSelectedDayContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedDayContainerColor
            return r0
    }

    /* renamed from: getSelectedDayContentColor-0d7_KjU  reason: not valid java name */
    public final long m1691getSelectedDayContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedDayContentColor
            return r0
    }

    /* renamed from: getSelectedYearContainerColor-0d7_KjU  reason: not valid java name */
    public final long m1692getSelectedYearContainerColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedYearContainerColor
            return r0
    }

    /* renamed from: getSelectedYearContentColor-0d7_KjU  reason: not valid java name */
    public final long m1693getSelectedYearContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.selectedYearContentColor
            return r0
    }

    /* renamed from: getSubheadContentColor-0d7_KjU  reason: not valid java name */
    public final long m1694getSubheadContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.subheadContentColor
            return r0
    }

    /* renamed from: getTitleContentColor-0d7_KjU  reason: not valid java name */
    public final long m1695getTitleContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.titleContentColor
            return r0
    }

    /* renamed from: getTodayContentColor-0d7_KjU  reason: not valid java name */
    public final long m1696getTodayContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.todayContentColor
            return r0
    }

    /* renamed from: getTodayDateBorderColor-0d7_KjU  reason: not valid java name */
    public final long m1697getTodayDateBorderColor0d7_KjU() {
            r2 = this;
            long r0 = r2.todayDateBorderColor
            return r0
    }

    /* renamed from: getWeekdayContentColor-0d7_KjU  reason: not valid java name */
    public final long m1698getWeekdayContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.weekdayContentColor
            return r0
    }

    /* renamed from: getYearContentColor-0d7_KjU  reason: not valid java name */
    public final long m1699getYearContentColor0d7_KjU() {
            r2 = this;
            long r0 = r2.yearContentColor
            return r0
    }

    public int hashCode() {
            r3 = this;
            long r0 = r3.containerColor
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            long r1 = r3.titleContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.headlineContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.weekdayContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.subheadContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.yearContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledYearContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.currentYearContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedYearContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledSelectedYearContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedYearContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledSelectedYearContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.dayContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledDayContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedDayContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledSelectedDayContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.selectedDayContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.disabledSelectedDayContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.todayContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.todayDateBorderColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.dayInSelectionRangeContainerColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.dayInSelectionRangeContentColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.material3.TextFieldColors takeOrElse$material3_release(androidx.compose.material3.TextFieldColors r1, kotlin.jvm.functions.Function0<androidx.compose.material3.TextFieldColors> r2) {
            r0 = this;
            if (r1 != 0) goto L8
            java.lang.Object r1 = r2.invoke()
            androidx.compose.material3.TextFieldColors r1 = (androidx.compose.material3.TextFieldColors) r1
        L8:
            return r1
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> yearContainerColor$material3_release(boolean r9, boolean r10, androidx.compose.runtime.Composer r11, int r12) {
            r8 = this;
            java.lang.String r0 = "C(yearContainerColor)P(1)985@47010L122:DatePicker.kt#uh7d8r"
            r1 = -1306331107(0xffffffffb222f81d, float:-9.4860555E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.DatePickerColors.yearContainerColor (DatePicker.kt:978)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r0, r2)
        L14:
            if (r9 == 0) goto L1e
            if (r10 == 0) goto L1b
            long r9 = r8.selectedYearContainerColor
            goto L24
        L1b:
            long r9 = r8.disabledSelectedYearContainerColor
            goto L24
        L1e:
            androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.Companion
            long r9 = r9.m3875getTransparent0d7_KjU()
        L24:
            r0 = r9
            r9 = 0
            r10 = 6
            r12 = 100
            r2 = 0
            androidx.compose.animation.core.TweenSpec r9 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r12, r9, r2, r10, r2)
            r2 = r9
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            r6 = 0
            r7 = 12
            r3 = 0
            r4 = 0
            r5 = r11
            androidx.compose.runtime.State r9 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r0, r2, r3, r4, r5, r6, r7)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L44
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L44:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            return r9
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> yearContentColor$material3_release(boolean r9, boolean r10, boolean r11, androidx.compose.runtime.Composer r12, int r13) {
            r8 = this;
            java.lang.String r0 = "C(yearContentColor)P(!1,2)965@46323L122:DatePicker.kt#uh7d8r"
            r1 = 874111097(0x3419e079, float:1.4330898E-7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.DatePickerColors.yearContentColor (DatePicker.kt:955)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r13, r0, r2)
        L14:
            if (r10 == 0) goto L1c
            if (r11 == 0) goto L1c
            long r9 = r8.selectedYearContentColor
        L1a:
            r0 = r9
            goto L30
        L1c:
            if (r10 == 0) goto L23
            if (r11 != 0) goto L23
            long r9 = r8.disabledSelectedYearContentColor
            goto L1a
        L23:
            if (r9 == 0) goto L28
            long r9 = r8.currentYearContentColor
            goto L1a
        L28:
            if (r11 == 0) goto L2d
            long r9 = r8.yearContentColor
            goto L1a
        L2d:
            long r9 = r8.disabledYearContentColor
            goto L1a
        L30:
            r9 = 0
            r10 = 6
            r11 = 100
            r13 = 0
            androidx.compose.animation.core.TweenSpec r9 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r11, r9, r13, r10, r13)
            r2 = r9
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
            r6 = 0
            r7 = 12
            r3 = 0
            r4 = 0
            r5 = r12
            androidx.compose.runtime.State r9 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r0, r2, r3, r4, r5, r6, r7)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L4f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4f:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            return r9
    }
}
