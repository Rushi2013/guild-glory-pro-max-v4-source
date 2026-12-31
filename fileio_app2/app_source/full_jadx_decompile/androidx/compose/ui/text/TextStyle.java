package androidx.compose.ui.text;
/* compiled from: TextStyle.kt */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\bU\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 £\u00012\u00020\u0001:\u0002£\u0001B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006BÕ\u0001\b\u0017\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010%\u001a\u00020\n\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'¢\u0006\u0002\u0010(Bí\u0001\b\u0017\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010%\u001a\u00020\n\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,¢\u0006\u0002\u0010-B\u0085\u0002\b\u0017\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010%\u001a\u00020\n\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101¢\u0006\u0002\u00102B\u009d\u0002\b\u0017\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010%\u001a\u00020\n\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000106¢\u0006\u0002\u00107B\u0095\u0002\b\u0016\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\b\b\u0002\u0010%\u001a\u00020\n\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020/\u0012\b\b\u0002\u00100\u001a\u000201\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000106¢\u0006\u0002\u00108B\u009f\u0002\b\u0016\u0012\b\u00109\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010;\u001a\u00020<\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u0010!\u001a\u00020\"\u0012\b\b\u0002\u0010#\u001a\u00020$\u0012\b\b\u0002\u0010%\u001a\u00020\n\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020/\u0012\b\b\u0002\u00100\u001a\u000201\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000106¢\u0006\u0002\u0010=B§\u0002\b\u0017\u0012\b\u00109\u001a\u0004\u0018\u00010:\u0012\b\b\u0002\u0010;\u001a\u00020<\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0015\u001a\u00020\n\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\b\u0002\u0010\u001c\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u00103\u001a\u0004\u0018\u000104\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010%\u001a\u00020\n\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u000101\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000106¢\u0006\u0002\u0010>B#\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*¢\u0006\u0002\u0010?J«\u0002\u0010\u0082\u0001\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u00010:2\b\b\u0002\u0010;\u001a\u00020<2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u0002012\n\b\u0002\u00105\u001a\u0004\u0018\u000106ø\u0001\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001Jµ\u0002\u0010\u0082\u0001\u001a\u00020\u00002\b\u00109\u001a\u0004\u0018\u00010:2\b\b\u0002\u0010;\u001a\u00020<2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\n\b\u0002\u00105\u001a\u0004\u0018\u000106H\u0007ø\u0001\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J¡\u0002\u0010\u0082\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u0002012\n\b\u0002\u00105\u001a\u0004\u0018\u000106ø\u0001\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J«\u0002\u0010\u0082\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\n\b\u0002\u00105\u001a\u0004\u0018\u000106H\u0007ø\u0001\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001Jã\u0001\u0010\u0082\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0007ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001Jû\u0001\u0010\u0082\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,H\u0007ø\u0001\u0000¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0093\u0002\u0010\u0082\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u000101H\u0007ø\u0001\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0016\u0010\u0091\u0001\u001a\u00030\u0092\u00012\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0011\u0010\u0094\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u0000J\u0011\u0010\u0095\u0001\u001a\u00030\u0092\u00012\u0007\u0010\u0093\u0001\u001a\u00020\u0000J\n\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0016J\u0010\u0010\u0098\u0001\u001a\u00030\u0097\u0001H\u0000¢\u0006\u0003\b\u0099\u0001J£\u0002\u0010\u009a\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u0002012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u00105\u001a\u0004\u0018\u000106H\u0007ø\u0001\u0000¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J«\u0002\u0010\u009a\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\n\b\u0002\u00103\u001a\u0004\u0018\u0001042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010$2\b\b\u0002\u0010%\u001a\u00020\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010,2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\n\b\u0002\u00100\u001a\u0004\u0018\u0001012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\n\b\u0002\u00105\u001a\u0004\u0018\u000106H\u0007ø\u0001\u0000¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0012\u0010\u009a\u0001\u001a\u00020\u00002\u0007\u0010\u0093\u0001\u001a\u00020\u0005H\u0007J\u0012\u0010\u009a\u0001\u001a\u00020\u00002\u0007\u0010\u0093\u0001\u001a\u00020\u0003H\u0007J\u0016\u0010\u009a\u0001\u001a\u00020\u00002\u000b\b\u0002\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0000H\u0007J\u0013\u0010\u009f\u0001\u001a\u00020\u00002\u0007\u0010\u0093\u0001\u001a\u00020\u0005H\u0087\u0002J\u0013\u0010\u009f\u0001\u001a\u00020\u00002\u0007\u0010\u0093\u0001\u001a\u00020\u0003H\u0087\u0002J\u0013\u0010\u009f\u0001\u001a\u00020\u00002\u0007\u0010\u0093\u0001\u001a\u00020\u0000H\u0087\u0002J\t\u0010 \u0001\u001a\u00020\u0005H\u0007J\t\u0010¡\u0001\u001a\u00020\u0003H\u0007J\t\u0010¢\u0001\u001a\u00020\u0014H\u0016R\u0011\u0010;\u001a\u00020<8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0017\u0010\u001c\u001a\u00020\b8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00178Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0013\u00109\u001a\u0004\u0018\u00010:8F¢\u0006\u0006\u001a\u0004\bF\u0010GR\u0017\u0010\u0007\u001a\u00020\b8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bH\u0010CR\"\u0010I\u001a\u0004\u0018\u0001018GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\"\u0010N\u001a\u0004\u0018\u00010/8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bO\u0010K\u001a\u0004\bP\u0010QR\"\u0010R\u001a\u0004\u0018\u00010\"8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bS\u0010K\u001a\u0004\bT\u0010UR\"\u0010V\u001a\u0004\u0018\u00010$8GX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\bW\u0010K\u001a\u0004\bX\u0010YR\u0013\u00103\u001a\u0004\u0018\u0001048F¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\\\u0010]R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u00148F¢\u0006\u0006\u001a\u0004\b^\u0010_R\u0017\u0010\t\u001a\u00020\n8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b`\u0010CR\u0019\u0010\r\u001a\u0004\u0018\u00010\u000e8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00108Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0017\u00100\u001a\u0002018Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0017\u0010\u0015\u001a\u00020\n8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bi\u0010CR\u0017\u0010.\u001a\u00020/8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bj\u0010hR\u0017\u0010%\u001a\u00020\n8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bk\u0010CR\u0013\u0010+\u001a\u0004\u0018\u00010,8F¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b8F¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bp\u0010qR\u0013\u0010)\u001a\u0004\u0018\u00010*¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0013\u0010\u001f\u001a\u0004\u0018\u00010 8F¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR\u0017\u0010!\u001a\u00020\"8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bx\u0010hR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e8F¢\u0006\u0006\u001a\u0004\by\u0010zR\u0017\u0010#\u001a\u00020$8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b{\u0010hR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0013\u0010&\u001a\u0004\u0018\u00010'8F¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0015\u00105\u001a\u0004\u0018\u0001068F¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¤\u0001"}, d2 = {"Landroidx/compose/ui/text/TextStyle;", "", "spanStyle", "Landroidx/compose/ui/text/SpanStyle;", "paragraphStyle", "Landroidx/compose/ui/text/ParagraphStyle;", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/ParagraphStyle;)V", "color", "Landroidx/compose/ui/graphics/Color;", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontFeatureSettings", "", "letterSpacing", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "textGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "background", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "textDirection", "Landroidx/compose/ui/text/style/TextDirection;", "lineHeight", "textIndent", "Landroidx/compose/ui/text/style/TextIndent;", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "platformStyle", "Landroidx/compose/ui/text/PlatformTextStyle;", "lineHeightStyle", "Landroidx/compose/ui/text/style/LineHeightStyle;", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "lineBreak", "Landroidx/compose/ui/text/style/LineBreak;", "hyphens", "Landroidx/compose/ui/text/style/Hyphens;", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "textMotion", "Landroidx/compose/ui/text/style/TextMotion;", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Landroidx/compose/ui/text/style/TextMotion;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "", "(Landroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Landroidx/compose/ui/text/style/TextMotion;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/ParagraphStyle;Landroidx/compose/ui/text/PlatformTextStyle;)V", "getAlpha", "()F", "getBackground-0d7_KjU", "()J", "getBaselineShift-5SSeXJ0", "()Landroidx/compose/ui/text/style/BaselineShift;", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "getColor-0d7_KjU", "deprecated_boxing_hyphens", "getHyphens-EaSxIns$annotations", "()V", "getHyphens-EaSxIns", "()Landroidx/compose/ui/text/style/Hyphens;", "deprecated_boxing_lineBreak", "getLineBreak-LgCVezo$annotations", "getLineBreak-LgCVezo", "()Landroidx/compose/ui/text/style/LineBreak;", "deprecated_boxing_textAlign", "getTextAlign-buA522U$annotations", "getTextAlign-buA522U", "()Landroidx/compose/ui/text/style/TextAlign;", "deprecated_boxing_textDirection", "getTextDirection-mmuk1to$annotations", "getTextDirection-mmuk1to", "()Landroidx/compose/ui/text/style/TextDirection;", "getDrawStyle", "()Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "getFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "getFontFeatureSettings", "()Ljava/lang/String;", "getFontSize-XSAIIZE", "getFontStyle-4Lr2A7w", "()Landroidx/compose/ui/text/font/FontStyle;", "getFontSynthesis-ZQGJjVo", "()Landroidx/compose/ui/text/font/FontSynthesis;", "getFontWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "getHyphens-vmbZdU8", "()I", "getLetterSpacing-XSAIIZE", "getLineBreak-rAG3T2k", "getLineHeight-XSAIIZE", "getLineHeightStyle", "()Landroidx/compose/ui/text/style/LineHeightStyle;", "getLocaleList", "()Landroidx/compose/ui/text/intl/LocaleList;", "getParagraphStyle$ui_text_release", "()Landroidx/compose/ui/text/ParagraphStyle;", "getPlatformStyle", "()Landroidx/compose/ui/text/PlatformTextStyle;", "getShadow", "()Landroidx/compose/ui/graphics/Shadow;", "getSpanStyle$ui_text_release", "()Landroidx/compose/ui/text/SpanStyle;", "getTextAlign-e0LSkKk", "getTextDecoration", "()Landroidx/compose/ui/text/style/TextDecoration;", "getTextDirection-s_7X-co", "getTextGeometricTransform", "()Landroidx/compose/ui/text/style/TextGeometricTransform;", "getTextIndent", "()Landroidx/compose/ui/text/style/TextIndent;", "getTextMotion", "()Landroidx/compose/ui/text/style/TextMotion;", "copy", "copy-Ns73l9s", "(Landroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/TextStyle;", "copy-aIRg9q4", "(Landroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Landroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/TextStyle;", "copy-p1EtxEg", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/TextStyle;", "copy-v2rsoow", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Landroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/TextStyle;", "copy-HL5avdY", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;)Landroidx/compose/ui/text/TextStyle;", "copy-NOaFTUo", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;)Landroidx/compose/ui/text/TextStyle;", "copy-CXVQc50", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;)Landroidx/compose/ui/text/TextStyle;", "equals", "", "other", "hasSameDrawAffectingAttributes", "hasSameLayoutAffectingAttributes", "hashCode", "", "hashCodeLayoutAffectingAttributes", "hashCodeLayoutAffectingAttributes$ui_text_release", "merge", "merge-dA7vx0o", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/TextStyle;", "merge-Z1GrekI", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/text/style/TextAlign;Landroidx/compose/ui/text/style/TextDirection;JLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/style/LineHeightStyle;Landroidx/compose/ui/text/style/LineBreak;Landroidx/compose/ui/text/style/Hyphens;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/TextStyle;", "plus", "toParagraphStyle", "toSpanStyle", "toString", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextStyle {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.TextStyle.Companion Companion = null;
    private static final androidx.compose.ui.text.TextStyle Default = null;
    private final androidx.compose.ui.text.ParagraphStyle paragraphStyle;
    private final androidx.compose.ui.text.PlatformTextStyle platformStyle;
    private final androidx.compose.ui.text.SpanStyle spanStyle;

    /* compiled from: TextStyle.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/text/TextStyle$Companion;", "", "()V", "Default", "Landroidx/compose/ui/text/TextStyle;", "getDefault$annotations", "getDefault", "()Landroidx/compose/ui/text/TextStyle;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getDefault$annotations() {
                return
        }

        public final androidx.compose.ui.text.TextStyle getDefault() {
                r1 = this;
                androidx.compose.ui.text.TextStyle r0 = androidx.compose.ui.text.TextStyle.access$getDefault$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.TextStyle$Companion r0 = new androidx.compose.ui.text.TextStyle$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.TextStyle.Companion = r0
            androidx.compose.ui.text.TextStyle r0 = new androidx.compose.ui.text.TextStyle
            r2 = r0
            r32 = 16777215(0xffffff, float:2.3509886E-38)
            r33 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r2.<init>(r3, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32, r33)
            androidx.compose.ui.text.TextStyle.Default = r0
            return
    }

    private TextStyle(long r26, long r28, androidx.compose.ui.text.font.FontWeight r30, androidx.compose.ui.text.font.FontStyle r31, androidx.compose.ui.text.font.FontSynthesis r32, androidx.compose.ui.text.font.FontFamily r33, java.lang.String r34, long r35, androidx.compose.ui.text.style.BaselineShift r37, androidx.compose.ui.text.style.TextGeometricTransform r38, androidx.compose.ui.text.intl.LocaleList r39, long r40, androidx.compose.ui.text.style.TextDecoration r42, androidx.compose.ui.graphics.Shadow r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44, int r45, int r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.PlatformTextStyle r50, androidx.compose.ui.text.style.LineHeightStyle r51, int r52, int r53, androidx.compose.ui.text.style.TextMotion r54) {
            r25 = this;
            r0 = r50
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            r23 = 0
            if (r0 == 0) goto Lf
            androidx.compose.ui.text.PlatformSpanStyle r1 = r50.getSpanStyle()
            r20 = r1
            goto L11
        Lf:
            r20 = r23
        L11:
            r22 = 0
            r1 = r15
            r2 = r26
            r4 = r28
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r13 = r37
            r14 = r38
            r24 = r15
            r15 = r39
            r16 = r40
            r18 = r42
            r19 = r43
            r21 = r44
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22)
            androidx.compose.ui.text.ParagraphStyle r1 = new androidx.compose.ui.text.ParagraphStyle
            if (r0 == 0) goto L3f
            androidx.compose.ui.text.PlatformParagraphStyle r23 = r50.getParagraphStyle()
        L3f:
            r2 = 0
            r26 = r1
            r27 = r45
            r28 = r46
            r29 = r47
            r31 = r49
            r32 = r23
            r33 = r51
            r34 = r52
            r35 = r53
            r36 = r54
            r37 = r2
            r26.<init>(r27, r28, r29, r31, r32, r33, r34, r35, r36, r37)
            r2 = r25
            r3 = r24
            r2.<init>(r3, r1, r0)
            return
    }

    public /* synthetic */ TextStyle(long r31, long r33, androidx.compose.ui.text.font.FontWeight r35, androidx.compose.ui.text.font.FontStyle r36, androidx.compose.ui.text.font.FontSynthesis r37, androidx.compose.ui.text.font.FontFamily r38, java.lang.String r39, long r40, androidx.compose.ui.text.style.BaselineShift r42, androidx.compose.ui.text.style.TextGeometricTransform r43, androidx.compose.ui.text.intl.LocaleList r44, long r45, androidx.compose.ui.text.style.TextDecoration r47, androidx.compose.ui.graphics.Shadow r48, androidx.compose.ui.graphics.drawscope.DrawStyle r49, int r50, int r51, long r52, androidx.compose.ui.text.style.TextIndent r54, androidx.compose.ui.text.PlatformTextStyle r55, androidx.compose.ui.text.style.LineHeightStyle r56, int r57, int r58, androidx.compose.ui.text.style.TextMotion r59, int r60, kotlin.jvm.internal.DefaultConstructorMarker r61) {
            r30 = this;
            r0 = r60
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r31
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r33
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r35
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r36
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r37
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r38
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r39
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r40
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r42
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r43
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r44
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r45
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r47
        L7e:
            r18 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r48
        L88:
            r19 = r6
            r6 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L90
            r6 = 0
            goto L92
        L90:
            r6 = r49
        L92:
            r20 = 32768(0x8000, float:4.5918E-41)
            r20 = r0 & r20
            if (r20 == 0) goto La0
            androidx.compose.ui.text.style.TextAlign$Companion r20 = androidx.compose.ui.text.style.TextAlign.Companion
            int r20 = r20.m6194getUnspecifiede0LSkKk()
            goto La2
        La0:
            r20 = r50
        La2:
            r21 = 65536(0x10000, float:9.1835E-41)
            r21 = r0 & r21
            if (r21 == 0) goto Laf
            androidx.compose.ui.text.style.TextDirection$Companion r21 = androidx.compose.ui.text.style.TextDirection.Companion
            int r21 = r21.m6207getUnspecifieds_7Xco()
            goto Lb1
        Laf:
            r21 = r51
        Lb1:
            r22 = 131072(0x20000, float:1.83671E-40)
            r22 = r0 & r22
            if (r22 == 0) goto Lbe
            androidx.compose.ui.unit.TextUnit$Companion r22 = androidx.compose.ui.unit.TextUnit.Companion
            long r22 = r22.m6503getUnspecifiedXSAIIZE()
            goto Lc0
        Lbe:
            r22 = r52
        Lc0:
            r24 = 262144(0x40000, float:3.67342E-40)
            r24 = r0 & r24
            if (r24 == 0) goto Lc9
            r24 = 0
            goto Lcb
        Lc9:
            r24 = r54
        Lcb:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r0 & r25
            if (r25 == 0) goto Ld4
            r25 = 0
            goto Ld6
        Ld4:
            r25 = r55
        Ld6:
            r26 = 1048576(0x100000, float:1.469368E-39)
            r26 = r0 & r26
            if (r26 == 0) goto Ldf
            r26 = 0
            goto Le1
        Ldf:
            r26 = r56
        Le1:
            r27 = 2097152(0x200000, float:2.938736E-39)
            r27 = r0 & r27
            if (r27 == 0) goto Lee
            androidx.compose.ui.text.style.LineBreak$Companion r27 = androidx.compose.ui.text.style.LineBreak.Companion
            int r27 = r27.m6121getUnspecifiedrAG3T2k()
            goto Lf0
        Lee:
            r27 = r57
        Lf0:
            r28 = 4194304(0x400000, float:5.877472E-39)
            r28 = r0 & r28
            if (r28 == 0) goto Lfd
            androidx.compose.ui.text.style.Hyphens$Companion r28 = androidx.compose.ui.text.style.Hyphens.Companion
            int r28 = r28.m6100getUnspecifiedvmbZdU8()
            goto Lff
        Lfd:
            r28 = r58
        Lff:
            r29 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r29
            if (r0 == 0) goto L107
            r0 = 0
            goto L109
        L107:
            r0 = r59
        L109:
            r29 = 0
            r61 = r29
            r31 = r30
            r32 = r1
            r34 = r3
            r36 = r5
            r37 = r7
            r38 = r8
            r39 = r9
            r40 = r10
            r41 = r11
            r43 = r13
            r44 = r14
            r45 = r15
            r46 = r16
            r48 = r18
            r49 = r19
            r50 = r6
            r51 = r20
            r52 = r21
            r53 = r22
            r55 = r24
            r56 = r25
            r57 = r26
            r58 = r27
            r59 = r28
            r60 = r0
            r31.<init>(r32, r34, r36, r37, r38, r39, r40, r41, r43, r44, r45, r46, r48, r49, r50, r51, r52, r53, r55, r56, r57, r58, r59, r60, r61)
            return
    }

    public /* synthetic */ TextStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.graphics.drawscope.DrawStyle r19, int r20, int r21, long r22, androidx.compose.ui.text.style.TextIndent r24, androidx.compose.ui.text.PlatformTextStyle r25, androidx.compose.ui.text.style.LineHeightStyle r26, int r27, int r28, androidx.compose.ui.text.style.TextMotion r29, kotlin.jvm.internal.DefaultConstructorMarker r30) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29)
            return
    }

    private TextStyle(long r26, long r28, androidx.compose.ui.text.font.FontWeight r30, androidx.compose.ui.text.font.FontStyle r31, androidx.compose.ui.text.font.FontSynthesis r32, androidx.compose.ui.text.font.FontFamily r33, java.lang.String r34, long r35, androidx.compose.ui.text.style.BaselineShift r37, androidx.compose.ui.text.style.TextGeometricTransform r38, androidx.compose.ui.text.intl.LocaleList r39, long r40, androidx.compose.ui.text.style.TextDecoration r42, androidx.compose.ui.graphics.Shadow r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44, androidx.compose.ui.text.style.TextAlign r45, androidx.compose.ui.text.style.TextDirection r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.PlatformTextStyle r50, androidx.compose.ui.text.style.LineHeightStyle r51, androidx.compose.ui.text.style.LineBreak r52, androidx.compose.ui.text.style.Hyphens r53, androidx.compose.ui.text.style.TextMotion r54) {
            r25 = this;
            r0 = r50
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            r23 = 0
            if (r0 == 0) goto Lf
            androidx.compose.ui.text.PlatformSpanStyle r1 = r50.getSpanStyle()
            r20 = r1
            goto L11
        Lf:
            r20 = r23
        L11:
            r22 = 0
            r1 = r15
            r2 = r26
            r4 = r28
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r13 = r37
            r14 = r38
            r24 = r15
            r15 = r39
            r16 = r40
            r18 = r42
            r19 = r43
            r21 = r44
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22)
            androidx.compose.ui.text.ParagraphStyle r1 = new androidx.compose.ui.text.ParagraphStyle
            if (r45 == 0) goto L40
            int r2 = r45.m6187unboximpl()
            goto L46
        L40:
            androidx.compose.ui.text.style.TextAlign$Companion r2 = androidx.compose.ui.text.style.TextAlign.Companion
            int r2 = r2.m6194getUnspecifiede0LSkKk()
        L46:
            if (r46 == 0) goto L4d
            int r3 = r46.m6201unboximpl()
            goto L53
        L4d:
            androidx.compose.ui.text.style.TextDirection$Companion r3 = androidx.compose.ui.text.style.TextDirection.Companion
            int r3 = r3.m6207getUnspecifieds_7Xco()
        L53:
            if (r0 == 0) goto L59
            androidx.compose.ui.text.PlatformParagraphStyle r23 = r50.getParagraphStyle()
        L59:
            if (r52 == 0) goto L60
            int r4 = r52.m6113unboximpl()
            goto L66
        L60:
            androidx.compose.ui.text.style.LineBreak$Companion r4 = androidx.compose.ui.text.style.LineBreak.Companion
            int r4 = r4.m6121getUnspecifiedrAG3T2k()
        L66:
            if (r53 == 0) goto L6d
            int r5 = r53.m6097unboximpl()
            goto L73
        L6d:
            androidx.compose.ui.text.style.Hyphens$Companion r5 = androidx.compose.ui.text.style.Hyphens.Companion
            int r5 = r5.m6100getUnspecifiedvmbZdU8()
        L73:
            r6 = 0
            r26 = r1
            r27 = r2
            r28 = r3
            r29 = r47
            r31 = r49
            r32 = r23
            r33 = r51
            r34 = r4
            r35 = r5
            r36 = r54
            r37 = r6
            r26.<init>(r27, r28, r29, r31, r32, r33, r34, r35, r36, r37)
            r2 = r25
            r3 = r24
            r2.<init>(r3, r1, r0)
            return
    }

    public /* synthetic */ TextStyle(long r31, long r33, androidx.compose.ui.text.font.FontWeight r35, androidx.compose.ui.text.font.FontStyle r36, androidx.compose.ui.text.font.FontSynthesis r37, androidx.compose.ui.text.font.FontFamily r38, java.lang.String r39, long r40, androidx.compose.ui.text.style.BaselineShift r42, androidx.compose.ui.text.style.TextGeometricTransform r43, androidx.compose.ui.text.intl.LocaleList r44, long r45, androidx.compose.ui.text.style.TextDecoration r47, androidx.compose.ui.graphics.Shadow r48, androidx.compose.ui.graphics.drawscope.DrawStyle r49, androidx.compose.ui.text.style.TextAlign r50, androidx.compose.ui.text.style.TextDirection r51, long r52, androidx.compose.ui.text.style.TextIndent r54, androidx.compose.ui.text.PlatformTextStyle r55, androidx.compose.ui.text.style.LineHeightStyle r56, androidx.compose.ui.text.style.LineBreak r57, androidx.compose.ui.text.style.Hyphens r58, androidx.compose.ui.text.style.TextMotion r59, int r60, kotlin.jvm.internal.DefaultConstructorMarker r61) {
            r30 = this;
            r0 = r60
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r31
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r33
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r35
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r36
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r37
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r38
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r39
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r40
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r42
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r43
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r44
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r45
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r47
        L7e:
            r18 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r48
        L88:
            r19 = r6
            r6 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L90
            r6 = 0
            goto L92
        L90:
            r6 = r49
        L92:
            r20 = 32768(0x8000, float:4.5918E-41)
            r20 = r0 & r20
            if (r20 == 0) goto L9c
            r20 = 0
            goto L9e
        L9c:
            r20 = r50
        L9e:
            r21 = 65536(0x10000, float:9.1835E-41)
            r21 = r0 & r21
            if (r21 == 0) goto La7
            r21 = 0
            goto La9
        La7:
            r21 = r51
        La9:
            r22 = 131072(0x20000, float:1.83671E-40)
            r22 = r0 & r22
            if (r22 == 0) goto Lb6
            androidx.compose.ui.unit.TextUnit$Companion r22 = androidx.compose.ui.unit.TextUnit.Companion
            long r22 = r22.m6503getUnspecifiedXSAIIZE()
            goto Lb8
        Lb6:
            r22 = r52
        Lb8:
            r24 = 262144(0x40000, float:3.67342E-40)
            r24 = r0 & r24
            if (r24 == 0) goto Lc1
            r24 = 0
            goto Lc3
        Lc1:
            r24 = r54
        Lc3:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r0 & r25
            if (r25 == 0) goto Lcc
            r25 = 0
            goto Lce
        Lcc:
            r25 = r55
        Lce:
            r26 = 1048576(0x100000, float:1.469368E-39)
            r26 = r0 & r26
            if (r26 == 0) goto Ld7
            r26 = 0
            goto Ld9
        Ld7:
            r26 = r56
        Ld9:
            r27 = 2097152(0x200000, float:2.938736E-39)
            r27 = r0 & r27
            if (r27 == 0) goto Le2
            r27 = 0
            goto Le4
        Le2:
            r27 = r57
        Le4:
            r28 = 4194304(0x400000, float:5.877472E-39)
            r28 = r0 & r28
            if (r28 == 0) goto Led
            r28 = 0
            goto Lef
        Led:
            r28 = r58
        Lef:
            r29 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r29
            if (r0 == 0) goto Lf7
            r0 = 0
            goto Lf9
        Lf7:
            r0 = r59
        Lf9:
            r29 = 0
            r61 = r29
            r31 = r30
            r32 = r1
            r34 = r3
            r36 = r5
            r37 = r7
            r38 = r8
            r39 = r9
            r40 = r10
            r41 = r11
            r43 = r13
            r44 = r14
            r45 = r15
            r46 = r16
            r48 = r18
            r49 = r19
            r50 = r6
            r51 = r20
            r52 = r21
            r53 = r22
            r55 = r24
            r56 = r25
            r57 = r26
            r58 = r27
            r59 = r28
            r60 = r0
            r31.<init>(r32, r34, r36, r37, r38, r39, r40, r41, r43, r44, r45, r46, r48, r49, r50, r51, r52, r53, r55, r56, r57, r58, r59, r60, r61)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "TextStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ TextStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.graphics.drawscope.DrawStyle r19, androidx.compose.ui.text.style.TextAlign r20, androidx.compose.ui.text.style.TextDirection r21, long r22, androidx.compose.ui.text.style.TextIndent r24, androidx.compose.ui.text.PlatformTextStyle r25, androidx.compose.ui.text.style.LineHeightStyle r26, androidx.compose.ui.text.style.LineBreak r27, androidx.compose.ui.text.style.Hyphens r28, androidx.compose.ui.text.style.TextMotion r29, kotlin.jvm.internal.DefaultConstructorMarker r30) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29)
            return
    }

    private TextStyle(long r23, long r25, androidx.compose.ui.text.font.FontWeight r27, androidx.compose.ui.text.font.FontStyle r28, androidx.compose.ui.text.font.FontSynthesis r29, androidx.compose.ui.text.font.FontFamily r30, java.lang.String r31, long r32, androidx.compose.ui.text.style.BaselineShift r34, androidx.compose.ui.text.style.TextGeometricTransform r35, androidx.compose.ui.text.intl.LocaleList r36, long r37, androidx.compose.ui.text.style.TextDecoration r39, androidx.compose.ui.graphics.Shadow r40, androidx.compose.ui.text.style.TextAlign r41, androidx.compose.ui.text.style.TextDirection r42, long r43, androidx.compose.ui.text.style.TextIndent r45) {
            r22 = this;
            r1 = r23
            r3 = r25
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r10 = r32
            r12 = r34
            r13 = r35
            r14 = r36
            r15 = r37
            r17 = r39
            r18 = r40
            androidx.compose.ui.text.SpanStyle r0 = new androidx.compose.ui.text.SpanStyle
            r23 = r0
            r20 = 0
            r21 = 0
            r19 = 0
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21)
            androidx.compose.ui.text.ParagraphStyle r0 = new androidx.compose.ui.text.ParagraphStyle
            if (r41 == 0) goto L32
            int r1 = r41.m6187unboximpl()
            goto L38
        L32:
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6194getUnspecifiede0LSkKk()
        L38:
            if (r42 == 0) goto L3f
            int r2 = r42.m6201unboximpl()
            goto L45
        L3f:
            androidx.compose.ui.text.style.TextDirection$Companion r2 = androidx.compose.ui.text.style.TextDirection.Companion
            int r2 = r2.m6207getUnspecifieds_7Xco()
        L45:
            androidx.compose.ui.text.style.LineBreak$Companion r3 = androidx.compose.ui.text.style.LineBreak.Companion
            int r3 = r3.m6121getUnspecifiedrAG3T2k()
            androidx.compose.ui.text.style.Hyphens$Companion r4 = androidx.compose.ui.text.style.Hyphens.Companion
            int r4 = r4.m6100getUnspecifiedvmbZdU8()
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r24 = r0
            r25 = r1
            r26 = r2
            r27 = r43
            r29 = r45
            r30 = r7
            r31 = r8
            r32 = r3
            r33 = r4
            r34 = r5
            r35 = r6
            r24.<init>(r25, r26, r27, r29, r30, r31, r32, r33, r34, r35)
            r1 = 0
            r2 = r22
            r3 = r23
            r2.<init>(r3, r0, r1)
            return
    }

    public /* synthetic */ TextStyle(long r25, long r27, androidx.compose.ui.text.font.FontWeight r29, androidx.compose.ui.text.font.FontStyle r30, androidx.compose.ui.text.font.FontSynthesis r31, androidx.compose.ui.text.font.FontFamily r32, java.lang.String r33, long r34, androidx.compose.ui.text.style.BaselineShift r36, androidx.compose.ui.text.style.TextGeometricTransform r37, androidx.compose.ui.text.intl.LocaleList r38, long r39, androidx.compose.ui.text.style.TextDecoration r41, androidx.compose.ui.graphics.Shadow r42, androidx.compose.ui.text.style.TextAlign r43, androidx.compose.ui.text.style.TextDirection r44, long r45, androidx.compose.ui.text.style.TextIndent r47, int r48, kotlin.jvm.internal.DefaultConstructorMarker r49) {
            r24 = this;
            r0 = r48
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r25
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r27
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r29
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r30
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r31
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r32
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r33
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r34
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r36
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r37
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r38
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r39
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r41
        L7e:
            r18 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r42
        L88:
            r19 = r6
            r6 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L90
            r6 = 0
            goto L92
        L90:
            r6 = r43
        L92:
            r20 = 32768(0x8000, float:4.5918E-41)
            r20 = r0 & r20
            if (r20 == 0) goto L9c
            r20 = 0
            goto L9e
        L9c:
            r20 = r44
        L9e:
            r21 = 65536(0x10000, float:9.1835E-41)
            r21 = r0 & r21
            if (r21 == 0) goto Lab
            androidx.compose.ui.unit.TextUnit$Companion r21 = androidx.compose.ui.unit.TextUnit.Companion
            long r21 = r21.m6503getUnspecifiedXSAIIZE()
            goto Lad
        Lab:
            r21 = r45
        Lad:
            r23 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r23
            if (r0 == 0) goto Lb5
            r0 = 0
            goto Lb7
        Lb5:
            r0 = r47
        Lb7:
            r23 = 0
            r49 = r23
            r25 = r24
            r26 = r1
            r28 = r3
            r30 = r5
            r31 = r7
            r32 = r8
            r33 = r9
            r34 = r10
            r35 = r11
            r37 = r13
            r38 = r14
            r39 = r15
            r40 = r16
            r42 = r18
            r43 = r19
            r44 = r6
            r45 = r20
            r46 = r21
            r48 = r0
            r25.<init>(r26, r28, r30, r31, r32, r33, r34, r35, r37, r38, r39, r40, r42, r43, r44, r45, r46, r48, r49)
            return
    }

    private TextStyle(long r26, long r28, androidx.compose.ui.text.font.FontWeight r30, androidx.compose.ui.text.font.FontStyle r31, androidx.compose.ui.text.font.FontSynthesis r32, androidx.compose.ui.text.font.FontFamily r33, java.lang.String r34, long r35, androidx.compose.ui.text.style.BaselineShift r37, androidx.compose.ui.text.style.TextGeometricTransform r38, androidx.compose.ui.text.intl.LocaleList r39, long r40, androidx.compose.ui.text.style.TextDecoration r42, androidx.compose.ui.graphics.Shadow r43, androidx.compose.ui.text.style.TextAlign r44, androidx.compose.ui.text.style.TextDirection r45, long r46, androidx.compose.ui.text.style.TextIndent r48, androidx.compose.ui.text.PlatformTextStyle r49, androidx.compose.ui.text.style.LineHeightStyle r50) {
            r25 = this;
            r0 = r49
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            r23 = 0
            if (r0 == 0) goto Lf
            androidx.compose.ui.text.PlatformSpanStyle r1 = r49.getSpanStyle()
            r20 = r1
            goto L11
        Lf:
            r20 = r23
        L11:
            r21 = 0
            r22 = 0
            r1 = r15
            r2 = r26
            r4 = r28
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r13 = r37
            r14 = r38
            r24 = r15
            r15 = r39
            r16 = r40
            r18 = r42
            r19 = r43
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22)
            androidx.compose.ui.text.ParagraphStyle r1 = new androidx.compose.ui.text.ParagraphStyle
            if (r44 == 0) goto L40
            int r2 = r44.m6187unboximpl()
            goto L46
        L40:
            androidx.compose.ui.text.style.TextAlign$Companion r2 = androidx.compose.ui.text.style.TextAlign.Companion
            int r2 = r2.m6194getUnspecifiede0LSkKk()
        L46:
            if (r45 == 0) goto L4d
            int r3 = r45.m6201unboximpl()
            goto L53
        L4d:
            androidx.compose.ui.text.style.TextDirection$Companion r3 = androidx.compose.ui.text.style.TextDirection.Companion
            int r3 = r3.m6207getUnspecifieds_7Xco()
        L53:
            if (r0 == 0) goto L59
            androidx.compose.ui.text.PlatformParagraphStyle r23 = r49.getParagraphStyle()
        L59:
            androidx.compose.ui.text.style.LineBreak$Companion r4 = androidx.compose.ui.text.style.LineBreak.Companion
            int r4 = r4.m6121getUnspecifiedrAG3T2k()
            androidx.compose.ui.text.style.Hyphens$Companion r5 = androidx.compose.ui.text.style.Hyphens.Companion
            int r5 = r5.m6100getUnspecifiedvmbZdU8()
            r6 = 0
            r7 = 0
            r26 = r1
            r27 = r2
            r28 = r3
            r29 = r46
            r31 = r48
            r32 = r23
            r33 = r50
            r34 = r4
            r35 = r5
            r36 = r6
            r37 = r7
            r26.<init>(r27, r28, r29, r31, r32, r33, r34, r35, r36, r37)
            r2 = r25
            r3 = r24
            r2.<init>(r3, r1, r0)
            return
    }

    public /* synthetic */ TextStyle(long r27, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.text.style.TextAlign r45, androidx.compose.ui.text.style.TextDirection r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.PlatformTextStyle r50, androidx.compose.ui.text.style.LineHeightStyle r51, int r52, kotlin.jvm.internal.DefaultConstructorMarker r53) {
            r26 = this;
            r0 = r52
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r27
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r29
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r31
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r32
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r33
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r34
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r35
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r36
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r38
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r39
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r40
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r41
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r43
        L7e:
            r18 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r44
        L88:
            r19 = r6
            r6 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L90
            r6 = 0
            goto L92
        L90:
            r6 = r45
        L92:
            r20 = 32768(0x8000, float:4.5918E-41)
            r20 = r0 & r20
            if (r20 == 0) goto L9c
            r20 = 0
            goto L9e
        L9c:
            r20 = r46
        L9e:
            r21 = 65536(0x10000, float:9.1835E-41)
            r21 = r0 & r21
            if (r21 == 0) goto Lab
            androidx.compose.ui.unit.TextUnit$Companion r21 = androidx.compose.ui.unit.TextUnit.Companion
            long r21 = r21.m6503getUnspecifiedXSAIIZE()
            goto Lad
        Lab:
            r21 = r47
        Lad:
            r23 = 131072(0x20000, float:1.83671E-40)
            r23 = r0 & r23
            if (r23 == 0) goto Lb6
            r23 = 0
            goto Lb8
        Lb6:
            r23 = r49
        Lb8:
            r24 = 262144(0x40000, float:3.67342E-40)
            r24 = r0 & r24
            if (r24 == 0) goto Lc1
            r24 = 0
            goto Lc3
        Lc1:
            r24 = r50
        Lc3:
            r25 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r25
            if (r0 == 0) goto Lcb
            r0 = 0
            goto Lcd
        Lcb:
            r0 = r51
        Lcd:
            r25 = 0
            r53 = r25
            r27 = r26
            r28 = r1
            r30 = r3
            r32 = r5
            r33 = r7
            r34 = r8
            r35 = r9
            r36 = r10
            r37 = r11
            r39 = r13
            r40 = r14
            r41 = r15
            r42 = r16
            r44 = r18
            r45 = r19
            r46 = r6
            r47 = r20
            r48 = r21
            r50 = r23
            r51 = r24
            r52 = r0
            r27.<init>(r28, r30, r32, r33, r34, r35, r36, r37, r39, r40, r41, r42, r44, r45, r46, r47, r48, r50, r51, r52, r53)
            return
    }

    private TextStyle(long r27, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.text.style.TextAlign r45, androidx.compose.ui.text.style.TextDirection r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.PlatformTextStyle r50, androidx.compose.ui.text.style.LineHeightStyle r51, androidx.compose.ui.text.style.LineBreak r52, androidx.compose.ui.text.style.Hyphens r53) {
            r26 = this;
            r0 = r50
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            r24 = 0
            if (r0 == 0) goto Lf
            androidx.compose.ui.text.PlatformSpanStyle r1 = r50.getSpanStyle()
            r20 = r1
            goto L11
        Lf:
            r20 = r24
        L11:
            r22 = 32768(0x8000, float:4.5918E-41)
            r23 = 0
            r21 = 0
            r1 = r15
            r2 = r27
            r4 = r29
            r6 = r31
            r7 = r32
            r8 = r33
            r9 = r34
            r10 = r35
            r11 = r36
            r13 = r38
            r14 = r39
            r25 = r15
            r15 = r40
            r16 = r41
            r18 = r43
            r19 = r44
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23)
            androidx.compose.ui.text.ParagraphStyle r1 = new androidx.compose.ui.text.ParagraphStyle
            if (r45 == 0) goto L43
            int r2 = r45.m6187unboximpl()
            goto L49
        L43:
            androidx.compose.ui.text.style.TextAlign$Companion r2 = androidx.compose.ui.text.style.TextAlign.Companion
            int r2 = r2.m6194getUnspecifiede0LSkKk()
        L49:
            if (r46 == 0) goto L50
            int r3 = r46.m6201unboximpl()
            goto L56
        L50:
            androidx.compose.ui.text.style.TextDirection$Companion r3 = androidx.compose.ui.text.style.TextDirection.Companion
            int r3 = r3.m6207getUnspecifieds_7Xco()
        L56:
            if (r0 == 0) goto L5c
            androidx.compose.ui.text.PlatformParagraphStyle r24 = r50.getParagraphStyle()
        L5c:
            if (r52 == 0) goto L63
            int r4 = r52.m6113unboximpl()
            goto L69
        L63:
            androidx.compose.ui.text.style.LineBreak$Companion r4 = androidx.compose.ui.text.style.LineBreak.Companion
            int r4 = r4.m6121getUnspecifiedrAG3T2k()
        L69:
            if (r53 == 0) goto L70
            int r5 = r53.m6097unboximpl()
            goto L76
        L70:
            androidx.compose.ui.text.style.Hyphens$Companion r5 = androidx.compose.ui.text.style.Hyphens.Companion
            int r5 = r5.m6100getUnspecifiedvmbZdU8()
        L76:
            r6 = 256(0x100, float:3.59E-43)
            r7 = 0
            r8 = 0
            r27 = r1
            r28 = r2
            r29 = r3
            r30 = r47
            r32 = r49
            r33 = r24
            r34 = r51
            r35 = r4
            r36 = r5
            r37 = r8
            r38 = r6
            r39 = r7
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37, r38, r39)
            r2 = r26
            r3 = r25
            r2.<init>(r3, r1, r0)
            return
    }

    public /* synthetic */ TextStyle(long r29, long r31, androidx.compose.ui.text.font.FontWeight r33, androidx.compose.ui.text.font.FontStyle r34, androidx.compose.ui.text.font.FontSynthesis r35, androidx.compose.ui.text.font.FontFamily r36, java.lang.String r37, long r38, androidx.compose.ui.text.style.BaselineShift r40, androidx.compose.ui.text.style.TextGeometricTransform r41, androidx.compose.ui.text.intl.LocaleList r42, long r43, androidx.compose.ui.text.style.TextDecoration r45, androidx.compose.ui.graphics.Shadow r46, androidx.compose.ui.text.style.TextAlign r47, androidx.compose.ui.text.style.TextDirection r48, long r49, androidx.compose.ui.text.style.TextIndent r51, androidx.compose.ui.text.PlatformTextStyle r52, androidx.compose.ui.text.style.LineHeightStyle r53, androidx.compose.ui.text.style.LineBreak r54, androidx.compose.ui.text.style.Hyphens r55, int r56, kotlin.jvm.internal.DefaultConstructorMarker r57) {
            r28 = this;
            r0 = r56
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r29
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r31
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r33
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r34
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r35
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r36
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r37
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r38
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r40
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r41
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r42
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r43
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r45
        L7e:
            r18 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r46
        L88:
            r19 = r6
            r6 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L90
            r6 = 0
            goto L92
        L90:
            r6 = r47
        L92:
            r20 = 32768(0x8000, float:4.5918E-41)
            r20 = r0 & r20
            if (r20 == 0) goto L9c
            r20 = 0
            goto L9e
        L9c:
            r20 = r48
        L9e:
            r21 = 65536(0x10000, float:9.1835E-41)
            r21 = r0 & r21
            if (r21 == 0) goto Lab
            androidx.compose.ui.unit.TextUnit$Companion r21 = androidx.compose.ui.unit.TextUnit.Companion
            long r21 = r21.m6503getUnspecifiedXSAIIZE()
            goto Lad
        Lab:
            r21 = r49
        Lad:
            r23 = 131072(0x20000, float:1.83671E-40)
            r23 = r0 & r23
            if (r23 == 0) goto Lb6
            r23 = 0
            goto Lb8
        Lb6:
            r23 = r51
        Lb8:
            r24 = 262144(0x40000, float:3.67342E-40)
            r24 = r0 & r24
            if (r24 == 0) goto Lc1
            r24 = 0
            goto Lc3
        Lc1:
            r24 = r52
        Lc3:
            r25 = 524288(0x80000, float:7.34684E-40)
            r25 = r0 & r25
            if (r25 == 0) goto Lcc
            r25 = 0
            goto Lce
        Lcc:
            r25 = r53
        Lce:
            r26 = 1048576(0x100000, float:1.469368E-39)
            r26 = r0 & r26
            if (r26 == 0) goto Ld7
            r26 = 0
            goto Ld9
        Ld7:
            r26 = r54
        Ld9:
            r27 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r27
            if (r0 == 0) goto Le1
            r0 = 0
            goto Le3
        Le1:
            r0 = r55
        Le3:
            r27 = 0
            r57 = r27
            r29 = r28
            r30 = r1
            r32 = r3
            r34 = r5
            r35 = r7
            r36 = r8
            r37 = r9
            r38 = r10
            r39 = r11
            r41 = r13
            r42 = r14
            r43 = r15
            r44 = r16
            r46 = r18
            r47 = r19
            r48 = r6
            r49 = r20
            r50 = r21
            r52 = r23
            r53 = r24
            r54 = r25
            r55 = r26
            r56 = r0
            r29.<init>(r30, r32, r34, r35, r36, r37, r38, r39, r41, r42, r43, r44, r46, r47, r48, r49, r50, r52, r53, r54, r55, r56, r57)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like TextMotion are deprecated. Please use the new stable constructor.")
    public /* synthetic */ TextStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.text.style.TextAlign r19, androidx.compose.ui.text.style.TextDirection r20, long r21, androidx.compose.ui.text.style.TextIndent r23, androidx.compose.ui.text.PlatformTextStyle r24, androidx.compose.ui.text.style.LineHeightStyle r25, androidx.compose.ui.text.style.LineBreak r26, androidx.compose.ui.text.style.Hyphens r27, kotlin.jvm.internal.DefaultConstructorMarker r28) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21, r23, r24, r25, r26, r27)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ TextStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.text.style.TextAlign r19, androidx.compose.ui.text.style.TextDirection r20, long r21, androidx.compose.ui.text.style.TextIndent r23, androidx.compose.ui.text.PlatformTextStyle r24, androidx.compose.ui.text.style.LineHeightStyle r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21, r23, r24, r25)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "TextStyle constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable constructor.")
    public /* synthetic */ TextStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.text.style.TextAlign r19, androidx.compose.ui.text.style.TextDirection r20, long r21, androidx.compose.ui.text.style.TextIndent r23, kotlin.jvm.internal.DefaultConstructorMarker r24) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21, r23)
            return
    }

    private TextStyle(androidx.compose.ui.graphics.Brush r26, float r27, long r28, androidx.compose.ui.text.font.FontWeight r30, androidx.compose.ui.text.font.FontStyle r31, androidx.compose.ui.text.font.FontSynthesis r32, androidx.compose.ui.text.font.FontFamily r33, java.lang.String r34, long r35, androidx.compose.ui.text.style.BaselineShift r37, androidx.compose.ui.text.style.TextGeometricTransform r38, androidx.compose.ui.text.intl.LocaleList r39, long r40, androidx.compose.ui.text.style.TextDecoration r42, androidx.compose.ui.graphics.Shadow r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44, int r45, int r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.PlatformTextStyle r50, androidx.compose.ui.text.style.LineHeightStyle r51, int r52, int r53, androidx.compose.ui.text.style.TextMotion r54) {
            r25 = this;
            r0 = r50
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            r23 = 0
            if (r0 == 0) goto Lf
            androidx.compose.ui.text.PlatformSpanStyle r1 = r50.getSpanStyle()
            r20 = r1
            goto L11
        Lf:
            r20 = r23
        L11:
            r22 = 0
            r1 = r15
            r2 = r26
            r3 = r27
            r4 = r28
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r13 = r37
            r14 = r38
            r24 = r15
            r15 = r39
            r16 = r40
            r18 = r42
            r19 = r43
            r21 = r44
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22)
            androidx.compose.ui.text.ParagraphStyle r1 = new androidx.compose.ui.text.ParagraphStyle
            if (r0 == 0) goto L41
            androidx.compose.ui.text.PlatformParagraphStyle r23 = r50.getParagraphStyle()
        L41:
            r2 = 0
            r26 = r1
            r27 = r45
            r28 = r46
            r29 = r47
            r31 = r49
            r32 = r23
            r33 = r51
            r34 = r52
            r35 = r53
            r36 = r54
            r37 = r2
            r26.<init>(r27, r28, r29, r31, r32, r33, r34, r35, r36, r37)
            r2 = r25
            r3 = r24
            r2.<init>(r3, r1, r0)
            return
    }

    public /* synthetic */ TextStyle(androidx.compose.ui.graphics.Brush r34, float r35, long r36, androidx.compose.ui.text.font.FontWeight r38, androidx.compose.ui.text.font.FontStyle r39, androidx.compose.ui.text.font.FontSynthesis r40, androidx.compose.ui.text.font.FontFamily r41, java.lang.String r42, long r43, androidx.compose.ui.text.style.BaselineShift r45, androidx.compose.ui.text.style.TextGeometricTransform r46, androidx.compose.ui.text.intl.LocaleList r47, long r48, androidx.compose.ui.text.style.TextDecoration r50, androidx.compose.ui.graphics.Shadow r51, androidx.compose.ui.graphics.drawscope.DrawStyle r52, int r53, int r54, long r55, androidx.compose.ui.text.style.TextIndent r57, androidx.compose.ui.text.PlatformTextStyle r58, androidx.compose.ui.text.style.LineHeightStyle r59, int r60, int r61, androidx.compose.ui.text.style.TextMotion r62, int r63, kotlin.jvm.internal.DefaultConstructorMarker r64) {
            r33 = this;
            r0 = r63
            r1 = r0 & 2
            if (r1 == 0) goto La
            r1 = 2143289344(0x7fc00000, float:NaN)
            r4 = r1
            goto Lc
        La:
            r4 = r35
        Lc:
            r1 = r0 & 4
            if (r1 == 0) goto L18
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r1 = r1.m6503getUnspecifiedXSAIIZE()
            r5 = r1
            goto L1a
        L18:
            r5 = r36
        L1a:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L21
            r7 = r2
            goto L23
        L21:
            r7 = r38
        L23:
            r1 = r0 & 16
            if (r1 == 0) goto L29
            r8 = r2
            goto L2b
        L29:
            r8 = r39
        L2b:
            r1 = r0 & 32
            if (r1 == 0) goto L31
            r9 = r2
            goto L33
        L31:
            r9 = r40
        L33:
            r1 = r0 & 64
            if (r1 == 0) goto L39
            r10 = r2
            goto L3b
        L39:
            r10 = r41
        L3b:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L41
            r11 = r2
            goto L43
        L41:
            r11 = r42
        L43:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4e
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r12 = r1.m6503getUnspecifiedXSAIIZE()
            goto L50
        L4e:
            r12 = r43
        L50:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L56
            r14 = r2
            goto L58
        L56:
            r14 = r45
        L58:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L5e
            r15 = r2
            goto L60
        L5e:
            r15 = r46
        L60:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L67
            r16 = r2
            goto L69
        L67:
            r16 = r47
        L69:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r17 = r1.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r17 = r48
        L76:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L7d
            r19 = r2
            goto L7f
        L7d:
            r19 = r50
        L7f:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L86
            r20 = r2
            goto L88
        L86:
            r20 = r51
        L88:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L91
            r21 = r2
            goto L93
        L91:
            r21 = r52
        L93:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto La1
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6194getUnspecifiede0LSkKk()
            r22 = r1
            goto La3
        La1:
            r22 = r53
        La3:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto Lb1
            androidx.compose.ui.text.style.TextDirection$Companion r1 = androidx.compose.ui.text.style.TextDirection.Companion
            int r1 = r1.m6207getUnspecifieds_7Xco()
            r23 = r1
            goto Lb3
        Lb1:
            r23 = r54
        Lb3:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto Lbf
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r24 = r1.m6503getUnspecifiedXSAIIZE()
            goto Lc1
        Lbf:
            r24 = r55
        Lc1:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto Lc9
            r26 = r2
            goto Lcb
        Lc9:
            r26 = r57
        Lcb:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Ld3
            r27 = r2
            goto Ld5
        Ld3:
            r27 = r58
        Ld5:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Ldd
            r28 = r2
            goto Ldf
        Ldd:
            r28 = r59
        Ldf:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Led
            androidx.compose.ui.text.style.LineBreak$Companion r1 = androidx.compose.ui.text.style.LineBreak.Companion
            int r1 = r1.m6121getUnspecifiedrAG3T2k()
            r29 = r1
            goto Lef
        Led:
            r29 = r60
        Lef:
            r1 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto Lfd
            androidx.compose.ui.text.style.Hyphens$Companion r1 = androidx.compose.ui.text.style.Hyphens.Companion
            int r1 = r1.m6100getUnspecifiedvmbZdU8()
            r30 = r1
            goto Lff
        Lfd:
            r30 = r61
        Lff:
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            r0 = r0 & r1
            if (r0 == 0) goto L107
            r31 = r2
            goto L109
        L107:
            r31 = r62
        L109:
            r32 = 0
            r2 = r33
            r3 = r34
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32)
            return
    }

    public /* synthetic */ TextStyle(androidx.compose.ui.graphics.Brush r1, float r2, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.graphics.drawscope.DrawStyle r19, int r20, int r21, long r22, androidx.compose.ui.text.style.TextIndent r24, androidx.compose.ui.text.PlatformTextStyle r25, androidx.compose.ui.text.style.LineHeightStyle r26, int r27, int r28, androidx.compose.ui.text.style.TextMotion r29, kotlin.jvm.internal.DefaultConstructorMarker r30) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29)
            return
    }

    private TextStyle(androidx.compose.ui.graphics.Brush r26, float r27, long r28, androidx.compose.ui.text.font.FontWeight r30, androidx.compose.ui.text.font.FontStyle r31, androidx.compose.ui.text.font.FontSynthesis r32, androidx.compose.ui.text.font.FontFamily r33, java.lang.String r34, long r35, androidx.compose.ui.text.style.BaselineShift r37, androidx.compose.ui.text.style.TextGeometricTransform r38, androidx.compose.ui.text.intl.LocaleList r39, long r40, androidx.compose.ui.text.style.TextDecoration r42, androidx.compose.ui.graphics.Shadow r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44, androidx.compose.ui.text.style.TextAlign r45, androidx.compose.ui.text.style.TextDirection r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.PlatformTextStyle r50, androidx.compose.ui.text.style.LineHeightStyle r51, androidx.compose.ui.text.style.LineBreak r52, androidx.compose.ui.text.style.Hyphens r53, androidx.compose.ui.text.style.TextMotion r54) {
            r25 = this;
            r0 = r50
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            r23 = 0
            if (r0 == 0) goto Lf
            androidx.compose.ui.text.PlatformSpanStyle r1 = r50.getSpanStyle()
            r20 = r1
            goto L11
        Lf:
            r20 = r23
        L11:
            r22 = 0
            r1 = r15
            r2 = r26
            r3 = r27
            r4 = r28
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r13 = r37
            r14 = r38
            r24 = r15
            r15 = r39
            r16 = r40
            r18 = r42
            r19 = r43
            r21 = r44
            r1.<init>(r2, r3, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22)
            androidx.compose.ui.text.ParagraphStyle r1 = new androidx.compose.ui.text.ParagraphStyle
            if (r45 == 0) goto L42
            int r2 = r45.m6187unboximpl()
            goto L48
        L42:
            androidx.compose.ui.text.style.TextAlign$Companion r2 = androidx.compose.ui.text.style.TextAlign.Companion
            int r2 = r2.m6194getUnspecifiede0LSkKk()
        L48:
            if (r46 == 0) goto L4f
            int r3 = r46.m6201unboximpl()
            goto L55
        L4f:
            androidx.compose.ui.text.style.TextDirection$Companion r3 = androidx.compose.ui.text.style.TextDirection.Companion
            int r3 = r3.m6207getUnspecifieds_7Xco()
        L55:
            if (r0 == 0) goto L5b
            androidx.compose.ui.text.PlatformParagraphStyle r23 = r50.getParagraphStyle()
        L5b:
            if (r52 == 0) goto L62
            int r4 = r52.m6113unboximpl()
            goto L68
        L62:
            androidx.compose.ui.text.style.LineBreak$Companion r4 = androidx.compose.ui.text.style.LineBreak.Companion
            int r4 = r4.m6121getUnspecifiedrAG3T2k()
        L68:
            if (r53 == 0) goto L6f
            int r5 = r53.m6097unboximpl()
            goto L75
        L6f:
            androidx.compose.ui.text.style.Hyphens$Companion r5 = androidx.compose.ui.text.style.Hyphens.Companion
            int r5 = r5.m6100getUnspecifiedvmbZdU8()
        L75:
            r6 = 0
            r26 = r1
            r27 = r2
            r28 = r3
            r29 = r47
            r31 = r49
            r32 = r23
            r33 = r51
            r34 = r4
            r35 = r5
            r36 = r54
            r37 = r6
            r26.<init>(r27, r28, r29, r31, r32, r33, r34, r35, r36, r37)
            r2 = r25
            r3 = r24
            r2.<init>(r3, r1, r0)
            return
    }

    public /* synthetic */ TextStyle(androidx.compose.ui.graphics.Brush r34, float r35, long r36, androidx.compose.ui.text.font.FontWeight r38, androidx.compose.ui.text.font.FontStyle r39, androidx.compose.ui.text.font.FontSynthesis r40, androidx.compose.ui.text.font.FontFamily r41, java.lang.String r42, long r43, androidx.compose.ui.text.style.BaselineShift r45, androidx.compose.ui.text.style.TextGeometricTransform r46, androidx.compose.ui.text.intl.LocaleList r47, long r48, androidx.compose.ui.text.style.TextDecoration r50, androidx.compose.ui.graphics.Shadow r51, androidx.compose.ui.graphics.drawscope.DrawStyle r52, androidx.compose.ui.text.style.TextAlign r53, androidx.compose.ui.text.style.TextDirection r54, long r55, androidx.compose.ui.text.style.TextIndent r57, androidx.compose.ui.text.PlatformTextStyle r58, androidx.compose.ui.text.style.LineHeightStyle r59, androidx.compose.ui.text.style.LineBreak r60, androidx.compose.ui.text.style.Hyphens r61, androidx.compose.ui.text.style.TextMotion r62, int r63, kotlin.jvm.internal.DefaultConstructorMarker r64) {
            r33 = this;
            r0 = r63
            r1 = r0 & 2
            if (r1 == 0) goto La
            r1 = 2143289344(0x7fc00000, float:NaN)
            r4 = r1
            goto Lc
        La:
            r4 = r35
        Lc:
            r1 = r0 & 4
            if (r1 == 0) goto L18
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r1 = r1.m6503getUnspecifiedXSAIIZE()
            r5 = r1
            goto L1a
        L18:
            r5 = r36
        L1a:
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L21
            r7 = r2
            goto L23
        L21:
            r7 = r38
        L23:
            r1 = r0 & 16
            if (r1 == 0) goto L29
            r8 = r2
            goto L2b
        L29:
            r8 = r39
        L2b:
            r1 = r0 & 32
            if (r1 == 0) goto L31
            r9 = r2
            goto L33
        L31:
            r9 = r40
        L33:
            r1 = r0 & 64
            if (r1 == 0) goto L39
            r10 = r2
            goto L3b
        L39:
            r10 = r41
        L3b:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L41
            r11 = r2
            goto L43
        L41:
            r11 = r42
        L43:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L4e
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r12 = r1.m6503getUnspecifiedXSAIIZE()
            goto L50
        L4e:
            r12 = r43
        L50:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L56
            r14 = r2
            goto L58
        L56:
            r14 = r45
        L58:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L5e
            r15 = r2
            goto L60
        L5e:
            r15 = r46
        L60:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L67
            r16 = r2
            goto L69
        L67:
            r16 = r47
        L69:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r17 = r1.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r17 = r48
        L76:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L7d
            r19 = r2
            goto L7f
        L7d:
            r19 = r50
        L7f:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L86
            r20 = r2
            goto L88
        L86:
            r20 = r51
        L88:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L91
            r21 = r2
            goto L93
        L91:
            r21 = r52
        L93:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L9b
            r22 = r2
            goto L9d
        L9b:
            r22 = r53
        L9d:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto La5
            r23 = r2
            goto La7
        La5:
            r23 = r54
        La7:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto Lb3
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r24 = r1.m6503getUnspecifiedXSAIIZE()
            goto Lb5
        Lb3:
            r24 = r55
        Lb5:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto Lbd
            r26 = r2
            goto Lbf
        Lbd:
            r26 = r57
        Lbf:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Lc7
            r27 = r2
            goto Lc9
        Lc7:
            r27 = r58
        Lc9:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Ld1
            r28 = r2
            goto Ld3
        Ld1:
            r28 = r59
        Ld3:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto Ldb
            r29 = r2
            goto Ldd
        Ldb:
            r29 = r60
        Ldd:
            r1 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto Le5
            r30 = r2
            goto Le7
        Le5:
            r30 = r61
        Le7:
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            r0 = r0 & r1
            if (r0 == 0) goto Lef
            r31 = r2
            goto Lf1
        Lef:
            r31 = r62
        Lf1:
            r32 = 0
            r2 = r33
            r3 = r34
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23, r24, r26, r27, r28, r29, r30, r31, r32)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "TextStyle constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    public /* synthetic */ TextStyle(androidx.compose.ui.graphics.Brush r1, float r2, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, androidx.compose.ui.graphics.drawscope.DrawStyle r19, androidx.compose.ui.text.style.TextAlign r20, androidx.compose.ui.text.style.TextDirection r21, long r22, androidx.compose.ui.text.style.TextIndent r24, androidx.compose.ui.text.PlatformTextStyle r25, androidx.compose.ui.text.style.LineHeightStyle r26, androidx.compose.ui.text.style.LineBreak r27, androidx.compose.ui.text.style.Hyphens r28, androidx.compose.ui.text.style.TextMotion r29, kotlin.jvm.internal.DefaultConstructorMarker r30) {
            r0 = this;
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29)
            return
    }

    public TextStyle(androidx.compose.ui.text.SpanStyle r3, androidx.compose.ui.text.ParagraphStyle r4) {
            r2 = this;
            androidx.compose.ui.text.PlatformSpanStyle r0 = r3.getPlatformStyle()
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r4.getPlatformStyle()
            androidx.compose.ui.text.PlatformTextStyle r0 = androidx.compose.ui.text.TextStyleKt.access$createPlatformTextStyleInternal(r0, r1)
            r2.<init>(r3, r4, r0)
            return
    }

    public TextStyle(androidx.compose.ui.text.SpanStyle r1, androidx.compose.ui.text.ParagraphStyle r2, androidx.compose.ui.text.PlatformTextStyle r3) {
            r0 = this;
            r0.<init>()
            r0.spanStyle = r1
            r0.paragraphStyle = r2
            r0.platformStyle = r3
            return
    }

    public /* synthetic */ TextStyle(androidx.compose.ui.text.SpanStyle r1, androidx.compose.ui.text.ParagraphStyle r2, androidx.compose.ui.text.PlatformTextStyle r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.TextStyle access$getDefault$cp() {
            androidx.compose.ui.text.TextStyle r0 = androidx.compose.ui.text.TextStyle.Default
            return r0
    }

    /* renamed from: copy-CXVQc50$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5792copyCXVQc50$default(androidx.compose.ui.text.TextStyle r18, long r19, long r21, androidx.compose.ui.text.font.FontWeight r23, androidx.compose.ui.text.font.FontStyle r24, androidx.compose.ui.text.font.FontSynthesis r25, androidx.compose.ui.text.font.FontFamily r26, java.lang.String r27, long r28, androidx.compose.ui.text.style.BaselineShift r30, androidx.compose.ui.text.style.TextGeometricTransform r31, androidx.compose.ui.text.intl.LocaleList r32, long r33, androidx.compose.ui.text.style.TextDecoration r35, androidx.compose.ui.graphics.Shadow r36, androidx.compose.ui.text.style.TextAlign r37, androidx.compose.ui.text.style.TextDirection r38, long r39, androidx.compose.ui.text.style.TextIndent r41, androidx.compose.ui.text.PlatformTextStyle r42, androidx.compose.ui.text.style.LineHeightStyle r43, androidx.compose.ui.text.style.LineBreak r44, androidx.compose.ui.text.style.Hyphens r45, int r46, java.lang.Object r47) {
            r0 = r18
            r1 = r46
            r2 = r1 & 1
            if (r2 == 0) goto Lf
            androidx.compose.ui.text.SpanStyle r2 = r0.spanStyle
            long r2 = r2.m5734getColor0d7_KjU()
            goto L11
        Lf:
            r2 = r19
        L11:
            r4 = r1 & 2
            if (r4 == 0) goto L1c
            androidx.compose.ui.text.SpanStyle r4 = r0.spanStyle
            long r4 = r4.m5735getFontSizeXSAIIZE()
            goto L1e
        L1c:
            r4 = r21
        L1e:
            r6 = r1 & 4
            if (r6 == 0) goto L29
            androidx.compose.ui.text.SpanStyle r6 = r0.spanStyle
            androidx.compose.ui.text.font.FontWeight r6 = r6.getFontWeight()
            goto L2b
        L29:
            r6 = r23
        L2b:
            r7 = r1 & 8
            if (r7 == 0) goto L36
            androidx.compose.ui.text.SpanStyle r7 = r0.spanStyle
            androidx.compose.ui.text.font.FontStyle r7 = r7.m5736getFontStyle4Lr2A7w()
            goto L38
        L36:
            r7 = r24
        L38:
            r8 = r1 & 16
            if (r8 == 0) goto L43
            androidx.compose.ui.text.SpanStyle r8 = r0.spanStyle
            androidx.compose.ui.text.font.FontSynthesis r8 = r8.m5737getFontSynthesisZQGJjVo()
            goto L45
        L43:
            r8 = r25
        L45:
            r9 = r1 & 32
            if (r9 == 0) goto L50
            androidx.compose.ui.text.SpanStyle r9 = r0.spanStyle
            androidx.compose.ui.text.font.FontFamily r9 = r9.getFontFamily()
            goto L52
        L50:
            r9 = r26
        L52:
            r10 = r1 & 64
            if (r10 == 0) goto L5d
            androidx.compose.ui.text.SpanStyle r10 = r0.spanStyle
            java.lang.String r10 = r10.getFontFeatureSettings()
            goto L5f
        L5d:
            r10 = r27
        L5f:
            r11 = r1 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L6a
            androidx.compose.ui.text.SpanStyle r11 = r0.spanStyle
            long r11 = r11.m5738getLetterSpacingXSAIIZE()
            goto L6c
        L6a:
            r11 = r28
        L6c:
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L77
            androidx.compose.ui.text.SpanStyle r13 = r0.spanStyle
            androidx.compose.ui.text.style.BaselineShift r13 = r13.m5733getBaselineShift5SSeXJ0()
            goto L79
        L77:
            r13 = r30
        L79:
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L84
            androidx.compose.ui.text.SpanStyle r14 = r0.spanStyle
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r14.getTextGeometricTransform()
            goto L86
        L84:
            r14 = r31
        L86:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L91
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.intl.LocaleList r15 = r15.getLocaleList()
            goto L93
        L91:
            r15 = r32
        L93:
            r32 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La0
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            long r15 = r15.m5732getBackground0d7_KjU()
            goto La2
        La0:
            r15 = r33
        La2:
            r33 = r15
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Laf
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.style.TextDecoration r15 = r15.getTextDecoration()
            goto Lb1
        Laf:
            r15 = r35
        Lb1:
            r35 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lbe
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.Shadow r15 = r15.getShadow()
            goto Lc0
        Lbe:
            r15 = r36
        Lc0:
            r36 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Ld1
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5690getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign r15 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r15)
            goto Ld3
        Ld1:
            r15 = r37
        Ld3:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            r37 = r15
            if (r16 == 0) goto Le7
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5692getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection r15 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r15)
            goto Le9
        Le7:
            r15 = r38
        Le9:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r1 & r16
            r38 = r15
            if (r16 == 0) goto Lf8
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            long r15 = r15.m5688getLineHeightXSAIIZE()
            goto Lfa
        Lf8:
            r15 = r39
        Lfa:
            r17 = 131072(0x20000, float:1.83671E-40)
            r17 = r1 & r17
            r39 = r15
            if (r17 == 0) goto L109
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextIndent r15 = r15.getTextIndent()
            goto L10b
        L109:
            r15 = r41
        L10b:
            r16 = 262144(0x40000, float:3.67342E-40)
            r16 = r1 & r16
            r41 = r15
            if (r16 == 0) goto L116
            androidx.compose.ui.text.PlatformTextStyle r15 = r0.platformStyle
            goto L118
        L116:
            r15 = r42
        L118:
            r16 = 524288(0x80000, float:7.34684E-40)
            r16 = r1 & r16
            r42 = r15
            if (r16 == 0) goto L127
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.LineHeightStyle r15 = r15.getLineHeightStyle()
            goto L129
        L127:
            r15 = r43
        L129:
            r16 = 1048576(0x100000, float:1.469368E-39)
            r16 = r1 & r16
            r43 = r15
            if (r16 == 0) goto L13c
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5687getLineBreakrAG3T2k()
            androidx.compose.ui.text.style.LineBreak r15 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r15)
            goto L13e
        L13c:
            r15 = r44
        L13e:
            r16 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r16
            if (r1 == 0) goto L14f
            androidx.compose.ui.text.ParagraphStyle r1 = r0.paragraphStyle
            int r1 = r1.m5685getHyphensvmbZdU8()
            androidx.compose.ui.text.style.Hyphens r1 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r1)
            goto L151
        L14f:
            r1 = r45
        L151:
            r19 = r2
            r21 = r4
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r30 = r13
            r31 = r14
            r44 = r15
            r45 = r1
            androidx.compose.ui.text.TextStyle r0 = r18.m5805copyCXVQc50(r19, r21, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r35, r36, r37, r38, r39, r41, r42, r43, r44, r45)
            return r0
    }

    /* renamed from: copy-HL5avdY$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5793copyHL5avdY$default(androidx.compose.ui.text.TextStyle r18, long r19, long r21, androidx.compose.ui.text.font.FontWeight r23, androidx.compose.ui.text.font.FontStyle r24, androidx.compose.ui.text.font.FontSynthesis r25, androidx.compose.ui.text.font.FontFamily r26, java.lang.String r27, long r28, androidx.compose.ui.text.style.BaselineShift r30, androidx.compose.ui.text.style.TextGeometricTransform r31, androidx.compose.ui.text.intl.LocaleList r32, long r33, androidx.compose.ui.text.style.TextDecoration r35, androidx.compose.ui.graphics.Shadow r36, androidx.compose.ui.text.style.TextAlign r37, androidx.compose.ui.text.style.TextDirection r38, long r39, androidx.compose.ui.text.style.TextIndent r41, int r42, java.lang.Object r43) {
            r0 = r18
            r1 = r42
            r2 = r1 & 1
            if (r2 == 0) goto Lf
            androidx.compose.ui.text.SpanStyle r2 = r0.spanStyle
            long r2 = r2.m5734getColor0d7_KjU()
            goto L11
        Lf:
            r2 = r19
        L11:
            r4 = r1 & 2
            if (r4 == 0) goto L1c
            androidx.compose.ui.text.SpanStyle r4 = r0.spanStyle
            long r4 = r4.m5735getFontSizeXSAIIZE()
            goto L1e
        L1c:
            r4 = r21
        L1e:
            r6 = r1 & 4
            if (r6 == 0) goto L29
            androidx.compose.ui.text.SpanStyle r6 = r0.spanStyle
            androidx.compose.ui.text.font.FontWeight r6 = r6.getFontWeight()
            goto L2b
        L29:
            r6 = r23
        L2b:
            r7 = r1 & 8
            if (r7 == 0) goto L36
            androidx.compose.ui.text.SpanStyle r7 = r0.spanStyle
            androidx.compose.ui.text.font.FontStyle r7 = r7.m5736getFontStyle4Lr2A7w()
            goto L38
        L36:
            r7 = r24
        L38:
            r8 = r1 & 16
            if (r8 == 0) goto L43
            androidx.compose.ui.text.SpanStyle r8 = r0.spanStyle
            androidx.compose.ui.text.font.FontSynthesis r8 = r8.m5737getFontSynthesisZQGJjVo()
            goto L45
        L43:
            r8 = r25
        L45:
            r9 = r1 & 32
            if (r9 == 0) goto L50
            androidx.compose.ui.text.SpanStyle r9 = r0.spanStyle
            androidx.compose.ui.text.font.FontFamily r9 = r9.getFontFamily()
            goto L52
        L50:
            r9 = r26
        L52:
            r10 = r1 & 64
            if (r10 == 0) goto L5d
            androidx.compose.ui.text.SpanStyle r10 = r0.spanStyle
            java.lang.String r10 = r10.getFontFeatureSettings()
            goto L5f
        L5d:
            r10 = r27
        L5f:
            r11 = r1 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L6a
            androidx.compose.ui.text.SpanStyle r11 = r0.spanStyle
            long r11 = r11.m5738getLetterSpacingXSAIIZE()
            goto L6c
        L6a:
            r11 = r28
        L6c:
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L77
            androidx.compose.ui.text.SpanStyle r13 = r0.spanStyle
            androidx.compose.ui.text.style.BaselineShift r13 = r13.m5733getBaselineShift5SSeXJ0()
            goto L79
        L77:
            r13 = r30
        L79:
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L84
            androidx.compose.ui.text.SpanStyle r14 = r0.spanStyle
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r14.getTextGeometricTransform()
            goto L86
        L84:
            r14 = r31
        L86:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L91
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.intl.LocaleList r15 = r15.getLocaleList()
            goto L93
        L91:
            r15 = r32
        L93:
            r32 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La0
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            long r15 = r15.m5732getBackground0d7_KjU()
            goto La2
        La0:
            r15 = r33
        La2:
            r33 = r15
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Laf
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.style.TextDecoration r15 = r15.getTextDecoration()
            goto Lb1
        Laf:
            r15 = r35
        Lb1:
            r35 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lbe
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.Shadow r15 = r15.getShadow()
            goto Lc0
        Lbe:
            r15 = r36
        Lc0:
            r36 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Ld1
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5690getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign r15 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r15)
            goto Ld3
        Ld1:
            r15 = r37
        Ld3:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            r37 = r15
            if (r16 == 0) goto Le7
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5692getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection r15 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r15)
            goto Le9
        Le7:
            r15 = r38
        Le9:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r1 & r16
            r38 = r15
            if (r16 == 0) goto Lf8
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            long r15 = r15.m5688getLineHeightXSAIIZE()
            goto Lfa
        Lf8:
            r15 = r39
        Lfa:
            r17 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r17
            if (r1 == 0) goto L107
            androidx.compose.ui.text.ParagraphStyle r1 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextIndent r1 = r1.getTextIndent()
            goto L109
        L107:
            r1 = r41
        L109:
            r19 = r2
            r21 = r4
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r30 = r13
            r31 = r14
            r39 = r15
            r41 = r1
            androidx.compose.ui.text.TextStyle r0 = r18.m5806copyHL5avdY(r19, r21, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r35, r36, r37, r38, r39, r41)
            return r0
    }

    /* renamed from: copy-NOaFTUo$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5794copyNOaFTUo$default(androidx.compose.ui.text.TextStyle r18, long r19, long r21, androidx.compose.ui.text.font.FontWeight r23, androidx.compose.ui.text.font.FontStyle r24, androidx.compose.ui.text.font.FontSynthesis r25, androidx.compose.ui.text.font.FontFamily r26, java.lang.String r27, long r28, androidx.compose.ui.text.style.BaselineShift r30, androidx.compose.ui.text.style.TextGeometricTransform r31, androidx.compose.ui.text.intl.LocaleList r32, long r33, androidx.compose.ui.text.style.TextDecoration r35, androidx.compose.ui.graphics.Shadow r36, androidx.compose.ui.text.style.TextAlign r37, androidx.compose.ui.text.style.TextDirection r38, long r39, androidx.compose.ui.text.style.TextIndent r41, androidx.compose.ui.text.PlatformTextStyle r42, androidx.compose.ui.text.style.LineHeightStyle r43, int r44, java.lang.Object r45) {
            r0 = r18
            r1 = r44
            r2 = r1 & 1
            if (r2 == 0) goto Lf
            androidx.compose.ui.text.SpanStyle r2 = r0.spanStyle
            long r2 = r2.m5734getColor0d7_KjU()
            goto L11
        Lf:
            r2 = r19
        L11:
            r4 = r1 & 2
            if (r4 == 0) goto L1c
            androidx.compose.ui.text.SpanStyle r4 = r0.spanStyle
            long r4 = r4.m5735getFontSizeXSAIIZE()
            goto L1e
        L1c:
            r4 = r21
        L1e:
            r6 = r1 & 4
            if (r6 == 0) goto L29
            androidx.compose.ui.text.SpanStyle r6 = r0.spanStyle
            androidx.compose.ui.text.font.FontWeight r6 = r6.getFontWeight()
            goto L2b
        L29:
            r6 = r23
        L2b:
            r7 = r1 & 8
            if (r7 == 0) goto L36
            androidx.compose.ui.text.SpanStyle r7 = r0.spanStyle
            androidx.compose.ui.text.font.FontStyle r7 = r7.m5736getFontStyle4Lr2A7w()
            goto L38
        L36:
            r7 = r24
        L38:
            r8 = r1 & 16
            if (r8 == 0) goto L43
            androidx.compose.ui.text.SpanStyle r8 = r0.spanStyle
            androidx.compose.ui.text.font.FontSynthesis r8 = r8.m5737getFontSynthesisZQGJjVo()
            goto L45
        L43:
            r8 = r25
        L45:
            r9 = r1 & 32
            if (r9 == 0) goto L50
            androidx.compose.ui.text.SpanStyle r9 = r0.spanStyle
            androidx.compose.ui.text.font.FontFamily r9 = r9.getFontFamily()
            goto L52
        L50:
            r9 = r26
        L52:
            r10 = r1 & 64
            if (r10 == 0) goto L5d
            androidx.compose.ui.text.SpanStyle r10 = r0.spanStyle
            java.lang.String r10 = r10.getFontFeatureSettings()
            goto L5f
        L5d:
            r10 = r27
        L5f:
            r11 = r1 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L6a
            androidx.compose.ui.text.SpanStyle r11 = r0.spanStyle
            long r11 = r11.m5738getLetterSpacingXSAIIZE()
            goto L6c
        L6a:
            r11 = r28
        L6c:
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L77
            androidx.compose.ui.text.SpanStyle r13 = r0.spanStyle
            androidx.compose.ui.text.style.BaselineShift r13 = r13.m5733getBaselineShift5SSeXJ0()
            goto L79
        L77:
            r13 = r30
        L79:
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L84
            androidx.compose.ui.text.SpanStyle r14 = r0.spanStyle
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r14.getTextGeometricTransform()
            goto L86
        L84:
            r14 = r31
        L86:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L91
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.intl.LocaleList r15 = r15.getLocaleList()
            goto L93
        L91:
            r15 = r32
        L93:
            r32 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La0
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            long r15 = r15.m5732getBackground0d7_KjU()
            goto La2
        La0:
            r15 = r33
        La2:
            r33 = r15
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Laf
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.style.TextDecoration r15 = r15.getTextDecoration()
            goto Lb1
        Laf:
            r15 = r35
        Lb1:
            r35 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lbe
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.Shadow r15 = r15.getShadow()
            goto Lc0
        Lbe:
            r15 = r36
        Lc0:
            r36 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Ld1
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5690getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign r15 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r15)
            goto Ld3
        Ld1:
            r15 = r37
        Ld3:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            r37 = r15
            if (r16 == 0) goto Le7
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5692getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection r15 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r15)
            goto Le9
        Le7:
            r15 = r38
        Le9:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r1 & r16
            r38 = r15
            if (r16 == 0) goto Lf8
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            long r15 = r15.m5688getLineHeightXSAIIZE()
            goto Lfa
        Lf8:
            r15 = r39
        Lfa:
            r17 = 131072(0x20000, float:1.83671E-40)
            r17 = r1 & r17
            r39 = r15
            if (r17 == 0) goto L109
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextIndent r15 = r15.getTextIndent()
            goto L10b
        L109:
            r15 = r41
        L10b:
            r16 = 262144(0x40000, float:3.67342E-40)
            r16 = r1 & r16
            r41 = r15
            if (r16 == 0) goto L116
            androidx.compose.ui.text.PlatformTextStyle r15 = r0.platformStyle
            goto L118
        L116:
            r15 = r42
        L118:
            r16 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r16
            if (r1 == 0) goto L125
            androidx.compose.ui.text.ParagraphStyle r1 = r0.paragraphStyle
            androidx.compose.ui.text.style.LineHeightStyle r1 = r1.getLineHeightStyle()
            goto L127
        L125:
            r1 = r43
        L127:
            r19 = r2
            r21 = r4
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r30 = r13
            r31 = r14
            r42 = r15
            r43 = r1
            androidx.compose.ui.text.TextStyle r0 = r18.m5807copyNOaFTUo(r19, r21, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r35, r36, r37, r38, r39, r41, r42, r43)
            return r0
    }

    /* renamed from: copy-Ns73l9s$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5795copyNs73l9s$default(androidx.compose.ui.text.TextStyle r29, androidx.compose.ui.graphics.Brush r30, float r31, long r32, androidx.compose.ui.text.font.FontWeight r34, androidx.compose.ui.text.font.FontStyle r35, androidx.compose.ui.text.font.FontSynthesis r36, androidx.compose.ui.text.font.FontFamily r37, java.lang.String r38, long r39, androidx.compose.ui.text.style.BaselineShift r41, androidx.compose.ui.text.style.TextGeometricTransform r42, androidx.compose.ui.text.intl.LocaleList r43, long r44, androidx.compose.ui.text.style.TextDecoration r46, androidx.compose.ui.graphics.Shadow r47, androidx.compose.ui.graphics.drawscope.DrawStyle r48, int r49, int r50, long r51, androidx.compose.ui.text.style.TextIndent r53, androidx.compose.ui.text.PlatformTextStyle r54, androidx.compose.ui.text.style.LineHeightStyle r55, int r56, int r57, androidx.compose.ui.text.style.TextMotion r58, int r59, java.lang.Object r60) {
            r0 = r29
            r1 = r59
            r2 = r1 & 2
            if (r2 == 0) goto Lf
            androidx.compose.ui.text.SpanStyle r2 = r0.spanStyle
            float r2 = r2.getAlpha()
            goto L11
        Lf:
            r2 = r31
        L11:
            r3 = r1 & 4
            if (r3 == 0) goto L1c
            androidx.compose.ui.text.SpanStyle r3 = r0.spanStyle
            long r3 = r3.m5735getFontSizeXSAIIZE()
            goto L1e
        L1c:
            r3 = r32
        L1e:
            r5 = r1 & 8
            if (r5 == 0) goto L29
            androidx.compose.ui.text.SpanStyle r5 = r0.spanStyle
            androidx.compose.ui.text.font.FontWeight r5 = r5.getFontWeight()
            goto L2b
        L29:
            r5 = r34
        L2b:
            r6 = r1 & 16
            if (r6 == 0) goto L36
            androidx.compose.ui.text.SpanStyle r6 = r0.spanStyle
            androidx.compose.ui.text.font.FontStyle r6 = r6.m5736getFontStyle4Lr2A7w()
            goto L38
        L36:
            r6 = r35
        L38:
            r7 = r1 & 32
            if (r7 == 0) goto L43
            androidx.compose.ui.text.SpanStyle r7 = r0.spanStyle
            androidx.compose.ui.text.font.FontSynthesis r7 = r7.m5737getFontSynthesisZQGJjVo()
            goto L45
        L43:
            r7 = r36
        L45:
            r8 = r1 & 64
            if (r8 == 0) goto L50
            androidx.compose.ui.text.SpanStyle r8 = r0.spanStyle
            androidx.compose.ui.text.font.FontFamily r8 = r8.getFontFamily()
            goto L52
        L50:
            r8 = r37
        L52:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L5d
            androidx.compose.ui.text.SpanStyle r9 = r0.spanStyle
            java.lang.String r9 = r9.getFontFeatureSettings()
            goto L5f
        L5d:
            r9 = r38
        L5f:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L6a
            androidx.compose.ui.text.SpanStyle r10 = r0.spanStyle
            long r10 = r10.m5738getLetterSpacingXSAIIZE()
            goto L6c
        L6a:
            r10 = r39
        L6c:
            r12 = r1 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L77
            androidx.compose.ui.text.SpanStyle r12 = r0.spanStyle
            androidx.compose.ui.text.style.BaselineShift r12 = r12.m5733getBaselineShift5SSeXJ0()
            goto L79
        L77:
            r12 = r41
        L79:
            r13 = r1 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L84
            androidx.compose.ui.text.SpanStyle r13 = r0.spanStyle
            androidx.compose.ui.text.style.TextGeometricTransform r13 = r13.getTextGeometricTransform()
            goto L86
        L84:
            r13 = r42
        L86:
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L91
            androidx.compose.ui.text.SpanStyle r14 = r0.spanStyle
            androidx.compose.ui.text.intl.LocaleList r14 = r14.getLocaleList()
            goto L93
        L91:
            r14 = r43
        L93:
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L9e
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            long r15 = r15.m5732getBackground0d7_KjU()
            goto La0
        L9e:
            r15 = r44
        La0:
            r17 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lad
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.style.TextDecoration r15 = r15.getTextDecoration()
            goto Laf
        Lad:
            r15 = r46
        Laf:
            r60 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Lbc
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.Shadow r15 = r15.getShadow()
            goto Lbe
        Lbc:
            r15 = r47
        Lbe:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            if (r16 == 0) goto Lce
            r16 = r15
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.drawscope.DrawStyle r15 = r15.getDrawStyle()
            goto Ld2
        Lce:
            r16 = r15
            r15 = r48
        Ld2:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r1 & r19
            if (r19 == 0) goto Le1
            r19 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5690getTextAligne0LSkKk()
            goto Le5
        Le1:
            r19 = r15
            r15 = r49
        Le5:
            r20 = 131072(0x20000, float:1.83671E-40)
            r20 = r1 & r20
            if (r20 == 0) goto Lf4
            r20 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5692getTextDirections_7Xco()
            goto Lf8
        Lf4:
            r20 = r15
            r15 = r50
        Lf8:
            r21 = 262144(0x40000, float:3.67342E-40)
            r21 = r1 & r21
            if (r21 == 0) goto L107
            r21 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            long r22 = r15.m5688getLineHeightXSAIIZE()
            goto L10b
        L107:
            r21 = r15
            r22 = r51
        L10b:
            r15 = 524288(0x80000, float:7.34684E-40)
            r15 = r15 & r1
            if (r15 == 0) goto L117
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextIndent r15 = r15.getTextIndent()
            goto L119
        L117:
            r15 = r53
        L119:
            r24 = 1048576(0x100000, float:1.469368E-39)
            r24 = r1 & r24
            if (r24 == 0) goto L124
            r24 = r15
            androidx.compose.ui.text.PlatformTextStyle r15 = r0.platformStyle
            goto L128
        L124:
            r24 = r15
            r15 = r54
        L128:
            r25 = 2097152(0x200000, float:2.938736E-39)
            r25 = r1 & r25
            if (r25 == 0) goto L137
            r25 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.LineHeightStyle r15 = r15.getLineHeightStyle()
            goto L13b
        L137:
            r25 = r15
            r15 = r55
        L13b:
            r26 = 4194304(0x400000, float:5.877472E-39)
            r26 = r1 & r26
            if (r26 == 0) goto L14a
            r26 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5687getLineBreakrAG3T2k()
            goto L14e
        L14a:
            r26 = r15
            r15 = r56
        L14e:
            r27 = 8388608(0x800000, float:1.1754944E-38)
            r27 = r1 & r27
            if (r27 == 0) goto L15d
            r27 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5685getHyphensvmbZdU8()
            goto L161
        L15d:
            r27 = r15
            r15 = r57
        L161:
            r28 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r28
            if (r1 == 0) goto L16e
            androidx.compose.ui.text.ParagraphStyle r1 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextMotion r1 = r1.getTextMotion()
            goto L170
        L16e:
            r1 = r58
        L170:
            r31 = r29
            r32 = r30
            r33 = r2
            r34 = r3
            r36 = r5
            r37 = r6
            r38 = r7
            r39 = r8
            r40 = r9
            r41 = r10
            r43 = r12
            r44 = r13
            r45 = r14
            r46 = r17
            r48 = r60
            r49 = r16
            r50 = r19
            r51 = r20
            r52 = r21
            r53 = r22
            r55 = r24
            r56 = r25
            r57 = r26
            r58 = r27
            r59 = r15
            r60 = r1
            androidx.compose.ui.text.TextStyle r0 = r31.m5808copyNs73l9s(r32, r33, r34, r36, r37, r38, r39, r40, r41, r43, r44, r45, r46, r48, r49, r50, r51, r52, r53, r55, r56, r57, r58, r59, r60)
            return r0
    }

    /* renamed from: copy-aIRg9q4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5796copyaIRg9q4$default(androidx.compose.ui.text.TextStyle r29, androidx.compose.ui.graphics.Brush r30, float r31, long r32, androidx.compose.ui.text.font.FontWeight r34, androidx.compose.ui.text.font.FontStyle r35, androidx.compose.ui.text.font.FontSynthesis r36, androidx.compose.ui.text.font.FontFamily r37, java.lang.String r38, long r39, androidx.compose.ui.text.style.BaselineShift r41, androidx.compose.ui.text.style.TextGeometricTransform r42, androidx.compose.ui.text.intl.LocaleList r43, long r44, androidx.compose.ui.text.style.TextDecoration r46, androidx.compose.ui.graphics.Shadow r47, androidx.compose.ui.graphics.drawscope.DrawStyle r48, androidx.compose.ui.text.style.TextAlign r49, androidx.compose.ui.text.style.TextDirection r50, long r51, androidx.compose.ui.text.style.TextIndent r53, androidx.compose.ui.text.PlatformTextStyle r54, androidx.compose.ui.text.style.LineHeightStyle r55, androidx.compose.ui.text.style.LineBreak r56, androidx.compose.ui.text.style.Hyphens r57, androidx.compose.ui.text.style.TextMotion r58, int r59, java.lang.Object r60) {
            r0 = r29
            r1 = r59
            r2 = r1 & 2
            if (r2 == 0) goto Lf
            androidx.compose.ui.text.SpanStyle r2 = r0.spanStyle
            float r2 = r2.getAlpha()
            goto L11
        Lf:
            r2 = r31
        L11:
            r3 = r1 & 4
            if (r3 == 0) goto L1c
            androidx.compose.ui.text.SpanStyle r3 = r0.spanStyle
            long r3 = r3.m5735getFontSizeXSAIIZE()
            goto L1e
        L1c:
            r3 = r32
        L1e:
            r5 = r1 & 8
            if (r5 == 0) goto L29
            androidx.compose.ui.text.SpanStyle r5 = r0.spanStyle
            androidx.compose.ui.text.font.FontWeight r5 = r5.getFontWeight()
            goto L2b
        L29:
            r5 = r34
        L2b:
            r6 = r1 & 16
            if (r6 == 0) goto L36
            androidx.compose.ui.text.SpanStyle r6 = r0.spanStyle
            androidx.compose.ui.text.font.FontStyle r6 = r6.m5736getFontStyle4Lr2A7w()
            goto L38
        L36:
            r6 = r35
        L38:
            r7 = r1 & 32
            if (r7 == 0) goto L43
            androidx.compose.ui.text.SpanStyle r7 = r0.spanStyle
            androidx.compose.ui.text.font.FontSynthesis r7 = r7.m5737getFontSynthesisZQGJjVo()
            goto L45
        L43:
            r7 = r36
        L45:
            r8 = r1 & 64
            if (r8 == 0) goto L50
            androidx.compose.ui.text.SpanStyle r8 = r0.spanStyle
            androidx.compose.ui.text.font.FontFamily r8 = r8.getFontFamily()
            goto L52
        L50:
            r8 = r37
        L52:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L5d
            androidx.compose.ui.text.SpanStyle r9 = r0.spanStyle
            java.lang.String r9 = r9.getFontFeatureSettings()
            goto L5f
        L5d:
            r9 = r38
        L5f:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L6a
            androidx.compose.ui.text.SpanStyle r10 = r0.spanStyle
            long r10 = r10.m5738getLetterSpacingXSAIIZE()
            goto L6c
        L6a:
            r10 = r39
        L6c:
            r12 = r1 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L77
            androidx.compose.ui.text.SpanStyle r12 = r0.spanStyle
            androidx.compose.ui.text.style.BaselineShift r12 = r12.m5733getBaselineShift5SSeXJ0()
            goto L79
        L77:
            r12 = r41
        L79:
            r13 = r1 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto L84
            androidx.compose.ui.text.SpanStyle r13 = r0.spanStyle
            androidx.compose.ui.text.style.TextGeometricTransform r13 = r13.getTextGeometricTransform()
            goto L86
        L84:
            r13 = r42
        L86:
            r14 = r1 & 2048(0x800, float:2.87E-42)
            if (r14 == 0) goto L91
            androidx.compose.ui.text.SpanStyle r14 = r0.spanStyle
            androidx.compose.ui.text.intl.LocaleList r14 = r14.getLocaleList()
            goto L93
        L91:
            r14 = r43
        L93:
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L9e
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            long r15 = r15.m5732getBackground0d7_KjU()
            goto La0
        L9e:
            r15 = r44
        La0:
            r17 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lad
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.style.TextDecoration r15 = r15.getTextDecoration()
            goto Laf
        Lad:
            r15 = r46
        Laf:
            r60 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Lbc
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.Shadow r15 = r15.getShadow()
            goto Lbe
        Lbc:
            r15 = r47
        Lbe:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            if (r16 == 0) goto Lce
            r16 = r15
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.drawscope.DrawStyle r15 = r15.getDrawStyle()
            goto Ld2
        Lce:
            r16 = r15
            r15 = r48
        Ld2:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r1 & r19
            if (r19 == 0) goto Le5
            r19 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5690getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign r15 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r15)
            goto Le9
        Le5:
            r19 = r15
            r15 = r49
        Le9:
            r20 = 131072(0x20000, float:1.83671E-40)
            r20 = r1 & r20
            if (r20 == 0) goto Lfc
            r20 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5692getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection r15 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r15)
            goto L100
        Lfc:
            r20 = r15
            r15 = r50
        L100:
            r21 = 262144(0x40000, float:3.67342E-40)
            r21 = r1 & r21
            if (r21 == 0) goto L10f
            r21 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            long r22 = r15.m5688getLineHeightXSAIIZE()
            goto L113
        L10f:
            r21 = r15
            r22 = r51
        L113:
            r15 = 524288(0x80000, float:7.34684E-40)
            r15 = r15 & r1
            if (r15 == 0) goto L11f
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextIndent r15 = r15.getTextIndent()
            goto L121
        L11f:
            r15 = r53
        L121:
            r24 = 1048576(0x100000, float:1.469368E-39)
            r24 = r1 & r24
            if (r24 == 0) goto L12c
            r24 = r15
            androidx.compose.ui.text.PlatformTextStyle r15 = r0.platformStyle
            goto L130
        L12c:
            r24 = r15
            r15 = r54
        L130:
            r25 = 2097152(0x200000, float:2.938736E-39)
            r25 = r1 & r25
            if (r25 == 0) goto L13f
            r25 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.LineHeightStyle r15 = r15.getLineHeightStyle()
            goto L143
        L13f:
            r25 = r15
            r15 = r55
        L143:
            r26 = 4194304(0x400000, float:5.877472E-39)
            r26 = r1 & r26
            if (r26 == 0) goto L156
            r26 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5687getLineBreakrAG3T2k()
            androidx.compose.ui.text.style.LineBreak r15 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r15)
            goto L15a
        L156:
            r26 = r15
            r15 = r56
        L15a:
            r27 = 8388608(0x800000, float:1.1754944E-38)
            r27 = r1 & r27
            if (r27 == 0) goto L16d
            r27 = r15
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5685getHyphensvmbZdU8()
            androidx.compose.ui.text.style.Hyphens r15 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r15)
            goto L171
        L16d:
            r27 = r15
            r15 = r57
        L171:
            r28 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r28
            if (r1 == 0) goto L17e
            androidx.compose.ui.text.ParagraphStyle r1 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextMotion r1 = r1.getTextMotion()
            goto L180
        L17e:
            r1 = r58
        L180:
            r31 = r29
            r32 = r30
            r33 = r2
            r34 = r3
            r36 = r5
            r37 = r6
            r38 = r7
            r39 = r8
            r40 = r9
            r41 = r10
            r43 = r12
            r44 = r13
            r45 = r14
            r46 = r17
            r48 = r60
            r49 = r16
            r50 = r19
            r51 = r20
            r52 = r21
            r53 = r22
            r55 = r24
            r56 = r25
            r57 = r26
            r58 = r27
            r59 = r15
            r60 = r1
            androidx.compose.ui.text.TextStyle r0 = r31.m5809copyaIRg9q4(r32, r33, r34, r36, r37, r38, r39, r40, r41, r43, r44, r45, r46, r48, r49, r50, r51, r52, r53, r55, r56, r57, r58, r59, r60)
            return r0
    }

    /* renamed from: copy-p1EtxEg$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5797copyp1EtxEg$default(androidx.compose.ui.text.TextStyle r18, long r19, long r21, androidx.compose.ui.text.font.FontWeight r23, androidx.compose.ui.text.font.FontStyle r24, androidx.compose.ui.text.font.FontSynthesis r25, androidx.compose.ui.text.font.FontFamily r26, java.lang.String r27, long r28, androidx.compose.ui.text.style.BaselineShift r30, androidx.compose.ui.text.style.TextGeometricTransform r31, androidx.compose.ui.text.intl.LocaleList r32, long r33, androidx.compose.ui.text.style.TextDecoration r35, androidx.compose.ui.graphics.Shadow r36, androidx.compose.ui.graphics.drawscope.DrawStyle r37, int r38, int r39, long r40, androidx.compose.ui.text.style.TextIndent r42, androidx.compose.ui.text.PlatformTextStyle r43, androidx.compose.ui.text.style.LineHeightStyle r44, int r45, int r46, androidx.compose.ui.text.style.TextMotion r47, int r48, java.lang.Object r49) {
            r0 = r18
            r1 = r48
            r2 = r1 & 1
            if (r2 == 0) goto Lf
            androidx.compose.ui.text.SpanStyle r2 = r0.spanStyle
            long r2 = r2.m5734getColor0d7_KjU()
            goto L11
        Lf:
            r2 = r19
        L11:
            r4 = r1 & 2
            if (r4 == 0) goto L1c
            androidx.compose.ui.text.SpanStyle r4 = r0.spanStyle
            long r4 = r4.m5735getFontSizeXSAIIZE()
            goto L1e
        L1c:
            r4 = r21
        L1e:
            r6 = r1 & 4
            if (r6 == 0) goto L29
            androidx.compose.ui.text.SpanStyle r6 = r0.spanStyle
            androidx.compose.ui.text.font.FontWeight r6 = r6.getFontWeight()
            goto L2b
        L29:
            r6 = r23
        L2b:
            r7 = r1 & 8
            if (r7 == 0) goto L36
            androidx.compose.ui.text.SpanStyle r7 = r0.spanStyle
            androidx.compose.ui.text.font.FontStyle r7 = r7.m5736getFontStyle4Lr2A7w()
            goto L38
        L36:
            r7 = r24
        L38:
            r8 = r1 & 16
            if (r8 == 0) goto L43
            androidx.compose.ui.text.SpanStyle r8 = r0.spanStyle
            androidx.compose.ui.text.font.FontSynthesis r8 = r8.m5737getFontSynthesisZQGJjVo()
            goto L45
        L43:
            r8 = r25
        L45:
            r9 = r1 & 32
            if (r9 == 0) goto L50
            androidx.compose.ui.text.SpanStyle r9 = r0.spanStyle
            androidx.compose.ui.text.font.FontFamily r9 = r9.getFontFamily()
            goto L52
        L50:
            r9 = r26
        L52:
            r10 = r1 & 64
            if (r10 == 0) goto L5d
            androidx.compose.ui.text.SpanStyle r10 = r0.spanStyle
            java.lang.String r10 = r10.getFontFeatureSettings()
            goto L5f
        L5d:
            r10 = r27
        L5f:
            r11 = r1 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L6a
            androidx.compose.ui.text.SpanStyle r11 = r0.spanStyle
            long r11 = r11.m5738getLetterSpacingXSAIIZE()
            goto L6c
        L6a:
            r11 = r28
        L6c:
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L77
            androidx.compose.ui.text.SpanStyle r13 = r0.spanStyle
            androidx.compose.ui.text.style.BaselineShift r13 = r13.m5733getBaselineShift5SSeXJ0()
            goto L79
        L77:
            r13 = r30
        L79:
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L84
            androidx.compose.ui.text.SpanStyle r14 = r0.spanStyle
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r14.getTextGeometricTransform()
            goto L86
        L84:
            r14 = r31
        L86:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L91
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.intl.LocaleList r15 = r15.getLocaleList()
            goto L93
        L91:
            r15 = r32
        L93:
            r32 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La0
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            long r15 = r15.m5732getBackground0d7_KjU()
            goto La2
        La0:
            r15 = r33
        La2:
            r33 = r15
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Laf
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.style.TextDecoration r15 = r15.getTextDecoration()
            goto Lb1
        Laf:
            r15 = r35
        Lb1:
            r35 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lbe
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.Shadow r15 = r15.getShadow()
            goto Lc0
        Lbe:
            r15 = r36
        Lc0:
            r36 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Lcd
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.drawscope.DrawStyle r15 = r15.getDrawStyle()
            goto Lcf
        Lcd:
            r15 = r37
        Lcf:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            r37 = r15
            if (r16 == 0) goto Ldf
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5690getTextAligne0LSkKk()
            goto Le1
        Ldf:
            r15 = r38
        Le1:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r1 & r16
            r38 = r15
            if (r16 == 0) goto Lf0
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5692getTextDirections_7Xco()
            goto Lf2
        Lf0:
            r15 = r39
        Lf2:
            r16 = 131072(0x20000, float:1.83671E-40)
            r16 = r1 & r16
            r39 = r15
            if (r16 == 0) goto L101
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            long r15 = r15.m5688getLineHeightXSAIIZE()
            goto L103
        L101:
            r15 = r40
        L103:
            r17 = 262144(0x40000, float:3.67342E-40)
            r17 = r1 & r17
            r40 = r15
            if (r17 == 0) goto L112
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextIndent r15 = r15.getTextIndent()
            goto L114
        L112:
            r15 = r42
        L114:
            r16 = 524288(0x80000, float:7.34684E-40)
            r16 = r1 & r16
            r42 = r15
            if (r16 == 0) goto L11f
            androidx.compose.ui.text.PlatformTextStyle r15 = r0.platformStyle
            goto L121
        L11f:
            r15 = r43
        L121:
            r16 = 1048576(0x100000, float:1.469368E-39)
            r16 = r1 & r16
            r43 = r15
            if (r16 == 0) goto L130
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.LineHeightStyle r15 = r15.getLineHeightStyle()
            goto L132
        L130:
            r15 = r44
        L132:
            r16 = 2097152(0x200000, float:2.938736E-39)
            r16 = r1 & r16
            r44 = r15
            if (r16 == 0) goto L141
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5687getLineBreakrAG3T2k()
            goto L143
        L141:
            r15 = r45
        L143:
            r16 = 4194304(0x400000, float:5.877472E-39)
            r16 = r1 & r16
            r45 = r15
            if (r16 == 0) goto L152
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5685getHyphensvmbZdU8()
            goto L154
        L152:
            r15 = r46
        L154:
            r16 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r16
            if (r1 == 0) goto L161
            androidx.compose.ui.text.ParagraphStyle r1 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextMotion r1 = r1.getTextMotion()
            goto L163
        L161:
            r1 = r47
        L163:
            r19 = r2
            r21 = r4
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r30 = r13
            r31 = r14
            r46 = r15
            r47 = r1
            androidx.compose.ui.text.TextStyle r0 = r18.m5810copyp1EtxEg(r19, r21, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r35, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r47)
            return r0
    }

    /* renamed from: copy-v2rsoow$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5798copyv2rsoow$default(androidx.compose.ui.text.TextStyle r18, long r19, long r21, androidx.compose.ui.text.font.FontWeight r23, androidx.compose.ui.text.font.FontStyle r24, androidx.compose.ui.text.font.FontSynthesis r25, androidx.compose.ui.text.font.FontFamily r26, java.lang.String r27, long r28, androidx.compose.ui.text.style.BaselineShift r30, androidx.compose.ui.text.style.TextGeometricTransform r31, androidx.compose.ui.text.intl.LocaleList r32, long r33, androidx.compose.ui.text.style.TextDecoration r35, androidx.compose.ui.graphics.Shadow r36, androidx.compose.ui.graphics.drawscope.DrawStyle r37, androidx.compose.ui.text.style.TextAlign r38, androidx.compose.ui.text.style.TextDirection r39, long r40, androidx.compose.ui.text.style.TextIndent r42, androidx.compose.ui.text.PlatformTextStyle r43, androidx.compose.ui.text.style.LineHeightStyle r44, androidx.compose.ui.text.style.LineBreak r45, androidx.compose.ui.text.style.Hyphens r46, androidx.compose.ui.text.style.TextMotion r47, int r48, java.lang.Object r49) {
            r0 = r18
            r1 = r48
            r2 = r1 & 1
            if (r2 == 0) goto Lf
            androidx.compose.ui.text.SpanStyle r2 = r0.spanStyle
            long r2 = r2.m5734getColor0d7_KjU()
            goto L11
        Lf:
            r2 = r19
        L11:
            r4 = r1 & 2
            if (r4 == 0) goto L1c
            androidx.compose.ui.text.SpanStyle r4 = r0.spanStyle
            long r4 = r4.m5735getFontSizeXSAIIZE()
            goto L1e
        L1c:
            r4 = r21
        L1e:
            r6 = r1 & 4
            if (r6 == 0) goto L29
            androidx.compose.ui.text.SpanStyle r6 = r0.spanStyle
            androidx.compose.ui.text.font.FontWeight r6 = r6.getFontWeight()
            goto L2b
        L29:
            r6 = r23
        L2b:
            r7 = r1 & 8
            if (r7 == 0) goto L36
            androidx.compose.ui.text.SpanStyle r7 = r0.spanStyle
            androidx.compose.ui.text.font.FontStyle r7 = r7.m5736getFontStyle4Lr2A7w()
            goto L38
        L36:
            r7 = r24
        L38:
            r8 = r1 & 16
            if (r8 == 0) goto L43
            androidx.compose.ui.text.SpanStyle r8 = r0.spanStyle
            androidx.compose.ui.text.font.FontSynthesis r8 = r8.m5737getFontSynthesisZQGJjVo()
            goto L45
        L43:
            r8 = r25
        L45:
            r9 = r1 & 32
            if (r9 == 0) goto L50
            androidx.compose.ui.text.SpanStyle r9 = r0.spanStyle
            androidx.compose.ui.text.font.FontFamily r9 = r9.getFontFamily()
            goto L52
        L50:
            r9 = r26
        L52:
            r10 = r1 & 64
            if (r10 == 0) goto L5d
            androidx.compose.ui.text.SpanStyle r10 = r0.spanStyle
            java.lang.String r10 = r10.getFontFeatureSettings()
            goto L5f
        L5d:
            r10 = r27
        L5f:
            r11 = r1 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L6a
            androidx.compose.ui.text.SpanStyle r11 = r0.spanStyle
            long r11 = r11.m5738getLetterSpacingXSAIIZE()
            goto L6c
        L6a:
            r11 = r28
        L6c:
            r13 = r1 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L77
            androidx.compose.ui.text.SpanStyle r13 = r0.spanStyle
            androidx.compose.ui.text.style.BaselineShift r13 = r13.m5733getBaselineShift5SSeXJ0()
            goto L79
        L77:
            r13 = r30
        L79:
            r14 = r1 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L84
            androidx.compose.ui.text.SpanStyle r14 = r0.spanStyle
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r14.getTextGeometricTransform()
            goto L86
        L84:
            r14 = r31
        L86:
            r15 = r1 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L91
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.intl.LocaleList r15 = r15.getLocaleList()
            goto L93
        L91:
            r15 = r32
        L93:
            r32 = r15
            r15 = r1 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto La0
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            long r15 = r15.m5732getBackground0d7_KjU()
            goto La2
        La0:
            r15 = r33
        La2:
            r33 = r15
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto Laf
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.text.style.TextDecoration r15 = r15.getTextDecoration()
            goto Lb1
        Laf:
            r15 = r35
        Lb1:
            r35 = r15
            r15 = r1 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lbe
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.Shadow r15 = r15.getShadow()
            goto Lc0
        Lbe:
            r15 = r36
        Lc0:
            r36 = r15
            r15 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r15 == 0) goto Lcd
            androidx.compose.ui.text.SpanStyle r15 = r0.spanStyle
            androidx.compose.ui.graphics.drawscope.DrawStyle r15 = r15.getDrawStyle()
            goto Lcf
        Lcd:
            r15 = r37
        Lcf:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r1 & r16
            r37 = r15
            if (r16 == 0) goto Le3
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5690getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign r15 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r15)
            goto Le5
        Le3:
            r15 = r38
        Le5:
            r16 = 65536(0x10000, float:9.1835E-41)
            r16 = r1 & r16
            r38 = r15
            if (r16 == 0) goto Lf8
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5692getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection r15 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r15)
            goto Lfa
        Lf8:
            r15 = r39
        Lfa:
            r16 = 131072(0x20000, float:1.83671E-40)
            r16 = r1 & r16
            r39 = r15
            if (r16 == 0) goto L109
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            long r15 = r15.m5688getLineHeightXSAIIZE()
            goto L10b
        L109:
            r15 = r40
        L10b:
            r17 = 262144(0x40000, float:3.67342E-40)
            r17 = r1 & r17
            r40 = r15
            if (r17 == 0) goto L11a
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextIndent r15 = r15.getTextIndent()
            goto L11c
        L11a:
            r15 = r42
        L11c:
            r16 = 524288(0x80000, float:7.34684E-40)
            r16 = r1 & r16
            r42 = r15
            if (r16 == 0) goto L127
            androidx.compose.ui.text.PlatformTextStyle r15 = r0.platformStyle
            goto L129
        L127:
            r15 = r43
        L129:
            r16 = 1048576(0x100000, float:1.469368E-39)
            r16 = r1 & r16
            r43 = r15
            if (r16 == 0) goto L138
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            androidx.compose.ui.text.style.LineHeightStyle r15 = r15.getLineHeightStyle()
            goto L13a
        L138:
            r15 = r44
        L13a:
            r16 = 2097152(0x200000, float:2.938736E-39)
            r16 = r1 & r16
            r44 = r15
            if (r16 == 0) goto L14d
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5687getLineBreakrAG3T2k()
            androidx.compose.ui.text.style.LineBreak r15 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r15)
            goto L14f
        L14d:
            r15 = r45
        L14f:
            r16 = 4194304(0x400000, float:5.877472E-39)
            r16 = r1 & r16
            r45 = r15
            if (r16 == 0) goto L162
            androidx.compose.ui.text.ParagraphStyle r15 = r0.paragraphStyle
            int r15 = r15.m5685getHyphensvmbZdU8()
            androidx.compose.ui.text.style.Hyphens r15 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r15)
            goto L164
        L162:
            r15 = r46
        L164:
            r16 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r16
            if (r1 == 0) goto L171
            androidx.compose.ui.text.ParagraphStyle r1 = r0.paragraphStyle
            androidx.compose.ui.text.style.TextMotion r1 = r1.getTextMotion()
            goto L173
        L171:
            r1 = r47
        L173:
            r19 = r2
            r21 = r4
            r23 = r6
            r24 = r7
            r25 = r8
            r26 = r9
            r27 = r10
            r28 = r11
            r30 = r13
            r31 = r14
            r46 = r15
            r47 = r1
            androidx.compose.ui.text.TextStyle r0 = r18.m5811copyv2rsoow(r19, r21, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r35, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r47)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    /* renamed from: getHyphens-EaSxIns$annotations  reason: not valid java name */
    public static /* synthetic */ void m5799getHyphensEaSxIns$annotations() {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    /* renamed from: getLineBreak-LgCVezo$annotations  reason: not valid java name */
    public static /* synthetic */ void m5800getLineBreakLgCVezo$annotations() {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    /* renamed from: getTextAlign-buA522U$annotations  reason: not valid java name */
    public static /* synthetic */ void m5801getTextAlignbuA522U$annotations() {
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Kept for backwards compatibility.")
    /* renamed from: getTextDirection-mmuk1to$annotations  reason: not valid java name */
    public static /* synthetic */ void m5802getTextDirectionmmuk1to$annotations() {
            return
    }

    public static /* synthetic */ androidx.compose.ui.text.TextStyle merge$default(androidx.compose.ui.text.TextStyle r0, androidx.compose.ui.text.TextStyle r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.ui.text.TextStyle r0 = r0.merge(r1)
            return r0
    }

    /* renamed from: merge-Z1GrekI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5803mergeZ1GrekI$default(androidx.compose.ui.text.TextStyle r28, long r29, long r31, androidx.compose.ui.text.font.FontWeight r33, androidx.compose.ui.text.font.FontStyle r34, androidx.compose.ui.text.font.FontSynthesis r35, androidx.compose.ui.text.font.FontFamily r36, java.lang.String r37, long r38, androidx.compose.ui.text.style.BaselineShift r40, androidx.compose.ui.text.style.TextGeometricTransform r41, androidx.compose.ui.text.intl.LocaleList r42, long r43, androidx.compose.ui.text.style.TextDecoration r45, androidx.compose.ui.graphics.Shadow r46, androidx.compose.ui.graphics.drawscope.DrawStyle r47, androidx.compose.ui.text.style.TextAlign r48, androidx.compose.ui.text.style.TextDirection r49, long r50, androidx.compose.ui.text.style.TextIndent r52, androidx.compose.ui.text.style.LineHeightStyle r53, androidx.compose.ui.text.style.LineBreak r54, androidx.compose.ui.text.style.Hyphens r55, androidx.compose.ui.text.PlatformTextStyle r56, androidx.compose.ui.text.style.TextMotion r57, int r58, java.lang.Object r59) {
            r0 = r58
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r29
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r31
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r33
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r34
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r35
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r36
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r37
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r38
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r40
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r41
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r42
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r43
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r45
        L7e:
            r45 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r46
        L88:
            r46 = r6
            r6 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L90
            r6 = 0
            goto L92
        L90:
            r6 = r47
        L92:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r0 & r18
            if (r18 == 0) goto L9c
            r18 = 0
            goto L9e
        L9c:
            r18 = r48
        L9e:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r0 & r19
            if (r19 == 0) goto La7
            r19 = 0
            goto La9
        La7:
            r19 = r49
        La9:
            r20 = 131072(0x20000, float:1.83671E-40)
            r20 = r0 & r20
            if (r20 == 0) goto Lb6
            androidx.compose.ui.unit.TextUnit$Companion r20 = androidx.compose.ui.unit.TextUnit.Companion
            long r20 = r20.m6503getUnspecifiedXSAIIZE()
            goto Lb8
        Lb6:
            r20 = r50
        Lb8:
            r22 = 262144(0x40000, float:3.67342E-40)
            r22 = r0 & r22
            if (r22 == 0) goto Lc1
            r22 = 0
            goto Lc3
        Lc1:
            r22 = r52
        Lc3:
            r23 = 524288(0x80000, float:7.34684E-40)
            r23 = r0 & r23
            if (r23 == 0) goto Lcc
            r23 = 0
            goto Lce
        Lcc:
            r23 = r53
        Lce:
            r24 = 1048576(0x100000, float:1.469368E-39)
            r24 = r0 & r24
            if (r24 == 0) goto Ld7
            r24 = 0
            goto Ld9
        Ld7:
            r24 = r54
        Ld9:
            r25 = 2097152(0x200000, float:2.938736E-39)
            r25 = r0 & r25
            if (r25 == 0) goto Le2
            r25 = 0
            goto Le4
        Le2:
            r25 = r55
        Le4:
            r26 = 4194304(0x400000, float:5.877472E-39)
            r26 = r0 & r26
            if (r26 == 0) goto Led
            r26 = 0
            goto Lef
        Led:
            r26 = r56
        Lef:
            r27 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r27
            if (r0 == 0) goto Lf7
            r0 = 0
            goto Lf9
        Lf7:
            r0 = r57
        Lf9:
            r29 = r1
            r31 = r3
            r33 = r5
            r34 = r7
            r35 = r8
            r36 = r9
            r37 = r10
            r38 = r11
            r40 = r13
            r41 = r14
            r42 = r15
            r43 = r16
            r47 = r6
            r48 = r18
            r49 = r19
            r50 = r20
            r52 = r22
            r53 = r23
            r54 = r24
            r55 = r25
            r56 = r26
            r57 = r0
            androidx.compose.ui.text.TextStyle r0 = r28.m5828mergeZ1GrekI(r29, r31, r33, r34, r35, r36, r37, r38, r40, r41, r42, r43, r45, r46, r47, r48, r49, r50, r52, r53, r54, r55, r56, r57)
            return r0
    }

    /* renamed from: merge-dA7vx0o$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.TextStyle m5804mergedA7vx0o$default(androidx.compose.ui.text.TextStyle r28, long r29, long r31, androidx.compose.ui.text.font.FontWeight r33, androidx.compose.ui.text.font.FontStyle r34, androidx.compose.ui.text.font.FontSynthesis r35, androidx.compose.ui.text.font.FontFamily r36, java.lang.String r37, long r38, androidx.compose.ui.text.style.BaselineShift r40, androidx.compose.ui.text.style.TextGeometricTransform r41, androidx.compose.ui.text.intl.LocaleList r42, long r43, androidx.compose.ui.text.style.TextDecoration r45, androidx.compose.ui.graphics.Shadow r46, androidx.compose.ui.graphics.drawscope.DrawStyle r47, int r48, int r49, long r50, androidx.compose.ui.text.style.TextIndent r52, androidx.compose.ui.text.style.LineHeightStyle r53, int r54, int r55, androidx.compose.ui.text.PlatformTextStyle r56, androidx.compose.ui.text.style.TextMotion r57, int r58, java.lang.Object r59) {
            r0 = r58
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r29
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r31
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r33
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r34
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r35
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r36
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r37
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r38
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r40
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r41
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r42
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r43
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r45
        L7e:
            r45 = r6
            r6 = r0 & 8192(0x2000, float:1.148E-41)
            if (r6 == 0) goto L86
            r6 = 0
            goto L88
        L86:
            r6 = r46
        L88:
            r46 = r6
            r6 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r6 == 0) goto L90
            r6 = 0
            goto L92
        L90:
            r6 = r47
        L92:
            r18 = 32768(0x8000, float:4.5918E-41)
            r18 = r0 & r18
            if (r18 == 0) goto La0
            androidx.compose.ui.text.style.TextAlign$Companion r18 = androidx.compose.ui.text.style.TextAlign.Companion
            int r18 = r18.m6194getUnspecifiede0LSkKk()
            goto La2
        La0:
            r18 = r48
        La2:
            r19 = 65536(0x10000, float:9.1835E-41)
            r19 = r0 & r19
            if (r19 == 0) goto Laf
            androidx.compose.ui.text.style.TextDirection$Companion r19 = androidx.compose.ui.text.style.TextDirection.Companion
            int r19 = r19.m6207getUnspecifieds_7Xco()
            goto Lb1
        Laf:
            r19 = r49
        Lb1:
            r20 = 131072(0x20000, float:1.83671E-40)
            r20 = r0 & r20
            if (r20 == 0) goto Lbe
            androidx.compose.ui.unit.TextUnit$Companion r20 = androidx.compose.ui.unit.TextUnit.Companion
            long r20 = r20.m6503getUnspecifiedXSAIIZE()
            goto Lc0
        Lbe:
            r20 = r50
        Lc0:
            r22 = 262144(0x40000, float:3.67342E-40)
            r22 = r0 & r22
            if (r22 == 0) goto Lc9
            r22 = 0
            goto Lcb
        Lc9:
            r22 = r52
        Lcb:
            r23 = 524288(0x80000, float:7.34684E-40)
            r23 = r0 & r23
            if (r23 == 0) goto Ld4
            r23 = 0
            goto Ld6
        Ld4:
            r23 = r53
        Ld6:
            r24 = 1048576(0x100000, float:1.469368E-39)
            r24 = r0 & r24
            if (r24 == 0) goto Le3
            androidx.compose.ui.text.style.LineBreak$Companion r24 = androidx.compose.ui.text.style.LineBreak.Companion
            int r24 = r24.m6121getUnspecifiedrAG3T2k()
            goto Le5
        Le3:
            r24 = r54
        Le5:
            r25 = 2097152(0x200000, float:2.938736E-39)
            r25 = r0 & r25
            if (r25 == 0) goto Lf2
            androidx.compose.ui.text.style.Hyphens$Companion r25 = androidx.compose.ui.text.style.Hyphens.Companion
            int r25 = r25.m6100getUnspecifiedvmbZdU8()
            goto Lf4
        Lf2:
            r25 = r55
        Lf4:
            r26 = 4194304(0x400000, float:5.877472E-39)
            r26 = r0 & r26
            if (r26 == 0) goto Lfd
            r26 = 0
            goto Lff
        Lfd:
            r26 = r56
        Lff:
            r27 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r27
            if (r0 == 0) goto L107
            r0 = 0
            goto L109
        L107:
            r0 = r57
        L109:
            r29 = r1
            r31 = r3
            r33 = r5
            r34 = r7
            r35 = r8
            r36 = r9
            r37 = r10
            r38 = r11
            r40 = r13
            r41 = r14
            r42 = r15
            r43 = r16
            r47 = r6
            r48 = r18
            r49 = r19
            r50 = r20
            r52 = r22
            r53 = r23
            r54 = r24
            r55 = r25
            r56 = r26
            r57 = r0
            androidx.compose.ui.text.TextStyle r0 = r28.m5829mergedA7vx0o(r29, r31, r33, r34, r35, r36, r37, r38, r40, r41, r42, r43, r45, r46, r47, r48, r49, r50, r52, r53, r54, r55, r56, r57)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineBreak, Hyphens, and TextMotion are deprecated. Please use the new stable copy constructor.")
    /* renamed from: copy-CXVQc50  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.TextStyle m5805copyCXVQc50(long r27, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.text.style.TextAlign r45, androidx.compose.ui.text.style.TextDirection r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.PlatformTextStyle r50, androidx.compose.ui.text.style.LineHeightStyle r51, androidx.compose.ui.text.style.LineBreak r52, androidx.compose.ui.text.style.Hyphens r53) {
            r26 = this;
            r0 = r26
            r1 = r27
            r3 = r50
            androidx.compose.ui.text.TextStyle r4 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r14 = new androidx.compose.ui.text.SpanStyle
            androidx.compose.ui.text.SpanStyle r5 = r0.spanStyle
            long r5 = r5.m5734getColor0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r5)
            if (r5 == 0) goto L1d
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.getTextForegroundStyle$ui_text_release()
            goto L23
        L1d:
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r5 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r5.m6209from8_81llA(r1)
        L23:
            r6 = r1
            r1 = 0
            if (r3 == 0) goto L2e
            androidx.compose.ui.text.PlatformSpanStyle r2 = r50.getSpanStyle()
            r23 = r2
            goto L30
        L2e:
            r23 = r1
        L30:
            androidx.compose.ui.graphics.drawscope.DrawStyle r24 = r26.getDrawStyle()
            r25 = 0
            r5 = r14
            r7 = r29
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r2 = r14
            r14 = r36
            r16 = r38
            r17 = r39
            r18 = r40
            r19 = r41
            r21 = r43
            r22 = r44
            r5.<init>(r6, r7, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r21, r22, r23, r24, r25)
            androidx.compose.ui.text.ParagraphStyle r5 = new androidx.compose.ui.text.ParagraphStyle
            if (r45 == 0) goto L5e
            int r6 = r45.m6187unboximpl()
            goto L64
        L5e:
            androidx.compose.ui.text.style.TextAlign$Companion r6 = androidx.compose.ui.text.style.TextAlign.Companion
            int r6 = r6.m6194getUnspecifiede0LSkKk()
        L64:
            if (r46 == 0) goto L6b
            int r7 = r46.m6201unboximpl()
            goto L71
        L6b:
            androidx.compose.ui.text.style.TextDirection$Companion r7 = androidx.compose.ui.text.style.TextDirection.Companion
            int r7 = r7.m6207getUnspecifieds_7Xco()
        L71:
            if (r3 == 0) goto L77
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r50.getParagraphStyle()
        L77:
            if (r52 == 0) goto L7e
            int r8 = r52.m6113unboximpl()
            goto L84
        L7e:
            androidx.compose.ui.text.style.LineBreak$Companion r8 = androidx.compose.ui.text.style.LineBreak.Companion
            int r8 = r8.m6121getUnspecifiedrAG3T2k()
        L84:
            if (r53 == 0) goto L8b
            int r9 = r53.m6097unboximpl()
            goto L91
        L8b:
            androidx.compose.ui.text.style.Hyphens$Companion r9 = androidx.compose.ui.text.style.Hyphens.Companion
            int r9 = r9.m6100getUnspecifiedvmbZdU8()
        L91:
            androidx.compose.ui.text.style.TextMotion r10 = r26.getTextMotion()
            r11 = 0
            r27 = r5
            r28 = r6
            r29 = r7
            r30 = r47
            r32 = r49
            r33 = r1
            r34 = r51
            r35 = r8
            r36 = r9
            r37 = r10
            r38 = r11
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37, r38)
            r4.<init>(r2, r5, r3)
            return r4
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    /* renamed from: copy-HL5avdY  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.TextStyle m5806copyHL5avdY(long r26, long r28, androidx.compose.ui.text.font.FontWeight r30, androidx.compose.ui.text.font.FontStyle r31, androidx.compose.ui.text.font.FontSynthesis r32, androidx.compose.ui.text.font.FontFamily r33, java.lang.String r34, long r35, androidx.compose.ui.text.style.BaselineShift r37, androidx.compose.ui.text.style.TextGeometricTransform r38, androidx.compose.ui.text.intl.LocaleList r39, long r40, androidx.compose.ui.text.style.TextDecoration r42, androidx.compose.ui.graphics.Shadow r43, androidx.compose.ui.text.style.TextAlign r44, androidx.compose.ui.text.style.TextDirection r45, long r46, androidx.compose.ui.text.style.TextIndent r48) {
            r25 = this;
            r0 = r25
            r1 = r26
            androidx.compose.ui.text.TextStyle r3 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            androidx.compose.ui.text.SpanStyle r4 = r0.spanStyle
            long r4 = r4.m5734getColor0d7_KjU()
            boolean r4 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r4)
            if (r4 == 0) goto L1b
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.getTextForegroundStyle$ui_text_release()
            goto L21
        L1b:
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r4 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r4.m6209from8_81llA(r1)
        L21:
            r5 = r1
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            androidx.compose.ui.text.PlatformSpanStyle r22 = r1.getPlatformStyle()
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            androidx.compose.ui.graphics.drawscope.DrawStyle r23 = r1.getDrawStyle()
            r24 = 0
            r4 = r15
            r6 = r28
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r1 = r15
            r15 = r37
            r16 = r38
            r17 = r39
            r18 = r40
            r20 = r42
            r21 = r43
            r4.<init>(r5, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r22, r23, r24)
            androidx.compose.ui.text.ParagraphStyle r2 = new androidx.compose.ui.text.ParagraphStyle
            if (r44 == 0) goto L58
            int r4 = r44.m6187unboximpl()
            goto L5e
        L58:
            androidx.compose.ui.text.style.TextAlign$Companion r4 = androidx.compose.ui.text.style.TextAlign.Companion
            int r4 = r4.m6194getUnspecifiede0LSkKk()
        L5e:
            if (r45 == 0) goto L65
            int r5 = r45.m6201unboximpl()
            goto L6b
        L65:
            androidx.compose.ui.text.style.TextDirection$Companion r5 = androidx.compose.ui.text.style.TextDirection.Companion
            int r5 = r5.m6207getUnspecifieds_7Xco()
        L6b:
            androidx.compose.ui.text.ParagraphStyle r6 = r0.paragraphStyle
            androidx.compose.ui.text.PlatformParagraphStyle r6 = r6.getPlatformStyle()
            androidx.compose.ui.text.style.LineHeightStyle r7 = r25.getLineHeightStyle()
            int r8 = r25.m5822getLineBreakrAG3T2k()
            int r9 = r25.m5819getHyphensvmbZdU8()
            androidx.compose.ui.text.style.TextMotion r10 = r25.getTextMotion()
            r11 = 0
            r26 = r2
            r27 = r4
            r28 = r5
            r29 = r46
            r31 = r48
            r32 = r6
            r33 = r7
            r34 = r8
            r35 = r9
            r36 = r10
            r37 = r11
            r26.<init>(r27, r28, r29, r31, r32, r33, r34, r35, r36, r37)
            androidx.compose.ui.text.PlatformTextStyle r4 = r0.platformStyle
            r3.<init>(r1, r2, r4)
            return r3
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "TextStyle copy constructors that do not take new stable parameters like LineHeightStyle, LineBreak, Hyphens are deprecated. Please use the new stable copy constructor.")
    /* renamed from: copy-NOaFTUo  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.TextStyle m5807copyNOaFTUo(long r27, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.text.style.TextAlign r45, androidx.compose.ui.text.style.TextDirection r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.PlatformTextStyle r50, androidx.compose.ui.text.style.LineHeightStyle r51) {
            r26 = this;
            r0 = r26
            r1 = r27
            r3 = r50
            androidx.compose.ui.text.TextStyle r4 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r14 = new androidx.compose.ui.text.SpanStyle
            androidx.compose.ui.text.SpanStyle r5 = r0.spanStyle
            long r5 = r5.m5734getColor0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r5)
            if (r5 == 0) goto L1d
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.getTextForegroundStyle$ui_text_release()
            goto L23
        L1d:
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r5 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r5.m6209from8_81llA(r1)
        L23:
            r6 = r1
            r1 = 0
            if (r3 == 0) goto L2e
            androidx.compose.ui.text.PlatformSpanStyle r2 = r50.getSpanStyle()
            r23 = r2
            goto L30
        L2e:
            r23 = r1
        L30:
            androidx.compose.ui.text.SpanStyle r2 = r0.spanStyle
            androidx.compose.ui.graphics.drawscope.DrawStyle r24 = r2.getDrawStyle()
            r25 = 0
            r5 = r14
            r7 = r29
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r2 = r14
            r14 = r36
            r16 = r38
            r17 = r39
            r18 = r40
            r19 = r41
            r21 = r43
            r22 = r44
            r5.<init>(r6, r7, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r21, r22, r23, r24, r25)
            androidx.compose.ui.text.ParagraphStyle r5 = new androidx.compose.ui.text.ParagraphStyle
            if (r45 == 0) goto L60
            int r6 = r45.m6187unboximpl()
            goto L66
        L60:
            androidx.compose.ui.text.style.TextAlign$Companion r6 = androidx.compose.ui.text.style.TextAlign.Companion
            int r6 = r6.m6194getUnspecifiede0LSkKk()
        L66:
            if (r46 == 0) goto L6d
            int r7 = r46.m6201unboximpl()
            goto L73
        L6d:
            androidx.compose.ui.text.style.TextDirection$Companion r7 = androidx.compose.ui.text.style.TextDirection.Companion
            int r7 = r7.m6207getUnspecifieds_7Xco()
        L73:
            if (r3 == 0) goto L79
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r50.getParagraphStyle()
        L79:
            int r8 = r26.m5822getLineBreakrAG3T2k()
            int r9 = r26.m5819getHyphensvmbZdU8()
            androidx.compose.ui.text.style.TextMotion r10 = r26.getTextMotion()
            r11 = 0
            r27 = r5
            r28 = r6
            r29 = r7
            r30 = r47
            r32 = r49
            r33 = r1
            r34 = r51
            r35 = r8
            r36 = r9
            r37 = r10
            r38 = r11
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37, r38)
            r4.<init>(r2, r5, r3)
            return r4
    }

    /* renamed from: copy-Ns73l9s  reason: not valid java name */
    public final androidx.compose.ui.text.TextStyle m5808copyNs73l9s(androidx.compose.ui.graphics.Brush r27, float r28, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.graphics.drawscope.DrawStyle r45, int r46, int r47, long r48, androidx.compose.ui.text.style.TextIndent r50, androidx.compose.ui.text.PlatformTextStyle r51, androidx.compose.ui.text.style.LineHeightStyle r52, int r53, int r54, androidx.compose.ui.text.style.TextMotion r55) {
            r26 = this;
            r0 = r51
            androidx.compose.ui.text.TextStyle r1 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            r24 = 0
            if (r0 == 0) goto L11
            androidx.compose.ui.text.PlatformSpanStyle r2 = r51.getSpanStyle()
            r21 = r2
            goto L13
        L11:
            r21 = r24
        L13:
            r23 = 0
            r2 = r15
            r3 = r27
            r4 = r28
            r5 = r29
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r14 = r38
            r25 = r15
            r15 = r39
            r16 = r40
            r17 = r41
            r19 = r43
            r20 = r44
            r22 = r45
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23)
            androidx.compose.ui.text.ParagraphStyle r2 = new androidx.compose.ui.text.ParagraphStyle
            if (r0 == 0) goto L43
            androidx.compose.ui.text.PlatformParagraphStyle r24 = r51.getParagraphStyle()
        L43:
            r3 = 0
            r27 = r2
            r28 = r46
            r29 = r47
            r30 = r48
            r32 = r50
            r33 = r24
            r34 = r52
            r35 = r53
            r36 = r54
            r37 = r55
            r38 = r3
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37, r38)
            r3 = r25
            r1.<init>(r3, r2, r0)
            return r1
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    /* renamed from: copy-aIRg9q4  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.TextStyle m5809copyaIRg9q4(androidx.compose.ui.graphics.Brush r27, float r28, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.graphics.drawscope.DrawStyle r45, androidx.compose.ui.text.style.TextAlign r46, androidx.compose.ui.text.style.TextDirection r47, long r48, androidx.compose.ui.text.style.TextIndent r50, androidx.compose.ui.text.PlatformTextStyle r51, androidx.compose.ui.text.style.LineHeightStyle r52, androidx.compose.ui.text.style.LineBreak r53, androidx.compose.ui.text.style.Hyphens r54, androidx.compose.ui.text.style.TextMotion r55) {
            r26 = this;
            r0 = r51
            androidx.compose.ui.text.TextStyle r1 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r15 = new androidx.compose.ui.text.SpanStyle
            r24 = 0
            if (r0 == 0) goto L11
            androidx.compose.ui.text.PlatformSpanStyle r2 = r51.getSpanStyle()
            r21 = r2
            goto L13
        L11:
            r21 = r24
        L13:
            r23 = 0
            r2 = r15
            r3 = r27
            r4 = r28
            r5 = r29
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r14 = r38
            r25 = r15
            r15 = r39
            r16 = r40
            r17 = r41
            r19 = r43
            r20 = r44
            r22 = r45
            r2.<init>(r3, r4, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23)
            androidx.compose.ui.text.ParagraphStyle r2 = new androidx.compose.ui.text.ParagraphStyle
            if (r46 == 0) goto L44
            int r3 = r46.m6187unboximpl()
            goto L4a
        L44:
            androidx.compose.ui.text.style.TextAlign$Companion r3 = androidx.compose.ui.text.style.TextAlign.Companion
            int r3 = r3.m6194getUnspecifiede0LSkKk()
        L4a:
            if (r47 == 0) goto L51
            int r4 = r47.m6201unboximpl()
            goto L57
        L51:
            androidx.compose.ui.text.style.TextDirection$Companion r4 = androidx.compose.ui.text.style.TextDirection.Companion
            int r4 = r4.m6207getUnspecifieds_7Xco()
        L57:
            if (r0 == 0) goto L5d
            androidx.compose.ui.text.PlatformParagraphStyle r24 = r51.getParagraphStyle()
        L5d:
            if (r53 == 0) goto L64
            int r5 = r53.m6113unboximpl()
            goto L6a
        L64:
            androidx.compose.ui.text.style.LineBreak$Companion r5 = androidx.compose.ui.text.style.LineBreak.Companion
            int r5 = r5.m6121getUnspecifiedrAG3T2k()
        L6a:
            if (r54 == 0) goto L71
            int r6 = r54.m6097unboximpl()
            goto L77
        L71:
            androidx.compose.ui.text.style.Hyphens$Companion r6 = androidx.compose.ui.text.style.Hyphens.Companion
            int r6 = r6.m6100getUnspecifiedvmbZdU8()
        L77:
            r7 = 0
            r27 = r2
            r28 = r3
            r29 = r4
            r30 = r48
            r32 = r50
            r33 = r24
            r34 = r52
            r35 = r5
            r36 = r6
            r37 = r55
            r38 = r7
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37, r38)
            r3 = r25
            r1.<init>(r3, r2, r0)
            return r1
    }

    /* renamed from: copy-p1EtxEg  reason: not valid java name */
    public final androidx.compose.ui.text.TextStyle m5810copyp1EtxEg(long r27, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.graphics.drawscope.DrawStyle r45, int r46, int r47, long r48, androidx.compose.ui.text.style.TextIndent r50, androidx.compose.ui.text.PlatformTextStyle r51, androidx.compose.ui.text.style.LineHeightStyle r52, int r53, int r54, androidx.compose.ui.text.style.TextMotion r55) {
            r26 = this;
            r0 = r26
            r1 = r27
            r3 = r51
            androidx.compose.ui.text.TextStyle r4 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r14 = new androidx.compose.ui.text.SpanStyle
            androidx.compose.ui.text.SpanStyle r5 = r0.spanStyle
            long r5 = r5.m5734getColor0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r5)
            if (r5 == 0) goto L1d
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.getTextForegroundStyle$ui_text_release()
            goto L23
        L1d:
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r5 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r5.m6209from8_81llA(r1)
        L23:
            r6 = r1
            r1 = 0
            if (r3 == 0) goto L2e
            androidx.compose.ui.text.PlatformSpanStyle r2 = r51.getSpanStyle()
            r23 = r2
            goto L30
        L2e:
            r23 = r1
        L30:
            r25 = 0
            r5 = r14
            r7 = r29
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r2 = r14
            r14 = r36
            r16 = r38
            r17 = r39
            r18 = r40
            r19 = r41
            r21 = r43
            r22 = r44
            r24 = r45
            r5.<init>(r6, r7, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r21, r22, r23, r24, r25)
            androidx.compose.ui.text.ParagraphStyle r5 = new androidx.compose.ui.text.ParagraphStyle
            if (r3 == 0) goto L5b
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r51.getParagraphStyle()
        L5b:
            r6 = 0
            r27 = r5
            r28 = r46
            r29 = r47
            r30 = r48
            r32 = r50
            r33 = r1
            r34 = r52
            r35 = r53
            r36 = r54
            r37 = r55
            r38 = r6
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37, r38)
            r4.<init>(r2, r5, r3)
            return r4
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "copy constructors that take nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    /* renamed from: copy-v2rsoow  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.TextStyle m5811copyv2rsoow(long r27, long r29, androidx.compose.ui.text.font.FontWeight r31, androidx.compose.ui.text.font.FontStyle r32, androidx.compose.ui.text.font.FontSynthesis r33, androidx.compose.ui.text.font.FontFamily r34, java.lang.String r35, long r36, androidx.compose.ui.text.style.BaselineShift r38, androidx.compose.ui.text.style.TextGeometricTransform r39, androidx.compose.ui.text.intl.LocaleList r40, long r41, androidx.compose.ui.text.style.TextDecoration r43, androidx.compose.ui.graphics.Shadow r44, androidx.compose.ui.graphics.drawscope.DrawStyle r45, androidx.compose.ui.text.style.TextAlign r46, androidx.compose.ui.text.style.TextDirection r47, long r48, androidx.compose.ui.text.style.TextIndent r50, androidx.compose.ui.text.PlatformTextStyle r51, androidx.compose.ui.text.style.LineHeightStyle r52, androidx.compose.ui.text.style.LineBreak r53, androidx.compose.ui.text.style.Hyphens r54, androidx.compose.ui.text.style.TextMotion r55) {
            r26 = this;
            r0 = r26
            r1 = r27
            r3 = r51
            androidx.compose.ui.text.TextStyle r4 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r14 = new androidx.compose.ui.text.SpanStyle
            androidx.compose.ui.text.SpanStyle r5 = r0.spanStyle
            long r5 = r5.m5734getColor0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r5)
            if (r5 == 0) goto L1d
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.getTextForegroundStyle$ui_text_release()
            goto L23
        L1d:
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r5 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r5.m6209from8_81llA(r1)
        L23:
            r6 = r1
            r1 = 0
            if (r3 == 0) goto L2e
            androidx.compose.ui.text.PlatformSpanStyle r2 = r51.getSpanStyle()
            r23 = r2
            goto L30
        L2e:
            r23 = r1
        L30:
            r25 = 0
            r5 = r14
            r7 = r29
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r2 = r14
            r14 = r36
            r16 = r38
            r17 = r39
            r18 = r40
            r19 = r41
            r21 = r43
            r22 = r44
            r24 = r45
            r5.<init>(r6, r7, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19, r21, r22, r23, r24, r25)
            androidx.compose.ui.text.ParagraphStyle r5 = new androidx.compose.ui.text.ParagraphStyle
            if (r46 == 0) goto L5c
            int r6 = r46.m6187unboximpl()
            goto L62
        L5c:
            androidx.compose.ui.text.style.TextAlign$Companion r6 = androidx.compose.ui.text.style.TextAlign.Companion
            int r6 = r6.m6194getUnspecifiede0LSkKk()
        L62:
            if (r47 == 0) goto L69
            int r7 = r47.m6201unboximpl()
            goto L6f
        L69:
            androidx.compose.ui.text.style.TextDirection$Companion r7 = androidx.compose.ui.text.style.TextDirection.Companion
            int r7 = r7.m6207getUnspecifieds_7Xco()
        L6f:
            if (r3 == 0) goto L75
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r51.getParagraphStyle()
        L75:
            if (r53 == 0) goto L7c
            int r8 = r53.m6113unboximpl()
            goto L82
        L7c:
            androidx.compose.ui.text.style.LineBreak$Companion r8 = androidx.compose.ui.text.style.LineBreak.Companion
            int r8 = r8.m6121getUnspecifiedrAG3T2k()
        L82:
            if (r54 == 0) goto L89
            int r9 = r54.m6097unboximpl()
            goto L8f
        L89:
            androidx.compose.ui.text.style.Hyphens$Companion r9 = androidx.compose.ui.text.style.Hyphens.Companion
            int r9 = r9.m6100getUnspecifiedvmbZdU8()
        L8f:
            r10 = 0
            r27 = r5
            r28 = r6
            r29 = r7
            r30 = r48
            r32 = r50
            r33 = r1
            r34 = r52
            r35 = r8
            r36 = r9
            r37 = r55
            r38 = r10
            r27.<init>(r28, r29, r30, r32, r33, r34, r35, r36, r37, r38)
            r4.<init>(r2, r5, r3)
            return r4
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.TextStyle
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.SpanStyle r1 = r4.spanStyle
            androidx.compose.ui.text.TextStyle r5 = (androidx.compose.ui.text.TextStyle) r5
            androidx.compose.ui.text.SpanStyle r3 = r5.spanStyle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.text.ParagraphStyle r1 = r4.paragraphStyle
            androidx.compose.ui.text.ParagraphStyle r3 = r5.paragraphStyle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.ui.text.PlatformTextStyle r1 = r4.platformStyle
            androidx.compose.ui.text.PlatformTextStyle r5 = r5.platformStyle
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final float getAlpha() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            float r0 = r0.getAlpha()
            return r0
    }

    /* renamed from: getBackground-0d7_KjU  reason: not valid java name */
    public final long m5812getBackground0d7_KjU() {
            r2 = this;
            androidx.compose.ui.text.SpanStyle r0 = r2.spanStyle
            long r0 = r0.m5732getBackground0d7_KjU()
            return r0
    }

    /* renamed from: getBaselineShift-5SSeXJ0  reason: not valid java name */
    public final androidx.compose.ui.text.style.BaselineShift m5813getBaselineShift5SSeXJ0() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.style.BaselineShift r0 = r0.m5733getBaselineShift5SSeXJ0()
            return r0
    }

    public final androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.graphics.Brush r0 = r0.getBrush()
            return r0
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m5814getColor0d7_KjU() {
            r2 = this;
            androidx.compose.ui.text.SpanStyle r0 = r2.spanStyle
            long r0 = r0.m5734getColor0d7_KjU()
            return r0
    }

    public final androidx.compose.ui.graphics.drawscope.DrawStyle getDrawStyle() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r0.getDrawStyle()
            return r0
    }

    public final androidx.compose.ui.text.font.FontFamily getFontFamily() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.font.FontFamily r0 = r0.getFontFamily()
            return r0
    }

    public final java.lang.String getFontFeatureSettings() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            java.lang.String r0 = r0.getFontFeatureSettings()
            return r0
    }

    /* renamed from: getFontSize-XSAIIZE  reason: not valid java name */
    public final long m5815getFontSizeXSAIIZE() {
            r2 = this;
            androidx.compose.ui.text.SpanStyle r0 = r2.spanStyle
            long r0 = r0.m5735getFontSizeXSAIIZE()
            return r0
    }

    /* renamed from: getFontStyle-4Lr2A7w  reason: not valid java name */
    public final androidx.compose.ui.text.font.FontStyle m5816getFontStyle4Lr2A7w() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.font.FontStyle r0 = r0.m5736getFontStyle4Lr2A7w()
            return r0
    }

    /* renamed from: getFontSynthesis-ZQGJjVo  reason: not valid java name */
    public final androidx.compose.ui.text.font.FontSynthesis m5817getFontSynthesisZQGJjVo() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.font.FontSynthesis r0 = r0.m5737getFontSynthesisZQGJjVo()
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight getFontWeight() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.font.FontWeight r0 = r0.getFontWeight()
            return r0
    }

    /* renamed from: getHyphens-EaSxIns  reason: not valid java name */
    public final androidx.compose.ui.text.style.Hyphens m5818getHyphensEaSxIns() {
            r1 = this;
            int r0 = r1.m5819getHyphensvmbZdU8()
            androidx.compose.ui.text.style.Hyphens r0 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r0)
            return r0
    }

    /* renamed from: getHyphens-vmbZdU8  reason: not valid java name */
    public final int m5819getHyphensvmbZdU8() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            int r0 = r0.m5685getHyphensvmbZdU8()
            return r0
    }

    /* renamed from: getLetterSpacing-XSAIIZE  reason: not valid java name */
    public final long m5820getLetterSpacingXSAIIZE() {
            r2 = this;
            androidx.compose.ui.text.SpanStyle r0 = r2.spanStyle
            long r0 = r0.m5738getLetterSpacingXSAIIZE()
            return r0
    }

    /* renamed from: getLineBreak-LgCVezo  reason: not valid java name */
    public final androidx.compose.ui.text.style.LineBreak m5821getLineBreakLgCVezo() {
            r1 = this;
            int r0 = r1.m5822getLineBreakrAG3T2k()
            androidx.compose.ui.text.style.LineBreak r0 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r0)
            return r0
    }

    /* renamed from: getLineBreak-rAG3T2k  reason: not valid java name */
    public final int m5822getLineBreakrAG3T2k() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            int r0 = r0.m5687getLineBreakrAG3T2k()
            return r0
    }

    /* renamed from: getLineHeight-XSAIIZE  reason: not valid java name */
    public final long m5823getLineHeightXSAIIZE() {
            r2 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r2.paragraphStyle
            long r0 = r0.m5688getLineHeightXSAIIZE()
            return r0
    }

    public final androidx.compose.ui.text.style.LineHeightStyle getLineHeightStyle() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            androidx.compose.ui.text.style.LineHeightStyle r0 = r0.getLineHeightStyle()
            return r0
    }

    public final androidx.compose.ui.text.intl.LocaleList getLocaleList() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.intl.LocaleList r0 = r0.getLocaleList()
            return r0
    }

    public final androidx.compose.ui.text.ParagraphStyle getParagraphStyle$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            return r0
    }

    public final androidx.compose.ui.text.PlatformTextStyle getPlatformStyle() {
            r1 = this;
            androidx.compose.ui.text.PlatformTextStyle r0 = r1.platformStyle
            return r0
    }

    public final androidx.compose.ui.graphics.Shadow getShadow() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.graphics.Shadow r0 = r0.getShadow()
            return r0
    }

    public final androidx.compose.ui.text.SpanStyle getSpanStyle$ui_text_release() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            return r0
    }

    /* renamed from: getTextAlign-buA522U  reason: not valid java name */
    public final androidx.compose.ui.text.style.TextAlign m5824getTextAlignbuA522U() {
            r1 = this;
            int r0 = r1.m5825getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign r0 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r0)
            return r0
    }

    /* renamed from: getTextAlign-e0LSkKk  reason: not valid java name */
    public final int m5825getTextAligne0LSkKk() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            int r0 = r0.m5690getTextAligne0LSkKk()
            return r0
    }

    public final androidx.compose.ui.text.style.TextDecoration getTextDecoration() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.style.TextDecoration r0 = r0.getTextDecoration()
            return r0
    }

    /* renamed from: getTextDirection-mmuk1to  reason: not valid java name */
    public final androidx.compose.ui.text.style.TextDirection m5826getTextDirectionmmuk1to() {
            r1 = this;
            int r0 = r1.m5827getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection r0 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r0)
            return r0
    }

    /* renamed from: getTextDirection-s_7X-co  reason: not valid java name */
    public final int m5827getTextDirections_7Xco() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            int r0 = r0.m5692getTextDirections_7Xco()
            return r0
    }

    public final androidx.compose.ui.text.style.TextGeometricTransform getTextGeometricTransform() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r0.getTextGeometricTransform()
            return r0
    }

    public final androidx.compose.ui.text.style.TextIndent getTextIndent() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            androidx.compose.ui.text.style.TextIndent r0 = r0.getTextIndent()
            return r0
    }

    public final androidx.compose.ui.text.style.TextMotion getTextMotion() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            androidx.compose.ui.text.style.TextMotion r0 = r0.getTextMotion()
            return r0
    }

    public final boolean hasSameDrawAffectingAttributes(androidx.compose.ui.text.TextStyle r2) {
            r1 = this;
            if (r1 == r2) goto Lf
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            androidx.compose.ui.text.SpanStyle r2 = r2.spanStyle
            boolean r2 = r0.hasSameNonLayoutAttributes$ui_text_release(r2)
            if (r2 == 0) goto Ld
            goto Lf
        Ld:
            r2 = 0
            goto L10
        Lf:
            r2 = 1
        L10:
            return r2
    }

    public final boolean hasSameLayoutAffectingAttributes(androidx.compose.ui.text.TextStyle r3) {
            r2 = this;
            if (r2 == r3) goto L19
            androidx.compose.ui.text.ParagraphStyle r0 = r2.paragraphStyle
            androidx.compose.ui.text.ParagraphStyle r1 = r3.paragraphStyle
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L17
            androidx.compose.ui.text.SpanStyle r0 = r2.spanStyle
            androidx.compose.ui.text.SpanStyle r3 = r3.spanStyle
            boolean r3 = r0.hasSameLayoutAffectingAttributes$ui_text_release(r3)
            if (r3 == 0) goto L17
            goto L19
        L17:
            r3 = 0
            goto L1a
        L19:
            r3 = 1
        L1a:
            return r3
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.ui.text.SpanStyle r0 = r2.spanStyle
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.text.ParagraphStyle r1 = r2.paragraphStyle
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.PlatformTextStyle r1 = r2.platformStyle
            if (r1 == 0) goto L1a
            int r1 = r1.hashCode()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            int r0 = r0 + r1
            return r0
    }

    public final int hashCodeLayoutAffectingAttributes$ui_text_release() {
            r2 = this;
            androidx.compose.ui.text.SpanStyle r0 = r2.spanStyle
            int r0 = r0.hashCodeLayoutAffectingAttributes$ui_text_release()
            int r0 = r0 * 31
            androidx.compose.ui.text.ParagraphStyle r1 = r2.paragraphStyle
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.PlatformTextStyle r1 = r2.platformStyle
            if (r1 == 0) goto L1a
            int r1 = r1.hashCode()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.ui.text.TextStyle merge(androidx.compose.ui.text.ParagraphStyle r4) {
            r3 = this;
            androidx.compose.ui.text.TextStyle r0 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r1 = r3.toSpanStyle()
            androidx.compose.ui.text.ParagraphStyle r2 = r3.toParagraphStyle()
            androidx.compose.ui.text.ParagraphStyle r4 = r2.merge(r4)
            r0.<init>(r1, r4)
            return r0
    }

    public final androidx.compose.ui.text.TextStyle merge(androidx.compose.ui.text.SpanStyle r3) {
            r2 = this;
            androidx.compose.ui.text.TextStyle r0 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r1 = r2.toSpanStyle()
            androidx.compose.ui.text.SpanStyle r3 = r1.merge(r3)
            androidx.compose.ui.text.ParagraphStyle r1 = r2.toParagraphStyle()
            r0.<init>(r3, r1)
            return r0
    }

    public final androidx.compose.ui.text.TextStyle merge(androidx.compose.ui.text.TextStyle r4) {
            r3 = this;
            if (r4 == 0) goto L29
            androidx.compose.ui.text.TextStyle r0 = androidx.compose.ui.text.TextStyle.Default
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lb
            goto L29
        Lb:
            androidx.compose.ui.text.TextStyle r0 = new androidx.compose.ui.text.TextStyle
            androidx.compose.ui.text.SpanStyle r1 = r3.toSpanStyle()
            androidx.compose.ui.text.SpanStyle r2 = r4.toSpanStyle()
            androidx.compose.ui.text.SpanStyle r1 = r1.merge(r2)
            androidx.compose.ui.text.ParagraphStyle r2 = r3.toParagraphStyle()
            androidx.compose.ui.text.ParagraphStyle r4 = r4.toParagraphStyle()
            androidx.compose.ui.text.ParagraphStyle r4 = r2.merge(r4)
            r0.<init>(r1, r4)
            return r0
        L29:
            return r3
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "merge that takes nullable TextAlign, TextDirection, LineBreak, and Hyphens are deprecated. Please use a new constructor where these parameters are non-nullable. Null value has been replaced by a special Unspecified object for performance reason.")
    /* renamed from: merge-Z1GrekI  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.TextStyle m5828mergeZ1GrekI(long r26, long r28, androidx.compose.ui.text.font.FontWeight r30, androidx.compose.ui.text.font.FontStyle r31, androidx.compose.ui.text.font.FontSynthesis r32, androidx.compose.ui.text.font.FontFamily r33, java.lang.String r34, long r35, androidx.compose.ui.text.style.BaselineShift r37, androidx.compose.ui.text.style.TextGeometricTransform r38, androidx.compose.ui.text.intl.LocaleList r39, long r40, androidx.compose.ui.text.style.TextDecoration r42, androidx.compose.ui.graphics.Shadow r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44, androidx.compose.ui.text.style.TextAlign r45, androidx.compose.ui.text.style.TextDirection r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.style.LineHeightStyle r50, androidx.compose.ui.text.style.LineBreak r51, androidx.compose.ui.text.style.Hyphens r52, androidx.compose.ui.text.PlatformTextStyle r53, androidx.compose.ui.text.style.TextMotion r54) {
            r25 = this;
            r0 = r25
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            r24 = 0
            if (r53 == 0) goto Lf
            androidx.compose.ui.text.PlatformSpanStyle r2 = r53.getSpanStyle()
            r22 = r2
            goto L11
        Lf:
            r22 = r24
        L11:
            r4 = 0
            r5 = 2143289344(0x7fc00000, float:NaN)
            r2 = r26
            r6 = r28
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r15 = r37
            r16 = r38
            r17 = r39
            r18 = r40
            r20 = r42
            r21 = r43
            r23 = r44
            androidx.compose.ui.text.SpanStyle r1 = androidx.compose.ui.text.SpanStyleKt.m5739fastMergedSHsh3o(r1, r2, r4, r5, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r22, r23)
            androidx.compose.ui.text.ParagraphStyle r2 = r0.paragraphStyle
            if (r45 == 0) goto L3f
            int r3 = r45.m6187unboximpl()
            goto L45
        L3f:
            androidx.compose.ui.text.style.TextAlign$Companion r3 = androidx.compose.ui.text.style.TextAlign.Companion
            int r3 = r3.m6194getUnspecifiede0LSkKk()
        L45:
            if (r46 == 0) goto L4c
            int r4 = r46.m6201unboximpl()
            goto L52
        L4c:
            androidx.compose.ui.text.style.TextDirection$Companion r4 = androidx.compose.ui.text.style.TextDirection.Companion
            int r4 = r4.m6207getUnspecifieds_7Xco()
        L52:
            if (r53 == 0) goto L58
            androidx.compose.ui.text.PlatformParagraphStyle r24 = r53.getParagraphStyle()
        L58:
            if (r51 == 0) goto L5f
            int r5 = r51.m6113unboximpl()
            goto L65
        L5f:
            androidx.compose.ui.text.style.LineBreak$Companion r5 = androidx.compose.ui.text.style.LineBreak.Companion
            int r5 = r5.m6121getUnspecifiedrAG3T2k()
        L65:
            if (r52 == 0) goto L6c
            int r6 = r52.m6097unboximpl()
            goto L72
        L6c:
            androidx.compose.ui.text.style.Hyphens$Companion r6 = androidx.compose.ui.text.style.Hyphens.Companion
            int r6 = r6.m6100getUnspecifiedvmbZdU8()
        L72:
            r26 = r2
            r27 = r3
            r28 = r4
            r29 = r47
            r31 = r49
            r32 = r24
            r33 = r50
            r34 = r5
            r35 = r6
            r36 = r54
            androidx.compose.ui.text.ParagraphStyle r2 = androidx.compose.ui.text.ParagraphStyleKt.m5693fastMergej5T8yCg(r26, r27, r28, r29, r31, r32, r33, r34, r35, r36)
            androidx.compose.ui.text.SpanStyle r3 = r0.spanStyle
            if (r3 != r1) goto L93
            androidx.compose.ui.text.ParagraphStyle r3 = r0.paragraphStyle
            if (r3 != r2) goto L93
            return r0
        L93:
            androidx.compose.ui.text.TextStyle r3 = new androidx.compose.ui.text.TextStyle
            r3.<init>(r1, r2)
            return r3
    }

    /* renamed from: merge-dA7vx0o  reason: not valid java name */
    public final androidx.compose.ui.text.TextStyle m5829mergedA7vx0o(long r26, long r28, androidx.compose.ui.text.font.FontWeight r30, androidx.compose.ui.text.font.FontStyle r31, androidx.compose.ui.text.font.FontSynthesis r32, androidx.compose.ui.text.font.FontFamily r33, java.lang.String r34, long r35, androidx.compose.ui.text.style.BaselineShift r37, androidx.compose.ui.text.style.TextGeometricTransform r38, androidx.compose.ui.text.intl.LocaleList r39, long r40, androidx.compose.ui.text.style.TextDecoration r42, androidx.compose.ui.graphics.Shadow r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44, int r45, int r46, long r47, androidx.compose.ui.text.style.TextIndent r49, androidx.compose.ui.text.style.LineHeightStyle r50, int r51, int r52, androidx.compose.ui.text.PlatformTextStyle r53, androidx.compose.ui.text.style.TextMotion r54) {
            r25 = this;
            r0 = r25
            androidx.compose.ui.text.SpanStyle r1 = r0.spanStyle
            r24 = 0
            if (r53 == 0) goto Lf
            androidx.compose.ui.text.PlatformSpanStyle r2 = r53.getSpanStyle()
            r22 = r2
            goto L11
        Lf:
            r22 = r24
        L11:
            r4 = 0
            r5 = 2143289344(0x7fc00000, float:NaN)
            r2 = r26
            r6 = r28
            r8 = r30
            r9 = r31
            r10 = r32
            r11 = r33
            r12 = r34
            r13 = r35
            r15 = r37
            r16 = r38
            r17 = r39
            r18 = r40
            r20 = r42
            r21 = r43
            r23 = r44
            androidx.compose.ui.text.SpanStyle r1 = androidx.compose.ui.text.SpanStyleKt.m5739fastMergedSHsh3o(r1, r2, r4, r5, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r22, r23)
            androidx.compose.ui.text.ParagraphStyle r2 = r0.paragraphStyle
            if (r53 == 0) goto L3e
            androidx.compose.ui.text.PlatformParagraphStyle r24 = r53.getParagraphStyle()
        L3e:
            r26 = r2
            r27 = r45
            r28 = r46
            r29 = r47
            r31 = r49
            r32 = r24
            r33 = r50
            r34 = r51
            r35 = r52
            r36 = r54
            androidx.compose.ui.text.ParagraphStyle r2 = androidx.compose.ui.text.ParagraphStyleKt.m5693fastMergej5T8yCg(r26, r27, r28, r29, r31, r32, r33, r34, r35, r36)
            androidx.compose.ui.text.SpanStyle r3 = r0.spanStyle
            if (r3 != r1) goto L5f
            androidx.compose.ui.text.ParagraphStyle r3 = r0.paragraphStyle
            if (r3 != r2) goto L5f
            return r0
        L5f:
            androidx.compose.ui.text.TextStyle r3 = new androidx.compose.ui.text.TextStyle
            r3.<init>(r1, r2)
            return r3
    }

    public final androidx.compose.ui.text.TextStyle plus(androidx.compose.ui.text.ParagraphStyle r1) {
            r0 = this;
            androidx.compose.ui.text.TextStyle r1 = r0.merge(r1)
            return r1
    }

    public final androidx.compose.ui.text.TextStyle plus(androidx.compose.ui.text.SpanStyle r1) {
            r0 = this;
            androidx.compose.ui.text.TextStyle r1 = r0.merge(r1)
            return r1
    }

    public final androidx.compose.ui.text.TextStyle plus(androidx.compose.ui.text.TextStyle r1) {
            r0 = this;
            androidx.compose.ui.text.TextStyle r1 = r0.merge(r1)
            return r1
    }

    public final androidx.compose.ui.text.ParagraphStyle toParagraphStyle() {
            r1 = this;
            androidx.compose.ui.text.ParagraphStyle r0 = r1.paragraphStyle
            return r0
    }

    public final androidx.compose.ui.text.SpanStyle toSpanStyle() {
            r1 = this;
            androidx.compose.ui.text.SpanStyle r0 = r1.spanStyle
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextStyle(color="
            r0.<init>(r1)
            long r1 = r4.m5814getColor0d7_KjU()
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
            long r2 = r4.m5815getFontSizeXSAIIZE()
            java.lang.String r2 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontWeight="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontWeight r2 = r4.getFontWeight()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontStyle="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontStyle r2 = r4.m5816getFontStyle4Lr2A7w()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontSynthesis="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontSynthesis r2 = r4.m5817getFontSynthesisZQGJjVo()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontFamily="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.font.FontFamily r2 = r4.getFontFamily()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", fontFeatureSettings="
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = r4.getFontFeatureSettings()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", letterSpacing="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.m5820getLetterSpacingXSAIIZE()
            java.lang.String r2 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", baselineShift="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.style.BaselineShift r2 = r4.m5813getBaselineShift5SSeXJ0()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", textGeometricTransform="
            r1.append(r2)
            androidx.compose.ui.text.style.TextGeometricTransform r1 = r4.getTextGeometricTransform()
            java.lang.StringBuilder r1 = r0.append(r1)
            java.lang.String r2 = ", localeList="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.intl.LocaleList r2 = r4.getLocaleList()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", background="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.m5812getBackground0d7_KjU()
            java.lang.String r2 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", textDecoration="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.style.TextDecoration r2 = r4.getTextDecoration()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", shadow="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.graphics.Shadow r2 = r4.getShadow()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", drawStyle="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.graphics.drawscope.DrawStyle r2 = r4.getDrawStyle()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", textAlign="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r4.m5825getTextAligne0LSkKk()
            java.lang.String r2 = androidx.compose.ui.text.style.TextAlign.m6186toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", textDirection="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r4.m5827getTextDirections_7Xco()
            java.lang.String r2 = androidx.compose.ui.text.style.TextDirection.m6200toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", lineHeight="
            java.lang.StringBuilder r1 = r1.append(r2)
            long r2 = r4.m5823getLineHeightXSAIIZE()
            java.lang.String r2 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", textIndent="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.style.TextIndent r2 = r4.getTextIndent()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", platformStyle="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.PlatformTextStyle r2 = r4.platformStyle
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", lineHeightStyle="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.style.LineHeightStyle r2 = r4.getLineHeightStyle()
            r1.append(r2)
            java.lang.String r1 = ", lineBreak="
            java.lang.StringBuilder r1 = r0.append(r1)
            int r2 = r4.m5822getLineBreakrAG3T2k()
            java.lang.String r2 = androidx.compose.ui.text.style.LineBreak.m6112toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", hyphens="
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r4.m5819getHyphensvmbZdU8()
            java.lang.String r2 = androidx.compose.ui.text.style.Hyphens.m6096toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = ", textMotion="
            java.lang.StringBuilder r1 = r1.append(r2)
            androidx.compose.ui.text.style.TextMotion r2 = r4.getTextMotion()
            java.lang.StringBuilder r1 = r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
