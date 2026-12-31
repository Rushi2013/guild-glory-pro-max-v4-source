package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 %2\u00020\u0001:\u0001%B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R$\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R+\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R$\u0010\u001b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00038V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\rR\u0011\u0010\u001e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0011R1\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020 8V@VX\u0096\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b\"\u0010\u000b\"\u0004\b#\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/material3/TimePickerStateImpl;", "Landroidx/compose/material3/TimePickerState;", "initialHour", "", "initialMinute", "is24Hour", "", "(IIZ)V", "value", "hour", "getHour", "()I", "setHour", "(I)V", "hourState", "Landroidx/compose/runtime/MutableIntState;", "getHourState", "()Landroidx/compose/runtime/MutableIntState;", "is24hour", "()Z", "set24hour", "(Z)V", "<set-?>", "isAfternoon", "setAfternoon", "isAfternoon$delegate", "Landroidx/compose/runtime/MutableState;", "minute", "getMinute", "setMinute", "minuteState", "getMinuteState", "Landroidx/compose/material3/TimePickerSelectionMode;", "selection", "getSelection-yecRtBI", "setSelection-6_8s6DQ", "selection$delegate", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TimePickerStateImpl implements androidx.compose.material3.TimePickerState {
    public static final androidx.compose.material3.TimePickerStateImpl.Companion Companion = null;
    private final androidx.compose.runtime.MutableIntState hourState;
    private boolean is24hour;
    private final androidx.compose.runtime.MutableState isAfternoon$delegate;
    private final androidx.compose.runtime.MutableIntState minuteState;
    private final androidx.compose.runtime.MutableState selection$delegate;

    /* compiled from: TimePicker.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/TimePickerStateImpl$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/TimePickerStateImpl;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.TimePickerStateImpl, ?> Saver() {
                r2 = this;
                androidx.compose.material3.TimePickerStateImpl$Companion$Saver$1 r0 = androidx.compose.material3.TimePickerStateImpl$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.material3.TimePickerStateImpl$Companion$Saver$2 r1 = androidx.compose.material3.TimePickerStateImpl$Companion$Saver$2.INSTANCE
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
                return r0
        }
    }

    static {
            androidx.compose.material3.TimePickerStateImpl$Companion r0 = new androidx.compose.material3.TimePickerStateImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.TimePickerStateImpl.Companion = r0
            return
    }

    public TimePickerStateImpl(int r4, int r5, boolean r6) {
            r3 = this;
            r3.<init>()
            if (r4 < 0) goto L4e
            r0 = 24
            if (r4 >= r0) goto L4e
            if (r5 < 0) goto L42
            r0 = 60
            if (r5 >= r0) goto L42
            r3.is24hour = r6
            androidx.compose.material3.TimePickerSelectionMode$Companion r6 = androidx.compose.material3.TimePickerSelectionMode.Companion
            int r6 = r6.m2431getHouryecRtBI()
            androidx.compose.material3.TimePickerSelectionMode r6 = androidx.compose.material3.TimePickerSelectionMode.m2424boximpl(r6)
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r6 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r6, r0, r1, r0)
            r3.selection$delegate = r6
            r6 = 12
            if (r4 < r6) goto L29
            r2 = 1
            goto L2a
        L29:
            r2 = 0
        L2a:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r0, r1, r0)
            r3.isAfternoon$delegate = r0
            int r4 = r4 % r6
            androidx.compose.runtime.MutableIntState r4 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r4)
            r3.hourState = r4
            androidx.compose.runtime.MutableIntState r4 = androidx.compose.runtime.SnapshotIntStateKt.mutableIntStateOf(r5)
            r3.minuteState = r4
            return
        L42:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "initialMinute should be in [0..59] range"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L4e:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "initialHour should in [0..23] range"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    @Override // androidx.compose.material3.TimePickerState
    public int getHour() {
            r2 = this;
            androidx.compose.runtime.MutableIntState r0 = r2.hourState
            int r0 = r0.getIntValue()
            boolean r1 = r2.isAfternoon()
            if (r1 == 0) goto Lf
            r1 = 12
            goto L10
        Lf:
            r1 = 0
        L10:
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.runtime.MutableIntState getHourState() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.hourState
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    public int getMinute() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.minuteState
            int r0 = r0.getIntValue()
            return r0
    }

    public final androidx.compose.runtime.MutableIntState getMinuteState() {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.minuteState
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    /* renamed from: getSelection-yecRtBI */
    public int mo1438getSelectionyecRtBI() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.selection$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material3.TimePickerSelectionMode r0 = (androidx.compose.material3.TimePickerSelectionMode) r0
            int r0 = r0.m2430unboximpl()
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    public boolean is24hour() {
            r1 = this;
            boolean r0 = r1.is24hour
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    public boolean isAfternoon() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isAfternoon$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.material3.TimePickerState
    public void set24hour(boolean r1) {
            r0 = this;
            r0.is24hour = r1
            return
    }

    @Override // androidx.compose.material3.TimePickerState
    public void setAfternoon(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isAfternoon$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.material3.TimePickerState
    public void setHour(int r3) {
            r2 = this;
            r0 = 12
            if (r3 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            r2.setAfternoon(r1)
            androidx.compose.runtime.MutableIntState r1 = r2.hourState
            int r3 = r3 % r0
            r1.setIntValue(r3)
            return
    }

    @Override // androidx.compose.material3.TimePickerState
    public void setMinute(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableIntState r0 = r1.minuteState
            r0.setIntValue(r2)
            return
    }

    @Override // androidx.compose.material3.TimePickerState
    /* renamed from: setSelection-6_8s6DQ */
    public void mo1439setSelection6_8s6DQ(int r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.selection$delegate
            androidx.compose.material3.TimePickerSelectionMode r2 = androidx.compose.material3.TimePickerSelectionMode.m2424boximpl(r2)
            r0.setValue(r2)
            return
    }
}
