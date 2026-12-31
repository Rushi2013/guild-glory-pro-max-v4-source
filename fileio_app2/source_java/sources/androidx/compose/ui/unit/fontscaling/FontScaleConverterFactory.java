package androidx.compose.ui.unit.fontscaling;
/* compiled from: FontScaleConverterFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\tH\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\tH\u0007J\u0013\u0010\u0019\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001a\u001a\u00020\tH\u0082\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\tH\u0002J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001cH\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\tH\u0007J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010#\u001a\u00020\rH\u0002J&\u0010$\u001a\u00020\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010#\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006&"}, d2 = {"Landroidx/compose/ui/unit/fontscaling/FontScaleConverterFactory;", "", "()V", "CommonFontSizes", "", "LookupTablesWriteLock", "", "[Ljava/lang/Object;", "MinScaleForNonLinear", "", "ScaleKeyMultiplier", "sLookupTables", "Landroidx/collection/SparseArrayCompat;", "Landroidx/compose/ui/unit/fontscaling/FontScaleConverter;", "getSLookupTables$annotations", "getSLookupTables", "()Landroidx/collection/SparseArrayCompat;", "setSLookupTables", "(Landroidx/collection/SparseArrayCompat;)V", "createInterpolatedTableBetween", "start", "end", "interpolationPoint", "forScale", "fontScale", "get", "scaleKey", "getKey", "", "getScaleFromKey", "key", "isNonLinearFontScalingActive", "", "put", "", "fontScaleConverter", "putInto", "table", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontScaleConverterFactory {
    public static final int $stable = 0;
    private static final float[] CommonFontSizes = null;
    public static final androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory INSTANCE = null;
    private static final java.lang.Object[] LookupTablesWriteLock = null;
    private static final float MinScaleForNonLinear = 1.03f;
    private static final float ScaleKeyMultiplier = 100.0f;
    private static volatile androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> sLookupTables;

    static {
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory r0 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory
            r0.<init>()
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.INSTANCE = r0
            r1 = 9
            float[] r2 = new float[r1]
            r2 = {x00c2: FILL_ARRAY_DATA  , data: [1090519040, 1092616192, 1094713344, 1096810496, 1099956224, 1101004800, 1103101952, 1106247680, 1120403456} // fill-array
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.CommonFontSizes = r2
            androidx.collection.SparseArrayCompat r2 = new androidx.collection.SparseArrayCompat
            r3 = 0
            r4 = 0
            r5 = 1
            r2.<init>(r4, r5, r3)
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables = r2
            java.lang.Object[] r2 = new java.lang.Object[r4]
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.LookupTablesWriteLock = r2
            monitor-enter(r2)
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r3 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r6 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable     // Catch: java.lang.Throwable -> Lbf
            float[] r7 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r7 = {x00d8: FILL_ARRAY_DATA  , data: [1090519040, 1092616192, 1094713344, 1096810496, 1099956224, 1101004800, 1103101952, 1106247680, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            float[] r8 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r8 = {x00ee: FILL_ARRAY_DATA  , data: [1091777331, 1094189056, 1096600781, 1099117363, 1100899942, 1101948518, 1103731098, 1106247680, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            r6.<init>(r7, r8)     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r6 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r6     // Catch: java.lang.Throwable -> Lbf
            r7 = 1066611507(0x3f933333, float:1.15)
            r0.putInto(r3, r7, r6)     // Catch: java.lang.Throwable -> Lbf
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r3 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r6 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable     // Catch: java.lang.Throwable -> Lbf
            float[] r7 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r7 = {x0104: FILL_ARRAY_DATA  , data: [1090519040, 1092616192, 1094713344, 1096810496, 1099956224, 1101004800, 1103101952, 1106247680, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            float[] r8 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r8 = {x011a: FILL_ARRAY_DATA  , data: [1093035622, 1095761920, 1098488218, 1100375654, 1101843661, 1102892237, 1104360243, 1106247680, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            r6.<init>(r7, r8)     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r6 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r6     // Catch: java.lang.Throwable -> Lbf
            r7 = 1067869798(0x3fa66666, float:1.3)
            r0.putInto(r3, r7, r6)     // Catch: java.lang.Throwable -> Lbf
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r3 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r6 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable     // Catch: java.lang.Throwable -> Lbf
            float[] r7 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r7 = {x0130: FILL_ARRAY_DATA  , data: [1090519040, 1092616192, 1094713344, 1096810496, 1099956224, 1101004800, 1103101952, 1106247680, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            float[] r8 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r8 = {x0146: FILL_ARRAY_DATA  , data: [1094713344, 1097859072, 1099956224, 1102053376, 1103101952, 1104150528, 1105199104, 1106247680, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            r6.<init>(r7, r8)     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r6 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r6     // Catch: java.lang.Throwable -> Lbf
            r7 = 1069547520(0x3fc00000, float:1.5)
            r0.putInto(r3, r7, r6)     // Catch: java.lang.Throwable -> Lbf
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r3 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r6 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable     // Catch: java.lang.Throwable -> Lbf
            float[] r7 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r7 = {x015c: FILL_ARRAY_DATA  , data: [1090519040, 1092616192, 1094713344, 1096810496, 1099956224, 1101004800, 1103101952, 1106247680, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            float[] r8 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r8 = {x0172: FILL_ARRAY_DATA  , data: [1097229926, 1099956224, 1101843661, 1103311667, 1104989389, 1106667110, 1107505971, 1108030259, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            r6.<init>(r7, r8)     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r6 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r6     // Catch: java.lang.Throwable -> Lbf
            r7 = 1072064102(0x3fe66666, float:1.8)
            r0.putInto(r3, r7, r6)     // Catch: java.lang.Throwable -> Lbf
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r3 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r6 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable     // Catch: java.lang.Throwable -> Lbf
            float[] r7 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r7 = {x0188: FILL_ARRAY_DATA  , data: [1090519040, 1092616192, 1094713344, 1096810496, 1099956224, 1101004800, 1103101952, 1106247680, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            float[] r1 = new float[r1]     // Catch: java.lang.Throwable -> Lbf
            r1 = {x019e: FILL_ARRAY_DATA  , data: [1098907648, 1101004800, 1103101952, 1104150528, 1106247680, 1107820544, 1108344832, 1108869120, 1120403456} // fill-array     // Catch: java.lang.Throwable -> Lbf
            r6.<init>(r7, r1)     // Catch: java.lang.Throwable -> Lbf
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r6 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r6     // Catch: java.lang.Throwable -> Lbf
            r1 = 1073741824(0x40000000, float:2.0)
            r0.putInto(r3, r1, r6)     // Catch: java.lang.Throwable -> Lbf
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r2)
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r1 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            int r1 = r1.keyAt(r4)
            float r0 = r0.getScaleFromKey(r1)
            r1 = 1008981770(0x3c23d70a, float:0.01)
            float r0 = r0 - r1
            r1 = 1065604874(0x3f83d70a, float:1.03)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lb3
            r4 = r5
        Lb3:
            if (r4 != 0) goto Lba
            java.lang.String r0 = "You should only apply non-linear scaling to font scales > 1"
            androidx.compose.ui.unit.InlineClassHelperKt.throwIllegalStateException(r0)
        Lba:
            r0 = 8
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.$stable = r0
            return
        Lbf:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
    }

    private FontScaleConverterFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    private final androidx.compose.ui.unit.fontscaling.FontScaleConverter createInterpolatedTableBetween(androidx.compose.ui.unit.fontscaling.FontScaleConverter r7, androidx.compose.ui.unit.fontscaling.FontScaleConverter r8, float r9) {
            r6 = this;
            float[] r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.CommonFontSizes
            int r1 = r0.length
            float[] r1 = new float[r1]
            int r0 = r0.length
            r2 = 0
        L7:
            if (r2 >= r0) goto L20
            float[] r3 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.CommonFontSizes
            r3 = r3[r2]
            float r4 = r7.convertSpToDp(r3)
            float r3 = r8.convertSpToDp(r3)
            androidx.compose.ui.unit.fontscaling.MathUtils r5 = androidx.compose.ui.unit.fontscaling.MathUtils.INSTANCE
            float r3 = r5.lerp(r4, r3, r9)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L7
        L20:
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r7 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable
            float[] r8 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.CommonFontSizes
            r7.<init>(r8, r1)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r7 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r7
            return r7
    }

    private final androidx.compose.ui.unit.fontscaling.FontScaleConverter get(float r2) {
            r1 = this;
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            int r2 = r1.getKey(r2)
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r2 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r2
            return r2
    }

    private final int getKey(float r2) {
            r1 = this;
            r0 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 * r0
            int r2 = (int) r2
            return r2
    }

    public static /* synthetic */ void getSLookupTables$annotations() {
            return
    }

    private final float getScaleFromKey(int r2) {
            r1 = this;
            float r2 = (float) r2
            r0 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r0
            return r2
    }

    private final void put(float r4, androidx.compose.ui.unit.fontscaling.FontScaleConverter r5) {
            r3 = this;
            java.lang.Object[] r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.LookupTablesWriteLock
            monitor-enter(r0)
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory r1 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.INSTANCE     // Catch: java.lang.Throwable -> L14
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r2 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables     // Catch: java.lang.Throwable -> L14
            androidx.collection.SparseArrayCompat r2 = r2.clone()     // Catch: java.lang.Throwable -> L14
            r1.putInto(r2, r4, r5)     // Catch: java.lang.Throwable -> L14
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables = r2     // Catch: java.lang.Throwable -> L14
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)
            return
        L14:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    private final void putInto(androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r1, float r2, androidx.compose.ui.unit.fontscaling.FontScaleConverter r3) {
            r0 = this;
            int r2 = r0.getKey(r2)
            r1.put(r2, r3)
            return
    }

    public final androidx.compose.ui.unit.fontscaling.FontScaleConverter forScale(float r9) {
            r8 = this;
            boolean r0 = r8.isNonLinearFontScalingActive(r9)
            if (r0 != 0) goto L8
            r9 = 0
            return r9
        L8:
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.INSTANCE
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = r0.get(r9)
            if (r0 == 0) goto L11
            return r0
        L11:
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            int r1 = r8.getKey(r9)
            int r0 = r0.indexOfKey(r1)
            if (r0 < 0) goto L26
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r9 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            java.lang.Object r9 = r9.valueAt(r0)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r9 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r9
            return r9
        L26:
            r1 = 1
            int r0 = r0 + r1
            int r0 = -r0
            int r2 = r0 + (-1)
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r3 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            int r3 = r3.size()
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r0 < r3) goto L49
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r0 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable
            float[] r2 = new float[r1]
            r3 = 0
            r2[r3] = r4
            float[] r1 = new float[r1]
            r1[r3] = r9
            r0.<init>(r2, r1)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r0
            r8.put(r9, r0)
            goto L8b
        L49:
            if (r2 >= 0) goto L55
            androidx.compose.ui.unit.fontscaling.FontScaleConverterTable r1 = new androidx.compose.ui.unit.fontscaling.FontScaleConverterTable
            float[] r2 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.CommonFontSizes
            r1.<init>(r2, r2)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r1 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r1
            goto L67
        L55:
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r1 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            int r1 = r1.keyAt(r2)
            float r4 = r8.getScaleFromKey(r1)
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r1 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            java.lang.Object r1 = r1.valueAt(r2)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r1 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r1
        L67:
            r5 = r4
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r2 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            int r2 = r2.keyAt(r0)
            float r6 = r8.getScaleFromKey(r2)
            androidx.compose.ui.unit.fontscaling.MathUtils r2 = androidx.compose.ui.unit.fontscaling.MathUtils.INSTANCE
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r7 = r9
            float r2 = r2.constrainedMap(r3, r4, r5, r6, r7)
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r3 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            java.lang.Object r0 = r3.valueAt(r0)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r0
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r0 = r8.createInterpolatedTableBetween(r1, r0, r2)
            r8.put(r9, r0)
        L8b:
            return r0
    }

    public final androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> getSLookupTables() {
            r1 = this;
            androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r0 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables
            return r0
    }

    public final boolean isNonLinearFontScalingActive(float r2) {
            r1 = this;
            r0 = 1065604874(0x3f83d70a, float:1.03)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 < 0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    public final void setSLookupTables(androidx.collection.SparseArrayCompat<androidx.compose.ui.unit.fontscaling.FontScaleConverter> r1) {
            r0 = this;
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.sLookupTables = r1
            return
    }
}
